# Meteor Orbiter 1.0.6-26.3 界面元数据与汉化说明

数据来源：`analysis/orbiter-src`（209 个 Vineflower 反编译 Java 文件）+ 原版 JAR
`meteor-orbiter-1.0.6-26.3.jar` 的运行时反射（仅用于枚举 `toString()` 的显示值）。
未启动 Minecraft，未修改任何 Java/Mixin，未改动 `build_localizations.py` 或他人目录。

## 产出

| 文件 | 内容 |
| --- | --- |
| `analysis/orbiter-pairs.json` | 63 个具体模块、1666 条设置出现、174 个组名（含 `General`） |
| `localization/orbiter/translation_data.py` | 全部界面译文数据，可 `import`，220 KB 级有效载荷 |
| `localization/orbiter/notes.md` | 本说明 |

`translation_data.py` 顶层变量与 `localization/nanofuture/translation_data.py` 一致：
`MODULE_TITLES`、`MODULE_DESCRIPTIONS`、`SETTING_TITLES`、`SETTING_DESCRIPTIONS`、
`GROUP_LABELS`、`ENUM_LABELS`、`MESSAGES`、`ARG_TERMS`、`COMMAND_DESCRIPTIONS`、
`COMMAND_TITLES`、`INFO_PATTERNS`。

## 数量与覆盖（已校验）

- **模块**：63 个（`Orbiter.onInitialize` 实际 `modules.add(...)` 的 63 个）。
  - 47 个直接 `extends Module`，16 个 `extends CreativeSafetyModule`。
  - 抽象基类 `orbiter.modules.world.CreativeSafetyModule` 本身不注册，**未**列入 pairs；
    它的 4 个设置（`disable-on-leave`（无说明）、`global-commands-per-second`、
    `frame-time-budget-ms`、`suppress-command-feedback`）和组 `Safety` 已并入 16 个子类的
    settings/groups（故这 16 个模块各自有 4 条继承设置）。模块的实际 `Module.settings`
    也包含这些项，`settingDescriptionsByModule` 需要它们来翻译子类继承的设置说明。
  - `disable-on-leave` 源码里没有 `.description(...)`，其 `description` 为 `""`（`SETTING_TITLES` 有译文「离开时禁用」）。
- **设置出现**：1666 条（pairs 中所有 settings）。
  - 独立设置 id：**1400** 个（`SETTING_TITLES` 键数，也是 `SETTING_DESCRIPTIONS` 对应的一对一键空间）。
  - 非空说明：1315 条独立文本（`SETTING_DESCRIPTIONS` 键数）。
  - 空说明出现：238 条（留在 pairs 的 `description: ""`，不进入 `SETTING_DESCRIPTIONS`，
    build 时不会去找空说明）。
  - `CommandBlockPlacer.buildCommandSettings()` 的动态设置 `command-1` … `command-100`
    已按 `slot = 1..100` 展开为真实 id，并生成 100 条说明。
- **组名**：174 个（含强制添加的 `General`；其余全部来自 `settings.createGroup("...")`，
  含 `CreativeSafetyModule` 的 `Safety` 以及若干模块显式 `createGroup("General")`）。
- **枚举**：123 个 EnumSetting 字段，来自 114 个实际枚举类；306 个显示字符串全部写入
  `ENUM_LABELS`（含 `Omega` / `VClip` 等保留原值的项）。显示字符串由 JAR 反射
  `enum.toString()` 得到（不是简单用枚举常量名；例如 `PingSpoof.Mode` 的
  `CompetitiveAdvantage -> Competitive`、`DropNewest -> Drop newest` 等已按实际显示值建键）。
- **消息**：369 条独立英文模板（463 个直接字面量调用点）→ `MESSAGES`，369 条全部翻译，
  格式符类型/顺序和数量已逐一核对（0 处不匹配）；`(highlight)`、`(default)`、`§` 颜色码保留。
- **命令**：25 个注册命令（含 3 个附魔破解同功能别名）；`COMMAND_DESCRIPTIONS` 23 条
  （唯一描述；3 个命令共用 `Cracks the enchanting seed and predicts every table row.`）；
  `COMMAND_TITLES` 25 条（键为 `command.getName()` 的真实名字）。命令源码位于 `orbiter.commands`。
