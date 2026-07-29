package defpackage;

import com.haibin.calendarview.BuildConfig;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n+ 5 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 6 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,2183:1\n81#2:2184\n107#2,2:2185\n81#2:2187\n107#2,2:2188\n76#3:2190\n109#3,2:2191\n33#4,7:2193\n54#4,7:2224\n314#5,11:2200\n314#5,11:2211\n948#6,2:2222\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState\n*L\n225#1:2184\n225#1:2185,2\n227#1:2187\n227#1:2188,2\n256#1:2190\n256#1:2191,2\n501#1:2193,7\n699#1:2224,7\n544#1:2200,11\n565#1:2211,11\n595#1:2222,2\n*E\n"})
@ddf(parameters = 0)
public final class obe<S> extends wog<S> {

    @dza
    public static final a s = new a(null);
    public static final int t = 8;

    @dza
    public static final sy u = new sy(0.0f);

    @dza
    public static final sy v = new sy(1.0f);

    @dza
    public final jqa c;

    @dza
    public final jqa d;
    public S e;

    @k1b
    public hog<S> f;
    public long g;

    @dza
    public final dm6<u1h> h;

    @dza
    public final loa i;

    @k1b
    public ko1<? super S> j;

    @dza
    public final ira k;

    @dza
    public final gra l;
    public long m;

    @dza
    public final ppa<b> n;

    @k1b
    public b o;

    @dza
    public final gm6<Long, u1h> p;
    public float q;

    @dza
    public final gm6<Long, u1h> r;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final sy getTarget1() {
            return obe.v;
        }

        @dza
        public final sy getZeroVelocity() {
            return obe.u;
        }

