<div dir="rtl">

<p align="center">
  <b>العربية</b> · <a href="README.md">English</a> · <a href="README.zh-CN.md">简体中文</a>
</p>

<div align="center">

<img src=".github/assets/banner.png" width="100%" alt="NoLockQS">

# مشروع NoLockQS 🔐🚫

**الهاتف المقفل يجب أن يبقى مقفلًا.**<br>
يخفي NoLockQS الإعدادات السريعة وقائمة التشغيل على شاشة القفل، ويخبرك حين يحاول أحدهم الوصول إليها. 🕵️

[![أحدث إصدار](https://img.shields.io/badge/release-v2.19-DD0E1C)](https://github.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/releases/latest)
[![التنزيلات](https://img.shields.io/badge/downloads-2.5k-2EA043?logo=github&logoColor=white)](https://github.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/releases)
[![ما الجديد](https://img.shields.io/badge/what's%20new-changelog-6650A4)](https://2b-4g10.github.io/NoLockQS/)
[![Android 15 فأحدث](https://img.shields.io/badge/Android-15%2B-3E5C7B?logo=android&logoColor=white)](#-المتطلبات)
[![اللغات](https://img.shields.io/badge/languages-EN%20%C2%B7%20AR%20%C2%B7%20ZH-3E5C7B)](#-ما-الذي-تحصل-عليه)
[![الترخيص](https://img.shields.io/badge/license-Proprietary-3E5C7B)](LICENSE)
<br>
[![Android بصلاحيات الروت](https://img.shields.io/badge/Rooted-Android-00AF9C?logo=magisk&logoColor=white)](#-المتطلبات)
[![وحدة Xposed](https://img.shields.io/badge/Xposed-Vector%20%C2%B7%20LSPosed-6650A4)](#-التثبيت)
[![مُختبر على Android 17](https://img.shields.io/badge/tested-Android%2015%20%C2%B7%2016%20%C2%B7%2017-3DDC84?logo=android&logoColor=white)](#-أنظمة-rom-أخرى)
[![Pixel](https://img.shields.io/badge/Pixel-ready-4285F4?logo=google&logoColor=white)](#-أنظمة-rom-أخرى)
[![Kotlin](https://img.shields.io/badge/Kotlin-100%25-7F52FF?logo=kotlin&logoColor=white)](app/src/main/java)
[![الخصوصية](https://img.shields.io/badge/privacy-no%20internet%20%C2%B7%20no%20tracking-2E7D32)](#-ما-الذي-تحصل-عليه)

<img src=".github/assets/screenshots/home-dark.png" width="200" alt="الشاشة الرئيسية، الوضع الداكن">&nbsp;
<img src=".github/assets/screenshots/history-dark.png" width="200" alt="المحاولات المحظورة، لكل منها أيقونتها الخاصة">&nbsp;
<img src=".github/assets/screenshots/home-light.png" width="200" alt="الشاشة الرئيسية، الوضع الفاتح">&nbsp;
<img src=".github/assets/screenshots/history-ar.png" width="200" alt="العربية، من اليمين إلى اليسار">

</div>

## 🤔 لماذا

يخطف اللصوص الهاتف المقفل ويتجهون مباشرة إلى لوحة السحب للأسفل: تشغيل وضع الطيران، وإيقاف البيانات، وإطفاء الهاتف، ثم يختفون. يغلق NoLockQS هذه الأبواب ما دام الهاتف مقفلًا، ويترك كل ما عداها على حاله.

## ✨ ما الذي تحصل عليه

| | |
|---|---|
| 🧱 **لا إعدادات سريعة أثناء القفل** | لا مربعات ولا مفاتيح تبديل، ولا تستطيع التطبيقات فتحها أيضًا. وتبقى الإشعارات قابلة للفتح والتوسيع. |
| ⏻ **لا قائمة تشغيل أثناء القفل** | لا يمكن إطفاء الهاتف أو إعادة تشغيله من شاشة القفل. |
| 🎚️ **القرار لك** | شغّل كل حماية أو أوقفها بضغطة واحدة، وكذلك التنبيهات. |
| ⚡ **فتح فوري** | يعود كل شيء لحظة فتح القفل، ويُقفل من جديد بالسرعة نفسها. |
| 🔔 **تنبيهات وسجل** | اطّلع على كل محاولة محظورة لقائمة التشغيل أو طلب للإعدادات السريعة وكل فتح فاشل مع وقتها (السحب العادي للأسفل يعرض الإشعارات فقط ولا يُسجَّل). ينتظر التنبيه الصامت حتى تفتح *أنت* القفل، فلا يُنبَّه اللص أبدًا. |
| 🕵️ **ومحاولات الفتح الفاشلة أيضًا** | رمز PIN خاطئ 🔢، أو نمط، أو كلمة مرور 🔑، أو بصمة 👆، أو وجه 🙂، ولكل منها أيقونة ملوّنة خاصة. لا يُحفظ إلا الوقت والنوع، ولا يُحفظ أبدًا ما أُدخل. |
| 🫧 **تصميم زجاجي** | بطاقات زجاجية شبه شفافة فوق ألوان ناعمة متوهجة. ✨ |
| 🌓 **فاتح أو داكن أو مثل الجهاز** | بضغطة واحدة، ويُطبَّق فورًا. |
| 🌍 **English · العربية · 简体中文** | عربية كاملة من اليمين إلى اليسار، إضافة إلى الصينية المبسطة. |
| 🩺 **تشخيص بضغطة واحدة** | تقرير جاهز للمشاركة حين يحدث خلل. |
| 🐞 **تقارير الأعطال** | إن واجه NoLockQS خطأً، تفتح ضغطة واحدة بلاغًا في GitHub مُعبّأً لتراجعه وترسله. والعطل نفسه من الجميع يُجمَع في بلاغ واحد. |
| 🛟 **الوضع الآمن** | إذا ظلت واجهة النظام أو الهاتف يعيدان التشغيل، يتنحّى NoLockQS من تلقاء نفسه، قبل خطوات الإنقاذ في أندرويد بوقت طويل. [كيف يعمل](#-آمن-من-الأساس) |
| 🆕 **جاهز لتحديث Android 17 QPR2** | تبقى الإعدادات السريعة محظورة على أحدث إصدارات Pixel، التي تفتحها من مسار جديد. |
| 🔒 **خصوصية** | لا إذن بالوصول إلى الإنترنت، ولا تتبع. كل شيء يبقى على هاتفك. |

## 📋 المتطلبات

- 📱 هاتف بصلاحيات الروت يعمل بنظام Android 15 أو أحدث (مُختبر على Android 15-17، بما في ذلك تحديث Android 17 QPR2): هاتف Pixel، أو ROM بواجهة نظام (System UI) قريبة من الأصلية (AOSP)
- 🚀 Vector 2.2 أو أحدث

> **❗ مهم**
>
> يحتاج **Android 17** إلى Magisk 31.0 أو أحدث، وإصدار canary من Vector (3112 أو أحدث). لا يحمّل Magisk 30.7 ولا Vector 2.2 المستقر الوحدات على Android 17.

### 🧩 أنظمة ROM أخرى

يعمل NoLockQS على واجهة النظام الأصلية (AOSP)، لذا كلما كان الـ ROM أقرب إلى الأصل، كانت النتيجة أفضل.

| الحالة | أنظمة ROM | ملاحظات |
|:---:|---|---|
| ✅<br>**مُختبر** | ![Pixel](https://img.shields.io/badge/Pixel-4285F4?style=for-the-badge&logo=google&logoColor=white) | هاتف Pixel على Android 17 (QPR2)، ومحاكيات Android 15 و16 و17 |
| 🟡<br>**يُفترض أن يعمل** | ![LineageOS](https://img.shields.io/badge/LineageOS-167C80?style=for-the-badge&logo=lineageos&logoColor=white) ![crDroid](https://img.shields.io/badge/crDroid-3DDC84?style=for-the-badge&logo=android&logoColor=white) ![Evolution X](https://img.shields.io/badge/Evolution_X-8E24AA?style=for-the-badge&logo=android&logoColor=white) ![أنظمة AOSP أخرى](https://img.shields.io/badge/Other_AOSP_ROMs-5F6368?style=for-the-badge&logo=android&logoColor=white) | شيفرة واجهة النظام نفسها الموجودة في Android الأصلي، ولم يُختبر بعد على جهاز حقيقي |
| ❌<br>**غير مدعوم** | ![Samsung One UI](https://img.shields.io/badge/Samsung_One_UI-1428A0?style=for-the-badge&logo=samsung&logoColor=white) ![Xiaomi HyperOS / MIUI](https://img.shields.io/badge/Xiaomi_HyperOS_%2F_MIUI-FF6900?style=for-the-badge&logo=xiaomi&logoColor=white) ![OPPO ColorOS](https://img.shields.io/badge/OPPO_ColorOS-2D683D?style=for-the-badge&logo=oppo&logoColor=white) ![OnePlus OxygenOS](https://img.shields.io/badge/OnePlus_OxygenOS-F5010C?style=for-the-badge&logo=oneplus&logoColor=white) ![vivo OriginOS](https://img.shields.io/badge/vivo_OriginOS-415FFF?style=for-the-badge&logo=vivo&logoColor=white) | تستبدل لوحة الإعدادات السريعة بلوحتها الخاصة، والأرجح أن NoLockQS لا يصل إليها |

لا تستخدم Pixel؟ اقفل الهاتف وجرّب السحب للأسفل. إن فُتحت اللوحة، فأرسل **تقرير التشخيص**.

## 🚀 التثبيت

1. نزّل ملف APK من [أحدث إصدار](https://github.com/Xposed-Modules-Repo/io.github.i2B4G10.NoLockQS/releases/latest) وثبّته.
2. افتح Vector، وفعّل **NoLockQS**، وحدّد النطاق الذي يطلبه: **واجهة النظام** (System UI) و**إطار النظام** (System Framework).
3. أعد التشغيل. سيعرض التطبيق **الوحدة مفعّلة** وتكون الحماية قيد العمل. وإن ظهرت **النطاق غير مكتمل**، فاضغط على البطاقة لإضافة ما ينقص.
4. اسمح بالإشعارات حين يطلبها التطبيق، لتصلك التنبيهات.

> **💡 نصيحة**
>
> هناك ما لا يعمل؟ راجع [المساعدة والدعم](#-المساعدة-والدعم).

## 🛟 آمن من الأساس

لا يمكن لـ NoLockQS أن يُوقع هاتفك في حلقة إعادة تشغيل:

- **أخطاؤه لا توقف واجهة النظام ولا إطار النظام أبدًا.** إذا تعثّر كود NoLockQS، يعود كل تعديل إلى سلوك أندرويد الأصلي، ويُحفظ الخطأ لتقرير الأعطال.
- **الوضع الآمن.** إذا أُعيد تشغيل واجهة النظام 3 مرات متتالية بعد بدئها بقليل، أو إطار النظام (أي الهاتف كله) مرتين، يبتعد NoLockQS عنه ويبدأ الهاتف كأنه غير مثبّت. ومهما كان السبب، يتوقف قبل خطوات الإنقاذ في أندرويد بوقت كافٍ، وهي خطوات قد تنتهي بطلب إعادة ضبط المصنع. يعرض التطبيق ذلك تحت **تقارير الأعطال**؛ حدّث NoLockQS أو أعد تثبيته لتعود الحماية.
- **تفويت عند الإقلاع.** قد يبدأ Vector واجهة النظام قبل لحظة من قدرته على تحميل الوحدات. يفحص NoLockQS واجهة النظام بعد كل إقلاع بقليل، ويعيد تشغيلها مرة واحدة إن بدأت من دونه، فتعود حماية شاشة القفل خلال نصف دقيقة تقريبًا.
- **ما زالت المشكلة قائمة؟** شغّل الهاتف في الوضع الآمن لأندرويد (اضغط مطولًا على **خفض الصوت** أثناء الإقلاع) لتعطيل كل وحدات Magisk ومنها Vector، ثم عطّل NoLockQS في Vector. وعبر adb، يوقف الأمر `adb shell su -c 'setprop persist.sys.nolockqs.enabled false'` كل أشكال الحماية فورًا.

## 🆘 المساعدة والدعم

| | |
|---|---|
| 🩺 **هناك ما لا يعمل؟** | افتح التطبيق، واضغط **استكشاف الأخطاء ← تقرير التشخيص**، وأرفقه مع [بلاغ جديد](https://github.com/2B-4G10/NoLockQS/issues/new). اذكر ما فعلته وما حدث. |
| 🐞 **تعطّل NoLockQS؟** | افتح **استكشاف الأخطاء ← تقارير الأعطال** واضغط **أبلغ في GitHub**. يُعبّأ البلاغ نيابةً عنك، ولا يغادر هاتفك شيء حتى ترسله بنفسك. |
| 🔓 **ما زالت الإعدادات السريعة تُفتح؟** | أخبرنا بهاتفك ونظام الـ ROM وإصدار أندرويد في [بلاغ جديد](https://github.com/2B-4G10/NoLockQS/issues/new)، مع تقرير التشخيص. ثغرات التجاوز تُصلَح أولًا. |
| 🆕 **ما الذي تغيّر؟** | ملاحظات كل إصدار في صفحة [ما الجديد](https://2b-4g10.github.io/NoLockQS/). |
| 🔔 **تابع الإصدارات الجديدة** | ⭐ أضف نجمة لهذا المستودع، أو اضغط **Watch ← Custom ← Releases**. ومتجر الوحدات في Vector يعرض كل تحديث أيضًا. |

## 📜 الترخيص

© 2026 Faisal AlDossary. جميع الحقوق محفوظة.

NoLockQS برنامج مملوك: يحق لك تثبيته واستخدامه على أجهزتك الخاصة، لكن لا يحق لك إعادة توزيعه أو تعديله أو إعادة تحزيمه. راجع [الترخيص](LICENSE) للاطلاع على الشروط كاملة.

<div align="center">

## ❤️ ادعم NoLockQS

NoLockQS مجاني، بلا إعلانات ولا تتبع، ويصنعه مطوّر واحد.<br>
إن كان يحمي هاتفك، يمكنك دعم عمله على [Patreon](https://www.patreon.com/c/Dossary) أو [Ko-fi](https://ko-fi.com/Q8G429G7HX). والنجمة ⭐ تساعد أيضًا!

[![ادعمني على Patreon](https://img.shields.io/badge/Support_me_on_Patreon-FF424D?style=for-the-badge&logo=patreon&logoColor=white)](https://www.patreon.com/c/Dossary)
[![ادعمني على Ko-fi](https://img.shields.io/badge/Support_me_on_Ko--fi-72A4F2?style=for-the-badge&logo=kofi&logoColor=white)](https://ko-fi.com/Q8G429G7HX)

<a href="https://github.com/2B-4G10"><img src="app/src/main/res/drawable-nodpi/developer_logo.png" width="64" alt="2B-4G10"></a>

**صُنع في السعودية 🇸🇦**

</div>

</div>
