package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex\n*L\n1#1,1225:1\n81#2:1226\n107#2,2:1227\n81#2:1229\n107#2,2:1230\n81#2:1232\n81#2:1236\n81#2:1240\n107#2,2:1241\n81#2:1243\n107#2,2:1244\n76#3:1233\n109#3,2:1234\n76#3:1237\n109#3,2:1238\n195#4,9:1246\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableState\n*L\n557#1:1226\n557#1:1227,2\n566#1:1229\n566#1:1230,2\n573#1:1232\n645#1:1236\n665#1:1240\n665#1:1241,2\n667#1:1243\n667#1:1244,2\n590#1:1233\n590#1:1234,2\n662#1:1237\n662#1:1238,2\n928#1:1246,9\n*E\n"})
@edf
@u55
public final class eo<T> {

    @dza
    public static final c p = new c(null);
    public static final int q = 0;

    @dza
    public final gm6<Float, Float> a;

    @dza
    public final dm6<Float> b;

    @dza
    public final my<Float> c;

    @dza
    public final ij3<Float> d;

    @dza
    public final gm6<T, Boolean> e;

    @dza
    public final hra f;

    @dza
    public final jqa g;

    @dza
    public final jqa h;

    @dza
    public final bff i;

    @dza
    public final loa j;

    @dza
    public final bff k;

    @dza
    public final loa l;

    @dza
    public final jqa m;

    @dza
    public final jqa n;

    @dza
    public final g o;

