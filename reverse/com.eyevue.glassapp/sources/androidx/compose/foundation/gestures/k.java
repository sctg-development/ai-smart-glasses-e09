package androidx.compose.foundation.gestures;

import defpackage.ah8;
import defpackage.asf;
import defpackage.dza;
import defpackage.ex3;
import defpackage.gdd;
import defpackage.gm6;
import defpackage.ing;
import defpackage.jng;
import defpackage.jpd;
import defpackage.k1b;
import defpackage.kib;
import defpackage.ll0;
import defpackage.ms1;
import defpackage.of1;
import defpackage.opd;
import defpackage.r13;
import defpackage.s13;
import defpackage.si3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uq9;
import defpackage.uy2;
import defpackage.v13;
import defpackage.w08;
import defpackage.wd6;
import defpackage.wm6;
import defpackage.yrf;
import defpackage.zkc;
import defpackage.zr1;
import defpackage.zrf;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class k extends ex3 {

    @dza
    public jng g1;

    @dza
    public gm6<? super kib, Boolean> h1;
    public boolean i1;
    public boolean j1;

    @dza
    public final gm6<kib, Boolean> k1 = new b();

    @dza
    public final zr1<i> l1 = ms1.Channel$default(Integer.MAX_VALUE, null, null, 6, null);

    @dza
    public final asf m1 = (asf) a(zrf.SuspendingPointerInputModifierNode(new a(null)));

    @si3(c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1", f = "Transformable.kt", i = {}, l = {155}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<zkc, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.k$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1", f = "Transformable.kt", i = {}, l = {uq9.D1}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0060a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ zkc c;
            public final /* synthetic */ k d;

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.k$a$a$a, reason: collision with other inner class name */
            @si3(c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1", f = "Transformable.kt", i = {0, 0, 1}, l = {158, 161}, m = "invokeSuspend", n = {"$this$launch", "event", "$this$launch"}, s = {"L$0", "L$1", "L$0"})
            public static final class C0061a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public Object a;
                public Object b;
                public int c;
                public /* synthetic */ Object d;
                public final /* synthetic */ k e;

                /* JADX INFO: renamed from: androidx.compose.foundation.gestures.k$a$a$a$a, reason: collision with other inner class name */
                @si3(c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1$1", f = "Transformable.kt", i = {0}, l = {uq9.y1}, m = "invokeSuspend", n = {"$this$transform"}, s = {"L$0"})
                public static final class C0062a extends yrf implements wm6<ing, uy2<? super u1h>, Object> {
                    public Object a;
                    public int b;
                    public /* synthetic */ Object c;
                    public final /* synthetic */ gdd.h<i> d;
                    public final /* synthetic */ k e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0062a(gdd.h<i> hVar, k kVar, uy2<? super C0062a> uy2Var) {
                        super(2, uy2Var);
                        this.d = hVar;
                        this.e = kVar;
                    }

                    @Override // defpackage.wo0
                    @dza
                    public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                        C0062a c0062a = new C0062a(this.d, this.e, uy2Var);
                        c0062a.c = obj;
                        return c0062a;
                    }

                    @Override // defpackage.wm6
                    @k1b
                    public final Object invoke(@dza ing ingVar, @k1b uy2<? super u1h> uy2Var) {
                        return ((C0062a) create(ingVar, uy2Var)).invokeSuspend(u1h.a);
                    }

                    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
                    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
                    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
                    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
                    /* JADX WARN: Code duplicated, block: B:19:0x005c A[RETURN] */
                    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005a -> B:20:0x005d). Please report as a decompilation issue!!! */
                    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x002f
                        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                        */
                    @Override // defpackage.wo0
                    @defpackage.k1b
                    public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r7) {
                        /*
                            r6 = this;
                            java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                            int r1 = r6.b
                            r2 = 1
                            if (r1 == 0) goto L1f
                            if (r1 != r2) goto L17
                            java.lang.Object r1 = r6.a
                            gdd$h r1 = (gdd.h) r1
                            java.lang.Object r3 = r6.c
                            ing r3 = (defpackage.ing) r3
                            defpackage.opd.throwOnFailure(r7)
                            goto L5d
                        L17:
                            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                            r7.<init>(r0)
                            throw r7
                        L1f:
                            defpackage.opd.throwOnFailure(r7)
                            java.lang.Object r7 = r6.c
                            ing r7 = (defpackage.ing) r7
                            r3 = r7
                        L27:
                            gdd$h<androidx.compose.foundation.gestures.i> r7 = r6.d
                            T r7 = r7.a
                            boolean r1 = r7 instanceof androidx.compose.foundation.gestures.i.c
                            if (r1 != 0) goto L60
                            boolean r1 = r7 instanceof androidx.compose.foundation.gestures.i.a
                            if (r1 == 0) goto L36
                            androidx.compose.foundation.gestures.i$a r7 = (androidx.compose.foundation.gestures.i.a) r7
                            goto L37
                        L36:
                            r7 = 0
                        L37:
                            if (r7 == 0) goto L48
                            float r1 = r7.getZoomChange()
                            long r4 = r7.m305getPanChangeF1C5BW0()
                            float r7 = r7.getRotationChange()
                            r3.mo2297transformByd4ec7I(r1, r4, r7)
                        L48:
                            gdd$h<androidx.compose.foundation.gestures.i> r1 = r6.d
                            androidx.compose.foundation.gestures.k r7 = r6.e
                            zr1 r7 = androidx.compose.foundation.gestures.k.access$getChannel$p(r7)
                            r6.c = r3
                            r6.a = r1
                            r6.b = r2
                            java.lang.Object r7 = r7.receive(r6)
                            if (r7 != r0) goto L5d
                            return r0
                        L5d:
                            r1.a = r7
                            goto L27
                        L60:
                            u1h r7 = defpackage.u1h.a
                            return r7
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.k.a.C0060a.C0061a.C0062a.invokeSuspend(java.lang.Object):java.lang.Object");
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0061a(k kVar, uy2<? super C0061a> uy2Var) {
                    super(2, uy2Var);
                    this.e = kVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    C0061a c0061a = new C0061a(this.e, uy2Var);
                    c0061a.d = obj;
                    return c0061a;
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((C0061a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                /* JADX WARN: Code duplicated, block: B:15:0x003c  */
                /* JADX WARN: Code duplicated, block: B:17:0x0055 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:18:0x0056  */
                /* JADX WARN: Code duplicated, block: B:23:0x007f A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:29:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0080 -> B:13:0x0036). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                @Override // defpackage.wo0
                @defpackage.k1b
                public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r10) {
                    /*
                        r9 = this;
                        java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                        int r1 = r9.c
                        r2 = 2
                        r3 = 1
                        if (r1 == 0) goto L2f
                        if (r1 == r3) goto L1f
                        if (r1 != r2) goto L17
                        java.lang.Object r1 = r9.d
                        r13 r1 = (defpackage.r13) r1
                        defpackage.opd.throwOnFailure(r10)     // Catch: java.util.concurrent.CancellationException -> L15
                    L15:
                        r10 = r1
                        goto L36
                    L17:
                        java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r10.<init>(r0)
                        throw r10
                    L1f:
                        java.lang.Object r1 = r9.b
                        gdd$h r1 = (gdd.h) r1
                        java.lang.Object r4 = r9.a
                        gdd$h r4 = (gdd.h) r4
                        java.lang.Object r5 = r9.d
                        r13 r5 = (defpackage.r13) r5
                        defpackage.opd.throwOnFailure(r10)
                        goto L59
                    L2f:
                        defpackage.opd.throwOnFailure(r10)
                        java.lang.Object r10 = r9.d
                        r13 r10 = (defpackage.r13) r10
                    L36:
                        boolean r1 = defpackage.s13.isActive(r10)
                        if (r1 == 0) goto L82
                        gdd$h r1 = new gdd$h
                        r1.<init>()
                        androidx.compose.foundation.gestures.k r4 = r9.e
                        zr1 r4 = androidx.compose.foundation.gestures.k.access$getChannel$p(r4)
                        r9.d = r10
                        r9.a = r1
                        r9.b = r1
                        r9.c = r3
                        java.lang.Object r4 = r4.receive(r9)
                        if (r4 != r0) goto L56
                        return r0
                    L56:
                        r5 = r10
                        r10 = r4
                        r4 = r1
                    L59:
                        r1.a = r10
                        T r10 = r4.a
                        boolean r10 = r10 instanceof androidx.compose.foundation.gestures.i.b
                        if (r10 == 0) goto L80
                        androidx.compose.foundation.gestures.k r10 = r9.e     // Catch: java.util.concurrent.CancellationException -> L80
                        jng r10 = androidx.compose.foundation.gestures.k.access$getState$p(r10)     // Catch: java.util.concurrent.CancellationException -> L80
                        tqa r1 = defpackage.tqa.UserInput     // Catch: java.util.concurrent.CancellationException -> L80
                        androidx.compose.foundation.gestures.k$a$a$a$a r6 = new androidx.compose.foundation.gestures.k$a$a$a$a     // Catch: java.util.concurrent.CancellationException -> L80
                        androidx.compose.foundation.gestures.k r7 = r9.e     // Catch: java.util.concurrent.CancellationException -> L80
                        r8 = 0
                        r6.<init>(r4, r7, r8)     // Catch: java.util.concurrent.CancellationException -> L80
                        r9.d = r5     // Catch: java.util.concurrent.CancellationException -> L80
                        r9.a = r8     // Catch: java.util.concurrent.CancellationException -> L80
                        r9.b = r8     // Catch: java.util.concurrent.CancellationException -> L80
                        r9.c = r2     // Catch: java.util.concurrent.CancellationException -> L80
                        java.lang.Object r10 = r10.transform(r1, r6, r9)     // Catch: java.util.concurrent.CancellationException -> L80
                        if (r10 != r0) goto L80
                        return r0
                    L80:
                        r10 = r5
                        goto L36
                    L82:
                        u1h r10 = defpackage.u1h.a
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.k.a.C0060a.C0061a.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.k$a$a$b */
            @si3(c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$2", f = "Transformable.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {})
            public static final class b extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
                public int a;
                public /* synthetic */ Object b;
                public final /* synthetic */ k c;
                public final /* synthetic */ r13 d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(k kVar, r13 r13Var, uy2<? super b> uy2Var) {
                    super(2, uy2Var);
                    this.c = kVar;
                    this.d = r13Var;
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
                public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((b) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    try {
                        try {
                            if (i == 0) {
                                opd.throwOnFailure(obj);
                                ll0 ll0Var = (ll0) this.b;
                                boolean z = this.c.i1;
                                zr1 zr1Var = this.c.l1;
                                gm6 gm6Var = this.c.k1;
                                this.a = 1;
                                if (j.detectZoom(ll0Var, z, zr1Var, gm6Var, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                opd.throwOnFailure(obj);
                            }
                        } catch (CancellationException e) {
                            if (!s13.isActive(this.d)) {
                                throw e;
                            }
                        }
                        this.c.l1.mo1088trySendJP2dKIU(i.c.a);
                        return u1h.a;
                    } catch (Throwable th) {
                        this.c.l1.mo1088trySendJP2dKIU(i.c.a);
                        throw th;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0060a(zkc zkcVar, k kVar, uy2<? super C0060a> uy2Var) {
                super(2, uy2Var);
                this.c = zkcVar;
                this.d = kVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                C0060a c0060a = new C0060a(this.c, this.d, uy2Var);
                c0060a.b = obj;
                return c0060a;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((C0060a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    r13 r13Var = (r13) this.b;
                    of1.launch$default(r13Var, null, v13.UNDISPATCHED, new C0061a(this.d, null), 1, null);
                    zkc zkcVar = this.c;
                    b bVar = new b(this.d, r13Var, null);
                    this.a = 1;
                    if (wd6.awaitEachGesture(zkcVar, bVar, this) == coroutine_suspended) {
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

        public a(uy2<? super a> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = k.this.new a(uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza zkc zkcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(zkcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                zkc zkcVar = (zkc) this.b;
                if (!k.this.j1) {
                    return u1h.a;
                }
                C0060a c0060a = new C0060a(zkcVar, k.this, null);
                this.a = 1;
                if (s13.coroutineScope(c0060a, this) == coroutine_suspended) {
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

    public static final class b extends ah8 implements gm6<kib, Boolean> {
        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Boolean invoke(kib kibVar) {
            return m307invokek4lQ0M(kibVar.m2909unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final Boolean m307invokek4lQ0M(long j) {
            return (Boolean) k.this.h1.invoke(kib.m2888boximpl(j));
        }
    }

    public k(@dza jng jngVar, @dza gm6<? super kib, Boolean> gm6Var, boolean z, boolean z2) {
        this.g1 = jngVar;
        this.h1 = gm6Var;
        this.i1 = z;
        this.j1 = z2;
    }

    public final void update(@dza jng jngVar, @dza gm6<? super kib, Boolean> gm6Var, boolean z, boolean z2) {
        this.h1 = gm6Var;
        if (t08.areEqual(this.g1, jngVar) && this.j1 == z2 && this.i1 == z) {
            return;
        }
        this.g1 = jngVar;
        this.j1 = z2;
        this.i1 = z;
        this.m1.resetPointerInputHandler();
    }
}
