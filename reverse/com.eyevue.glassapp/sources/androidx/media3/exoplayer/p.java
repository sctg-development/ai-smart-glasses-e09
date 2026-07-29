package androidx.media3.exoplayer;

import android.os.Looper;
import defpackage.f4h;
import defpackage.gcg;
import defpackage.ij1;
import defpackage.l1b;
import defpackage.p15;
import defpackage.pf7;
import defpackage.r80;
import defpackage.v22;
import defpackage.vn1;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class p {
    public final b a;
    public final a b;
    public final v22 c;
    public final gcg d;
    public int e;

    @l1b
    public Object f;
    public Looper g;
    public int h;
    public long i = ij1.b;
    public boolean j = true;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;

    public interface a {
        void sendMessage(p pVar);
    }

    public interface b {
        void handleMessage(int i, @l1b Object obj) throws p15;
    }

    public p(a aVar, b bVar, gcg gcgVar, int i, v22 v22Var, Looper looper) {
        this.b = aVar;
        this.a = bVar;
        this.d = gcgVar;
        this.g = looper;
        this.c = v22Var;
        this.h = i;
    }

    public synchronized boolean blockUntilDelivered() throws InterruptedException {
        try {
            r80.checkState(this.k);
            r80.checkState(this.g.getThread() != Thread.currentThread());
            while (!this.m) {
                wait();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.l;
    }

    @vn1
    public synchronized p cancel() {
        r80.checkState(this.k);
        this.n = true;
        markAsProcessed(false);
        return this;
    }

    public boolean getDeleteAfterDelivery() {
        return this.j;
    }

    public Looper getLooper() {
        return this.g;
    }

    public int getMediaItemIndex() {
        return this.h;
    }

    @l1b
    public Object getPayload() {
        return this.f;
    }

    public long getPositionMs() {
        return this.i;
    }

    public b getTarget() {
        return this.a;
    }

    public gcg getTimeline() {
        return this.d;
    }

    public int getType() {
        return this.e;
    }

    public synchronized boolean isCanceled() {
        return this.n;
    }

    public synchronized void markAsProcessed(boolean z) {
        this.l = z | this.l;
        this.m = true;
        notifyAll();
    }

    @vn1
    public p send() {
        r80.checkState(!this.k);
        if (this.i == ij1.b) {
            r80.checkArgument(this.j);
        }
        this.k = true;
        this.b.sendMessage(this);
        return this;
    }

    @vn1
    public p setDeleteAfterDelivery(boolean z) {
        r80.checkState(!this.k);
        this.j = z;
        return this;
    }

    @vn1
    public p setLooper(Looper looper) {
        r80.checkState(!this.k);
        this.g = looper;
        return this;
    }

    @vn1
    public p setPayload(@l1b Object obj) {
        r80.checkState(!this.k);
        this.f = obj;
        return this;
    }

    @vn1
    public p setPosition(long j) {
        r80.checkState(!this.k);
        this.i = j;
        return this;
    }

    @vn1
    public p setType(int i) {
        r80.checkState(!this.k);
        this.e = i;
        return this;
    }

    @vn1
    public p setPosition(int i, long j) {
        r80.checkState(!this.k);
        r80.checkArgument(j != ij1.b);
        if (i >= 0 && (this.d.isEmpty() || i < this.d.getWindowCount())) {
            this.h = i;
            this.i = j;
            return this;
        }
        throw new pf7(this.d, i, j);
    }

    public synchronized boolean blockUntilDelivered(long j) throws InterruptedException, TimeoutException {
        boolean z;
        try {
            r80.checkState(this.k);
            r80.checkState(this.g.getThread() != Thread.currentThread());
            long jElapsedRealtime = this.c.elapsedRealtime() + j;
            while (true) {
                z = this.m;
                if (z || j <= 0) {
                    break;
                }
                this.c.onThreadBlocked();
                wait(j);
                j = jElapsedRealtime - this.c.elapsedRealtime();
            }
            if (!z) {
                throw new TimeoutException("Message delivery timed out.");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.l;
    }
}
