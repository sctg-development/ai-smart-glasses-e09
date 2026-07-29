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
public class qd8 extends ld8 {
    public static final String X = "KeyCycle";
    public static final String Y = "KeyCycle";
    public static final String Z = "wavePeriod";
    public static final String a0 = "waveOffset";
    public static final String b0 = "wavePhase";
    public static final String c0 = "waveShape";
    public static final int d0 = 0;
    public static final int e0 = 1;
    public static final int f0 = 2;
    public static final int g0 = 3;
    public static final int h0 = 4;
    public static final int i0 = 5;
    public static final int j0 = 6;
    public static final int k0 = 4;
    public String D = null;
    public int E = 0;
    public int F = -1;
    public String G = null;
    public float H = Float.NaN;
    public float I = 0.0f;
    public float J = 0.0f;
    public float K = Float.NaN;
    public int L = -1;
    public float M = Float.NaN;
    public float N = Float.NaN;
    public float O = Float.NaN;
    public float P = Float.NaN;
    public float Q = Float.NaN;
    public float R = Float.NaN;
    public float S = Float.NaN;
    public float T = Float.NaN;
    public float U = Float.NaN;
    public float V = Float.NaN;
    public float W = Float.NaN;

    public static class a {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;
        public static final int d = 4;
        public static final int e = 5;
        public static final int f = 6;
        public static final int g = 7;
        public static final int h = 8;
        public static final int i = 9;
        public static final int j = 10;
        public static final int k = 11;
        public static final int l = 12;
        public static final int m = 13;
        public static final int n = 14;
        public static final int o = 15;
        public static final int p = 16;
        public static final int q = 17;
        public static final int r = 18;
        public static final int s = 19;
        public static final int t = 20;
        public static final int u = 21;
        public static SparseIntArray v;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            v = sparseIntArray;
            sparseIntArray.append(R.styleable.KeyCycle_motionTarget, 1);
            v.append(R.styleable.KeyCycle_framePosition, 2);
            v.append(R.styleable.KeyCycle_transitionEasing, 3);
            v.append(R.styleable.KeyCycle_curveFit, 4);
            v.append(R.styleable.KeyCycle_waveShape, 5);
            v.append(R.styleable.KeyCycle_wavePeriod, 6);
            v.append(R.styleable.KeyCycle_waveOffset, 7);
            v.append(R.styleable.KeyCycle_waveVariesBy, 8);
            v.append(R.styleable.KeyCycle_android_alpha, 9);
            v.append(R.styleable.KeyCycle_android_elevation, 10);
            v.append(R.styleable.KeyCycle_android_rotation, 11);
            v.append(R.styleable.KeyCycle_android_rotationX, 12);
            v.append(R.styleable.KeyCycle_android_rotationY, 13);
            v.append(R.styleable.KeyCycle_transitionPathRotate, 14);
            v.append(R.styleable.KeyCycle_android_scaleX, 15);
            v.append(R.styleable.KeyCycle_android_scaleY, 16);
            v.append(R.styleable.KeyCycle_android_translationX, 17);
            v.append(R.styleable.KeyCycle_android_translationY, 18);
            v.append(R.styleable.KeyCycle_android_translationZ, 19);
            v.append(R.styleable.KeyCycle_motionProgress, 20);
            v.append(R.styleable.KeyCycle_wavePhase, 21);
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void read(qd8 c2, TypedArray a2) {
            int indexCount = a2.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = a2.getIndex(i2);
                switch (v.get(index)) {
                    case 1:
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
                    case 2:
                        c2.a = a2.getInt(index, c2.a);
                        break;
                    case 3:
                        c2.D = a2.getString(index);
                        break;
                    case 4:
                        c2.E = a2.getInteger(index, c2.E);
                        break;
                    case 5:
                        if (a2.peekValue(index).type == 3) {
                            c2.G = a2.getString(index);
                            c2.F = 7;
                        } else {
                            c2.F = a2.getInt(index, c2.F);
                        }
                        break;
                    case 6:
                        c2.H = a2.getFloat(index, c2.H);
                        break;
                    case 7:
                        if (a2.peekValue(index).type == 5) {
                            c2.I = a2.getDimension(index, c2.I);
                        } else {
                            c2.I = a2.getFloat(index, c2.I);
                        }
                        break;
                    case 8:
                        c2.L = a2.getInt(index, c2.L);
                        break;
                    case 9:
                        c2.M = a2.getFloat(index, c2.M);
                        break;
                    case 10:
                        c2.N = a2.getDimension(index, c2.N);
                        break;
                    case 11:
                        c2.O = a2.getFloat(index, c2.O);
                        break;
                    case 12:
                        c2.Q = a2.getFloat(index, c2.Q);
                        break;
                    case 13:
                        c2.R = a2.getFloat(index, c2.R);
                        break;
                    case 14:
                        c2.P = a2.getFloat(index, c2.P);
                        break;
                    case 15:
                        c2.S = a2.getFloat(index, c2.S);
                        break;
                    case 16:
                        c2.T = a2.getFloat(index, c2.T);
                        break;
                    case 17:
                        c2.U = a2.getDimension(index, c2.U);
                        break;
                    case 18:
                        c2.V = a2.getDimension(index, c2.V);
                        break;
                    case 19:
                        c2.W = a2.getDimension(index, c2.W);
                        break;
                    case 20:
                        c2.K = a2.getFloat(index, c2.K);
                        break;
                    case 21:
                        c2.J = a2.getFloat(index, c2.J) / 360.0f;
                        break;
                    default:
                        Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + fw8.c + v.get(index));
                        break;
                }
            }
        }
    }

    public qd8() {
        this.d = 4;
        this.e = new HashMap<>();
    }

    public void addCycleValues(HashMap<String, yhh> oscSet) {
        yhh yhhVar;
        yhh yhhVar2;
        for (String str : oscSet.keySet()) {
            if (str.startsWith("CUSTOM")) {
                androidx.constraintlayout.widget.a aVar = this.e.get(str.substring(7));
                if (aVar != null && aVar.getType() == androidx.constraintlayout.widget.a.b.FLOAT_TYPE && (yhhVar = oscSet.get(str)) != null) {
                    yhhVar.setPoint(this.a, this.F, this.G, this.L, this.H, this.I, this.J, aVar.getValueToInterpolate(), aVar);
                }
            } else {
                float value = getValue(str);
                if (!Float.isNaN(value) && (yhhVar2 = oscSet.get(str)) != null) {
                    yhhVar2.setPoint(this.a, this.F, this.G, this.L, this.H, this.I, this.J, value);
                }
            }
        }
    }

    @Override // defpackage.ld8
    public void addValues(HashMap<String, tih> splines) {
        li3.logStack("KeyCycle", "add " + splines.size() + " values", 2);
        for (String str : splines.keySet()) {
            tih tihVar = splines.get(str);
            if (tihVar != null) {
                str.hashCode();
                switch (str) {
                    case "rotationX":
                        tihVar.setPoint(this.a, this.Q);
                        break;
                    case "rotationY":
                        tihVar.setPoint(this.a, this.R);
                        break;
                    case "translationX":
                        tihVar.setPoint(this.a, this.U);
                        break;
                    case "translationY":
                        tihVar.setPoint(this.a, this.V);
                        break;
                    case "translationZ":
                        tihVar.setPoint(this.a, this.W);
                        break;
                    case "progress":
                        tihVar.setPoint(this.a, this.K);
                        break;
                    case "scaleX":
                        tihVar.setPoint(this.a, this.S);
                        break;
                    case "scaleY":
                        tihVar.setPoint(this.a, this.T);
                        break;
                    case "rotation":
                        tihVar.setPoint(this.a, this.O);
                        break;
                    case "elevation":
                        tihVar.setPoint(this.a, this.N);
                        break;
                    case "transitionPathRotate":
                        tihVar.setPoint(this.a, this.P);
                        break;
                    case "alpha":
                        tihVar.setPoint(this.a, this.M);
                        break;
                    case "waveOffset":
                        tihVar.setPoint(this.a, this.I);
                        break;
                    case "wavePhase":
                        tihVar.setPoint(this.a, this.J);
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                            break;
                        } else {
                            StringBuilder sb = new StringBuilder();
                            sb.append("  UNKNOWN  ");
                            sb.append(str);
                            break;
                        }
                        break;
                }
            }
        }
    }

    @Override // defpackage.ld8
    public ld8 copy(ld8 src) {
        super.copy(src);
        qd8 qd8Var = (qd8) src;
        this.D = qd8Var.D;
        this.E = qd8Var.E;
        this.F = qd8Var.F;
        this.G = qd8Var.G;
        this.H = qd8Var.H;
        this.I = qd8Var.I;
        this.J = qd8Var.J;
        this.K = qd8Var.K;
        this.L = qd8Var.L;
        this.M = qd8Var.M;
        this.N = qd8Var.N;
        this.O = qd8Var.O;
        this.P = qd8Var.P;
        this.Q = qd8Var.Q;
        this.R = qd8Var.R;
        this.S = qd8Var.S;
        this.T = qd8Var.T;
        this.U = qd8Var.U;
        this.V = qd8Var.V;
        this.W = qd8Var.W;
        return this;
    }

    @Override // defpackage.ld8
    public void getAttributeNames(HashSet<String> attributes) {
        if (!Float.isNaN(this.M)) {
            attributes.add("alpha");
        }
        if (!Float.isNaN(this.N)) {
            attributes.add("elevation");
        }
        if (!Float.isNaN(this.O)) {
            attributes.add(ld8.i);
        }
        if (!Float.isNaN(this.Q)) {
            attributes.add("rotationX");
        }
        if (!Float.isNaN(this.R)) {
            attributes.add("rotationY");
        }
        if (!Float.isNaN(this.S)) {
            attributes.add("scaleX");
        }
        if (!Float.isNaN(this.T)) {
            attributes.add("scaleY");
        }
        if (!Float.isNaN(this.P)) {
            attributes.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.U)) {
            attributes.add("translationX");
        }
        if (!Float.isNaN(this.V)) {
            attributes.add("translationY");
        }
        if (!Float.isNaN(this.W)) {
            attributes.add("translationZ");
        }
        if (this.e.size() > 0) {
            Iterator<String> it = this.e.keySet().iterator();
            while (it.hasNext()) {
                attributes.add("CUSTOM," + it.next());
            }
        }
    }

    public float getValue(String key) {
        key.hashCode();
        switch (key) {
            case "rotationX":
                return this.Q;
            case "rotationY":
                return this.R;
            case "translationX":
                return this.U;
            case "translationY":
                return this.V;
            case "translationZ":
                return this.W;
            case "progress":
                return this.K;
            case "scaleX":
                return this.S;
            case "scaleY":
                return this.T;
            case "rotation":
                return this.O;
            case "elevation":
                return this.N;
            case "transitionPathRotate":
                return this.P;
            case "alpha":
                return this.M;
            case "waveOffset":
                return this.I;
            case "wavePhase":
                return this.J;
            default:
                if (key.startsWith("CUSTOM")) {
                    return Float.NaN;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("  UNKNOWN  ");
                sb.append(key);
                return Float.NaN;
        }
    }

    @Override // defpackage.ld8
    public void load(Context context, AttributeSet attrs) {
        a.read(this, context.obtainStyledAttributes(attrs, R.styleable.KeyCycle));
    }

    @Override // defpackage.ld8
    public void setValue(String tag, Object value) {
        tag.hashCode();
        switch (tag) {
            case "motionProgress":
                this.K = c(value);
                break;
            case "transitionEasing":
                this.D = value.toString();
                break;
            case "rotationX":
                this.Q = c(value);
                break;
            case "rotationY":
                this.R = c(value);
                break;
            case "translationX":
                this.U = c(value);
                break;
            case "translationY":
                this.V = c(value);
                break;
            case "translationZ":
                this.W = c(value);
                break;
            case "scaleX":
                this.S = c(value);
                break;
            case "scaleY":
                this.T = c(value);
                break;
            case "rotation":
                this.O = c(value);
                break;
            case "elevation":
                this.N = c(value);
                break;
            case "transitionPathRotate":
                this.P = c(value);
                break;
            case "alpha":
                this.M = c(value);
                break;
            case "waveOffset":
                this.I = c(value);
                break;
            case "wavePeriod":
                this.H = c(value);
                break;
            case "curveFit":
                this.E = d(value);
                break;
            case "wavePhase":
                this.J = c(value);
                break;
            case "waveShape":
                if (!(value instanceof Integer)) {
                    this.F = 7;
                    this.G = value.toString();
                    break;
                } else {
                    this.F = d(value);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ld8
    public ld8 clone() {
        return new qd8().copy(this);
    }
}
