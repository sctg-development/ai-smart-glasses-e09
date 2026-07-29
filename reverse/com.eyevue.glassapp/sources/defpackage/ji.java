package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ji implements gg3 {
    public final gg3 a;
    public final byte[] b;

    @l1b
    public final byte[] c;

    @l1b
    public li d;

    public ji(byte[] bArr, gg3 gg3Var) {
        this(bArr, gg3Var, null);
    }

    @Override // defpackage.gg3
    public void close() throws IOException {
        this.d = null;
        this.a.close();
    }

    @Override // defpackage.gg3
    public void open(qg3 qg3Var) throws IOException {
        this.a.open(qg3Var);
        this.d = new li(1, this.b, qg3Var.i, qg3Var.g + qg3Var.b);
    }

    @Override // defpackage.gg3
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (this.c == null) {
            ((li) x8h.castNonNull(this.d)).updateInPlace(bArr, i, i2);
            this.a.write(bArr, i, i2);
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            int iMin = Math.min(i2 - i3, this.c.length);
            ((li) x8h.castNonNull(this.d)).update(bArr, i + i3, iMin, this.c, 0);
            this.a.write(this.c, 0, iMin);
            i3 += iMin;
        }
    }

    public ji(byte[] bArr, gg3 gg3Var, @l1b byte[] bArr2) {
        this.a = gg3Var;
        this.b = bArr;
        this.c = bArr2;
    }
}
