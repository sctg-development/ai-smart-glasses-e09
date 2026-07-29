package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class tt1 {

    @dza
    public static final tt1 a;

    @dza
    @cb8
    public static final char[] b;

    @dza
    @cb8
    public static final byte[] c;

    static {
        tt1 tt1Var = new tt1();
        a = tt1Var;
        b = new char[117];
        c = new byte[126];
        tt1Var.initEscape();
        tt1Var.initCharToToken();
    }

    private tt1() {
    }

    private final void initC2ESC(int i, char c2) {
        if (c2 != 'u') {
            b[c2] = (char) i;
        }
    }

    private final void initC2TC(int i, byte b2) {
        c[i] = b2;
    }

    private final void initCharToToken() {
        for (int i = 0; i < 33; i++) {
            initC2TC(i, (byte) 127);
        }
        initC2TC(9, (byte) 3);
        initC2TC(10, (byte) 3);
        initC2TC(13, (byte) 3);
        initC2TC(32, (byte) 3);
        initC2TC(g2.g, (byte) 4);
        initC2TC(':', (byte) 5);
        initC2TC('{', (byte) 6);
        initC2TC('}', (byte) 7);
        initC2TC(g2.k, (byte) 8);
        initC2TC(g2.l, (byte) 9);
        initC2TC('\"', (byte) 1);
        initC2TC('\\', (byte) 2);
    }

    private final void initEscape() {
        for (int i = 0; i < 32; i++) {
            initC2ESC(i, g2.p);
        }
        initC2ESC(8, 'b');
        initC2ESC(9, t2c.q);
        initC2ESC(10, 'n');
        initC2ESC(12, 'f');
        initC2ESC(13, 'r');
        initC2ESC(tqh.j, tqh.j);
        initC2ESC('\"', '\"');
        initC2ESC('\\', '\\');
    }

    private final void initC2ESC(char c2, char c3) {
        initC2ESC((int) c2, c3);
    }

    private final void initC2TC(char c2, byte b2) {
        initC2TC((int) c2, b2);
    }
}
