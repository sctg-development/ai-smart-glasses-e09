package defpackage;

import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class jja implements svg {
    public static int m = -1;
    public static final String n = "alpha";
    public static final String o = "elevation";
    public static final String p = "rotationZ";
    public static final String q = "rotationX";
    public static final String r = "transitionPathRotate";
    public static final String s = "scaleX";
    public static final String t = "scaleY";
    public static final String u = "translationX";
    public static final String v = "translationY";
    public static final String w = "CUSTOM";
    public static final String x = "visibility";
    public int h;
    public int i;
    public String j;
    public int k;
    public HashMap<String, qd3> l;

    public jja() {
        int i = m;
        this.h = i;
        this.i = i;
        this.j = null;
    }

    public boolean a(String str) {
        String str2 = this.j;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    public abstract void addValues(HashMap<String, acf> map);

    public boolean b(Object obj) {
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(obj.toString());
    }

    public float c(Object obj) {
        return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    @Override // 
    public abstract jja clone();

    public jja copy(jja jjaVar) {
        this.h = jjaVar.h;
        this.i = jjaVar.i;
        this.j = jjaVar.j;
        this.k = jjaVar.k;
        return this;
    }

    public int d(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt(obj.toString());
    }

    public abstract void getAttributeNames(HashSet<String> hashSet);

    public int getFramePosition() {
        return this.h;
    }

    public void setCustomAttribute(String str, int i, float f) {
        this.l.put(str, new qd3(str, i, f));
    }

    public void setFramePosition(int i) {
        this.h = i;
    }

    public void setInterpolation(HashMap<String, Integer> map) {
    }

    @Override // defpackage.svg
    public boolean setValue(int i, int i2) {
        if (i != 100) {
            return false;
        }
        this.h = i2;
        return true;
    }

    public jja setViewId(int i) {
        this.i = i;
        return this;
    }

    public void setCustomAttribute(String str, int i, int i2) {
        this.l.put(str, new qd3(str, i, i2));
    }

    @Override // defpackage.svg
    public boolean setValue(int i, float f) {
        return false;
    }

    public void setCustomAttribute(String str, int i, boolean z) {
        this.l.put(str, new qd3(str, i, z));
    }

    @Override // defpackage.svg
    public boolean setValue(int i, String str) {
        if (i != 101) {
            return false;
        }
        this.j = str;
        return true;
    }

    public void setCustomAttribute(String str, int i, String str2) {
        this.l.put(str, new qd3(str, i, str2));
    }

    @Override // defpackage.svg
    public boolean setValue(int i, boolean z) {
        return false;
    }
}
