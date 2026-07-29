package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class qd5 {
    public static final pd5 a = new a();
    public static final pd5 b = new b();
    public static final pd5 c = new c();
    public static final pd5 d = new d();

    public class a implements pd5 {
        @Override // defpackage.pd5
        public td5 evaluate(float f, float f2, float f3, float f4) {
            return td5.a(255, apg.n(0, 255, f2, f3, f));
        }
    }

    public class b implements pd5 {
        @Override // defpackage.pd5
        public td5 evaluate(float f, float f2, float f3, float f4) {
            return td5.b(apg.n(255, 0, f2, f3, f), 255);
        }
    }

    public class c implements pd5 {
        @Override // defpackage.pd5
        public td5 evaluate(float f, float f2, float f3, float f4) {
            return td5.b(apg.n(255, 0, f2, f3, f), apg.n(0, 255, f2, f3, f));
        }
    }

    public class d implements pd5 {
        @Override // defpackage.pd5
        public td5 evaluate(float f, float f2, float f3, float f4) {
            float f5 = ((f3 - f2) * f4) + f2;
            return td5.b(apg.n(255, 0, f2, f5, f), apg.n(0, 255, f5, f3, f));
        }
    }

    private qd5() {
    }

    public static pd5 a(int i, boolean z) {
        if (i == 0) {
            return z ? a : b;
        }
        if (i == 1) {
            return z ? b : a;
        }
        if (i == 2) {
            return c;
        }
        if (i == 3) {
            return d;
        }
        throw new IllegalArgumentException("Invalid fade mode: " + i);
    }
}
