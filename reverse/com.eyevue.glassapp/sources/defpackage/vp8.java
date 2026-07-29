package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class vp8 {

    @dza
    public static final int[] a;

    @dza
    public static final up8 b;

    public static final class a implements jy9 {
        public final int a;
        public final int b;

        @dza
        public final Map<pm, Integer> c = pg9.emptyMap();

        public static /* synthetic */ void getAlignmentLines$annotations() {
        }

        @Override // defpackage.jy9
        @dza
        public Map<pm, Integer> getAlignmentLines() {
            return this.c;
        }

        @Override // defpackage.jy9
        public int getHeight() {
            return this.b;
        }

        @Override // defpackage.jy9
        public int getWidth() {
            return this.a;
        }

        @Override // defpackage.jy9
        public void placeChildren() {
        }
    }

    public static final class b extends ah8 implements gm6<hp8, Integer> {
        public final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(1);
            this.a = i;
        }

        @Override // defpackage.gm6
        @dza
        public final Integer invoke(@dza hp8 hp8Var) {
            return Integer.valueOf(hp8Var.getIndex() - this.a);
        }
    }

    static {
        int[] iArr = new int[0];
        a = iArr;
        b = new up8(iArr, iArr, 0.0f, new a(), false, false, false, new dq8(iArr, iArr), new eq8(new xoa()), ez3.Density$default(1.0f, 0.0f, 2, null), 0, t82.emptyList(), xu7.b.m5253getZeroYbymL2g(), 0, 0, 0, 0, 0, s13.CoroutineScope(tr4.a), null);
    }

    @k1b
    public static final hp8 findVisibleItem(@dza pp8 pp8Var, int i) {
        if (pp8Var.getVisibleItemsInfo().isEmpty()) {
            return null;
        }
        int index = ((hp8) d92.first((List) pp8Var.getVisibleItemsInfo())).getIndex();
        if (i > ((hp8) d92.last((List) pp8Var.getVisibleItemsInfo())).getIndex() || index > i) {
            return null;
        }
        return (hp8) d92.getOrNull(pp8Var.getVisibleItemsInfo(), t82.binarySearch$default(pp8Var.getVisibleItemsInfo(), 0, 0, new b(i), 3, (Object) null));
    }

    @dza
    public static final up8 getEmptyLazyStaggeredGridLayoutInfo() {
        return b;
    }

    public static /* synthetic */ void getEmptyLazyStaggeredGridLayoutInfo$annotations() {
    }
}
