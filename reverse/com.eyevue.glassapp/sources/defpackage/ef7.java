package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class ef7 extends jvd {
    @Override // defpackage.jvd
    public ivd runnerForClass(Class<?> cls) {
        if (cls.getAnnotation(te7.class) != null) {
            return new ff7(cls);
        }
        return null;
    }
}
