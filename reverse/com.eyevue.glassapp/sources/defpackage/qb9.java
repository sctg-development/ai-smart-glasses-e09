package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes3.dex */
public class qb9<T> {
    public static Executor e = Executors.newCachedThreadPool();
    public final Set<fb9<T>> a;
    public final Set<fb9<Throwable>> b;
    public final Handler c;

    @l1b
    public volatile ob9<T> d;

    public class a extends FutureTask<ob9<T>> {
        public a(Callable<ob9<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (isCancelled()) {
                return;
            }
            try {
                qb9.this.setResult(get());
            } catch (InterruptedException | ExecutionException e) {
                qb9.this.setResult(new ob9(e));
            }
        }
    }

    @fpd({fpd.a.LIBRARY})
    public qb9(Callable<ob9<T>> callable) {
        this(callable, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyListeners$0() {
        ob9<T> ob9Var = this.d;
        if (ob9Var == null) {
            return;
        }
        if (ob9Var.getValue() != null) {
            notifySuccessListeners(ob9Var.getValue());
        } else {
            notifyFailureListeners(ob9Var.getException());
        }
    }

    private synchronized void notifyFailureListeners(Throwable th) {
        ArrayList arrayList = new ArrayList(this.b);
        if (arrayList.isEmpty()) {
            v59.warning("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((fb9) it.next()).onResult(th);
        }
    }

    private void notifyListeners() {
        this.c.post(new Runnable() { // from class: pb9
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$notifyListeners$0();
            }
        });
    }

    private synchronized void notifySuccessListeners(T t) {
        Iterator it = new ArrayList(this.a).iterator();
        while (it.hasNext()) {
            ((fb9) it.next()).onResult(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResult(@l1b ob9<T> ob9Var) {
        if (this.d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.d = ob9Var;
        notifyListeners();
    }

    public synchronized qb9<T> addFailureListener(fb9<Throwable> fb9Var) {
        try {
            ob9<T> ob9Var = this.d;
            if (ob9Var != null && ob9Var.getException() != null) {
                fb9Var.onResult(ob9Var.getException());
            }
            this.b.add(fb9Var);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized qb9<T> addListener(fb9<T> fb9Var) {
        try {
            ob9<T> ob9Var = this.d;
            if (ob9Var != null && ob9Var.getValue() != null) {
                fb9Var.onResult(ob9Var.getValue());
            }
            this.a.add(fb9Var);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized qb9<T> removeFailureListener(fb9<Throwable> fb9Var) {
        this.b.remove(fb9Var);
        return this;
    }

    public synchronized qb9<T> removeListener(fb9<T> fb9Var) {
        this.a.remove(fb9Var);
        return this;
    }

    @fpd({fpd.a.LIBRARY})
    public qb9(Callable<ob9<T>> callable, boolean z) {
        this.a = new LinkedHashSet(1);
        this.b = new LinkedHashSet(1);
        this.c = new Handler(Looper.getMainLooper());
        this.d = null;
        if (!z) {
            e.execute(new a(callable));
            return;
        }
        try {
            setResult(callable.call());
        } catch (Throwable th) {
            setResult(new ob9<>(th));
        }
    }
}
