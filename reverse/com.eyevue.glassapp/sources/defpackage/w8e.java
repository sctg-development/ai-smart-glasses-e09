package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nScrollCapture.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollCapture.android.kt\nandroidx/compose/ui/scrollcapture/ScrollCapture_androidKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,238:1\n205#1:239\n206#1:243\n207#1,2:245\n209#1:248\n210#1,5:258\n1208#2:240\n1187#2,2:241\n1208#2:263\n1187#2,2:264\n138#3:244\n48#3:247\n138#3:266\n48#3:267\n138#3:268\n66#4,9:249\n*S KotlinDebug\n*F\n+ 1 ScrollCapture.android.kt\nandroidx/compose/ui/scrollcapture/ScrollCapture_androidKt\n*L\n135#1:239\n135#1:243\n135#1:245,2\n135#1:248\n135#1:258,5\n135#1:240\n135#1:241,2\n205#1:263\n205#1:264,2\n135#1:244\n135#1:247\n206#1:266\n208#1:267\n211#1:268\n141#1:249,9\n*E\n"})
public final class w8e {
    public static /* synthetic */ void a(see seeVar, int i, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        visitScrollCaptureCandidates(seeVar, i, gm6Var);
    }

    private static final boolean getCanScrollVertically(see seeVar) {
        wm6<kib, uy2<? super kib>, Object> scrollCaptureScrollByAction = getScrollCaptureScrollByAction(seeVar);
        p8e p8eVar = (p8e) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yee.a.getVerticalScrollAxisRange());
        return (scrollCaptureScrollByAction == null || p8eVar == null || p8eVar.getMaxValue().invoke().floatValue() <= 0.0f) ? false : true;
    }

    private static final List<see> getChildrenForSearch(see seeVar) {
        return seeVar.getChildren$ui_release(false, false, false);
    }

    @k1b
    public static final wm6<kib, uy2<? super kib>, Object> getScrollCaptureScrollByAction(@dza see seeVar) {
        return (wm6) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), lee.a.getScrollByOffset());
    }

    private static final boolean isVisible(see seeVar) {
        return (seeVar.isTransparent$ui_release() || seeVar.getUnmergedConfig$ui_release().contains(yee.a.getInvisibleToUser())) ? false : true;
    }

    private static /* synthetic */ void isVisible$annotations(see seeVar) {
    }

    private static final void visitDescendants(see seeVar, gm6<? super see, Boolean> gm6Var) {
        pqa pqaVar = new pqa(new see[16], 0);
        pqaVar.addAll(pqaVar.getSize(), (List) getChildrenForSearch(seeVar));
        while (pqaVar.isNotEmpty()) {
            see seeVar2 = (see) pqaVar.removeAt(pqaVar.getSize() - 1);
            if (gm6Var.invoke(seeVar2).booleanValue()) {
                pqaVar.addAll(pqaVar.getSize(), (List) getChildrenForSearch(seeVar2));
            }
        }
    }

    private static final void visitScrollCaptureCandidates(see seeVar, int i, gm6<? super v8e, u1h> gm6Var) {
        pqa pqaVar = new pqa(new see[16], 0);
        List<see> childrenForSearch = getChildrenForSearch(seeVar);
        while (true) {
            pqaVar.addAll(pqaVar.getSize(), (List) childrenForSearch);
            while (pqaVar.isNotEmpty()) {
                see seeVar2 = (see) pqaVar.removeAt(pqaVar.getSize() - 1);
                if (isVisible(seeVar2) && !seeVar2.getUnmergedConfig$ui_release().contains(yee.a.getDisabled())) {
                    nxa nxaVarFindCoordinatorToGetBounds$ui_release = seeVar2.findCoordinatorToGetBounds$ui_release();
                    if (nxaVarFindCoordinatorToGetBounds$ui_release == null) {
                        op7.throwIllegalStateExceptionForNullCheck("Expected semantics node to have a coordinator.");
                        throw new bg8();
                    }
                    ri8 coordinates = nxaVarFindCoordinatorToGetBounds$ui_release.getCoordinates();
                    ru7 ru7VarRoundToIntRect = su7.roundToIntRect(si8.boundsInWindow(coordinates));
                    if (ru7VarRoundToIntRect.isEmpty()) {
                        continue;
                    } else if (getCanScrollVertically(seeVar2)) {
                        int i2 = i + 1;
                        gm6Var.invoke(new v8e(seeVar2, i2, ru7VarRoundToIntRect, coordinates));
                        visitScrollCaptureCandidates(seeVar2, i2, gm6Var);
                    } else {
                        childrenForSearch = getChildrenForSearch(seeVar2);
                    }
                }
            }
            return;
        }
    }
}
