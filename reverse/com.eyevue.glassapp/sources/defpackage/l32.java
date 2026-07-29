package defpackage;

import java.lang.Comparable;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.1")
public interface l32<T extends Comparable<? super T>> extends m32<T> {

    public static final class a {
        public static <T extends Comparable<? super T>> boolean contains(@dza l32<T> l32Var, @dza T t) {
            t08.checkNotNullParameter(t, "value");
            return l32Var.lessThanOrEquals(l32Var.getStart(), t) && l32Var.lessThanOrEquals(t, l32Var.getEndInclusive());
        }

        public static <T extends Comparable<? super T>> boolean isEmpty(@dza l32<T> l32Var) {
            return !l32Var.lessThanOrEquals(l32Var.getStart(), l32Var.getEndInclusive());
        }
    }

    @Override // defpackage.m32
    boolean contains(@dza T t);

    @Override // defpackage.m32
    boolean isEmpty();

    boolean lessThanOrEquals(@dza T t, @dza T t2);
}
