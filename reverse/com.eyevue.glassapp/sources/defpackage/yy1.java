package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class yy1 {
    public rud a;
    public rzf b;
    public j04 c;
    public final Runnable d;

    public yy1(rud rudVar, rzf rzfVar, j04 j04Var, Runnable runnable) {
        this.a = rudVar;
        this.b = rzfVar;
        this.c = j04Var;
        this.d = runnable;
    }

    private void runAfters() {
        Iterator<Method> it = this.b.a().iterator();
        while (it.hasNext()) {
            try {
                it.next().invoke(null, null);
            } catch (InvocationTargetException e) {
                a(e.getTargetException());
            } catch (Throwable th) {
                a(th);
            }
        }
    }

    private void runBefores() throws ee5 {
        try {
            try {
                Iterator<Method> it = this.b.b().iterator();
                while (it.hasNext()) {
                    it.next().invoke(null, null);
                }
            } catch (InvocationTargetException e) {
                throw e.getTargetException();
            }
        } catch (b90 unused) {
            throw new ee5();
        } catch (Throwable th) {
            a(th);
            throw new ee5();
        }
    }

    public void a(Throwable th) {
        this.a.fireTestFailure(new he5(this.c, th));
    }

    public void b() {
        this.d.run();
    }

    public void runProtected() {
        try {
            runBefores();
            b();
        } catch (ee5 unused) {
        } finally {
            runAfters();
        }
    }
}
