package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface w1c {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        private a() {
        }

        @dza
        /* JADX INFO: renamed from: combine-xh6zSI8, reason: not valid java name */
        public final w1c m4995combinexh6zSI8(int i, @dza w1c w1cVar, @dza w1c w1cVar2) {
            w1c w1cVarPath = hu.Path();
            if (w1cVarPath.mo782opN5in7k0(w1cVar, w1cVar2, i)) {
                return w1cVarPath;
            }
            throw new IllegalArgumentException("Path.combine() failed.  This may be due an invalid path; in particular, check for NaN values.");
        }
    }

    public static final class b {
        @dza
        @Deprecated
        public static w1c and(@dza w1c w1cVar, @dza w1c w1cVar2) {
            return w1c.super.and(w1cVar2);
        }

        @Deprecated
        public static void arcToRad(@dza w1c w1cVar, @dza ocd ocdVar, float f, float f2, boolean z) {
            w1c.super.arcToRad(ocdVar, f, f2, z);
        }

        @dza
        @Deprecated
        public static j2c iterator(@dza w1c w1cVar) {
            return w1c.super.iterator();
        }

        @dza
        @Deprecated
        public static w1c minus(@dza w1c w1cVar, @dza w1c w1cVar2) {
            return w1c.super.minus(w1cVar2);
        }

        @dza
        @Deprecated
        public static w1c or(@dza w1c w1cVar, @dza w1c w1cVar2) {
            return w1c.super.or(w1cVar2);
        }

        @dza
        @Deprecated
        public static w1c plus(@dza w1c w1cVar, @dza w1c w1cVar2) {
            return w1c.super.plus(w1cVar2);
        }

        @Deprecated
        public static void quadraticTo(@dza w1c w1cVar, float f, float f2, float f3, float f4) {
            w1c.super.quadraticTo(f, f2, f3, f4);
        }

        @Deprecated
        public static void relativeQuadraticTo(@dza w1c w1cVar, float f, float f2, float f3, float f4) {
            w1c.super.relativeQuadraticTo(f, f2, f3, f4);
        }

        @Deprecated
        public static void rewind(@dza w1c w1cVar) {
            w1c.super.rewind();
        }

        @Deprecated
        /* JADX INFO: renamed from: transform-58bKbWc, reason: not valid java name */
        public static void m4997transform58bKbWc(@dza w1c w1cVar, @dza float[] fArr) {
            w1c.super.mo784transform58bKbWc(fArr);
        }

        @dza
        @Deprecated
        public static w1c xor(@dza w1c w1cVar, @dza w1c w1cVar2) {
            return w1c.super.xor(w1cVar2);
        }

        @dza
        @Deprecated
        public static j2c iterator(@dza w1c w1cVar, @dza j2c.a aVar, float f) {
            return w1c.super.iterator(aVar, f);
        }
    }

    public enum c {
        CounterClockwise,
        Clockwise
    }

    static /* synthetic */ void addOval$default(w1c w1cVar, ocd ocdVar, c cVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addOval");
        }
        if ((i & 2) != 0) {
            cVar = c.CounterClockwise;
        }
        w1cVar.addOval(ocdVar, cVar);
    }

    /* JADX INFO: renamed from: addPath-Uv8p0NA$default, reason: not valid java name */
    static /* synthetic */ void m4994addPathUv8p0NA$default(w1c w1cVar, w1c w1cVar2, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPath-Uv8p0NA");
        }
        if ((i & 2) != 0) {
            j = kib.b.m2915getZeroF1C5BW0();
        }
        w1cVar.mo780addPathUv8p0NA(w1cVar2, j);
    }

    static /* synthetic */ void addRect$default(w1c w1cVar, ocd ocdVar, c cVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRect");
        }
        if ((i & 2) != 0) {
            cVar = c.CounterClockwise;
        }
        w1cVar.addRect(ocdVar, cVar);
    }

    static /* synthetic */ void addRoundRect$default(w1c w1cVar, dtd dtdVar, c cVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRoundRect");
        }
        if ((i & 2) != 0) {
            cVar = c.CounterClockwise;
        }
        w1cVar.addRoundRect(dtdVar, cVar);
    }

    static /* synthetic */ j2c iterator$default(w1c w1cVar, j2c.a aVar, float f, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: iterator");
        }
        if ((i & 2) != 0) {
            f = 0.25f;
        }
        return w1cVar.iterator(aVar, f);
    }

    void addArc(@dza ocd ocdVar, float f, float f2);

    void addArcRad(@dza ocd ocdVar, float f, float f2);

    @qz3(level = uz3.HIDDEN, message = "Prefer usage of addOval() with a winding direction", replaceWith = @bkd(expression = "addOval(oval)", imports = {}))
    /* synthetic */ void addOval(ocd ocdVar);

    void addOval(@dza ocd ocdVar, @dza c cVar);

    /* JADX INFO: renamed from: addPath-Uv8p0NA */
    void mo780addPathUv8p0NA(@dza w1c w1cVar, long j);

    @qz3(level = uz3.HIDDEN, message = "Prefer usage of addRect() with a winding direction", replaceWith = @bkd(expression = "addRect(rect)", imports = {}))
    /* synthetic */ void addRect(ocd ocdVar);

    void addRect(@dza ocd ocdVar, @dza c cVar);

    @qz3(level = uz3.HIDDEN, message = "Prefer usage of addRoundRect() with a winding direction", replaceWith = @bkd(expression = "addRoundRect(roundRect)", imports = {}))
    /* synthetic */ void addRoundRect(dtd dtdVar);

    void addRoundRect(@dza dtd dtdVar, @dza c cVar);

    @dza
    default w1c and(@dza w1c w1cVar) {
        w1c w1cVarPath = hu.Path();
        w1cVarPath.mo782opN5in7k0(this, w1cVar, u2c.b.m4584getIntersectb3I0S0c());
        return w1cVarPath;
    }

    void arcTo(@dza ocd ocdVar, float f, float f2, boolean z);

    default void arcToRad(@dza ocd ocdVar, float f, float f2, boolean z) {
        arcTo(ocdVar, ow3.degrees(f), ow3.degrees(f2), z);
    }

    void close();

    void cubicTo(float f, float f2, float f3, float f4, float f5, float f6);

    @dza
    ocd getBounds();

    /* JADX INFO: renamed from: getFillType-Rg-k1Os */
    int mo781getFillTypeRgk1Os();

    boolean isConvex();

    boolean isEmpty();

    @dza
    default j2c iterator() {
        return eu.PathIterator$default(this, null, 0.0f, 6, null);
    }

    void lineTo(float f, float f2);

    @dza
    default w1c minus(@dza w1c w1cVar) {
        w1c w1cVarPath = hu.Path();
        w1cVarPath.mo782opN5in7k0(this, w1cVar, u2c.b.m4583getDifferenceb3I0S0c());
        return w1cVarPath;
    }

    void moveTo(float f, float f2);

    /* JADX INFO: renamed from: op-N5in7k0 */
    boolean mo782opN5in7k0(@dza w1c w1cVar, @dza w1c w1cVar2, int i);

    @dza
    default w1c or(@dza w1c w1cVar) {
        return plus(w1cVar);
    }

    @dza
    default w1c plus(@dza w1c w1cVar) {
        w1c w1cVarPath = hu.Path();
        w1cVarPath.mo782opN5in7k0(this, w1cVar, u2c.b.m4586getUnionb3I0S0c());
        return w1cVarPath;
    }

    @qz3(level = uz3.WARNING, message = "Use quadraticTo() for consistency with cubicTo()", replaceWith = @bkd(expression = "quadraticTo(x1, y1, x2, y2)", imports = {}))
    void quadraticBezierTo(float f, float f2, float f3, float f4);

    default void quadraticTo(float f, float f2, float f3, float f4) {
        quadraticBezierTo(f, f2, f3, f4);
    }

    void relativeCubicTo(float f, float f2, float f3, float f4, float f5, float f6);

    void relativeLineTo(float f, float f2);

    void relativeMoveTo(float f, float f2);

    @qz3(level = uz3.WARNING, message = "Use relativeQuadraticTo() for consistency with relativeCubicTo()", replaceWith = @bkd(expression = "relativeQuadraticTo(dx1, dy1, dx2, dy2)", imports = {}))
    void relativeQuadraticBezierTo(float f, float f2, float f3, float f4);

    default void relativeQuadraticTo(float f, float f2, float f3, float f4) {
        relativeQuadraticBezierTo(f, f2, f3, f4);
    }

    void reset();

    default void rewind() {
        reset();
    }

    /* JADX INFO: renamed from: setFillType-oQ8Xj4U */
    void mo783setFillTypeoQ8Xj4U(int i);

    /* JADX INFO: renamed from: transform-58bKbWc */
    default void mo784transform58bKbWc(@dza float[] fArr) {
    }

    /* JADX INFO: renamed from: translate-k-4lQ0M */
    void mo785translatek4lQ0M(long j);

    @dza
    default w1c xor(@dza w1c w1cVar) {
        w1c w1cVarPath = hu.Path();
        w1cVarPath.mo782opN5in7k0(this, w1cVar, u2c.b.m4587getXorb3I0S0c());
        return w1cVarPath;
    }

    @dza
    default j2c iterator(@dza j2c.a aVar, float f) {
        return eu.PathIterator(this, aVar, f);
    }
}
