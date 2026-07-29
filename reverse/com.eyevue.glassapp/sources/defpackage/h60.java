package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class h60 {
    @dza
    public static final <T> Iterator<T> iterator(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "array");
        return new g60(tArr);
    }
}
