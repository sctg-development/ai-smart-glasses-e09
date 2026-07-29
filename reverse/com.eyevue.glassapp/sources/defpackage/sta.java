package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class sta extends e.d implements crg, ota {
    public static final int g1 = 8;

    @dza
    public ota X;

    @dza
    public pta Y;

    @dza
    public final Object Z;

    @si3(c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", f = "NestedScrollNode.kt", i = {0, 0, 0, 1}, l = {104, 105}, m = "onPostFling-RZ2iAVY", n = {"this", "consumed", "available", "selfConsumed"}, s = {"L$0", "J$0", "J$1", "J$0"})
    public static final class a extends xy2 {
        public Object a;
        public long b;
        public long c;
        public /* synthetic */ Object d;
        public int f;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return sta.this.mo1923onPostFlingRZ2iAVY(0L, 0L, this);
        }
    }

    @si3(c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", f = "NestedScrollNode.kt", i = {0, 0, 1}, l = {97, 98}, m = "onPreFling-QWom1Mo", n = {"this", "available", "parentPreConsumed"}, s = {"L$0", "J$0", "J$0"})
    public static final class b extends xy2 {
        public Object a;
        public long b;
        public /* synthetic */ Object c;
        public int e;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return sta.this.mo3807onPreFlingQWom1Mo(0L, this);
        }
    }

    public static final class c extends ah8 implements dm6<r13> {
        public c() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final r13 invoke() {
            return sta.this.getNestedCoroutineScope();
        }
    }

    public sta(@dza ota otaVar, @k1b pta ptaVar) {
        this.X = otaVar;
        this.Y = ptaVar == null ? new pta() : ptaVar;
        this.Z = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final r13 getNestedCoroutineScope() {
        r13 scope$ui_release;
        sta parentNestedScrollNode$ui_release = getParentNestedScrollNode$ui_release();
        if ((parentNestedScrollNode$ui_release == null || (scope$ui_release = parentNestedScrollNode$ui_release.getNestedCoroutineScope()) == null) && (scope$ui_release = this.Y.getScope$ui_release()) == null) {
            throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        }
        return scope$ui_release;
    }

    private final ota getParentConnection() {
        if (isAttached()) {
            return getParentNestedScrollNode$ui_release();
        }
        return null;
    }

    private final void resetDispatcherFields() {
        if (this.Y.getNestedScrollNode$ui_release() == this) {
            this.Y.setNestedScrollNode$ui_release(null);
        }
    }

    private final void updateDispatcher(pta ptaVar) {
        resetDispatcherFields();
        if (ptaVar == null) {
            this.Y = new pta();
        } else if (!t08.areEqual(ptaVar, this.Y)) {
            this.Y = ptaVar;
        }
        if (isAttached()) {
            updateDispatcherFields();
        }
    }

    private final void updateDispatcherFields() {
        this.Y.setNestedScrollNode$ui_release(this);
        this.Y.setCalculateNestedScrollScope$ui_release(new c());
        this.Y.setScope$ui_release(getCoroutineScope());
    }

    @dza
    public final ota getConnection() {
        return this.X;
    }

    @k1b
    public final sta getParentNestedScrollNode$ui_release() {
        if (isAttached()) {
            return (sta) drg.findNearestAncestor(this);
        }
        return null;
    }

    @Override // defpackage.crg
    @dza
    public Object getTraverseKey() {
        return this.Z;
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        updateDispatcherFields();
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        resetDispatcherFields();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // defpackage.ota
    @k1b
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    public Object mo1923onPostFlingRZ2iAVY(long j, long j2, @dza uy2<? super kch> uy2Var) {
        a aVar;
        long j3;
        long j4;
        sta staVar;
        long j5;
        long jM2591getZero9UxMQ8M;
        long j6;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.f = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object objMo1923onPostFlingRZ2iAVY = aVar.d;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.f;
        if (i2 != 0) {
            if (i2 == 1) {
                long j7 = aVar.c;
                long j8 = aVar.b;
                staVar = (sta) aVar.a;
                opd.throwOnFailure(objMo1923onPostFlingRZ2iAVY);
                j4 = j7;
                j3 = j8;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j6 = aVar.b;
                opd.throwOnFailure(objMo1923onPostFlingRZ2iAVY);
            }
            jM2591getZero9UxMQ8M = ((kch) objMo1923onPostFlingRZ2iAVY).m2589unboximpl();
            j5 = j6;
            return kch.m2571boximpl(kch.m2584plusAH228Gc(j5, jM2591getZero9UxMQ8M));
        }
        opd.throwOnFailure(objMo1923onPostFlingRZ2iAVY);
        ota otaVar = this.X;
        aVar.a = this;
        j3 = j;
        aVar.b = j3;
        j4 = j2;
        aVar.c = j4;
        aVar.f = 1;
        objMo1923onPostFlingRZ2iAVY = otaVar.mo1923onPostFlingRZ2iAVY(j, j2, aVar);
        if (objMo1923onPostFlingRZ2iAVY == coroutine_suspended) {
            return coroutine_suspended;
        }
        staVar = this;
        long jM2589unboximpl = ((kch) objMo1923onPostFlingRZ2iAVY).m2589unboximpl();
        ota parentConnection = staVar.getParentConnection();
        if (parentConnection != null) {
            long jM2584plusAH228Gc = kch.m2584plusAH228Gc(j3, jM2589unboximpl);
            long jM2583minusAH228Gc = kch.m2583minusAH228Gc(j4, jM2589unboximpl);
            aVar.a = null;
            aVar.b = jM2589unboximpl;
            aVar.f = 2;
            objMo1923onPostFlingRZ2iAVY = parentConnection.mo1923onPostFlingRZ2iAVY(jM2584plusAH228Gc, jM2583minusAH228Gc, aVar);
            if (objMo1923onPostFlingRZ2iAVY == coroutine_suspended) {
                return coroutine_suspended;
            }
            j6 = jM2589unboximpl;
            jM2591getZero9UxMQ8M = ((kch) objMo1923onPostFlingRZ2iAVY).m2589unboximpl();
            j5 = j6;
        } else {
            j5 = jM2589unboximpl;
            jM2591getZero9UxMQ8M = kch.b.m2591getZero9UxMQ8M();
        }
        return kch.m2571boximpl(kch.m2584plusAH228Gc(j5, jM2591getZero9UxMQ8M));
    }

    @Override // defpackage.ota
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public long mo1924onPostScrollDzOQY0M(long j, long j2, int i) {
        long jMo1924onPostScrollDzOQY0M = this.X.mo1924onPostScrollDzOQY0M(j, j2, i);
        ota parentConnection = getParentConnection();
        return kib.m2904plusMKHz9U(jMo1924onPostScrollDzOQY0M, parentConnection != null ? parentConnection.mo1924onPostScrollDzOQY0M(kib.m2904plusMKHz9U(j, jMo1924onPostScrollDzOQY0M), kib.m2903minusMKHz9U(j2, jMo1924onPostScrollDzOQY0M), i) : kib.b.m2915getZeroF1C5BW0());
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ota
    @k1b
    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    public Object mo3807onPreFlingQWom1Mo(long j, @dza uy2<? super kch> uy2Var) {
        b bVar;
        long jM2591getZero9UxMQ8M;
        sta staVar;
        long j2;
        if (uy2Var instanceof b) {
            bVar = (b) uy2Var;
            int i = bVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.e = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(uy2Var);
            }
        } else {
            bVar = new b(uy2Var);
        }
        Object objMo3807onPreFlingQWom1Mo = bVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = bVar.e;
        if (i2 != 0) {
            if (i2 == 1) {
                j = bVar.b;
                staVar = (sta) bVar.a;
                opd.throwOnFailure(objMo3807onPreFlingQWom1Mo);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j2 = bVar.b;
                opd.throwOnFailure(objMo3807onPreFlingQWom1Mo);
            }
            return kch.m2571boximpl(kch.m2584plusAH228Gc(j2, ((kch) objMo3807onPreFlingQWom1Mo).m2589unboximpl()));
        }
        opd.throwOnFailure(objMo3807onPreFlingQWom1Mo);
        ota parentConnection = getParentConnection();
        if (parentConnection != null) {
            bVar.a = this;
            bVar.b = j;
            bVar.e = 1;
            objMo3807onPreFlingQWom1Mo = parentConnection.mo3807onPreFlingQWom1Mo(j, bVar);
            if (objMo3807onPreFlingQWom1Mo == coroutine_suspended) {
                return coroutine_suspended;
            }
            staVar = this;
        } else {
            jM2591getZero9UxMQ8M = kch.b.m2591getZero9UxMQ8M();
            staVar = this;
        }
        long j3 = j;
        j2 = jM2591getZero9UxMQ8M;
        ota otaVar = staVar.X;
        long jM2583minusAH228Gc = kch.m2583minusAH228Gc(j3, j2);
        bVar.a = null;
        bVar.b = j2;
        bVar.e = 2;
        objMo3807onPreFlingQWom1Mo = otaVar.mo3807onPreFlingQWom1Mo(jM2583minusAH228Gc, bVar);
        if (objMo3807onPreFlingQWom1Mo == coroutine_suspended) {
            return coroutine_suspended;
        }
        return kch.m2571boximpl(kch.m2584plusAH228Gc(j2, ((kch) objMo3807onPreFlingQWom1Mo).m2589unboximpl()));
        jM2591getZero9UxMQ8M = ((kch) objMo3807onPreFlingQWom1Mo).m2589unboximpl();
        long j4 = j;
        j2 = jM2591getZero9UxMQ8M;
        ota otaVar2 = staVar.X;
        long jM2583minusAH228Gc2 = kch.m2583minusAH228Gc(j4, j2);
        bVar.a = null;
        bVar.b = j2;
        bVar.e = 2;
        objMo3807onPreFlingQWom1Mo = otaVar2.mo3807onPreFlingQWom1Mo(jM2583minusAH228Gc2, bVar);
        if (objMo3807onPreFlingQWom1Mo == coroutine_suspended) {
            return coroutine_suspended;
        }
        return kch.m2571boximpl(kch.m2584plusAH228Gc(j2, ((kch) objMo3807onPreFlingQWom1Mo).m2589unboximpl()));
    }

    @Override // defpackage.ota
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public long mo3808onPreScrollOzD1aCk(long j, int i) {
        ota parentConnection = getParentConnection();
        long jMo3808onPreScrollOzD1aCk = parentConnection != null ? parentConnection.mo3808onPreScrollOzD1aCk(j, i) : kib.b.m2915getZeroF1C5BW0();
        return kib.m2904plusMKHz9U(jMo3808onPreScrollOzD1aCk, this.X.mo3808onPreScrollOzD1aCk(kib.m2903minusMKHz9U(j, jMo3808onPreScrollOzD1aCk), i));
    }

    public final void setConnection(@dza ota otaVar) {
        this.X = otaVar;
    }

    public final void updateNode$ui_release(@dza ota otaVar, @k1b pta ptaVar) {
        this.X = otaVar;
        updateDispatcher(ptaVar);
    }
}
