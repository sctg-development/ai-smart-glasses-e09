package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
public class skf implements pvc {
    @Override // defpackage.pvc
    public Object createFromBundle(Bundle bundle) {
        return bundle.getString(k28.c);
    }

    @Override // defpackage.pvc
    public boolean writeToBundle(Bundle bundle, Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        bundle.putString(k28.c, (String) obj);
        return true;
    }
}
