package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class gk8 extends e.d implements i0c {
    public static final int Z = 8;
    public float X;
    public boolean Y;

    public gk8(float f, boolean z) {
        this.X = f;
        this.Y = z;
    }

    public final boolean getFill() {
        return this.Y;
    }

    public final float getWeight() {
        return this.X;
    }

    public final void setFill(boolean z) {
        this.Y = z;
    }

    public final void setWeight(float f) {
        this.X = f;
    }

    @Override // defpackage.i0c
    @dza
    public wtd modifyParentData(@dza cz3 cz3Var, @k1b Object obj) {
        wtd wtdVar = obj instanceof wtd ? (wtd) obj : null;
        if (wtdVar == null) {
            wtdVar = new wtd(0.0f, false, null, null, 15, null);
        }
        wtdVar.setWeight(this.X);
        wtdVar.setFill(this.Y);
        return wtdVar;
    }
}
