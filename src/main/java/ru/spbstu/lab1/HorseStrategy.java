package ru.spbstu.lab1;

public class HorseStrategy implements MovementStrategy {
    @Override
    public String move(String from, String to) {
        return "Герой едет на лошади: " + from + " -> " + to;
    }
}
