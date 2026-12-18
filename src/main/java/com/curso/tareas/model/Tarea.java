package com.curso.tareas.model;

public record Tarea (Long id, String tarea, boolean hecha) {

    public Tarea(Long id, String tarea) {
        this(id, tarea, false);
    }

    public Tarea completada(){
        return new Tarea(id, tarea, true);
    }

    public Tarea conId(Long nuevoId){
        return new Tarea(nuevoId, tarea, hecha);
    }

    @Override
    public String toString() {
        return (hecha ? "[X] " : "[ ] ") + id + " - " + tarea;
    }
}
