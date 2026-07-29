package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
@smd(api = 19)
public class h7c extends g7c {
    @Override // defpackage.g7c, defpackage.f7c, defpackage.e7c
    public Intent getPermissionIntent(@kya Context context, @kya String str) {
        if (r8c.i(str, y6c.f)) {
            return awh.a(context);
        }
        if (r8c.i(str, y6c.a)) {
            return hs6.a(context);
        }
        if (r8c.i(str, y6c.m)) {
            return l0b.a(context);
        }
        return (bw.f() || !r8c.i(str, y6c.o)) ? super.getPermissionIntent(context, str) : l0b.a(context);
    }

    @Override // defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isDoNotAskAgainPermission(@kya Activity activity, @kya String str) {
        if (r8c.i(str, y6c.f)) {
            return false;
        }
        if (r8c.i(str, y6c.a)) {
            return hs6.b(activity);
        }
        if (r8c.i(str, y6c.m)) {
            return false;
        }
        if (bw.f() || !r8c.i(str, y6c.o)) {
            return super.isDoNotAskAgainPermission(activity, str);
        }
        return false;
    }

    @Override // defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isGrantedPermission(@kya Context context, @kya String str) {
        if (r8c.i(str, y6c.f)) {
            return awh.b(context);
        }
        if (r8c.i(str, y6c.a)) {
            return hs6.c(context);
        }
        if (r8c.i(str, y6c.m)) {
            return l0b.b(context);
        }
        return (bw.f() || !r8c.i(str, y6c.o)) ? super.isGrantedPermission(context, str) : l0b.b(context);
    }
}
