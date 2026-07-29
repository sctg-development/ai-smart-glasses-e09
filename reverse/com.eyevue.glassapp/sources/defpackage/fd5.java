package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public class fd5<T> implements Comparable<fd5> {
    public static final AtomicLong d = new AtomicLong(0);
    public final long a = d.getAndIncrement();
    public final bpb<T> b;
    public final s7b<T> c;

    public class a implements Runnable {
        public final /* synthetic */ q5d a;
        public final /* synthetic */ e6e b;

        /* JADX INFO: renamed from: fd5$a$a, reason: collision with other inner class name */
        public class C0357a implements wgb<T> {
            public C0357a() {
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onComplete() {
                fd5.this.c.onComplete();
            }

            @Override // defpackage.wgb
            public void onError(Throwable th) {
                fd5.this.c.tryOnError(th);
            }

            @Override // defpackage.wgb
            public void onNext(T t) {
                fd5.this.c.onNext(t);
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onSubscribe(o84 o84Var) {
                fd5.this.c.setDisposable(o84Var);
            }
        }

        public a(q5d q5dVar, e6e e6eVar) {
            this.a = q5dVar;
            this.b = e6eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            fd5.this.b.run(this.a).unsubscribeOn(this.b).subscribe(new C0357a());
        }
    }

    public fd5(bpb<T> bpbVar, s7b<T> s7bVar) {
        this.b = bpbVar;
        this.c = s7bVar;
    }

    public void run(q5d q5dVar, e6e e6eVar) {
        if (!this.c.isDisposed()) {
            e6eVar.scheduleDirect(new a(q5dVar, e6eVar));
        } else {
            h69.logOperationSkippedBecauseDisposedWhenAboutToRun(this.b);
            q5dVar.release();
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(@kya fd5 fd5Var) {
        int iCompareTo = this.b.compareTo((T) fd5Var.b);
        if (iCompareTo != 0 || fd5Var.b == this.b) {
            return iCompareTo;
        }
        return this.a < fd5Var.a ? -1 : 1;
    }
}
