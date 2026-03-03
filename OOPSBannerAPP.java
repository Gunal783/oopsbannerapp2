public class OOPSBannerAPP {
    public static class CharacterPattern {
        private final char character;
        private final String[] pattern;

        public CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    public static void main(String[] args) {
        CharacterPattern O = new CharacterPattern('O', new String[]{
            "  ***  ",
            " *   * ",
            "*     *",
            "*     *",
            "*     *",
            " *   * ",
            "  ***  "
        });

        CharacterPattern P = new CharacterPattern('P', new String[]{
            "***** ",
            "*    *",
            "*    *",
            "***** ",
            "*     ",
            "*     ",
            "*     "
        });

        CharacterPattern S = new CharacterPattern('S', new String[]{
            " *****",
            "*     ",
            "*     ",
            " *****",
            "     *",
            "     *",
            " *****"
        });

        CharacterPattern[] word = {O, O, P, S};

        for (int row = 0; row < 7; row++) {
            StringBuilder line = new StringBuilder();
            for (CharacterPattern ch : word) {
                line.append(ch.getPattern()[row]).append("  ");
            }
            System.out.println(line);
        }
    }
}