package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class se8 extends ld8 {
    public static final String V = "KeyTimeCycle";
    public static final String W = "KeyTimeCycle";
    public static final String X = "wavePeriod";
    public static final String Y = "waveOffset";
    public static final String Z = "waveShape";
    public static final int a0 = 0;
    public static final int b0 = 1;
    public static final int c0 = 2;
    public static final int d0 = 3;
    public static final int e0 = 4;
    public static final int f0 = 5;
    public static final int g0 = 6;
    public static final int h0 = 3;
    public String D;
    public int E = -1;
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
    public int R = 0;
    public String S = null;
    public float T = Float.NaN;
    public float U = 0.0f;

    public static class a {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 4;
        public static final int d = 5;
        public static final int e = 6;
        public static final int f = 8;
        public static final int g = 7;
        public static final int h = 9;
        public static final int i = 10;
        public static final int j = 12;
        public static final int k = 13;
        public static final int l = 14;
        public static final int m = 15;
        public static final int n = 16;
        public static final int o = 17;
        public static final int p = 18;
        public static final int q = 19;
        public static final int r = 20;
        public static final int s = 21;
        public static SparseIntArray t;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            t = sparseIntArray;
            sparseIntArray.append(R.styleable.KeyTimeCycle_android_alpha, 1);
            t.append(R.styleable.KeyTimeCycle_android_elevation, 2);
            t.append(R.styleable.KeyTimeCycle_android_rotation, 4);
            t.append(R.styleable.KeyTimeCycle_android_rotationX, 5);
            t.append(R.styleable.KeyTimeCycle_android_rotationY, 6);
            t.append(R.styleable.KeyTimeCycle_android_scaleX, 7);
            t.append(R.styleable.KeyTimeCycle_transitionPathRotate, 8);
            t.append(R.styleable.KeyTimeCycle_transitionEasing, 9);
            t.append(R.styleable.KeyTimeCycle_motionTarget, 10);
            t.append(R.styleable.KeyTimeCycle_framePosition, 12);
            t.append(R.styleable.KeyTimeCycle_curveFit, 13);
            t.append(R.styleable.KeyTimeCycle_android_scaleY, 14);
            t.append(R.styleable.KeyTimeCycle_android_translationX, 15);
            t.append(R.styleable.KeyTimeCycle_android_translationY, 16);
            t.append(R.styleable.KeyTimeCycle_android_translationZ, 17);
            t.append(R.styleable.KeyTimeCycle_motionProgress, 18);
            t.append(R.styleable.KeyTimeCycle_wavePeriod, 20);
            t.append(R.styleable.KeyTimeCycle_waveOffset, 21);
            t.append(R.styleable.KeyTimeCycle_waveShape, 19);
        }

        private a() {
        }

        public static void read(se8 c2, TypedArray a2) {
            int indexCount = a2.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = a2.getIndex(i2);
                switch (t.get(index)) {
                    case 1:
                        c2.F = a2.getFloat(index, c2.F);
                        break;
                    case 2:
                        c2.G = a2.getDimension(index, c2.G);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(index) + fw8.c + t.get(index));
                        break;
                    case 4:
                        c2.H = a2.getFloat(index, c2.H);
                        break;
                    case 5:
                        c2.I = a2.getFloat(index, c2.I);
                        break;
                    case 6:
                        c2.J = a2.getFloat(index, c2.J);
                        break;
                    case 7:
                        c2.L = a2.getFloat(index, c2.L);
                        break;
                    case 8:
                        c2.K = a2.getFloat(index, c2.K);
                        break;
                    case 9:
                        c2.D = a2.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.l3) {
                            int resourceId = a2.getResourceId(index, c2.b);
                            c2.b = resourceId;
                            if (resourceId == -1) {
                                c2.c = a2.getString(index);
                            }
                        } else if (a2.peekValue(index).type == 3) {
                            c2.c = a2.getString(index);
                        } else {
                            c2.b = a2.getResourceId(index, c2.b);
                        }
                        break;
                    case 12:
                        c2.a = a2.getInt(index, c2.a);
                        break;
                    case 13:
                        c2.E = a2.getInteger(index, c2.E);
                        break;
                    case 14:
                        c2.M = a2.getFloat(index, c2.M);
                        break;
                    case 15:
                        c2.N = a2.getDimension(index, c2.N);
                        break;
                    case 16:
                        c2.O = a2.getDimension(index, c2.O);
                        break;
                    case 17:
                        c2.P = a2.getDimension(index, c2.P);
                        break;
                    case 18:
                        c2.Q = a2.getFloat(index, c2.Q);
                        break;
                    case 19:
                        if (a2.peekValue(index).type == 3) {
                            c2.S = a2.getString(index);
                            c2.R = 7;
                        } else {
                            c2.R = a2.getInt(index, c2.R);
                        }
                        break;
                    case 20:
                        c2.T = a2.getFloat(index, c2.T);
                        break;
                    case 21:
                        if (a2.peekValue(index).type == 5) {
                            c2.U = a2.getDimension(index, c2.U);
                        } else {
                            c2.U = a2.getFloat(index, c2.U);
                        }
                        break;
                }
            }
        }
    }

    public se8() {
        this.d = 3;
        this.e = new HashMap<>();
    }

    public void addTimeValues(HashMap<String, bjh> splines) {
        for (String str : splines.keySet()) {
            bjh bjhVar = splines.get(str);
            if (bjhVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.I)) {
                                break;
                            } else {
                                bjhVar.setPoint(this.a, this.I, this.T, this.R, this.U);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.J)) {
                                break;
                            } else {
                                bjhVar.setPoint(this.a, this.J, this.T, this.R, this.U);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.N)) {
                                break;
                            } else {
                                bjhVar.setPoint(this.a, this.N, this.T, this.R, this.U);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.O)) {
                                break;
                            } else {
                                bjhVar.setPoint(this.a, this.O, this.T, this.R, this.U);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.P)) {
                                break;
                            } else {
                                bjhVar.setPoint(this.a, this.P, this.T, this.R, this.U);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.Q)) {
                                break;
                            } else {
                                bjhVar.setPoint(this.a, this.Q, this.T, this.R, this.U);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.L)) {
                                break;
                            } else {
                                bjhVar.setPoint(this.a, this.L, this.T, this.R, this.U);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.M)) {
                                break;
                            } else {
                                bjhVar.setPoint(this.a, this.M, this.T, this.R, this.U);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.H)) {
                                break;
                            } else {
                                bjhVar.setPoint(this.a, this.H, this.T, this.R, this.U);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.G)) {
                                break;
                            } else {
                                bjhVar.setPoint(this.a, this.G, this.T, this.R, this.U);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.K)) {
                                break;
                            } else {
                                bjhVar.setPoint(this.a, this.K, this.T, this.R, this.U);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.F)) {
                                break;
                            } else {
                                bjhVar.setPoint(this.a, this.F, this.T, this.R, this.U);
                                break;
                            }
                            break;
                        default:
                            Log.e("KeyTimeCycles", "UNKNOWN addValues \"" + str + "\"");
                            break;
                    }
                } else {
                    androidx.constraintlayout.widget.a aVar = this.e.get(str.substring(7));
                    if (aVar != null) {
                        ((bjh.b) bjhVar).setPoint(this.a, aVar, this.T, this.R, this.U);
                    }
                }
            }
        }
    }

    @Override // defpackage.ld8
    public void addValues(HashMap<String, tih> splines) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override // defpackage.ld8
    public ld8 copy(ld8 src) {
        super.copy(src);
        se8 se8Var = (se8) src;
        this.D = se8Var.D;
        this.E = se8Var.E;
        this.R = se8Var.R;
        this.T = se8Var.T;
        this.U = se8Var.U;
        this.Q = se8Var.Q;
        this.F = se8Var.F;
        this.G = se8Var.G;
        this.H = se8Var.H;
        this.K = se8Var.K;
        this.I = se8Var.I;
        this.J = se8Var.J;
        this.L = se8Var.L;
        this.M = se8Var.M;
        this.N = se8Var.N;
        this.O = se8Var.O;
        this.P = se8Var.P;
        return this;
    }

    @Override // defpackage.ld8
    public void getAttributeNames(HashSet<String> attributes) {
        if (!Float.isNaN(this.F)) {
            attributes.add("alpha");
        }
        if (!Float.isNaN(this.G)) {
            attributes.add("elevation");
        }
        if (!Float.isNaN(this.H)) {
            attributes.add(ld8.i);
        }
        if (!Float.isNaN(this.I)) {
            attributes.add("rotationX");
        }
        if (!Float.isNaN(this.J)) {
            attributes.add("rotationY");
        }
        if (!Float.isNaN(this.N)) {
            attributes.add("translationX");
        }
        if (!Float.isNaN(this.O)) {
            attributes.add("translationY");
        }
        if (!Float.isNaN(this.P)) {
            attributes.add("translationZ");
        }
        if (!Float.isNaN(this.K)) {
            attributes.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.L)) {
            attributes.add("scaleX");
        }
        if (!Float.isNaN(this.M)) {
            attributes.add("scaleY");
        }
        if (!Float.isNaN(this.Q)) {
            attributes.add("progress");
        }
        if (this.e.size() > 0) {
            Iterator<String> it = this.e.keySet().iterator();
            while (it.hasNext()) {
                attributes.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // defpackage.ld8
    public void load(Context context, AttributeSet attrs) {
        a.read(this, context.obtainStyledAttributes(attrs, R.styleable.KeyTimeCycle));
    }

    @Override // defpackage.ld8
    public void setInterpolation(HashMap<String, Integer> interpolation) {
        if (this.E == -1) {
            return;
        }
        if (!Float.isNaN(this.F)) {
            interpolation.put("alpha", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.G)) {
            interpolation.put("elevation", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.H)) {
            interpolation.put(ld8.i, Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.I)) {
            interpolation.put("rotationX", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.J)) {
            interpolation.put("rotationY", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.N)) {
            interpolation.put("translationX", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.O)) {
            interpolation.put("translationY", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.P)) {
            interpolation.put("translationZ", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.K)) {
            interpolation.put("transitionPathRotate", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.L)) {
            interpolation.put("scaleX", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.L)) {
            interpolation.put("scaleY", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.Q)) {
            interpolation.put("progress", Integer.valueOf(this.E));
        }
        if (this.e.size() > 0) {
            Iterator<String> it = this.e.keySet().iterator();
            while (it.hasNext()) {
                interpolation.put("CUSTOM," + it.next(), Integer.valueOf(this.E));
            }
        }
    }

    @Override // defpackage.ld8
    public void setValue(String tag, Object value) {
        tag.hashCode();
        switch (tag) {
            case "motionProgress":
                this.Q = c(value);
                break;
            case "transitionEasing":
                this.D = value.toString();
                break;
            case "rotationX":
                this.I = c(value);
                break;
            case "rotationY":
                this.J = c(value);
                break;
            case "translationX":
                this.N = c(value);
                break;
            case "translationY":
                this.O = c(value);
                break;
            case "translationZ":
                this.P = c(value);
                break;
            case "scaleX":
                this.L = c(value);
                break;
            case "scaleY":
                this.M = c(value);
                break;
            case "rotation":
                this.H = c(value);
                break;
            case "elevation":
                this.G = c(value);
                break;
            case "transitionPathRotate":
                this.K = c(value);
                break;
            case "alpha":
                this.F = c(value);
                break;
            case "waveOffset":
                this.U = c(value);
                break;
            case "wavePeriod":
                this.T = c(value);
                break;
            case "curveFit":
                this.E = d(value);
                break;
            case "waveShape":
                if (!(value instanceof Integer)) {
                    this.R = 7;
                    this.S = value.toString();
                    break;
                } else {
                    this.R = d(value);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ld8
    public ld8 clone() {
        return new se8().copy(this);
    }
}
