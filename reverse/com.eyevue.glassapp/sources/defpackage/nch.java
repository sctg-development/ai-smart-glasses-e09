package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nVelocityTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/VelocityTracker1D\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,734:1\n42#2,7:735\n*S KotlinDebug\n*F\n+ 1 VelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/VelocityTracker1D\n*L\n294#1:735,7\n*E\n"})
public final class nch {
    public static final int i = 8;
    public final boolean a;

    @dza
    public final a b;
    public final int c;

    @dza
    public final cg3[] d;
    public int e;

    @dza
    public final float[] f;

    @dza
    public final float[] g;

    @dza
    public final float[] h;

    public enum a {
        Lsq2,
        Impulse
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.Impulse.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.Lsq2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public nch() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    private final float calculateLeastSquaresVelocity(float[] fArr, float[] fArr2, int i2) {
        try {
            return rch.polyFitLeastSquares(fArr2, fArr, i2, 2, this.h)[1];
        } catch (IllegalArgumentException unused) {
            return 0.0f;
        }
    }

    public final void addDataPoint(long j, float f) {
        int i2 = (this.e + 1) % 20;
        this.e = i2;
        rch.set(this.d, i2, j, f);
    }

    public final float calculateVelocity() {
        float fCalculateImpulseVelocity;
        float[] fArr = this.f;
        float[] fArr2 = this.g;
        int i2 = this.e;
        cg3 cg3Var = this.d[i2];
        if (cg3Var == null) {
            return 0.0f;
        }
        int i3 = 0;
        cg3 cg3Var2 = cg3Var;
        while (true) {
            cg3 cg3Var3 = this.d[i2];
            if (cg3Var3 == null) {
                break;
            }
            float time = cg3Var.getTime() - cg3Var3.getTime();
            float fAbs = Math.abs(cg3Var3.getTime() - cg3Var2.getTime());
            cg3 cg3Var4 = (this.b == a.Lsq2 || this.a) ? cg3Var3 : cg3Var;
            if (time > 100.0f || fAbs > 40.0f) {
                break;
            }
            fArr[i3] = cg3Var3.getDataPoint();
            fArr2[i3] = -time;
            if (i2 == 0) {
                i2 = 20;
            }
            i2--;
            i3++;
            if (i3 >= 20) {
                break;
            }
            cg3Var2 = cg3Var4;
        }
        if (i3 < this.c) {
            return 0.0f;
        }
        int i4 = b.a[this.b.ordinal()];
        if (i4 == 1) {
            fCalculateImpulseVelocity = rch.calculateImpulseVelocity(fArr, fArr2, i3, this.a);
        } else {
            if (i4 != 2) {
                throw new ixa();
            }
            fCalculateImpulseVelocity = calculateLeastSquaresVelocity(fArr, fArr2, i3);
        }
        return fCalculateImpulseVelocity * 1000;
    }

    public final boolean isDataDifferential() {
        return this.a;
    }

    public final void resetTracking() {
        q70.fill$default(this.d, (Object) null, 0, 0, 6, (Object) null);
        this.e = 0;
    }

    public nch(boolean z, @dza a aVar) {
        this.a = z;
        this.b = aVar;
        if (z && aVar.equals(a.Lsq2)) {
            throw new IllegalStateException("Lsq2 not (yet) supported for differential axes");
        }
        int i2 = b.a[aVar.ordinal()];
        int i3 = 2;
        if (i2 != 1) {
            if (i2 != 2) {
                throw new ixa();
            }
            i3 = 3;
        }
        this.c = i3;
        this.d = new cg3[20];
        this.f = new float[20];
        this.g = new float[20];
        this.h = new float[3];
    }

    public /* synthetic */ nch(boolean z, a aVar, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? a.Lsq2 : aVar);
    }

    public final float calculateVelocity(float f) {
        if (!(f > 0.0f)) {
            op7.throwIllegalStateException("maximumVelocity should be a positive value. You specified=" + f);
        }
        float fCalculateVelocity = calculateVelocity();
        if (fCalculateVelocity == 0.0f || Float.isNaN(fCalculateVelocity)) {
            return 0.0f;
        }
        if (fCalculateVelocity > 0.0f) {
            return y6d.coerceAtMost(fCalculateVelocity, f);
        }
        return y6d.coerceAtLeast(fCalculateVelocity, -f);
    }

    public nch(boolean z) {
        this(z, a.Impulse);
    }
}
