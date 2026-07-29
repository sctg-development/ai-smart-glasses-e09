package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.VpnService;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
@smd(api = 14)
public class f7c implements e7c {
    private static Intent getVpnPermissionIntent(@kya Context context) {
        Intent intentPrepare = VpnService.prepare(context);
        return !r8c.a(context, intentPrepare) ? c8c.b(context) : intentPrepare;
    }

    private static boolean isGrantedVpnPermission(@kya Context context) {
        return VpnService.prepare(context) == null;
    }

    @Override // defpackage.e7c
    public Intent getPermissionIntent(@kya Context context, @kya String str) {
        return r8c.i(str, y6c.l) ? getVpnPermissionIntent(context) : c8c.c(context, Collections.singletonList(str));
    }

    @Override // defpackage.e7c
    public boolean isDoNotAskAgainPermission(@kya Activity activity, @kya String str) {
        return false;
    }

    @Override // defpackage.e7c
    public boolean isGrantedPermission(@kya Context context, @kya String str) {
        if (r8c.i(str, y6c.l)) {
            return isGrantedVpnPermission(context);
        }
        return true;
    }
}
