package com.game.entity;

public class Game {
    private GameStatus gameStatus = GameStatus.NOT_STARTED;
    private BattleField battleField;
    private Player winner;

    public GameStatus getGameStatus() { return gameStatus; }
    public void setGameStatus(GameStatus gameStatus) { this.gameStatus = gameStatus; }

    public BattleField getBattleField() { return battleField; }
    public void setBattleField(BattleField battleField) { this.battleField = battleField; }

    public Player getWinner() { return winner; }
    public void setWinner(Player winner) { this.winner = winner; }
}
