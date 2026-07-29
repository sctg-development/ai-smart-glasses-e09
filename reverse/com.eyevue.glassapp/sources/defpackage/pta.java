package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class pta {
    public static final int d = 8;

    @k1b
    public sta a;

    @dza
    public dm6<? extends r13> b = new a();

    @k1b
    public r13 c;

    public static final class a extends ah8 implements dm6<r13> {
        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @k1b
        public final r13 invoke() {
            return pta.this.getScope$ui_release();
        }
    }

    @si3(c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", f = "NestedScrollModifier.kt", i = {}, l = {lq3.j}, m = "dispatchPostFling-RZ2iAVY", n = {}, s = {})
    public static final class b extends xy2 {
        public /* synthetic */ Object a;
        public int c;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return pta.this.m3875dispatchPostFlingRZ2iAVY(0L, 0L, this);
        }
    }

    @si3(c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", f = "NestedScrollModifier.kt", i = {}, l = {203}, m = "dispatchPreFling-QWom1Mo", n = {}, s = {})
    public static final class c extends xy2 {
        public /* synthetic */ Object a;
        public int c;

        public c(uy2<? super c> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return pta.this.m3877dispatchPreFlingQWom1Mo(0L, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @k1b
    /* JADX INFO: renamed from: dispatchPostFling-RZ2iAVY, reason: not valid java name */
    public final Object m3875dispatchPostFlingRZ2iAVY(long j, long j2, @dza uy2<? super kch> uy2Var) {
        b bVar;
        long jM2591getZero9UxMQ8M;
        if (uy2Var instanceof b) {
            bVar = (b) uy2Var;
            int i = bVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.c = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(uy2Var);
            }
        } else {
            bVar = new b(uy2Var);
        }
        b bVar2 = bVar;
        Object objMo1923onPostFlingRZ2iAVY = bVar2.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = bVar2.c;
        if (i2 == 0) {
            opd.throwOnFailure(objMo1923onPostFlingRZ2iAVY);
            ota parent$ui_release = getParent$ui_release();
            if (parent$ui_release != null) {
                bVar2.c = 1;
                objMo1923onPostFlingRZ2iAVY = parent$ui_release.mo1923onPostFlingRZ2iAVY(j, j2, bVar2);
                if (objMo1923onPostFlingRZ2iAVY == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                jM2591getZero9UxMQ8M = kch.b.m2591getZero9UxMQ8M();
            }
            return kch.m2571boximpl(jM2591getZero9UxMQ8M);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        opd.throwOnFailure(objMo1923onPostFlingRZ2iAVY);
        jM2591getZero9UxMQ8M = ((kch) objMo1923onPostFlingRZ2iAVY).m2589unboximpl();
        return kch.m2571boximpl(jM2591getZero9UxMQ8M);
    }

    /* JADX INFO: renamed from: dispatchPostScroll-DzOQY0M, reason: not valid java name */
    public final long m3876dispatchPostScrollDzOQY0M(long j, long j2, int i) {
        ota parent$ui_release = getParent$ui_release();
        return parent$ui_release != null ? parent$ui_release.mo1924onPostScrollDzOQY0M(j, j2, i) : kib.b.m2915getZeroF1C5BW0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    /* JADX INFO: renamed from: dispatchPreFling-QWom1Mo, reason: not valid java name */
    public final Object m3877dispatchPreFlingQWom1Mo(long j, @dza uy2<? super kch> uy2Var) {
        c cVar;
        long jM2591getZero9UxMQ8M;
        if (uy2Var instanceof c) {
            cVar = (c) uy2Var;
            int i = cVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.c = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(uy2Var);
            }
        } else {
            cVar = new c(uy2Var);
        }
        Object objMo3807onPreFlingQWom1Mo = cVar.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = cVar.c;
        if (i2 == 0) {
            opd.throwOnFailure(objMo3807onPreFlingQWom1Mo);
            ota parent$ui_release = getParent$ui_release();
            if (parent$ui_release != null) {
                cVar.c = 1;
                objMo3807onPreFlingQWom1Mo = parent$ui_release.mo3807onPreFlingQWom1Mo(j, cVar);
                if (objMo3807onPreFlingQWom1Mo == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                jM2591getZero9UxMQ8M = kch.b.m2591getZero9UxMQ8M();
            }
            return kch.m2571boximpl(jM2591getZero9UxMQ8M);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        opd.throwOnFailure(objMo3807onPreFlingQWom1Mo);
        jM2591getZero9UxMQ8M = ((kch) objMo3807onPreFlingQWom1Mo).m2589unboximpl();
        return kch.m2571boximpl(jM2591getZero9UxMQ8M);
    }

    /* JADX INFO: renamed from: dispatchPreScroll-OzD1aCk, reason: not valid java name */
    public final long m3878dispatchPreScrollOzD1aCk(long j, int i) {
        ota parent$ui_release = getParent$ui_release();
        return parent$ui_release != null ? parent$ui_release.mo3808onPreScrollOzD1aCk(j, i) : kib.b.m2915getZeroF1C5BW0();
    }

    @dza
    public final dm6<r13> getCalculateNestedScrollScope$ui_release() {
        return this.b;
    }

    @dza
    public final r13 getCoroutineScope() {
        r13 r13VarInvoke = this.b.invoke();
        if (r13VarInvoke != null) {
            return r13VarInvoke;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    @k1b
    public final sta getNestedScrollNode$ui_release() {
        return this.a;
    }

    @k1b
    public final ota getParent$ui_release() {
        sta staVar = this.a;
        if (staVar != null) {
            return staVar.getParentNestedScrollNode$ui_release();
        }
        return null;
    }

    @k1b
    public final r13 getScope$ui_release() {
        return this.c;
    }

    public final void setCalculateNestedScrollScope$ui_release(@dza dm6<? extends r13> dm6Var) {
        this.b = dm6Var;
    }

    public final void setNestedScrollNode$ui_release(@k1b sta staVar) {
        this.a = staVar;
    }

    public final void setScope$ui_release(@k1b r13 r13Var) {
        this.c = r13Var;
    }
}
