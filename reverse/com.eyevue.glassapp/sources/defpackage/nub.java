package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class nub implements tm8 {
    public static final int c = 0;

    @dza
    public final kvb a;
    public final int b;

    public nub(@dza kvb kvbVar, int i) {
        this.a = kvbVar;
        this.b = i;
    }

    @Override // defpackage.tm8
    public int getFirstPlacedIndex() {
        return Math.max(0, this.a.getFirstVisiblePage$foundation_release() - this.b);
    }

    @Override // defpackage.tm8
    public boolean getHasVisibleItems() {
        return !this.a.getLayoutInfo().getVisiblePagesInfo().isEmpty();
    }

    @Override // defpackage.tm8
    public int getItemCount() {
        return this.a.getPageCount();
    }

    @Override // defpackage.tm8
    public int getLastPlacedIndex() {
        return Math.min(getItemCount() - 1, ((iub) d92.last((List) this.a.getLayoutInfo().getVisiblePagesInfo())).getIndex() + this.b);
    }

    @Override // defpackage.tm8
    public void remeasure() {
        zfd remeasurement$foundation_release = this.a.getRemeasurement$foundation_release();
        if (remeasurement$foundation_release != null) {
            remeasurement$foundation_release.forceRemeasure();
        }
    }
}