        private a() {
        }
    }

    @ddf(parameters = 0)
    public static final class b {
        public static final int i = 8;
        public long a;

        @k1b
        public vbh<sy> b;
        public boolean c;
        public float d;

        @dza
        public sy e = new sy(0.0f);

        @k1b
        public sy f;
        public long g;
        public long h;

        @k1b
        public final vbh<sy> getAnimationSpec() {
            return this.b;
        }

        public final long getAnimationSpecDuration() {
            return this.h;
        }

        public final long getDurationNanos() {
            return this.g;
        }

        @k1b
        public final sy getInitialVelocity() {
            return this.f;
        }

        public final long getProgressNanos() {
            return this.a;
        }

        @dza
        public final sy getStart() {
            return this.e;
        }

        public final float getValue() {
            return this.d;
        }

        public final boolean isComplete() {
            return this.c;
        }

        public final void setAnimationSpec(@k1b vbh<sy> vbhVar) {
            this.b = vbhVar;
        }

        public final void setAnimationSpecDuration(long j) {
            this.h = j;
        }

        public final void setComplete(boolean z) {
            this.c = z;
        }

        public final void setDurationNanos(long j) {
            this.g = j;
        }

        public final void setInitialVelocity(@k1b sy syVar) {
            this.f = syVar;
        }

        public final void setProgressNanos(long j) {
            this.a = j;
        }

        public final void setStart(@dza sy syVar) {
            this.e = syVar;
        }

        public final void setValue(float f) {
            this.d = f;
        }

        @dza
        public String toString() {
            return "progress nanos: " + this.a + ", animationSpec: " + this.b + ", isComplete: " + this.c + ", value: " + this.d + ", start: " + this.e + ", initialVelocity: " + this.f + ", durationNanos: " + this.g + ", animationSpecDuration: " + this.h;
        }
    }

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState$animateOneFrameLambda$1\n+ 2 ObjectList.kt\nandroidx/collection/ObjectList\n+ 3 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,2183:1\n305#2,6:2184\n80#2:2194\n976#3,4:2190\n980#3,8:2195\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState$animateOneFrameLambda$1\n*L\n314#1:2184,6\n321#1:2194\n321#1:2190,4\n321#1:2195,8\n*E\n"})
    public static final class c extends ah8 implements gm6<Long, u1h> {
        public final /* synthetic */ obe<S> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(obe<S> obeVar) {
            super(1);
            this.a = obeVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Long l) {
            invoke(l.longValue());
            return u1h.a;
        }

        public final void invoke(long j) {
            long j2 = j - this.a.m;
            this.a.m = j;
            long jRoundToLong = fq9.roundToLong(j2 / ((double) this.a.q));
            if (this.a.n.isNotEmpty()) {
                ppa ppaVar = this.a.n;
                obe<S> obeVar = this.a;
                Object[] objArr = ppaVar.a;
                int i = ppaVar.b;
                int i2 = 0;
                for (int i3 = 0; i3 < i; i3++) {
                    b bVar = (b) objArr[i3];
                    obeVar.recalculateAnimationValue(bVar, jRoundToLong);
                    bVar.setComplete(true);
                }
                hog hogVar = this.a.f;
                if (hogVar != null) {
                    hogVar.updateInitialValues$animation_core_release();
                }
                ppa ppaVar2 = this.a.n;
                int i4 = ppaVar2.b;
                Object[] objArr2 = ppaVar2.a;
                lu7 lu7VarUntil = y6d.until(0, i4);
                int first = lu7VarUntil.getFirst();
                int last = lu7VarUntil.getLast();
                if (first <= last) {
                    while (true) {
                        objArr2[first - i2] = objArr2[first];
                        if (((b) objArr2[first]).isComplete()) {
                            i2++;
                        }
                        if (first == last) {
                            break;
                        } else {
                            first++;
                        }
                    }
                }
                q70.fill(objArr2, (Object) null, i4 - i2, i4);
                ppaVar2.b -= i2;
            }
            b bVar2 = this.a.o;
            if (bVar2 != null) {
                bVar2.setDurationNanos(this.a.getTotalDurationNanos$animation_core_release());
                this.a.recalculateAnimationValue(bVar2, jRoundToLong);
                this.a.setFraction(bVar2.getValue());
                if (bVar2.getValue() == 1.0f) {
                    this.a.o = null;
                }
                this.a.seekToFraction();
            }
        }
    }

    @si3(c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2", f = "Transition.kt", i = {}, l = {621}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements gm6<uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ hog<S> b;
        public final /* synthetic */ obe<S> c;
        public final /* synthetic */ S d;
        public final /* synthetic */ dl5<Float> e;

        @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState$animateTo$2$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,2183:1\n120#2,10:2184\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState$animateTo$2$1\n*L\n632#1:2184,10\n*E\n"})
        @si3(c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1", f = "Transition.kt", i = {0}, l = {2189, 634, 636, 688, 690}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public Object a;
            public Object b;
            public int c;
            public final /* synthetic */ obe<S> d;
            public final /* synthetic */ S e;
            public final /* synthetic */ hog<S> f;
            public final /* synthetic */ dl5<Float> m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(obe<S> obeVar, S s, hog<S> hogVar, dl5<Float> dl5Var, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.d = obeVar;
                this.e = s;
                this.f = hogVar;
                this.m = dl5Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new a(this.d, this.e, this.f, this.m, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Code duplicated, block: B:31:0x00b7 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:34:0x00c6  */
            /* JADX WARN: Code duplicated, block: B:36:0x00d2  */
            /* JADX WARN: Code duplicated, block: B:38:0x00dc  */
            /* JADX WARN: Code duplicated, block: B:39:0x00e7  */
            /* JADX WARN: Code duplicated, block: B:41:0x00ea  */
            /* JADX WARN: Code duplicated, block: B:43:0x00f4 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:44:0x00f6  */
            /* JADX WARN: Code duplicated, block: B:45:0x00fc  */
            /* JADX WARN: Code duplicated, block: B:47:0x00ff  */
            /* JADX WARN: Code duplicated, block: B:49:0x0115  */
            /* JADX WARN: Code duplicated, block: B:51:0x0126  */
            /* JADX WARN: Code duplicated, block: B:52:0x0128  */
            /* JADX WARN: Code duplicated, block: B:62:0x015b  */
            /* JADX WARN: Code duplicated, block: B:64:0x0165  */
            /* JADX WARN: Code duplicated, block: B:67:0x0198  */
            /* JADX WARN: Code duplicated, block: B:68:0x01a9  */
            /* JADX WARN: Code duplicated, block: B:72:0x01d5 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:75:0x01e7 A[RETURN] */
            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                ira iraVar;
                obe<S> obeVar;
                obe<S> obeVar2;
                obe<S> obeVar3;
                b bVar;
                dl5<Float> dl5Var;
                vbh<sy> vbhVarVectorize;
                vbh<sy> animationSpec;
                sy zeroVelocity;
                long jRoundToLong;
                sy initialVelocity;
                obe<S> obeVar4;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.c;
                try {
                    if (i != 0) {
                        if (i == 1) {
                            obeVar = (obe) this.b;
                            iraVar = (ira) this.a;
                            opd.throwOnFailure(obj);
                        } else {
                            if (i == 2) {
                                opd.throwOnFailure(obj);
                                obeVar2 = this.d;
                                this.c = 3;
                                if (obeVar2.waitForCompositionAfterTargetStateChange(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                if (!t08.areEqual(this.d.getCurrentState(), this.e)) {
                                    if (this.d.getFraction() < 1.0f) {
                                        bVar = this.d.o;
                                        dl5Var = this.m;
                                        if (dl5Var != null) {
                                            vbhVarVectorize = dl5Var.vectorize((wtg<Float, V>) ibh.getVectorConverter(ns5.a));
                                        } else {
                                            vbhVarVectorize = null;
                                        }
                                        if (bVar != null) {
                                            if (bVar != null) {
                                                animationSpec = bVar.getAnimationSpec();
                                            } else {
                                                animationSpec = null;
                                            }
                                            if (animationSpec != null) {
                                                long progressNanos = bVar.getProgressNanos();
                                                sy start = bVar.getStart();
                                                sy target1 = obe.s.getTarget1();
                                                initialVelocity = bVar.getInitialVelocity();
                                                if (initialVelocity == null) {
                                                    initialVelocity = obe.s.getZeroVelocity();
                                                }
                                                zeroVelocity = (sy) animationSpec.getVelocityFromNanos(progressNanos, start, target1, initialVelocity);
                                            } else if (bVar != null) {
                                                zeroVelocity = obe.s.getZeroVelocity();
                                            } else {
                                                zeroVelocity = obe.s.getZeroVelocity();
                                            }
                                            if (bVar == null) {
                                                bVar = new b();
                                            }
                                            bVar.setAnimationSpec(vbhVarVectorize);
                                            bVar.setComplete(false);
                                            bVar.setValue(this.d.getFraction());
                                            bVar.getStart().set$animation_core_release(0, this.d.getFraction());
                                            bVar.setDurationNanos(this.d.getTotalDurationNanos$animation_core_release());
                                            bVar.setProgressNanos(0L);
                                            bVar.setInitialVelocity(zeroVelocity);
                                            if (vbhVarVectorize != null) {
                                                jRoundToLong = vbhVarVectorize.getDurationNanos(bVar.getStart(), obe.s.getTarget1(), zeroVelocity);
                                            } else {
                                                jRoundToLong = fq9.roundToLong(this.d.getTotalDurationNanos$animation_core_release() * (1.0d - ((double) this.d.getFraction())));
                                            }
                                            bVar.setAnimationSpecDuration(jRoundToLong);
                                            this.d.o = bVar;
                                        } else {
                                            if (bVar != null) {
                                                animationSpec = bVar.getAnimationSpec();
                                            } else {
                                                animationSpec = null;
                                            }
                                            if (animationSpec != null) {
                                                long progressNanos2 = bVar.getProgressNanos();
                                                sy start2 = bVar.getStart();
                                                sy target2 = obe.s.getTarget1();
                                                initialVelocity = bVar.getInitialVelocity();
                                                if (initialVelocity == null) {
                                                    initialVelocity = obe.s.getZeroVelocity();
                                                }
                                                zeroVelocity = (sy) animationSpec.getVelocityFromNanos(progressNanos2, start2, target2, initialVelocity);
                                            } else if (bVar != null) {
                                                zeroVelocity = obe.s.getZeroVelocity();
                                            } else {
                                                zeroVelocity = obe.s.getZeroVelocity();
                                            }
                                            if (bVar == null) {
                                                bVar = new b();
                                            }
                                            bVar.setAnimationSpec(vbhVarVectorize);
                                            bVar.setComplete(false);
                                            bVar.setValue(this.d.getFraction());
                                            bVar.getStart().set$animation_core_release(0, this.d.getFraction());
                                            bVar.setDurationNanos(this.d.getTotalDurationNanos$animation_core_release());
                                            bVar.setProgressNanos(0L);
                                            bVar.setInitialVelocity(zeroVelocity);
                                            if (vbhVarVectorize != null) {
                                                jRoundToLong = vbhVarVectorize.getDurationNanos(bVar.getStart(), obe.s.getTarget1(), zeroVelocity);
                                            } else {
                                                jRoundToLong = fq9.roundToLong(this.d.getTotalDurationNanos$animation_core_release() * (1.0d - ((double) this.d.getFraction())));
                                            }
                                            bVar.setAnimationSpecDuration(jRoundToLong);
                                            this.d.o = bVar;
                                        }
                                    }
                                    obeVar3 = this.d;
                                    this.a = null;
                                    this.b = null;
                                    this.c = 4;
                                    if (obeVar3.runAnimations(this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    this.d.setCurrentState$animation_core_release(this.e);
                                    obeVar4 = this.d;
                                    this.c = 5;
                                    if (obeVar4.waitForComposition(this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                                return u1h.a;
                            }
                            if (i == 3) {
                                opd.throwOnFailure(obj);
                                if (!t08.areEqual(this.d.getCurrentState(), this.e)) {
                                    if (this.d.getFraction() < 1.0f) {
                                        bVar = this.d.o;
                                        dl5Var = this.m;
                                        if (dl5Var != null) {
                                            vbhVarVectorize = dl5Var.vectorize((wtg<Float, V>) ibh.getVectorConverter(ns5.a));
                                        } else {
                                            vbhVarVectorize = null;
                                        }
                                        if (bVar != null || !t08.areEqual(vbhVarVectorize, bVar.getAnimationSpec())) {
                                            if (bVar != null) {
                                                animationSpec = bVar.getAnimationSpec();
                                            } else {
                                                animationSpec = null;
                                            }
                                            if (animationSpec != null) {
                                                long progressNanos3 = bVar.getProgressNanos();
                                                sy start3 = bVar.getStart();
                                                sy target3 = obe.s.getTarget1();
                                                initialVelocity = bVar.getInitialVelocity();
                                                if (initialVelocity == null) {
                                                    initialVelocity = obe.s.getZeroVelocity();
                                                }
                                                zeroVelocity = (sy) animationSpec.getVelocityFromNanos(progressNanos3, start3, target3, initialVelocity);
                                            } else if (bVar != null || bVar.getProgressNanos() == 0) {
                                                zeroVelocity = obe.s.getZeroVelocity();
                                            } else {
                                                long durationNanos = bVar.getDurationNanos();
                                                if (durationNanos == Long.MIN_VALUE) {
                                                    durationNanos = this.d.getTotalDurationNanos$animation_core_release();
                                                }
                                                float f = durationNanos / 1.0E9f;
                                                zeroVelocity = f <= 0.0f ? obe.s.getZeroVelocity() : new sy(1.0f / f);
                                            }
                                            if (bVar == null) {
                                                bVar = new b();
                                            }
                                            bVar.setAnimationSpec(vbhVarVectorize);
                                            bVar.setComplete(false);
                                            bVar.setValue(this.d.getFraction());
                                            bVar.getStart().set$animation_core_release(0, this.d.getFraction());
                                            bVar.setDurationNanos(this.d.getTotalDurationNanos$animation_core_release());
                                            bVar.setProgressNanos(0L);
                                            bVar.setInitialVelocity(zeroVelocity);
                                            if (vbhVarVectorize != null) {
                                                jRoundToLong = vbhVarVectorize.getDurationNanos(bVar.getStart(), obe.s.getTarget1(), zeroVelocity);
                                            } else {
                                                jRoundToLong = fq9.roundToLong(this.d.getTotalDurationNanos$animation_core_release() * (1.0d - ((double) this.d.getFraction())));
                                            }
                                            bVar.setAnimationSpecDuration(jRoundToLong);
                                            this.d.o = bVar;
                                        }
                                    }
                                    obeVar3 = this.d;
                                    this.a = null;
                                    this.b = null;
                                    this.c = 4;
                                    if (obeVar3.runAnimations(this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    this.d.setCurrentState$animation_core_release(this.e);
                                    obeVar4 = this.d;
                                    this.c = 5;
                                    if (obeVar4.waitForComposition(this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                                return u1h.a;
                            }
                            if (i == 4) {
                                opd.throwOnFailure(obj);
                                this.d.setCurrentState$animation_core_release(this.e);
                                obeVar4 = this.d;
                                this.c = 5;
                                if (obeVar4.waitForComposition(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                opd.throwOnFailure(obj);
                            }
                        }
                        this.d.setFraction(0.0f);
                        return u1h.a;
                    }
                    opd.throwOnFailure(obj);
                    S targetState = this.d.getTargetState();
                    if (!t08.areEqual(this.e, targetState)) {
                        this.d.moveAnimationToInitialState();
                        this.d.setFraction(0.0f);
                        this.f.updateTarget$animation_core_release(this.e);
                        this.f.setPlayTimeNanos(0L);
                        this.d.setCurrentState$animation_core_release(targetState);
                        this.d.setTargetState$animation_core_release(this.e);
                    }
                    ira compositionContinuationMutex$animation_core_release = this.d.getCompositionContinuationMutex$animation_core_release();
                    obe<S> obeVar5 = this.d;
                    this.a = compositionContinuationMutex$animation_core_release;
                    this.b = obeVar5;
                    this.c = 1;
                    if (compositionContinuationMutex$animation_core_release.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    iraVar = compositionContinuationMutex$animation_core_release;
                    obeVar = obeVar5;
                    S composedTargetState$animation_core_release = obeVar.getComposedTargetState$animation_core_release();
                    iraVar.unlock(null);
                    if (!t08.areEqual(this.e, composedTargetState$animation_core_release)) {
                        obe<S> obeVar6 = this.d;
                        this.a = null;
                        this.b = null;
                        this.c = 2;
                        if (obeVar6.doOneFrame(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obeVar2 = this.d;
                        this.c = 3;
                        if (obeVar2.waitForCompositionAfterTargetStateChange(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (!t08.areEqual(this.d.getCurrentState(), this.e)) {
                            if (this.d.getFraction() < 1.0f) {
                                bVar = this.d.o;
                                dl5Var = this.m;
                                if (dl5Var != null) {
                                    vbhVarVectorize = dl5Var.vectorize((wtg<Float, V>) ibh.getVectorConverter(ns5.a));
                                } else {
                                    vbhVarVectorize = null;
                                }
                                if (bVar != null) {
                                    if (bVar != null) {
                                        animationSpec = bVar.getAnimationSpec();
                                    } else {
                                        animationSpec = null;
                                    }
                                    if (animationSpec != null) {
                                        long progressNanos4 = bVar.getProgressNanos();
                                        sy start4 = bVar.getStart();
                                        sy target4 = obe.s.getTarget1();
                                        initialVelocity = bVar.getInitialVelocity();
                                        if (initialVelocity == null) {
                                            initialVelocity = obe.s.getZeroVelocity();
                                        }
                                        zeroVelocity = (sy) animationSpec.getVelocityFromNanos(progressNanos4, start4, target4, initialVelocity);
                                    } else if (bVar != null) {
                                        zeroVelocity = obe.s.getZeroVelocity();
                                    } else {
                                        zeroVelocity = obe.s.getZeroVelocity();
                                    }
                                    if (bVar == null) {
                                        bVar = new b();
                                    }
                                    bVar.setAnimationSpec(vbhVarVectorize);
                                    bVar.setComplete(false);
                                    bVar.setValue(this.d.getFraction());
                                    bVar.getStart().set$animation_core_release(0, this.d.getFraction());
                                    bVar.setDurationNanos(this.d.getTotalDurationNanos$animation_core_release());
                                    bVar.setProgressNanos(0L);
                                    bVar.setInitialVelocity(zeroVelocity);
                                    if (vbhVarVectorize != null) {
                                        jRoundToLong = vbhVarVectorize.getDurationNanos(bVar.getStart(), obe.s.getTarget1(), zeroVelocity);
                                    } else {
                                        jRoundToLong = fq9.roundToLong(this.d.getTotalDurationNanos$animation_core_release() * (1.0d - ((double) this.d.getFraction())));
                                    }
                                    bVar.setAnimationSpecDuration(jRoundToLong);
                                    this.d.o = bVar;
                                } else {
                                    if (bVar != null) {
                                        animationSpec = bVar.getAnimationSpec();
                                    } else {
                                        animationSpec = null;
                                    }
                                    if (animationSpec != null) {
                                        long progressNanos5 = bVar.getProgressNanos();
                                        sy start5 = bVar.getStart();
                                        sy target5 = obe.s.getTarget1();
                                        initialVelocity = bVar.getInitialVelocity();
                                        if (initialVelocity == null) {
                                            initialVelocity = obe.s.getZeroVelocity();
                                        }
                                        zeroVelocity = (sy) animationSpec.getVelocityFromNanos(progressNanos5, start5, target5, initialVelocity);
                                    } else if (bVar != null) {
                                        zeroVelocity = obe.s.getZeroVelocity();
                                    } else {
                                        zeroVelocity = obe.s.getZeroVelocity();
                                    }
                                    if (bVar == null) {
                                        bVar = new b();
                                    }
                                    bVar.setAnimationSpec(vbhVarVectorize);
                                    bVar.setComplete(false);
                                    bVar.setValue(this.d.getFraction());
                                    bVar.getStart().set$animation_core_release(0, this.d.getFraction());
                                    bVar.setDurationNanos(this.d.getTotalDurationNanos$animation_core_release());
                                    bVar.setProgressNanos(0L);
                                    bVar.setInitialVelocity(zeroVelocity);
                                    if (vbhVarVectorize != null) {
                                        jRoundToLong = vbhVarVectorize.getDurationNanos(bVar.getStart(), obe.s.getTarget1(), zeroVelocity);
                                    } else {
                                        jRoundToLong = fq9.roundToLong(this.d.getTotalDurationNanos$animation_core_release() * (1.0d - ((double) this.d.getFraction())));
                                    }
                                    bVar.setAnimationSpecDuration(jRoundToLong);
                                    this.d.o = bVar;
                                }
                            }
                            obeVar3 = this.d;
                            this.a = null;
                            this.b = null;
                            this.c = 4;
                            if (obeVar3.runAnimations(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this.d.setCurrentState$animation_core_release(this.e);
                            obeVar4 = this.d;
                            this.c = 5;
                            if (obeVar4.waitForComposition(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this.d.setFraction(0.0f);
                        }
                    } else if (!t08.areEqual(this.d.getCurrentState(), this.e)) {
                        if (this.d.getFraction() < 1.0f) {
                            bVar = this.d.o;
                            dl5Var = this.m;
                            if (dl5Var != null) {
                                vbhVarVectorize = dl5Var.vectorize((wtg<Float, V>) ibh.getVectorConverter(ns5.a));
                            } else {
                                vbhVarVectorize = null;
                            }
                            if (bVar != null) {
                                if (bVar != null) {
                                    animationSpec = bVar.getAnimationSpec();
                                } else {
                                    animationSpec = null;
                                }
                                if (animationSpec != null) {
                                    long progressNanos6 = bVar.getProgressNanos();
                                    sy start6 = bVar.getStart();
                                    sy target6 = obe.s.getTarget1();
                                    initialVelocity = bVar.getInitialVelocity();
                                    if (initialVelocity == null) {
                                        initialVelocity = obe.s.getZeroVelocity();
                                    }
                                    zeroVelocity = (sy) animationSpec.getVelocityFromNanos(progressNanos6, start6, target6, initialVelocity);
                                } else if (bVar != null) {
                                    zeroVelocity = obe.s.getZeroVelocity();
                                } else {
                                    zeroVelocity = obe.s.getZeroVelocity();
                                }
                                if (bVar == null) {
                                    bVar = new b();
                                }
                                bVar.setAnimationSpec(vbhVarVectorize);
                                bVar.setComplete(false);
                                bVar.setValue(this.d.getFraction());
                                bVar.getStart().set$animation_core_release(0, this.d.getFraction());
                                bVar.setDurationNanos(this.d.getTotalDurationNanos$animation_core_release());
                                bVar.setProgressNanos(0L);
                                bVar.setInitialVelocity(zeroVelocity);
                                if (vbhVarVectorize != null) {
                                    jRoundToLong = vbhVarVectorize.getDurationNanos(bVar.getStart(), obe.s.getTarget1(), zeroVelocity);
                                } else {
                                    jRoundToLong = fq9.roundToLong(this.d.getTotalDurationNanos$animation_core_release() * (1.0d - ((double) this.d.getFraction())));
                                }
                                bVar.setAnimationSpecDuration(jRoundToLong);
                                this.d.o = bVar;
                            } else {
                                if (bVar != null) {
                                    animationSpec = bVar.getAnimationSpec();
                                } else {
                                    animationSpec = null;
                                }
                                if (animationSpec != null) {
                                    long progressNanos7 = bVar.getProgressNanos();
                                    sy start7 = bVar.getStart();
                                    sy target7 = obe.s.getTarget1();
                                    initialVelocity = bVar.getInitialVelocity();
                                    if (initialVelocity == null) {
                                        initialVelocity = obe.s.getZeroVelocity();
                                    }
                                    zeroVelocity = (sy) animationSpec.getVelocityFromNanos(progressNanos7, start7, target7, initialVelocity);
                                } else if (bVar != null) {
                                    zeroVelocity = obe.s.getZeroVelocity();
                                } else {
                                    zeroVelocity = obe.s.getZeroVelocity();
                                }
                                if (bVar == null) {
                                    bVar = new b();
                                }
                                bVar.setAnimationSpec(vbhVarVectorize);
                                bVar.setComplete(false);
                                bVar.setValue(this.d.getFraction());
                                bVar.getStart().set$animation_core_release(0, this.d.getFraction());
                                bVar.setDurationNanos(this.d.getTotalDurationNanos$animation_core_release());
                                bVar.setProgressNanos(0L);
                                bVar.setInitialVelocity(zeroVelocity);
                                if (vbhVarVectorize != null) {
                                    jRoundToLong = vbhVarVectorize.getDurationNanos(bVar.getStart(), obe.s.getTarget1(), zeroVelocity);
                                } else {
                                    jRoundToLong = fq9.roundToLong(this.d.getTotalDurationNanos$animation_core_release() * (1.0d - ((double) this.d.getFraction())));
                                }
                                bVar.setAnimationSpecDuration(jRoundToLong);
                                this.d.o = bVar;
                            }
                        }
                        obeVar3 = this.d;
                        this.a = null;
                        this.b = null;
                        this.c = 4;
                        if (obeVar3.runAnimations(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.d.setCurrentState$animation_core_release(this.e);
                        obeVar4 = this.d;
                        this.c = 5;
                        if (obeVar4.waitForComposition(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.d.setFraction(0.0f);
                    }
                    return u1h.a;
                } catch (Throwable th) {
                    iraVar.unlock(null);
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(hog<S> hogVar, obe<S> obeVar, S s, dl5<Float> dl5Var, uy2<? super d> uy2Var) {
            super(1, uy2Var);
            this.b = hogVar;
            this.c = obeVar;
            this.d = s;
            this.e = dl5Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@dza uy2<?> uy2Var) {
            return new d(this.b, this.c, this.d, this.e, uy2Var);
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
                a aVar = new a(this.c, this.d, this.b, this.e, null);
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
            this.b.onTransitionEnd$animation_core_release();
            return u1h.a;
        }
    }

    public static final class e extends ah8 implements gm6<Long, u1h> {
        public final /* synthetic */ obe<S> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(obe<S> obeVar) {
            super(1);
            this.a = obeVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Long l) {
            invoke(l.longValue());
            return u1h.a;
        }

        public final void invoke(long j) {
            this.a.m = j;
        }
    }

    public static final class f extends ah8 implements dm6<u1h> {
        public final /* synthetic */ obe<S> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(obe<S> obeVar) {
            super(0);
            this.a = obeVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            obe<S> obeVar = this.a;
            hog hogVar = obeVar.f;
            obeVar.setTotalDurationNanos$animation_core_release(hogVar != null ? hogVar.getTotalDurationNanos() : 0L);
        }
    }

    @si3(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", i = {0, 1}, l = {BuildConfig.VERSION_CODE, 371}, m = "runAnimations", n = {"this", "this"}, s = {"L$0", "L$0"})
    public static final class g extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public final /* synthetic */ obe<S> c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(obe<S> obeVar, uy2<? super g> uy2Var) {
            super(uy2Var);
            this.c = obeVar;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.c.runAnimations(this);
        }
    }

    @si3(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3", f = "Transition.kt", i = {}, l = {svg.g.o}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends yrf implements gm6<uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ S b;
        public final /* synthetic */ S c;
        public final /* synthetic */ obe<S> d;
        public final /* synthetic */ hog<S> e;
        public final /* synthetic */ float f;

        @si3(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1", f = "Transition.kt", i = {}, l = {529}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ S c;
            public final /* synthetic */ S d;
            public final /* synthetic */ obe<S> e;
            public final /* synthetic */ hog<S> f;
            public final /* synthetic */ float m;

            /* JADX INFO: renamed from: obe$h$a$a, reason: collision with other inner class name */
            @si3(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1$1", f = "Transition.kt", i = {}, l = {525}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0575a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ obe<S> b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0575a(obe<S> obeVar, uy2<? super C0575a> uy2Var) {
                    super(2, uy2Var);
                    this.b = obeVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new C0575a(this.b, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((C0575a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        obe<S> obeVar = this.b;
                        this.a = 1;
                        if (obeVar.runAnimations(this) == coroutine_suspended) {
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
            public a(S s, S s2, obe<S> obeVar, hog<S> hogVar, float f, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = s;
                this.d = s2;
                this.e = obeVar;
                this.f = hogVar;
                this.m = f;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.c, this.d, this.e, this.f, this.m, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    r13 r13Var = (r13) this.b;
                    if (t08.areEqual(this.c, this.d)) {
                        this.e.o = null;
                        if (t08.areEqual(this.e.getCurrentState(), this.c)) {
                            return u1h.a;
                        }
                    } else {
                        this.e.moveAnimationToInitialState();
                    }
                    if (!t08.areEqual(this.c, this.d)) {
                        this.f.updateTarget$animation_core_release(this.c);
                        this.f.setPlayTimeNanos(0L);
                        this.e.setTargetState$animation_core_release(this.c);
                        this.f.resetAnimationFraction$animation_core_release(this.m);
                    }
                    this.e.setFraction(this.m);
                    if (this.e.n.isNotEmpty()) {
                        of1.launch$default(r13Var, null, null, new C0575a(this.e, null), 3, null);
                    } else {
                        this.e.m = Long.MIN_VALUE;
                    }
                    obe<S> obeVar = this.e;
                    this.a = 1;
                    if (obeVar.waitForCompositionAfterTargetStateChange(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                this.e.seekToFraction();
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(S s, S s2, obe<S> obeVar, hog<S> hogVar, float f, uy2<? super h> uy2Var) {
            super(1, uy2Var);
            this.b = s;
            this.c = s2;
            this.d = obeVar;
            this.e = hogVar;
            this.f = f;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@dza uy2<?> uy2Var) {
            return new h(this.b, this.c, this.d, this.e, this.f, uy2Var);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@k1b uy2<? super u1h> uy2Var) {
            return ((h) create(uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                a aVar = new a(this.b, this.c, this.d, this.e, this.f, null);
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

    @si3(c = "androidx.compose.animation.core.SeekableTransitionState$snapTo$2", f = "Transition.kt", i = {}, l = {475}, m = "invokeSuspend", n = {}, s = {})
    public static final class i extends yrf implements gm6<uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ obe<S> b;
        public final /* synthetic */ S c;
        public final /* synthetic */ hog<S> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(obe<S> obeVar, S s, hog<S> hogVar, uy2<? super i> uy2Var) {
            super(1, uy2Var);
            this.b = obeVar;
            this.c = s;
            this.d = hogVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@dza uy2<?> uy2Var) {
            return new i(this.b, this.c, this.d, uy2Var);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@k1b uy2<? super u1h> uy2Var) {
            return ((i) create(uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            float f;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                this.b.endAllAnimations();
                this.b.m = Long.MIN_VALUE;
                this.b.setFraction(0.0f);
                S s = this.c;
                if (t08.areEqual(s, this.b.getCurrentState())) {
                    f = -4.0f;
                } else {
                    f = t08.areEqual(s, this.b.getTargetState()) ? -5.0f : -3.0f;
                }
                this.d.updateTarget$animation_core_release(this.c);
                this.d.setPlayTimeNanos(0L);
                this.b.setTargetState$animation_core_release(this.c);
                this.b.setFraction(0.0f);
                this.b.setCurrentState$animation_core_release(this.c);
                this.d.resetAnimationFraction$animation_core_release(f);
                if (f == -3.0f) {
                    obe<S> obeVar = this.b;
                    this.a = 1;
                    if (obeVar.waitForCompositionAfterTargetStateChange(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            this.d.onTransitionEnd$animation_core_release();
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", i = {0, 0, 1, 1}, l = {564, 2184}, m = "waitForComposition", n = {"this", "expectedState", "this", "expectedState"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class j extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ obe<S> d;
        public int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(obe<S> obeVar, uy2<? super j> uy2Var) {
            super(uy2Var);
            this.d = obeVar;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return this.d.waitForComposition(this);
        }
    }

    @si3(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", i = {0, 0, 1, 1}, l = {540, 2184}, m = "waitForCompositionAfterTargetStateChange", n = {"this", "expectedState", "this", "expectedState"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class k extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ obe<S> d;
        public int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(obe<S> obeVar, uy2<? super k> uy2Var) {
            super(uy2Var);
            this.d = obeVar;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return this.d.waitForCompositionAfterTargetStateChange(this);
        }
    }

    public obe(S s2) {
        super(null);
        this.c = o7f.mutableStateOf$default(s2, null, 2, null);
        this.d = o7f.mutableStateOf$default(s2, null, 2, null);
        this.e = s2;
        this.h = new f(this);
        this.i = vtc.mutableFloatStateOf(0.0f);
        this.k = ora.Mutex$default(false, 1, null);
        this.l = new gra();
        this.m = Long.MIN_VALUE;
        this.n = new ppa<>(0, 1, null);
        this.p = new e(this);
        this.r = new c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object animateOneFrame(uy2<? super u1h> uy2Var) {
        float durationScale = vrf.getDurationScale(uy2Var.getContext());
        if (durationScale <= 0.0f) {
            endAllAnimations();
            return u1h.a;
        }
        this.q = durationScale;
        Object objWithFrameNanos = gia.withFrameNanos(this.r, uy2Var);
        return objWithFrameNanos == w08.getCOROUTINE_SUSPENDED() ? objWithFrameNanos : u1h.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object animateTo$default(obe obeVar, Object obj, dl5 dl5Var, uy2 uy2Var, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = obeVar.getTargetState();
        }
        if ((i2 & 2) != 0) {
            dl5Var = null;
        }
        return obeVar.animateTo(obj, dl5Var, uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object doOneFrame(uy2<? super u1h> uy2Var) {
        if (this.m == Long.MIN_VALUE) {
            Object objWithFrameNanos = gia.withFrameNanos(this.p, uy2Var);
            return objWithFrameNanos == w08.getCOROUTINE_SUSPENDED() ? objWithFrameNanos : u1h.a;
        }
        Object objAnimateOneFrame = animateOneFrame(uy2Var);
        return objAnimateOneFrame == w08.getCOROUTINE_SUSPENDED() ? objAnimateOneFrame : u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endAllAnimations() {
        hog<S> hogVar = this.f;
        if (hogVar != null) {
            hogVar.clearInitialAnimations$animation_core_release();
        }
        this.n.clear();
        if (this.o != null) {
            this.o = null;
            setFraction(1.0f);
            seekToFraction();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void moveAnimationToInitialState() {
        hog<S> hogVar = this.f;
        if (hogVar == null) {
            return;
        }
        b bVar = this.o;
        if (bVar == null) {
            if (this.g <= 0 || getFraction() == 1.0f || t08.areEqual(getCurrentState(), getTargetState())) {
                bVar = null;
            } else {
                bVar = new b();
                bVar.setValue(getFraction());
                long j2 = this.g;
                bVar.setDurationNanos(j2);
                bVar.setAnimationSpecDuration(fq9.roundToLong(j2 * (1.0d - ((double) getFraction()))));
                bVar.getStart().set$animation_core_release(0, getFraction());
            }
        }
        if (bVar != null) {
            bVar.setDurationNanos(this.g);
            this.n.add(bVar);
            hogVar.setInitialAnimations$animation_core_release(bVar);
        }
        this.o = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recalculateAnimationValue(b bVar, long j2) {
        long progressNanos = bVar.getProgressNanos() + j2;
        bVar.setProgressNanos(progressNanos);
        long animationSpecDuration = bVar.getAnimationSpecDuration();
        if (progressNanos >= animationSpecDuration) {
            bVar.setValue(1.0f);
            return;
        }
        vbh<sy> animationSpec = bVar.getAnimationSpec();
        if (animationSpec == null) {
            bVar.setValue(ibh.lerp(bVar.getStart().get$animation_core_release(0), 1.0f, progressNanos / animationSpecDuration));
            return;
        }
        sy start = bVar.getStart();
        sy syVar = v;
        sy initialVelocity = bVar.getInitialVelocity();
        if (initialVelocity == null) {
            initialVelocity = u;
        }
        bVar.setValue(y6d.coerceIn(((sy) animationSpec.getValueFromNanos(progressNanos, start, syVar, initialVelocity)).get$animation_core_release(0), 0.0f, 1.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object runAnimations(uy2<? super u1h> uy2Var) {
        g gVar;
        obe obeVar;
        if (uy2Var instanceof g) {
            gVar = (g) uy2Var;
            int i2 = gVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.d = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, uy2Var);
            }
        } else {
            gVar = new g(this, uy2Var);
        }
        Object obj = gVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = gVar.d;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            if (this.n.isEmpty() && this.o == null) {
                return u1h.a;
            }
            if (vrf.getDurationScale(gVar.getContext()) == 0.0f) {
                endAllAnimations();
                this.m = Long.MIN_VALUE;
                return u1h.a;
            }
            if (this.m == Long.MIN_VALUE) {
                gm6<Long, u1h> gm6Var = this.p;
                gVar.a = this;
                gVar.d = 1;
                if (gia.withFrameNanos(gm6Var, gVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            obeVar = this;
        } else {
            if (i3 != 1 && i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obeVar = (obe) gVar.a;
            opd.throwOnFailure(obj);
        }
        do {
            if (!obeVar.n.isNotEmpty() && obeVar.o == null) {
                obeVar.m = Long.MIN_VALUE;
                return u1h.a;
            }
            gVar.a = obeVar;
            gVar.d = 2;
        } while (obeVar.animateOneFrame(gVar) != coroutine_suspended);
        return coroutine_suspended;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object seekTo$default(obe obeVar, float f2, Object obj, uy2 uy2Var, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            obj = obeVar.getTargetState();
        }
        return obeVar.seekTo(f2, obj, uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void seekToFraction() {
        hog<S> hogVar = this.f;
        if (hogVar == null) {
            return;
        }
        hogVar.seekAnimations$animation_core_release(fq9.roundToLong(((double) getFraction()) * hogVar.getTotalDurationNanos()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFraction(float f2) {
        this.i.setFloatValue(f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0092  */
    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object waitForComposition(uy2<? super u1h> uy2Var) {
        j jVar;
        Object targetState;
        obe obeVar;
        Object obj;
        obe obeVar2;
        if (uy2Var instanceof j) {
            jVar = (j) uy2Var;
            int i2 = jVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jVar.e = i2 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, uy2Var);
            }
        } else {
            jVar = new j(this, uy2Var);
        }
        Object obj2 = jVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = jVar.e;
        if (i3 != 0) {
            if (i3 == 1) {
                Object obj3 = jVar.b;
                obeVar = (obe) jVar.a;
                opd.throwOnFailure(obj2);
                targetState = obj3;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = jVar.b;
                obeVar2 = (obe) jVar.a;
                opd.throwOnFailure(obj2);
            }
            if (t08.areEqual(obj2, obj)) {
                return u1h.a;
            }
            obeVar2.m = Long.MIN_VALUE;
            throw new CancellationException("targetState while waiting for composition");
        }
        opd.throwOnFailure(obj2);
        targetState = getTargetState();
        ira iraVar = this.k;
        jVar.a = this;
        jVar.b = targetState;
        jVar.e = 1;
        if (ira.a.lock$default(iraVar, null, jVar, 1, null) == coroutine_suspended) {
            return coroutine_suspended;
        }
        obeVar = this;
        jVar.a = obeVar;
        jVar.b = targetState;
        jVar.e = 2;
        mo1 mo1Var = new mo1(v08.intercepted(jVar), 1);
        mo1Var.initCancellability();
        obeVar.setCompositionContinuation$animation_core_release(mo1Var);
        ira.a.unlock$default(obeVar.getCompositionContinuationMutex$animation_core_release(), null, 1, null);
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(jVar);
        }
        if (result == coroutine_suspended) {
            return coroutine_suspended;
        }
        obj = targetState;
        obj2 = result;
        obeVar2 = obeVar;
        if (t08.areEqual(obj2, obj)) {
            return u1h.a;
        }
        obeVar2.m = Long.MIN_VALUE;
        throw new CancellationException("targetState while waiting for composition");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x00a3, please report this as an issue */
    public final Object waitForCompositionAfterTargetStateChange(uy2<? super u1h> uy2Var) {
        k kVar;
        Object targetState;
        obe obeVar;
        Object obj;
        obe obeVar2;
        if (uy2Var instanceof k) {
            kVar = (k) uy2Var;
            int i2 = kVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kVar.e = i2 - Integer.MIN_VALUE;
            } else {
                kVar = new k(this, uy2Var);
            }
        } else {
            kVar = new k(this, uy2Var);
        }
        Object obj2 = kVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = kVar.e;
        if (i3 != 0) {
            if (i3 == 1) {
                Object obj3 = kVar.b;
                obeVar = (obe) kVar.a;
                opd.throwOnFailure(obj2);
                targetState = obj3;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = kVar.b;
                obeVar2 = (obe) kVar.a;
                opd.throwOnFailure(obj2);
            }
            if (!t08.areEqual(obj2, obj)) {
                obeVar2.m = Long.MIN_VALUE;
                throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
            }
            return u1h.a;
        }
        opd.throwOnFailure(obj2);
        targetState = getTargetState();
        ira iraVar = this.k;
        kVar.a = this;
        kVar.b = targetState;
        kVar.e = 1;
        if (ira.a.lock$default(iraVar, null, kVar, 1, null) == coroutine_suspended) {
            return coroutine_suspended;
        }
        obeVar = this;
        if (t08.areEqual(targetState, obeVar.e)) {
            ira.a.unlock$default(obeVar.k, null, 1, null);
        } else {
            kVar.a = obeVar;
            kVar.b = targetState;
            kVar.e = 2;
            mo1 mo1Var = new mo1(v08.intercepted(kVar), 1);
            mo1Var.initCancellability();
            obeVar.setCompositionContinuation$animation_core_release(mo1Var);
            ira.a.unlock$default(obeVar.getCompositionContinuationMutex$animation_core_release(), null, 1, null);
            Object result = mo1Var.getResult();
            if (result == w08.getCOROUTINE_SUSPENDED()) {
                zi3.probeCoroutineSuspended(kVar);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = targetState;
            obj2 = result;
            obeVar2 = obeVar;
            if (!t08.areEqual(obj2, obj)) {
                obeVar2.m = Long.MIN_VALUE;
                throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
            }
        }
        return u1h.a;
    }

    @k1b
    public final Object animateTo(S s2, @k1b dl5<Float> dl5Var, @dza uy2<? super u1h> uy2Var) {
        Object objMutate$default;
        hog<S> hogVar = this.f;
        return (hogVar != null && (objMutate$default = gra.mutate$default(this.l, null, new d(hogVar, this, s2, dl5Var, null), uy2Var, 1, null)) == w08.getCOROUTINE_SUSPENDED()) ? objMutate$default : u1h.a;
    }

    public final S getComposedTargetState$animation_core_release() {
        return this.e;
    }

    @k1b
    public final ko1<S> getCompositionContinuation$animation_core_release() {
        return this.j;
    }

    @dza
    public final ira getCompositionContinuationMutex$animation_core_release() {
        return this.k;
    }

    @Override // defpackage.wog
    public S getCurrentState() {
        return (S) this.d.getValue();
    }

    @it5(from = 0.0d, to = 1.0d)
    public final float getFraction() {
        return this.i.getFloatValue();
    }

    @Override // defpackage.wog
    public S getTargetState() {
        return (S) this.c.getValue();
    }

    public final long getTotalDurationNanos$animation_core_release() {
        return this.g;
    }

    public final void observeTotalDuration$animation_core_release() {
        oog.getSeekableStateObserver().observeReads(this, oog.b, this.h);
    }

    public final void onTotalDurationChanged$animation_core_release() {
        long j2 = this.g;
        observeTotalDuration$animation_core_release();
        long j3 = this.g;
        if (j2 != j3) {
            b bVar = this.o;
            if (bVar == null) {
                seekToFraction();
                return;
            }
            bVar.setDurationNanos(j3);
            if (bVar.getAnimationSpec() == null) {
                bVar.setAnimationSpecDuration(fq9.roundToLong((1.0d - ((double) bVar.getStart().get$animation_core_release(0))) * this.g));
            }
        }
    }

    @k1b
    public final Object seekTo(@it5(from = 0.0d, to = 1.0d) float f2, S s2, @dza uy2<? super u1h> uy2Var) {
        boolean z = false;
        if (0.0f <= f2 && f2 <= 1.0f) {
            z = true;
        }
        if (!z) {
            iqc.throwIllegalArgumentException("Expecting fraction between 0 and 1. Got " + f2);
        }
        hog<S> hogVar = this.f;
        if (hogVar == null) {
            return u1h.a;
        }
        Object objMutate$default = gra.mutate$default(this.l, null, new h(s2, getTargetState(), this, hogVar, f2, null), uy2Var, 1, null);
        return objMutate$default == w08.getCOROUTINE_SUSPENDED() ? objMutate$default : u1h.a;
    }

    public final void setComposedTargetState$animation_core_release(S s2) {
        this.e = s2;
    }

    public final void setCompositionContinuation$animation_core_release(@k1b ko1<? super S> ko1Var) {
        this.j = ko1Var;
    }

    @Override // defpackage.wog
    public void setCurrentState$animation_core_release(S s2) {
        this.d.setValue(s2);
    }

    @Override // defpackage.wog
    public void setTargetState$animation_core_release(S s2) {
        this.c.setValue(s2);
    }

    public final void setTotalDurationNanos$animation_core_release(long j2) {
        this.g = j2;
    }

    @k1b
    public final Object snapTo(S s2, @dza uy2<? super u1h> uy2Var) {
        Object objMutate$default;
        hog<S> hogVar = this.f;
        if (hogVar == null) {
            return u1h.a;
        }
        return (!(t08.areEqual(getCurrentState(), s2) && t08.areEqual(getTargetState(), s2)) && (objMutate$default = gra.mutate$default(this.l, null, new i(this, s2, hogVar, null), uy2Var, 1, null)) == w08.getCOROUTINE_SUSPENDED()) ? objMutate$default : u1h.a;
    }

    @Override // defpackage.wog
    public void transitionConfigured$animation_core_release(@dza hog<S> hogVar) {
        hog<S> hogVar2 = this.f;
        if (!(hogVar2 == null || t08.areEqual(hogVar, hogVar2))) {
            iqc.throwIllegalStateException("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.f + ", new instance: " + hogVar);
        }
        this.f = hogVar;
    }

    @Override // defpackage.wog
    public void transitionRemoved$animation_core_release() {
        this.f = null;
        oog.getSeekableStateObserver().clear(this);
    }
}
