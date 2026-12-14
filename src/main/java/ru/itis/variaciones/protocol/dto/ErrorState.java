package ru.itis.variaciones.protocol.dto;

import lombok.Getter;

@Getter
public class ErrorState {
    private final String error;

    public ErrorState(String error) {
        this.error = error;
    }

    @Override
    public String toString() {
        return "ErrorState{" +
                "error='" + error + '\'' +
                '}';
    }
}
