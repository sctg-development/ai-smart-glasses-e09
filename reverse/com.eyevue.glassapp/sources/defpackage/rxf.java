package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animation.kt\nandroidx/compose/animation/core/TargetBasedAnimation\n+ 2 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,490:1\n54#2,7:491\n1#3:498\n*S KotlinDebug\n*F\n+ 1 Animation.kt\nandroidx/compose/animation/core/TargetBasedAnimation\n*L\n270#1:491,7\n*E\n"})
public final class rxf<T, V extends wy> implements dy<T, V> {
    public static final int j = 8;

    @dza
    public final vbh<V> a;

    @dza
    public final wtg<T, V> b;
    public T c;
    public T d;

    @dza
    public V e;

    @dza
    public V f;

    @dza
    public final V g;
    public long h;

    @k1b
    public V i;

    public rxf(@dza vbh<V> vbhVar, @dza wtg<T, V> wtgVar, T t, T t2, @k1b V v) {
        V v2;
        this.a = vbhVar;
        this.b = wtgVar;
        this.c = t2;
        this.d = t;
        this.e = getTypeConverter().getConvertToVector().invoke(t);
        this.f = getTypeConverter().getConvertToVector().invoke(t2);
        this.g = (v == null || (v2 = (V) xy.copy(v)) == null) ? (V) xy.newInstance(getTypeConverter().getConvertToVector().invoke(t)) : v2;
        this.h = -1L;
    }

    private final V getEndVelocity() {
        V v = this.i;
        if (v != null) {
            return v;
        }
        V v2 = (V) this.a.getEndVelocity(this.e, this.f, this.g);
        this.i = v2;
        return v2;
    }

    @dza
    public final vbh<V> getAnimationSpec$animation_core_release() {
        return this.a;
    }

    @Override // defpackage.dy
    public long getDurationNanos() {
        if (this.h < 0) {
            this.h = this.a.getDurationNanos(this.e, this.f, this.g);
        }
        return this.h;
    }

    public final T getInitialValue() {
        return this.d;
    }

    public final T getMutableInitialValue$animation_core_release() {
        return this.d;
    }

    public final T getMutableTargetValue$animation_core_release() {
        return this.c;
    }

    @Override // defpackage.dy
    public T getTargetValue() {
        return this.c;
    }

    @Override // defpackage.dy
    @dza
    public wtg<T, V> getTypeConverter() {
        return this.b;
    }

    @Override // defpackage.dy
    public T getValueFromNanos(long j2) {
        if (isFinishedFromNanos(j2)) {
            return getTargetValue();
        }
        wy valueFromNanos = this.a.getValueFromNanos(j2, this.e, this.f, this.g);
        int size$animation_core_release = valueFromNanos.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            if (Float.isNaN(valueFromNanos.get$animation_core_release(i))) {
                iqc.throwIllegalStateException("AnimationVector cannot contain a NaN. " + valueFromNanos + ". Animation: " + this + ", playTimeNanos: " + j2);
            }
        }
        return (T) getTypeConverter().getConvertFromVector().invoke(valueFromNanos);
    }

    @Override // defpackage.dy
    @dza
    public V getVelocityVectorFromNanos(long j2) {
        return !isFinishedFromNanos(j2) ? (V) this.a.getVelocityFromNanos(j2, this.e, this.f, this.g) : (V) getEndVelocity();
    }

    @Override // defpackage.dy
    public boolean isInfinite() {
        return this.a.isInfinite();
    }

    public final void setMutableInitialValue$animation_core_release(T t) {
        if (t08.areEqual(t, this.d)) {
            return;
        }
        this.d = t;
        this.e = getTypeConverter().getConvertToVector().invoke(t);
        this.i = null;
        this.h = -1L;
    }

    public final void setMutableTargetValue$animation_core_release(T t) {
        if (t08.areEqual(this.c, t)) {
            return;
        }
        this.c = t;
        this.f = getTypeConverter().getConvertToVector().invoke(t);
        this.i = null;
        this.h = -1L;
    }

    @dza
    public String toString() {
        return "TargetBasedAnimation: " + getInitialValue() + " -> " + getTargetValue() + ",initial velocity: " + this.g + ", duration: " + hy.getDurationMillis(this) + " ms,animationSpec: " + this.a;
    }

    public /* synthetic */ rxf(vbh vbhVar, wtg wtgVar, Object obj, Object obj2, wy wyVar, int i, oo3 oo3Var) {
        this((vbh<wy>) vbhVar, (wtg<Object, wy>) wtgVar, obj, obj2, (i & 16) != 0 ? null : wyVar);
    }

    public /* synthetic */ rxf(my myVar, wtg wtgVar, Object obj, Object obj2, wy wyVar, int i, oo3 oo3Var) {
        this((my<Object>) myVar, (wtg<Object, wy>) wtgVar, obj, obj2, (i & 16) != 0 ? null : wyVar);
    }

    public rxf(@dza my<T> myVar, @dza wtg<T, V> wtgVar, T t, T t2, @k1b V v) {
        this(myVar.vectorize(wtgVar), wtgVar, t, t2, v);
    }
}
