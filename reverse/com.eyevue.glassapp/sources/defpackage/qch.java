package defpackage;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes3.dex */
public class qch {
    public static final long f = 100;
    public static final int g = 20;
    public static final long h = 40;
    public final float[] a = new float[20];
    public final long[] b = new long[20];
    public float c = 0.0f;
    public int d = 0;
    public int e = 0;

    private void clear() {
        this.d = 0;
        this.c = 0.0f;
    }

    private float getCurrentVelocity() {
        long[] jArr;
        long j;
        int i = this.d;
        if (i < 2) {
            return 0.0f;
        }
        int i2 = this.e;
        int i3 = ((i2 + 20) - (i - 1)) % 20;
        long j2 = this.b[i2];
        while (true) {
            jArr = this.b;
            j = jArr[i3];
            if (j2 - j <= 100) {
                break;
            }
            this.d--;
            i3 = (i3 + 1) % 20;
        }
        int i4 = this.d;
        if (i4 < 2) {
            return 0.0f;
        }
        if (i4 == 2) {
            int i5 = (i3 + 1) % 20;
            long j3 = jArr[i5];
            if (j == j3) {
                return 0.0f;
            }
            return this.a[i5] / (j3 - j);
        }
        float fAbs = 0.0f;
        int i6 = 0;
        for (int i7 = 0; i7 < this.d - 1; i7++) {
            int i8 = i7 + i3;
            long[] jArr2 = this.b;
            long j4 = jArr2[i8 % 20];
            int i9 = (i8 + 1) % 20;
            if (jArr2[i9] != j4) {
                i6++;
                float fKineticEnergyToVelocity = kineticEnergyToVelocity(fAbs);
                float f2 = this.a[i9] / (this.b[i9] - j4);
                fAbs += (f2 - fKineticEnergyToVelocity) * Math.abs(f2);
                if (i6 == 1) {
                    fAbs *= 0.5f;
                }
            }
        }
        return kineticEnergyToVelocity(fAbs);
    }

    private static float kineticEnergyToVelocity(float f2) {
        return (f2 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f2) * 2.0f));
    }

    public void a(@kya MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.d != 0 && eventTime - this.b[this.e] > 40) {
            clear();
        }
        int i = (this.e + 1) % 20;
        this.e = i;
        int i2 = this.d;
        if (i2 != 20) {
            this.d = i2 + 1;
        }
        this.a[i] = motionEvent.getAxisValue(26);
        this.b[this.e] = eventTime;
    }

    public void b(int i) {
        c(i, Float.MAX_VALUE);
    }

    public void c(int i, float f2) {
        float currentVelocity = getCurrentVelocity() * i;
        this.c = currentVelocity;
        if (currentVelocity < (-Math.abs(f2))) {
            this.c = -Math.abs(f2);
        } else if (this.c > Math.abs(f2)) {
            this.c = Math.abs(f2);
        }
    }

    public float d(int i) {
        if (i != 26) {
            return 0.0f;
        }
        return this.c;
    }
}
