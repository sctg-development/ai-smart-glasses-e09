package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class w12 implements v12 {
    public final kpb a = new kpb();

    public class a implements Runnable {
        public final /* synthetic */ e6e a;

        public a(e6e e6eVar) {
            this.a = e6eVar;
        }

        /* JADX INFO: Infinite loop detected, blocks: 8, insns: 0 */
        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    fd5<?> fd5VarTake = w12.this.a.take();
                    bpb<?> bpbVar = fd5VarTake.b;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    h69.logOperationStarted(bpbVar);
                    h69.logOperationRunning(bpbVar);
                    q5d q5dVar = new q5d();
                    fd5VarTake.run(q5dVar, this.a);
                    q5dVar.awaitRelease();
                    h69.logOperationFinished(bpbVar, jCurrentTimeMillis, System.currentTimeMillis());
                } catch (InterruptedException e) {
                    zwd.e(e, "Error while processing client operation queue", new Object[0]);
                }
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> implements jbb<T> {
        public final /* synthetic */ bpb a;

        public class a implements k8 {
            public final /* synthetic */ fd5 a;

            public a(fd5 fd5Var) {
                this.a = fd5Var;
            }

            @Override // defpackage.k8
            public void run() {
                if (w12.this.a.remove(this.a)) {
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
            s7bVar.setDisposable(o84.fromAction(new a(fd5Var)));
            h69.logOperationQueued(this.a);
            w12.this.a.add(fd5Var);
        }
    }

    @jp7
    public w12(@esa(p02.g.c) e6e e6eVar) {
        new Thread(new a(e6eVar)).start();
    }

    @Override // defpackage.v12
    @fpd({fpd.a.LIBRARY_GROUP})
    public <T> c4b<T> queue(bpb<T> bpbVar) {
        return c4b.create(new b(bpbVar));
    }
}
