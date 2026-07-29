package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidPath.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath\n+ 2 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n*L\n1#1,286:1\n38#2,5:287\n38#2,5:292\n*S KotlinDebug\n*F\n+ 1 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath\n*L\n205#1:287,5\n258#1:292,5\n*E\n"})
public final class au implements w1c {

    @dza
    public final Path b;

    @k1b
    public RectF c;

    @k1b
    public float[] d;

    @k1b
    public Matrix e;

    /* JADX WARN: Multi-variable type inference failed */
    public au() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void isConvex$annotations() {
    }

    private final void validateRectangle(ocd ocdVar) {
        if (Float.isNaN(ocdVar.getLeft()) || Float.isNaN(ocdVar.getTop()) || Float.isNaN(ocdVar.getRight()) || Float.isNaN(ocdVar.getBottom())) {
            hu.throwIllegalStateException("Invalid rectangle, make sure no value is NaN");
        }
    }

    @Override // defpackage.w1c
    public void addArc(@dza ocd ocdVar, float f, float f2) {
        validateRectangle(ocdVar);
        if (this.c == null) {
            this.c = new RectF();
        }
        RectF rectF = this.c;
        t08.checkNotNull(rectF);
        rectF.set(ocdVar.getLeft(), ocdVar.getTop(), ocdVar.getRight(), ocdVar.getBottom());
        Path path = this.b;
        RectF rectF2 = this.c;
        t08.checkNotNull(rectF2);
        path.addArc(rectF2, f, f2);
    }

    @Override // defpackage.w1c
    public void addArcRad(@dza ocd ocdVar, float f, float f2) {
        addArc(ocdVar, ow3.degrees(f), ow3.degrees(f2));
    }

    @Override // defpackage.w1c
    public /* synthetic */ void addOval(ocd ocdVar) {
        addOval(ocdVar, w1c.c.CounterClockwise);
    }

