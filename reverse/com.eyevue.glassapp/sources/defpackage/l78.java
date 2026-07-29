package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@z78
public final class l78 {

    @dza
    public final List<a88> a = new ArrayList();

    @o1d
    public l78() {
    }

    public final boolean add(@dza a88 a88Var) {
        t08.checkNotNullParameter(a88Var, "element");
        this.a.add(a88Var);
        return true;
    }

    @j65
    public final boolean addAll(@dza Collection<? extends a88> collection) {
        t08.checkNotNullParameter(collection, "elements");
        return this.a.addAll(collection);
    }

    @dza
    @o1d
    public final k78 build() {
        return new k78(this.a);
    }
}
