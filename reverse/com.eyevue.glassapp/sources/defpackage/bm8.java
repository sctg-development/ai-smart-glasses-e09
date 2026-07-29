package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyGridSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyGridSnapLayoutInfoProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,145:1\n1223#2,6:146\n*S KotlinDebug\n*F\n+ 1 LazyGridSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyGridSnapLayoutInfoProviderKt\n*L\n119#1:146,6\n*E\n"})
public final class bm8 {

    @p9f({"SMAP\nLazyGridSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyGridSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n33#2,6:146\n1#3:152\n*S KotlinDebug\n*F\n+ 1 LazyGridSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyGridSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n*L\n71#1:146,6\n*E\n"})
    public static final class a implements c6f {
        public final /* synthetic */ fm8 a;
        public final /* synthetic */ d6f b;

        public a(fm8 fm8Var, d6f d6fVar) {
            this.a = fm8Var;
            this.b = d6fVar;
        }

        private final int getAverageItemSize() {
            kl8 layoutInfo = getLayoutInfo();
            int iSizeOnMainAxis = 0;
            if (layoutInfo.getVisibleItemsInfo().isEmpty()) {
                return 0;
            }
            int size = layoutInfo.getVisibleItemsInfo().size();
            Iterator<T> it = layoutInfo.getVisibleItemsInfo().iterator();
            while (it.hasNext()) {
                iSizeOnMainAxis += bm8.sizeOnMainAxis((cl8) it.next(), layoutInfo.getOrientation());
            }
            return iSizeOnMainAxis / size;
        }

        private final kl8 getLayoutInfo() {
            return this.a.getLayoutInfo();
        }

        @Override // defpackage.c6f
        public float calculateApproachOffset(float f, float f2) {
            return y6d.coerceAtLeast(Math.abs(f2) - getAverageItemSize(), 0.0f) * Math.signum(f2);
        }

        @Override // defpackage.c6f
        public float calculateSnapOffset(float f) {
            List<cl8> visibleItemsInfo = getLayoutInfo().getVisibleItemsInfo();
            d6f d6fVar = this.b;
            int size = visibleItemsInfo.size();
            float f2 = Float.NEGATIVE_INFINITY;
            float f3 = Float.POSITIVE_INFINITY;
            for (int i = 0; i < size; i++) {
                cl8 cl8Var = visibleItemsInfo.get(i);
                float fCalculateDistanceToDesiredSnapPosition = e6f.calculateDistanceToDesiredSnapPosition(bm8.getSingleAxisViewportSize(getLayoutInfo()), getLayoutInfo().getBeforeContentPadding(), getLayoutInfo().getAfterContentPadding(), bm8.sizeOnMainAxis(cl8Var, getLayoutInfo().getOrientation()), bm8.offsetOnMainAxis(cl8Var, getLayoutInfo().getOrientation()), cl8Var.getIndex(), d6fVar, getLayoutInfo().getTotalItemsCount());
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
    public static final c6f SnapLayoutInfoProvider(@dza fm8 fm8Var, @dza d6f d6fVar) {
        return new a(fm8Var, d6fVar);
    }

    public static /* synthetic */ c6f SnapLayoutInfoProvider$default(fm8 fm8Var, d6f d6fVar, int i, Object obj) {
        if ((i & 2) != 0) {
            d6fVar = d6f.a.a;
        }
        return SnapLayoutInfoProvider(fm8Var, d6fVar);
    }

    public static final int getSingleAxisViewportSize(@dza kl8 kl8Var) {
        return kl8Var.getOrientation() == xqb.Vertical ? xu7.m5247getHeightimpl(kl8Var.mo2919getViewportSizeYbymL2g()) : xu7.m5248getWidthimpl(kl8Var.mo2919getViewportSizeYbymL2g());
    }

    public static final int offsetOnMainAxis(@dza cl8 cl8Var, @dza xqb xqbVar) {
        return xqbVar == xqb.Vertical ? gu7.m2080getYimpl(cl8Var.mo1043getOffsetnOccac()) : gu7.m2079getXimpl(cl8Var.mo1043getOffsetnOccac());
    }

    @dza
    @rk2
    public static final cs5 rememberSnapFlingBehavior(@dza fm8 fm8Var, @k1b d6f d6fVar, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            d6fVar = d6f.a.a;
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-234434234, i, -1, "androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior (LazyGridSnapLayoutInfoProvider.kt:116)");
        }
        boolean z = (((i & 14) ^ 6) > 4 && jm2Var.changed(fm8Var)) || (i & 6) == 4;
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = SnapLayoutInfoProvider(fm8Var, d6fVar);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        lyf lyfVarRememberSnapFlingBehavior = b6f.rememberSnapFlingBehavior((c6f) objRememberedValue, jm2Var, 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return lyfVarRememberSnapFlingBehavior;
    }

    public static final int sizeOnMainAxis(@dza cl8 cl8Var, @dza xqb xqbVar) {
        return xqbVar == xqb.Vertical ? xu7.m5247getHeightimpl(cl8Var.mo1044getSizeYbymL2g()) : xu7.m5248getWidthimpl(cl8Var.mo1044getSizeYbymL2g());
    }
}
