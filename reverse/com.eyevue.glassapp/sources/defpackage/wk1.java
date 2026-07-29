package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface wk1 {
    public static final wk1 a = new wk1() { // from class: vk1
        @Override // defpackage.wk1
        public final String buildCacheKey(qg3 qg3Var) {
            return wk1.lambda$static$0(qg3Var);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ String lambda$static$0(qg3 qg3Var) {
        String str = qg3Var.i;
        return str != null ? str : qg3Var.a.toString();
    }

    String buildCacheKey(qg3 qg3Var);
}
