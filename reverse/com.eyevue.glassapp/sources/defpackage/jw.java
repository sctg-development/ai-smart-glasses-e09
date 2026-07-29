package defpackage;

import android.app.Application;

/* JADX INFO: loaded from: classes3.dex */
public class jw extends jhh {

    @dza
    public final Application a;

    public jw(@dza Application application) {
        t08.checkNotNullParameter(application, "application");
        this.a = application;
    }

    @dza
    public <T extends Application> T getApplication() {
        T t = (T) this.a;
        t08.checkNotNull(t, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
        return t;
    }
}
