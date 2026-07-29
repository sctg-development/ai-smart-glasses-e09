package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class cbf extends Exception {
    public static final int A1 = 36;
    public static final int B1 = 37;
    public static final int C = 6;
    public static final int C1 = 38;
    public static final int D1 = 39;
    public static final int E1 = 40;
    public static final int F = 7;
    public static final int F1 = 41;
    public static final int G1 = 42;
    public static final int H = 8;
    public static final int H1 = 43;
    public static final int I1 = 44;
    public static final int J1 = 45;
    public static final int K1 = 46;
    public static final int L = 9;
    public static final int L1 = 47;
    public static final int M = 10;
    public static final int M1 = 48;
    public static final int N = 11;
    public static final int N1 = 49;
    public static final int O1 = 50;
    public static final int P1 = 51;
    public static final int Q = 12;
    public static final int Q1 = 52;
    public static final int R1 = 53;
    public static final int S1 = 54;
    public static final int T1 = 55;
    public static final int U1 = 56;
    public static final int V1 = 57;
    public static final int W1 = 58;
    public static final int X = 13;
    public static final int X1 = 59;
    public static final int Y = 14;
    public static final int Y1 = 60;
    public static final int Z = 15;
    public static final int Z1 = 61;
    public static final int a2 = 62;
    public static final int b2 = 63;
    public static final int c = 1;
    public static final int c2 = 64;
    public static final int d = 2;
    public static final int d2 = 65;
    public static final int e = 3;
    public static final int e2 = 66;
    public static final int f = 4;
    public static final int f2 = 67;
    public static final int g1 = 16;
    public static final int g2 = 68;
    public static final int h1 = 17;
    public static final int h2 = 69;
    public static final int i1 = 18;
    public static final int i2 = 70;
    public static final int j1 = 19;
    public static final int j2 = 71;
    public static final int k1 = 20;
    public static final int l1 = 21;
    public static final int m = 5;
    public static final int m1 = 22;
    public static final int n1 = 23;
    public static final int o1 = 24;
    public static final int p1 = 25;
    public static final int q1 = 26;
    public static final int r1 = 27;
    public static final int s1 = 28;
    private static final long serialVersionUID = 4434424251478985596L;
    public static final int t1 = 29;
    public static final int u1 = 30;
    public static final int v1 = 31;
    public static final int w1 = 32;
    public static final int x1 = 33;
    public static final int y1 = 34;
    public static final int z1 = 35;
    public int a;
    public String b;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:113:0x0112  */
    /* JADX WARN: Code duplicated, block: B:128:0x014d  */
    /* JADX WARN: Code duplicated, block: B:143:0x016e  */
    /* JADX WARN: Code duplicated, block: B:155:0x0188  */
    /* JADX WARN: Code duplicated, block: B:54:0x0080  */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0117, code lost:
    
        if (r7 == 11503) goto L116;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public cbf(int r7) {
        /*
            Method dump skipped, instruction units count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cbf.<init>(int):void");
    }

    public int getErrorCode() {
        return this.a;
    }

    public String getErrorDescription() {
        return this.b;
    }

    public String getHtmlDescription(boolean z) {
        String str = this.b + "...";
        if (!z) {
            return str;
        }
        return ((str + "<br>(") + r1i.b(0) + j9h.c) + this.a + wja.d;
    }

    public String getPlainDescription(boolean z) {
        String str = this.b;
        if (!z) {
            return str;
        }
        return ((str + ".") + wja.c + r1i.b(0) + j9h.c) + this.a + wja.d;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getPlainDescription(true);
    }

    public cbf(int i, String str) {
        this(i);
    }

    public cbf(Exception exc) {
        this.b = "";
        this.a = sw4.z4;
        this.b = exc.toString();
    }

    public cbf(Throwable th, int i) {
        this(i);
        initCause(th);
    }
}
