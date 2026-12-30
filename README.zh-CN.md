<p align="center">
  <a href="README.ar.md">العربية</a> · <a href="README.md">English</a> · <b>简体中文</b>
</p>

<div align="center">

<img src=".github/assets/banner.png" width="100%" alt="NoLockQS">

### 锁定的手机就该保持锁定。

在锁屏上隐藏快捷设置和电源菜单，并在有人尝试时告诉你。

[![下载 APK](https://img.shields.io/badge/Download_APK-DD0E1C?style=for-the-badge&logo=android&logoColor=white)](https://github.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/releases/latest)
[![更新内容](https://img.shields.io/badge/What's_new-6650A4?style=for-the-badge)](https://2b-4g10.github.io/NoLockQS/)

[![最新版本](https://img.shields.io/badge/release-v3.1-DD0E1C)](https://github.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/releases/latest)
[![下载量](https://img.shields.io/badge/downloads-3k-2EA043?logo=github&logoColor=white)](https://github.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/releases)
[![Android 15+](https://img.shields.io/badge/Android-15%20%C2%B7%2016%20%C2%B7%2017-3DDC84?logo=android&logoColor=white)](#-快速开始)
[![隐私](https://img.shields.io/badge/privacy-no%20internet%20%C2%B7%20no%20tracking-2E7D32)](#-功能)
[![许可证](https://img.shields.io/badge/license-Proprietary-3E5C7B)](LICENSE)

</div>

<br>

> [!CAUTION]
> **小偷抢到锁定的手机后，第一件事就是下拉：** 开飞行模式、关机，然后消失。NoLockQS 在手机锁定时关上这些门，其他一切保持原样。

## 🔐 使用前后

<p align="center">
  <img src=".github/assets/before-after.png" width="100%" alt="左：锁屏上可以下拉，飞行模式和电源按钮触手可及。右：有了 NoLockQS，下拉保持关闭，通知照常显示。">
</p>

<table>
<tr>
<td width="50%" valign="top">

### ❌ 没有 NoLockQS

任何拿到你锁定手机的人都能下拉快捷设置、打开飞行模式或长按电源键，你的手机就此失联。

</td>
<td width="50%" valign="top">

### ✅ 有了 NoLockQS

下拉保持关闭，电源菜单无法打开，应用也无法打开面板。通知照常显示，一解锁一切立即恢复。

</td>
</tr>
</table>

<p align="center">
  🔒 <b>已锁定</b> &nbsp;➜&nbsp; 🚫 <b>下拉被拦截</b> &nbsp;➜&nbsp; 🔔 <b>记录尝试</b> &nbsp;➜&nbsp; 🔓 <b>解锁后查看</b>
</p>

## ✨ 功能

<table>
<tr>
<td width="50%" valign="top">

#### 🧱 锁定时没有快捷设置
没有磁贴，应用也无法打开它。通知照常可用。

</td>
<td width="50%" valign="top">

#### ⏻ 锁定时没有电源菜单
无法在锁屏上关机或重启。

</td>
</tr>
<tr>
<td valign="top">

#### 🔔 静默提醒和记录
被拦截的操作和解锁失败（PIN、图案、密码、指纹、人脸）会在*你*解锁后显示。只保存时间和类型。

</td>
<td valign="top">

#### 📸 入侵者照片 <sub>可选</sub>
解锁失败后，前置摄像头静默拍照，文件名带日期和时间，保存在本机的记录中。可查看、保存或删除。

</td>
</tr>
<tr>
<td valign="top">

#### ⚡ 即时生效
一解锁，一切立即恢复。

</td>
<td valign="top">

#### 🛟 安全模式
如果系统界面反复重启，NoLockQS 会自动退让。

</td>
</tr>
<tr>
<td valign="top">

#### 🌓 浅色、深色或跟随系统
支持 English、العربية 和简体中文。

</td>
<td valign="top">

#### 🔒 隐私
没有网络权限，没有追踪。

</td>
</tr>
</table>

## 📱 看一看

<p align="center">
  <img src=".github/assets/showcase.png" width="100%" alt="NoLockQS 的浅色和深色界面、被拦截的尝试记录，以及从右到左的阿拉伯语界面">
</p>

## 🚀 快速开始

> [!NOTE]
> **你需要**一部已 Root、运行 **Android 15 或更高版本**的手机（Pixel，或系统界面接近原生的 ROM），以及 **Vector 2.2+**。

1. 📦 从[最新版本](https://github.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/releases/latest)安装 APK。
2. 🧩 在 Vector 中启用 **NoLockQS**，作用域选择**系统界面**和**系统框架**。
3. 🔄 重启。应用显示**模块已激活**。
4. 🔔 允许通知，以便接收提醒。

> [!IMPORTANT]
> **Android 17** 需要 Magisk 31.0+ 和 Vector canary 版本（3112 或更高）。

<details>
<summary>🧩 <b>其他 ROM</b></summary>

| | ROM |
|:---:|---|
| ✅ 已测试 | Android 17（QPR2）上的 Pixel；Android 15、16、17 模拟器 |
| 🟡 应该可用 | LineageOS、crDroid、Evolution X 及其他基于 AOSP 的 ROM |
| ❌ 不支持 | Samsung One UI、小米 HyperOS / MIUI、OPPO ColorOS、OnePlus OxygenOS、vivo OriginOS |

不是 Pixel？锁定手机后试着下拉。如果能打开，请发送**诊断报告**。

</details>

<details>
<summary>🛟 <b>安全设计</b></summary>

- NoLockQS 自身的错误绝不会让系统界面或手机崩溃：每个钩子都会回退到 Android 的原有行为，并保留错误供崩溃报告使用。
- 如果系统界面连续重启 3 次（或整部手机重启 2 次），NoLockQS 会退出，直到你更新或重新安装它，远早于 Android 的救援步骤。
- 如果 Vector 在启动时过早启动了系统界面，NoLockQS 会重启系统界面一次，让锁屏重新受到保护。
- 仍然卡住？进入 Android 安全模式（按住**音量减**）并在 Vector 中停用 NoLockQS，或运行 `adb shell su -c 'setprop persist.sys.nolockqs.enabled false'`。

</details>

## 🆘 帮助

| | |
|:---:|---|
| 🩺 | **出问题了？** 在应用中点按**诊断报告 → 生成**，附在[新议题](https://github.com/2B-4G10/NoLockQS/issues/new?template=problem_report.yml)中，并写明手机、ROM 和 Android 版本。 |
| 🐞 | **应用崩溃？** 在崩溃卡片上点按**在 GitHub 上报告**。在你发送之前，任何内容都不会离开手机。 |
| 🔔 | **更新：** 查看[更新内容](https://2b-4g10.github.io/NoLockQS/)，或 ⭐ 加星并选择 **Watch → Releases**。 |

<br>

<div align="center">

## ❤️ 支持

免费、无广告、无追踪，由一位开发者制作。<br>
如果 NoLockQS 保护了你的手机，请我喝杯咖啡让它继续前进。

[![在 Patreon 上支持我](https://img.shields.io/badge/Support_me_on_Patreon-FF424D?style=for-the-badge&logo=patreon&logoColor=white)](https://www.patreon.com/c/Dossary)
[![在 Ko-fi 上支持我](https://img.shields.io/badge/Support_me_on_Ko--fi-72A4F2?style=for-the-badge&logo=kofi&logoColor=white)](https://ko-fi.com/Q8G429G7HX)

<a href="https://github.com/2B-4G10"><img src="app/src/main/res/drawable-nodpi/developer_logo.png" width="56" alt="2B-4G10"></a>

© 2026 Faisal AlDossary · [专有许可证](LICENSE)：可免费使用，不得再分发或修改。<br>
**沙特制造 🇸🇦**

</div>
