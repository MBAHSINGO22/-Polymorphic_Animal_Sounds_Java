
# 🐾 Polymorphic Animal Sounds Java

Demonstrasi Polimorfisme dan Abstraksi untuk Simulasi Suara Hewan di Java.

## 📖 Deskripsi Proyek

Proyek pembelajaran Java yang mendemonstrasikan penggunaan **kelas abstrak** dan **polimorfisme** untuk mengelola perilaku hewan melalui metode suara yang berbeda untuk setiap jenis hewan.

Proyek ini berfokus pada:

- 📊 **Hewan.java**: Kelas abstrak sebagai induk yang mendefinisikan metode abstrak `suara()` yang harus diimplementasikan oleh kelas turunan.
- 🔍 **Anjing.java**: Kelas turunan dari Hewan yang mengimplementasikan metode `suara()` untuk menghasilkan suara `"gug gug"`.
- 🔍 **Kucing.java**: Kelas turunan dari Hewan yang mengimplementasikan metode `suara()` untuk menghasilkan suara `"meong-meong"`.
- 🔍 **Bebek.java**: Kelas turunan dari Hewan yang mengimplementasikan metode `suara()` untuk menghasilkan suara `"kwek-kwek"`.
- 🔍 **Harimau.java**: Kelas turunan dari Hewan yang mengimplementasikan metode `suara()` untuk menghasilkan suara `"Rawrr"`.
- 🛠️ **MainHewan.java**: Kelas utama untuk menguji sistem dengan membuat objek dari berbagai kelas hewan, menyimpannya dalam referensi bertipe `Hewan`, dan memanggil metode `suara()` secara polimorfik.

🎓 Cocok untuk pemula yang ingin mempelajari konsep **abstraksi**, **polimorfisme**, dan **pewarisan** dalam pemrograman berorientasi objek di Java.

---

## 🧠 Teknologi

- Java ☕

---

## 📂 Struktur File

```
Polymorphic_Animal_Sounds_Java/
├── src/Modul_9/
├── MainHewan.java          # 🛠️ Kelas utama untuk pengujian
├── Hewan.java              # 📊 Kelas abstrak induk
├── Anjing.java             # 🔍 Kelas turunan untuk anjing
├── Kucing.java             # 🔍 Kelas turunan untuk kucing
├── Bebek.java              # 🔍 Kelas turunan untuk bebek
├── Harimau.java            # 🔍 Kelas turunan untuk harimau
```
---

## 🟢 Catatan

- Program menggunakan **polimorfisme** dengan menyimpan objek dari kelas turunan (`Anjing`, `Kucing`, `Bebek`, `Harimau`) dalam referensi bertipe `Hewan` dan memanggil metode `suara()` secara dinamis.
- `Hewan` adalah kelas abstrak, sehingga **tidak dapat diinstansiasi langsung** dan **memaksa kelas turunan mengimplementasikan** metode `suara()`.

---

## 📈 Contoh Output

```
gug gug
meong-meong
kwek-kwek
Rawrr
```

---

## 👨‍💻 Pengembang

**MBAHSINGO22**  
🔗 [GitHub](https://github.com/MBAHSINGO22)
