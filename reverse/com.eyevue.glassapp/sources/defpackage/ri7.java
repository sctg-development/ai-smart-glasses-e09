package defpackage;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes4.dex */
public class ri7 extends Property<ImageView, Matrix> {
    public final Matrix a;

    public ri7() {
        super(Matrix.class, "imageMatrixProperty");
        this.a = new Matrix();
    }

    @Override // android.util.Property
    @kya
    public Matrix get(@kya ImageView imageView) {
        this.a.set(imageView.getImageMatrix());
        return this.a;
    }

    @Override // android.util.Property
    public void set(@kya ImageView imageView, @kya Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }
}
