package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class pj5 implements mj4, pp0.b, pe8 {
    public final Path a;
    public final Paint b;
    public final rp0 c;
    public final String d;
    public final boolean e;
    public final List<z1c> f;
    public final pp0<Integer, Integer> g;
    public final pp0<Integer, Integer> h;

    @l1b
    public pp0<ColorFilter, ColorFilter> i;
    public final xa9 j;

    @l1b
    public pp0<Float, Float> k;
    public float l;

    @l1b
    public ek4 m;

    public pj5(xa9 xa9Var, rp0 rp0Var, spe speVar) {
        Path path = new Path();
        this.a = path;
        this.b = new pg8(1);
        this.f = new ArrayList();
        this.c = rp0Var;
        this.d = speVar.getName();
        this.e = speVar.isHidden();
        this.j = xa9Var;
        if (rp0Var.getBlurEffect() != null) {
            pp0<Float, Float> pp0VarCreateAnimation = rp0Var.getBlurEffect().getBlurriness().createAnimation();
            this.k = pp0VarCreateAnimation;
            pp0VarCreateAnimation.addUpdateListener(this);
            rp0Var.addAnimation(this.k);
        }
        if (rp0Var.getDropShadowEffect() != null) {
            this.m = new ek4(this, rp0Var, rp0Var.getDropShadowEffect());
        }
        if (speVar.getColor() == null || speVar.getOpacity() == null) {
            this.g = null;
            this.h = null;
            return;
        }
        path.setFillType(speVar.getFillType());
        pp0<Integer, Integer> pp0VarCreateAnimation2 = speVar.getColor().createAnimation();
        this.g = pp0VarCreateAnimation2;
        pp0VarCreateAnimation2.addUpdateListener(this);
        rp0Var.addAnimation(pp0VarCreateAnimation2);
        pp0<Integer, Integer> pp0VarCreateAnimation3 = speVar.getOpacity().createAnimation();
        this.h = pp0VarCreateAnimation3;
        pp0VarCreateAnimation3.addUpdateListener(this);
        rp0Var.addAnimation(pp0VarCreateAnimation3);
    }

    @Override // defpackage.oe8
    public <T> void addValueCallback(T t, @l1b sb9<T> sb9Var) {
        ek4 ek4Var;
        ek4 ek4Var2;
        ek4 ek4Var3;
        ek4 ek4Var4;
        ek4 ek4Var5;
        if (t == kb9.a) {
            this.g.setValueCallback(sb9Var);
            return;
        }
        if (t == kb9.d) {
            this.h.setValueCallback(sb9Var);
            return;
        }
        if (t == kb9.K) {
            pp0<ColorFilter, ColorFilter> pp0Var = this.i;
            if (pp0Var != null) {
                this.c.removeAnimation(pp0Var);
            }
            if (sb9Var == null) {
                this.i = null;
                return;
            }
            hah hahVar = new hah(sb9Var);
            this.i = hahVar;
            hahVar.addUpdateListener(this);
            this.c.addAnimation(this.i);
            return;
        }
        if (t == kb9.j) {
            pp0<Float, Float> pp0Var2 = this.k;
            if (pp0Var2 != null) {
                pp0Var2.setValueCallback(sb9Var);
                return;
            }
            hah hahVar2 = new hah(sb9Var);
            this.k = hahVar2;
            hahVar2.addUpdateListener(this);
            this.c.addAnimation(this.k);
            return;
        }
        if (t == kb9.e && (ek4Var5 = this.m) != null) {
            ek4Var5.setColorCallback(sb9Var);
            return;
        }
        if (t == kb9.G && (ek4Var4 = this.m) != null) {
            ek4Var4.setOpacityCallback(sb9Var);
            return;
        }
        if (t == kb9.H && (ek4Var3 = this.m) != null) {
            ek4Var3.setDirectionCallback(sb9Var);
            return;
        }
        if (t == kb9.I && (ek4Var2 = this.m) != null) {
            ek4Var2.setDistanceCallback(sb9Var);
        } else {
            if (t != kb9.J || (ek4Var = this.m) == null) {
                return;
            }
            ek4Var.setRadiusCallback(sb9Var);
        }
    }

    @Override // defpackage.mj4
    public void draw(Canvas canvas, Matrix matrix, int i) {
        if (this.e) {
            return;
        }
        ig8.beginSection("FillContent#draw");
        this.b.setColor((pfa.clamp((int) ((((i / 255.0f) * this.h.getValue().intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (((n92) this.g).getIntValue() & 16777215));
        pp0<ColorFilter, ColorFilter> pp0Var = this.i;
        if (pp0Var != null) {
            this.b.setColorFilter(pp0Var.getValue());
        }
        pp0<Float, Float> pp0Var2 = this.k;
        if (pp0Var2 != null) {
            float fFloatValue = pp0Var2.getValue().floatValue();
            if (fFloatValue == 0.0f) {
                this.b.setMaskFilter(null);
            } else if (fFloatValue != this.l) {
                this.b.setMaskFilter(this.c.getBlurMaskFilter(fFloatValue));
            }
            this.l = fFloatValue;
        }
        ek4 ek4Var = this.m;
        if (ek4Var != null) {
            ek4Var.applyTo(this.b);
        }
        this.a.reset();
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            this.a.addPath(this.f.get(i2).getPath(), matrix);
        }
        canvas.drawPath(this.a, this.b);
        ig8.endSection("FillContent#draw");
    }

    @Override // defpackage.mj4
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        this.a.reset();
        for (int i = 0; i < this.f.size(); i++) {
            this.a.addPath(this.f.get(i).getPath(), matrix);
        }
        this.a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // defpackage.ev2
    public String getName() {
        return this.d;
    }

    @Override // pp0.b
    public void onValueChanged() {
        this.j.invalidateSelf();
    }

    @Override // defpackage.oe8
    public void resolveKeyPath(ne8 ne8Var, int i, List<ne8> list, ne8 ne8Var2) {
        pfa.resolveKeyPath(ne8Var, i, list, ne8Var2, this);
    }

    @Override // defpackage.ev2
    public void setContents(List<ev2> list, List<ev2> list2) {
        for (int i = 0; i < list2.size(); i++) {
            ev2 ev2Var = list2.get(i);
            if (ev2Var instanceof z1c) {
                this.f.add((z1c) ev2Var);
            }
        }
    }
}
