package defpackage;

import android.view.KeyEvent;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/AbstractClickableNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1301:1\n1#2:1302\n1855#3,2:1303\n175#4:1305\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/AbstractClickableNode\n*L\n1003#1:1303,2\n1031#1:1305\n*E\n"})
public abstract class p0 extends ex3 implements wkc, fe8, va6, qee, crg {

    @dza
    public static final a y1 = new a(null);
    public static final int z1 = 8;

    @k1b
    public voa g1;

    @k1b
    public ho7 h1;

    @k1b
    public String i1;

    @k1b
    public asd j1;
    public boolean k1;

    @dza
    public dm6<u1h> l1;
    public final boolean m1;

    @dza
    public final zb6 n1;

    @dza
    public final bc6 o1;

    @k1b
    public asf p1;

    @k1b
    public ww3 q1;

    @k1b
    public xsc.b r1;

    @k1b
    public g97.a s1;

    @dza
    public final Map<kd8, xsc.b> t1;
    public long u1;

    @k1b
    public voa v1;
    public boolean w1;

    @dza
    public final Object x1;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends ah8 implements dm6<Boolean> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            p0.this.d().invoke();
            return Boolean.TRUE;
        }
    }

    @si3(c = "androidx.compose.foundation.AbstractClickableNode$emitHoverEnter$1$1", f = "Clickable.kt", i = {}, l = {1174}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ voa b;
        public final /* synthetic */ g97.a c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(voa voaVar, g97.a aVar, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.b = voaVar;
            this.c = aVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new c(this.b, this.c, uy2Var);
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
                voa voaVar = this.b;
                g97.a aVar = this.c;
                this.a = 1;
                if (voaVar.emit(aVar, this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.AbstractClickableNode$emitHoverExit$1$1$1", f = "Clickable.kt", i = {}, l = {1186}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ voa b;
        public final /* synthetic */ g97.b c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(voa voaVar, g97.b bVar, uy2<? super d> uy2Var) {
            super(2, uy2Var);
            this.b = voaVar;
            this.c = bVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new d(this.b, this.c, uy2Var);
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
                voa voaVar = this.b;
                g97.b bVar = this.c;
                this.a = 1;
                if (voaVar.emit(bVar, this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1", f = "Clickable.kt", i = {0, 1, 2}, l = {1139, 1141, 1148, 1149, 1158}, m = "invokeSuspend", n = {"delayJob", FirebaseAnalytics.d.H, "release"}, s = {"L$0", "Z$0", "L$0"})
    public static final class e extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public boolean a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ vsc d;
        public final /* synthetic */ long e;
        public final /* synthetic */ voa f;
        public final /* synthetic */ p0 m;

        @si3(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1$delayJob$1", f = "Clickable.kt", i = {1}, l = {1133, 1136}, m = "invokeSuspend", n = {"press"}, s = {"L$0"})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public Object a;
            public int b;
            public final /* synthetic */ p0 c;
            public final /* synthetic */ long d;
            public final /* synthetic */ voa e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(p0 p0Var, long j, voa voaVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = p0Var;
                this.d = j;
                this.e = voaVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new a(this.c, this.d, this.e, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                xsc.b bVar;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.b;
                if (i != 0) {
                    if (i == 1) {
                        opd.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bVar = (xsc.b) this.a;
                        opd.throwOnFailure(obj);
                    }
                    this.c.r1 = bVar;
                    return u1h.a;
                }
                opd.throwOnFailure(obj);
                if (this.c.delayPressInteraction()) {
                    long tapIndicationDelay = j02.getTapIndicationDelay();
                    this.b = 1;
                    if (qw3.delay(tapIndicationDelay, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                xsc.b bVar2 = new xsc.b(this.d, null);
                voa voaVar = this.e;
                this.a = bVar2;
                this.b = 2;
                if (voaVar.emit(bVar2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bVar = bVar2;
                this.c.r1 = bVar;
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(vsc vscVar, long j, voa voaVar, p0 p0Var, uy2<? super e> uy2Var) {
            super(2, uy2Var);
            this.d = vscVar;
            this.e = j;
            this.f = voaVar;
            this.m = p0Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            e eVar = new e(this.d, this.e, this.f, this.m, uy2Var);
            eVar.c = obj;
            return eVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((e) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0088  */
        /* JADX WARN: Code duplicated, block: B:28:0x00a0 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:32:0x00ae A[RETURN] */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            s68 s68VarLaunch$default;
            Object objTryAwaitRelease;
            boolean z;
            xsc.b bVar;
            xsc.c cVar;
            voa voaVar;
            xsc.c cVar2;
            voa voaVar2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i != 0) {
                if (i == 1) {
                    s68VarLaunch$default = (s68) this.c;
                    opd.throwOnFailure(obj);
                    objTryAwaitRelease = obj;
                } else if (i == 2) {
                    z = this.a;
                    opd.throwOnFailure(obj);
                    if (z) {
                        bVar = new xsc.b(this.e, null);
                        cVar = new xsc.c(bVar);
                        voaVar = this.f;
                        this.c = cVar;
                        this.b = 3;
                        if (voaVar.emit(bVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        cVar2 = cVar;
                        voaVar2 = this.f;
                        this.c = null;
                        this.b = 4;
                        if (voaVar2.emit(cVar2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else if (i == 3) {
                    cVar2 = (xsc.c) this.c;
                    opd.throwOnFailure(obj);
                    voaVar2 = this.f;
                    this.c = null;
                    this.b = 4;
                    if (voaVar2.emit(cVar2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 4 && i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                this.m.r1 = null;
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            s68VarLaunch$default = of1.launch$default((r13) this.c, null, null, new a(this.m, this.e, this.f, null), 3, null);
            vsc vscVar = this.d;
            this.c = s68VarLaunch$default;
            this.b = 1;
            objTryAwaitRelease = vscVar.tryAwaitRelease(this);
            if (objTryAwaitRelease == coroutine_suspended) {
                return coroutine_suspended;
            }
            boolean zBooleanValue = ((Boolean) objTryAwaitRelease).booleanValue();
            if (s68VarLaunch$default.isActive()) {
                this.c = null;
                this.a = zBooleanValue;
                this.b = 2;
                if (x68.cancelAndJoin(s68VarLaunch$default, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = zBooleanValue;
                if (z) {
                    bVar = new xsc.b(this.e, null);
                    cVar = new xsc.c(bVar);
                    voaVar = this.f;
                    this.c = cVar;
                    this.b = 3;
                    if (voaVar.emit(bVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    cVar2 = cVar;
                    voaVar2 = this.f;
                    this.c = null;
                    this.b = 4;
                    if (voaVar2.emit(cVar2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                xsc.b bVar2 = this.m.r1;
                if (bVar2 != null) {
                    voa voaVar3 = this.f;
                    vw7 cVar3 = zBooleanValue ? new xsc.c(bVar2) : new xsc.a(bVar2);
                    this.c = null;
                    this.b = 5;
                    if (voaVar3.emit(cVar3, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            this.m.r1 = null;
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.foundation.AbstractClickableNode$onKeyEvent$1", f = "Clickable.kt", i = {}, l = {1074}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ xsc.b c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(xsc.b bVar, uy2<? super f> uy2Var) {
            super(2, uy2Var);
            this.c = bVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return p0.this.new f(this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((f) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                voa voaVar = p0.this.g1;
                if (voaVar != null) {
                    xsc.b bVar = this.c;
                    this.a = 1;
                    if (voaVar.emit(bVar, this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.AbstractClickableNode$onKeyEvent$2$1", f = "Clickable.kt", i = {}, l = {1085}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ xsc.b c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(xsc.b bVar, uy2<? super g> uy2Var) {
            super(2, uy2Var);
            this.c = bVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return p0.this.new g(this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((g) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                voa voaVar = p0.this.g1;
                if (voaVar != null) {
                    xsc.c cVar = new xsc.c(this.c);
                    this.a = 1;
                    if (voaVar.emit(cVar, this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.AbstractClickableNode$onPointerEvent$1", f = "Clickable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public h(uy2<? super h> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return p0.this.new h(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((h) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            p0.this.emitHoverEnter();
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.foundation.AbstractClickableNode$onPointerEvent$2", f = "Clickable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class i extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public i(uy2<? super i> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return p0.this.new i(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((i) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            p0.this.emitHoverExit();
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.foundation.AbstractClickableNode$onPointerEvent$3", f = "Clickable.kt", i = {}, l = {1042}, m = "invokeSuspend", n = {}, s = {})
    public static final class j extends yrf implements wm6<zkc, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;

        public j(uy2<? super j> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            j jVar = p0.this.new j(uy2Var);
            jVar.b = obj;
            return jVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza zkc zkcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((j) create(zkcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                zkc zkcVar = (zkc) this.b;
                p0 p0Var = p0.this;
                this.a = 1;
                if (p0Var.clickPointerInput(zkcVar, this) == coroutine_suspended) {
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

    public /* synthetic */ p0(voa voaVar, ho7 ho7Var, boolean z, String str, asd asdVar, dm6 dm6Var, oo3 oo3Var) {
        this(voaVar, ho7Var, z, str, asdVar, dm6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean delayPressInteraction() {
        return androidx.compose.foundation.d.hasScrollableContainer(this) || j02.isComposeRootInScrollableContainer(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitHoverEnter() {
        if (this.s1 == null) {
            g97.a aVar = new g97.a();
            voa voaVar = this.g1;
            if (voaVar != null) {
                of1.launch$default(getCoroutineScope(), null, null, new c(voaVar, aVar, null), 3, null);
            }
            this.s1 = aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitHoverExit() {
        g97.a aVar = this.s1;
        if (aVar != null) {
            g97.b bVar = new g97.b(aVar);
            voa voaVar = this.g1;
            if (voaVar != null) {
                of1.launch$default(getCoroutineScope(), null, null, new d(voaVar, bVar, null), 3, null);
            }
            this.s1 = null;
        }
    }

    private final void initializeIndicationAndInteractionSourceIfNeeded() {
        ho7 ho7Var;
        if (this.q1 == null && (ho7Var = this.h1) != null) {
            if (this.g1 == null) {
                this.g1 = xw7.MutableInteractionSource();
            }
            this.o1.update(this.g1);
            voa voaVar = this.g1;
            t08.checkNotNull(voaVar);
            ww3 ww3VarCreate = ho7Var.create(voaVar);
            a(ww3VarCreate);
            this.q1 = ww3VarCreate;
        }
    }

    private final boolean shouldLazilyCreateIndication() {
        return this.v1 == null && this.h1 != null;
    }

    public void applyAdditionalSemantics(@dza dfe dfeVar) {
    }

    @Override // defpackage.qee
    public final void applySemantics(@dza dfe dfeVar) {
        asd asdVar = this.j1;
        if (asdVar != null) {
            t08.checkNotNull(asdVar);
            afe.m127setRolekuIjeqM(dfeVar, asdVar.m770unboximpl());
        }
        afe.onClick(dfeVar, this.i1, new b());
        if (this.k1) {
            this.o1.applySemantics(dfeVar);
        } else {
            afe.disabled(dfeVar);
        }
        applyAdditionalSemantics(dfeVar);
    }

    public final void c() {
        voa voaVar = this.g1;
        if (voaVar != null) {
            xsc.b bVar = this.r1;
            if (bVar != null) {
                voaVar.tryEmit(new xsc.a(bVar));
            }
            g97.a aVar = this.s1;
            if (aVar != null) {
                voaVar.tryEmit(new g97.b(aVar));
            }
            Iterator<T> it = this.t1.values().iterator();
            while (it.hasNext()) {
                voaVar.tryEmit(new xsc.a((xsc.b) it.next()));
            }
        }
        this.r1 = null;
        this.s1 = null;
        this.t1.clear();
    }

    @k1b
    public abstract Object clickPointerInput(@dza zkc zkcVar, @dza uy2<? super u1h> uy2Var);

    @dza
    public final dm6<u1h> d() {
        return this.l1;
    }

    @k1b
    public final Object e(@dza vsc vscVar, long j2, @dza uy2<? super u1h> uy2Var) {
        Object objCoroutineScope;
        voa voaVar = this.g1;
        return (voaVar == null || (objCoroutineScope = s13.coroutineScope(new e(vscVar, j2, voaVar, this, null), uy2Var)) != w08.getCOROUTINE_SUSPENDED()) ? u1h.a : objCoroutineScope;
    }

    @k1b
    public final u1h f() {
        asf asfVar = this.p1;
        if (asfVar == null) {
            return null;
        }
        asfVar.resetPointerInputHandler();
        return u1h.a;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    public final void g(@k1b voa voaVar, @k1b ho7 ho7Var, boolean z, @k1b String str, @k1b asd asdVar, @dza dm6<u1h> dm6Var) {
        boolean z2;
        boolean z3;
        ww3 ww3Var;
        if (t08.areEqual(this.v1, voaVar)) {
            z2 = false;
        } else {
            c();
            this.v1 = voaVar;
            this.g1 = voaVar;
            z2 = true;
        }
        if (!t08.areEqual(this.h1, ho7Var)) {
            this.h1 = ho7Var;
            z2 = true;
        }
        if (this.k1 != z) {
            if (z) {
                a(this.n1);
                a(this.o1);
            } else {
                b(this.n1);
                b(this.o1);
                c();
            }
            ree.invalidateSemantics(this);
            this.k1 = z;
        }
        if (!t08.areEqual(this.i1, str)) {
            this.i1 = str;
            ree.invalidateSemantics(this);
        }
        if (!t08.areEqual(this.j1, asdVar)) {
            this.j1 = asdVar;
            ree.invalidateSemantics(this);
        }
        this.l1 = dm6Var;
        if (this.w1 != shouldLazilyCreateIndication()) {
            boolean zShouldLazilyCreateIndication = shouldLazilyCreateIndication();
            this.w1 = zShouldLazilyCreateIndication;
            z3 = (zShouldLazilyCreateIndication || this.q1 != null) ? z2 : true;
        }
        if (z3 && ((ww3Var = this.q1) != null || !this.w1)) {
            if (ww3Var != null) {
                b(ww3Var);
            }
            this.q1 = null;
            initializeIndicationAndInteractionSourceIfNeeded();
        }
        this.o1.update(this.g1);
    }

    public final boolean getEnabled() {
        return this.k1;
    }

    @Override // androidx.compose.ui.e.d
    public final boolean getShouldAutoInvalidate() {
        return this.m1;
    }

    @Override // defpackage.qee
    public final boolean getShouldMergeDescendantSemantics() {
        return true;
    }

    @Override // defpackage.crg
    @dza
    public Object getTraverseKey() {
        return this.x1;
    }

    @Override // androidx.compose.ui.e.d
    public final void onAttach() {
        if (!this.w1) {
            initializeIndicationAndInteractionSourceIfNeeded();
        }
        if (this.k1) {
            a(this.n1);
            a(this.o1);
        }
    }

    @Override // defpackage.wkc
    public final void onCancelPointerInput() {
        g97.a aVar;
        voa voaVar = this.g1;
        if (voaVar != null && (aVar = this.s1) != null) {
            voaVar.tryEmit(new g97.b(aVar));
        }
        this.s1 = null;
        asf asfVar = this.p1;
        if (asfVar != null) {
            asfVar.onCancelPointerInput();
        }
    }

    @Override // androidx.compose.ui.e.d
    public final void onDetach() {
        c();
        if (this.v1 == null) {
            this.g1 = null;
        }
        ww3 ww3Var = this.q1;
        if (ww3Var != null) {
            b(ww3Var);
        }
        this.q1 = null;
    }

    @Override // defpackage.va6
    public final void onFocusEvent(@dza qb6 qb6Var) {
        if (qb6Var.isFocused()) {
            initializeIndicationAndInteractionSourceIfNeeded();
        }
        if (this.k1) {
            this.o1.onFocusEvent(qb6Var);
        }
    }

    @Override // defpackage.fe8
    /* JADX INFO: renamed from: onKeyEvent-ZmokQxo */
    public final boolean mo302onKeyEventZmokQxo(@dza KeyEvent keyEvent) {
        initializeIndicationAndInteractionSourceIfNeeded();
        if (this.k1 && j02.m2406isPressZmokQxo(keyEvent)) {
            if (this.t1.containsKey(kd8.m2592boximpl(wd8.m5024getKeyZmokQxo(keyEvent)))) {
                return false;
            }
            xsc.b bVar = new xsc.b(this.u1, null);
            this.t1.put(kd8.m2592boximpl(wd8.m5024getKeyZmokQxo(keyEvent)), bVar);
            if (this.g1 != null) {
                of1.launch$default(getCoroutineScope(), null, null, new f(bVar, null), 3, null);
            }
        } else {
            if (!this.k1 || !j02.m2404isClickZmokQxo(keyEvent)) {
                return false;
            }
            xsc.b bVarRemove = this.t1.remove(kd8.m2592boximpl(wd8.m5024getKeyZmokQxo(keyEvent)));
            if (bVarRemove != null && this.g1 != null) {
                of1.launch$default(getCoroutineScope(), null, null, new g(bVarRemove, null), 3, null);
            }
            this.l1.invoke();
        }
        return true;
    }

    @Override // defpackage.wkc
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public final void mo288onPointerEventH0pRuoY(@dza akc akcVar, @dza ckc ckcVar, long j2) {
        long jM5550getCenterozmzZPI = yu7.m5550getCenterozmzZPI(j2);
        this.u1 = oib.Offset(gu7.m2079getXimpl(jM5550getCenterozmzZPI), gu7.m2080getYimpl(jM5550getCenterozmzZPI));
        initializeIndicationAndInteractionSourceIfNeeded();
        if (this.k1 && ckcVar == ckc.Main) {
            int iM175getType7fucELk = akcVar.m175getType7fucELk();
            ekc.a aVar = ekc.b;
            if (ekc.m1686equalsimpl0(iM175getType7fucELk, aVar.m1690getEnter7fucELk())) {
                of1.launch$default(getCoroutineScope(), null, null, new h(null), 3, null);
            } else if (ekc.m1686equalsimpl0(iM175getType7fucELk, aVar.m1691getExit7fucELk())) {
                of1.launch$default(getCoroutineScope(), null, null, new i(null), 3, null);
            }
        }
        if (this.p1 == null) {
            this.p1 = (asf) a(zrf.SuspendingPointerInputModifierNode(new j(null)));
        }
        asf asfVar = this.p1;
        if (asfVar != null) {
            asfVar.mo288onPointerEventH0pRuoY(akcVar, ckcVar, j2);
        }
    }

    @Override // defpackage.fe8
    /* JADX INFO: renamed from: onPreKeyEvent-ZmokQxo */
    public final boolean mo303onPreKeyEventZmokQxo(@dza KeyEvent keyEvent) {
        return false;
    }

    private p0(voa voaVar, ho7 ho7Var, boolean z, String str, asd asdVar, dm6<u1h> dm6Var) {
        this.g1 = voaVar;
        this.h1 = ho7Var;
        this.i1 = str;
        this.j1 = asdVar;
        this.k1 = z;
        this.l1 = dm6Var;
        this.n1 = new zb6();
        this.o1 = new bc6(this.g1);
        this.t1 = new LinkedHashMap();
        this.u1 = kib.b.m2915getZeroF1C5BW0();
        this.v1 = this.g1;
        this.w1 = shouldLazilyCreateIndication();
        this.x1 = y1;
    }
}
