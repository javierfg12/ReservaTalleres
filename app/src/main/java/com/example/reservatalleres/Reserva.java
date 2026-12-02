package com.example.reservatalleres;

import java.io.Serializable;

public class Reserva implements Serializable {

    private String nombre;
    private String correo;
    private String telefono;
    private boolean notificaciones;
    private boolean informacion;
    private int posicionTaller;
    private String taller;
    private String modalidad;
    private String plazas;
    private boolean material;
    private boolean certificado;
    private boolean condiciones;
    private int anio;
    private int mes;
    private int dia;
    private int hora;
    private int minuto;

    public Reserva() {
        this.nombre = "";
        this.correo = "";
        this.telefono = "";
        this.notificaciones = false;
        this.informacion = false;
        this.posicionTaller = 0;
        this.taller = "";
        this.modalidad = "";
        this.plazas = "";
        this.material = false;
        this.certificado = false;
        this.condiciones = false;
        this.anio = 0;
        this.mes = 0;
        this.dia = 0;
        this.hora = 0;
        this.minuto = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public boolean isNotificaciones() {
        return notificaciones;
    }

    public void setNotificaciones(boolean notificaciones) {
        this.notificaciones = notificaciones;
    }

    public boolean isInformacion() {
        return informacion;
    }

    public void setInformacion(boolean informacion) {
        this.informacion = informacion;
    }

    public int getPosicionTaller() {
        return posicionTaller;
    }

    public void setPosicionTaller(int posicionTaller) {
        this.posicionTaller = posicionTaller;
    }

    public String getTaller() {
        return taller;
    }

    public void setTaller(String taller) {
        this.taller = taller;
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

    public String getPlazas() {
        return plazas;
    }

    public void setPlazas(String plazas) {
        this.plazas = plazas;
    }

    public boolean isMaterial() {
        return material;
    }

    public void setMaterial(boolean material) {
        this.material = material;
    }

    public boolean isCertificado() {
        return certificado;
    }

    public void setCertificado(boolean certificado) {
        this.certificado = certificado;
    }

    public boolean isCondiciones() {
        return condiciones;
    }

    public void setCondiciones(boolean condiciones) {
        this.condiciones = condiciones;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public int getMinuto() {
        return minuto;
    }

    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }
}
