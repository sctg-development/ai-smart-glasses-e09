package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPagerSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/PagerSnapLayoutInfoProviderKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,306:1\n218#1,4:307\n218#1,4:312\n218#1,4:316\n218#1,4:320\n218#1,4:324\n1#2:311\n*S KotlinDebug\n*F\n+ 1 PagerSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/PagerSnapLayoutInfoProviderKt\n*L\n246#1:307,4\n269#1:312,4\n279#1:316,4\n287#1:320,4\n291#1:324,4\n*E\n"})
public final class jvb {

    @p9f({"SMAP\nPagerSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/PagerSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n+ 2 PagerSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/PagerSnapLayoutInfoProviderKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,306:1\n218#2,4:307\n218#2,4:311\n218#2,4:315\n218#2,4:319\n218#2,4:323\n218#2,4:327\n218#2,4:331\n218#2,4:335\n218#2,4:339\n33#3,6:343\n*S KotlinDebug\n*F\n+ 1 PagerSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/PagerSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n*L\n64#1:307,4\n77#1:311,4\n92#1:315,4\n101#1:319,4\n107#1:323,4\n118#1:327,4\n124#1:331,4\n137#1:335,4\n142#1:339,4\n146#1:343,6\n*E\n"})
    public static final class a implements c6f {
        public final /* synthetic */ kvb a;
        public final /* synthetic */ an6<Float, Float, Float, Float> b;
        public final /* synthetic */ gvb c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(kvb kvbVar, an6<? super Float, ? super Float, ? super Float, Float> an6Var, gvb gvbVar) {
            this.a = kvbVar;
            this.b = an6Var;
            this.c = gvbVar;
        }

        private final zvb<Float, Float> searchForSnappingBounds(d6f d6fVar) {
            float f;
            List<iub> visiblePagesInfo = getLayoutInfo().getVisiblePagesInfo();
            kvb kvbVar = this.a;
            int size = visiblePagesInfo.size();
            float f2 = Float.NEGATIVE_INFINITY;
            float f3 = Float.POSITIVE_INFINITY;
            int i = 0;
            while (true) {
                f = 0.0f;
                if (i >= size) {
                    break;
                }
                iub iubVar = visiblePagesInfo.get(i);
                float fCalculateDistanceToDesiredSnapPosition = e6f.calculateDistanceToDesiredSnapPosition(uub.getMainAxisViewportSize(getLayoutInfo()), getLayoutInfo().getBeforeContentPadding(), getLayoutInfo().getAfterContentPadding(), getLayoutInfo().getPageSize(), iubVar.getOffset(), iubVar.getIndex(), d6fVar, kvbVar.getPageCount());
                if (fCalculateDistanceToDesiredSnapPosition <= 0.0f && fCalculateDistanceToDesiredSnapPosition > f2) {
                    f2 = fCalculateDistanceToDesiredSnapPosition;
                }
                if (fCalculateDistanceToDesiredSnapPosition >= 0.0f && fCalculateDistanceToDesiredSnapPosition < f3) {
                    f3 = fCalculateDistanceToDesiredSnapPosition;
                }
                i++;
            }
            if (f2 == Float.NEGATIVE_INFINITY) {
                f2 = f3;
            }
            if (f3 == Float.POSITIVE_INFINITY) {
                f3 = f2;
            }
            boolean z = jvb.dragGestureDelta(this.a) == 0.0f;
            if (!this.a.getCanScrollForward()) {
                if (z || !jvb.isScrollingForward(this.a)) {
                    f3 = 0.0f;
                } else {
                    f2 = 0.0f;
                    f3 = 0.0f;
                }
            }
            if (this.a.getCanScrollBackward()) {
                f = f2;
            } else if (!z && !jvb.isScrollingForward(this.a)) {
                f3 = 0.0f;
            }
            return rtg.to(Float.valueOf(f), Float.valueOf(f3));
        }

        @Override // defpackage.c6f
        public float calculateApproachOffset(float f, float f2) {
            int pageSize$foundation_release = this.a.getPageSize$foundation_release() + this.a.getPageSpacing$foundation_release();
            if (pageSize$foundation_release == 0) {
                return 0.0f;
            }
            int firstVisiblePage$foundation_release = f < 0.0f ? this.a.getFirstVisiblePage$foundation_release() + 1 : this.a.getFirstVisiblePage$foundation_release();
            int iCoerceAtLeast = y6d.coerceAtLeast(Math.abs((y6d.coerceIn(this.c.calculateTargetPage(firstVisiblePage$foundation_release, y6d.coerceIn(((int) (f2 / pageSize$foundation_release)) + firstVisiblePage$foundation_release, 0, this.a.getPageCount()), f, this.a.getPageSize$foundation_release(), this.a.getPageSpacing$foundation_release()), 0, this.a.getPageCount()) - firstVisiblePage$foundation_release) * pageSize$foundation_release) - pageSize$foundation_release, 0);
            if (iCoerceAtLeast == 0) {
                return iCoerceAtLeast;
            }
            return Math.signum(f) * iCoerceAtLeast;
        }

