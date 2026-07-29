package defpackage;

import defpackage.wy;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nVectorizedAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedKeyframesSpec\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,1076:1\n215#2,2:1077\n215#2,2:1079\n70#3:1081\n*S KotlinDebug\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedKeyframesSpec\n*L\n254#1:1077,2\n268#1:1079,2\n501#1:1081\n*E\n"})
public final class ech<V extends wy> implements ybh<V> {
    public static final int p = 8;

    @dza
    public final wt7 a;

    @dza
    public final eu7<dch<V>> b;
    public final int c;
    public final int d;

    @dza
    public final en4 e;
    public final int f;
    public int[] g;
    public float[] h;
    public V i;
    public V j;
    public V k;
    public V l;
    public float[] m;
    public float[] n;
    public t40 o;

    public /* synthetic */ ech(wt7 wt7Var, eu7 eu7Var, int i, int i2, en4 en4Var, int i3, oo3 oo3Var) {
        this(wt7Var, eu7Var, i, i2, en4Var, i3);
    }

    private final int findEntryForTimeMillis(int i) {
        int iBinarySearch$default = xt7.binarySearch$default(this.a, i, 0, 0, 6, null);
        return iBinarySearch$default < -1 ? -(iBinarySearch$default + 2) : iBinarySearch$default;
    }

    private final float getEasedTime(int i) {
        return getEasedTimeFromIndex(findEntryForTimeMillis(i), i, false);
    }

    private final float getEasedTimeFromIndex(int i, int i2, boolean z) {
        en4 easing;
        float f;
        wt7 wt7Var = this.a;
        if (i >= wt7Var.b - 1) {
            f = i2;
        } else {
            int i3 = wt7Var.get(i);
            int i4 = this.a.get(i + 1);
            if (i2 == i3) {
                f = i3;
            } else {
                int i5 = i4 - i3;
                dch<V> dchVar = this.b.get(i3);
                if (dchVar == null || (easing = dchVar.getEasing()) == null) {
                    easing = this.e;
                }
                float f2 = i5;
                float fTransform = easing.transform((i2 - i3) / f2);
                if (z) {
                    return fTransform;
                }
                f = (f2 * fTransform) + i3;
            }
        }
        return f / 1000;
    }

