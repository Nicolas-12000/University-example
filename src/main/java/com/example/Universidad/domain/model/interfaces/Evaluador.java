package com.example.Universidad.domain.model.interfaces;

import com.example.Universidad.domain.model.Estudiante;

public interface Evaluador {
    void evaluar(Estudiante estudiante, Double nota);
}
