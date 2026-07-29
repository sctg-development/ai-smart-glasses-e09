package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
@kza
public final class at2 {
    public ArrayList<a> a = new ArrayList<>();
    public volatile ys2 b = ys2.IDLE;

    public static final class a {
        public final Runnable a;
        public final Executor b;

        public a(Runnable runnable, Executor executor) {
            this.a = runnable;
            this.b = executor;
        }

        public void a() {
            this.b.execute(this.a);
        }
    }

    public ys2 a() {
        ys2 ys2Var = this.b;
        if (ys2Var != null) {
            return ys2Var;
        }
        throw new UnsupportedOperationException("Channel state API is not implemented");
    }

    public void b(@tya ys2 ys2Var) {
        bqc.checkNotNull(ys2Var, "newState");
        if (this.b == ys2Var || this.b == ys2.SHUTDOWN) {
            return;
        }
        this.b = ys2Var;
        if (this.a.isEmpty()) {
            return;
        }
        ArrayList<a> arrayList = this.a;
        this.a = new ArrayList<>();
        Iterator<a> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public void c(Runnable runnable, Executor executor, ys2 ys2Var) {
        bqc.checkNotNull(runnable, "callback");
        bqc.checkNotNull(executor, "executor");
        bqc.checkNotNull(ys2Var, "source");
        a aVar = new a(runnable, executor);
        if (this.b != ys2Var) {
            aVar.a();
        } else {
            this.a.add(aVar);
        }
    }
}
