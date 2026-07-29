package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nRectListNode.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectListNode.android.kt\nandroidx/compose/foundation/RectListNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,97:1\n1#2:98\n728#3,2:99\n*S KotlinDebug\n*F\n+ 1 RectListNode.android.kt\nandroidx/compose/foundation/RectListNode\n*L\n67#1:99,2\n*E\n"})
public abstract class vcd extends e.d implements cv6 {
    public static final int Z = 8;

    @k1b
    public gm6<? super ri8, ocd> X;

    @k1b
    public Rect Y;

    public vcd(@k1b gm6<? super ri8, ocd> gm6Var) {
        this.X = gm6Var;
    }

    private final Rect calcBounds(ri8 ri8Var, ocd ocdVar) {
        ri8 ri8VarFindRootCoordinates = si8.findRootCoordinates(ri8Var);
        long jMo1627localPositionOfR5De75A = ri8VarFindRootCoordinates.mo1627localPositionOfR5De75A(ri8Var, ocdVar.m3562getTopLeftF1C5BW0());
        long jMo1627localPositionOfR5De75A2 = ri8VarFindRootCoordinates.mo1627localPositionOfR5De75A(ri8Var, ocdVar.m3563getTopRightF1C5BW0());
        long jMo1627localPositionOfR5De75A3 = ri8VarFindRootCoordinates.mo1627localPositionOfR5De75A(ri8Var, ocdVar.m3555getBottomLeftF1C5BW0());
        long jMo1627localPositionOfR5De75A4 = ri8VarFindRootCoordinates.mo1627localPositionOfR5De75A(ri8Var, ocdVar.m3556getBottomRightF1C5BW0());
        return new Rect(fq9.roundToInt(xd2.minOf(kib.m2899getXimpl(jMo1627localPositionOfR5De75A), kib.m2899getXimpl(jMo1627localPositionOfR5De75A2), kib.m2899getXimpl(jMo1627localPositionOfR5De75A3), kib.m2899getXimpl(jMo1627localPositionOfR5De75A4))), fq9.roundToInt(xd2.minOf(kib.m2900getYimpl(jMo1627localPositionOfR5De75A), kib.m2900getYimpl(jMo1627localPositionOfR5De75A2), kib.m2900getYimpl(jMo1627localPositionOfR5De75A3), kib.m2900getYimpl(jMo1627localPositionOfR5De75A4))), fq9.roundToInt(xd2.maxOf(kib.m2899getXimpl(jMo1627localPositionOfR5De75A), kib.m2899getXimpl(jMo1627localPositionOfR5De75A2), kib.m2899getXimpl(jMo1627localPositionOfR5De75A3), kib.m2899getXimpl(jMo1627localPositionOfR5De75A4))), fq9.roundToInt(xd2.maxOf(kib.m2900getYimpl(jMo1627localPositionOfR5De75A), kib.m2900getYimpl(jMo1627localPositionOfR5De75A2), kib.m2900getYimpl(jMo1627localPositionOfR5De75A3), kib.m2900getYimpl(jMo1627localPositionOfR5De75A4))));
    }

    private final void replaceRect(Rect rect) {
        pqa<Rect> pqaVarCurrentRects = currentRects();
        Rect rect2 = this.Y;
        if (rect2 != null) {
            pqaVarCurrentRects.remove(rect2);
        }
        if (rect != null && !rect.isEmpty()) {
            pqaVarCurrentRects.add(rect);
        }
        updateRects(pqaVarCurrentRects);
        this.Y = rect;
    }

    @dza
    public final View a() {
        return yw3.requireView(this);
    }

    @dza
    public abstract pqa<Rect> currentRects();

    @k1b
    public gm6<ri8, ocd> getRect() {
        return this.X;
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        super.onDetach();
        replaceRect(null);
    }

    @Override // defpackage.cv6
    public void onGloballyPositioned(@dza ri8 ri8Var) {
        Rect rectCalcBounds;
        if (getRect() == null) {
            ocd ocdVarBoundsInRoot = si8.boundsInRoot(ri8Var);
            rectCalcBounds = new Rect(fq9.roundToInt(ocdVarBoundsInRoot.getLeft()), fq9.roundToInt(ocdVarBoundsInRoot.getTop()), fq9.roundToInt(ocdVarBoundsInRoot.getRight()), fq9.roundToInt(ocdVarBoundsInRoot.getBottom()));
        } else {
            gm6<ri8, ocd> rect = getRect();
            t08.checkNotNull(rect);
            rectCalcBounds = calcBounds(ri8Var, rect.invoke(ri8Var));
        }
        replaceRect(rectCalcBounds);
    }

    public void setRect(@k1b gm6<? super ri8, ocd> gm6Var) {
        this.X = gm6Var;
    }

    public abstract void updateRects(@dza pqa<Rect> pqaVar);
}
