package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class xcd implements pp0.b, pe8, z1c {
    public final String c;
    public final boolean d;
    public final xa9 e;
    public final pp0<?, PointF> f;
    public final pp0<?, PointF> g;
    public final pp0<?, Float> h;
    public boolean k;
    public final Path a = new Path();
    public final RectF b = new RectF();
    public final ko2 i = new ko2();

    @l1b
    public pp0<Float, Float> j = null;

    public xcd(xa9 xa9Var, rp0 rp0Var, ycd ycdVar) {
        this.c = ycdVar.getName();
        this.d = ycdVar.isHidden();
        this.e = xa9Var;
        pp0<PointF, PointF> pp0VarCreateAnimation = ycdVar.getPosition().createAnimation();
        this.f = pp0VarCreateAnimation;
        pp0<PointF, PointF> pp0VarCreateAnimation2 = ycdVar.getSize().createAnimation();
        this.g = pp0VarCreateAnimation2;
        pp0<Float, Float> pp0VarCreateAnimation3 = ycdVar.getCornerRadius().createAnimation();
        this.h = pp0VarCreateAnimation3;
        rp0Var.addAnimation(pp0VarCreateAnimation);
        rp0Var.addAnimation(pp0VarCreateAnimation2);
        rp0Var.addAnimation(pp0VarCreateAnimation3);
        pp0VarCreateAnimation.addUpdateListener(this);
        pp0VarCreateAnimation2.addUpdateListener(this);
        pp0VarCreateAnimation3.addUpdateListener(this);
    }

    private void invalidate() {
        this.k = false;
        this.e.invalidateSelf();
    }

    @Override // defpackage.oe8
    public <T> void addValueCallback(T t, @l1b sb9<T> sb9Var) {
        if (t == kb9.l) {
            this.g.setValueCallback(sb9Var);
        } else if (t == kb9.n) {
            this.f.setValueCallback(sb9Var);
        } else if (t == kb9.m) {
            this.h.setValueCallback(sb9Var);
        }
    }

    @Override // defpackage.ev2
    public String getName() {
        return this.c;
    }

    @Override // defpackage.z1c
    public Path getPath() {
        pp0<Float, Float> pp0Var;
        if (this.k) {
            return this.a;
        }
        this.a.reset();
        if (this.d) {
            this.k = true;
            return this.a;
        }
        PointF value = this.g.getValue();
        float f = value.x / 2.0f;
        float f2 = value.y / 2.0f;
        pp0<?, Float> pp0Var2 = this.h;
        float floatValue = pp0Var2 == null ? 0.0f : ((xs5) pp0Var2).getFloatValue();
        if (floatValue == 0.0f && (pp0Var = this.j) != null) {
            floatValue = Math.min(pp0Var.getValue().floatValue(), Math.min(f, f2));
        }
        float fMin = Math.min(f, f2);
        if (floatValue > fMin) {
            floatValue = fMin;
        }
        PointF value2 = this.f.getValue();
        this.a.moveTo(value2.x + f, (value2.y - f2) + floatValue);
        this.a.lineTo(value2.x + f, (value2.y + f2) - floatValue);
        if (floatValue > 0.0f) {
            RectF rectF = this.b;
            float f3 = value2.x;
            float f4 = floatValue * 2.0f;
            float f5 = value2.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.a.arcTo(this.b, 0.0f, 90.0f, false);
        }
        this.a.lineTo((value2.x - f) + floatValue, value2.y + f2);
        if (floatValue > 0.0f) {
            RectF rectF2 = this.b;
            float f6 = value2.x;
            float f7 = value2.y;
            float f8 = floatValue * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.a.arcTo(this.b, 90.0f, 90.0f, false);
        }
        this.a.lineTo(value2.x - f, (value2.y - f2) + floatValue);
        if (floatValue > 0.0f) {
            RectF rectF3 = this.b;
            float f9 = value2.x;
            float f10 = value2.y;
            float f11 = floatValue * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.a.arcTo(this.b, 180.0f, 90.0f, false);
        }
        this.a.lineTo((value2.x + f) - floatValue, value2.y - f2);
        if (floatValue > 0.0f) {
            RectF rectF4 = this.b;
            float f12 = value2.x;
            float f13 = floatValue * 2.0f;
            float f14 = value2.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.a.arcTo(this.b, 270.0f, 90.0f, false);
        }
        this.a.close();
        this.i.apply(this.a);
        this.k = true;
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

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[SYNTHETIC] */
    @Override // defpackage.ev2
    public void setContents(List<ev2> list, List<ev2> list2) {
        for (int i = 0; i < list.size(); i++) {
            ev2 ev2Var = list.get(i);
            if (ev2Var instanceof isg) {
                isg isgVar = (isg) ev2Var;
                if (isgVar.b() == fqe.a.SIMULTANEOUSLY) {
                    this.i.a(isgVar);
                    isgVar.a(this);
                } else if (ev2Var instanceof qtd) {
                    this.j = ((qtd) ev2Var).getRoundedCorners();
                }
            } else if (ev2Var instanceof qtd) {
                this.j = ((qtd) ev2Var).getRoundedCorners();
            }
        }
    }
}
