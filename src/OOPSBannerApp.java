class OOPSBannerUC6 {

    public static void main(String[] args) {

        String[] o1 = getOPattern();
        String[] o2 = getOPattern();
        String[] p  = getPPattern();
        String[] s  = getSPattern();

        String[] bannerLines = new String[7];

        for (int i = 0; i < 7; i++) {
            bannerLines[i] = String.join(" ",
                    o1[i], "  ",
                    o2[i], "  ",
                    p[i],  "  ",
                    s[i]
            );
        }

        for (String line : bannerLines) {
            System.out.println(line);
        }
    }

    // -------- Helper Methods --------

    static String[] getOPattern() {
        return new String[] {
                "   *****   ",
                " **     ** ",
                " **     ** ",
                " **     ** ",
                " **     ** ",
                " **     ** ",
                "   *****   "
        };
    }

    static String[] getPPattern() {
        return new String[] {
                "   *****   ",
                " **     ** ",
                " **     ** ",
                "   *****   ",
                " **        ",
                " **        ",
                " **        "
        };
    }

    static String[] getSPattern() {
        return new String[] {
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
