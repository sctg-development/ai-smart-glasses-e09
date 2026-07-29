package defpackage;

import androidx.lifecycle.x;
import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nVectorizedMonoSplineKeyframesSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorizedMonoSplineKeyframesSpec.kt\nandroidx/compose/animation/core/VectorizedMonoSplineKeyframesSpec\n+ 2 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,203:1\n70#2:204\n*S KotlinDebug\n*F\n+ 1 VectorizedMonoSplineKeyframesSpec.kt\nandroidx/compose/animation/core/VectorizedMonoSplineKeyframesSpec\n*L\n174#1:204\n*E\n"})
@ddf(parameters = 0)
@f55
public final class fch<V extends wy> implements ybh<V> {
    public static final int m = 8;

    @dza
    public final wt7 a;

    @dza
    public final eu7<zvb<V, en4>> b;
    public final int c;
    public final int d;
    public final float e;
    public V f;
    public V g;
    public float[] h;
    public bia i;
    public float[][] j;

    @k1b
    public V k;

    @k1b
    public V l;

    public fch(@dza wt7 wt7Var, @dza eu7<zvb<V, en4>> eu7Var, int i, int i2, float f) {
        this.a = wt7Var;
        this.b = eu7Var;
        this.c = i;
        this.d = i2;
        this.e = f;
    }

    private final int findEntryForTimeMillis(int i) {
        int iBinarySearch$default = xt7.binarySearch$default(this.a, i, 0, 0, 6, null);
        return iBinarySearch$default < -1 ? -(iBinarySearch$default + 2) : iBinarySearch$default;
    }

    private final float getEasedTimeFromIndex(int i, int i2) {
        float f;
        wt7 wt7Var = this.a;
        if (i >= wt7Var.b - 1) {
            f = i2;
        } else {
            int i3 = wt7Var.get(i);
            int i4 = this.a.get(i + 1);
            if (i2 != i3) {
                float f2 = i4 - i3;
                return ((f2 * getEasing(i).transform((i2 - i3) / f2)) + i3) / 1000;
            }
            f = i3;
        }
        return f / 1000;
    }

    private final en4 getEasing(int i) {
        en4 second;
        zvb<V, en4> zvbVar = this.b.get(this.a.get(i));
        return (zvbVar == null || (second = zvbVar.getSecond()) == null) ? nn4.getLinearEasing() : second;
    }

    private final void init(V v, V v2, V v3) {
        float[] fArr;
        float[] fArr2;
        if (this.f == null) {
            this.f = (V) xy.newInstance(v);
            this.g = (V) xy.newInstance(v3);
            int size = this.a.getSize();
            float[] fArr3 = new float[size];
            for (int i = 0; i < size; i++) {
                fArr3[i] = this.a.get(i) / 1000;
            }
            this.h = fArr3;
        }
        if (this.i != null && t08.areEqual(this.k, v) && t08.areEqual(this.l, v2)) {
            return;
        }
        boolean zAreEqual = t08.areEqual(this.k, v);
        boolean zAreEqual2 = t08.areEqual(this.l, v2);
        this.k = v;
        this.l = v2;
        int size$animation_core_release = v.getSize$animation_core_release();
        float[][] fArr4 = null;
        if (this.j == null) {
            int size2 = this.a.getSize();
            float[][] fArr5 = new float[size2][];
            for (int i2 = 0; i2 < size2; i2++) {
                int i3 = this.a.get(i2);
                if (i3 != 0) {
                    if (i3 != getDurationMillis()) {
                        fArr = new float[size$animation_core_release];
                        zvb<V, en4> zvbVar = this.b.get(i3);
                        t08.checkNotNull(zvbVar);
                        V first = zvbVar.getFirst();
                        for (int i4 = 0; i4 < size$animation_core_release; i4++) {
                            fArr[i4] = first.get$animation_core_release(i4);
                        }
                    } else if (this.b.contains(i3)) {
                        fArr = new float[size$animation_core_release];
                        zvb<V, en4> zvbVar2 = this.b.get(i3);
                        t08.checkNotNull(zvbVar2);
                        V first2 = zvbVar2.getFirst();
                        for (int i5 = 0; i5 < size$animation_core_release; i5++) {
                            fArr[i5] = first2.get$animation_core_release(i5);
                        }
                    } else {
                        fArr2 = new float[size$animation_core_release];
                        for (int i6 = 0; i6 < size$animation_core_release; i6++) {
                            fArr2[i6] = v2.get$animation_core_release(i6);
                        }
                    }
                    fArr2 = fArr;
                } else if (this.b.contains(i3)) {
                    fArr = new float[size$animation_core_release];
                    zvb<V, en4> zvbVar3 = this.b.get(i3);
                    t08.checkNotNull(zvbVar3);
                    V first3 = zvbVar3.getFirst();
                    for (int i7 = 0; i7 < size$animation_core_release; i7++) {
                        fArr[i7] = first3.get$animation_core_release(i7);
                    }
                    fArr2 = fArr;
                } else {
                    fArr2 = new float[size$animation_core_release];
                    for (int i8 = 0; i8 < size$animation_core_release; i8++) {
                        fArr2[i8] = v.get$animation_core_release(i8);
                    }
                }
                fArr5[i2] = fArr2;
            }
            this.j = fArr5;
        } else {
            if (!zAreEqual && !this.b.contains(0)) {
                float[][] fArr6 = this.j;
                if (fArr6 == null) {
                    t08.throwUninitializedPropertyAccessException(x.g);
                    fArr6 = null;
                }
                int iBinarySearch$default = xt7.binarySearch$default(this.a, 0, 0, 0, 6, null);
                float[] fArr7 = new float[size$animation_core_release];
                for (int i9 = 0; i9 < size$animation_core_release; i9++) {
                    fArr7[i9] = v.get$animation_core_release(i9);
                }
                fArr6[iBinarySearch$default] = fArr7;
            }
            if (!zAreEqual2 && !this.b.contains(getDurationMillis())) {
                float[][] fArr8 = this.j;
                if (fArr8 == null) {
                    t08.throwUninitializedPropertyAccessException(x.g);
                    fArr8 = null;
                }
                int iBinarySearch$default2 = xt7.binarySearch$default(this.a, getDurationMillis(), 0, 0, 6, null);
                float[] fArr9 = new float[size$animation_core_release];
                for (int i10 = 0; i10 < size$animation_core_release; i10++) {
                    fArr9[i10] = v2.get$animation_core_release(i10);
                }
                fArr8[iBinarySearch$default2] = fArr9;
            }
        }
        float[] fArr10 = this.h;
        if (fArr10 == null) {
            t08.throwUninitializedPropertyAccessException(o8e.i);
            fArr10 = null;
        }
        float[][] fArr11 = this.j;
        if (fArr11 == null) {
            t08.throwUninitializedPropertyAccessException(x.g);
        } else {
            fArr4 = fArr11;
        }
        this.i = new bia(fArr10, fArr4, this.e);
    }

