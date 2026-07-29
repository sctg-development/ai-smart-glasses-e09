package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyStaggeredGridAnimateScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridAnimateScrollScope.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridAnimateScrollScope\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,81:1\n116#2,2:82\n33#2,6:84\n118#2:90\n132#2,3:91\n33#2,4:94\n135#2,2:98\n38#2:100\n137#2:101\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridAnimateScrollScope.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridAnimateScrollScope\n*L\n49#1:82,2\n49#1:84,6\n49#1:90\n71#1:91,3\n71#1:94,4\n71#1:98,2\n71#1:100\n71#1:101\n*E\n"})
@u55
public final class ap8 implements om8 {
    public static final int b = 8;

    @dza
    public final fq8 a;

    public ap8(@dza fq8 fq8Var) {
        this.a = fq8Var;
    }

    private final int calculateVisibleItemsAverageSize(pp8 pp8Var) {
        List<hp8> visibleItemsInfo = pp8Var.getVisibleItemsInfo();
        int size = visibleItemsInfo.size();
        int iM5247getHeightimpl = 0;
        for (int i = 0; i < size; i++) {
            hp8 hp8Var = visibleItemsInfo.get(i);
            iM5247getHeightimpl += pp8Var.getOrientation() == xqb.Vertical ? xu7.m5247getHeightimpl(hp8Var.mo2219getSizeYbymL2g()) : xu7.m5248getWidthimpl(hp8Var.mo2219getSizeYbymL2g());
        }
        return (iM5247getHeightimpl / visibleItemsInfo.size()) + pp8Var.getMainAxisItemSpacing();
    }

    @Override // defpackage.om8
    public float calculateDistanceTo(int i) {
        hp8 hp8Var;
        pp8 layoutInfo = this.a.getLayoutInfo();
        if (layoutInfo.getVisibleItemsInfo().isEmpty()) {
            return 0.0f;
        }
        List<hp8> visibleItemsInfo = layoutInfo.getVisibleItemsInfo();
        int size = visibleItemsInfo.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                hp8Var = null;
                break;
            }
            hp8Var = visibleItemsInfo.get(i2);
            if (hp8Var.getIndex() == i) {
                break;
            }
            i2++;
        }
        hp8 hp8Var2 = hp8Var;
        if (hp8Var2 != null) {
            return layoutInfo.getOrientation() == xqb.Vertical ? gu7.m2080getYimpl(hp8Var2.mo2218getOffsetnOccac()) : gu7.m2079getXimpl(hp8Var2.mo2218getOffsetnOccac());
        }
        int iCalculateVisibleItemsAverageSize = calculateVisibleItemsAverageSize(layoutInfo);
        int laneCount$foundation_release = this.a.getLaneCount$foundation_release();
        return (iCalculateVisibleItemsAverageSize * ((i / laneCount$foundation_release) - (getFirstVisibleItemIndex() / laneCount$foundation_release))) - getFirstVisibleItemScrollOffset();
    }

    @Override // defpackage.om8
    public int getFirstVisibleItemIndex() {
        return this.a.getFirstVisibleItemIndex();
    }

    @Override // defpackage.om8
    public int getFirstVisibleItemScrollOffset() {
        return this.a.getFirstVisibleItemScrollOffset();
    }

    @Override // defpackage.om8
    public int getItemCount() {
        return this.a.getLayoutInfo().getTotalItemsCount();
    }

    @Override // defpackage.om8
    public int getLastVisibleItemIndex() {
        hp8 hp8Var = (hp8) d92.lastOrNull((List) this.a.getLayoutInfo().getVisibleItemsInfo());
        if (hp8Var != null) {
            return hp8Var.getIndex();
        }
        return 0;
    }

    @Override // defpackage.om8
    @k1b
    public Object scroll(@dza wm6<? super c9e, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objScroll$default = h9e.scroll$default(this.a, null, wm6Var, uy2Var, 1, null);
        return objScroll$default == w08.getCOROUTINE_SUSPENDED() ? objScroll$default : u1h.a;
    }

    @Override // defpackage.om8
    public void snapToItem(@dza c9e c9eVar, int i, int i2) {
        this.a.snapToItemInternal$foundation_release(i, i2, true);
    }
}
