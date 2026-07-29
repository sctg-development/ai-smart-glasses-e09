package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
@smd(api = 18)
public class g7c extends f7c {
    @Override // defpackage.f7c, defpackage.e7c
    public Intent getPermissionIntent(@kya Context context, @kya String str) {
        return r8c.i(str, y6c.k) ? i0b.a(context) : super.getPermissionIntent(context, str);
    }

    @Override // defpackage.f7c, defpackage.e7c
    public boolean isDoNotAskAgainPermission(@kya Activity activity, @kya String str) {
        if (r8c.i(str, y6c.k)) {
            return false;
        }
        return super.isDoNotAskAgainPermission(activity, str);
    }

    @Override // defpackage.f7c, defpackage.e7c
    public boolean isGrantedPermission(@kya Context context, @kya String str) {
        return r8c.i(str, y6c.k) ? i0b.b(context) : super.isGrantedPermission(context, str);
    }
}
