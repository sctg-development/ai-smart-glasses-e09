package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@u55
public final class og4 extends ex3 implements ni8 {
    public static final int j1 = 8;

    @dza
    public gm6<? super wh4, u1h> g1;

    @dza
    public wm6<? super pg4, ? super uy2<? super u1h>, ? extends Object> h1;
    public long i1 = xu7.b.m5253getZeroYbymL2g();

    @si3(c = "androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1", f = "DragAndDropSource.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<zkc, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ jg4 d;

        /* JADX INFO: renamed from: og4$a$a, reason: collision with other inner class name */
        public static final class C0579a implements pg4, zkc {
            public final /* synthetic */ zkc a;
            public final /* synthetic */ jg4 b;
            public final /* synthetic */ og4 c;

            public C0579a(zkc zkcVar, jg4 jg4Var, og4 og4Var) {
                this.b = jg4Var;
                this.c = og4Var;
                this.a = zkcVar;
            }

            @Override // defpackage.zkc
            @k1b
            public <R> Object awaitPointerEventScope(@dza wm6<? super ll0, ? super uy2<? super R>, ? extends Object> wm6Var, @dza uy2<? super R> uy2Var) {
                return this.a.awaitPointerEventScope(wm6Var, uy2Var);
            }

            @Override // defpackage.cz3
            public float getDensity() {
                return this.a.getDensity();
            }

            @Override // defpackage.zkc
            /* JADX INFO: renamed from: getExtendedTouchPadding-NH-jbRc */
            public long mo931getExtendedTouchPaddingNHjbRc() {
                return this.a.mo931getExtendedTouchPaddingNHjbRc();
            }

            @Override // defpackage.ld6
            public float getFontScale() {
                return this.a.getFontScale();
            }

            @Override // defpackage.zkc
            public boolean getInterceptOutOfBoundsChildEvents() {
                return this.a.getInterceptOutOfBoundsChildEvents();
            }

            @Override // defpackage.zkc
            /* JADX INFO: renamed from: getSize-YbymL2g */
            public long mo932getSizeYbymL2g() {
                return this.a.mo932getSizeYbymL2g();
            }

            @Override // defpackage.zkc
            @dza
            public bgh getViewConfiguration() {
                return this.a.getViewConfiguration();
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

            @Override // defpackage.zkc
            public void setInterceptOutOfBoundsChildEvents(boolean z) {
                this.a.setInterceptOutOfBoundsChildEvents(z);
            }

            @Override // defpackage.pg4
            public void startTransfer(@dza sg4 sg4Var) {
                this.b.mo2445drag12SF9DM(sg4Var, yu7.m5556toSizeozmzZPI(mo932getSizeYbymL2g()), this.c.getDrawDragDecoration());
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(jg4 jg4Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.d = jg4Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = og4.this.new a(this.d, uy2Var);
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
                wm6<pg4, uy2<? super u1h>, Object> dragAndDropSourceHandler = og4.this.getDragAndDropSourceHandler();
                C0579a c0579a = new C0579a(zkcVar, this.d, og4.this);
                this.a = 1;
                if (dragAndDropSourceHandler.invoke(c0579a, this) == coroutine_suspended) {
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

    public og4(@dza gm6<? super wh4, u1h> gm6Var, @dza wm6<? super pg4, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        this.g1 = gm6Var;
        this.h1 = wm6Var;
        a(zrf.SuspendingPointerInputModifierNode(new a((jg4) a(lg4.DragAndDropModifierNode()), null)));
    }

    @dza
    public final wm6<pg4, uy2<? super u1h>, Object> getDragAndDropSourceHandler() {
        return this.h1;
    }

    @dza
    public final gm6<wh4, u1h> getDrawDragDecoration() {
        return this.g1;
    }

    @Override // defpackage.ni8
    /* JADX INFO: renamed from: onRemeasured-ozmzZPI */
    public void mo2295onRemeasuredozmzZPI(long j) {
        this.i1 = j;
    }

    public final void setDragAndDropSourceHandler(@dza wm6<? super pg4, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        this.h1 = wm6Var;
    }

    public final void setDrawDragDecoration(@dza gm6<? super wh4, u1h> gm6Var) {
        this.g1 = gm6Var;
    }
}
