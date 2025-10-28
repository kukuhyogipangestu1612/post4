package com.kukuh.post4

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Delete

@Dao
interface WargaDao {

    // Menyimpan data warga baru
    @Insert
    fun insertWarga(warga: Warga)

    // Menghapus data warga
    @Query("DELETE FROM warga")
    fun deleteAllWarga()

    // Mengambil semua data warga
    @Query("SELECT * FROM warga ORDER BY id DESC")
    fun getAllWarga(): List<Warga>
}
