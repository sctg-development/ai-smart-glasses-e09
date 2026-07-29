package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class e1c {
    public static final String a = "[A-Za-z][A-Za-z0-9-]*";
    public static final String b = "[a-zA-Z_:][a-zA-Z0-9:._-]*";
    public static final String c = "[^\"'=<>`\\x00-\\x20]+";
    public static final String d = "'[^']*'";
    public static final String e = "\"[^\"]*\"";
    public static final String f = "(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\")";
    public static final String g = "(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))";
    public static final String h = "(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)";
    public static final String i = "<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>";
    public static final String j = "</[A-Za-z][A-Za-z0-9-]*\\s*[>]";
    public static int k = 4;

    public static int columnsToNextTabStop(int i2) {
        return 4 - (i2 % 4);
    }

    public static int find(char c2, CharSequence charSequence, int i2) {
        int length = charSequence.length();
        while (i2 < length) {
            if (charSequence.charAt(i2) == c2) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static int findLineBreak(CharSequence charSequence, int i2) {
        int length = charSequence.length();
        while (i2 < length) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt == '\n' || cCharAt == '\r') {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    private static int findNonSpace(CharSequence charSequence, int i2) {
        int length = charSequence.length();
        while (i2 < length) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt != ' ') {
                switch (cCharAt) {
                    case '\t':
                    case '\n':
                    case 11:
                    case '\f':
                    case '\r':
                        break;
                    default:
                        return i2;
                }
            }
            i2++;
        }
        return -1;
    }

    public static boolean hasNonSpace(CharSequence charSequence) {
        int length = charSequence.length();
        return skip(' ', charSequence, 0, length) != length;
    }

    public static boolean isBlank(CharSequence charSequence) {
        return findNonSpace(charSequence, 0) == -1;
    }

    public static boolean isEscapable(CharSequence charSequence, int i2) {
        if (i2 >= charSequence.length()) {
            return false;
        }
        char cCharAt = charSequence.charAt(i2);
        switch (cCharAt) {
            case '!':
            case '\"':
            case '#':
            case '$':
            case '%':
            case '&':
            case '\'':
            case '(':
            case ')':
            case '*':
            case '+':
            case ',':
            case '-':
            case '.':
            case '/':
                return true;
            default:
                switch (cCharAt) {
                    case ':':
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                    case '?':
                    case '@':
                        return true;
                    default:
                        switch (cCharAt) {
                            case '[':
                            case '\\':
                            case ']':
                            case '^':
                            case '_':
                            case '`':
                                return true;
                            default:
                                switch (cCharAt) {
                                    case '{':
                                    case '|':
                                    case '}':
                                    case '~':
                                        return true;
                                    default:
                                        return false;
                                }
                        }
                }
        }
    }

    public static boolean isLetter(CharSequence charSequence, int i2) {
        return Character.isLetter(Character.codePointAt(charSequence, i2));
    }

    public static boolean isSpaceOrTab(CharSequence charSequence, int i2) {
        if (i2 >= charSequence.length()) {
            return false;
        }
        char cCharAt = charSequence.charAt(i2);
        return cCharAt == '\t' || cCharAt == ' ';
    }

    public static CharSequence prepareLine(CharSequence charSequence) {
        int length = charSequence.length();
        StringBuilder sb = null;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt == 0) {
                if (sb == null) {
                    sb = new StringBuilder(length);
                    sb.append(charSequence, 0, i2);
                }
                sb.append((char) 65533);
            } else if (sb != null) {
                sb.append(cCharAt);
            }
        }
        return sb != null ? sb.toString() : charSequence;
    }

    public static int skip(char c2, CharSequence charSequence, int i2, int i3) {
        while (i2 < i3) {
            if (charSequence.charAt(i2) != c2) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static int skipBackwards(char c2, CharSequence charSequence, int i2, int i3) {
        while (i2 >= i3) {
            if (charSequence.charAt(i2) != c2) {
                return i2;
            }
            i2--;
        }
        return i3 - 1;
    }

    public static int skipSpaceTab(CharSequence charSequence, int i2, int i3) {
        while (i2 < i3) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt != '\t' && cCharAt != ' ') {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static int skipSpaceTabBackwards(CharSequence charSequence, int i2, int i3) {
        while (i2 >= i3) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt != '\t' && cCharAt != ' ') {
                return i2;
            }
            i2--;
        }
        return i3 - 1;
    }
}
