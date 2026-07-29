package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.a;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class ld8 {
    public static final String A = "motionProgress";
    public static final String B = "transitionEasing";
    public static final String C = "visibility";
    public static int f = -1;
    public static final String g = "alpha";
    public static final String h = "elevation";
    public static final String i = "rotation";
    public static final String j = "rotationX";
    public static final String k = "rotationY";
    public static final String l = "transformPivotX";
    public static final String m = "transformPivotY";
    public static final String n = "transitionPathRotate";
    public static final String o = "scaleX";
    public static final String p = "scaleY";
    public static final String q = "wavePeriod";
    public static final String r = "waveOffset";
    public static final String s = "wavePhase";
    public static final String t = "waveVariesBy";
    public static final String u = "translationX";
    public static final String v = "translationY";
    public static final String w = "translationZ";
    public static final String x = "progress";
    public static final String y = "CUSTOM";
    public static final String z = "curveFit";
    public int a;
    public int b;
    public String c;
    public int d;
    public HashMap<String, a> e;

    public ld8() {
        int i2 = f;
        this.a = i2;
        this.b = i2;
        this.c = null;
    }

    public boolean a(String constraintTag) {
        String str = this.c;
        if (str == null || constraintTag == null) {
            return false;
        }
        return constraintTag.matches(str);
    }

    public abstract void addValues(HashMap<String, tih> splines);

    public boolean b(Object value) {
        return value instanceof Boolean ? ((Boolean) value).booleanValue() : Boolean.parseBoolean(value.toString());
    }

    public float c(Object value) {
        return value instanceof Float ? ((Float) value).floatValue() : Float.parseFloat(value.toString());
    }

    @Override // 
    public abstract ld8 clone();

    public ld8 copy(ld8 src) {
        this.a = src.a;
        this.b = src.b;
        this.c = src.c;
        this.d = src.d;
        this.e = src.e;
        return this;
    }

    public int d(Object value) {
        return value instanceof Integer ? ((Integer) value).intValue() : Integer.parseInt(value.toString());
    }

    public abstract void getAttributeNames(HashSet<String> attributes);

    public int getFramePosition() {
        return this.a;
    }

    public abstract void load(Context context, AttributeSet attrs);

    public void setFramePosition(int pos) {
        this.a = pos;
    }

    public void setInterpolation(HashMap<String, Integer> interpolation) {
    }

    public abstract void setValue(String tag, Object value);

    public ld8 setViewId(int id) {
        this.b = id;
        return this;
    }
}
