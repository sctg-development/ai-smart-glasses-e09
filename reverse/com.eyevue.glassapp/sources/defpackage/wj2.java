package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public interface wj2 {
    default <T> T get(Class<T> cls) {
        return (T) get(f2d.unqualified(cls));
    }

    <T> aw3<T> getDeferred(f2d<T> f2dVar);

    default <T> aw3<T> getDeferred(Class<T> cls) {
        return getDeferred(f2d.unqualified(cls));
    }

    <T> zzc<T> getProvider(f2d<T> f2dVar);

    default <T> zzc<T> getProvider(Class<T> cls) {
        return getProvider(f2d.unqualified(cls));
    }

    default <T> Set<T> setOf(Class<T> cls) {
        return setOf(f2d.unqualified(cls));
    }

    <T> zzc<Set<T>> setOfProvider(f2d<T> f2dVar);

    default <T> zzc<Set<T>> setOfProvider(Class<T> cls) {
        return setOfProvider(f2d.unqualified(cls));
    }

    default <T> T get(f2d<T> f2dVar) {
        zzc<T> provider = getProvider(f2dVar);
        if (provider == null) {
            return null;
        }
        return provider.get();
    }

    default <T> Set<T> setOf(f2d<T> f2dVar) {
        return setOfProvider(f2dVar).get();
    }
}
