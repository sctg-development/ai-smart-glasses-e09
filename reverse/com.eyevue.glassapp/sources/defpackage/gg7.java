package defpackage;

import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes6.dex */
public class gg7 extends eg7 {
    public final URL a;

    public gg7(@kya String str) {
        this.a = obtain(str);
    }

    @kya
    public static gg7 create(@kya String str) {
        return new gg7(str);
    }

    @l1b
    private static URL obtain(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // defpackage.eg7
    @kya
    public String process(@kya String str) {
        if (this.a == null) {
            return str;
        }
        try {
            return new URL(this.a, str).toString();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return str;
        }
    }

    public static gg7 create(@kya URL url) {
        return new gg7(url);
    }

    public gg7(@kya URL url) {
        this.a = url;
    }
}
