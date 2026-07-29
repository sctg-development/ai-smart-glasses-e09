package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@uy7
@o1d
public final class p60<E> extends m82<E, List<? extends E>, ArrayList<E>> {

    @dza
    public final hhe b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p60(@dza tc8<E> tc8Var) {
        super(tc8Var);
        t08.checkNotNullParameter(tc8Var, "element");
        this.b = new m60(tc8Var.getDescriptor());
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ArrayList<E> builder() {
        return new ArrayList<>();
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int builderSize(@dza ArrayList<E> arrayList) {
        t08.checkNotNullParameter(arrayList, "<this>");
        return arrayList.size();
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void checkCapacity(@dza ArrayList<E> arrayList, int i) {
        t08.checkNotNullParameter(arrayList, "<this>");
        arrayList.ensureCapacity(i);
    }

    @Override // defpackage.h82
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void insert(@dza ArrayList<E> arrayList, int i, E e) {
        t08.checkNotNullParameter(arrayList, "<this>");
        arrayList.add(i, e);
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public ArrayList<E> toBuilder(@dza List<? extends E> list) {
        t08.checkNotNullParameter(list, "<this>");
        ArrayList<E> arrayList = list instanceof ArrayList ? (ArrayList) list : null;
        return arrayList == null ? new ArrayList<>(list) : arrayList;
    }

    @Override // defpackage.h82, defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return this.b;
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public List<E> toResult(@dza ArrayList<E> arrayList) {
        t08.checkNotNullParameter(arrayList, "<this>");
        return arrayList;
    }
}
