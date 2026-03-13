package com.example.ecoresiduos;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ListaResiduosActivity extends AppCompatActivity {

    ListView listaResiduos;
    DatabaseHelper dbHelper;
    ArrayList<String> listaDatos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_residuos);

        listaResiduos = findViewById(R.id.listaResiduos);
        dbHelper = new DatabaseHelper(this);

        mostrarDatos();
    }

    private void mostrarDatos() {

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM residuos", null);

        listaDatos = new ArrayList<>();

        if (cursor.moveToFirst()) {
            do {

                String tipo = cursor.getString(1);
                String cantidad = cursor.getString(2);
                String fecha = cursor.getString(3);

                listaDatos.add("Tipo: " + tipo +
                        "\nCantidad: " + cantidad +
                        "\nFecha: " + fecha);

            } while (cursor.moveToNext());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                listaDatos
        );

        listaResiduos.setAdapter(adapter);

        cursor.close();
    }
}
