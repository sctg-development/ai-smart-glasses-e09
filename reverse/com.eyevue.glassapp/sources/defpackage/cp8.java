package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class cp8 implements tm8 {
    public static final int b = 8;

    @dza
    public final fq8 a;

    public cp8(@dza fq8 fq8Var) {
        this.a = fq8Var;
    }

    @Override // defpackage.tm8
    public int getFirstPlacedIndex() {
        return this.a.getFirstVisibleItemIndex();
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
        return ((hp8) d92.last((List) this.a.getLayoutInfo().getVisibleItemsInfo())).getIndex();
    }

    @dza
    public final fq8 getState() {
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
