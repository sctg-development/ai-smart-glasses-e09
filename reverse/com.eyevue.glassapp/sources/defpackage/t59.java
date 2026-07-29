package defpackage;

import android.util.Log;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class t59 implements gb9 {
    public static final Set<String> a = new HashSet();

    @Override // defpackage.gb9
    public void debug(String str) {
        debug(str, null);
    }

    @Override // defpackage.gb9
    public void error(String str, Throwable th) {
        boolean z = ig8.a;
    }

    @Override // defpackage.gb9
    public void warning(String str) {
        warning(str, null);
    }

    @Override // defpackage.gb9
    public void debug(String str, Throwable th) {
        boolean z = ig8.a;
    }

    @Override // defpackage.gb9
    public void warning(String str, Throwable th) {
        Set<String> set = a;
        if (set.contains(str)) {
            return;
        }
        Log.w(ig8.b, str, th);
        set.add(str);
    }
}
