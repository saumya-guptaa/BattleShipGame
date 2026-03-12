package com.game.validation;

import com.game.entity.Player;
import com.game.entity.Ship;

import java.util.List;

public class ShipPositionValidator {
    public static void validatePositionOverlap(Ship ship, List<Ship> existingShips) {
        for (Ship existing : existingShips) {
            if (ship.getTopLeft().getX() >= existing.getTopLeft().getX()
                && ship.getTopLeft().getX() < existing.getBottomRight().getX()
                && ship.getTopLeft().getY() >= existing.getTopLeft().getY()
                && ship.getTopLeft().getY() < existing.getBottomRight().getY()) {
                System.out.println("Ship already exists in given position!");
            }
        }
    }

    public static void validateOutOfArea(Ship ship, Player player) {
        if (ship.getTopLeft().getX() < player.getMinX() && ship.getBottomRight().getX() > player.getMaxX()
                && ship.getTopLeft().getY() > player.getSize() && ship.getBottomRight().getY() < 0) {
            System.out.println("Ship is out of area");
        }
    }
}
