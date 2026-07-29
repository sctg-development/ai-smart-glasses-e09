package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
public class zzg implements wn {
    @Override // defpackage.wn
    public void logEvent(@kya String str, @l1b Bundle bundle) {
        w59.getLogger().d("Skipping logging Crashlytics event to Firebase, no Firebase Analytics");
    }
}
