package defpackage;

import defpackage.ak3;
import defpackage.bk3;
import defpackage.zj3;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class qwe<I extends ak3, O extends bk3, E extends zj3> implements wj3<I, O, E> {
    public final Thread a;
    public final I[] e;
    public final O[] f;
    public int g;
    public int h;

    @l1b
    public I i;

    @l1b
    public E j;
    public boolean k;
    public boolean l;
    public int m;
    public final Object b = new Object();
    public long n = ij1.b;
    public final ArrayDeque<I> c = new ArrayDeque<>();
    public final ArrayDeque<O> d = new ArrayDeque<>();

    public class a extends Thread {
        public a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            qwe.this.run();
        }
    }

    public qwe(I[] iArr, O[] oArr) {
        this.e = iArr;
        this.g = iArr.length;
        for (int i = 0; i < this.g; i++) {
            ((I[]) this.e)[i] = b();
        }
        this.f = oArr;
        this.h = oArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            ((O[]) this.f)[i2] = c();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.a = aVar;
        aVar.start();
    }

    private boolean canDecodeBuffer() {
        return !this.c.isEmpty() && this.h > 0;
    }

    private boolean decode() throws InterruptedException {
        E e;
        synchronized (this.b) {
            while (!this.l && !canDecodeBuffer()) {
                try {
                    this.b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.l) {
                return false;
            }
            I iRemoveFirst = this.c.removeFirst();
            O[] oArr = this.f;
            int i = this.h - 1;
            this.h = i;
            O o = oArr[i];
            boolean z = this.k;
            this.k = false;
            if (iRemoveFirst.isEndOfStream()) {
                o.addFlag(4);
            } else {
                o.b = iRemoveFirst.f;
                if (iRemoveFirst.isFirstSample()) {
                    o.addFlag(134217728);
                }
                if (!f(iRemoveFirst.f)) {
                    o.d = true;
                }
                try {
                    e = (E) e(iRemoveFirst, o, z);
                } catch (OutOfMemoryError e2) {
                    e = (E) d(e2);
                } catch (RuntimeException e3) {
                    e = (E) d(e3);
                }
                if (e != null) {
                    synchronized (this.b) {
                        this.j = e;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                try {
                    if (this.k) {
                        o.release();
                    } else if (o.d) {
                        this.m++;
                        o.release();
                    } else {
                        o.c = this.m;
                        this.m = 0;
                        this.d.addLast(o);
                    }
                    releaseInputBufferInternal(iRemoveFirst);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    private void maybeNotifyDecodeLoop() {
        if (canDecodeBuffer()) {
            this.b.notify();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends zj3 */
    private void maybeThrowException() throws zj3, E {
        E e = this.j;
        if (e != null) {
            throw e;
        }
    }

    private void releaseInputBufferInternal(I i) {
        i.clear();
        I[] iArr = this.e;
        int i2 = this.g;
        this.g = i2 + 1;
        iArr[i2] = i;
    }

    private void releaseOutputBufferInternal(O o) {
        o.clear();
        O[] oArr = this.f;
        int i = this.h;
        this.h = i + 1;
        oArr[i] = o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void run() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (decode());
    }

    public abstract I b();

    public abstract O c();

    public abstract E d(Throwable th);

    @l1b
    public abstract E e(I i, O o, boolean z);

    public final boolean f(long j) {
        boolean z;
        synchronized (this.b) {
            long j2 = this.n;
            z = j2 == ij1.b || j >= j2;
        }
        return z;
    }

    @Override // defpackage.wj3
    public final void flush() {
        synchronized (this.b) {
            try {
                this.k = true;
                this.m = 0;
                I i = this.i;
                if (i != null) {
                    releaseInputBufferInternal(i);
                    this.i = null;
                }
                while (!this.c.isEmpty()) {
                    releaseInputBufferInternal(this.c.removeFirst());
                }
                while (!this.d.isEmpty()) {
                    this.d.removeFirst().release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @em1
    public void g(O o) {
        synchronized (this.b) {
            releaseOutputBufferInternal(o);
            maybeNotifyDecodeLoop();
        }
    }

    public final void h(int i) {
        r80.checkState(this.g == this.e.length);
        for (I i2 : this.e) {
            i2.ensureSpaceForWrite(i);
        }
    }

    @Override // defpackage.wj3
    @em1
    public void release() {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // defpackage.wj3
    public final void setOutputStartTimeUs(long j) {
        synchronized (this.b) {
            try {
                r80.checkState(this.g == this.e.length || this.k);
                this.n = j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wj3
    @l1b
    public final I dequeueInputBuffer() throws zj3 {
        I i;
        synchronized (this.b) {
            maybeThrowException();
            r80.checkState(this.i == null);
            int i2 = this.g;
            if (i2 == 0) {
                i = null;
            } else {
                I[] iArr = this.e;
                int i3 = i2 - 1;
                this.g = i3;
                i = iArr[i3];
            }
            this.i = i;
        }
        return i;
    }

    @Override // defpackage.wj3
    @l1b
    public final O dequeueOutputBuffer() throws zj3 {
        synchronized (this.b) {
            try {
                maybeThrowException();
                if (this.d.isEmpty()) {
                    return null;
                }
                return this.d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wj3
    public final void queueInputBuffer(I i) throws zj3 {
        synchronized (this.b) {
            maybeThrowException();
            r80.checkArgument(i == this.i);
            this.c.addLast(i);
            maybeNotifyDecodeLoop();
            this.i = null;
        }
    }
}
