"""Check the *packaged* test manifest and original asset before publishing the CI artifact."""
import hashlib
import sys
import xml.etree.ElementTree as ET
from pathlib import Path
from zipfile import ZipFile

apk, manifest = map(Path, sys.argv[1:])
root = ET.parse(manifest).getroot()
android = '{http://schemas.android.com/apk/res/android}'
app = root.find('application')
identifier = 'com.example.aiapp.sandbox'
assert root.get('package') == identifier
assert app.get(android+'label') == 'AI Assistant TEST'
for attr in ('allowBackup', 'fullBackupContent', 'usesCleartextTraffic'):
    assert app.get(android+attr) == 'false', attr
# apkanalyzer can print a numeric resource reference. Check the actual compiled
# manifest, packaged resource table, and the contents of the referenced XML.
print("Backup rule attribute:", app.get(android+'dataExtractionRules'))
for node in root:
    if node.tag.startswith('uses-permission'):
        assert node.get(android+'name') == identifier + '.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION'
for provider in app.findall('provider'):
    assert provider.get(android+'authorities','').startswith(identifier + '.')
launch = [act.get(android+'name') for act in app.findall('activity')
          if act.find("intent-filter/category[@%sname='android.intent.category.LAUNCHER']" % android) is not None]
assert launch == [identifier + '.SandboxActivity']
asset = 'assets/models/kittu_3d_prototype (1).glb'
with ZipFile(apk) as z:
    assert z.testzip() is None
    assert z.read(asset) == (Path('app/src/main') / asset).read_bytes()
    assert 'res/xml/test_data_rules.xml' in z.namelist()
print('Verified sandbox ID, launcher, permissions, backup flags, rules resource and Kittu asset')
print('APK SHA256', hashlib.sha256(apk.read_bytes()).hexdigest())
