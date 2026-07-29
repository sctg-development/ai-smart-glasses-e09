package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public class fng {
    public final Matrix a = new Matrix();
    public final Matrix b;
    public final Matrix c;
    public final Matrix d;
    public final float[] e;

    @l1b
    public pp0<PointF, PointF> f;

    @l1b
    public pp0<?, PointF> g;

    @l1b
    public pp0<i4e, i4e> h;

    @l1b
    public pp0<Float, Float> i;

    @l1b
    public pp0<Integer, Integer> j;

    @l1b
    public xs5 k;

    @l1b
    public xs5 l;

    @l1b
    public pp0<?, Float> m;

    @l1b
    public pp0<?, Float> n;

    public fng(hx hxVar) {
        this.f = hxVar.getAnchorPoint() == null ? null : hxVar.getAnchorPoint().createAnimation();
        this.g = hxVar.getPosition() == null ? null : hxVar.getPosition().createAnimation();
        this.h = hxVar.getScale() == null ? null : hxVar.getScale().createAnimation();
        this.i = hxVar.getRotation() == null ? null : hxVar.getRotation().createAnimation();
        xs5 xs5Var = hxVar.getSkew() == null ? null : (xs5) hxVar.getSkew().createAnimation();
        this.k = xs5Var;
        if (xs5Var != null) {
            this.b = new Matrix();
            this.c = new Matrix();
            this.d = new Matrix();
            this.e = new float[9];
        } else {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }
        this.l = hxVar.getSkewAngle() == null ? null : (xs5) hxVar.getSkewAngle().createAnimation();
        if (hxVar.getOpacity() != null) {
            this.j = hxVar.getOpacity().createAnimation();
        }
        if (hxVar.getStartOpacity() != null) {
            this.m = hxVar.getStartOpacity().createAnimation();
        } else {
            this.m = null;
        }
        if (hxVar.getEndOpacity() != null) {
            this.n = hxVar.getEndOpacity().createAnimation();
        } else {
            this.n = null;
        }
    }

    private void clearSkewValues() {
        for (int i = 0; i < 9; i++) {
            this.e[i] = 0.0f;
        }
    }

    public void addAnimationsToLayer(rp0 rp0Var) {
        rp0Var.addAnimation(this.j);
        rp0Var.addAnimation(this.m);
        rp0Var.addAnimation(this.n);
        rp0Var.addAnimation(this.f);
        rp0Var.addAnimation(this.g);
        rp0Var.addAnimation(this.h);
        rp0Var.addAnimation(this.i);
        rp0Var.addAnimation(this.k);
        rp0Var.addAnimation(this.l);
    }

    public void addListener(pp0.b bVar) {
        pp0<Integer, Integer> pp0Var = this.j;
        if (pp0Var != null) {
            pp0Var.addUpdateListener(bVar);
        }
        pp0<?, Float> pp0Var2 = this.m;
        if (pp0Var2 != null) {
            pp0Var2.addUpdateListener(bVar);
        }
        pp0<?, Float> pp0Var3 = this.n;
        if (pp0Var3 != null) {
            pp0Var3.addUpdateListener(bVar);
        }
        pp0<PointF, PointF> pp0Var4 = this.f;
        if (pp0Var4 != null) {
            pp0Var4.addUpdateListener(bVar);
        }
        pp0<?, PointF> pp0Var5 = this.g;
        if (pp0Var5 != null) {
            pp0Var5.addUpdateListener(bVar);
        }
        pp0<i4e, i4e> pp0Var6 = this.h;
        if (pp0Var6 != null) {
            pp0Var6.addUpdateListener(bVar);
        }
        pp0<Float, Float> pp0Var7 = this.i;
        if (pp0Var7 != null) {
            pp0Var7.addUpdateListener(bVar);
        }
        xs5 xs5Var = this.k;
        if (xs5Var != null) {
            xs5Var.addUpdateListener(bVar);
        }
        xs5 xs5Var2 = this.l;
        if (xs5Var2 != null) {
            xs5Var2.addUpdateListener(bVar);
        }
    }

    public <T> boolean applyValueCallback(T t, @l1b sb9<T> sb9Var) {
        if (t == kb9.f) {
            pp0<PointF, PointF> pp0Var = this.f;
            if (pp0Var == null) {
                this.f = new hah(sb9Var, new PointF());
                return true;
            }
            pp0Var.setValueCallback(sb9Var);
            return true;
        }
        if (t == kb9.g) {
            pp0<?, PointF> pp0Var2 = this.g;
            if (pp0Var2 == null) {
                this.g = new hah(sb9Var, new PointF());
                return true;
            }
            pp0Var2.setValueCallback(sb9Var);
            return true;
        }
        if (t == kb9.h) {
            pp0<?, PointF> pp0Var3 = this.g;
            if (pp0Var3 instanceof bcf) {
                ((bcf) pp0Var3).setXValueCallback(sb9Var);
                return true;
            }
        }
        if (t == kb9.i) {
            pp0<?, PointF> pp0Var4 = this.g;
            if (pp0Var4 instanceof bcf) {
                ((bcf) pp0Var4).setYValueCallback(sb9Var);
                return true;
            }
        }
        if (t == kb9.o) {
            pp0<i4e, i4e> pp0Var5 = this.h;
            if (pp0Var5 == null) {
                this.h = new hah(sb9Var, new i4e());
                return true;
            }
            pp0Var5.setValueCallback(sb9Var);
            return true;
        }
        if (t == kb9.p) {
            pp0<Float, Float> pp0Var6 = this.i;
            if (pp0Var6 == null) {
                this.i = new hah(sb9Var, Float.valueOf(0.0f));
                return true;
            }
            pp0Var6.setValueCallback(sb9Var);
            return true;
        }
        if (t == kb9.c) {
            pp0<Integer, Integer> pp0Var7 = this.j;
            if (pp0Var7 == null) {
                this.j = new hah(sb9Var, 100);
                return true;
            }
            pp0Var7.setValueCallback(sb9Var);
            return true;
        }
        if (t == kb9.C) {
            pp0<?, Float> pp0Var8 = this.m;
            if (pp0Var8 == null) {
                this.m = new hah(sb9Var, Float.valueOf(100.0f));
                return true;
            }
            pp0Var8.setValueCallback(sb9Var);
            return true;
        }
        if (t == kb9.D) {
            pp0<?, Float> pp0Var9 = this.n;
            if (pp0Var9 == null) {
                this.n = new hah(sb9Var, Float.valueOf(100.0f));
                return true;
            }
            pp0Var9.setValueCallback(sb9Var);
            return true;
        }
        if (t == kb9.q) {
            if (this.k == null) {
                this.k = new xs5(Collections.singletonList(new pf8(Float.valueOf(0.0f))));
            }
            this.k.setValueCallback(sb9Var);
            return true;
        }
        if (t != kb9.r) {
            return false;
        }
        if (this.l == null) {
            this.l = new xs5(Collections.singletonList(new pf8(Float.valueOf(0.0f))));
        }
        this.l.setValueCallback(sb9Var);
        return true;
    }

    @l1b
    public pp0<?, Float> getEndOpacity() {
        return this.n;
    }

    public Matrix getMatrix() {
        PointF value;
        this.a.reset();
        pp0<?, PointF> pp0Var = this.g;
        if (pp0Var != null && (value = pp0Var.getValue()) != null) {
            float f = value.x;
            if (f != 0.0f || value.y != 0.0f) {
                this.a.preTranslate(f, value.y);
            }
        }
        pp0<Float, Float> pp0Var2 = this.i;
        if (pp0Var2 != null) {
            float fFloatValue = pp0Var2 instanceof hah ? pp0Var2.getValue().floatValue() : ((xs5) pp0Var2).getFloatValue();
            if (fFloatValue != 0.0f) {
                this.a.preRotate(fFloatValue);
            }
        }
        xs5 xs5Var = this.k;
        if (xs5Var != null) {
            xs5 xs5Var2 = this.l;
            float fCos = xs5Var2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-xs5Var2.getFloatValue()) + 90.0f));
            xs5 xs5Var3 = this.l;
            float fSin = xs5Var3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-xs5Var3.getFloatValue()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(xs5Var.getFloatValue()));
            clearSkewValues();
            float[] fArr = this.e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f2 = -fSin;
            fArr[3] = f2;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.b.setValues(fArr);
            clearSkewValues();
            float[] fArr2 = this.e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.c.setValues(fArr2);
            clearSkewValues();
            float[] fArr3 = this.e;
            fArr3[0] = fCos;
            fArr3[1] = f2;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.d.setValues(fArr3);
            this.c.preConcat(this.b);
            this.d.preConcat(this.c);
            this.a.preConcat(this.d);
        }
        pp0<i4e, i4e> pp0Var3 = this.h;
        if (pp0Var3 != null) {
            i4e value2 = pp0Var3.getValue();
            if (value2.getScaleX() != 1.0f || value2.getScaleY() != 1.0f) {
                this.a.preScale(value2.getScaleX(), value2.getScaleY());
            }
        }
        pp0<PointF, PointF> pp0Var4 = this.f;
        if (pp0Var4 != null) {
            PointF value3 = pp0Var4.getValue();
            float f3 = value3.x;
            if (f3 != 0.0f || value3.y != 0.0f) {
                this.a.preTranslate(-f3, -value3.y);
            }
        }
        return this.a;
    }

    public Matrix getMatrixForRepeater(float f) {
        pp0<?, PointF> pp0Var = this.g;
        PointF value = pp0Var == null ? null : pp0Var.getValue();
        pp0<i4e, i4e> pp0Var2 = this.h;
        i4e value2 = pp0Var2 == null ? null : pp0Var2.getValue();
        this.a.reset();
        if (value != null) {
            this.a.preTranslate(value.x * f, value.y * f);
        }
        if (value2 != null) {
            double d = f;
            this.a.preScale((float) Math.pow(value2.getScaleX(), d), (float) Math.pow(value2.getScaleY(), d));
        }
        pp0<Float, Float> pp0Var3 = this.i;
        if (pp0Var3 != null) {
            float fFloatValue = pp0Var3.getValue().floatValue();
            pp0<PointF, PointF> pp0Var4 = this.f;
            PointF value3 = pp0Var4 != null ? pp0Var4.getValue() : null;
            this.a.preRotate(fFloatValue * f, value3 == null ? 0.0f : value3.x, value3 != null ? value3.y : 0.0f);
        }
        return this.a;
    }

    @l1b
    public pp0<?, Integer> getOpacity() {
        return this.j;
    }

    @l1b
    public pp0<?, Float> getStartOpacity() {
        return this.m;
    }

    public void setProgress(float f) {
        pp0<Integer, Integer> pp0Var = this.j;
        if (pp0Var != null) {
            pp0Var.setProgress(f);
        }
        pp0<?, Float> pp0Var2 = this.m;
        if (pp0Var2 != null) {
            pp0Var2.setProgress(f);
        }
        pp0<?, Float> pp0Var3 = this.n;
        if (pp0Var3 != null) {
            pp0Var3.setProgress(f);
        }
        pp0<PointF, PointF> pp0Var4 = this.f;
        if (pp0Var4 != null) {
            pp0Var4.setProgress(f);
        }
        pp0<?, PointF> pp0Var5 = this.g;
        if (pp0Var5 != null) {
            pp0Var5.setProgress(f);
        }
        pp0<i4e, i4e> pp0Var6 = this.h;
        if (pp0Var6 != null) {
            pp0Var6.setProgress(f);
        }
        pp0<Float, Float> pp0Var7 = this.i;
        if (pp0Var7 != null) {
            pp0Var7.setProgress(f);
        }
        xs5 xs5Var = this.k;
        if (xs5Var != null) {
            xs5Var.setProgress(f);
        }
        xs5 xs5Var2 = this.l;
        if (xs5Var2 != null) {
            xs5Var2.setProgress(f);
        }
    }
}
