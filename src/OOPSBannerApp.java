/**
 * UC8: Render OOPS Banner using Map-based Character Patterns
 */
class OOPSBannerUC8 {

    /**
     * Inner static class to encapsulate character and its pattern
     */
    static class BannerCharacter {

        private final char character;
        private final String[] pattern;

        public BannerCharacter(char character, String[] pattern) {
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

    /**
     * Builds and returns character-to-pattern mappings
     */
    private static java.util.Map<Character, BannerCharacter> buildCharacterPatternMap() {

        java.util.Map<Character, BannerCharacter> patternMap = new java.util.HashMap<>();

        patternMap.put('O', new BannerCharacter('O', new String[]{
                "   *****   ",
                " **     ** ",
                " **     ** ",
                " **     ** ",
                " **     ** ",
                " **     ** ",
                "   *****   "
        }));

        patternMap.put('P', new BannerCharacter('P', new String[]{
                "   *****   ",
                " **     ** ",
                " **     ** ",
                "   *****   ",
                " **        ",
                " **        ",
                " **        "
        }));

        patternMap.put('S', new BannerCharacter('S', new String[]{
                "   *****   ",
                " **        ",
                " **        ",
                "   *****   ",
                "        ** ",
                " **     ** ",
                "   *****   "
        }));

        return patternMap;
    }

    public static void main(String[] args) {

        java.util.Map<Character, BannerCharacter> patternMap =
                buildCharacterPatternMap();

        String message = "OOPS";

        for (int row = 0; row < 7; row++) {

            StringBuilder line = new StringBuilder();

            for (char ch : message.toCharArray()) {
                BannerCharacter bannerChar = patternMap.get(ch);
                line.append(bannerChar.getPattern()[row]).append("  ");
            }

            System.out.println(line.toString().trim());
        }
    }
}
