package androidx.compose.foundation.gestures;

import com.mylhyl.circledialog.params.PopupParams;
import defpackage.ah8;
import defpackage.akc;
import defpackage.asf;
import defpackage.bgh;
import defpackage.ckc;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.ex3;
import defpackage.gdd;
import defpackage.gm6;
import defpackage.h7h;
import defpackage.hh4;
import defpackage.k1b;
import defpackage.kch;
import defpackage.kib;
import defpackage.lch;
import defpackage.ms1;
import defpackage.och;
import defpackage.of1;
import defpackage.oib;
import defpackage.okc;
import defpackage.opd;
import defpackage.p9f;
import defpackage.r13;
import defpackage.rch;
import defpackage.s13;
import defpackage.si3;
import defpackage.sn2;
import defpackage.t08;
import defpackage.tn2;
import defpackage.ts1;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.vg4;
import defpackage.voa;
import defpackage.w08;
import defpackage.wg4;
import defpackage.wkc;
import defpackage.wm6;
import defpackage.xqb;
import defpackage.xy2;
import defpackage.yn2;
import defpackage.yrf;
import defpackage.zkc;
import defpackage.zr1;
import defpackage.zrf;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Draggable.kt\nandroidx/compose/foundation/gestures/DragGestureNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,649:1\n1#2:650\n*E\n"})
public abstract class d extends ex3 implements wkc, sn2 {
    public static final int p1 = 8;

    @k1b
    public xqb g1;

    @dza
    public gm6<? super okc, Boolean> h1;
    public boolean i1;

    @k1b
    public voa j1;

    @dza
    public final gm6<okc, Boolean> k1 = new a();

    @k1b
    public zr1<androidx.compose.foundation.gestures.c> l1;

    @k1b
    public wg4.b m1;
    public boolean n1;

    @k1b
    public asf o1;

