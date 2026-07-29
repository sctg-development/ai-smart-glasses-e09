package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class oy8 {
    public static eq2 config() {
        return py8.get().config();
    }

    public static <T> b4b<T> get(@kya String str, @kya Class<T> cls) {
        return py8.get().with(str, cls);
    }

    public static d6b config(@kya String str) {
        return py8.get().config(str);
    }

    public static <T> b4b<T> get(@kya String str) {
        return get(str, Object.class);
    }

    public static <T extends ny8> b4b<T> get(@kya Class<T> cls) {
        return get(cls.getName(), cls);
    }
}
