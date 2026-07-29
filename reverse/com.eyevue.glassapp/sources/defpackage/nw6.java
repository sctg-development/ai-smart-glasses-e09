package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class nw6 implements mj4, pp0.b, pe8 {
    public static final int v = 32;

    @kya
    public final String a;
    public final boolean b;
    public final rp0 c;
    public final q89<LinearGradient> d = new q89<>();
    public final q89<RadialGradient> e = new q89<>();
    public final Path f;
    public final Paint g;
    public final RectF h;
    public final List<z1c> i;
    public final sw6 j;
    public final pp0<iw6, iw6> k;
    public final pp0<Integer, Integer> l;
    public final pp0<PointF, PointF> m;
    public final pp0<PointF, PointF> n;

    @l1b
    public pp0<ColorFilter, ColorFilter> o;

    @l1b
    public hah p;
    public final xa9 q;
    public final int r;

    @l1b
    public pp0<Float, Float> s;
    public float t;

    @l1b
    public ek4 u;

    public nw6(xa9 xa9Var, rp0 rp0Var, mw6 mw6Var) {
        Path path = new Path();
        this.f = path;
        this.g = new pg8(1);
        this.h = new RectF();
        this.i = new ArrayList();
        this.t = 0.0f;
        this.c = rp0Var;
        this.a = mw6Var.getName();
        this.b = mw6Var.isHidden();
        this.q = xa9Var;
        this.j = mw6Var.getGradientType();
        path.setFillType(mw6Var.getFillType());
        this.r = (int) (xa9Var.getComposition().getDuration() / 32.0f);
        pp0<iw6, iw6> pp0VarCreateAnimation = mw6Var.getGradientColor().createAnimation();
        this.k = pp0VarCreateAnimation;
        pp0VarCreateAnimation.addUpdateListener(this);
        rp0Var.addAnimation(pp0VarCreateAnimation);
        pp0<Integer, Integer> pp0VarCreateAnimation2 = mw6Var.getOpacity().createAnimation();
        this.l = pp0VarCreateAnimation2;
        pp0VarCreateAnimation2.addUpdateListener(this);
        rp0Var.addAnimation(pp0VarCreateAnimation2);
        pp0<PointF, PointF> pp0VarCreateAnimation3 = mw6Var.getStartPoint().createAnimation();
        this.m = pp0VarCreateAnimation3;
        pp0VarCreateAnimation3.addUpdateListener(this);
        rp0Var.addAnimation(pp0VarCreateAnimation3);
        pp0<PointF, PointF> pp0VarCreateAnimation4 = mw6Var.getEndPoint().createAnimation();
        this.n = pp0VarCreateAnimation4;
        pp0VarCreateAnimation4.addUpdateListener(this);
        rp0Var.addAnimation(pp0VarCreateAnimation4);
        if (rp0Var.getBlurEffect() != null) {
            pp0<Float, Float> pp0VarCreateAnimation5 = rp0Var.getBlurEffect().getBlurriness().createAnimation();
            this.s = pp0VarCreateAnimation5;
            pp0VarCreateAnimation5.addUpdateListener(this);
            rp0Var.addAnimation(this.s);
        }
        if (rp0Var.getDropShadowEffect() != null) {
            this.u = new ek4(this, rp0Var, rp0Var.getDropShadowEffect());
        }
    }

    private int[] applyDynamicColorsIfNeeded(int[] iArr) {
        hah hahVar = this.p;
        if (hahVar != null) {
            Integer[] numArr = (Integer[]) hahVar.getValue();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    private int getGradientHash() {
        int iRound = Math.round(this.m.getProgress() * this.r);
        int iRound2 = Math.round(this.n.getProgress() * this.r);
        int iRound3 = Math.round(this.k.getProgress() * this.r);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    private LinearGradient getLinearGradient() {
        long gradientHash = getGradientHash();
        LinearGradient linearGradient = this.d.get(gradientHash);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF value = this.m.getValue();
        PointF value2 = this.n.getValue();
        iw6 value3 = this.k.getValue();
        LinearGradient linearGradient2 = new LinearGradient(value.x, value.y, value2.x, value2.y, applyDynamicColorsIfNeeded(value3.getColors()), value3.getPositions(), Shader.TileMode.CLAMP);
        this.d.put(gradientHash, linearGradient2);
        return linearGradient2;
    }

    private RadialGradient getRadialGradient() {
        long gradientHash = getGradientHash();
        RadialGradient radialGradient = this.e.get(gradientHash);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF value = this.m.getValue();
        PointF value2 = this.n.getValue();
        iw6 value3 = this.k.getValue();
        int[] iArrApplyDynamicColorsIfNeeded = applyDynamicColorsIfNeeded(value3.getColors());
        float[] positions = value3.getPositions();
        float f = value.x;
        float f2 = value.y;
        float fHypot = (float) Math.hypot(value2.x - f, value2.y - f2);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f, f2, fHypot, iArrApplyDynamicColorsIfNeeded, positions, Shader.TileMode.CLAMP);
        this.e.put(gradientHash, radialGradient2);
        return radialGradient2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oe8
    public <T> void addValueCallback(T t, @l1b sb9<T> sb9Var) {
        ek4 ek4Var;
        ek4 ek4Var2;
        ek4 ek4Var3;
        ek4 ek4Var4;
        ek4 ek4Var5;
        if (t == kb9.d) {
            this.l.setValueCallback(sb9Var);
            return;
        }
        if (t == kb9.K) {
            pp0<ColorFilter, ColorFilter> pp0Var = this.o;
            if (pp0Var != null) {
                this.c.removeAnimation(pp0Var);
            }
            if (sb9Var == null) {
                this.o = null;
                return;
            }
            hah hahVar = new hah(sb9Var);
            this.o = hahVar;
            hahVar.addUpdateListener(this);
            this.c.addAnimation(this.o);
            return;
        }
        if (t == kb9.L) {
            hah hahVar2 = this.p;
            if (hahVar2 != null) {
                this.c.removeAnimation(hahVar2);
            }
            if (sb9Var == null) {
                this.p = null;
                return;
            }
            this.d.clear();
            this.e.clear();
            hah hahVar3 = new hah(sb9Var);
            this.p = hahVar3;
            hahVar3.addUpdateListener(this);
            this.c.addAnimation(this.p);
            return;
        }
        if (t == kb9.j) {
            pp0<Float, Float> pp0Var2 = this.s;
            if (pp0Var2 != null) {
                pp0Var2.setValueCallback(sb9Var);
                return;
            }
            hah hahVar4 = new hah(sb9Var);
            this.s = hahVar4;
            hahVar4.addUpdateListener(this);
            this.c.addAnimation(this.s);
            return;
        }
        if (t == kb9.e && (ek4Var5 = this.u) != null) {
            ek4Var5.setColorCallback(sb9Var);
            return;
        }
        if (t == kb9.G && (ek4Var4 = this.u) != null) {
            ek4Var4.setOpacityCallback(sb9Var);
            return;
        }
        if (t == kb9.H && (ek4Var3 = this.u) != null) {
            ek4Var3.setDirectionCallback(sb9Var);
            return;
        }
        if (t == kb9.I && (ek4Var2 = this.u) != null) {
            ek4Var2.setDistanceCallback(sb9Var);
        } else {
            if (t != kb9.J || (ek4Var = this.u) == null) {
                return;
            }
            ek4Var.setRadiusCallback(sb9Var);
        }
    }

    @Override // defpackage.mj4
    public void draw(Canvas canvas, Matrix matrix, int i) {
        if (this.b) {
            return;
        }
        ig8.beginSection("GradientFillContent#draw");
        this.f.reset();
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            this.f.addPath(this.i.get(i2).getPath(), matrix);
        }
        this.f.computeBounds(this.h, false);
        Shader linearGradient = this.j == sw6.LINEAR ? getLinearGradient() : getRadialGradient();
        linearGradient.setLocalMatrix(matrix);
        this.g.setShader(linearGradient);
        pp0<ColorFilter, ColorFilter> pp0Var = this.o;
        if (pp0Var != null) {
            this.g.setColorFilter(pp0Var.getValue());
        }
        pp0<Float, Float> pp0Var2 = this.s;
        if (pp0Var2 != null) {
            float fFloatValue = pp0Var2.getValue().floatValue();
            if (fFloatValue == 0.0f) {
                this.g.setMaskFilter(null);
            } else if (fFloatValue != this.t) {
                this.g.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.t = fFloatValue;
        }
        ek4 ek4Var = this.u;
        if (ek4Var != null) {
            ek4Var.applyTo(this.g);
        }
        this.g.setAlpha(pfa.clamp((int) ((((i / 255.0f) * this.l.getValue().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.f, this.g);
        ig8.endSection("GradientFillContent#draw");
    }

    @Override // defpackage.mj4
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        this.f.reset();
        for (int i = 0; i < this.i.size(); i++) {
            this.f.addPath(this.i.get(i).getPath(), matrix);
        }
        this.f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // defpackage.ev2
    public String getName() {
        return this.a;
    }

    @Override // pp0.b
    public void onValueChanged() {
        this.q.invalidateSelf();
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
                this.i.add((z1c) ev2Var);
            }
        }
    }
}
