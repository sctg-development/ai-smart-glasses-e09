package defpackage;

import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class at3 implements b6e {
    public static final Logger f = Logger.getLogger(xqg.class.getName());
    public final qxh a;
    public final Executor b;
    public final zl0 c;
    public final ky4 d;
    public final zsf e;

    @ip7
    public at3(Executor executor, zl0 zl0Var, qxh qxhVar, ky4 ky4Var, zsf zsfVar) {
        this.b = executor;
        this.c = zl0Var;
        this.a = qxhVar;
        this.d = ky4Var;
        this.e = zsfVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$schedule$0(mqg mqgVar, ux4 ux4Var) {
        this.d.persist(mqgVar, ux4Var);
        this.a.schedule(mqgVar, 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$schedule$1(final mqg mqgVar, arg argVar, ux4 ux4Var) {
        try {
            lqg lqgVar = this.c.get(mqgVar.getBackendName());
            if (lqgVar == null) {
                String str = String.format("Transport backend '%s' is not registered", mqgVar.getBackendName());
                f.warning(str);
                argVar.onSchedule(new IllegalArgumentException(str));
            } else {
                final ux4 ux4VarDecorate = lqgVar.decorate(ux4Var);
                this.e.runCriticalSection(new zsf.a() { // from class: ys3
                    @Override // zsf.a
                    public final Object execute() {
                        return this.a.lambda$schedule$0(mqgVar, ux4VarDecorate);
                    }
                });
                argVar.onSchedule(null);
            }
        } catch (Exception e) {
            f.warning("Error scheduling event " + e.getMessage());
            argVar.onSchedule(e);
        }
    }

    @Override // defpackage.b6e
    public void schedule(final mqg mqgVar, final ux4 ux4Var, final arg argVar) {
        this.b.execute(new Runnable() { // from class: xs3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$schedule$1(mqgVar, argVar, ux4Var);
            }
        });
    }
}
