package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class z82 extends y82 {
    @dza
    public static final <T> List<T> asReversed(@dza List<? extends T> list) {
        t08.checkNotNullParameter(list, "<this>");
        return new grd(list);
    }

    @fb8(name = "asReversedMutable")
    @dza
    public static final <T> List<T> asReversedMutable(@dza List<T> list) {
        t08.checkNotNullParameter(list, "<this>");
        return new frd(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int reverseElementIndex$CollectionsKt__ReversedViewsKt(List<?> list, int i) {
        if (i >= 0 && i <= t82.getLastIndex(list)) {
            return t82.getLastIndex(list) - i;
        }
        throw new IndexOutOfBoundsException("Element index " + i + " must be in range [" + new lu7(0, t82.getLastIndex(list)) + "].");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int reverseIteratorIndex$CollectionsKt__ReversedViewsKt(List<?> list, int i) {
        return t82.getLastIndex(list) - i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int reversePositionIndex$CollectionsKt__ReversedViewsKt(List<?> list, int i) {
        if (i >= 0 && i <= list.size()) {
            return list.size() - i;
        }
        throw new IndexOutOfBoundsException("Position index " + i + " must be in range [" + new lu7(0, list.size()) + "].");
    }
}
