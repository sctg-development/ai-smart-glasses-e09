package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;

/* JADX INFO: loaded from: classes3.dex */
public final class kcf extends vl4<kcf> {
    public static final float J = Float.MAX_VALUE;
    public mcf G;
    public float H;
    public boolean I;

    public kcf(ut5 ut5Var) {
        super(ut5Var);
        this.G = null;
        this.H = Float.MAX_VALUE;
        this.I = false;
    }

    private void sanityCheck() {
        mcf mcfVar = this.G;
        if (mcfVar == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double finalPosition = mcfVar.getFinalPosition();
        if (finalPosition > this.g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (finalPosition < this.h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    @Override // defpackage.vl4
    public float a(float f, float f2) {
        return this.G.getAcceleration(f, f2);
    }

    public void animateToFinalPosition(float f) {
        if (isRunning()) {
            this.H = f;
            return;
        }
        if (this.G == null) {
            this.G = new mcf(f);
        }
        this.G.setFinalPosition(f);
        start();
    }

    @Override // defpackage.vl4
    public boolean c(float f, float f2) {
        return this.G.isAtEquilibrium(f, f2);
    }

    public boolean canSkipToEnd() {
        return this.G.b > 0.0d;
    }

    @Override // defpackage.vl4
    public void e(float f) {
    }

    @Override // defpackage.vl4
    public boolean f(long j) {
        if (this.I) {
            float f = this.H;
            if (f != Float.MAX_VALUE) {
                this.G.setFinalPosition(f);
                this.H = Float.MAX_VALUE;
            }
            this.b = this.G.getFinalPosition();
            this.a = 0.0f;
            this.I = false;
            return true;
        }
        if (this.H != Float.MAX_VALUE) {
            this.G.getFinalPosition();
            long j2 = j / 2;
            vl4.p pVarB = this.G.b(this.b, this.a, j2);
            this.G.setFinalPosition(this.H);
            this.H = Float.MAX_VALUE;
            vl4.p pVarB2 = this.G.b(pVarB.a, pVarB.b, j2);
            this.b = pVarB2.a;
            this.a = pVarB2.b;
        } else {
            vl4.p pVarB3 = this.G.b(this.b, this.a, j);
            this.b = pVarB3.a;
            this.a = pVarB3.b;
        }
        float fMax = Math.max(this.b, this.h);
        this.b = fMax;
        float fMin = Math.min(fMax, this.g);
        this.b = fMin;
        if (!c(fMin, this.a)) {
            return false;
        }
        this.b = this.G.getFinalPosition();
        this.a = 0.0f;
        return true;
    }

    public mcf getSpring() {
        return this.G;
    }

    public kcf setSpring(mcf mcfVar) {
        this.G = mcfVar;
        return this;
    }

    public void skipToEnd() {
        if (!canSkipToEnd()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f) {
            this.I = true;
        }
    }

    @Override // defpackage.vl4
    public void start() {
        sanityCheck();
        this.G.a(b());
        super.start();
    }

    public <K> kcf(K k, ht5<K> ht5Var) {
        super(k, ht5Var);
        this.G = null;
        this.H = Float.MAX_VALUE;
        this.I = false;
    }

    public <K> kcf(K k, ht5<K> ht5Var, float f) {
        super(k, ht5Var);
        this.G = null;
        this.H = Float.MAX_VALUE;
        this.I = false;
        this.G = new mcf(f);
    }
}
