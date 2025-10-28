package com.kukuh.post4

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var db: DatabaseWarga
    private lateinit var adapter: WargaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi database
        db = DatabaseWarga.getDatabase(this)

        // Referensi komponen di XML
        val etNama = findViewById<EditText>(R.id.etNama)
        val etNik = findViewById<EditText>(R.id.etNIK)
        val etKabupaten = findViewById<EditText>(R.id.etKabupaten)
        val etKecamatan = findViewById<EditText>(R.id.etKecamatan)
        val etDesa = findViewById<EditText>(R.id.etDesa)
        val etRT = findViewById<EditText>(R.id.etRT)
        val etRW = findViewById<EditText>(R.id.etRW)
        val rbLaki = findViewById<RadioButton>(R.id.rbLaki)
        val rbPerempuan = findViewById<RadioButton>(R.id.rbPerempuan)
        val spStatus = findViewById<Spinner>(R.id.spStatus)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)
        val btnReset = findViewById<Button>(R.id.btnReset)
        val recyclerView = findViewById<RecyclerView>(R.id.rvWarga)

        // Setup Spinner (status pernikahan)
        val statusList = arrayOf("Belum Menikah", "Menikah", "Cerai")
        spStatus.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, statusList)

        // Setup RecyclerView
        // Setup RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)

        AppExecutor.runOnDiskIO {
            val data = db.wargaDao().getAllWarga()
            runOnUiThread {
                adapter = WargaAdapter(data)
                recyclerView.adapter = adapter
            }
        }


        // Tombol SIMPAN
        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString()
            val nik = etNik.text.toString()
            val kabupaten = etKabupaten.text.toString()
            val kecamatan = etKecamatan.text.toString()
            val desa = etDesa.text.toString()
            val rt = etRT.text.toString()
            val rw = etRW.text.toString()
            val gender = if (rbLaki.isChecked) "Laki-laki" else if (rbPerempuan.isChecked) "Perempuan" else ""
            val status = spStatus.selectedItem.toString()

            if (nama.isNotEmpty() && nik.isNotEmpty()) {
                val warga = Warga(
                    nama = nama,
                    nik = nik,
                    kabupaten = kabupaten,
                    kecamatan = kecamatan,
                    desa = desa,
                    rt = rt,
                    rw = rw,
                    gender = gender,
                    status = status
                )
                AppExecutor.runOnDiskIO {
                    db.wargaDao().insertWarga(warga)

                    runOnUiThread {
                        Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
                        adapter.updateData(db.wargaDao().getAllWarga())
                        resetForm(etNama, etNik, etKabupaten, etKecamatan, etDesa, etRT, etRW, rbLaki, rbPerempuan, spStatus)
                    }
                }

                // Update tampilan list
                adapter.updateData(db.wargaDao().getAllWarga())
                resetForm(etNama, etNik, etKabupaten, etKecamatan, etDesa, etRT, etRW, rbLaki, rbPerempuan, spStatus)
            } else {
                Toast.makeText(this, "Nama dan NIK wajib diisi!", Toast.LENGTH_SHORT).show()
            }
        }

        // Tombol RESET
        btnReset.setOnClickListener {
            AppExecutor.runOnDiskIO {
                db.wargaDao().deleteAllWarga() // Hapus semua data dari tabel warga

                runOnUiThread {
                    adapter.updateData(db.wargaDao().getAllWarga())
                    Toast.makeText(this, "Semua data berhasil dihapus!", Toast.LENGTH_SHORT).show()
                    resetForm(
                        etNama, etNik, etKabupaten, etKecamatan, etDesa,
                        etRT, etRW, rbLaki, rbPerempuan, spStatus
                    )
                }
            }
        }

    }

    private fun resetForm(
        etNama: EditText,
        etNik: EditText,
        etKabupaten: EditText,
        etKecamatan: EditText,
        etDesa: EditText,
        etRT: EditText,
        etRW: EditText,
        rbLaki: RadioButton,
        rbPerempuan: RadioButton,
        spStatus: Spinner
    ) {
        etNama.text.clear()
        etNik.text.clear()
        etKabupaten.text.clear()
        etKecamatan.text.clear()
        etDesa.text.clear()
        etRT.text.clear()
        etRW.text.clear()
        rbLaki.isChecked = false
        rbPerempuan.isChecked = false
        spStatus.setSelection(0)
    }
}
