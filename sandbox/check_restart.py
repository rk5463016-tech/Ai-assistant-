"""Smoke test exclusively on a new disposable CI emulator, using synthetic fixtures."""
import os
import re
import subprocess
import sys
import time
import xml.etree.ElementTree as ET

ID = 'com.example.aiapp.sandbox'
if os.environ.get('GITHUB_ACTIONS') != 'true':
    raise SystemExit('Runs only in CI')


def adb(*args):
    return subprocess.check_output(['adb', '-s', 'emulator-5554', *args], timeout=35).decode().strip()


def shell(*args):
    return adb('shell', *args)


def launch():
    shell('am', 'start', '-W', '-n', ID + '/.SandboxActivity')


def find(label):
    for _ in range(8):
        time.sleep(1)
        shell('uiautomator', 'dump', '/data/local/tmp/test-ui.xml')
        xml = shell('cat', '/data/local/tmp/test-ui.xml')
        for elem in ET.fromstring(xml).iter('node'):
            if elem.get('text') == label:
                return elem
    print('Test UI labels:', [e.get('text') for e in ET.fromstring(xml).iter('node')
                              if e.get('package') == ID and e.get('text')])
    print('App stack trace:', shell('logcat', '-b', 'crash', '-d', '-t', '30'))
    raise AssertionError('UI label missing: ' + label)


assert '1' in (shell('getprop', 'ro.kernel.qemu'), shell('getprop', 'ro.boot.qemu'))
assert ID not in shell('pm', 'list', 'packages', ID)
assert 'Success' in adb('install', sys.argv[1])
shell('input', 'keyevent', 'KEYCODE_WAKEUP')
shell('wm', 'dismiss-keyguard')
launch()
find('पहला टेस्ट')
for tag, name in [('A', 'तारा'), ('B', 'नील')]:
    label = tag + ' · ' + name
    bounds = find(label).attrib['bounds']
    x1, y1, x2, y2 = map(int, re.findall(r'\d+', bounds))
    shell('input', 'tap', str((x1+x2)//2), str((y1+y2)//2))
    result = 'TEST ' + label + ' · 16/16'
    find(result)
    shell('input', 'keyevent', 'KEYCODE_HOME')
    time.sleep(2)
    shell('am', 'force-stop', ID)
    launch()
    find(result)
    print('Cold restart OK for synthetic fixture', tag, 'and 16 settings')
