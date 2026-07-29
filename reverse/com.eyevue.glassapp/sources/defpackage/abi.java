package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class abi implements OnFailureListener {
    public final /* synthetic */ TaskCompletionSource a;
    public final /* synthetic */ Context b;

    public abi(zai zaiVar, TaskCompletionSource taskCompletionSource, Context context) {
        this.a = taskCompletionSource;
        this.b = context;
        Objects.requireNonNull(zaiVar);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        this.a.setException(exc);
        zai.a(this.b);
    }
}
