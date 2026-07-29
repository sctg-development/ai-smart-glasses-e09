package defpackage;

import androidx.compose.ui.e;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nContentInViewNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,438:1\n314#2,11:439\n1#3:450\n106#4,2:451\n108#4:464\n492#5,11:453\n*S KotlinDebug\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode\n*L\n130#1:439,11\n334#1:451,2\n334#1:464\n334#1:453,11\n*E\n"})
public final class nv2 extends e.d implements zb1, ni8, sn2 {
    public static final int o1 = 8;

    @dza
    public xqb X;

    @dza
    public final m9e Y;
    public boolean Z;

    @k1b
    public bc1 g1;
    public final boolean h1;

    @k1b
    public ri8 j1;

    @k1b
    public ocd k1;
    public boolean l1;
    public boolean n1;

    @dza
    public final ub1 i1 = new ub1();
    public long m1 = xu7.b.m5253getZeroYbymL2g();

    @p9f({"SMAP\nContentInViewNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode$Request\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,438:1\n1#2:439\n*E\n"})
    @ddf(parameters = 0)
    public static final class a {
        public static final int c = 8;

        @dza
        public final dm6<ocd> a;

        @dza
        public final ko1<u1h> b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@dza dm6<ocd> dm6Var, @dza ko1<? super u1h> ko1Var) {
            this.a = dm6Var;
            this.b = ko1Var;
        }

        @dza
        public final ko1<u1h> getContinuation() {
            return this.b;
        }

