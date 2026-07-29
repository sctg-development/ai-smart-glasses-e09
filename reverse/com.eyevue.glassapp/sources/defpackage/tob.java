package defpackage;

import java.lang.Comparable;

/* JADX INFO: loaded from: classes7.dex */
@noh(markerClass = {l65.class})
@nxe(version = "1.9")
public interface tob<T extends Comparable<? super T>> {

    public static final class a {
        public static <T extends Comparable<? super T>> boolean contains(@dza tob<T> tobVar, @dza T t) {
            t08.checkNotNullParameter(t, "value");
            return t.compareTo(tobVar.getStart()) >= 0 && t.compareTo(tobVar.getEndExclusive()) < 0;
        }

        public static <T extends Comparable<? super T>> boolean isEmpty(@dza tob<T> tobVar) {
            return tobVar.getStart().compareTo(tobVar.getEndExclusive()) >= 0;
        }
    }

    boolean contains(@dza T t);

    @dza
    T getEndExclusive();

    @dza
    T getStart();

    boolean isEmpty();
}
