package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
@smd(api = 33)
public class q7c extends p7c {
    @Override // defpackage.p7c, defpackage.o7c, defpackage.k7c, defpackage.j7c, defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public Intent getPermissionIntent(@kya Context context, @kya String str) {
        return r8c.i(str, y6c.o) ? l0b.a(context) : super.getPermissionIntent(context, str);
    }

    @Override // defpackage.p7c, defpackage.o7c, defpackage.m7c, defpackage.l7c, defpackage.k7c, defpackage.j7c, defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isDoNotAskAgainPermission(@kya Activity activity, @kya String str) {
        if (r8c.i(str, y6c.q)) {
            if (r8c.f(activity, y6c.V)) {
                return (r8c.f(activity, str) || r8c.v(activity, str)) ? false : true;
            }
            return !r8c.v(activity, y6c.V);
        }
        if (r8c.h(new String[]{y6c.o, y6c.p, y6c.r, y6c.s, y6c.t}, str)) {
            return (r8c.f(activity, str) || r8c.v(activity, str)) ? false : true;
        }
        if (bw.b(activity) >= 33) {
            if (r8c.i(str, y6c.E)) {
                return false;
            }
            if (r8c.i(str, y6c.D)) {
                return (r8c.f(activity, y6c.r) || r8c.v(activity, y6c.r) || r8c.f(activity, y6c.s) || r8c.v(activity, y6c.s) || r8c.f(activity, y6c.t) || r8c.v(activity, y6c.t)) ? false : true;
            }
        }
        return super.isDoNotAskAgainPermission(activity, str);
    }

    @Override // defpackage.p7c, defpackage.o7c, defpackage.m7c, defpackage.l7c, defpackage.k7c, defpackage.j7c, defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isGrantedPermission(@kya Context context, @kya String str) {
        if (r8c.i(str, y6c.q)) {
            return r8c.f(context, y6c.V) && r8c.f(context, y6c.q);
        }
        if (r8c.h(new String[]{y6c.o, y6c.p, y6c.r, y6c.s, y6c.t}, str)) {
            return r8c.f(context, str);
        }
        if (bw.b(context) >= 33) {
            if (r8c.i(str, y6c.E)) {
                return true;
            }
            if (r8c.i(str, y6c.D)) {
                return r8c.f(context, y6c.r) && r8c.f(context, y6c.s) && r8c.f(context, y6c.t);
            }
        }
        return super.isGrantedPermission(context, str);
    }
}
