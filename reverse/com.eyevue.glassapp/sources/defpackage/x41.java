package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class x41 {
    public static x41 none() {
        return null;
    }

    public static x41 of(q41... q41VarArr) {
        return new y41(q41VarArr);
    }

    public abstract x41 atColumn(int i);

    public abstract x41 atIndex(int i);

    public abstract x41 replaceActiveBlockParser();
}
