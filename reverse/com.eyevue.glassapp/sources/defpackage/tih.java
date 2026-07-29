package defpackage;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class tih extends acf {
    public static final String g = "ViewSpline";

    public static class a extends tih {
        @Override // defpackage.tih
        public void setProperty(View view, float t) {
            view.setAlpha(get(t));
        }
    }

    public static class b extends tih {
        public String h;
        public SparseArray<androidx.constraintlayout.widget.a> i;
        public float[] j;

        public b(String attribute, SparseArray<androidx.constraintlayout.widget.a> attrList) {
            this.h = attribute.split(",")[1];
            this.i = attrList;
        }

        @Override // defpackage.acf
        public void setPoint(int position, float value) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // defpackage.tih
        public void setProperty(View view, float t) {
            this.a.getPos(t, this.j);
            wc3.setInterpolatedValue(this.i.valueAt(0), view, this.j);
        }

        @Override // defpackage.acf
        public void setup(int curveType) {
            int size = this.i.size();
            int iNumberOfInterpolatedValues = this.i.valueAt(0).numberOfInterpolatedValues();
            double[] dArr = new double[size];
            this.j = new float[iNumberOfInterpolatedValues];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iNumberOfInterpolatedValues);
            for (int i = 0; i < size; i++) {
                int iKeyAt = this.i.keyAt(i);
                androidx.constraintlayout.widget.a aVarValueAt = this.i.valueAt(i);
                dArr[i] = ((double) iKeyAt) * 0.01d;
                aVarValueAt.getValuesToInterpolate(this.j);
                int i2 = 0;
                while (true) {
                    float[] fArr = this.j;
                    if (i2 < fArr.length) {
                        dArr2[i][i2] = fArr[i2];
                        i2++;
                    }
                }
            }
            this.a = oa3.get(curveType, dArr, dArr2);
        }

        public void setPoint(int position, androidx.constraintlayout.widget.a value) {
            this.i.append(position, value);
        }
    }

    public static class c extends tih {
        @Override // defpackage.tih
        public void setProperty(View view, float t) {
            view.setElevation(get(t));
        }
    }

    public static class d extends tih {
        public void setPathRotate(View view, float t, double dx, double dy) {
            view.setRotation(get(t) + ((float) Math.toDegrees(Math.atan2(dy, dx))));
        }

        @Override // defpackage.tih
        public void setProperty(View view, float t) {
        }
    }

    public static class e extends tih {
        @Override // defpackage.tih
        public void setProperty(View view, float t) {
            view.setPivotX(get(t));
        }
    }

    public static class f extends tih {
        @Override // defpackage.tih
        public void setProperty(View view, float t) {
            view.setPivotY(get(t));
        }
    }

    public static class g extends tih {
        public boolean h = false;

        @Override // defpackage.tih
        public void setProperty(View view, float t) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(get(t));
                return;
            }
            if (this.h) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.h = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(get(t)));
                } catch (IllegalAccessException e) {
                    Log.e(tih.g, "unable to setProgress", e);
                } catch (InvocationTargetException e2) {
                    Log.e(tih.g, "unable to setProgress", e2);
                }
            }
        }
    }

    public static class h extends tih {
        @Override // defpackage.tih
        public void setProperty(View view, float t) {
            view.setRotation(get(t));
        }
    }

    public static class i extends tih {
        @Override // defpackage.tih
        public void setProperty(View view, float t) {
            view.setRotationX(get(t));
        }
    }

    public static class j extends tih {
        @Override // defpackage.tih
        public void setProperty(View view, float t) {
            view.setRotationY(get(t));
        }
    }

    public static class k extends tih {
        @Override // defpackage.tih
        public void setProperty(View view, float t) {
            view.setScaleX(get(t));
        }
    }

    public static class l extends tih {
        @Override // defpackage.tih
        public void setProperty(View view, float t) {
            view.setScaleY(get(t));
        }
    }

    public static class m extends tih {
        @Override // defpackage.tih
        public void setProperty(View view, float t) {
            view.setTranslationX(get(t));
        }
    }

    public static class n extends tih {
        @Override // defpackage.tih
        public void setProperty(View view, float t) {
            view.setTranslationY(get(t));
        }
    }

    public static class o extends tih {
        @Override // defpackage.tih
        public void setProperty(View view, float t) {
            view.setTranslationZ(get(t));
        }
    }

    public static tih makeCustomSpline(String str, SparseArray<androidx.constraintlayout.widget.a> attrList) {
        return new b(str, attrList);
    }

    public static tih makeSpline(String str) {
        str.hashCode();
        switch (str) {
            case "rotationX":
                return new i();
            case "rotationY":
                return new j();
            case "translationX":
                return new m();
            case "translationY":
                return new n();
            case "translationZ":
                return new o();
            case "progress":
                return new g();
            case "scaleX":
                return new k();
            case "scaleY":
                return new l();
            case "waveVariesBy":
                return new a();
            case "transformPivotX":
                return new e();
            case "transformPivotY":
                return new f();
            case "rotation":
                return new h();
            case "elevation":
                return new c();
            case "transitionPathRotate":
                return new d();
            case "alpha":
                return new a();
            case "waveOffset":
                return new a();
            default:
                return null;
        }
    }

    public abstract void setProperty(View view, float t);
}
