package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class rd6 implements Comparable<rd6> {

    @dza
    public static final rd6 C;

    @dza
    public static final rd6 F;

    @dza
    public static final rd6 H;

    @dza
    public static final rd6 L;

    @dza
    public static final rd6 M;

    @dza
    public static final rd6 N;

    @dza
    public static final rd6 Q;

    @dza
    public static final rd6 X;

    @dza
    public static final rd6 Y;

    @dza
    public static final rd6 Z;

    @dza
    public static final a b = new a(null);
    public static final int c = 0;

    @dza
    public static final rd6 d;

    @dza
    public static final rd6 e;

    @dza
    public static final rd6 f;

    @dza
    public static final rd6 g1;

    @dza
    public static final rd6 h1;

    @dza
    public static final rd6 i1;

    @dza
    public static final rd6 j1;

    @dza
    public static final List<rd6> k1;

    @dza
    public static final rd6 m;
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        public static /* synthetic */ void getBlack$annotations() {
        }

        @edf
        public static /* synthetic */ void getBold$annotations() {
        }

        @edf
        public static /* synthetic */ void getExtraBold$annotations() {
        }

        @edf
        public static /* synthetic */ void getExtraLight$annotations() {
        }

        @edf
        public static /* synthetic */ void getLight$annotations() {
        }

        @edf
        public static /* synthetic */ void getMedium$annotations() {
        }

        @edf
        public static /* synthetic */ void getNormal$annotations() {
        }

        @edf
        public static /* synthetic */ void getSemiBold$annotations() {
        }

        @edf
        public static /* synthetic */ void getThin$annotations() {
        }

        @edf
        public static /* synthetic */ void getW100$annotations() {
        }

        @edf
        public static /* synthetic */ void getW200$annotations() {
        }

        @edf
        public static /* synthetic */ void getW300$annotations() {
        }

        @edf
        public static /* synthetic */ void getW400$annotations() {
        }

        @edf
        public static /* synthetic */ void getW500$annotations() {
        }

        @edf
        public static /* synthetic */ void getW600$annotations() {
        }

        @edf
        public static /* synthetic */ void getW700$annotations() {
        }

        @edf
        public static /* synthetic */ void getW800$annotations() {
        }

        @edf
        public static /* synthetic */ void getW900$annotations() {
        }

        @dza
        public final rd6 getBlack() {
            return rd6.j1;
        }

        @dza
        public final rd6 getBold() {
            return rd6.h1;
        }

        @dza
        public final rd6 getExtraBold() {
            return rd6.i1;
        }

        @dza
        public final rd6 getExtraLight() {
            return rd6.Q;
        }

        @dza
        public final rd6 getLight() {
            return rd6.X;
        }

        @dza
        public final rd6 getMedium() {
            return rd6.Z;
        }

        @dza
        public final rd6 getNormal() {
            return rd6.Y;
        }

        @dza
        public final rd6 getSemiBold() {
            return rd6.g1;
        }

        @dza
        public final rd6 getThin() {
            return rd6.N;
        }

        @dza
        public final List<rd6> getValues$ui_text_release() {
            return rd6.k1;
        }

        @dza
        public final rd6 getW100() {
            return rd6.d;
        }

        @dza
        public final rd6 getW200() {
            return rd6.e;
        }

        @dza
        public final rd6 getW300() {
            return rd6.f;
        }

        @dza
        public final rd6 getW400() {
            return rd6.m;
        }

        @dza
        public final rd6 getW500() {
            return rd6.C;
        }

        @dza
        public final rd6 getW600() {
            return rd6.F;
        }

        @dza
        public final rd6 getW700() {
            return rd6.H;
        }

        @dza
        public final rd6 getW800() {
            return rd6.L;
        }

        @dza
        public final rd6 getW900() {
            return rd6.M;
        }

        private a() {
        }
    }

    static {
        rd6 rd6Var = new rd6(100);
        d = rd6Var;
        rd6 rd6Var2 = new rd6(200);
        e = rd6Var2;
        rd6 rd6Var3 = new rd6(300);
        f = rd6Var3;
        rd6 rd6Var4 = new rd6(400);
        m = rd6Var4;
        rd6 rd6Var5 = new rd6(500);
        C = rd6Var5;
        rd6 rd6Var6 = new rd6(600);
        F = rd6Var6;
        rd6 rd6Var7 = new rd6(700);
        H = rd6Var7;
        rd6 rd6Var8 = new rd6(800);
        L = rd6Var8;
        rd6 rd6Var9 = new rd6(900);
        M = rd6Var9;
        N = rd6Var;
        Q = rd6Var2;
        X = rd6Var3;
        Y = rd6Var4;
        Z = rd6Var5;
        g1 = rd6Var6;
        h1 = rd6Var7;
        i1 = rd6Var8;
        j1 = rd6Var9;
        k1 = t82.listOf((Object[]) new rd6[]{rd6Var, rd6Var2, rd6Var3, rd6Var4, rd6Var5, rd6Var6, rd6Var7, rd6Var8, rd6Var9});
    }

    public rd6(int i) {
        this.a = i;
        if (1 > i || i >= 1001) {
            throw new IllegalArgumentException(("Font weight can be in range [1, 1000]. Current value: " + i).toString());
        }
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rd6) && this.a == ((rd6) obj).a;
    }

    public final int getWeight() {
        return this.a;
    }

    public int hashCode() {
        return this.a;
    }

    @dza
    public String toString() {
        return "FontWeight(weight=" + this.a + ')';
    }

    @Override // java.lang.Comparable
    public int compareTo(@dza rd6 rd6Var) {
        return t08.compare(this.a, rd6Var.a);
    }
}
