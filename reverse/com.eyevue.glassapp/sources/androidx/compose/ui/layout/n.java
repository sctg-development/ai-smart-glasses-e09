package androidx.compose.ui.layout;

import defpackage.b99;
import defpackage.cg4;
import defpackage.dza;
import defpackage.edf;
import defpackage.gm6;
import defpackage.hud;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.ky9;
import defpackage.n08;
import defpackage.ocd;
import defpackage.op7;
import defpackage.p9f;
import defpackage.pg9;
import defpackage.pm;
import defpackage.u1h;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nMeasureScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasureScope.kt\nandroidx/compose/ui/layout/MeasureScope\n+ 2 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,134:1\n341#2:135\n342#2:141\n345#2:143\n42#3,5:136\n48#3:142\n*S KotlinDebug\n*F\n+ 1 MeasureScope.kt\nandroidx/compose/ui/layout/MeasureScope\n*L\n79#1:135\n79#1:141\n79#1:143\n79#1:136,5\n79#1:142\n*E\n"})
@ky9
public interface n extends n08 {

    public static final class a {
        @Deprecated
        public static boolean isLookingAhead(@dza n nVar) {
            return n.super.isLookingAhead();
        }

        @dza
        @Deprecated
        public static jy9 layout(@dza n nVar, int i, int i2, @dza Map<pm, Integer> map, @dza gm6<? super t.a, u1h> gm6Var) {
            return n.super.layout(i, i2, map, gm6Var);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m669roundToPxR2X_6o(@dza n nVar, long j) {
            return n.super.mo641roundToPxR2X_6o(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m670roundToPx0680j_4(@dza n nVar, float f) {
            return n.super.mo642roundToPx0680j_4(f);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m671toDpGaN1DYA(@dza n nVar, long j) {
            return n.super.mo643toDpGaN1DYA(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m672toDpu2uoSUM(@dza n nVar, float f) {
            return n.super.mo644toDpu2uoSUM(f);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m674toDpSizekrfVVM(@dza n nVar, long j) {
            return n.super.mo646toDpSizekrfVVM(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m675toPxR2X_6o(@dza n nVar, long j) {
            return n.super.mo647toPxR2X_6o(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m676toPx0680j_4(@dza n nVar, float f) {
            return n.super.mo648toPx0680j_4(f);
        }

        @dza
        @edf
        @Deprecated
        public static ocd toRect(@dza n nVar, @dza cg4 cg4Var) {
            return n.super.toRect(cg4Var);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m677toSizeXkaWNTQ(@dza n nVar, long j) {
            return n.super.mo649toSizeXkaWNTQ(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m678toSp0xMU5do(@dza n nVar, float f) {
            return n.super.mo650toSp0xMU5do(f);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m679toSpkPz2Gy4(@dza n nVar, float f) {
            return n.super.mo651toSpkPz2Gy4(f);
        }

        @dza
        @Deprecated
        public static jy9 layout(@dza n nVar, int i, int i2, @dza Map<pm, Integer> map, @k1b gm6<? super hud, u1h> gm6Var, @dza gm6<? super t.a, u1h> gm6Var2) {
            return n.super.layout(i, i2, map, gm6Var, gm6Var2);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m673toDpu2uoSUM(@dza n nVar, int i) {
            return n.super.mo645toDpu2uoSUM(i);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m680toSpkPz2Gy4(@dza n nVar, int i) {
            return n.super.mo652toSpkPz2Gy4(i);
        }
    }

    public static final class b implements jy9 {
        public final int a;
        public final int b;

        @dza
        public final Map<pm, Integer> c;

        @k1b
        public final gm6<hud, u1h> d;
        public final /* synthetic */ int e;
        public final /* synthetic */ n f;
        public final /* synthetic */ gm6<t.a, u1h> g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(int i, int i2, Map<pm, Integer> map, gm6<? super hud, u1h> gm6Var, n nVar, gm6<? super t.a, u1h> gm6Var2) {
            this.e = i;
            this.f = nVar;
            this.g = gm6Var2;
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
            n nVar = this.f;
            if (nVar instanceof b99) {
                this.g.invoke(((b99) nVar).getPlacementScope());
            } else {
                this.g.invoke(new w(this.e, this.f.getLayoutDirection()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ jy9 layout$default(n nVar, int i, int i2, Map map, gm6 gm6Var, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i3 & 4) != 0) {
            map = pg9.emptyMap();
        }
        return nVar.layout(i, i2, map, gm6Var);
    }

    @dza
    default jy9 layout(int i, int i2, @dza Map<pm, Integer> map, @dza gm6<? super t.a, u1h> gm6Var) {
        return layout(i, i2, map, null, gm6Var);
    }

    @dza
    default jy9 layout(int i, int i2, @dza Map<pm, Integer> map, @k1b gm6<? super hud, u1h> gm6Var, @dza gm6<? super t.a, u1h> gm6Var2) {
        if (!((i & (-16777216)) == 0 && ((-16777216) & i2) == 0)) {
            op7.throwIllegalStateException("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new b(i, i2, map, gm6Var, this, gm6Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ jy9 layout$default(n nVar, int i, int i2, Map map, gm6 gm6Var, gm6 gm6Var2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i3 & 4) != 0) {
            map = pg9.emptyMap();
        }
        Map map2 = map;
        if ((i3 & 8) != 0) {
            gm6Var = null;
        }
        return nVar.layout(i, i2, map2, gm6Var, gm6Var2);
    }
}
