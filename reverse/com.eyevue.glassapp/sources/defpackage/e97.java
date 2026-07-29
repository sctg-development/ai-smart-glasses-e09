package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nHotReloader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HotReloader.kt\nandroidx/compose/runtime/HotReloaderKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,103:1\n1549#2:104\n1620#2,3:105\n*S KotlinDebug\n*F\n+ 1 HotReloader.kt\nandroidx/compose/runtime/HotReloaderKt\n*L\n95#1:104\n95#1:105,3\n*E\n"})
public final class e97 {
    @c0g
    public static final void clearCompositionErrors() {
        d97.a.clearErrors$runtime_release();
    }

    @c0g
    @dza
    public static final List<zvb<Exception, Boolean>> currentCompositionErrors() {
        List<sad> currentErrors$runtime_release = d97.a.getCurrentErrors$runtime_release();
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(currentErrors$runtime_release, 10));
        for (sad sadVar : currentErrors$runtime_release) {
            arrayList.add(rtg.to(sadVar.getCause(), Boolean.valueOf(sadVar.getRecoverable())));
        }
        return arrayList;
    }

    @c0g
    public static final void invalidateGroupsWithKey(int i) {
        d97.a.invalidateGroupsWithKey$runtime_release(i);
    }

    @c0g
    public static final void simulateHotReload(@dza Object obj) {
        d97.a.simulateHotReload$runtime_release(obj);
    }
}
