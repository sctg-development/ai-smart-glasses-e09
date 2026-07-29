package defpackage;

import android.graphics.Matrix;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class bpe {
    public static final void transform(@dza Shader shader, @dza gm6<? super Matrix, u1h> gm6Var) {
        Matrix matrix = new Matrix();
        shader.getLocalMatrix(matrix);
        gm6Var.invoke(matrix);
        shader.setLocalMatrix(matrix);
    }
}
