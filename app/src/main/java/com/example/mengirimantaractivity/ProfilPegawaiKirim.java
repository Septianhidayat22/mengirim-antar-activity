package com.example.mengirimantaractivity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;

public class ProfilPegawaiKirim extends AppCompatActivity {
    EditText edNamaPegawai,edAlamat,edUmur;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil_pegawai_kirim);
        edNamaPegawai = findViewById(R.id.edNamaPegawai);
        edAlamat = findViewById(R.id.edAlamat);
        edUmur = findViewById(R.id.edUmur);

        Intent x = getIntent();
        String vNama = x.getStringExtra("nama");
        String vAlamat = x.getStringExtra("alamat");
        float vUmur = x.getFloatExtra("umur",0);
        edNamaPegawai.setText(vNama);
        edAlamat.setText(vAlamat);
        edUmur.setText(""+vUmur);
    }
}