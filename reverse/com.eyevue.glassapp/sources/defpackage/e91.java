package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
public class e91 implements pvc {
    @Override // defpackage.pvc
    public Object createFromBundle(Bundle bundle) {
        return Boolean.valueOf(bundle.getBoolean(k28.c));
    }

    @Override // defpackage.pvc
    public boolean writeToBundle(Bundle bundle, Object obj) {
        if (!(obj instanceof Boolean)) {
            return false;
        }
        bundle.putBoolean(k28.c, ((Boolean) obj).booleanValue());
        return true;
    }
}
