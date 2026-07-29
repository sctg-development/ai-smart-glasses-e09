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
public class nd8 extends ld8 {
    public static final String U = "KeyAttribute";
    public static final String V = "KeyAttributes";
    public static final boolean W = false;
    public static final int X = 1;
    public String D;
    public int E = -1;
    public boolean F = false;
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
    public float R = Float.NaN;
    public float S = Float.NaN;
    public float T = Float.NaN;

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
        public static SparseIntArray s;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            s = sparseIntArray;
            sparseIntArray.append(R.styleable.KeyAttribute_android_alpha, 1);
            s.append(R.styleable.KeyAttribute_android_elevation, 2);
            s.append(R.styleable.KeyAttribute_android_rotation, 4);
            s.append(R.styleable.KeyAttribute_android_rotationX, 5);
            s.append(R.styleable.KeyAttribute_android_rotationY, 6);
            s.append(R.styleable.KeyAttribute_android_transformPivotX, 19);
            s.append(R.styleable.KeyAttribute_android_transformPivotY, 20);
            s.append(R.styleable.KeyAttribute_android_scaleX, 7);
            s.append(R.styleable.KeyAttribute_transitionPathRotate, 8);
            s.append(R.styleable.KeyAttribute_transitionEasing, 9);
            s.append(R.styleable.KeyAttribute_motionTarget, 10);
            s.append(R.styleable.KeyAttribute_framePosition, 12);
            s.append(R.styleable.KeyAttribute_curveFit, 13);
            s.append(R.styleable.KeyAttribute_android_scaleY, 14);
            s.append(R.styleable.KeyAttribute_android_translationX, 15);
            s.append(R.styleable.KeyAttribute_android_translationY, 16);
            s.append(R.styleable.KeyAttribute_android_translationZ, 17);
            s.append(R.styleable.KeyAttribute_motionProgress, 18);
        }

        private a() {
        }

        public static void read(nd8 c2, TypedArray a2) {
            int indexCount = a2.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = a2.getIndex(i2);
                switch (s.get(index)) {
                    case 1:
                        c2.G = a2.getFloat(index, c2.G);
                        break;
                    case 2:
                        c2.H = a2.getDimension(index, c2.H);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + fw8.c + s.get(index));
                        break;
                    case 4:
                        c2.I = a2.getFloat(index, c2.I);
                        break;
                    case 5:
                        c2.J = a2.getFloat(index, c2.J);
                        break;
                    case 6:
                        c2.K = a2.getFloat(index, c2.K);
                        break;
                    case 7:
                        c2.O = a2.getFloat(index, c2.O);
                        break;
                    case 8:
                        c2.N = a2.getFloat(index, c2.N);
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
                        c2.P = a2.getFloat(index, c2.P);
                        break;
                    case 15:
                        c2.Q = a2.getDimension(index, c2.Q);
                        break;
                    case 16:
                        c2.R = a2.getDimension(index, c2.R);
                        break;
                    case 17:
                        c2.S = a2.getDimension(index, c2.S);
                        break;
                    case 18:
                        c2.T = a2.getFloat(index, c2.T);
                        break;
                    case 19:
                        c2.L = a2.getDimension(index, c2.L);
                        break;
                    case 20:
                        c2.M = a2.getDimension(index, c2.M);
                        break;
                }
            }
        }
    }

    public nd8() {
        this.d = 1;
        this.e = new HashMap<>();
    }

    public int J() {
        return this.E;
    }

    @Override // defpackage.ld8
    public void addValues(HashMap<String, tih> splines) {
        for (String str : splines.keySet()) {
            tih tihVar = splines.get(str);
            if (tihVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.J)) {
                                break;
                            } else {
                                tihVar.setPoint(this.a, this.J);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.K)) {
                                break;
                            } else {
                                tihVar.setPoint(this.a, this.K);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.Q)) {
                                break;
                            } else {
                                tihVar.setPoint(this.a, this.Q);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.R)) {
                                break;
                            } else {
                                tihVar.setPoint(this.a, this.R);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.S)) {
                                break;
                            } else {
                                tihVar.setPoint(this.a, this.S);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.T)) {
                                break;
                            } else {
                                tihVar.setPoint(this.a, this.T);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.O)) {
                                break;
                            } else {
                                tihVar.setPoint(this.a, this.O);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.P)) {
                                break;
                            } else {
                                tihVar.setPoint(this.a, this.P);
                                break;
                            }
                            break;
                        case "transformPivotX":
                            if (Float.isNaN(this.J)) {
                                break;
                            } else {
                                tihVar.setPoint(this.a, this.L);
                                break;
                            }
                            break;
                        case "transformPivotY":
                            if (Float.isNaN(this.K)) {
                                break;
                            } else {
                                tihVar.setPoint(this.a, this.M);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.I)) {
                                break;
                            } else {
                                tihVar.setPoint(this.a, this.I);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.H)) {
                                break;
                            } else {
                                tihVar.setPoint(this.a, this.H);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.N)) {
                                break;
                            } else {
                                tihVar.setPoint(this.a, this.N);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.G)) {
                                break;
                            } else {
                                tihVar.setPoint(this.a, this.G);
                                break;
                            }
                            break;
                    }
                } else {
                    androidx.constraintlayout.widget.a aVar = this.e.get(str.substring(7));
                    if (aVar != null) {
                        ((tih.b) tihVar).setPoint(this.a, aVar);
                    }
                }
            }
        }
    }

    @Override // defpackage.ld8
    public ld8 copy(ld8 src) {
        super.copy(src);
        nd8 nd8Var = (nd8) src;
        this.E = nd8Var.E;
        this.F = nd8Var.F;
        this.G = nd8Var.G;
        this.H = nd8Var.H;
        this.I = nd8Var.I;
        this.J = nd8Var.J;
        this.K = nd8Var.K;
        this.L = nd8Var.L;
        this.M = nd8Var.M;
        this.N = nd8Var.N;
        this.O = nd8Var.O;
        this.P = nd8Var.P;
        this.Q = nd8Var.Q;
        this.R = nd8Var.R;
        this.S = nd8Var.S;
        this.T = nd8Var.T;
        return this;
    }

    @Override // defpackage.ld8
    public void getAttributeNames(HashSet<String> attributes) {
        if (!Float.isNaN(this.G)) {
            attributes.add("alpha");
        }
        if (!Float.isNaN(this.H)) {
            attributes.add("elevation");
        }
        if (!Float.isNaN(this.I)) {
            attributes.add(ld8.i);
        }
        if (!Float.isNaN(this.J)) {
            attributes.add("rotationX");
        }
        if (!Float.isNaN(this.K)) {
            attributes.add("rotationY");
        }
        if (!Float.isNaN(this.L)) {
            attributes.add(ld8.l);
        }
        if (!Float.isNaN(this.M)) {
            attributes.add(ld8.m);
        }
        if (!Float.isNaN(this.Q)) {
            attributes.add("translationX");
        }
        if (!Float.isNaN(this.R)) {
            attributes.add("translationY");
        }
        if (!Float.isNaN(this.S)) {
            attributes.add("translationZ");
        }
        if (!Float.isNaN(this.N)) {
            attributes.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.O)) {
            attributes.add("scaleX");
        }
        if (!Float.isNaN(this.P)) {
            attributes.add("scaleY");
        }
        if (!Float.isNaN(this.T)) {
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
        a.read(this, context.obtainStyledAttributes(attrs, R.styleable.KeyAttribute));
    }

    @Override // defpackage.ld8
    public void setInterpolation(HashMap<String, Integer> interpolation) {
        if (this.E == -1) {
            return;
        }
        if (!Float.isNaN(this.G)) {
            interpolation.put("alpha", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.H)) {
            interpolation.put("elevation", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.I)) {
            interpolation.put(ld8.i, Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.J)) {
            interpolation.put("rotationX", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.K)) {
            interpolation.put("rotationY", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.L)) {
            interpolation.put(ld8.l, Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.M)) {
            interpolation.put(ld8.m, Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.Q)) {
            interpolation.put("translationX", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.R)) {
            interpolation.put("translationY", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.S)) {
            interpolation.put("translationZ", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.N)) {
            interpolation.put("transitionPathRotate", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.O)) {
            interpolation.put("scaleX", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.P)) {
            interpolation.put("scaleY", Integer.valueOf(this.E));
        }
        if (!Float.isNaN(this.T)) {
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
                this.T = c(value);
                break;
            case "transitionEasing":
                this.D = value.toString();
                break;
            case "rotationX":
                this.J = c(value);
                break;
            case "rotationY":
                this.K = c(value);
                break;
            case "translationX":
                this.Q = c(value);
                break;
            case "translationY":
                this.R = c(value);
                break;
            case "translationZ":
                this.S = c(value);
                break;
            case "scaleX":
                this.O = c(value);
                break;
            case "scaleY":
                this.P = c(value);
                break;
            case "transformPivotX":
                this.L = c(value);
                break;
            case "transformPivotY":
                this.M = c(value);
                break;
            case "rotation":
                this.I = c(value);
                break;
            case "elevation":
                this.H = c(value);
                break;
            case "transitionPathRotate":
                this.N = c(value);
                break;
            case "alpha":
                this.G = c(value);
                break;
            case "curveFit":
                this.E = d(value);
                break;
            case "visibility":
                this.F = b(value);
                break;
        }
    }

    @Override // defpackage.ld8
    public ld8 clone() {
        return new nd8().copy(this);
    }
}