    public static final class a extends ah8 implements gm6<T, Boolean> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(T t) {
            return Boolean.TRUE;
        }
    }

    public static final class b extends ah8 implements gm6<T, Boolean> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(T t) {
            return Boolean.TRUE;
        }
    }

    public static final class c {

        public static final class a extends ah8 implements gm6<T, Boolean> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@dza T t) {
                return Boolean.TRUE;
            }
        }

        public static final class b extends ah8 implements wm6<q3e, eo<T>, T> {
            public static final b a = new b();

            public b() {
                super(2);
            }

            @Override // defpackage.wm6
            @k1b
            public final T invoke(@dza q3e q3eVar, @dza eo<T> eoVar) {
                return eoVar.getCurrentValue();
            }
        }

        /* JADX INFO: renamed from: eo$c$c, reason: collision with other inner class name */
        public static final class C0339c extends ah8 implements gm6<T, eo<T>> {
            public final /* synthetic */ gm6<Float, Float> a;
            public final /* synthetic */ dm6<Float> b;
            public final /* synthetic */ my<Float> c;
            public final /* synthetic */ ij3<Float> d;
            public final /* synthetic */ gm6<T, Boolean> e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0339c(gm6<? super Float, Float> gm6Var, dm6<Float> dm6Var, my<Float> myVar, ij3<Float> ij3Var, gm6<? super T, Boolean> gm6Var2) {
                super(1);
                this.a = gm6Var;
                this.b = dm6Var;
                this.c = myVar;
                this.d = ij3Var;
                this.e = gm6Var2;
            }

            @Override // defpackage.gm6
            @k1b
            public final eo<T> invoke(@dza T t) {
                return new eo<>(t, this.a, this.b, this.c, this.d, this.e);
            }
        }

        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ o3e Saver$default(c cVar, my myVar, ij3 ij3Var, gm6 gm6Var, dm6 dm6Var, gm6 gm6Var2, int i, Object obj) {
            if ((i & 16) != 0) {
                gm6Var2 = a.a;
            }
            return cVar.Saver(myVar, ij3Var, gm6Var, dm6Var, gm6Var2);
        }

        @dza
        @u55
        public final <T> o3e<eo<T>, T> Saver(@dza my<Float> myVar, @dza ij3<Float> ij3Var, @dza gm6<? super Float, Float> gm6Var, @dza dm6<Float> dm6Var, @dza gm6<? super T, Boolean> gm6Var2) {
            return p3e.Saver(b.a, new C0339c(gm6Var, dm6Var, myVar, ij3Var, gm6Var2));
        }

        private c() {
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2", f = "AnchoredDraggable.kt", i = {}, l = {835}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements gm6<uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ eo<T> b;
        public final /* synthetic */ an6<co, fh4<T>, uy2<? super u1h>, Object> c;

        public static final class a extends ah8 implements dm6<fh4<T>> {
            public final /* synthetic */ eo<T> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(eo<T> eoVar) {
                super(0);
                this.a = eoVar;
            }

            @Override // defpackage.dm6
            @dza
            public final fh4<T> invoke() {
                return this.a.getAnchors();
            }
        }

        @si3(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2$2", f = "AnchoredDraggable.kt", i = {}, l = {836}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<fh4<T>, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ an6<co, fh4<T>, uy2<? super u1h>, Object> c;
            public final /* synthetic */ eo<T> d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(an6<? super co, ? super fh4<T>, ? super uy2<? super u1h>, ? extends Object> an6Var, eo<T> eoVar, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.c = an6Var;
                this.d = eoVar;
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
            public final Object invoke(@dza fh4<T> fh4Var, @k1b uy2<? super u1h> uy2Var) {
                return ((b) create(fh4Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    fh4<T> fh4Var = (fh4) this.b;
                    an6<co, fh4<T>, uy2<? super u1h>, Object> an6Var = this.c;
                    g gVar = this.d.o;
                    this.a = 1;
                    if (an6Var.invoke(gVar, fh4Var, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(eo<T> eoVar, an6<? super co, ? super fh4<T>, ? super uy2<? super u1h>, ? extends Object> an6Var, uy2<? super d> uy2Var) {
            super(1, uy2Var);
            this.b = eoVar;
            this.c = an6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@dza uy2<?> uy2Var) {
            return new d(this.b, this.c, uy2Var);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@k1b uy2<? super u1h> uy2Var) {
            return ((d) create(uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                a aVar = new a(this.b);
                b bVar = new b(this.c, this.b, null);
                this.a = 1;
                if (androidx.compose.foundation.gestures.a.restartable(aVar, bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            T tClosestAnchor = this.b.getAnchors().closestAnchor(this.b.getOffset());
            if (tClosestAnchor != null) {
                if (Math.abs(this.b.getOffset() - this.b.getAnchors().positionOf(tClosestAnchor)) < 0.5f && this.b.getConfirmValueChange$foundation_release().invoke(tClosestAnchor).booleanValue()) {
                    this.b.setSettledValue(tClosestAnchor);
                    this.b.setCurrentValue(tClosestAnchor);
                }
            }
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.AnchoredDraggableState", f = "AnchoredDraggable.kt", i = {0}, l = {880}, m = "anchoredDrag", n = {"this"}, s = {"L$0"})
    public static final class e extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public final /* synthetic */ eo<T> c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(eo<T> eoVar, uy2<? super e> uy2Var) {
            super(uy2Var);
            this.c = eoVar;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.c.anchoredDrag(null, null, null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4", f = "AnchoredDraggable.kt", i = {}, l = {882}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends yrf implements gm6<uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ eo<T> b;
        public final /* synthetic */ T c;
        public final /* synthetic */ en6<co, fh4<T>, T, uy2<? super u1h>, Object> d;

        public static final class a extends ah8 implements dm6<zvb<? extends fh4<T>, ? extends T>> {
            public final /* synthetic */ eo<T> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(eo<T> eoVar) {
                super(0);
                this.a = eoVar;
            }

            @Override // defpackage.dm6
            @dza
            public final zvb<fh4<T>, T> invoke() {
                return rtg.to(this.a.getAnchors(), this.a.getTargetValue());
            }
        }

        @si3(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4$2", f = "AnchoredDraggable.kt", i = {}, l = {885}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<zvb<? extends fh4<T>, ? extends T>, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ en6<co, fh4<T>, T, uy2<? super u1h>, Object> c;
            public final /* synthetic */ eo<T> d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(en6<? super co, ? super fh4<T>, ? super T, ? super uy2<? super u1h>, ? extends Object> en6Var, eo<T> eoVar, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.c = en6Var;
                this.d = eoVar;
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
            public final Object invoke(@dza zvb<? extends fh4<T>, ? extends T> zvbVar, @k1b uy2<? super u1h> uy2Var) {
                return ((b) create(zvbVar, uy2Var)).invokeSuspend(u1h.a);
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to eo$f$b for r5v1 'this'  java.lang.Object
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // defpackage.wo0
            @defpackage.k1b
            public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                    int r1 = r5.a
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    defpackage.opd.throwOnFailure(r6)
                    goto L39
                Lf:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                L17:
                    defpackage.opd.throwOnFailure(r6)
                    java.lang.Object r6 = r5.b
                    zvb r6 = (defpackage.zvb) r6
                    java.lang.Object r1 = r6.component1()
                    fh4 r1 = (defpackage.fh4) r1
                    java.lang.Object r6 = r6.component2()
                    en6<co, fh4<T>, T, uy2<? super u1h>, java.lang.Object> r3 = r5.c
                    eo<T> r4 = r5.d
                    eo$g r4 = defpackage.eo.access$getAnchoredDragScope$p(r4)
                    r5.a = r2
                    java.lang.Object r6 = r3.invoke(r4, r1, r6, r5)
                    if (r6 != r0) goto L39
                    return r0
                L39:
                    u1h r6 = defpackage.u1h.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: eo.f.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(eo<T> eoVar, T t, en6<? super co, ? super fh4<T>, ? super T, ? super uy2<? super u1h>, ? extends Object> en6Var, uy2<? super f> uy2Var) {
            super(1, uy2Var);
            this.b = eoVar;
            this.c = t;
            this.d = en6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@dza uy2<?> uy2Var) {
            return new f(this.b, this.c, this.d, uy2Var);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@k1b uy2<? super u1h> uy2Var) {
            return ((f) create(uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                this.b.setDragTarget(this.c);
                a aVar = new a(this.b);
                b bVar = new b(this.d, this.b, null);
                this.a = 1;
                if (androidx.compose.foundation.gestures.a.restartable(aVar, bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            if (this.b.getConfirmValueChange$foundation_release().invoke(this.c).booleanValue()) {
                this.b.o.dragTo(this.b.getAnchors().positionOf(this.c), this.b.getLastVelocity());
                this.b.setSettledValue(this.c);
                this.b.setCurrentValue(this.c);
            }
            return u1h.a;
        }
    }

    public static final class g implements co {

        @k1b
        public T a;

        @k1b
        public T b;
        public float c = Float.NaN;
        public final /* synthetic */ eo<T> d;

        public g(eo<T> eoVar) {
            this.d = eoVar;
        }

        @Override // defpackage.co
        public void dragTo(float f, float f2) {
            float offset = this.d.getOffset();
            this.d.setOffset(f);
            this.d.setLastVelocity(f2);
            if (Float.isNaN(offset)) {
                return;
            }
            updateIfNeeded(f >= offset);
        }

        public final float getDistance() {
            return this.c;
        }

        @k1b
        public final T getLeftBound() {
            return this.a;
        }

        @k1b
        public final T getRightBound() {
            return this.b;
        }

        public final void setDistance(float f) {
            this.c = f;
        }

        public final void setLeftBound(@k1b T t) {
            this.a = t;
        }

        public final void setRightBound(@k1b T t) {
            this.b = t;
        }

        public final void updateBounds(boolean z) {
            if (this.d.getOffset() == this.d.getAnchors().positionOf(this.d.getCurrentValue())) {
                T tClosestAnchor = this.d.getAnchors().closestAnchor(this.d.getOffset() + (z ? 1.0f : -1.0f), z);
                if (tClosestAnchor == null) {
                    tClosestAnchor = this.d.getCurrentValue();
                }
                if (z) {
                    this.a = this.d.getCurrentValue();
                    this.b = tClosestAnchor;
                } else {
                    this.a = tClosestAnchor;
                    this.b = this.d.getCurrentValue();
                }
            } else {
                T tClosestAnchor2 = this.d.getAnchors().closestAnchor(this.d.getOffset(), false);
                if (tClosestAnchor2 == null) {
                    tClosestAnchor2 = this.d.getCurrentValue();
                }
                T tClosestAnchor3 = this.d.getAnchors().closestAnchor(this.d.getOffset(), true);
                if (tClosestAnchor3 == null) {
                    tClosestAnchor3 = this.d.getCurrentValue();
                }
                this.a = tClosestAnchor2;
                this.b = tClosestAnchor3;
            }
            fh4<T> anchors = this.d.getAnchors();
            T t = this.a;
            t08.checkNotNull(t);
            float fPositionOf = anchors.positionOf(t);
            fh4<T> anchors2 = this.d.getAnchors();
            T t2 = this.b;
            t08.checkNotNull(t2);
            this.c = Math.abs(fPositionOf - anchors2.positionOf(t2));
        }

        public final void updateIfNeeded(boolean z) {
            updateBounds(z);
            if (Math.abs(this.d.getOffset() - this.d.getAnchors().positionOf(this.d.getCurrentValue())) >= this.c / 2.0f) {
                T currentValue = z ? this.b : this.a;
                if (currentValue == null) {
                    currentValue = this.d.getCurrentValue();
                }
                if (((Boolean) this.d.getConfirmValueChange$foundation_release().invoke(currentValue)).booleanValue()) {
                    this.d.setCurrentValue(currentValue);
                }
            }
        }
    }

    public static final class h extends ah8 implements dm6<Float> {
        public final /* synthetic */ eo<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(eo<T> eoVar) {
            super(0);
            this.a = eoVar;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Float invoke() {
            float fPositionOf = this.a.getAnchors().positionOf(this.a.getSettledValue());
            float fPositionOf2 = this.a.getAnchors().positionOf(this.a.getTargetValue()) - fPositionOf;
            float fAbs = Math.abs(fPositionOf2);
            float f = 1.0f;
            if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                float fRequireOffset = (this.a.requireOffset() - fPositionOf) / fPositionOf2;
                if (fRequireOffset < 1.0E-6f) {
                    f = 0.0f;
                } else if (fRequireOffset <= 0.999999f) {
                    f = fRequireOffset;
                }
            }
            return Float.valueOf(f);
        }
    }

    public static final class i extends ah8 implements dm6<T> {
        public final /* synthetic */ eo<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(eo<T> eoVar) {
            super(0);
            this.a = eoVar;
        }

        @Override // defpackage.dm6
        public final T invoke() {
            T tClosestAnchor;
            T t = (T) this.a.getDragTarget();
            if (t != null) {
                return t;
            }
            eo<T> eoVar = this.a;
            if (!Float.isNaN(eoVar.getOffset()) && (tClosestAnchor = eoVar.getAnchors().closestAnchor(eoVar.getOffset())) != null) {
                return tClosestAnchor;
            }
            return eoVar.getCurrentValue();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public eo(T t, @dza gm6<? super Float, Float> gm6Var, @dza dm6<Float> dm6Var, @dza my<Float> myVar, @dza ij3<Float> ij3Var, @dza gm6<? super T, Boolean> gm6Var2) {
        this.a = gm6Var;
        this.b = dm6Var;
        this.c = myVar;
        this.d = ij3Var;
        this.e = gm6Var2;
        this.f = new hra();
        this.g = o7f.mutableStateOf$default(t, null, 2, null);
        this.h = o7f.mutableStateOf$default(t, null, 2, null);
        this.i = j7f.derivedStateOf(new i(this));
        this.j = vtc.mutableFloatStateOf(Float.NaN);
        this.k = j7f.derivedStateOf(j7f.structuralEqualityPolicy(), new h(this));
        this.l = vtc.mutableFloatStateOf(0.0f);
        this.m = o7f.mutableStateOf$default(null, null, 2, null);
        this.n = o7f.mutableStateOf$default(androidx.compose.foundation.gestures.a.emptyDraggableAnchors(), null, 2, null);
        this.o = new g(this);
    }

    public static /* synthetic */ Object anchoredDrag$default(eo eoVar, tqa tqaVar, an6 an6Var, uy2 uy2Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            tqaVar = tqa.Default;
        }
        return eoVar.anchoredDrag(tqaVar, an6Var, uy2Var);
    }

    private final T computeTarget(float f2, T t, float f3) {
        fh4<T> anchors = getAnchors();
        float fPositionOf = anchors.positionOf(t);
        float fFloatValue = this.b.invoke().floatValue();
        if (fPositionOf == f2 || Float.isNaN(fPositionOf)) {
            return t;
        }
        if (Math.abs(f3) >= Math.abs(fFloatValue)) {
            T tClosestAnchor = anchors.closestAnchor(f2, Math.signum(f3) > 0.0f);
            t08.checkNotNull(tClosestAnchor);
            return tClosestAnchor;
        }
        T tClosestAnchor2 = anchors.closestAnchor(f2, f2 - fPositionOf > 0.0f);
        t08.checkNotNull(tClosestAnchor2);
        return Math.abs(fPositionOf - f2) <= Math.abs(this.a.invoke(Float.valueOf(Math.abs(fPositionOf - anchors.positionOf(tClosestAnchor2)))).floatValue()) ? t : tClosestAnchor2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T getDragTarget() {
        return this.m.getValue();
    }

    @qz3(message = "Use the progress function to query the progress between two specified anchors.", replaceWith = @bkd(expression = "progress(state.settledValue, state.targetValue)", imports = {}))
    public static /* synthetic */ void getProgress$annotations() {
    }

    private final void setAnchors(fh4<T> fh4Var) {
        this.n.setValue(fh4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCurrentValue(T t) {
        this.g.setValue(t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDragTarget(T t) {
        this.m.setValue(t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLastVelocity(float f2) {
        this.l.setFloatValue(f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOffset(float f2) {
        this.j.setFloatValue(f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSettledValue(T t) {
        this.h.setValue(t);
    }

    private final boolean trySnapTo(T t) {
        hra hraVar = this.f;
        boolean zTryLock = hraVar.tryLock();
        if (zTryLock) {
            try {
                g gVar = this.o;
                float fPositionOf = getAnchors().positionOf(t);
                if (!Float.isNaN(fPositionOf)) {
                    co.dragTo$default(gVar, fPositionOf, 0.0f, 2, null);
                    setDragTarget(null);
                }
                setCurrentValue(t);
                setSettledValue(t);
            } finally {
                hraVar.unlock();
            }
        }
        return zTryLock;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateAnchors$default(eo eoVar, fh4 fh4Var, Object obj, int i2, Object obj2) {
        if ((i2 & 2) != 0 && (Float.isNaN(eoVar.getOffset()) || (obj = fh4Var.closestAnchor(eoVar.getOffset())) == null)) {
            obj = eoVar.getTargetValue();
        }
        eoVar.updateAnchors(fh4Var, obj);
    }

    @k1b
    public final Object anchoredDrag(@dza tqa tqaVar, @dza an6<? super co, ? super fh4<T>, ? super uy2<? super u1h>, ? extends Object> an6Var, @dza uy2<? super u1h> uy2Var) {
        Object objMutate = this.f.mutate(tqaVar, new d(this, an6Var, null), uy2Var);
        return objMutate == w08.getCOROUTINE_SUSPENDED() ? objMutate : u1h.a;
    }

    public final float dispatchRawDelta(float f2) {
        float fNewOffsetForDelta$foundation_release = newOffsetForDelta$foundation_release(f2);
        float offset = Float.isNaN(getOffset()) ? 0.0f : getOffset();
        setOffset(fNewOffsetForDelta$foundation_release);
        return fNewOffsetForDelta$foundation_release - offset;
    }

    @dza
    public final fh4<T> getAnchors() {
        return (fh4) this.n.getValue();
    }

    @dza
    public final gm6<T, Boolean> getConfirmValueChange$foundation_release() {
        return this.e;
    }

    public final T getCurrentValue() {
        return this.g.getValue();
    }

    @dza
    public final ij3<Float> getDecayAnimationSpec() {
        return this.d;
    }

    public final float getLastVelocity() {
        return this.l.getFloatValue();
    }

    public final float getOffset() {
        return this.j.getFloatValue();
    }

    @dza
    public final gm6<Float, Float> getPositionalThreshold$foundation_release() {
        return this.a;
    }

    @it5(from = 0.0d, to = 1.0d)
    public final float getProgress() {
        return ((Number) this.k.getValue()).floatValue();
    }

    public final T getSettledValue() {
        return this.h.getValue();
    }

    @dza
    public final my<Float> getSnapAnimationSpec() {
        return this.c;
    }

    public final T getTargetValue() {
        return (T) this.i.getValue();
    }

    @dza
    public final dm6<Float> getVelocityThreshold$foundation_release() {
        return this.b;
    }

    public final boolean isAnimationRunning() {
        return getDragTarget() != null;
    }

    public final float newOffsetForDelta$foundation_release(float f2) {
        return y6d.coerceIn((Float.isNaN(getOffset()) ? 0.0f : getOffset()) + f2, getAnchors().minAnchor(), getAnchors().maxAnchor());
    }

    @it5(from = 0.0d, to = 1.0d)
    public final float progress(T t, T t2) {
        float fPositionOf = getAnchors().positionOf(t);
        float fPositionOf2 = getAnchors().positionOf(t2);
        float fCoerceIn = (y6d.coerceIn(getOffset(), Math.min(fPositionOf, fPositionOf2), Math.max(fPositionOf, fPositionOf2)) - fPositionOf) / (fPositionOf2 - fPositionOf);
        if (Float.isNaN(fCoerceIn)) {
            return 1.0f;
        }
        if (fCoerceIn < 1.0E-6f) {
            return 0.0f;
        }
        if (fCoerceIn > 0.999999f) {
            return 1.0f;
        }
        return Math.abs(fCoerceIn);
    }

    public final float requireOffset() {
        if (Float.isNaN(getOffset())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return getOffset();
    }

    @k1b
    public final Object settle(float f2, @dza uy2<? super Float> uy2Var) {
        T currentValue = getCurrentValue();
        T tComputeTarget = computeTarget(requireOffset(), currentValue, f2);
        return this.e.invoke(tComputeTarget).booleanValue() ? androidx.compose.foundation.gestures.a.animateToWithDecay(this, tComputeTarget, f2, uy2Var) : androidx.compose.foundation.gestures.a.animateToWithDecay(this, currentValue, f2, uy2Var);
    }

    public final void updateAnchors(@dza fh4<T> fh4Var, T t) {
        if (t08.areEqual(getAnchors(), fh4Var)) {
            return;
        }
        setAnchors(fh4Var);
        if (trySnapTo(t)) {
            return;
        }
        setDragTarget(t);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object anchoredDrag(T t, @dza tqa tqaVar, @dza en6<? super co, ? super fh4<T>, ? super T, ? super uy2<? super u1h>, ? extends Object> en6Var, @dza uy2<? super u1h> uy2Var) throws Throwable {
        e eVar;
        eo<T> eoVar;
        if (uy2Var instanceof e) {
            eVar = (e) uy2Var;
            int i2 = eVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.d = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, uy2Var);
            }
        } else {
            eVar = new e(this, uy2Var);
        }
        Object obj = eVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = eVar.d;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            if (getAnchors().hasAnchorFor(t)) {
                try {
                    hra hraVar = this.f;
                    f fVar = new f(this, t, en6Var, null);
                    eVar.a = this;
                    eVar.d = 1;
                    if (hraVar.mutate(tqaVar, fVar, eVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    eoVar = this;
                    eoVar.setDragTarget(null);
                } catch (Throwable th) {
                    th = th;
                    eoVar = this;
                    eoVar.setDragTarget(null);
                    throw th;
                }
            } else if (this.e.invoke(t).booleanValue()) {
                setSettledValue(t);
                setCurrentValue(t);
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eoVar = (eo) eVar.a;
            try {
                opd.throwOnFailure(obj);
                eoVar.setDragTarget(null);
            } catch (Throwable th2) {
                th = th2;
                eoVar.setDragTarget(null);
                throw th;
            }
        }
        return u1h.a;
    }

    public static /* synthetic */ Object anchoredDrag$default(eo eoVar, Object obj, tqa tqaVar, en6 en6Var, uy2 uy2Var, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            tqaVar = tqa.Default;
        }
        return eoVar.anchoredDrag(obj, tqaVar, en6Var, uy2Var);
    }

    public /* synthetic */ eo(Object obj, gm6 gm6Var, dm6 dm6Var, my myVar, ij3 ij3Var, gm6 gm6Var2, int i2, oo3 oo3Var) {
        this(obj, gm6Var, dm6Var, myVar, ij3Var, (i2 & 32) != 0 ? a.a : gm6Var2);
    }

    public /* synthetic */ eo(Object obj, fh4 fh4Var, gm6 gm6Var, dm6 dm6Var, my myVar, ij3 ij3Var, gm6 gm6Var2, int i2, oo3 oo3Var) {
        this(obj, fh4Var, gm6Var, dm6Var, myVar, ij3Var, (i2 & 64) != 0 ? b.a : gm6Var2);
    }

    @u55
    public eo(T t, @dza fh4<T> fh4Var, @dza gm6<? super Float, Float> gm6Var, @dza dm6<Float> dm6Var, @dza my<Float> myVar, @dza ij3<Float> ij3Var, @dza gm6<? super T, Boolean> gm6Var2) {
        this(t, gm6Var, dm6Var, myVar, ij3Var, gm6Var2);
        setAnchors(fh4Var);
        trySnapTo(t);
    }
}
