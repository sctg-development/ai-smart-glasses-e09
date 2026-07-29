package androidx.compose.foundation.gestures;

import defpackage.ah8;
import defpackage.aja;
import defpackage.bc1;
import defpackage.c9e;
import defpackage.cs5;
import defpackage.cz3;
import defpackage.dtb;
import defpackage.dza;
import defpackage.edf;
import defpackage.gdd;
import defpackage.glc;
import defpackage.gm6;
import defpackage.h9e;
import defpackage.k1b;
import defpackage.kib;
import defpackage.m9e;
import defpackage.okc;
import defpackage.opd;
import defpackage.si3;
import defpackage.tqa;
import defpackage.u1h;
import defpackage.u55;
import defpackage.uta;
import defpackage.uy2;
import defpackage.voa;
import defpackage.vrf;
import defpackage.vta;
import defpackage.w08;
import defpackage.wm6;
import defpackage.xqb;
import defpackage.xy2;
import defpackage.y03;
import defpackage.yrf;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final float c = 1.0f;

    @dza
    public static final gm6<okc, Boolean> a = a.a;

    @dza
    public static final c9e b = new c();

    @dza
    public static final aja d = new b();

    @dza
    public static final d e = new d();

    public static final class a extends ah8 implements gm6<okc, Boolean> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza okc okcVar) {
            return Boolean.valueOf(!glc.m1969equalsimpl0(okcVar.m3609getTypeT8wyACA(), glc.b.m1974getMouseT8wyACA()));
        }
    }

    public static final class b implements aja {
        @Override // y03.b, defpackage.y03
        public <R> R fold(R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
            return (R) aja.a.fold(this, r, wm6Var);
        }

        @Override // y03.b, defpackage.y03
        @k1b
        public <E extends y03.b> E get(@dza y03.c<E> cVar) {
            return (E) aja.a.get(this, cVar);
        }

        @Override // defpackage.aja
        public float getScaleFactor() {
            return 1.0f;
        }

        @Override // y03.b, defpackage.y03
        @dza
        public y03 minusKey(@dza y03.c<?> cVar) {
            return aja.a.minusKey(this, cVar);
        }

        @Override // defpackage.y03
        @dza
        public y03 plus(@dza y03 y03Var) {
            return aja.a.plus(this, y03Var);
        }
    }

    public static final class c implements c9e {
        @Override // defpackage.c9e
        public float scrollBy(float f) {
            return f;
        }
    }

    public static final class d implements cz3 {
        @Override // defpackage.cz3
        public float getDensity() {
            return 1.0f;
        }

        @Override // defpackage.ld6
        public float getFontScale() {
            return 1.0f;
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.ScrollableKt", f = "Scrollable.kt", i = {0, 0}, l = {966}, m = "semanticsScrollBy-d-4ec7I", n = {"$this$semanticsScrollBy_u2dd_u2d4ec7I", "previousValue"}, s = {"L$0", "L$1"})
    public static final class e extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int d;

        public e(uy2<? super e> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return g.m300semanticsScrollByd4ec7I(null, 0L, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2", f = "Scrollable.kt", i = {}, l = {967}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends yrf implements wm6<uta, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ m9e c;
        public final /* synthetic */ long d;
        public final /* synthetic */ gdd.e e;

        public static final class a extends ah8 implements wm6<Float, Float, u1h> {
            public final /* synthetic */ gdd.e a;
            public final /* synthetic */ m9e b;
            public final /* synthetic */ uta c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(gdd.e eVar, m9e m9eVar, uta utaVar) {
                super(2);
                this.a = eVar;
                this.b = m9eVar;
                this.c = utaVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(Float f, Float f2) {
                invoke(f.floatValue(), f2.floatValue());
                return u1h.a;
            }

            public final void invoke(float f, float f2) {
                float f3 = f - this.a.a;
                m9e m9eVar = this.b;
                this.a.a += m9eVar.reverseIfNeeded(m9eVar.m3238toFloatk4lQ0M(this.c.mo3240scrollByOzD1aCk(m9eVar.m3239toOffsettuRUvjQ(m9eVar.reverseIfNeeded(f3)), vta.b.m4964getUserInputWNlRxjI())));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(m9e m9eVar, long j, gdd.e eVar, uy2<? super f> uy2Var) {
            super(2, uy2Var);
            this.c = m9eVar;
            this.d = j;
            this.e = eVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            f fVar = new f(this.c, this.d, this.e, uy2Var);
            fVar.b = obj;
            return fVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza uta utaVar, @k1b uy2<? super u1h> uy2Var) {
            return ((f) create(utaVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                uta utaVar = (uta) this.b;
                float fM3238toFloatk4lQ0M = this.c.m3238toFloatk4lQ0M(this.d);
                a aVar = new a(this.e, this.c, utaVar);
                this.a = 1;
                if (vrf.animate$default(0.0f, fM3238toFloatk4lQ0M, 0.0f, null, aVar, this, 12, null) == coroutine_suspended) {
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

    @dza
    public static final aja getDefaultScrollMotionDurationScale() {
        return d;
    }

    @dza
    @edf
    public static final androidx.compose.ui.e scrollable(@dza androidx.compose.ui.e eVar, @dza h9e h9eVar, @dza xqb xqbVar, boolean z, boolean z2, @k1b cs5 cs5Var, @k1b voa voaVar) {
        return scrollable$default(eVar, h9eVar, xqbVar, null, z, z2, cs5Var, voaVar, null, 128, null);
    }

    public static /* synthetic */ androidx.compose.ui.e scrollable$default(androidx.compose.ui.e eVar, h9e h9eVar, xqb xqbVar, boolean z, boolean z2, cs5 cs5Var, voa voaVar, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z3 = z;
        if ((i & 8) != 0) {
            z2 = false;
        }
        return scrollable(eVar, h9eVar, xqbVar, z3, z2, (i & 16) != 0 ? null : cs5Var, (i & 32) != 0 ? null : voaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: semanticsScrollBy-d-4ec7I, reason: not valid java name */
    public static final Object m300semanticsScrollByd4ec7I(m9e m9eVar, long j, uy2<? super kib> uy2Var) {
        e eVar;
        gdd.e eVar2;
        if (uy2Var instanceof e) {
            eVar = (e) uy2Var;
            int i = eVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.d = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(uy2Var);
            }
        } else {
            eVar = new e(uy2Var);
        }
        Object obj = eVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = eVar.d;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            eVar2 = new gdd.e();
            tqa tqaVar = tqa.Default;
            f fVar = new f(m9eVar, j, eVar2, null);
            eVar.a = m9eVar;
            eVar.b = eVar2;
            eVar.d = 1;
            if (m9eVar.scroll(tqaVar, fVar, eVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gdd.e eVar3 = (gdd.e) eVar.b;
            m9e m9eVar2 = (m9e) eVar.a;
            opd.throwOnFailure(obj);
            eVar2 = eVar3;
            m9eVar = m9eVar2;
        }
        return kib.m2888boximpl(m9eVar.m3239toOffsettuRUvjQ(eVar2.a));
    }

    @dza
    @edf
    @u55
    public static final androidx.compose.ui.e scrollable(@dza androidx.compose.ui.e eVar, @dza h9e h9eVar, @dza xqb xqbVar, @k1b dtb dtbVar, boolean z, boolean z2, @k1b cs5 cs5Var, @k1b voa voaVar, @k1b bc1 bc1Var) {
        return eVar.then(new ScrollableElement(h9eVar, xqbVar, dtbVar, z, z2, cs5Var, voaVar, bc1Var));
    }

    public static /* synthetic */ androidx.compose.ui.e scrollable$default(androidx.compose.ui.e eVar, h9e h9eVar, xqb xqbVar, dtb dtbVar, boolean z, boolean z2, cs5 cs5Var, voa voaVar, bc1 bc1Var, int i, Object obj) {
        return scrollable(eVar, h9eVar, xqbVar, dtbVar, (i & 8) != 0 ? true : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? null : cs5Var, (i & 64) != 0 ? null : voaVar, (i & 128) != 0 ? null : bc1Var);
    }
}
