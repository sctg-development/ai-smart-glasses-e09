package androidx.core.app;

import android.os.Bundle;
import android.os.IBinder;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class BundleCompat {
    private BundleCompat() {
    }

    @l1b
    public static IBinder getBinder(@kya Bundle bundle, @l1b String str) {
        return bundle.getBinder(str);
    }

    public static void putBinder(@kya Bundle bundle, @l1b String str, @l1b IBinder iBinder) {
        bundle.putBinder(str, iBinder);
    }
}
