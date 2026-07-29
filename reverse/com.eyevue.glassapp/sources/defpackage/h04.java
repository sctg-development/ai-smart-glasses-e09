package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class h04<T> extends yp0<T> {
    public static final Pattern d = Pattern.compile("%([0-9]+)");
    public final String a;
    public final oi9<T> b;
    public final Object[] c;

    public h04(String str, oi9<T> oi9Var, Object[] objArr) {
        this.a = str;
        this.b = oi9Var;
        this.c = (Object[]) objArr.clone();
    }

    @kd5
    public static <T> oi9<T> describedAs(String str, oi9<T> oi9Var, Object... objArr) {
        return new h04(str, oi9Var, objArr);
    }

    @Override // defpackage.yp0, defpackage.oi9
    public void describeMismatch(Object obj, i04 i04Var) {
        this.b.describeMismatch(obj, i04Var);
    }

    @Override // defpackage.hee
    public void describeTo(i04 i04Var) {
        Matcher matcher = d.matcher(this.a);
        int iEnd = 0;
        while (matcher.find()) {
            i04Var.appendText(this.a.substring(iEnd, matcher.start()));
            i04Var.appendValue(this.c[Integer.parseInt(matcher.group(1))]);
            iEnd = matcher.end();
        }
        if (iEnd < this.a.length()) {
            i04Var.appendText(this.a.substring(iEnd));
        }
    }

    @Override // defpackage.oi9
    public boolean matches(Object obj) {
        return this.b.matches(obj);
    }
}
