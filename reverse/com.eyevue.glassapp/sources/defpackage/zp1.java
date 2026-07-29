package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class zp1 {
    public static final void withClip(@dza Canvas canvas, @dza Rect rect, @dza gm6<? super Canvas, u1h> gm6Var) {
        int iSave = canvas.save();
        canvas.clipRect(rect);
        try {
            gm6Var.invoke(canvas);
        } finally {
            wp7.finallyStart(1);
            canvas.restoreToCount(iSave);
            wp7.finallyEnd(1);
        }
    }

    public static final void withMatrix(@dza Canvas canvas, @dza Matrix matrix, @dza gm6<? super Canvas, u1h> gm6Var) {
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            gm6Var.invoke(canvas);
        } finally {
            wp7.finallyStart(1);
            canvas.restoreToCount(iSave);
            wp7.finallyEnd(1);
        }
    }

    public static /* synthetic */ void withMatrix$default(Canvas canvas, Matrix matrix, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            matrix = new Matrix();
        }
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            gm6Var.invoke(canvas);
        } finally {
            wp7.finallyStart(1);
            canvas.restoreToCount(iSave);
            wp7.finallyEnd(1);
        }
    }

    public static final void withRotation(@dza Canvas canvas, float f, float f2, float f3, @dza gm6<? super Canvas, u1h> gm6Var) {
        int iSave = canvas.save();
        canvas.rotate(f, f2, f3);
        try {
            gm6Var.invoke(canvas);
        } finally {
            wp7.finallyStart(1);
            canvas.restoreToCount(iSave);
            wp7.finallyEnd(1);
        }
    }

    public static /* synthetic */ void withRotation$default(Canvas canvas, float f, float f2, float f3, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.rotate(f, f2, f3);
        try {
            gm6Var.invoke(canvas);
        } finally {
            wp7.finallyStart(1);
            canvas.restoreToCount(iSave);
            wp7.finallyEnd(1);
        }
    }

    public static final void withSave(@dza Canvas canvas, @dza gm6<? super Canvas, u1h> gm6Var) {
        int iSave = canvas.save();
        try {
            gm6Var.invoke(canvas);
        } finally {
            wp7.finallyStart(1);
            canvas.restoreToCount(iSave);
            wp7.finallyEnd(1);
        }
    }

    public static final void withScale(@dza Canvas canvas, float f, float f2, float f3, float f4, @dza gm6<? super Canvas, u1h> gm6Var) {
        int iSave = canvas.save();
        canvas.scale(f, f2, f3, f4);
        try {
            gm6Var.invoke(canvas);
        } finally {
            wp7.finallyStart(1);
            canvas.restoreToCount(iSave);
            wp7.finallyEnd(1);
        }
    }

    public static /* synthetic */ void withScale$default(Canvas canvas, float f, float f2, float f3, float f4, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.scale(f, f2, f3, f4);
        try {
            gm6Var.invoke(canvas);
        } finally {
            wp7.finallyStart(1);
            canvas.restoreToCount(iSave);
            wp7.finallyEnd(1);
        }
    }

    public static final void withSkew(@dza Canvas canvas, float f, float f2, @dza gm6<? super Canvas, u1h> gm6Var) {
        int iSave = canvas.save();
        canvas.skew(f, f2);
        try {
            gm6Var.invoke(canvas);
        } finally {
            wp7.finallyStart(1);
            canvas.restoreToCount(iSave);
            wp7.finallyEnd(1);
        }
    }

    public static /* synthetic */ void withSkew$default(Canvas canvas, float f, float f2, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.skew(f, f2);
        try {
            gm6Var.invoke(canvas);
        } finally {
            wp7.finallyStart(1);
            canvas.restoreToCount(iSave);
            wp7.finallyEnd(1);
        }
    }

    public static final void withTranslation(@dza Canvas canvas, float f, float f2, @dza gm6<? super Canvas, u1h> gm6Var) {
        int iSave = canvas.save();
        canvas.translate(f, f2);
        try {
            gm6Var.invoke(canvas);
        } finally {
            wp7.finallyStart(1);
            canvas.restoreToCount(iSave);
            wp7.finallyEnd(1);
        }
    }

    public static /* synthetic */ void withTranslation$default(Canvas canvas, float f, float f2, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.translate(f, f2);
        try {
            gm6Var.invoke(canvas);
        } finally {
            wp7.finallyStart(1);
            canvas.restoreToCount(iSave);
            wp7.finallyEnd(1);
        }
    }

    public static final void withClip(@dza Canvas canvas, @dza RectF rectF, @dza gm6<? super Canvas, u1h> gm6Var) {
        int iSave = canvas.save();
        canvas.clipRect(rectF);
        try {
            gm6Var.invoke(canvas);
        } finally {
            wp7.finallyStart(1);
            canvas.restoreToCount(iSave);
            wp7.finallyEnd(1);
        }
    }

    public static final void withClip(@dza Canvas canvas, int i, int i2, int i3, int i4, @dza gm6<? super Canvas, u1h> gm6Var) {
        int iSave = canvas.save();
        canvas.clipRect(i, i2, i3, i4);
        try {
            gm6Var.invoke(canvas);
        } finally {
            wp7.finallyStart(1);
            canvas.restoreToCount(iSave);
            wp7.finallyEnd(1);
        }
    }

    public static final void withClip(@dza Canvas canvas, float f, float f2, float f3, float f4, @dza gm6<? super Canvas, u1h> gm6Var) {
        int iSave = canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        try {
            gm6Var.invoke(canvas);
        } finally {
            wp7.finallyStart(1);
            canvas.restoreToCount(iSave);
            wp7.finallyEnd(1);
        }
    }

    public static final void withClip(@dza Canvas canvas, @dza Path path, @dza gm6<? super Canvas, u1h> gm6Var) {
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            gm6Var.invoke(canvas);
        } finally {
            wp7.finallyStart(1);
            canvas.restoreToCount(iSave);
            wp7.finallyEnd(1);
        }
    }
}
