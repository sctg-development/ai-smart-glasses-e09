package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class qj5 extends e.d implements i0c {
    public static final int Y = 8;
    public float X;

    public qj5(float f) {
        this.X = f;
    }

    public final float getFraction() {
        return this.X;
    }

    public final void setFraction(float f) {
        this.X = f;
    }

    @Override // defpackage.i0c
    @dza
    public wtd modifyParentData(@dza cz3 cz3Var, @k1b Object obj) {
        wtd wtdVar = obj instanceof wtd ? (wtd) obj : null;
        if (wtdVar == null) {
            wtdVar = new wtd(0.0f, false, null, null, 15, null);
        }
        jw5 flowLayoutData = wtdVar.getFlowLayoutData();
        if (flowLayoutData == null) {
            flowLayoutData = new jw5(this.X);
        }
        wtdVar.setFlowLayoutData(flowLayoutData);
        jw5 flowLayoutData2 = wtdVar.getFlowLayoutData();
        t08.checkNotNull(flowLayoutData2);
        flowLayoutData2.setFillCrossAxisFraction(this.X);
        return wtdVar;
    }
}
