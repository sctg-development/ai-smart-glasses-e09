package defpackage;

import android.view.WindowInsetsAnimationController;

/* JADX INFO: loaded from: classes3.dex */
public final class uth {
    public final b a;

    @smd(30)
    public static class a extends b {
        public final WindowInsetsAnimationController a;

        public a(@kya WindowInsetsAnimationController windowInsetsAnimationController) {
            this.a = windowInsetsAnimationController;
        }

        @Override // uth.b
        public void a(boolean z) {
            this.a.finish(z);
        }

        @Override // uth.b
        public boolean b() {
            return this.a.isCancelled();
        }

        @Override // uth.b
        public boolean c() {
            return this.a.isFinished();
        }

        @Override // uth.b
        public float getCurrentAlpha() {
            return this.a.getCurrentAlpha();
        }

        @Override // uth.b
        public float getCurrentFraction() {
            return this.a.getCurrentFraction();
        }

        @Override // uth.b
        @kya
        public yr7 getCurrentInsets() {
            return yr7.toCompatInsets(this.a.getCurrentInsets());
        }

        @Override // uth.b
        @kya
        public yr7 getHiddenStateInsets() {
            return yr7.toCompatInsets(this.a.getHiddenStateInsets());
        }

        @Override // uth.b
        @kya
        public yr7 getShownStateInsets() {
            return yr7.toCompatInsets(this.a.getShownStateInsets());
        }

        @Override // uth.b
        @nrf({"WrongConstant"})
        public int getTypes() {
            return this.a.getTypes();
        }

        @Override // uth.b
        public void setInsetsAndAlpha(@l1b yr7 yr7Var, float f, float f2) {
            this.a.setInsetsAndAlpha(yr7Var == null ? null : yr7Var.toPlatformInsets(), f, f2);
        }
    }

    public static class b {
        public void a(boolean z) {
        }

        public boolean b() {
            return true;
        }

        public boolean c() {
            return false;
        }

        public float getCurrentAlpha() {
            return 0.0f;
        }

        @it5(from = 0.0d, to = 1.0d)
        public float getCurrentFraction() {
            return 0.0f;
        }

        @kya
        public yr7 getCurrentInsets() {
            return yr7.e;
        }

        @kya
        public yr7 getHiddenStateInsets() {
            return yr7.e;
        }

        @kya
        public yr7 getShownStateInsets() {
            return yr7.e;
        }

        public int getTypes() {
            return 0;
        }

        public void setInsetsAndAlpha(@l1b yr7 yr7Var, @it5(from = 0.0d, to = 1.0d) float f, @it5(from = 0.0d, to = 1.0d) float f2) {
        }
    }

    @smd(30)
    public uth(@kya WindowInsetsAnimationController windowInsetsAnimationController) {
        this.a = new a(windowInsetsAnimationController);
    }

    public void finish(boolean z) {
        this.a.a(z);
    }

    public float getCurrentAlpha() {
        return this.a.getCurrentAlpha();
    }

    @it5(from = 0.0d, to = 1.0d)
    public float getCurrentFraction() {
        return this.a.getCurrentFraction();
    }

    @kya
    public yr7 getCurrentInsets() {
        return this.a.getCurrentInsets();
    }

    @kya
    public yr7 getHiddenStateInsets() {
        return this.a.getHiddenStateInsets();
    }

    @kya
    public yr7 getShownStateInsets() {
        return this.a.getShownStateInsets();
    }

    public int getTypes() {
        return this.a.getTypes();
    }

    public boolean isCancelled() {
        return this.a.b();
    }

    public boolean isFinished() {
        return this.a.c();
    }

    public boolean isReady() {
        return (isFinished() || isCancelled()) ? false : true;
    }

    public void setInsetsAndAlpha(@l1b yr7 yr7Var, @it5(from = 0.0d, to = 1.0d) float f, @it5(from = 0.0d, to = 1.0d) float f2) {
        this.a.setInsetsAndAlpha(yr7Var, f, f2);
    }
}
