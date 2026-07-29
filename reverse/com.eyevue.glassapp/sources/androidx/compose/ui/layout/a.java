package androidx.compose.ui.layout;

import defpackage.cg4;
import defpackage.ddf;
import defpackage.dza;
import defpackage.edf;
import defpackage.gm6;
import defpackage.hud;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.o40;
import defpackage.ocd;
import defpackage.op7;
import defpackage.p40;
import defpackage.p9f;
import defpackage.pm;
import defpackage.ti8;
import defpackage.u1h;
import defpackage.y6d;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/ApproachIntrinsicsMeasureScope\n+ 2 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,426:1\n341#2:427\n342#2:433\n345#2:435\n42#3,5:428\n48#3:434\n*S KotlinDebug\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/ApproachIntrinsicsMeasureScope\n*L\n409#1:427\n409#1:433\n409#1:435\n409#1:428,5\n409#1:434\n*E\n"})
public final class a implements p40, o40 {
    public static final int c = 0;

    @dza
    public final ti8 a;
    public final /* synthetic */ o40 b;

    /* JADX INFO: renamed from: androidx.compose.ui.layout.a$a, reason: collision with other inner class name */
    public static final class C0102a implements jy9 {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ Map<pm, Integer> c;
        public final /* synthetic */ gm6<hud, u1h> d;

        /* JADX WARN: Multi-variable type inference failed */
        public C0102a(int i, int i2, Map<pm, Integer> map, gm6<? super hud, u1h> gm6Var) {
            this.a = i;
            this.b = i2;
            this.c = map;
            this.d = gm6Var;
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
        @k1b
        public gm6<hud, u1h> getRulers() {
            return this.d;
        }

        @Override // defpackage.jy9
        public int getWidth() {
            return this.a;
        }

        @Override // defpackage.jy9
        public void placeChildren() {
        }
    }

    public a(@dza o40 o40Var, @dza ti8 ti8Var) {
        this.a = ti8Var;
        this.b = o40Var;
    }

    @Override // defpackage.cz3
    public float getDensity() {
        return this.b.getDensity();
    }

    @Override // defpackage.ld6
    public float getFontScale() {
        return this.b.getFontScale();
    }

    @Override // defpackage.n08
    @dza
    public ti8 getLayoutDirection() {
        return this.a;
    }

    @Override // defpackage.o40
    /* JADX INFO: renamed from: getLookaheadConstraints-msEJaDk, reason: not valid java name */
    public long mo639getLookaheadConstraintsmsEJaDk() {
        return this.b.mo639getLookaheadConstraintsmsEJaDk();
    }

    @Override // defpackage.o40
    /* JADX INFO: renamed from: getLookaheadSize-YbymL2g, reason: not valid java name */
    public long mo640getLookaheadSizeYbymL2g() {
        return this.b.mo640getLookaheadSizeYbymL2g();
    }

    @Override // defpackage.n08
    public boolean isLookingAhead() {
        return this.b.isLookingAhead();
    }

    @Override // androidx.compose.ui.layout.n
    @dza
    public jy9 layout(int i, int i2, @dza Map<pm, Integer> map, @k1b gm6<? super hud, u1h> gm6Var, @dza gm6<? super t.a, u1h> gm6Var2) {
        boolean z = false;
        int iCoerceAtLeast = y6d.coerceAtLeast(i, 0);
        int iCoerceAtLeast2 = y6d.coerceAtLeast(i2, 0);
        if ((iCoerceAtLeast & (-16777216)) == 0 && ((-16777216) & iCoerceAtLeast2) == 0) {
            z = true;
        }
        if (!z) {
            op7.throwIllegalStateException("Size(" + iCoerceAtLeast + " x " + iCoerceAtLeast2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new C0102a(iCoerceAtLeast, iCoerceAtLeast2, map, gm6Var);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
    public int mo641roundToPxR2X_6o(long j) {
        return this.b.mo641roundToPxR2X_6o(j);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
    public int mo642roundToPx0680j_4(float f) {
        return this.b.mo642roundToPx0680j_4(f);
    }

    @Override // defpackage.ld6
    @edf
    /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
    public float mo643toDpGaN1DYA(long j) {
        return this.b.mo643toDpGaN1DYA(j);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
    public float mo644toDpu2uoSUM(float f) {
        return this.b.mo644toDpu2uoSUM(f);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
    public long mo646toDpSizekrfVVM(long j) {
        return this.b.mo646toDpSizekrfVVM(j);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
    public float mo647toPxR2X_6o(long j) {
        return this.b.mo647toPxR2X_6o(j);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
    public float mo648toPx0680j_4(float f) {
        return this.b.mo648toPx0680j_4(f);
    }

    @Override // defpackage.cz3
    @dza
    @edf
    public ocd toRect(@dza cg4 cg4Var) {
        return this.b.toRect(cg4Var);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
    public long mo649toSizeXkaWNTQ(long j) {
        return this.b.mo649toSizeXkaWNTQ(j);
    }

    @Override // defpackage.ld6
    @edf
    /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
    public long mo650toSp0xMU5do(float f) {
        return this.b.mo650toSp0xMU5do(f);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
    public long mo651toSpkPz2Gy4(float f) {
        return this.b.mo651toSpkPz2Gy4(f);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
    public float mo645toDpu2uoSUM(int i) {
        return this.b.mo645toDpu2uoSUM(i);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
    public long mo652toSpkPz2Gy4(int i) {
        return this.b.mo652toSpkPz2Gy4(i);
    }
}
