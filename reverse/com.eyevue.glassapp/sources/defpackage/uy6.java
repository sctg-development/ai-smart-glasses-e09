package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface uy6 {

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/GridCells$Adaptive\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,569:1\n148#2:570\n1#3:571\n*S KotlinDebug\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/GridCells$Adaptive\n*L\n304#1:570\n*E\n"})
    @ddf(parameters = 1)
    public static final class a implements uy6 {
        public static final int b = 0;
        public final float a;

        public /* synthetic */ a(float f, oo3 oo3Var) {
            this(f);
        }

        @Override // defpackage.uy6
        @dza
        public List<Integer> calculateCrossAxisCellSizes(@dza cz3 cz3Var, int i, int i2) {
            return zk8.calculateCellsCrossAxisSizeImpl(i, Math.max((i + i2) / (cz3Var.mo642roundToPx0680j_4(this.a) + i2), 1), i2);
        }

        public boolean equals(@k1b Object obj) {
            return (obj instanceof a) && yf4.m5431equalsimpl0(this.a, ((a) obj).a);
        }

        public int hashCode() {
            return yf4.m5432hashCodeimpl(this.a);
        }

        private a(float f) {
            this.a = f;
            if (yf4.m5425compareTo0680j_4(f, yf4.m5426constructorimpl(0)) > 0) {
                return;
            }
            throw new IllegalArgumentException(("Provided min size " + ((Object) yf4.m5437toStringimpl(f)) + " should be larger than zero.").toString());
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/GridCells$Fixed\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,569:1\n1#2:570\n*E\n"})
    @ddf(parameters = 1)
    public static final class b implements uy6 {
        public static final int b = 0;
        public final int a;

        public b(int i) {
            this.a = i;
            if (i > 0) {
                return;
            }
            throw new IllegalArgumentException(("Provided count " + i + " should be larger than zero").toString());
        }

        @Override // defpackage.uy6
        @dza
        public List<Integer> calculateCrossAxisCellSizes(@dza cz3 cz3Var, int i, int i2) {
            return zk8.calculateCellsCrossAxisSizeImpl(i, this.a, i2);
        }

        public boolean equals(@k1b Object obj) {
            return (obj instanceof b) && this.a == ((b) obj).a;
        }

        public int hashCode() {
            return -this.a;
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/GridCells$FixedSize\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,569:1\n148#2:570\n1#3:571\n*S KotlinDebug\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/GridCells$FixedSize\n*L\n337#1:570\n*E\n"})
    @ddf(parameters = 1)
    public static final class c implements uy6 {
        public static final int b = 0;
        public final float a;

        public /* synthetic */ c(float f, oo3 oo3Var) {
            this(f);
        }

        @Override // defpackage.uy6
        @dza
        public List<Integer> calculateCrossAxisCellSizes(@dza cz3 cz3Var, int i, int i2) {
            int iMo642roundToPx0680j_4 = cz3Var.mo642roundToPx0680j_4(this.a);
            int i3 = iMo642roundToPx0680j_4 + i2;
            int i4 = i2 + i;
            if (i3 >= i4) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(Integer.valueOf(i));
                return arrayList;
            }
            int i5 = i4 / i3;
            ArrayList arrayList2 = new ArrayList(i5);
            for (int i6 = 0; i6 < i5; i6++) {
                arrayList2.add(Integer.valueOf(iMo642roundToPx0680j_4));
            }
            return arrayList2;
        }

        public boolean equals(@k1b Object obj) {
            return (obj instanceof c) && yf4.m5431equalsimpl0(this.a, ((c) obj).a);
        }

        public int hashCode() {
            return yf4.m5432hashCodeimpl(this.a);
        }

        private c(float f) {
            this.a = f;
            if (yf4.m5425compareTo0680j_4(f, yf4.m5426constructorimpl(0)) > 0) {
                return;
            }
            throw new IllegalArgumentException(("Provided size " + ((Object) yf4.m5437toStringimpl(f)) + " should be larger than zero.").toString());
        }
    }

    @dza
    List<Integer> calculateCrossAxisCellSizes(@dza cz3 cz3Var, int i, int i2);
}
