package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class nmc implements z1c, pp0.b, pe8 {
    public static final float p = 0.47829f;
    public static final float q = 0.25f;
    public final String b;
    public final xa9 c;
    public final omc.a d;
    public final boolean e;
    public final boolean f;
    public final pp0<?, Float> g;
    public final pp0<?, PointF> h;
    public final pp0<?, Float> i;

    @l1b
    public final pp0<?, Float> j;
    public final pp0<?, Float> k;

    @l1b
    public final pp0<?, Float> l;
    public final pp0<?, Float> m;
    public boolean o;
    public final Path a = new Path();
    public final ko2 n = new ko2();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[omc.a.values().length];
            a = iArr;
            try {
                iArr[omc.a.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[omc.a.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public nmc(xa9 xa9Var, rp0 rp0Var, omc omcVar) {
        this.c = xa9Var;
        this.b = omcVar.getName();
        omc.a type = omcVar.getType();
        this.d = type;
        this.e = omcVar.isHidden();
        this.f = omcVar.isReversed();
        pp0<Float, Float> pp0VarCreateAnimation = omcVar.getPoints().createAnimation();
        this.g = pp0VarCreateAnimation;
        pp0<PointF, PointF> pp0VarCreateAnimation2 = omcVar.getPosition().createAnimation();
        this.h = pp0VarCreateAnimation2;
        pp0<Float, Float> pp0VarCreateAnimation3 = omcVar.getRotation().createAnimation();
        this.i = pp0VarCreateAnimation3;
        pp0<Float, Float> pp0VarCreateAnimation4 = omcVar.getOuterRadius().createAnimation();
        this.k = pp0VarCreateAnimation4;
        pp0<Float, Float> pp0VarCreateAnimation5 = omcVar.getOuterRoundedness().createAnimation();
        this.m = pp0VarCreateAnimation5;
        omc.a aVar = omc.a.STAR;
        if (type == aVar) {
            this.j = omcVar.getInnerRadius().createAnimation();
            this.l = omcVar.getInnerRoundedness().createAnimation();
        } else {
            this.j = null;
            this.l = null;
        }
        rp0Var.addAnimation(pp0VarCreateAnimation);
        rp0Var.addAnimation(pp0VarCreateAnimation2);
        rp0Var.addAnimation(pp0VarCreateAnimation3);
        rp0Var.addAnimation(pp0VarCreateAnimation4);
        rp0Var.addAnimation(pp0VarCreateAnimation5);
        if (type == aVar) {
            rp0Var.addAnimation(this.j);
            rp0Var.addAnimation(this.l);
        }
        pp0VarCreateAnimation.addUpdateListener(this);
        pp0VarCreateAnimation2.addUpdateListener(this);
        pp0VarCreateAnimation3.addUpdateListener(this);
        pp0VarCreateAnimation4.addUpdateListener(this);
        pp0VarCreateAnimation5.addUpdateListener(this);
        if (type == aVar) {
            this.j.addUpdateListener(this);
            this.l.addUpdateListener(this);
        }
    }

    private void createPolygonPath() {
        int iFloor = (int) Math.floor(this.g.getValue().floatValue());
        pp0<?, Float> pp0Var = this.i;
        double radians = Math.toRadians((pp0Var == null ? 0.0d : pp0Var.getValue().floatValue()) - 90.0d);
        double d = iFloor;
        float fFloatValue = this.m.getValue().floatValue() / 100.0f;
        float fFloatValue2 = this.k.getValue().floatValue();
        double d2 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d2);
        float fSin = (float) (Math.sin(radians) * d2);
        this.a.moveTo(fCos, fSin);
        double d3 = (float) (6.283185307179586d / d);
        double d4 = radians + d3;
        double dCeil = Math.ceil(d);
        int i = 0;
        while (i < dCeil) {
            float fCos2 = (float) (Math.cos(d4) * d2);
            double d5 = dCeil;
            float fSin2 = (float) (d2 * Math.sin(d4));
            if (fFloatValue != 0.0f) {
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f = fFloatValue2 * fFloatValue * 0.25f;
                this.a.cubicTo(fCos - (fCos3 * f), fSin - (fSin3 * f), fCos2 + (((float) Math.cos(dAtan3)) * f), fSin2 + (f * ((float) Math.sin(dAtan3))), fCos2, fSin2);
            } else {
                this.a.lineTo(fCos2, fSin2);
            }
            d4 += d3;
            i++;
            fSin = fSin2;
            fCos = fCos2;
            dCeil = d5;
            d2 = d2;
            d3 = d3;
        }
        PointF value = this.h.getValue();
        this.a.offset(value.x, value.y);
        this.a.close();
    }

    private void createStarPath() {
        float f;
        float f2;
        double d;
        float fSin;
        float f3;
        float f4;
        float f5;
        float fFloatValue = this.g.getValue().floatValue();
        pp0<?, Float> pp0Var = this.i;
        double radians = Math.toRadians((pp0Var == null ? 0.0d : pp0Var.getValue().floatValue()) - 90.0d);
        double d2 = fFloatValue;
        float f6 = (float) (6.283185307179586d / d2);
        if (this.f) {
            f6 *= -1.0f;
        }
        float f7 = f6 / 2.0f;
        float f8 = fFloatValue - ((int) fFloatValue);
        if (f8 != 0.0f) {
            radians += (double) ((1.0f - f8) * f7);
        }
        float fFloatValue2 = this.k.getValue().floatValue();
        float fFloatValue3 = this.j.getValue().floatValue();
        pp0<?, Float> pp0Var2 = this.l;
        float fFloatValue4 = pp0Var2 != null ? pp0Var2.getValue().floatValue() / 100.0f : 0.0f;
        pp0<?, Float> pp0Var3 = this.m;
        float fFloatValue5 = pp0Var3 != null ? pp0Var3.getValue().floatValue() / 100.0f : 0.0f;
        if (f8 != 0.0f) {
            f3 = ((fFloatValue2 - fFloatValue3) * f8) + fFloatValue3;
            double d3 = f3;
            float fCos = (float) (d3 * Math.cos(radians));
            fSin = (float) (d3 * Math.sin(radians));
            this.a.moveTo(fCos, fSin);
            d = radians + ((double) ((f6 * f8) / 2.0f));
            f = fCos;
            f2 = f7;
        } else {
            double d4 = fFloatValue2;
            float fCos2 = (float) (Math.cos(radians) * d4);
            float fSin2 = (float) (d4 * Math.sin(radians));
            this.a.moveTo(fCos2, fSin2);
            f = fCos2;
            f2 = f7;
            d = radians + ((double) f2);
            fSin = fSin2;
            f3 = 0.0f;
        }
        double dCeil = Math.ceil(d2) * 2.0d;
        int i = 0;
        float f9 = f2;
        float f10 = f;
        boolean z = false;
        while (true) {
            double d5 = i;
            if (d5 >= dCeil) {
                PointF value = this.h.getValue();
                this.a.offset(value.x, value.y);
                this.a.close();
                return;
            }
            float f11 = z ? fFloatValue2 : fFloatValue3;
            float f12 = (f3 == 0.0f || d5 != dCeil - 2.0d) ? f9 : (f6 * f8) / 2.0f;
            if (f3 == 0.0f || d5 != dCeil - 1.0d) {
                f3 = f11;
            }
            double d6 = f3;
            double d7 = dCeil;
            float fCos3 = (float) (d6 * Math.cos(d));
            float fSin3 = (float) (d6 * Math.sin(d));
            if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                this.a.lineTo(fCos3, fSin3);
                f4 = fFloatValue4;
                f5 = fFloatValue5;
            } else {
                f4 = fFloatValue4;
                double dAtan2 = (float) (Math.atan2(fSin, f10) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin4 = (float) Math.sin(dAtan2);
                f5 = fFloatValue5;
                double dAtan3 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan3);
                float fSin5 = (float) Math.sin(dAtan3);
                float f13 = z ? f4 : f5;
                float f14 = z ? f5 : f4;
                float f15 = (z ? fFloatValue3 : fFloatValue2) * f13 * 0.47829f;
                float f16 = fCos4 * f15;
                float f17 = f15 * fSin4;
                float f18 = (z ? fFloatValue2 : fFloatValue3) * f14 * 0.47829f;
                float f19 = fCos5 * f18;
                float f20 = f18 * fSin5;
                if (f8 != 0.0f) {
                    if (i == 0) {
                        f16 *= f8;
                        f17 *= f8;
                    } else if (d5 == d7 - 1.0d) {
                        f19 *= f8;
                        f20 *= f8;
                    }
                }
                this.a.cubicTo(f10 - f16, fSin - f17, fCos3 + f19, fSin3 + f20, fCos3, fSin3);
            }
            d += (double) f12;
            z = !z;
            i++;
            f10 = fCos3;
            fSin = fSin3;
            fFloatValue5 = f5;
            fFloatValue4 = f4;
            f3 = f3;
            f6 = f6;
            dCeil = d7;
        }
    }

    private void invalidate() {
        this.o = false;
        this.c.invalidateSelf();
    }

    @Override // defpackage.oe8
    public <T> void addValueCallback(T t, @l1b sb9<T> sb9Var) {
        pp0<?, Float> pp0Var;
        pp0<?, Float> pp0Var2;
        if (t == kb9.w) {
            this.g.setValueCallback(sb9Var);
            return;
        }
        if (t == kb9.x) {
            this.i.setValueCallback(sb9Var);
            return;
        }
        if (t == kb9.n) {
            this.h.setValueCallback(sb9Var);
            return;
        }
        if (t == kb9.y && (pp0Var2 = this.j) != null) {
            pp0Var2.setValueCallback(sb9Var);
            return;
        }
        if (t == kb9.z) {
            this.k.setValueCallback(sb9Var);
            return;
        }
        if (t == kb9.A && (pp0Var = this.l) != null) {
            pp0Var.setValueCallback(sb9Var);
        } else if (t == kb9.B) {
            this.m.setValueCallback(sb9Var);
        }
    }

    @Override // defpackage.ev2
    public String getName() {
        return this.b;
    }

    @Override // defpackage.z1c
    public Path getPath() {
        if (this.o) {
            return this.a;
        }
        this.a.reset();
        if (this.e) {
            this.o = true;
            return this.a;
        }
        int i = a.a[this.d.ordinal()];
        if (i == 1) {
            createStarPath();
        } else if (i == 2) {
            createPolygonPath();
        }
        this.a.close();
        this.n.apply(this.a);
        this.o = true;
        return this.a;
    }

    @Override // pp0.b
    public void onValueChanged() {
        invalidate();
    }

    @Override // defpackage.oe8
    public void resolveKeyPath(ne8 ne8Var, int i, List<ne8> list, ne8 ne8Var2) {
        pfa.resolveKeyPath(ne8Var, i, list, ne8Var2, this);
    }

    @Override // defpackage.ev2
    public void setContents(List<ev2> list, List<ev2> list2) {
        for (int i = 0; i < list.size(); i++) {
            ev2 ev2Var = list.get(i);
            if (ev2Var instanceof isg) {
                isg isgVar = (isg) ev2Var;
                if (isgVar.b() == fqe.a.SIMULTANEOUSLY) {
                    this.n.a(isgVar);
                    isgVar.a(this);
                }
            }
        }
    }
}
