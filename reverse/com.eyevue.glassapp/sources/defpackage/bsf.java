package defpackage;

import androidx.compose.ui.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nSuspendingPointerInputFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 JvmActuals.jvm.kt\nandroidx/compose/ui/platform/JvmActuals_jvmKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,831:1\n573#1:862\n574#1:864\n576#1,4:866\n582#1:881\n585#1,3:893\n1208#2:832\n1187#2,2:833\n1208#2:835\n1187#2,2:836\n36#3:838\n36#3:863\n36#3:935\n146#4:839\n460#4,11:840\n492#4,11:851\n146#4:865\n460#4,11:870\n492#4,11:882\n728#4,2:936\n86#5,2:896\n33#5,6:898\n88#5:904\n86#5,2:905\n33#5,6:907\n88#5:913\n416#5,3:914\n33#5,4:917\n419#5:921\n420#5:923\n38#5:924\n421#5:925\n1#6:922\n314#7,9:926\n323#7,2:938\n*S KotlinDebug\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl\n*L\n597#1:862\n597#1:864\n597#1:866,4\n597#1:881\n597#1:893,3\n489#1:832\n489#1:833,2\n498#1:835\n498#1:836,2\n573#1:838\n597#1:863\n665#1:935\n574#1:839\n579#1:840,11\n582#1:851,11\n597#1:865\n597#1:870,11\n597#1:882,11\n666#1:936,2\n623#1:896,2\n623#1:898,6\n623#1:904\n633#1:905,2\n633#1:907,6\n633#1:913\n636#1:914,3\n636#1:917,4\n636#1:921\n636#1:923\n636#1:924\n636#1:925\n636#1:922\n663#1:926,9\n663#1:938,2\n*E\n"})
public final class bsf extends e.d implements asf, zkc, cz3 {
    public static final int o1 = 0;

    @k1b
    public Object X;

    @k1b
    public Object Y;

    @k1b
    public Object[] Z;

    @dza
    public wm6<? super zkc, ? super uy2<? super u1h>, ? extends Object> g1;

    @k1b
    public s68 h1;

    @dza
    public akc i1;

    @dza
    public final pqa<a<?>> j1;

    @dza
    public final pqa<a<?>> k1;

    @k1b
    public akc l1;
    public long m1;
    public boolean n1;

    @p9f({"SMAP\nSuspendingPointerInputFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine\n+ 2 JvmActuals.jvm.kt\nandroidx/compose/ui/platform/JvmActuals_jvmKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,831:1\n36#2:832\n735#3,2:833\n314#4,11:835\n*S KotlinDebug\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine\n*L\n735#1:832\n736#1:833,2\n743#1:835,11\n*E\n"})
    public final class a<R> implements ll0, cz3, uy2<R> {

        @dza
        public final uy2<R> a;
        public final /* synthetic */ bsf b;

        @k1b
        public ko1<? super akc> c;

        @dza
        public ckc d = ckc.Main;

        @dza
        public final y03 e = tr4.a;

        /* JADX INFO: renamed from: bsf$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", f = "SuspendingPointerInputFilter.kt", i = {0}, l = {782}, m = "withTimeout", n = {"job"}, s = {"L$0"})
        public static final class C0207a<T> extends xy2 {
            public Object a;
            public /* synthetic */ Object b;
            public final /* synthetic */ a<R> c;
            public int d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0207a(a<R> aVar, uy2<? super C0207a> uy2Var) {
                super(uy2Var);
                this.c = aVar;
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                this.b = obj;
                this.d |= Integer.MIN_VALUE;
                return this.c.withTimeout(0L, null, this);
            }
        }