        @Override // defpackage.c6f
        public float calculateSnapOffset(float f) {
            zvb<Float, Float> zvbVarSearchForSnappingBounds = searchForSnappingBounds(this.a.getLayoutInfo().getSnapPosition());
            float fFloatValue = zvbVarSearchForSnappingBounds.component1().floatValue();
            float fFloatValue2 = zvbVarSearchForSnappingBounds.component2().floatValue();
            float fFloatValue3 = this.b.invoke(Float.valueOf(f), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2)).floatValue();
            if (fFloatValue3 == fFloatValue || fFloatValue3 == fFloatValue2 || fFloatValue3 == 0.0f) {
                if (isValidDistance(fFloatValue3)) {
                    return fFloatValue3;
                }
                return 0.0f;
            }
            throw new IllegalStateException(("Final Snapping Offset Should Be one of " + fFloatValue + ", " + fFloatValue2 + " or 0.0").toString());
        }

        @dza
        public final tub getLayoutInfo() {
            return this.a.getLayoutInfo();
        }

        public final boolean isValidDistance(float f) {
            return (f == Float.POSITIVE_INFINITY || f == Float.NEGATIVE_INFINITY) ? false : true;
        }
    }

    @dza
    public static final c6f SnapLayoutInfoProvider(@dza kvb kvbVar, @dza gvb gvbVar, @dza an6<? super Float, ? super Float, ? super Float, Float> an6Var) {
        return new a(kvbVar, an6Var, gvbVar);
    }

    public static final float calculateFinalSnappingBound(@dza kvb kvbVar, @dza ti8 ti8Var, float f, float f2, float f3, float f4) {
        boolean zIsScrollingForward;
        if (kvbVar.getLayoutInfo().getOrientation() == xqb.Vertical || ti8Var == ti8.Ltr) {
            zIsScrollingForward = isScrollingForward(kvbVar);
        } else {
            zIsScrollingForward = !isScrollingForward(kvbVar);
        }
        int pageSize = kvbVar.getLayoutInfo().getPageSize();
        float fDragGestureDelta = pageSize == 0 ? 0.0f : dragGestureDelta(kvbVar) / pageSize;
        float f5 = fDragGestureDelta - ((int) fDragGestureDelta);
        int iCalculateFinalSnappingItem = qo8.calculateFinalSnappingItem(kvbVar.getDensity$foundation_release(), f2);
        pk5.a aVar = pk5.b;
        if (pk5.m3859equalsimpl0(iCalculateFinalSnappingItem, aVar.m3863getClosestItembbeMdSM())) {
            if (Math.abs(f5) > f) {
                if (!zIsScrollingForward) {
                    return f3;
                }
            } else if (Math.abs(fDragGestureDelta) >= Math.abs(kvbVar.getPositionThresholdFraction$foundation_release())) {
                if (zIsScrollingForward) {
                    return f3;
                }
            } else if (Math.abs(f3) < Math.abs(f4)) {
                return f3;
            }
        } else if (!pk5.m3859equalsimpl0(iCalculateFinalSnappingItem, aVar.m3864getNextItembbeMdSM())) {
            if (pk5.m3859equalsimpl0(iCalculateFinalSnappingItem, aVar.m3865getPreviousItembbeMdSM())) {
                return f3;
            }
            return 0.0f;
        }
        return f4;
    }

    private static final void debugLog(dm6<String> dm6Var) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float dragGestureDelta(kvb kvbVar) {
        return kvbVar.getLayoutInfo().getOrientation() == xqb.Horizontal ? kib.m2899getXimpl(kvbVar.m3002getUpDownDifferenceF1C5BW0$foundation_release()) : kib.m2900getYimpl(kvbVar.m3002getUpDownDifferenceF1C5BW0$foundation_release());
    }

    private static final boolean isLtrDragging(kvb kvbVar) {
        return dragGestureDelta(kvbVar) > 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isScrollingForward(kvb kvbVar) {
        boolean reverseLayout = kvbVar.getLayoutInfo().getReverseLayout();
        return (isLtrDragging(kvbVar) && reverseLayout) || !(isLtrDragging(kvbVar) || reverseLayout);
    }
}
