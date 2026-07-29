package androidx.compose.foundation.gestures;

import android.view.KeyEvent;
import defpackage.afe;
import defpackage.ah8;
import defpackage.ahb;
import defpackage.akc;
import defpackage.av;
import defpackage.bc1;
import defpackage.ckc;
import defpackage.cs5;
import defpackage.cz3;
import defpackage.dfe;
import defpackage.dm6;
import defpackage.dtb;
import defpackage.dza;
import defpackage.e9e;
import defpackage.ec6;
import defpackage.ekc;
import defpackage.fe8;
import defpackage.g9e;
import defpackage.gm6;
import defpackage.h9e;
import defpackage.ib6;
import defpackage.k1b;
import defpackage.kd8;
import defpackage.kib;
import defpackage.m9e;
import defpackage.nv2;
import defpackage.of1;
import defpackage.oib;
import defpackage.okc;
import defpackage.opd;
import defpackage.p9f;
import defpackage.pta;
import defpackage.qee;
import defpackage.r13;
import defpackage.ree;
import defpackage.ri8;
import defpackage.si3;
import defpackage.sn2;
import defpackage.sp3;
import defpackage.t08;
import defpackage.tn2;
import defpackage.tqa;
import defpackage.tta;
import defpackage.u1h;
import defpackage.ub6;
import defpackage.uta;
import defpackage.uy2;
import defpackage.vd8;
import defpackage.voa;
import defpackage.vta;
import defpackage.w08;
import defpackage.wbf;
import defpackage.wd8;
import defpackage.wm6;
import defpackage.x8e;
import defpackage.xqb;
import defpackage.xu7;
import defpackage.xw3;
import defpackage.yn2;
import defpackage.yrf;
import defpackage.zgb;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableNode\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,979:1\n101#2,2:980\n33#2,6:982\n103#2:988\n86#2,2:989\n33#2,6:991\n88#2:997\n33#2,6:998\n*S KotlinDebug\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableNode\n*L\n497#1:980,2\n497#1:982,6\n497#1:988\n539#1:989,2\n539#1:991,6\n539#1:997\n556#1:998,6\n*E\n"})
public final class h extends androidx.compose.foundation.gestures.d implements zgb, sn2, ib6, fe8, qee {

    @k1b
    public wm6<? super Float, ? super Float, Boolean> A1;

    @k1b
    public wm6<? super kib, ? super uy2<? super kib>, ? extends Object> B1;

    @k1b
    public dtb q1;

    @k1b
    public cs5 r1;
    public final boolean s1;

    @dza
    public final pta t1;

    @dza
    public final e9e u1;

    @dza
    public final sp3 v1;

    @dza
    public final m9e w1;

    @dza
    public final g9e x1;

    @dza
    public final nv2 y1;

    @k1b
    public x8e z1;

