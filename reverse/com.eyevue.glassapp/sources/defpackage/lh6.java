package defpackage;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class lh6<E> extends pf6<E> implements Set<E> {
    @Override // java.util.Collection, java.util.Set
    public boolean equals(@tv1 Object object) {
        return object == this || m().equals(object);
    }

    @Override // defpackage.pf6
    public boolean h(Collection<?> collection) {
        return sne.c(this, (Collection) bqc.checkNotNull(collection));
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return m().hashCode();
    }

    @Override // defpackage.pf6, defpackage.ch6
    public abstract Set<E> m();

    public boolean n(@tv1 Object object) {
        return sne.a(this, object);
    }

    public int o() {
        return sne.b(this);
    }
}
