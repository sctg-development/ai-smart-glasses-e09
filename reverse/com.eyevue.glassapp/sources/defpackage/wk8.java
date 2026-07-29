package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nLazyGridAnimateScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridAnimateScrollScope.kt\nandroidx/compose/foundation/lazy/grid/LazyGridAnimateScrollScope\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,114:1\n116#2,2:115\n33#2,6:117\n118#2:123\n*S KotlinDebug\n*F\n+ 1 LazyGridAnimateScrollScope.kt\nandroidx/compose/foundation/lazy/grid/LazyGridAnimateScrollScope\n*L\n47#1:115,2\n47#1:117,6\n47#1:123\n*E\n"})
public final class wk8 implements om8 {
    public static final int b = 0;

    @dza
    public final fm8 a;

    public static final class a extends ah8 implements gm6<Integer, Integer> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ List<cl8> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z, List<? extends cl8> list) {
            super(1);
            this.a = z;
            this.b = list;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        @dza
        public final Integer invoke(int i) {
            return Integer.valueOf(this.a ? this.b.get(i).getRow() : this.b.get(i).getColumn());
        }
    }

    public wk8(@dza fm8 fm8Var) {
        this.a = fm8Var;
    }

    private final int calculateLineAverageMainAxisSize(kl8 kl8Var) {
        boolean z = kl8Var.getOrientation() == xqb.Vertical;
        List<cl8> visibleItemsInfo = kl8Var.getVisibleItemsInfo();
        a aVar = new a(z, visibleItemsInfo);
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < visibleItemsInfo.size()) {
            int iIntValue = aVar.invoke(Integer.valueOf(i)).intValue();
            if (iIntValue == -1) {
                i++;
            } else {
                int iMax = 0;
                while (i < visibleItemsInfo.size() && aVar.invoke(Integer.valueOf(i)).intValue() == iIntValue) {
                    iMax = Math.max(iMax, z ? xu7.m5247getHeightimpl(visibleItemsInfo.get(i).mo1044getSizeYbymL2g()) : xu7.m5248getWidthimpl(visibleItemsInfo.get(i).mo1044getSizeYbymL2g()));
                    i++;
                }
                i2 += iMax;
                i3++;
            }
        }
        return (i2 / i3) + kl8Var.getMainAxisItemSpacing();
    }

    @Override // defpackage.om8
    public float calculateDistanceTo(int i) {
        cl8 cl8Var;
        kl8 layoutInfo = this.a.getLayoutInfo();
        if (layoutInfo.getVisibleItemsInfo().isEmpty()) {
            return 0.0f;
        }
        List<cl8> visibleItemsInfo = layoutInfo.getVisibleItemsInfo();
        int size = visibleItemsInfo.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                cl8Var = null;
                break;
            }
            cl8Var = visibleItemsInfo.get(i2);
            if (cl8Var.getIndex() == i) {
                break;
            }
            i2++;
        }
        cl8 cl8Var2 = cl8Var;
        if (cl8Var2 != null) {
            return layoutInfo.getOrientation() == xqb.Vertical ? gu7.m2080getYimpl(cl8Var2.mo1043getOffsetnOccac()) : gu7.m2079getXimpl(cl8Var2.mo1043getOffsetnOccac());
        }
        int slotsPerLine$foundation_release = this.a.getSlotsPerLine$foundation_release();
        return (calculateLineAverageMainAxisSize(layoutInfo) * (((i - getFirstVisibleItemIndex()) + ((slotsPerLine$foundation_release - 1) * (i < getFirstVisibleItemIndex() ? -1 : 1))) / slotsPerLine$foundation_release)) - getFirstVisibleItemScrollOffset();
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
        cl8 cl8Var = (cl8) d92.lastOrNull((List) this.a.getLayoutInfo().getVisibleItemsInfo());
        if (cl8Var != null) {
            return cl8Var.getIndex();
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
