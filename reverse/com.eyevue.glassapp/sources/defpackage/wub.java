package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wub {

    @p9f({"SMAP\nPagerLazyAnimateScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerLazyAnimateScrollScope.kt\nandroidx/compose/foundation/pager/PagerLazyAnimateScrollScopeKt$PagerLazyAnimateScrollScope$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,68:1\n116#2,2:69\n33#2,6:71\n118#2:77\n*S KotlinDebug\n*F\n+ 1 PagerLazyAnimateScrollScope.kt\nandroidx/compose/foundation/pager/PagerLazyAnimateScrollScopeKt$PagerLazyAnimateScrollScope$1\n*L\n51#1:69,2\n51#1:71,6\n51#1:77\n*E\n"})
    public static final class a implements om8 {
        public final /* synthetic */ kvb a;

        public a(kvb kvbVar) {
            this.a = kvbVar;
        }

        private final int getVisibleItemsAverageSize() {
            return this.a.getPageSize$foundation_release() + this.a.getPageSpacing$foundation_release();
        }

        @Override // defpackage.om8
        public float calculateDistanceTo(int i) {
            iub iubVar;
            List<iub> visiblePagesInfo = this.a.getLayoutInfo().getVisiblePagesInfo();
            int size = visiblePagesInfo.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    iubVar = null;
                    break;
                }
                iubVar = visiblePagesInfo.get(i2);
                if (iubVar.getIndex() == i) {
                    break;
                }
                i2++;
            }
            iub iubVar2 = iubVar;
            return iubVar2 == null ? ((i - this.a.getCurrentPage()) * getVisibleItemsAverageSize()) - (this.a.getCurrentPageOffsetFraction() * this.a.getPageSizeWithSpacing$foundation_release()) : iubVar2.getOffset();
        }

        @Override // defpackage.om8
        public int getFirstVisibleItemIndex() {
            return this.a.getFirstVisiblePage$foundation_release();
        }

        @Override // defpackage.om8
        public int getFirstVisibleItemScrollOffset() {
            return this.a.getFirstVisiblePageOffset$foundation_release();
        }

        @Override // defpackage.om8
        public int getItemCount() {
            return this.a.getPageCount();
        }

        @Override // defpackage.om8
        public int getLastVisibleItemIndex() {
            return ((iub) d92.last((List) this.a.getLayoutInfo().getVisiblePagesInfo())).getIndex();
        }

        @Override // defpackage.om8
        @k1b
        public Object scroll(@dza wm6<? super c9e, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
            Object objScroll$default = h9e.scroll$default(this.a, null, wm6Var, uy2Var, 1, null);
            return objScroll$default == w08.getCOROUTINE_SUSPENDED() ? objScroll$default : u1h.a;
        }

        @Override // defpackage.om8
        public void snapToItem(@dza c9e c9eVar, int i, int i2) {
            this.a.snapToItem$foundation_release(i, i2 / this.a.getPageSizeWithSpacing$foundation_release(), true);
        }
    }

    @dza
    @u55
    public static final om8 PagerLazyAnimateScrollScope(@dza kvb kvbVar) {
        return new a(kvbVar);
    }
}
