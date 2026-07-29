package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nLazyListAnimateScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListAnimateScrollScope.kt\nandroidx/compose/foundation/lazy/LazyListAnimateScrollScope\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,67:1\n116#2,2:68\n33#2,6:70\n118#2:76\n132#2,3:77\n33#2,4:80\n135#2,2:84\n38#2:86\n137#2:87\n*S KotlinDebug\n*F\n+ 1 LazyListAnimateScrollScope.kt\nandroidx/compose/foundation/lazy/LazyListAnimateScrollScope\n*L\n47#1:68,2\n47#1:70,6\n47#1:76\n63#1:77,3\n63#1:80,4\n63#1:84,2\n63#1:86\n63#1:87\n*E\n"})
public final class sn8 implements om8 {
    public static final int b = 0;

    @dza
    public final ro8 a;

    public sn8(@dza ro8 ro8Var) {
        this.a = ro8Var;
    }

    private final int calculateVisibleItemsAverageSize(do8 do8Var) {
        List<yn8> visibleItemsInfo = do8Var.getVisibleItemsInfo();
        int size = visibleItemsInfo.size();
        int size2 = 0;
        for (int i = 0; i < size; i++) {
            size2 += visibleItemsInfo.get(i).getSize();
        }
        return (size2 / visibleItemsInfo.size()) + do8Var.getMainAxisItemSpacing();
    }

    @Override // defpackage.om8
    public float calculateDistanceTo(int i) {
        yn8 yn8Var;
        do8 layoutInfo = this.a.getLayoutInfo();
        if (layoutInfo.getVisibleItemsInfo().isEmpty()) {
            return 0.0f;
        }
        List<yn8> visibleItemsInfo = layoutInfo.getVisibleItemsInfo();
        int size = visibleItemsInfo.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                yn8Var = null;
                break;
            }
            yn8Var = visibleItemsInfo.get(i2);
            if (yn8Var.getIndex() == i) {
                break;
            }
            i2++;
        }
        yn8 yn8Var2 = yn8Var;
        return yn8Var2 == null ? (calculateVisibleItemsAverageSize(layoutInfo) * (i - getFirstVisibleItemIndex())) - getFirstVisibleItemScrollOffset() : yn8Var2.getOffset();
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
        yn8 yn8Var = (yn8) d92.lastOrNull((List) this.a.getLayoutInfo().getVisibleItemsInfo());
        if (yn8Var != null) {
            return yn8Var.getIndex();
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
        this.a.snapToItemIndexInternal$foundation_release(i, i2, true);
    }
}
