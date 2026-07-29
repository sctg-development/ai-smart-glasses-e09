package com.google.android.material.carousel;

import defpackage.it5;
import defpackage.kya;
import defpackage.qy;
import defpackage.vn1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final float a;
    public final List<c> b;
    public final int c;
    public final int d;

    public static final class b {
        public static final int h = -1;
        public static final float i = Float.MIN_VALUE;
        public final float a;
        public c c;
        public c d;
        public final List<c> b = new ArrayList();
        public int e = -1;
        public int f = -1;
        public float g = 0.0f;

        public b(float f) {
            this.a = f;
        }

        private static float calculateKeylineLocationForItemPosition(float f, float f2, int i2, int i3) {
            return (f - (i2 * f2)) + (i3 * f2);
        }

        @vn1
        @kya
        public b a(float f, @it5(from = 0.0d, to = 1.0d) float f2, float f3) {
            return b(f, f2, f3, false);
        }

        @vn1
        @kya
        public b b(float f, @it5(from = 0.0d, to = 1.0d) float f2, float f3, boolean z) {
            if (f3 <= 0.0f) {
                return this;
            }
            c cVar = new c(Float.MIN_VALUE, f, f2, f3);
            if (z) {
                if (this.c == null) {
                    this.c = cVar;
                    this.e = this.b.size();
                }
                if (this.f != -1 && this.b.size() - this.f > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f3 != this.c.d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.d = cVar;
                this.f = this.b.size();
            } else {
                if (this.c == null && cVar.d < this.g) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.d != null && cVar.d > this.g) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.g = cVar.d;
            this.b.add(cVar);
            return this;
        }

        @vn1
        @kya
        public b c(float f, @it5(from = 0.0d, to = 1.0d) float f2, float f3, int i2) {
            return d(f, f2, f3, i2, false);
        }

        @vn1
        @kya
        public b d(float f, @it5(from = 0.0d, to = 1.0d) float f2, float f3, int i2, boolean z) {
            if (i2 > 0 && f3 > 0.0f) {
                for (int i3 = 0; i3 < i2; i3++) {
                    b((i3 * f3) + f, f2, f3, z);
                }
            }
            return this;
        }

        @kya
        public a e() {
            if (this.c == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < this.b.size(); i2++) {
                c cVar = this.b.get(i2);
                arrayList.add(new c(calculateKeylineLocationForItemPosition(this.c.b, this.a, this.e, i2), cVar.b, cVar.c, cVar.d));
            }
            return new a(this.a, arrayList, this.e, this.f);
        }
    }

    public static final class c {
        public final float a;
        public final float b;
        public final float c;
        public final float d;

        public c(float f, float f2, float f3, float f4) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
        }

        public static c a(c cVar, c cVar2, @it5(from = 0.0d, to = 1.0d) float f) {
            return new c(qy.lerp(cVar.a, cVar2.a, f), qy.lerp(cVar.b, cVar2.b, f), qy.lerp(cVar.c, cVar2.c, f), qy.lerp(cVar.d, cVar2.d, f));
        }
    }

    public static a i(a aVar, a aVar2, float f) {
        if (aVar.d() != aVar2.d()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List<c> listE = aVar.e();
        List<c> listE2 = aVar2.e();
        if (listE.size() != listE2.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < aVar.e().size(); i++) {
            arrayList.add(c.a(listE.get(i), listE2.get(i), f));
        }
        return new a(aVar.d(), arrayList, qy.lerp(aVar.b(), aVar2.b(), f), qy.lerp(aVar.g(), aVar2.g(), f));
    }

    public static a j(a aVar) {
        b bVar = new b(aVar.d());
        float f = aVar.c().b - (aVar.c().d / 2.0f);
        int size = aVar.e().size() - 1;
        while (size >= 0) {
            c cVar = aVar.e().get(size);
            bVar.b((cVar.d / 2.0f) + f, cVar.c, cVar.d, size >= aVar.b() && size <= aVar.g());
            f += cVar.d;
            size--;
        }
        return bVar.e();
    }

    public c a() {
        return this.b.get(this.c);
    }

    public int b() {
        return this.c;
    }

    public c c() {
        return this.b.get(0);
    }

    public float d() {
        return this.a;
    }

    public List<c> e() {
        return this.b;
    }

    public c f() {
        return this.b.get(this.d);
    }

    public int g() {
        return this.d;
    }

    public c h() {
        List<c> list = this.b;
        return list.get(list.size() - 1);
    }

    private a(float f, List<c> list, int i, int i2) {
        this.a = f;
        this.b = Collections.unmodifiableList(list);
        this.c = i;
        this.d = i2;
    }
}
