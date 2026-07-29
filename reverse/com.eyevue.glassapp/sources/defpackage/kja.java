package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class kja extends jja {
    public static final String P = "KeyAttribute";
    public static final String Q = "KeyAttributes";
    public static final boolean R = false;
    public static final int S = 1;
    public String y;
    public int z = -1;
    public int A = 0;
    public float B = Float.NaN;
    public float C = Float.NaN;
    public float D = Float.NaN;
    public float E = Float.NaN;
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

    public kja() {
        this.k = 1;
        this.l = new HashMap<>();
    }

    private float getFloatValue(int i) {
        if (i == 100) {
            return this.h;
        }
        switch (i) {
            case 303:
                return this.B;
            case 304:
                return this.L;
            case 305:
                return this.M;
            case 306:
                return this.N;
            case 307:
                return this.C;
            case 308:
                return this.E;
            case 309:
                return this.F;
            case 310:
                return this.D;
            case 311:
                return this.J;
            case 312:
                return this.K;
            case 313:
                return this.G;
            case 314:
                return this.H;
            case 315:
                return this.O;
            case svg.a.q /* 316 */:
                return this.I;
            default:
                return Float.NaN;
        }
    }

    @Override // defpackage.jja
    public void addValues(HashMap<String, acf> map) {
        for (String str : map.keySet()) {
            acf acfVar = map.get(str);
            if (acfVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.E)) {
                                break;
                            } else {
                                acfVar.setPoint(this.h, this.E);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.F)) {
                                break;
                            } else {
                                acfVar.setPoint(this.h, this.F);
                                break;
                            }
                            break;
                        case "rotationZ":
                            if (Float.isNaN(this.D)) {
                                break;
                            } else {
                                acfVar.setPoint(this.h, this.D);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.L)) {
                                break;
                            } else {
                                acfVar.setPoint(this.h, this.L);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.M)) {
                                break;
                            } else {
                                acfVar.setPoint(this.h, this.M);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.N)) {
                                break;
                            } else {
                                acfVar.setPoint(this.h, this.N);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.O)) {
                                break;
                            } else {
                                acfVar.setPoint(this.h, this.O);
                                break;
                            }
                            break;
                        case "pivotX":
                            if (Float.isNaN(this.E)) {
                                break;
                            } else {
                                acfVar.setPoint(this.h, this.G);
                                break;
                            }
                            break;
                        case "pivotY":
                            if (Float.isNaN(this.F)) {
                                break;
                            } else {
                                acfVar.setPoint(this.h, this.H);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.J)) {
                                break;
                            } else {
                                acfVar.setPoint(this.h, this.J);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.K)) {
                                break;
                            } else {
                                acfVar.setPoint(this.h, this.K);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.C)) {
                                break;
                            } else {
                                acfVar.setPoint(this.h, this.C);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.B)) {
                                break;
                            } else {
                                acfVar.setPoint(this.h, this.B);
                                break;
                            }
                            break;
                        case "pathRotate":
                            if (Float.isNaN(this.I)) {
                                break;
                            } else {
                                acfVar.setPoint(this.h, this.I);
                                break;
                            }
                            break;
                        default:
                            System.err.println("not supported by KeyAttributes " + str);
                            break;
                    }
                } else {
                    qd3 qd3Var = this.l.get(str.substring(7));
                    if (qd3Var != null) {
                        ((acf.c) acfVar).setPoint(this.h, qd3Var);
                    }
                }
            }
        }
    }

    @Override // defpackage.jja
    public void getAttributeNames(HashSet<String> hashSet) {
        if (!Float.isNaN(this.B)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.C)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.D)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.E)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.F)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.G)) {
            hashSet.add("pivotX");
        }
        if (!Float.isNaN(this.H)) {
            hashSet.add("pivotY");
        }
        if (!Float.isNaN(this.L)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.M)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.N)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.I)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.J)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.K)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.O)) {
            hashSet.add("progress");
        }
        if (this.l.size() > 0) {
            Iterator<String> it = this.l.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    public int getCurveFit() {
        return this.z;
    }

    @Override // defpackage.svg
    public int getId(String str) {
        return svg.a.getId(str);
    }

    public void printAttributes() {
        HashSet<String> hashSet = new HashSet<>();
        getAttributeNames(hashSet);
        System.out.println(" ------------- " + this.h + " -------------");
        String[] strArr = (String[]) hashSet.toArray(new String[0]);
        for (int i = 0; i < strArr.length; i++) {
            int id = svg.a.getId(strArr[i]);
            System.out.println(strArr[i] + j9h.c + getFloatValue(id));
        }
    }

    @Override // defpackage.jja
    public void setInterpolation(HashMap<String, Integer> map) {
        if (!Float.isNaN(this.B)) {
            map.put("alpha", Integer.valueOf(this.z));
        }
        if (!Float.isNaN(this.C)) {
            map.put("elevation", Integer.valueOf(this.z));
        }
        if (!Float.isNaN(this.D)) {
            map.put("rotationZ", Integer.valueOf(this.z));
        }
        if (!Float.isNaN(this.E)) {
            map.put("rotationX", Integer.valueOf(this.z));
        }
        if (!Float.isNaN(this.F)) {
            map.put("rotationY", Integer.valueOf(this.z));
        }
        if (!Float.isNaN(this.G)) {
            map.put("pivotX", Integer.valueOf(this.z));
        }
        if (!Float.isNaN(this.H)) {
            map.put("pivotY", Integer.valueOf(this.z));
        }
        if (!Float.isNaN(this.L)) {
            map.put("translationX", Integer.valueOf(this.z));
        }
        if (!Float.isNaN(this.M)) {
            map.put("translationY", Integer.valueOf(this.z));
        }
        if (!Float.isNaN(this.N)) {
            map.put("translationZ", Integer.valueOf(this.z));
        }
        if (!Float.isNaN(this.I)) {
            map.put("pathRotate", Integer.valueOf(this.z));
        }
        if (!Float.isNaN(this.J)) {
            map.put("scaleX", Integer.valueOf(this.z));
        }
        if (!Float.isNaN(this.K)) {
            map.put("scaleY", Integer.valueOf(this.z));
        }
        if (!Float.isNaN(this.O)) {
            map.put("progress", Integer.valueOf(this.z));
        }
        if (this.l.size() > 0) {
            Iterator<String> it = this.l.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + it.next(), Integer.valueOf(this.z));
            }
        }
    }

    @Override // defpackage.jja, defpackage.svg
    public boolean setValue(int i, int i2) {
        if (i == 100) {
            this.h = i2;
            return true;
        }
        if (i == 301) {
            this.z = i2;
            return true;
        }
        if (i == 302) {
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
    public boolean setValue(int i, float f) {
        if (i != 100) {
            switch (i) {
                case 303:
                    this.B = f;
                    return true;
                case 304:
                    this.L = f;
                    return true;
                case 305:
                    this.M = f;
                    return true;
                case 306:
                    this.N = f;
                    return true;
                case 307:
                    this.C = f;
                    return true;
                case 308:
                    this.E = f;
                    return true;
                case 309:
                    this.F = f;
                    return true;
                case 310:
                    this.D = f;
                    return true;
                case 311:
                    this.J = f;
                    return true;
                case 312:
                    this.K = f;
                    return true;
                case 313:
                    this.G = f;
                    return true;
                case 314:
                    this.H = f;
                    return true;
                case 315:
                    this.O = f;
                    return true;
                case svg.a.q /* 316 */:
                    this.I = f;
                    return true;
                default:
                    return super.setValue(i, f);
            }
        }
        this.I = f;
        return true;
    }

    @Override // defpackage.jja, defpackage.svg
    public boolean setValue(int i, String str) {
        if (i == 101) {
            this.j = str;
            return true;
        }
        if (i != 317) {
            return super.setValue(i, str);
        }
        this.y = str;
        return true;
    }
}
