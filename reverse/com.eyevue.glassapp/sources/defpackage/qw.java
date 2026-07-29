package defpackage;

import defpackage.wy;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nAnimatable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animatable.kt\nandroidx/compose/animation/core/Animatable\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n*L\n1#1,507:1\n81#2:508\n107#2,2:509\n81#2:511\n107#2,2:512\n1#3:514\n54#4,7:515\n*S KotlinDebug\n*F\n+ 1 Animatable.kt\nandroidx/compose/animation/core/Animatable\n*L\n98#1:508\n98#1:509,2\n105#1:511\n105#1:512,2\n179#1:515,7\n*E\n"})
public final class qw<T, V extends wy> {
    public static final int o = 8;

    @dza
    public final wtg<T, V> a;

    @k1b
    public final T b;

    @dza
    public final String c;

    @dza
    public final oy<T, V> d;

    @dza
    public final jqa e;

    @dza
    public final jqa f;

    @k1b
    public T g;

    @k1b
    public T h;

    @dza
    public final gra i;

    @dza
    public final pcf<T> j;

    @dza
    public final V k;

    @dza
    public final V l;

    @dza
    public V m;

    @dza
    public V n;

    @si3(c = "androidx.compose.animation.core.Animatable$runAnimation$2", f = "Animatable.kt", i = {0, 0}, l = {312}, m = "invokeSuspend", n = {"endState", "clampingNeeded"}, s = {"L$0", "L$1"})
    public static final class a extends yrf implements gm6<uy2<? super ky<T, V>>, Object> {
        public final /* synthetic */ gm6<qw<T, V>, u1h> C;
        public Object a;
        public Object b;
        public int c;
        public final /* synthetic */ qw<T, V> d;
        public final /* synthetic */ T e;
        public final /* synthetic */ dy<T, V> f;
        public final /* synthetic */ long m;

