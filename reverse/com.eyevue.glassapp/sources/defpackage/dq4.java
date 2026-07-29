package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class dq4 implements z1c, pp0.b, pe8 {
    public static final float i = 0.55228f;
    public final String b;
    public final xa9 c;
    public final pp0<?, PointF> d;
    public final pp0<?, PointF> e;
    public final ux1 f;
    public boolean h;
    public final Path a = new Path();
    public final ko2 g = new ko2();

    public dq4(xa9 xa9Var, rp0 rp0Var, ux1 ux1Var) {
        this.b = ux1Var.getName();
        this.c = xa9Var;
        pp0<PointF, PointF> pp0VarCreateAnimation = ux1Var.getSize().createAnimation();
        this.d = pp0VarCreateAnimation;
        pp0<PointF, PointF> pp0VarCreateAnimation2 = ux1Var.getPosition().createAnimation();
        this.e = pp0VarCreateAnimation2;
        this.f = ux1Var;
        rp0Var.addAnimation(pp0VarCreateAnimation);
        rp0Var.addAnimation(pp0VarCreateAnimation2);
        pp0VarCreateAnimation.addUpdateListener(this);
        pp0VarCreateAnimation2.addUpdateListener(this);
    }

    private void invalidate() {
        this.h = false;
        this.c.invalidateSelf();
    }

    @Override // defpackage.oe8
    public <T> void addValueCallback(T t, @l1b sb9<T> sb9Var) {
        if (t == kb9.k) {
            this.d.setValueCallback(sb9Var);
        } else if (t == kb9.n) {
            this.e.setValueCallback(sb9Var);
        }
    }

    @Override // defpackage.ev2
    public String getName() {
        return this.b;
    }

    @Override // defpackage.z1c
    public Path getPath() {
        if (this.h) {
            return this.a;
        }
        this.a.reset();
        if (this.f.isHidden()) {
            this.h = true;
            return this.a;
        }
        PointF value = this.d.getValue();
        float f = value.x / 2.0f;
        float f2 = value.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.a.reset();
        if (this.f.isReversed()) {
            float f5 = -f2;
            this.a.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.a.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.a.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.a.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.a.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.a.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.a.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.a.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.a.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.a.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF value2 = this.e.getValue();
        this.a.offset(value2.x, value2.y);
        this.a.close();
        this.g.apply(this.a);
        this.h = true;
        return this.a;
    }

    @Override // pp0.b
    public void onValueChanged() {
        invalidate();
    }

    @Override // defpackage.oe8
    public void resolveKeyPath(ne8 ne8Var, int i2, List<ne8> list, ne8 ne8Var2) {
        pfa.resolveKeyPath(ne8Var, i2, list, ne8Var2, this);
    }

    @Override // defpackage.ev2
    public void setContents(List<ev2> list, List<ev2> list2) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            ev2 ev2Var = list.get(i2);
            if (ev2Var instanceof isg) {
                isg isgVar = (isg) ev2Var;
                if (isgVar.b() == fqe.a.SIMULTANEOUSLY) {
                    this.g.a(isgVar);
                    isgVar.a(this);
                }
            }
        }
    }
}
