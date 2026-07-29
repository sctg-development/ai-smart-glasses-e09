package defpackage;

import com.google.android.gms.common.api.internal.BackgroundDetector;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class pci implements BackgroundDetector.BackgroundStateChangeListener {
    public final /* synthetic */ mci a;

    public pci(mci mciVar) {
        Objects.requireNonNull(mciVar);
        this.a = mciVar;
    }

    @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
    public final void onBackgroundStateChanged(boolean z) {
        if (z) {
            this.a.c = true;
            this.a.zza();
        } else {
            this.a.c = false;
            if (this.a.zzb()) {
                this.a.b.zzc();
            }
        }
    }
}
