package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ln4 {

    @dza
    public static final en4 a = new b93(0.25f, 0.1f, 0.25f, 1.0f);

    @dza
    public static final en4 b = new b93(0.0f, 0.0f, 0.58f, 1.0f);

    @dza
    public static final en4 c = new b93(0.42f, 0.0f, 1.0f, 1.0f);

    @dza
    public static final en4 d = new b93(0.42f, 0.0f, 0.58f, 1.0f);

    @dza
    public static final en4 e = new b93(0.12f, 0.0f, 0.39f, 0.0f);

    @dza
    public static final en4 f = new b93(0.61f, 1.0f, 0.88f, 1.0f);

    @dza
    public static final en4 g = new b93(0.37f, 0.0f, 0.63f, 1.0f);

    @dza
    public static final en4 h = new b93(0.32f, 0.0f, 0.67f, 0.0f);

    @dza
    public static final en4 i = new b93(0.33f, 1.0f, 0.68f, 1.0f);

    @dza
    public static final en4 j = new b93(0.65f, 0.0f, 0.35f, 1.0f);

    @dza
    public static final en4 k = new b93(0.64f, 0.0f, 0.78f, 0.0f);

    @dza
    public static final en4 l = new b93(0.22f, 1.0f, 0.36f, 1.0f);

    @dza
    public static final en4 m = new b93(0.83f, 0.0f, 0.17f, 1.0f);

    @dza
    public static final en4 n = new b93(0.55f, 0.0f, 1.0f, 0.45f);

    @dza
    public static final en4 o = new b93(0.0f, 0.55f, 0.45f, 1.0f);

    @dza
    public static final en4 p = new b93(0.85f, 0.0f, 0.15f, 1.0f);

    @dza
    public static final en4 q = new b93(0.11f, 0.0f, 0.5f, 0.0f);

    @dza
    public static final en4 r = new b93(0.5f, 1.0f, 0.89f, 1.0f);

    @dza
    public static final en4 s = new b93(0.45f, 0.0f, 0.55f, 1.0f);

    @dza
    public static final en4 t = new b93(0.5f, 0.0f, 0.75f, 0.0f);

    @dza
    public static final en4 u = new b93(0.25f, 1.0f, 0.5f, 1.0f);

    @dza
    public static final en4 v = new b93(0.76f, 0.0f, 0.24f, 1.0f);

    @dza
    public static final en4 w = new b93(0.7f, 0.0f, 0.84f, 0.0f);

    @dza
    public static final en4 x = new b93(0.16f, 1.0f, 0.3f, 1.0f);

    @dza
    public static final en4 y = new b93(0.87f, 0.0f, 0.13f, 1.0f);

    @dza
    public static final en4 z = new b93(0.36f, 0.0f, 0.66f, -0.56f);

    @dza
    public static final en4 A = new b93(0.34f, 1.56f, 0.64f, 1.0f);

    @dza
    public static final en4 B = new b93(0.68f, -0.6f, 0.32f, 1.6f);

    @dza
    public static final en4 C = new en4() { // from class: fn4
        @Override // defpackage.en4
        public final float transform(float f2) {
            return ln4.EaseInElastic$lambda$0(f2);
        }
    };

    @dza
    public static final en4 D = new en4() { // from class: gn4
        @Override // defpackage.en4
        public final float transform(float f2) {
            return ln4.EaseOutElastic$lambda$1(f2);
        }
    };

    @dza
    public static final en4 E = new en4() { // from class: hn4
        @Override // defpackage.en4
        public final float transform(float f2) {
            return ln4.EaseInOutElastic$lambda$2(f2);
        }
    };

    @dza
    public static final en4 F = new en4() { // from class: in4
        @Override // defpackage.en4
        public final float transform(float f2) {
            return ln4.EaseOutBounce$lambda$3(f2);
        }
    };

    @dza
    public static final en4 G = new en4() { // from class: jn4
        @Override // defpackage.en4
        public final float transform(float f2) {
            return ln4.EaseInBounce$lambda$4(f2);
        }
    };

    @dza
    public static final en4 H = new en4() { // from class: kn4
        @Override // defpackage.en4
        public final float transform(float f2) {
            return ln4.EaseInOutBounce$lambda$5(f2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final float EaseInBounce$lambda$4(float f2) {
        return 1 - F.transform(1.0f - f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float EaseInElastic$lambda$0(float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        if (f2 == 1.0f) {
            return 1.0f;
        }
        float f3 = f2 * 10.0f;
        return (float) (((double) (-((float) Math.pow(2.0f, f3 - 10.0f)))) * Math.sin(((double) (f3 - 10.75f)) * 2.0943951023931953d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float EaseInOutBounce$lambda$5(float f2) {
        return (((double) f2) < 0.5d ? 1 - F.transform(1.0f - (f2 * 2.0f)) : 1 + F.transform((f2 * 2.0f) - 1.0f)) / 2.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float EaseInOutElastic$lambda$2(float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        if (f2 == 1.0f) {
            return 1.0f;
        }
        if (0.0f > f2 || f2 > 0.5f) {
            double d2 = 2.0f;
            return ((float) ((((double) ((float) Math.pow(d2, ((-20.0f) * f2) + 10.0f))) * Math.sin(((double) ((f2 * 20.0f) - 11.125f)) * 1.3962634015954636d)) / d2)) + 1.0f;
        }
        double d3 = 2.0f;
        float f3 = f2 * 20.0f;
        return (float) ((-(((double) ((float) Math.pow(d3, f3 - 10.0f))) * Math.sin(((double) (f3 - 11.125f)) * 1.3962634015954636d))) / d3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float EaseOutBounce$lambda$3(float f2) {
        float f3;
        float f4;
        if (f2 < 0.36363637f) {
            return 7.5625f * f2 * f2;
        }
        if (f2 < 0.72727275f) {
            float f5 = f2 - 0.54545456f;
            f3 = 7.5625f * f5 * f5;
            f4 = 0.75f;
        } else if (f2 < 0.90909094f) {
            float f6 = f2 - 0.8181818f;
            f3 = 7.5625f * f6 * f6;
            f4 = 0.9375f;
        } else {
            float f7 = f2 - 0.95454544f;
            f3 = 7.5625f * f7 * f7;
            f4 = 0.984375f;
        }
        return f3 + f4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float EaseOutElastic$lambda$1(float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        if (f2 == 1.0f) {
            return 1.0f;
        }
        return (float) ((((double) ((float) Math.pow(2.0f, (-10.0f) * f2))) * Math.sin(((double) ((f2 * 10.0f) - 0.75f)) * 2.0943951023931953d)) + ((double) 1.0f));
    }

    @dza
    public static final en4 getEase() {
        return a;
    }

    @dza
    public static final en4 getEaseIn() {
        return c;
    }

    @dza
    public static final en4 getEaseInBack() {
        return z;
    }

    @dza
    public static final en4 getEaseInBounce() {
        return G;
    }

    @dza
    public static final en4 getEaseInCirc() {
        return n;
    }

    @dza
    public static final en4 getEaseInCubic() {
        return h;
    }

    @dza
    public static final en4 getEaseInElastic() {
        return C;
    }

    @dza
    public static final en4 getEaseInExpo() {
        return w;
    }

    @dza
    public static final en4 getEaseInOut() {
        return d;
    }

    @dza
    public static final en4 getEaseInOutBack() {
        return B;
    }

    @dza
    public static final en4 getEaseInOutBounce() {
        return H;
    }

    @dza
    public static final en4 getEaseInOutCirc() {
        return p;
    }

    @dza
    public static final en4 getEaseInOutCubic() {
        return j;
    }

    @dza
    public static final en4 getEaseInOutElastic() {
        return E;
    }

    @dza
    public static final en4 getEaseInOutExpo() {
        return y;
    }

    @dza
    public static final en4 getEaseInOutQuad() {
        return s;
    }

    @dza
    public static final en4 getEaseInOutQuart() {
        return v;
    }

    @dza
    public static final en4 getEaseInOutQuint() {
        return m;
    }

    @dza
    public static final en4 getEaseInOutSine() {
        return g;
    }

    @dza
    public static final en4 getEaseInQuad() {
        return q;
    }

    @dza
    public static final en4 getEaseInQuart() {
        return t;
    }

    @dza
    public static final en4 getEaseInQuint() {
        return k;
    }

    @dza
    public static final en4 getEaseInSine() {
        return e;
    }

    @dza
    public static final en4 getEaseOut() {
        return b;
    }

    @dza
    public static final en4 getEaseOutBack() {
        return A;
    }

    @dza
    public static final en4 getEaseOutBounce() {
        return F;
    }

    @dza
    public static final en4 getEaseOutCirc() {
        return o;
    }

    @dza
    public static final en4 getEaseOutCubic() {
        return i;
    }

    @dza
    public static final en4 getEaseOutElastic() {
        return D;
    }

    @dza
    public static final en4 getEaseOutExpo() {
        return x;
    }

    @dza
    public static final en4 getEaseOutQuad() {
        return r;
    }

    @dza
    public static final en4 getEaseOutQuart() {
        return u;
    }

    @dza
    public static final en4 getEaseOutQuint() {
        return l;
    }

    @dza
    public static final en4 getEaseOutSine() {
        return f;
    }
}
