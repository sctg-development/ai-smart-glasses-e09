package defpackage;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPreferKeepClear.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreferKeepClear.android.kt\nandroidx/compose/foundation/PreferKeepClearNode\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,112:1\n1208#2:113\n1187#2,2:114\n138#3:116\n*S KotlinDebug\n*F\n+ 1 PreferKeepClear.android.kt\nandroidx/compose/foundation/PreferKeepClearNode\n*L\n103#1:113\n103#1:114,2\n104#1:116\n*E\n"})
@smd(33)
public final class zqc extends vcd {
    public zqc(@k1b gm6<? super ri8, ocd> gm6Var) {
        super(gm6Var);
    }

    @Override // defpackage.vcd
    @dza
    public pqa<Rect> currentRects() {
        pqa<Rect> pqaVar = new pqa<>(new Rect[16], 0);
        pqaVar.addAll(pqaVar.getSize(), a().getPreferKeepClearRects());
        return pqaVar;
    }

    @Override // defpackage.vcd
    public void updateRects(@dza pqa<Rect> pqaVar) {
        a().setPreferKeepClearRects(pqaVar.asMutableList());
    }
}
