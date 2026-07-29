package defpackage;

import java.lang.Comparable;

/* JADX INFO: loaded from: classes7.dex */
public interface m32<T extends Comparable<? super T>> {

    public static final class a {
        public static <T extends Comparable<? super T>> boolean contains(@dza m32<T> m32Var, @dza T t) {
            t08.checkNotNullParameter(t, "value");
            return t.compareTo(m32Var.getStart()) >= 0 && t.compareTo(m32Var.getEndInclusive()) <= 0;
        }

        public static <T extends Comparable<? super T>> boolean isEmpty(@dza m32<T> m32Var) {
            return m32Var.getStart().compareTo(m32Var.getEndInclusive()) > 0;
        }
    }

    boolean contains(@dza T t);

    @dza
    T getEndInclusive();

    @dza
    T getStart();

    boolean isEmpty();
}
