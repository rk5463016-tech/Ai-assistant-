"""Match Android binary XML to the specific resource id assigned by aapt2."""
import re
import struct
import subprocess
import sys
from zipfile import ZipFile


def elements(data):
    def u32(offset):
        return struct.unpack_from('<I', data, offset)[0]

    def string(offset):
        if flags & 256:
            offset += 2 if data[offset] >= 128 else 1
            length = data[offset]
            offset += 1
            if length >= 128:
                length = ((length & 127) << 8) | data[offset]
                offset += 1
            return data[offset:offset+length].decode('utf8', 'replace')
        length = struct.unpack_from('<H', data, offset)[0]
        return data[offset+2:offset+2+2*length].decode('utf-16le', 'replace')

    pos = 8
    while pos < len(data):
        kind, header, size = struct.unpack_from('<HHI', data, pos)
        assert size >= header >= 8 and pos+size <= len(data)
        if kind == 1:
            count, _, flags, start = struct.unpack_from('<IIII', data, pos+8)
            strings = [string(pos+start+u32(pos+header+4*i)) for i in range(count)]
        elif kind == 258:
            tag = strings[u32(pos+20)]
            first, width, count = struct.unpack_from('<HHH', data, pos+24)
            fields = {}
            for i in range(count):
                at = pos + 16 + first + i * width
                name, val = strings[u32(at+4)], u32(at+16)
                fields[name] = strings[val] if data[at+15] == 3 else val
            yield tag, fields
        elif kind == 259:
            yield '/' + strings[u32(pos+20)], {}
        pos += size


def verify(apk, tool):
    table = subprocess.check_output([tool, 'dump', 'resources', apk], text=True)
    with ZipFile(apk) as z:
        app, = [d for name, d in elements(z.read('AndroidManifest.xml')) if name == 'application']
        ref = app['dataExtractionRules']
        assert type(ref) is int and ref > 0, ref
        print('Compiled rules ID', hex(ref))
        block = re.search(r'(?im)^\s*resource\s+0x%08x\s+([^\n]+)' % ref, table)
        assert block and re.search(r'(?:^|:)xml/test_data_rules\b', block[1]), [
            line for line in table.splitlines() if 'test_data_rules' in line or hex(ref) in line]
        xml = list(elements(z.read('res/xml/test_data_rules.xml')))
        assert xml[0][0] == 'data-extraction-rules' and xml[-1][0] == '/data-extraction-rules'
        for mode in ('cloud-backup', 'device-transfer'):
            start = xml.index((mode, {}))
            end = xml.index(('/'+mode, {}))
            rules = xml[start+1:end]
            assert all((tag == 'exclude' and d['path'] == '.') or tag == '/exclude'
                       for tag, d in rules)
            found = {d['domain'] for tag, d in rules if tag == 'exclude'}
            assert found == set('root file database sharedpref external device_root device_file device_database device_sharedpref'.split())
            print(mode, 'verified', len(found), 'excluded domains')


if __name__ == '__main__':
    verify(*sys.argv[1:])
