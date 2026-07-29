package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yp1 {
    @dza
    public static final cp1 Canvas(@dza uf7 uf7Var) {
        return bq.ActualCanvas(uf7Var);
    }

    public static final void rotate(@dza cp1 cp1Var, float f, float f2, float f3) {
        if (f == 0.0f) {
            return;
        }
        cp1Var.translate(f2, f3);
        cp1Var.rotate(f);
        cp1Var.translate(-f2, -f3);
    }

    public static final void rotateRad(@dza cp1 cp1Var, float f, float f2, float f3) {
        rotate(cp1Var, ow3.degrees(f), f2, f3);
    }

    public static /* synthetic */ void rotateRad$default(cp1 cp1Var, float f, float f2, float f3, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        rotateRad(cp1Var, f, f2, f3);
    }

    public static final void scale(@dza cp1 cp1Var, float f, float f2, float f3, float f4) {
        if (f == 1.0f && f2 == 1.0f) {
            return;
        }
        cp1Var.translate(f3, f4);
        cp1Var.scale(f, f2);
        cp1Var.translate(-f3, -f4);
    }

    public static /* synthetic */ void scale$default(cp1 cp1Var, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = f;
        }
        scale(cp1Var, f, f2, f3, f4);
    }

    public static final void withSave(@dza cp1 cp1Var, @dza dm6<u1h> dm6Var) {
        try {
            cp1Var.save();
            dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            cp1Var.restore();
            wp7.finallyEnd(1);
        }
    }

    public static final void withSaveLayer(@dza cp1 cp1Var, @dza ocd ocdVar, @dza pvb pvbVar, @dza dm6<u1h> dm6Var) {
        try {
            cp1Var.saveLayer(ocdVar, pvbVar);
            dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            cp1Var.restore();
            wp7.finallyEnd(1);
        }
    }
}
