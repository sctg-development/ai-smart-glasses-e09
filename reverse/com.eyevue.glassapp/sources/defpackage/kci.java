package defpackage;

import android.app.Activity;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class kci implements OnFailureListener {
    public final /* synthetic */ FirebaseAuth a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ sci f;
    public final /* synthetic */ TaskCompletionSource g;
    public final /* synthetic */ gbi h;

    public kci(gbi gbiVar, FirebaseAuth firebaseAuth, String str, Activity activity, boolean z, boolean z2, sci sciVar, TaskCompletionSource taskCompletionSource) {
        this.a = firebaseAuth;
        this.b = str;
        this.c = activity;
        this.d = z;
        this.e = z2;
        this.f = sciVar;
        this.g = taskCompletionSource;
        Objects.requireNonNull(gbiVar);
        this.h = gbiVar;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(@kya Exception exc) {
        Log.e(gbi.b, "Failed to get reCAPTCHA enterprise token: " + exc.getMessage() + "\n\n Using fallback methods.");
        if (this.a.zzb().zza("PHONE_PROVIDER")) {
            this.h.zza(this.a, this.b, this.c, this.d, this.e, this.f, (TaskCompletionSource<xdi>) this.g);
        } else {
            this.g.setResult(new eei().zza());
        }
    }
}
