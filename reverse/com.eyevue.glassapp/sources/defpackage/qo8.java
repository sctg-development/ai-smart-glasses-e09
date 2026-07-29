package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyListSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,146:1\n1223#2,6:147\n*S KotlinDebug\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt\n*L\n118#1:147,6\n*E\n"})
public final class qo8 {

    @p9f({"SMAP\nLazyListSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n33#2,6:147\n1#3:153\n*S KotlinDebug\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n*L\n70#1:147,6\n*E\n"})
    public static final class a implements c6f {
        public final /* synthetic */ ro8 a;
        public final /* synthetic */ d6f b;

        public a(ro8 ro8Var, d6f d6fVar) {
            this.a = ro8Var;
            this.b = d6fVar;
        }

        private final int getAverageItemSize() {
            do8 layoutInfo = getLayoutInfo();
            int size = 0;
            if (layoutInfo.getVisibleItemsInfo().isEmpty()) {
                return 0;
            }
            int size2 = layoutInfo.getVisibleItemsInfo().size();
            Iterator<T> it = layoutInfo.getVisibleItemsInfo().iterator();
            while (it.hasNext()) {
                size += ((yn8) it.next()).getSize();
            }
            return size / size2;
        }

        private final do8 getLayoutInfo() {
            return this.a.getLayoutInfo();
        }

        @Override // defpackage.c6f
        public float calculateApproachOffset(float f, float f2) {
            return y6d.coerceAtLeast(Math.abs(f2) - getAverageItemSize(), 0.0f) * Math.signum(f2);
        }

        @Override // defpackage.c6f
        public float calculateSnapOffset(float f) {
            List<yn8> visibleItemsInfo = getLayoutInfo().getVisibleItemsInfo();
            d6f d6fVar = this.b;
            int size = visibleItemsInfo.size();
            float f2 = Float.NEGATIVE_INFINITY;
            float f3 = Float.POSITIVE_INFINITY;
            for (int i = 0; i < size; i++) {
                yn8 yn8Var = visibleItemsInfo.get(i);
                float fCalculateDistanceToDesiredSnapPosition = e6f.calculateDistanceToDesiredSnapPosition(qo8.getSingleAxisViewportSize(getLayoutInfo()), getLayoutInfo().getBeforeContentPadding(), getLayoutInfo().getAfterContentPadding(), yn8Var.getSize(), yn8Var.getOffset(), yn8Var.getIndex(), d6fVar, getLayoutInfo().getTotalItemsCount());
                if (fCalculateDistanceToDesiredSnapPosition <= 0.0f && fCalculateDistanceToDesiredSnapPosition > f2) {
                    f2 = fCalculateDistanceToDesiredSnapPosition;
                }
                if (fCalculateDistanceToDesiredSnapPosition >= 0.0f && fCalculateDistanceToDesiredSnapPosition < f3) {
                    f3 = fCalculateDistanceToDesiredSnapPosition;
                }
            }
            return b6f.m873calculateFinalOffsetFhqu1e0(qo8.calculateFinalSnappingItem(this.a.getDensity$foundation_release(), f), f2, f3);
        }
    }

    @dza
    public static final c6f SnapLayoutInfoProvider(@dza ro8 ro8Var, @dza d6f d6fVar) {
        return new a(ro8Var, d6fVar);
    }

    public static /* synthetic */ c6f SnapLayoutInfoProvider$default(ro8 ro8Var, d6f d6fVar, int i, Object obj) {
        if ((i & 2) != 0) {
            d6fVar = d6f.a.a;
        }
        return SnapLayoutInfoProvider(ro8Var, d6fVar);
    }

    public static final int calculateFinalSnappingItem(@dza cz3 cz3Var, float f) {
        if (Math.abs(f) < cz3Var.mo648toPx0680j_4(b6f.getMinFlingVelocityDp())) {
            return pk5.b.m3863getClosestItembbeMdSM();
        }
        return f > 0.0f ? pk5.b.m3864getNextItembbeMdSM() : pk5.b.m3865getPreviousItembbeMdSM();
    }

    public static final int getSingleAxisViewportSize(@dza do8 do8Var) {
        return do8Var.getOrientation() == xqb.Vertical ? xu7.m5247getHeightimpl(do8Var.mo1460getViewportSizeYbymL2g()) : xu7.m5248getWidthimpl(do8Var.mo1460getViewportSizeYbymL2g());
    }

    @dza
    @rk2
    public static final cs5 rememberSnapFlingBehavior(@dza ro8 ro8Var, @k1b d6f d6fVar, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            d6fVar = d6f.a.a;
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-338621290, i, -1, "androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior (LazyListSnapLayoutInfoProvider.kt:115)");
        }
        boolean z = (((i & 14) ^ 6) > 4 && jm2Var.changed(ro8Var)) || (i & 6) == 4;
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = SnapLayoutInfoProvider(ro8Var, d6fVar);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        lyf lyfVarRememberSnapFlingBehavior = b6f.rememberSnapFlingBehavior((c6f) objRememberedValue, jm2Var, 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return lyfVarRememberSnapFlingBehavior;
    }
}
