package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class h58 extends jvd {
    public boolean c(Class<?> cls) {
        return pzf.class.isAssignableFrom(cls);
    }

    @Override // defpackage.jvd
    public ivd runnerForClass(Class<?> cls) throws Throwable {
        if (c(cls)) {
            return new g58(cls);
        }
        return null;
    }
}
