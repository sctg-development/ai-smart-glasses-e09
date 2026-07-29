package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class d68 {
    public static final <T> T getOrDefault(@dza jrc jrcVar, @dza jrc.a<T> aVar, T t) {
        t08.checkNotNullParameter(jrcVar, "<this>");
        t08.checkNotNullParameter(aVar, "key");
        T t2 = (T) jrcVar.get(aVar);
        return t2 == null ? t : t2;
    }
}
