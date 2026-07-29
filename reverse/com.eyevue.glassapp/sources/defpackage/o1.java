package defpackage;

import java.util.Locale;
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

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public abstract class o1<V> implements lx8<V> {
    public static final Object C;
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(o1.class.getName());
    public static final long f = 1000;
    public static final b m;

    @l1b
    public volatile Object a;

    @l1b
    public volatile e b;

    @l1b
    public volatile i c;

    public static abstract class b {
        private b() {
        }

        public abstract boolean a(o1<?> future, e expect, e update);

        public abstract boolean b(o1<?> future, Object expect, Object update);

        public abstract boolean c(o1<?> future, i expect, i update);

        public abstract void d(i waiter, i newValue);

        public abstract void e(i waiter, Thread newValue);
    }

    public static final class c {
        public static final c c;
        public static final c d;
        public final boolean a;

        @l1b
        public final Throwable b;

        static {
            if (o1.d) {
                d = null;
                c = null;
            } else {
                d = new c(false, null);
                c = new c(true, null);
            }
        }

        public c(boolean wasInterrupted, @l1b Throwable cause) {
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
            this.a = (Throwable) o1.b(exception);
        }
    }

    public static final class e {
        public static final e d = new e(null, null);
        public final Runnable a;
        public final Executor b;

        @l1b
        public e c;

        public e(Runnable task, Executor executor) {
            this.a = task;
            this.b = executor;
        }
    }

    public static final class f extends b {
        public final AtomicReferenceFieldUpdater<i, Thread> a;
        public final AtomicReferenceFieldUpdater<i, i> b;
        public final AtomicReferenceFieldUpdater<o1, i> c;
        public final AtomicReferenceFieldUpdater<o1, e> d;
        public final AtomicReferenceFieldUpdater<o1, Object> e;

        public f(AtomicReferenceFieldUpdater<i, Thread> waiterThreadUpdater, AtomicReferenceFieldUpdater<i, i> waiterNextUpdater, AtomicReferenceFieldUpdater<o1, i> waitersUpdater, AtomicReferenceFieldUpdater<o1, e> listenersUpdater, AtomicReferenceFieldUpdater<o1, Object> valueUpdater) {
            super();
            this.a = waiterThreadUpdater;
            this.b = waiterNextUpdater;
            this.c = waitersUpdater;
            this.d = listenersUpdater;
            this.e = valueUpdater;
        }

        @Override // o1.b
        public boolean a(o1<?> future, e expect, e update) {
            return j4.a(this.d, future, expect, update);
        }

        @Override // o1.b
        public boolean b(o1<?> future, Object expect, Object update) {
            return j4.a(this.e, future, expect, update);
        }

        @Override // o1.b
        public boolean c(o1<?> future, i expect, i update) {
            return j4.a(this.c, future, expect, update);
        }

        @Override // o1.b
        public void d(i waiter, i newValue) {
            this.b.lazySet(waiter, newValue);
        }

        @Override // o1.b
        public void e(i waiter, Thread newValue) {
            this.a.lazySet(waiter, newValue);
        }
    }

    public static final class g<V> implements Runnable {
        public final o1<V> a;
        public final lx8<? extends V> b;

        public g(o1<V> owner, lx8<? extends V> future) {
            this.a = owner;
            this.b = future;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.a != this) {
                return;
            }
            if (o1.m.b(this.a, this, o1.d(this.b))) {
                o1.c(this.a);
            }
        }
    }

    public static final class h extends b {
        public h() {
            super();
        }

        @Override // o1.b
        public boolean a(o1<?> future, e expect, e update) {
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

        @Override // o1.b
        public boolean b(o1<?> future, Object expect, Object update) {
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

        @Override // o1.b
        public boolean c(o1<?> future, i expect, i update) {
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

        @Override // o1.b
        public void d(i waiter, i newValue) {
            waiter.b = newValue;
        }

        @Override // o1.b
        public void e(i waiter, Thread newValue) {
            waiter.a = newValue;
        }
    }

    public static final class i {
        public static final i c = new i(false);

        @l1b
        public volatile Thread a;

        @l1b
        public volatile i b;

        public i(boolean unused) {
        }

        public void a(i next) {
            o1.m.d(this, next);
        }

        public void b() {
            Thread thread = this.a;
            if (thread != null) {
                this.a = null;
                LockSupport.unpark(thread);
            }
        }

        public i() {
            o1.m.e(this, Thread.currentThread());
        }
    }

    static {
        b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, tqh.r), AtomicReferenceFieldUpdater.newUpdater(o1.class, i.class, "c"), AtomicReferenceFieldUpdater.newUpdater(o1.class, e.class, tqh.r), AtomicReferenceFieldUpdater.newUpdater(o1.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            hVar = new h();
        }
        m = hVar;
        if (th != null) {
            e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        C = new Object();
    }

    private void addDoneString(StringBuilder builder) {
        try {
            Object uninterruptibly = getUninterruptibly(this);
            builder.append("SUCCESS, result=[");
            builder.append(userObjectToString(uninterruptibly));
            builder.append("]");
        } catch (CancellationException unused) {
            builder.append("CANCELLED");
        } catch (RuntimeException e2) {
            builder.append("UNKNOWN, cause=[");
            builder.append(e2.getClass());
            builder.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            builder.append("FAILURE, cause=[");
            builder.append(e3.getCause());
            builder.append("]");
        }
    }

    @kya
    public static <T> T b(@l1b T reference) {
        reference.getClass();
        return reference;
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
    public static void c(o1<?> o1Var) {
        e eVar = null;
        while (true) {
            o1Var.releaseWaiters();
            o1Var.a();
            e eVarClearListeners = o1Var.clearListeners(eVar);
            while (eVarClearListeners != null) {
                eVar = eVarClearListeners.c;
                Runnable runnable = eVarClearListeners.a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    o1Var = gVar.a;
                    if (o1Var.a == gVar) {
                        if (m.b(o1Var, gVar, d(gVar.b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    executeListener(runnable, eVarClearListeners.b);
                }
                eVarClearListeners = eVar;
            }
            return;
        }
    }

    private static CancellationException cancellationExceptionWithCause(@l1b String message, @l1b Throwable cause) {
        CancellationException cancellationException = new CancellationException(message);
        cancellationException.initCause(cause);
        return cancellationException;
    }

    private e clearListeners(e onto) {
        e eVar;
        do {
            eVar = this.b;
        } while (!m.a(this, eVar, e.d));
        e eVar2 = onto;
        e eVar3 = eVar;
        while (eVar3 != null) {
            e eVar4 = eVar3.c;
            eVar3.c = eVar2;
            eVar2 = eVar3;
            eVar3 = eVar4;
        }
        return eVar2;
    }

    public static Object d(lx8<?> future) {
        if (future instanceof o1) {
            Object obj = ((o1) future).a;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (cVar.a) {
                return cVar.b != null ? new c(false, cVar.b) : c.d;
            }
            return obj;
        }
        boolean zIsCancelled = future.isCancelled();
        if ((!d) && zIsCancelled) {
            return c.d;
        }
        try {
            Object uninterruptibly = getUninterruptibly(future);
            return uninterruptibly == null ? C : uninterruptibly;
        } catch (CancellationException e2) {
            if (zIsCancelled) {
                return new c(false, e2);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + future, e2));
        } catch (ExecutionException e3) {
            return new d(e3.getCause());
        } catch (Throwable th) {
            return new d(th);
        }
    }

    private static void executeListener(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V getDoneValue(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw cancellationExceptionWithCause("Task was cancelled.", ((c) obj).b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).a);
        }
        if (obj == C) {
            return null;
        }
        return obj;
    }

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
        i iVar;
        do {
            iVar = this.c;
        } while (!m.c(this, iVar, i.c));
        while (iVar != null) {
            iVar.b();
            iVar = iVar.b;
        }
    }

    private void removeWaiter(i node) {
        node.a = null;
        while (true) {
            i iVar = this.c;
            if (iVar == i.c) {
                return;
            }
            i iVar2 = null;
            while (iVar != null) {
                i iVar3 = iVar.b;
                if (iVar.a != null) {
                    iVar2 = iVar;
                } else if (iVar2 != null) {
                    iVar2.b = iVar3;
                    if (iVar2.a == null) {
                    }
                } else if (!m.c(this, iVar, iVar3)) {
                }
                iVar = iVar3;
            }
            return;
        }
    }

    private String userObjectToString(Object o) {
        return o == this ? "this future" : String.valueOf(o);
    }

    public void a() {
    }

    @Override // defpackage.lx8
    public final void addListener(Runnable listener, Executor executor) {
        b(listener);
        b(executor);
        e eVar = this.b;
        if (eVar != e.d) {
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

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean mayInterruptIfRunning) {
        c cVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (d) {
            cVar = new c(mayInterruptIfRunning, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = mayInterruptIfRunning ? c.c : c.d;
        }
        o1<V> o1Var = this;
        boolean z = false;
        while (true) {
            if (m.b(o1Var, obj, cVar)) {
                if (mayInterruptIfRunning) {
                    o1Var.e();
                }
                c(o1Var);
                if (!(obj instanceof g)) {
                    return true;
                }
                lx8<? extends V> lx8Var = ((g) obj).b;
                if (!(lx8Var instanceof o1)) {
                    lx8Var.cancel(mayInterruptIfRunning);
                    return true;
                }
                o1Var = (o1) lx8Var;
                obj = o1Var.a;
                if (!(obj == null) && !(obj instanceof g)) {
                    return true;
                }
                z = true;
            } else {
                obj = o1Var.a;
                if (!(obj instanceof g)) {
                    return z;
                }
            }
        }
    }

    public void e() {
    }

    public final void f(@l1b Future<?> related) {
        if ((related != null) && isCancelled()) {
            related.cancel(h());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @l1b
    public String g() {
        Object obj = this.a;
        if (obj instanceof g) {
            return "setFuture=[" + userObjectToString(((g) obj).b) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final V get(long timeout, TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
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
            i iVar = this.c;
            if (iVar != i.c) {
                i iVar2 = new i();
                while (true) {
                    iVar2.a(iVar);
                    if (m.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                removeWaiter(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return getDoneValue(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        removeWaiter(iVar2);
                        break;
                    }
                    iVar = this.c;
                    if (iVar == i.c) {
                    }
                }
            }
            return getDoneValue(this.a);
        }
        while (nanos > 0) {
            Object obj3 = this.a;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return getDoneValue(obj3);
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
            long j = -nanos;
            long jConvert = unit.convert(j, TimeUnit.NANOSECONDS);
            long nanos2 = j - unit.toNanos(jConvert);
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

    public final boolean h() {
        Object obj = this.a;
        return (obj instanceof c) && ((c) obj).a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.a;
        return (!(obj instanceof g)) & (obj != null);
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
    public boolean set(@l1b V v) {
        if (v == null) {
            v = (V) C;
        }
        if (!m.b(this, null, v)) {
            return false;
        }
        c(this);
        return true;
    }

    public boolean setException(Throwable throwable) {
        if (!m.b(this, null, new d((Throwable) b(throwable)))) {
            return false;
        }
        c(this);
        return true;
    }

    public boolean setFuture(lx8<? extends V> future) {
        d dVar;
        b(future);
        Object obj = this.a;
        if (obj == null) {
            if (future.isDone()) {
                if (!m.b(this, null, d(future))) {
                    return false;
                }
                c(this);
                return true;
            }
            g gVar = new g(this, future);
            if (m.b(this, null, gVar)) {
                try {
                    future.addListener(gVar, g64.INSTANCE);
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Throwable unused) {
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
        String strG;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            addDoneString(sb);
        } else {
            try {
                strG = g();
            } catch (RuntimeException e2) {
                strG = "Exception thrown from implementation: " + e2.getClass();
            }
            if (strG != null && !strG.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strG);
                sb.append("]");
            } else if (isDone()) {
                addDoneString(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return getDoneValue(obj2);
            }
            i iVar = this.c;
            if (iVar != i.c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (m.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                removeWaiter(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return getDoneValue(obj);
                    }
                    iVar = this.c;
                } while (iVar != i.c);
            }
            return getDoneValue(this.a);
        }
        throw new InterruptedException();
    }
}
