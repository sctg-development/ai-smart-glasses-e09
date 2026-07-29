package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class kqf extends jvd {
    public boolean hasSuiteMethod(Class<?> cls) {
        try {
            cls.getMethod(ks0.b, null);
            return true;
        } catch (NoSuchMethodException unused) {
            return false;
        }
    }

    @Override // defpackage.jvd
    public ivd runnerForClass(Class<?> cls) throws Throwable {
        if (hasSuiteMethod(cls)) {
            return new jqf(cls);
        }
        return null;
    }
}
