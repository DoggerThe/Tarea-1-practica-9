package com.example.u14intentsdemo;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
public class DetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        TextView tvSaludo = findViewById(R.id.tvSaludo);
        String nombre = getIntent().getStringExtra(MainActivity.EXTRA_NOMBRE);
        int edad = getIntent().getIntExtra(MainActivity.EXTRA_EDAD, -1);
        String correo = getIntent().getStringExtra(MainActivity.EXTRA_CORREO);
        if (nombre == null || nombre.trim().isEmpty()) {
            nombre = getString(R.string.saludo_default);
        }
        String mensaje;
        if (edad > 0 && correo != null && !correo.trim().isEmpty()) {
            mensaje = getString(R.string.saludo_completo, nombre, edad, correo);
        } else if (edad > 0) {
            mensaje = getString(R.string.saludo_edad, nombre, edad);
        } else {
            mensaje = getString(R.string.saludo_texto, nombre);
        }
        tvSaludo.setText(mensaje);
    }
}