package androidx.compose.animation;

import androidx.compose.animation.f;
import defpackage.ah8;
import defpackage.bff;
import defpackage.bv4;
import defpackage.dl5;
import defpackage.dm6;
import defpackage.dza;
import defpackage.edf;
import defpackage.gm6;
import defpackage.gu1;
import defpackage.gu7;
import defpackage.hng;
import defpackage.hog;
import defpackage.hu7;
import defpackage.hx6;
import defpackage.ibh;
import defpackage.ixa;
import defpackage.jm2;
import defpackage.jqa;
import defpackage.k15;
import defpackage.k1b;
import defpackage.kog;
import defpackage.lkh;
import defpackage.log;
import defpackage.mog;
import defpackage.nd5;
import defpackage.ns5;
import defpackage.ny;
import defpackage.o4f;
import defpackage.o7f;
import defpackage.og9;
import defpackage.om;
import defpackage.oog;
import defpackage.p9f;
import defpackage.pcf;
import defpackage.qm2;
import defpackage.rk2;
import defpackage.rtg;
import defpackage.sy;
import defpackage.t08;
import defpackage.ty;
import defpackage.u1h;
import defpackage.wr1;
import defpackage.wtg;
import defpackage.xu7;
import defpackage.yu4;
import defpackage.yu7;
import defpackage.z3e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1272:1\n1223#2,6:1273\n1223#2,6:1279\n1223#2,6:1285\n1223#2,6:1291\n1223#2,6:1297\n1223#2,6:1303\n1223#2,6:1309\n1223#2,6:1315\n1223#2,6:1321\n81#3:1327\n107#3,2:1328\n81#3:1330\n107#3,2:1331\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt\n*L\n879#1:1273,6\n884#1:1279,6\n890#1:1285,6\n899#1:1291,6\n916#1:1297,6\n936#1:1303,6\n969#1:1309,6\n975#1:1315,6\n986#1:1321,6\n916#1:1327\n916#1:1328,2\n936#1:1330\n936#1:1331,2\n*E\n"})
public final class f {

    @dza
    public static final wtg<androidx.compose.ui.graphics.f, ty> a = ibh.TwoWayConverter(a.a, b.a);

    @dza
    public static final pcf<Float> b = ny.spring$default(0.0f, 400.0f, null, 5, null);

    @dza
    public static final pcf<gu7> c = ny.spring$default(0.0f, 400.0f, gu7.m2070boximpl(lkh.getVisibilityThreshold(gu7.b)), 1, null);

    @dza
    public static final pcf<xu7> d = ny.spring$default(0.0f, 400.0f, xu7.m5240boximpl(lkh.getVisibilityThreshold(xu7.b)), 1, null);

    public static final class a extends ah8 implements gm6<androidx.compose.ui.graphics.f, ty> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ ty invoke(androidx.compose.ui.graphics.f fVar) {
            return m221invoke__ExYCQ(fVar.m626unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-__ExYCQ, reason: not valid java name */
        public final ty m221invoke__ExYCQ(long j) {
            return new ty(androidx.compose.ui.graphics.f.m622getPivotFractionXimpl(j), androidx.compose.ui.graphics.f.m623getPivotFractionYimpl(j));
        }
    }

    public static final class a0 extends ah8 implements gm6<xu7, gu7> {
        public final /* synthetic */ gm6<Integer, Integer> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a0(gm6<? super Integer, Integer> gm6Var) {
            super(1);
            this.a = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ gu7 invoke(xu7 xu7Var) {
            return gu7.m2070boximpl(m222invokemHKZG7I(xu7Var.m5252unboximpl()));
        }

        /* JADX INFO: renamed from: invoke-mHKZG7I, reason: not valid java name */
        public final long m222invokemHKZG7I(long j) {
            return hu7.IntOffset(this.a.invoke(Integer.valueOf(xu7.m5248getWidthimpl(j))).intValue(), 0);
        }
    }

    public static final class b extends ah8 implements gm6<ty, androidx.compose.ui.graphics.f> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ androidx.compose.ui.graphics.f invoke(ty tyVar) {
            return androidx.compose.ui.graphics.f.m614boximpl(m223invokeLIALnN8(tyVar));
        }

        /* JADX INFO: renamed from: invoke-LIALnN8, reason: not valid java name */
        public final long m223invokeLIALnN8(@dza ty tyVar) {
            return hng.TransformOrigin(tyVar.getV1(), tyVar.getV2());
        }
    }

    public static final class b0 extends ah8 implements gm6<Integer, Integer> {
        public static final b0 a = new b0();

        public b0() {
            super(1);
        }