        @dza
        public final dm6<ocd> getCurrentBounds() {
            return this.a;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0050  */
        @dza
        public String toString() {
            String str;
            o13 o13Var = (o13) this.b.getContext().get(o13.c);
            String name = o13Var != null ? o13Var.getName() : null;
            StringBuilder sb = new StringBuilder();
            sb.append("Request@");
            String string = Integer.toString(hashCode(), pu1.checkRadix(16));
            t08.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
            sb.append(string);
            if (name != null) {
                str = g2.k + name + "](";
                if (str == null) {
                    str = wja.c;
                }
            } else {
                str = wja.c;
            }
            sb.append(str);
            sb.append("currentBounds()=");
            sb.append(this.a.invoke());
            sb.append(", continuation=");
            sb.append(this.b);
            sb.append(')');
            return sb.toString();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[xqb.values().length];
            try {
                iArr[xqb.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[xqb.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2", f = "ContentInViewNode.kt", i = {}, l = {rb2.t}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ s4h d;
        public final /* synthetic */ bc1 e;

        @si3(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1", f = "ContentInViewNode.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<uta, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ s4h c;
            public final /* synthetic */ nv2 d;
            public final /* synthetic */ bc1 e;
            public final /* synthetic */ s68 f;

            /* JADX INFO: renamed from: nv2$c$a$a, reason: collision with other inner class name */
            public static final class C0566a extends ah8 implements gm6<Float, u1h> {
                public final /* synthetic */ nv2 a;
                public final /* synthetic */ s4h b;
                public final /* synthetic */ s68 c;
                public final /* synthetic */ uta d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0566a(nv2 nv2Var, s4h s4hVar, s68 s68Var, uta utaVar) {
                    super(1);
                    this.a = nv2Var;
                    this.b = s4hVar;
                    this.c = s68Var;
                    this.d = utaVar;
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ u1h invoke(Float f) {
                    invoke(f.floatValue());
                    return u1h.a;
                }

                public final void invoke(float f) {
                    float f2 = this.a.Z ? 1.0f : -1.0f;
                    m9e m9eVar = this.a.Y;
                    float fM3238toFloatk4lQ0M = f2 * m9eVar.m3238toFloatk4lQ0M(m9eVar.m3236reverseIfNeededMKHz9U(this.d.mo3240scrollByOzD1aCk(m9eVar.m3236reverseIfNeededMKHz9U(m9eVar.m3239toOffsettuRUvjQ(f2 * f)), vta.b.m4964getUserInputWNlRxjI())));
                    if (Math.abs(fM3238toFloatk4lQ0M) < Math.abs(f)) {
                        z68.cancel$default(this.c, "Scroll animation cancelled because scroll was not consumed (" + fM3238toFloatk4lQ0M + " < " + f + ')', null, 2, null);
                    }
                }
            }

            @p9f({"SMAP\nContentInViewNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode$launchAnimation$2$1$2\n+ 2 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,438:1\n118#2,4:439\n123#2,4:444\n48#3:443\n*S KotlinDebug\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode$launchAnimation$2$1$2\n*L\n244#1:439,4\n244#1:444,4\n244#1:443\n*E\n"})
            public static final class b extends ah8 implements dm6<u1h> {
                public final /* synthetic */ nv2 a;
                public final /* synthetic */ s4h b;
                public final /* synthetic */ bc1 c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(nv2 nv2Var, s4h s4hVar, bc1 bc1Var) {
                    super(0);
                    this.a = nv2Var;
                    this.b = s4hVar;
                    this.c = bc1Var;
                }

                @Override // defpackage.dm6
                public /* bridge */ /* synthetic */ u1h invoke() {
                    invoke2();
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ub1 ub1Var = this.a.i1;
                    nv2 nv2Var = this.a;
                    while (true) {
                        if (!ub1Var.a.isNotEmpty()) {
                            break;
                        }
                        ocd ocdVarInvoke = ((a) ub1Var.a.last()).getCurrentBounds().invoke();
                        if (!(ocdVarInvoke == null ? true : nv2.a(nv2Var, ocdVarInvoke, 0L, 1, null))) {
                            break;
                        }
                        ko1<u1h> continuation = ((a) ub1Var.a.removeAt(ub1Var.a.getSize() - 1)).getContinuation();
                        u1h u1hVar = u1h.a;
                        lpd.a aVar = lpd.b;
                        continuation.resumeWith(lpd.m3125constructorimpl(u1hVar));
                    }
                    if (this.a.l1) {
                        ocd focusedChildBounds = this.a.getFocusedChildBounds();
                        if (focusedChildBounds != null && nv2.a(this.a, focusedChildBounds, 0L, 1, null)) {
                            this.a.l1 = false;
                        }
                    }
                    this.b.setValue(this.a.calculateScrollDelta(this.c));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(s4h s4hVar, nv2 nv2Var, bc1 bc1Var, s68 s68Var, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = s4hVar;
                this.d = nv2Var;
                this.e = bc1Var;
                this.f = s68Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.c, this.d, this.e, this.f, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza uta utaVar, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(utaVar, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    uta utaVar = (uta) this.b;
                    this.c.setValue(this.d.calculateScrollDelta(this.e));
                    s4h s4hVar = this.c;
                    C0566a c0566a = new C0566a(this.d, s4hVar, this.f, utaVar);
                    b bVar = new b(this.d, this.c, this.e);
                    this.a = 1;
                    if (s4hVar.animateToZero(c0566a, bVar, this) == coroutine_suspended) {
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
        public c(s4h s4hVar, bc1 bc1Var, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.d = s4hVar;
            this.e = bc1Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            c cVar = nv2.this.new c(this.d, this.e, uy2Var);
            cVar.b = obj;
            return cVar;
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
            try {
                try {
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        s68 job = x68.getJob(((r13) this.b).getCoroutineContext());
                        nv2.this.n1 = true;
                        m9e m9eVar = nv2.this.Y;
                        tqa tqaVar = tqa.Default;
                        a aVar = new a(this.d, nv2.this, this.e, job, null);
                        this.a = 1;
                        if (m9eVar.scroll(tqaVar, aVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    nv2.this.i1.resumeAndRemoveAll();
                    nv2.this.n1 = false;
                    nv2.this.i1.cancelAndRemoveAll(null);
                    nv2.this.l1 = false;
                    return u1h.a;
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (Throwable th) {
                nv2.this.n1 = false;
                nv2.this.i1.cancelAndRemoveAll(null);
                nv2.this.l1 = false;
                throw th;
            }
        }
    }

    public nv2(@dza xqb xqbVar, @dza m9e m9eVar, boolean z, @k1b bc1 bc1Var) {
        this.X = xqbVar;
        this.Y = m9eVar;
        this.Z = z;
        this.g1 = bc1Var;
    }

    public static /* synthetic */ boolean a(nv2 nv2Var, ocd ocdVar, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = nv2Var.m1;
        }
        return nv2Var.m3490isMaxVisibleO0kMr_c(ocdVar, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float calculateScrollDelta(bc1 bc1Var) {
        if (xu7.m5246equalsimpl0(this.m1, xu7.b.m5253getZeroYbymL2g())) {
            return 0.0f;
        }
        ocd ocdVarFindBringIntoViewRequest = findBringIntoViewRequest();
        if (ocdVarFindBringIntoViewRequest == null) {
            ocdVarFindBringIntoViewRequest = this.l1 ? getFocusedChildBounds() : null;
            if (ocdVarFindBringIntoViewRequest == null) {
                return 0.0f;
            }
        }
        long jM5556toSizeozmzZPI = yu7.m5556toSizeozmzZPI(this.m1);
        int i = b.a[this.X.ordinal()];
        if (i == 1) {
            return bc1Var.calculateScrollDistance(ocdVarFindBringIntoViewRequest.getTop(), ocdVarFindBringIntoViewRequest.getBottom() - ocdVarFindBringIntoViewRequest.getTop(), v3f.m4815getHeightimpl(jM5556toSizeozmzZPI));
        }
        if (i == 2) {
            return bc1Var.calculateScrollDistance(ocdVarFindBringIntoViewRequest.getLeft(), ocdVarFindBringIntoViewRequest.getRight() - ocdVarFindBringIntoViewRequest.getLeft(), v3f.m4818getWidthimpl(jM5556toSizeozmzZPI));
        }
        throw new ixa();
    }

    /* JADX INFO: renamed from: compareTo-TemP2vQ, reason: not valid java name */
    private final int m3487compareToTemP2vQ(long j, long j2) {
        int i = b.a[this.X.ordinal()];
        if (i == 1) {
            return t08.compare(xu7.m5247getHeightimpl(j), xu7.m5247getHeightimpl(j2));
        }
        if (i == 2) {
            return t08.compare(xu7.m5248getWidthimpl(j), xu7.m5248getWidthimpl(j2));
        }
        throw new ixa();
    }

    /* JADX INFO: renamed from: compareTo-iLBOSCw, reason: not valid java name */
    private final int m3488compareToiLBOSCw(long j, long j2) {
        int i = b.a[this.X.ordinal()];
        if (i == 1) {
            return Float.compare(v3f.m4815getHeightimpl(j), v3f.m4815getHeightimpl(j2));
        }
        if (i == 2) {
            return Float.compare(v3f.m4818getWidthimpl(j), v3f.m4818getWidthimpl(j2));
        }
        throw new ixa();
    }

    /* JADX INFO: renamed from: computeDestination-O0kMr_c, reason: not valid java name */
    private final ocd m3489computeDestinationO0kMr_c(ocd ocdVar, long j) {
        return ocdVar.m3564translatek4lQ0M(kib.m2908unaryMinusF1C5BW0(m3491relocationOffsetBMxPBkI(ocdVar, j)));
    }

    private final ocd findBringIntoViewRequest() {
        pqa pqaVar = this.i1.a;
        int size = pqaVar.getSize();
        ocd ocdVar = null;
        if (size > 0) {
            int i = size - 1;
            Object[] content = pqaVar.getContent();
            do {
                ocd ocdVarInvoke = ((a) content[i]).getCurrentBounds().invoke();
                if (ocdVarInvoke != null) {
                    if (m3488compareToiLBOSCw(ocdVarInvoke.m3560getSizeNHjbRc(), yu7.m5556toSizeozmzZPI(this.m1)) > 0) {
                        return ocdVar == null ? ocdVarInvoke : ocdVar;
                    }
                    ocdVar = ocdVarInvoke;
                }
                i--;
            } while (i >= 0);
        }
        return ocdVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ocd getFocusedChildBounds() {
        if (!isAttached()) {
            return null;
        }
        ri8 ri8VarRequireLayoutCoordinates = xw3.requireLayoutCoordinates(this);
        ri8 ri8Var = this.j1;
        if (ri8Var != null) {
            if (!ri8Var.isAttached()) {
                ri8Var = null;
            }
            if (ri8Var != null) {
                return ri8VarRequireLayoutCoordinates.localBoundingBoxOf(ri8Var, false);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: isMaxVisible-O0kMr_c, reason: not valid java name */
    private final boolean m3490isMaxVisibleO0kMr_c(ocd ocdVar, long j) {
        long jM3491relocationOffsetBMxPBkI = m3491relocationOffsetBMxPBkI(ocdVar, j);
        return Math.abs(kib.m2899getXimpl(jM3491relocationOffsetBMxPBkI)) <= 0.5f && Math.abs(kib.m2900getYimpl(jM3491relocationOffsetBMxPBkI)) <= 0.5f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchAnimation() {
        bc1 bc1VarRequireBringIntoViewSpec = requireBringIntoViewSpec();
        if (this.n1) {
            throw new IllegalStateException("launchAnimation called when previous animation was running");
        }
        of1.launch$default(getCoroutineScope(), null, v13.UNDISPATCHED, new c(new s4h(bc1VarRequireBringIntoViewSpec.getScrollAnimationSpec()), bc1VarRequireBringIntoViewSpec, null), 1, null);
    }

    /* JADX INFO: renamed from: relocationOffset-BMxPBkI, reason: not valid java name */
    private final long m3491relocationOffsetBMxPBkI(ocd ocdVar, long j) {
        long jM5556toSizeozmzZPI = yu7.m5556toSizeozmzZPI(j);
        int i = b.a[this.X.ordinal()];
        if (i == 1) {
            return oib.Offset(0.0f, requireBringIntoViewSpec().calculateScrollDistance(ocdVar.getTop(), ocdVar.getBottom() - ocdVar.getTop(), v3f.m4815getHeightimpl(jM5556toSizeozmzZPI)));
        }
        if (i == 2) {
            return oib.Offset(requireBringIntoViewSpec().calculateScrollDistance(ocdVar.getLeft(), ocdVar.getRight() - ocdVar.getLeft(), v3f.m4818getWidthimpl(jM5556toSizeozmzZPI)), 0.0f);
        }
        throw new ixa();
    }

    private final bc1 requireBringIntoViewSpec() {
        bc1 bc1Var = this.g1;
        return bc1Var == null ? (bc1) tn2.currentValueOf(this, cc1.getLocalBringIntoViewSpec()) : bc1Var;
    }

    @Override // defpackage.zb1
    @k1b
    public Object bringChildIntoView(@dza dm6<ocd> dm6Var, @dza uy2<? super u1h> uy2Var) {
        ocd ocdVarInvoke = dm6Var.invoke();
        if (ocdVarInvoke == null || a(this, ocdVarInvoke, 0L, 1, null)) {
            return u1h.a;
        }
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        if (this.i1.enqueue(new a(dm6Var, mo1Var)) && !this.n1) {
            launchAnimation();
        }
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    @Override // defpackage.zb1
    @dza
    public ocd calculateRectForParent(@dza ocd ocdVar) {
        if (xu7.m5246equalsimpl0(this.m1, xu7.b.m5253getZeroYbymL2g())) {
            throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
        }
        return m3489computeDestinationO0kMr_c(ocdVar, this.m1);
    }

    @Override // androidx.compose.ui.e.d
    public boolean getShouldAutoInvalidate() {
        return this.h1;
    }

    /* JADX INFO: renamed from: getViewportSize-YbymL2g$foundation_release, reason: not valid java name */
    public final long m3492getViewportSizeYbymL2g$foundation_release() {
        return this.m1;
    }

    public final void onFocusBoundsChanged(@k1b ri8 ri8Var) {
        this.j1 = ri8Var;
    }

    @Override // defpackage.ni8
    /* JADX INFO: renamed from: onRemeasured-ozmzZPI */
    public void mo2295onRemeasuredozmzZPI(long j) {
        ocd focusedChildBounds;
        long j2 = this.m1;
        this.m1 = j;
        if (m3487compareToTemP2vQ(j, j2) < 0 && (focusedChildBounds = getFocusedChildBounds()) != null) {
            ocd ocdVar = this.k1;
            if (ocdVar == null) {
                ocdVar = focusedChildBounds;
            }
            if (!this.n1 && !this.l1 && m3490isMaxVisibleO0kMr_c(ocdVar, j2) && !m3490isMaxVisibleO0kMr_c(focusedChildBounds, j)) {
                this.l1 = true;
                launchAnimation();
            }
            this.k1 = focusedChildBounds;
        }
    }

    public final void update(@dza xqb xqbVar, boolean z, @k1b bc1 bc1Var) {
        this.X = xqbVar;
        this.Z = z;
        this.g1 = bc1Var;
    }
}
