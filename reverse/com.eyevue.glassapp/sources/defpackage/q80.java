package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class q80 extends AssertionError {
    private static final long serialVersionUID = 1;

    public q80() {
    }

    private static String defaultString(String str) {
        return str == null ? "" : str;
    }

    public q80(String str) {
        super(defaultString(str));
    }
}
