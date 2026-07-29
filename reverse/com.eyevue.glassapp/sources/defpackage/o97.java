package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class o97 {
    public static final String a = "￼";
    public static final String b = " ";

    @kya
    public static o97 create() {
        return new o97();
    }

    @l1b
    public String replace(@kya w97 w97Var) {
        String strName = w97Var.name();
        if ("br".equals(strName)) {
            return "\n";
        }
        if ("img".equals(strName)) {
            String str = w97Var.attributes().get("alt");
            return (str == null || str.length() == 0) ? a : str;
        }
        if ("iframe".equals(strName)) {
            return b;
        }
        return null;
    }
}
