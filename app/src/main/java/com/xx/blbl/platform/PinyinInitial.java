package com.xx.blbl.platform;

import java.nio.charset.Charset;

/** Lightweight Pinyin & Latin initial-letter extractor for UP author filtering. */
public final class PinyinInitial {
    private static final Charset GB2312 = Charset.forName("GB2312");
    private static final int[] SEC_POS_VALUE = {
        1601, 1637, 1833, 2078, 2274, 2302, 2433, 2594, 2787, 3106, 3212, 3472,
        3635, 3722, 3730, 3858, 4027, 4086, 4390, 4558, 4684, 4925, 5249, 5600
    };
    private static final char[] FIRST_LETTER = {
        'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'J', 'K', 'L', 'M',
        'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'W', 'X', 'Y', 'Z'
    };

    private PinyinInitial() {}

    /** Returns uppercase A-Z for Latin or Chinese initials, or '#' otherwise. */
    public static String initialOf(String text) {
        if (text == null) return "#";
        int len = text.length();
        for (int i = 0; i < len; i++) {
            char ch = text.charAt(i);
            if (Character.isWhitespace(ch)) continue;
            if (ch >= 'a' && ch <= 'z') return String.valueOf((char) (ch - 32));
            if (ch >= 'A' && ch <= 'Z') return String.valueOf(ch);
            if (ch >= '\u4E00' && ch <= '\u9FA5') {
                char py = chineseInitial(ch);
                if (py != 0) return String.valueOf(py);
                return "#";
            }
            if (Character.isLetterOrDigit(ch)) {
                return "#";
            }
        }
        return "#";
    }

    private static char chineseInitial(char ch) {
        try {
            byte[] bytes = String.valueOf(ch).getBytes(GB2312);
            if (bytes.length < 2) return 0;
            int b0 = bytes[0] & 0xFF;
            int b1 = bytes[1] & 0xFF;
            if (b0 < 0xB0 || b0 > 0xF7 || b1 < 0xA1 || b1 > 0xFE) return 0;
            int code = (b0 - 160) * 100 + (b1 - 160);
            for (int i = 0; i < FIRST_LETTER.length; i++) {
                if (code >= SEC_POS_VALUE[i] && code < SEC_POS_VALUE[i + 1]) {
                    return FIRST_LETTER[i];
                }
            }
        } catch (Exception ignored) {
        }
        return 0;
    }
}
