package defpackage;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
@smd(api = 28)
public class l7c extends k7c {
    @Override // defpackage.k7c, defpackage.j7c, defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isDoNotAskAgainPermission(@kya Activity activity, @kya String str) {
        if (r8c.i(str, y6c.A)) {
            return (r8c.f(activity, str) || r8c.v(activity, str)) ? false : true;
        }
        return super.isDoNotAskAgainPermission(activity, str);
    }

    @Override // defpackage.k7c, defpackage.j7c, defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isGrantedPermission(@kya Context context, @kya String str) {
        return r8c.i(str, y6c.A) ? r8c.f(context, str) : super.isGrantedPermission(context, str);
    }
}
