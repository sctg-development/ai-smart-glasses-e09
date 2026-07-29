package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nAnimationState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationState.kt\nandroidx/compose/animation/core/AnimationScope\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,343:1\n81#2:344\n107#2,2:345\n81#2:347\n107#2,2:348\n*S KotlinDebug\n*F\n+ 1 AnimationState.kt\nandroidx/compose/animation/core/AnimationScope\n*L\n147#1:344\n147#1:345,2\n181#1:347\n181#1:348,2\n*E\n"})
public final class ly<T, V extends wy> {
    public static final int j = 8;

    @dza
    public final wtg<T, V> a;
    public final T b;
    public final long c;

    @dza
    public final dm6<u1h> d;

    @dza
    public final jqa e;

    @dza
    public V f;
    public long g;
    public long h = Long.MIN_VALUE;

    @dza
    public final jqa i;

    public ly(T t, @dza wtg<T, V> wtgVar, @dza V v, long j2, T t2, long j3, boolean z, @dza dm6<u1h> dm6Var) {
        this.a = wtgVar;
        this.b = t2;
        this.c = j3;
        this.d = dm6Var;
        this.e = o7f.mutableStateOf$default(t, null, 2, null);
        this.f = (V) xy.copy(v);
        this.g = j2;
        this.i = o7f.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
    }

    public final void cancelAnimation() {
        setRunning$animation_core_release(false);
        this.d.invoke();
    }

    public final long getFinishedTimeNanos() {
        return this.h;
    }

    public final long getLastFrameTimeNanos() {
        return this.g;
    }

    public final long getStartTimeNanos() {
        return this.c;
    }

    public final T getTargetValue() {
        return this.b;
    }

    @dza
    public final wtg<T, V> getTypeConverter() {
        return this.a;
    }

    public final T getValue() {
        return this.e.getValue();
    }

    public final T getVelocity() {
        return this.a.getConvertFromVector().invoke(this.f);
    }

    @dza
    public final V getVelocityVector() {
        return this.f;
    }

    public final boolean isRunning() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    public final void setFinishedTimeNanos$animation_core_release(long j2) {
        this.h = j2;
    }

    public final void setLastFrameTimeNanos$animation_core_release(long j2) {
        this.g = j2;
    }

    public final void setRunning$animation_core_release(boolean z) {
        this.i.setValue(Boolean.valueOf(z));
    }

    public final void setValue$animation_core_release(T t) {
        this.e.setValue(t);
    }

    public final void setVelocityVector$animation_core_release(@dza V v) {
        this.f = v;
    }

    @dza
    public final oy<T, V> toAnimationState() {
        return new oy<>(this.a, getValue(), this.f, this.g, this.h, isRunning());
    }
}
