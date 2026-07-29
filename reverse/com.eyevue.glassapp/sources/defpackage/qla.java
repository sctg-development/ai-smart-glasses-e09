package defpackage;

import androidx.compose.ui.layout.n;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class qla implements iy9 {
    public static final int b = 0;

    @dza
    public final pla a;

    public qla(@dza pla plaVar) {
        this.a = plaVar;
    }

    public static /* synthetic */ qla copy$default(qla qlaVar, pla plaVar, int i, Object obj) {
        if ((i & 1) != 0) {
            plaVar = qlaVar.a;
        }
        return qlaVar.copy(plaVar);
    }

    @dza
    public final pla component1() {
        return this.a;
    }

    @dza
    public final qla copy(@dza pla plaVar) {
        return new qla(plaVar);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qla) && t08.areEqual(this.a, ((qla) obj).a);
    }

    @dza
    public final pla getMeasurePolicy() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.iy9
    public int maxIntrinsicHeight(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
        return this.a.maxIntrinsicHeight(n08Var, my9.getChildrenOfVirtualChildren(n08Var), i);
    }

    @Override // defpackage.iy9
    public int maxIntrinsicWidth(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
        return this.a.maxIntrinsicWidth(n08Var, my9.getChildrenOfVirtualChildren(n08Var), i);
    }

    @Override // defpackage.iy9
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo188measure3p2s80s(@dza n nVar, @dza List<? extends fy9> list, long j) {
        return this.a.mo414measure3p2s80s(nVar, my9.getChildrenOfVirtualChildren(nVar), j);
    }

    @Override // defpackage.iy9
    public int minIntrinsicHeight(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
        return this.a.minIntrinsicHeight(n08Var, my9.getChildrenOfVirtualChildren(n08Var), i);
    }

    @Override // defpackage.iy9
    public int minIntrinsicWidth(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
        return this.a.minIntrinsicWidth(n08Var, my9.getChildrenOfVirtualChildren(n08Var), i);
    }

    @dza
    public String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.a + ')';
    }
}
