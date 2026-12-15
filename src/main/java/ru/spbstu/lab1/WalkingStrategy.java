package ru.spbstu.lab1;

public class WalkingStrategy implements MovementStrategy {
    @Override
    public String move(String from, String to) {
        return "Герой идёт пешком: " + from + " -> " + to;
    }
}
