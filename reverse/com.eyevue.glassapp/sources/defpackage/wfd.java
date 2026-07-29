package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface wfd extends Executor {

    public class a implements wfd {
        public final /* synthetic */ Executor a;
        public final /* synthetic */ qu2 b;

        public a(Executor executor, qu2 qu2Var) {
            this.a = executor;
            this.b = qu2Var;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.a.execute(runnable);
        }

        @Override // defpackage.wfd
        public void release() {
            this.b.accept(this.a);
        }
    }

    static <T extends Executor> wfd from(T t, qu2<T> qu2Var) {
        return new a(t, qu2Var);
    }

    void release();
}
