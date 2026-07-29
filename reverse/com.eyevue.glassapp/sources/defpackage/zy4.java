package defpackage;

import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.Buffer;
import okio.ByteString;

/* JADX INFO: loaded from: classes6.dex */
public final class zy4 implements gj6 {
    public static final Logger d = Logger.getLogger(fjb.class.getName());
    public final a a;
    public final gj6 b;
    public final gjb c = new gjb(Level.FINE, (Class<?>) fjb.class);

    public interface a {
        void onException(Throwable th);
    }

    public zy4(a aVar, gj6 gj6Var) {
        this.a = (a) bqc.checkNotNull(aVar, "transportExceptionHandler");
        this.b = (gj6) bqc.checkNotNull(gj6Var, "frameWriter");
    }

    @nkh
    public static Level a(Throwable th) {
        return th.getClass().equals(IOException.class) ? Level.FINE : Level.INFO;
    }

    @Override // defpackage.gj6
    public void ackSettings(aoe aoeVar) {
        this.c.i(gjb.a.OUTBOUND);
        try {
            this.b.ackSettings(aoeVar);
        } catch (IOException e) {
            this.a.onException(e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.b.close();
        } catch (IOException e) {
            d.log(a(e), "Failed closing connection", (Throwable) e);
        }
    }

    @Override // defpackage.gj6
    public void connectionPreface() {
        try {
            this.b.connectionPreface();
        } catch (IOException e) {
            this.a.onException(e);
        }
    }

    @Override // defpackage.gj6
    public void data(boolean z, int i, Buffer buffer, int i2) {
        this.c.a(gjb.a.OUTBOUND, i, buffer.buffer(), i2, z);
        try {
            this.b.data(z, i, buffer, i2);
        } catch (IOException e) {
            this.a.onException(e);
        }
    }

    @Override // defpackage.gj6
    public void flush() {
        try {
            this.b.flush();
        } catch (IOException e) {
            this.a.onException(e);
        }
    }

    @Override // defpackage.gj6
    public void goAway(int i, rw4 rw4Var, byte[] bArr) {
        this.c.b(gjb.a.OUTBOUND, i, rw4Var, ByteString.of(bArr));
        try {
            this.b.goAway(i, rw4Var, bArr);
            this.b.flush();
        } catch (IOException e) {
            this.a.onException(e);
        }
    }

    @Override // defpackage.gj6
    public void headers(int i, List<w57> list) {
        this.c.c(gjb.a.OUTBOUND, i, list, false);
        try {
            this.b.headers(i, list);
        } catch (IOException e) {
            this.a.onException(e);
        }
    }

    @Override // defpackage.gj6
    public int maxDataLength() {
        return this.b.maxDataLength();
    }

    @Override // defpackage.gj6
    public void ping(boolean z, int i, int i2) {
        if (z) {
            this.c.e(gjb.a.OUTBOUND, (4294967295L & ((long) i2)) | (((long) i) << 32));
        } else {
            this.c.d(gjb.a.OUTBOUND, (4294967295L & ((long) i2)) | (((long) i) << 32));
        }
        try {
            this.b.ping(z, i, i2);
        } catch (IOException e) {
            this.a.onException(e);
        }
    }

    @Override // defpackage.gj6
    public void pushPromise(int i, int i2, List<w57> list) {
        this.c.f(gjb.a.OUTBOUND, i, i2, list);
        try {
            this.b.pushPromise(i, i2, list);
        } catch (IOException e) {
            this.a.onException(e);
        }
    }

    @Override // defpackage.gj6
    public void rstStream(int i, rw4 rw4Var) {
        this.c.g(gjb.a.OUTBOUND, i, rw4Var);
        try {
            this.b.rstStream(i, rw4Var);
        } catch (IOException e) {
            this.a.onException(e);
        }
    }

    @Override // defpackage.gj6
    public void settings(aoe aoeVar) {
        this.c.h(gjb.a.OUTBOUND, aoeVar);
        try {
            this.b.settings(aoeVar);
        } catch (IOException e) {
            this.a.onException(e);
        }
    }

    @Override // defpackage.gj6
    public void synReply(boolean z, int i, List<w57> list) {
        try {
            this.b.synReply(z, i, list);
        } catch (IOException e) {
            this.a.onException(e);
        }
    }

    @Override // defpackage.gj6
    public void synStream(boolean z, boolean z2, int i, int i2, List<w57> list) {
        try {
            this.b.synStream(z, z2, i, i2, list);
        } catch (IOException e) {
            this.a.onException(e);
        }
    }

    @Override // defpackage.gj6
    public void windowUpdate(int i, long j) {
        this.c.j(gjb.a.OUTBOUND, i, j);
        try {
            this.b.windowUpdate(i, j);
        } catch (IOException e) {
            this.a.onException(e);
        }
    }
}
