package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
@h
public class ax2 {
    public static final int e = 1000;
    public final e a;
    public final u9c.d<k<?>, Object> b;
    public final int c;
    public static final Logger d = Logger.getLogger(ax2.class.getName());
    public static final ax2 f = new ax2();

    public class a implements Runnable {
        public final /* synthetic */ Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            ax2 ax2VarAttach = ax2.this.attach();
            try {
                this.a.run();
            } finally {
                ax2.this.detach(ax2VarAttach);
            }
        }
    }

    public final class b implements Executor {
        public final /* synthetic */ Executor a;

        public b(Executor executor) {
            this.a = executor;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.a.execute(ax2.current().wrap(runnable));
        }
    }

    public final class c implements Executor {
        public final /* synthetic */ Executor a;

        public c(Executor executor) {
            this.a = executor;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.a.execute(ax2.this.wrap(runnable));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [C] */
    public class d<C> implements Callable<C> {
        public final /* synthetic */ Callable a;

        public d(Callable callable) {
            this.a = callable;
        }

        @Override // java.util.concurrent.Callable
        public C call() throws Exception {
            ax2 ax2VarAttach = ax2.this.attach();
            try {
                return (C) this.a.call();
            } finally {
                ax2.this.detach(ax2VarAttach);
            }
        }
    }

    public static final class e extends ax2 implements Closeable {
        public final ax2 C;
        public ArrayList<j> F;
        public g H;
        public Throwable L;
        public ScheduledFuture<?> M;
        public boolean N;
        public final ii3 m;

        public class a implements g {
            public a() {
            }

            @Override // ax2.g
            public void cancelled(ax2 ax2Var) {
                e.this.cancel(ax2Var.cancellationCause());
            }
        }

        public final class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    e.this.cancel(new TimeoutException("context timed out"));
                } catch (Throwable th) {
                    ax2.d.log(Level.SEVERE, "Cancel threw an exception, which should not happen", th);
                }
            }
        }

        public /* synthetic */ e(ax2 ax2Var, a aVar) {
            this(ax2Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addListenerInternal(j jVar) {
            synchronized (this) {
                try {
                    if (isCancelled()) {
                        jVar.b();
                    } else {
                        ArrayList<j> arrayList = this.F;
                        if (arrayList == null) {
                            ArrayList<j> arrayList2 = new ArrayList<>();
                            this.F = arrayList2;
                            arrayList2.add(jVar);
                            if (this.a != null) {
                                a aVar = new a();
                                this.H = aVar;
                                this.a.addListenerInternal(new j(i.INSTANCE, aVar, this));
                            }
                        } else {
                            arrayList.add(jVar);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private void notifyAndClearListeners() {
            synchronized (this) {
                try {
                    ArrayList<j> arrayList = this.F;
                    if (arrayList == null) {
                        return;
                    }
                    g gVar = this.H;
                    this.H = null;
                    this.F = null;
                    for (j jVar : arrayList) {
                        if (jVar.c == this) {
                            jVar.b();
                        }
                    }
                    for (j jVar2 : arrayList) {
                        if (jVar2.c != this) {
                            jVar2.b();
                        }
                    }
                    e eVar = this.a;
                    if (eVar != null) {
                        eVar.removeListener(gVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeListenerInternal(g gVar, ax2 ax2Var) {
            synchronized (this) {
                try {
                    ArrayList<j> arrayList = this.F;
                    if (arrayList != null) {
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            j jVar = this.F.get(size);
                            if (jVar.b == gVar && jVar.c == ax2Var) {
                                this.F.remove(size);
                                break;
                            }
                        }
                        if (this.F.isEmpty()) {
                            e eVar = this.a;
                            if (eVar != null) {
                                eVar.removeListener(this.H);
                            }
                            this.H = null;
                            this.F = null;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUpDeadlineCancellation(ii3 ii3Var, ScheduledExecutorService scheduledExecutorService) {
            if (ii3Var.isExpired()) {
                cancel(new TimeoutException("context timed out"));
            } else {
                synchronized (this) {
                    this.M = ii3Var.runOnExpiration(new b(), scheduledExecutorService);
                }
            }
        }

        @Override // defpackage.ax2
        public void addListener(g gVar, Executor executor) {
            ax2.b(gVar, "cancellationListener");
            ax2.b(executor, "executor");
            addListenerInternal(new j(executor, gVar, this));
        }

        @Override // defpackage.ax2
        public ax2 attach() {
            return this.C.attach();
        }

        @Override // defpackage.ax2
        public int c() {
            int size;
            synchronized (this) {
                ArrayList<j> arrayList = this.F;
                size = arrayList == null ? 0 : arrayList.size();
            }
            return size;
        }

        @f
        public boolean cancel(Throwable th) {
            ScheduledFuture<?> scheduledFuture;
            boolean z;
            synchronized (this) {
                try {
                    scheduledFuture = null;
                    if (this.N) {
                        z = false;
                    } else {
                        z = true;
                        this.N = true;
                        ScheduledFuture<?> scheduledFuture2 = this.M;
                        if (scheduledFuture2 != null) {
                            this.M = null;
                            scheduledFuture = scheduledFuture2;
                        }
                        this.L = th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            if (z) {
                notifyAndClearListeners();
            }
            return z;
        }

        @Override // defpackage.ax2
        public Throwable cancellationCause() {
            if (isCancelled()) {
                return this.L;
            }
            return null;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            cancel(null);
        }

        @Override // defpackage.ax2
        public void detach(ax2 ax2Var) {
            this.C.detach(ax2Var);
        }

        public void detachAndCancel(ax2 ax2Var, Throwable th) {
            try {
                detach(ax2Var);
            } finally {
                cancel(th);
            }
        }

        @Override // defpackage.ax2
        public ii3 getDeadline() {
            return this.m;
        }

        @Override // defpackage.ax2
        public boolean isCancelled() {
            synchronized (this) {
                try {
                    if (this.N) {
                        return true;
                    }
                    if (!super.isCancelled()) {
                        return false;
                    }
                    cancel(super.cancellationCause());
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.ax2
        @Deprecated
        public boolean isCurrent() {
            return this.C.isCurrent();
        }

        @Override // defpackage.ax2
        public void removeListener(g gVar) {
            removeListenerInternal(gVar, this);
        }

        public /* synthetic */ e(ax2 ax2Var, ii3 ii3Var, a aVar) {
            this(ax2Var, ii3Var);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private e(ax2 ax2Var) {
            a aVar = null;
            super(ax2Var, ax2Var.b, aVar);
            this.m = ax2Var.getDeadline();
            this.C = new ax2(this, this.b, aVar);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private e(ax2 ax2Var, ii3 ii3Var) {
            a aVar = null;
            super(ax2Var, ax2Var.b, aVar);
            this.m = ii3Var;
            this.C = new ax2(this, this.b, aVar);
        }
    }

    public @interface f {
    }

    public interface g {
        void cancelled(ax2 ax2Var);
    }

    public @interface h {
    }

    public enum i implements Executor {
        INSTANCE;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Context.DirectExecutor";
        }
    }

    public static final class j implements Runnable {
        public final Executor a;
        public final g b;
        public final ax2 c;

        public j(Executor executor, g gVar, ax2 ax2Var) {
            this.a = executor;
            this.b = gVar;
            this.c = ax2Var;
        }

        public void b() {
            try {
                this.a.execute(this);
            } catch (Throwable th) {
                ax2.d.log(Level.INFO, "Exception notifying context listener", th);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.cancelled(this.c);
        }
    }

    public static final class k<T> {
        public final String a;
        public final T b;

        public k(String str) {
            this(str, null);
        }

        public T get() {
            return get(ax2.current());
        }

        public String toString() {
            return this.a;
        }

        public k(String str, T t) {
            this.a = (String) ax2.b(str, "name");
            this.b = t;
        }

        public T get(ax2 ax2Var) {
            T t = (T) u9c.a(ax2Var.b, this);
            return t == null ? this.b : t;
        }
    }

    public static final class l {
        public static final m a;

        static {
            AtomicReference atomicReference = new AtomicReference();
            a = createStorage(atomicReference);
            Throwable th = (Throwable) atomicReference.get();
            if (th != null) {
                ax2.d.log(Level.FINE, "Storage override doesn't exist. Using default", th);
            }
        }

        private l() {
        }

        private static m createStorage(AtomicReference<? super ClassNotFoundException> atomicReference) {
            try {
                return (m) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(m.class).getConstructor(null).newInstance(null);
            } catch (ClassNotFoundException e) {
                atomicReference.set(e);
                return new p8g();
            } catch (Exception e2) {
                throw new RuntimeException("Storage override failed to initialize", e2);
            }
        }
    }

    public static abstract class m {
        public abstract ax2 current();

        public abstract void detach(ax2 ax2Var, ax2 ax2Var2);

        public abstract ax2 doAttach(ax2 ax2Var);
    }

    public /* synthetic */ ax2(ax2 ax2Var, u9c.d dVar, a aVar) {
        this(ax2Var, (u9c.d<k<?>, Object>) dVar);
    }

    public static e a(ax2 ax2Var) {
        return ax2Var instanceof e ? (e) ax2Var : ax2Var.a;
    }

    @f
    public static <T> T b(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public static ax2 current() {
        ax2 ax2VarCurrent = d().current();
        return ax2VarCurrent == null ? f : ax2VarCurrent;
    }

    public static Executor currentContextExecutor(Executor executor) {
        return new b(executor);
    }

    public static m d() {
        return l.a;
    }

    public static <T> k<T> key(String str) {
        return new k<>(str);
    }

    public static <T> k<T> keyWithDefault(String str, T t) {
        return new k<>(str, t);
    }

    private static void validateGeneration(int i2) {
        if (i2 == 1000) {
            d.log(Level.SEVERE, "Context ancestry chain length is abnormally long. This suggests an error in application code. Length exceeded: 1000", (Throwable) new Exception());
        }
    }

    public void addListener(g gVar, Executor executor) {
        b(gVar, "cancellationListener");
        b(executor, "executor");
        e eVar = this.a;
        if (eVar == null) {
            return;
        }
        eVar.addListenerInternal(new j(executor, gVar, this));
    }

    public ax2 attach() {
        ax2 ax2VarDoAttach = d().doAttach(this);
        return ax2VarDoAttach == null ? f : ax2VarDoAttach;
    }

    public int c() {
        e eVar = this.a;
        if (eVar == null) {
            return 0;
        }
        return eVar.c();
    }

    @f
    public <V> V call(Callable<V> callable) throws Exception {
        ax2 ax2VarAttach = attach();
        try {
            return callable.call();
        } finally {
            detach(ax2VarAttach);
        }
    }

    public Throwable cancellationCause() {
        e eVar = this.a;
        if (eVar == null) {
            return null;
        }
        return eVar.cancellationCause();
    }

    public void detach(ax2 ax2Var) {
        b(ax2Var, "toAttach");
        d().detach(this, ax2Var);
    }

    public Executor fixedContextExecutor(Executor executor) {
        return new c(executor);
    }

    public ax2 fork() {
        return new ax2(this.b, this.c + 1);
    }

    public ii3 getDeadline() {
        e eVar = this.a;
        if (eVar == null) {
            return null;
        }
        return eVar.getDeadline();
    }

    public boolean isCancelled() {
        e eVar = this.a;
        if (eVar == null) {
            return false;
        }
        return eVar.isCancelled();
    }

    public boolean isCurrent() {
        return current() == this;
    }

    public void removeListener(g gVar) {
        e eVar = this.a;
        if (eVar == null) {
            return;
        }
        eVar.removeListenerInternal(gVar, this);
    }

    public void run(Runnable runnable) {
        ax2 ax2VarAttach = attach();
        try {
            runnable.run();
        } finally {
            detach(ax2VarAttach);
        }
    }

    public e withCancellation() {
        return new e(this, (a) null);
    }

    public e withDeadline(ii3 ii3Var, ScheduledExecutorService scheduledExecutorService) {
        boolean z;
        b(ii3Var, "deadline");
        b(scheduledExecutorService, "scheduler");
        ii3 deadline = getDeadline();
        if (deadline == null || deadline.compareTo(ii3Var) > 0) {
            z = true;
        } else {
            z = false;
            ii3Var = deadline;
        }
        e eVar = new e(this, ii3Var, null);
        if (z) {
            eVar.setUpDeadlineCancellation(ii3Var, scheduledExecutorService);
        }
        return eVar;
    }

    public e withDeadlineAfter(long j2, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return withDeadline(ii3.after(j2, timeUnit), scheduledExecutorService);
    }

    public <V> ax2 withValue(k<V> kVar, V v) {
        return new ax2(this, (u9c.d<k<?>, Object>) u9c.b(this.b, kVar, v));
    }

    public <V1, V2> ax2 withValues(k<V1> kVar, V1 v1, k<V2> kVar2, V2 v2) {
        return new ax2(this, (u9c.d<k<?>, Object>) u9c.b(u9c.b(this.b, kVar, v1), kVar2, v2));
    }

    public Runnable wrap(Runnable runnable) {
        return new a(runnable);
    }

    private ax2(u9c.d<k<?>, Object> dVar, int i2) {
        this.a = null;
        this.b = dVar;
        this.c = i2;
        validateGeneration(i2);
    }

    public <C> Callable<C> wrap(Callable<C> callable) {
        return new d(callable);
    }

    public <V1, V2, V3> ax2 withValues(k<V1> kVar, V1 v1, k<V2> kVar2, V2 v2, k<V3> kVar3, V3 v3) {
        return new ax2(this, (u9c.d<k<?>, Object>) u9c.b(u9c.b(u9c.b(this.b, kVar, v1), kVar2, v2), kVar3, v3));
    }

    private ax2(ax2 ax2Var, u9c.d<k<?>, Object> dVar) {
        this.a = a(ax2Var);
        this.b = dVar;
        int i2 = ax2Var.c + 1;
        this.c = i2;
        validateGeneration(i2);
    }

    public <V1, V2, V3, V4> ax2 withValues(k<V1> kVar, V1 v1, k<V2> kVar2, V2 v2, k<V3> kVar3, V3 v3, k<V4> kVar4, V4 v4) {
        return new ax2(this, (u9c.d<k<?>, Object>) u9c.b(u9c.b(u9c.b(u9c.b(this.b, kVar, v1), kVar2, v2), kVar3, v3), kVar4, v4));
    }

    private ax2() {
        this.a = null;
        this.b = null;
        this.c = 0;
        validateGeneration(0);
    }
}
