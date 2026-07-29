package defpackage;

import java.util.IdentityHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@e9g
public final class dre {
    public static final long d = 1;
    public static final dre e = new dre(new a());
    public final IdentityHashMap<d<?>, c> a = new IdentityHashMap<>();
    public final e b;
    public ScheduledExecutorService c;

    public class a implements e {
        @Override // dre.e
        public ScheduledExecutorService createScheduledExecutor() {
            return Executors.newSingleThreadScheduledExecutor(b07.getThreadFactory("grpc-shared-destroyer-%d", true));
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ c a;
        public final /* synthetic */ d b;
        public final /* synthetic */ Object c;

        public b(c cVar, d dVar, Object obj) {
            this.a = cVar;
            this.b = dVar;
            this.c = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (dre.this) {
                try {
                    if (this.a.b == 0) {
                        try {
                            this.b.close(this.c);
                            dre.this.a.remove(this.b);
                            if (dre.this.a.isEmpty()) {
                                dre.this.c.shutdown();
                                dre.this.c = null;
                            }
                        } catch (Throwable th) {
                            dre.this.a.remove(this.b);
                            if (dre.this.a.isEmpty()) {
                                dre.this.c.shutdown();
                                dre.this.c = null;
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static class c {
        public final Object a;
        public int b;
        public ScheduledFuture<?> c;

        public c(Object obj) {
            this.a = obj;
        }
    }

    public interface d<T> {
        void close(T t);

        T create();
    }

    public interface e {
        ScheduledExecutorService createScheduledExecutor();
    }

    public dre(e eVar) {
        this.b = eVar;
    }

    public static <T> T get(d<T> dVar) {
        return (T) e.d(dVar);
    }

    public static <T> T release(d<T> dVar, T t) {
        return (T) e.e(dVar, t);
    }

    public synchronized <T> T d(d<T> dVar) {
        c cVar;
        try {
            cVar = this.a.get(dVar);
            if (cVar == null) {
                cVar = new c(dVar.create());
                this.a.put(dVar, cVar);
            }
            ScheduledFuture<?> scheduledFuture = cVar.c;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                cVar.c = null;
            }
            cVar.b++;
        } catch (Throwable th) {
            throw th;
        }
        return (T) cVar.a;
    }

    public synchronized <T> T e(d<T> dVar, T t) {
        try {
            c cVar = this.a.get(dVar);
            if (cVar == null) {
                throw new IllegalArgumentException("No cached instance found for " + dVar);
            }
            bqc.checkArgument(t == cVar.a, "Releasing the wrong instance");
            bqc.checkState(cVar.b > 0, "Refcount has already reached zero");
            int i = cVar.b - 1;
            cVar.b = i;
            if (i == 0) {
                bqc.checkState(cVar.c == null, "Destroy task already scheduled");
                if (this.c == null) {
                    this.c = this.b.createScheduledExecutor();
                }
                cVar.c = this.c.schedule(new x49(new b(cVar, dVar, t)), 1L, TimeUnit.SECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
        return null;
    }
}
