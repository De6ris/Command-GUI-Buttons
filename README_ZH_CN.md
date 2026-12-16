<div align="right">
  <a title="English" href="./README.md">English</a>
  |
  简体中文
</div>

# Command GUI Buttons

> 复刻自 https://github.com/joseph-garcia/command-gui-buttons

[![Last build](https://img.shields.io/github/actions/workflow/status/MSDNicrosoft/Command-GUI-Buttons/Build.yml?label=Last%20build&style=flat-square)](https://github.com/MSDNicrosoft/Command-GUI-Buttons/actions/workflows/Build.yml)
[![Github Release](https://img.shields.io/github/v/release/MSDNicrosoft/Command-GUI-Buttons?label=Github%20Release&style=flat-square)](https://github.com/MSDNicrosoft/Command-GUI-Buttons/releases)

## 描述

Command GUI Buttons 是 Minecraft 的 Fabric 模组，允许用户在其客户端上为预设的聊天消息、`/warp home` 等命令，或聊天框中的任何内容创建按钮。
用户可以在游戏中使用 <kbd>G</kbd> 键调出此菜单，输入他们想要为其创建按钮的名称和命令。
然后，该按钮将出现在屏幕上，以便随时使用。

## 依赖

Minecraft 26.4 需要 Java 25、Fabric Loader 0.20.1 或更高版本，以及 [Fabric API](https://modrinth.com/mod/fabric-api/versions?g=26.4)。[Mod Menu](https://modrinth.com/mod/modmenu) 可选。

## 功能

- 无限制数量的按钮
- 一个按钮支持多个命令或聊天消息
- 自定义顺序执行命令或发送聊天消息
- 搜索按钮 (**区分大小写**)

## 如何使用

- 在游戏内按 <kbd>G</kbd> 打开菜单。
- 选择 **添加按钮**，输入按钮名称。每输入一条命令或聊天消息，按 **+** 或 <kbd>Enter</kbd> 添加，最后选择 **完成** 保存。
- 在 **执行模式** 下点击按钮，会依次执行命令或发送消息。点击模式按钮可切换到 **编辑模式** 或 **删除模式**。

### 工作原理

命令列表被序列化为 JSON 格式，并存储在用户的本地系统上。
当创建新按钮时，该模组会将任何新的聊天消息或命令写入 JSON，并在下一次游戏启动时加载 JSON。

## 开发

当前分支面向 Minecraft 26.4。使用 Java 25 和 Gradle Wrapper 构建。
