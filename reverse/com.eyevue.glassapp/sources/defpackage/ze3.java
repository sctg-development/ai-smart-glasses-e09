package defpackage;

import androidx.media3.common.a;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class ze3 extends bx1 {
    public static final int l = 16384;
    public byte[] j;
    public volatile boolean k;

    public ze3(hg3 hg3Var, qg3 qg3Var, int i, a aVar, int i2, @l1b Object obj, @l1b byte[] bArr) {
        super(hg3Var, qg3Var, i, aVar, i2, obj, ij1.b, ij1.b);
        this.j = bArr == null ? x8h.f : bArr;
    }

    private void maybeExpandData(int i) {
        byte[] bArr = this.j;
        if (bArr.length < i + 16384) {
            this.j = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }

    public abstract void a(byte[] bArr, int i) throws IOException;

    @Override // pz8.e
    public final void cancelLoad() {
        this.k = true;
    }

    public byte[] getDataHolder() {
        return this.j;
    }

    @Override // pz8.e
    public final void load() throws IOException {
        try {
            this.i.open(this.b);
            int i = 0;
            int i2 = 0;
            while (i != -1 && !this.k) {
                maybeExpandData(i2);
                i = this.i.read(this.j, i2, 16384);
                if (i != -1) {
                    i2 += i;
                }
            }
            if (!this.k) {
                a(this.j, i2);
            }
        } finally {
            pg3.closeQuietly(this.i);
        }
    }
}
