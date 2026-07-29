package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class r0c {
    public int a;
    public String b;

    public r0c(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public String getErrorMessage() {
        return this.b;
    }

    public int getPosition() {
        return this.a;
    }

    public String toString() {
        return this.a + ": " + this.b;
    }

    public r0c(int i, String str, Object... objArr) {
        this.b = String.format(str, objArr);
        this.a = i;
    }
}
