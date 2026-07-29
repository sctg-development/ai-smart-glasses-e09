package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class odi implements OnFailureListener {
    public final /* synthetic */ TaskCompletionSource a;

    public odi(gbi gbiVar, TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
        Objects.requireNonNull(gbiVar);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(@kya Exception exc) {
        Log.e(gbi.b, String.format("Failed to get reCAPTCHA token with error [%s]- calling backend without app verification", exc.getMessage()));
        if ((exc instanceof vl5) && ((vl5) exc).getErrorCode().endsWith("UNAUTHORIZED_DOMAIN")) {
            this.a.setException(exc);
        } else {
            this.a.setResult(new eei().zza());
        }
    }
}
