package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class yx8<T> {
    public static final int j = 1;
    public final v22 a;
    public final h27 b;
    public final b<T> c;
    public final CopyOnWriteArraySet<c<T>> d;
    public final ArrayDeque<Runnable> e;
    public final ArrayDeque<Runnable> f;
    public final Object g;

    @k07("releasedLock")
    public boolean h;
    public boolean i;

    public interface a<T> {
        void invoke(T t);
    }

    public interface b<T> {
        void invoke(T t, sr5 sr5Var);
    }

    public static final class c<T> {
        public final T a;
        public sr5.b b = new sr5.b();
        public boolean c;
        public boolean d;

        public c(T t) {
            this.a = t;
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.a.equals(((c) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public void invoke(int i, a<T> aVar) {
            if (this.d) {
                return;
            }
            if (i != -1) {
                this.b.add(i);
            }
            this.c = true;
            aVar.invoke(this.a);
        }

        public void iterationFinished(b<T> bVar) {
            if (this.d || !this.c) {
                return;
            }
            sr5 sr5VarBuild = this.b.build();
            this.b = new sr5.b();
            this.c = false;
            bVar.invoke(this.a, sr5VarBuild);
        }

        public void release(b<T> bVar) {
            this.d = true;
            if (this.c) {
                this.c = false;
                bVar.invoke(this.a, this.b.build());
            }
        }
    }

    public yx8(Looper looper, v22 v22Var, b<T> bVar) {
        this(new CopyOnWriteArraySet(), looper, v22Var, bVar, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleMessage(Message message) {
        Iterator<c<T>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().iterationFinished(this.c);
            if (this.b.hasMessages(1)) {
                break;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$queueEvent$0(CopyOnWriteArraySet copyOnWriteArraySet, int i, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).invoke(i, aVar);
        }
    }

    private void verifyCurrentThread() {
        if (this.i) {
            r80.checkState(Thread.currentThread() == this.b.getLooper().getThread());
        }
    }

    public void add(T t) {
        r80.checkNotNull(t);
        synchronized (this.g) {
            try {
                if (this.h) {
                    return;
                }
                this.d.add(new c<>(t));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void clear() {
        verifyCurrentThread();
        Iterator<c<T>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().release(this.c);
        }
        this.d.clear();
    }

    @vv1
    public yx8<T> copy(Looper looper, b<T> bVar) {
        return copy(looper, this.a, bVar);
    }

    public void flushEvents() {
        verifyCurrentThread();
        if (this.f.isEmpty()) {
            return;
        }
        if (!this.b.hasMessages(1)) {
            h27 h27Var = this.b;
            h27Var.sendMessageAtFrontOfQueue(h27Var.obtainMessage(1));
        }
        boolean zIsEmpty = this.e.isEmpty();
        this.e.addAll(this.f);
        this.f.clear();
        if (zIsEmpty) {
            while (!this.e.isEmpty()) {
                this.e.peekFirst().run();
                this.e.removeFirst();
            }
        }
    }

    public void queueEvent(final int i, final a<T> aVar) {
        verifyCurrentThread();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.d);
        this.f.add(new Runnable() { // from class: xx8
            @Override // java.lang.Runnable
            public final void run() {
                yx8.lambda$queueEvent$0(copyOnWriteArraySet, i, aVar);
            }
        });
    }

    public void release() {
        verifyCurrentThread();
        synchronized (this.g) {
            this.h = true;
        }
        Iterator<c<T>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().release(this.c);
        }
        this.d.clear();
    }

    public void remove(T t) {
        verifyCurrentThread();
        for (c<T> cVar : this.d) {
            if (cVar.a.equals(t)) {
                cVar.release(this.c);
                this.d.remove(cVar);
            }
        }
    }

    public void sendEvent(int i, a<T> aVar) {
        queueEvent(i, aVar);
        flushEvents();
    }

    @Deprecated
    public void setThrowsWhenUsingWrongThread(boolean z) {
        this.i = z;
    }

    public int size() {
        verifyCurrentThread();
        return this.d.size();
    }

    private yx8(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, Looper looper, v22 v22Var, b<T> bVar, boolean z) {
        this.a = v22Var;
        this.d = copyOnWriteArraySet;
        this.c = bVar;
        this.g = new Object();
        this.e = new ArrayDeque<>();
        this.f = new ArrayDeque<>();
        this.b = v22Var.createHandler(looper, new Handler.Callback() { // from class: wx8
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.a.handleMessage(message);
            }
        });
        this.i = z;
    }

    @vv1
    public yx8<T> copy(Looper looper, v22 v22Var, b<T> bVar) {
        return new yx8<>(this.d, looper, v22Var, bVar, this.i);
    }
}
