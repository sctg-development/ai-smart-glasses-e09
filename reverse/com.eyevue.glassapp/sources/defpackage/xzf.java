package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class xzf {
    public final Method a;
    public rzf b;

    public xzf(Method method, rzf rzfVar) {
        this.a = method;
        this.b = rzfVar;
    }

    public boolean a() {
        return d() != null;
    }

    public List<Method> b() {
        return this.b.getAnnotatedMethods(mi.class);
    }

    public List<Method> c() {
        return this.b.getAnnotatedMethods(hv0.class);
    }

    public Class<? extends Throwable> d() {
        nzf nzfVar = (nzf) this.a.getAnnotation(nzf.class);
        if (nzfVar == null || nzfVar.expected() == nzf.a.class) {
            return null;
        }
        return nzfVar.expected();
    }

    public boolean e(Throwable th) {
        return !d().isAssignableFrom(th.getClass());
    }

    public long getTimeout() {
        nzf nzfVar = (nzf) this.a.getAnnotation(nzf.class);
        if (nzfVar == null) {
            return 0L;
        }
        return nzfVar.timeout();
    }

    public void invoke(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.a.invoke(obj, null);
    }

    public boolean isIgnored() {
        return this.a.getAnnotation(te7.class) != null;
    }
}
