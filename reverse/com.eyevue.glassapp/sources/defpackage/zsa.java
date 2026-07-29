package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
public final class zsa implements Comparator<Comparable<? super Object>> {

    @dza
    public static final zsa a = new zsa();

    private zsa() {
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Comparable<? super Object> comparable, Comparable<? super Object> comparable2) {
        return compare2((Comparable<Object>) comparable, (Comparable<Object>) comparable2);
    }

    @Override // java.util.Comparator
    @dza
    public final Comparator<Comparable<? super Object>> reversed() {
        return crd.a;
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(@dza Comparable<Object> comparable, @dza Comparable<Object> comparable2) {
        t08.checkNotNullParameter(comparable, "a");
        t08.checkNotNullParameter(comparable2, tqh.r);
        return comparable.compareTo(comparable2);
    }
}
