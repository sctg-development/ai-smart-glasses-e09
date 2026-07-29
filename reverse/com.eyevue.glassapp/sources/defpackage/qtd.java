package defpackage;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class qtd implements ype, pp0.b {
    public static final float e = 0.5519f;
    public final xa9 a;
    public final String b;
    public final pp0<Float, Float> c;

    @l1b
    public qpe d;

    public qtd(xa9 xa9Var, rp0 rp0Var, ptd ptdVar) {
        this.a = xa9Var;
        this.b = ptdVar.getName();
        pp0<Float, Float> pp0VarCreateAnimation = ptdVar.getCornerRadius().createAnimation();
        this.c = pp0VarCreateAnimation;
        rp0Var.addAnimation(pp0VarCreateAnimation);
        pp0VarCreateAnimation.addUpdateListener(this);
    }

    private static int floorDiv(int i, int i2) {
        int i3 = i / i2;
        return ((i ^ i2) >= 0 || i2 * i3 == i) ? i3 : i3 - 1;
    }

    private static int floorMod(int i, int i2) {
        return i - (floorDiv(i, i2) * i2);
    }

    @kya
    private qpe getShapeData(qpe qpeVar) {
        List<c93> curves = qpeVar.getCurves();
        boolean zIsClosed = qpeVar.isClosed();
        int size = curves.size() - 1;
        int i = 0;
        while (size >= 0) {
            c93 c93Var = curves.get(size);
            c93 c93Var2 = curves.get(floorMod(size - 1, curves.size()));
            PointF vertex = (size != 0 || zIsClosed) ? c93Var2.getVertex() : qpeVar.getInitialPoint();
            i = (((size != 0 || zIsClosed) ? c93Var2.getControlPoint2() : vertex).equals(vertex) && c93Var.getControlPoint1().equals(vertex) && !(!qpeVar.isClosed() && size == 0 && size == curves.size() - 1)) ? i + 2 : i + 1;
            size--;
        }
        qpe qpeVar2 = this.d;
        if (qpeVar2 == null || qpeVar2.getCurves().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new c93());
            }
            this.d = new qpe(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.d.setClosed(zIsClosed);
        return this.d;
    }

    @Override // defpackage.ev2
    public String getName() {
        return this.b;
    }

    public pp0<Float, Float> getRoundedCorners() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    @Override // defpackage.ype
    public qpe modifyShape(qpe qpeVar) {
        boolean z;
        List<c93> curves = qpeVar.getCurves();
        if (curves.size() <= 2) {
            return qpeVar;
        }
        float fFloatValue = this.c.getValue().floatValue();
        if (fFloatValue == 0.0f) {
            return qpeVar;
        }
        qpe shapeData = getShapeData(qpeVar);
        shapeData.setInitialPoint(qpeVar.getInitialPoint().x, qpeVar.getInitialPoint().y);
        List<c93> curves2 = shapeData.getCurves();
        boolean zIsClosed = qpeVar.isClosed();
        int i = 0;
        int i2 = 0;
        while (i < curves.size()) {
            c93 c93Var = curves.get(i);
            c93 c93Var2 = curves.get(floorMod(i - 1, curves.size()));
            c93 c93Var3 = curves.get(floorMod(i - 2, curves.size()));
            PointF vertex = (i != 0 || zIsClosed) ? c93Var2.getVertex() : qpeVar.getInitialPoint();
            PointF controlPoint2 = (i != 0 || zIsClosed) ? c93Var2.getControlPoint2() : vertex;
            PointF controlPoint1 = c93Var.getControlPoint1();
            PointF vertex2 = c93Var3.getVertex();
            PointF vertex3 = c93Var.getVertex();
            if (!qpeVar.isClosed() && i == 0) {
                z = i == curves.size() + (-1);
            }
            if (controlPoint2.equals(vertex) && controlPoint1.equals(vertex) && !z) {
                float f = vertex.x;
                float f2 = f - vertex2.x;
                float f3 = vertex.y;
                float f4 = f3 - vertex2.y;
                float f5 = vertex3.x - f;
                float f6 = vertex3.y - f3;
                float fHypot = (float) Math.hypot(f2, f4);
                float fHypot2 = (float) Math.hypot(f5, f6);
                float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                float f7 = vertex.x;
                float f8 = ((vertex2.x - f7) * fMin) + f7;
                float f9 = vertex.y;
                float f10 = ((vertex2.y - f9) * fMin) + f9;
                float f11 = ((vertex3.x - f7) * fMin2) + f7;
                float f12 = ((vertex3.y - f9) * fMin2) + f9;
                float f13 = f8 - ((f8 - f7) * 0.5519f);
                float f14 = f10 - ((f10 - f9) * 0.5519f);
                float f15 = f11 - ((f11 - f7) * 0.5519f);
                float f16 = f12 - ((f12 - f9) * 0.5519f);
                c93 c93Var4 = curves2.get(floorMod(i2 - 1, curves2.size()));
                c93 c93Var5 = curves2.get(i2);
                c93Var4.setControlPoint2(f8, f10);
                c93Var4.setVertex(f8, f10);
                if (i == 0) {
                    shapeData.setInitialPoint(f8, f10);
                }
                c93Var5.setControlPoint1(f13, f14);
                c93 c93Var6 = curves2.get(i2 + 1);
                c93Var5.setControlPoint2(f15, f16);
                c93Var5.setVertex(f11, f12);
                c93Var6.setControlPoint1(f11, f12);
                i2 += 2;
            } else {
                c93 c93Var7 = curves2.get(floorMod(i2 - 1, curves2.size()));
                c93 c93Var8 = curves2.get(i2);
                c93Var7.setControlPoint2(c93Var2.getVertex().x, c93Var2.getVertex().y);
                c93Var7.setVertex(c93Var2.getVertex().x, c93Var2.getVertex().y);
                c93Var8.setControlPoint1(c93Var.getVertex().x, c93Var.getVertex().y);
                i2++;
            }
            i++;
            curves = curves;
        }
        return shapeData;
    }

    @Override // pp0.b
    public void onValueChanged() {
        this.a.invalidateSelf();
    }

    @Override // defpackage.ev2
    public void setContents(List<ev2> list, List<ev2> list2) {
    }
}