    @Override // defpackage.ybh
    public int getDelayMillis() {
        return this.d;
    }

    @Override // defpackage.ybh
    public int getDurationMillis() {
        return this.c;
    }

    @Override // defpackage.vbh
    @dza
    public V getValueFromNanos(long j, @dza V v, @dza V v2, @dza V v3) {
        int iClampPlayTime = (int) wbh.clampPlayTime(this, j / 1000000);
        if (this.b.containsKey(iClampPlayTime)) {
            zvb<V, en4> zvbVar = this.b.get(iClampPlayTime);
            t08.checkNotNull(zvbVar);
            return zvbVar.getFirst();
        }
        if (iClampPlayTime >= getDurationMillis()) {
            return v2;
        }
        if (iClampPlayTime <= 0) {
            return v;
        }
        init(v, v2, v3);
        int iFindEntryForTimeMillis = findEntryForTimeMillis(iClampPlayTime);
        bia biaVar = this.i;
        if (biaVar == null) {
            t08.throwUninitializedPropertyAccessException("monoSpline");
            biaVar = null;
        }
        float easedTimeFromIndex = getEasedTimeFromIndex(iFindEntryForTimeMillis, iClampPlayTime);
        V v4 = this.f;
        if (v4 == null) {
            t08.throwUninitializedPropertyAccessException("valueVector");
            v4 = null;
        }
        biaVar.getPos(easedTimeFromIndex, v4, iFindEntryForTimeMillis);
        V v5 = this.f;
        if (v5 != null) {
            return v5;
        }
        t08.throwUninitializedPropertyAccessException("valueVector");
        return null;
    }

    @Override // defpackage.vbh
    @dza
    public V getVelocityFromNanos(long j, @dza V v, @dza V v2, @dza V v3) {
        int iClampPlayTime = (int) wbh.clampPlayTime(this, j / 1000000);
        if (iClampPlayTime < 0) {
            return v3;
        }
        init(v, v2, v3);
        int iFindEntryForTimeMillis = findEntryForTimeMillis(iClampPlayTime);
        bia biaVar = this.i;
        if (biaVar == null) {
            t08.throwUninitializedPropertyAccessException("monoSpline");
            biaVar = null;
        }
        float easedTimeFromIndex = getEasedTimeFromIndex(iFindEntryForTimeMillis, iClampPlayTime);
        V v4 = this.g;
        if (v4 == null) {
            t08.throwUninitializedPropertyAccessException("velocityVector");
            v4 = null;
        }
        biaVar.getSlope(easedTimeFromIndex, v4, iFindEntryForTimeMillis);
        V v5 = this.g;
        if (v5 != null) {
            return v5;
        }
        t08.throwUninitializedPropertyAccessException("velocityVector");
        return null;
    }
}
