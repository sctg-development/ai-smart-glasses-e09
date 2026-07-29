package androidx.credentials.playservices;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import defpackage.dza;
import defpackage.fpd;
import defpackage.t08;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public final class CredentialProviderMetadataHolder extends Service {

    @dza
    private final LocalBinder binder = new LocalBinder();

    public final class LocalBinder extends Binder {
        public LocalBinder() {
        }

        @dza
        public final CredentialProviderMetadataHolder getService() {
            return CredentialProviderMetadataHolder.this;
        }
    }

    @Override // android.app.Service
    @dza
    public IBinder onBind(@dza Intent intent) {
        t08.checkNotNullParameter(intent, "intent");
        return this.binder;
    }
}
