package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
public final class bch<V extends wy> implements xbh<V> {

    @dza
    public final os5 a;
    public V b;
    public V c;
    public V d;
    public final float e;

    public bch(@dza os5 os5Var) {
        this.a = os5Var;
        this.e = os5Var.getAbsVelocityThreshold();
    }

    @Override // defpackage.xbh
    public float getAbsVelocityThreshold() {
        return this.e;
    }

    @Override // defpackage.xbh
    public long getDurationNanos(@dza V v, @dza V v2) {
        if (this.c == null) {
            this.c = (V) xy.newInstance(v);
        }
        V v3 = this.c;
        if (v3 == null) {
            t08.throwUninitializedPropertyAccessException("velocityVector");
            v3 = null;
        }
        int size$animation_core_release = v3.getSize$animation_core_release();
        long jMax = 0;
        for (int i = 0; i < size$animation_core_release; i++) {
            jMax = Math.max(jMax, this.a.getDurationNanos(v.get$animation_core_release(i), v2.get$animation_core_release(i)));
        }
        return jMax;
    }

    @dza
    public final os5 getFloatDecaySpec() {
        return this.a;
    }

    @Override // defpackage.xbh
    @dza
    public V getTargetValue(@dza V v, @dza V v2) {
        if (this.d == null) {
            this.d = (V) xy.newInstance(v);
        }
        V v3 = this.d;
        if (v3 == null) {
            t08.throwUninitializedPropertyAccessException("targetVector");
            v3 = null;
        }
        int size$animation_core_release = v3.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            V v4 = this.d;
            if (v4 == null) {
                t08.throwUninitializedPropertyAccessException("targetVector");
                v4 = null;
            }
            v4.set$animation_core_release(i, this.a.getTargetValue(v.get$animation_core_release(i), v2.get$animation_core_release(i)));
        }
        V v5 = this.d;
        if (v5 != null) {
            return v5;
        }
        t08.throwUninitializedPropertyAccessException("targetVector");
        return null;
    }

    @Override // defpackage.xbh
    @dza
    public V getValueFromNanos(long j, @dza V v, @dza V v2) {
        if (this.b == null) {
            this.b = (V) xy.newInstance(v);
        }
        V v3 = this.b;
        if (v3 == null) {
            t08.throwUninitializedPropertyAccessException("valueVector");
            v3 = null;
        }
        int size$animation_core_release = v3.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            V v4 = this.b;
            if (v4 == null) {
                t08.throwUninitializedPropertyAccessException("valueVector");
                v4 = null;
            }
            v4.set$animation_core_release(i, this.a.getValueFromNanos(j, v.get$animation_core_release(i), v2.get$animation_core_release(i)));
        }
        V v5 = this.b;
        if (v5 != null) {
            return v5;
        }
        t08.throwUninitializedPropertyAccessException("valueVector");
        return null;
    }

    @Override // defpackage.xbh
    @dza
    public V getVelocityFromNanos(long j, @dza V v, @dza V v2) {
        if (this.c == null) {
            this.c = (V) xy.newInstance(v);
        }
        V v3 = this.c;
        if (v3 == null) {
            t08.throwUninitializedPropertyAccessException("velocityVector");
            v3 = null;
        }
        int size$animation_core_release = v3.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            V v4 = this.c;
            if (v4 == null) {
                t08.throwUninitializedPropertyAccessException("velocityVector");
                v4 = null;
            }
            v4.set$animation_core_release(i, this.a.getVelocityFromNanos(j, v.get$animation_core_release(i), v2.get$animation_core_release(i)));
        }
        V v5 = this.c;
        if (v5 != null) {
            return v5;
        }
        t08.throwUninitializedPropertyAccessException("velocityVector");
        return null;
    }
}
