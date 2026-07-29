package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.view.ContextThemeWrapper;
import com.google.android.material.R;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@smd(api = 30)
public class zod implements ja2 {

    public static class b {
        public static final zod a = new zod();

        private b() {
        }
    }

    public static ja2 getInstance() {
        return b.a;
    }

    @Override // defpackage.ja2
    public boolean applyIfPossible(Context context, Map<Integer, Integer> map) {
        if (!bpd.a(context, map)) {
            return false;
        }
        z7g.a(context, R.style.ThemeOverlay_Material3_PersonalizedColors);
        return true;
    }

    @Override // defpackage.ja2
    @kya
    public Context wrapContextIfPossible(Context context, Map<Integer, Integer> map) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.ThemeOverlay_Material3_PersonalizedColors);
        contextThemeWrapper.applyOverrideConfiguration(new Configuration());
        return bpd.a(contextThemeWrapper, map) ? contextThemeWrapper : context;
    }

    private zod() {
    }
}
