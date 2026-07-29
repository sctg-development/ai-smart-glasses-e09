package defpackage;

import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class qvb {
    public static final String a = "\udfffd";
    public static final String b = "m";
    public static final ThreadLocal<awb<Rect, Rect>> c = new ThreadLocal<>();

    @smd(23)
    public static class a {
        private a() {
        }

        @la4
        public static boolean a(Paint paint, String str) {
            return paint.hasGlyph(str);
        }
    }

    @smd(29)
    public static class b {
        private b() {
        }

        @la4
        public static void a(Paint paint, Object obj) {
            paint.setBlendMode((BlendMode) obj);
        }
    }

    private qvb() {
    }

    public static boolean hasGlyph(@kya Paint paint, @kya String str) {
        return a.a(paint, str);
    }

    private static awb<Rect, Rect> obtainEmptyRects() {
        ThreadLocal<awb<Rect, Rect>> threadLocal = c;
        awb<Rect, Rect> awbVar = threadLocal.get();
        if (awbVar == null) {
            awb<Rect, Rect> awbVar2 = new awb<>(new Rect(), new Rect());
            threadLocal.set(awbVar2);
            return awbVar2;
        }
        awbVar.a.setEmpty();
        awbVar.b.setEmpty();
        return awbVar;
    }

    public static boolean setBlendMode(@kya Paint paint, @l1b c41 c41Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            b.a(paint, c41Var != null ? d41.b.a(c41Var) : null);
            return true;
        }
        if (c41Var == null) {
            paint.setXfermode(null);
            return true;
        }
        PorterDuff.Mode modeA = d41.a(c41Var);
        paint.setXfermode(modeA != null ? new PorterDuffXfermode(modeA) : null);
        return modeA != null;
    }
}
