package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class un8 implements tm8 {
    public static final int c = 0;

    @dza
    public final ro8 a;
    public final int b;

    public un8(@dza ro8 ro8Var, int i) {
        this.a = ro8Var;
        this.b = i;
    }

    public final int getBeyondBoundsItemCount() {
        return this.b;
    }

    @Override // defpackage.tm8
    public int getFirstPlacedIndex() {
        return Math.max(0, this.a.getFirstVisibleItemIndex() - this.b);
    }

    @Override // defpackage.tm8
    public boolean getHasVisibleItems() {
        return !this.a.getLayoutInfo().getVisibleItemsInfo().isEmpty();
    }

    @Override // defpackage.tm8
    public int getItemCount() {
        return this.a.getLayoutInfo().getTotalItemsCount();
    }

    @Override // defpackage.tm8
    public int getLastPlacedIndex() {
        return Math.min(getItemCount() - 1, ((yn8) d92.last((List) this.a.getLayoutInfo().getVisibleItemsInfo())).getIndex() + this.b);
    }

    @dza
    public final ro8 getState() {
        return this.a;
    }

    @Override // defpackage.tm8
    public void remeasure() {
        zfd remeasurement$foundation_release = this.a.getRemeasurement$foundation_release();
        if (remeasurement$foundation_release != null) {
            remeasurement$foundation_release.forceRemeasure();
        }
    }
}
