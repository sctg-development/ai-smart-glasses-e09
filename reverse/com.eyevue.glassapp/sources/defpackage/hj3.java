package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 3)
public final class hj3<T, V extends wy> implements dy<T, V> {
    public static final int j = 0;

    @dza
    public final xbh<V> a;

    @dza
    public final wtg<T, V> b;
    public final T c;

    @dza
    public final V d;

    @dza
    public final V e;

    @dza
    public final V f;
    public final T g;
    public final long h;
    public final boolean i;

    public hj3(@dza xbh<V> xbhVar, @dza wtg<T, V> wtgVar, T t, @dza V v) {
        this.a = xbhVar;
        this.b = wtgVar;
        this.c = t;
        V vInvoke = getTypeConverter().getConvertToVector().invoke(t);
        this.d = vInvoke;
        this.e = (V) xy.copy(v);
        this.g = (T) getTypeConverter().getConvertFromVector().invoke(xbhVar.getTargetValue(vInvoke, v));
        this.h = xbhVar.getDurationNanos(vInvoke, v);
        V v2 = (V) xy.copy(xbhVar.getVelocityFromNanos(getDurationNanos(), vInvoke, v));
        this.f = v2;
        int size$animation_core_release = v2.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            V v3 = this.f;
            v3.set$animation_core_release(i, y6d.coerceIn(v3.get$animation_core_release(i), -this.a.getAbsVelocityThreshold(), this.a.getAbsVelocityThreshold()));
        }
    }

    @Override // defpackage.dy
    public long getDurationNanos() {
        return this.h;
    }

    public final T getInitialValue() {
        return this.c;
    }

    @dza
    public final V getInitialVelocityVector() {
        return this.e;
    }

    @Override // defpackage.dy
    public T getTargetValue() {
        return this.g;
    }

    @Override // defpackage.dy
    @dza
    public wtg<T, V> getTypeConverter() {
        return this.b;
    }

    @Override // defpackage.dy
    public T getValueFromNanos(long j2) {
        return !isFinishedFromNanos(j2) ? (T) getTypeConverter().getConvertFromVector().invoke(this.a.getValueFromNanos(j2, this.d, this.e)) : getTargetValue();
    }

    @Override // defpackage.dy
    @dza
    public V getVelocityVectorFromNanos(long j2) {
        return !isFinishedFromNanos(j2) ? (V) this.a.getVelocityFromNanos(j2, this.d, this.e) : this.f;
    }

    @Override // defpackage.dy
    public boolean isInfinite() {
        return this.i;
    }

    public hj3(@dza ij3<T> ij3Var, @dza wtg<T, V> wtgVar, T t, @dza V v) {
        this(ij3Var.vectorize(wtgVar), wtgVar, t, v);
    }

    public hj3(@dza ij3<T> ij3Var, @dza wtg<T, V> wtgVar, T t, T t2) {
        this(ij3Var.vectorize(wtgVar), wtgVar, t, wtgVar.getConvertToVector().invoke(t2));
    }
}
