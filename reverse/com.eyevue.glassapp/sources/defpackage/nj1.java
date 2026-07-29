package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class nj1 extends oj1 {
    public nj1(char[] cArr) {
        super(cArr);
    }

    public static pj1 allocate(char[] cArr) {
        return new nj1(cArr);
    }

    @Override // defpackage.pj1
    public String toFormattedJSON(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        String json = toJSON();
        if (i2 > 0 || json.length() + i >= pj1.f) {
            sb.append("[\n");
            boolean z = true;
            for (pj1 pj1Var : this.C) {
                if (z) {
                    z = false;
                } else {
                    sb.append(",\n");
                }
                a(sb, pj1.m + i);
                sb.append(pj1Var.toFormattedJSON(pj1.m + i, i2 - 1));
            }
            sb.append("\n");
            a(sb, i);
            sb.append("]");
        } else {
            sb.append(json);
        }
        return sb.toString();
    }

    @Override // defpackage.pj1
    public String toJSON() {
        StringBuilder sb = new StringBuilder(b() + "[");
        boolean z = true;
        for (int i = 0; i < this.C.size(); i++) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(this.C.get(i).toJSON());
        }
        return ((Object) sb) + "]";
    }
}
