package androidx.compose.foundation.relocation;

import androidx.compose.ui.e;
import defpackage.ah8;
import defpackage.crg;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.eo6;
import defpackage.k1b;
import defpackage.ni8;
import defpackage.ocd;
import defpackage.of1;
import defpackage.oo3;
import defpackage.opd;
import defpackage.p9f;
import defpackage.r13;
import defpackage.rb2;
import defpackage.ri8;
import defpackage.s13;
import defpackage.s68;
import defpackage.si3;
import defpackage.t08;
import defpackage.tb1;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.xb1;
import defpackage.xw3;
import defpackage.yrf;
import defpackage.zb1;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nBringIntoViewResponder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewResponder.kt\nandroidx/compose/foundation/relocation/BringIntoViewResponderNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1#2:241\n*E\n"})
public final class c extends e.d implements tb1, ni8, crg {

    @dza
    public static final a g1 = new a(null);
    public static final int h1 = 8;

    @dza
    public zb1 X;
    public final boolean Y;
    public boolean Z;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    @si3(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2", f = "BringIntoViewResponder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super s68>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ ri8 d;
        public final /* synthetic */ dm6<ocd> e;
        public final /* synthetic */ dm6<ocd> f;

        @si3(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$1", f = "BringIntoViewResponder.kt", i = {}, l = {rb2.r}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ c b;
            public final /* synthetic */ ri8 c;
            public final /* synthetic */ dm6<ocd> d;

            /* JADX INFO: renamed from: androidx.compose.foundation.relocation.c$b$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C0089a extends eo6 implements dm6<ocd> {
                public final /* synthetic */ c a;
                public final /* synthetic */ ri8 b;
                public final /* synthetic */ dm6<ocd> c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0089a(c cVar, ri8 ri8Var, dm6<ocd> dm6Var) {
                    super(0, t08.a.class, "localRect", "bringChildIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
                    this.a = cVar;
                    this.b = ri8Var;
                    this.c = dm6Var;
                }

                @Override // defpackage.dm6
                @k1b
                public final ocd invoke() {
                    return c.bringChildIntoView$localRect(this.a, this.b, this.c);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(c cVar, ri8 ri8Var, dm6<ocd> dm6Var, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = cVar;
                this.c = ri8Var;
                this.d = dm6Var;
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
                    zb1 responder = this.b.getResponder();
                    C0089a c0089a = new C0089a(this.b, this.c, this.d);
                    this.a = 1;
                    if (responder.bringChildIntoView(c0089a, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: androidx.compose.foundation.relocation.c$b$b, reason: collision with other inner class name */
        @si3(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$2", f = "BringIntoViewResponder.kt", i = {}, l = {205}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0090b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ c b;
            public final /* synthetic */ dm6<ocd> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0090b(c cVar, dm6<ocd> dm6Var, uy2<? super C0090b> uy2Var) {
                super(2, uy2Var);
                this.b = cVar;
                this.c = dm6Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new C0090b(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((C0090b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                tb1 tb1VarFindBringIntoViewParent;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    if (this.b.isAttached() && (tb1VarFindBringIntoViewParent = xb1.findBringIntoViewParent(this.b)) != null) {
                        ri8 ri8VarRequireLayoutCoordinates = xw3.requireLayoutCoordinates(this.b);
                        dm6<ocd> dm6Var = this.c;
                        this.a = 1;
                        if (tb1VarFindBringIntoViewParent.bringChildIntoView(ri8VarRequireLayoutCoordinates, dm6Var, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ri8 ri8Var, dm6<ocd> dm6Var, dm6<ocd> dm6Var2, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.d = ri8Var;
            this.e = dm6Var;
            this.f = dm6Var2;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = c.this.new b(this.d, this.e, this.f, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super s68> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            r13 r13Var = (r13) this.b;
            of1.launch$default(r13Var, null, null, new a(c.this, this.d, this.e, null), 3, null);
            return of1.launch$default(r13Var, null, null, new C0090b(c.this, this.f, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.relocation.c$c, reason: collision with other inner class name */
    @p9f({"SMAP\nBringIntoViewResponder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewResponder.kt\nandroidx/compose/foundation/relocation/BringIntoViewResponderNode$bringChildIntoView$parentRect$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1#2:241\n*E\n"})
    public static final class C0091c extends ah8 implements dm6<ocd> {
        public final /* synthetic */ ri8 b;
        public final /* synthetic */ dm6<ocd> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0091c(ri8 ri8Var, dm6<ocd> dm6Var) {
            super(0);
            this.b = ri8Var;
            this.c = dm6Var;
        }

        @Override // defpackage.dm6
        @k1b
        public final ocd invoke() {
            ocd ocdVarBringChildIntoView$localRect = c.bringChildIntoView$localRect(c.this, this.b, this.c);
            if (ocdVarBringChildIntoView$localRect != null) {
                return c.this.getResponder().calculateRectForParent(ocdVarBringChildIntoView$localRect);
            }
            return null;
        }
    }

    public c(@dza zb1 zb1Var) {
        this.X = zb1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ocd bringChildIntoView$localRect(c cVar, ri8 ri8Var, dm6<ocd> dm6Var) {
        ocd ocdVarInvoke;
        if (!cVar.isAttached() || !cVar.Z) {
            return null;
        }
        ri8 ri8VarRequireLayoutCoordinates = xw3.requireLayoutCoordinates(cVar);
        if (!ri8Var.isAttached()) {
            ri8Var = null;
        }
        if (ri8Var == null || (ocdVarInvoke = dm6Var.invoke()) == null) {
            return null;
        }
        return androidx.compose.foundation.relocation.b.localRectOf$BringIntoViewRequesterKt__BringIntoViewResponderKt(ri8VarRequireLayoutCoordinates, ri8Var, ocdVarInvoke);
    }

    @Override // defpackage.tb1
    @k1b
    public Object bringChildIntoView(@dza ri8 ri8Var, @dza dm6<ocd> dm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objCoroutineScope = s13.coroutineScope(new b(ri8Var, dm6Var, new C0091c(ri8Var, dm6Var), null), uy2Var);
        return objCoroutineScope == w08.getCOROUTINE_SUSPENDED() ? objCoroutineScope : u1h.a;
    }

    @dza
    public final zb1 getResponder() {
        return this.X;
    }

    @Override // androidx.compose.ui.e.d
    public boolean getShouldAutoInvalidate() {
        return this.Y;
    }

    @Override // defpackage.crg
    @dza
    public Object getTraverseKey() {
        return g1;
    }

    @Override // defpackage.ni8
    public void onPlaced(@dza ri8 ri8Var) {
        this.Z = true;
    }

    public final void setResponder(@dza zb1 zb1Var) {
        this.X = zb1Var;
    }
}