- **ARG_TERMS**：13 条字符串参数译文（`§aON`/`§cOFF`、`ON`/`OFF`、`on`/`off`、`unknown` 等）。
- **INFO_PATTERNS**：1113 条。覆盖 20 个重写了 `getInfoString()` 的模块：
  - 状态词/数字单位：`idle`、`swap`、`armed`、`Ready`、`Off`、`Not loaded`、`No target`、
    `Disabled (5t)`、`Blocking (5t)`、`Raising (5t)`、`Releasing (5t)`、`Alert (3 axes)`、
    `engaged`、`N beds`、`N deaths`；
  - 目标/连击串：BowAssist、CrossbowAssist、SpearAssist（8 种后缀组合）、
    TridentAssist（32 种后缀组合）、OutOfReach 的 `sel:<name>`；
  - 数值/状态串：PingSpoof `120ms q:3 [BURST] combat dyn`（12 种）、AutoFind、EnchCracker、
    SlimeJump、BlockSpoof、ViewBlocks、Noclip、EntitySpammer；
  - ClientSideThings 的 10 个缩写 token（`HP,Abs,Hunger,XP,Fire,Water,Cross,Boss,Death,Breathe`）
    的 1023 种非空组合（全串 `matches()` 需要逐一列举）。
- **`INFO_PATTERNS` 的匹配方式**：沿用模板 `ZhText.moduleInfo()` 的 `pattern.matcher(raw).matches()`
  + `replaceFirst`，因此全部是**整串**正则（带 `^...$`）。目标实体名字等纯玩家名不翻译。
  这些正则只经过 Python/结构校验，未在真实 Minecraft 客户端里跑过（按要求未启动游戏）。

## 校验结果

临时校验脚本（未提交）确认：

- `translation_data.py` 可被 Python 3 以 `importlib` 导入；无重复字面量键（AST 检查）。
- 63 个模块 id 均有 `MODULE_TITLES` 与 `MODULE_DESCRIPTIONS`；
  1666 条设置出现中的每个 `name` 都在 `SETTING_TITLES`；每条非空原 description 都在
  `SETTING_DESCRIPTIONS`；所有 `createGroup` 名与 `General` 都在 `GROUP_LABELS`；
  306 个实际枚举显示值都在 `ENUM_LABELS`；369 条消息模板、25 个命令名、23 条命令描述全部命中。
- 以 Orbiter 配置试跑 `build_localizations.build_payload()` 通过：无缺失说明，
  `settingTitleOccurrences=1666`、`settingDescriptionOccurrences=1427`、`messageTemplates=369`、
  `enumLabelCount=306`，JSON 载荷约 221 KB。
- 仍与英文原文完全相同的项仅 7 个，均为有意保留：
  `GROUP_LABELS` 的 `Zalgo`、`WorldEdit`；`ENUM_LABELS` 的 `Omega`、`VClip`；
  `MESSAGES` 的纯格式串 `%s`、`  %s`、`  - %s`（这三个无自然语言可译，保留格式）。
- 说明里唯一一处 `%` 数量差异是误报：原文 `Health % below ...` 的 `%` 是百分号（非格式符），
  中文写作「生命值百分比」，无格式化占位符需要保留。

## 集成要点（给根代理）

- **模块类前缀**：`orbiter.modules.`（全部 63 个模块都在该包下，含子包）。
- **命令前缀**：`orbiter.commands.`。
- **Categories**（不属于 pairs schema，故未译）：`Orbiter Survival`、`Orbiter Vanilla`、
  `Orbiter Creative/OP`、`Orbiter Stupid`、`Orbiter W.I.P`（`Orbiter.CATEGORY*`）。
- **HUD**：`Orbiter.HUD_GROUP = "Orbiter"`，16 个 HUD 元素（`orbiter.hud.*`）不在本次任务范围，未提取/翻译。
- **命令的 Mixin**：当前模板 `localization/template/` 没有 CommandMixin；nanofuture 靠
  `localization/nanofuture/extra/CommandMixin.java` 注入 `Command.info/warning/error/getDescription`。
  Orbiter 若想让 25 个命令的提示与描述生效，需在 orbiter 的 `extra/` 放入同等结构的
  CommandMixin（`isTargetCommand` 会按 `orbiter.commands.` 前缀命中）。
- **COMMAND_TITLES 键名约定**：本数据用真实 `command.getName()` 作键（小写，如
  `autoshop`、`enchantmentcracker`、`verify-protect`、`peakscan`、`we`）。参考的
  nanofuture `COMMAND_TITLES` 用的是 `Ai`/`Aitool`/`Contextclear` 这类首字母大写形式，
  而 `Command.getName()` 实际返回小写 `ai`/`aitool`/`contextclear`；如果 orbiter 也要在
  命令标题上生效，请确认引擎用 `getName()` 查找（或为 nanofuture 补小写键）。
