package defpackage;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes6.dex */
public class fg7 extends eg7 {
    public static final String c = "https://android.asset/";
    public static final String d = "file:///android_asset/";
    public final gg7 a;
    public final eg7 b;

    public fg7() {
        this(null);
    }

    @kya
    public static fg7 create(@l1b eg7 eg7Var) {
        return new fg7(eg7Var);
    }

    @Override // defpackage.eg7
    @kya
    public String process(@kya String str) {
        if (TextUtils.isEmpty(Uri.parse(str).getScheme())) {
            return this.a.process(str).replace(c, "file:///android_asset/");
        }
        eg7 eg7Var = this.b;
        return eg7Var != null ? eg7Var.process(str) : str;
    }

    public fg7(@l1b eg7 eg7Var) {
        this.a = new gg7(c);
        this.b = eg7Var;
    }
}
