package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class qce {
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;

    @dza
    public static final an6<Object, Object, Object, Object> a = a.a;

    @dza
    public static final usf f = new usf("STATE_REG");

    @dza
    public static final usf g = new usf("STATE_COMPLETED");

    @dza
    public static final usf h = new usf("STATE_CANCELLED");

    @dza
    public static final usf i = new usf("NO_RESULT");

    @dza
    public static final usf j = new usf("PARAM_CLAUSE_0");

    public static final class a implements an6 {
        public static final a a = new a();

        @Override // defpackage.an6
        public final Void invoke(Object obj, Object obj2, Object obj3) {
            return null;
        }
    }

    @sx7
    public static /* synthetic */ void OnCancellationConstructor$annotations() {
    }

    @sx7
    public static /* synthetic */ void ProcessResultFunction$annotations() {
    }

    @sx7
    public static /* synthetic */ void RegistrationFunction$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final atg TrySelectDetailedResult(int i2) {
        if (i2 == 0) {
            return atg.SUCCESSFUL;
        }
        if (i2 == 1) {
            return atg.REREGISTER;
        }
        if (i2 == 2) {
            return atg.CANCELLED;
        }
        if (i2 == 3) {
            return atg.ALREADY_SELECTED;
        }
        throw new IllegalStateException(("Unexpected internal result: " + i2).toString());
    }

    @dza
    public static final usf getPARAM_CLAUSE_0() {
        return j;
    }

    @k1b
    public static final <R> Object select(@dza gm6<? super ece<? super R>, u1h> gm6Var, @dza uy2<? super R> uy2Var) {
        nce nceVar = new nce(uy2Var.getContext());
        gm6Var.invoke(nceVar);
        return nceVar.doSelect(uy2Var);
    }

    private static final <R> Object select$$forInline(gm6<? super ece<? super R>, u1h> gm6Var, uy2<? super R> uy2Var) {
        wp7.mark(3);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean tryResume(ko1<? super u1h> ko1Var, an6<? super Throwable, Object, ? super y03, u1h> an6Var) {
        Object objTryResume = ko1Var.tryResume(u1h.a, null, an6Var);
        if (objTryResume == null) {
            return false;
        }
        ko1Var.completeResume(objTryResume);
        return true;
    }
}
