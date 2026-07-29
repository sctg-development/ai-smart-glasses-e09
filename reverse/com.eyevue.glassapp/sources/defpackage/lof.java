package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
@pp4
public class lof {

    @zoh
    public lx4 a;

    @nkh
    public final Object b;
    public final Method c;
    public final Executor d;

    @nkh
    public static final class b extends lof {
        @Override // defpackage.lof
        public void d(Object event) throws InvocationTargetException {
            synchronized (this) {
                super.d(event);
            }
        }

        private b(lx4 bus, Object target, Method method) {
            super(bus, target, method);
        }
    }

    public static lof b(lx4 bus, Object listener, Method method) {
        return isDeclaredThreadSafe(method) ? new lof(bus, listener, method) : new b(bus, listener, method);
    }

    private qof context(Object event) {
        return new qof(this.a, event, this.b, this.c);
    }

    private static boolean isDeclaredThreadSafe(Method method) {
        return method.getAnnotation(hn.class) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dispatchEvent$0(Object obj) {
        try {
            d(obj);
        } catch (InvocationTargetException e) {
            this.a.b(e.getCause(), context(obj));
        }
    }

    public final void c(final Object event) {
        this.d.execute(new Runnable() { // from class: kof
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$dispatchEvent$0(event);
            }
        });
    }

    @nkh
    public void d(Object event) throws InvocationTargetException {
        try {
            this.c.invoke(this.b, bqc.checkNotNull(event));
        } catch (IllegalAccessException e) {
            throw new Error("Method became inaccessible: " + event, e);
        } catch (IllegalArgumentException e2) {
            throw new Error("Method rejected target/argument: " + event, e2);
        } catch (InvocationTargetException e3) {
            if (!(e3.getCause() instanceof Error)) {
                throw e3;
            }
            throw ((Error) e3.getCause());
        }
    }

    public final boolean equals(@tv1 Object obj) {
        if (!(obj instanceof lof)) {
            return false;
        }
        lof lofVar = (lof) obj;
        return this.b == lofVar.b && this.c.equals(lofVar.c);
    }

    public final int hashCode() {
        return ((this.c.hashCode() + 31) * 31) + System.identityHashCode(this.b);
    }

    private lof(lx4 bus, Object target, Method method) {
        this.a = bus;
        this.b = bqc.checkNotNull(target);
        this.c = method;
        method.setAccessible(true);
        this.d = bus.a();
    }
}
