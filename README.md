<div align="right">
  English
  |
  <a title="简体中文" href="./README_ZH_CN.md">简体中文</a>
</div>

# Command GUI Buttons

> Remade from https://github.com/joseph-garcia/command-gui-buttons

[![Last build](https://img.shields.io/github/actions/workflow/status/MSDNicrosoft/Command-GUI-Buttons/Build.yml?label=Last%20build&style=flat-square)](https://github.com/MSDNicrosoft/Command-GUI-Buttons/workflows/Build.yml)
[![Github Release](https://img.shields.io/github/v/release/MSDNicrosoft/Command-GUI-Buttons?label=Github%20Release&style=flat-square)](https://github.com/MSDNicrosoft/Command-GUI-Buttons/releases)

## Description

Command GUI Buttons is a fabric mod for Minecraft that allows users to create buttons on their clients
for preset chat messages, commands such as `/warp home`, or anything in the chat box.
Users can bring up this menu in-game with the key <kbd>G</kbd>, type in the button's Name and Command they want to
create, and press the button `+` to create. Then, the button will appear on users' screen for use whenever they want.

## Dependencies

Minecraft 26.4 requires Java 25, Fabric Loader 0.20.1 or later, and [Fabric API](https://modrinth.com/mod/fabric-api/versions?g=26.4). [Mod Menu](https://modrinth.com/mod/modmenu) is optional.

## Features

- Unlimited number of buttons
- Multiple commands or chat messages in one button
- Custom order executes commands or sends messages
- Search for buttons (**Case sensitive**)

## How to Use

- Press <kbd>G</kbd> in-game to open the menu.
- Select **Add Button** and enter a name. Type each command or chat message and press **+** or <kbd>Enter</kbd> to add it. Select **Done** to save.
- In **Run mode**, select a button to run its commands and send its messages in order. Use the mode button to switch to **Edit mode** or **Delete mode**.

### How It Works

The list of commands is serialized into a JSON format and stored locally on the users’ systems. The mod writes any new
commands into the JSON as new buttons are created and loads the JSON at the next start of the game.

## Development

This branch targets Minecraft 26.4. Build with Java 25 and the Gradle wrapper.
