package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
public final class f70 extends xre {

    @dza
    public final short[] a;
    public int b;

    public f70(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "array");
        this.a = sArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.b < this.a.length;
    }

    @Override // defpackage.xre
    public short nextShort() {
        try {
            short[] sArr = this.a;
            int i = this.b;
            this.b = i + 1;
            return sArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.b--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
