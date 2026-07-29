package defpackage;

import androidx.compose.ui.layout.t;
import com.watchfun.voicenotes.manager.voicenotes.RecordingService;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,885:1\n1223#2,6:886\n1223#2,6:894\n1223#2,6:903\n1223#2,6:909\n1223#2,6:915\n1223#2,6:921\n1223#2,6:958\n1811#3,2:892\n1813#3,3:900\n78#4,6:927\n85#4,4:942\n89#4,2:952\n93#4:957\n368#5,9:933\n377#5,3:954\n4032#6,6:946\n81#7:964\n81#7:965\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt\n*L\n698#1:886,6\n742#1:894,6\n753#1:903,6\n769#1:909,6\n776#1:915,6\n795#1:921,6\n869#1:958,6\n742#1:892,2\n742#1:900,3\n770#1:927,6\n770#1:942,4\n770#1:952,2\n770#1:957\n770#1:933,9\n770#1:954,3\n770#1:946,6\n746#1:964\n748#1:965\n*E\n"})
public final class sx {

    public static final class a extends ah8 implements an6<androidx.compose.ui.layout.n, fy9, ku2, jy9> {
        public final /* synthetic */ smb a;

        /* JADX INFO: renamed from: sx$a$a, reason: collision with other inner class name */
        public static final class C0656a extends ah8 implements gm6<t.a, u1h> {
            public final /* synthetic */ t a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0656a(t tVar) {
                super(1);
                this.a = tVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
                invoke2(aVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza t.a aVar) {
                t.a.place$default(aVar, this.a, 0, 0, 0.0f, 4, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(smb smbVar) {
            super(3);
            this.a = smbVar;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ jy9 invoke(androidx.compose.ui.layout.n nVar, fy9 fy9Var, ku2 ku2Var) {
            return m4454invoke3p2s80s(nVar, fy9Var, ku2Var.m2968unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
        public final jy9 m4454invoke3p2s80s(@dza androidx.compose.ui.layout.n nVar, @dza fy9 fy9Var, long j) {
            t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(j);
            smb smbVar = this.a;
            if (nVar.isLookingAhead()) {
                smbVar.m4397invokeozmzZPI(yu7.IntSize(tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight()));
            }
            return androidx.compose.ui.layout.n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight(), null, new C0656a(tVarMo1911measureBRTryo0), 4, null);
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ an6<tx, jm2, Integer, u1h> C;
        public final /* synthetic */ int F;
        public final /* synthetic */ int H;
        public final /* synthetic */ hog<T> a;
        public final /* synthetic */ gm6<T, Boolean> b;
        public final /* synthetic */ androidx.compose.ui.e c;
        public final /* synthetic */ androidx.compose.animation.g d;
        public final /* synthetic */ androidx.compose.animation.h e;
        public final /* synthetic */ wm6<yu4, yu4, Boolean> f;
        public final /* synthetic */ smb m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(hog<T> hogVar, gm6<? super T, Boolean> gm6Var, androidx.compose.ui.e eVar, androidx.compose.animation.g gVar, androidx.compose.animation.h hVar, wm6<? super yu4, ? super yu4, Boolean> wm6Var, smb smbVar, an6<? super tx, ? super jm2, ? super Integer, u1h> an6Var, int i, int i2) {
            super(2);
            this.a = hogVar;
            this.b = gm6Var;
            this.c = eVar;
            this.d = gVar;
            this.e = hVar;
            this.f = wm6Var;
            this.m = smbVar;
            this.C = an6Var;
            this.F = i;
            this.H = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            sx.AnimatedEnterExitImpl(this.a, this.b, this.c, this.d, this.e, this.f, this.m, this.C, jm2Var, oad.updateChangedFlags(this.F | 1), this.H);
        }
    }

    @si3(c = "androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1", f = "AnimatedVisibility.kt", i = {}, l = {756}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<vvc<Boolean>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ hog<yu4> c;
        public final /* synthetic */ bff<wm6<yu4, yu4, Boolean>> d;

        public static final class a extends ah8 implements dm6<Boolean> {
            public final /* synthetic */ hog<yu4> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(hog<yu4> hogVar) {
                super(0);
                this.a = hogVar;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @dza
            public final Boolean invoke() {
                return Boolean.valueOf(sx.getExitFinished(this.a));
            }
        }

        public static final class b<T> implements dv5 {
            public final /* synthetic */ vvc<Boolean> a;
            public final /* synthetic */ hog<yu4> b;
            public final /* synthetic */ bff<wm6<yu4, yu4, Boolean>> c;

            /* JADX WARN: Multi-variable type inference failed */
            public b(vvc<Boolean> vvcVar, hog<yu4> hogVar, bff<? extends wm6<? super yu4, ? super yu4, Boolean>> bffVar) {
                this.a = vvcVar;
                this.b = hogVar;
                this.c = bffVar;
            }

            @Override // defpackage.dv5
            public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
                return emit(((Boolean) obj).booleanValue(), (uy2<? super u1h>) uy2Var);
            }

            @k1b
            public final Object emit(boolean z, @dza uy2<? super u1h> uy2Var) {
                this.a.setValue(fb1.boxBoolean(z ? ((Boolean) sx.AnimatedEnterExitImpl$lambda$2(this.c).invoke(this.b.getCurrentState(), this.b.getTargetState())).booleanValue() : false));
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(hog<yu4> hogVar, bff<? extends wm6<? super yu4, ? super yu4, Boolean>> bffVar, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.c = hogVar;
            this.d = bffVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            c cVar = new c(this.c, this.d, uy2Var);
            cVar.b = obj;
            return cVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza vvc<Boolean> vvcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((c) create(vvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                vvc vvcVar = (vvc) this.b;
                iu5 iu5VarSnapshotFlow = j7f.snapshotFlow(new a(this.c));
                b bVar = new b(vvcVar, this.c, this.d);
                this.a = 1;
                if (iu5VarSnapshotFlow.collect(bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    public static final class d extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int C;
        public final /* synthetic */ int F;
        public final /* synthetic */ xtd a;
        public final /* synthetic */ lqa<Boolean> b;
        public final /* synthetic */ androidx.compose.ui.e c;
        public final /* synthetic */ androidx.compose.animation.g d;
        public final /* synthetic */ androidx.compose.animation.h e;
        public final /* synthetic */ String f;
        public final /* synthetic */ an6<tx, jm2, Integer, u1h> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(xtd xtdVar, lqa<Boolean> lqaVar, androidx.compose.ui.e eVar, androidx.compose.animation.g gVar, androidx.compose.animation.h hVar, String str, an6<? super tx, ? super jm2, ? super Integer, u1h> an6Var, int i, int i2) {
            super(2);
            this.a = xtdVar;
            this.b = lqaVar;
            this.c = eVar;
            this.d = gVar;
            this.e = hVar;
            this.f = str;
            this.m = an6Var;
            this.C = i;
            this.F = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            sx.AnimatedVisibility(this.a, this.b, this.c, this.d, this.e, this.f, this.m, jm2Var, oad.updateChangedFlags(this.C | 1), this.F);
        }
    }

    public static final class e extends ah8 implements gm6<Boolean, Boolean> {
        public static final e a = new e();

        public e() {
            super(1);
        }

        @dza
        public final Boolean invoke(boolean z) {
            return Boolean.valueOf(z);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
            return invoke(bool.booleanValue());
        }
    }

    public static final class f extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int C;
        public final /* synthetic */ int F;
        public final /* synthetic */ gb2 a;
        public final /* synthetic */ lqa<Boolean> b;
        public final /* synthetic */ androidx.compose.ui.e c;
        public final /* synthetic */ androidx.compose.animation.g d;
        public final /* synthetic */ androidx.compose.animation.h e;
        public final /* synthetic */ String f;
        public final /* synthetic */ an6<tx, jm2, Integer, u1h> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(gb2 gb2Var, lqa<Boolean> lqaVar, androidx.compose.ui.e eVar, androidx.compose.animation.g gVar, androidx.compose.animation.h hVar, String str, an6<? super tx, ? super jm2, ? super Integer, u1h> an6Var, int i, int i2) {
            super(2);
            this.a = gb2Var;
            this.b = lqaVar;
            this.c = eVar;
            this.d = gVar;
            this.e = hVar;
            this.f = str;
            this.m = an6Var;
            this.C = i;
            this.F = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            sx.AnimatedVisibility(this.a, this.b, this.c, this.d, this.e, this.f, this.m, jm2Var, oad.updateChangedFlags(this.C | 1), this.F);
        }
    }

    public static final class g extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int C;
        public final /* synthetic */ hog<T> a;
        public final /* synthetic */ gm6<T, Boolean> b;
        public final /* synthetic */ androidx.compose.ui.e c;
        public final /* synthetic */ androidx.compose.animation.g d;
        public final /* synthetic */ androidx.compose.animation.h e;
        public final /* synthetic */ an6<tx, jm2, Integer, u1h> f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(hog<T> hogVar, gm6<? super T, Boolean> gm6Var, androidx.compose.ui.e eVar, androidx.compose.animation.g gVar, androidx.compose.animation.h hVar, an6<? super tx, ? super jm2, ? super Integer, u1h> an6Var, int i, int i2) {
            super(2);
            this.a = hogVar;
            this.b = gm6Var;
            this.c = eVar;
            this.d = gVar;
            this.e = hVar;
            this.f = an6Var;
            this.m = i;
            this.C = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            sx.AnimatedVisibility(this.a, this.b, this.c, this.d, this.e, this.f, jm2Var, oad.updateChangedFlags(this.m | 1), this.C);
        }
    }

    public static final class h extends ah8 implements gm6<Boolean, Boolean> {
        public static final h a = new h();

        public h() {
            super(1);
        }

        @dza
        public final Boolean invoke(boolean z) {
            return Boolean.valueOf(z);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
            return invoke(bool.booleanValue());
        }
    }

    public static final class i extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int C;
        public final /* synthetic */ boolean a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ androidx.compose.animation.g c;
        public final /* synthetic */ androidx.compose.animation.h d;
        public final /* synthetic */ String e;
        public final /* synthetic */ an6<tx, jm2, Integer, u1h> f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(boolean z, androidx.compose.ui.e eVar, androidx.compose.animation.g gVar, androidx.compose.animation.h hVar, String str, an6<? super tx, ? super jm2, ? super Integer, u1h> an6Var, int i, int i2) {
            super(2);
            this.a = z;
            this.b = eVar;
            this.c = gVar;
            this.d = hVar;
            this.e = str;
            this.f = an6Var;
            this.m = i;
            this.C = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            sx.AnimatedVisibility(this.a, this.b, this.c, this.d, this.e, this.f, jm2Var, oad.updateChangedFlags(this.m | 1), this.C);
        }
    }

    public static final class j extends ah8 implements gm6<Boolean, Boolean> {
        public static final j a = new j();

        public j() {
            super(1);
        }

        @dza
        public final Boolean invoke(boolean z) {
            return Boolean.valueOf(z);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
            return invoke(bool.booleanValue());
        }
    }

    public static final class k extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int C;
        public final /* synthetic */ int F;
        public final /* synthetic */ xtd a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ androidx.compose.ui.e c;
        public final /* synthetic */ androidx.compose.animation.g d;
        public final /* synthetic */ androidx.compose.animation.h e;
        public final /* synthetic */ String f;
        public final /* synthetic */ an6<tx, jm2, Integer, u1h> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(xtd xtdVar, boolean z, androidx.compose.ui.e eVar, androidx.compose.animation.g gVar, androidx.compose.animation.h hVar, String str, an6<? super tx, ? super jm2, ? super Integer, u1h> an6Var, int i, int i2) {
            super(2);
            this.a = xtdVar;
            this.b = z;
            this.c = eVar;
            this.d = gVar;
            this.e = hVar;
            this.f = str;
            this.m = an6Var;
            this.C = i;
            this.F = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            sx.AnimatedVisibility(this.a, this.b, this.c, this.d, this.e, this.f, this.m, jm2Var, oad.updateChangedFlags(this.C | 1), this.F);
        }
    }

    public static final class l extends ah8 implements gm6<Boolean, Boolean> {
        public static final l a = new l();

        public l() {
            super(1);
        }

        @dza
        public final Boolean invoke(boolean z) {
            return Boolean.valueOf(z);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
            return invoke(bool.booleanValue());
        }
    }

    public static final class m extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int C;
        public final /* synthetic */ int F;
        public final /* synthetic */ gb2 a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ androidx.compose.ui.e c;
        public final /* synthetic */ androidx.compose.animation.g d;
        public final /* synthetic */ androidx.compose.animation.h e;
        public final /* synthetic */ String f;
        public final /* synthetic */ an6<tx, jm2, Integer, u1h> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(gb2 gb2Var, boolean z, androidx.compose.ui.e eVar, androidx.compose.animation.g gVar, androidx.compose.animation.h hVar, String str, an6<? super tx, ? super jm2, ? super Integer, u1h> an6Var, int i, int i2) {
            super(2);
            this.a = gb2Var;
            this.b = z;
            this.c = eVar;
            this.d = gVar;
            this.e = hVar;
            this.f = str;
            this.m = an6Var;
            this.C = i;
            this.F = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            sx.AnimatedVisibility(this.a, this.b, this.c, this.d, this.e, this.f, this.m, jm2Var, oad.updateChangedFlags(this.C | 1), this.F);
        }
    }

    public static final class n extends ah8 implements gm6<Boolean, Boolean> {
        public static final n a = new n();

        public n() {
            super(1);
        }

        @dza
        public final Boolean invoke(boolean z) {
            return Boolean.valueOf(z);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
            return invoke(bool.booleanValue());
        }
    }

    public static final class o extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int C;
        public final /* synthetic */ lqa<Boolean> a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ androidx.compose.animation.g c;
        public final /* synthetic */ androidx.compose.animation.h d;
        public final /* synthetic */ String e;
        public final /* synthetic */ an6<tx, jm2, Integer, u1h> f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(lqa<Boolean> lqaVar, androidx.compose.ui.e eVar, androidx.compose.animation.g gVar, androidx.compose.animation.h hVar, String str, an6<? super tx, ? super jm2, ? super Integer, u1h> an6Var, int i, int i2) {
            super(2);
            this.a = lqaVar;
            this.b = eVar;
            this.c = gVar;
            this.d = hVar;
            this.e = str;
            this.f = an6Var;
            this.m = i;
            this.C = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            sx.AnimatedVisibility(this.a, this.b, this.c, this.d, this.e, this.f, jm2Var, oad.updateChangedFlags(this.m | 1), this.C);
        }
    }

    public static final class p extends ah8 implements gm6<Boolean, Boolean> {
        public static final p a = new p();

        public p() {
            super(1);
        }

        @dza
        public final Boolean invoke(boolean z) {
            return Boolean.valueOf(z);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
            return invoke(bool.booleanValue());
        }
    }

    @p9f({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,885:1\n56#2:886\n59#2:887\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1\n*L\n701#1:886\n700#1:887\n*E\n"})
    public static final class q extends ah8 implements an6<androidx.compose.ui.layout.n, fy9, ku2, jy9> {
        public final /* synthetic */ gm6<T, Boolean> a;
        public final /* synthetic */ hog<T> b;

        public static final class a extends ah8 implements gm6<t.a, u1h> {
            public final /* synthetic */ t a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(t tVar) {
                super(1);
                this.a = tVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
                invoke2(aVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza t.a aVar) {
                t.a.place$default(aVar, this.a, 0, 0, 0.0f, 4, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(gm6<? super T, Boolean> gm6Var, hog<T> hogVar) {
            super(3);
            this.a = gm6Var;
            this.b = hogVar;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ jy9 invoke(androidx.compose.ui.layout.n nVar, fy9 fy9Var, ku2 ku2Var) {
            return m4455invoke3p2s80s(nVar, fy9Var, ku2Var.m2968unboximpl());
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @dza
        /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
        public final jy9 m4455invoke3p2s80s(@dza androidx.compose.ui.layout.n nVar, @dza fy9 fy9Var, long j) {
            t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(j);
            long jIntSize = (!nVar.isLookingAhead() || this.a.invoke((T) this.b.getTargetState()).booleanValue()) ? yu7.IntSize(tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight()) : xu7.b.m5253getZeroYbymL2g();
            return androidx.compose.ui.layout.n.layout$default(nVar, xu7.m5248getWidthimpl(jIntSize), xu7.m5247getHeightimpl(jIntSize), null, new a(tVarMo1911measureBRTryo0), 4, null);
        }
    }

    public static final class r extends ah8 implements wm6<yu4, yu4, Boolean> {
        public static final r a = new r();

        public r() {
            super(2);
        }

        @Override // defpackage.wm6
        @dza
        public final Boolean invoke(@dza yu4 yu4Var, @dza yu4 yu4Var2) {
            return Boolean.valueOf(yu4Var == yu4Var2 && yu4Var2 == yu4.PostExit);
        }
    }

    public static final class s extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ hog<T> a;
        public final /* synthetic */ gm6<T, Boolean> b;
        public final /* synthetic */ androidx.compose.ui.e c;
        public final /* synthetic */ androidx.compose.animation.g d;
        public final /* synthetic */ androidx.compose.animation.h e;
        public final /* synthetic */ an6<tx, jm2, Integer, u1h> f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public s(hog<T> hogVar, gm6<? super T, Boolean> gm6Var, androidx.compose.ui.e eVar, androidx.compose.animation.g gVar, androidx.compose.animation.h hVar, an6<? super tx, ? super jm2, ? super Integer, u1h> an6Var, int i) {
            super(2);
            this.a = hogVar;
            this.b = gm6Var;
            this.c = eVar;
            this.d = gVar;
            this.e = hVar;
            this.f = an6Var;
            this.m = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            sx.AnimatedVisibilityImpl(this.a, this.b, this.c, this.d, this.e, this.f, jm2Var, oad.updateChangedFlags(this.m | 1));
        }
    }

    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    public static final <T> void AnimatedEnterExitImpl(@dza hog<T> hogVar, @dza gm6<? super T, Boolean> gm6Var, @dza androidx.compose.ui.e eVar, @dza androidx.compose.animation.g gVar, @dza androidx.compose.animation.h hVar, @dza wm6<? super yu4, ? super yu4, Boolean> wm6Var, @k1b smb smbVar, @dza an6<? super tx, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        smb smbVar2;
        jm2 jm2Var2;
        androidx.compose.ui.e eVarLayout;
        smb smbVar3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-891967166);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changed(hogVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= jm2VarStartRestartGroup.changed(eVar) ? 256 : 128;
        }
        if ((i3 & 8) != 0) {
            i4 |= gu1.l;
        } else if ((i2 & gu1.l) == 0) {
            i4 |= jm2VarStartRestartGroup.changed(gVar) ? 2048 : 1024;
        }
        if ((i3 & 16) != 0) {
            i4 |= CpioConstants.C_ISBLK;
        } else if ((i2 & CpioConstants.C_ISBLK) == 0) {
            i4 |= jm2VarStartRestartGroup.changed(hVar) ? 16384 : 8192;
        }
        if ((i3 & 32) != 0) {
            i4 |= androidx.profileinstaller.d.c.k;
        } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(wm6Var) ? 131072 : 65536;
        }
        int i5 = i3 & 64;
        int i6 = 1572864;
        if (i5 != 0) {
            i4 |= i6;
        } else if ((i2 & 1572864) == 0) {
            i6 = (i2 & 2097152) == 0 ? jm2VarStartRestartGroup.changed(smbVar) : jm2VarStartRestartGroup.changedInstance(smbVar) ? 1048576 : 524288;
            i4 |= i6;
        }
        if ((i3 & 128) != 0) {
            i4 |= RecordingService.f;
        } else if ((i2 & RecordingService.f) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(an6Var) ? 8388608 : 4194304;
        }
        int i7 = i4;
        if ((4793491 & i7) == 4793490 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
            smbVar3 = smbVar;
            jm2Var2 = jm2VarStartRestartGroup;
        } else {
            smb smbVar4 = i5 != 0 ? null : smbVar;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-891967166, i7, -1, "androidx.compose.animation.AnimatedEnterExitImpl (AnimatedVisibility.kt:737)");
            }
            if (gm6Var.invoke(hogVar.getTargetState()).booleanValue() || gm6Var.invoke(hogVar.getCurrentState()).booleanValue() || hogVar.isSeeking() || hogVar.getHasInitialValueAnimations()) {
                jm2VarStartRestartGroup.startReplaceGroup(1787977937);
                int i8 = i7 & 14;
                int i9 = i8 | 48;
                int i10 = i9 & 14;
                boolean z = true;
                boolean z2 = ((i10 ^ 6) > 4 && jm2VarStartRestartGroup.changed(hogVar)) || (i9 & 6) == 4;
                Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z2 || objRememberedValue == jm2.a.getEmpty()) {
                    objRememberedValue = hogVar.getCurrentState();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                if (hogVar.isSeeking()) {
                    objRememberedValue = hogVar.getCurrentState();
                }
                jm2VarStartRestartGroup.startReplaceGroup(-466616829);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-466616829, 0, -1, "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:742)");
                }
                int i11 = i7 & 126;
                yu4 yu4VarTargetEnterExit = targetEnterExit(hogVar, gm6Var, objRememberedValue, jm2VarStartRestartGroup, i11);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                jm2VarStartRestartGroup.endReplaceGroup();
                T targetState = hogVar.getTargetState();
                jm2VarStartRestartGroup.startReplaceGroup(-466616829);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-466616829, 0, -1, "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:742)");
                }
                yu4 yu4VarTargetEnterExit2 = targetEnterExit(hogVar, gm6Var, targetState, jm2VarStartRestartGroup, i11);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                jm2VarStartRestartGroup.endReplaceGroup();
                int i12 = i10 | gu1.l;
                smb smbVar5 = smbVar4;
                hog hogVarCreateChildTransitionInternal = oog.createChildTransitionInternal(hogVar, yu4VarTargetEnterExit, yu4VarTargetEnterExit2, "EnterExitTransition", jm2VarStartRestartGroup, i12);
                bff bffVarRememberUpdatedState = j7f.rememberUpdatedState(wm6Var, jm2VarStartRestartGroup, (i7 >> 15) & 14);
                Boolean boolInvoke = wm6Var.invoke(hogVarCreateChildTransitionInternal.getCurrentState(), hogVarCreateChildTransitionInternal.getTargetState());
                boolean zChanged = jm2VarStartRestartGroup.changed(hogVarCreateChildTransitionInternal) | jm2VarStartRestartGroup.changed(bffVarRememberUpdatedState);
                Object objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == jm2.a.getEmpty()) {
                    objRememberedValue2 = new c(hogVarCreateChildTransitionInternal, bffVarRememberUpdatedState, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                bff bffVarProduceState = j7f.produceState(boolInvoke, (wm6) objRememberedValue2, jm2VarStartRestartGroup, 0);
                if (getExitFinished(hogVarCreateChildTransitionInternal) && AnimatedEnterExitImpl$lambda$4(bffVarProduceState)) {
                    jm2VarStartRestartGroup.startReplaceGroup(1790256282);
                    jm2VarStartRestartGroup.endReplaceGroup();
                    smbVar2 = smbVar5;
                    jm2Var2 = jm2VarStartRestartGroup;
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(1788869559);
                    boolean z3 = i8 == 4;
                    Object objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3 || objRememberedValue3 == jm2.a.getEmpty()) {
                        objRememberedValue3 = new ux(hogVarCreateChildTransitionInternal);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ux uxVar = (ux) objRememberedValue3;
                    int i13 = i7 >> 6;
                    int i14 = (i13 & 112) | CpioConstants.C_ISBLK | (i13 & androidx.mediarouter.media.j.b);
                    smbVar2 = smbVar5;
                    jm2Var2 = jm2VarStartRestartGroup;
                    androidx.compose.ui.e eVarCreateModifier = androidx.compose.animation.f.createModifier(hogVarCreateChildTransitionInternal, gVar, hVar, null, "Built-in", jm2Var2, i14, 4);
                    if (smbVar2 != null) {
                        jm2Var2.startReplaceGroup(1789227361);
                        androidx.compose.ui.e.a aVar = androidx.compose.ui.e.m0;
                        if ((i7 & 3670016) != 1048576 && ((i7 & 2097152) == 0 || !jm2Var2.changedInstance(smbVar2))) {
                            z = false;
                        }
                        Object objRememberedValue4 = jm2Var2.rememberedValue();
                        if (z || objRememberedValue4 == jm2.a.getEmpty()) {
                            objRememberedValue4 = new a(smbVar2);
                            jm2Var2.updateRememberedValue(objRememberedValue4);
                        }
                        eVarLayout = androidx.compose.ui.layout.h.layout(aVar, (an6) objRememberedValue4);
                        jm2Var2.endReplaceGroup();
                    } else {
                        jm2Var2.startReplaceGroup(1581766416);
                        jm2Var2.endReplaceGroup();
                        eVarLayout = androidx.compose.ui.e.m0;
                    }
                    androidx.compose.ui.e eVarThen = eVar.then(eVarCreateModifier.then(eVarLayout));
                    Object objRememberedValue5 = jm2Var2.rememberedValue();
                    if (objRememberedValue5 == jm2.a.getEmpty()) {
                        objRememberedValue5 = new px(uxVar);
                        jm2Var2.updateRememberedValue(objRememberedValue5);
                    }
                    px pxVar = (px) objRememberedValue5;
                    int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2Var2, 0);
                    wn2 currentCompositionLocalMap = jm2Var2.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2Var2, eVarThen);
                    hm2.a aVar2 = hm2.p;
                    dm6<hm2> constructor = aVar2.getConstructor();
                    if (jm2Var2.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2Var2.startReusableNode();
                    if (jm2Var2.getInserting()) {
                        jm2Var2.createNode(constructor);
                    } else {
                        jm2Var2.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2Var2);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, pxVar, aVar2.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar2.getSetResolvedCompositionLocals());
                    wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar2.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar2.getSetModifier());
                    an6Var.invoke(uxVar, jm2Var2, Integer.valueOf((i7 >> 18) & 112));
                    jm2Var2.endNode();
                    jm2Var2.endReplaceGroup();
                }
                jm2Var2.endReplaceGroup();
            } else {
                jm2VarStartRestartGroup.startReplaceGroup(1790262234);
                jm2VarStartRestartGroup.endReplaceGroup();
                smbVar2 = smbVar4;
                jm2Var2 = jm2VarStartRestartGroup;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            smbVar3 = smbVar2;
        }
        i8e i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(hogVar, gm6Var, eVar, gVar, hVar, wm6Var, smbVar3, an6Var, i2, i3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final wm6<yu4, yu4, Boolean> AnimatedEnterExitImpl$lambda$2(bff<? extends wm6<? super yu4, ? super yu4, Boolean>> bffVar) {
        return (wm6) bffVar.getValue();
    }

    private static final boolean AnimatedEnterExitImpl$lambda$4(bff<Boolean> bffVar) {
        return bffVar.getValue().booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:82:0x0109  */
    /* JADX WARN: Code duplicated, block: B:84:0x010c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0110  */
    /* JADX WARN: Code duplicated, block: B:88:0x0117  */
    /* JADX WARN: Code duplicated, block: B:91:0x0152  */
    /* JADX WARN: Code duplicated, block: B:95:0x015e  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    @sk2(scheme = "[0[0]]")
    @rk2
    public static final void AnimatedVisibility(boolean z, @k1b androidx.compose.ui.e eVar, @k1b androidx.compose.animation.g gVar, @k1b androidx.compose.animation.h hVar, @k1b String str, @dza an6<? super tx, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        androidx.compose.ui.e eVar2;
        int i5;
        androidx.compose.animation.g gVar2;
        int i6;
        int i7;
        androidx.compose.animation.h hVar2;
        int i8;
        int i9;
        String str2;
        int i10;
        int i11;
        androidx.compose.ui.e eVar3;
        androidx.compose.animation.g gVarPlus;
        androidx.compose.animation.h hVarPlus;
        String str3;
        String str4;
        androidx.compose.animation.g gVar3;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(2088733774);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changed(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 == 0) {
            if ((i2 & 48) == 0) {
                eVar2 = eVar;
                i4 |= jm2VarStartRestartGroup.changed(eVar2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    gVar2 = gVar;
                    if (jm2VarStartRestartGroup.changed(gVar2)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i2 & gu1.l) == 0) {
                        hVar2 = hVar;
                        if (jm2VarStartRestartGroup.changed(hVar2)) {
                            i8 = 2048;
                        } else {
                            i8 = 1024;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 16;
                    if (i9 != 0) {
                        if ((i2 & CpioConstants.C_ISBLK) == 0) {
                            str2 = str;
                            if (jm2VarStartRestartGroup.changed(str2)) {
                                i10 = 16384;
                            } else {
                                i10 = 8192;
                            }
                            i4 |= i10;
                        }
                        if ((i3 & 32) != 0) {
                            i4 |= androidx.profileinstaller.d.c.k;
                        } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i4 |= i11;
                        }
                        if ((74899 & i4) == 74898 || !jm2VarStartRestartGroup.getSkipping()) {
                            if (i12 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar2;
                            }
                            if (i5 != 0) {
                                gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                            } else {
                                gVarPlus = gVar2;
                            }
                            if (i7 != 0) {
                                hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                            } else {
                                hVarPlus = hVar2;
                            }
                            if (i9 != 0) {
                                str3 = "AnimatedVisibility";
                            } else {
                                str3 = str2;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                            }
                            hog hogVarUpdateTransition = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                            h hVar3 = h.a;
                            int i13 = i4 << 3;
                            int i14 = (i13 & 57344) | (i13 & androidx.mediarouter.media.j.b) | 48 | (i13 & 7168) | (i4 & 458752);
                            String str5 = str3;
                            AnimatedVisibilityImpl(hogVarUpdateTransition, hVar3, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i14);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            hVar2 = hVarPlus;
                            str4 = str5;
                            gVar3 = gVarPlus;
                        } else {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            eVar3 = eVar2;
                            gVar3 = gVar2;
                            str4 = str2;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new i(z, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                        }
                    }
                    i4 |= CpioConstants.C_ISBLK;
                    str2 = str;
                    if ((i3 & 32) != 0) {
                        i4 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    if ((74899 & i4) == 74898) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                        }
                        hog hogVarUpdateTransition2 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                        h hVar4 = h.a;
                        int i15 = i4 << 3;
                        int i16 = (i15 & 57344) | (i15 & androidx.mediarouter.media.j.b) | 48 | (i15 & 7168) | (i4 & 458752);
                        String str6 = str3;
                        AnimatedVisibilityImpl(hogVarUpdateTransition2, hVar4, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i16);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        hVar2 = hVarPlus;
                        str4 = str6;
                        gVar3 = gVarPlus;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                        }
                        hog hogVarUpdateTransition3 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                        h hVar5 = h.a;
                        int i17 = i4 << 3;
                        int i18 = (i17 & 57344) | (i17 & androidx.mediarouter.media.j.b) | 48 | (i17 & 7168) | (i4 & 458752);
                        String str7 = str3;
                        AnimatedVisibilityImpl(hogVarUpdateTransition3, hVar5, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i18);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        hVar2 = hVarPlus;
                        str4 = str7;
                        gVar3 = gVarPlus;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new i(z, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                    }
                }
                i4 |= gu1.l;
                hVar2 = hVar;
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    if ((74899 & i4) == 74898) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                        }
                        hog hogVarUpdateTransition4 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                        h hVar6 = h.a;
                        int i19 = i4 << 3;
                        int i110 = (i19 & 57344) | (i19 & androidx.mediarouter.media.j.b) | 48 | (i19 & 7168) | (i4 & 458752);
                        String str8 = str3;
                        AnimatedVisibilityImpl(hogVarUpdateTransition4, hVar6, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i110);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        hVar2 = hVarPlus;
                        str4 = str8;
                        gVar3 = gVarPlus;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                        }
                        hog hogVarUpdateTransition5 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                        h hVar7 = h.a;
                        int i111 = i4 << 3;
                        int i112 = (i111 & 57344) | (i111 & androidx.mediarouter.media.j.b) | 48 | (i111 & 7168) | (i4 & 458752);
                        String str9 = str3;
                        AnimatedVisibilityImpl(hogVarUpdateTransition5, hVar7, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i112);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        hVar2 = hVarPlus;
                        str4 = str9;
                        gVar3 = gVarPlus;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new i(z, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                str2 = str;
                if ((i3 & 32) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) == 74898) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    hog hogVarUpdateTransition6 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                    h hVar8 = h.a;
                    int i113 = i4 << 3;
                    int i114 = (i113 & 57344) | (i113 & androidx.mediarouter.media.j.b) | 48 | (i113 & 7168) | (i4 & 458752);
                    String str10 = str3;
                    AnimatedVisibilityImpl(hogVarUpdateTransition6, hVar8, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i114);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str10;
                    gVar3 = gVarPlus;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    hog hogVarUpdateTransition7 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                    h hVar9 = h.a;
                    int i115 = i4 << 3;
                    int i116 = (i115 & 57344) | (i115 & androidx.mediarouter.media.j.b) | 48 | (i115 & 7168) | (i4 & 458752);
                    String str11 = str3;
                    AnimatedVisibilityImpl(hogVarUpdateTransition7, hVar9, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i116);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str11;
                    gVar3 = gVarPlus;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new i(z, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                }
            }
            i4 |= 384;
            gVar2 = gVar;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & gu1.l) == 0) {
                    hVar2 = hVar;
                    if (jm2VarStartRestartGroup.changed(hVar2)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    if ((74899 & i4) == 74898) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                        }
                        hog hogVarUpdateTransition8 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                        h hVar10 = h.a;
                        int i117 = i4 << 3;
                        int i118 = (i117 & 57344) | (i117 & androidx.mediarouter.media.j.b) | 48 | (i117 & 7168) | (i4 & 458752);
                        String str12 = str3;
                        AnimatedVisibilityImpl(hogVarUpdateTransition8, hVar10, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i118);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        hVar2 = hVarPlus;
                        str4 = str12;
                        gVar3 = gVarPlus;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                        }
                        hog hogVarUpdateTransition9 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                        h hVar11 = h.a;
                        int i119 = i4 << 3;
                        int i1110 = (i119 & 57344) | (i119 & androidx.mediarouter.media.j.b) | 48 | (i119 & 7168) | (i4 & 458752);
                        String str13 = str3;
                        AnimatedVisibilityImpl(hogVarUpdateTransition9, hVar11, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1110);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        hVar2 = hVarPlus;
                        str4 = str13;
                        gVar3 = gVarPlus;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new i(z, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                str2 = str;
                if ((i3 & 32) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) == 74898) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    hog hogVarUpdateTransition10 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                    h hVar12 = h.a;
                    int i1111 = i4 << 3;
                    int i1112 = (i1111 & 57344) | (i1111 & androidx.mediarouter.media.j.b) | 48 | (i1111 & 7168) | (i4 & 458752);
                    String str14 = str3;
                    AnimatedVisibilityImpl(hogVarUpdateTransition10, hVar12, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1112);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str14;
                    gVar3 = gVarPlus;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    hog hogVarUpdateTransition11 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                    h hVar13 = h.a;
                    int i1113 = i4 << 3;
                    int i1114 = (i1113 & 57344) | (i1113 & androidx.mediarouter.media.j.b) | 48 | (i1113 & 7168) | (i4 & 458752);
                    String str15 = str3;
                    AnimatedVisibilityImpl(hogVarUpdateTransition11, hVar13, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1114);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str15;
                    gVar3 = gVarPlus;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new i(z, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            hVar2 = hVar;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                if ((i3 & 32) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) == 74898) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    hog hogVarUpdateTransition12 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                    h hVar14 = h.a;
                    int i1115 = i4 << 3;
                    int i1116 = (i1115 & 57344) | (i1115 & androidx.mediarouter.media.j.b) | 48 | (i1115 & 7168) | (i4 & 458752);
                    String str16 = str3;
                    AnimatedVisibilityImpl(hogVarUpdateTransition12, hVar14, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1116);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str16;
                    gVar3 = gVarPlus;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    hog hogVarUpdateTransition13 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                    h hVar15 = h.a;
                    int i1117 = i4 << 3;
                    int i1118 = (i1117 & 57344) | (i1117 & androidx.mediarouter.media.j.b) | 48 | (i1117 & 7168) | (i4 & 458752);
                    String str17 = str3;
                    AnimatedVisibilityImpl(hogVarUpdateTransition13, hVar15, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1118);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str17;
                    gVar3 = gVarPlus;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new i(z, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            str2 = str;
            if ((i3 & 32) != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            if ((74899 & i4) == 74898) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                }
                hog hogVarUpdateTransition14 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                h hVar16 = h.a;
                int i1119 = i4 << 3;
                int i11110 = (i1119 & 57344) | (i1119 & androidx.mediarouter.media.j.b) | 48 | (i1119 & 7168) | (i4 & 458752);
                String str18 = str3;
                AnimatedVisibilityImpl(hogVarUpdateTransition14, hVar16, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i11110);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                hVar2 = hVarPlus;
                str4 = str18;
                gVar3 = gVarPlus;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                }
                hog hogVarUpdateTransition15 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                h hVar17 = h.a;
                int i11111 = i4 << 3;
                int i11112 = (i11111 & 57344) | (i11111 & androidx.mediarouter.media.j.b) | 48 | (i11111 & 7168) | (i4 & 458752);
                String str19 = str3;
                AnimatedVisibilityImpl(hogVarUpdateTransition15, hVar17, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i11112);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                hVar2 = hVarPlus;
                str4 = str19;
                gVar3 = gVarPlus;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new i(z, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
            }
        }
        i4 |= 48;
        eVar2 = eVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                gVar2 = gVar;
                if (jm2VarStartRestartGroup.changed(gVar2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & gu1.l) == 0) {
                    hVar2 = hVar;
                    if (jm2VarStartRestartGroup.changed(hVar2)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    if ((74899 & i4) == 74898) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                        }
                        hog hogVarUpdateTransition16 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                        h hVar18 = h.a;
                        int i11113 = i4 << 3;
                        int i11114 = (i11113 & 57344) | (i11113 & androidx.mediarouter.media.j.b) | 48 | (i11113 & 7168) | (i4 & 458752);
                        String str110 = str3;
                        AnimatedVisibilityImpl(hogVarUpdateTransition16, hVar18, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i11114);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        hVar2 = hVarPlus;
                        str4 = str110;
                        gVar3 = gVarPlus;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                        }
                        hog hogVarUpdateTransition17 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                        h hVar19 = h.a;
                        int i11115 = i4 << 3;
                        int i11116 = (i11115 & 57344) | (i11115 & androidx.mediarouter.media.j.b) | 48 | (i11115 & 7168) | (i4 & 458752);
                        String str111 = str3;
                        AnimatedVisibilityImpl(hogVarUpdateTransition17, hVar19, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i11116);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        hVar2 = hVarPlus;
                        str4 = str111;
                        gVar3 = gVarPlus;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new i(z, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                str2 = str;
                if ((i3 & 32) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) == 74898) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    hog hogVarUpdateTransition18 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                    h hVar110 = h.a;
                    int i11117 = i4 << 3;
                    int i11118 = (i11117 & 57344) | (i11117 & androidx.mediarouter.media.j.b) | 48 | (i11117 & 7168) | (i4 & 458752);
                    String str112 = str3;
                    AnimatedVisibilityImpl(hogVarUpdateTransition18, hVar110, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i11118);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str112;
                    gVar3 = gVarPlus;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    hog hogVarUpdateTransition19 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                    h hVar111 = h.a;
                    int i11119 = i4 << 3;
                    int i111110 = (i11119 & 57344) | (i11119 & androidx.mediarouter.media.j.b) | 48 | (i11119 & 7168) | (i4 & 458752);
                    String str113 = str3;
                    AnimatedVisibilityImpl(hogVarUpdateTransition19, hVar111, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i111110);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str113;
                    gVar3 = gVarPlus;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new i(z, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            hVar2 = hVar;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                if ((i3 & 32) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) == 74898) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    hog hogVarUpdateTransition110 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                    h hVar112 = h.a;
                    int i111111 = i4 << 3;
                    int i111112 = (i111111 & 57344) | (i111111 & androidx.mediarouter.media.j.b) | 48 | (i111111 & 7168) | (i4 & 458752);
                    String str114 = str3;
                    AnimatedVisibilityImpl(hogVarUpdateTransition110, hVar112, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i111112);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str114;
                    gVar3 = gVarPlus;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    hog hogVarUpdateTransition111 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                    h hVar113 = h.a;
                    int i111113 = i4 << 3;
                    int i111114 = (i111113 & 57344) | (i111113 & androidx.mediarouter.media.j.b) | 48 | (i111113 & 7168) | (i4 & 458752);
                    String str115 = str3;
                    AnimatedVisibilityImpl(hogVarUpdateTransition111, hVar113, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i111114);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str115;
                    gVar3 = gVarPlus;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new i(z, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            str2 = str;
            if ((i3 & 32) != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            if ((74899 & i4) == 74898) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                }
                hog hogVarUpdateTransition112 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                h hVar114 = h.a;
                int i111115 = i4 << 3;
                int i111116 = (i111115 & 57344) | (i111115 & androidx.mediarouter.media.j.b) | 48 | (i111115 & 7168) | (i4 & 458752);
                String str116 = str3;
                AnimatedVisibilityImpl(hogVarUpdateTransition112, hVar114, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i111116);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                hVar2 = hVarPlus;
                str4 = str116;
                gVar3 = gVarPlus;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                }
                hog hogVarUpdateTransition113 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                h hVar115 = h.a;
                int i111117 = i4 << 3;
                int i111118 = (i111117 & 57344) | (i111117 & androidx.mediarouter.media.j.b) | 48 | (i111117 & 7168) | (i4 & 458752);
                String str117 = str3;
                AnimatedVisibilityImpl(hogVarUpdateTransition113, hVar115, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i111118);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                hVar2 = hVarPlus;
                str4 = str117;
                gVar3 = gVarPlus;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new i(z, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
            }
        }
        i4 |= 384;
        gVar2 = gVar;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & gu1.l) == 0) {
                hVar2 = hVar;
                if (jm2VarStartRestartGroup.changed(hVar2)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                if ((i3 & 32) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) == 74898) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    hog hogVarUpdateTransition114 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                    h hVar116 = h.a;
                    int i111119 = i4 << 3;
                    int i1111110 = (i111119 & 57344) | (i111119 & androidx.mediarouter.media.j.b) | 48 | (i111119 & 7168) | (i4 & 458752);
                    String str118 = str3;
                    AnimatedVisibilityImpl(hogVarUpdateTransition114, hVar116, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1111110);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str118;
                    gVar3 = gVarPlus;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    hog hogVarUpdateTransition115 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                    h hVar117 = h.a;
                    int i1111111 = i4 << 3;
                    int i1111112 = (i1111111 & 57344) | (i1111111 & androidx.mediarouter.media.j.b) | 48 | (i1111111 & 7168) | (i4 & 458752);
                    String str119 = str3;
                    AnimatedVisibilityImpl(hogVarUpdateTransition115, hVar117, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1111112);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str119;
                    gVar3 = gVarPlus;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new i(z, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            str2 = str;
            if ((i3 & 32) != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            if ((74899 & i4) == 74898) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                }
                hog hogVarUpdateTransition116 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                h hVar118 = h.a;
                int i1111113 = i4 << 3;
                int i1111114 = (i1111113 & 57344) | (i1111113 & androidx.mediarouter.media.j.b) | 48 | (i1111113 & 7168) | (i4 & 458752);
                String str1110 = str3;
                AnimatedVisibilityImpl(hogVarUpdateTransition116, hVar118, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1111114);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                hVar2 = hVarPlus;
                str4 = str1110;
                gVar3 = gVarPlus;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                }
                hog hogVarUpdateTransition117 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                h hVar119 = h.a;
                int i1111115 = i4 << 3;
                int i1111116 = (i1111115 & 57344) | (i1111115 & androidx.mediarouter.media.j.b) | 48 | (i1111115 & 7168) | (i4 & 458752);
                String str1111 = str3;
                AnimatedVisibilityImpl(hogVarUpdateTransition117, hVar119, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1111116);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                hVar2 = hVarPlus;
                str4 = str1111;
                gVar3 = gVarPlus;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new i(z, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
            }
        }
        i4 |= gu1.l;
        hVar2 = hVar;
        i9 = i3 & 16;
        if (i9 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                str2 = str;
                if (jm2VarStartRestartGroup.changed(str2)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i4 |= i10;
            }
            if ((i3 & 32) != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            if ((74899 & i4) == 74898) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                }
                hog hogVarUpdateTransition118 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                h hVar1110 = h.a;
                int i1111117 = i4 << 3;
                int i1111118 = (i1111117 & 57344) | (i1111117 & androidx.mediarouter.media.j.b) | 48 | (i1111117 & 7168) | (i4 & 458752);
                String str1112 = str3;
                AnimatedVisibilityImpl(hogVarUpdateTransition118, hVar1110, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1111118);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                hVar2 = hVarPlus;
                str4 = str1112;
                gVar3 = gVarPlus;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                }
                hog hogVarUpdateTransition119 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
                h hVar1111 = h.a;
                int i1111119 = i4 << 3;
                int i11111110 = (i1111119 & 57344) | (i1111119 & androidx.mediarouter.media.j.b) | 48 | (i1111119 & 7168) | (i4 & 458752);
                String str1113 = str3;
                AnimatedVisibilityImpl(hogVarUpdateTransition119, hVar1111, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i11111110);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                hVar2 = hVarPlus;
                str4 = str1113;
                gVar3 = gVarPlus;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new i(z, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        str2 = str;
        if ((i3 & 32) != 0) {
            i4 |= androidx.profileinstaller.d.c.k;
        } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                i11 = 131072;
            } else {
                i11 = 65536;
            }
            i4 |= i11;
        }
        if ((74899 & i4) == 74898) {
            if (i12 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
            } else {
                gVarPlus = gVar2;
            }
            if (i7 != 0) {
                hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
            } else {
                hVarPlus = hVar2;
            }
            if (i9 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
            }
            hog hogVarUpdateTransition1110 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
            h hVar1112 = h.a;
            int i11111111 = i4 << 3;
            int i11111112 = (i11111111 & 57344) | (i11111111 & androidx.mediarouter.media.j.b) | 48 | (i11111111 & 7168) | (i4 & 458752);
            String str1114 = str3;
            AnimatedVisibilityImpl(hogVarUpdateTransition1110, hVar1112, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i11111112);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            hVar2 = hVarPlus;
            str4 = str1114;
            gVar3 = gVarPlus;
        } else {
            if (i12 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
            } else {
                gVarPlus = gVar2;
            }
            if (i7 != 0) {
                hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
            } else {
                hVarPlus = hVar2;
            }
            if (i9 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(2088733774, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
            }
            hog hogVarUpdateTransition1111 = oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 9) & 112), 0);
            h hVar1113 = h.a;
            int i11111113 = i4 << 3;
            int i11111114 = (i11111113 & 57344) | (i11111113 & androidx.mediarouter.media.j.b) | 48 | (i11111113 & 7168) | (i4 & 458752);
            String str1115 = str3;
            AnimatedVisibilityImpl(hogVarUpdateTransition1111, hVar1113, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i11111114);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            hVar2 = hVarPlus;
            str4 = str1115;
            gVar3 = gVarPlus;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new i(z, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
        }
    }

    @sk2(scheme = "[0[0]]")
    @rk2
    public static final <T> void AnimatedVisibilityImpl(@dza hog<T> hogVar, @dza gm6<? super T, Boolean> gm6Var, @dza androidx.compose.ui.e eVar, @dza androidx.compose.animation.g gVar, @dza androidx.compose.animation.h hVar, @dza an6<? super tx, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(429978603);
        if ((i2 & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(hogVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(eVar) ? 256 : 128;
        }
        if ((i2 & gu1.l) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(gVar) ? 2048 : 1024;
        }
        if ((i2 & CpioConstants.C_ISBLK) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(hVar) ? 16384 : 8192;
        }
        if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(an6Var) ? 131072 : 65536;
        }
        if ((74899 & i3) == 74898 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(429978603, i3, -1, "androidx.compose.animation.AnimatedVisibilityImpl (AnimatedVisibility.kt:693)");
            }
            int i4 = i3 & 112;
            int i5 = i3 & 14;
            boolean z = (i4 == 32) | (i5 == 4);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new q(gm6Var, hogVar);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            AnimatedEnterExitImpl(hogVar, gm6Var, androidx.compose.ui.layout.h.layout(eVar, (an6) objRememberedValue), gVar, hVar, r.a, null, an6Var, jm2VarStartRestartGroup, i4 | 196608 | i5 | (i3 & 7168) | (57344 & i3) | ((i3 << 6) & 29360128), 64);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new s(hogVar, gm6Var, eVar, gVar, hVar, an6Var, i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getExitFinished(hog<yu4> hogVar) {
        yu4 currentState = hogVar.getCurrentState();
        yu4 yu4Var = yu4.PostExit;
        return currentState == yu4Var && hogVar.getTargetState() == yu4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @rk2
    private static final <T> yu4 targetEnterExit(hog<T> hogVar, gm6<? super T, Boolean> gm6Var, T t, jm2 jm2Var, int i2) {
        yu4 yu4Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(361571134, i2, -1, "androidx.compose.animation.targetEnterExit (AnimatedVisibility.kt:855)");
        }
        jm2Var.startMovableGroup(-902048200, hogVar);
        if (hogVar.isSeeking()) {
            jm2Var.startReplaceGroup(2101296683);
            jm2Var.endReplaceGroup();
            if (gm6Var.invoke(t).booleanValue()) {
                yu4Var = yu4.Visible;
            } else {
                yu4Var = gm6Var.invoke(hogVar.getCurrentState()).booleanValue() ? yu4.PostExit : yu4.PreEnter;
            }
        } else {
            jm2Var.startReplaceGroup(2101530516);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = o7f.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            jqa jqaVar = (jqa) objRememberedValue;
            if (gm6Var.invoke(hogVar.getCurrentState()).booleanValue()) {
                jqaVar.setValue(Boolean.TRUE);
            }
            if (gm6Var.invoke(t).booleanValue()) {
                yu4Var = yu4.Visible;
            } else {
                yu4Var = ((Boolean) jqaVar.getValue()).booleanValue() ? yu4.PostExit : yu4.PreEnter;
            }
            jm2Var.endReplaceGroup();
        }
        jm2Var.endMovableGroup();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return yu4Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:82:0x010c  */
    /* JADX WARN: Code duplicated, block: B:84:0x010f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0112  */
    /* JADX WARN: Code duplicated, block: B:88:0x0119  */
    /* JADX WARN: Code duplicated, block: B:91:0x0154  */
    /* JADX WARN: Code duplicated, block: B:95:0x0160  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    @sk2(scheme = "[0[0]]")
    @rk2
    public static final void AnimatedVisibility(@dza xtd xtdVar, boolean z, @k1b androidx.compose.ui.e eVar, @k1b androidx.compose.animation.g gVar, @k1b androidx.compose.animation.h hVar, @k1b String str, @dza an6<? super tx, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        androidx.compose.ui.e eVar2;
        int i5;
        androidx.compose.animation.g gVar2;
        int i6;
        int i7;
        androidx.compose.animation.h hVar2;
        int i8;
        int i9;
        String str2;
        int i10;
        int i11;
        androidx.compose.ui.e eVar3;
        androidx.compose.animation.g gVarPlus;
        androidx.compose.animation.h hVarPlus;
        String str3;
        androidx.compose.ui.e eVar4;
        androidx.compose.animation.g gVar3;
        String str4;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1741346906);
        if ((i3 & 1) != 0) {
            i4 = i2 | 48;
        } else if ((i2 & 48) == 0) {
            i4 = (jm2VarStartRestartGroup.changed(z) ? 32 : 16) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 == 0) {
            if ((i2 & 384) == 0) {
                eVar2 = eVar;
                i4 |= jm2VarStartRestartGroup.changed(eVar2) ? 256 : 128;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & gu1.l) == 0) {
                    gVar2 = gVar;
                    if (jm2VarStartRestartGroup.changed(gVar2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        hVar2 = hVar;
                        if (jm2VarStartRestartGroup.changed(hVar2)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 16;
                    if (i9 != 0) {
                        if ((196608 & i2) == 0) {
                            str2 = str;
                            if (jm2VarStartRestartGroup.changed(str2)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i4 |= i10;
                        }
                        if ((i3 & 32) != 0) {
                            i4 |= 1572864;
                        } else if ((i2 & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                            i4 |= i11;
                        }
                        if ((599185 & i4) != 599184 && jm2VarStartRestartGroup.getSkipping()) {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            eVar4 = eVar2;
                            gVar3 = gVar2;
                            hVarPlus = hVar2;
                            str4 = str2;
                        } else {
                            if (i12 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar2;
                            }
                            if (i5 != 0) {
                                gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                            } else {
                                gVarPlus = gVar2;
                            }
                            if (i7 != 0) {
                                hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                            } else {
                                hVarPlus = hVar2;
                            }
                            if (i9 != 0) {
                                str3 = "AnimatedVisibility";
                            } else {
                                str3 = str2;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                            }
                            int i13 = i4 >> 3;
                            AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i13 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i13 & 458752));
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar4 = eVar3;
                            gVar3 = gVarPlus;
                            str4 = str3;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new k(xtdVar, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                        }
                    }
                    i4 |= androidx.profileinstaller.d.c.k;
                    str2 = str;
                    if ((i3 & 32) != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    if ((599185 & i4) != 599184) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                        }
                        int i14 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i14 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i14 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                        }
                        int i15 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i15 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i15 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new k(xtdVar, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                hVar2 = hVar;
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    if ((599185 & i4) != 599184) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                        }
                        int i16 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i16 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i16 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                        }
                        int i17 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i17 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i17 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new k(xtdVar, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                str2 = str;
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i18 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i18 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i18 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i19 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i19 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i19 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new k(xtdVar, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            gVar2 = gVar;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    hVar2 = hVar;
                    if (jm2VarStartRestartGroup.changed(hVar2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    if ((599185 & i4) != 599184) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                        }
                        int i110 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i110 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i110 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                        }
                        int i111 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i111 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i111 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new k(xtdVar, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                str2 = str;
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i112 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i112 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i112 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i113 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i113 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i113 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new k(xtdVar, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            hVar2 = hVar;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i114 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i114 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i114 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i115 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i115 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i115 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new k(xtdVar, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            str2 = str;
            if ((i3 & 32) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            if ((599185 & i4) != 599184) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                }
                int i116 = i4 >> 3;
                AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i116 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i116 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                }
                int i117 = i4 >> 3;
                AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i117 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i117 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new k(xtdVar, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
            }
        }
        i4 |= 384;
        eVar2 = eVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & gu1.l) == 0) {
                gVar2 = gVar;
                if (jm2VarStartRestartGroup.changed(gVar2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    hVar2 = hVar;
                    if (jm2VarStartRestartGroup.changed(hVar2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    if ((599185 & i4) != 599184) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                        }
                        int i118 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i118 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i118 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                        }
                        int i119 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i119 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i119 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new k(xtdVar, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                str2 = str;
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i1110 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1110 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1110 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i1111 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1111 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1111 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new k(xtdVar, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            hVar2 = hVar;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i1112 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1112 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1112 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i1113 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1113 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1113 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new k(xtdVar, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            str2 = str;
            if ((i3 & 32) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            if ((599185 & i4) != 599184) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                }
                int i1114 = i4 >> 3;
                AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1114 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1114 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                }
                int i1115 = i4 >> 3;
                AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1115 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1115 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new k(xtdVar, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
            }
        }
        i4 |= gu1.l;
        gVar2 = gVar;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                hVar2 = hVar;
                if (jm2VarStartRestartGroup.changed(hVar2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i1116 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1116 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1116 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i1117 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1117 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1117 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new k(xtdVar, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            str2 = str;
            if ((i3 & 32) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            if ((599185 & i4) != 599184) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                }
                int i1118 = i4 >> 3;
                AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1118 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1118 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                }
                int i1119 = i4 >> 3;
                AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1119 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1119 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new k(xtdVar, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        hVar2 = hVar;
        i9 = i3 & 16;
        if (i9 != 0) {
            if ((196608 & i2) == 0) {
                str2 = str;
                if (jm2VarStartRestartGroup.changed(str2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i4 |= i10;
            }
            if ((i3 & 32) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            if ((599185 & i4) != 599184) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                }
                int i11110 = i4 >> 3;
                AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i11110 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i11110 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                }
                int i11111 = i4 >> 3;
                AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i11111 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i11111 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new k(xtdVar, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
            }
        }
        i4 |= androidx.profileinstaller.d.c.k;
        str2 = str;
        if ((i3 & 32) != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                i11 = 1048576;
            } else {
                i11 = 524288;
            }
            i4 |= i11;
        }
        if ((599185 & i4) != 599184) {
            if (i12 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
            } else {
                gVarPlus = gVar2;
            }
            if (i7 != 0) {
                hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
            } else {
                hVarPlus = hVar2;
            }
            if (i9 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
            }
            int i11112 = i4 >> 3;
            AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i11112 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i11112 & 458752));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = eVar3;
            gVar3 = gVarPlus;
            str4 = str3;
        } else {
            if (i12 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null));
            } else {
                gVarPlus = gVar2;
            }
            if (i7 != 0) {
                hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null));
            } else {
                hVarPlus = hVar2;
            }
            if (i9 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1741346906, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
            }
            int i11113 = i4 >> 3;
            AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i11113 & 14) | ((i4 >> 12) & 112), 0), j.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i11113 & 458752));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = eVar3;
            gVar3 = gVarPlus;
            str4 = str3;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new k(xtdVar, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:82:0x010c  */
    /* JADX WARN: Code duplicated, block: B:84:0x010f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0112  */
    /* JADX WARN: Code duplicated, block: B:88:0x0119  */
    /* JADX WARN: Code duplicated, block: B:91:0x0154  */
    /* JADX WARN: Code duplicated, block: B:95:0x0160  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    @sk2(scheme = "[0[0]]")
    @rk2
    public static final void AnimatedVisibility(@dza gb2 gb2Var, boolean z, @k1b androidx.compose.ui.e eVar, @k1b androidx.compose.animation.g gVar, @k1b androidx.compose.animation.h hVar, @k1b String str, @dza an6<? super tx, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        androidx.compose.ui.e eVar2;
        int i5;
        androidx.compose.animation.g gVar2;
        int i6;
        int i7;
        androidx.compose.animation.h hVar2;
        int i8;
        int i9;
        String str2;
        int i10;
        int i11;
        androidx.compose.ui.e eVar3;
        androidx.compose.animation.g gVarPlus;
        androidx.compose.animation.h hVarPlus;
        String str3;
        androidx.compose.ui.e eVar4;
        androidx.compose.animation.g gVar3;
        String str4;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(1766503102);
        if ((i3 & 1) != 0) {
            i4 = i2 | 48;
        } else if ((i2 & 48) == 0) {
            i4 = (jm2VarStartRestartGroup.changed(z) ? 32 : 16) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 == 0) {
            if ((i2 & 384) == 0) {
                eVar2 = eVar;
                i4 |= jm2VarStartRestartGroup.changed(eVar2) ? 256 : 128;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & gu1.l) == 0) {
                    gVar2 = gVar;
                    if (jm2VarStartRestartGroup.changed(gVar2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        hVar2 = hVar;
                        if (jm2VarStartRestartGroup.changed(hVar2)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 16;
                    if (i9 != 0) {
                        if ((196608 & i2) == 0) {
                            str2 = str;
                            if (jm2VarStartRestartGroup.changed(str2)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i4 |= i10;
                        }
                        if ((i3 & 32) != 0) {
                            i4 |= 1572864;
                        } else if ((i2 & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                            i4 |= i11;
                        }
                        if ((599185 & i4) != 599184 && jm2VarStartRestartGroup.getSkipping()) {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            eVar4 = eVar2;
                            gVar3 = gVar2;
                            hVarPlus = hVar2;
                            str4 = str2;
                        } else {
                            if (i12 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar2;
                            }
                            if (i5 != 0) {
                                gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                            } else {
                                gVarPlus = gVar2;
                            }
                            if (i7 != 0) {
                                hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                            } else {
                                hVarPlus = hVar2;
                            }
                            if (i9 != 0) {
                                str3 = "AnimatedVisibility";
                            } else {
                                str3 = str2;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                            }
                            int i13 = i4 >> 3;
                            AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i13 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i13 & 458752));
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar4 = eVar3;
                            gVar3 = gVarPlus;
                            str4 = str3;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new m(gb2Var, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                        }
                    }
                    i4 |= androidx.profileinstaller.d.c.k;
                    str2 = str;
                    if ((i3 & 32) != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    if ((599185 & i4) != 599184) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                        }
                        int i14 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i14 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i14 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                        }
                        int i15 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i15 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i15 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new m(gb2Var, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                hVar2 = hVar;
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    if ((599185 & i4) != 599184) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                        }
                        int i16 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i16 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i16 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                        }
                        int i17 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i17 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i17 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new m(gb2Var, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                str2 = str;
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i18 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i18 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i18 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i19 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i19 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i19 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new m(gb2Var, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            gVar2 = gVar;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    hVar2 = hVar;
                    if (jm2VarStartRestartGroup.changed(hVar2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    if ((599185 & i4) != 599184) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                        }
                        int i110 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i110 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i110 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                        }
                        int i111 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i111 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i111 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new m(gb2Var, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                str2 = str;
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i112 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i112 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i112 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i113 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i113 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i113 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new m(gb2Var, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            hVar2 = hVar;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i114 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i114 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i114 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i115 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i115 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i115 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new m(gb2Var, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            str2 = str;
            if ((i3 & 32) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            if ((599185 & i4) != 599184) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                }
                int i116 = i4 >> 3;
                AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i116 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i116 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                }
                int i117 = i4 >> 3;
                AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i117 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i117 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new m(gb2Var, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
            }
        }
        i4 |= 384;
        eVar2 = eVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & gu1.l) == 0) {
                gVar2 = gVar;
                if (jm2VarStartRestartGroup.changed(gVar2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    hVar2 = hVar;
                    if (jm2VarStartRestartGroup.changed(hVar2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    if ((599185 & i4) != 599184) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                        }
                        int i118 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i118 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i118 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                        }
                        int i119 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i119 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i119 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new m(gb2Var, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                str2 = str;
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i1110 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1110 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1110 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i1111 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1111 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1111 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new m(gb2Var, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            hVar2 = hVar;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i1112 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1112 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1112 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i1113 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1113 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1113 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new m(gb2Var, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            str2 = str;
            if ((i3 & 32) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            if ((599185 & i4) != 599184) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                }
                int i1114 = i4 >> 3;
                AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1114 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1114 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                }
                int i1115 = i4 >> 3;
                AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1115 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1115 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new m(gb2Var, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
            }
        }
        i4 |= gu1.l;
        gVar2 = gVar;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                hVar2 = hVar;
                if (jm2VarStartRestartGroup.changed(hVar2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i1116 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1116 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1116 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i1117 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1117 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1117 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new m(gb2Var, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            str2 = str;
            if ((i3 & 32) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            if ((599185 & i4) != 599184) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                }
                int i1118 = i4 >> 3;
                AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1118 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1118 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                }
                int i1119 = i4 >> 3;
                AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i1119 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1119 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new m(gb2Var, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        hVar2 = hVar;
        i9 = i3 & 16;
        if (i9 != 0) {
            if ((196608 & i2) == 0) {
                str2 = str;
                if (jm2VarStartRestartGroup.changed(str2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i4 |= i10;
            }
            if ((i3 & 32) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            if ((599185 & i4) != 599184) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                }
                int i11110 = i4 >> 3;
                AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i11110 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i11110 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                }
                int i11111 = i4 >> 3;
                AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i11111 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i11111 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new m(gb2Var, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
            }
        }
        i4 |= androidx.profileinstaller.d.c.k;
        str2 = str;
        if ((i3 & 32) != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                i11 = 1048576;
            } else {
                i11 = 524288;
            }
            i4 |= i11;
        }
        if ((599185 & i4) != 599184) {
            if (i12 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
            } else {
                gVarPlus = gVar2;
            }
            if (i7 != 0) {
                hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
            } else {
                hVarPlus = hVar2;
            }
            if (i9 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
            }
            int i11112 = i4 >> 3;
            AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i11112 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i11112 & 458752));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = eVar3;
            gVar3 = gVarPlus;
            str4 = str3;
        } else {
            if (i12 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null));
            } else {
                gVarPlus = gVar2;
            }
            if (i7 != 0) {
                hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null));
            } else {
                hVarPlus = hVar2;
            }
            if (i9 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1766503102, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
            }
            int i11113 = i4 >> 3;
            AnimatedVisibilityImpl(oog.updateTransition(Boolean.valueOf(z), str3, jm2VarStartRestartGroup, (i11113 & 14) | ((i4 >> 12) & 112), 0), l.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i11113 & 458752));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = eVar3;
            gVar3 = gVarPlus;
            str4 = str3;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new m(gb2Var, z, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x0055  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0070  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x008b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x0096  */
    /* JADX WARN: Code duplicated, block: B:62:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00af  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00be  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:85:0x010d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0110  */
    /* JADX WARN: Code duplicated, block: B:88:0x0114  */
    /* JADX WARN: Code duplicated, block: B:91:0x011b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0155  */
    /* JADX WARN: Code duplicated, block: B:98:0x0161  */
    @sk2(scheme = "[0[0]]")
    @rk2
    public static final void AnimatedVisibility(@dza lqa<Boolean> lqaVar, @k1b androidx.compose.ui.e eVar, @k1b androidx.compose.animation.g gVar, @k1b androidx.compose.animation.h hVar, @k1b String str, @dza an6<? super tx, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        androidx.compose.ui.e eVar2;
        int i5;
        androidx.compose.animation.g gVar2;
        int i6;
        int i7;
        androidx.compose.animation.h hVar2;
        int i8;
        int i9;
        String str2;
        int i10;
        int i11;
        androidx.compose.ui.e eVar3;
        androidx.compose.animation.g gVarPlus;
        androidx.compose.animation.h hVarPlus;
        String str3;
        String str4;
        androidx.compose.animation.g gVar3;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-222898426);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? jm2VarStartRestartGroup.changed(lqaVar) : jm2VarStartRestartGroup.changedInstance(lqaVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 == 0) {
            if ((i2 & 48) == 0) {
                eVar2 = eVar;
                i4 |= jm2VarStartRestartGroup.changed(eVar2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    gVar2 = gVar;
                    if (jm2VarStartRestartGroup.changed(gVar2)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i2 & gu1.l) == 0) {
                        hVar2 = hVar;
                        if (jm2VarStartRestartGroup.changed(hVar2)) {
                            i8 = 2048;
                        } else {
                            i8 = 1024;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 16;
                    if (i9 != 0) {
                        if ((i2 & CpioConstants.C_ISBLK) == 0) {
                            str2 = str;
                            if (jm2VarStartRestartGroup.changed(str2)) {
                                i10 = 16384;
                            } else {
                                i10 = 8192;
                            }
                            i4 |= i10;
                        }
                        if ((i3 & 32) != 0) {
                            i4 |= androidx.profileinstaller.d.c.k;
                        } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i4 |= i11;
                        }
                        if ((74899 & i4) != 74898 && jm2VarStartRestartGroup.getSkipping()) {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            eVar3 = eVar2;
                            gVar3 = gVar2;
                            str4 = str2;
                        } else {
                            if (i12 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar2;
                            }
                            if (i5 != 0) {
                                gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                            } else {
                                gVarPlus = gVar2;
                            }
                            if (i7 != 0) {
                                hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                            } else {
                                hVarPlus = hVar2;
                            }
                            if (i9 != 0) {
                                str3 = "AnimatedVisibility";
                            } else {
                                str3 = str2;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                            }
                            hog hogVarRememberTransition = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                            n nVar = n.a;
                            int i13 = i4 << 3;
                            int i14 = (i13 & 57344) | (i13 & androidx.mediarouter.media.j.b) | 48 | (i13 & 7168) | (i4 & 458752);
                            String str5 = str3;
                            AnimatedVisibilityImpl(hogVarRememberTransition, nVar, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i14);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            hVar2 = hVarPlus;
                            str4 = str5;
                            gVar3 = gVarPlus;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new o(lqaVar, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                        }
                    }
                    i4 |= CpioConstants.C_ISBLK;
                    str2 = str;
                    if ((i3 & 32) != 0) {
                        i4 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    if ((74899 & i4) != 74898) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                        }
                        hog hogVarRememberTransition2 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                        n nVar2 = n.a;
                        int i15 = i4 << 3;
                        int i16 = (i15 & 57344) | (i15 & androidx.mediarouter.media.j.b) | 48 | (i15 & 7168) | (i4 & 458752);
                        String str6 = str3;
                        AnimatedVisibilityImpl(hogVarRememberTransition2, nVar2, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i16);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        hVar2 = hVarPlus;
                        str4 = str6;
                        gVar3 = gVarPlus;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                        }
                        hog hogVarRememberTransition3 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                        n nVar3 = n.a;
                        int i17 = i4 << 3;
                        int i18 = (i17 & 57344) | (i17 & androidx.mediarouter.media.j.b) | 48 | (i17 & 7168) | (i4 & 458752);
                        String str7 = str3;
                        AnimatedVisibilityImpl(hogVarRememberTransition3, nVar3, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i18);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        hVar2 = hVarPlus;
                        str4 = str7;
                        gVar3 = gVarPlus;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new o(lqaVar, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                    }
                }
                i4 |= gu1.l;
                hVar2 = hVar;
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    if ((74899 & i4) != 74898) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                        }
                        hog hogVarRememberTransition4 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                        n nVar4 = n.a;
                        int i19 = i4 << 3;
                        int i110 = (i19 & 57344) | (i19 & androidx.mediarouter.media.j.b) | 48 | (i19 & 7168) | (i4 & 458752);
                        String str8 = str3;
                        AnimatedVisibilityImpl(hogVarRememberTransition4, nVar4, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i110);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        hVar2 = hVarPlus;
                        str4 = str8;
                        gVar3 = gVarPlus;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                        }
                        hog hogVarRememberTransition5 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                        n nVar5 = n.a;
                        int i111 = i4 << 3;
                        int i112 = (i111 & 57344) | (i111 & androidx.mediarouter.media.j.b) | 48 | (i111 & 7168) | (i4 & 458752);
                        String str9 = str3;
                        AnimatedVisibilityImpl(hogVarRememberTransition5, nVar5, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i112);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        hVar2 = hVarPlus;
                        str4 = str9;
                        gVar3 = gVarPlus;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new o(lqaVar, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                str2 = str;
                if ((i3 & 32) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) != 74898) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    hog hogVarRememberTransition6 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                    n nVar6 = n.a;
                    int i113 = i4 << 3;
                    int i114 = (i113 & 57344) | (i113 & androidx.mediarouter.media.j.b) | 48 | (i113 & 7168) | (i4 & 458752);
                    String str10 = str3;
                    AnimatedVisibilityImpl(hogVarRememberTransition6, nVar6, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i114);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str10;
                    gVar3 = gVarPlus;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    hog hogVarRememberTransition7 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                    n nVar7 = n.a;
                    int i115 = i4 << 3;
                    int i116 = (i115 & 57344) | (i115 & androidx.mediarouter.media.j.b) | 48 | (i115 & 7168) | (i4 & 458752);
                    String str11 = str3;
                    AnimatedVisibilityImpl(hogVarRememberTransition7, nVar7, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i116);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str11;
                    gVar3 = gVarPlus;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new o(lqaVar, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                }
            }
            i4 |= 384;
            gVar2 = gVar;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & gu1.l) == 0) {
                    hVar2 = hVar;
                    if (jm2VarStartRestartGroup.changed(hVar2)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    if ((74899 & i4) != 74898) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                        }
                        hog hogVarRememberTransition8 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                        n nVar8 = n.a;
                        int i117 = i4 << 3;
                        int i118 = (i117 & 57344) | (i117 & androidx.mediarouter.media.j.b) | 48 | (i117 & 7168) | (i4 & 458752);
                        String str12 = str3;
                        AnimatedVisibilityImpl(hogVarRememberTransition8, nVar8, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i118);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        hVar2 = hVarPlus;
                        str4 = str12;
                        gVar3 = gVarPlus;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                        }
                        hog hogVarRememberTransition9 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                        n nVar9 = n.a;
                        int i119 = i4 << 3;
                        int i1110 = (i119 & 57344) | (i119 & androidx.mediarouter.media.j.b) | 48 | (i119 & 7168) | (i4 & 458752);
                        String str13 = str3;
                        AnimatedVisibilityImpl(hogVarRememberTransition9, nVar9, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1110);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        hVar2 = hVarPlus;
                        str4 = str13;
                        gVar3 = gVarPlus;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new o(lqaVar, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                str2 = str;
                if ((i3 & 32) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) != 74898) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    hog hogVarRememberTransition10 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                    n nVar10 = n.a;
                    int i1111 = i4 << 3;
                    int i1112 = (i1111 & 57344) | (i1111 & androidx.mediarouter.media.j.b) | 48 | (i1111 & 7168) | (i4 & 458752);
                    String str14 = str3;
                    AnimatedVisibilityImpl(hogVarRememberTransition10, nVar10, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1112);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str14;
                    gVar3 = gVarPlus;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    hog hogVarRememberTransition11 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                    n nVar11 = n.a;
                    int i1113 = i4 << 3;
                    int i1114 = (i1113 & 57344) | (i1113 & androidx.mediarouter.media.j.b) | 48 | (i1113 & 7168) | (i4 & 458752);
                    String str15 = str3;
                    AnimatedVisibilityImpl(hogVarRememberTransition11, nVar11, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1114);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str15;
                    gVar3 = gVarPlus;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new o(lqaVar, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            hVar2 = hVar;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                if ((i3 & 32) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) != 74898) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    hog hogVarRememberTransition12 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                    n nVar12 = n.a;
                    int i1115 = i4 << 3;
                    int i1116 = (i1115 & 57344) | (i1115 & androidx.mediarouter.media.j.b) | 48 | (i1115 & 7168) | (i4 & 458752);
                    String str16 = str3;
                    AnimatedVisibilityImpl(hogVarRememberTransition12, nVar12, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1116);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str16;
                    gVar3 = gVarPlus;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    hog hogVarRememberTransition13 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                    n nVar13 = n.a;
                    int i1117 = i4 << 3;
                    int i1118 = (i1117 & 57344) | (i1117 & androidx.mediarouter.media.j.b) | 48 | (i1117 & 7168) | (i4 & 458752);
                    String str17 = str3;
                    AnimatedVisibilityImpl(hogVarRememberTransition13, nVar13, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1118);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str17;
                    gVar3 = gVarPlus;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new o(lqaVar, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            str2 = str;
            if ((i3 & 32) != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            if ((74899 & i4) != 74898) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                }
                hog hogVarRememberTransition14 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                n nVar14 = n.a;
                int i1119 = i4 << 3;
                int i11110 = (i1119 & 57344) | (i1119 & androidx.mediarouter.media.j.b) | 48 | (i1119 & 7168) | (i4 & 458752);
                String str18 = str3;
                AnimatedVisibilityImpl(hogVarRememberTransition14, nVar14, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i11110);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                hVar2 = hVarPlus;
                str4 = str18;
                gVar3 = gVarPlus;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                }
                hog hogVarRememberTransition15 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                n nVar15 = n.a;
                int i11111 = i4 << 3;
                int i11112 = (i11111 & 57344) | (i11111 & androidx.mediarouter.media.j.b) | 48 | (i11111 & 7168) | (i4 & 458752);
                String str19 = str3;
                AnimatedVisibilityImpl(hogVarRememberTransition15, nVar15, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i11112);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                hVar2 = hVarPlus;
                str4 = str19;
                gVar3 = gVarPlus;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new o(lqaVar, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
            }
        }
        i4 |= 48;
        eVar2 = eVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                gVar2 = gVar;
                if (jm2VarStartRestartGroup.changed(gVar2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & gu1.l) == 0) {
                    hVar2 = hVar;
                    if (jm2VarStartRestartGroup.changed(hVar2)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    if ((74899 & i4) != 74898) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                        }
                        hog hogVarRememberTransition16 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                        n nVar16 = n.a;
                        int i11113 = i4 << 3;
                        int i11114 = (i11113 & 57344) | (i11113 & androidx.mediarouter.media.j.b) | 48 | (i11113 & 7168) | (i4 & 458752);
                        String str110 = str3;
                        AnimatedVisibilityImpl(hogVarRememberTransition16, nVar16, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i11114);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        hVar2 = hVarPlus;
                        str4 = str110;
                        gVar3 = gVarPlus;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                        }
                        hog hogVarRememberTransition17 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                        n nVar17 = n.a;
                        int i11115 = i4 << 3;
                        int i11116 = (i11115 & 57344) | (i11115 & androidx.mediarouter.media.j.b) | 48 | (i11115 & 7168) | (i4 & 458752);
                        String str111 = str3;
                        AnimatedVisibilityImpl(hogVarRememberTransition17, nVar17, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i11116);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        hVar2 = hVarPlus;
                        str4 = str111;
                        gVar3 = gVarPlus;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new o(lqaVar, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                str2 = str;
                if ((i3 & 32) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) != 74898) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    hog hogVarRememberTransition18 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                    n nVar18 = n.a;
                    int i11117 = i4 << 3;
                    int i11118 = (i11117 & 57344) | (i11117 & androidx.mediarouter.media.j.b) | 48 | (i11117 & 7168) | (i4 & 458752);
                    String str112 = str3;
                    AnimatedVisibilityImpl(hogVarRememberTransition18, nVar18, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i11118);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str112;
                    gVar3 = gVarPlus;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    hog hogVarRememberTransition19 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                    n nVar19 = n.a;
                    int i11119 = i4 << 3;
                    int i111110 = (i11119 & 57344) | (i11119 & androidx.mediarouter.media.j.b) | 48 | (i11119 & 7168) | (i4 & 458752);
                    String str113 = str3;
                    AnimatedVisibilityImpl(hogVarRememberTransition19, nVar19, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i111110);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str113;
                    gVar3 = gVarPlus;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new o(lqaVar, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            hVar2 = hVar;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                if ((i3 & 32) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) != 74898) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    hog hogVarRememberTransition110 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                    n nVar110 = n.a;
                    int i111111 = i4 << 3;
                    int i111112 = (i111111 & 57344) | (i111111 & androidx.mediarouter.media.j.b) | 48 | (i111111 & 7168) | (i4 & 458752);
                    String str114 = str3;
                    AnimatedVisibilityImpl(hogVarRememberTransition110, nVar110, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i111112);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str114;
                    gVar3 = gVarPlus;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    hog hogVarRememberTransition111 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                    n nVar111 = n.a;
                    int i111113 = i4 << 3;
                    int i111114 = (i111113 & 57344) | (i111113 & androidx.mediarouter.media.j.b) | 48 | (i111113 & 7168) | (i4 & 458752);
                    String str115 = str3;
                    AnimatedVisibilityImpl(hogVarRememberTransition111, nVar111, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i111114);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str115;
                    gVar3 = gVarPlus;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new o(lqaVar, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            str2 = str;
            if ((i3 & 32) != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            if ((74899 & i4) != 74898) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                }
                hog hogVarRememberTransition112 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                n nVar112 = n.a;
                int i111115 = i4 << 3;
                int i111116 = (i111115 & 57344) | (i111115 & androidx.mediarouter.media.j.b) | 48 | (i111115 & 7168) | (i4 & 458752);
                String str116 = str3;
                AnimatedVisibilityImpl(hogVarRememberTransition112, nVar112, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i111116);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                hVar2 = hVarPlus;
                str4 = str116;
                gVar3 = gVarPlus;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                }
                hog hogVarRememberTransition113 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                n nVar113 = n.a;
                int i111117 = i4 << 3;
                int i111118 = (i111117 & 57344) | (i111117 & androidx.mediarouter.media.j.b) | 48 | (i111117 & 7168) | (i4 & 458752);
                String str117 = str3;
                AnimatedVisibilityImpl(hogVarRememberTransition113, nVar113, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i111118);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                hVar2 = hVarPlus;
                str4 = str117;
                gVar3 = gVarPlus;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new o(lqaVar, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
            }
        }
        i4 |= 384;
        gVar2 = gVar;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & gu1.l) == 0) {
                hVar2 = hVar;
                if (jm2VarStartRestartGroup.changed(hVar2)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                if ((i3 & 32) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) != 74898) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    hog hogVarRememberTransition114 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                    n nVar114 = n.a;
                    int i111119 = i4 << 3;
                    int i1111110 = (i111119 & 57344) | (i111119 & androidx.mediarouter.media.j.b) | 48 | (i111119 & 7168) | (i4 & 458752);
                    String str118 = str3;
                    AnimatedVisibilityImpl(hogVarRememberTransition114, nVar114, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1111110);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str118;
                    gVar3 = gVarPlus;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    hog hogVarRememberTransition115 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                    n nVar115 = n.a;
                    int i1111111 = i4 << 3;
                    int i1111112 = (i1111111 & 57344) | (i1111111 & androidx.mediarouter.media.j.b) | 48 | (i1111111 & 7168) | (i4 & 458752);
                    String str119 = str3;
                    AnimatedVisibilityImpl(hogVarRememberTransition115, nVar115, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1111112);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    hVar2 = hVarPlus;
                    str4 = str119;
                    gVar3 = gVarPlus;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new o(lqaVar, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            str2 = str;
            if ((i3 & 32) != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            if ((74899 & i4) != 74898) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                }
                hog hogVarRememberTransition116 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                n nVar116 = n.a;
                int i1111113 = i4 << 3;
                int i1111114 = (i1111113 & 57344) | (i1111113 & androidx.mediarouter.media.j.b) | 48 | (i1111113 & 7168) | (i4 & 458752);
                String str1110 = str3;
                AnimatedVisibilityImpl(hogVarRememberTransition116, nVar116, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1111114);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                hVar2 = hVarPlus;
                str4 = str1110;
                gVar3 = gVarPlus;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                }
                hog hogVarRememberTransition117 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                n nVar117 = n.a;
                int i1111115 = i4 << 3;
                int i1111116 = (i1111115 & 57344) | (i1111115 & androidx.mediarouter.media.j.b) | 48 | (i1111115 & 7168) | (i4 & 458752);
                String str1111 = str3;
                AnimatedVisibilityImpl(hogVarRememberTransition117, nVar117, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1111116);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                hVar2 = hVarPlus;
                str4 = str1111;
                gVar3 = gVarPlus;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new o(lqaVar, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
            }
        }
        i4 |= gu1.l;
        hVar2 = hVar;
        i9 = i3 & 16;
        if (i9 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                str2 = str;
                if (jm2VarStartRestartGroup.changed(str2)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i4 |= i10;
            }
            if ((i3 & 32) != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            if ((74899 & i4) != 74898) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                }
                hog hogVarRememberTransition118 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                n nVar118 = n.a;
                int i1111117 = i4 << 3;
                int i1111118 = (i1111117 & 57344) | (i1111117 & androidx.mediarouter.media.j.b) | 48 | (i1111117 & 7168) | (i4 & 458752);
                String str1112 = str3;
                AnimatedVisibilityImpl(hogVarRememberTransition118, nVar118, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i1111118);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                hVar2 = hVarPlus;
                str4 = str1112;
                gVar3 = gVarPlus;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                }
                hog hogVarRememberTransition119 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
                n nVar119 = n.a;
                int i1111119 = i4 << 3;
                int i11111110 = (i1111119 & 57344) | (i1111119 & androidx.mediarouter.media.j.b) | 48 | (i1111119 & 7168) | (i4 & 458752);
                String str1113 = str3;
                AnimatedVisibilityImpl(hogVarRememberTransition119, nVar119, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i11111110);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                hVar2 = hVarPlus;
                str4 = str1113;
                gVar3 = gVarPlus;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new o(lqaVar, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        str2 = str;
        if ((i3 & 32) != 0) {
            i4 |= androidx.profileinstaller.d.c.k;
        } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                i11 = 131072;
            } else {
                i11 = 65536;
            }
            i4 |= i11;
        }
        if ((74899 & i4) != 74898) {
            if (i12 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
            } else {
                gVarPlus = gVar2;
            }
            if (i7 != 0) {
                hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
            } else {
                hVarPlus = hVar2;
            }
            if (i9 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
            }
            hog hogVarRememberTransition1110 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
            n nVar1110 = n.a;
            int i11111111 = i4 << 3;
            int i11111112 = (i11111111 & 57344) | (i11111111 & androidx.mediarouter.media.j.b) | 48 | (i11111111 & 7168) | (i4 & 458752);
            String str1114 = str3;
            AnimatedVisibilityImpl(hogVarRememberTransition1110, nVar1110, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i11111112);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            hVar2 = hVarPlus;
            str4 = str1114;
            gVar3 = gVarPlus;
        } else {
            if (i12 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
            } else {
                gVarPlus = gVar2;
            }
            if (i7 != 0) {
                hVarPlus = androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null));
            } else {
                hVarPlus = hVar2;
            }
            if (i9 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-222898426, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
            }
            hog hogVarRememberTransition1111 = oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i4 & 14) | ((i4 >> 9) & 112), 0);
            n nVar1111 = n.a;
            int i11111113 = i4 << 3;
            int i11111114 = (i11111113 & 57344) | (i11111113 & androidx.mediarouter.media.j.b) | 48 | (i11111113 & 7168) | (i4 & 458752);
            String str1115 = str3;
            AnimatedVisibilityImpl(hogVarRememberTransition1111, nVar1111, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, i11111114);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            hVar2 = hVarPlus;
            str4 = str1115;
            gVar3 = gVarPlus;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new o(lqaVar, eVar3, gVar3, hVar2, str4, an6Var, i2, i3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x008d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00db  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:85:0x0110  */
    /* JADX WARN: Code duplicated, block: B:87:0x0113  */
    /* JADX WARN: Code duplicated, block: B:88:0x0116  */
    /* JADX WARN: Code duplicated, block: B:91:0x011d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0157  */
    /* JADX WARN: Code duplicated, block: B:98:0x0163  */
    @sk2(scheme = "[0[0]]")
    @rk2
    public static final void AnimatedVisibility(@dza xtd xtdVar, @dza lqa<Boolean> lqaVar, @k1b androidx.compose.ui.e eVar, @k1b androidx.compose.animation.g gVar, @k1b androidx.compose.animation.h hVar, @k1b String str, @dza an6<? super tx, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        androidx.compose.ui.e eVar2;
        int i5;
        androidx.compose.animation.g gVar2;
        int i6;
        int i7;
        androidx.compose.animation.h hVar2;
        int i8;
        int i9;
        String str2;
        int i10;
        int i11;
        androidx.compose.ui.e eVar3;
        androidx.compose.animation.g gVarPlus;
        androidx.compose.animation.h hVarPlus;
        String str3;
        androidx.compose.ui.e eVar4;
        androidx.compose.animation.g gVar3;
        String str4;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(836509870);
        if ((i3 & 1) != 0) {
            i4 = i2 | 48;
        } else if ((i2 & 48) == 0) {
            i4 = ((i2 & 64) == 0 ? jm2VarStartRestartGroup.changed(lqaVar) : jm2VarStartRestartGroup.changedInstance(lqaVar) ? 32 : 16) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 == 0) {
            if ((i2 & 384) == 0) {
                eVar2 = eVar;
                i4 |= jm2VarStartRestartGroup.changed(eVar2) ? 256 : 128;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & gu1.l) == 0) {
                    gVar2 = gVar;
                    if (jm2VarStartRestartGroup.changed(gVar2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        hVar2 = hVar;
                        if (jm2VarStartRestartGroup.changed(hVar2)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 16;
                    if (i9 != 0) {
                        if ((196608 & i2) == 0) {
                            str2 = str;
                            if (jm2VarStartRestartGroup.changed(str2)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i4 |= i10;
                        }
                        if ((i3 & 32) != 0) {
                            i4 |= 1572864;
                        } else if ((i2 & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                            i4 |= i11;
                        }
                        if ((599185 & i4) != 599184 && jm2VarStartRestartGroup.getSkipping()) {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            eVar4 = eVar2;
                            gVar3 = gVar2;
                            hVarPlus = hVar2;
                            str4 = str2;
                        } else {
                            if (i12 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar2;
                            }
                            if (i5 != 0) {
                                gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                            } else {
                                gVarPlus = gVar2;
                            }
                            if (i7 != 0) {
                                hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                            } else {
                                hVarPlus = hVar2;
                            }
                            if (i9 != 0) {
                                str3 = "AnimatedVisibility";
                            } else {
                                str3 = str2;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                            }
                            int i13 = i4 >> 3;
                            AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i13 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i13 & 458752));
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar4 = eVar3;
                            gVar3 = gVarPlus;
                            str4 = str3;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new d(xtdVar, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                        }
                    }
                    i4 |= androidx.profileinstaller.d.c.k;
                    str2 = str;
                    if ((i3 & 32) != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    if ((599185 & i4) != 599184) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                        }
                        int i14 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i14 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i14 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                        }
                        int i15 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i15 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i15 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new d(xtdVar, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                hVar2 = hVar;
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    if ((599185 & i4) != 599184) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                        }
                        int i16 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i16 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i16 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                        }
                        int i17 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i17 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i17 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new d(xtdVar, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                str2 = str;
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i18 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i18 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i18 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i19 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i19 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i19 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(xtdVar, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            gVar2 = gVar;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    hVar2 = hVar;
                    if (jm2VarStartRestartGroup.changed(hVar2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    if ((599185 & i4) != 599184) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                        }
                        int i110 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i110 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i110 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                        }
                        int i111 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i111 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i111 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new d(xtdVar, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                str2 = str;
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i112 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i112 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i112 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i113 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i113 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i113 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(xtdVar, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            hVar2 = hVar;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i114 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i114 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i114 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i115 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i115 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i115 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(xtdVar, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            str2 = str;
            if ((i3 & 32) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            if ((599185 & i4) != 599184) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                }
                int i116 = i4 >> 3;
                AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i116 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i116 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                }
                int i117 = i4 >> 3;
                AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i117 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i117 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new d(xtdVar, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
            }
        }
        i4 |= 384;
        eVar2 = eVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & gu1.l) == 0) {
                gVar2 = gVar;
                if (jm2VarStartRestartGroup.changed(gVar2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    hVar2 = hVar;
                    if (jm2VarStartRestartGroup.changed(hVar2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    if ((599185 & i4) != 599184) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                        }
                        int i118 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i118 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i118 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                        }
                        int i119 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i119 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i119 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new d(xtdVar, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                str2 = str;
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i1110 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1110 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1110 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i1111 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1111 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1111 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(xtdVar, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            hVar2 = hVar;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i1112 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1112 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1112 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i1113 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1113 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1113 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(xtdVar, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            str2 = str;
            if ((i3 & 32) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            if ((599185 & i4) != 599184) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                }
                int i1114 = i4 >> 3;
                AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1114 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1114 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                }
                int i1115 = i4 >> 3;
                AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1115 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1115 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new d(xtdVar, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
            }
        }
        i4 |= gu1.l;
        gVar2 = gVar;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                hVar2 = hVar;
                if (jm2VarStartRestartGroup.changed(hVar2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i1116 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1116 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1116 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i1117 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1117 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1117 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(xtdVar, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            str2 = str;
            if ((i3 & 32) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            if ((599185 & i4) != 599184) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                }
                int i1118 = i4 >> 3;
                AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1118 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1118 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                }
                int i1119 = i4 >> 3;
                AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1119 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1119 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new d(xtdVar, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        hVar2 = hVar;
        i9 = i3 & 16;
        if (i9 != 0) {
            if ((196608 & i2) == 0) {
                str2 = str;
                if (jm2VarStartRestartGroup.changed(str2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i4 |= i10;
            }
            if ((i3 & 32) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            if ((599185 & i4) != 599184) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                }
                int i11110 = i4 >> 3;
                AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i11110 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i11110 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                }
                int i11111 = i4 >> 3;
                AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i11111 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i11111 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new d(xtdVar, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
            }
        }
        i4 |= androidx.profileinstaller.d.c.k;
        str2 = str;
        if ((i3 & 32) != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                i11 = 1048576;
            } else {
                i11 = 524288;
            }
            i4 |= i11;
        }
        if ((599185 & i4) != 599184) {
            if (i12 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
            } else {
                gVarPlus = gVar2;
            }
            if (i7 != 0) {
                hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
            } else {
                hVarPlus = hVar2;
            }
            if (i9 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
            }
            int i11112 = i4 >> 3;
            AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i11112 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i11112 & 458752));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = eVar3;
            gVar3 = gVarPlus;
            str4 = str3;
        } else {
            if (i12 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                gVarPlus = androidx.compose.animation.f.expandHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
            } else {
                gVarPlus = gVar2;
            }
            if (i7 != 0) {
                hVarPlus = androidx.compose.animation.f.shrinkHorizontally$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
            } else {
                hVarPlus = hVar2;
            }
            if (i9 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(836509870, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
            }
            int i11113 = i4 >> 3;
            AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i11113 & 14) | ((i4 >> 12) & 112), 0), p.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i11113 & 458752));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = eVar3;
            gVar3 = gVarPlus;
            str4 = str3;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new d(xtdVar, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x008d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00db  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:85:0x0110  */
    /* JADX WARN: Code duplicated, block: B:87:0x0113  */
    /* JADX WARN: Code duplicated, block: B:88:0x0116  */
    /* JADX WARN: Code duplicated, block: B:91:0x011d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0157  */
    /* JADX WARN: Code duplicated, block: B:98:0x0163  */
    @sk2(scheme = "[0[0]]")
    @rk2
    public static final void AnimatedVisibility(@dza gb2 gb2Var, @dza lqa<Boolean> lqaVar, @k1b androidx.compose.ui.e eVar, @k1b androidx.compose.animation.g gVar, @k1b androidx.compose.animation.h hVar, @k1b String str, @dza an6<? super tx, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        androidx.compose.ui.e eVar2;
        int i5;
        androidx.compose.animation.g gVar2;
        int i6;
        int i7;
        androidx.compose.animation.h hVar2;
        int i8;
        int i9;
        String str2;
        int i10;
        int i11;
        androidx.compose.ui.e eVar3;
        androidx.compose.animation.g gVarPlus;
        androidx.compose.animation.h hVarPlus;
        String str3;
        androidx.compose.ui.e eVar4;
        androidx.compose.animation.g gVar3;
        String str4;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-850656618);
        if ((i3 & 1) != 0) {
            i4 = i2 | 48;
        } else if ((i2 & 48) == 0) {
            i4 = ((i2 & 64) == 0 ? jm2VarStartRestartGroup.changed(lqaVar) : jm2VarStartRestartGroup.changedInstance(lqaVar) ? 32 : 16) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 == 0) {
            if ((i2 & 384) == 0) {
                eVar2 = eVar;
                i4 |= jm2VarStartRestartGroup.changed(eVar2) ? 256 : 128;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & gu1.l) == 0) {
                    gVar2 = gVar;
                    if (jm2VarStartRestartGroup.changed(gVar2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        hVar2 = hVar;
                        if (jm2VarStartRestartGroup.changed(hVar2)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 16;
                    if (i9 != 0) {
                        if ((196608 & i2) == 0) {
                            str2 = str;
                            if (jm2VarStartRestartGroup.changed(str2)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i4 |= i10;
                        }
                        if ((i3 & 32) != 0) {
                            i4 |= 1572864;
                        } else if ((i2 & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                            i4 |= i11;
                        }
                        if ((599185 & i4) != 599184 && jm2VarStartRestartGroup.getSkipping()) {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            eVar4 = eVar2;
                            gVar3 = gVar2;
                            hVarPlus = hVar2;
                            str4 = str2;
                        } else {
                            if (i12 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar2;
                            }
                            if (i5 != 0) {
                                gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                            } else {
                                gVarPlus = gVar2;
                            }
                            if (i7 != 0) {
                                hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                            } else {
                                hVarPlus = hVar2;
                            }
                            if (i9 != 0) {
                                str3 = "AnimatedVisibility";
                            } else {
                                str3 = str2;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                            }
                            int i13 = i4 >> 3;
                            AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i13 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i13 & 458752));
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar4 = eVar3;
                            gVar3 = gVarPlus;
                            str4 = str3;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new f(gb2Var, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                        }
                    }
                    i4 |= androidx.profileinstaller.d.c.k;
                    str2 = str;
                    if ((i3 & 32) != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    if ((599185 & i4) != 599184) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                        }
                        int i14 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i14 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i14 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                        }
                        int i15 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i15 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i15 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new f(gb2Var, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                hVar2 = hVar;
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    if ((599185 & i4) != 599184) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                        }
                        int i16 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i16 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i16 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                        }
                        int i17 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i17 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i17 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new f(gb2Var, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                str2 = str;
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i18 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i18 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i18 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i19 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i19 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i19 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new f(gb2Var, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            gVar2 = gVar;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    hVar2 = hVar;
                    if (jm2VarStartRestartGroup.changed(hVar2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    if ((599185 & i4) != 599184) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                        }
                        int i110 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i110 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i110 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                        }
                        int i111 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i111 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i111 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new f(gb2Var, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                str2 = str;
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i112 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i112 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i112 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i113 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i113 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i113 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new f(gb2Var, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            hVar2 = hVar;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i114 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i114 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i114 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i115 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i115 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i115 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new f(gb2Var, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            str2 = str;
            if ((i3 & 32) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            if ((599185 & i4) != 599184) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                }
                int i116 = i4 >> 3;
                AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i116 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i116 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                }
                int i117 = i4 >> 3;
                AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i117 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i117 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new f(gb2Var, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
            }
        }
        i4 |= 384;
        eVar2 = eVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & gu1.l) == 0) {
                gVar2 = gVar;
                if (jm2VarStartRestartGroup.changed(gVar2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    hVar2 = hVar;
                    if (jm2VarStartRestartGroup.changed(hVar2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    if ((599185 & i4) != 599184) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                        }
                        int i118 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i118 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i118 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    } else {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i7 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                        }
                        int i119 = i4 >> 3;
                        AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i119 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i119 & 458752));
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        gVar3 = gVarPlus;
                        str4 = str3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new f(gb2Var, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                str2 = str;
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i1110 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1110 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1110 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i1111 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1111 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1111 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new f(gb2Var, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            hVar2 = hVar;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i1112 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1112 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1112 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i1113 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1113 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1113 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new f(gb2Var, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            str2 = str;
            if ((i3 & 32) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            if ((599185 & i4) != 599184) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                }
                int i1114 = i4 >> 3;
                AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1114 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1114 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                }
                int i1115 = i4 >> 3;
                AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1115 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1115 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new f(gb2Var, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
            }
        }
        i4 |= gu1.l;
        gVar2 = gVar;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                hVar2 = hVar;
                if (jm2VarStartRestartGroup.changed(hVar2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                if ((i3 & 32) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                if ((599185 & i4) != 599184) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i1116 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1116 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1116 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i7 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i1117 = i4 >> 3;
                    AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1117 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1117 & 458752));
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    gVar3 = gVarPlus;
                    str4 = str3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new f(gb2Var, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            str2 = str;
            if ((i3 & 32) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            if ((599185 & i4) != 599184) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                }
                int i1118 = i4 >> 3;
                AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1118 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1118 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                }
                int i1119 = i4 >> 3;
                AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i1119 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i1119 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new f(gb2Var, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        hVar2 = hVar;
        i9 = i3 & 16;
        if (i9 != 0) {
            if ((196608 & i2) == 0) {
                str2 = str;
                if (jm2VarStartRestartGroup.changed(str2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i4 |= i10;
            }
            if ((i3 & 32) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            if ((599185 & i4) != 599184) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                }
                int i11110 = i4 >> 3;
                AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i11110 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i11110 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i7 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                }
                int i11111 = i4 >> 3;
                AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i11111 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i11111 & 458752));
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                gVar3 = gVarPlus;
                str4 = str3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new f(gb2Var, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
            }
        }
        i4 |= androidx.profileinstaller.d.c.k;
        str2 = str;
        if ((i3 & 32) != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                i11 = 1048576;
            } else {
                i11 = 524288;
            }
            i4 |= i11;
        }
        if ((599185 & i4) != 599184) {
            if (i12 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
            } else {
                gVarPlus = gVar2;
            }
            if (i7 != 0) {
                hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
            } else {
                hVarPlus = hVar2;
            }
            if (i9 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
            }
            int i11112 = i4 >> 3;
            AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i11112 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i11112 & 458752));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = eVar3;
            gVar3 = gVarPlus;
            str4 = str3;
        } else {
            if (i12 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                gVarPlus = androidx.compose.animation.f.expandVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null));
            } else {
                gVarPlus = gVar2;
            }
            if (i7 != 0) {
                hVarPlus = androidx.compose.animation.f.shrinkVertically$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
            } else {
                hVarPlus = hVar2;
            }
            if (i9 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-850656618, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
            }
            int i11113 = i4 >> 3;
            AnimatedVisibilityImpl(oog.rememberTransition(lqaVar, str3, jm2VarStartRestartGroup, lqa.e | (i11113 & 14) | ((i4 >> 12) & 112), 0), e.a, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, (i4 & 57344) | (i4 & androidx.mediarouter.media.j.b) | 48 | (i4 & 7168) | (i11113 & 458752));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = eVar3;
            gVar3 = gVarPlus;
            str4 = str3;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new f(gb2Var, lqaVar, eVar4, gVar3, hVarPlus, str4, an6Var, i2, i3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:82:0x010d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0114  */
    /* JADX WARN: Code duplicated, block: B:88:0x0133  */
    /* JADX WARN: Code duplicated, block: B:92:0x0140  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    @sk2(scheme = "[0[0]]")
    @rk2
    public static final <T> void AnimatedVisibility(@dza hog<T> hogVar, @dza gm6<? super T, Boolean> gm6Var, @k1b androidx.compose.ui.e eVar, @k1b androidx.compose.animation.g gVar, @k1b androidx.compose.animation.h hVar, @dza an6<? super tx, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        int i5;
        androidx.compose.ui.e eVar2;
        int i6;
        int i7;
        androidx.compose.animation.g gVar2;
        int i8;
        int i9;
        androidx.compose.animation.h hVar2;
        int i10;
        int i11;
        androidx.compose.ui.e eVar3;
        androidx.compose.animation.g gVarPlus;
        androidx.compose.animation.h hVarPlus;
        androidx.compose.ui.e eVar4;
        androidx.compose.animation.h hVar3;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(1031950689);
        if ((i3 & Integer.MIN_VALUE) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changed(hogVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 1) == 0) {
            if ((i2 & 48) == 0) {
                i4 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 32 : 16;
            }
            i5 = i3 & 2;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    eVar2 = eVar;
                    if (jm2VarStartRestartGroup.changed(eVar2)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 4;
                if (i7 != 0) {
                    if ((i2 & gu1.l) == 0) {
                        gVar2 = gVar;
                        if (jm2VarStartRestartGroup.changed(gVar2)) {
                            i8 = 2048;
                        } else {
                            i8 = 1024;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 8;
                    if (i9 != 0) {
                        if ((i2 & CpioConstants.C_ISBLK) == 0) {
                            hVar2 = hVar;
                            if (jm2VarStartRestartGroup.changed(hVar2)) {
                                i10 = 16384;
                            } else {
                                i10 = 8192;
                            }
                            i4 |= i10;
                        }
                        if ((i3 & 16) != 0) {
                            i4 |= androidx.profileinstaller.d.c.k;
                        } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i4 |= i11;
                        }
                        if ((74899 & i4) == 74898 || !jm2VarStartRestartGroup.getSkipping()) {
                            if (i5 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar2;
                            }
                            if (i7 != 0) {
                                gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                            } else {
                                gVarPlus = gVar2;
                            }
                            if (i9 != 0) {
                                hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                            } else {
                                hVarPlus = hVar2;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                            }
                            AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar4 = eVar3;
                            hVar3 = hVarPlus;
                            gVar2 = gVarPlus;
                        } else {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            eVar4 = eVar2;
                            hVar3 = hVar2;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new g(hogVar, gm6Var, eVar4, gVar2, hVar3, an6Var, i2, i3));
                        }
                    }
                    i4 |= CpioConstants.C_ISBLK;
                    hVar2 = hVar;
                    if ((i3 & 16) != 0) {
                        i4 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    if ((74899 & i4) == 74898) {
                        if (i5 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i7 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i9 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                        }
                        AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        hVar3 = hVarPlus;
                        gVar2 = gVarPlus;
                    } else {
                        if (i5 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i7 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i9 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                        }
                        AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        hVar3 = hVarPlus;
                        gVar2 = gVarPlus;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new g(hogVar, gm6Var, eVar4, gVar2, hVar3, an6Var, i2, i3));
                    }
                }
                i4 |= gu1.l;
                gVar2 = gVar;
                i9 = i3 & 8;
                if (i9 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        hVar2 = hVar;
                        if (jm2VarStartRestartGroup.changed(hVar2)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 16) != 0) {
                        i4 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    if ((74899 & i4) == 74898) {
                        if (i5 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i7 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i9 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                        }
                        AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        hVar3 = hVarPlus;
                        gVar2 = gVarPlus;
                    } else {
                        if (i5 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i7 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i9 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                        }
                        AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        hVar3 = hVarPlus;
                        gVar2 = gVarPlus;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new g(hogVar, gm6Var, eVar4, gVar2, hVar3, an6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                hVar2 = hVar;
                if ((i3 & 16) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) == 74898) {
                    if (i5 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i7 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i9 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    hVar3 = hVarPlus;
                    gVar2 = gVarPlus;
                } else {
                    if (i5 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i7 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i9 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    hVar3 = hVarPlus;
                    gVar2 = gVarPlus;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new g(hogVar, gm6Var, eVar4, gVar2, hVar3, an6Var, i2, i3));
                }
            }
            i4 |= 384;
            eVar2 = eVar;
            i7 = i3 & 4;
            if (i7 != 0) {
                if ((i2 & gu1.l) == 0) {
                    gVar2 = gVar;
                    if (jm2VarStartRestartGroup.changed(gVar2)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 8;
                if (i9 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        hVar2 = hVar;
                        if (jm2VarStartRestartGroup.changed(hVar2)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 16) != 0) {
                        i4 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    if ((74899 & i4) == 74898) {
                        if (i5 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i7 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i9 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                        }
                        AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        hVar3 = hVarPlus;
                        gVar2 = gVarPlus;
                    } else {
                        if (i5 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i7 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i9 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                        }
                        AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        hVar3 = hVarPlus;
                        gVar2 = gVarPlus;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new g(hogVar, gm6Var, eVar4, gVar2, hVar3, an6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                hVar2 = hVar;
                if ((i3 & 16) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) == 74898) {
                    if (i5 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i7 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i9 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    hVar3 = hVarPlus;
                    gVar2 = gVarPlus;
                } else {
                    if (i5 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i7 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i9 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    hVar3 = hVarPlus;
                    gVar2 = gVarPlus;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new g(hogVar, gm6Var, eVar4, gVar2, hVar3, an6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            gVar2 = gVar;
            i9 = i3 & 8;
            if (i9 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    hVar2 = hVar;
                    if (jm2VarStartRestartGroup.changed(hVar2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                if ((i3 & 16) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) == 74898) {
                    if (i5 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i7 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i9 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    hVar3 = hVarPlus;
                    gVar2 = gVarPlus;
                } else {
                    if (i5 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i7 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i9 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    hVar3 = hVarPlus;
                    gVar2 = gVarPlus;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new g(hogVar, gm6Var, eVar4, gVar2, hVar3, an6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            hVar2 = hVar;
            if ((i3 & 16) != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            if ((74899 & i4) == 74898) {
                if (i5 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i7 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i9 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                }
                AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                hVar3 = hVarPlus;
                gVar2 = gVarPlus;
            } else {
                if (i5 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i7 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i9 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                }
                AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                hVar3 = hVarPlus;
                gVar2 = gVarPlus;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new g(hogVar, gm6Var, eVar4, gVar2, hVar3, an6Var, i2, i3));
            }
        }
        i4 |= 48;
        i5 = i3 & 2;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                eVar2 = eVar;
                if (jm2VarStartRestartGroup.changed(eVar2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 4;
            if (i7 != 0) {
                if ((i2 & gu1.l) == 0) {
                    gVar2 = gVar;
                    if (jm2VarStartRestartGroup.changed(gVar2)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 8;
                if (i9 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        hVar2 = hVar;
                        if (jm2VarStartRestartGroup.changed(hVar2)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 16) != 0) {
                        i4 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    if ((74899 & i4) == 74898) {
                        if (i5 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i7 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i9 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                        }
                        AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        hVar3 = hVarPlus;
                        gVar2 = gVarPlus;
                    } else {
                        if (i5 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i7 != 0) {
                            gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                        } else {
                            gVarPlus = gVar2;
                        }
                        if (i9 != 0) {
                            hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                        } else {
                            hVarPlus = hVar2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                        }
                        AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        hVar3 = hVarPlus;
                        gVar2 = gVarPlus;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new g(hogVar, gm6Var, eVar4, gVar2, hVar3, an6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                hVar2 = hVar;
                if ((i3 & 16) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) == 74898) {
                    if (i5 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i7 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i9 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    hVar3 = hVarPlus;
                    gVar2 = gVarPlus;
                } else {
                    if (i5 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i7 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i9 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    hVar3 = hVarPlus;
                    gVar2 = gVarPlus;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new g(hogVar, gm6Var, eVar4, gVar2, hVar3, an6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            gVar2 = gVar;
            i9 = i3 & 8;
            if (i9 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    hVar2 = hVar;
                    if (jm2VarStartRestartGroup.changed(hVar2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                if ((i3 & 16) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) == 74898) {
                    if (i5 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i7 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i9 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    hVar3 = hVarPlus;
                    gVar2 = gVarPlus;
                } else {
                    if (i5 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i7 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i9 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    hVar3 = hVarPlus;
                    gVar2 = gVarPlus;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new g(hogVar, gm6Var, eVar4, gVar2, hVar3, an6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            hVar2 = hVar;
            if ((i3 & 16) != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            if ((74899 & i4) == 74898) {
                if (i5 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i7 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i9 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                }
                AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                hVar3 = hVarPlus;
                gVar2 = gVarPlus;
            } else {
                if (i5 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i7 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i9 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                }
                AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                hVar3 = hVarPlus;
                gVar2 = gVarPlus;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new g(hogVar, gm6Var, eVar4, gVar2, hVar3, an6Var, i2, i3));
            }
        }
        i4 |= 384;
        eVar2 = eVar;
        i7 = i3 & 4;
        if (i7 != 0) {
            if ((i2 & gu1.l) == 0) {
                gVar2 = gVar;
                if (jm2VarStartRestartGroup.changed(gVar2)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            i9 = i3 & 8;
            if (i9 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    hVar2 = hVar;
                    if (jm2VarStartRestartGroup.changed(hVar2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                if ((i3 & 16) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((74899 & i4) == 74898) {
                    if (i5 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i7 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i9 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    hVar3 = hVarPlus;
                    gVar2 = gVarPlus;
                } else {
                    if (i5 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i7 != 0) {
                        gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                    } else {
                        gVarPlus = gVar2;
                    }
                    if (i9 != 0) {
                        hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                    } else {
                        hVarPlus = hVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    hVar3 = hVarPlus;
                    gVar2 = gVarPlus;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new g(hogVar, gm6Var, eVar4, gVar2, hVar3, an6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            hVar2 = hVar;
            if ((i3 & 16) != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            if ((74899 & i4) == 74898) {
                if (i5 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i7 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i9 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                }
                AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                hVar3 = hVarPlus;
                gVar2 = gVarPlus;
            } else {
                if (i5 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i7 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i9 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                }
                AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                hVar3 = hVarPlus;
                gVar2 = gVarPlus;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new g(hogVar, gm6Var, eVar4, gVar2, hVar3, an6Var, i2, i3));
            }
        }
        i4 |= gu1.l;
        gVar2 = gVar;
        i9 = i3 & 8;
        if (i9 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                hVar2 = hVar;
                if (jm2VarStartRestartGroup.changed(hVar2)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i4 |= i10;
            }
            if ((i3 & 16) != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            if ((74899 & i4) == 74898) {
                if (i5 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i7 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i9 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                }
                AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                hVar3 = hVarPlus;
                gVar2 = gVarPlus;
            } else {
                if (i5 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i7 != 0) {
                    gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
                } else {
                    gVarPlus = gVar2;
                }
                if (i9 != 0) {
                    hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
                } else {
                    hVarPlus = hVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                }
                AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                hVar3 = hVarPlus;
                gVar2 = gVarPlus;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new g(hogVar, gm6Var, eVar4, gVar2, hVar3, an6Var, i2, i3));
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        hVar2 = hVar;
        if ((i3 & 16) != 0) {
            i4 |= androidx.profileinstaller.d.c.k;
        } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                i11 = 131072;
            } else {
                i11 = 65536;
            }
            i4 |= i11;
        }
        if ((74899 & i4) == 74898) {
            if (i5 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i7 != 0) {
                gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
            } else {
                gVarPlus = gVar2;
            }
            if (i9 != 0) {
                hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
            } else {
                hVarPlus = hVar2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
            }
            AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = eVar3;
            hVar3 = hVarPlus;
            gVar2 = gVarPlus;
        } else {
            if (i5 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i7 != 0) {
                gVarPlus = androidx.compose.animation.f.fadeIn$default(null, 0.0f, 3, null).plus(androidx.compose.animation.f.expandIn$default(null, null, false, null, 15, null));
            } else {
                gVarPlus = gVar2;
            }
            if (i9 != 0) {
                hVarPlus = androidx.compose.animation.f.shrinkOut$default(null, null, false, null, 15, null).plus(androidx.compose.animation.f.fadeOut$default(null, 0.0f, 3, null));
            } else {
                hVarPlus = hVar2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1031950689, i4, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
            }
            AnimatedVisibilityImpl(hogVar, gm6Var, eVar3, gVarPlus, hVarPlus, an6Var, jm2VarStartRestartGroup, 524286 & i4);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = eVar3;
            hVar3 = hVarPlus;
            gVar2 = gVarPlus;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new g(hogVar, gm6Var, eVar4, gVar2, hVar3, an6Var, i2, i3));
        }
    }
}
