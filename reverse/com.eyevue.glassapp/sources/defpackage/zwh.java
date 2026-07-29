package defpackage;

import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class zwh {
    public final Executor a;
    public final ky4 b;
    public final qxh c;
    public final zsf d;

    @ip7
    public zwh(Executor executor, ky4 ky4Var, qxh qxhVar, zsf zsfVar) {
        this.a = executor;
        this.b = ky4Var;
        this.c = qxhVar;
        this.d = zsfVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$ensureContextsScheduled$0() {
        Iterator<mqg> it = this.b.loadActiveContexts().iterator();
        while (it.hasNext()) {
            this.c.schedule(it.next(), 1);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureContextsScheduled$1() {
        this.d.runCriticalSection(new zsf.a() { // from class: ywh
            @Override // zsf.a
            public final Object execute() {
                return this.a.lambda$ensureContextsScheduled$0();
            }
        });
    }

    public void ensureContextsScheduled() {
        this.a.execute(new Runnable() { // from class: xwh
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$ensureContextsScheduled$1();
            }
        });
    }
}
