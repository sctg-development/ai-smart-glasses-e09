package defpackage;

import android.content.Context;
import androidx.work.b;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public abstract class wgd {
    @fpd({fpd.a.LIBRARY_GROUP})
    public wgd() {
    }

    @kya
    public static wgd getInstance(@kya Context context) {
        wgd remoteWorkManager = cxh.getInstance(context).getRemoteWorkManager();
        if (remoteWorkManager != null) {
            return remoteWorkManager;
        }
        throw new IllegalStateException("Unable to initialize RemoteWorkManager");
    }

    @kya
    public final vgd beginUniqueWork(@kya String uniqueWorkName, @kya j15 existingWorkPolicy, @kya gob work) {
        return beginUniqueWork(uniqueWorkName, existingWorkPolicy, Collections.singletonList(work));
    }

    @kya
    public abstract vgd beginUniqueWork(@kya String uniqueWorkName, @kya j15 existingWorkPolicy, @kya List<gob> work);

    @kya
    public final vgd beginWith(@kya gob work) {
        return beginWith(Collections.singletonList(work));
    }

    @kya
    public abstract vgd beginWith(@kya List<gob> work);

    @kya
    public abstract lx8<Void> cancelAllWork();

    @kya
    public abstract lx8<Void> cancelAllWorkByTag(@kya String tag);

    @kya
    public abstract lx8<Void> cancelUniqueWork(@kya String uniqueWorkName);

    @kya
    public abstract lx8<Void> cancelWorkById(@kya UUID id);

    @kya
    public abstract lx8<Void> enqueue(@kya List<oxh> requests);

    @kya
    public abstract lx8<Void> enqueue(@kya oxh request);

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public abstract lx8<Void> enqueue(@kya rwh continuation);

    @kya
    public abstract lx8<Void> enqueueUniquePeriodicWork(@kya String uniqueWorkName, @kya i15 existingPeriodicWorkPolicy, @kya x6c periodicWork);

    @kya
    public final lx8<Void> enqueueUniqueWork(@kya String uniqueWorkName, @kya j15 existingWorkPolicy, @kya gob work) {
        return enqueueUniqueWork(uniqueWorkName, existingWorkPolicy, Collections.singletonList(work));
    }

    @kya
    public abstract lx8<Void> enqueueUniqueWork(@kya String uniqueWorkName, @kya j15 existingWorkPolicy, @kya List<gob> work);

    @kya
    public abstract lx8<List<wwh>> getWorkInfos(@kya lxh workQuery);

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public abstract lx8<Void> setProgress(@kya UUID id, @kya b data);
}
