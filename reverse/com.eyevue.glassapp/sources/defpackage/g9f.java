package defpackage;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class g9f<T> implements fm6<List<T>, List<T>> {
    public final Comparator<? super T> a;

    public g9f(Comparator<? super T> comparator) {
        this.a = comparator;
    }

    @Override // defpackage.fm6
    public List<T> apply(List<T> list) throws Exception {
        Collections.sort(list, this.a);
        return list;
    }
}
