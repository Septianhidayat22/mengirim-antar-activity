package com.example.mengirimantaractivity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {
    EditText edNamaPegawai,edAlamat,edUmur;
    Button btnKirim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        edNamaPegawai = findViewById(R.id.edNamaPegawai);
        btnKirim = findViewById(R.id.btnKirim);
        edUmur = findViewById(R.id.edUmur);
        edAlamat = findViewById(R.id.edAlamat);

        btnKirim.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent x = new Intent(MainActivity.this, ProfilPegawaiKirim.class);
                x.putExtra("nama", edNamaPegawai.getText().toString());
                x.putExtra("alamat", edAlamat.getText().toString());
                x.putExtra("umur", Float.parseFloat(edUmur.getText().toString()));
                startActivity(x);
            }
        });

    }
}