package ru.spbstu.lab1;

import java.util.Objects;

public class Hero {
    private MovementStrategy strategy;

    public Hero(MovementStrategy strategy) {
        setStrategy(strategy);
    }

    public void setStrategy(MovementStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy);
    }

    public String move(String from, String to) {
        return strategy.move(from, to);
    }
}
