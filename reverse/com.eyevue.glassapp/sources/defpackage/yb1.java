package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nBringIntoViewRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewRequester.kt\nandroidx/compose/foundation/relocation/BringIntoViewRequesterNode\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,179:1\n728#2,2:180\n735#2,2:182\n*S KotlinDebug\n*F\n+ 1 BringIntoViewRequester.kt\nandroidx/compose/foundation/relocation/BringIntoViewRequesterNode\n*L\n164#1:180,2\n171#1:182,2\n*E\n"})
@u55
public final class yb1 extends e.d {
    public static final int Z = 8;

    @dza
    public vb1 X;
    public final boolean Y;

    public yb1(@dza vb1 vb1Var) {
        this.X = vb1Var;
    }

    private final void disposeRequester() {
        vb1 vb1Var = this.X;
        if (vb1Var instanceof wb1) {
            t08.checkNotNull(vb1Var, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            ((wb1) vb1Var).getModifiers().remove(this);
        }
    }

    @Override // androidx.compose.ui.e.d
    public boolean getShouldAutoInvalidate() {
        return this.Y;
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        updateRequester(this.X);
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        disposeRequester();
    }

    public final void updateRequester(@dza vb1 vb1Var) {
        disposeRequester();
        if (vb1Var instanceof wb1) {
            ((wb1) vb1Var).getModifiers().add(this);
        }
        this.X = vb1Var;
    }
}
