package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.transition.z;

/* JADX INFO: loaded from: classes3.dex */
public class kjh {
    public static final z a;
    public static final String b = "ViewUtils";
    public static final Property<View, Float> c;
    public static final Property<View, Rect> d;

    public static class a extends Property<View, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(View view) {
            return Float.valueOf(kjh.c(view));
        }

        @Override // android.util.Property
        public void set(View view, Float f) {
            kjh.h(view, f.floatValue());
        }
    }

    public static class b extends Property<View, Rect> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Rect get(View view) {
            return vfh.getClipBounds(view);
        }

        @Override // android.util.Property
        public void set(View view, Rect rect) {
            vfh.setClipBounds(view, rect);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            a = new xjh();
        } else {
            a = new wjh();
        }
        c = new a(Float.class, "translationAlpha");
        d = new b(Rect.class, "clipBounds");
    }

    private kjh() {
    }

    public static void a(@kya View view) {
        a.clearNonTransitionAlpha(view);
    }

    public static eih b(@kya View view) {
        return new cih(view);
    }

    public static float c(@kya View view) {
        return a.getTransitionAlpha(view);
    }

    public static ush d(@kya View view) {
        return new tsh(view);
    }

    public static void e(@kya View view) {
        a.saveNonTransitionAlpha(view);
    }

    public static void f(@kya View view, @l1b Matrix matrix) {
        a.setAnimationMatrix(view, matrix);
    }

    public static void g(@kya View view, int i, int i2, int i3, int i4) {
        a.setLeftTopRightBottom(view, i, i2, i3, i4);
    }

    public static void h(@kya View view, float f) {
        a.setTransitionAlpha(view, f);
    }

    public static void i(@kya View view, int i) {
        a.setTransitionVisibility(view, i);
    }

    public static void j(@kya View view, @kya Matrix matrix) {
        a.transformMatrixToGlobal(view, matrix);
    }

    public static void k(@kya View view, @kya Matrix matrix) {
        a.transformMatrixToLocal(view, matrix);
    }
}
