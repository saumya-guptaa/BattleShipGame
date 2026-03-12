package com.game.entity;

import com.game.strategy.FiringStrategy;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private String name;
    private List<Ship> shipFleet = new ArrayList<>();
    private FiringStrategy firingStrategy;
    private int minX;
    private int maxX;
    private int size;

    public Player(String name, FiringStrategy firingStrategy, int minX, int maxX, int size) {
        this.name = name;
        this.firingStrategy = firingStrategy;
        this.minX = minX;
        this.maxX = maxX;
        this.size = size;
    }

    public void addShip(Ship ship) {
        shipFleet.add(ship);
    }

    public int remainingShips() {
        return (int) shipFleet.stream().filter(ship -> !ship.isDestroyed()).count();
    }

    public CoordinatePair fire() {
        return firingStrategy.fire();
    }

    public String getName() { return name; }
    public List<Ship> getShipFleet() { return shipFleet; }
    public int getMinX() { return minX; }
    public int getMaxX() { return maxX; }
    public int getSize() { return size; }
}
