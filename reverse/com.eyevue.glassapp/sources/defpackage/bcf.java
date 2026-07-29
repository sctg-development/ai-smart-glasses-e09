package defpackage;

import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public class bcf extends pp0<PointF, PointF> {
    public final PointF i;
    public final PointF j;
    public final pp0<Float, Float> k;
    public final pp0<Float, Float> l;

    @l1b
    public sb9<Float> m;

    @l1b
    public sb9<Float> n;

    public bcf(pp0<Float, Float> pp0Var, pp0<Float, Float> pp0Var2) {
        super(Collections.emptyList());
        this.i = new PointF();
        this.j = new PointF();
        this.k = pp0Var;
        this.l = pp0Var2;
        setProgress(getProgress());
    }

    @Override // defpackage.pp0
    public void setProgress(float f) {
        this.k.setProgress(f);
        this.l.setProgress(f);
        this.i.set(this.k.getValue().floatValue(), this.l.getValue().floatValue());
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).onValueChanged();
        }
    }

    public void setXValueCallback(@l1b sb9<Float> sb9Var) {
        sb9<Float> sb9Var2 = this.m;
        if (sb9Var2 != null) {
            sb9Var2.setAnimation(null);
        }
        this.m = sb9Var;
        if (sb9Var != null) {
            sb9Var.setAnimation(this);
        }
    }

    public void setYValueCallback(@l1b sb9<Float> sb9Var) {
        sb9<Float> sb9Var2 = this.n;
        if (sb9Var2 != null) {
            sb9Var2.setAnimation(null);
        }
        this.n = sb9Var;
        if (sb9Var != null) {
            sb9Var.setAnimation(this);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.pp0
    public PointF getValue() {
        return getValue((pf8<PointF>) null, 0.0f);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.pp0
    public PointF getValue(pf8<PointF> pf8Var, float f) {
        Float valueInternal;
        pf8<Float> pf8VarA;
        pf8<Float> pf8VarA2;
        Float valueInternal2 = null;
        if (this.m == null || (pf8VarA2 = this.k.a()) == null) {
            valueInternal = null;
        } else {
            float fC = this.k.c();
            Float f2 = pf8VarA2.h;
            sb9<Float> sb9Var = this.m;
            float f3 = pf8VarA2.g;
            valueInternal = sb9Var.getValueInternal(f3, f2 == null ? f3 : f2.floatValue(), pf8VarA2.b, pf8VarA2.c, f, f, fC);
        }
        if (this.n != null && (pf8VarA = this.l.a()) != null) {
            float fC2 = this.l.c();
            Float f4 = pf8VarA.h;
            sb9<Float> sb9Var2 = this.n;
            float f5 = pf8VarA.g;
            valueInternal2 = sb9Var2.getValueInternal(f5, f4 == null ? f5 : f4.floatValue(), pf8VarA.b, pf8VarA.c, f, f, fC2);
        }
        if (valueInternal == null) {
            this.j.set(this.i.x, 0.0f);
        } else {
            this.j.set(valueInternal.floatValue(), 0.0f);
        }
        if (valueInternal2 == null) {
            PointF pointF = this.j;
            pointF.set(pointF.x, this.i.y);
        } else {
            PointF pointF2 = this.j;
            pointF2.set(pointF2.x, valueInternal2.floatValue());
        }
        return this.j;
    }
}
