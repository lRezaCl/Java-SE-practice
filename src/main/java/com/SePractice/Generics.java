package com.SePractice;

public class Generics <T>{
    private T firstName;
    private T lastName;

    public Generics(T firstName, T lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }
    public T getFirstName() {
        T firstName1 = (T) firstName;
        return firstName1;
    }

    public T getLastName() {
        T lastName1 = (T) lastName;
        return lastName1;
    }
}