        @si3(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$job$1", f = "SuspendingPointerInputFilter.kt", i = {}, l = {774, 775}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ long b;
            public final /* synthetic */ a<R> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j, a<R> aVar, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.b = j;
                this.c = aVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new b(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Code duplicated, block: B:18:0x0040  */
            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                ko1 ko1Var;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i != 0) {
                    if (i == 1) {
                        opd.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    ko1Var = this.c.c;
                    if (ko1Var != null) {
                        lpd.a aVar = lpd.b;
                        ko1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(new dkc(this.b))));
                    }
                    return u1h.a;
                }
                opd.throwOnFailure(obj);
                long j = this.b - 1;
                this.a = 1;
                if (qw3.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.a = 2;
                if (qw3.delay(1L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ko1Var = this.c.c;
                if (ko1Var != null) {
                    lpd.a aVar2 = lpd.b;
                    ko1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(new dkc(this.b))));
                }
                return u1h.a;
            }
        }

        @si3(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", f = "SuspendingPointerInputFilter.kt", i = {}, l = {753}, m = "withTimeoutOrNull", n = {}, s = {})
        public static final class c<T> extends xy2 {
            public /* synthetic */ Object a;
            public final /* synthetic */ a<R> b;
            public int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(a<R> aVar, uy2<? super c> uy2Var) {
                super(uy2Var);
                this.b = aVar;
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                this.a = obj;
                this.c |= Integer.MIN_VALUE;
                return this.b.withTimeoutOrNull(0L, null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(uy2<? super R> uy2Var) {
            this.a = uy2Var;
            this.b = bsf.this;
        }

        @Override // defpackage.ll0
        @k1b
        public Object awaitPointerEvent(@dza ckc ckcVar, @dza uy2<? super akc> uy2Var) {
            mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
            mo1Var.initCancellability();
            this.d = ckcVar;
            this.c = mo1Var;
            Object result = mo1Var.getResult();
            if (result == w08.getCOROUTINE_SUSPENDED()) {
                zi3.probeCoroutineSuspended(uy2Var);
            }
            return result;
        }

        public final void cancel(@k1b Throwable th) {
            ko1<? super akc> ko1Var = this.c;
            if (ko1Var != null) {
                ko1Var.cancel(th);
            }
            this.c = null;
        }

        @Override // defpackage.uy2
        @dza
        public y03 getContext() {
            return this.e;
        }

        @Override // defpackage.ll0
        @dza
        public akc getCurrentEvent() {
            return bsf.this.i1;
        }

        @Override // defpackage.cz3
        public float getDensity() {
            return this.b.getDensity();
        }

        @Override // defpackage.ll0
        /* JADX INFO: renamed from: getExtendedTouchPadding-NH-jbRc, reason: not valid java name */
        public long mo933getExtendedTouchPaddingNHjbRc() {
            return bsf.this.mo931getExtendedTouchPaddingNHjbRc();
        }

        @Override // defpackage.ld6
        public float getFontScale() {
            return this.b.getFontScale();
        }

        @Override // defpackage.ll0
        /* JADX INFO: renamed from: getSize-YbymL2g, reason: not valid java name */
        public long mo934getSizeYbymL2g() {
            return bsf.this.m1;
        }

        @Override // defpackage.ll0
        @dza
        public bgh getViewConfiguration() {
            return bsf.this.getViewConfiguration();
        }

        public final void offerPointerEvent(@dza akc akcVar, @dza ckc ckcVar) {
            ko1<? super akc> ko1Var;
            if (ckcVar != this.d || (ko1Var = this.c) == null) {
                return;
            }
            this.c = null;
            lpd.a aVar = lpd.b;
            ko1Var.resumeWith(lpd.m3125constructorimpl(akcVar));
        }

        @Override // defpackage.uy2
        public void resumeWith(@dza Object obj) {
            pqa pqaVar = bsf.this.j1;
            bsf bsfVar = bsf.this;
            synchronized (pqaVar) {
                bsfVar.j1.remove(this);
                u1h u1hVar = u1h.a;
            }
            this.a.resumeWith(obj);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: roundToPx--R2X_6o */
        public int mo641roundToPxR2X_6o(long j) {
            return this.b.mo641roundToPxR2X_6o(j);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: roundToPx-0680j_4 */
        public int mo642roundToPx0680j_4(float f) {
            return this.b.mo642roundToPx0680j_4(f);
        }

        @Override // defpackage.ld6
        @edf
        /* JADX INFO: renamed from: toDp-GaN1DYA */
        public float mo643toDpGaN1DYA(long j) {
            return this.b.mo643toDpGaN1DYA(j);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: toDp-u2uoSUM */
        public float mo644toDpu2uoSUM(float f) {
            return this.b.mo644toDpu2uoSUM(f);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: toDpSize-k-rfVVM */
        public long mo646toDpSizekrfVVM(long j) {
            return this.b.mo646toDpSizekrfVVM(j);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: toPx--R2X_6o */
        public float mo647toPxR2X_6o(long j) {
            return this.b.mo647toPxR2X_6o(j);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: toPx-0680j_4 */
        public float mo648toPx0680j_4(float f) {
            return this.b.mo648toPx0680j_4(f);
        }

        @Override // defpackage.cz3
        @dza
        @edf
        public ocd toRect(@dza cg4 cg4Var) {
            return this.b.toRect(cg4Var);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: toSize-XkaWNTQ */
        public long mo649toSizeXkaWNTQ(long j) {
            return this.b.mo649toSizeXkaWNTQ(j);
        }

        @Override // defpackage.ld6
        @edf
        /* JADX INFO: renamed from: toSp-0xMU5do */
        public long mo650toSp0xMU5do(float f) {
            return this.b.mo650toSp0xMU5do(f);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: toSp-kPz2Gy4 */
        public long mo651toSpkPz2Gy4(float f) {
            return this.b.mo651toSpkPz2Gy4(f);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0, types: [long] */
        /* JADX WARN: Type inference failed for: r11v1, types: [s68] */
        /* JADX WARN: Type inference failed for: r11v3, types: [s68] */
        /* JADX WARN: Type inference failed for: r11v7 */
        /* JADX WARN: Type inference failed for: r11v8 */
        @Override // defpackage.ll0
        @k1b
        public <T> Object withTimeout(long j, @dza wm6<? super ll0, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
            C0207a c0207a;
            ko1<? super akc> ko1Var;
            if (uy2Var instanceof C0207a) {
                c0207a = (C0207a) uy2Var;
                int i = c0207a.d;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0207a.d = i - Integer.MIN_VALUE;
                } else {
                    c0207a = new C0207a(this, uy2Var);
                }
            } else {
                c0207a = new C0207a(this, uy2Var);
            }
            Object objInvoke = c0207a.b;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = c0207a.d;
            try {
                if (i2 == 0) {
                    opd.throwOnFailure(objInvoke);
                    if (j <= 0 && (ko1Var = this.c) != null) {
                        lpd.a aVar = lpd.b;
                        ko1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(new dkc(j))));
                    }
                    s68 s68VarLaunch$default = of1.launch$default(bsf.this.getCoroutineScope(), null, null, new b(j, this, null), 3, null);
                    c0207a.a = s68VarLaunch$default;
                    c0207a.d = 1;
                    objInvoke = wm6Var.invoke(this, c0207a);
                    j = s68VarLaunch$default;
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s68 s68Var = (s68) c0207a.a;
                    opd.throwOnFailure(objInvoke);
                    j = s68Var;
                }
                j.cancel(do1.a);
                return objInvoke;
            } catch (Throwable th) {
                j.cancel(do1.a);
                throw th;
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.ll0
        @k1b
        public <T> Object withTimeoutOrNull(long j, @dza wm6<? super ll0, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
            c cVar;
            if (uy2Var instanceof c) {
                cVar = (c) uy2Var;
                int i = cVar.c;
                if ((i & Integer.MIN_VALUE) != 0) {
                    cVar.c = i - Integer.MIN_VALUE;
                } else {
                    cVar = new c(this, uy2Var);
                }
            } else {
                cVar = new c(this, uy2Var);
            }
            Object objWithTimeout = cVar.a;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = cVar.c;
            try {
                if (i2 == 0) {
                    opd.throwOnFailure(objWithTimeout);
                    cVar.c = 1;
                    objWithTimeout = withTimeout(j, wm6Var, cVar);
                    if (objWithTimeout == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(objWithTimeout);
                }
                return objWithTimeout;
            } catch (dkc unused) {
                return null;
            }
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: toDp-u2uoSUM */
        public float mo645toDpu2uoSUM(int i) {
            return this.b.mo645toDpu2uoSUM(i);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: toSp-kPz2Gy4 */
        public long mo652toSpkPz2Gy4(int i) {
            return this.b.mo652toSpkPz2Gy4(i);
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ckc.values().length];
            try {
                iArr[ckc.Initial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ckc.Final.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ckc.Main.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final class c extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ a<R> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(a<R> aVar) {
            super(1);
            this.a = aVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            this.a.cancel(th);
        }
    }

    @si3(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$onPointerEvent$1", f = "SuspendingPointerInputFilter.kt", i = {}, l = {616}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public d(uy2<? super d> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return bsf.this.new d(uy2Var);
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
                wm6<zkc, uy2<? super u1h>, Object> pointerInputHandler = bsf.this.getPointerInputHandler();
                bsf bsfVar = bsf.this;
                this.a = 1;
                if (pointerInputHandler.invoke(bsfVar, this) == coroutine_suspended) {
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

    public /* synthetic */ bsf(Object obj, Object obj2, Object[] objArr, wm6 wm6Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : obj, (i & 2) != 0 ? null : obj2, (i & 4) != 0 ? null : objArr, wm6Var);
    }

    private final void dispatchPointerEvent(akc akcVar, ckc ckcVar) {
        pqa<a<?>> pqaVar;
        int size;
        synchronized (this.j1) {
            pqa<a<?>> pqaVar2 = this.k1;
            pqaVar2.addAll(pqaVar2.getSize(), this.j1);
        }
        try {
            int i = b.a[ckcVar.ordinal()];
            if (i == 1 || i == 2) {
                pqa<a<?>> pqaVar3 = this.k1;
                int size2 = pqaVar3.getSize();
                if (size2 > 0) {
                    a<?>[] content = pqaVar3.getContent();
                    int i2 = 0;
                    do {
                        content[i2].offerPointerEvent(akcVar, ckcVar);
                        i2++;
                    } while (i2 < size2);
                }
            } else if (i == 3 && (size = (pqaVar = this.k1).getSize()) > 0) {
                int i3 = size - 1;
                a<?>[] content2 = pqaVar.getContent();
                do {
                    content2[i3].offerPointerEvent(akcVar, ckcVar);
                    i3--;
                } while (i3 >= 0);
            }
        } finally {
            this.k1.clear();
        }
    }

    private final void forEachCurrentPointerHandler(ckc ckcVar, gm6<? super a<?>, u1h> gm6Var) {
        pqa<a<?>> pqaVar;
        int size;
        synchronized (this.j1) {
            try {
                pqa<a<?>> pqaVar2 = this.k1;
                pqaVar2.addAll(pqaVar2.getSize(), this.j1);
                wp7.finallyStart(1);
            } catch (Throwable th) {
                wp7.finallyStart(1);
                wp7.finallyEnd(1);
                throw th;
            }
        }
        wp7.finallyEnd(1);
        try {
            int i = b.a[ckcVar.ordinal()];
            if (i == 1 || i == 2) {
                pqa<a<?>> pqaVar3 = this.k1;
                int size2 = pqaVar3.getSize();
                if (size2 > 0) {
                    a<?>[] content = pqaVar3.getContent();
                    int i2 = 0;
                    do {
                        gm6Var.invoke(content[i2]);
                        i2++;
                    } while (i2 < size2);
                }
            } else if (i == 3 && (size = (pqaVar = this.k1).getSize()) > 0) {
                int i3 = size - 1;
                a<?>[] content2 = pqaVar.getContent();
                do {
                    gm6Var.invoke(content2[i3]);
                    i3--;
                } while (i3 >= 0);
            }
        } finally {
            wp7.finallyStart(1);
            this.k1.clear();
            wp7.finallyEnd(1);
        }
    }

    @Override // defpackage.zkc
    @k1b
    public <R> Object awaitPointerEventScope(@dza wm6<? super ll0, ? super uy2<? super R>, ? extends Object> wm6Var, @dza uy2<? super R> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        a aVar = new a(mo1Var);
        synchronized (this.j1) {
            this.j1.add(aVar);
            uy2<u1h> uy2VarCreateCoroutine = zy2.createCoroutine(wm6Var, aVar, aVar);
            lpd.a aVar2 = lpd.b;
            uy2VarCreateCoroutine.resumeWith(lpd.m3125constructorimpl(u1h.a));
        }
        mo1Var.invokeOnCancellation(new c(aVar));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    @Override // defpackage.cz3
    public float getDensity() {
        return xw3.requireLayoutNode(this).getDensity().getDensity();
    }

    @Override // defpackage.zkc
    /* JADX INFO: renamed from: getExtendedTouchPadding-NH-jbRc, reason: not valid java name */
    public long mo931getExtendedTouchPaddingNHjbRc() {
        long jMo649toSizeXkaWNTQ = mo649toSizeXkaWNTQ(getViewConfiguration().mo903getMinimumTouchTargetSizeMYxV2XQ());
        long jMo932getSizeYbymL2g = mo932getSizeYbymL2g();
        return c4f.Size(Math.max(0.0f, v3f.m4818getWidthimpl(jMo649toSizeXkaWNTQ) - xu7.m5248getWidthimpl(jMo932getSizeYbymL2g)) / 2.0f, Math.max(0.0f, v3f.m4815getHeightimpl(jMo649toSizeXkaWNTQ) - xu7.m5247getHeightimpl(jMo932getSizeYbymL2g)) / 2.0f);
    }

    @Override // defpackage.ld6
    public float getFontScale() {
        return xw3.requireLayoutNode(this).getDensity().getFontScale();
    }

    @Override // defpackage.zkc
    public boolean getInterceptOutOfBoundsChildEvents() {
        return this.n1;
    }

    @Override // defpackage.asf
    @dza
    public wm6<zkc, uy2<? super u1h>, Object> getPointerInputHandler() {
        return this.g1;
    }

    @Override // defpackage.zkc
    /* JADX INFO: renamed from: getSize-YbymL2g, reason: not valid java name */
    public long mo932getSizeYbymL2g() {
        return this.m1;
    }

    @Override // defpackage.zkc
    @dza
    public bgh getViewConfiguration() {
        return xw3.requireLayoutNode(this).getViewConfiguration();
    }

    @Override // defpackage.wkc
    public void onCancelPointerInput() {
        akc akcVar = this.l1;
        if (akcVar == null) {
            return;
        }
        List<okc> changes = akcVar.getChanges();
        int size = changes.size();
        for (int i = 0; i < size; i++) {
            if (changes.get(i).getPressed()) {
                List<okc> changes2 = akcVar.getChanges();
                ArrayList arrayList = new ArrayList(changes2.size());
                int size2 = changes2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    okc okcVar = changes2.get(i2);
                    arrayList.add(new okc(okcVar.m3604getIdJ3iCeTQ(), okcVar.getUptimeMillis(), okcVar.m3606getPositionF1C5BW0(), false, okcVar.getPressure(), okcVar.getUptimeMillis(), okcVar.m3606getPositionF1C5BW0(), okcVar.getPressed(), okcVar.getPressed(), 0, 0L, x5.g, (oo3) null));
                }
                akc akcVar2 = new akc(arrayList);
                this.i1 = akcVar2;
                dispatchPointerEvent(akcVar2, ckc.Initial);
                dispatchPointerEvent(akcVar2, ckc.Main);
                dispatchPointerEvent(akcVar2, ckc.Final);
                this.l1 = null;
                return;
            }
        }
    }

    @Override // defpackage.wkc
    public void onDensityChange() {
        resetPointerInputHandler();
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        resetPointerInputHandler();
        super.onDetach();
    }

    @Override // defpackage.wkc
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public void mo288onPointerEventH0pRuoY(@dza akc akcVar, @dza ckc ckcVar, long j) {
        this.m1 = j;
        if (ckcVar == ckc.Initial) {
            this.i1 = akcVar;
        }
        if (this.h1 == null) {
            this.h1 = of1.launch$default(getCoroutineScope(), null, v13.UNDISPATCHED, new d(null), 1, null);
        }
        dispatchPointerEvent(akcVar, ckcVar);
        List<okc> changes = akcVar.getChanges();
        int size = changes.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            } else if (!bkc.changedToUpIgnoreConsumed(changes.get(i))) {
                break;
            } else {
                i++;
            }
        }
        if (z) {
            akcVar = null;
        }
        this.l1 = akcVar;
    }

    @Override // defpackage.wkc
    public void onViewConfigurationChange() {
        resetPointerInputHandler();
    }

    @Override // defpackage.asf
    public void resetPointerInputHandler() {
        s68 s68Var = this.h1;
        if (s68Var != null) {
            s68Var.cancel((CancellationException) new ykc());
            this.h1 = null;
        }
    }

    @Override // defpackage.zkc
    public void setInterceptOutOfBoundsChildEvents(boolean z) {
        this.n1 = z;
    }

    @Override // defpackage.asf
    public void setPointerInputHandler(@dza wm6<? super zkc, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        resetPointerInputHandler();
        this.g1 = wm6Var;
    }

    public final void update$ui_release(@k1b Object obj, @k1b Object obj2, @k1b Object[] objArr, @dza wm6<? super zkc, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        boolean z = !t08.areEqual(this.X, obj);
        this.X = obj;
        if (!t08.areEqual(this.Y, obj2)) {
            z = true;
        }
        this.Y = obj2;
        Object[] objArr2 = this.Z;
        if (objArr2 != null && objArr == null) {
            z = true;
        }
        if (objArr2 == null && objArr != null) {
            z = true;
        }
        boolean z2 = (objArr2 == null || objArr == null || Arrays.equals(objArr, objArr2)) ? z : true;
        this.Z = objArr;
        if (z2) {
            resetPointerInputHandler();
        }
        this.g1 = wm6Var;
    }

    public bsf(@k1b Object obj, @k1b Object obj2, @k1b Object[] objArr, @dza wm6<? super zkc, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        this.X = obj;
        this.Y = obj2;
        this.Z = objArr;
        this.g1 = wm6Var;
        this.i1 = zrf.b;
        this.j1 = new pqa<>(new a[16], 0);
        this.k1 = new pqa<>(new a[16], 0);
        this.m1 = xu7.b.m5253getZeroYbymL2g();
    }
}
