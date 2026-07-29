package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public class t6e extends e6e implements o84 {
    public static final o84 f = new g();
    public static final o84 m = o84.disposed();
    public final e6e c;
    public final a56<vw5<he2>> d;
    public o84 e;

    public static final class a implements im6<f, he2> {
        public final e6e.c a;

        /* JADX INFO: renamed from: t6e$a$a, reason: collision with other inner class name */
        public final class C0686a extends he2 {
            public final f a;

            public C0686a(f action) {
                this.a = action;
            }

            @Override // defpackage.he2
            public void subscribeActual(mh2 actionCompletable) {
                actionCompletable.onSubscribe(this.a);
                this.a.a(a.this.a, actionCompletable);
            }
        }

        public a(e6e.c actualWorker) {
            this.a = actualWorker;
        }

        @Override // defpackage.im6
        public he2 apply(final f action) {
            return new C0686a(action);
        }
    }

    public static class b extends f {
        public final Runnable a;
        public final long b;
        public final TimeUnit c;

        public b(Runnable action, long delayTime, TimeUnit unit) {
            this.a = action;
            this.b = delayTime;
            this.c = unit;
        }

        @Override // t6e.f
        public o84 b(e6e.c actualWorker, mh2 actionCompletable) {
            return actualWorker.schedule(new d(this.a, actionCompletable), this.b, this.c);
        }
    }

    public static class c extends f {
        public final Runnable a;

        public c(Runnable action) {
            this.a = action;
        }

        @Override // t6e.f
        public o84 b(e6e.c actualWorker, mh2 actionCompletable) {
            return actualWorker.schedule(new d(this.a, actionCompletable));
        }
    }

    public static class d implements Runnable {
        public final mh2 a;
        public final Runnable b;

        public d(Runnable action, mh2 actionCompletable) {
            this.b = action;
            this.a = actionCompletable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.b.run();
            } finally {
                this.a.onComplete();
            }
        }
    }

    public static abstract class f extends AtomicReference<o84> implements o84 {
        public f() {
            super(t6e.f);
        }

        public void a(e6e.c actualWorker, mh2 actionCompletable) {
            o84 o84Var;
            o84 o84Var2 = get();
            if (o84Var2 != t6e.m && o84Var2 == (o84Var = t6e.f)) {
                o84 o84VarB = b(actualWorker, actionCompletable);
                if (compareAndSet(o84Var, o84VarB)) {
                    return;
                }
                o84VarB.dispose();
            }
        }

        public abstract o84 b(e6e.c actualWorker, mh2 actionCompletable);

        @Override // defpackage.o84
        public void dispose() {
            getAndSet(t6e.m).dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get().isDisposed();
        }
    }

    public static final class g implements o84 {
        @Override // defpackage.o84
        public void dispose() {
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t6e(im6<vw5<vw5<he2>>, he2> combine, e6e actualScheduler) {
        this.c = actualScheduler;
        a56 serialized = g1h.create().toSerialized();
        this.d = serialized;
        try {
            this.e = ((he2) combine.apply(serialized)).subscribe();
        } catch (Throwable th) {
            throw bz4.wrapOrThrow(th);
        }
    }

    @Override // defpackage.e6e
    @iya
    public e6e.c createWorker() {
        e6e.c cVarCreateWorker = this.c.createWorker();
        a56<T> serialized = g1h.create().toSerialized();
        vw5<he2> map = serialized.map(new a(cVarCreateWorker));
        e eVar = new e(serialized, cVarCreateWorker);
        this.d.onNext(map);
        return eVar;
    }

    @Override // defpackage.o84
    public void dispose() {
        this.e.dispose();
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return this.e.isDisposed();
    }

    public static final class e extends e6e.c {
        public final AtomicBoolean a = new AtomicBoolean();
        public final a56<f> b;
        public final e6e.c c;

        public e(a56<f> actionProcessor, e6e.c actualWorker) {
            this.b = actionProcessor;
            this.c = actualWorker;
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.a.compareAndSet(false, true)) {
                this.b.onComplete();
                this.c.dispose();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.a.get();
        }

        @Override // e6e.c
        @iya
        public o84 schedule(@iya final Runnable action, final long delayTime, @iya final TimeUnit unit) {
            b bVar = new b(action, delayTime, unit);
            this.b.onNext(bVar);
            return bVar;
        }

        @Override // e6e.c
        @iya
        public o84 schedule(@iya final Runnable action) {
            c cVar = new c(action);
            this.b.onNext(cVar);
            return cVar;
        }
    }
}
