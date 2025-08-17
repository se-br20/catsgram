package ru.yandex.practicum.catsgarm.exception;

public class ConditionsNotMetException extends RuntimeException{
    public ConditionsNotMetException(String message){
        super(message);
    }
}
