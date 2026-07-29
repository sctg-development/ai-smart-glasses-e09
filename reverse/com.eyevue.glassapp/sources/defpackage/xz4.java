package defpackage;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSystemGestureExclusion.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemGestureExclusion.android.kt\nandroidx/compose/foundation/ExcludeFromSystemGestureNode\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,111:1\n1208#2:112\n1187#2,2:113\n138#3:115\n*S KotlinDebug\n*F\n+ 1 SystemGestureExclusion.android.kt\nandroidx/compose/foundation/ExcludeFromSystemGestureNode\n*L\n103#1:112\n103#1:113,2\n104#1:115\n*E\n"})
@smd(29)
public final class xz4 extends vcd {
    public xz4(@k1b gm6<? super ri8, ocd> gm6Var) {
        super(gm6Var);
    }

    @Override // defpackage.vcd
    @dza
    public pqa<Rect> currentRects() {
        pqa<Rect> pqaVar = new pqa<>(new Rect[16], 0);
        pqaVar.addAll(pqaVar.getSize(), a().getSystemGestureExclusionRects());
        return pqaVar;
    }

    @Override // defpackage.vcd
    public void updateRects(@dza pqa<Rect> pqaVar) {
        a().setSystemGestureExclusionRects(pqaVar.asMutableList());
    }
}
