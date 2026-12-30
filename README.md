<p align="center">
  <a href="https://github.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/blob/main/README.ar.md">العربية</a> · <b>English</b> · <a href="https://github.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/blob/main/README.zh-CN.md">简体中文</a>
</p>

<div align="center">

<img src="https://raw.githubusercontent.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/main/.github/assets/banner.png" width="100%" alt="NoLockQS: a locked phone should stay locked">

[![Download APK](https://img.shields.io/badge/Download_APK-DD0E1C?style=for-the-badge&logo=android&logoColor=white)](https://github.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/releases/latest)
[![What's new](https://img.shields.io/badge/What's_new-6650A4?style=for-the-badge)](https://2b-4g10.github.io/NoLockQS/)

[![Latest release](https://img.shields.io/badge/release-v3.1-DD0E1C)](https://github.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/releases/latest)
[![Downloads](https://img.shields.io/badge/downloads-3k-2EA043?logo=github&logoColor=white)](https://github.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/releases)
[![Android 15+](https://img.shields.io/badge/Android-15%20%C2%B7%2016%20%C2%B7%2017-3DDC84?logo=android&logoColor=white)](#-get-started)
[![Private](https://img.shields.io/badge/privacy-no%20internet%20%C2%B7%20no%20tracking-2E7D32)](#-features)
[![License](https://img.shields.io/badge/license-Proprietary-3E5C7B)](https://github.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/blob/main/LICENSE)

</div>

<br>

> [!CAUTION]
> **Thieves grab a locked phone and go straight for the pull-down:** airplane mode on, power off, gone. NoLockQS shuts those doors while the phone is locked and leaves everything else alone.

## 🔐 Before and after

<p align="center">
  <img src="https://raw.githubusercontent.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/main/.github/assets/before-after.png" width="100%" alt="Left: the pull-down opens on the lock screen, airplane mode and the power button within reach. Right: with NoLockQS the pull-down stays shut and notifications still show.">
</p>

<table>
<tr>
<td width="50%" valign="top">

### ❌ Without NoLockQS

Anyone holding your locked phone can pull down Quick Settings, turn on airplane mode or hold the power button, and your phone drops off the map.

</td>
<td width="50%" valign="top">

### ✅ With NoLockQS

The pull-down stays shut, the power menu won't open and apps can't open the panel either. Notifications still show, and it all comes back the moment you unlock.

</td>
</tr>
</table>

<p align="center">
  🔒 <b>Locked</b> &nbsp;➜&nbsp; 🚫 <b>Pull-down blocked</b> &nbsp;➜&nbsp; 🔔 <b>Attempt logged</b> &nbsp;➜&nbsp; 🔓 <b>You unlock and see it</b>
</p>

## ✨ Features

<table>
<tr>
<td width="50%" valign="top">

#### 🧱 No Quick Settings when locked
No tiles, and apps can't open them either. Notifications still work.

</td>
<td width="50%" valign="top">

#### ⏻ No power menu when locked
The phone can't be switched off or restarted from the lock screen.

</td>
</tr>
<tr>
<td valign="top">

#### 🔔 Silent alerts and history
Blocked attempts and failed unlocks (PIN, pattern, password, fingerprint, face), shown once *you* unlock. Only the time and kind are saved.

</td>
<td valign="top">

#### 📸 Intruder photo <sub>opt-in</sub>
After a failed unlock, the front camera silently takes a photo, named with the date and time, kept in the history on your phone. View, save or delete it.

</td>
</tr>
<tr>
<td valign="top">

#### ⚡ Instant
Everything's back the moment you unlock.

</td>
<td valign="top">

#### 🛟 Safe mode
If System UI keeps restarting, NoLockQS steps aside by itself.

</td>
</tr>
<tr>
<td valign="top">

#### 🌓 Light, dark or system
In English, العربية and 简体中文.

</td>
<td valign="top">

#### 🔒 Private
No internet permission, no tracking.

</td>
</tr>
</table>

## 📱 Take a look

<p align="center">
  <img src="https://raw.githubusercontent.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/main/.github/assets/showcase.png" width="100%" alt="NoLockQS in light and dark, the blocked attempts history, and Arabic right to left">
</p>

## 🚀 Get started

> [!NOTE]
> **You need** a rooted phone on **Android 15 or newer** (a Pixel, or a ROM with near-stock System UI) and **Vector 2.2+**.

1. 📦 Install the APK from the [latest release](https://github.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/releases/latest).
2. 🧩 In Vector, enable **NoLockQS** with the scope **System UI** and **System Framework**.
3. 🔄 Reboot. The app shows **Module active**.
4. 🔔 Allow notifications so the alerts can reach you.

> [!IMPORTANT]
> **Android 17** needs Magisk 31.0+ and a Vector canary (3112 or newer).

<details>
<summary>🧩 <b>Other ROMs</b></summary>

| | ROMs |
|:---:|---|
| ✅ Tested | Pixel on Android 17 (QPR2); Android 15, 16 and 17 emulators |
| 🟡 Should work | LineageOS, crDroid, Evolution X and other AOSP-based ROMs |
| ❌ Not supported | Samsung One UI, Xiaomi HyperOS / MIUI, OPPO ColorOS, OnePlus OxygenOS, vivo OriginOS |

Not on a Pixel? Lock the phone and try the pull-down. If it opens, send the **Diagnostics report**.

</details>

<details>
<summary>🛟 <b>Safe by design</b></summary>

- NoLockQS's own errors never take System UI or the phone down: each hook falls back to Android's behaviour and keeps the error for a crash report.
- If System UI restarts 3 times in a row (or the whole phone 2 times), NoLockQS stays out of it until you update or reinstall it, well before Android's rescue steps.
- If Vector starts System UI too early at boot, NoLockQS restarts System UI once so the lock screen is protected again.
- Still stuck? Boot into Android's safe mode (hold **Volume down**) and disable NoLockQS in Vector, or run `adb shell su -c 'setprop persist.sys.nolockqs.enabled false'`.

</details>

## 🆘 Help

| | |
|:---:|---|
| 🩺 | **Something's wrong?** In the app, tap **Diagnostics report → Create** and attach it to a [new issue](https://github.com/2B-4G10/NoLockQS/issues/new?template=problem_report.yml) with your phone, ROM and Android build. |
| 🐞 | **It crashed?** Tap **Report on GitHub** on the crash card. Nothing leaves your phone until you send it. |
| 🔔 | **Updates:** see [What's new](https://2b-4g10.github.io/NoLockQS/), or ⭐ star and **Watch → Releases**. |

<br>

<div align="center">

## ❤️ Support

Free, with no ads and no tracking, made by one developer.<br>
If NoLockQS keeps your phone safe, a coffee keeps it going.

[![Support me on Patreon](https://img.shields.io/badge/Support_me_on_Patreon-FF424D?style=for-the-badge&logo=patreon&logoColor=white)](https://www.patreon.com/c/Dossary)
[![Support me on Ko-fi](https://img.shields.io/badge/Support_me_on_Ko--fi-72A4F2?style=for-the-badge&logo=kofi&logoColor=white)](https://ko-fi.com/Q8G429G7HX)

<a href="https://github.com/2B-4G10"><img src="https://raw.githubusercontent.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/main/app/src/main/res/drawable-nodpi/developer_logo.png" width="56" alt="2B-4G10"></a>

© 2026 Faisal AlDossary · [Proprietary license](https://github.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/blob/main/LICENSE): free to use, not to redistribute or modify.<br>
**Made in Saudi 🇸🇦**

</div>
