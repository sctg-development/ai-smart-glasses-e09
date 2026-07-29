package defpackage;

import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class rm0<T> {
    public final h27 a;
    public final h27 b;
    public final a<T> c;
    public T d;
    public T e;
    public int f;

    public interface a<T> {
        void onStateChanged(T t, T t2);
    }

    public rm0(T t, Looper looper, Looper looper2, v22 v22Var, a<T> aVar) {
        this.a = v22Var.createHandler(looper, null);
        this.b = v22Var.createHandler(looper2, null);
        this.d = t;
        this.e = t;
        this.c = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$setStateInBackground$2(Object obj) {
        if (this.f == 0) {
            updateStateInForeground(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$updateStateAsync$0(Object obj) {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            updateStateInForeground(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateStateAsync$1(bn6 bn6Var) {
        final T t = (T) bn6Var.apply(this.e);
        this.e = t;
        runInForeground(new Runnable() { // from class: qm0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$updateStateAsync$0(t);
            }
        });
    }

    private void runInForeground(Runnable runnable) {
        if (this.b.getLooper().getThread().isAlive()) {
            this.b.post(runnable);
        }
    }

    private void updateStateInForeground(T t) {
        T t2 = this.d;
        this.d = t;
        if (t2.equals(t)) {
            return;
        }
        this.c.onStateChanged(t2, t);
    }

    public T get() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == this.b.getLooper()) {
            return this.d;
        }
        r80.checkState(looperMyLooper == this.a.getLooper());
        return this.e;
    }

    public void runInBackground(Runnable runnable) {
        if (this.a.getLooper().getThread().isAlive()) {
            this.a.post(runnable);
        }
    }

    public void setStateInBackground(final T t) {
        this.e = t;
        runInForeground(new Runnable() { // from class: pm0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setStateInBackground$2(t);
            }
        });
    }

    public void updateStateAsync(bn6<T, T> bn6Var, final bn6<T, T> bn6Var2) {
        r80.checkState(Looper.myLooper() == this.b.getLooper());
        this.f++;
        runInBackground(new Runnable() { // from class: om0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$updateStateAsync$1(bn6Var2);
            }
        });
        updateStateInForeground(bn6Var.apply(this.d));
    }
}