        /* JADX INFO: renamed from: qw$a$a, reason: collision with other inner class name */
        public static final class C0622a extends ah8 implements gm6<ly<T, V>, u1h> {
            public final /* synthetic */ qw<T, V> a;
            public final /* synthetic */ oy<T, V> b;
            public final /* synthetic */ gm6<qw<T, V>, u1h> c;
            public final /* synthetic */ gdd.a d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0622a(qw<T, V> qwVar, oy<T, V> oyVar, gm6<? super qw<T, V>, u1h> gm6Var, gdd.a aVar) {
                super(1);
                this.a = qwVar;
                this.b = oyVar;
                this.c = gm6Var;
                this.d = aVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(Object obj) {
                invoke((ly) obj);
                return u1h.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(@dza ly<T, V> lyVar) {
                vrf.updateState(lyVar, this.a.getInternalState$animation_core_release());
                Object objClampToBounds = this.a.clampToBounds(lyVar.getValue());
                if (t08.areEqual(objClampToBounds, lyVar.getValue())) {
                    gm6<qw<T, V>, u1h> gm6Var = this.c;
                    if (gm6Var != null) {
                        gm6Var.invoke(this.a);
                        return;
                    }
                    return;
                }
                this.a.getInternalState$animation_core_release().setValue$animation_core_release(objClampToBounds);
                this.b.setValue$animation_core_release((T) objClampToBounds);
                gm6<qw<T, V>, u1h> gm6Var2 = this.c;
                if (gm6Var2 != null) {
                    gm6Var2.invoke(this.a);
                }
                lyVar.cancelAnimation();
                this.d.a = true;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(qw<T, V> qwVar, T t, dy<T, V> dyVar, long j, gm6<? super qw<T, V>, u1h> gm6Var, uy2<? super a> uy2Var) {
            super(1, uy2Var);
            this.d = qwVar;
            this.e = t;
            this.f = dyVar;
            this.m = j;
            this.C = gm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@dza uy2<?> uy2Var) {
            return new a(this.d, this.e, this.f, this.m, this.C, uy2Var);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@k1b uy2<? super ky<T, V>> uy2Var) {
            return ((a) create(uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            oy oyVar;
            gdd.a aVar;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.c;
            try {
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    this.d.getInternalState$animation_core_release().setVelocityVector$animation_core_release(this.d.getTypeConverter().getConvertToVector().invoke(this.e));
                    this.d.setTargetValue(this.f.getTargetValue());
                    this.d.setRunning(true);
                    oy oyVarCopy$default = py.copy$default((oy) this.d.getInternalState$animation_core_release(), (Object) null, (wy) null, 0L, Long.MIN_VALUE, false, 23, (Object) null);
                    gdd.a aVar2 = new gdd.a();
                    dy<T, V> dyVar = this.f;
                    long j = this.m;
                    C0622a c0622a = new C0622a(this.d, oyVarCopy$default, this.C, aVar2);
                    this.a = oyVarCopy$default;
                    this.b = aVar2;
                    this.c = 1;
                    if (vrf.animate(oyVarCopy$default, dyVar, j, c0622a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    oyVar = oyVarCopy$default;
                    aVar = aVar2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar = (gdd.a) this.b;
                    oyVar = (oy) this.a;
                    opd.throwOnFailure(obj);
                }
                fy fyVar = aVar.a ? fy.BoundReached : fy.Finished;
                this.d.endAnimation();
                return new ky(oyVar, fyVar);
            } catch (CancellationException e) {
                this.d.endAnimation();
                throw e;
            }
        }
    }

    @si3(c = "androidx.compose.animation.core.Animatable$snapTo$2", f = "Animatable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements gm6<uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ qw<T, V> b;
        public final /* synthetic */ T c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(qw<T, V> qwVar, T t, uy2<? super b> uy2Var) {
            super(1, uy2Var);
            this.b = qwVar;
            this.c = t;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@dza uy2<?> uy2Var) {
            return new b(this.b, this.c, uy2Var);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@k1b uy2<? super u1h> uy2Var) {
            return ((b) create(uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            this.b.endAnimation();
            Object objClampToBounds = this.b.clampToBounds(this.c);
            this.b.getInternalState$animation_core_release().setValue$animation_core_release(objClampToBounds);
            this.b.setTargetValue(objClampToBounds);
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.animation.core.Animatable$stop$2", f = "Animatable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements gm6<uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ qw<T, V> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(qw<T, V> qwVar, uy2<? super c> uy2Var) {
            super(1, uy2Var);
            this.b = qwVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@dza uy2<?> uy2Var) {
            return new c(this.b, uy2Var);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@k1b uy2<? super u1h> uy2Var) {
            return ((c) create(uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            this.b.endAnimation();
            return u1h.a;
        }
    }

    public qw(T t, @dza wtg<T, V> wtgVar, @k1b T t2, @dza String str) {
        this.a = wtgVar;
        this.b = t2;
        this.c = str;
        this.d = new oy<>(wtgVar, t, null, 0L, 0L, false, 60, null);
        this.e = o7f.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.f = o7f.mutableStateOf$default(t, null, 2, null);
        this.i = new gra();
        this.j = new pcf<>(0.0f, 0.0f, t2, 3, null);
        wy velocityVector = getVelocityVector();
        V v = velocityVector instanceof sy ? xw.e : velocityVector instanceof ty ? xw.f : velocityVector instanceof uy ? xw.g : xw.h;
        t08.checkNotNull(v, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.k = v;
        wy velocityVector2 = getVelocityVector();
        V v2 = velocityVector2 instanceof sy ? xw.a : velocityVector2 instanceof ty ? xw.b : velocityVector2 instanceof uy ? xw.c : xw.d;
        t08.checkNotNull(v2, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.l = v2;
        this.m = v;
        this.n = v2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object animateDecay$default(qw qwVar, Object obj, ij3 ij3Var, gm6 gm6Var, uy2 uy2Var, int i, Object obj2) {
        if ((i & 4) != 0) {
            gm6Var = null;
        }
        return qwVar.animateDecay(obj, ij3Var, gm6Var, uy2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object animateTo$default(qw qwVar, Object obj, my myVar, Object obj2, gm6 gm6Var, uy2 uy2Var, int i, Object obj3) {
        if ((i & 2) != 0) {
            myVar = qwVar.j;
        }
        my myVar2 = myVar;
        if ((i & 4) != 0) {
            obj2 = qwVar.getVelocity();
        }
        Object obj4 = obj2;
        if ((i & 8) != 0) {
            gm6Var = null;
        }
        return qwVar.animateTo(obj, myVar2, obj4, gm6Var, uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T clampToBounds(T t) {
        if (t08.areEqual(this.m, this.k) && t08.areEqual(this.n, this.l)) {
            return t;
        }
        V vInvoke = this.a.getConvertToVector().invoke(t);
        int size$animation_core_release = vInvoke.getSize$animation_core_release();
        boolean z = false;
        for (int i = 0; i < size$animation_core_release; i++) {
            if (vInvoke.get$animation_core_release(i) < this.m.get$animation_core_release(i) || vInvoke.get$animation_core_release(i) > this.n.get$animation_core_release(i)) {
                vInvoke.set$animation_core_release(i, y6d.coerceIn(vInvoke.get$animation_core_release(i), this.m.get$animation_core_release(i), this.n.get$animation_core_release(i)));
                z = true;
            }
        }
        return z ? this.a.getConvertFromVector().invoke(vInvoke) : t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endAnimation() {
        oy<T, V> oyVar = this.d;
        oyVar.getVelocityVector().reset$animation_core_release();
        oyVar.setLastFrameTimeNanos$animation_core_release(Long.MIN_VALUE);
        setRunning(false);
    }

    private static /* synthetic */ void getNegativeInfinityBounds$annotations() {
    }

    private static /* synthetic */ void getPositiveInfinityBounds$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object runAnimation(dy<T, V> dyVar, T t, gm6<? super qw<T, V>, u1h> gm6Var, uy2<? super ky<T, V>> uy2Var) {
        return gra.mutate$default(this.i, null, new a(this, t, dyVar, this.d.getLastFrameTimeNanos(), gm6Var, null), uy2Var, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRunning(boolean z) {
        this.e.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTargetValue(T t) {
        this.f.setValue(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateBounds$default(qw qwVar, Object obj, Object obj2, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = qwVar.g;
        }
        if ((i & 2) != 0) {
            obj2 = qwVar.h;
        }
        qwVar.updateBounds(obj, obj2);
    }

    @k1b
    public final Object animateDecay(T t, @dza ij3<T> ij3Var, @k1b gm6<? super qw<T, V>, u1h> gm6Var, @dza uy2<? super ky<T, V>> uy2Var) {
        return runAnimation(new hj3((ij3) ij3Var, (wtg) this.a, (Object) getValue(), (wy) this.a.getConvertToVector().invoke(t)), t, gm6Var, uy2Var);
    }

    @k1b
    public final Object animateTo(T t, @dza my<T> myVar, T t2, @k1b gm6<? super qw<T, V>, u1h> gm6Var, @dza uy2<? super ky<T, V>> uy2Var) {
        return runAnimation(hy.TargetBasedAnimation(myVar, this.a, getValue(), t, t2), t2, gm6Var, uy2Var);
    }

    @dza
    public final bff<T> asState() {
        return this.d;
    }

    @dza
    public final pcf<T> getDefaultSpringSpec$animation_core_release() {
        return this.j;
    }

    @dza
    public final oy<T, V> getInternalState$animation_core_release() {
        return this.d;
    }

    @dza
    public final String getLabel() {
        return this.c;
    }

    @k1b
    public final T getLowerBound() {
        return this.g;
    }

    public final T getTargetValue() {
        return this.f.getValue();
    }

    @dza
    public final wtg<T, V> getTypeConverter() {
        return this.a;
    }

    @k1b
    public final T getUpperBound() {
        return this.h;
    }

    public final T getValue() {
        return this.d.getValue();
    }

    public final T getVelocity() {
        return (T) this.a.getConvertFromVector().invoke(getVelocityVector());
    }

    @dza
    public final V getVelocityVector() {
        return (V) this.d.getVelocityVector();
    }

    public final boolean isRunning() {
        return ((Boolean) this.e.getValue()).booleanValue();
    }

    @k1b
    public final Object snapTo(T t, @dza uy2<? super u1h> uy2Var) {
        Object objMutate$default = gra.mutate$default(this.i, null, new b(this, t, null), uy2Var, 1, null);
        return objMutate$default == w08.getCOROUTINE_SUSPENDED() ? objMutate$default : u1h.a;
    }

    @k1b
    public final Object stop(@dza uy2<? super u1h> uy2Var) {
        Object objMutate$default = gra.mutate$default(this.i, null, new c(this, null), uy2Var, 1, null);
        return objMutate$default == w08.getCOROUTINE_SUSPENDED() ? objMutate$default : u1h.a;
    }

    public final void updateBounds(@k1b T t, @k1b T t2) {
        V vInvoke;
        V vInvoke2;
        if (t == null || (vInvoke = this.a.getConvertToVector().invoke(t)) == null) {
            vInvoke = this.k;
        }
        if (t2 == null || (vInvoke2 = this.a.getConvertToVector().invoke(t2)) == null) {
            vInvoke2 = this.l;
        }
        int size$animation_core_release = vInvoke.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            if (!(vInvoke.get$animation_core_release(i) <= vInvoke2.get$animation_core_release(i))) {
                iqc.throwIllegalStateException("Lower bound must be no greater than upper bound on *all* dimensions. The provided lower bound: " + vInvoke + " is greater than upper bound " + vInvoke2 + " on index " + i);
            }
        }
        this.m = vInvoke;
        this.n = vInvoke2;
        this.h = t2;
        this.g = t;
        if (isRunning()) {
            return;
        }
        T tClampToBounds = clampToBounds(getValue());
        if (t08.areEqual(tClampToBounds, getValue())) {
            return;
        }
        this.d.setValue$animation_core_release(tClampToBounds);
    }

    public /* synthetic */ qw(Object obj, wtg wtgVar, Object obj2, String str, int i, oo3 oo3Var) {
        this(obj, wtgVar, (i & 4) != 0 ? null : obj2, (i & 8) != 0 ? "Animatable" : str);
    }

    public /* synthetic */ qw(Object obj, wtg wtgVar, Object obj2, int i, oo3 oo3Var) {
        this(obj, wtgVar, (i & 4) != 0 ? null : obj2);
    }

    @qz3(level = uz3.HIDDEN, message = "Maintained for binary compatibility", replaceWith = @bkd(expression = "Animatable(initialValue, typeConverter, visibilityThreshold, \"Animatable\")", imports = {}))
    public /* synthetic */ qw(Object obj, wtg wtgVar, Object obj2) {
        this(obj, wtgVar, obj2, "Animatable");
    }
}
