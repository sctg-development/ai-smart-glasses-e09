package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@kp4
@wdd(wdd.a.FULL)
public abstract class q1<V> extends zx7 implements lx8<V> {
    public static final Object C;
    public static final boolean d;
    public static final uo8 e;
    public static final long f = 1000;
    public static final b m;

    @tv1
    public volatile Object a;

    @tv1
    public volatile e b;

    @tv1
    public volatile l c;

    public static abstract class b {
        private b() {
        }

        public abstract boolean a(q1<?> future, @tv1 e expect, e update);

        public abstract boolean b(q1<?> future, @tv1 Object expect, Object update);

        public abstract boolean c(q1<?> future, @tv1 l expect, @tv1 l update);

        public abstract e d(q1<?> future, e update);

        public abstract l e(q1<?> future, l update);

        public abstract void f(l waiter, @tv1 l newValue);

        public abstract void g(l waiter, Thread newValue);
    }

    public static final class c {

        @tv1
        public static final c c;

        @tv1
        public static final c d;
        public final boolean a;

        @tv1
        public final Throwable b;

        static {
            if (q1.d) {
                d = null;
                c = null;
            } else {
                d = new c(false, null);
                c = new c(true, null);
            }
        }

        public c(boolean wasInterrupted, @tv1 Throwable cause) {
            this.a = wasInterrupted;
            this.b = cause;
        }
    }

    public static final class d {
        public static final d b = new d(new a("Failure occurred while trying to finish a future."));
        public final Throwable a;

        public class a extends Throwable {
            public a(String message) {
                super(message);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        public d(Throwable exception) {
            this.a = (Throwable) bqc.checkNotNull(exception);
        }
    }

    public static final class f extends b {
        public final AtomicReferenceFieldUpdater<l, Thread> a;
        public final AtomicReferenceFieldUpdater<l, l> b;
        public final AtomicReferenceFieldUpdater<? super q1<?>, l> c;
        public final AtomicReferenceFieldUpdater<? super q1<?>, e> d;
        public final AtomicReferenceFieldUpdater<? super q1<?>, Object> e;

        public f(AtomicReferenceFieldUpdater<l, Thread> waiterThreadUpdater, AtomicReferenceFieldUpdater<l, l> waiterNextUpdater, AtomicReferenceFieldUpdater<? super q1<?>, l> waitersUpdater, AtomicReferenceFieldUpdater<? super q1<?>, e> listenersUpdater, AtomicReferenceFieldUpdater<? super q1<?>, Object> valueUpdater) {
            super();
            this.a = waiterThreadUpdater;
            this.b = waiterNextUpdater;
            this.c = waitersUpdater;
            this.d = listenersUpdater;
            this.e = valueUpdater;
        }

        @Override // q1.b
        public boolean a(q1<?> future, @tv1 e expect, e update) {
            return j4.a(this.d, future, expect, update);
        }

        @Override // q1.b
        public boolean b(q1<?> future, @tv1 Object expect, Object update) {
            return j4.a(this.e, future, expect, update);
        }

        @Override // q1.b
        public boolean c(q1<?> future, @tv1 l expect, @tv1 l update) {
            return j4.a(this.c, future, expect, update);
        }

        @Override // q1.b
        public e d(q1<?> future, e update) {
            return this.d.getAndSet(future, update);
        }

        @Override // q1.b
        public l e(q1<?> future, l update) {
            return this.c.getAndSet(future, update);
        }

        @Override // q1.b
        public void f(l waiter, @tv1 l newValue) {
            this.b.lazySet(waiter, newValue);
        }

        @Override // q1.b
        public void g(l waiter, Thread newValue) {
            this.a.lazySet(waiter, newValue);
        }
    }

    public static final class g<V> implements Runnable {
        public final q1<V> a;
        public final lx8<? extends V> b;

        public g(q1<V> owner, lx8<? extends V> future) {
            this.a = owner;
            this.b = future;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.a != this) {
                return;
            }
            if (q1.m.b(this.a, this, q1.getFutureValue(this.b))) {
                q1.complete(this.a, false);
            }
        }
    }

    public static final class h extends b {
        private h() {
            super();
        }

