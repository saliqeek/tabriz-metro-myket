<div align="center">

<img src="docs/banner.webp" alt="مترو تبریز — نسخه مایکت" width="100%">

<br>

# مترو تبریز — نسخه مایکت

**نسخهٔ مخصوص فروشگاه مایکت برنامهٔ «مترو تبریز» (شناسه `ir.irdev.tabriz_metro`)**

</div>

---

این مخزن، نسخهٔ جداگانهٔ پروژه برای انتشار در **مایکت** است: کد کامل برنامه با پرچم `MYKET_STORE`، بستهٔ نصبی (APK) و فایل‌های لیستینگ.

- نسخهٔ متن‌باز پروژه: [saliqeek/tabriz-metro](https://github.com/saliqeek/tabriz-metro)
- وب‌سایت پروژه: [saliqeek/tabriz-metro-website](https://github.com/saliqeek/tabriz-metro-website) — [metrotabriz.loc.cc](https://metrotabriz.loc.cc/)

## 📥 بستهٔ نصبی

آخرین بسته در بخش [Releases](../../releases/latest) این مخزن است:

| فایل | توضیح |
| --- | --- |
| `tabriz-metro-v1.1.4+7-myket.apk` | بستهٔ universal نسخهٔ ۱.۱.۴ (versionCode 7) |
| `tabriz-metro-v1.1.4+7-myket.apk.sha256` | هش SHA-256 |

| مشخصه | مقدار |
| --- | --- |
| شناسهٔ بسته | `ir.irdev.tabriz_metro` |
| نسخه | `1.1.4+7` (versionName `1.1.4`، versionCode `7`) |
| حداقل SDK / SDK هدف | `24` (اندروید ۷ و بالاتر) / `36` |
| معماری‌ها | `arm64-v8a`، `armeabi-v7a`، `x86_64` (universal) |
| اندازه | ۶۷٬۸۹۰٬۴۳۸ بایت |
| SHA-256 | `0e0a59d43ccb97708e3e57291c299eb4b701e7fe7ac449781a665d8e59018f04` |
| امضا | `CN=Tabriz Metro, OU=Mobile, O=irdev, L=Tabriz, ST=East Azerbaijan, C=IR` |
| اثر انگشت گواهی (SHA-256) | `6dc26baf4af5b14cea4f249b81a96ea3f5ce9f4a3bd81c5863b64265bcc50c73` |

بررسی صحت فایل:

```bash
sha256sum -c tabriz-metro-v1.1.4+7-myket.apk.sha256
```

## 🛠️ ساخت

```bash
flutter pub get
flutter build apk --release --dart-define=MYKET_STORE=true
```

`MYKET_STORE=true` این تغییرها را نسبت به بیلد پیش‌فرض اعمال می‌کند:

- **صفحهٔ «درباره»**: GitHub، لینک‌های منبع و گزارش خطا پنهان می‌شوند؛ ایمیل `salitubex@gmail.com` و وب‌سایت `https://metrotabriz.loc.cc/` نمایش داده می‌شود.
- **امتیاز و اشتراک‌گذاری**: به مایکت اشاره می‌کنند (`myket://comment?id=ir.irdev.tabriz_metro`، `myket://details?id=ir.irdev.tabriz_metro`، `https://myket.ir/app/ir.irdev.tabriz_metro`).
- **به‌روزرسانی برنامه**: فقط کارت مایکت نمایش داده می‌شود؛ به‌روزرسانی از داخل برنامه انجام نمی‌شود.
- **کد کافه‌بازار**: در بیلد مایکت نیست؛ وابستگی `bazaarUpdater` و SDK و اینتنت‌های کافه‌بازار حذف می‌شوند (`android/app/src/bazaar` کنار گذاشته می‌شود و `android/app/src/myket` با استاب no-op جای آن را می‌گیرد).
- **مجوزها**: `REQUEST_INSTALL_PACKAGES` و `READ_MEDIA_*` در بیلد مایکت نیستند.

بیلد پیش‌فرض (بدون پرچم) و بیلد `--dart-define=BAZAAR_STORE=true` مانند قبل هستند.

## 🗂️ فایل‌های فروشگاه

متن لیستینگ مایکت و فهرست تصاویر در [`docs/store-files/listing-myket.md`](docs/store-files/listing-myket.md) است. آیکون و اسکرین‌شات‌ها در `docs/store-files/` هستند.

## 📄 مجوز

[MIT](LICENSE) — قلم وزیرمتن با مجوز [SIL Open Font License 1.1](assets/fonts/vazirmatn/OFL.txt)؛ داده‌های نقشه © [OpenStreetMap](https://www.openstreetmap.org/copyright).
