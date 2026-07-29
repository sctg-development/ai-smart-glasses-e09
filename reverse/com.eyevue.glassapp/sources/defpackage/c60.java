package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
public final class c60 extends ws5 {

    @dza
    public final float[] a;
    public int b;

    public c60(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "array");
        this.a = fArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.b < this.a.length;
    }

    @Override // defpackage.ws5
    public float nextFloat() {
        try {
            float[] fArr = this.a;
            int i = this.b;
            this.b = i + 1;
            return fArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.b--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
