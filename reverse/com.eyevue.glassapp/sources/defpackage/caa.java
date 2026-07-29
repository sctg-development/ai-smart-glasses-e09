package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class caa {

    public enum a implements baa<Object> {
        INSTANCE;

        @Override // defpackage.baa
        public void injectMembers(Object obj) {
            ypc.checkNotNull(obj, "Cannot inject members into a null reference");
        }
    }

    private caa() {
    }

    public static <T> baa<T> noOp() {
        return a.INSTANCE;
    }
}
