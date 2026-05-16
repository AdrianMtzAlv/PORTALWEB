package com.portalweb.model;

public class Employee {
    private int id;
    private String matricula;
    private String nombre;
    private String password;
    private String rol;
    private String horario;
    private String sede;

    public Employee() {}

    public Employee(int id, String matricula, String nombre, String password, String rol, String horario, String sede) {
        this.id = id;
        this.matricula = matricula;
        this.nombre = nombre;
        this.password = password;
        this.rol = rol;
        this.horario = horario;
        this.sede = sede;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }
    public String getSede() { return sede; }
    public void setSede(String sede) { this.sede = sede; }
}