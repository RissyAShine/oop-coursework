package ru.spbstu.lab1;

public class FlyingStrategy implements MovementStrategy {

    @Override
    public String move(String from, String to) {
        return "Герой летит: " + from + " -> " + to;
    }
}
