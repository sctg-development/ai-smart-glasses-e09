package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import androidx.lifecycle.q;
import androidx.work.a;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@nrf({"AddedAbstractMethod"})
public abstract class bxh {
    @fpd({fpd.a.LIBRARY_GROUP})
    public bxh() {
    }

    @kya
    @Deprecated
    public static bxh getInstance() {
        cxh cxhVar = cxh.getInstance();
        if (cxhVar != null) {
            return cxhVar;
        }
        throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
    }

    public static void initialize(@kya Context context, @kya a configuration) {
        cxh.initialize(context, configuration);
    }

    @kya
    public final rwh beginUniqueWork(@kya String uniqueWorkName, @kya j15 existingWorkPolicy, @kya gob work) {
        return beginUniqueWork(uniqueWorkName, existingWorkPolicy, Collections.singletonList(work));
    }

    @kya
    public abstract rwh beginUniqueWork(@kya String uniqueWorkName, @kya j15 existingWorkPolicy, @kya List<gob> work);

    @kya
    public final rwh beginWith(@kya gob work) {
        return beginWith(Collections.singletonList(work));
    }

    @kya
    public abstract rwh beginWith(@kya List<gob> work);

    @kya
    public abstract zob cancelAllWork();

    @kya
    public abstract zob cancelAllWorkByTag(@kya String tag);

    @kya
    public abstract zob cancelUniqueWork(@kya String uniqueWorkName);

    @kya
    public abstract zob cancelWorkById(@kya UUID id);

    @kya
    public abstract PendingIntent createCancelPendingIntent(@kya UUID id);

    @kya
    public abstract zob enqueue(@kya List<? extends oxh> requests);

    @kya
    public final zob enqueue(@kya oxh workRequest) {
        return enqueue(Collections.singletonList(workRequest));
    }

    @kya
    public abstract zob enqueueUniquePeriodicWork(@kya String uniqueWorkName, @kya i15 existingPeriodicWorkPolicy, @kya x6c periodicWork);

    @kya
    public zob enqueueUniqueWork(@kya String uniqueWorkName, @kya j15 existingWorkPolicy, @kya gob work) {
        return enqueueUniqueWork(uniqueWorkName, existingWorkPolicy, Collections.singletonList(work));
    }

    @kya
    public abstract zob enqueueUniqueWork(@kya String uniqueWorkName, @kya j15 existingWorkPolicy, @kya List<gob> work);

    @kya
    public abstract lx8<Long> getLastCancelAllTimeMillis();

    @kya
    public abstract q<Long> getLastCancelAllTimeMillisLiveData();

    @kya
    public abstract lx8<wwh> getWorkInfoById(@kya UUID id);

    @kya
    public abstract q<wwh> getWorkInfoByIdLiveData(@kya UUID id);

    @kya
    public abstract lx8<List<wwh>> getWorkInfos(@kya lxh workQuery);

    @kya
    public abstract lx8<List<wwh>> getWorkInfosByTag(@kya String tag);

    @kya
    public abstract q<List<wwh>> getWorkInfosByTagLiveData(@kya String tag);

    @kya
    public abstract lx8<List<wwh>> getWorkInfosForUniqueWork(@kya String uniqueWorkName);

    @kya
    public abstract q<List<wwh>> getWorkInfosForUniqueWorkLiveData(@kya String uniqueWorkName);

    @kya
    public abstract q<List<wwh>> getWorkInfosLiveData(@kya lxh workQuery);

    @kya
    public abstract zob pruneWork();

    @kya
    public static bxh getInstance(@kya Context context) {
        return cxh.getInstance(context);
    }
}
