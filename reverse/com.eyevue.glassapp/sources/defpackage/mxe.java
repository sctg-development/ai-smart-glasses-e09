package defpackage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public final class mxe implements wag {
    public final ExecutorService a;

    public class a implements InvocationHandler {
        public final /* synthetic */ Object a;
        public final /* synthetic */ long b;
        public final /* synthetic */ TimeUnit c;
        public final /* synthetic */ Set d;
        public final /* synthetic */ mxe e;

        public a(final mxe this$0, final Object val$target, final long val$timeoutDuration, final TimeUnit val$timeoutUnit, final Set val$interruptibleMethods) {
            this.a = val$target;
            this.b = val$timeoutDuration;
            this.c = val$timeoutUnit;
            this.d = val$interruptibleMethods;
            this.e = this$0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object lambda$invoke$0(Method method, Object obj, Object[] objArr) throws Exception {
            try {
                return method.invoke(obj, objArr);
            } catch (InvocationTargetException e) {
                throw mxe.throwCause(e, false);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        @tv1
        public Object invoke(Object obj, final Method method, @tv1 final Object[] args) throws Throwable {
            final Object obj2 = this.a;
            return this.e.callWithTimeout(new Callable() { // from class: lxe
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return mxe.a.lambda$invoke$0(method, obj2, args);
                }
            }, this.b, this.c, this.d.contains(method));
        }
    }

    private mxe(ExecutorService executor) {
        this.a = (ExecutorService) bqc.checkNotNull(executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @hzb
    public <T> T callWithTimeout(Callable<T> callable, long j, TimeUnit timeUnit, boolean z) throws Exception {
        bqc.checkNotNull(callable);
        bqc.checkNotNull(timeUnit);
        checkPositiveTimeout(j);
        Future future = (T) this.a.submit(callable);
        try {
            future = z ? (T) future.get(j, timeUnit) : (T) o1h.getUninterruptibly(future, j, timeUnit);
            return (T) future;
        } catch (InterruptedException e) {
            future.cancel(true);
            throw e;
        } catch (ExecutionException e2) {
            throw throwCause(e2, true);
        } catch (TimeoutException e3) {
            future.cancel(true);
            throw new j0h(e3);
        }
    }

    private static void checkPositiveTimeout(long timeoutDuration) {
        bqc.checkArgument(timeoutDuration > 0, "timeout must be positive: %s", timeoutDuration);
    }

    public static mxe create(ExecutorService executor) {
        return new mxe(executor);
    }

    private static boolean declaresInterruptedEx(Method method) {
        for (Class<?> cls : method.getExceptionTypes()) {
            if (cls == InterruptedException.class) {
                return true;
            }
        }
        return false;
    }

    private static Set<Method> findInterruptibleMethods(Class<?> interfaceType) {
        HashSet hashSetNewHashSet = sne.newHashSet();
        for (Method method : interfaceType.getMethods()) {
            if (declaresInterruptedEx(method)) {
                hashSetNewHashSet.add(method);
            }
        }
        return hashSetNewHashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Exception throwCause(Exception e, boolean combineStackTraces) throws Exception {
        Throwable cause = e.getCause();
        if (cause == null) {
            throw e;
        }
        if (combineStackTraces) {
            cause.setStackTrace((StackTraceElement[]) v2b.concat(cause.getStackTrace(), e.getStackTrace(), StackTraceElement.class));
        }
        if (cause instanceof Exception) {
            throw ((Exception) cause);
        }
        if (cause instanceof Error) {
            throw ((Error) cause);
        }
        throw e;
    }

    private void wrapAndThrowExecutionExceptionOrError(Throwable cause) throws ExecutionException {
        if (cause instanceof Error) {
            throw new b05((Error) cause);
        }
        if (!(cause instanceof RuntimeException)) {
            throw new ExecutionException(cause);
        }
        throw new h0h(cause);
    }

    private void wrapAndThrowRuntimeExecutionExceptionOrError(Throwable cause) {
        if (!(cause instanceof Error)) {
            throw new h0h(cause);
        }
        throw new b05((Error) cause);
    }

    @Override // defpackage.wag
    @vn1
    @hzb
    public <T> T callUninterruptiblyWithTimeout(Callable<T> callable, long j, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        bqc.checkNotNull(callable);
        bqc.checkNotNull(timeUnit);
        checkPositiveTimeout(j);
        Future<T> futureSubmit = this.a.submit(callable);
        try {
            return (T) o1h.getUninterruptibly(futureSubmit, j, timeUnit);
        } catch (ExecutionException e) {
            wrapAndThrowExecutionExceptionOrError(e.getCause());
            throw new AssertionError();
        } catch (TimeoutException e2) {
            futureSubmit.cancel(true);
            throw e2;
        }
    }

    @Override // defpackage.wag
    public <T> T newProxy(T t, Class<T> cls, long j, TimeUnit timeUnit) {
        bqc.checkNotNull(t);
        bqc.checkNotNull(cls);
        bqc.checkNotNull(timeUnit);
        checkPositiveTimeout(j);
        bqc.checkArgument(cls.isInterface(), "interfaceType must be an interface type");
        return (T) newProxy(cls, new a(this, t, j, timeUnit, findInterruptibleMethods(cls)));
    }

    @Override // defpackage.wag
    public void runUninterruptiblyWithTimeout(Runnable runnable, long timeoutDuration, TimeUnit timeoutUnit) throws TimeoutException {
        bqc.checkNotNull(runnable);
        bqc.checkNotNull(timeoutUnit);
        checkPositiveTimeout(timeoutDuration);
        Future<?> futureSubmit = this.a.submit(runnable);
        try {
            o1h.getUninterruptibly(futureSubmit, timeoutDuration, timeoutUnit);
        } catch (ExecutionException e) {
            wrapAndThrowRuntimeExecutionExceptionOrError(e.getCause());
            throw new AssertionError();
        } catch (TimeoutException e2) {
            futureSubmit.cancel(true);
            throw e2;
        }
    }

    @Override // defpackage.wag
    public void runWithTimeout(Runnable runnable, long timeoutDuration, TimeUnit timeoutUnit) throws Throwable {
        bqc.checkNotNull(runnable);
        bqc.checkNotNull(timeoutUnit);
        checkPositiveTimeout(timeoutDuration);
        Future<?> futureSubmit = this.a.submit(runnable);
        try {
            futureSubmit.get(timeoutDuration, timeoutUnit);
        } catch (InterruptedException e) {
            e = e;
            futureSubmit.cancel(true);
            throw e;
        } catch (ExecutionException e2) {
            wrapAndThrowRuntimeExecutionExceptionOrError(e2.getCause());
            throw new AssertionError();
        } catch (TimeoutException e3) {
            e = e3;
            futureSubmit.cancel(true);
            throw e;
        }
    }

    private static <T> T newProxy(Class<T> interfaceType, InvocationHandler handler) {
        return interfaceType.cast(Proxy.newProxyInstance(interfaceType.getClassLoader(), new Class[]{interfaceType}, handler));
    }

    @Override // defpackage.wag
    @vn1
    @hzb
    public <T> T callWithTimeout(Callable<T> callable, long timeoutDuration, TimeUnit timeoutUnit) throws Throwable {
        bqc.checkNotNull(callable);
        bqc.checkNotNull(timeoutUnit);
        checkPositiveTimeout(timeoutDuration);
        Future<T> futureSubmit = this.a.submit(callable);
        try {
            return futureSubmit.get(timeoutDuration, timeoutUnit);
        } catch (InterruptedException e) {
            e = e;
            futureSubmit.cancel(true);
            throw e;
        } catch (ExecutionException e2) {
            wrapAndThrowExecutionExceptionOrError(e2.getCause());
            throw new AssertionError();
        } catch (TimeoutException e3) {
            e = e3;
            futureSubmit.cancel(true);
            throw e;
        }
    }
}
