package defpackage;

import android.os.Bundle;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class cie implements pvc {
    @Override // defpackage.pvc
    public Object createFromBundle(Bundle bundle) {
        return bundle.getSerializable(k28.c);
    }

    @Override // defpackage.pvc
    public boolean writeToBundle(Bundle bundle, Object obj) {
        if (!(obj instanceof Serializable)) {
            return false;
        }
        bundle.putSerializable(k28.c, (Serializable) obj);
        return true;
    }
}
