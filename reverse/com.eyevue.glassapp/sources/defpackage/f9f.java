package defpackage;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class f9f<T> implements im6<List<T>, List<T>> {
    public final Comparator<? super T> a;

    public f9f(Comparator<? super T> comparator) {
        this.a = comparator;
    }

    @Override // defpackage.im6
    public List<T> apply(List<T> t) {
        Collections.sort(t, this.a);
        return t;
    }
}
