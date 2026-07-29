package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class w82 extends v82 {
    public static final <T> void forEach(@dza Iterator<? extends T> it, @dza gm6<? super T, u1h> gm6Var) {
        t08.checkNotNullParameter(it, "<this>");
        t08.checkNotNullParameter(gm6Var, "operation");
        while (it.hasNext()) {
            gm6Var.invoke(it.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    private static final <T> Iterator<T> iterator(Iterator<? extends T> it) {
        t08.checkNotNullParameter(it, "<this>");
        return it;
    }

    @dza
    public static final <T> Iterator<zn7<T>> withIndex(@dza Iterator<? extends T> it) {
        t08.checkNotNullParameter(it, "<this>");
        return new bo7(it);
    }
}
