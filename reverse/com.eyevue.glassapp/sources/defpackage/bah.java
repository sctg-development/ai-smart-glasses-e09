package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bah implements pib {

    @dza
    public final pib b;
    public final int c;
    public final int d;

    public bah(@dza pib pibVar, int i, int i2) {
        this.b = pibVar;
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.pib
    public int originalToTransformed(int i) {
        int iOriginalToTransformed = this.b.originalToTransformed(i);
        if (i >= 0 && i <= this.c) {
            cah.validateOriginalToTransformed(iOriginalToTransformed, this.d, i);
        }
        return iOriginalToTransformed;
    }

    @Override // defpackage.pib
    public int transformedToOriginal(int i) {
        int iTransformedToOriginal = this.b.transformedToOriginal(i);
        if (i >= 0 && i <= this.d) {
            cah.validateTransformedToOriginal(iTransformedToOriginal, this.c, i);
        }
        return iTransformedToOriginal;
    }
}
