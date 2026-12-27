# Meteor Orbiter 汉化

Meteor Orbiter 的独立简体中文显示补丁，适用于 **Minecraft 26.3 · Fabric · Meteor Client 26.3-60 · Meteor Orbiter 1.0.6-26.3**。

原模组保持原样，只需额外放入这一个汉化 JAR。

![AutoCraftPlus 设置页中文界面](docs/screenshots/06-orbiter-auto-craft-plus.png)

## 下载与安装

从 [Releases](https://github.com/liuluobo1/meteor-orbiter-zh-cn/releases) 下载 `meteor-orbiter-zh-cn-1.0.6-zh.1+26.3.jar`，放入：

```text
<游戏目录>/versions/26.3-Fabric/mods/
```

需要 `meteor-orbiter-1.0.6-26.3.jar`、`meteor-client-26.3-60.jar`、Fabric API、Fabric Loader 0.19.5+、Java 25。客户端模组，服务器不需要安装。

### 中文字形

Meteor 默认字体不含中文字形。本补丁沿用实例里由 Meteor I18n Support 提供的 `WenQuanWeiMiHei` 字体，不重复打包字体文件。

## 汉化范围

| 内容 | 数量 |
| --- | ---: |
| 模块名 / 简介 | 63 个模块，63 条简介 |
| 设置项 | 1666 项，覆盖 1400 个不同设置 ID |
| 设置说明 | 1315 条唯一说明译文，运行期命中 1429 条说明 |
| 设置分组 | 174 个 |
| 枚举显示值 | 306 个 |
| 分类标题 | 5 个 |
| 消息模板 | 369 条 |
| 命令 | 25 个命令标题、23 条命令说明、13 个参数译文 |
| 模块 HUD 状态文本 | 20 个重写 `getInfoString()` 的模块；1113 条模式（1032 精确 + 81 正则） |

分类标题：`Orbiter 生存`、`Orbiter 原版`、`Orbiter 创造/OP`、`Orbiter 整活`、`Orbiter 开发中`。

以下内容未覆盖，仍会显示英文：

- `orbiter.hud.*` 中 16 个独立 HUD 元素的标题/描述（不属于模块设置提取范围）。
- 约 183 处运行期动态拼接消息、10 个 `String.format` 模板、24 处直接 `ChatUtils` 消息；现有按整串匹配的 `MESSAGES` 捕获不到它们。
- 个别自定义控件/按钮文字，以及 Meteor Client 自身的通用界面文字（`Bind`、`Select`、`From:` 等）。

详细提取与未覆盖清单见 [docs/source-notes.md](docs/source-notes.md)；覆盖统计见 `coverage.json`。

## 实现方式

- Fabric 客户端入口 + 目标拓展 `onInitialize` 末尾钩子。
- 模块/设置显示字段用 `@Mutable @Accessor` 替换；分组只在创建设置页时临时换名；枚举只在下拉框测量/绘制时翻译，不改持久化值。
- 分类标题通过修改 `Category.name` 显示字段实现（`Category.nameHash` 仍在构造时按英文原名计算，模块分组仍按对象引用保存）。
- 模块 HUD 状态文本由 `HudInfoMixin` 注入 20 个模块的 `getInfoString()` 返回点；`INFO_PATTERNS` 以精确表 + 少量正则匹配，避免逐帧遍历 1000 多条正则。
- 本补丁没有 `@Redirect`；与 Wurstmeteor、NanoFutureAddon、MeteorX、TrouserStreak 汉化及 Meteor I18n Support 共存通过联测。

## 从源码构建

需要 Python 3.10+、JDK 25，以及装好 Meteor Orbiter / Meteor Client 的 Minecraft 26.3 Fabric 实例。

```powershell
$env:MC_GAME_DIR = 'C:\Path\to\.minecraft'
$env:JAVA_HOME = 'C:\Path\to\jdk-25'

python build.py
```

`build.py` 先从 `translation_data.py` 和 `source_pairs.json` 重新生成译文，再编译并打包到 `dist/`。`source_pairs.json` 是从上游 1.0.6-26.3 JAR 反编译得到的界面元数据；`docs/source-notes.md` 记录提取口径。

## 验收记录

本发布 JAR 在完整 mods 环境（37 个既有模组 + 5 个汉化 + 2 个原拓展）中通过 31 条游戏内断言，0 条失败；相关断言包括 `自动合成增强`、设置名/说明、`Orbiter 生存` 分类名，以及精确/正则/带单位的 HUD 文本（`空闲`、`弹跳次数：4`、`4 张床`）。完整联测日志：[docs/selftest.log](docs/selftest.log)。

## 许可与来源

- 上游 [Meteor Orbiter](https://github.com/player19425/Meteor-Orbiter)（作者 player19425）采用 **MIT**；许可全文保存在 [LICENSES/Meteor-Orbiter-MIT.txt](LICENSES/Meteor-Orbiter-MIT.txt)。
- 本仓库原创的汉化封装代码、构建脚本、译文与文档按 **MITNC-1.1** 发布，见 [LICENSE](LICENSE)；上游 MIT 版权与许可声明随附保留，详见 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)。
- 本仓库不包含原 JAR；原模组名称与英文文本权利归原作者。
