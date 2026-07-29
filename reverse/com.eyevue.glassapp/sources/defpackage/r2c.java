package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public abstract class r2c {
    public final boolean a;
    public final boolean b;

    @bk7
    public static final class a extends r2c {
        public final float c;
        public final float d;
        public final float e;
        public final boolean f;
        public final boolean g;
        public final float h;
        public final float i;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
            boolean z3 = false;
            super(z3, z3, 3, null);
            this.c = f;
            this.d = f2;
            this.e = f3;
            this.f = z;
            this.g = z2;
            this.h = f4;
            this.i = f5;
        }

        public static /* synthetic */ a copy$default(a aVar, float f, float f2, float f3, boolean z, boolean z2, float f4, float f5, int i, Object obj) {
            if ((i & 1) != 0) {
                f = aVar.c;
            }
            if ((i & 2) != 0) {
                f2 = aVar.d;
            }
            float f6 = f2;
            if ((i & 4) != 0) {
                f3 = aVar.e;
            }
            float f7 = f3;
            if ((i & 8) != 0) {
                z = aVar.f;
            }
            boolean z3 = z;
            if ((i & 16) != 0) {
                z2 = aVar.g;
            }
            boolean z4 = z2;
            if ((i & 32) != 0) {
                f4 = aVar.h;
            }
            float f8 = f4;
            if ((i & 64) != 0) {
                f5 = aVar.i;
            }
            return aVar.copy(f, f6, f7, z3, z4, f8, f5);
        }

        public final float component1() {
            return this.c;
        }

        public final float component2() {
            return this.d;
        }

        public final float component3() {
            return this.e;
        }

        public final boolean component4() {
            return this.f;
        }

        public final boolean component5() {
            return this.g;
        }

        public final float component6() {
            return this.h;
        }

        public final float component7() {
            return this.i;
        }

        @dza
        public final a copy(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
            return new a(f, f2, f3, z, z2, f4, f5);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0 && Float.compare(this.e, aVar.e) == 0 && this.f == aVar.f && this.g == aVar.g && Float.compare(this.h, aVar.h) == 0 && Float.compare(this.i, aVar.i) == 0;
        }

        public final float getArcStartX() {
            return this.h;
        }

        public final float getArcStartY() {
            return this.i;
        }

        public final float getHorizontalEllipseRadius() {
            return this.c;
        }

        public final float getTheta() {
            return this.e;
        }

        public final float getVerticalEllipseRadius() {
            return this.d;
        }

        public int hashCode() {
            return (((((((((((Float.hashCode(this.c) * 31) + Float.hashCode(this.d)) * 31) + Float.hashCode(this.e)) * 31) + Boolean.hashCode(this.f)) * 31) + Boolean.hashCode(this.g)) * 31) + Float.hashCode(this.h)) * 31) + Float.hashCode(this.i);
        }

        public final boolean isMoreThanHalf() {
            return this.f;
        }

        public final boolean isPositiveArc() {
            return this.g;
        }

        @dza
        public String toString() {
            return "ArcTo(horizontalEllipseRadius=" + this.c + ", verticalEllipseRadius=" + this.d + ", theta=" + this.e + ", isMoreThanHalf=" + this.f + ", isPositiveArc=" + this.g + ", arcStartX=" + this.h + ", arcStartY=" + this.i + ')';
        }
    }

    @bk7
    public static final class b extends r2c {

        @dza
        public static final b c = new b();

        /* JADX WARN: Illegal instructions before constructor call */
        private b() {
            boolean z = false;
            super(z, z, 3, null);
        }
    }

    @bk7
    public static final class c extends r2c {
        public final float c;
        public final float d;
        public final float e;
        public final float f;
        public final float g;
        public final float h;

        public c(float f, float f2, float f3, float f4, float f5, float f6) {
            super(true, false, 2, null);
            this.c = f;
            this.d = f2;
            this.e = f3;
            this.f = f4;
            this.g = f5;
            this.h = f6;
        }

        public static /* synthetic */ c copy$default(c cVar, float f, float f2, float f3, float f4, float f5, float f6, int i, Object obj) {
            if ((i & 1) != 0) {
                f = cVar.c;
            }
            if ((i & 2) != 0) {
                f2 = cVar.d;
            }
            float f7 = f2;
            if ((i & 4) != 0) {
                f3 = cVar.e;
            }
            float f8 = f3;
            if ((i & 8) != 0) {
                f4 = cVar.f;
            }
            float f9 = f4;
            if ((i & 16) != 0) {
                f5 = cVar.g;
            }
            float f10 = f5;
            if ((i & 32) != 0) {
                f6 = cVar.h;
            }
            return cVar.copy(f, f7, f8, f9, f10, f6);
        }

        public final float component1() {
            return this.c;
        }

        public final float component2() {
            return this.d;
        }

        public final float component3() {
            return this.e;
        }

        public final float component4() {
            return this.f;
        }

        public final float component5() {
            return this.g;
        }

        public final float component6() {
            return this.h;
        }

        @dza
        public final c copy(float f, float f2, float f3, float f4, float f5, float f6) {
            return new c(f, f2, f3, f4, f5, f6);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Float.compare(this.c, cVar.c) == 0 && Float.compare(this.d, cVar.d) == 0 && Float.compare(this.e, cVar.e) == 0 && Float.compare(this.f, cVar.f) == 0 && Float.compare(this.g, cVar.g) == 0 && Float.compare(this.h, cVar.h) == 0;
        }

        public final float getX1() {
            return this.c;
        }

        public final float getX2() {
            return this.e;
        }

        public final float getX3() {
            return this.g;
        }

        public final float getY1() {
            return this.d;
        }

        public final float getY2() {
            return this.f;
        }

        public final float getY3() {
            return this.h;
        }

        public int hashCode() {
            return (((((((((Float.hashCode(this.c) * 31) + Float.hashCode(this.d)) * 31) + Float.hashCode(this.e)) * 31) + Float.hashCode(this.f)) * 31) + Float.hashCode(this.g)) * 31) + Float.hashCode(this.h);
        }

        @dza
        public String toString() {
            return "CurveTo(x1=" + this.c + ", y1=" + this.d + ", x2=" + this.e + ", y2=" + this.f + ", x3=" + this.g + ", y3=" + this.h + ')';
        }
    }

    @bk7
    public static final class d extends r2c {
        public final float c;

        /* JADX WARN: Illegal instructions before constructor call */
        public d(float f) {
            boolean z = false;
            super(z, z, 3, null);
            this.c = f;
        }

        public static /* synthetic */ d copy$default(d dVar, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = dVar.c;
            }
            return dVar.copy(f);
        }

        public final float component1() {
            return this.c;
        }

        @dza
        public final d copy(float f) {
            return new d(f);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Float.compare(this.c, ((d) obj).c) == 0;
        }

        public final float getX() {
            return this.c;
        }

        public int hashCode() {
            return Float.hashCode(this.c);
        }

        @dza
        public String toString() {
            return "HorizontalTo(x=" + this.c + ')';
        }
    }

    @bk7
    public static final class e extends r2c {
        public final float c;
        public final float d;

        /* JADX WARN: Illegal instructions before constructor call */
        public e(float f, float f2) {
            boolean z = false;
            super(z, z, 3, null);
            this.c = f;
            this.d = f2;
        }

        public static /* synthetic */ e copy$default(e eVar, float f, float f2, int i, Object obj) {
            if ((i & 1) != 0) {
                f = eVar.c;
            }
            if ((i & 2) != 0) {
                f2 = eVar.d;
            }
            return eVar.copy(f, f2);
        }

        public final float component1() {
            return this.c;
        }

        public final float component2() {
            return this.d;
        }

        @dza
        public final e copy(float f, float f2) {
            return new e(f, f2);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Float.compare(this.c, eVar.c) == 0 && Float.compare(this.d, eVar.d) == 0;
        }

        public final float getX() {
            return this.c;
        }

        public final float getY() {
            return this.d;
        }

        public int hashCode() {
            return (Float.hashCode(this.c) * 31) + Float.hashCode(this.d);
        }

        @dza
        public String toString() {
            return "LineTo(x=" + this.c + ", y=" + this.d + ')';
        }
    }

    @bk7
    public static final class f extends r2c {
        public final float c;
        public final float d;

        /* JADX WARN: Illegal instructions before constructor call */
        public f(float f, float f2) {
            boolean z = false;
            super(z, z, 3, null);
            this.c = f;
            this.d = f2;
        }

        public static /* synthetic */ f copy$default(f fVar, float f, float f2, int i, Object obj) {
            if ((i & 1) != 0) {
                f = fVar.c;
            }
            if ((i & 2) != 0) {
                f2 = fVar.d;
            }
            return fVar.copy(f, f2);
        }

        public final float component1() {
            return this.c;
        }

        public final float component2() {
            return this.d;
        }

        @dza
        public final f copy(float f, float f2) {
            return new f(f, f2);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Float.compare(this.c, fVar.c) == 0 && Float.compare(this.d, fVar.d) == 0;
        }

        public final float getX() {
            return this.c;
        }

        public final float getY() {
            return this.d;
        }

        public int hashCode() {
            return (Float.hashCode(this.c) * 31) + Float.hashCode(this.d);
        }

        @dza
        public String toString() {
            return "MoveTo(x=" + this.c + ", y=" + this.d + ')';
        }
    }

    @bk7
    public static final class g extends r2c {
        public final float c;
        public final float d;
        public final float e;
        public final float f;

        public g(float f, float f2, float f3, float f4) {
            super(false, true, 1 == true ? 1 : 0, null);
            this.c = f;
            this.d = f2;
            this.e = f3;
            this.f = f4;
        }

        public static /* synthetic */ g copy$default(g gVar, float f, float f2, float f3, float f4, int i, Object obj) {
            if ((i & 1) != 0) {
                f = gVar.c;
            }
            if ((i & 2) != 0) {
                f2 = gVar.d;
            }
            if ((i & 4) != 0) {
                f3 = gVar.e;
            }
            if ((i & 8) != 0) {
                f4 = gVar.f;
            }
            return gVar.copy(f, f2, f3, f4);
        }

        public final float component1() {
            return this.c;
        }

        public final float component2() {
            return this.d;
        }

        public final float component3() {
            return this.e;
        }

        public final float component4() {
            return this.f;
        }

        @dza
        public final g copy(float f, float f2, float f3, float f4) {
            return new g(f, f2, f3, f4);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Float.compare(this.c, gVar.c) == 0 && Float.compare(this.d, gVar.d) == 0 && Float.compare(this.e, gVar.e) == 0 && Float.compare(this.f, gVar.f) == 0;
        }

        public final float getX1() {
            return this.c;
        }

        public final float getX2() {
            return this.e;
        }

        public final float getY1() {
            return this.d;
        }

        public final float getY2() {
            return this.f;
        }

        public int hashCode() {
            return (((((Float.hashCode(this.c) * 31) + Float.hashCode(this.d)) * 31) + Float.hashCode(this.e)) * 31) + Float.hashCode(this.f);
        }

        @dza
        public String toString() {
            return "QuadTo(x1=" + this.c + ", y1=" + this.d + ", x2=" + this.e + ", y2=" + this.f + ')';
        }
    }

    @bk7
    public static final class h extends r2c {
        public final float c;
        public final float d;
        public final float e;
        public final float f;

        public h(float f, float f2, float f3, float f4) {
            super(true, false, 2, null);
            this.c = f;
            this.d = f2;
            this.e = f3;
            this.f = f4;
        }

        public static /* synthetic */ h copy$default(h hVar, float f, float f2, float f3, float f4, int i, Object obj) {
            if ((i & 1) != 0) {
                f = hVar.c;
            }
            if ((i & 2) != 0) {
                f2 = hVar.d;
            }
            if ((i & 4) != 0) {
                f3 = hVar.e;
            }
            if ((i & 8) != 0) {
                f4 = hVar.f;
            }
            return hVar.copy(f, f2, f3, f4);
        }

        public final float component1() {
            return this.c;
        }

        public final float component2() {
            return this.d;
        }

        public final float component3() {
            return this.e;
        }

        public final float component4() {
            return this.f;
        }

        @dza
        public final h copy(float f, float f2, float f3, float f4) {
            return new h(f, f2, f3, f4);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Float.compare(this.c, hVar.c) == 0 && Float.compare(this.d, hVar.d) == 0 && Float.compare(this.e, hVar.e) == 0 && Float.compare(this.f, hVar.f) == 0;
        }

        public final float getX1() {
            return this.c;
        }

        public final float getX2() {
            return this.e;
        }

        public final float getY1() {
            return this.d;
        }

        public final float getY2() {
            return this.f;
        }

        public int hashCode() {
            return (((((Float.hashCode(this.c) * 31) + Float.hashCode(this.d)) * 31) + Float.hashCode(this.e)) * 31) + Float.hashCode(this.f);
        }

        @dza
        public String toString() {
            return "ReflectiveCurveTo(x1=" + this.c + ", y1=" + this.d + ", x2=" + this.e + ", y2=" + this.f + ')';
        }
    }

    @bk7
    public static final class i extends r2c {
        public final float c;
        public final float d;

        public i(float f, float f2) {
            super(false, true, 1 == true ? 1 : 0, null);
            this.c = f;
            this.d = f2;
        }

        public static /* synthetic */ i copy$default(i iVar, float f, float f2, int i, Object obj) {
            if ((i & 1) != 0) {
                f = iVar.c;
            }
            if ((i & 2) != 0) {
                f2 = iVar.d;
            }
            return iVar.copy(f, f2);
        }

        public final float component1() {
            return this.c;
        }

        public final float component2() {
            return this.d;
        }

        @dza
        public final i copy(float f, float f2) {
            return new i(f, f2);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Float.compare(this.c, iVar.c) == 0 && Float.compare(this.d, iVar.d) == 0;
        }

        public final float getX() {
            return this.c;
        }

        public final float getY() {
            return this.d;
        }

        public int hashCode() {
            return (Float.hashCode(this.c) * 31) + Float.hashCode(this.d);
        }

        @dza
        public String toString() {
            return "ReflectiveQuadTo(x=" + this.c + ", y=" + this.d + ')';
        }
    }

    @bk7
    public static final class j extends r2c {
        public final float c;
        public final float d;
        public final float e;
        public final boolean f;
        public final boolean g;
        public final float h;
        public final float i;

        /* JADX WARN: Illegal instructions before constructor call */
        public j(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
            boolean z3 = false;
            super(z3, z3, 3, null);
            this.c = f;
            this.d = f2;
            this.e = f3;
            this.f = z;
            this.g = z2;
            this.h = f4;
            this.i = f5;
        }

        public static /* synthetic */ j copy$default(j jVar, float f, float f2, float f3, boolean z, boolean z2, float f4, float f5, int i, Object obj) {
            if ((i & 1) != 0) {
                f = jVar.c;
            }
            if ((i & 2) != 0) {
                f2 = jVar.d;
            }
            float f6 = f2;
            if ((i & 4) != 0) {
                f3 = jVar.e;
            }
            float f7 = f3;
            if ((i & 8) != 0) {
                z = jVar.f;
            }
            boolean z3 = z;
            if ((i & 16) != 0) {
                z2 = jVar.g;
            }
            boolean z4 = z2;
            if ((i & 32) != 0) {
                f4 = jVar.h;
            }
            float f8 = f4;
            if ((i & 64) != 0) {
                f5 = jVar.i;
            }
            return jVar.copy(f, f6, f7, z3, z4, f8, f5);
        }

        public final float component1() {
            return this.c;
        }

        public final float component2() {
            return this.d;
        }

        public final float component3() {
            return this.e;
        }

        public final boolean component4() {
            return this.f;
        }

        public final boolean component5() {
            return this.g;
        }

        public final float component6() {
            return this.h;
        }

        public final float component7() {
            return this.i;
        }

        @dza
        public final j copy(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
            return new j(f, f2, f3, z, z2, f4, f5);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Float.compare(this.c, jVar.c) == 0 && Float.compare(this.d, jVar.d) == 0 && Float.compare(this.e, jVar.e) == 0 && this.f == jVar.f && this.g == jVar.g && Float.compare(this.h, jVar.h) == 0 && Float.compare(this.i, jVar.i) == 0;
        }

        public final float getArcStartDx() {
            return this.h;
        }

        public final float getArcStartDy() {
            return this.i;
        }

        public final float getHorizontalEllipseRadius() {
            return this.c;
        }

        public final float getTheta() {
            return this.e;
        }

        public final float getVerticalEllipseRadius() {
            return this.d;
        }

        public int hashCode() {
            return (((((((((((Float.hashCode(this.c) * 31) + Float.hashCode(this.d)) * 31) + Float.hashCode(this.e)) * 31) + Boolean.hashCode(this.f)) * 31) + Boolean.hashCode(this.g)) * 31) + Float.hashCode(this.h)) * 31) + Float.hashCode(this.i);
        }

        public final boolean isMoreThanHalf() {
            return this.f;
        }

        public final boolean isPositiveArc() {
            return this.g;
        }

        @dza
        public String toString() {
            return "RelativeArcTo(horizontalEllipseRadius=" + this.c + ", verticalEllipseRadius=" + this.d + ", theta=" + this.e + ", isMoreThanHalf=" + this.f + ", isPositiveArc=" + this.g + ", arcStartDx=" + this.h + ", arcStartDy=" + this.i + ')';
        }
    }

    @bk7
    public static final class k extends r2c {
        public final float c;
        public final float d;
        public final float e;
        public final float f;
        public final float g;
        public final float h;

        public k(float f, float f2, float f3, float f4, float f5, float f6) {
            super(true, false, 2, null);
            this.c = f;
            this.d = f2;
            this.e = f3;
            this.f = f4;
            this.g = f5;
            this.h = f6;
        }

        public static /* synthetic */ k copy$default(k kVar, float f, float f2, float f3, float f4, float f5, float f6, int i, Object obj) {
            if ((i & 1) != 0) {
                f = kVar.c;
            }
            if ((i & 2) != 0) {
                f2 = kVar.d;
            }
            float f7 = f2;
            if ((i & 4) != 0) {
                f3 = kVar.e;
            }
            float f8 = f3;
            if ((i & 8) != 0) {
                f4 = kVar.f;
            }
            float f9 = f4;
            if ((i & 16) != 0) {
                f5 = kVar.g;
            }
            float f10 = f5;
            if ((i & 32) != 0) {
                f6 = kVar.h;
            }
            return kVar.copy(f, f7, f8, f9, f10, f6);
        }

        public final float component1() {
            return this.c;
        }

        public final float component2() {
            return this.d;
        }

        public final float component3() {
            return this.e;
        }

        public final float component4() {
            return this.f;
        }

        public final float component5() {
            return this.g;
        }

        public final float component6() {
            return this.h;
        }

        @dza
        public final k copy(float f, float f2, float f3, float f4, float f5, float f6) {
            return new k(f, f2, f3, f4, f5, f6);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return Float.compare(this.c, kVar.c) == 0 && Float.compare(this.d, kVar.d) == 0 && Float.compare(this.e, kVar.e) == 0 && Float.compare(this.f, kVar.f) == 0 && Float.compare(this.g, kVar.g) == 0 && Float.compare(this.h, kVar.h) == 0;
        }

        public final float getDx1() {
            return this.c;
        }

        public final float getDx2() {
            return this.e;
        }

        public final float getDx3() {
            return this.g;
        }

        public final float getDy1() {
            return this.d;
        }

        public final float getDy2() {
            return this.f;
        }

        public final float getDy3() {
            return this.h;
        }

        public int hashCode() {
            return (((((((((Float.hashCode(this.c) * 31) + Float.hashCode(this.d)) * 31) + Float.hashCode(this.e)) * 31) + Float.hashCode(this.f)) * 31) + Float.hashCode(this.g)) * 31) + Float.hashCode(this.h);
        }

        @dza
        public String toString() {
            return "RelativeCurveTo(dx1=" + this.c + ", dy1=" + this.d + ", dx2=" + this.e + ", dy2=" + this.f + ", dx3=" + this.g + ", dy3=" + this.h + ')';
        }
    }

    @bk7
    public static final class l extends r2c {
        public final float c;

        /* JADX WARN: Illegal instructions before constructor call */
        public l(float f) {
            boolean z = false;
            super(z, z, 3, null);
            this.c = f;
        }

        public static /* synthetic */ l copy$default(l lVar, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = lVar.c;
            }
            return lVar.copy(f);
        }

        public final float component1() {
            return this.c;
        }

        @dza
        public final l copy(float f) {
            return new l(f);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof l) && Float.compare(this.c, ((l) obj).c) == 0;
        }

        public final float getDx() {
            return this.c;
        }

        public int hashCode() {
            return Float.hashCode(this.c);
        }

        @dza
        public String toString() {
            return "RelativeHorizontalTo(dx=" + this.c + ')';
        }
    }

    @bk7
    public static final class m extends r2c {
        public final float c;
        public final float d;

        /* JADX WARN: Illegal instructions before constructor call */
        public m(float f, float f2) {
            boolean z = false;
            super(z, z, 3, null);
            this.c = f;
            this.d = f2;
        }

        public static /* synthetic */ m copy$default(m mVar, float f, float f2, int i, Object obj) {
            if ((i & 1) != 0) {
                f = mVar.c;
            }
            if ((i & 2) != 0) {
                f2 = mVar.d;
            }
            return mVar.copy(f, f2);
        }

        public final float component1() {
            return this.c;
        }

        public final float component2() {
            return this.d;
        }

        @dza
        public final m copy(float f, float f2) {
            return new m(f, f2);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            m mVar = (m) obj;
            return Float.compare(this.c, mVar.c) == 0 && Float.compare(this.d, mVar.d) == 0;
        }

        public final float getDx() {
            return this.c;
        }

        public final float getDy() {
            return this.d;
        }

        public int hashCode() {
            return (Float.hashCode(this.c) * 31) + Float.hashCode(this.d);
        }

        @dza
        public String toString() {
            return "RelativeLineTo(dx=" + this.c + ", dy=" + this.d + ')';
        }
    }

    @bk7
    public static final class n extends r2c {
        public final float c;
        public final float d;

        /* JADX WARN: Illegal instructions before constructor call */
        public n(float f, float f2) {
            boolean z = false;
            super(z, z, 3, null);
            this.c = f;
            this.d = f2;
        }

        public static /* synthetic */ n copy$default(n nVar, float f, float f2, int i, Object obj) {
            if ((i & 1) != 0) {
                f = nVar.c;
            }
            if ((i & 2) != 0) {
                f2 = nVar.d;
            }
            return nVar.copy(f, f2);
        }

        public final float component1() {
            return this.c;
        }

        public final float component2() {
            return this.d;
        }

        @dza
        public final n copy(float f, float f2) {
            return new n(f, f2);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof n)) {
                return false;
            }
            n nVar = (n) obj;
            return Float.compare(this.c, nVar.c) == 0 && Float.compare(this.d, nVar.d) == 0;
        }

        public final float getDx() {
            return this.c;
        }

        public final float getDy() {
            return this.d;
        }

        public int hashCode() {
            return (Float.hashCode(this.c) * 31) + Float.hashCode(this.d);
        }

        @dza
        public String toString() {
            return "RelativeMoveTo(dx=" + this.c + ", dy=" + this.d + ')';
        }
    }

    @bk7
    public static final class o extends r2c {
        public final float c;
        public final float d;
        public final float e;
        public final float f;

        public o(float f, float f2, float f3, float f4) {
            super(false, true, 1 == true ? 1 : 0, null);
            this.c = f;
            this.d = f2;
            this.e = f3;
            this.f = f4;
        }

        public static /* synthetic */ o copy$default(o oVar, float f, float f2, float f3, float f4, int i, Object obj) {
            if ((i & 1) != 0) {
                f = oVar.c;
            }
            if ((i & 2) != 0) {
                f2 = oVar.d;
            }
            if ((i & 4) != 0) {
                f3 = oVar.e;
            }
            if ((i & 8) != 0) {
                f4 = oVar.f;
            }
            return oVar.copy(f, f2, f3, f4);
        }

        public final float component1() {
            return this.c;
        }

        public final float component2() {
            return this.d;
        }

        public final float component3() {
            return this.e;
        }

        public final float component4() {
            return this.f;
        }

        @dza
        public final o copy(float f, float f2, float f3, float f4) {
            return new o(f, f2, f3, f4);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof o)) {
                return false;
            }
            o oVar = (o) obj;
            return Float.compare(this.c, oVar.c) == 0 && Float.compare(this.d, oVar.d) == 0 && Float.compare(this.e, oVar.e) == 0 && Float.compare(this.f, oVar.f) == 0;
        }

        public final float getDx1() {
            return this.c;
        }

        public final float getDx2() {
            return this.e;
        }

        public final float getDy1() {
            return this.d;
        }

        public final float getDy2() {
            return this.f;
        }

        public int hashCode() {
            return (((((Float.hashCode(this.c) * 31) + Float.hashCode(this.d)) * 31) + Float.hashCode(this.e)) * 31) + Float.hashCode(this.f);
        }

        @dza
        public String toString() {
            return "RelativeQuadTo(dx1=" + this.c + ", dy1=" + this.d + ", dx2=" + this.e + ", dy2=" + this.f + ')';
        }
    }

    @bk7
    public static final class p extends r2c {
        public final float c;
        public final float d;
        public final float e;
        public final float f;

        public p(float f, float f2, float f3, float f4) {
            super(true, false, 2, null);
            this.c = f;
            this.d = f2;
            this.e = f3;
            this.f = f4;
        }

        public static /* synthetic */ p copy$default(p pVar, float f, float f2, float f3, float f4, int i, Object obj) {
            if ((i & 1) != 0) {
                f = pVar.c;
            }
            if ((i & 2) != 0) {
                f2 = pVar.d;
            }
            if ((i & 4) != 0) {
                f3 = pVar.e;
            }
            if ((i & 8) != 0) {
                f4 = pVar.f;
            }
            return pVar.copy(f, f2, f3, f4);
        }

        public final float component1() {
            return this.c;
        }

        public final float component2() {
            return this.d;
        }

        public final float component3() {
            return this.e;
        }

        public final float component4() {
            return this.f;
        }

        @dza
        public final p copy(float f, float f2, float f3, float f4) {
            return new p(f, f2, f3, f4);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof p)) {
                return false;
            }
            p pVar = (p) obj;
            return Float.compare(this.c, pVar.c) == 0 && Float.compare(this.d, pVar.d) == 0 && Float.compare(this.e, pVar.e) == 0 && Float.compare(this.f, pVar.f) == 0;
        }

        public final float getDx1() {
            return this.c;
        }

        public final float getDx2() {
            return this.e;
        }

        public final float getDy1() {
            return this.d;
        }

        public final float getDy2() {
            return this.f;
        }

        public int hashCode() {
            return (((((Float.hashCode(this.c) * 31) + Float.hashCode(this.d)) * 31) + Float.hashCode(this.e)) * 31) + Float.hashCode(this.f);
        }

        @dza
        public String toString() {
            return "RelativeReflectiveCurveTo(dx1=" + this.c + ", dy1=" + this.d + ", dx2=" + this.e + ", dy2=" + this.f + ')';
        }
    }

    @bk7
    public static final class q extends r2c {
        public final float c;
        public final float d;

        public q(float f, float f2) {
            super(false, true, 1 == true ? 1 : 0, null);
            this.c = f;
            this.d = f2;
        }

        public static /* synthetic */ q copy$default(q qVar, float f, float f2, int i, Object obj) {
            if ((i & 1) != 0) {
                f = qVar.c;
            }
            if ((i & 2) != 0) {
                f2 = qVar.d;
            }
            return qVar.copy(f, f2);
        }

        public final float component1() {
            return this.c;
        }

        public final float component2() {
            return this.d;
        }

        @dza
        public final q copy(float f, float f2) {
            return new q(f, f2);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof q)) {
                return false;
            }
            q qVar = (q) obj;
            return Float.compare(this.c, qVar.c) == 0 && Float.compare(this.d, qVar.d) == 0;
        }

        public final float getDx() {
            return this.c;
        }

        public final float getDy() {
            return this.d;
        }

        public int hashCode() {
            return (Float.hashCode(this.c) * 31) + Float.hashCode(this.d);
        }

        @dza
        public String toString() {
            return "RelativeReflectiveQuadTo(dx=" + this.c + ", dy=" + this.d + ')';
        }
    }

    @bk7
    public static final class r extends r2c {
        public final float c;

        /* JADX WARN: Illegal instructions before constructor call */
        public r(float f) {
            boolean z = false;
            super(z, z, 3, null);
            this.c = f;
        }

        public static /* synthetic */ r copy$default(r rVar, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = rVar.c;
            }
            return rVar.copy(f);
        }

        public final float component1() {
            return this.c;
        }

        @dza
        public final r copy(float f) {
            return new r(f);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof r) && Float.compare(this.c, ((r) obj).c) == 0;
        }

        public final float getDy() {
            return this.c;
        }

        public int hashCode() {
            return Float.hashCode(this.c);
        }

        @dza
        public String toString() {
            return "RelativeVerticalTo(dy=" + this.c + ')';
        }
    }

    @bk7
    public static final class s extends r2c {
        public final float c;

        /* JADX WARN: Illegal instructions before constructor call */
        public s(float f) {
            boolean z = false;
            super(z, z, 3, null);
            this.c = f;
        }

        public static /* synthetic */ s copy$default(s sVar, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = sVar.c;
            }
            return sVar.copy(f);
        }

        public final float component1() {
            return this.c;
        }

        @dza
        public final s copy(float f) {
            return new s(f);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof s) && Float.compare(this.c, ((s) obj).c) == 0;
        }

        public final float getY() {
            return this.c;
        }

        public int hashCode() {
            return Float.hashCode(this.c);
        }

        @dza
        public String toString() {
            return "VerticalTo(y=" + this.c + ')';
        }
    }

    public /* synthetic */ r2c(boolean z, boolean z2, oo3 oo3Var) {
        this(z, z2);
    }

    public final boolean isCurve() {
        return this.a;
    }

    public final boolean isQuad() {
        return this.b;
    }

    private r2c(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public /* synthetic */ r2c(boolean z, boolean z2, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, null);
    }
}
