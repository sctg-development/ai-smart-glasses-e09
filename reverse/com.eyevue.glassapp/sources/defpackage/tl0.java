package defpackage;

import android.os.Build;
import android.window.BackEvent;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
public final class tl0 {

    @dza
    public static final a e = new a(null);
    public static final int f = 0;
    public static final int g = 1;
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    @Target({ElementType.TYPE_USE})
    @oxf(allowedTargets = {oz.TYPE})
    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    @aqd(mz.SOURCE)
    public @interface b {
    }

    @mkh
    public tl0(float f2, float f3, @it5(from = 0.0d, to = 1.0d) float f4, int i) {
        this.a = f2;
        this.b = f3;
        this.c = f4;
        this.d = i;
    }

    public final float getProgress() {
        return this.c;
    }

    public final int getSwipeEdge() {
        return this.d;
    }

    public final float getTouchX() {
        return this.a;
    }

    public final float getTouchY() {
        return this.b;
    }

    @smd(34)
    @dza
    public final BackEvent toBackEvent() {
        if (Build.VERSION.SDK_INT >= 34) {
            return t00.a.createOnBackEvent(this.a, this.b, this.c, this.d);
        }
        throw new UnsupportedOperationException("This method is only supported on API level 34+");
    }

    @dza
    public String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @smd(34)
    public tl0(@dza BackEvent backEvent) {
        t08.checkNotNullParameter(backEvent, "backEvent");
        t00 t00Var = t00.a;
        this(t00Var.touchX(backEvent), t00Var.touchY(backEvent), t00Var.progress(backEvent), t00Var.swipeEdge(backEvent));
    }
}
