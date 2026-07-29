package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@d17
@vp4
public final class uch {
    private uch() {
    }

    public static void verify(boolean expression) {
        if (!expression) {
            throw new vch();
        }
    }

    @vn1
    public static <T> T verifyNotNull(@tv1 T t) {
        return (T) verifyNotNull(t, "expected a non-null reference", new Object[0]);
    }

    public static void verify(boolean expression, String errorMessageTemplate, @tv1 Object... errorMessageArgs) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, errorMessageArgs));
        }
    }

    @vn1
    public static <T> T verifyNotNull(@tv1 T reference, String errorMessageTemplate, @tv1 Object... errorMessageArgs) {
        if (reference != null) {
            return reference;
        }
        throw new vch(hlf.lenientFormat(errorMessageTemplate, errorMessageArgs));
    }

    public static void verify(boolean expression, String errorMessageTemplate, char p1) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, Character.valueOf(p1)));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, int p1) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, Integer.valueOf(p1)));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, long p1) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, Long.valueOf(p1)));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, @tv1 Object p1) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, p1));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, char p1, char p2) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, Character.valueOf(p1), Character.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, int p1, char p2) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, Integer.valueOf(p1), Character.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, long p1, char p2) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, Long.valueOf(p1), Character.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, @tv1 Object p1, char p2) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, p1, Character.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, char p1, int p2) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, Character.valueOf(p1), Integer.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, int p1, int p2) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, Integer.valueOf(p1), Integer.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, long p1, int p2) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, Long.valueOf(p1), Integer.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, @tv1 Object p1, int p2) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, p1, Integer.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, char p1, long p2) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, Character.valueOf(p1), Long.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, int p1, long p2) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, Integer.valueOf(p1), Long.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, long p1, long p2) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, Long.valueOf(p1), Long.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, @tv1 Object p1, long p2) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, p1, Long.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, char p1, @tv1 Object p2) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, Character.valueOf(p1), p2));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, int p1, @tv1 Object p2) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, Integer.valueOf(p1), p2));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, long p1, @tv1 Object p2) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, Long.valueOf(p1), p2));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, @tv1 Object p1, @tv1 Object p2) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, p1, p2));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, @tv1 Object p1, @tv1 Object p2, @tv1 Object p3) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, p1, p2, p3));
        }
    }

    public static void verify(boolean expression, String errorMessageTemplate, @tv1 Object p1, @tv1 Object p2, @tv1 Object p3, @tv1 Object p4) {
        if (!expression) {
            throw new vch(hlf.lenientFormat(errorMessageTemplate, p1, p2, p3, p4));
        }
    }
}
