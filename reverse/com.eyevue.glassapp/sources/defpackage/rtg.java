package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "TuplesKt")
public final class rtg {
    @dza
    public static final <A, B> zvb<A, B> to(A a, B b) {
        return new zvb<>(a, b);
    }

    @dza
    public static final <T> List<T> toList(@dza zvb<? extends T, ? extends T> zvbVar) {
        t08.checkNotNullParameter(zvbVar, "<this>");
        return t82.listOf(zvbVar.getFirst(), zvbVar.getSecond());
    }

    @dza
    public static final <T> List<T> toList(@dza msg<? extends T, ? extends T, ? extends T> msgVar) {
        t08.checkNotNullParameter(msgVar, "<this>");
        return t82.listOf(msgVar.getFirst(), msgVar.getSecond(), msgVar.getThird());
    }
}
