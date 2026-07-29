package defpackage;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.q;
import androidx.work.R;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class cxh extends bxh {
    public static final int l = 22;
    public static final int m = 23;
    public static final String n = "androidx.work.multiprocess.RemoteWorkManagerClient";
    public Context a;
    public androidx.work.a b;
    public WorkDatabase c;
    public pyf d;
    public List<a6e> e;
    public ovc f;
    public irc g;
    public boolean h;
    public BroadcastReceiver.PendingResult i;
    public volatile wgd j;
    public static final String k = u59.tagWithPrefix("WorkManagerImpl");
    public static cxh o = null;
    public static cxh p = null;
    public static final Object q = new Object();

    public class a implements Runnable {
        public final /* synthetic */ yne a;
        public final /* synthetic */ irc b;

        public a(final yne val$future, final irc val$preferenceUtils) {
            this.a = val$future;
            this.b = val$preferenceUtils;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.set(Long.valueOf(this.b.getLastCancelAllTimeMillis()));
            } catch (Throwable th) {
                this.a.setException(th);
            }
        }
    }

    public class b implements vn6<List<rxh.c>, wwh> {
        public b() {
        }

        @Override // defpackage.vn6
        public wwh apply(List<rxh.c> input) {
            if (input == null || input.size() <= 0) {
                return null;
            }
            return input.get(0).toWorkInfo();
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public cxh(@kya Context context, @kya androidx.work.a configuration, @kya pyf workTaskExecutor) {
        this(context, configuration, workTaskExecutor, context.getResources().getBoolean(R.bool.workmanager_test_configuration));
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @l1b
    @Deprecated
    public static cxh getInstance() {
        synchronized (q) {
            try {
                cxh cxhVar = o;
                if (cxhVar != null) {
                    return cxhVar;
                }
                return p;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public static void initialize(@kya Context context, @kya androidx.work.a configuration) {
        synchronized (q) {
            try {
                cxh cxhVar = o;
                if (cxhVar != null && p != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (cxhVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (p == null) {
                        p = new cxh(applicationContext, configuration, new dxh(configuration.getTaskExecutor()));
                    }
                    o = p;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void internalInit(@kya Context context, @kya androidx.work.a configuration, @kya pyf workTaskExecutor, @kya WorkDatabase workDatabase, @kya List<a6e> schedulers, @kya ovc processor) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = configuration;
        this.d = workTaskExecutor;
        this.c = workDatabase;
        this.e = schedulers;
        this.f = processor;
        this.g = new irc(workDatabase);
        this.h = false;
        if (applicationContext.isDeviceProtectedStorage()) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        this.d.executeOnBackgroundThread(new ForceStopRunnable(applicationContext, this));
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public static void setDelegate(@l1b cxh delegate) {
        synchronized (q) {
            o = delegate;
        }
    }

    private void tryInitializeMultiProcessSupport() {
        try {
            this.j = (wgd) Class.forName(n).getConstructor(Context.class, cxh.class).newInstance(this.a, this);
        } catch (Throwable th) {
            u59.get().debug(k, "Unable to initialize multi-process support", th);
        }
    }

    public q<List<wwh>> a(@kya List<String> workSpecIds) {
        return my8.dedupedMappedLiveDataFor(this.c.workSpecDao().getWorkStatusPojoLiveDataForIds(workSpecIds), rxh.u, this.d);
    }

    @Override // defpackage.bxh
    @kya
    public rwh beginUniqueWork(@kya String uniqueWorkName, @kya j15 existingWorkPolicy, @kya List<gob> work) {
        if (work.isEmpty()) {
            throw new IllegalArgumentException("beginUniqueWork needs at least one OneTimeWorkRequest.");
        }
        return new swh(this, uniqueWorkName, existingWorkPolicy, work);
    }

    @Override // defpackage.bxh
    @kya
    public rwh beginWith(@kya List<gob> work) {
        if (work.isEmpty()) {
            throw new IllegalArgumentException("beginWith needs at least one OneTimeWorkRequest.");
        }
        return new swh(this, work);
    }

    @Override // defpackage.bxh
    @kya
    public zob cancelAllWork() {
        eo1 eo1VarForAll = eo1.forAll(this);
        this.d.executeOnBackgroundThread(eo1VarForAll);
        return eo1VarForAll.getOperation();
    }

    @Override // defpackage.bxh
    @kya
    public zob cancelAllWorkByTag(@kya final String tag) {
        eo1 eo1VarForTag = eo1.forTag(tag, this);
        this.d.executeOnBackgroundThread(eo1VarForTag);
        return eo1VarForTag.getOperation();
    }

    @Override // defpackage.bxh
    @kya
    public zob cancelUniqueWork(@kya String uniqueWorkName) {
        eo1 eo1VarForName = eo1.forName(uniqueWorkName, this, true);
        this.d.executeOnBackgroundThread(eo1VarForName);
        return eo1VarForName.getOperation();
    }

    @Override // defpackage.bxh
    @kya
    public zob cancelWorkById(@kya UUID id) {
        eo1 eo1VarForId = eo1.forId(id, this);
        this.d.executeOnBackgroundThread(eo1VarForId);
        return eo1VarForId.getOperation();
    }

    @Override // defpackage.bxh
    @kya
    public PendingIntent createCancelPendingIntent(@kya UUID id) {
        return PendingIntent.getService(this.a, 0, androidx.work.impl.foreground.a.createCancelWorkIntent(this.a, id.toString()), we1.isAtLeastS() ? 167772160 : 134217728);
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public List<a6e> createSchedulers(@kya Context context, @kya androidx.work.a configuration, @kya pyf taskExecutor) {
        return Arrays.asList(w6e.a(context, this), new ty6(context, configuration, taskExecutor, this));
    }

    @kya
    public swh createWorkContinuationForUniquePeriodicWork(@kya String uniqueWorkName, @kya i15 existingPeriodicWorkPolicy, @kya x6c periodicWork) {
        return new swh(this, uniqueWorkName, existingPeriodicWorkPolicy == i15.KEEP ? j15.KEEP : j15.REPLACE, Collections.singletonList(periodicWork));
    }

    @Override // defpackage.bxh
    @kya
    public zob enqueue(@kya List<? extends oxh> requests) {
        if (requests.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new swh(this, requests).enqueue();
    }

    @Override // defpackage.bxh
    @kya
    public zob enqueueUniquePeriodicWork(@kya String uniqueWorkName, @kya i15 existingPeriodicWorkPolicy, @kya x6c periodicWork) {
        return createWorkContinuationForUniquePeriodicWork(uniqueWorkName, existingPeriodicWorkPolicy, periodicWork).enqueue();
    }

    @Override // defpackage.bxh
    @kya
    public zob enqueueUniqueWork(@kya String uniqueWorkName, @kya j15 existingWorkPolicy, @kya List<gob> work) {
        return new swh(this, uniqueWorkName, existingWorkPolicy, work).enqueue();
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public Context getApplicationContext() {
        return this.a;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public androidx.work.a getConfiguration() {
        return this.b;
    }

    @Override // defpackage.bxh
    @kya
    public lx8<Long> getLastCancelAllTimeMillis() {
        yne yneVarCreate = yne.create();
        this.d.executeOnBackgroundThread(new a(yneVarCreate, this.g));
        return yneVarCreate;
    }

    @Override // defpackage.bxh
    @kya
    public q<Long> getLastCancelAllTimeMillisLiveData() {
        return this.g.getLastCancelAllTimeMillisLiveData();
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public irc getPreferenceUtils() {
        return this.g;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public ovc getProcessor() {
        return this.f;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @l1b
    public wgd getRemoteWorkManager() {
        if (this.j == null) {
            synchronized (q) {
                try {
                    if (this.j == null) {
                        tryInitializeMultiProcessSupport();
                        if (this.j == null && !TextUtils.isEmpty(this.b.getDefaultProcessName())) {
                            throw new IllegalStateException("Invalid multiprocess configuration. Define an `implementation` dependency on :work:work-multiprocess library");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.j;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public List<a6e> getSchedulers() {
        return this.e;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public WorkDatabase getWorkDatabase() {
        return this.c;
    }

    @Override // defpackage.bxh
    @kya
    public lx8<wwh> getWorkInfoById(@kya UUID id) {
        mhf<wwh> mhfVarForUUID = mhf.forUUID(this, id);
        this.d.getBackgroundExecutor().execute(mhfVarForUUID);
        return mhfVarForUUID.getFuture();
    }

    @Override // defpackage.bxh
    @kya
    public q<wwh> getWorkInfoByIdLiveData(@kya UUID id) {
        return my8.dedupedMappedLiveDataFor(this.c.workSpecDao().getWorkStatusPojoLiveDataForIds(Collections.singletonList(id.toString())), new b(), this.d);
    }

    @Override // defpackage.bxh
    @kya
    public lx8<List<wwh>> getWorkInfos(@kya lxh workQuery) {
        mhf<List<wwh>> mhfVarForWorkQuerySpec = mhf.forWorkQuerySpec(this, workQuery);
        this.d.getBackgroundExecutor().execute(mhfVarForWorkQuerySpec);
        return mhfVarForWorkQuerySpec.getFuture();
    }

    @Override // defpackage.bxh
    @kya
    public lx8<List<wwh>> getWorkInfosByTag(@kya String tag) {
        mhf<List<wwh>> mhfVarForTag = mhf.forTag(this, tag);
        this.d.getBackgroundExecutor().execute(mhfVarForTag);
        return mhfVarForTag.getFuture();
    }

    @Override // defpackage.bxh
    @kya
    public q<List<wwh>> getWorkInfosByTagLiveData(@kya String tag) {
        return my8.dedupedMappedLiveDataFor(this.c.workSpecDao().getWorkStatusPojoLiveDataForTag(tag), rxh.u, this.d);
    }

    @Override // defpackage.bxh
    @kya
    public lx8<List<wwh>> getWorkInfosForUniqueWork(@kya String uniqueWorkName) {
        mhf<List<wwh>> mhfVarForUniqueWork = mhf.forUniqueWork(this, uniqueWorkName);
        this.d.getBackgroundExecutor().execute(mhfVarForUniqueWork);
        return mhfVarForUniqueWork.getFuture();
    }

    @Override // defpackage.bxh
    @kya
    public q<List<wwh>> getWorkInfosForUniqueWorkLiveData(@kya String uniqueWorkName) {
        return my8.dedupedMappedLiveDataFor(this.c.workSpecDao().getWorkStatusPojoLiveDataForName(uniqueWorkName), rxh.u, this.d);
    }

    @Override // defpackage.bxh
    @kya
    public q<List<wwh>> getWorkInfosLiveData(@kya lxh workQuery) {
        return my8.dedupedMappedLiveDataFor(this.c.rawWorkInfoDao().getWorkInfoPojosLiveData(g7d.workQueryToRawQuery(workQuery)), rxh.u, this.d);
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public pyf getWorkTaskExecutor() {
        return this.d;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void onForceStopRunnableCompleted() {
        synchronized (q) {
            try {
                this.h = true;
                BroadcastReceiver.PendingResult pendingResult = this.i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.bxh
    @kya
    public zob pruneWork() {
        q0d q0dVar = new q0d(this);
        this.d.executeOnBackgroundThread(q0dVar);
        return q0dVar.getOperation();
    }

    public void rescheduleEligibleWork() {
        puf.cancelAll(getApplicationContext());
        getWorkDatabase().workSpecDao().resetScheduledState();
        w6e.schedule(getConfiguration(), getWorkDatabase(), getSchedulers());
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setReschedulePendingResult(@kya BroadcastReceiver.PendingResult rescheduleReceiverResult) {
        synchronized (q) {
            try {
                this.i = rescheduleReceiverResult;
                if (this.h) {
                    rescheduleReceiverResult.finish();
                    this.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void startWork(@kya String workSpecId) {
        startWork(workSpecId, null);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void stopForegroundWork(@kya String workSpecId) {
        this.d.executeOnBackgroundThread(new thf(this, workSpecId, true));
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void stopWork(@kya String workSpecId) {
        this.d.executeOnBackgroundThread(new thf(this, workSpecId, false));
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void startWork(@kya String workSpecId, @l1b WorkerParameters.a runtimeExtras) {
        this.d.executeOnBackgroundThread(new ref(this, workSpecId, runtimeExtras));
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public cxh(@kya Context context, @kya androidx.work.a configuration, @kya pyf workTaskExecutor, boolean useTestDatabase) {
        this(context, configuration, workTaskExecutor, WorkDatabase.create(context.getApplicationContext(), workTaskExecutor.getBackgroundExecutor(), useTestDatabase));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static cxh getInstance(@kya Context context) {
        cxh cxhVar;
        synchronized (q) {
            try {
                cxhVar = getInstance();
                if (cxhVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext instanceof androidx.work.a.c) {
                        initialize(applicationContext, ((androidx.work.a.c) applicationContext).getWorkManagerConfiguration());
                        cxhVar = getInstance(applicationContext);
                    } else {
                        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cxhVar;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public cxh(@kya Context context, @kya androidx.work.a configuration, @kya pyf workTaskExecutor, @kya WorkDatabase database) {
        Context applicationContext = context.getApplicationContext();
        u59.setLogger(new u59.a(configuration.getMinimumLoggingLevel()));
        List<a6e> listCreateSchedulers = createSchedulers(applicationContext, configuration, workTaskExecutor);
        internalInit(context, configuration, workTaskExecutor, database, listCreateSchedulers, new ovc(context, configuration, workTaskExecutor, database, listCreateSchedulers));
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public cxh(@kya Context context, @kya androidx.work.a configuration, @kya pyf workTaskExecutor, @kya WorkDatabase workDatabase, @kya List<a6e> schedulers, @kya ovc processor) {
        internalInit(context, configuration, workTaskExecutor, workDatabase, schedulers, processor);
    }
}
