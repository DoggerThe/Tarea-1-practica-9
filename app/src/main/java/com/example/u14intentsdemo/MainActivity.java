package com.example.u14intentsdemo;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
public class MainActivity extends AppCompatActivity {
    private EditText etNombre, etEdad, etCorreo;
    private Button btnDetalle, btnWeb;
    private static final String STATE_NOMBRE = "STATE_NOMBRE";
    private static final String STATE_EDAD = "STATE_EDAD";
    private static final String STATE_CORREO = "STATE_CORREO";
    public static final String EXTRA_NOMBRE = "EXTRA_NOMBRE";
    public static final String EXTRA_EDAD = "EXTRA_EDAD";
    public static final String EXTRA_CORREO = "EXTRA_CORREO";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
// Referencias a los controles
        etNombre = findViewById(R.id.etNombre);
        etEdad = findViewById(R.id.etEdad);
        etCorreo = findViewById(R.id.etCorreo);
        btnDetalle = findViewById(R.id.btnDetalle);
        btnWeb = findViewById(R.id.btnWeb);
// Restaurar datos si la actividad se recrea (rotación, etc.)
        if (savedInstanceState != null) {
            etNombre.setText(savedInstanceState.getString(STATE_NOMBRE, ""));
            etEdad.setText(savedInstanceState.getString(STATE_EDAD, ""));
            etCorreo.setText(savedInstanceState.getString(STATE_CORREO, ""));
        }
// Botón para pasar a DetailActivity
        btnDetalle.setOnClickListener(v-> {
            String nombre = etNombre.getText().toString().trim();
            String edadStr = etEdad.getText().toString().trim();
            String correo = etCorreo.getText().toString().trim();
            if (nombre.isEmpty() || edadStr.isEmpty() || correo.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }
            int edad;
            try {
                edad = Integer.parseInt(edadStr);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Edad inválida", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent i = new Intent(this, DetailActivity.class);
            i.putExtra(EXTRA_NOMBRE, nombre);
            i.putExtra(EXTRA_EDAD, edad);
            i.putExtra(EXTRA_CORREO, correo);
            startActivity(i);
        });
// Botón para abrir web UG (Intent implícito)
        btnWeb.setOnClickListener(v-> {
            Uri uri = Uri.parse("https://www.ug.edu.ec");
            Intent intent = new Intent(Intent.ACTION_VIEW, uri);
            startActivity(intent);
        });
    }
    // Guardar estado temporal
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(STATE_NOMBRE, etNombre.getText().toString());
        outState.putString(STATE_EDAD, etEdad.getText().toString());
        outState.putString(STATE_CORREO, etCorreo.getText().toString());
    }
    // Restaurar estado
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        etNombre.setText(savedInstanceState.getString(STATE_NOMBRE, ""));
        etEdad.setText(savedInstanceState.getString(STATE_EDAD, ""));
        etCorreo.setText(savedInstanceState.getString(STATE_CORREO, ""));
    }
}