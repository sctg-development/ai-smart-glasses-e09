package defpackage;

import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public final class rp6 {
    public static final wqb<List<Class<?>>> a;
    public static final wqb<Constructor<?>> b;

    @nkh
    public interface a {
        void validateClass(Class<? extends Exception> exceptionClass);
    }

    @nkh
    public static class b {
        public static final a a = a();

        public enum a implements a {
            INSTANCE;

            public static final Set<WeakReference<Class<? extends Exception>>> b = new CopyOnWriteArraySet();

            @Override // rp6.a
            public void validateClass(Class<? extends Exception> exceptionClass) {
                Iterator<WeakReference<Class<? extends Exception>>> it = b.iterator();
                while (it.hasNext()) {
                    if (exceptionClass.equals(it.next().get())) {
                        return;
                    }
                }
                rp6.d(exceptionClass);
                Set<WeakReference<Class<? extends Exception>>> set = b;
                if (set.size() > 1000) {
                    set.clear();
                }
                set.add(new WeakReference<>(exceptionClass));
            }
        }

        public static a a() {
            return rp6.i();
        }
    }

    static {
        wqb<List<Class<?>>> wqbVarReverse = wqb.natural().onResultOf(new bn6() { // from class: op6
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return rp6.lambda$static$0((List) obj);
            }
        }).compound(wqb.natural().onResultOf(new bn6() { // from class: pp6
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return rp6.lambda$static$1((List) obj);
            }
        })).reverse();
        a = wqbVarReverse;
        b = wqbVarReverse.onResultOf(new bn6() { // from class: qp6
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return rp6.lambda$static$2((Constructor) obj);
            }
        });
    }

    private rp6() {
    }

    private static a bestGetCheckedTypeValidator() {
        return b.a;
    }

    @nkh
    public static void d(Class<? extends Exception> exceptionClass) {
        bqc.checkArgument(h(exceptionClass), "Futures.getChecked exception type (%s) must not be a RuntimeException", exceptionClass);
        bqc.checkArgument(hasConstructorUsableByGetChecked(exceptionClass), "Futures.getChecked exception type (%s) must be an accessible class with an accessible constructor whose parameters (if any) must be of type String and/or Throwable", exceptionClass);
    }

    @vn1
    @nkh
    @hzb
    public static <V, X extends Exception> V e(a validator, Future<V> future, Class<X> exceptionClass) throws Exception {
        validator.validateClass(exceptionClass);
        try {
            return future.get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw newWithCause(exceptionClass, e);
        } catch (ExecutionException e2) {
            wrapAndThrowExceptionOrError(e2.getCause(), exceptionClass);
            throw new AssertionError();
        }
    }

    @vn1
    @hzb
    public static <V, X extends Exception> V f(Future<V> future, Class<X> cls) throws Exception {
        return (V) e(bestGetCheckedTypeValidator(), future, cls);
    }

    @vn1
    @hzb
    public static <V, X extends Exception> V g(Future<V> future, Class<X> exceptionClass, long timeout, TimeUnit unit) throws Exception {
        bestGetCheckedTypeValidator().validateClass(exceptionClass);
        try {
            return future.get(timeout, unit);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw newWithCause(exceptionClass, e);
        } catch (ExecutionException e2) {
            wrapAndThrowExceptionOrError(e2.getCause(), exceptionClass);
            throw new AssertionError();
        } catch (TimeoutException e3) {
            throw newWithCause(exceptionClass, e3);
        }
    }

    @nkh
    public static boolean h(Class<? extends Exception> type) {
        return !RuntimeException.class.isAssignableFrom(type);
    }

    private static boolean hasConstructorUsableByGetChecked(Class<? extends Exception> exceptionClass) {
        try {
            newWithCause(exceptionClass, new Exception());
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @nkh
    public static a i() {
        return b.a.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Comparable lambda$static$0(List list) {
        return Boolean.valueOf(list.contains(String.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Comparable lambda$static$1(List list) {
        return Boolean.valueOf(list.contains(Throwable.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$static$2(Constructor constructor) {
        return Arrays.asList(constructor.getParameterTypes());
    }

    @tv1
    private static <X> X newFromConstructor(Constructor<X> constructor, Throwable cause) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        Object[] objArr = new Object[parameterTypes.length];
        for (int i = 0; i < parameterTypes.length; i++) {
            Class<?> cls = parameterTypes[i];
            if (cls.equals(String.class)) {
                objArr[i] = cause.toString();
            } else {
                if (!cls.equals(Throwable.class)) {
                    return null;
                }
                objArr[i] = cause;
            }
        }
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    private static <X extends Exception> X newWithCause(Class<X> exceptionClass, Throwable cause) {
        Iterator it = preferringStringsThenThrowables(Arrays.asList(exceptionClass.getConstructors())).iterator();
        while (it.hasNext()) {
            X x = (X) newFromConstructor((Constructor) it.next(), cause);
            if (x != null) {
                if (x.getCause() == null) {
                    x.initCause(cause);
                }
                return x;
            }
        }
        throw new IllegalArgumentException("No appropriate constructor for exception of type " + exceptionClass + " in response to chained exception", cause);
    }

    private static <X extends Exception> List<Constructor<X>> preferringStringsThenThrowables(List<Constructor<X>> list) {
        return (List<Constructor<X>>) b.sortedCopy(list);
    }

    private static <X extends Exception> void wrapAndThrowExceptionOrError(Throwable cause, Class<X> exceptionClass) throws Exception {
        if (cause instanceof Error) {
            throw new b05((Error) cause);
        }
        if (!(cause instanceof RuntimeException)) {
            throw newWithCause(exceptionClass, cause);
        }
        throw new h0h(cause);
    }
}
