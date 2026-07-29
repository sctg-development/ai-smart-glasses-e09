package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class yj7 extends e6e {
    public static final e6e c = new yj7();
    public static final e6e.c d = new a();
    public static final o84 e;

    static {
        o84 o84VarEmpty = o84.empty();
        e = o84VarEmpty;
        o84VarEmpty.dispose();
    }

    private yj7() {
    }

    @Override // defpackage.e6e
    @iya
    public e6e.c createWorker() {
        return d;
    }

    @Override // defpackage.e6e
    @iya
    public o84 scheduleDirect(@iya Runnable run) {
        run.run();
        return e;
    }

    @Override // defpackage.e6e
    @iya
    public o84 schedulePeriodicallyDirect(@iya Runnable run, long initialDelay, long period, TimeUnit unit) {
        throw new UnsupportedOperationException("This scheduler doesn't support periodic execution");
    }

    public static final class a extends e6e.c {
        @Override // defpackage.o84
        public void dispose() {
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return false;
        }

        @Override // e6e.c
        @iya
        public o84 schedule(@iya Runnable run) {
            run.run();
            return yj7.e;
        }

        @Override // e6e.c
        @iya
        public o84 schedulePeriodically(@iya Runnable run, long initialDelay, long period, TimeUnit unit) {
            throw new UnsupportedOperationException("This scheduler doesn't support periodic execution");
        }

        @Override // e6e.c
        @iya
        public o84 schedule(@iya Runnable run, long delay, @iya TimeUnit unit) {
            throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
        }
    }

    @Override // defpackage.e6e
    @iya
    public o84 scheduleDirect(@iya Runnable run, long delay, TimeUnit unit) {
        throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
    }
}
