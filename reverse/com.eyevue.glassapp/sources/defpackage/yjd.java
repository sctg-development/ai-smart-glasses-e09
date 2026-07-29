package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public class yjd implements mj4, z1c, sy6, pp0.b, pe8 {
    public final Matrix a = new Matrix();
    public final Path b = new Path();
    public final xa9 c;
    public final rp0 d;
    public final String e;
    public final boolean f;
    public final pp0<Float, Float> g;
    public final pp0<Float, Float> h;
    public final fng i;
    public mv2 j;

    public yjd(xa9 xa9Var, rp0 rp0Var, xjd xjdVar) {
        this.c = xa9Var;
        this.d = rp0Var;
        this.e = xjdVar.getName();
        this.f = xjdVar.isHidden();
        pp0<Float, Float> pp0VarCreateAnimation = xjdVar.getCopies().createAnimation();
        this.g = pp0VarCreateAnimation;
        rp0Var.addAnimation(pp0VarCreateAnimation);
        pp0VarCreateAnimation.addUpdateListener(this);
        pp0<Float, Float> pp0VarCreateAnimation2 = xjdVar.getOffset().createAnimation();
        this.h = pp0VarCreateAnimation2;
        rp0Var.addAnimation(pp0VarCreateAnimation2);
        pp0VarCreateAnimation2.addUpdateListener(this);
        fng fngVarCreateAnimation = xjdVar.getTransform().createAnimation();
        this.i = fngVarCreateAnimation;
        fngVarCreateAnimation.addAnimationsToLayer(rp0Var);
        fngVarCreateAnimation.addListener(this);
    }

    @Override // defpackage.sy6
    public void absorbContent(ListIterator<ev2> listIterator) {
        if (this.j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.j = new mv2(this.c, this.d, "Repeater", this.f, arrayList, null);
    }

    @Override // defpackage.oe8
    public <T> void addValueCallback(T t, @l1b sb9<T> sb9Var) {
        if (this.i.applyValueCallback(t, sb9Var)) {
            return;
        }
        if (t == kb9.u) {
            this.g.setValueCallback(sb9Var);
        } else if (t == kb9.v) {
            this.h.setValueCallback(sb9Var);
        }
    }

    @Override // defpackage.mj4
    public void draw(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = this.g.getValue().floatValue();
        float fFloatValue2 = this.h.getValue().floatValue();
        float fFloatValue3 = this.i.getStartOpacity().getValue().floatValue() / 100.0f;
        float fFloatValue4 = this.i.getEndOpacity().getValue().floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.a.set(matrix);
            float f = i2;
            this.a.preConcat(this.i.getMatrixForRepeater(f + fFloatValue2));
            this.j.draw(canvas, this.a, (int) (i * pfa.lerp(fFloatValue3, fFloatValue4, f / fFloatValue)));
        }
    }

    @Override // defpackage.mj4
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        this.j.getBounds(rectF, matrix, z);
    }

    @Override // defpackage.ev2
    public String getName() {
        return this.e;
    }

    @Override // defpackage.z1c
    public Path getPath() {
        Path path = this.j.getPath();
        this.b.reset();
        float fFloatValue = this.g.getValue().floatValue();
        float fFloatValue2 = this.h.getValue().floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            this.a.set(this.i.getMatrixForRepeater(i + fFloatValue2));
            this.b.addPath(path, this.a);
        }
        return this.b;
    }

    @Override // pp0.b
    public void onValueChanged() {
        this.c.invalidateSelf();
    }

    @Override // defpackage.oe8
    public void resolveKeyPath(ne8 ne8Var, int i, List<ne8> list, ne8 ne8Var2) {
        pfa.resolveKeyPath(ne8Var, i, list, ne8Var2, this);
    }

    @Override // defpackage.ev2
    public void setContents(List<ev2> list, List<ev2> list2) {
        this.j.setContents(list, list2);
    }
}
