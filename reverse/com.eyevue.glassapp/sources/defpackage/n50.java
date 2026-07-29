package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
public final class n50 extends ki1 {

    @dza
    public final byte[] a;
    public int b;

    public n50(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "array");
        this.a = bArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.b < this.a.length;
    }

    @Override // defpackage.ki1
    public byte nextByte() {
        try {
            byte[] bArr = this.a;
            int i = this.b;
            this.b = i + 1;
            return bArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.b--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
