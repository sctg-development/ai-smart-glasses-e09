package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@a22
public class kw1 {
    public final Context a;
    public final Set<String> b = new HashSet();

    @jp7
    public kw1(Context context) {
        this.a = context;
    }

    private boolean isPermissionGranted(String str) {
        if (str == null) {
            throw new IllegalArgumentException("permission is null");
        }
        if (this.b.contains(str)) {
            return true;
        }
        boolean z = this.a.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
        if (z) {
            this.b.add(str);
        }
        return z;
    }

    public boolean a(String[] strArr) {
        for (String str : strArr) {
            if (isPermissionGranted(str)) {
                return true;
            }
        }
        return false;
    }
}
