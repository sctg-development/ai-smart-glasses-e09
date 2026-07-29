package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class qj1 extends oj1 {
    public static ArrayList<String> F;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        F = arrayList;
        arrayList.add("ConstraintSets");
        F.add("Variables");
        F.add("Generate");
        F.add(svg.h.a);
        F.add(de8.f);
        F.add("KeyAttributes");
        F.add("KeyPositions");
        F.add("KeyCycles");
    }

    public qj1(char[] cArr) {
        super(cArr);
    }

    public static pj1 allocate(char[] cArr) {
        return new qj1(cArr);
    }

    public String getName() {
        return content();
    }

    public pj1 getValue() {
        if (this.C.size() > 0) {
            return this.C.get(0);
        }
        return null;
    }

    public void set(pj1 pj1Var) {
        if (this.C.size() > 0) {
            this.C.set(0, pj1Var);
        } else {
            this.C.add(pj1Var);
        }
    }

    @Override // defpackage.pj1
    public String toFormattedJSON(int i, int i2) {
        StringBuilder sb = new StringBuilder(b());
        a(sb, i);
        String strContent = content();
        if (this.C.size() <= 0) {
            return strContent + ": <> ";
        }
        sb.append(strContent);
        sb.append(": ");
        if (F.contains(strContent)) {
            i2 = 3;
        }
        if (i2 > 0) {
            sb.append(this.C.get(0).toFormattedJSON(i, i2 - 1));
        } else {
            String json = this.C.get(0).toJSON();
            if (json.length() + i < pj1.f) {
                sb.append(json);
            } else {
                sb.append(this.C.get(0).toFormattedJSON(i, i2 - 1));
            }
        }
        return sb.toString();
    }

    @Override // defpackage.pj1
    public String toJSON() {
        if (this.C.size() <= 0) {
            return b() + content() + ": <> ";
        }
        return b() + content() + ": " + this.C.get(0).toJSON();
    }

    public static pj1 allocate(String str, pj1 pj1Var) {
        qj1 qj1Var = new qj1(str.toCharArray());
        qj1Var.setStart(0L);
        qj1Var.setEnd(str.length() - 1);
        qj1Var.set(pj1Var);
        return qj1Var;
    }
}
