package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R;
import com.blankj.utilcode.util.f;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ue8 extends ld8 {
    public static final String Y = "KeyTrigger";
    public static final String Z = "KeyTrigger";
    public static final String a0 = "viewTransitionOnCross";
    public static final String b0 = "viewTransitionOnPositiveCross";
    public static final String c0 = "viewTransitionOnNegativeCross";
    public static final String d0 = "postLayout";
    public static final String e0 = "triggerSlack";
    public static final String f0 = "triggerCollisionView";
    public static final String g0 = "triggerCollisionId";
    public static final String h0 = "triggerID";
    public static final String i0 = "positiveCross";
    public static final String j0 = "negativeCross";
    public static final String k0 = "triggerReceiver";
    public static final String l0 = "CROSS";
    public static final int m0 = 5;
    public int D = -1;
    public String E = null;
    public int F;
    public String G;
    public String H;
    public int I;
    public int J;
    public View K;
    public float L;
    public boolean M;
    public boolean N;
    public boolean O;
    public float P;
    public float Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public RectF V;
    public RectF W;
    public HashMap<String, Method> X;

    public static class a {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 4;
        public static final int d = 5;
        public static final int e = 6;
        public static final int f = 7;
        public static final int g = 8;
        public static final int h = 9;
        public static final int i = 10;
        public static final int j = 11;
        public static final int k = 12;
        public static final int l = 13;
        public static final int m = 14;
        public static SparseIntArray n;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            n = sparseIntArray;
            sparseIntArray.append(R.styleable.KeyTrigger_framePosition, 8);
            n.append(R.styleable.KeyTrigger_onCross, 4);
            n.append(R.styleable.KeyTrigger_onNegativeCross, 1);
            n.append(R.styleable.KeyTrigger_onPositiveCross, 2);
            n.append(R.styleable.KeyTrigger_motionTarget, 7);
            n.append(R.styleable.KeyTrigger_triggerId, 6);
            n.append(R.styleable.KeyTrigger_triggerSlack, 5);
            n.append(R.styleable.KeyTrigger_motion_triggerOnCollision, 9);
            n.append(R.styleable.KeyTrigger_motion_postLayoutCollision, 10);
            n.append(R.styleable.KeyTrigger_triggerReceiver, 11);
            n.append(R.styleable.KeyTrigger_viewTransitionOnCross, 12);
            n.append(R.styleable.KeyTrigger_viewTransitionOnNegativeCross, 13);
            n.append(R.styleable.KeyTrigger_viewTransitionOnPositiveCross, 14);
        }

        private a() {
        }

        public static void read(ue8 c2, TypedArray a2, Context context) {
            int indexCount = a2.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = a2.getIndex(i2);
                switch (n.get(index)) {
                    case 1:
                        c2.G = a2.getString(index);
                        break;
                    case 2:
                        c2.H = a2.getString(index);
                        break;
                    case 3:
                    default:
                        Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(index) + fw8.c + n.get(index));
                        break;
                    case 4:
                        c2.E = a2.getString(index);
                        break;
                    case 5:
                        c2.L = a2.getFloat(index, c2.L);
                        break;
                    case 6:
                        c2.I = a2.getResourceId(index, c2.I);
                        break;
                    case 7:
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
                    case 8:
                        int integer = a2.getInteger(index, c2.a);
                        c2.a = integer;
                        c2.P = (integer + 0.5f) / 100.0f;
                        break;
                    case 9:
                        c2.J = a2.getResourceId(index, c2.J);
                        break;
                    case 10:
                        c2.R = a2.getBoolean(index, c2.R);
                        break;
                    case 11:
                        c2.F = a2.getResourceId(index, c2.F);
                        break;
                    case 12:
                        c2.U = a2.getResourceId(index, c2.U);
                        break;
                    case 13:
                        c2.S = a2.getResourceId(index, c2.S);
                        break;
                    case 14:
                        c2.T = a2.getResourceId(index, c2.T);
                        break;
                }
            }
        }
    }

    public ue8() {
        int i = ld8.f;
        this.F = i;
        this.G = null;
        this.H = null;
        this.I = i;
        this.J = i;
        this.K = null;
        this.L = 0.1f;
        this.M = true;
        this.N = true;
        this.O = true;
        this.P = Float.NaN;
        this.R = false;
        this.S = i;
        this.T = i;
        this.U = i;
        this.V = new RectF();
        this.W = new RectF();
        this.X = new HashMap<>();
        this.d = 5;
        this.e = new HashMap<>();
    }

    private void fire(String str, View call) {
        Method method;
        if (str == null) {
            return;
        }
        if (str.startsWith(".")) {
            fireCustom(str, call);
            return;
        }
        if (this.X.containsKey(str)) {
            method = this.X.get(str);
            if (method == null) {
                return;
            }
        } else {
            method = null;
        }
        if (method == null) {
            try {
                method = call.getClass().getMethod(str, null);
                this.X.put(str, method);
            } catch (NoSuchMethodException unused) {
                this.X.put(str, null);
                Log.e("KeyTrigger", "Could not find method \"" + str + "\"on class " + call.getClass().getSimpleName() + f.z + li3.getName(call));
                return;
            }
        }
        try {
            method.invoke(call, null);
        } catch (Exception unused2) {
            Log.e("KeyTrigger", "Exception in call \"" + this.E + "\"on class " + call.getClass().getSimpleName() + f.z + li3.getName(call));
        }
    }

    private void fireCustom(String str, View view) {
        boolean z = str.length() == 1;
        if (!z) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.e.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z || lowerCase.matches(str)) {
                androidx.constraintlayout.widget.a aVar = this.e.get(str2);
                if (aVar != null) {
                    aVar.applyCustom(view);
                }
            }
        }
    }

    private void setUpRect(RectF rect, View child, boolean postLayout) {
        rect.top = child.getTop();
        rect.bottom = child.getBottom();
        rect.left = child.getLeft();
        rect.right = child.getRight();
        if (postLayout) {
            child.getMatrix().mapRect(rect);
        }
    }

    @Override // defpackage.ld8
    public void addValues(HashMap<String, tih> splines) {
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008d  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00af  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00db  */
    public void conditionallyFire(float pos, View child) {
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z4;
        boolean z5 = true;
        boolean z6 = false;
        if (this.J != ld8.f) {
            if (this.K == null) {
                this.K = ((ViewGroup) child.getParent()).findViewById(this.J);
            }
            setUpRect(this.V, this.K, this.R);
            setUpRect(this.W, child, this.R);
            if (this.V.intersect(this.W)) {
                if (this.M) {
                    this.M = false;
                    z = true;
                } else {
                    z = false;
                }
                if (this.O) {
                    this.O = false;
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.N = true;
            } else {
                if (this.M) {
                    z = false;
                } else {
                    this.M = true;
                    z = true;
                }
                if (this.N) {
                    this.N = false;
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.O = true;
                z6 = z4;
                z3 = false;
            }
        } else {
            if (this.M) {
                float f5 = this.P;
                if ((pos - f5) * (this.Q - f5) < 0.0f) {
                    this.M = false;
                    z = true;
                }
                if (this.N) {
                    f3 = this.P;
                    f4 = pos - f3;
                    if ((this.Q - f3) * f4 >= 0.0f && f4 < 0.0f) {
                        this.N = false;
                        z2 = true;
                    }
                    if (this.O) {
                        f = this.P;
                        f2 = pos - f;
                        if ((this.Q - f) * f2 < 0.0f || f2 <= 0.0f) {
                            z5 = false;
                        } else {
                            this.O = false;
                        }
                        z3 = z5;
                    } else {
                        if (Math.abs(pos - this.P) > this.L) {
                            this.O = true;
                        }
                        z3 = false;
                    }
                    z6 = z2;
                } else if (Math.abs(pos - this.P) > this.L) {
                    this.N = true;
                }
                z2 = false;
                if (this.O) {
                    f = this.P;
                    f2 = pos - f;
                    if ((this.Q - f) * f2 < 0.0f) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    z3 = z5;
                } else {
                    if (Math.abs(pos - this.P) > this.L) {
                        this.O = true;
                    }
                    z3 = false;
                }
                z6 = z2;
            } else if (Math.abs(pos - this.P) > this.L) {
                this.M = true;
            }
            z = false;
            if (this.N) {
                f3 = this.P;
                f4 = pos - f3;
                if ((this.Q - f3) * f4 >= 0.0f) {
                }
                if (this.O) {
                    f = this.P;
                    f2 = pos - f;
                    if ((this.Q - f) * f2 < 0.0f) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    z3 = z5;
                } else {
                    if (Math.abs(pos - this.P) > this.L) {
                        this.O = true;
                    }
                    z3 = false;
                }
                z6 = z2;
            } else if (Math.abs(pos - this.P) > this.L) {
                this.N = true;
            }
            z2 = false;
            if (this.O) {
                f = this.P;
                f2 = pos - f;
                if ((this.Q - f) * f2 < 0.0f) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                z3 = z5;
            } else {
                if (Math.abs(pos - this.P) > this.L) {
                    this.O = true;
                }
                z3 = false;
            }
            z6 = z2;
        }
        this.Q = pos;
        if (z6 || z || z3) {
            ((MotionLayout) child.getParent()).fireTrigger(this.I, z3, pos);
        }
        View viewFindViewById = this.F == ld8.f ? child : ((MotionLayout) child.getParent()).findViewById(this.F);
        if (z6) {
            String str = this.G;
            if (str != null) {
                fire(str, viewFindViewById);
            }
            if (this.S != ld8.f) {
                ((MotionLayout) child.getParent()).viewTransition(this.S, viewFindViewById);
            }
        }
        if (z3) {
            String str2 = this.H;
            if (str2 != null) {
                fire(str2, viewFindViewById);
            }
            if (this.T != ld8.f) {
                ((MotionLayout) child.getParent()).viewTransition(this.T, viewFindViewById);
            }
        }
        if (z) {
            String str3 = this.E;
            if (str3 != null) {
                fire(str3, viewFindViewById);
            }
            if (this.U != ld8.f) {
                ((MotionLayout) child.getParent()).viewTransition(this.U, viewFindViewById);
            }
        }
    }

    @Override // defpackage.ld8
    public ld8 copy(ld8 src) {
        super.copy(src);
        ue8 ue8Var = (ue8) src;
        this.D = ue8Var.D;
        this.E = ue8Var.E;
        this.F = ue8Var.F;
        this.G = ue8Var.G;
        this.H = ue8Var.H;
        this.I = ue8Var.I;
        this.J = ue8Var.J;
        this.K = ue8Var.K;
        this.L = ue8Var.L;
        this.M = ue8Var.M;
        this.N = ue8Var.N;
        this.O = ue8Var.O;
        this.P = ue8Var.P;
        this.Q = ue8Var.Q;
        this.R = ue8Var.R;
        this.V = ue8Var.V;
        this.W = ue8Var.W;
        this.X = ue8Var.X;
        return this;
    }

    @Override // defpackage.ld8
    public void getAttributeNames(HashSet<String> attributes) {
    }

    @Override // defpackage.ld8
    public void load(Context context, AttributeSet attrs) {
        a.read(this, context.obtainStyledAttributes(attrs, R.styleable.KeyTrigger), context);
    }

    public int q() {
        return this.D;
    }

    @Override // defpackage.ld8
    public void setValue(String tag, Object value) {
        tag.hashCode();
        switch (tag) {
            case "positiveCross":
                this.H = value.toString();
                break;
            case "viewTransitionOnPositiveCross":
                this.T = d(value);
                break;
            case "triggerCollisionId":
                this.J = d(value);
                break;
            case "triggerID":
                this.I = d(value);
                break;
            case "negativeCross":
                this.G = value.toString();
                break;
            case "triggerCollisionView":
                this.K = (View) value;
                break;
            case "viewTransitionOnNegativeCross":
                this.S = d(value);
                break;
            case "CROSS":
                this.E = value.toString();
                break;
            case "triggerSlack":
                this.L = c(value);
                break;
            case "viewTransitionOnCross":
                this.U = d(value);
                break;
            case "postLayout":
                this.R = b(value);
                break;
            case "triggerReceiver":
                this.F = d(value);
                break;
        }
    }

    @Override // defpackage.ld8
    public ld8 clone() {
        return new ue8().copy(this);
    }
}
