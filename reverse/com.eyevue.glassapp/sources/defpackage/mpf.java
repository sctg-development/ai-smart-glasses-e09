package defpackage;

import com.blankj.utilcode.util.f;

/* JADX INFO: loaded from: classes7.dex */
public abstract class mpf extends fvg<String> {
    public final String c;

    public mpf(String str) {
        this.c = str;
    }

    public abstract boolean a(String str);

    public abstract String b();

    @Override // defpackage.hee
    public void describeTo(i04 i04Var) {
        i04Var.appendText("a string ").appendText(b()).appendText(f.z).appendValue(this.c);
    }

    @Override // defpackage.fvg
    public void describeMismatchSafely(String str, i04 i04Var) {
        i04Var.appendText("was \"").appendText(str).appendText("\"");
    }

    @Override // defpackage.fvg
    public boolean matchesSafely(String str) {
        return a(str);
    }
}
