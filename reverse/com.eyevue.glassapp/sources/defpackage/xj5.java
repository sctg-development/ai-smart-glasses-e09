package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class xj5 {
    public final j04 a;
    public final String b;

    public xj5(j04 j04Var, String str) {
        if (str == null || j04Var == null) {
            throw null;
        }
        this.a = j04Var;
        this.b = str;
    }

    public String getArgs() {
        return this.b;
    }

    public j04 getTopLevelDescription() {
        return this.a;
    }
}
