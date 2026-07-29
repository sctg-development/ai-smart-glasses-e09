package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@smd(21)
public class rd5 {
    public static final od5 a = new a();
    public static final od5 b = new b();
    public static final od5 c = new c();
    public static final od5 d = new d();

    public class a implements od5 {
        @Override // defpackage.od5
        public sd5 evaluate(float f, float f2, float f3, float f4) {
            return sd5.a(255, zog.n(0, 255, f2, f3, f));
        }
    }

    public class b implements od5 {
        @Override // defpackage.od5
        public sd5 evaluate(float f, float f2, float f3, float f4) {
            return sd5.b(zog.n(255, 0, f2, f3, f), 255);
        }
    }

    public class c implements od5 {
        @Override // defpackage.od5
        public sd5 evaluate(float f, float f2, float f3, float f4) {
            return sd5.b(zog.n(255, 0, f2, f3, f), zog.n(0, 255, f2, f3, f));
        }
    }

    public class d implements od5 {
        @Override // defpackage.od5
        public sd5 evaluate(float f, float f2, float f3, float f4) {
            float f5 = ((f3 - f2) * f4) + f2;
            return sd5.b(zog.n(255, 0, f2, f5, f), zog.n(0, 255, f5, f3, f));
        }
    }

    private rd5() {
    }

    public static od5 a(int i, boolean z) {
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