- **别名**：扫描全部 `super(...)` 后，orbiter 的模块构造器均只有「id, description」两个
  字符串实参，没有模块别名，pairs 中 `aliases` 全为 `[]`。命令别名在命令自身的
  `new String[]{...}` 中（如 `we` 的 `worldedit`、`gb`、`gsp` 等），不影响本数据。
- **特殊模块 id**：`UUIDBan` 的 id 是 `"UUID Ban (W.I.P)"`（含空格和括号），pairs 与
  `MODULE_TITLES` 均按此原样建键，不能改成 `uuid-ban`。
- **设置重名（数据层可译，运行层引擎按 id 取说明会取最后一条）**：
  - `ClientSideThings` 的 `enabled` 出现两次：`fakeEquipmentEnabled`（无说明）与
    `chaosEnabled`（`Randomly or smoothly mutates fake hearts/xp/hunger/xpbar/armor values.`）。
    `settingDescriptionsByModule["client-side-things"]["enabled"]` 最终为后者的译文；
    前者本来无说明，无损失。
  - `ServerProtect` 的 `cooldown-ticks` 出现两次：`checkers`（`Minimum ticks between repeated
    checker actions.`）与 `notifications`（`Coalesce repeated alerts for this many ticks.`）。
    两条说明都已在 `SETTING_DESCRIPTIONS` 中翻译，但按现有 `settingDescriptionsByModule`
    的 `name -> 说明` 结构只能保留一条（当前源码顺序下后者生效）。若需要两者都显示，
    需引擎按「模块 + 组 + 设置 id」定位说明；否则接受通知冷却的说明覆盖检查器冷却的说明。
- **用户可见但未纳入 `MESSAGES` 的英文**（现有引擎的 `MESSAGES` 是**精确整串**匹配，
  以下调用点的首参不是编译期字面量，无法按整串命中）：
  - 183 个 `.info/.warning/.error` 调用点使用字符串拼接 / 三元 / 变量（如
    `"Cloned: " + name + " x" + count`、`"TNT Rain started at " + n + "/sec"`、
    `"AutoShop [" + mode + "] started."`）；这些文案中的英文前缀/后缀仍会显示英文。
  - 10 个调用点使用 `String.format("...", ...)`（主要在世界编辑），其格式模板未进入
    `MESSAGES`（因为运行时传给 `Module.info` 的已是格式化后的整串）；`"WDL: %s"` 的参数
    也会带入英文片段（`saving to ...`、`radius ... on off` 等）。
  - 24 个 `ChatUtils.info(...)`/`ChatUtils.sendMsg(...)` 静态调用点（`ItemStealerCommand`
    与 `AutoFind`）绕过 `ModuleMixin`/`CommandMixin`；其字面量模板已收录进 `MESSAGES`，
    但需要引擎额外拦截 `ChatUtils` 才能生效。
  - 其余有意保留的英文/品牌词：`Boss 栏`、`WorldEdit`、
    `Omega`/`Omega+`、`VClip`、`Zalgo`、`Meteor`、`Baritone`、`Crash Fixer`、`Paper` 等；
    玩家名/服务器品牌/资源 ID 等动态内容不翻译。
  - 用户可见的 `getInfoString()` 目标名（实体名、玩家名、`sel:<玩家名>` 中的玩家名）不翻译。

## 提取口径与注意

- `name` / `description` / aliases 取自每个类构造器的 `super(...)`（`Module` 的
  `Category` 实参不是字符串，如 `Orbiter.CATEGORY`，已跳过）。反编译中的 Unicode 转义
  在解析后按 Java 字面量反转义；JSON 与 Python 中均为真实字符。
- 设置来自 `Setting<...>` 字段声明（1506 个，含基类 4 个），按源码字段顺序保留；
  以 `.name("...")` 配对 `.description("...")`；没有 description 的保留 `""`。
  `CommandBlockPlacer` 的循环动态设置在字段列表中的 `command-slots` 之后展开。
- CSM 子类的 settings 顺序为：继承的 4 条 Safety 设置（`disable-on-leave`、
  `global-commands-per-second`、`frame-time-budget-ms`、`suppress-command-feedback`）+ 自身字段；
  groups 为 `Safety` + 自身 `createGroup` 顺序。
- 只有 `CommandBlockPlacer` 使用循环动态 `.name("command-" + slot)`；其它 `.name("...")`
  都是字面量。已全局核对 `.name("...")` 数量：1506 个字面量 + 100 个动态 = 1606 条
  （含基类；pairs 中因继承重复计为 1666 条出现）。
- 原 JAR 反射只用于枚举显示值；其余均来自反编译源码文本，没有从 JAR 补猜隐藏字符串。
