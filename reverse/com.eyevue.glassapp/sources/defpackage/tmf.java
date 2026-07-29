package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes3.dex */
public class tmf extends fs0 {
    public final rp0 r;
    public final String s;
    public final boolean t;
    public final pp0<Integer, Integer> u;

    @l1b
    public pp0<ColorFilter, ColorFilter> v;

    public tmf(xa9 xa9Var, rp0 rp0Var, dqe dqeVar) {
        super(xa9Var, rp0Var, dqeVar.getCapType().toPaintCap(), dqeVar.getJoinType().toPaintJoin(), dqeVar.getMiterLimit(), dqeVar.getOpacity(), dqeVar.getWidth(), dqeVar.getLineDashPattern(), dqeVar.getDashOffset());
        this.r = rp0Var;
        this.s = dqeVar.getName();
        this.t = dqeVar.isHidden();
        pp0<Integer, Integer> pp0VarCreateAnimation = dqeVar.getColor().createAnimation();
        this.u = pp0VarCreateAnimation;
        pp0VarCreateAnimation.addUpdateListener(this);
        rp0Var.addAnimation(pp0VarCreateAnimation);
    }

    @Override // defpackage.fs0, defpackage.oe8
    public <T> void addValueCallback(T t, @l1b sb9<T> sb9Var) {
        super.addValueCallback(t, sb9Var);
        if (t == kb9.b) {
            this.u.setValueCallback(sb9Var);
            return;
        }
        if (t == kb9.K) {
            pp0<ColorFilter, ColorFilter> pp0Var = this.v;
            if (pp0Var != null) {
                this.r.removeAnimation(pp0Var);
            }
            if (sb9Var == null) {
                this.v = null;
                return;
            }
            hah hahVar = new hah(sb9Var);
            this.v = hahVar;
            hahVar.addUpdateListener(this);
            this.r.addAnimation(this.u);
        }
    }

    @Override // defpackage.fs0, defpackage.mj4
    public void draw(Canvas canvas, Matrix matrix, int i) {
        if (this.t) {
            return;
        }
        this.i.setColor(((n92) this.u).getIntValue());
        pp0<ColorFilter, ColorFilter> pp0Var = this.v;
        if (pp0Var != null) {
            this.i.setColorFilter(pp0Var.getValue());
        }
        super.draw(canvas, matrix, i);
    }

    @Override // defpackage.ev2
    public String getName() {
        return this.s;
    }
}
