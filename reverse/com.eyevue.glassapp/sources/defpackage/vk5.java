package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class vk5 implements Runnable {
    public static final Logger d = Logger.getLogger(vk5.class.getName());
    public static final String e = "com.google.common.base.FinalizableReference";

    @tv1
    public static final Constructor<Thread> f;

    @tv1
    public static final Field m;
    public final WeakReference<Class<?>> a;
    public final PhantomReference<Object> b;
    public final ReferenceQueue<Object> c;

    static {
        Constructor<Thread> bigThreadConstructor = getBigThreadConstructor();
        f = bigThreadConstructor;
        m = bigThreadConstructor == null ? getInheritableThreadLocalsField() : null;
    }

    private vk5(Class<?> finalizableReferenceClass, ReferenceQueue<Object> queue, PhantomReference<Object> frqReference) {
        this.c = queue;
        this.a = new WeakReference<>(finalizableReferenceClass);
        this.b = frqReference;
    }

    private boolean cleanUp(Reference<?> firstReference) {
        Reference<? extends Object> referencePoll;
        Method finalizeReferentMethod = getFinalizeReferentMethod();
        if (finalizeReferentMethod == null || !finalizeReference(firstReference, finalizeReferentMethod)) {
            return false;
        }
        do {
            referencePoll = this.c.poll();
            if (referencePoll == null) {
                return true;
            }
        } while (finalizeReference(referencePoll, finalizeReferentMethod));
        return false;
    }

    private boolean finalizeReference(Reference<?> reference, Method finalizeReferentMethod) {
        reference.clear();
        if (reference == this.b) {
            return false;
        }
        try {
            finalizeReferentMethod.invoke(reference, null);
            return true;
        } catch (Throwable th) {
            d.log(Level.SEVERE, "Error cleaning up after reference.", th);
            return true;
        }
    }

    @tv1
    private static Constructor<Thread> getBigThreadConstructor() {
        try {
            return Thread.class.getConstructor(ThreadGroup.class, Runnable.class, String.class, Long.TYPE, Boolean.TYPE);
        } catch (Throwable unused) {
            return null;
        }
    }

    @tv1
    private Method getFinalizeReferentMethod() {
        Class<?> cls = this.a.get();
        if (cls == null) {
            return null;
        }
        try {
            return cls.getMethod("finalizeReferent", null);
        } catch (NoSuchMethodException e2) {
            throw new AssertionError(e2);
        }
    }

    @tv1
    private static Field getInheritableThreadLocalsField() {
        try {
            Field declaredField = Thread.class.getDeclaredField("inheritableThreadLocals");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            d.log(Level.INFO, "Couldn't access Thread.inheritableThreadLocals. Reference finalizer threads will inherit thread local values.");
            return null;
        }
    }

    public static void startFinalizer(Class<?> finalizableReferenceClass, ReferenceQueue<Object> queue, PhantomReference<Object> frqReference) {
        Thread thread;
        if (!finalizableReferenceClass.getName().equals("rk5")) {
            throw new IllegalArgumentException("Expected com.google.common.base.FinalizableReference.");
        }
        vk5 vk5Var = new vk5(finalizableReferenceClass, queue, frqReference);
        String name = vk5.class.getName();
        Constructor<Thread> constructor = f;
        if (constructor != null) {
            try {
                thread = constructor.newInstance(null, vk5Var, name, 0L, Boolean.FALSE);
            } catch (Throwable th) {
                d.log(Level.INFO, "Failed to create a thread without inherited thread-local values", th);
                thread = null;
            }
        } else {
            thread = null;
        }
        if (thread == null) {
            thread = new Thread(null, vk5Var, name);
        }
        thread.setDaemon(true);
        try {
            Field field = m;
            if (field != null) {
                field.set(thread, null);
            }
        } catch (Throwable th2) {
            d.log(Level.INFO, "Failed to clear thread local values inherited by reference finalizer thread.", th2);
        }
        thread.start();
    }

    @Override // java.lang.Runnable
    public void run() {
        while (cleanUp(this.c.remove())) {
        }
    }
}
