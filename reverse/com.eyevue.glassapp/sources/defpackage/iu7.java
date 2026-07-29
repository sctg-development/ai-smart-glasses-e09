package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
public class iu7 implements pvc {
    @Override // defpackage.pvc
    public Object createFromBundle(Bundle bundle) {
        return Integer.valueOf(bundle.getInt(k28.c));
    }

    @Override // defpackage.pvc
    public boolean writeToBundle(Bundle bundle, Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        bundle.putInt(k28.c, ((Integer) obj).intValue());
        return true;
    }
}
