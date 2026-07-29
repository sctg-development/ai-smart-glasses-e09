package defpackage;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class yhh extends rd8 {
    public static final String i = "ViewOscillator";

    public static class a extends yhh {
        @Override // defpackage.yhh
        public void setProperty(View view, float t) {
            view.setAlpha(get(t));
        }
    }

    public static class b extends yhh {
        public float[] j = new float[1];
        public androidx.constraintlayout.widget.a k;

        @Override // defpackage.rd8
        public void a(Object custom) {
            this.k = (androidx.constraintlayout.widget.a) custom;
        }

        @Override // defpackage.yhh
        public void setProperty(View view, float t) {
            this.j[0] = get(t);
            wc3.setInterpolatedValue(this.k, view, this.j);
        }
    }

    public static class c extends yhh {
        @Override // defpackage.yhh
        public void setProperty(View view, float t) {
            view.setElevation(get(t));
        }
    }

    public static class d extends yhh {
        public void setPathRotate(View view, float t, double dx, double dy) {
            view.setRotation(get(t) + ((float) Math.toDegrees(Math.atan2(dy, dx))));
        }

        @Override // defpackage.yhh
        public void setProperty(View view, float t) {
        }
    }

    public static class e extends yhh {
        public boolean j = false;

        @Override // defpackage.yhh
        public void setProperty(View view, float t) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(get(t));
                return;
            }
            if (this.j) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.j = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(get(t)));
                } catch (IllegalAccessException e) {
                    Log.e(yhh.i, "unable to setProgress", e);
                } catch (InvocationTargetException e2) {
                    Log.e(yhh.i, "unable to setProgress", e2);
                }
            }
        }
    }

    public static class f extends yhh {
        @Override // defpackage.yhh
        public void setProperty(View view, float t) {
            view.setRotation(get(t));
        }
    }

    public static class g extends yhh {
        @Override // defpackage.yhh
        public void setProperty(View view, float t) {
            view.setRotationX(get(t));
        }
    }

    public static class h extends yhh {
        @Override // defpackage.yhh
        public void setProperty(View view, float t) {
            view.setRotationY(get(t));
        }
    }

    public static class i extends yhh {
        @Override // defpackage.yhh
        public void setProperty(View view, float t) {
            view.setScaleX(get(t));
        }
    }

    public static class j extends yhh {
        @Override // defpackage.yhh
        public void setProperty(View view, float t) {
            view.setScaleY(get(t));
        }
    }

    public static class k extends yhh {
        @Override // defpackage.yhh
        public void setProperty(View view, float t) {
            view.setTranslationX(get(t));
        }
    }

    public static class l extends yhh {
        @Override // defpackage.yhh
        public void setProperty(View view, float t) {
            view.setTranslationY(get(t));
        }
    }

    public static class m extends yhh {
        @Override // defpackage.yhh
        public void setProperty(View view, float t) {
            view.setTranslationZ(get(t));
        }
    }

    public static yhh makeSpline(String str) {
        if (str.startsWith("CUSTOM")) {
            return new b();
        }
        switch (str) {
            case "rotationX":
                return new g();
            case "rotationY":
                return new h();
            case "translationX":
                return new k();
            case "translationY":
                return new l();
            case "translationZ":
                return new m();
            case "progress":
                return new e();
            case "scaleX":
                return new i();
            case "scaleY":
                return new j();
            case "waveVariesBy":
                return new a();
            case "rotation":
                return new f();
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
