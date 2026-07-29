package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public abstract class q4 implements fle {
    public static final tx8.a<fle.a> h = new a();
    public static final tx8.a<fle.a> i = new b();
    public static final tx8.a<fle.a> j;
    public static final tx8.a<fle.a> k;
    public static final tx8.a<fle.a> l;
    public static final tx8.a<fle.a> m;
    public static final tx8.a<fle.a> n;
    public static final tx8.a<fle.a> o;
    public final pha a = new pha();
    public final pha.a b = new h();
    public final pha.a c = new i();
    public final pha.a d = new g();
    public final pha.a e = new j();
    public final tx8<fle.a> f = new tx8<>();
    public volatile k g = new k(fle.b.NEW);

    public class a implements tx8.a<fle.a> {
        public String toString() {
            return "starting()";
        }

        @Override // tx8.a
        public void call(fle.a listener) {
            listener.starting();
        }
    }

    public class b implements tx8.a<fle.a> {
        public String toString() {
            return "running()";
        }

        @Override // tx8.a
        public void call(fle.a listener) {
            listener.running();
        }
    }

    public class c implements tx8.a<fle.a> {
        public final /* synthetic */ fle.b a;

        public c(final fle.b val$from) {
            this.a = val$from;
        }

        public String toString() {
            return "terminated({from = " + this.a + "})";
        }

        @Override // tx8.a
        public void call(fle.a listener) {
            listener.terminated(this.a);
        }
    }

    public class d implements tx8.a<fle.a> {
        public final /* synthetic */ fle.b a;

        public d(final fle.b val$from) {
            this.a = val$from;
        }

        public String toString() {
            return "stopping({from = " + this.a + "})";
        }

        @Override // tx8.a
        public void call(fle.a listener) {
            listener.stopping(this.a);
        }
    }

    public class e implements tx8.a<fle.a> {
        public final /* synthetic */ fle.b a;
        public final /* synthetic */ Throwable b;
        public final /* synthetic */ q4 c;

        public e(final q4 this$0, final fle.b val$from, final Throwable val$cause) {
            this.a = val$from;
            this.b = val$cause;
            this.c = this$0;
        }

        public String toString() {
            return "failed({from = " + this.a + ", cause = " + this.b + "})";
        }

        @Override // tx8.a
        public void call(fle.a listener) {
            listener.failed(this.a, this.b);
        }
    }

    public static /* synthetic */ class f {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[fle.b.values().length];
            a = iArr;
            try {
                iArr[fle.b.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[fle.b.STARTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[fle.b.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[fle.b.STOPPING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[fle.b.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[fle.b.FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public final class g extends pha.a {
        public g() {
            super(q4.this.a);
        }

        @Override // pha.a
        public boolean isSatisfied() {
            return q4.this.state().compareTo(fle.b.RUNNING) >= 0;
        }
    }

    public final class h extends pha.a {
        public h() {
            super(q4.this.a);
        }

        @Override // pha.a
        public boolean isSatisfied() {
            return q4.this.state() == fle.b.NEW;
        }
    }

    public final class i extends pha.a {
        public i() {
            super(q4.this.a);
        }

        @Override // pha.a
        public boolean isSatisfied() {
            return q4.this.state().compareTo(fle.b.RUNNING) <= 0;
        }
    }

    public final class j extends pha.a {
        public j() {
            super(q4.this.a);
        }

        @Override // pha.a
        public boolean isSatisfied() {
            return q4.this.state().compareTo(fle.b.TERMINATED) >= 0;
        }
    }

    public static final class k {
        public final fle.b a;
        public final boolean b;

        @tv1
        public final Throwable c;

        public k(fle.b internalState) {
            this(internalState, false, null);
        }

        public fle.b a() {
            return (this.b && this.a == fle.b.STARTING) ? fle.b.STOPPING : this.a;
        }

        public Throwable b() {
            fle.b bVar = this.a;
            bqc.checkState(bVar == fle.b.FAILED, "failureCause() is only valid if the service has failed, service is %s", bVar);
            Throwable th = this.c;
            Objects.requireNonNull(th);
            return th;
        }

        public k(fle.b internalState, boolean shutdownWhenStartupFinishes, @tv1 Throwable failure) {
            bqc.checkArgument(!shutdownWhenStartupFinishes || internalState == fle.b.STARTING, "shutdownWhenStartupFinishes can only be set if state is STARTING. Got %s instead.", internalState);
            bqc.checkArgument((failure != null) == (internalState == fle.b.FAILED), "A failure cause should be set if and only if the state is failed.  Got %s and %s instead.", internalState, failure);
            this.a = internalState;
            this.b = shutdownWhenStartupFinishes;
            this.c = failure;
        }
    }

    static {
        fle.b bVar = fle.b.STARTING;
        j = stoppingEvent(bVar);
        fle.b bVar2 = fle.b.RUNNING;
        k = stoppingEvent(bVar2);
        l = terminatedEvent(fle.b.NEW);
        m = terminatedEvent(bVar);
        n = terminatedEvent(bVar2);
        o = terminatedEvent(fle.b.STOPPING);
    }

    @h07("monitor")
    private void checkCurrentState(fle.b expected) {
        fle.b bVarState = state();
        if (bVarState != expected) {
            if (bVarState == fle.b.FAILED) {
                throw new IllegalStateException("Expected the service " + this + " to be " + expected + ", but the service has FAILED", failureCause());
            }
            throw new IllegalStateException("Expected the service " + this + " to be " + expected + ", but was " + bVarState);
        }
    }

    private void dispatchListenerEvents() throws Exception {
        if (this.a.isOccupiedByCurrentThread()) {
            return;
        }
        this.f.dispatch();
    }

    private void enqueueFailedEvent(final fle.b from, final Throwable cause) {
        this.f.enqueue(new e(this, from, cause));
    }

    private void enqueueRunningEvent() {
        this.f.enqueue(i);
    }

    private void enqueueStartingEvent() {
        this.f.enqueue(h);
    }

    private void enqueueStoppingEvent(final fle.b from) {
        if (from == fle.b.STARTING) {
            this.f.enqueue(j);
        } else {
            if (from != fle.b.RUNNING) {
                throw new AssertionError();
            }
            this.f.enqueue(k);
        }
    }

    private void enqueueTerminatedEvent(final fle.b from) {
        switch (f.a[from.ordinal()]) {
            case 1:
                this.f.enqueue(l);
                return;
            case 2:
                this.f.enqueue(m);
                return;
            case 3:
                this.f.enqueue(n);
                return;
            case 4:
                this.f.enqueue(o);
                return;
            case 5:
            case 6:
                throw new AssertionError();
            default:
                return;
        }
    }

    private static tx8.a<fle.a> stoppingEvent(final fle.b from) {
        return new d(from);
    }

    private static tx8.a<fle.a> terminatedEvent(final fle.b from) {
        return new c(from);
    }

    @Override // defpackage.fle
    public final void addListener(fle.a listener, Executor executor) {
        this.f.addListener(listener, executor);
    }

    @Override // defpackage.fle
    public final void awaitRunning() {
        this.a.enterWhenUninterruptibly(this.d);
        try {
            checkCurrentState(fle.b.RUNNING);
        } finally {
            this.a.leave();
        }
    }

    @Override // defpackage.fle
    public final void awaitTerminated() {
        this.a.enterWhenUninterruptibly(this.e);
        try {
            checkCurrentState(fle.b.TERMINATED);
        } finally {
            this.a.leave();
        }
    }

    @de6
    public void b() {
    }

    @de6
    public abstract void c();

    @de6
    public abstract void d();

    public final void e(Throwable cause) throws Exception {
        bqc.checkNotNull(cause);
        this.a.enter();
        try {
            fle.b bVarState = state();
            int i2 = f.a[bVarState.ordinal()];
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3 || i2 == 4) {
                    this.g = new k(fle.b.FAILED, false, cause);
                    enqueueFailedEvent(bVarState, cause);
                } else if (i2 != 5) {
                }
                this.a.leave();
                dispatchListenerEvents();
                return;
            }
            throw new IllegalStateException("Failed while in state:" + bVarState, cause);
        } catch (Throwable th) {
            this.a.leave();
            dispatchListenerEvents();
            throw th;
        }
    }

    public final void f() throws Exception {
        this.a.enter();
        try {
            if (this.g.a != fle.b.STARTING) {
                IllegalStateException illegalStateException = new IllegalStateException("Cannot notifyStarted() when the service is " + this.g.a);
                e(illegalStateException);
                throw illegalStateException;
            }
            if (this.g.b) {
                this.g = new k(fle.b.STOPPING);
                d();
            } else {
                this.g = new k(fle.b.RUNNING);
                enqueueRunningEvent();
            }
            this.a.leave();
            dispatchListenerEvents();
        } catch (Throwable th) {
            this.a.leave();
            dispatchListenerEvents();
            throw th;
        }
    }

    @Override // defpackage.fle
    public final Throwable failureCause() {
        return this.g.b();
    }

    public final void g() throws Exception {
        this.a.enter();
        try {
            fle.b bVarState = state();
            switch (f.a[bVarState.ordinal()]) {
                case 1:
                case 5:
                case 6:
                    throw new IllegalStateException("Cannot notifyStopped() when the service is " + bVarState);
                case 2:
                case 3:
                case 4:
                    this.g = new k(fle.b.TERMINATED);
                    enqueueTerminatedEvent(bVarState);
                    break;
            }
            this.a.leave();
            dispatchListenerEvents();
        } catch (Throwable th) {
            this.a.leave();
            dispatchListenerEvents();
            throw th;
        }
    }

    @Override // defpackage.fle
    public final boolean isRunning() {
        return state() == fle.b.RUNNING;
    }

    @Override // defpackage.fle
    @vn1
    public final fle startAsync() throws Exception {
        if (!this.a.enterIf(this.b)) {
            throw new IllegalStateException("Service " + this + " has already been started");
        }
        try {
            this.g = new k(fle.b.STARTING);
            enqueueStartingEvent();
            c();
        } catch (Throwable th) {
            try {
                sfc.b(th);
                e(th);
            } finally {
                this.a.leave();
                dispatchListenerEvents();
            }
        }
        return this;
    }

    @Override // defpackage.fle
    public final fle.b state() {
        return this.g.a();
    }

    @Override // defpackage.fle
    @vn1
    public final fle stopAsync() throws Exception {
        if (this.a.enterIf(this.c)) {
            try {
                fle.b bVarState = state();
                switch (f.a[bVarState.ordinal()]) {
                    case 1:
                        this.g = new k(fle.b.TERMINATED);
                        enqueueTerminatedEvent(fle.b.NEW);
                        break;
                    case 2:
                        fle.b bVar = fle.b.STARTING;
                        this.g = new k(bVar, true, null);
                        enqueueStoppingEvent(bVar);
                        b();
                        break;
                    case 3:
                        this.g = new k(fle.b.STOPPING);
                        enqueueStoppingEvent(fle.b.RUNNING);
                        d();
                        break;
                    case 4:
                    case 5:
                    case 6:
                        throw new AssertionError("isStoppable is incorrectly implemented, saw: " + bVarState);
                }
            } catch (Throwable th) {
                try {
                    sfc.b(th);
                    e(th);
                } finally {
                    this.a.leave();
                    dispatchListenerEvents();
                }
            }
        }
        return this;
    }

    public String toString() {
        return getClass().getSimpleName() + " [" + state() + "]";
    }

    @Override // defpackage.fle
    public final void awaitRunning(long timeout, TimeUnit unit) throws TimeoutException {
        if (this.a.enterWhenUninterruptibly(this.d, timeout, unit)) {
            try {
                checkCurrentState(fle.b.RUNNING);
            } finally {
                this.a.leave();
            }
        } else {
            throw new TimeoutException("Timed out waiting for " + this + " to reach the RUNNING state.");
        }
    }

    @Override // defpackage.fle
    public final void awaitTerminated(long timeout, TimeUnit unit) throws TimeoutException {
        if (this.a.enterWhenUninterruptibly(this.e, timeout, unit)) {
            try {
                checkCurrentState(fle.b.TERMINATED);
            } finally {
                this.a.leave();
            }
        } else {
            throw new TimeoutException("Timed out waiting for " + this + " to reach a terminal state. Current state: " + state());
        }
    }
}
