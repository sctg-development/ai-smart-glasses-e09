package defpackage;

import android.graphics.Matrix;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ci8<T> {
    public static final int i = 8;

    @dza
    public final wm6<T, Matrix, u1h> a;

    @k1b
    public Matrix b;

    @k1b
    public Matrix c;

    @k1b
    public float[] d;

    @k1b
    public float[] e;
    public boolean f = true;
    public boolean g = true;
    public boolean h = true;

    /* JADX WARN: Multi-variable type inference failed */
    public ci8(@dza wm6<? super T, ? super Matrix, u1h> wm6Var) {
        this.a = wm6Var;
    }

    @k1b
    /* JADX INFO: renamed from: calculateInverseMatrix-bWbORWo, reason: not valid java name */
    public final float[] m1040calculateInverseMatrixbWbORWo(T t) {
        float[] fArrM3439constructorimpl$default = this.e;
        if (fArrM3439constructorimpl$default == null) {
            fArrM3439constructorimpl$default = nq9.m3439constructorimpl$default(null, 1, null);
            this.e = fArrM3439constructorimpl$default;
        }
        if (this.g) {
            this.h = z18.m5570invertToJiSxe2E(m1041calculateMatrixGrdbGEg(t), fArrM3439constructorimpl$default);
            this.g = false;
        }
        if (this.h) {
            return fArrM3439constructorimpl$default;
        }
        return null;
    }

    @dza
    /* JADX INFO: renamed from: calculateMatrix-GrdbGEg, reason: not valid java name */
    public final float[] m1041calculateMatrixGrdbGEg(T t) {
        float[] fArrM3439constructorimpl$default = this.d;
        if (fArrM3439constructorimpl$default == null) {
            fArrM3439constructorimpl$default = nq9.m3439constructorimpl$default(null, 1, null);
            this.d = fArrM3439constructorimpl$default;
        }
        if (!this.f) {
            return fArrM3439constructorimpl$default;
        }
        Matrix matrix = this.b;
        if (matrix == null) {
            matrix = new Matrix();
            this.b = matrix;
        }
        this.a.invoke(t, matrix);
        Matrix matrix2 = this.c;
        if (matrix2 == null || !t08.areEqual(matrix, matrix2)) {
            pt.m3874setFromtUYjHk(fArrM3439constructorimpl$default, matrix);
            this.b = matrix2;
            this.c = matrix;
        }
        this.f = false;
        return fArrM3439constructorimpl$default;
    }

    public final void invalidate() {
        this.f = true;
        this.g = true;
    }
}
