package com.example.perpustakaan_kita_list

import androidx.annotation.DrawableRes

data class Visitor(
    val id: Int,
    val nama: String,
    val gender: String,
    val email: String,
    val jabatan: String,
    val nomorAnggota: String,
    val tanggalBergabung: String,
    @DrawableRes val photoResId: Int
)

fun getVisitorList(): List<Visitor> {
    return listOf(
        Visitor(
            id = 1,
            nama = "Aditya Pratama",
            gender = "Laki-laki",
            email = "aditya.pratama@gmail.com",
            jabatan = "Staff Akademik",
            nomorAnggota = "PK001",
            tanggalBergabung = "10 Januari 2024",
            photoResId = R.drawable.aditya
        ),
        Visitor(
            id = 2,
            nama = "Amira Salma",
            gender = "Perempuan",
            email = "amira.salma@gmail.com",
            jabatan = "Mahasiswa",
            nomorAnggota = "PK002",
            tanggalBergabung = "12 Januari 2024",
            photoResId = R.drawable.amira
        ),
        Visitor(
            id = 3,
            nama = "Arfan Nugraha",
            gender = "Laki-laki",
            email = "arfan.nugraha@gmail.com",
            jabatan = "Staff Akademik",
            nomorAnggota = "PK003",
            tanggalBergabung = "15 Januari 2024",
            photoResId = R.drawable.arfan
        ),
        Visitor(
            id = 4,
            nama = "Haikal Ramadhan",
            gender = "Laki-laki",
            email = "haikal.ramadhan@gmail.com",
            jabatan = "Mahasiswa",
            nomorAnggota = "PK004",
            tanggalBergabung = "18 Januari 2024",
            photoResId = R.drawable.haikal
        ),
        Visitor(
            id = 5,
            nama = "Jeno Wicaksana",
            gender = "Laki-laki",
            email = "jeno.wicaksana@gmail.com",
            jabatan = "Mahasiswa",
            nomorAnggota = "PK005",
            tanggalBergabung = "20 Januari 2024",
            photoResId = R.drawable.jeno
        ),
        Visitor(
            id = 6,
            nama = "Karina Putri",
            gender = "Perempuan",
            email = "karina.putri@gmail.com",
            jabatan = "Mahasiswa",
            nomorAnggota = "PK006",
            tanggalBergabung = "22 Januari 2024",
            photoResId = R.drawable.karina
        ),
        Visitor(
            id = 7,
            nama = "Nara Pradana",
            gender = "Laki-laki",
            email = "nara.pradana@gmail.com",
            jabatan = "Mahasiswa",
            nomorAnggota = "PK007",
            tanggalBergabung = "24 Januari 2024",
            photoResId = R.drawable.nara
        ),
        Visitor(
            id = 8,
            nama = "Naya Salsabila",
            gender = "Perempuan",
            email = "naya.salsabila@gmail.com",
            jabatan = "Mahasiswa",
            nomorAnggota = "PK008",
            tanggalBergabung = "27 Januari 2024",
            photoResId = R.drawable.naya
        ),
        Visitor(
            id = 9,
            nama = "Tio Pradipta",
            gender = "Laki-laki",
            email = "tio.pradipta@gmail.com",
            jabatan = "Mahasiswa",
            nomorAnggota = "PK009",
            tanggalBergabung = "30 Januari 2024",
            photoResId = R.drawable.tio
        ),
        Visitor(
            id = 10,
            nama = "Yuno Baskara",
            gender = "Laki-laki",
            email = "yuno.baskara@gmail.com",
            jabatan = "Dosen",
            nomorAnggota = "PK010",
            tanggalBergabung = "02 Februari 2024",
            photoResId = R.drawable.yuno
        )
    )
}
