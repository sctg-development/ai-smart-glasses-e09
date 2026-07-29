package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
public final class bzb {

    @dza
    public final Bundle a = new Bundle();

    @dza
    public final Bundle getBundle() {
        return this.a;
    }

    public final void param(@kya String str, double d) {
        t08.checkNotNullParameter(str, "key");
        this.a.putDouble(str, d);
    }

    public final void param(@kya String str, long j) {
        t08.checkNotNullParameter(str, "key");
        this.a.putLong(str, j);
    }

    public final void param(@kya String str, @kya Bundle bundle) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(bundle, "value");
        this.a.putBundle(str, bundle);
    }

    public final void param(@kya String str, @kya String str2) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(str2, "value");
        this.a.putString(str, str2);
    }

    public final void param(@kya String str, @kya Bundle[] bundleArr) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(bundleArr, "value");
        this.a.putParcelableArray(str, bundleArr);
    }
}
