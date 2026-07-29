package defpackage;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@d17(emulated = true)
@vp4
public final class w9g {

    @g17
    @i48
    public static final String a = "sun.misc.JavaLangAccess";

    @g17
    @i48
    @nkh
    public static final String b = "sun.misc.SharedSecrets";

    @g17
    @i48
    @tv1
    public static final Object c;

    @g17
    @i48
    @tv1
    public static final Method d;

    @g17
    @i48
    @tv1
    public static final Method e;

    public class a extends AbstractList<StackTraceElement> {
        public final /* synthetic */ Throwable a;

        public a(final Throwable val$t) {
            this.a = val$t;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            Method method = w9g.e;
            Objects.requireNonNull(method);
            Object obj = w9g.c;
            Objects.requireNonNull(obj);
            return ((Integer) w9g.invokeAccessibleNonThrowingMethod(method, obj, this.a)).intValue();
        }

        @Override // java.util.AbstractList, java.util.List
        public StackTraceElement get(int n) {
            Method method = w9g.d;
            Objects.requireNonNull(method);
            Object obj = w9g.c;
            Objects.requireNonNull(obj);
            return (StackTraceElement) w9g.invokeAccessibleNonThrowingMethod(method, obj, this.a, Integer.valueOf(n));
        }
    }

    static {
        Object jla = getJLA();
        c = jla;
        d = jla == null ? null : getGetMethod();
        e = jla != null ? getSizeMethod(jla) : null;
    }

    private w9g() {
    }

    public static List<Throwable> getCausalChain(Throwable throwable) {
        bqc.checkNotNull(throwable);
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(throwable);
        boolean z = false;
        Throwable cause = throwable;
        while (true) {
            throwable = throwable.getCause();
            if (throwable == null) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add(throwable);
            if (throwable == cause) {
                throw new IllegalArgumentException("Loop in causal chain detected.", throwable);
            }
            if (z) {
                cause = cause.getCause();
            }
            z = !z;
        }
    }

    @g17
    @tv1
    public static <X extends Throwable> X getCauseAs(Throwable throwable, Class<X> expectedCauseType) {
        try {
            return expectedCauseType.cast(throwable.getCause());
        } catch (ClassCastException e2) {
            e2.initCause(throwable);
            throw e2;
        }
    }

    @g17
    @i48
    @tv1
    private static Method getGetMethod() {
        return getJlaMethod("getStackTraceElement", Throwable.class, Integer.TYPE);
    }

    @g17
    @i48
    @tv1
    private static Object getJLA() {
        try {
            return Class.forName(b, false, null).getMethod("getJavaLangAccess", null).invoke(null, null);
        } catch (ThreadDeath e2) {
            throw e2;
        } catch (Throwable unused) {
            return null;
        }
    }

    @g17
    @i48
    @tv1
    private static Method getJlaMethod(String name, Class<?>... parameterTypes) throws ThreadDeath {
        try {
            return Class.forName(a, false, null).getMethod(name, parameterTypes);
        } catch (ThreadDeath e2) {
            throw e2;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Throwable getRootCause(Throwable throwable) {
        boolean z = false;
        Throwable cause = throwable;
        while (true) {
            Throwable cause2 = throwable.getCause();
            if (cause2 == null) {
                return throwable;
            }
            if (cause2 == cause) {
                throw new IllegalArgumentException("Loop in causal chain detected.", cause2);
            }
            if (z) {
                cause = cause.getCause();
            }
            z = !z;
            throwable = cause2;
        }
    }

    @g17
    @i48
    @tv1
    private static Method getSizeMethod(Object jla) {
        try {
            Method jlaMethod = getJlaMethod("getStackTraceDepth", Throwable.class);
            if (jlaMethod == null) {
                return null;
            }
            jlaMethod.invoke(jla, new Throwable());
            return jlaMethod;
        } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused) {
            return null;
        }
    }

    @g17
    public static String getStackTraceAsString(Throwable throwable) {
        StringWriter stringWriter = new StringWriter();
        throwable.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @g17
    @i48
    public static Object invokeAccessibleNonThrowingMethod(Method method, Object receiver, Object... params) {
        try {
            return method.invoke(receiver, params);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw propagate(e3.getCause());
        }
    }

    @g17
    @i48
    private static List<StackTraceElement> jlaStackTrace(Throwable t) {
        bqc.checkNotNull(t);
        return new a(t);
    }

    @Deprecated
    @g17
    @i48
    public static List<StackTraceElement> lazyStackTrace(Throwable throwable) {
        return lazyStackTraceIsLazy() ? jlaStackTrace(throwable) : Collections.unmodifiableList(Arrays.asList(throwable.getStackTrace()));
    }

    @g17
    @i48
    @Deprecated
    public static boolean lazyStackTraceIsLazy() {
        return (d == null || e == null) ? false : true;
    }

    @vn1
    @Deprecated
    @g17
    @i48
    public static RuntimeException propagate(Throwable throwable) {
        throwIfUnchecked(throwable);
        throw new RuntimeException(throwable);
    }

    @Deprecated
    @g17
    @i48
    public static <X extends Throwable> void propagateIfInstanceOf(@tv1 Throwable throwable, Class<X> declaredType) throws Throwable {
        if (throwable != null) {
            throwIfInstanceOf(throwable, declaredType);
        }
    }

    @g17
    @i48
    @Deprecated
    public static void propagateIfPossible(@tv1 Throwable throwable) {
        if (throwable != null) {
            throwIfUnchecked(throwable);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X extends java.lang.Throwable */
    @g17
    public static <X extends Throwable> void throwIfInstanceOf(Throwable throwable, Class<X> declaredType) throws Throwable {
        bqc.checkNotNull(throwable);
        if (declaredType.isInstance(throwable)) {
            throw declaredType.cast(throwable);
        }
    }

    public static void throwIfUnchecked(Throwable throwable) {
        bqc.checkNotNull(throwable);
        if (throwable instanceof RuntimeException) {
            throw ((RuntimeException) throwable);
        }
        if (throwable instanceof Error) {
            throw ((Error) throwable);
        }
    }

    @Deprecated
    @g17
    @i48
    public static <X extends Throwable> void propagateIfPossible(@tv1 Throwable throwable, Class<X> declaredType) throws Throwable {
        propagateIfInstanceOf(throwable, declaredType);
        propagateIfPossible(throwable);
    }

    @Deprecated
    @g17
    @i48
    public static <X1 extends Throwable, X2 extends Throwable> void propagateIfPossible(@tv1 Throwable throwable, Class<X1> declaredType1, Class<X2> declaredType2) throws Throwable {
        bqc.checkNotNull(declaredType2);
        propagateIfInstanceOf(throwable, declaredType1);
        propagateIfPossible(throwable, declaredType2);
    }
}
