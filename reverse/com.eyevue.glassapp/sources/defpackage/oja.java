package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class oja extends jja {
    public static final String R = "KeyTrigger";
    public static final String S = "viewTransitionOnCross";
    public static final String T = "viewTransitionOnPositiveCross";
    public static final String U = "viewTransitionOnNegativeCross";
    public static final String V = "postLayout";
    public static final String W = "triggerSlack";
    public static final String X = "triggerCollisionView";
    public static final String Y = "triggerCollisionId";
    public static final String Z = "triggerID";
    public static final String a0 = "positiveCross";
    public static final String b0 = "negativeCross";
    public static final String c0 = "triggerReceiver";
    public static final String d0 = "CROSS";
    public static final int e0 = 301;
    public static final int f0 = 302;
    public static final int g0 = 303;
    public static final int h0 = 304;
    public static final int i0 = 305;
    public static final int j0 = 306;
    public static final int k0 = 307;
    public static final int l0 = 308;
    public static final int m0 = 309;
    public static final int n0 = 310;
    public static final int o0 = 311;
    public static final int p0 = 312;
    public static final int q0 = 5;
    public int A;
    public String B;
    public String C;
    public int D;
    public int E;
    public float F;
    public boolean G;
    public boolean H;
    public boolean I;
    public float J;
    public float K;
    public boolean L;
    public int M;
    public int N;
    public int O;
    public jt5 P;
    public jt5 Q;
    public int y = -1;
    public String z = null;

    public oja() {
        int i = jja.m;
        this.A = i;
        this.B = null;
        this.C = null;
        this.D = i;
        this.E = i;
        this.F = 0.1f;
        this.G = true;
        this.H = true;
        this.I = true;
        this.J = Float.NaN;
        this.L = false;
        this.M = i;
        this.N = i;
        this.O = i;
        this.P = new jt5();
        this.Q = new jt5();
        this.k = 5;
        this.l = new HashMap<>();
    }

    private void fireCustom(String str, xja xjaVar) {
        boolean z = str.length() == 1;
        if (!z) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.l.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z || lowerCase.matches(str)) {
                qd3 qd3Var = this.l.get(str2);
                if (qd3Var != null) {
                    qd3Var.applyToWidget(xjaVar);
                }
            }
        }
    }

    @Override // defpackage.jja
    public void addValues(HashMap<String, acf> map) {
    }

    public void conditionallyFire(float f, xja xjaVar) {
    }

    @Override // defpackage.jja
    public void getAttributeNames(HashSet<String> hashSet) {
    }

    @Override // defpackage.svg
    public int getId(String str) {
        str.hashCode();
        switch (str) {
            case "positiveCross":
                return 309;
            case "viewTransitionOnPositiveCross":
                return 302;
            case "triggerCollisionId":
                return 307;
            case "triggerID":
                return 308;
            case "negativeCross":
                return 310;
            case "triggerCollisionView":
                return 306;
            case "viewTransitionOnNegativeCross":
                return 303;
            case "triggerSlack":
                return 305;
            case "viewTransitionOnCross":
                return 301;
            case "postLayout":
                return 304;
            case "triggerReceiver":
                return 311;
            default:
                return -1;
        }
    }

    @Override // defpackage.jja, defpackage.svg
    public boolean setValue(int i, int i2) {
        if (i == 307) {
            this.E = i2;
            return true;
        }
        if (i == 308) {
            this.D = d(Integer.valueOf(i2));
            return true;
        }
        if (i == 311) {
            this.A = i2;
            return true;
        }
        switch (i) {
            case 301:
                this.O = i2;
                return true;
            case 302:
                this.N = i2;
                return true;
            case 303:
                this.M = i2;
                return true;
            default:
                return super.setValue(i, i2);
        }
    }

    @Override // defpackage.jja
    public jja clone() {
        return new oja().copy((jja) this);
    }

    @Override // defpackage.jja
    public oja copy(jja jjaVar) {
        super.copy(jjaVar);
        oja ojaVar = (oja) jjaVar;
        this.y = ojaVar.y;
        this.z = ojaVar.z;
        this.A = ojaVar.A;
        this.B = ojaVar.B;
        this.C = ojaVar.C;
        this.D = ojaVar.D;
        this.E = ojaVar.E;
        this.F = ojaVar.F;
        this.G = ojaVar.G;
        this.H = ojaVar.H;
        this.I = ojaVar.I;
        this.J = ojaVar.J;
        this.K = ojaVar.K;
        this.L = ojaVar.L;
        this.P = ojaVar.P;
        this.Q = ojaVar.Q;
        return this;
    }

    @Override // defpackage.jja, defpackage.svg
    public boolean setValue(int i, float f) {
        if (i != 305) {
            return super.setValue(i, f);
        }
        this.F = f;
        return true;
    }

    @Override // defpackage.jja, defpackage.svg
    public boolean setValue(int i, String str) {
        if (i == 309) {
            this.C = str;
            return true;
        }
        if (i == 310) {
            this.B = str;
            return true;
        }
        if (i != 312) {
            return super.setValue(i, str);
        }
        this.z = str;
        return true;
    }

    @Override // defpackage.jja, defpackage.svg
    public boolean setValue(int i, boolean z) {
        if (i != 304) {
            return super.setValue(i, z);
        }
        this.L = z;
        return true;
    }
}
