package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes5.dex */
@ks2
public class es2 implements ds2, ss2 {
    public final String a;
    public final k74 b;
    public i94<d31> c;
    public final Future<?> e;
    public final kpb d = new kpb();
    public volatile boolean f = true;
    public d31 m = null;

    public class a implements Runnable {
        public final /* synthetic */ e6e a;
        public final /* synthetic */ String b;

        public a(e6e e6eVar, String str) {
            this.a = e6eVar;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (es2.this.f) {
                try {
                    fd5<?> fd5VarTake = es2.this.d.take();
                    bpb<?> bpbVar = fd5VarTake.b;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    h69.logOperationStarted(bpbVar);
                    h69.logOperationRunning(bpbVar);
                    q5d q5dVar = new q5d();
                    fd5VarTake.run(q5dVar, this.a);
                    q5dVar.awaitRelease();
                    h69.logOperationFinished(bpbVar, jCurrentTimeMillis, System.currentTimeMillis());
                } catch (InterruptedException e) {
                    synchronized (es2.this) {
                        try {
                            if (!es2.this.f) {
                                es2.this.a();
                                zwd.v("Terminated (%s)", h69.commonMacMessage(this.b));
                            }
                            zwd.e(e, "Error while processing connection operation queue", new Object[0]);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            es2.this.a();
            zwd.v("Terminated (%s)", h69.commonMacMessage(this.b));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> implements jbb<T> {
        public final /* synthetic */ bpb a;

        public class a implements io1 {
            public final /* synthetic */ fd5 a;

            public a(fd5 fd5Var) {
                this.a = fd5Var;
            }

            @Override // defpackage.io1
            public void cancel() {
                if (es2.this.d.remove(this.a)) {
                    h69.logOperationRemoved(b.this.a);
                }
            }
        }

        public b(bpb bpbVar) {
            this.a = bpbVar;
        }

        @Override // defpackage.jbb
        public void subscribe(s7b<T> s7bVar) {
            fd5 fd5Var = new fd5(this.a, s7bVar);
            s7bVar.setCancellable(new a(fd5Var));
            h69.logOperationQueued(this.a);
            es2.this.d.add(fd5Var);
        }
    }

    public class c extends i94<d31> {
        public c() {
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
        }

        @Override // defpackage.wgb
        public void onError(Throwable th) {
        }

        @Override // defpackage.wgb
        public void onNext(d31 d31Var) {
            es2.this.terminate(d31Var);
        }
    }

    @jp7
    public es2(@esa(v14.a) String str, k74 k74Var, @esa(p02.f.b) ExecutorService executorService, @esa(p02.g.c) e6e e6eVar) {
        this.a = str;
        this.b = k74Var;
        this.e = executorService.submit(new a(e6eVar, str));
    }

    public synchronized void a() {
        while (!this.d.isEmpty()) {
            this.d.takeNow().c.tryOnError(this.m);
        }
    }

    @Override // defpackage.ss2
    public void onConnectionSubscribed() {
        this.c = (i94) this.b.asValueOnlyObservable().subscribeWith(new c());
    }

    @Override // defpackage.ss2
    public void onConnectionUnsubscribed() {
        this.c.dispose();
        this.c = null;
        terminate(new c31(this.a, -1));
    }

    @Override // defpackage.v12
    @fpd({fpd.a.LIBRARY_GROUP})
    public synchronized <T> c4b<T> queue(bpb<T> bpbVar) {
        if (this.f) {
            return c4b.create(new b(bpbVar));
        }
        return c4b.error(this.m);
    }

    @Override // defpackage.ds2
    public synchronized void terminate(d31 d31Var) {
        if (this.m != null) {
            return;
        }
        zwd.d(d31Var, "Connection operations queue to be terminated (%s)", h69.commonMacMessage(this.a));
        this.f = false;
        this.m = d31Var;
        this.e.cancel(true);
    }
}
