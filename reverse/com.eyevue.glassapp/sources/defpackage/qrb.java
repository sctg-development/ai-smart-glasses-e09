package defpackage;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import okio.Buffer;

/* JADX INFO: loaded from: classes6.dex */
public class qrb {
    public final d a;
    public final gj6 b;
    public int c = 65535;
    public final c d = new c(0, 65535, null);

    public interface b {
        void onSentBytes(int i);
    }

    public final class c {
        public Runnable b;
        public final int c;
        public int d;
        public int e;
        public final b f;
        public final Buffer a = new Buffer();
        public boolean g = false;

        public c(int i, int i2, b bVar) {
            this.c = i;
            this.d = i2;
            this.f = bVar;
        }

        public void a(int i) {
            this.e += i;
        }

        public int b() {
            return this.e;
        }

        public void c() {
            this.e = 0;
        }

        public void d(Buffer buffer, int i, boolean z) {
            this.a.write(buffer, i);
            this.g |= z;
        }

        public boolean e() {
            return this.a.size() > 0;
        }

        public int f(int i) {
            if (i <= 0 || Integer.MAX_VALUE - i >= this.d) {
                int i2 = this.d + i;
                this.d = i2;
                return i2;
            }
            throw new IllegalArgumentException("Window size overflow for stream: " + this.c);
        }

        public void g(Runnable runnable) {
            bqc.checkState(this.b == null, "pending data notification already requested");
            this.b = runnable;
        }

        public int h() {
            return Math.max(0, Math.min(this.d, (int) this.a.size()));
        }

        public int i() {
            return h() - this.e;
        }

        public int j() {
            return this.d;
        }

        public int k() {
            return Math.min(this.d, qrb.this.d.j());
        }

        public void l(Buffer buffer, int i, boolean z) {
            do {
                int iMin = Math.min(i, qrb.this.b.maxDataLength());
                int i2 = -iMin;
                qrb.this.d.f(i2);
                f(i2);
                try {
                    qrb.this.b.data(buffer.size() == ((long) iMin) && z, this.c, buffer, iMin);
                    this.f.onSentBytes(iMin);
                    i -= iMin;
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } while (i > 0);
        }

        public int m(int i, e eVar) {
            Runnable runnable;
            int iMin = Math.min(i, k());
            int size = 0;
            while (e() && iMin > 0) {
                if (iMin >= this.a.size()) {
                    size += (int) this.a.size();
                    Buffer buffer = this.a;
                    l(buffer, (int) buffer.size(), this.g);
                } else {
                    size += iMin;
                    l(this.a, iMin, false);
                }
                eVar.b();
                iMin = Math.min(i - size, k());
            }
            if (!e() && (runnable = this.b) != null) {
                runnable.run();
                this.b = null;
            }
            return size;
        }
    }

    public interface d {
        c[] getActiveStreams();
    }

    public static final class e {
        public int a;

        private e() {
        }

        public boolean a() {
            return this.a > 0;
        }

        public void b() {
            this.a++;
        }
    }

    public qrb(d dVar, gj6 gj6Var) {
        this.a = (d) bqc.checkNotNull(dVar, NotificationCompat.CATEGORY_TRANSPORT);
        this.b = (gj6) bqc.checkNotNull(gj6Var, "frameWriter");
    }

    public c createState(b bVar, int i) {
        return new c(i, this.c, (b) bqc.checkNotNull(bVar, "stream"));
    }

    public void data(boolean z, c cVar, Buffer buffer, boolean z2) {
        bqc.checkNotNull(buffer, "source");
        int iK = cVar.k();
        boolean zE = cVar.e();
        int size = (int) buffer.size();
        if (zE || iK < size) {
            if (!zE && iK > 0) {
                cVar.l(buffer, iK, false);
            }
            cVar.d(buffer, (int) buffer.size(), z);
        } else {
            cVar.l(buffer, size, z);
        }
        if (z2) {
            flush();
        }
    }

    public void flush() {
        try {
            this.b.flush();
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    public boolean initialOutboundWindowSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Invalid initial window size: " + i);
        }
        int i2 = i - this.c;
        this.c = i;
        for (c cVar : this.a.getActiveStreams()) {
            cVar.f(i2);
        }
        return i2 > 0;
    }

    public void notifyWhenNoPendingData(c cVar, Runnable runnable) {
        bqc.checkNotNull(runnable, "noPendingDataRunnable");
        if (cVar.e()) {
            cVar.g(runnable);
        } else {
            runnable.run();
        }
    }

    public int windowUpdate(@i1b c cVar, int i) {
        if (cVar == null) {
            int iF = this.d.f(i);
            writeStreams();
            return iF;
        }
        int iF2 = cVar.f(i);
        e eVar = new e();
        cVar.m(cVar.k(), eVar);
        if (eVar.a()) {
            flush();
        }
        return iF2;
    }

    public void writeStreams() {
        int i;
        c[] activeStreams = this.a.getActiveStreams();
        Collections.shuffle(Arrays.asList(activeStreams));
        int iJ = this.d.j();
        int length = activeStreams.length;
        while (true) {
            i = 0;
            if (length <= 0 || iJ <= 0) {
                break;
            }
            int iCeil = (int) Math.ceil(iJ / length);
            for (int i2 = 0; i2 < length && iJ > 0; i2++) {
                c cVar = activeStreams[i2];
                int iMin = Math.min(iJ, Math.min(cVar.i(), iCeil));
                if (iMin > 0) {
                    cVar.a(iMin);
                    iJ -= iMin;
                }
                if (cVar.i() > 0) {
                    activeStreams[i] = cVar;
                    i++;
                }
            }
            length = i;
        }
        e eVar = new e();
        c[] activeStreams2 = this.a.getActiveStreams();
        int length2 = activeStreams2.length;
        while (i < length2) {
            c cVar2 = activeStreams2[i];
            cVar2.m(cVar2.b(), eVar);
            cVar2.c();
            i++;
        }
        if (eVar.a()) {
            flush();
        }
    }
}
