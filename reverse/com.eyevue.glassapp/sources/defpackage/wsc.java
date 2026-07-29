package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class wsc implements vsc, cz3 {
    public static final int e = 0;
    public final /* synthetic */ cz3 a;
    public boolean b;
    public boolean c;

    @dza
    public final ira d = ora.Mutex(false);

    @si3(c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", f = "TapGestureDetector.kt", i = {}, l = {363}, m = "awaitRelease", n = {}, s = {})
    public static final class a extends xy2 {
        public /* synthetic */ Object a;
        public int c;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return wsc.this.awaitRelease(this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", f = "TapGestureDetector.kt", i = {0}, l = {357}, m = "reset", n = {"this"}, s = {"L$0"})
    public static final class b extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return wsc.this.reset(this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", f = "TapGestureDetector.kt", i = {0}, l = {370}, m = "tryAwaitRelease", n = {"this"}, s = {"L$0"})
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
            return wsc.this.tryAwaitRelease(this);
        }
    }

    public wsc(@dza cz3 cz3Var) {
        this.a = cz3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.vsc
    @k1b
    public Object awaitRelease(@dza uy2<? super u1h> uy2Var) {
        a aVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.c = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object objTryAwaitRelease = aVar.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.c;
        if (i2 == 0) {
            opd.throwOnFailure(objTryAwaitRelease);
            aVar.c = 1;
            objTryAwaitRelease = tryAwaitRelease(aVar);
            if (objTryAwaitRelease == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(objTryAwaitRelease);
        }
        if (((Boolean) objTryAwaitRelease).booleanValue()) {
            return u1h.a;
        }
        throw new yq6("The press gesture was canceled.");
    }

    public final void cancel() {
        this.c = true;
        ira.a.unlock$default(this.d, null, 1, null);
    }

    @Override // defpackage.cz3
    public float getDensity() {
        return this.a.getDensity();
    }

    @Override // defpackage.ld6
    public float getFontScale() {
        return this.a.getFontScale();
    }

    public final void release() {
        this.b = true;
        ira.a.unlock$default(this.d, null, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object reset(@dza uy2<? super u1h> uy2Var) {
        b bVar;
        wsc wscVar;
        if (uy2Var instanceof b) {
            bVar = (b) uy2Var;
            int i = bVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.d = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(uy2Var);
            }
        } else {
            bVar = new b(uy2Var);
        }
        Object obj = bVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = bVar.d;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            ira iraVar = this.d;
            bVar.a = this;
            bVar.d = 1;
            if (ira.a.lock$default(iraVar, null, bVar, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            wscVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wscVar = (wsc) bVar.a;
            opd.throwOnFailure(obj);
        }
        wscVar.b = false;
        wscVar.c = false;
        return u1h.a;
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    public int mo641roundToPxR2X_6o(long j) {
        return this.a.mo641roundToPxR2X_6o(j);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    public int mo642roundToPx0680j_4(float f) {
        return this.a.mo642roundToPx0680j_4(f);
    }

    @Override // defpackage.ld6
    @edf
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    public float mo643toDpGaN1DYA(long j) {
        return this.a.mo643toDpGaN1DYA(j);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public float mo644toDpu2uoSUM(float f) {
        return this.a.mo644toDpu2uoSUM(f);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    public long mo646toDpSizekrfVVM(long j) {
        return this.a.mo646toDpSizekrfVVM(j);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toPx--R2X_6o */
    public float mo647toPxR2X_6o(long j) {
        return this.a.mo647toPxR2X_6o(j);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toPx-0680j_4 */
    public float mo648toPx0680j_4(float f) {
        return this.a.mo648toPx0680j_4(f);
    }

    @Override // defpackage.cz3
    @dza
    @edf
    public ocd toRect(@dza cg4 cg4Var) {
        return this.a.toRect(cg4Var);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    public long mo649toSizeXkaWNTQ(long j) {
        return this.a.mo649toSizeXkaWNTQ(j);
    }

    @Override // defpackage.ld6
    @edf
    /* JADX INFO: renamed from: toSp-0xMU5do */
    public long mo650toSp0xMU5do(float f) {
        return this.a.mo650toSp0xMU5do(f);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public long mo651toSpkPz2Gy4(float f) {
        return this.a.mo651toSpkPz2Gy4(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.vsc
    @k1b
    public Object tryAwaitRelease(@dza uy2<? super Boolean> uy2Var) {
        c cVar;
        wsc wscVar;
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
            if (this.b || this.c) {
                wscVar = this;
            } else {
                ira iraVar = this.d;
                cVar.a = this;
                cVar.d = 1;
                if (ira.a.lock$default(iraVar, null, cVar, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                wscVar = this;
            }
            return fb1.boxBoolean(wscVar.b);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        wscVar = (wsc) cVar.a;
        opd.throwOnFailure(obj);
        ira.a.unlock$default(wscVar.d, null, 1, null);
        return fb1.boxBoolean(wscVar.b);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public float mo645toDpu2uoSUM(int i) {
        return this.a.mo645toDpu2uoSUM(i);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public long mo652toSpkPz2Gy4(int i) {
        return this.a.mo652toSpkPz2Gy4(i);
    }
}
