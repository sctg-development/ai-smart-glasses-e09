package defpackage;

import android.content.Context;
import android.content.res.loader.ResourcesLoader;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@smd(api = 30)
public final class bpd {
    private bpd() {
    }

    public static boolean a(Context context, Map<Integer, Integer> map) throws Throwable {
        ResourcesLoader resourcesLoaderA = ia2.a(context, map);
        if (resourcesLoaderA == null) {
            return false;
        }
        context.getResources().addLoaders(resourcesLoaderA);
        return true;
    }

    public static boolean b(int i) {
        return 28 <= i && i <= 31;
    }
}
