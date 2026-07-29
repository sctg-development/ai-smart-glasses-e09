package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
public class i89 implements pvc {
    @Override // defpackage.pvc
    public Object createFromBundle(Bundle bundle) {
        return Long.valueOf(bundle.getLong(k28.c));
    }

    @Override // defpackage.pvc
    public boolean writeToBundle(Bundle bundle, Object obj) {
        if (!(obj instanceof Long)) {
            return false;
        }
        bundle.putLong(k28.c, ((Long) obj).longValue());
        return true;
    }
}