        @dza
        public final Integer invoke(int i) {
            return Integer.valueOf((-i) / 2);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    public static final class c extends ah8 implements gm6<hog.b<yu4>, dl5<Float>> {
        public final /* synthetic */ androidx.compose.animation.g a;
        public final /* synthetic */ androidx.compose.animation.h b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(androidx.compose.animation.g gVar, androidx.compose.animation.h hVar) {
            super(1);
            this.a = gVar;
            this.b = hVar;
        }

        @Override // defpackage.gm6
        @dza
        public final dl5<Float> invoke(@dza hog.b<yu4> bVar) {
            dl5<Float> animationSpec;
            dl5<Float> animationSpec2;
            yu4 yu4Var = yu4.PreEnter;
            yu4 yu4Var2 = yu4.Visible;
            if (bVar.isTransitioningTo(yu4Var, yu4Var2)) {
                nd5 fade = this.a.getData$animation_release().getFade();
                return (fade == null || (animationSpec2 = fade.getAnimationSpec()) == null) ? f.b : animationSpec2;
            }
            if (!bVar.isTransitioningTo(yu4Var2, yu4.PostExit)) {
                return f.b;
            }
            nd5 fade2 = this.b.getData$animation_release().getFade();
            return (fade2 == null || (animationSpec = fade2.getAnimationSpec()) == null) ? f.b : animationSpec;
        }
    }

    public static final class c0 extends ah8 implements gm6<xu7, gu7> {
        public final /* synthetic */ gm6<Integer, Integer> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c0(gm6<? super Integer, Integer> gm6Var) {
            super(1);
            this.a = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ gu7 invoke(xu7 xu7Var) {
            return gu7.m2070boximpl(m224invokemHKZG7I(xu7Var.m5252unboximpl()));
        }

        /* JADX INFO: renamed from: invoke-mHKZG7I, reason: not valid java name */
        public final long m224invokemHKZG7I(long j) {
            return hu7.IntOffset(0, this.a.invoke(Integer.valueOf(xu7.m5247getHeightimpl(j))).intValue());
        }
    }

    public static final class d extends ah8 implements gm6<yu4, Float> {
        public final /* synthetic */ androidx.compose.animation.g a;
        public final /* synthetic */ androidx.compose.animation.h b;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[yu4.values().length];
                try {
                    iArr[yu4.Visible.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[yu4.PreEnter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[yu4.PostExit.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(androidx.compose.animation.g gVar, androidx.compose.animation.h hVar) {
            super(1);
            this.a = gVar;
            this.b = hVar;
        }

        @Override // defpackage.gm6
        @dza
        public final Float invoke(@dza yu4 yu4Var) {
            int i = a.a[yu4Var.ordinal()];
            float alpha = 1.0f;
            if (i != 1) {
                if (i == 2) {
                    nd5 fade = this.a.getData$animation_release().getFade();
                    if (fade != null) {
                        alpha = fade.getAlpha();
                    }
                } else {
                    if (i != 3) {
                        throw new ixa();
                    }
                    nd5 fade2 = this.b.getData$animation_release().getFade();
                    if (fade2 != null) {
                        alpha = fade2.getAlpha();
                    }
                }
            }
            return Float.valueOf(alpha);
        }
    }

    public static final class e extends ah8 implements gm6<androidx.compose.ui.graphics.c, u1h> {
        public final /* synthetic */ bff<Float> a;
        public final /* synthetic */ bff<Float> b;
        public final /* synthetic */ bff<androidx.compose.ui.graphics.f> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(bff<Float> bffVar, bff<Float> bffVar2, bff<androidx.compose.ui.graphics.f> bffVar3) {
            super(1);
            this.a = bffVar;
            this.b = bffVar2;
            this.c = bffVar3;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.graphics.c cVar) {
            invoke2(cVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza androidx.compose.ui.graphics.c cVar) {
            bff<Float> bffVar = this.a;
            cVar.setAlpha(bffVar != null ? bffVar.getValue().floatValue() : 1.0f);
            bff<Float> bffVar2 = this.b;
            cVar.setScaleX(bffVar2 != null ? bffVar2.getValue().floatValue() : 1.0f);
            bff<Float> bffVar3 = this.b;
            cVar.setScaleY(bffVar3 != null ? bffVar3.getValue().floatValue() : 1.0f);
            bff<androidx.compose.ui.graphics.f> bffVar4 = this.c;
            cVar.mo585setTransformOrigin__ExYCQ(bffVar4 != null ? bffVar4.getValue().m626unboximpl() : androidx.compose.ui.graphics.f.b.m627getCenterSzJe1aQ());
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.f$f, reason: collision with other inner class name */
    public static final class C0033f extends ah8 implements gm6<hog.b<yu4>, dl5<Float>> {
        public final /* synthetic */ androidx.compose.animation.g a;
        public final /* synthetic */ androidx.compose.animation.h b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0033f(androidx.compose.animation.g gVar, androidx.compose.animation.h hVar) {
            super(1);
            this.a = gVar;
            this.b = hVar;
        }

        @Override // defpackage.gm6
        @dza
        public final dl5<Float> invoke(@dza hog.b<yu4> bVar) {
            dl5<Float> animationSpec;
            dl5<Float> animationSpec2;
            yu4 yu4Var = yu4.PreEnter;
            yu4 yu4Var2 = yu4.Visible;
            if (bVar.isTransitioningTo(yu4Var, yu4Var2)) {
                z3e scale = this.a.getData$animation_release().getScale();
                return (scale == null || (animationSpec2 = scale.getAnimationSpec()) == null) ? f.b : animationSpec2;
            }
            if (!bVar.isTransitioningTo(yu4Var2, yu4.PostExit)) {
                return f.b;
            }
            z3e scale2 = this.b.getData$animation_release().getScale();
            return (scale2 == null || (animationSpec = scale2.getAnimationSpec()) == null) ? f.b : animationSpec;
        }
    }

    public static final class g extends ah8 implements gm6<yu4, Float> {
        public final /* synthetic */ androidx.compose.animation.g a;
        public final /* synthetic */ androidx.compose.animation.h b;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[yu4.values().length];
                try {
                    iArr[yu4.Visible.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[yu4.PreEnter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[yu4.PostExit.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(androidx.compose.animation.g gVar, androidx.compose.animation.h hVar) {
            super(1);
            this.a = gVar;
            this.b = hVar;
        }

        @Override // defpackage.gm6
        @dza
        public final Float invoke(@dza yu4 yu4Var) {
            int i = a.a[yu4Var.ordinal()];
            float scale = 1.0f;
            if (i != 1) {
                if (i == 2) {
                    z3e scale2 = this.a.getData$animation_release().getScale();
                    if (scale2 != null) {
                        scale = scale2.getScale();
                    }
                } else {
                    if (i != 3) {
                        throw new ixa();
                    }
                    z3e scale3 = this.b.getData$animation_release().getScale();
                    if (scale3 != null) {
                        scale = scale3.getScale();
                    }
                }
            }
            return Float.valueOf(scale);
        }
    }

    public static final class h extends ah8 implements gm6<hog.b<yu4>, dl5<androidx.compose.ui.graphics.f>> {
        public static final h a = new h();

        public h() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final dl5<androidx.compose.ui.graphics.f> invoke(@dza hog.b<yu4> bVar) {
            return ny.spring$default(0.0f, 0.0f, null, 7, null);
        }
    }

    public static final class i extends ah8 implements gm6<yu4, androidx.compose.ui.graphics.f> {
        public final /* synthetic */ androidx.compose.ui.graphics.f a;
        public final /* synthetic */ androidx.compose.animation.g b;
        public final /* synthetic */ androidx.compose.animation.h c;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[yu4.values().length];
                try {
                    iArr[yu4.Visible.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[yu4.PreEnter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[yu4.PostExit.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(androidx.compose.ui.graphics.f fVar, androidx.compose.animation.g gVar, androidx.compose.animation.h hVar) {
            super(1);
            this.a = fVar;
            this.b = gVar;
            this.c = hVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ androidx.compose.ui.graphics.f invoke(yu4 yu4Var) {
            return androidx.compose.ui.graphics.f.m614boximpl(m225invokeLIALnN8(yu4Var));
        }

        /* JADX INFO: renamed from: invoke-LIALnN8, reason: not valid java name */
        public final long m225invokeLIALnN8(@dza yu4 yu4Var) {
            androidx.compose.ui.graphics.f fVarM614boximpl;
            int i = a.a[yu4Var.ordinal()];
            if (i != 1) {
                fVarM614boximpl = null;
                if (i == 2) {
                    z3e scale = this.b.getData$animation_release().getScale();
                    if (scale != null || (scale = this.c.getData$animation_release().getScale()) != null) {
                        fVarM614boximpl = androidx.compose.ui.graphics.f.m614boximpl(scale.m5580getTransformOriginSzJe1aQ());
                    }
                } else {
                    if (i != 3) {
                        throw new ixa();
                    }
                    z3e scale2 = this.c.getData$animation_release().getScale();
                    if (scale2 != null || (scale2 = this.b.getData$animation_release().getScale()) != null) {
                        fVarM614boximpl = androidx.compose.ui.graphics.f.m614boximpl(scale2.m5580getTransformOriginSzJe1aQ());
                    }
                }
            } else {
                fVarM614boximpl = this.a;
            }
            return fVarM614boximpl != null ? fVarM614boximpl.m626unboximpl() : androidx.compose.ui.graphics.f.b.m627getCenterSzJe1aQ();
        }
    }

    public static final class j extends ah8 implements dm6<Boolean> {
        public static final j a = new j();

        public j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    public static final class k extends ah8 implements gm6<androidx.compose.ui.graphics.c, u1h> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ dm6<Boolean> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z, dm6<Boolean> dm6Var) {
            super(1);
            this.a = z;
            this.b = dm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.graphics.c cVar) {
            invoke2(cVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza androidx.compose.ui.graphics.c cVar) {
            cVar.setClip(!this.a && this.b.invoke().booleanValue());
        }
    }

    public static final class l extends ah8 implements gm6<Integer, Integer> {
        public static final l a = new l();

        public l() {
            super(1);
        }

        @dza
        public final Integer invoke(int i) {
            return 0;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    public static final class m extends ah8 implements gm6<xu7, xu7> {
        public final /* synthetic */ gm6<Integer, Integer> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(gm6<? super Integer, Integer> gm6Var) {
            super(1);
            this.a = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ xu7 invoke(xu7 xu7Var) {
            return xu7.m5240boximpl(m226invokemzRDjE0(xu7Var.m5252unboximpl()));
        }

        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
        public final long m226invokemzRDjE0(long j) {
            return yu7.IntSize(this.a.invoke(Integer.valueOf(xu7.m5248getWidthimpl(j))).intValue(), xu7.m5247getHeightimpl(j));
        }
    }

    public static final class n extends ah8 implements gm6<xu7, xu7> {
        public static final n a = new n();

        public n() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ xu7 invoke(xu7 xu7Var) {
            return xu7.m5240boximpl(m227invokemzRDjE0(xu7Var.m5252unboximpl()));
        }

        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
        public final long m227invokemzRDjE0(long j) {
            return yu7.IntSize(0, 0);
        }
    }

    public static final class o extends ah8 implements gm6<Integer, Integer> {
        public static final o a = new o();

        public o() {
            super(1);
        }

        @dza
        public final Integer invoke(int i) {
            return 0;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    public static final class p extends ah8 implements gm6<xu7, xu7> {
        public final /* synthetic */ gm6<Integer, Integer> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(gm6<? super Integer, Integer> gm6Var) {
            super(1);
            this.a = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ xu7 invoke(xu7 xu7Var) {
            return xu7.m5240boximpl(m228invokemzRDjE0(xu7Var.m5252unboximpl()));
        }

        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
        public final long m228invokemzRDjE0(long j) {
            return yu7.IntSize(xu7.m5248getWidthimpl(j), this.a.invoke(Integer.valueOf(xu7.m5247getHeightimpl(j))).intValue());
        }
    }

    public static final class q extends ah8 implements gm6<Integer, Integer> {
        public static final q a = new q();

        public q() {
            super(1);
        }

        @dza
        public final Integer invoke(int i) {
            return 0;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    public static final class r extends ah8 implements gm6<xu7, xu7> {
        public final /* synthetic */ gm6<Integer, Integer> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(gm6<? super Integer, Integer> gm6Var) {
            super(1);
            this.a = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ xu7 invoke(xu7 xu7Var) {
            return xu7.m5240boximpl(m229invokemzRDjE0(xu7Var.m5252unboximpl()));
        }

        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
        public final long m229invokemzRDjE0(long j) {
            return yu7.IntSize(this.a.invoke(Integer.valueOf(xu7.m5248getWidthimpl(j))).intValue(), xu7.m5247getHeightimpl(j));
        }
    }

    public static final class s extends ah8 implements gm6<xu7, xu7> {
        public static final s a = new s();

        public s() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ xu7 invoke(xu7 xu7Var) {
            return xu7.m5240boximpl(m230invokemzRDjE0(xu7Var.m5252unboximpl()));
        }

        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
        public final long m230invokemzRDjE0(long j) {
            return yu7.IntSize(0, 0);
        }
    }

    public static final class t extends ah8 implements gm6<Integer, Integer> {
        public static final t a = new t();

        public t() {
            super(1);
        }

        @dza
        public final Integer invoke(int i) {
            return 0;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    public static final class u extends ah8 implements gm6<xu7, xu7> {
        public final /* synthetic */ gm6<Integer, Integer> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public u(gm6<? super Integer, Integer> gm6Var) {
            super(1);
            this.a = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ xu7 invoke(xu7 xu7Var) {
            return xu7.m5240boximpl(m231invokemzRDjE0(xu7Var.m5252unboximpl()));
        }

        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
        public final long m231invokemzRDjE0(long j) {
            return yu7.IntSize(xu7.m5248getWidthimpl(j), this.a.invoke(Integer.valueOf(xu7.m5247getHeightimpl(j))).intValue());
        }
    }

    public static final class v extends ah8 implements gm6<Integer, Integer> {
        public static final v a = new v();

        public v() {
            super(1);
        }

        @dza
        public final Integer invoke(int i) {
            return Integer.valueOf((-i) / 2);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    public static final class w extends ah8 implements gm6<xu7, gu7> {
        public final /* synthetic */ gm6<Integer, Integer> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public w(gm6<? super Integer, Integer> gm6Var) {
            super(1);
            this.a = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ gu7 invoke(xu7 xu7Var) {
            return gu7.m2070boximpl(m232invokemHKZG7I(xu7Var.m5252unboximpl()));
        }

        /* JADX INFO: renamed from: invoke-mHKZG7I, reason: not valid java name */
        public final long m232invokemHKZG7I(long j) {
            return hu7.IntOffset(this.a.invoke(Integer.valueOf(xu7.m5248getWidthimpl(j))).intValue(), 0);
        }
    }

    public static final class x extends ah8 implements gm6<Integer, Integer> {
        public static final x a = new x();

        public x() {
            super(1);
        }

        @dza
        public final Integer invoke(int i) {
            return Integer.valueOf((-i) / 2);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    public static final class y extends ah8 implements gm6<xu7, gu7> {
        public final /* synthetic */ gm6<Integer, Integer> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public y(gm6<? super Integer, Integer> gm6Var) {
            super(1);
            this.a = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ gu7 invoke(xu7 xu7Var) {
            return gu7.m2070boximpl(m233invokemHKZG7I(xu7Var.m5252unboximpl()));
        }

        /* JADX INFO: renamed from: invoke-mHKZG7I, reason: not valid java name */
        public final long m233invokemHKZG7I(long j) {
            return hu7.IntOffset(0, this.a.invoke(Integer.valueOf(xu7.m5247getHeightimpl(j))).intValue());
        }
    }

    public static final class z extends ah8 implements gm6<Integer, Integer> {
        public static final z a = new z();

        public z() {
            super(1);
        }

        @dza
        public final Integer invoke(int i) {
            return Integer.valueOf((-i) / 2);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0122  */
    /* JADX WARN: Code duplicated, block: B:53:0x013d  */
    @rk2
    private static final hx6 createGraphicsLayerBlock(final hog<yu4> hogVar, final androidx.compose.animation.g gVar, final androidx.compose.animation.h hVar, String str, jm2 jm2Var, int i2) {
        final hog.a aVar;
        final hog.a aVar2;
        boolean z2;
        boolean z3;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(642253525, i2, -1, "androidx.compose.animation.createGraphicsLayerBlock (EnterExitTransition.kt:958)");
        }
        boolean z4 = true;
        boolean z5 = (gVar.getData$animation_release().getFade() == null && hVar.getData$animation_release().getFade() == null) ? false : true;
        boolean z6 = (gVar.getData$animation_release().getScale() == null && hVar.getData$animation_release().getScale() == null) ? false : true;
        hog.a aVarCreateDeferredAnimation = null;
        if (z5) {
            jm2Var.startReplaceGroup(-675389204);
            wtg<Float, sy> vectorConverter = ibh.getVectorConverter(ns5.a);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = str + " alpha";
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            hog.a aVarCreateDeferredAnimation2 = oog.createDeferredAnimation(hogVar, vectorConverter, (String) objRememberedValue, jm2Var, (i2 & 14) | 384, 0);
            jm2Var.endReplaceGroup();
            aVar = aVarCreateDeferredAnimation2;
        } else {
            jm2Var.startReplaceGroup(-675252433);
            jm2Var.endReplaceGroup();
            aVar = null;
        }
        if (z6) {
            jm2Var.startReplaceGroup(-675193780);
            wtg<Float, sy> vectorConverter2 = ibh.getVectorConverter(ns5.a);
            Object objRememberedValue2 = jm2Var.rememberedValue();
            if (objRememberedValue2 == jm2.a.getEmpty()) {
                objRememberedValue2 = str + " scale";
                jm2Var.updateRememberedValue(objRememberedValue2);
            }
            hog.a aVarCreateDeferredAnimation3 = oog.createDeferredAnimation(hogVar, vectorConverter2, (String) objRememberedValue2, jm2Var, (i2 & 14) | 384, 0);
            jm2Var.endReplaceGroup();
            aVar2 = aVarCreateDeferredAnimation3;
        } else {
            jm2Var.startReplaceGroup(-675057009);
            jm2Var.endReplaceGroup();
            aVar2 = null;
        }
        if (z6) {
            jm2Var.startReplaceGroup(-674987940);
            aVarCreateDeferredAnimation = oog.createDeferredAnimation(hogVar, a, "TransformOriginInterruptionHandling", jm2Var, (i2 & 14) | 384, 0);
            jm2Var.endReplaceGroup();
        } else {
            jm2Var.startReplaceGroup(-674835793);
            jm2Var.endReplaceGroup();
        }
        boolean zChangedInstance = jm2Var.changedInstance(aVar);
        if (((i2 & 112) ^ 48) > 32 && jm2Var.changed(gVar)) {
            z2 = true;
        } else if ((i2 & 48) == 32) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = zChangedInstance | z2;
        if (((i2 & androidx.mediarouter.media.j.b) ^ 384) > 256 && jm2Var.changed(hVar)) {
            z3 = true;
        } else if ((i2 & 384) == 256) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean zChangedInstance2 = z7 | z3 | jm2Var.changedInstance(aVar2);
        if (((i2 & 14) ^ 6) <= 4 || !jm2Var.changed(hogVar)) {
            if ((i2 & 6) != 4) {
                z4 = false;
            }
        }
        boolean zChangedInstance3 = zChangedInstance2 | z4 | jm2Var.changedInstance(aVarCreateDeferredAnimation);
        Object objRememberedValue3 = jm2Var.rememberedValue();
        if (zChangedInstance3 || objRememberedValue3 == jm2.a.getEmpty()) {
            final hog.a aVar3 = aVarCreateDeferredAnimation;
            objRememberedValue3 = new hx6() { // from class: zu4
                @Override // defpackage.hx6
                public final gm6 init() {
                    return f.createGraphicsLayerBlock$lambda$13$lambda$12(aVar, aVar2, hogVar, gVar, hVar, aVar3);
                }
            };
            jm2Var.updateRememberedValue(objRememberedValue3);
        }
        hx6 hx6Var = (hx6) objRememberedValue3;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return hx6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    public static final gm6 createGraphicsLayerBlock$lambda$13$lambda$12(hog.a aVar, hog.a aVar2, hog hogVar, androidx.compose.animation.g gVar, androidx.compose.animation.h hVar, hog.a aVar3) {
        androidx.compose.ui.graphics.f fVarM614boximpl;
        bff bffVarAnimate = aVar != null ? aVar.animate(new c(gVar, hVar), new d(gVar, hVar)) : null;
        bff bffVarAnimate2 = aVar2 != null ? aVar2.animate(new C0033f(gVar, hVar), new g(gVar, hVar)) : null;
        if (hogVar.getCurrentState() == yu4.PreEnter) {
            z3e scale = gVar.getData$animation_release().getScale();
            if (scale == null && (scale = hVar.getData$animation_release().getScale()) == null) {
                fVarM614boximpl = null;
            } else {
                fVarM614boximpl = androidx.compose.ui.graphics.f.m614boximpl(scale.m5580getTransformOriginSzJe1aQ());
            }
        } else {
            z3e scale2 = hVar.getData$animation_release().getScale();
            if (scale2 == null && (scale2 = gVar.getData$animation_release().getScale()) == null) {
                fVarM614boximpl = null;
            } else {
                fVarM614boximpl = androidx.compose.ui.graphics.f.m614boximpl(scale2.m5580getTransformOriginSzJe1aQ());
            }
        }
        return new e(bffVarAnimate, bffVarAnimate2, aVar3 != null ? aVar3.animate(h.a, new i(fVarM614boximpl, gVar, hVar)) : null);
    }

    @dza
    @rk2
    public static final androidx.compose.ui.e createModifier(@dza hog<yu4> hogVar, @dza androidx.compose.animation.g gVar, @dza androidx.compose.animation.h hVar, @k1b dm6<Boolean> dm6Var, @dza String str, @k1b jm2 jm2Var, int i2, int i3) {
        hog.a aVar;
        hog.a aVar2;
        wr1 changeSize;
        dm6<Boolean> dm6Var2 = (i3 & 4) != 0 ? j.a : dm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(28261782, i2, -1, "androidx.compose.animation.createModifier (EnterExitTransition.kt:869)");
        }
        int i4 = i2 & 14;
        androidx.compose.animation.g gVarTrackActiveEnter = trackActiveEnter(hogVar, gVar, jm2Var, i2 & 126);
        int i5 = i2 >> 3;
        androidx.compose.animation.h hVarTrackActiveExit = trackActiveExit(hogVar, hVar, jm2Var, (i5 & 112) | i4);
        boolean z2 = true;
        boolean z3 = (gVarTrackActiveEnter.getData$animation_release().getSlide() == null && hVarTrackActiveExit.getData$animation_release().getSlide() == null) ? false : true;
        boolean z4 = (gVarTrackActiveEnter.getData$animation_release().getChangeSize() == null && hVarTrackActiveExit.getData$animation_release().getChangeSize() == null) ? false : true;
        hog.a aVar3 = null;
        if (z3) {
            jm2Var.startReplaceGroup(-821375963);
            wtg<gu7, ty> vectorConverter = ibh.getVectorConverter(gu7.b);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = str + " slide";
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            hog.a aVarCreateDeferredAnimation = oog.createDeferredAnimation(hogVar, vectorConverter, (String) objRememberedValue, jm2Var, i4 | 384, 0);
            jm2Var.endReplaceGroup();
            aVar = aVarCreateDeferredAnimation;
        } else {
            jm2Var.startReplaceGroup(-821278096);
            jm2Var.endReplaceGroup();
            aVar = null;
        }
        if (z4) {
            jm2Var.startReplaceGroup(-821202177);
            wtg<xu7, ty> vectorConverter2 = ibh.getVectorConverter(xu7.b);
            Object objRememberedValue2 = jm2Var.rememberedValue();
            if (objRememberedValue2 == jm2.a.getEmpty()) {
                objRememberedValue2 = str + " shrink/expand";
                jm2Var.updateRememberedValue(objRememberedValue2);
            }
            hog.a aVarCreateDeferredAnimation2 = oog.createDeferredAnimation(hogVar, vectorConverter2, (String) objRememberedValue2, jm2Var, i4 | 384, 0);
            jm2Var.endReplaceGroup();
            aVar2 = aVarCreateDeferredAnimation2;
        } else {
            jm2Var.startReplaceGroup(-821099041);
            jm2Var.endReplaceGroup();
            aVar2 = null;
        }
        if (z4) {
            jm2Var.startReplaceGroup(-821034002);
            wtg<gu7, ty> vectorConverter3 = ibh.getVectorConverter(gu7.b);
            Object objRememberedValue3 = jm2Var.rememberedValue();
            if (objRememberedValue3 == jm2.a.getEmpty()) {
                objRememberedValue3 = str + " InterruptionHandlingOffset";
                jm2Var.updateRememberedValue(objRememberedValue3);
            }
            hog.a aVarCreateDeferredAnimation3 = oog.createDeferredAnimation(hogVar, vectorConverter3, (String) objRememberedValue3, jm2Var, i4 | 384, 0);
            jm2Var.endReplaceGroup();
            aVar3 = aVarCreateDeferredAnimation3;
        } else {
            jm2Var.startReplaceGroup(-820883777);
            jm2Var.endReplaceGroup();
        }
        wr1 changeSize2 = gVarTrackActiveEnter.getData$animation_release().getChangeSize();
        boolean z5 = ((changeSize2 == null || changeSize2.getClip()) && ((changeSize = hVarTrackActiveExit.getData$animation_release().getChangeSize()) == null || changeSize.getClip()) && z4) ? false : true;
        hx6 hx6VarCreateGraphicsLayerBlock = createGraphicsLayerBlock(hogVar, gVarTrackActiveEnter, hVarTrackActiveExit, str, jm2Var, i4 | (i5 & 7168));
        androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.m0;
        boolean zChanged = jm2Var.changed(z5);
        if ((((i2 & 7168) ^ gu1.l) <= 2048 || !jm2Var.changed(dm6Var2)) && (i2 & gu1.l) != 2048) {
            z2 = false;
        }
        boolean z6 = zChanged | z2;
        Object objRememberedValue4 = jm2Var.rememberedValue();
        if (z6 || objRememberedValue4 == jm2.a.getEmpty()) {
            objRememberedValue4 = new k(z5, dm6Var2);
            jm2Var.updateRememberedValue(objRememberedValue4);
        }
        androidx.compose.ui.e eVarThen = androidx.compose.ui.graphics.b.graphicsLayer(aVar4, (gm6) objRememberedValue4).then(new EnterExitTransitionElement(hogVar, aVar2, aVar3, aVar, gVarTrackActiveEnter, hVarTrackActiveExit, dm6Var2, hx6VarCreateGraphicsLayerBlock));
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return eVarThen;
    }

    @dza
    @edf
    public static final androidx.compose.animation.g expandHorizontally(@dza dl5<xu7> dl5Var, @dza om.b bVar, boolean z2, @dza gm6<? super Integer, Integer> gm6Var) {
        return expandIn(dl5Var, toAlignment(bVar), z2, new m(gm6Var));
    }

    public static /* synthetic */ androidx.compose.animation.g expandHorizontally$default(dl5 dl5Var, om.b bVar, boolean z2, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, xu7.m5240boximpl(lkh.getVisibilityThreshold(xu7.b)), 1, null);
        }
        if ((i2 & 2) != 0) {
            bVar = om.a.getEnd();
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        if ((i2 & 8) != 0) {
            gm6Var = l.a;
        }
        return expandHorizontally(dl5Var, bVar, z2, gm6Var);
    }

    @dza
    @edf
    public static final androidx.compose.animation.g expandIn(@dza dl5<xu7> dl5Var, @dza om omVar, boolean z2, @dza gm6<? super xu7, xu7> gm6Var) {
        return new bv4(new kog(null, null, new wr1(omVar, gm6Var, dl5Var, z2), null, false, null, 59, null));
    }

    public static /* synthetic */ androidx.compose.animation.g expandIn$default(dl5 dl5Var, om omVar, boolean z2, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, xu7.m5240boximpl(lkh.getVisibilityThreshold(xu7.b)), 1, null);
        }
        if ((i2 & 2) != 0) {
            omVar = om.a.getBottomEnd();
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        if ((i2 & 8) != 0) {
            gm6Var = n.a;
        }
        return expandIn(dl5Var, omVar, z2, gm6Var);
    }

    @dza
    @edf
    public static final androidx.compose.animation.g expandVertically(@dza dl5<xu7> dl5Var, @dza om.c cVar, boolean z2, @dza gm6<? super Integer, Integer> gm6Var) {
        return expandIn(dl5Var, toAlignment(cVar), z2, new p(gm6Var));
    }

    public static /* synthetic */ androidx.compose.animation.g expandVertically$default(dl5 dl5Var, om.c cVar, boolean z2, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, xu7.m5240boximpl(lkh.getVisibilityThreshold(xu7.b)), 1, null);
        }
        if ((i2 & 2) != 0) {
            cVar = om.a.getBottom();
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        if ((i2 & 8) != 0) {
            gm6Var = o.a;
        }
        return expandVertically(dl5Var, cVar, z2, gm6Var);
    }

    @dza
    @edf
    public static final androidx.compose.animation.g fadeIn(@dza dl5<Float> dl5Var, float f) {
        return new bv4(new kog(new nd5(f, dl5Var), null, null, null, false, null, 62, null));
    }

    public static /* synthetic */ androidx.compose.animation.g fadeIn$default(dl5 dl5Var, float f, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, null, 5, null);
        }
        if ((i2 & 2) != 0) {
            f = 0.0f;
        }
        return fadeIn(dl5Var, f);
    }

    @dza
    @edf
    public static final androidx.compose.animation.h fadeOut(@dza dl5<Float> dl5Var, float f) {
        return new k15(new kog(new nd5(f, dl5Var), null, null, null, false, null, 62, null));
    }

    public static /* synthetic */ androidx.compose.animation.h fadeOut$default(dl5 dl5Var, float f, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, null, 5, null);
        }
        if ((i2 & 2) != 0) {
            f = 0.0f;
        }
        return fadeOut(dl5Var, f);
    }

    @k1b
    public static final <T extends log> T get(@dza androidx.compose.animation.g gVar, @dza mog<T> mogVar) {
        log logVar = gVar.getData$animation_release().getEffectsMap().get(mogVar);
        if (logVar instanceof log) {
            return (T) logVar;
        }
        return null;
    }

    @dza
    @edf
    /* JADX INFO: renamed from: scaleIn-L8ZKh-E, reason: not valid java name */
    public static final androidx.compose.animation.g m217scaleInL8ZKhE(@dza dl5<Float> dl5Var, float f, long j2) {
        return new bv4(new kog(null, null, null, new z3e(f, j2, dl5Var, null), false, null, 55, null));
    }

    /* JADX INFO: renamed from: scaleIn-L8ZKh-E$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.animation.g m218scaleInL8ZKhE$default(dl5 dl5Var, float f, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, null, 5, null);
        }
        if ((i2 & 2) != 0) {
            f = 0.0f;
        }
        if ((i2 & 4) != 0) {
            j2 = androidx.compose.ui.graphics.f.b.m627getCenterSzJe1aQ();
        }
        return m217scaleInL8ZKhE(dl5Var, f, j2);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: scaleOut-L8ZKh-E, reason: not valid java name */
    public static final androidx.compose.animation.h m219scaleOutL8ZKhE(@dza dl5<Float> dl5Var, float f, long j2) {
        return new k15(new kog(null, null, null, new z3e(f, j2, dl5Var, null), false, null, 55, null));
    }

    /* JADX INFO: renamed from: scaleOut-L8ZKh-E$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.animation.h m220scaleOutL8ZKhE$default(dl5 dl5Var, float f, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, null, 5, null);
        }
        if ((i2 & 2) != 0) {
            f = 0.0f;
        }
        if ((i2 & 4) != 0) {
            j2 = androidx.compose.ui.graphics.f.b.m627getCenterSzJe1aQ();
        }
        return m219scaleOutL8ZKhE(dl5Var, f, j2);
    }

    @dza
    @edf
    public static final androidx.compose.animation.h shrinkHorizontally(@dza dl5<xu7> dl5Var, @dza om.b bVar, boolean z2, @dza gm6<? super Integer, Integer> gm6Var) {
        return shrinkOut(dl5Var, toAlignment(bVar), z2, new r(gm6Var));
    }

    public static /* synthetic */ androidx.compose.animation.h shrinkHorizontally$default(dl5 dl5Var, om.b bVar, boolean z2, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, xu7.m5240boximpl(lkh.getVisibilityThreshold(xu7.b)), 1, null);
        }
        if ((i2 & 2) != 0) {
            bVar = om.a.getEnd();
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        if ((i2 & 8) != 0) {
            gm6Var = q.a;
        }
        return shrinkHorizontally(dl5Var, bVar, z2, gm6Var);
    }

    @dza
    @edf
    public static final androidx.compose.animation.h shrinkOut(@dza dl5<xu7> dl5Var, @dza om omVar, boolean z2, @dza gm6<? super xu7, xu7> gm6Var) {
        return new k15(new kog(null, null, new wr1(omVar, gm6Var, dl5Var, z2), null, false, null, 59, null));
    }

    public static /* synthetic */ androidx.compose.animation.h shrinkOut$default(dl5 dl5Var, om omVar, boolean z2, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, xu7.m5240boximpl(lkh.getVisibilityThreshold(xu7.b)), 1, null);
        }
        if ((i2 & 2) != 0) {
            omVar = om.a.getBottomEnd();
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        if ((i2 & 8) != 0) {
            gm6Var = s.a;
        }
        return shrinkOut(dl5Var, omVar, z2, gm6Var);
    }

    @dza
    @edf
    public static final androidx.compose.animation.h shrinkVertically(@dza dl5<xu7> dl5Var, @dza om.c cVar, boolean z2, @dza gm6<? super Integer, Integer> gm6Var) {
        return shrinkOut(dl5Var, toAlignment(cVar), z2, new u(gm6Var));
    }

    public static /* synthetic */ androidx.compose.animation.h shrinkVertically$default(dl5 dl5Var, om.c cVar, boolean z2, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, xu7.m5240boximpl(lkh.getVisibilityThreshold(xu7.b)), 1, null);
        }
        if ((i2 & 2) != 0) {
            cVar = om.a.getBottom();
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        if ((i2 & 8) != 0) {
            gm6Var = t.a;
        }
        return shrinkVertically(dl5Var, cVar, z2, gm6Var);
    }

    @dza
    @edf
    public static final androidx.compose.animation.g slideIn(@dza dl5<gu7> dl5Var, @dza gm6<? super xu7, gu7> gm6Var) {
        return new bv4(new kog(null, new o4f(gm6Var, dl5Var), null, null, false, null, 61, null));
    }

    public static /* synthetic */ androidx.compose.animation.g slideIn$default(dl5 dl5Var, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, gu7.m2070boximpl(lkh.getVisibilityThreshold(gu7.b)), 1, null);
        }
        return slideIn(dl5Var, gm6Var);
    }

    @dza
    @edf
    public static final androidx.compose.animation.g slideInHorizontally(@dza dl5<gu7> dl5Var, @dza gm6<? super Integer, Integer> gm6Var) {
        return slideIn(dl5Var, new w(gm6Var));
    }

    public static /* synthetic */ androidx.compose.animation.g slideInHorizontally$default(dl5 dl5Var, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, gu7.m2070boximpl(lkh.getVisibilityThreshold(gu7.b)), 1, null);
        }
        if ((i2 & 2) != 0) {
            gm6Var = v.a;
        }
        return slideInHorizontally(dl5Var, gm6Var);
    }

    @dza
    @edf
    public static final androidx.compose.animation.g slideInVertically(@dza dl5<gu7> dl5Var, @dza gm6<? super Integer, Integer> gm6Var) {
        return slideIn(dl5Var, new y(gm6Var));
    }

    public static /* synthetic */ androidx.compose.animation.g slideInVertically$default(dl5 dl5Var, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, gu7.m2070boximpl(lkh.getVisibilityThreshold(gu7.b)), 1, null);
        }
        if ((i2 & 2) != 0) {
            gm6Var = x.a;
        }
        return slideInVertically(dl5Var, gm6Var);
    }

    @dza
    @edf
    public static final androidx.compose.animation.h slideOut(@dza dl5<gu7> dl5Var, @dza gm6<? super xu7, gu7> gm6Var) {
        return new k15(new kog(null, new o4f(gm6Var, dl5Var), null, null, false, null, 61, null));
    }

    public static /* synthetic */ androidx.compose.animation.h slideOut$default(dl5 dl5Var, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, gu7.m2070boximpl(lkh.getVisibilityThreshold(gu7.b)), 1, null);
        }
        return slideOut(dl5Var, gm6Var);
    }

    @dza
    @edf
    public static final androidx.compose.animation.h slideOutHorizontally(@dza dl5<gu7> dl5Var, @dza gm6<? super Integer, Integer> gm6Var) {
        return slideOut(dl5Var, new a0(gm6Var));
    }

    public static /* synthetic */ androidx.compose.animation.h slideOutHorizontally$default(dl5 dl5Var, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, gu7.m2070boximpl(lkh.getVisibilityThreshold(gu7.b)), 1, null);
        }
        if ((i2 & 2) != 0) {
            gm6Var = z.a;
        }
        return slideOutHorizontally(dl5Var, gm6Var);
    }

    @dza
    @edf
    public static final androidx.compose.animation.h slideOutVertically(@dza dl5<gu7> dl5Var, @dza gm6<? super Integer, Integer> gm6Var) {
        return slideOut(dl5Var, new c0(gm6Var));
    }

    public static /* synthetic */ androidx.compose.animation.h slideOutVertically$default(dl5 dl5Var, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, gu7.m2070boximpl(lkh.getVisibilityThreshold(gu7.b)), 1, null);
        }
        if ((i2 & 2) != 0) {
            gm6Var = b0.a;
        }
        return slideOutVertically(dl5Var, gm6Var);
    }

    private static final om toAlignment(om.b bVar) {
        om.a aVar = om.a;
        if (t08.areEqual(bVar, aVar.getStart())) {
            return aVar.getCenterStart();
        }
        return t08.areEqual(bVar, aVar.getEnd()) ? aVar.getCenterEnd() : aVar.getCenter();
    }

    @dza
    @rk2
    public static final androidx.compose.animation.g trackActiveEnter(@dza hog<yu4> hogVar, @dza androidx.compose.animation.g gVar, @k1b jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(21614502, i2, -1, "androidx.compose.animation.trackActiveEnter (EnterExitTransition.kt:910)");
        }
        boolean z2 = (((i2 & 14) ^ 6) > 4 && jm2Var.changed(hogVar)) || (i2 & 6) == 4;
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z2 || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = o7f.mutableStateOf$default(gVar, null, 2, null);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        jqa jqaVar = (jqa) objRememberedValue;
        if (hogVar.getCurrentState() == hogVar.getTargetState() && hogVar.getCurrentState() == yu4.Visible) {
            if (hogVar.isSeeking()) {
                jqaVar.setValue(gVar);
            } else {
                jqaVar.setValue(androidx.compose.animation.g.a.getNone());
            }
        } else if (hogVar.getTargetState() == yu4.Visible) {
            jqaVar.setValue(trackActiveEnter$lambda$5(jqaVar).plus(gVar));
        }
        androidx.compose.animation.g gVarTrackActiveEnter$lambda$5 = trackActiveEnter$lambda$5(jqaVar);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return gVarTrackActiveEnter$lambda$5;
    }

    private static final androidx.compose.animation.g trackActiveEnter$lambda$5(jqa<androidx.compose.animation.g> jqaVar) {
        return jqaVar.getValue();
    }

    @dza
    @rk2
    public static final androidx.compose.animation.h trackActiveExit(@dza hog<yu4> hogVar, @dza androidx.compose.animation.h hVar, @k1b jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1363864804, i2, -1, "androidx.compose.animation.trackActiveExit (EnterExitTransition.kt:930)");
        }
        boolean z2 = (((i2 & 14) ^ 6) > 4 && jm2Var.changed(hogVar)) || (i2 & 6) == 4;
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z2 || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = o7f.mutableStateOf$default(hVar, null, 2, null);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        jqa jqaVar = (jqa) objRememberedValue;
        if (hogVar.getCurrentState() == hogVar.getTargetState() && hogVar.getCurrentState() == yu4.Visible) {
            if (hogVar.isSeeking()) {
                jqaVar.setValue(hVar);
            } else {
                jqaVar.setValue(androidx.compose.animation.h.a.getNone());
            }
        } else if (hogVar.getTargetState() != yu4.Visible) {
            jqaVar.setValue(trackActiveExit$lambda$8(jqaVar).plus(hVar));
        }
        androidx.compose.animation.h hVarTrackActiveExit$lambda$8 = trackActiveExit$lambda$8(jqaVar);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return hVarTrackActiveExit$lambda$8;
    }

    private static final androidx.compose.animation.h trackActiveExit$lambda$8(jqa<androidx.compose.animation.h> jqaVar) {
        return jqaVar.getValue();
    }

    @dza
    public static final androidx.compose.animation.g withEffect(@dza androidx.compose.animation.g gVar, @dza log logVar) {
        return new bv4(new kog(null, null, null, null, false, og9.mapOf(rtg.to(logVar.getKey$animation_release(), logVar)), 31, null));
    }

    @k1b
    public static final <T extends log> T get(@dza androidx.compose.animation.h hVar, @dza mog<T> mogVar) {
        log logVar = hVar.getData$animation_release().getEffectsMap().get(mogVar);
        if (logVar instanceof log) {
            return (T) logVar;
        }
        return null;
    }

    @dza
    public static final androidx.compose.animation.h withEffect(@dza androidx.compose.animation.h hVar, @dza log logVar) {
        return new k15(new kog(null, null, null, null, false, og9.mapOf(rtg.to(logVar.getKey$animation_release(), logVar)), 31, null));
    }

    private static final om toAlignment(om.c cVar) {
        om.a aVar = om.a;
        if (t08.areEqual(cVar, aVar.getTop())) {
            return aVar.getTopCenter();
        }
        return t08.areEqual(cVar, aVar.getBottom()) ? aVar.getBottomCenter() : aVar.getCenter();
    }
}
