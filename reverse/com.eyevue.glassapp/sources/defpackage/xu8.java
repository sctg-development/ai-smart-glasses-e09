package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class xu8<E> extends m82<E, Set<? extends E>, LinkedHashSet<E>> {

    @dza
    public final hhe b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xu8(@dza tc8<E> tc8Var) {
        super(tc8Var);
        t08.checkNotNullParameter(tc8Var, "eSerializer");
        this.b = new wu8(tc8Var.getDescriptor());
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet<E> builder() {
        return new LinkedHashSet<>();
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int builderSize(@dza LinkedHashSet<E> linkedHashSet) {
        t08.checkNotNullParameter(linkedHashSet, "<this>");
        return linkedHashSet.size();
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void checkCapacity(@dza LinkedHashSet<E> linkedHashSet, int i) {
        t08.checkNotNullParameter(linkedHashSet, "<this>");
    }

    @Override // defpackage.h82
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void insert(@dza LinkedHashSet<E> linkedHashSet, int i, E e) {
        t08.checkNotNullParameter(linkedHashSet, "<this>");
        linkedHashSet.add(e);
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet<E> toBuilder(@dza Set<? extends E> set) {
        t08.checkNotNullParameter(set, "<this>");
        LinkedHashSet<E> linkedHashSet = set instanceof LinkedHashSet ? (LinkedHashSet) set : null;
        return linkedHashSet == null ? new LinkedHashSet<>(set) : linkedHashSet;
    }

    @Override // defpackage.h82, defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return this.b;
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set<E> toResult(@dza LinkedHashSet<E> linkedHashSet) {
        t08.checkNotNullParameter(linkedHashSet, "<this>");
        return linkedHashSet;
    }
}
