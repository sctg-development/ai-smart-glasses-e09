package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class vsg {

    @kya
    public final Intent a;

    @kya
    public final List<Uri> b;

    public vsg(@kya Intent intent, @kya List<Uri> list) {
        this.a = intent;
        this.b = list;
    }

    private void grantUriPermissionToProvider(Context context) {
        Iterator<Uri> it = this.b.iterator();
        while (it.hasNext()) {
            context.grantUriPermission(this.a.getPackage(), it.next(), 1);
        }
    }

    @kya
    public Intent getIntent() {
        return this.a;
    }

    public void launchTrustedWebActivity(@kya Context context) {
        grantUriPermissionToProvider(context);
        gx2.startActivity(context, this.a, null);
    }
}
