package defpackage;

import android.graphics.Color;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes3.dex */
public class ek4 implements pp0.b {
    public static final double h = 0.017453292519943295d;
    public final pp0.b a;
    public final pp0<Integer, Integer> b;
    public final pp0<Float, Float> c;
    public final pp0<Float, Float> d;
    public final pp0<Float, Float> e;
    public final pp0<Float, Float> f;
    public boolean g = true;

    public class a extends sb9<Float> {
        public final /* synthetic */ sb9 d;

        public a(sb9 sb9Var) {
            this.d = sb9Var;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.sb9
        @l1b
        public Float getValue(za9<Float> za9Var) {
            Float f = (Float) this.d.getValue(za9Var);
            if (f == null) {
                return null;
            }
            return Float.valueOf(f.floatValue() * 2.55f);
        }
    }

    public ek4(pp0.b bVar, rp0 rp0Var, ck4 ck4Var) {
        this.a = bVar;
        pp0<Integer, Integer> pp0VarCreateAnimation = ck4Var.getColor().createAnimation();
        this.b = pp0VarCreateAnimation;
        pp0VarCreateAnimation.addUpdateListener(this);
        rp0Var.addAnimation(pp0VarCreateAnimation);
        pp0<Float, Float> pp0VarCreateAnimation2 = ck4Var.getOpacity().createAnimation();
        this.c = pp0VarCreateAnimation2;
        pp0VarCreateAnimation2.addUpdateListener(this);
        rp0Var.addAnimation(pp0VarCreateAnimation2);
        pp0<Float, Float> pp0VarCreateAnimation3 = ck4Var.getDirection().createAnimation();
        this.d = pp0VarCreateAnimation3;
        pp0VarCreateAnimation3.addUpdateListener(this);
        rp0Var.addAnimation(pp0VarCreateAnimation3);
        pp0<Float, Float> pp0VarCreateAnimation4 = ck4Var.getDistance().createAnimation();
        this.e = pp0VarCreateAnimation4;
        pp0VarCreateAnimation4.addUpdateListener(this);
        rp0Var.addAnimation(pp0VarCreateAnimation4);
        pp0<Float, Float> pp0VarCreateAnimation5 = ck4Var.getRadius().createAnimation();
        this.f = pp0VarCreateAnimation5;
        pp0VarCreateAnimation5.addUpdateListener(this);
        rp0Var.addAnimation(pp0VarCreateAnimation5);
    }

    public void applyTo(Paint paint) {
        if (this.g) {
            this.g = false;
            double dFloatValue = ((double) this.d.getValue().floatValue()) * 0.017453292519943295d;
            float fFloatValue = this.e.getValue().floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = this.b.getValue().intValue();
            paint.setShadowLayer(this.f.getValue().floatValue(), fSin, fCos, Color.argb(Math.round(this.c.getValue().floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    @Override // pp0.b
    public void onValueChanged() {
        this.g = true;
        this.a.onValueChanged();
    }

    public void setColorCallback(@l1b sb9<Integer> sb9Var) {
        this.b.setValueCallback(sb9Var);
    }

    public void setDirectionCallback(@l1b sb9<Float> sb9Var) {
        this.d.setValueCallback(sb9Var);
    }

    public void setDistanceCallback(@l1b sb9<Float> sb9Var) {
        this.e.setValueCallback(sb9Var);
    }

    public void setOpacityCallback(@l1b sb9<Float> sb9Var) {
        if (sb9Var == null) {
            this.c.setValueCallback(null);
        } else {
            this.c.setValueCallback(new a(sb9Var));
        }
    }

    public void setRadiusCallback(@l1b sb9<Float> sb9Var) {
        this.f.setValueCallback(sb9Var);
    }
}
