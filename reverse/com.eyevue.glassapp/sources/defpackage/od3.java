package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class od3<T> extends fvg<T> {
    public final String c;

    public od3(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Description must be non null!");
        }
        this.c = str;
    }

    @Override // defpackage.hee
    public final void describeTo(i04 i04Var) {
        i04Var.appendText(this.c);
    }
}
