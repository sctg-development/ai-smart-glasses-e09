package defpackage;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: classes3.dex */
public final class h2c {

    @smd(21)
    public static class a {
        private a() {
        }

        @la4
        public static Interpolator a(float f, float f2) {
            return new PathInterpolator(f, f2);
        }

        @la4
        public static Interpolator b(float f, float f2, float f3, float f4) {
            return new PathInterpolator(f, f2, f3, f4);
        }

        @la4
        public static Interpolator c(Path path) {
            return new PathInterpolator(path);
        }
    }

    private h2c() {
    }

    @kya
    public static Interpolator create(@kya Path path) {
        return a.c(path);
    }

    @kya
    public static Interpolator create(float f, float f2) {
        return a.a(f, f2);
    }

    @kya
    public static Interpolator create(float f, float f2, float f3, float f4) {
        return a.b(f, f2, f3, f4);
    }
}
