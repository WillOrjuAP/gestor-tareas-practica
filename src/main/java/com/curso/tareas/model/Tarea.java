package com.curso.tareas.model;

public class Tarea {

    private final Long id;
    private final String tarea;
    private boolean hecha;

    public Tarea(Long id, String tarea) {
        this.id = id;
        this.tarea = tarea;
        this.hecha = false;
    }

    public Long getId() {
        return id;
    }

    public String getTarea() {
        return tarea;
    }

    public boolean isHecha() {
        return hecha;
    }

    public void completar() {
        hecha = true;
    }

    @Override
    public String toString() {
        return (hecha ? "[X] " : "[ ]") + id + " - " + tarea;
    }
}
