package com.example.reservatalleres;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ReservaActivity extends AppCompatActivity {

    private Spinner spTaller;
    private RadioGroup rgModalidad;
    private CheckBox cbMaterial, cbCertificado, cbCondiciones;
    private EditText etPlazas;
    private DatePicker dpFecha;
    private TimePicker tpHora;
    private Button btnAnterior, btnRevisar, btnLimpiar;
    private Reserva reserva;
    private int anioInicial, mesInicial, diaInicial, horaInicial, minutoInicial;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reserva);

        spTaller = findViewById(R.id.spTaller);
        rgModalidad = findViewById(R.id.rgModalidad);
        cbMaterial = findViewById(R.id.cbMaterial);
        cbCertificado = findViewById(R.id.cbCertificado);
        cbCondiciones = findViewById(R.id.cbCondiciones);
        etPlazas = findViewById(R.id.etPlazas);
        dpFecha = findViewById(R.id.dpFecha);
        tpHora = findViewById(R.id.tpHora);
        btnAnterior = findViewById(R.id.btnAnterior);
        btnRevisar = findViewById(R.id.btnRevisar);
        btnLimpiar = findViewById(R.id.btnLimpiar);

        tpHora.setIs24HourView(true);
        anioInicial = dpFecha.getYear();
        mesInicial = dpFecha.getMonth();
        diaInicial = dpFecha.getDayOfMonth();
        horaInicial = tpHora.getHour();
        minutoInicial = tpHora.getMinute();

        reserva = (Reserva) getIntent().getSerializableExtra("reserva");
        if (reserva != null) {
            spTaller.setSelection(reserva.getPosicionTaller());
            if (reserva.getModalidad().equals("Presencial")) {
                rgModalidad.check(R.id.rbPresencial);
            } else if (reserva.getModalidad().equals("Online")) {
                rgModalidad.check(R.id.rbOnline);
            }
            etPlazas.setText(reserva.getPlazas());
            cbMaterial.setChecked(reserva.isMaterial());
            cbCertificado.setChecked(reserva.isCertificado());
            cbCondiciones.setChecked(reserva.isCondiciones());
            if (reserva.getAnio() != 0) {
                dpFecha.updateDate(reserva.getAnio(), reserva.getMes(), reserva.getDia());
                tpHora.setHour(reserva.getHora());
                tpHora.setMinute(reserva.getMinuto());
            }
        } else {
            finish();
            return;
        }

        btnAnterior.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarReserva();
                Intent i = new Intent(ReservaActivity.this, MainActivity.class);
                i.putExtra("reserva", reserva);
                startActivity(i);
                finish();
            }
        });

        btnRevisar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (spTaller.getSelectedItemPosition() == 0) {
                    Toast.makeText(ReservaActivity.this, "Selecciona un taller", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (rgModalidad.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(ReservaActivity.this, "Selecciona una modalidad", Toast.LENGTH_SHORT).show();
                    return;
                }

                int plazas;
                try {
                    plazas = Integer.parseInt(etPlazas.getText().toString().trim());
                } catch (NumberFormatException e) {
                    Toast.makeText(ReservaActivity.this, "Introduce un número de plazas entre 1 y 10", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (plazas < 1 || plazas > 10) {
                    Toast.makeText(ReservaActivity.this, "Introduce un número de plazas entre 1 y 10", Toast.LENGTH_SHORT).show();
                } else if (!cbCondiciones.isChecked()) {
                    Toast.makeText(ReservaActivity.this, "Debes aceptar las condiciones de inscripción", Toast.LENGTH_SHORT).show();
                } else {
                    guardarReserva();
                    reserva.setPlazas("" + plazas);
                    Intent i = new Intent(ReservaActivity.this, ResumenActivity.class);
                    i.putExtra("reserva", reserva);
                    startActivity(i);
                }
            }
        });

        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                spTaller.setSelection(0);
                rgModalidad.clearCheck();
                cbMaterial.setChecked(false);
                cbCertificado.setChecked(false);
                cbCondiciones.setChecked(false);
                etPlazas.setText("");
                dpFecha.updateDate(anioInicial, mesInicial, diaInicial);
                tpHora.setHour(horaInicial);
                tpHora.setMinute(minutoInicial);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.svReserva), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void guardarReserva() {
        dpFecha.clearFocus();
        tpHora.clearFocus();
        reserva.setPosicionTaller(spTaller.getSelectedItemPosition());
        reserva.setTaller(spTaller.getSelectedItem().toString());
        if (rgModalidad.getCheckedRadioButtonId() == R.id.rbPresencial) {
            reserva.setModalidad("Presencial");
        } else if (rgModalidad.getCheckedRadioButtonId() == R.id.rbOnline) {
            reserva.setModalidad("Online");
        } else {
            reserva.setModalidad("");
        }
        reserva.setPlazas(etPlazas.getText().toString());
        reserva.setMaterial(cbMaterial.isChecked());
        reserva.setCertificado(cbCertificado.isChecked());
        reserva.setCondiciones(cbCondiciones.isChecked());
        reserva.setAnio(dpFecha.getYear());
        reserva.setMes(dpFecha.getMonth());
        reserva.setDia(dpFecha.getDayOfMonth());
        reserva.setHora(tpHora.getHour());
        reserva.setMinuto(tpHora.getMinute());
    }
}
