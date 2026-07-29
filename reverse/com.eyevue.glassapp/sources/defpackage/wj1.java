package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class wj1 extends pj1 {
    public wj1(char[] cArr) {
        super(cArr);
    }

    public static pj1 allocate(char[] cArr) {
        return new wj1(cArr);
    }

    @Override // defpackage.pj1
    public String toFormattedJSON(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        a(sb, i);
        sb.append("'");
        sb.append(content());
        sb.append("'");
        return sb.toString();
    }

    @Override // defpackage.pj1
    public String toJSON() {
        return "'" + content() + "'";
    }
}
