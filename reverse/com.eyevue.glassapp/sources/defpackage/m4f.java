package defpackage;

import androidx.compose.animation.j;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.c;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SkipToLookaheadNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1337:1\n81#2:1338\n107#2,2:1339\n81#2:1341\n107#2,2:1342\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SkipToLookaheadNode\n*L\n1209#1:1338\n1209#1:1339,2\n1212#1:1341\n1212#1:1342,2\n*E\n"})
public final class m4f extends e.d implements jj8 {

    @k1b
    public ku2 X;

    @dza
    public final jqa Y;

    @dza
    public final jqa Z;

    @p9f({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SkipToLookaheadNode$measure$1\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffset\n*L\n1#1,1337:1\n57#2,4:1338\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SkipToLookaheadNode$measure$1\n*L\n1239#1:1338,4\n*E\n"})
    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t b;
        public final /* synthetic */ long c;
        public final /* synthetic */ long d;
        public final /* synthetic */ n e;

        /* JADX INFO: renamed from: m4f$a$a, reason: collision with other inner class name */
        public static final class C0530a extends ah8 implements gm6<c, u1h> {
            public final /* synthetic */ long a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0530a(long j) {
                super(1);
                this.a = j;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(c cVar) {
                invoke2(cVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza c cVar) {
                cVar.setScaleX(a4e.m23getScaleXimpl(this.a));
                cVar.setScaleY(a4e.m24getScaleYimpl(this.a));
                cVar.mo585setTransformOrigin__ExYCQ(hng.TransformOrigin(0.0f, 0.0f));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(t tVar, long j, long j2, n nVar) {
            super(1);
            this.b = tVar;
            this.c = j;
            this.d = j2;
            this.e = nVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            j scaleToBounds = m4f.this.getScaleToBounds();
            if (!m4f.this.isEnabled().invoke().booleanValue() || scaleToBounds == null) {
                t.a.place$default(aVar, this.b, 0, 0, 0.0f, 4, null);
                return;
            }
            long jScaleFactor = (xu7.m5248getWidthimpl(this.c) == 0 || xu7.m5247getHeightimpl(this.c) == 0) ? b4e.ScaleFactor(1.0f, 1.0f) : scaleToBounds.getContentScale().mo1085computeScaleFactorH7hwNQA(yu7.m5556toSizeozmzZPI(this.c), yu7.m5556toSizeozmzZPI(this.d));
            long jMo2526alignKFBX0sM = scaleToBounds.getAlignment().mo2526alignKFBX0sM(yu7.IntSize(fq9.roundToInt(xu7.m5248getWidthimpl(this.c) * a4e.m23getScaleXimpl(jScaleFactor)), fq9.roundToInt(xu7.m5247getHeightimpl(this.c) * a4e.m24getScaleYimpl(jScaleFactor))), this.d, this.e.getLayoutDirection());
            t.a.placeWithLayer$default(aVar, this.b, gu7.m2079getXimpl(jMo2526alignKFBX0sM), gu7.m2080getYimpl(jMo2526alignKFBX0sM), 0.0f, new C0530a(jScaleFactor), 4, (Object) null);
        }
    }

    public m4f(@k1b j jVar, @dza dm6<Boolean> dm6Var) {
        this.Y = o7f.mutableStateOf$default(jVar, null, 2, null);
        this.Z = o7f.mutableStateOf$default(dm6Var, null, 2, null);
    }

    @k1b
    /* JADX INFO: renamed from: getLookaheadConstraints-DWUhwKw, reason: not valid java name */
    public final ku2 m3219getLookaheadConstraintsDWUhwKw() {
        return this.X;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    public final j getScaleToBounds() {
        return (j) this.Y.getValue();
    }

    @dza
    public final dm6<Boolean> isEnabled() {
        return (dm6) this.Z.getValue();
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        if (nVar.isLookingAhead()) {
            this.X = ku2.m2950boximpl(j);
        }
        ku2 ku2Var = this.X;
        t08.checkNotNull(ku2Var);
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(ku2Var.m2968unboximpl());
        long jIntSize = yu7.IntSize(tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight());
        long jM3480constrain4WqzIAM = nu2.m3480constrain4WqzIAM(j, jIntSize);
        return n.layout$default(nVar, xu7.m5248getWidthimpl(jM3480constrain4WqzIAM), xu7.m5247getHeightimpl(jM3480constrain4WqzIAM), null, new a(tVarMo1911measureBRTryo0, jIntSize, jM3480constrain4WqzIAM, nVar), 4, null);
    }

    public final void setEnabled(@dza dm6<Boolean> dm6Var) {
        this.Z.setValue(dm6Var);
    }

    /* JADX INFO: renamed from: setLookaheadConstraints-_Sx5XlM, reason: not valid java name */
    public final void m3220setLookaheadConstraints_Sx5XlM(@k1b ku2 ku2Var) {
        this.X = ku2Var;
    }

    public final void setScaleToBounds(@k1b j jVar) {
        this.Y.setValue(jVar);
    }
}
