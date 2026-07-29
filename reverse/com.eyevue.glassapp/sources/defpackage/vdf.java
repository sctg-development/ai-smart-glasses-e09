package defpackage;

import java.lang.Comparable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
public class vdf<A extends Comparable<A>> implements Comparator<A> {
    public static vdf a = new vdf();

    private vdf() {
    }

    public static <T extends Comparable<T>> vdf<T> getComparator(Class<T> cls) {
        return a;
    }

    @Override // java.util.Comparator
    public int compare(A a2, A a3) {
        return a2.compareTo(a3);
    }
}
