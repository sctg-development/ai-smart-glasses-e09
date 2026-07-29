package defpackage;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes3.dex */
public class k2c extends pf8<PointF> {

    @l1b
    public Path s;
    public final pf8<PointF> t;

    public k2c(s99 s99Var, pf8<PointF> pf8Var) {
        super(s99Var, pf8Var.b, pf8Var.c, pf8Var.d, pf8Var.e, pf8Var.f, pf8Var.g, pf8Var.h);
        this.t = pf8Var;
        createPath();
    }

    @l1b
    public Path a() {
        return this.s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void createPath() {
        T t;
        T t2;
        T t3 = this.c;
        boolean z = (t3 == 0 || (t2 = this.b) == 0 || !((PointF) t2).equals(((PointF) t3).x, ((PointF) t3).y)) ? false : true;
        T t4 = this.b;
        if (t4 == 0 || (t = this.c) == 0 || z) {
            return;
        }
        pf8<PointF> pf8Var = this.t;
        this.s = h9h.createPath((PointF) t4, (PointF) t, pf8Var.o, pf8Var.p);
    }
}
