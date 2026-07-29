package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
public class md4 implements pvc {
    @Override // defpackage.pvc
    public Object createFromBundle(Bundle bundle) {
        return Double.valueOf(bundle.getDouble(k28.c));
    }

    @Override // defpackage.pvc
    public boolean writeToBundle(Bundle bundle, Object obj) {
        if (!(obj instanceof Double)) {
            return false;
        }
        bundle.putDouble(k28.c, ((Double) obj).doubleValue());
        return true;
    }
}
