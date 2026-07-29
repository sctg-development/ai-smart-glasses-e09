package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cah {

    @dza
    public static final pib a = new bah(pib.a.getIdentity(), 0, 0);

    @dza
    public static final rng filterWithValidation(@dza rkh rkhVar, @dza iz izVar) {
        rng rngVarFilter = rkhVar.filter(izVar);
        throwIfNotValidTransform$default(rngVarFilter, izVar.length(), 0, 2, null);
        return new rng(rngVarFilter.getText(), new bah(rngVarFilter.getOffsetMapping(), izVar.length(), rngVarFilter.getText().length()));
    }

    @dza
    public static final pib getValidatingEmptyOffsetMappingIdentity() {
        return a;
    }

    @okh
    public static final void throwIfNotValidTransform(@dza rng rngVar, int i, int i2) {
        int length = rngVar.getText().length();
        int iMin = Math.min(i, i2);
        for (int i3 = 0; i3 < iMin; i3++) {
            validateOriginalToTransformed(rngVar.getOffsetMapping().originalToTransformed(i3), length, i3);
        }
        validateOriginalToTransformed(rngVar.getOffsetMapping().originalToTransformed(i), length, i);
        int iMin2 = Math.min(length, i2);
        for (int i4 = 0; i4 < iMin2; i4++) {
            validateTransformedToOriginal(rngVar.getOffsetMapping().transformedToOriginal(i4), i, i4);
        }
        validateTransformedToOriginal(rngVar.getOffsetMapping().transformedToOriginal(length), i, length);
    }

    public static /* synthetic */ void throwIfNotValidTransform$default(rng rngVar, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 100;
        }
        throwIfNotValidTransform(rngVar, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void validateOriginalToTransformed(int i, int i2, int i3) {
        if (i < 0 || i > i2) {
            throw new IllegalStateException(("OffsetMapping.originalToTransformed returned invalid mapping: " + i3 + " -> " + i + " is not in range of transformed text [0, " + i2 + g2.l).toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void validateTransformedToOriginal(int i, int i2, int i3) {
        if (i < 0 || i > i2) {
            throw new IllegalStateException(("OffsetMapping.transformedToOriginal returned invalid mapping: " + i3 + " -> " + i + " is not in range of original text [0, " + i2 + g2.l).toString());
        }
    }
}
