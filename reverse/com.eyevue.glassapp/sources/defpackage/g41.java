package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class g41 {
    public final StringBuilder a;
    public int b;

    public g41() {
        this.b = 0;
        this.a = new StringBuilder();
    }

    public void add(CharSequence charSequence) {
        if (this.b != 0) {
            this.a.append('\n');
        }
        this.a.append(charSequence);
        this.b++;
    }

    public String getString() {
        return this.a.toString();
    }

    public g41(String str) {
        this.b = 0;
        this.a = new StringBuilder(str);
    }
}
