package com.game.entity;

public class Ship {
    private String name;
    private CoordinatePair topLeft;
    private CoordinatePair bottomRight;
    private boolean destroyed;
    private int size;

    public Ship(String name, CoordinatePair topLeft, CoordinatePair bottomRight, boolean destroyed, int size) {
        this.name = name;
        this.topLeft = topLeft;
        this.bottomRight = bottomRight;
        this.destroyed = destroyed;
        this.size = size;
    }

    public boolean isHit(CoordinatePair firedAt) {
        return topLeft.getX() <= firedAt.getX() && bottomRight.getX() >= firedAt.getX()
            && topLeft.getY() >= firedAt.getY() && bottomRight.getY() <= firedAt.getY();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public CoordinatePair getTopLeft() { return topLeft; }
    public void setTopLeft(CoordinatePair topLeft) { this.topLeft = topLeft; }

    public CoordinatePair getBottomRight() { return bottomRight; }
    public void setBottomRight(CoordinatePair bottomRight) { this.bottomRight = bottomRight; }

    public boolean isDestroyed() { return destroyed; }
    public void setDestroyed(boolean destroyed) { this.destroyed = destroyed; }

    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }
}
