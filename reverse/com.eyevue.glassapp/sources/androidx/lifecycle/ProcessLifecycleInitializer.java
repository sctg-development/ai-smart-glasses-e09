package androidx.lifecycle;

import android.content.Context;
import defpackage.dp7;
import defpackage.dza;
import defpackage.js8;
import defpackage.t08;
import defpackage.t82;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ProcessLifecycleInitializer implements dp7<js8> {
    @Override // defpackage.dp7
    @dza
    public List<Class<? extends dp7<?>>> dependencies() {
        return t82.emptyList();
    }

    @Override // defpackage.dp7
    @dza
    public js8 create(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        androidx.startup.a aVar = androidx.startup.a.getInstance(context);
        t08.checkNotNullExpressionValue(aVar, "getInstance(context)");
        if (!aVar.isEagerlyInitialized(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        m.init(context);
        t.b bVar = t.F;
        bVar.init$lifecycle_process_release(context);
        return bVar.get();
    }
}
