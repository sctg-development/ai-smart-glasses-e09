package defpackage;

import android.content.Context;
import com.jeremyliao.liveeventbus.utils.AppUtils;

/* JADX INFO: loaded from: classes5.dex */
public class eq2 {
    public eq2 autoClear(boolean z) {
        py8.get().i(z);
        return this;
    }

    public eq2 enableLogger(boolean z) {
        py8.get().g(z);
        return this;
    }

    public eq2 lifecycleObserverAlwaysActive(boolean z) {
        py8.get().j(z);
        return this;
    }

    public eq2 setContext(Context context) {
        AppUtils.init(context);
        py8.get().h();
        return this;
    }

    public eq2 setLogger(@kya z59 z59Var) {
        py8.get().k(z59Var);
        return this;
    }
}
