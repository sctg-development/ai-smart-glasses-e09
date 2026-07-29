package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class h41 {
    public static h41 atColumn(int i) {
        return new i41(-1, i, false);
    }

    public static h41 atIndex(int i) {
        return new i41(i, -1, false);
    }

    public static h41 finished() {
        return new i41(-1, -1, true);
    }

    public static h41 none() {
        return null;
    }
}
