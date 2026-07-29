package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface wj5 {

    public static class a extends Exception {
        public a(Exception exc) {
            super(exc.getMessage(), exc);
        }
    }

    sj5 createFilter(xj5 xj5Var) throws a;
}
