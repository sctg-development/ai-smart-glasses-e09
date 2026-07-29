package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
public interface e7c {
    Intent getPermissionIntent(@kya Context context, @kya String str);

    boolean isDoNotAskAgainPermission(@kya Activity activity, @kya String str);

    boolean isGrantedPermission(@kya Context context, @kya String str);
}
