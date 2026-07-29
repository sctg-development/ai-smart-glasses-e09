package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 4)
@p9f({"SMAP\nAnimationState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationState.kt\nandroidx/compose/animation/core/AnimationState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,343:1\n81#2:344\n107#2,2:345\n*S KotlinDebug\n*F\n+ 1 AnimationState.kt\nandroidx/compose/animation/core/AnimationState\n*L\n53#1:344\n53#1:345,2\n*E\n"})
public final class oy<T, V extends wy> implements bff<T> {
    public static final int m = 0;

    @dza
    public final wtg<T, V> a;

    @dza
    public final jqa b;

    @dza
    public V c;
    public long d;
    public long e;
    public boolean f;

    public oy(@dza wtg<T, V> wtgVar, T t, @k1b V v, long j, long j2, boolean z) {
        V v2;
        this.a = wtgVar;
        this.b = o7f.mutableStateOf$default(t, null, 2, null);
        this.c = (v == null || (v2 = (V) xy.copy(v)) == null) ? (V) py.createZeroVectorFrom(wtgVar, t) : v2;
        this.d = j;
        this.e = j2;
        this.f = z;
    }

    public final long getFinishedTimeNanos() {
        return this.e;
    }

    public final long getLastFrameTimeNanos() {
        return this.d;
    }

    @dza
    public final wtg<T, V> getTypeConverter() {
        return this.a;
    }

    @Override // defpackage.bff
    public T getValue() {
        return this.b.getValue();
    }

    public final T getVelocity() {
        return this.a.getConvertFromVector().invoke(this.c);
    }

    @dza
    public final V getVelocityVector() {
        return this.c;
    }

    public final boolean isRunning() {
        return this.f;
    }

    public final void setFinishedTimeNanos$animation_core_release(long j) {
        this.e = j;
    }

    public final void setLastFrameTimeNanos$animation_core_release(long j) {
        this.d = j;
    }

    public final void setRunning$animation_core_release(boolean z) {
        this.f = z;
    }

    public void setValue$animation_core_release(T t) {
        this.b.setValue(t);
    }

    public final void setVelocityVector$animation_core_release(@dza V v) {
        this.c = v;
    }

    @dza
    public String toString() {
        return "AnimationState(value=" + getValue() + ", velocity=" + getVelocity() + ", isRunning=" + this.f + ", lastFrameTimeNanos=" + this.d + ", finishedTimeNanos=" + this.e + ')';
    }

    public /* synthetic */ oy(wtg wtgVar, Object obj, wy wyVar, long j, long j2, boolean z, int i, oo3 oo3Var) {
        this(wtgVar, obj, (i & 4) != 0 ? null : wyVar, (i & 8) != 0 ? Long.MIN_VALUE : j, (i & 16) != 0 ? Long.MIN_VALUE : j2, (i & 32) != 0 ? false : z);
    }
}
