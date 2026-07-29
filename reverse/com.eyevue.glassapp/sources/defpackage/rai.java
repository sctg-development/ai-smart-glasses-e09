package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class rai implements OnFailureListener {
    public final /* synthetic */ tai a;

    public rai(tai taiVar) {
        Objects.requireNonNull(taiVar);
        this.a = taiVar;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        if (exc instanceof wn5) {
            nai.h.v("Failure to refresh token; scheduling refresh after failure", new Object[0]);
            this.a.b.b();
        }
    }
}
