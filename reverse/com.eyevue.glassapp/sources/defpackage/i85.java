package defpackage;

import android.net.Uri;
import androidx.media3.exoplayer.k;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class i85 implements o4a {
    public lx8<?> C;
    public final Uri a;
    public final b85 b;
    public final pgg c;
    public final byte[] d;
    public final AtomicBoolean e;
    public final AtomicReference<Throwable> f;
    public final ArrayList<b> m;

    public class a implements to6<Object> {
        public a() {
        }

        @Override // defpackage.to6
        public void onFailure(Throwable th) {
            i85.this.f.set(th);
        }

        @Override // defpackage.to6
        public void onSuccess(@l1b Object obj) {
            i85.this.e.set(true);
        }
    }

    public final class b implements y2e {
        public static final int c = 0;
        public static final int d = 1;
        public static final int e = 2;
        public int a = 0;

        public b() {
        }

        @Override // defpackage.y2e
        public boolean isReady() {
            return i85.this.e.get();
        }

        @Override // defpackage.y2e
        public void maybeThrowError() throws IOException {
            Throwable th = (Throwable) i85.this.f.get();
            if (th != null) {
                throw new IOException(th);
            }
        }

        @Override // defpackage.y2e
        public int readData(te6 te6Var, ak3 ak3Var, int i) {
            int i2 = this.a;
            if (i2 == 2) {
                ak3Var.addFlag(4);
                return -4;
            }
            if ((i & 2) != 0 || i2 == 0) {
                te6Var.b = i85.this.c.get(0).getFormat(0);
                this.a = 1;
                return -5;
            }
            if (!i85.this.e.get()) {
                return -3;
            }
            int length = i85.this.d.length;
            ak3Var.addFlag(1);
            ak3Var.f = 0L;
            if ((i & 4) == 0) {
                ak3Var.ensureSpaceForWrite(length);
                ak3Var.d.put(i85.this.d, 0, length);
            }
            if ((i & 1) == 0) {
                this.a = 2;
            }
            return -4;
        }

        public void reset() {
            if (this.a == 2) {
                this.a = 1;
            }
        }

        @Override // defpackage.y2e
        public int skipData(long j) {
            return 0;
        }
    }

    public i85(Uri uri, String str, b85 b85Var) {
        this.a = uri;
        androidx.media3.common.a aVarBuild = new androidx.media3.common.a.b().setSampleMimeType(str).build();
        this.b = b85Var;
        this.c = new pgg(new lgg(aVarBuild));
        this.d = uri.toString().getBytes(StandardCharsets.UTF_8);
        this.e = new AtomicBoolean();
        this.f = new AtomicReference<>();
        this.m = new ArrayList<>();
    }

    @Override // defpackage.o4a, defpackage.bge
    public boolean continueLoading(k kVar) {
        return !this.e.get();
    }

    @Override // defpackage.o4a
    public void discardBuffer(long j, boolean z) {
    }

    @Override // defpackage.o4a
    public long getAdjustedSeekPositionUs(long j, mbe mbeVar) {
        return j;
    }

    @Override // defpackage.o4a, defpackage.bge
    public long getBufferedPositionUs() {
        return this.e.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // defpackage.o4a, defpackage.bge
    public long getNextLoadPositionUs() {
        return this.e.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // defpackage.o4a
    public pgg getTrackGroups() {
        return this.c;
    }

    @Override // defpackage.o4a, defpackage.bge
    public boolean isLoading() {
        return !this.e.get();
    }

    @Override // defpackage.o4a
    public void maybeThrowPrepareError() {
    }

    @Override // defpackage.o4a
    public void prepare(o4a.a aVar, long j) {
        aVar.onPrepared(this);
        lx8<?> lx8VarLoad = this.b.load(new b85.a(this.a));
        this.C = lx8VarLoad;
        np6.addCallback(lx8VarLoad, new a(), sia.directExecutor());
    }

    @Override // defpackage.o4a
    public long readDiscontinuity() {
        return ij1.b;
    }

    @Override // defpackage.o4a, defpackage.bge
    public void reevaluateBuffer(long j) {
    }

    public void releasePeriod() {
        lx8<?> lx8Var = this.C;
        if (lx8Var != null) {
            lx8Var.cancel(false);
        }
    }

    @Override // defpackage.o4a
    public long seekToUs(long j) {
        for (int i = 0; i < this.m.size(); i++) {
            this.m.get(i).reset();
        }
        return j;
    }

    @Override // defpackage.o4a
    public long selectTracks(l45[] l45VarArr, boolean[] zArr, y2e[] y2eVarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < l45VarArr.length; i++) {
            y2e y2eVar = y2eVarArr[i];
            if (y2eVar != null && (l45VarArr[i] == null || !zArr[i])) {
                this.m.remove(y2eVar);
                y2eVarArr[i] = null;
            }
            if (y2eVarArr[i] == null && l45VarArr[i] != null) {
                b bVar = new b();
                this.m.add(bVar);
                y2eVarArr[i] = bVar;
                zArr2[i] = true;
            }
        }
        return j;
    }
}
