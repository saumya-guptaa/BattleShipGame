package com.game.validation;

public class GameValidator {
    public static boolean isValidBattleFieldSize(int size) {
        return size % 2 == 0;
    }
}
