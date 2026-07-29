package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public class sp9 {
    private sp9() {
    }

    @kya
    public static u03 a(int i) {
        if (i != 0) {
            return i != 1 ? b() : new vd3();
        }
        return new ntd();
    }

    @kya
    public static u03 b() {
        return new ntd();
    }

    @kya
    public static eo4 c() {
        return new eo4();
    }

    public static void setElevation(@kya View view, float f) {
        Drawable background = view.getBackground();
        if (background instanceof rp9) {
            ((rp9) background).setElevation(f);
        }
    }

    public static void setParentAbsoluteElevation(@kya View view) {
        Drawable background = view.getBackground();
        if (background instanceof rp9) {
            setParentAbsoluteElevation(view, (rp9) background);
        }
    }

    public static void setParentAbsoluteElevation(@kya View view, @kya rp9 rp9Var) {
        if (rp9Var.isElevationOverlayEnabled()) {
            rp9Var.setParentAbsoluteElevation(jjh.getParentAbsoluteElevation(view));
        }
    }
}
