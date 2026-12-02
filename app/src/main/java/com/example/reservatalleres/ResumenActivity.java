package com.example.reservatalleres;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResumenActivity extends AppCompatActivity {

    private TextView tvNombre, tvCorreo, tvTelefono, tvNotificaciones, tvInformacion;
    private TextView tvTaller, tvModalidad, tvPlazas, tvMaterial, tvCertificado, tvFecha, tvHora;
    private Button btnVolver, btnEnviar;
    private Reserva reserva;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resumen);

        tvNombre = findViewById(R.id.tvNombre);
        tvCorreo = findViewById(R.id.tvCorreo);
        tvTelefono = findViewById(R.id.tvTelefono);
        tvNotificaciones = findViewById(R.id.tvNotificaciones);
        tvInformacion = findViewById(R.id.tvInformacion);
        tvTaller = findViewById(R.id.tvTaller);
        tvModalidad = findViewById(R.id.tvModalidad);
        tvPlazas = findViewById(R.id.tvPlazas);
        tvMaterial = findViewById(R.id.tvMaterial);
        tvCertificado = findViewById(R.id.tvCertificado);
        tvFecha = findViewById(R.id.tvFecha);
        tvHora = findViewById(R.id.tvHora);
        btnVolver = findViewById(R.id.btnVolver);
        btnEnviar = findViewById(R.id.btnEnviar);

        reserva = (Reserva) getIntent().getSerializableExtra("reserva");
        if (reserva != null) {
            tvNombre.setText("Nombre: " + reserva.getNombre());
            tvCorreo.setText("Correo: " + reserva.getCorreo());
            tvTelefono.setText("Teléfono: " + reserva.getTelefono());
            if (reserva.isNotificaciones()) {
                tvNotificaciones.setText("Notificaciones: Activadas");
            } else {
                tvNotificaciones.setText("Notificaciones: Desactivadas");
            }
            if (reserva.isInformacion()) {
                tvInformacion.setText("Información de talleres: Sí");
            } else {
                tvInformacion.setText("Información de talleres: No");
            }
            tvTaller.setText("Taller: " + reserva.getTaller());
            tvModalidad.setText("Modalidad: " + reserva.getModalidad());
            tvPlazas.setText("Plazas: " + reserva.getPlazas());
            if (reserva.isMaterial()) {
                tvMaterial.setText("Material: Sí");
            } else {
                tvMaterial.setText("Material: No");
            }
            if (reserva.isCertificado()) {
                tvCertificado.setText("Certificado: Sí");
            } else {
                tvCertificado.setText("Certificado: No");
            }

            int mes = reserva.getMes() + 1;
            String diaTexto = "" + reserva.getDia();
            String mesTexto = "" + mes;
            String horaTexto = "" + reserva.getHora();
            String minutoTexto = "" + reserva.getMinuto();
            if (reserva.getDia() < 10) {
                diaTexto = "0" + diaTexto;
            }
            if (mes < 10) {
                mesTexto = "0" + mesTexto;
            }
            if (reserva.getHora() < 10) {
                horaTexto = "0" + horaTexto;
            }
            if (reserva.getMinuto() < 10) {
                minutoTexto = "0" + minutoTexto;
            }
            tvFecha.setText("Fecha: " + diaTexto + "/" + mesTexto + "/" + reserva.getAnio());
            tvHora.setText("Hora: " + horaTexto + ":" + minutoTexto);
        } else {
            finish();
            return;
        }

        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ResumenActivity.this, "Reserva enviada correctamente", Toast.LENGTH_SHORT).show();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.svResumen), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
