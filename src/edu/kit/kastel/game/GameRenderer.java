package edu.kit.kastel.game;


import edu.kit.kastel.model.Board; 
import edu.kit.kastel.model.Fighter;
import edu.kit.kastel.model.Board.FighterRole;
/**
 * Renders the game board state.
 * @author uoycg
 */
public class GameRenderer {
    private static final int BOARD_WIDTH = 24;
    private static final int SECTION_WIDTH = 10;
    /**
     * Renders the board state to standart output.
     * @param board board to render
     */
    public void render(Board board) {
        Fighter player = board.getFighter(FighterRole.PLAYER);
        Fighter ai = board.getFighter(FighterRole.AI);

        System.out.println(centerNames(player.getName(), ai.getName(), BOARD_WIDTH));
        System.out.println(buildHpAndPhaseLine(player, ai, board.isPlayerAttacking()));
        System.out.println(buildPowerNapAirLine(board, player, ai));
        System.out.println(buildAirAvatarLine(player, ai));
        System.out.println(buildPowerNapGroundLine(board, player, ai));
        System.out.println(buildGroundAvatarLine(player, ai));
        System.out.println("########################");
    }
    /**
     * Centers fighter names.
     * @param pName player name
     * @param aiName ia name
     * @param width total line width
     * @return centered names as string
     */
    private String centerNames(String pName, String aiName, int width) {
        String core = pName + " vs " + aiName;
        int padding = (width - core.length()) / 2;
        return padRight(" ".repeat(Math.max(0, padding)) + core, width);
    }
    /**
     * Builds HP bars and phase marker line.
     * @param player player fighter
     * @param ai ai fighter
     * @param isPlayerTurn true if player's turn
     * @return formated HP and phase line
     */
    private String buildHpAndPhaseLine(Fighter player, Fighter ai, boolean isPlayerTurn) {
        String pHpBar = getHpBar(player.getCurrentHealth(), player.getStat("HP"), true);
        String aiHpBar = getHpBar(ai.getCurrentHealth(), ai.getStat("HP"), false);

        String marker = isPlayerTurn ? "*   " : "   *";
        return pHpBar + marker + aiHpBar;
    }
    /**
     * Generates the HP bar string.
     * @param currentHp current health
     * @param maxHp maximum health
     * @param isPlayer true if player bar
     * @return HP bar string
     */
    private String getHpBar(int currentHp, int maxHp, boolean isPlayer) {
        int count = Math.clamp((currentHp * 10) / maxHp, 0, 10);
        String bars = "|".repeat(count);
        String spaces = "_".repeat(SECTION_WIDTH - count);
        return isPlayer ? (bars + spaces) : (spaces + bars);
    }
    /**
     * Builds the ground avatar line.
     * @param player player fighter
     * @param ai ai fighter
     * @return ground avatar
     */
    private String buildGroundAvatarLine(Fighter player, Fighter ai) {
        char[] row = new char[BOARD_WIDTH];
        java.util.Arrays.fill(row, ' ');

        if (!player.getPosition().isAir()) {
            int index = player.getPosition().isAdvanced() ? 7 : 2;
            row[index] = player.getAvatar();
        }

        if (!ai.getPosition().isAir()) {
            int index = ai.getPosition().isAdvanced() ? 16 : 21;
            row[index] = ai.getAvatar();
        }

        return new String(row);
    }
    /**
     * Builds the air avatar line.
     * @param player player fighter
     * @param ai ai fighter
     * @return air avatar
     */
    private String buildAirAvatarLine(Fighter player, Fighter ai) {
        char[] row = new char[BOARD_WIDTH];
        java.util.Arrays.fill(row, ' ');

        if (player.getPosition().isAir()) {
            int index = player.getPosition().isAdvanced() ? 7 : 2;
            row[index] = player.getAvatar();
        }

        if (ai.getPosition().isAir()) {
            int index = ai.getPosition().isAdvanced() ? 16 : 21;
            row[index] = ai.getAvatar();
        }

        return new String(row);
    }
    /**
     * Builds power nap markers in the air.
     * @param board game board
     * @param player player fighter
     * @param ai ai fighter
     * @return air powernap string
     */
    private String buildPowerNapAirLine(Board board, Fighter player, Fighter ai) {
        char[] row = new char[BOARD_WIDTH];
        java.util.Arrays.fill(row, ' ');

        if (player.getPosition().isAir() && board.isPowerNapActive(player)) {
            int index = player.getPosition().isAdvanced() ? 7 : 2;
            row[index - 1] = board.getPowerNapSymbol(player).charAt(0);
        }

        if (ai.getPosition().isAir() && board.isPowerNapActive(ai)) {
            int index = ai.getPosition().isAdvanced() ? 16 : 21;
            row[index + 1] = board.getPowerNapSymbol(ai).charAt(0);
        }

        return new String(row);
    }
    /**
     * Builds power nap marker on the ground.
     * @param board board
     * @param player player fighter
     * @param ai ai fighter
     * @return ground power nap 
     */
    private String buildPowerNapGroundLine(Board board, Fighter player, Fighter ai) {
        char[] row = new char[BOARD_WIDTH];
        java.util.Arrays.fill(row, ' ');

        if (!player.getPosition().isAir() && board.isPowerNapActive(player)) {
            int index = player.getPosition().isAdvanced() ? 7 : 2;
            row[index - 1] = board.getPowerNapSymbol(player).charAt(0);
        }

        if (!ai.getPosition().isAir() && board.isPowerNapActive(ai)) {
            int index = ai.getPosition().isAdvanced() ? 16 : 21;
            row[index + 1] = board.getPowerNapSymbol(ai).charAt(0); 
        }

        return new String(row);
    }
    /**
     * Pads a string to target length.
     * @param s input
     * @param n tar length
     * @return padded string
     */
    private String padRight(String s, int n) {
        return s + " ".repeat(n - s.length());
    }
    /**
     * Renders the board state when the game is over.
     * @param board board to render
     */
    public void renderGameOver(Board board) {
        Fighter player = board.getFighter(FighterRole.PLAYER);
        Fighter ai = board.getFighter(FighterRole.AI);

        System.out.println(centerNames(player.getName(), ai.getName(), BOARD_WIDTH));
        String pHpBar = getHpBar(player.getCurrentHealth(), player.getStat("HP"), true);
        String aiPhBar = getHpBar(ai.getCurrentHealth(), ai.getStat("HP"), false);
        System.out.println(pHpBar + " " + aiPhBar);

        System.out.println(buildPowerNapAirLineForGameOver(board, player, ai));
        System.out.println(buildAirAvatarLineForGameOver(player, ai));
        System.out.println(buildPowerNapGroundLineForGameOver(board, player, ai));
        System.out.println(buildGroundAvatarLineForGameOver(player, ai));
        System.out.println("########################");
    }
    private String buildGroundAvatarLineForGameOver(Fighter player, Fighter ai) {
        char[] row = new char[BOARD_WIDTH];
        java.util.Arrays.fill(row, ' ');

        if (!player.getPosition().isAir() && player.isAlive()) {
            int index = player.getPosition().isAdvanced() ? 7 : 2;
            row[index] = player.getAvatar();
        }

        if (!ai.getPosition().isAir() && ai.isAlive()) {
            int index = ai.getPosition().isAdvanced() ? 16 : 21;
            row[index] = ai.getAvatar();
        }

        return new String(row);
    }
    private String buildAirAvatarLineForGameOver(Fighter player, Fighter ai) {
        char[] row = new char[BOARD_WIDTH];
        java.util.Arrays.fill(row, ' ');

        if (player.getPosition().isAir() && player.isAlive()) {
            int index = player.getPosition().isAdvanced() ? 7 : 2;
            row[index] = player.getAvatar();
        }

        if (ai.getPosition().isAir() && ai.isAlive()) {
            int index = ai.getPosition().isAdvanced() ? 16 : 21;
            row[index] = ai.getAvatar();
        }

        return new String(row);
    }
    private String buildPowerNapAirLineForGameOver(Board board, Fighter player, Fighter ai) {
        char[] row = new char[BOARD_WIDTH];
        java.util.Arrays.fill(row, ' ');

        if (player.getPosition().isAir() && board.isPowerNapActive(player) && player.isAlive()) {
            int index = player.getPosition().isAdvanced() ? 7 : 2;
            row[index - 1] = board.getPowerNapSymbol(player).charAt(0);
        }

        if (ai.getPosition().isAir() && board.isPowerNapActive(ai) && ai.isAlive()) {
            int index = ai.getPosition().isAdvanced() ? 16 : 21;
            row[index + 1] = board.getPowerNapSymbol(ai).charAt(0);
        }

        return new String(row);
    }
    private String buildPowerNapGroundLineForGameOver(Board board, Fighter player, Fighter ai) {
        char[] row = new char[BOARD_WIDTH];
        java.util.Arrays.fill(row, ' ');

        if (!player.getPosition().isAir() && board.isPowerNapActive(player) && player.isAlive()) {
            int index = player.getPosition().isAdvanced() ? 7 : 2;
            row[index - 1] = board.getPowerNapSymbol(player).charAt(0);
        }

        if (!ai.getPosition().isAir() && board.isPowerNapActive(ai) && ai.isAlive()) {
            int index = ai.getPosition().isAdvanced() ? 16 : 21;
            row[index + 1] = board.getPowerNapSymbol(ai).charAt(0); 
        }

        return new String(row);
    }
}
