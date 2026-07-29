package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class g9e implements ota {

    @dza
    public final m9e a;
    public boolean b;

    @si3(c = "androidx.compose.foundation.gestures.ScrollableNestedScrollConnection", f = "Scrollable.kt", i = {0}, l = {865}, m = "onPostFling-RZ2iAVY", n = {"available"}, s = {"J$0"})
    public static final class a extends xy2 {
        public long a;
        public /* synthetic */ Object b;
        public int d;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return g9e.this.mo1923onPostFlingRZ2iAVY(0L, 0L, this);
        }
    }

    public g9e(@dza m9e m9eVar, boolean z) {
        this.a = m9eVar;
        this.b = z;
    }

    public final boolean getEnabled() {
        return this.b;
    }

    @dza
    public final m9e getScrollingLogic() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ota
    @k1b
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY, reason: not valid java name */
    public Object mo1923onPostFlingRZ2iAVY(long j, long j2, @dza uy2<? super kch> uy2Var) {
        a aVar;
        long jM2591getZero9UxMQ8M;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.d = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object objM3233doFlingAnimationQWom1Mo = aVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.d;
        if (i2 == 0) {
            opd.throwOnFailure(objM3233doFlingAnimationQWom1Mo);
            if (this.b) {
                m9e m9eVar = this.a;
                aVar.a = j2;
                aVar.d = 1;
                objM3233doFlingAnimationQWom1Mo = m9eVar.m3233doFlingAnimationQWom1Mo(j2, aVar);
                if (objM3233doFlingAnimationQWom1Mo == coroutine_suspended) {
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
        j2 = aVar.a;
        opd.throwOnFailure(objM3233doFlingAnimationQWom1Mo);
        jM2591getZero9UxMQ8M = kch.m2583minusAH228Gc(j2, ((kch) objM3233doFlingAnimationQWom1Mo).m2589unboximpl());
        return kch.m2571boximpl(jM2591getZero9UxMQ8M);
    }

    @Override // defpackage.ota
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M, reason: not valid java name */
    public long mo1924onPostScrollDzOQY0M(long j, long j2, int i) {
        return this.b ? this.a.m3235performRawScrollMKHz9U(j2) : kib.b.m2915getZeroF1C5BW0();
    }

    public final void setEnabled(boolean z) {
        this.b = z;
    }
}