        @Override // q1.b
        public boolean a(q1<?> future, @tv1 e expect, e update) {
            synchronized (future) {
                try {
                    if (future.b != expect) {
                        return false;
                    }
                    future.b = update;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // q1.b
        public boolean b(q1<?> future, @tv1 Object expect, Object update) {
            synchronized (future) {
                try {
                    if (future.a != expect) {
                        return false;
                    }
                    future.a = update;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // q1.b
        public boolean c(q1<?> future, @tv1 l expect, @tv1 l update) {
            synchronized (future) {
                try {
                    if (future.c != expect) {
                        return false;
                    }
                    future.c = update;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // q1.b
        public e d(q1<?> future, e update) {
            e eVar;
            synchronized (future) {
                try {
                    eVar = future.b;
                    if (eVar != update) {
                        future.b = update;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return eVar;
        }

        @Override // q1.b
        public l e(q1<?> future, l update) {
            l lVar;
            synchronized (future) {
                try {
                    lVar = future.c;
                    if (lVar != update) {
                        future.c = update;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return lVar;
        }

        @Override // q1.b
        public void f(l waiter, @tv1 l newValue) {
            waiter.b = newValue;
        }

        @Override // q1.b
        public void g(l waiter, Thread newValue) {
            waiter.a = newValue;
        }
    }

    public interface i<V> extends lx8<V> {
    }

    public static abstract class j<V> extends q1<V> implements i<V> {
        @Override // defpackage.q1, defpackage.lx8
        public void addListener(Runnable listener, Executor executor) {
            super.addListener(listener, executor);
        }

        @Override // defpackage.q1, java.util.concurrent.Future
        @vn1
        public boolean cancel(boolean mayInterruptIfRunning) {
            return super.cancel(mayInterruptIfRunning);
        }

        @Override // defpackage.q1, java.util.concurrent.Future
        @vn1
        @hzb
        public V get() throws ExecutionException, InterruptedException {
            return (V) super.get();
        }

        @Override // defpackage.q1, java.util.concurrent.Future
        public boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // defpackage.q1, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // defpackage.q1, java.util.concurrent.Future
        @vn1
        @hzb
        public final V get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (V) super.get(j, timeUnit);
        }
    }

    public static final class k extends b {
        public static final Unsafe a;
        public static final long b;
        public static final long c;
        public static final long d;
        public static final long e;
        public static final long f;

        public class a implements PrivilegedExceptionAction<Unsafe> {
            @Override // java.security.PrivilegedExceptionAction
            public Unsafe run() throws Exception {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e2) {
                    throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new a());
            }
            try {
                c = unsafe.objectFieldOffset(q1.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(q1.class.getDeclaredField(tqh.r));
                d = unsafe.objectFieldOffset(q1.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(l.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(l.class.getDeclaredField(tqh.r));
                a = unsafe;
            } catch (NoSuchFieldException e3) {
                throw new RuntimeException(e3);
            }
        }

        private k() {
            super();
        }

        @Override // q1.b
        public boolean a(q1<?> future, @tv1 e expect, e update) {
            return p1.a(a, future, b, expect, update);
        }

        @Override // q1.b
        public boolean b(q1<?> future, @tv1 Object expect, Object update) {
            return p1.a(a, future, d, expect, update);
        }

        @Override // q1.b
        public boolean c(q1<?> future, @tv1 l expect, @tv1 l update) {
            return p1.a(a, future, c, expect, update);
        }

        @Override // q1.b
        public e d(q1<?> future, e update) {
            e eVar;
            do {
                eVar = future.b;
                if (update == eVar) {
                    return eVar;
                }
            } while (!a(future, eVar, update));
            return eVar;
        }

        @Override // q1.b
        public l e(q1<?> future, l update) {
            l lVar;
            do {
                lVar = future.c;
                if (update == lVar) {
                    return lVar;
                }
            } while (!c(future, lVar, update));
            return lVar;
        }

        @Override // q1.b
        public void f(l waiter, @tv1 l newValue) {
            a.putObject(waiter, f, newValue);
        }

        @Override // q1.b
        public void g(l waiter, Thread newValue) {
            a.putObject(waiter, e, newValue);
        }
    }

    public static final class l {
        public static final l c = new l(false);

        @tv1
        public volatile Thread a;

        @tv1
        public volatile l b;

        public l(boolean unused) {
        }

        public void a(@tv1 l next) {
            q1.m.f(this, next);
        }

        public void b() {
            Thread thread = this.a;
            if (thread != null) {
                this.a = null;
                LockSupport.unpark(thread);
            }
        }

        public l() {
            q1.m.g(this, Thread.currentThread());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Error] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r3v3, types: [q1$a] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v9 */
    static {
        boolean z;
        b hVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = new uo8(q1.class);
        ?? r3 = 0;
        r3 = 0;
        try {
            hVar = new k();
            e = null;
        } catch (Error | Exception e2) {
            e = e2;
            try {
                hVar = new f(AtomicReferenceFieldUpdater.newUpdater(l.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(l.class, l.class, tqh.r), AtomicReferenceFieldUpdater.newUpdater(q1.class, l.class, "c"), AtomicReferenceFieldUpdater.newUpdater(q1.class, e.class, tqh.r), AtomicReferenceFieldUpdater.newUpdater(q1.class, Object.class, "a"));
            } catch (Error | Exception e3) {
                hVar = new h();
                r3 = e3;
            }
        }
        m = hVar;
        if (r3 != 0) {
            uo8 uo8Var = e;
            Logger loggerA = uo8Var.a();
            Level level = Level.SEVERE;
            loggerA.log(level, "UnsafeAtomicHelper is broken!", e);
            uo8Var.a().log(level, "SafeAtomicHelper is broken!", r3);
        }
        C = new Object();
    }

    private void addDoneString(StringBuilder builder) {
        try {
            Object uninterruptibly = getUninterruptibly(this);
            builder.append("SUCCESS, result=[");
            appendResultObject(builder, uninterruptibly);
            builder.append("]");
        } catch (CancellationException unused) {
            builder.append("CANCELLED");
        } catch (ExecutionException e2) {
            builder.append("FAILURE, cause=[");
            builder.append(e2.getCause());
            builder.append("]");
        } catch (Exception e3) {
            builder.append("UNKNOWN, cause=[");
            builder.append(e3.getClass());
            builder.append(" thrown from get()]");
        }
    }

    private void addPendingString(StringBuilder builder) {
        String strEmptyToNull;
        int length = builder.length();
        builder.append("PENDING");
        Object obj = this.a;
        if (obj instanceof g) {
            builder.append(", setFuture=[");
            appendUserObject(builder, ((g) obj).b);
            builder.append("]");
        } else {
            try {
                strEmptyToNull = hlf.emptyToNull(n());
            } catch (Exception | StackOverflowError e2) {
                strEmptyToNull = "Exception thrown from implementation: " + e2.getClass();
            }
            if (strEmptyToNull != null) {
                builder.append(", info=[");
                builder.append(strEmptyToNull);
                builder.append("]");
            }
        }
        if (isDone()) {
            builder.delete(length, builder.length());
            addDoneString(builder);
        }
    }

    private void appendResultObject(StringBuilder builder, @tv1 Object o) {
        if (o == null) {
            builder.append("null");
        } else {
            if (o == this) {
                builder.append("this future");
                return;
            }
            builder.append(o.getClass().getName());
            builder.append("@");
            builder.append(Integer.toHexString(System.identityHashCode(o)));
        }
    }

    private void appendUserObject(StringBuilder builder, @tv1 Object o) {
        try {
            if (o == this) {
                builder.append("this future");
            } else {
                builder.append(o);
            }
        } catch (Exception e2) {
            e = e2;
            builder.append("Exception thrown from implementation: ");
            builder.append(e.getClass());
        } catch (StackOverflowError e3) {
            e = e3;
            builder.append("Exception thrown from implementation: ");
            builder.append(e.getClass());
        }
    }

    private static CancellationException cancellationExceptionWithCause(String message, @tv1 Throwable cause) {
        CancellationException cancellationException = new CancellationException(message);
        cancellationException.initCause(cause);
        return cancellationException;
    }

    @tv1
    private e clearListeners(@tv1 e onto) {
        e eVar = onto;
        e eVarD = m.d(this, e.d);
        while (eVarD != null) {
            e eVar2 = eVarD.c;
            eVarD.c = eVar;
            eVar = eVarD;
            eVarD = eVar2;
        }
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void complete(q1<?> q1Var, boolean z) {
        e eVar = null;
        while (true) {
            q1Var.releaseWaiters();
            if (z) {
                q1Var.l();
                z = false;
            }
            q1Var.k();
            e eVarClearListeners = q1Var.clearListeners(eVar);
            while (eVarClearListeners != null) {
                eVar = eVarClearListeners.c;
                Runnable runnable = eVarClearListeners.a;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof g) {
                    g gVar = (g) runnable2;
                    q1Var = gVar.a;
                    if (q1Var.a == gVar) {
                        if (m.b(q1Var, gVar, getFutureValue(gVar.b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = eVarClearListeners.b;
                    Objects.requireNonNull(executor);
                    executeListener(runnable2, executor);
                }
                eVarClearListeners = eVar;
            }
            return;
        }
    }

    private static void executeListener(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e2) {
            e.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @hzb
    private V getDoneValue(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw cancellationExceptionWithCause("Task was cancelled.", ((c) obj).b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).a);
        }
        return obj == C ? (V) x1b.b() : obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object getFutureValue(lx8<?> future) {
        Throwable thTryInternalFastPathGetFailure;
        if (future instanceof i) {
            Object cVar = ((q1) future).a;
            if (cVar instanceof c) {
                c cVar2 = (c) cVar;
                if (cVar2.a) {
                    cVar = cVar2.b != null ? new c(false, cVar2.b) : c.d;
                }
            }
            Objects.requireNonNull(cVar);
            return cVar;
        }
        if ((future instanceof zx7) && (thTryInternalFastPathGetFailure = ay7.tryInternalFastPathGetFailure((zx7) future)) != null) {
            return new d(thTryInternalFastPathGetFailure);
        }
        boolean zIsCancelled = future.isCancelled();
        if ((!d) && zIsCancelled) {
            c cVar3 = c.d;
            Objects.requireNonNull(cVar3);
            return cVar3;
        }
        try {
            Object uninterruptibly = getUninterruptibly(future);
            if (!zIsCancelled) {
                return uninterruptibly == null ? C : uninterruptibly;
            }
            return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + future));
        } catch (Error e2) {
            e = e2;
            return new d(e);
        } catch (CancellationException e3) {
            if (zIsCancelled) {
                return new c(false, e3);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + future, e3));
        } catch (ExecutionException e4) {
            if (!zIsCancelled) {
                return new d(e4.getCause());
            }
            return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + future, e4));
        } catch (Exception e5) {
            e = e5;
            return new d(e);
        }
    }

    @hzb
    private static <V> V getUninterruptibly(Future<V> future) throws ExecutionException {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return v;
    }

    private void releaseWaiters() {
        for (l lVarE = m.e(this, l.c); lVarE != null; lVarE = lVarE.b) {
            lVarE.b();
        }
    }

    private void removeWaiter(l node) {
        node.a = null;
        while (true) {
            l lVar = this.c;
            if (lVar == l.c) {
                return;
            }
            l lVar2 = null;
            while (lVar != null) {
                l lVar3 = lVar.b;
                if (lVar.a != null) {
                    lVar2 = lVar;
                } else if (lVar2 != null) {
                    lVar2.b = lVar3;
                    if (lVar2.a == null) {
                    }
                } else if (!m.c(this, lVar, lVar3)) {
                }
                lVar = lVar3;
            }
            return;
        }
    }

    @Override // defpackage.zx7
    @tv1
    public final Throwable a() {
        if (!(this instanceof i)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof d) {
            return ((d) obj).a;
        }
        return null;
    }

    public void addListener(Runnable listener, Executor executor) {
        e eVar;
        bqc.checkNotNull(listener, "Runnable was null.");
        bqc.checkNotNull(executor, "Executor was null.");
        if (!isDone() && (eVar = this.b) != e.d) {
            e eVar2 = new e(listener, executor);
            do {
                eVar2.c = eVar;
                if (m.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.b;
                }
            } while (eVar != e.d);
        }
        executeListener(listener, executor);
    }

    @vn1
    public boolean cancel(boolean mayInterruptIfRunning) {
        c cVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (d) {
            cVar = new c(mayInterruptIfRunning, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = mayInterruptIfRunning ? c.c : c.d;
            Objects.requireNonNull(cVar);
        }
        q1<V> q1Var = this;
        boolean z = false;
        while (true) {
            if (m.b(q1Var, obj, cVar)) {
                complete(q1Var, mayInterruptIfRunning);
                if (!(obj instanceof g)) {
                    return true;
                }
                lx8<? extends V> lx8Var = ((g) obj).b;
                if (!(lx8Var instanceof i)) {
                    lx8Var.cancel(mayInterruptIfRunning);
                    return true;
                }
                q1Var = (q1) lx8Var;
                obj = q1Var.a;
                if (!(obj == null) && !(obj instanceof g)) {
                    return true;
                }
                z = true;
            } else {
                obj = q1Var.a;
                if (!(obj instanceof g)) {
                    return z;
                }
            }
        }
    }

    @vn1
    @hzb
    public V get(long timeout, TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = unit.toNanos(timeout);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if ((obj != null) && (!(obj instanceof g))) {
            return getDoneValue(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            l lVar = this.c;
            if (lVar != l.c) {
                l lVar2 = new l();
                while (true) {
                    lVar2.a(lVar);
                    if (m.c(this, lVar, lVar2)) {
                        do {
                            tsb.a(this, nanos);
                            if (Thread.interrupted()) {
                                removeWaiter(lVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return getDoneValue(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        removeWaiter(lVar2);
                        break;
                    }
                    lVar = this.c;
                    if (lVar == l.c) {
                    }
                }
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return getDoneValue(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.a;
            if ((obj4 != null) && (!(obj4 instanceof g))) {
                return getDoneValue(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = unit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + timeout + com.blankj.utilcode.util.f.z + unit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j2 = -nanos;
            long jConvert = unit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - unit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + com.blankj.utilcode.util.f.z + lowerCase;
                if (z) {
                    str3 = str3 + ",";
                }
                str2 = str3 + com.blankj.utilcode.util.f.z;
            }
            if (z) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    public boolean isCancelled() {
        return this.a instanceof c;
    }

    public boolean isDone() {
        Object obj = this.a;
        return (!(obj instanceof g)) & (obj != null);
    }

    @de6
    public void k() {
    }

    public void l() {
    }

    public final void m(@tv1 Future<?> related) {
        if ((related != null) && isCancelled()) {
            related.cancel(o());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @tv1
    public String n() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final boolean o() {
        Object obj = this.a;
        return (obj instanceof c) && ((c) obj).a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @vn1
    public boolean set(@hzb V v) {
        if (v == null) {
            v = (V) C;
        }
        if (!m.b(this, null, v)) {
            return false;
        }
        complete(this, false);
        return true;
    }

    @vn1
    public boolean setException(Throwable throwable) {
        if (!m.b(this, null, new d((Throwable) bqc.checkNotNull(throwable)))) {
            return false;
        }
        complete(this, false);
        return true;
    }

    @vn1
    public boolean setFuture(lx8<? extends V> future) {
        d dVar;
        bqc.checkNotNull(future);
        Object obj = this.a;
        if (obj == null) {
            if (future.isDone()) {
                if (!m.b(this, null, getFutureValue(future))) {
                    return false;
                }
                complete(this, false);
                return true;
            }
            g gVar = new g(this, future);
            if (m.b(this, null, gVar)) {
                try {
                    future.addListener(gVar, h64.INSTANCE);
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Error | Exception unused) {
                        dVar = d.b;
                    }
                    m.b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.a;
        }
        if (obj instanceof c) {
            future.cancel(((c) obj).a);
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            addDoneString(sb);
        } else {
            addPendingString(sb);
        }
        sb.append("]");
        return sb.toString();
    }

    public static final class e {
        public static final e d = new e();

        @tv1
        public final Runnable a;

        @tv1
        public final Executor b;

        @tv1
        public e c;

        public e(Runnable task, Executor executor) {
            this.a = task;
            this.b = executor;
        }

        public e() {
            this.a = null;
            this.b = null;
        }
    }

    @vn1
    @hzb
    public V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return getDoneValue(obj2);
            }
            l lVar = this.c;
            if (lVar != l.c) {
                l lVar2 = new l();
                do {
                    lVar2.a(lVar);
                    if (m.c(this, lVar, lVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                removeWaiter(lVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return getDoneValue(obj);
                    }
                    lVar = this.c;
                } while (lVar != l.c);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return getDoneValue(obj3);
        }
        throw new InterruptedException();
    }
}
