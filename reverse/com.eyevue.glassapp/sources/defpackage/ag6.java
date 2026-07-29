package defpackage;

import java.io.IOException;
import java.util.List;
import okio.Buffer;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ag6 implements gj6 {
    public final gj6 a;

    public ag6(gj6 gj6Var) {
        this.a = (gj6) bqc.checkNotNull(gj6Var, "delegate");
    }

    @Override // defpackage.gj6
    public void ackSettings(aoe aoeVar) throws IOException {
        this.a.ackSettings(aoeVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // defpackage.gj6
    public void connectionPreface() throws IOException {
        this.a.connectionPreface();
    }

    @Override // defpackage.gj6
    public void data(boolean z, int i, Buffer buffer, int i2) throws IOException {
        this.a.data(z, i, buffer, i2);
    }

    @Override // defpackage.gj6
    public void flush() throws IOException {
        this.a.flush();
    }

    @Override // defpackage.gj6
    public void goAway(int i, rw4 rw4Var, byte[] bArr) throws IOException {
        this.a.goAway(i, rw4Var, bArr);
    }

    @Override // defpackage.gj6
    public void headers(int i, List<w57> list) throws IOException {
        this.a.headers(i, list);
    }

    @Override // defpackage.gj6
    public int maxDataLength() {
        return this.a.maxDataLength();
    }

    @Override // defpackage.gj6
    public void ping(boolean z, int i, int i2) throws IOException {
        this.a.ping(z, i, i2);
    }

    @Override // defpackage.gj6
    public void pushPromise(int i, int i2, List<w57> list) throws IOException {
        this.a.pushPromise(i, i2, list);
    }

    @Override // defpackage.gj6
    public void rstStream(int i, rw4 rw4Var) throws IOException {
        this.a.rstStream(i, rw4Var);
    }

    @Override // defpackage.gj6
    public void settings(aoe aoeVar) throws IOException {
        this.a.settings(aoeVar);
    }

    @Override // defpackage.gj6
    public void synReply(boolean z, int i, List<w57> list) throws IOException {
        this.a.synReply(z, i, list);
    }

    @Override // defpackage.gj6
    public void synStream(boolean z, boolean z2, int i, int i2, List<w57> list) throws IOException {
        this.a.synStream(z, z2, i, i2, list);
    }

    @Override // defpackage.gj6
    public void windowUpdate(int i, long j) throws IOException {
        this.a.windowUpdate(i, j);
    }
}