    public static final class a extends ah8 implements gm6<okc, Boolean> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza okc okcVar) {
            return d.this.c().invoke(okcVar);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1", f = "Draggable.kt", i = {}, l = {PopupParams.s1}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<zkc, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;

        @si3(c = "androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$1", f = "Draggable.kt", i = {0}, l = {523}, m = "invokeSuspend", n = {"$this$coroutineScope"}, s = {"L$0"})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public final /* synthetic */ dm6<Boolean> C;
            public final /* synthetic */ wm6<okc, kib, u1h> F;
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ d c;
            public final /* synthetic */ zkc d;
            public final /* synthetic */ wm6<okc, kib, u1h> e;
            public final /* synthetic */ gm6<okc, u1h> f;
            public final /* synthetic */ dm6<u1h> m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(d dVar, zkc zkcVar, wm6<? super okc, ? super kib, u1h> wm6Var, gm6<? super okc, u1h> gm6Var, dm6<u1h> dm6Var, dm6<Boolean> dm6Var2, wm6<? super okc, ? super kib, u1h> wm6Var2, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = dVar;
                this.d = zkcVar;
                this.e = wm6Var;
                this.f = gm6Var;
                this.m = dm6Var;
                this.C = dm6Var2;
                this.F = wm6Var2;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.c, this.d, this.e, this.f, this.m, this.C, this.F, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x004e  */
            /* JADX WARN: Code duplicated, block: B:25:0x0060  */
            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                r13 r13Var;
                CancellationException e;
                zr1 zr1Var;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    r13 r13Var2 = (r13) this.b;
                    try {
                        xqb xqbVar = this.c.g1;
                        zkc zkcVar = this.d;
                        wm6<okc, kib, u1h> wm6Var = this.e;
                        gm6<okc, u1h> gm6Var = this.f;
                        dm6<u1h> dm6Var = this.m;
                        dm6<Boolean> dm6Var2 = this.C;
                        wm6<okc, kib, u1h> wm6Var2 = this.F;
                        this.b = r13Var2;
                        this.a = 1;
                        if (vg4.detectDragGestures(zkcVar, wm6Var, gm6Var, dm6Var, dm6Var2, xqbVar, wm6Var2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (CancellationException e2) {
                        r13Var = r13Var2;
                        e = e2;
                        zr1Var = this.c.l1;
                        if (zr1Var != null) {
                            ts1.m4511boximpl(zr1Var.mo1088trySendJP2dKIU(androidx.compose.foundation.gestures.c.a.b));
                        }
                        if (!s13.isActive(r13Var)) {
                            throw e;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r13Var = (r13) this.b;
                    try {
                        opd.throwOnFailure(obj);
                    } catch (CancellationException e3) {
                        e = e3;
                        zr1Var = this.c.l1;
                        if (zr1Var != null) {
                            ts1.m4511boximpl(zr1Var.mo1088trySendJP2dKIU(androidx.compose.foundation.gestures.c.a.b));
                        }
                        if (!s13.isActive(r13Var)) {
                            throw e;
                        }
                    }
                }
                return u1h.a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.d$b$b, reason: collision with other inner class name */
        public static final class C0054b extends ah8 implements wm6<okc, kib, u1h> {
            public final /* synthetic */ och a;
            public final /* synthetic */ d b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0054b(och ochVar, d dVar) {
                super(2);
                this.a = ochVar;
                this.b = dVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(okc okcVar, kib kibVar) {
                m289invokeUv8p0NA(okcVar, kibVar.m2909unboximpl());
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
            public final void m289invokeUv8p0NA(@dza okc okcVar, long j) {
                rch.addPointerInputChange(this.a, okcVar);
                zr1 zr1Var = this.b.l1;
                if (zr1Var != null) {
                    ts1.m4511boximpl(zr1Var.mo1088trySendJP2dKIU(new androidx.compose.foundation.gestures.c.b(j, null)));
                }
            }
        }

        public static final class c extends ah8 implements dm6<u1h> {
            public final /* synthetic */ d a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(d dVar) {
                super(0);
                this.a = dVar;
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ u1h invoke() {
                invoke2();
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                zr1 zr1Var = this.a.l1;
                if (zr1Var != null) {
                    ts1.m4511boximpl(zr1Var.mo1088trySendJP2dKIU(androidx.compose.foundation.gestures.c.a.b));
                }
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.d$b$d, reason: collision with other inner class name */
        public static final class C0055d extends ah8 implements gm6<okc, u1h> {
            public final /* synthetic */ och a;
            public final /* synthetic */ d b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0055d(och ochVar, d dVar) {
                super(1);
                this.a = ochVar;
                this.b = dVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(okc okcVar) {
                invoke2(okcVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza okc okcVar) {
                rch.addPointerInputChange(this.a, okcVar);
                float maximumFlingVelocity = ((bgh) tn2.currentValueOf(this.b, yn2.getLocalViewConfiguration())).getMaximumFlingVelocity();
                long jM3567calculateVelocityAH228Gc = this.a.m3567calculateVelocityAH228Gc(lch.Velocity(maximumFlingVelocity, maximumFlingVelocity));
                this.a.resetTracking();
                zr1 zr1Var = this.b.l1;
                if (zr1Var != null) {
                    ts1.m4511boximpl(zr1Var.mo1088trySendJP2dKIU(new androidx.compose.foundation.gestures.c.d(hh4.m2179toValidVelocityTH1AsA0(jM3567calculateVelocityAH228Gc), null)));
                }
            }
        }

        public static final class e extends ah8 implements wm6<okc, kib, u1h> {
            public final /* synthetic */ d a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(d dVar) {
                super(2);
                this.a = dVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(okc okcVar, kib kibVar) {
                m290invokeUv8p0NA(okcVar, kibVar.m2909unboximpl());
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
            public final void m290invokeUv8p0NA(@dza okc okcVar, long j) {
                if (this.a.c().invoke(okcVar).booleanValue()) {
                    if (!this.a.n1) {
                        if (this.a.l1 == null) {
                            this.a.l1 = ms1.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
                        }
                        this.a.startListeningForEvents();
                    }
                    long jM2903minusMKHz9U = kib.m2903minusMKHz9U(okcVar.m3606getPositionF1C5BW0(), oib.Offset(kib.m2899getXimpl(j) * Math.signum(kib.m2899getXimpl(okcVar.m3606getPositionF1C5BW0())), kib.m2900getYimpl(j) * Math.signum(kib.m2900getYimpl(okcVar.m3606getPositionF1C5BW0()))));
                    zr1 zr1Var = this.a.l1;
                    if (zr1Var != null) {
                        ts1.m4511boximpl(zr1Var.mo1088trySendJP2dKIU(new androidx.compose.foundation.gestures.c.C0053c(jM2903minusMKHz9U, null)));
                    }
                }
            }
        }

        public static final class f extends ah8 implements dm6<Boolean> {
            public final /* synthetic */ d a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(d dVar) {
                super(0);
                this.a = dVar;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @dza
            public final Boolean invoke() {
                return Boolean.valueOf(!this.a.startDragImmediately());
            }
        }

        public b(uy2<? super b> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = d.this.new b(uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza zkc zkcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(zkcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                zkc zkcVar = (zkc) this.b;
                och ochVar = new och();
                a aVar = new a(d.this, zkcVar, new e(d.this), new C0055d(ochVar, d.this), new c(d.this), new f(d.this), new C0054b(ochVar, d.this), null);
                this.a = 1;
                if (s13.coroutineScope(aVar, this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", i = {0}, l = {563}, m = "processDragCancel", n = {"this"}, s = {"L$0"})
    public static final class c extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public c(uy2<? super c> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return d.this.processDragCancel(this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.d$d, reason: collision with other inner class name */
    @si3(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", i = {0, 0, 1, 1, 1}, l = {545, 548}, m = "processDragStart", n = {"this", "event", "this", "event", "interaction"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class C0056d extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int f;

        public C0056d(uy2<? super C0056d> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return d.this.processDragStart(null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", i = {0, 0}, l = {555}, m = "processDragStop", n = {"this", "event"}, s = {"L$0", "L$1"})
    public static final class e extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public e(uy2<? super e> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return d.this.processDragStop(null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1", f = "Draggable.kt", i = {0, 0, 1, 1, 2, 2, 3, 4, 5}, l = {432, h7h.e, 436, 443, 445, 448}, m = "invokeSuspend", n = {"$this$launch", "event", "$this$launch", "event", "$this$launch", "event", "$this$launch", "$this$launch", "$this$launch"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$0", "L$0"})
    public static final class f extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public Object a;
        public Object b;
        public int c;
        public /* synthetic */ Object d;

        @si3(c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1", f = "Draggable.kt", i = {0}, l = {439}, m = "invokeSuspend", n = {"processDelta"}, s = {"L$0"})
        public static final class a extends yrf implements wm6<gm6<? super androidx.compose.foundation.gestures.c.b, ? extends u1h>, uy2<? super u1h>, Object> {
            public Object a;
            public int b;
            public /* synthetic */ Object c;
            public final /* synthetic */ gdd.h<androidx.compose.foundation.gestures.c> d;
            public final /* synthetic */ d e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(gdd.h<androidx.compose.foundation.gestures.c> hVar, d dVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.d = hVar;
                this.e = dVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.d, this.e, uy2Var);
                aVar.c = obj;
                return aVar;
            }

            @k1b
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(@dza gm6<? super androidx.compose.foundation.gestures.c.b, u1h> gm6Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(gm6Var, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002f  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0049 -> B:25:0x005b). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0055 -> B:24:0x0058). Please report as a decompilation issue!!! */
            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                gm6 gm6Var;
                androidx.compose.foundation.gestures.c cVar;
                T t;
                gdd.h<androidx.compose.foundation.gestures.c> hVar;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.b;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    gm6Var = (gm6) this.c;
                    cVar = this.d.a;
                    if (!(cVar instanceof androidx.compose.foundation.gestures.c.d) || (cVar instanceof androidx.compose.foundation.gestures.c.a)) {
                        return u1h.a;
                    }
                    t = 0;
                    androidx.compose.foundation.gestures.c.b bVar = cVar instanceof androidx.compose.foundation.gestures.c.b ? (androidx.compose.foundation.gestures.c.b) cVar : null;
                    if (bVar != null) {
                        gm6Var.invoke(bVar);
                    }
                    hVar = this.d;
                    zr1 zr1Var = this.e.l1;
                    if (zr1Var != null) {
                        this.c = gm6Var;
                        this.a = hVar;
                        this.b = 1;
                        obj = zr1Var.receive(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    hVar.a = t;
                    cVar = this.d.a;
                    if (cVar instanceof androidx.compose.foundation.gestures.c.d) {
                    }
                    return u1h.a;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hVar = (gdd.h) this.a;
                gm6Var = (gm6) this.c;
                opd.throwOnFailure(obj);
                t = (androidx.compose.foundation.gestures.c) obj;
                hVar.a = t;
                cVar = this.d.a;
                if (cVar instanceof androidx.compose.foundation.gestures.c.d) {
                }
                return u1h.a;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ Object invoke(gm6<? super androidx.compose.foundation.gestures.c.b, ? extends u1h> gm6Var, uy2<? super u1h> uy2Var) {
                return invoke2((gm6<? super androidx.compose.foundation.gestures.c.b, u1h>) gm6Var, uy2Var);
            }
        }

        public f(uy2<? super f> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            f fVar = d.this.new f(uy2Var);
            fVar.d = obj;
            return fVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((f) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x005e A[PHI: r4
          0x005e: PHI (r4v7 r13) = (r4v0 r13), (r4v3 r13), (r4v3 r13), (r4v3 r13), (r4v5 r13), (r4v8 r13) binds: [B:18:0x0056, B:45:0x00db, B:47:0x00ea, B:41:0x00d4, B:30:0x008d, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:21:0x0064  */
        /* JADX WARN: Code duplicated, block: B:23:0x0071  */
        /* JADX WARN: Code duplicated, block: B:25:0x0080 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x0081  */
        /* JADX WARN: Code duplicated, block: B:28:0x0085  */
        /* JADX WARN: Code duplicated, block: B:31:0x008f  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:37:0x00b9 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:40:0x00c0 A[Catch: CancellationException -> 0x00d7, TryCatch #1 {CancellationException -> 0x00d7, blocks: (B:38:0x00ba, B:40:0x00c0, B:44:0x00d9, B:46:0x00dd), top: B:57:0x00ba }] */
        /* JADX WARN: Code duplicated, block: B:42:0x00d6 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:44:0x00d9 A[Catch: CancellationException -> 0x00d7, TryCatch #1 {CancellationException -> 0x00d7, blocks: (B:38:0x00ba, B:40:0x00c0, B:44:0x00d9, B:46:0x00dd), top: B:57:0x00ba }] */
        /* JADX WARN: Code duplicated, block: B:46:0x00dd A[Catch: CancellationException -> 0x00d7, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x00d7, blocks: (B:38:0x00ba, B:40:0x00c0, B:44:0x00d9, B:46:0x00dd), top: B:57:0x00ba }] */
        /* JADX WARN: Code duplicated, block: B:48:0x00ec A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:52:0x00fd  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x008d -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00d4 -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00db -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00ea -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00fa -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:34:0x00a3
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r7) {
            /*
                Method dump skipped, instruction units count: 274
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.d.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public d(@dza gm6<? super okc, Boolean> gm6Var, boolean z, @k1b voa voaVar, @k1b xqb xqbVar) {
        this.g1 = xqbVar;
        this.h1 = gm6Var;
        this.i1 = z;
        this.j1 = voaVar;
    }

    private final asf initializePointerInputNode() {
        return zrf.SuspendingPointerInputModifierNode(new b(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object processDragCancel(uy2<? super u1h> uy2Var) {
        c cVar;
        d dVar;
        if (uy2Var instanceof c) {
            cVar = (c) uy2Var;
            int i = cVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.d = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(uy2Var);
            }
        } else {
            cVar = new c(uy2Var);
        }
        Object obj = cVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = cVar.d;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            wg4.b bVar = this.m1;
            if (bVar != null) {
                voa voaVar = this.j1;
                if (voaVar != null) {
                    wg4.a aVar = new wg4.a(bVar);
                    cVar.a = this;
                    cVar.d = 1;
                    if (voaVar.emit(aVar, cVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                dVar = this;
            } else {
                dVar = this;
            }
            dVar.mo282onDragStoppedTH1AsA0(kch.b.m2591getZero9UxMQ8M());
            return u1h.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dVar = (d) cVar.a;
        opd.throwOnFailure(obj);
        dVar.m1 = null;
        dVar.mo282onDragStoppedTH1AsA0(kch.b.m2591getZero9UxMQ8M());
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object processDragStart(androidx.compose.foundation.gestures.c.C0053c c0053c, uy2<? super u1h> uy2Var) {
        C0056d c0056d;
        d dVar;
        voa voaVar;
        wg4.b bVar;
        androidx.compose.foundation.gestures.c.C0053c c0053c2;
        wg4.b bVar2;
        d dVar2;
        if (uy2Var instanceof C0056d) {
            c0056d = (C0056d) uy2Var;
            int i = c0056d.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0056d.f = i - Integer.MIN_VALUE;
            } else {
                c0056d = new C0056d(uy2Var);
            }
        } else {
            c0056d = new C0056d(uy2Var);
        }
        Object obj = c0056d.d;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = c0056d.f;
        if (i2 != 0) {
            if (i2 == 1) {
                c0053c = (androidx.compose.foundation.gestures.c.C0053c) c0056d.b;
                dVar = (d) c0056d.a;
                opd.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar2 = (wg4.b) c0056d.c;
                c0053c2 = (androidx.compose.foundation.gestures.c.C0053c) c0056d.b;
                dVar2 = (d) c0056d.a;
                opd.throwOnFailure(obj);
            }
            bVar = bVar2;
            dVar = dVar2;
            c0053c = c0053c2;
            dVar.m1 = bVar;
            dVar.mo281onDragStartedk4lQ0M(c0053c.m286getStartPointF1C5BW0());
            return u1h.a;
        }
        opd.throwOnFailure(obj);
        wg4.b bVar3 = this.m1;
        if (bVar3 != null && (voaVar = this.j1) != null) {
            wg4.a aVar = new wg4.a(bVar3);
            c0056d.a = this;
            c0056d.b = c0053c;
            c0056d.f = 1;
            if (voaVar.emit(aVar, c0056d) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        dVar = this;
        bVar = new wg4.b();
        voa voaVar2 = dVar.j1;
        if (voaVar2 != null) {
            c0056d.a = dVar;
            c0056d.b = c0053c;
            c0056d.c = bVar;
            c0056d.f = 2;
            if (voaVar2.emit(bVar, c0056d) == coroutine_suspended) {
                return coroutine_suspended;
            }
            c0053c2 = c0053c;
            bVar2 = bVar;
            dVar2 = dVar;
            bVar = bVar2;
            dVar = dVar2;
            c0053c = c0053c2;
        }
        dVar.m1 = bVar;
        dVar.mo281onDragStartedk4lQ0M(c0053c.m286getStartPointF1C5BW0());
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object processDragStop(androidx.compose.foundation.gestures.c.d dVar, uy2<? super u1h> uy2Var) {
        e eVar;
        d dVar2;
        if (uy2Var instanceof e) {
            eVar = (e) uy2Var;
            int i = eVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.e = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(uy2Var);
            }
        } else {
            eVar = new e(uy2Var);
        }
        Object obj = eVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = eVar.e;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            wg4.b bVar = this.m1;
            if (bVar != null) {
                voa voaVar = this.j1;
                if (voaVar != null) {
                    wg4.c cVar = new wg4.c(bVar);
                    eVar.a = this;
                    eVar.b = dVar;
                    eVar.e = 1;
                    if (voaVar.emit(cVar, eVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                dVar2 = this;
            } else {
                dVar2 = this;
            }
            dVar2.mo282onDragStoppedTH1AsA0(dVar.m287getVelocity9UxMQ8M());
            return u1h.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dVar = (androidx.compose.foundation.gestures.c.d) eVar.b;
        dVar2 = (d) eVar.a;
        opd.throwOnFailure(obj);
        dVar2.m1 = null;
        dVar2.mo282onDragStoppedTH1AsA0(dVar.m287getVelocity9UxMQ8M());
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startListeningForEvents() {
        this.n1 = true;
        of1.launch$default(getCoroutineScope(), null, null, new f(null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void update$default(d dVar, gm6 gm6Var, boolean z, voa voaVar, xqb xqbVar, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if ((i & 1) != 0) {
            gm6Var = dVar.h1;
        }
        if ((i & 2) != 0) {
            z = dVar.i1;
        }
        boolean z3 = z;
        if ((i & 4) != 0) {
            voaVar = dVar.j1;
        }
        voa voaVar2 = voaVar;
        if ((i & 8) != 0) {
            xqbVar = dVar.g1;
        }
        xqb xqbVar2 = xqbVar;
        if ((i & 16) != 0) {
            z2 = false;
        }
        dVar.update(gm6Var, z3, voaVar2, xqbVar2, z2);
    }

    @dza
    public final gm6<okc, Boolean> c() {
        return this.h1;
    }

    public final void disposeInteractionSource() {
        wg4.b bVar = this.m1;
        if (bVar != null) {
            voa voaVar = this.j1;
            if (voaVar != null) {
                voaVar.tryEmit(new wg4.a(bVar));
            }
            this.m1 = null;
        }
    }

    @k1b
    public abstract Object drag(@dza wm6<? super gm6<? super androidx.compose.foundation.gestures.c.b, u1h>, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var);

    public final boolean getEnabled() {
        return this.i1;
    }

    @k1b
    public final voa getInteractionSource() {
        return this.j1;
    }

    @Override // defpackage.wkc
    public void onCancelPointerInput() {
        asf asfVar = this.o1;
        if (asfVar != null) {
            asfVar.onCancelPointerInput();
        }
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        this.n1 = false;
        disposeInteractionSource();
    }

    /* JADX INFO: renamed from: onDragStarted-k-4lQ0M */
    public abstract void mo281onDragStartedk4lQ0M(long j);

    /* JADX INFO: renamed from: onDragStopped-TH1AsA0 */
    public abstract void mo282onDragStoppedTH1AsA0(long j);

    @Override // defpackage.wkc
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY, reason: not valid java name */
    public void mo288onPointerEventH0pRuoY(@dza akc akcVar, @dza ckc ckcVar, long j) {
        if (this.i1 && this.o1 == null) {
            this.o1 = (asf) a(initializePointerInputNode());
        }
        asf asfVar = this.o1;
        if (asfVar != null) {
            asfVar.mo288onPointerEventH0pRuoY(akcVar, ckcVar, j);
        }
    }

    public abstract boolean startDragImmediately();

    public final void update(@dza gm6<? super okc, Boolean> gm6Var, boolean z, @k1b voa voaVar, @k1b xqb xqbVar, boolean z2) {
        asf asfVar;
        this.h1 = gm6Var;
        boolean z3 = true;
        if (this.i1 != z) {
            this.i1 = z;
            if (!z) {
                disposeInteractionSource();
                asf asfVar2 = this.o1;
                if (asfVar2 != null) {
                    b(asfVar2);
                }
                this.o1 = null;
            }
            z2 = true;
        }
        if (!t08.areEqual(this.j1, voaVar)) {
            disposeInteractionSource();
            this.j1 = voaVar;
        }
        if (this.g1 != xqbVar) {
            this.g1 = xqbVar;
        } else {
            z3 = z2;
        }
        if (!z3 || (asfVar = this.o1) == null) {
            return;
        }
        asfVar.resetPointerInputHandler();
    }
}
