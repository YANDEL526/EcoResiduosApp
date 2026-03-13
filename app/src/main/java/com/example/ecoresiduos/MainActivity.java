package com.example.ecoresiduos;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Spinner spinnerTipo;
    EditText etCantidad, etFecha;
    Button btnGuardar, btnVerRegistros;

    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerTipo = findViewById(R.id.spinnerTipo);
        etCantidad = findViewById(R.id.etCantidad);
        etFecha = findViewById(R.id.etFecha);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnVerRegistros = findViewById(R.id.btnVerRegistros);

        dbHelper = new DatabaseHelper(this);

        // Opciones del spinner
        String[] tipos = {"Orgánico", "Plástico", "Papel", "Vidrio", "Metal"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, tipos);

        spinnerTipo.setAdapter(adapter);

        // BOTON GUARDAR
        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String tipo = spinnerTipo.getSelectedItem().toString();
                String cantidad = etCantidad.getText().toString();
                String fecha = etFecha.getText().toString();

                SQLiteDatabase db = dbHelper.getWritableDatabase();

                ContentValues values = new ContentValues();
                values.put("tipo", tipo);
                values.put("cantidad", cantidad);
                values.put("fecha", fecha);

                db.insert("residuos", null, values);

                Toast.makeText(MainActivity.this,
                        "Registro guardado correctamente",
                        Toast.LENGTH_SHORT).show();

                etCantidad.setText("");
                etFecha.setText("");
            }
        });

        // BOTON VER REGISTROS
        btnVerRegistros.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, ListaResiduosActivity.class);
                startActivity(intent);
            }
        });
    }
}
