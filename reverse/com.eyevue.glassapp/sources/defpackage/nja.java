package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class nja extends jja {
    public static final String Q = "KeyTimeCycle";
    public static final String R = "KeyTimeCycle";
    public static final int S = 3;
    public String y;
    public int z = -1;
    public float A = Float.NaN;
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
    public int M = 0;
    public String N = null;
    public float O = Float.NaN;
    public float P = 0.0f;

    public nja() {
        this.k = 3;
        this.l = new HashMap<>();
    }

    public void addTimeValues(HashMap<String, sag> map) {
        for (String str : map.keySet()) {
            sag sagVar = map.get(str);
            if (sagVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.D)) {
                                break;
                            } else {
                                sagVar.setPoint(this.h, this.D, this.O, this.M, this.P);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.E)) {
                                break;
                            } else {
                                sagVar.setPoint(this.h, this.E, this.O, this.M, this.P);
                                break;
                            }
                            break;
                        case "rotationZ":
                            if (Float.isNaN(this.C)) {
                                break;
                            } else {
                                sagVar.setPoint(this.h, this.C, this.O, this.M, this.P);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.I)) {
                                break;
                            } else {
                                sagVar.setPoint(this.h, this.I, this.O, this.M, this.P);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.J)) {
                                break;
                            } else {
                                sagVar.setPoint(this.h, this.J, this.O, this.M, this.P);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.K)) {
                                break;
                            } else {
                                sagVar.setPoint(this.h, this.K, this.O, this.M, this.P);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.L)) {
                                break;
                            } else {
                                sagVar.setPoint(this.h, this.L, this.O, this.M, this.P);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.G)) {
                                break;
                            } else {
                                sagVar.setPoint(this.h, this.G, this.O, this.M, this.P);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.H)) {
                                break;
                            } else {
                                sagVar.setPoint(this.h, this.H, this.O, this.M, this.P);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.K)) {
                                break;
                            } else {
                                sagVar.setPoint(this.h, this.K, this.O, this.M, this.P);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.A)) {
                                break;
                            } else {
                                sagVar.setPoint(this.h, this.A, this.O, this.M, this.P);
                                break;
                            }
                            break;
                        case "pathRotate":
                            if (Float.isNaN(this.F)) {
                                break;
                            } else {
                                sagVar.setPoint(this.h, this.F, this.O, this.M, this.P);
                                break;
                            }
                            break;
                        default:
                            g9h.loge("KeyTimeCycles", "UNKNOWN addValues \"" + str + "\"");
                            break;
                    }
                } else {
                    qd3 qd3Var = this.l.get(str.substring(7));
                    if (qd3Var != null) {
                        ((sag.b) sagVar).setPoint(this.h, qd3Var, this.O, this.M, this.P);
                    }
                }
            }
        }
    }

    @Override // defpackage.jja
    public void addValues(HashMap<String, acf> map) {
    }

    @Override // defpackage.jja
    public void getAttributeNames(HashSet<String> hashSet) {
        if (!Float.isNaN(this.A)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.B)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.C)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.D)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.E)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.G)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.H)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.F)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.I)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.J)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.K)) {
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
        return svg.c.getId(str);
    }

    @Override // defpackage.jja, defpackage.svg
    public boolean setValue(int i, int i2) {
        if (i == 100) {
            this.h = i2;
            return true;
        }
        if (i != 421) {
            return super.setValue(i, i2);
        }
        this.M = i2;
        return true;
    }

    @Override // defpackage.jja
    public jja clone() {
        return new nja().copy((jja) this);
    }

    @Override // defpackage.jja
    public nja copy(jja jjaVar) {
        super.copy(jjaVar);
        nja njaVar = (nja) jjaVar;
        this.y = njaVar.y;
        this.z = njaVar.z;
        this.M = njaVar.M;
        this.O = njaVar.O;
        this.P = njaVar.P;
        this.L = njaVar.L;
        this.A = njaVar.A;
        this.B = njaVar.B;
        this.C = njaVar.C;
        this.F = njaVar.F;
        this.D = njaVar.D;
        this.E = njaVar.E;
        this.G = njaVar.G;
        this.H = njaVar.H;
        this.I = njaVar.I;
        this.J = njaVar.J;
        this.K = njaVar.K;
        return this;
    }

    @Override // defpackage.jja, defpackage.svg
    public boolean setValue(int i, float f) {
        if (i == 315) {
            this.L = c(Float.valueOf(f));
            return true;
        }
        if (i == 401) {
            this.z = d(Float.valueOf(f));
            return true;
        }
        if (i == 403) {
            this.A = f;
            return true;
        }
        if (i == 416) {
            this.F = c(Float.valueOf(f));
            return true;
        }
        if (i == 423) {
            this.O = c(Float.valueOf(f));
            return true;
        }
        if (i != 424) {
            switch (i) {
                case 304:
                    this.I = c(Float.valueOf(f));
                    return true;
                case 305:
                    this.J = c(Float.valueOf(f));
                    return true;
                case 306:
                    this.K = c(Float.valueOf(f));
                    return true;
                case 307:
                    this.B = c(Float.valueOf(f));
                    return true;
                case 308:
                    this.D = c(Float.valueOf(f));
                    return true;
                case 309:
                    this.E = c(Float.valueOf(f));
                    return true;
                case 310:
                    this.C = c(Float.valueOf(f));
                    return true;
                case 311:
                    this.G = c(Float.valueOf(f));
                    return true;
                case 312:
                    this.H = c(Float.valueOf(f));
                    return true;
                default:
                    return super.setValue(i, f);
            }
        }
        this.P = c(Float.valueOf(f));
        return true;
    }

    @Override // defpackage.jja, defpackage.svg
    public boolean setValue(int i, String str) {
        if (i == 420) {
            this.y = str;
            return true;
        }
        if (i != 421) {
            return super.setValue(i, str);
        }
        this.M = 7;
        this.N = str;
        return true;
    }

    @Override // defpackage.jja, defpackage.svg
    public boolean setValue(int i, boolean z) {
        return super.setValue(i, z);
    }
}
