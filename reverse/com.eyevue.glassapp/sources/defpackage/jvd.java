package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public abstract class jvd {
    public final Set<Class<?>> a = new HashSet();

    public Class<?> a(Class<?> cls) throws wo7 {
        if (this.a.add(cls)) {
            return cls;
        }
        throw new wo7(String.format("class '%s' (possibly indirectly) contains itself as a SuiteClass", cls.getName()));
    }

    public void b(Class<?> cls) {
        this.a.remove(cls);
    }

    public abstract ivd runnerForClass(Class<?> cls) throws Throwable;

    public List<ivd> runners(Class<?> cls, Class<?>[] clsArr) throws wo7 {
        a(cls);
        try {
            return runners(clsArr);
        } finally {
            b(cls);
        }
    }

    public ivd safeRunnerForClass(Class<?> cls) {
        try {
            return runnerForClass(cls);
        } catch (Throwable th) {
            return new bx4(cls, th);
        }
    }

    public List<ivd> runners(Class<?> cls, List<Class<?>> list) throws wo7 {
        return runners(cls, (Class<?>[]) list.toArray(new Class[0]));
    }

    private List<ivd> runners(Class<?>[] clsArr) {
        ArrayList arrayList = new ArrayList();
        for (Class<?> cls : clsArr) {
            ivd ivdVarSafeRunnerForClass = safeRunnerForClass(cls);
            if (ivdVarSafeRunnerForClass != null) {
                arrayList.add(ivdVarSafeRunnerForClass);
            }
        }
        return arrayList;
    }
}
