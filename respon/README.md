method insert(), yang memanggil method rekursif insertRec(). Pada method ini, data baru akan ditempatkan di posisi yang sesuai berdasarkan aturan BST: jika nilai lebih kecil dari node saat ini maka ditempatkan di subtree kiri, dan jika lebih besar ditempatkan di subtree kanan.

Untuk menampilkan isi tree, dapat menggunakan method inOrderRec() yang melakukan traversal secara in-order. Dengan urutan kunjungan node kiri → node saat ini → node kanan, data yang ditampilkan akan terurut berdasarkan nilai.

searchTerbesar() yang berfungsi menemukan bunga dengan nilai terbesar. Pencarian ini dilakukan dengan cara menelusuri subtree paling kanan dari root, karena dalam BST node paling kanan adalah node dengan nilai terbesar. Proses pencariannya dijalankan melalui method rekursif searchRec().

method genap() yang digunakan untuk mencari nilai genap dari hasil yang ditampilkan. Metode ini menggunakan traversal in-order untuk menjelajahi tree, kemudian mengecek apakah nilai suatu node merupakan bilangan puluhan genap dengan rumus root.nilai / 10 % 2 == 0. Apabila kondisi terpenuhi, nama dan nilai bunga tersebut ditampilkan dalam satu baris. Method display() berfungsi sebagai pemanggil utama untuk menampilkan daftar bunga bernilai genap.

method searchbyNama() yang digunakan untuk mencari bunga berdasarkan nama. Proses pencariannya dilakukan dengan traversal ke seluruh node baik ke kiri maupun kanan, agar pencarian berdasarkan nama tetap dapat dilakukan meskipun nilai-nilai bunga tidak berkaitan dengan urutan penyimpanan. Bila nama yang dicari ditemukan, program akan menampilkan pesan bahwa bunga tersebut merupakan bunga yang dicari.
