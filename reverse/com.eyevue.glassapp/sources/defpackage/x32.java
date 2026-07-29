package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class x32 extends y32<Boolean, sb2<?, ?>> {

    public class a implements ed7<Boolean, sb2<?, ?>> {
        @Override // defpackage.ed7
        public /* bridge */ /* synthetic */ Boolean handleResult(sb2 sb2Var) {
            return handleResult((sb2<?, ?>) sb2Var);
        }

        @Override // defpackage.ed7
        public int hasResult(sb2<?, ?> sb2Var) {
            return 0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.ed7
        public Boolean handleResult(sb2<?, ?> sb2Var) {
            return Boolean.TRUE;
        }
    }

    public x32(String str, qc7<Boolean> qc7Var) {
        super(str, qc7Var, new a());
    }
}
