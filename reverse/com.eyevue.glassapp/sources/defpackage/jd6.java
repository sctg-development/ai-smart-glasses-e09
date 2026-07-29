package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nFontScaleConverterFactory.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontScaleConverterFactory.android.kt\nandroidx/compose/ui/unit/fontscaling/FontScaleConverterFactory\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/unit/InlineClassHelperKt\n*L\n1#1,235:1\n54#2,7:236\n*S KotlinDebug\n*F\n+ 1 FontScaleConverterFactory.android.kt\nandroidx/compose/ui/unit/fontscaling/FontScaleConverterFactory\n*L\n99#1:236,7\n*E\n"})
@fpd({fpd.a.LIBRARY_GROUP})
public final class jd6 {

    @dza
    public static final jd6 a;
    public static final float b = 100.0f;

    @dza
    public static final float[] c;

    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    public static volatile taf<id6> d = null;

    @dza
    public static final Object[] e;
    public static final float f = 1.03f;
    public static final int g;

    static {
        jd6 jd6Var = new jd6();
        a = jd6Var;
        c = new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
        d = new taf<>(0, 1, null);
        Object[] objArr = new Object[0];
        e = objArr;
        synchronized (objArr) {
            jd6Var.putInto(d, 1.15f, new kd6(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            jd6Var.putInto(d, 1.3f, new kd6(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            jd6Var.putInto(d, 1.5f, new kd6(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            jd6Var.putInto(d, 1.8f, new kd6(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            jd6Var.putInto(d, 2.0f, new kd6(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
            u1h u1hVar = u1h.a;
        }
        if (!(jd6Var.getScaleFromKey(d.keyAt(0)) - 0.01f > 1.03f)) {
            pp7.throwIllegalStateException("You should only apply non-linear scaling to font scales > 1");
        }
        g = 8;
    }

    private jd6() {
    }

    private final id6 createInterpolatedTableBetween(id6 id6Var, id6 id6Var2, float f2) {
        float[] fArr = c;
        float[] fArr2 = new float[fArr.length];
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            float f3 = c[i];
            fArr2[i] = kq9.a.lerp(id6Var.convertSpToDp(f3), id6Var2.convertSpToDp(f3), f2);
        }
        return new kd6(c, fArr2);
    }

    private final id6 get(float f2) {
        return d.get(getKey(f2));
    }

    private final int getKey(float f2) {
        return (int) (f2 * 100.0f);
    }

    @mkh
    public static /* synthetic */ void getSLookupTables$annotations() {
    }

    private final float getScaleFromKey(int i) {
        return i / 100.0f;
    }

    private final void put(float f2, id6 id6Var) {
        synchronized (e) {
            taf<id6> tafVarClone = d.clone();
            a.putInto(tafVarClone, f2, id6Var);
            d = tafVarClone;
            u1h u1hVar = u1h.a;
        }
    }

    private final void putInto(taf<id6> tafVar, float f2, id6 id6Var) {
        tafVar.put(getKey(f2), id6Var);
    }

    @c00
    @k1b
    public final id6 forScale(float f2) {
        id6 id6VarValueAt;
        if (!isNonLinearFontScalingActive(f2)) {
            return null;
        }
        id6 id6Var = a.get(f2);
        if (id6Var != null) {
            return id6Var;
        }
        int iIndexOfKey = d.indexOfKey(getKey(f2));
        if (iIndexOfKey >= 0) {
            return d.valueAt(iIndexOfKey);
        }
        int i = -(iIndexOfKey + 1);
        int i2 = i - 1;
        float scaleFromKey = 1.0f;
        if (i >= d.size()) {
            kd6 kd6Var = new kd6(new float[]{1.0f}, new float[]{f2});
            put(f2, kd6Var);
            return kd6Var;
        }
        if (i2 < 0) {
            float[] fArr = c;
            id6VarValueAt = new kd6(fArr, fArr);
        } else {
            scaleFromKey = getScaleFromKey(d.keyAt(i2));
            id6VarValueAt = d.valueAt(i2);
        }
        id6 id6VarCreateInterpolatedTableBetween = createInterpolatedTableBetween(id6VarValueAt, d.valueAt(i), kq9.a.constrainedMap(0.0f, 1.0f, scaleFromKey, getScaleFromKey(d.keyAt(i)), f2));
        put(f2, id6VarCreateInterpolatedTableBetween);
        return id6VarCreateInterpolatedTableBetween;
    }

    @dza
    public final taf<id6> getSLookupTables() {
        return d;
    }

    @c00
    public final boolean isNonLinearFontScalingActive(float f2) {
        return f2 >= 1.03f;
    }

    public final void setSLookupTables(@dza taf<id6> tafVar) {
        d = tafVar;
    }
}
