package defpackage;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class m57<E> extends m82<E, Set<? extends E>, HashSet<E>> {

    @dza
    public final hhe b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m57(@dza tc8<E> tc8Var) {
        super(tc8Var);
        t08.checkNotNullParameter(tc8Var, "eSerializer");
        this.b = new l57(tc8Var.getDescriptor());
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public HashSet<E> builder() {
        return new HashSet<>();
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int builderSize(@dza HashSet<E> hashSet) {
        t08.checkNotNullParameter(hashSet, "<this>");
        return hashSet.size();
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void checkCapacity(@dza HashSet<E> hashSet, int i) {
        t08.checkNotNullParameter(hashSet, "<this>");
    }

    @Override // defpackage.h82
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void insert(@dza HashSet<E> hashSet, int i, E e) {
        t08.checkNotNullParameter(hashSet, "<this>");
        hashSet.add(e);
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public HashSet<E> toBuilder(@dza Set<? extends E> set) {
        t08.checkNotNullParameter(set, "<this>");
        HashSet<E> hashSet = set instanceof HashSet ? (HashSet) set : null;
        return hashSet == null ? new HashSet<>(set) : hashSet;
    }

    @Override // defpackage.h82, defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return this.b;
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set<E> toResult(@dza HashSet<E> hashSet) {
        t08.checkNotNullParameter(hashSet, "<this>");
        return hashSet;
    }
}
