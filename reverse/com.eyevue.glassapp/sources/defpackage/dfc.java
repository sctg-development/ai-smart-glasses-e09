package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class dfc extends hkh {
    @Override // defpackage.iu2
    public void addToSolver(yt8 yt8Var, boolean z) {
        super.addToSolver(yt8Var, z);
        if (this.B1 > 0) {
            iu2 iu2Var = this.A1[0];
            iu2Var.resetAllConstraints();
            cu2.b bVar = cu2.b.LEFT;
            iu2Var.connect(bVar, this, bVar);
            cu2.b bVar2 = cu2.b.RIGHT;
            iu2Var.connect(bVar2, this, bVar2);
            cu2.b bVar3 = cu2.b.TOP;
            iu2Var.connect(bVar3, this, bVar3);
            cu2.b bVar4 = cu2.b.BOTTOM;
            iu2Var.connect(bVar4, this, bVar4);
        }
    }

    @Override // defpackage.hkh
    public void measure(int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.B1 > 0) {
            paddingLeft += this.A1[0].getWidth();
            paddingTop += this.A1[0].getHeight();
        }
        int iMax = Math.max(getMinWidth(), paddingLeft);
        int iMax2 = Math.max(getMinHeight(), paddingTop);
        if (i != 1073741824) {
            if (i == Integer.MIN_VALUE) {
                i2 = Math.min(iMax, i2);
            } else {
                i2 = i == 0 ? iMax : 0;
            }
        }
        if (i3 != 1073741824) {
            if (i3 == Integer.MIN_VALUE) {
                i4 = Math.min(iMax2, i4);
            } else {
                i4 = i3 == 0 ? iMax2 : 0;
            }
        }
        setMeasure(i2, i4);
        setWidth(i2);
        setHeight(i4);
        i(this.B1 > 0);
    }
}