    private final void init(V v, V v2, V v3) {
        float[] fArr;
        float[] fArr2;
        boolean z = this.o != null;
        if (this.i == null) {
            this.i = (V) xy.newInstance(v);
            this.j = (V) xy.newInstance(v3);
            int size = this.a.getSize();
            float[] fArr3 = new float[size];
            for (int i = 0; i < size; i++) {
                fArr3[i] = this.a.get(i) / 1000;
            }
            this.h = fArr3;
            int size2 = this.a.getSize();
            int[] iArr = new int[size2];
            for (int i2 = 0; i2 < size2; i2++) {
                dch<V> dchVar = this.b.get(this.a.get(i2));
                int iM1303getArcMode9TMq4 = dchVar != null ? dchVar.m1303getArcMode9TMq4() : this.f;
                if (!s40.m4262equalsimpl0(iM1303getArcMode9TMq4, s40.b.m4268getArcLinear9TMq4())) {
                    z = true;
                }
                iArr[i2] = iM1303getArcMode9TMq4;
            }
            this.g = iArr;
        }
        if (z) {
            float[] fArr4 = null;
            if (this.o != null) {
                V v4 = this.k;
                if (v4 == null) {
                    t08.throwUninitializedPropertyAccessException("lastInitialValue");
                    v4 = null;
                }
                if (t08.areEqual(v4, v)) {
                    V v5 = this.l;
                    if (v5 == null) {
                        t08.throwUninitializedPropertyAccessException("lastTargetValue");
                        v5 = null;
                    }
                    if (t08.areEqual(v5, v2)) {
                        return;
                    }
                }
            }
            this.k = v;
            this.l = v2;
            int size$animation_core_release = (v.getSize$animation_core_release() % 2) + v.getSize$animation_core_release();
            this.m = new float[size$animation_core_release];
            this.n = new float[size$animation_core_release];
            int size3 = this.a.getSize();
            float[][] fArr5 = new float[size3][];
            for (int i3 = 0; i3 < size3; i3++) {
                int i4 = this.a.get(i3);
                if (i4 != 0) {
                    if (i4 != getDurationMillis()) {
                        fArr = new float[size$animation_core_release];
                        dch<V> dchVar2 = this.b.get(i4);
                        t08.checkNotNull(dchVar2);
                        wy vectorValue = dchVar2.getVectorValue();
                        for (int i5 = 0; i5 < size$animation_core_release; i5++) {
                            fArr[i5] = vectorValue.get$animation_core_release(i5);
                        }
                    } else if (this.b.contains(i4)) {
                        fArr = new float[size$animation_core_release];
                        dch<V> dchVar3 = this.b.get(i4);
                        t08.checkNotNull(dchVar3);
                        wy vectorValue2 = dchVar3.getVectorValue();
                        for (int i6 = 0; i6 < size$animation_core_release; i6++) {
                            fArr[i6] = vectorValue2.get$animation_core_release(i6);
                        }
                    } else {
                        fArr2 = new float[size$animation_core_release];
                        for (int i7 = 0; i7 < size$animation_core_release; i7++) {
                            fArr2[i7] = v2.get$animation_core_release(i7);
                        }
                    }
                    fArr2 = fArr;
                } else if (this.b.contains(i4)) {
                    fArr = new float[size$animation_core_release];
                    dch<V> dchVar4 = this.b.get(i4);
                    t08.checkNotNull(dchVar4);
                    wy vectorValue3 = dchVar4.getVectorValue();
                    for (int i8 = 0; i8 < size$animation_core_release; i8++) {
                        fArr[i8] = vectorValue3.get$animation_core_release(i8);
                    }
                    fArr2 = fArr;
                } else {
                    fArr2 = new float[size$animation_core_release];
                    for (int i9 = 0; i9 < size$animation_core_release; i9++) {
                        fArr2[i9] = v.get$animation_core_release(i9);
                    }
                }
                fArr5[i3] = fArr2;
            }
            int[] iArr2 = this.g;
            if (iArr2 == null) {
                t08.throwUninitializedPropertyAccessException("modes");
                iArr2 = null;
            }
            float[] fArr6 = this.h;
            if (fArr6 == null) {
                t08.throwUninitializedPropertyAccessException(o8e.i);
            } else {
                fArr4 = fArr6;
            }
            this.o = new t40(iArr2, fArr4, fArr5);
        }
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
        if (this.b.contains(iClampPlayTime)) {
            dch<V> dchVar = this.b.get(iClampPlayTime);
            t08.checkNotNull(dchVar);
            return (V) dchVar.getVectorValue();
        }
        if (iClampPlayTime >= getDurationMillis()) {
            return v2;
        }
        if (iClampPlayTime <= 0) {
            return v;
        }
        init(v, v2, v3);
        int i = 0;
        if (this.o == null) {
            int iFindEntryForTimeMillis = findEntryForTimeMillis(iClampPlayTime);
            float easedTimeFromIndex = getEasedTimeFromIndex(iFindEntryForTimeMillis, iClampPlayTime, true);
            int i2 = this.a.get(iFindEntryForTimeMillis);
            if (this.b.contains(i2)) {
                dch<V> dchVar2 = this.b.get(i2);
                t08.checkNotNull(dchVar2);
                v = (V) dchVar2.getVectorValue();
            }
            int i3 = this.a.get(iFindEntryForTimeMillis + 1);
            if (this.b.contains(i3)) {
                dch<V> dchVar3 = this.b.get(i3);
                t08.checkNotNull(dchVar3);
                v2 = (V) dchVar3.getVectorValue();
            }
            V v4 = this.i;
            if (v4 == null) {
                t08.throwUninitializedPropertyAccessException("valueVector");
                v4 = null;
            }
            int size$animation_core_release = v4.getSize$animation_core_release();
            while (i < size$animation_core_release) {
                V v5 = this.i;
                if (v5 == null) {
                    t08.throwUninitializedPropertyAccessException("valueVector");
                    v5 = null;
                }
                v5.set$animation_core_release(i, ibh.lerp(v.get$animation_core_release(i), v2.get$animation_core_release(i), easedTimeFromIndex));
                i++;
            }
            V v6 = this.i;
            if (v6 != null) {
                return v6;
            }
            t08.throwUninitializedPropertyAccessException("valueVector");
            return null;
        }
        float easedTime = getEasedTime(iClampPlayTime);
        t40 t40Var = this.o;
        if (t40Var == null) {
            t08.throwUninitializedPropertyAccessException("arcSpline");
            t40Var = null;
        }
        float[] fArr = this.m;
        if (fArr == null) {
            t08.throwUninitializedPropertyAccessException("posArray");
            fArr = null;
        }
        t40Var.getPos(easedTime, fArr);
        float[] fArr2 = this.m;
        if (fArr2 == null) {
            t08.throwUninitializedPropertyAccessException("posArray");
            fArr2 = null;
        }
        int length = fArr2.length;
        while (i < length) {
            V v7 = this.i;
            if (v7 == null) {
                t08.throwUninitializedPropertyAccessException("valueVector");
                v7 = null;
            }
            float[] fArr3 = this.m;
            if (fArr3 == null) {
                t08.throwUninitializedPropertyAccessException("posArray");
                fArr3 = null;
            }
            v7.set$animation_core_release(i, fArr3[i]);
            i++;
        }
        V v8 = this.i;
        if (v8 != null) {
            return v8;
        }
        t08.throwUninitializedPropertyAccessException("valueVector");
        return null;
    }

