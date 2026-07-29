package androidx.work;

import android.content.Context;
import defpackage.bxh;
import defpackage.dp7;
import defpackage.kya;
import defpackage.u59;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class WorkManagerInitializer implements dp7<bxh> {
    public static final String a = u59.tagWithPrefix("WrkMgrInitializer");

    @Override // defpackage.dp7
    @kya
    public List<Class<? extends dp7<?>>> dependencies() {
        return Collections.emptyList();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.dp7
    @kya
    public bxh create(@kya Context context) {
        u59.get().debug(a, "Initializing WorkManager with default configuration.", new Throwable[0]);
        bxh.initialize(context, new a.b().build());
        return bxh.getInstance(context);
    }
}
