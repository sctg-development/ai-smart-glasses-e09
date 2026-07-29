package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class xj7 extends d6e {
    public static final d6e c = new xj7();
    public static final d6e.c d = new a();
    public static final p84 e;

    static {
        p84 p84VarEmpty = s94.empty();
        e = p84VarEmpty;
        p84VarEmpty.dispose();
    }

    private xj7() {
    }

    @Override // defpackage.d6e
    @hya
    public d6e.c createWorker() {
        return d;
    }

    @Override // defpackage.d6e
    @hya
    public p84 scheduleDirect(@hya Runnable runnable) {
        runnable.run();
        return e;
    }

    @Override // defpackage.d6e
    @hya
    public p84 schedulePeriodicallyDirect(@hya Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("This scheduler doesn't support periodic execution");
    }

    public static final class a extends d6e.c {
        @Override // defpackage.p84
        public void dispose() {
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return false;
        }

        @Override // d6e.c
        @hya
        public p84 schedule(@hya Runnable runnable) {
            runnable.run();
            return xj7.e;
        }

        @Override // d6e.c
        @hya
        public p84 schedulePeriodically(@hya Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            throw new UnsupportedOperationException("This scheduler doesn't support periodic execution");
        }

        @Override // d6e.c
        @hya
        public p84 schedule(@hya Runnable runnable, long j, @hya TimeUnit timeUnit) {
            throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
        }
    }

    @Override // defpackage.d6e
    @hya
    public p84 scheduleDirect(@hya Runnable runnable, long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
    }
}