    @Override // defpackage.vbh
    @dza
    public V getVelocityFromNanos(long j, @dza V v, @dza V v2, @dza V v3) {
        long jClampPlayTime = wbh.clampPlayTime(this, j / 1000000);
        if (jClampPlayTime < 0) {
            return v3;
        }
        init(v, v2, v3);
        int i = 0;
        if (this.o == null) {
            wy valueFromMillis = wbh.getValueFromMillis(this, jClampPlayTime - 1, v, v2, v3);
            wy valueFromMillis2 = wbh.getValueFromMillis(this, jClampPlayTime, v, v2, v3);
            int size$animation_core_release = valueFromMillis.getSize$animation_core_release();
            while (i < size$animation_core_release) {
                V v4 = this.j;
                if (v4 == null) {
                    t08.throwUninitializedPropertyAccessException("velocityVector");
                    v4 = null;
                }
                v4.set$animation_core_release(i, (valueFromMillis.get$animation_core_release(i) - valueFromMillis2.get$animation_core_release(i)) * 1000.0f);
                i++;
            }
            V v5 = this.j;
            if (v5 != null) {
                return v5;
            }
            t08.throwUninitializedPropertyAccessException("velocityVector");
            return null;
        }
        float easedTime = getEasedTime((int) jClampPlayTime);
        t40 t40Var = this.o;
        if (t40Var == null) {
            t08.throwUninitializedPropertyAccessException("arcSpline");
            t40Var = null;
        }
        float[] fArr = this.n;
        if (fArr == null) {
            t08.throwUninitializedPropertyAccessException("slopeArray");
            fArr = null;
        }
        t40Var.getSlope(easedTime, fArr);
        float[] fArr2 = this.n;
        if (fArr2 == null) {
            t08.throwUninitializedPropertyAccessException("slopeArray");
            fArr2 = null;
        }
        int length = fArr2.length;
        while (i < length) {
            V v6 = this.j;
            if (v6 == null) {
                t08.throwUninitializedPropertyAccessException("velocityVector");
                v6 = null;
            }
            float[] fArr3 = this.n;
            if (fArr3 == null) {
                t08.throwUninitializedPropertyAccessException("slopeArray");
                fArr3 = null;
            }
            v6.set$animation_core_release(i, fArr3[i]);
            i++;
        }
        V v7 = this.j;
        if (v7 != null) {
            return v7;
        }
        t08.throwUninitializedPropertyAccessException("velocityVector");
        return null;
    }

    private ech(wt7 wt7Var, eu7<dch<V>> eu7Var, int i, int i2, en4 en4Var, int i3) {
        this.a = wt7Var;
        this.b = eu7Var;
        this.c = i;
        this.d = i2;
        this.e = en4Var;
        this.f = i3;
    }

    public /* synthetic */ ech(Map map, int i, int i2, int i3, oo3 oo3Var) {
        this(map, i, (i3 & 4) != 0 ? 0 : i2);
    }

    public ech(@dza Map<Integer, ? extends zvb<? extends V, ? extends en4>> map, int i, int i2) {
        qoa qoaVar = new qoa(map.size() + 2);
        Iterator<Map.Entry<Integer, ? extends zvb<? extends V, ? extends en4>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            qoaVar.add(it.next().getKey().intValue());
        }
        if (!map.containsKey(0)) {
            qoaVar.add(0, 0);
        }
        if (!map.containsKey(Integer.valueOf(i))) {
            qoaVar.add(i);
        }
        qoaVar.sort();
        soa soaVar = new soa(0, 1, null);
        for (Map.Entry<Integer, ? extends zvb<? extends V, ? extends en4>> entry : map.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            zvb<? extends V, ? extends en4> value = entry.getValue();
            soaVar.set(iIntValue, new dch(value.getFirst(), value.getSecond(), s40.b.m4268getArcLinear9TMq4(), null));
        }
        this(qoaVar, soaVar, i, i2, nn4.getLinearEasing(), s40.b.m4268getArcLinear9TMq4(), null);
    }
}
