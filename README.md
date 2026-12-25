# Terminal Commands (Terminal Komutları)

[![CI](https://github.com/halilozel1903/TerminalKomutlari/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/TerminalKomutlari/actions/workflows/ci.yml)

A pocket reference for the Linux terminal, as an Android app in English and Turkish. Written in Kotlin with Jetpack Compose.

The app was made by [Serkan Özaydın](https://github.com/hsmnzaydn) in 2017. This version is a rewrite with the same idea.

## Screenshots

| Commands | Search | In Turkish |
| :---: | :---: | :---: |
| <img src="docs/screenshots/commands.png" width="220" alt="Commands"> | <img src="docs/screenshots/search.png" width="220" alt="Search"> | <img src="docs/screenshots/commands-tr.png" width="220" alt="In Turkish"> |

## Features

- More than 120 commands in 11 groups: files, text, search, archives, network, system, users and permissions, Git, APT, DNF and Pacman
- Search in the commands and in what they do
- One tap copies a command
- Your own commands, stored on the phone
- Works without a connection and asks for no permissions

## Add or correct a command

All commands are in [`commands.json`](app/src/main/assets/commands.json), with the description in both languages:

```json
{"command": "ln -s target link", "does": {"en": "Create a symbolic link to a file or folder", "tr": "Dosya ya da klasöre sembolik bağ oluşturur"}}
```

A [test](app/src/test/java/hsmnzaydn/serkanozaydin/net/CommandsTest.kt) checks that no command is there twice and that no description is missing.

## Run it

Open the project in a current Android Studio and run the `app` configuration, or build it from the command line with JDK 21:

```bash
git clone https://github.com/halilozel1903/TerminalKomutlari.git
cd TerminalKomutlari
./gradlew installDebug
```
