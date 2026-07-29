package defpackage;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
@smd(api = 34)
public class r7c extends q7c {
    @Override // defpackage.q7c, defpackage.p7c, defpackage.o7c, defpackage.m7c, defpackage.l7c, defpackage.k7c, defpackage.j7c, defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isDoNotAskAgainPermission(@kya Activity activity, @kya String str) {
        if (r8c.i(str, y6c.n)) {
            return (r8c.f(activity, str) || r8c.v(activity, str)) ? false : true;
        }
        return super.isDoNotAskAgainPermission(activity, str);
    }

    @Override // defpackage.q7c, defpackage.p7c, defpackage.o7c, defpackage.m7c, defpackage.l7c, defpackage.k7c, defpackage.j7c, defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isGrantedPermission(@kya Context context, @kya String str) {
        return r8c.i(str, y6c.n) ? r8c.f(context, y6c.n) : super.isGrantedPermission(context, str);
    }
}
