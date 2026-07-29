package defpackage;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class bjh extends sag {
    public static final String p = "ViewTimeCycle";

    public static class a extends bjh {
        @Override // defpackage.bjh
        public boolean setProperty(View view, float t, long time, od8 cache) {
            view.setAlpha(get(t, time, view, cache));
            return this.h;
        }
    }

    public static class b extends bjh {
        public String q;
        public SparseArray<androidx.constraintlayout.widget.a> r;
        public SparseArray<float[]> s = new SparseArray<>();
        public float[] t;
        public float[] u;

        public b(String attribute, SparseArray<androidx.constraintlayout.widget.a> attrList) {
            this.q = attribute.split(",")[1];
            this.r = attrList;
        }

        @Override // defpackage.sag
        public void setPoint(int position, float value, float period, int shape, float offset) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // defpackage.bjh
        public boolean setProperty(View view, float t, long time, od8 cache) {
            this.a.getPos(t, this.t);
            float[] fArr = this.t;
            float f = fArr[fArr.length - 2];
            float f2 = fArr[fArr.length - 1];
            long j = time - this.i;
            if (Float.isNaN(this.j)) {
                float floatValue = cache.getFloatValue(view, this.q, 0);
                this.j = floatValue;
                if (Float.isNaN(floatValue)) {
                    this.j = 0.0f;
                }
            }
            float f3 = (float) ((((double) this.j) + ((j * 1.0E-9d) * ((double) f))) % 1.0d);
            this.j = f3;
            this.i = time;
            float fA = a(f3);
            this.h = false;
            int i = 0;
            while (true) {
                float[] fArr2 = this.u;
                if (i >= fArr2.length) {
                    break;
                }
                boolean z = this.h;
                float f4 = this.t[i];
                this.h = z | (((double) f4) != 0.0d);
                fArr2[i] = (f4 * fA) + f2;
                i++;
            }
            wc3.setInterpolatedValue(this.r.valueAt(0), view, this.u);
            if (f != 0.0f) {
                this.h = true;
            }
            return this.h;
        }

        @Override // defpackage.sag
        public void setup(int curveType) {
            int size = this.r.size();
            int iNumberOfInterpolatedValues = this.r.valueAt(0).numberOfInterpolatedValues();
            double[] dArr = new double[size];
            int i = iNumberOfInterpolatedValues + 2;
            this.t = new float[i];
            this.u = new float[iNumberOfInterpolatedValues];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i);
            for (int i2 = 0; i2 < size; i2++) {
                int iKeyAt = this.r.keyAt(i2);
                androidx.constraintlayout.widget.a aVarValueAt = this.r.valueAt(i2);
                float[] fArrValueAt = this.s.valueAt(i2);
                dArr[i2] = ((double) iKeyAt) * 0.01d;
                aVarValueAt.getValuesToInterpolate(this.t);
                int i3 = 0;
                while (true) {
                    float[] fArr = this.t;
                    if (i3 < fArr.length) {
                        dArr2[i2][i3] = fArr[i3];
                        i3++;
                    }
                }
                double[] dArr3 = dArr2[i2];
                dArr3[iNumberOfInterpolatedValues] = fArrValueAt[0];
                dArr3[iNumberOfInterpolatedValues + 1] = fArrValueAt[1];
            }
            this.a = oa3.get(curveType, dArr, dArr2);
        }

        public void setPoint(int position, androidx.constraintlayout.widget.a value, float period, int shape, float offset) {
            this.r.append(position, value);
            this.s.append(position, new float[]{period, offset});
            this.b = Math.max(this.b, shape);
        }
    }

    public static class c extends bjh {
        @Override // defpackage.bjh
        public boolean setProperty(View view, float t, long time, od8 cache) {
            view.setElevation(get(t, time, view, cache));
            return this.h;
        }
    }

    public static class d extends bjh {
        public boolean setPathRotate(View view, od8 cache, float t, long time, double dx, double dy) {
            view.setRotation(get(t, time, view, cache) + ((float) Math.toDegrees(Math.atan2(dy, dx))));
            return this.h;
        }

        @Override // defpackage.bjh
        public boolean setProperty(View view, float t, long time, od8 cache) {
            return this.h;
        }
    }

    public static class e extends bjh {
        public boolean q = false;

        @Override // defpackage.bjh
        public boolean setProperty(View view, float t, long time, od8 cache) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(get(t, time, view, cache));
            } else {
                if (this.q) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.q = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(get(t, time, view, cache)));
                    } catch (IllegalAccessException e) {
                        Log.e(bjh.p, "unable to setProgress", e);
                    } catch (InvocationTargetException e2) {
                        Log.e(bjh.p, "unable to setProgress", e2);
                    }
                }
            }
            return this.h;
        }
    }

    public static class f extends bjh {
        @Override // defpackage.bjh
        public boolean setProperty(View view, float t, long time, od8 cache) {
            view.setRotation(get(t, time, view, cache));
            return this.h;
        }
    }

    public static class g extends bjh {
        @Override // defpackage.bjh
        public boolean setProperty(View view, float t, long time, od8 cache) {
            view.setRotationX(get(t, time, view, cache));
            return this.h;
        }
    }

    public static class h extends bjh {
        @Override // defpackage.bjh
        public boolean setProperty(View view, float t, long time, od8 cache) {
            view.setRotationY(get(t, time, view, cache));
            return this.h;
        }
    }

    public static class i extends bjh {
        @Override // defpackage.bjh
        public boolean setProperty(View view, float t, long time, od8 cache) {
            view.setScaleX(get(t, time, view, cache));
            return this.h;
        }
    }

    public static class j extends bjh {
        @Override // defpackage.bjh
        public boolean setProperty(View view, float t, long time, od8 cache) {
            view.setScaleY(get(t, time, view, cache));
            return this.h;
        }
    }

    public static class k extends bjh {
        @Override // defpackage.bjh
        public boolean setProperty(View view, float t, long time, od8 cache) {
            view.setTranslationX(get(t, time, view, cache));
            return this.h;
        }
    }

    public static class l extends bjh {
        @Override // defpackage.bjh
        public boolean setProperty(View view, float t, long time, od8 cache) {
            view.setTranslationY(get(t, time, view, cache));
            return this.h;
        }
    }

    public static class m extends bjh {
        @Override // defpackage.bjh
        public boolean setProperty(View view, float t, long time, od8 cache) {
            view.setTranslationZ(get(t, time, view, cache));
            return this.h;
        }
    }

    public static bjh makeCustomSpline(String str, SparseArray<androidx.constraintlayout.widget.a> attrList) {
        return new b(str, attrList);
    }

    public static bjh makeSpline(String str, long currentTime) {
        bjh gVar;
        str.hashCode();
        switch (str) {
            case "rotationX":
                gVar = new g();
                break;
            case "rotationY":
                gVar = new h();
                break;
            case "translationX":
                gVar = new k();
                break;
            case "translationY":
                gVar = new l();
                break;
            case "translationZ":
                gVar = new m();
                break;
            case "progress":
                gVar = new e();
                break;
            case "scaleX":
                gVar = new i();
                break;
            case "scaleY":
                gVar = new j();
                break;
            case "rotation":
                gVar = new f();
                break;
            case "elevation":
                gVar = new c();
                break;
            case "transitionPathRotate":
                gVar = new d();
                break;
            case "alpha":
                gVar = new a();
                break;
            default:
                return null;
        }
        gVar.b(currentTime);
        return gVar;
    }

    public float get(float pos, long time, View view, od8 cache) {
        this.a.getPos(pos, this.g);
        float[] fArr = this.g;
        float f2 = fArr[1];
        if (f2 == 0.0f) {
            this.h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.j)) {
            float floatValue = cache.getFloatValue(view, this.f, 0);
            this.j = floatValue;
            if (Float.isNaN(floatValue)) {
                this.j = 0.0f;
            }
        }
        float f3 = (float) ((((double) this.j) + (((time - this.i) * 1.0E-9d) * ((double) f2))) % 1.0d);
        this.j = f3;
        cache.setFloatValue(view, this.f, 0, f3);
        this.i = time;
        float f4 = this.g[0];
        float fA = (a(this.j) * f4) + this.g[2];
        this.h = (f4 == 0.0f && f2 == 0.0f) ? false : true;
        return fA;
    }

    public abstract boolean setProperty(View view, float t, long time, od8 cache);
}
