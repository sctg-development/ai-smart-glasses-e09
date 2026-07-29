package defpackage;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class qpe {
    public final List<c93> a;
    public PointF b;
    public boolean c;

    public qpe(PointF pointF, boolean z, List<c93> list) {
        this.b = pointF;
        this.c = z;
        this.a = new ArrayList(list);
    }

    public List<c93> getCurves() {
        return this.a;
    }

    public PointF getInitialPoint() {
        return this.b;
    }

    public void interpolateBetween(qpe qpeVar, qpe qpeVar2, @it5(from = 0.0d, to = 1.0d) float f) {
        if (this.b == null) {
            this.b = new PointF();
        }
        this.c = qpeVar.isClosed() || qpeVar2.isClosed();
        if (qpeVar.getCurves().size() != qpeVar2.getCurves().size()) {
            v59.warning("Curves must have the same number of control points. Shape 1: " + qpeVar.getCurves().size() + "\tShape 2: " + qpeVar2.getCurves().size());
        }
        int iMin = Math.min(qpeVar.getCurves().size(), qpeVar2.getCurves().size());
        if (this.a.size() < iMin) {
            for (int size = this.a.size(); size < iMin; size++) {
                this.a.add(new c93());
            }
        } else if (this.a.size() > iMin) {
            for (int size2 = this.a.size() - 1; size2 >= iMin; size2--) {
                List<c93> list = this.a;
                list.remove(list.size() - 1);
            }
        }
        PointF initialPoint = qpeVar.getInitialPoint();
        PointF initialPoint2 = qpeVar2.getInitialPoint();
        setInitialPoint(pfa.lerp(initialPoint.x, initialPoint2.x, f), pfa.lerp(initialPoint.y, initialPoint2.y, f));
        for (int size3 = this.a.size() - 1; size3 >= 0; size3--) {
            c93 c93Var = qpeVar.getCurves().get(size3);
            c93 c93Var2 = qpeVar2.getCurves().get(size3);
            PointF controlPoint1 = c93Var.getControlPoint1();
            PointF controlPoint2 = c93Var.getControlPoint2();
            PointF vertex = c93Var.getVertex();
            PointF controlPoint3 = c93Var2.getControlPoint1();
            PointF controlPoint4 = c93Var2.getControlPoint2();
            PointF vertex2 = c93Var2.getVertex();
            this.a.get(size3).setControlPoint1(pfa.lerp(controlPoint1.x, controlPoint3.x, f), pfa.lerp(controlPoint1.y, controlPoint3.y, f));
            this.a.get(size3).setControlPoint2(pfa.lerp(controlPoint2.x, controlPoint4.x, f), pfa.lerp(controlPoint2.y, controlPoint4.y, f));
            this.a.get(size3).setVertex(pfa.lerp(vertex.x, vertex2.x, f), pfa.lerp(vertex.y, vertex2.y, f));
        }
    }

    public boolean isClosed() {
        return this.c;
    }

    public void setClosed(boolean z) {
        this.c = z;
    }

    public void setInitialPoint(float f, float f2) {
        if (this.b == null) {
            this.b = new PointF();
        }
        this.b.set(f, f2);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.a.size() + "closed=" + this.c + '}';
    }

    public qpe() {
        this.a = new ArrayList();
    }
}
