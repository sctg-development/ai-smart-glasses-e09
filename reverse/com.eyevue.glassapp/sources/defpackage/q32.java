package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@tp4
public final class q32 implements Closeable {
    public static final a d = new a() { // from class: p32
        @Override // q32.a
        public final void suppress(Closeable closeable, Throwable th, Throwable th2) {
            q32.lambda$static$0(closeable, th, th2);
        }
    };

    @nkh
    public final a a;
    public final Deque<Closeable> b = new ArrayDeque(4);

    @tv1
    public Throwable c;

    @nkh
    public interface a {
        void suppress(Closeable closeable, Throwable thrown, Throwable suppressed);
    }

    @nkh
    public q32(a suppressor) {
        this.a = (a) bqc.checkNotNull(suppressor);
    }

    public static q32 create() {
        return new q32(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(Closeable closeable, Throwable th, Throwable th2) {
        if (th == th2) {
            return;
        }
        try {
            th.addSuppressed(th2);
        } catch (Throwable unused) {
            i32.a.log(Level.WARNING, "Suppressing exception thrown when closing " + closeable, th2);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Throwable th = this.c;
        while (!this.b.isEmpty()) {
            Closeable closeableRemoveFirst = this.b.removeFirst();
            try {
                closeableRemoveFirst.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                } else {
                    this.a.suppress(closeableRemoveFirst, th, th2);
                }
            }
        }
        if (this.c != null || th == null) {
            return;
        }
        w9g.throwIfInstanceOf(th, IOException.class);
        w9g.throwIfUnchecked(th);
        throw new AssertionError(th);
    }

    @vn1
    @qzb
    public <C extends Closeable> C register(@qzb C closeable) {
        if (closeable != null) {
            this.b.addFirst(closeable);
        }
        return closeable;
    }

    public RuntimeException rethrow(Throwable e) throws Throwable {
        bqc.checkNotNull(e);
        this.c = e;
        w9g.throwIfInstanceOf(e, IOException.class);
        w9g.throwIfUnchecked(e);
        throw new RuntimeException(e);
    }

    public <X extends Exception> RuntimeException rethrow(Throwable e, Class<X> declaredType) throws Exception {
        bqc.checkNotNull(e);
        this.c = e;
        w9g.throwIfInstanceOf(e, IOException.class);
        w9g.throwIfInstanceOf(e, declaredType);
        w9g.throwIfUnchecked(e);
        throw new RuntimeException(e);
    }

    public <X1 extends Exception, X2 extends Exception> RuntimeException rethrow(Throwable e, Class<X1> declaredType1, Class<X2> declaredType2) throws Exception {
        bqc.checkNotNull(e);
        this.c = e;
        w9g.throwIfInstanceOf(e, IOException.class);
        w9g.throwIfInstanceOf(e, declaredType1);
        w9g.throwIfInstanceOf(e, declaredType2);
        w9g.throwIfUnchecked(e);
        throw new RuntimeException(e);
    }
}
