package defpackage;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@d17(serializable = true)
@vp4
public final class gwb<E, T extends E> extends mw4<Iterable<T>> implements Serializable {
    private static final long serialVersionUID = 1;
    public final mw4<E> a;

    public gwb(mw4<E> elementEquivalence) {
        this.a = (mw4) bqc.checkNotNull(elementEquivalence);
    }

    @Override // defpackage.mw4
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(Iterable<T> iterableA, Iterable<T> iterableB) {
        Iterator<T> it = iterableA.iterator();
        Iterator<T> it2 = iterableB.iterator();
        while (it.hasNext() && it2.hasNext()) {
            if (!this.a.equivalent(it.next(), it2.next())) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    @Override // defpackage.mw4
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int b(Iterable<T> iterable) {
        Iterator<T> it = iterable.iterator();
        int iHash = 78721;
        while (it.hasNext()) {
            iHash = (iHash * 24943) + this.a.hash(it.next());
        }
        return iHash;
    }

    public boolean equals(@tv1 Object object) {
        if (object instanceof gwb) {
            return this.a.equals(((gwb) object).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode() ^ 1185147655;
    }

    public String toString() {
        return this.a + ".pairwise()";
    }
}
