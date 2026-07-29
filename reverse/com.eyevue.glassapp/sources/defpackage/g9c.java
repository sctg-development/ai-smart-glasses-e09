package defpackage;

import android.os.PersistableBundle;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPersistableBundle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersistableBundle.kt\nandroidx/core/os/PersistableBundleKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,155:1\n13579#2,2:156\n*S KotlinDebug\n*F\n+ 1 PersistableBundle.kt\nandroidx/core/os/PersistableBundleKt\n*L\n35#1:156,2\n*E\n"})
public final class g9c {
    @smd(21)
    @dza
    public static final PersistableBundle persistableBundleOf(@dza zvb<String, ? extends Object>... zvbVarArr) {
        PersistableBundle persistableBundleCreatePersistableBundle = e9c.createPersistableBundle(zvbVarArr.length);
        for (zvb<String, ? extends Object> zvbVar : zvbVarArr) {
            e9c.putValue(persistableBundleCreatePersistableBundle, zvbVar.component1(), zvbVar.component2());
        }
        return persistableBundleCreatePersistableBundle;
    }

    @smd(21)
    @dza
    public static final PersistableBundle toPersistableBundle(@dza Map<String, ? extends Object> map) {
        PersistableBundle persistableBundleCreatePersistableBundle = e9c.createPersistableBundle(map.size());
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            e9c.putValue(persistableBundleCreatePersistableBundle, entry.getKey(), entry.getValue());
        }
        return persistableBundleCreatePersistableBundle;
    }

    @smd(21)
    @dza
    public static final PersistableBundle persistableBundleOf() {
        return e9c.createPersistableBundle(0);
    }
}
