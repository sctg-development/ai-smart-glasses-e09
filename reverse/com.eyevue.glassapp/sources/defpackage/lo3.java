package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class lo3 implements gn2 {
    @Override // defpackage.gn2
    public bge create(List<? extends bge> list, List<List<Integer>> list2) {
        return new fn2(list, list2);
    }

    @Override // defpackage.gn2
    @Deprecated
    public bge createCompositeSequenceableLoader(bge... bgeVarArr) {
        return new fn2(bgeVarArr);
    }

    @Override // defpackage.gn2
    public bge empty() {
        return new fn2(qk7.of(), qk7.of());
    }
}
