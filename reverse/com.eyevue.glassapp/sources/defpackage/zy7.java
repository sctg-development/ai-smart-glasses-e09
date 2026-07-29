package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@ex7
public final class zy7 {

    public interface a<T> extends vle.b<T> {
    }

    private zy7() {
    }

    @nkh
    public static <T> Iterable<T> getCandidatesViaHardCoded(Class<T> cls, Iterable<Class<?>> iterable) {
        return vle.a(cls, iterable);
    }

    @nkh
    public static <T> Iterable<T> getCandidatesViaServiceLoader(Class<T> cls, ClassLoader classLoader) {
        return vle.getCandidatesViaServiceLoader(cls, classLoader);
    }

    public static boolean isAndroid(ClassLoader classLoader) {
        return vle.b(classLoader);
    }

    public static <T> T load(Class<T> cls, Iterable<Class<?>> iterable, ClassLoader classLoader, a<T> aVar) {
        return (T) vle.load(cls, iterable, classLoader, aVar);
    }

    public static <T> List<T> loadAll(Class<T> cls, Iterable<Class<?>> iterable, ClassLoader classLoader, a<T> aVar) {
        return vle.loadAll(cls, iterable, classLoader, aVar);
    }
}
