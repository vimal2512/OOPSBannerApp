/**
 * UC7: Render OOPS Banner using CharacterPattern class
 */
class OOPSBannerUC7 {

    public static void main(String[] args) {

        CharacterPattern[] patterns = {
                new CharacterPattern('O', getOPattern()),
                new CharacterPattern('O', getOPattern()),
                new CharacterPattern('P', getPPattern()),
                new CharacterPattern('S', getSPattern())
        };

        for (int row = 0; row < 7; row++) {
            StringBuilder line = new StringBuilder();

            for (CharacterPattern pattern : patterns) {
                line.append(pattern.getPattern()[row]).append("  ");
            }

            System.out.println(line.toString().trim());
        }
    }

    // ---------- Inner Static Class ----------

    /**
     * Encapsulates a character and its banner pattern
     */
    static class CharacterPattern {

        private final char character;
        private final String[] pattern;

        /**
         * @param character banner character
         * @param pattern   7-line ASCII pattern
         */
        public CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        /**
         * @return character value
         */
        public char getCharacter() {
            return character;
        }

        /**
         * @return banner pattern
         */
        public String[] getPattern() {
            return pattern;
        }
    }

    // ---------- Pattern Definitions ----------

    private static String[] getOPattern() {
        return new String[]{
                "   *****   ",
                " **     ** ",
                " **     ** ",
                " **     ** ",
                " **     ** ",
                " **     ** ",
                "   *****   "
        };
    }

    private static String[] getPPattern() {
        return new String[]{
                "   *****   ",
                " **     ** ",
                " **     ** ",
                "   *****   ",
                " **        ",
                " **        ",
                " **        "
        };
    }

    private static String[] getSPattern() {
        return new String[]{
                "   *****   ",
                " **        ",
                " **        ",
                "   *****   ",
                "        ** ",
                " **     ** ",
                "   *****   "
        };
    }
}