    @Override // defpackage.w1c
    /* JADX INFO: renamed from: addPath-Uv8p0NA, reason: not valid java name */
    public void mo780addPathUv8p0NA(@dza w1c w1cVar, long j) {
        Path path = this.b;
        if (!(w1cVar instanceof au)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        path.addPath(((au) w1cVar).getInternalPath(), kib.m2899getXimpl(j), kib.m2900getYimpl(j));
    }

    @Override // defpackage.w1c
    public /* synthetic */ void addRect(ocd ocdVar) {
        addRect(ocdVar, w1c.c.CounterClockwise);
    }

    @Override // defpackage.w1c
    public /* synthetic */ void addRoundRect(dtd dtdVar) {
        addRoundRect(dtdVar, w1c.c.CounterClockwise);
    }

    @Override // defpackage.w1c
    public void arcTo(@dza ocd ocdVar, float f, float f2, boolean z) {
        float left = ocdVar.getLeft();
        float top = ocdVar.getTop();
        float right = ocdVar.getRight();
        float bottom = ocdVar.getBottom();
        if (this.c == null) {
            this.c = new RectF();
        }
        RectF rectF = this.c;
        t08.checkNotNull(rectF);
        rectF.set(left, top, right, bottom);
        Path path = this.b;
        RectF rectF2 = this.c;
        t08.checkNotNull(rectF2);
        path.arcTo(rectF2, f, f2, z);
    }

    @Override // defpackage.w1c
    public void close() {
        this.b.close();
    }

    @Override // defpackage.w1c
    public void cubicTo(float f, float f2, float f3, float f4, float f5, float f6) {
        this.b.cubicTo(f, f2, f3, f4, f5, f6);
    }

    @Override // defpackage.w1c
    @dza
    public ocd getBounds() {
        if (this.c == null) {
            this.c = new RectF();
        }
        RectF rectF = this.c;
        t08.checkNotNull(rectF);
        this.b.computeBounds(rectF, true);
        return new ocd(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // defpackage.w1c
    /* JADX INFO: renamed from: getFillType-Rg-k1Os, reason: not valid java name */
    public int mo781getFillTypeRgk1Os() {
        return this.b.getFillType() == Path.FillType.EVEN_ODD ? c2c.b.m980getEvenOddRgk1Os() : c2c.b.m981getNonZeroRgk1Os();
    }

    @dza
    public final Path getInternalPath() {
        return this.b;
    }

    @Override // defpackage.w1c
    public boolean isConvex() {
        return this.b.isConvex();
    }

    @Override // defpackage.w1c
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // defpackage.w1c
    public void lineTo(float f, float f2) {
        this.b.lineTo(f, f2);
    }

    @Override // defpackage.w1c
    public void moveTo(float f, float f2) {
        this.b.moveTo(f, f2);
    }

    @Override // defpackage.w1c
    /* JADX INFO: renamed from: op-N5in7k0, reason: not valid java name */
    public boolean mo782opN5in7k0(@dza w1c w1cVar, @dza w1c w1cVar2, int i) {
        Path.Op op;
        u2c.a aVar = u2c.b;
        if (u2c.m4579equalsimpl0(i, aVar.m4583getDifferenceb3I0S0c())) {
            op = Path.Op.DIFFERENCE;
        } else if (u2c.m4579equalsimpl0(i, aVar.m4584getIntersectb3I0S0c())) {
            op = Path.Op.INTERSECT;
        } else if (u2c.m4579equalsimpl0(i, aVar.m4585getReverseDifferenceb3I0S0c())) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = u2c.m4579equalsimpl0(i, aVar.m4586getUnionb3I0S0c()) ? Path.Op.UNION : Path.Op.XOR;
        }
        Path path = this.b;
        if (!(w1cVar instanceof au)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path internalPath = ((au) w1cVar).getInternalPath();
        if (w1cVar2 instanceof au) {
            return path.op(internalPath, ((au) w1cVar2).getInternalPath(), op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // defpackage.w1c
    public void quadraticBezierTo(float f, float f2, float f3, float f4) {
        this.b.quadTo(f, f2, f3, f4);
    }

    @Override // defpackage.w1c
    public void quadraticTo(float f, float f2, float f3, float f4) {
        this.b.quadTo(f, f2, f3, f4);
    }

    @Override // defpackage.w1c
    public void relativeCubicTo(float f, float f2, float f3, float f4, float f5, float f6) {
        this.b.rCubicTo(f, f2, f3, f4, f5, f6);
    }

    @Override // defpackage.w1c
    public void relativeLineTo(float f, float f2) {
        this.b.rLineTo(f, f2);
    }

    @Override // defpackage.w1c
    public void relativeMoveTo(float f, float f2) {
        this.b.rMoveTo(f, f2);
    }

    @Override // defpackage.w1c
    public void relativeQuadraticBezierTo(float f, float f2, float f3, float f4) {
        this.b.rQuadTo(f, f2, f3, f4);
    }

    @Override // defpackage.w1c
    public void relativeQuadraticTo(float f, float f2, float f3, float f4) {
        this.b.rQuadTo(f, f2, f3, f4);
    }

    @Override // defpackage.w1c
    public void reset() {
        this.b.reset();
    }

    @Override // defpackage.w1c
    public void rewind() {
        this.b.rewind();
    }

    @Override // defpackage.w1c
    /* JADX INFO: renamed from: setFillType-oQ8Xj4U, reason: not valid java name */
    public void mo783setFillTypeoQ8Xj4U(int i) {
        this.b.setFillType(c2c.m976equalsimpl0(i, c2c.b.m980getEvenOddRgk1Os()) ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    @Override // defpackage.w1c
    /* JADX INFO: renamed from: transform-58bKbWc, reason: not valid java name */
    public void mo784transform58bKbWc(@dza float[] fArr) {
        if (this.e == null) {
            this.e = new Matrix();
        }
        Matrix matrix = this.e;
        t08.checkNotNull(matrix);
        pt.m3873setFromEL8BTi8(matrix, fArr);
        Path path = this.b;
        Matrix matrix2 = this.e;
        t08.checkNotNull(matrix2);
        path.transform(matrix2);
    }

    @Override // defpackage.w1c
    /* JADX INFO: renamed from: translate-k-4lQ0M, reason: not valid java name */
    public void mo785translatek4lQ0M(long j) {
        Matrix matrix = this.e;
        if (matrix == null) {
            this.e = new Matrix();
        } else {
            t08.checkNotNull(matrix);
            matrix.reset();
        }
        Matrix matrix2 = this.e;
        t08.checkNotNull(matrix2);
        matrix2.setTranslate(kib.m2899getXimpl(j), kib.m2900getYimpl(j));
        Path path = this.b;
        Matrix matrix3 = this.e;
        t08.checkNotNull(matrix3);
        path.transform(matrix3);
    }

    public au(@dza Path path) {
        this.b = path;
    }

    @Override // defpackage.w1c
    public void addOval(@dza ocd ocdVar, @dza w1c.c cVar) {
        if (this.c == null) {
            this.c = new RectF();
        }
        RectF rectF = this.c;
        t08.checkNotNull(rectF);
        rectF.set(ocdVar.getLeft(), ocdVar.getTop(), ocdVar.getRight(), ocdVar.getBottom());
        Path path = this.b;
        RectF rectF2 = this.c;
        t08.checkNotNull(rectF2);
        path.addOval(rectF2, hu.toPlatformPathDirection(cVar));
    }

    @Override // defpackage.w1c
    public void addRect(@dza ocd ocdVar, @dza w1c.c cVar) {
        validateRectangle(ocdVar);
        if (this.c == null) {
            this.c = new RectF();
        }
        RectF rectF = this.c;
        t08.checkNotNull(rectF);
        rectF.set(ocdVar.getLeft(), ocdVar.getTop(), ocdVar.getRight(), ocdVar.getBottom());
        Path path = this.b;
        RectF rectF2 = this.c;
        t08.checkNotNull(rectF2);
        path.addRect(rectF2, hu.toPlatformPathDirection(cVar));
    }

    @Override // defpackage.w1c
    public void addRoundRect(@dza dtd dtdVar, @dza w1c.c cVar) {
        if (this.c == null) {
            this.c = new RectF();
        }
        RectF rectF = this.c;
        t08.checkNotNull(rectF);
        rectF.set(dtdVar.getLeft(), dtdVar.getTop(), dtdVar.getRight(), dtdVar.getBottom());
        if (this.d == null) {
            this.d = new float[8];
        }
        float[] fArr = this.d;
        t08.checkNotNull(fArr);
        fArr[0] = o03.m3534getXimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs());
        fArr[1] = o03.m3535getYimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs());
        fArr[2] = o03.m3534getXimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs());
        fArr[3] = o03.m3535getYimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs());
        fArr[4] = o03.m3534getXimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs());
        fArr[5] = o03.m3535getYimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs());
        fArr[6] = o03.m3534getXimpl(dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs());
        fArr[7] = o03.m3535getYimpl(dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs());
        Path path = this.b;
        RectF rectF2 = this.c;
        t08.checkNotNull(rectF2);
        float[] fArr2 = this.d;
        t08.checkNotNull(fArr2);
        path.addRoundRect(rectF2, fArr2, hu.toPlatformPathDirection(cVar));
    }

    public /* synthetic */ au(Path path, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? new Path() : path);
    }
}
