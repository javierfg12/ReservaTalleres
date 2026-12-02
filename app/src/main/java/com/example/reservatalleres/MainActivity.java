package com.example.reservatalleres;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etNombre, etCorreo, etTelefono;
    private Switch swNotificaciones;
    private CheckBox cbInformacion;
    private Button btnContinuar, btnLimpiar;
    private String nombre, correo, telefono;
    private Reserva reserva;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        etNombre = findViewById(R.id.etNombre);
        etCorreo = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);
        swNotificaciones = findViewById(R.id.swNotificaciones);
        cbInformacion = findViewById(R.id.cbInformacion);
        btnContinuar = findViewById(R.id.btnContinuar);
        btnLimpiar = findViewById(R.id.btnLimpiar);

        reserva = (Reserva) getIntent().getSerializableExtra("reserva");
        if (reserva != null) {
            etNombre.setText(reserva.getNombre());
            etCorreo.setText(reserva.getCorreo());
            etTelefono.setText(reserva.getTelefono());
            swNotificaciones.setChecked(reserva.isNotificaciones());
            cbInformacion.setChecked(reserva.isInformacion());
        } else {
            reserva = new Reserva();
        }

        btnContinuar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                nombre = etNombre.getText().toString().trim();
                correo = etCorreo.getText().toString().trim();
                telefono = etTelefono.getText().toString().trim();

                int arroba = correo.indexOf("@");
                int punto = correo.lastIndexOf(".");

                if (nombre.equals("")) {
                    Toast.makeText(MainActivity.this, "El nombre no puede estar vacío", Toast.LENGTH_SHORT).show();
                } else if (arroba <= 0 || arroba != correo.lastIndexOf("@")
                        || punto <= arroba + 1 || punto == correo.length() - 1
                        || correo.contains(" ") || correo.contains("..")
                        || correo.startsWith(".") || correo.contains(".@")
                        || correo.contains("@.")) {
                    Toast.makeText(MainActivity.this, "Introduce un correo con formato válido", Toast.LENGTH_SHORT).show();
                } else if (telefono.equals("")) {
                    Toast.makeText(MainActivity.this, "Introduce un teléfono de contacto", Toast.LENGTH_SHORT).show();
                } else {
                    reserva.setNombre(nombre);
                    reserva.setCorreo(correo);
                    reserva.setTelefono(telefono);
                    reserva.setNotificaciones(swNotificaciones.isChecked());
                    reserva.setInformacion(cbInformacion.isChecked());
                    Intent i = new Intent(MainActivity.this, ReservaActivity.class);
                    i.putExtra("reserva", reserva);
                    startActivity(i);
                    finish();
                }
            }
        });

        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etNombre.setText("");
                etCorreo.setText("");
                etTelefono.setText("");
                swNotificaciones.setChecked(false);
                cbInformacion.setChecked(false);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.svPrincipal), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
