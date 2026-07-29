package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class xpe extends rp0 {
    public final mv2 H;
    public final pn2 I;

    public xpe(xa9 xa9Var, yh8 yh8Var, pn2 pn2Var) {
        super(xa9Var, yh8Var);
        this.I = pn2Var;
        mv2 mv2Var = new mv2(xa9Var, this, new upe("__container", yh8Var.j(), false));
        this.H = mv2Var;
        mv2Var.setContents(Collections.emptyList(), Collections.emptyList());
    }

    @Override // defpackage.rp0
    public void drawLayer(@kya Canvas canvas, Matrix matrix, int i) {
        this.H.draw(canvas, matrix, i);
    }

    @Override // defpackage.rp0
    public void f(ne8 ne8Var, int i, List<ne8> list, ne8 ne8Var2) {
        this.H.resolveKeyPath(ne8Var, i, list, ne8Var2);
    }

    @Override // defpackage.rp0
    @l1b
    public d81 getBlurEffect() {
        d81 blurEffect = super.getBlurEffect();
        return blurEffect != null ? blurEffect : this.I.getBlurEffect();
    }

    @Override // defpackage.rp0, defpackage.mj4
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        super.getBounds(rectF, matrix, z);
        this.H.getBounds(rectF, this.o, z);
    }

    @Override // defpackage.rp0
    @l1b
    public ck4 getDropShadowEffect() {
        ck4 dropShadowEffect = super.getDropShadowEffect();
        return dropShadowEffect != null ? dropShadowEffect : this.I.getDropShadowEffect();
    }
}
