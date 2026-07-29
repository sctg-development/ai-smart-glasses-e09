package defpackage;

import eif.b;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b5<ReqT, RespT, CallbackT extends eif.b> implements eif<CallbackT> {
    public static final long n;
    public static final long o;
    public static final double p = 1.5d;
    public static final long q;
    public static final long r;
    public static final long s;

    @l1b
    public ba0.b a;

    @l1b
    public ba0.b b;
    public final ro5 c;
    public final hea<ReqT, RespT> d;
    public final ba0 f;
    public final ba0.d g;
    public final ba0.d h;
    public l02<ReqT, RespT> k;
    public final b75 l;
    public final CallbackT m;
    public eif.a i = eif.a.Initial;
    public long j = 0;
    public final b5<ReqT, RespT, CallbackT>.b e = new b();

    public class a {
        public final long a;

        public a(long j) {
            this.a = j;
        }

        public void a(Runnable runnable) {
            b5.this.f.verifyIsCurrentThread();
            if (b5.this.j == this.a) {
                runnable.run();
            } else {
                x59.debug(b5.this.getClass().getSimpleName(), "stream callback skipped by CloseGuardedRunner.", new Object[0]);
            }
        }
    }

    @mkh
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b5.this.handleIdleCloseTimer();
        }
    }

    public class c implements rm7<RespT> {
        public final b5<ReqT, RespT, CallbackT>.a a;
        public int b = 0;

        public c(b5<ReqT, RespT, CallbackT>.a aVar) {
            this.a = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onClose$3(fhf fhfVar) {
            if (fhfVar.isOk()) {
                x59.debug(b5.this.getClass().getSimpleName(), "(%x) Stream closed.", Integer.valueOf(System.identityHashCode(b5.this)));
            } else {
                x59.warn(b5.this.getClass().getSimpleName(), "(%x) Stream closed with status: %s.", Integer.valueOf(System.identityHashCode(b5.this)), fhfVar);
            }
            b5.this.g(fhfVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onHeaders$0(bda bdaVar) {
            if (x59.isDebugEnabled()) {
                HashMap map = new HashMap();
                for (String str : bdaVar.keys()) {
                    if (ph3.e.contains(str.toLowerCase(Locale.ENGLISH))) {
                        map.put(str, (String) bdaVar.get(bda.i.of(str, bda.f)));
                    }
                }
                if (map.isEmpty()) {
                    return;
                }
                x59.debug(b5.this.getClass().getSimpleName(), "(%x) Stream received headers: %s", Integer.valueOf(System.identityHashCode(b5.this)), map);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onNext$1(int i, Object obj) {
            if (x59.isDebugEnabled()) {
                x59.debug(b5.this.getClass().getSimpleName(), "(%x) Stream received (%s): %s", Integer.valueOf(System.identityHashCode(b5.this)), Integer.valueOf(i), obj);
            }
            if (i == 1) {
                b5.this.onFirst(obj);
            } else {
                b5.this.onNext(obj);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onOpen$2() {
            x59.debug(b5.this.getClass().getSimpleName(), "(%x) Stream is open", Integer.valueOf(System.identityHashCode(b5.this)));
            b5.this.onOpen();
        }

        @Override // defpackage.rm7
        public void onClose(final fhf fhfVar) {
            this.a.a(new Runnable() { // from class: f5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onClose$3(fhfVar);
                }
            });
        }

        @Override // defpackage.rm7
        public void onHeaders(final bda bdaVar) {
            this.a.a(new Runnable() { // from class: d5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onHeaders$0(bdaVar);
                }
            });
        }

        @Override // defpackage.rm7
        public void onNext(final RespT respt) {
            final int i = this.b + 1;
            this.a.a(new Runnable() { // from class: c5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onNext$1(i, respt);
                }
            });
            this.b = i;
        }

        @Override // defpackage.rm7
        public void onOpen() {
            this.a.a(new Runnable() { // from class: e5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onOpen$2();
                }
            });
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        n = timeUnit.toMillis(1L);
        TimeUnit timeUnit2 = TimeUnit.MINUTES;
        o = timeUnit2.toMillis(1L);
        q = timeUnit2.toMillis(1L);
        r = timeUnit.toMillis(10L);
        s = timeUnit.toMillis(10L);
    }

    public b5(ro5 ro5Var, hea<ReqT, RespT> heaVar, ba0 ba0Var, ba0.d dVar, ba0.d dVar2, ba0.d dVar3, CallbackT callbackt) {
        this.c = ro5Var;
        this.d = heaVar;
        this.f = ba0Var;
        this.g = dVar2;
        this.h = dVar3;
        this.m = callbackt;
        this.l = new b75(ba0Var, dVar, n, 1.5d, o);
    }

    private void cancelHealthCheck() {
        ba0.b bVar = this.a;
        if (bVar != null) {
            bVar.cancel();
            this.a = null;
        }
    }

    private void cancelIdleCheck() {
        ba0.b bVar = this.b;
        if (bVar != null) {
            bVar.cancel();
            this.b = null;
        }
    }

    private void close(eif.a aVar, fhf fhfVar) {
        n80.hardAssert(isStarted(), "Only started streams should be closed.", new Object[0]);
        eif.a aVar2 = eif.a.Error;
        n80.hardAssert(aVar == aVar2 || fhfVar.isOk(), "Can't provide an error when not in an error state.", new Object[0]);
        this.f.verifyIsCurrentThread();
        if (ph3.isMissingSslCiphers(fhfVar)) {
            v8h.crashMainThread(new IllegalStateException(ph3.d, fhfVar.getCause()));
        }
        cancelIdleCheck();
        cancelHealthCheck();
        this.l.cancel();
        this.j++;
        fhf.b code = fhfVar.getCode();
        if (code == fhf.b.OK) {
            this.l.reset();
        } else if (code == fhf.b.RESOURCE_EXHAUSTED) {
            x59.debug(getClass().getSimpleName(), "(%x) Using maximum backoff delay to prevent overloading the backend.", Integer.valueOf(System.identityHashCode(this)));
            this.l.resetToMax();
        } else if (code == fhf.b.UNAUTHENTICATED && this.i != eif.a.Healthy) {
            this.c.invalidateToken();
        } else if (code == fhf.b.UNAVAILABLE && ((fhfVar.getCause() instanceof UnknownHostException) || (fhfVar.getCause() instanceof ConnectException))) {
            this.l.setTemporaryMaxDelay(s);
        }
        if (aVar != aVar2) {
            x59.debug(getClass().getSimpleName(), "(%x) Performing stream teardown", Integer.valueOf(System.identityHashCode(this)));
            i();
        }
        if (this.k != null) {
            if (fhfVar.isOk()) {
                x59.debug(getClass().getSimpleName(), "(%x) Closing stream client-side", Integer.valueOf(System.identityHashCode(this)));
                try {
                    this.k.halfClose();
                } catch (IllegalStateException e) {
                    x59.debug(getClass().getSimpleName(), "(%x) Closing stream client-side result in exception: [%s]", Integer.valueOf(System.identityHashCode(this)), e);
                }
            }
            this.k = null;
        }
        this.i = aVar;
        this.m.onClose(fhfVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleIdleCloseTimer() {
        if (isOpen()) {
            close(eif.a.Initial, fhf.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onOpen$0() {
        if (isOpen()) {
            this.i = eif.a.Healthy;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performBackoff$1() {
        eif.a aVar = this.i;
        n80.hardAssert(aVar == eif.a.Backoff, "State should still be backoff but was %s", aVar);
        this.i = eif.a.Initial;
        start();
        n80.hardAssert(isStarted(), "Stream should have started", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onOpen() {
        this.i = eif.a.Open;
        this.m.onOpen();
        if (this.a == null) {
            this.a = this.f.enqueueAfterDelay(this.h, r, new Runnable() { // from class: a5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onOpen$0();
                }
            });
        }
    }

    private void performBackoff() {
        n80.hardAssert(this.i == eif.a.Error, "Should only perform backoff in an error state", new Object[0]);
        this.i = eif.a.Backoff;
        this.l.backoffAndRun(new Runnable() { // from class: z4
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$performBackoff$1();
            }
        });
    }

    @mkh
    public void g(fhf fhfVar) {
        n80.hardAssert(isStarted(), "Can't handle server close on non-started stream!", new Object[0]);
        close(eif.a.Error, fhfVar);
    }

    public void h() {
        if (isOpen() && this.b == null) {
            this.b = this.f.enqueueAfterDelay(this.g, q, this.e);
        }
    }

    public void i() {
    }

    @Override // defpackage.eif
    public void inhibitBackoff() {
        n80.hardAssert(!isStarted(), "Can only inhibit backoff after in a stopped state", new Object[0]);
        this.f.verifyIsCurrentThread();
        this.i = eif.a.Initial;
        this.l.reset();
    }

    @Override // defpackage.eif
    public boolean isOpen() {
        this.f.verifyIsCurrentThread();
        eif.a aVar = this.i;
        return aVar == eif.a.Open || aVar == eif.a.Healthy;
    }

    @Override // defpackage.eif
    public boolean isStarted() {
        this.f.verifyIsCurrentThread();
        eif.a aVar = this.i;
        return aVar == eif.a.Starting || aVar == eif.a.Backoff || isOpen();
    }

    public void j(ReqT reqt) {
        this.f.verifyIsCurrentThread();
        x59.debug(getClass().getSimpleName(), "(%x) Stream sending: %s", Integer.valueOf(System.identityHashCode(this)), reqt);
        cancelIdleCheck();
        this.k.sendMessage(reqt);
    }

    public abstract void onFirst(RespT respt);

    public abstract void onNext(RespT respt);

    @Override // defpackage.eif
    public void start() {
        this.f.verifyIsCurrentThread();
        n80.hardAssert(this.k == null, "Last call still set", new Object[0]);
        n80.hardAssert(this.b == null, "Idle timer still set", new Object[0]);
        eif.a aVar = this.i;
        if (aVar == eif.a.Error) {
            performBackoff();
            return;
        }
        n80.hardAssert(aVar == eif.a.Initial, "Already started", new Object[0]);
        this.k = this.c.f(this.d, new c(new a(this.j)));
        this.i = eif.a.Starting;
    }

    @Override // defpackage.eif
    public void stop() {
        if (isStarted()) {
            close(eif.a.Initial, fhf.e);
        }
    }
}
