package defpackage;

import androidx.media3.common.a;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class b74 implements rgg {
    public final byte[] d = new byte[4096];

    @Override // defpackage.rgg
    public void format(a aVar) {
    }

    @Override // defpackage.rgg
    public int sampleData(eg3 eg3Var, int i, boolean z, int i2) throws IOException {
        int i3 = eg3Var.read(this.d, 0, Math.min(this.d.length, i));
        if (i3 != -1) {
            return i3;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // defpackage.rgg
    public void sampleMetadata(long j, int i, int i2, int i3, @l1b rgg.a aVar) {
    }

    @Override // defpackage.rgg
    public void sampleData(o0c o0cVar, int i, int i2) {
        o0cVar.skipBytes(i);
    }
}
