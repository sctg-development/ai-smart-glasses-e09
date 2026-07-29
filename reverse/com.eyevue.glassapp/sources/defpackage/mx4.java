package defpackage;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class mx4 implements mof, q1d {

    @k07("this")
    public final Map<Class<?>, ConcurrentHashMap<tx4<Object>, Executor>> a = new HashMap();

    @k07("this")
    public Queue<ix4<?>> b = new ArrayDeque();
    public final Executor c;

    public mx4(Executor executor) {
        this.c = executor;
    }

    private synchronized Set<Map.Entry<tx4<Object>, Executor>> getHandlers(ix4<?> ix4Var) {
        ConcurrentHashMap<tx4<Object>, Executor> concurrentHashMap;
        try {
            concurrentHashMap = this.a.get(ix4Var.getType());
        } catch (Throwable th) {
            throw th;
        }
        return concurrentHashMap == null ? Collections.emptySet() : concurrentHashMap.entrySet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$publish$0(Map.Entry entry, ix4 ix4Var) {
        ((tx4) entry.getKey()).handle(ix4Var);
    }

    public void b() {
        Queue<ix4<?>> queue;
        synchronized (this) {
            try {
                queue = this.b;
                if (queue != null) {
                    this.b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator<ix4<?>> it = queue.iterator();
            while (it.hasNext()) {
                publish(it.next());
            }
        }
    }

    @Override // defpackage.q1d
    public void publish(final ix4<?> ix4Var) {
        cqc.checkNotNull(ix4Var);
        synchronized (this) {
            try {
                Queue<ix4<?>> queue = this.b;
                if (queue != null) {
                    queue.add(ix4Var);
                    return;
                }
                for (final Map.Entry<tx4<Object>, Executor> entry : getHandlers(ix4Var)) {
                    entry.getValue().execute(new Runnable() { // from class: kx4
                        @Override // java.lang.Runnable
                        public final void run() {
                            mx4.lambda$publish$0(entry, ix4Var);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.mof
    public synchronized <T> void subscribe(Class<T> cls, Executor executor, tx4<? super T> tx4Var) {
        try {
            cqc.checkNotNull(cls);
            cqc.checkNotNull(tx4Var);
            cqc.checkNotNull(executor);
            if (!this.a.containsKey(cls)) {
                this.a.put(cls, new ConcurrentHashMap<>());
            }
            this.a.get(cls).put(tx4Var, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.mof
    public synchronized <T> void unsubscribe(Class<T> cls, tx4<? super T> tx4Var) {
        cqc.checkNotNull(cls);
        cqc.checkNotNull(tx4Var);
        if (this.a.containsKey(cls)) {
            ConcurrentHashMap<tx4<Object>, Executor> concurrentHashMap = this.a.get(cls);
            concurrentHashMap.remove(tx4Var);
            if (concurrentHashMap.isEmpty()) {
                this.a.remove(cls);
            }
        }
    }

    @Override // defpackage.mof
    public <T> void subscribe(Class<T> cls, tx4<? super T> tx4Var) {
        subscribe(cls, this.c, tx4Var);
    }
}
