#!/usr/bin/env bash
source "$(dirname "$0")/lib.sh"

launch
shot commands "ls -lah"
tap "Search for a command"
adb shell input text "archive"
sleep 2
shot search "tar -tzf files.tar.gz"

adb shell cmd locale set-app-locales "$PKG" --locales tr
adb shell am force-stop "$PKG"
launch
shot commands-tr "Terminal Komutları"
