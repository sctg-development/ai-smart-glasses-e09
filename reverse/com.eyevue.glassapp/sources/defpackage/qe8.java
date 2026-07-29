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
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class qe8 extends re8 {
    public static final String R = "KeyPosition";
    public static final String S = "KeyPosition";
    public static final int T = 2;
    public static final int U = 1;
    public static final int V = 0;
    public static final String W = "transitionEasing";
    public static final String X = "drawPath";
    public static final String Y = "percentWidth";
    public static final String Z = "percentHeight";
    public static final String a0 = "sizePercent";
    public static final String b0 = "percentX";
    public static final String c0 = "percentY";
    public static final int d0 = 2;
    public String F = null;
    public int G = ld8.f;
    public int H = 0;
    public float I = Float.NaN;
    public float J = Float.NaN;
    public float K = Float.NaN;
    public float L = Float.NaN;
    public float M = Float.NaN;
    public float N = Float.NaN;
    public int O = 0;
    public float P = Float.NaN;
    public float Q = Float.NaN;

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
        public static SparseIntArray m;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            m = sparseIntArray;
            sparseIntArray.append(R.styleable.KeyPosition_motionTarget, 1);
            m.append(R.styleable.KeyPosition_framePosition, 2);
            m.append(R.styleable.KeyPosition_transitionEasing, 3);
            m.append(R.styleable.KeyPosition_curveFit, 4);
            m.append(R.styleable.KeyPosition_drawPath, 5);
            m.append(R.styleable.KeyPosition_percentX, 6);
            m.append(R.styleable.KeyPosition_percentY, 7);
            m.append(R.styleable.KeyPosition_keyPositionType, 9);
            m.append(R.styleable.KeyPosition_sizePercent, 8);
            m.append(R.styleable.KeyPosition_percentWidth, 11);
            m.append(R.styleable.KeyPosition_percentHeight, 12);
            m.append(R.styleable.KeyPosition_pathMotionArc, 10);
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void read(qe8 c2, TypedArray a2) {
            int indexCount = a2.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = a2.getIndex(i2);
                switch (m.get(index)) {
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
                        if (a2.peekValue(index).type == 3) {
                            c2.F = a2.getString(index);
                        } else {
                            c2.F = dn4.o[a2.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        c2.D = a2.getInteger(index, c2.D);
                        break;
                    case 5:
                        c2.H = a2.getInt(index, c2.H);
                        break;
                    case 6:
                        c2.K = a2.getFloat(index, c2.K);
                        break;
                    case 7:
                        c2.L = a2.getFloat(index, c2.L);
                        break;
                    case 8:
                        float f2 = a2.getFloat(index, c2.J);
                        c2.I = f2;
                        c2.J = f2;
                        break;
                    case 9:
                        c2.O = a2.getInt(index, c2.O);
                        break;
                    case 10:
                        c2.G = a2.getInt(index, c2.G);
                        break;
                    case 11:
                        c2.I = a2.getFloat(index, c2.I);
                        break;
                    case 12:
                        c2.J = a2.getFloat(index, c2.J);
                        break;
                    default:
                        Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + fw8.c + m.get(index));
                        break;
                }
            }
            if (c2.a == -1) {
                Log.e("KeyPosition", "no frame position");
            }
        }
    }

    public qe8() {
        this.d = 2;
    }

    private void calcCartesianPosition(float start_x, float start_y, float end_x, float end_y) {
        float f = end_x - start_x;
        float f2 = end_y - start_y;
        float f3 = Float.isNaN(this.K) ? 0.0f : this.K;
        float f4 = Float.isNaN(this.N) ? 0.0f : this.N;
        float f5 = Float.isNaN(this.L) ? 0.0f : this.L;
        this.P = (int) (start_x + (f3 * f) + ((Float.isNaN(this.M) ? 0.0f : this.M) * f2));
        this.Q = (int) (start_y + (f * f4) + (f2 * f5));
    }

    private void calcPathPosition(float start_x, float start_y, float end_x, float end_y) {
        float f = end_x - start_x;
        float f2 = end_y - start_y;
        float f3 = this.K;
        float f4 = this.L;
        this.P = start_x + (f * f3) + ((-f2) * f4);
        this.Q = start_y + (f2 * f3) + (f * f4);
    }

    private void calcScreenPosition(int layoutWidth, int layoutHeight) {
        float f = this.K;
        float f2 = 0;
        this.P = (layoutWidth * f) + f2;
        this.Q = (layoutHeight * f) + f2;
    }

    @Override // defpackage.ld8
    public void addValues(HashMap<String, tih> splines) {
    }

    @Override // defpackage.ld8
    public ld8 copy(ld8 src) {
        super.copy(src);
        qe8 qe8Var = (qe8) src;
        this.F = qe8Var.F;
        this.G = qe8Var.G;
        this.H = qe8Var.H;
        this.I = qe8Var.I;
        this.J = Float.NaN;
        this.K = qe8Var.K;
        this.L = qe8Var.L;
        this.M = qe8Var.M;
        this.N = qe8Var.N;
        this.P = qe8Var.P;
        this.Q = qe8Var.Q;
        return this;
    }

    @Override // defpackage.re8
    public void e(int layoutWidth, int layoutHeight, float start_x, float start_y, float end_x, float end_y) {
        int i = this.O;
        if (i == 1) {
            calcPathPosition(start_x, start_y, end_x, end_y);
        } else if (i != 2) {
            calcCartesianPosition(start_x, start_y, end_x, end_y);
        } else {
            calcScreenPosition(layoutWidth, layoutHeight);
        }
    }

    @Override // defpackage.re8
    public float f() {
        return this.P;
    }

    @Override // defpackage.re8
    public float g() {
        return this.Q;
    }

    public void h(RectF start, RectF end, float x, float y, String[] attribute, float[] value) {
        float fCenterX = start.centerX();
        float fCenterY = start.centerY();
        float fCenterX2 = end.centerX() - fCenterX;
        float fCenterY2 = end.centerY() - fCenterY;
        String str = attribute[0];
        if (str == null) {
            attribute[0] = "percentX";
            value[0] = (x - fCenterX) / fCenterX2;
            attribute[1] = "percentY";
            value[1] = (y - fCenterY) / fCenterY2;
            return;
        }
        if ("percentX".equals(str)) {
            value[0] = (x - fCenterX) / fCenterX2;
            value[1] = (y - fCenterY) / fCenterY2;
        } else {
            value[1] = (x - fCenterX) / fCenterX2;
            value[0] = (y - fCenterY) / fCenterY2;
        }
    }

    public void i(RectF start, RectF end, float x, float y, String[] attribute, float[] value) {
        float fCenterX = start.centerX();
        float fCenterY = start.centerY();
        float fCenterX2 = end.centerX() - fCenterX;
        float fCenterY2 = end.centerY() - fCenterY;
        float fHypot = (float) Math.hypot(fCenterX2, fCenterY2);
        if (fHypot < 1.0E-4d) {
            System.out.println("distance ~ 0");
            value[0] = 0.0f;
            value[1] = 0.0f;
            return;
        }
        float f = fCenterX2 / fHypot;
        float f2 = fCenterY2 / fHypot;
        float f3 = y - fCenterY;
        float f4 = x - fCenterX;
        float f5 = ((f * f3) - (f4 * f2)) / fHypot;
        float f6 = ((f * f4) + (f2 * f3)) / fHypot;
        String str = attribute[0];
        if (str != null) {
            if ("percentX".equals(str)) {
                value[0] = f6;
                value[1] = f5;
                return;
            }
            return;
        }
        attribute[0] = "percentX";
        attribute[1] = "percentY";
        value[0] = f6;
        value[1] = f5;
    }

    @Override // defpackage.re8
    public boolean intersects(int layoutWidth, int layoutHeight, RectF start, RectF end, float x, float y) {
        e(layoutWidth, layoutHeight, start.centerX(), start.centerY(), end.centerX(), end.centerY());
        return Math.abs(x - this.P) < 20.0f && Math.abs(y - this.Q) < 20.0f;
    }

    public void j(View view, RectF start, RectF end, float x, float y, String[] attribute, float[] value) {
        start.centerX();
        start.centerY();
        end.centerX();
        end.centerY();
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        int width = viewGroup.getWidth();
        int height = viewGroup.getHeight();
        String str = attribute[0];
        if (str == null) {
            attribute[0] = "percentX";
            value[0] = x / width;
            attribute[1] = "percentY";
            value[1] = y / height;
            return;
        }
        if ("percentX".equals(str)) {
            value[0] = x / width;
            value[1] = y / height;
        } else {
            value[1] = x / width;
            value[0] = y / height;
        }
    }

    @Override // defpackage.ld8
    public void load(Context context, AttributeSet attrs) {
        a.read(this, context.obtainStyledAttributes(attrs, R.styleable.KeyPosition));
    }

    @Override // defpackage.re8
    public void positionAttributes(View view, RectF start, RectF end, float x, float y, String[] attribute, float[] value) {
        int i = this.O;
        if (i == 1) {
            i(start, end, x, y, attribute, value);
        } else if (i != 2) {
            h(start, end, x, y, attribute, value);
        } else {
            j(view, start, end, x, y, attribute, value);
        }
    }

    public void setType(int type) {
        this.O = type;
    }

    @Override // defpackage.ld8
    public void setValue(String tag, Object value) {
        tag.hashCode();
        switch (tag) {
            case "transitionEasing":
                this.F = value.toString();
                break;
            case "percentWidth":
                this.I = c(value);
                break;
            case "percentHeight":
                this.J = c(value);
                break;
            case "drawPath":
                this.H = d(value);
                break;
            case "sizePercent":
                float fC = c(value);
                this.I = fC;
                this.J = fC;
                break;
            case "percentX":
                this.K = c(value);
                break;
            case "percentY":
                this.L = c(value);
                break;
        }
    }

    @Override // defpackage.ld8
    public ld8 clone() {
        return new qe8().copy(this);
    }
}
