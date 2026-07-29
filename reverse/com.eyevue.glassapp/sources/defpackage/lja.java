package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class lja extends jja {
    public static final String R = "KeyCycle";
    public static final String S = "KeyCycle";
    public static final String T = "wavePeriod";
    public static final String U = "waveOffset";
    public static final String V = "wavePhase";
    public static final String W = "waveShape";
    public static final int X = 0;
    public static final int Y = 1;
    public static final int Z = 2;
    public static final int a0 = 3;
    public static final int b0 = 4;
    public static final int c0 = 5;
    public static final int d0 = 6;
    public static final int e0 = 4;
    public String y = null;
    public int z = 0;
    public int A = -1;
    public String B = null;
    public float C = Float.NaN;
    public float D = 0.0f;
    public float E = 0.0f;
    public float F = Float.NaN;
    public float G = Float.NaN;
    public float H = Float.NaN;
    public float I = Float.NaN;
    public float J = Float.NaN;
    public float K = Float.NaN;
    public float L = Float.NaN;
    public float M = Float.NaN;
    public float N = Float.NaN;
    public float O = Float.NaN;
    public float P = Float.NaN;
    public float Q = Float.NaN;

    public lja() {
        this.k = 4;
        this.l = new HashMap<>();
    }

    public void addCycleValues(HashMap<String, rd8> map) {
        rd8 rd8Var;
        rd8 rd8Var2;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                qd3 qd3Var = this.l.get(str.substring(7));
                if (qd3Var != null && qd3Var.getType() == 901 && (rd8Var = map.get(str)) != null) {
                    rd8Var.setPoint(this.h, this.A, this.B, -1, this.C, this.D, this.E, qd3Var.getValueToInterpolate(), qd3Var);
                }
            } else {
                float value = getValue(str);
                if (!Float.isNaN(value) && (rd8Var2 = map.get(str)) != null) {
                    rd8Var2.setPoint(this.h, this.A, this.B, -1, this.C, this.D, this.E, value);
                }
            }
        }
    }

    @Override // defpackage.jja
    public void addValues(HashMap<String, acf> map) {
    }

    public void dump() {
        System.out.println("MotionKeyCycle{mWaveShape=" + this.A + ", mWavePeriod=" + this.C + ", mWaveOffset=" + this.D + ", mWavePhase=" + this.E + ", mRotation=" + this.I + '}');
    }

    @Override // defpackage.jja
    public void getAttributeNames(HashSet<String> hashSet) {
        if (!Float.isNaN(this.G)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.H)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.I)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.K)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.L)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.M)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.N)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.J)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.O)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.P)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.Q)) {
            hashSet.add("translationZ");
        }
        if (this.l.size() > 0) {
            Iterator<String> it = this.l.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // defpackage.svg
    public int getId(String str) {
        str.hashCode();
        switch (str) {
            case "customWave":
                return svg.c.t;
            case "easing":
                return 420;
            case "rotationX":
                return 308;
            case "rotationY":
                return 309;
            case "rotationZ":
                return 310;
            case "translationX":
                return 304;
            case "translationY":
                return 305;
            case "translationZ":
                return 306;
            case "offset":
                return svg.c.v;
            case "progress":
                return 315;
            case "period":
                return svg.c.u;
            case "pivotX":
                return 313;
            case "pivotY":
                return 314;
            case "scaleX":
                return 311;
            case "scaleY":
                return 312;
            case "alpha":
                return 403;
            case "phase":
                return svg.c.w;
            case "curveFit":
                return 401;
            case "pathRotate":
                return 416;
            case "waveShape":
                return 421;
            case "visibility":
                return svg.c.c;
            default:
                return -1;
        }
    }

    public float getValue(String str) {
        str.hashCode();
        switch (str) {
            case "rotationX":
                return this.K;
            case "rotationY":
                return this.L;
            case "rotationZ":
                return this.I;
            case "translationX":
                return this.O;
            case "translationY":
                return this.P;
            case "translationZ":
                return this.Q;
            case "offset":
                return this.D;
            case "progress":
                return this.F;
            case "scaleX":
                return this.M;
            case "scaleY":
                return this.N;
            case "elevation":
                return this.H;
            case "alpha":
                return this.G;
            case "phase":
                return this.E;
            case "pathRotate":
                return this.J;
            default:
                return Float.NaN;
        }
    }

    public void printAttributes() {
        HashSet<String> hashSet = new HashSet<>();
        getAttributeNames(hashSet);
        g9h.log(" ------------- " + this.h + " -------------");
        g9h.log("MotionKeyCycle{Shape=" + this.A + ", Period=" + this.C + ", Offset=" + this.D + ", Phase=" + this.E + '}');
        String[] strArr = (String[]) hashSet.toArray(new String[0]);
        for (int i = 0; i < strArr.length; i++) {
            svg.a.getId(strArr[i]);
            g9h.log(strArr[i] + j9h.c + getValue(strArr[i]));
        }
    }

    @Override // defpackage.jja, defpackage.svg
    public boolean setValue(int i, int i2) {
        if (i == 401) {
            this.z = i2;
            return true;
        }
        if (i == 421) {
            this.A = i2;
            return true;
        }
        if (setValue(i, i2)) {
            return true;
        }
        return super.setValue(i, i2);
    }

    @Override // defpackage.jja
    public jja clone() {
        return null;
    }

    @Override // defpackage.jja, defpackage.svg
    public boolean setValue(int i, String str) {
        if (i == 420) {
            this.y = str;
            return true;
        }
        if (i != 422) {
            return super.setValue(i, str);
        }
        this.B = str;
        return true;
    }

    @Override // defpackage.jja, defpackage.svg
    public boolean setValue(int i, float f) {
        if (i == 315) {
            this.F = f;
            return true;
        }
        if (i == 403) {
            this.G = f;
            return true;
        }
        if (i != 416) {
            switch (i) {
                case 304:
                    this.O = f;
                    return true;
                case 305:
                    this.P = f;
                    return true;
                case 306:
                    this.Q = f;
                    return true;
                case 307:
                    this.H = f;
                    return true;
                case 308:
                    this.K = f;
                    return true;
                case 309:
                    this.L = f;
                    return true;
                case 310:
                    this.I = f;
                    return true;
                case 311:
                    this.M = f;
                    return true;
                case 312:
                    this.N = f;
                    return true;
                default:
                    switch (i) {
                        case svg.c.u /* 423 */:
                            this.C = f;
                            return true;
                        case svg.c.v /* 424 */:
                            this.D = f;
                            return true;
                        case svg.c.w /* 425 */:
                            this.E = f;
                            return true;
                        default:
                            return super.setValue(i, f);
                    }
            }
        }
        this.J = f;
        return true;
    }
}
