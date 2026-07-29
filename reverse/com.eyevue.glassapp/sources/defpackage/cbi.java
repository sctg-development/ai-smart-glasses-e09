package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class cbi implements Callable {
    public final /* synthetic */ FirebaseAnalytics a;

    public cbi(FirebaseAnalytics firebaseAnalytics) {
        Objects.requireNonNull(firebaseAnalytics);
        this.a = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    @l1b
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        return this.a.a().zzG();
    }
}