    public static final class a extends ah8 implements gm6<ri8, u1h> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ri8 ri8Var) {
            invoke2(ri8Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b ri8 ri8Var) {
            h.this.y1.onFocusBoundsChanged(ri8Var);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.ScrollableNode$drag$2$1", f = "Scrollable.kt", i = {}, l = {344}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<uta, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ wm6<gm6<? super androidx.compose.foundation.gestures.c.b, u1h>, uy2<? super u1h>, Object> c;
        public final /* synthetic */ m9e d;

        public static final class a extends ah8 implements gm6<androidx.compose.foundation.gestures.c.b, u1h> {
            public final /* synthetic */ uta a;
            public final /* synthetic */ m9e b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(uta utaVar, m9e m9eVar) {
                super(1);
                this.a = utaVar;
                this.b = m9eVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.foundation.gestures.c.b bVar) {
                invoke2(bVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza androidx.compose.foundation.gestures.c.b bVar) {
                this.a.mo3241scrollByWithOverscrollOzD1aCk(this.b.m3237singleAxisOffsetMKHz9U(bVar.m285getDeltaF1C5BW0()), vta.b.m4964getUserInputWNlRxjI());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(wm6<? super gm6<? super androidx.compose.foundation.gestures.c.b, u1h>, ? super uy2<? super u1h>, ? extends Object> wm6Var, m9e m9eVar, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = wm6Var;
            this.d = m9eVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = new b(this.c, this.d, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza uta utaVar, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(utaVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                uta utaVar = (uta) this.b;
                wm6<gm6<? super androidx.compose.foundation.gestures.c.b, u1h>, uy2<? super u1h>, Object> wm6Var = this.c;
                a aVar = new a(utaVar, this.d);
                this.a = 1;
                if (wm6Var.invoke(aVar, this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.gestures.ScrollableNode$onDragStopped$1", f = "Scrollable.kt", i = {}, l = {358}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ long c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.c = j;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return h.this.new c(this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                m9e m9eVar = h.this.w1;
                long j = this.c;
                this.a = 1;
                if (m9eVar.m3234onDragStoppedsFctU(j, this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1", f = "Scrollable.kt", i = {}, l = {477}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ long c;

        @si3(c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1$1", f = "Scrollable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<uta, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ long c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = j;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.c, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza uta utaVar, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(utaVar, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                ((uta) this.b).mo3240scrollByOzD1aCk(this.c, vta.b.m4964getUserInputWNlRxjI());
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j, uy2<? super d> uy2Var) {
            super(2, uy2Var);
            this.c = j;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return h.this.new d(this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((d) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                m9e m9eVar = h.this.w1;
                tqa tqaVar = tqa.UserInput;
                a aVar = new a(this.c, null);
                this.a = 1;
                if (m9eVar.scroll(tqaVar, aVar, this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.gestures.ScrollableNode$processMouseWheelEvent$2$1", f = "Scrollable.kt", i = {}, l = {549}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ long c;

        @si3(c = "androidx.compose.foundation.gestures.ScrollableNode$processMouseWheelEvent$2$1$1", f = "Scrollable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<uta, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ long c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = j;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.c, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza uta utaVar, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(utaVar, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                ((uta) this.b).mo3240scrollByOzD1aCk(this.c, vta.b.m4964getUserInputWNlRxjI());
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j, uy2<? super e> uy2Var) {
            super(2, uy2Var);
            this.c = j;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return h.this.new e(this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((e) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                m9e m9eVar = h.this.w1;
                tqa tqaVar = tqa.UserInput;
                a aVar = new a(this.c, null);
                this.a = 1;
                if (m9eVar.scroll(tqaVar, aVar, this) == coroutine_suspended) {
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

    public static final class f extends ah8 implements wm6<Float, Float, Boolean> {

        @si3(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$1$1", f = "Scrollable.kt", i = {}, l = {522}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ h b;
            public final /* synthetic */ float c;
            public final /* synthetic */ float d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(h hVar, float f, float f2, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = hVar;
                this.c = f;
                this.d = f2;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new a(this.b, this.c, this.d, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    m9e m9eVar = this.b.w1;
                    long jOffset = oib.Offset(this.c, this.d);
                    this.a = 1;
                    if (androidx.compose.foundation.gestures.g.m300semanticsScrollByd4ec7I(m9eVar, jOffset, this) == coroutine_suspended) {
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

        public f() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Boolean invoke(Float f, Float f2) {
            return invoke(f.floatValue(), f2.floatValue());
        }

        @dza
        public final Boolean invoke(float f, float f2) {
            of1.launch$default(h.this.getCoroutineScope(), null, null, new a(h.this, f, f2, null), 3, null);
            return Boolean.TRUE;
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2", f = "Scrollable.kt", i = {}, l = {527}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends yrf implements wm6<kib, uy2<? super kib>, Object> {
        public int a;
        public /* synthetic */ long b;

        public g(uy2<? super g> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            g gVar = h.this.new g(uy2Var);
            gVar.b = ((kib) obj).m2909unboximpl();
            return gVar;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Object invoke(kib kibVar, uy2<? super kib> uy2Var) {
            return m304invoke3MmeM6k(kibVar.m2909unboximpl(), uy2Var);
        }

        @k1b
        /* JADX INFO: renamed from: invoke-3MmeM6k, reason: not valid java name */
        public final Object m304invoke3MmeM6k(long j, @k1b uy2<? super kib> uy2Var) {
            return ((g) create(kib.m2888boximpl(j), uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                long j = this.b;
                m9e m9eVar = h.this.w1;
                this.a = 1;
                obj = androidx.compose.foundation.gestures.g.m300semanticsScrollByd4ec7I(m9eVar, j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.h$h, reason: collision with other inner class name */
    public static final class C0059h extends ah8 implements dm6<u1h> {
        public C0059h() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            h.this.v1.setFlingDecay(wbf.splineBasedDecay((cz3) tn2.currentValueOf(h.this, yn2.getLocalDensity())));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(@dza h9e h9eVar, @k1b dtb dtbVar, @k1b cs5 cs5Var, @dza xqb xqbVar, boolean z, boolean z2, @k1b voa voaVar, @k1b bc1 bc1Var) {
        super(androidx.compose.foundation.gestures.g.a, z, voaVar, xqbVar);
        this.q1 = dtbVar;
        this.r1 = cs5Var;
        pta ptaVar = new pta();
        this.t1 = ptaVar;
        this.u1 = (e9e) a(new e9e(z));
        sp3 sp3Var = new sp3(wbf.splineBasedDecay(androidx.compose.foundation.gestures.g.e), null, 2, 0 == true ? 1 : 0);
        this.v1 = sp3Var;
        dtb dtbVar2 = this.q1;
        cs5 cs5Var2 = this.r1;
        m9e m9eVar = new m9e(h9eVar, dtbVar2, cs5Var2 == null ? sp3Var : cs5Var2, xqbVar, z2, ptaVar);
        this.w1 = m9eVar;
        g9e g9eVar = new g9e(m9eVar, z);
        this.x1 = g9eVar;
        nv2 nv2Var = (nv2) a(new nv2(xqbVar, m9eVar, z2, bc1Var));
        this.y1 = nv2Var;
        a(tta.nestedScrollModifierNode(g9eVar, ptaVar));
        a(ub6.FocusTargetModifierNode());
        a(new androidx.compose.foundation.relocation.c(nv2Var));
        a(new ec6(new a()));
    }

    private final void clearScrollSemanticsActions() {
        this.A1 = null;
        this.B1 = null;
    }

    /* JADX INFO: renamed from: processMouseWheelEvent-O0kMr_c, reason: not valid java name */
    private final void m301processMouseWheelEventO0kMr_c(akc akcVar, long j) {
        List<okc> changes = akcVar.getChanges();
        int size = changes.size();
        for (int i = 0; i < size; i++) {
            if (changes.get(i).isConsumed()) {
                return;
            }
        }
        x8e x8eVar = this.z1;
        t08.checkNotNull(x8eVar);
        of1.launch$default(getCoroutineScope(), null, null, new e(x8eVar.mo2220calculateMouseWheelScroll8xgXZGE(xw3.requireDensity(this), akcVar, j), null), 3, null);
        List<okc> changes2 = akcVar.getChanges();
        int size2 = changes2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            changes2.get(i2).consume();
        }
    }

    private final void setScrollSemanticsActions() {
        this.A1 = new f();
        this.B1 = new g(null);
    }

    private final void updateDefaultFlingBehavior() {
        ahb.observeReads(this, new C0059h());
    }

    @Override // defpackage.ib6
    public void applyFocusProperties(@dza androidx.compose.ui.focus.i iVar) {
        iVar.setCanFocus(false);
    }

    @Override // defpackage.qee
    public void applySemantics(@dza dfe dfeVar) {
        if (getEnabled() && (this.A1 == null || this.B1 == null)) {
            setScrollSemanticsActions();
        }
        wm6<? super Float, ? super Float, Boolean> wm6Var = this.A1;
        if (wm6Var != null) {
            afe.scrollBy$default(dfeVar, null, wm6Var, 1, null);
        }
        wm6<? super kib, ? super uy2<? super kib>, ? extends Object> wm6Var2 = this.B1;
        if (wm6Var2 != null) {
            afe.scrollByOffset(dfeVar, wm6Var2);
        }
    }

    @Override // androidx.compose.foundation.gestures.d
    @k1b
    public Object drag(@dza wm6<? super gm6<? super androidx.compose.foundation.gestures.c.b, u1h>, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        m9e m9eVar = this.w1;
        Object objScroll = m9eVar.scroll(tqa.UserInput, new b(wm6Var, m9eVar, null), uy2Var);
        return objScroll == w08.getCOROUTINE_SUSPENDED() ? objScroll : u1h.a;
    }

    @Override // androidx.compose.ui.e.d
    public boolean getShouldAutoInvalidate() {
        return this.s1;
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        updateDefaultFlingBehavior();
        this.z1 = av.platformScrollConfig(this);
    }

    @Override // androidx.compose.foundation.gestures.d
    /* JADX INFO: renamed from: onDragStarted-k-4lQ0M */
    public void mo281onDragStartedk4lQ0M(long j) {
    }

    @Override // androidx.compose.foundation.gestures.d
    /* JADX INFO: renamed from: onDragStopped-TH1AsA0 */
    public void mo282onDragStoppedTH1AsA0(long j) {
        of1.launch$default(this.t1.getCoroutineScope(), null, null, new c(j, null), 3, null);
    }

    @Override // defpackage.fe8
    /* JADX INFO: renamed from: onKeyEvent-ZmokQxo, reason: not valid java name */
    public boolean mo302onKeyEventZmokQxo(@dza KeyEvent keyEvent) {
        long jOffset;
        if (getEnabled()) {
            long jM5024getKeyZmokQxo = wd8.m5024getKeyZmokQxo(keyEvent);
            kd8.a aVar = kd8.b;
            if ((kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, aVar.m2783getPageDownEK5gGoQ()) || kd8.m2595equalsimpl0(wd8.m5024getKeyZmokQxo(keyEvent), aVar.m2784getPageUpEK5gGoQ())) && vd8.m4838equalsimpl0(wd8.m5025getTypeZmokQxo(keyEvent), vd8.b.m4842getKeyDownCS__XNY()) && !wd8.m5028isCtrlPressedZmokQxo(keyEvent)) {
                if (this.w1.isVertical()) {
                    int iM5247getHeightimpl = xu7.m5247getHeightimpl(this.y1.m3492getViewportSizeYbymL2g$foundation_release());
                    jOffset = oib.Offset(0.0f, kd8.m2595equalsimpl0(wd8.m5024getKeyZmokQxo(keyEvent), aVar.m2784getPageUpEK5gGoQ()) ? iM5247getHeightimpl : -iM5247getHeightimpl);
                } else {
                    int iM5248getWidthimpl = xu7.m5248getWidthimpl(this.y1.m3492getViewportSizeYbymL2g$foundation_release());
                    jOffset = oib.Offset(kd8.m2595equalsimpl0(wd8.m5024getKeyZmokQxo(keyEvent), aVar.m2784getPageUpEK5gGoQ()) ? iM5248getWidthimpl : -iM5248getWidthimpl, 0.0f);
                }
                of1.launch$default(getCoroutineScope(), null, null, new d(jOffset, null), 3, null);
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.zgb
    public void onObservedReadsChanged() {
        updateDefaultFlingBehavior();
    }

    @Override // androidx.compose.foundation.gestures.d, defpackage.wkc
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public void mo288onPointerEventH0pRuoY(@dza akc akcVar, @dza ckc ckcVar, long j) {
        List<okc> changes = akcVar.getChanges();
        int size = changes.size();
        for (int i = 0; i < size; i++) {
            if (c().invoke(changes.get(i)).booleanValue()) {
                super.mo288onPointerEventH0pRuoY(akcVar, ckcVar, j);
                break;
            }
        }
        if (ckcVar == ckc.Main && ekc.m1686equalsimpl0(akcVar.m175getType7fucELk(), ekc.b.m1695getScroll7fucELk())) {
            m301processMouseWheelEventO0kMr_c(akcVar, j);
        }
    }

    @Override // defpackage.fe8
    /* JADX INFO: renamed from: onPreKeyEvent-ZmokQxo, reason: not valid java name */
    public boolean mo303onPreKeyEventZmokQxo(@dza KeyEvent keyEvent) {
        return false;
    }

    @Override // androidx.compose.foundation.gestures.d
    public boolean startDragImmediately() {
        return this.w1.shouldScrollImmediately();
    }

    public final void update(@dza h9e h9eVar, @dza xqb xqbVar, @k1b dtb dtbVar, boolean z, boolean z2, @k1b cs5 cs5Var, @k1b voa voaVar, @k1b bc1 bc1Var) {
        boolean z3;
        if (getEnabled() != z) {
            this.x1.setEnabled(z);
            this.u1.update(z);
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z4 = z3;
        boolean zUpdate = this.w1.update(h9eVar, xqbVar, dtbVar, z2, cs5Var == null ? this.v1 : cs5Var, this.t1);
        this.y1.update(xqbVar, z2, bc1Var);
        this.q1 = dtbVar;
        this.r1 = cs5Var;
        update(androidx.compose.foundation.gestures.g.a, z, voaVar, this.w1.isVertical() ? xqb.Vertical : xqb.Horizontal, zUpdate);
        if (z4) {
            clearScrollSemanticsActions();
            ree.invalidateSemantics(this);
        }
    }
}
