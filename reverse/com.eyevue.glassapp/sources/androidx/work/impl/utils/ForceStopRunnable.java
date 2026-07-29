package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.work.a;
import androidx.work.impl.WorkDatabase;
import defpackage.cxh;
import defpackage.fpd;
import defpackage.he6;
import defpackage.ixh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.nrf;
import defpackage.nvc;
import defpackage.puf;
import defpackage.rxh;
import defpackage.sxh;
import defpackage.twh;
import defpackage.u59;
import defpackage.w6e;
import defpackage.we1;
import defpackage.wwh;
import defpackage.yo7;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class ForceStopRunnable implements Runnable {
    public static final long C = 300;

    @mkh
    public static final String e = "ACTION_FORCE_STOP_RESCHEDULE";

    @mkh
    public static final int f = 3;
    public static final int m = -1;
    public final Context a;
    public final cxh b;
    public int c = 0;
    public static final String d = u59.tagWithPrefix("ForceStopRunnable");
    public static final long F = TimeUnit.DAYS.toMillis(3650);

    @fpd({fpd.a.LIBRARY_GROUP})
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {
        public static final String a = u59.tagWithPrefix("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(@kya Context context, @l1b Intent intent) {
            if (intent == null || !ForceStopRunnable.e.equals(intent.getAction())) {
                return;
            }
            u59.get().verbose(a, "Rescheduling alarm that keeps track of force-stops.", new Throwable[0]);
            ForceStopRunnable.b(context);
        }
    }

    public ForceStopRunnable(@kya Context context, @kya cxh workManager) {
        this.a = context.getApplicationContext();
        this.b = workManager;
    }

    @mkh
    public static Intent a(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction(e);
        return intent;
    }

    @nrf({"ClassVerificationFailure"})
    public static void b(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        PendingIntent pendingIntent = getPendingIntent(context, we1.isAtLeastS() ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + F;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntent);
        }
    }

    private static PendingIntent getPendingIntent(Context context, int flags) {
        return PendingIntent.getBroadcast(context, -1, a(context), flags);
    }

    @mkh
    public boolean c() {
        return this.b.getPreferenceUtils().getNeedsReschedule();
    }

    @mkh
    public boolean cleanUp() {
        boolean zReconcileJobs = puf.reconcileJobs(this.a, this.b);
        WorkDatabase workDatabase = this.b.getWorkDatabase();
        sxh sxhVarWorkSpecDao = workDatabase.workSpecDao();
        ixh ixhVarWorkProgressDao = workDatabase.workProgressDao();
        workDatabase.beginTransaction();
        try {
            List<rxh> runningWork = sxhVarWorkSpecDao.getRunningWork();
            boolean z = (runningWork == null || runningWork.isEmpty()) ? false : true;
            if (z) {
                for (rxh rxhVar : runningWork) {
                    sxhVarWorkSpecDao.setState(wwh.a.ENQUEUED, rxhVar.a);
                    sxhVarWorkSpecDao.markWorkSpecScheduled(rxhVar.a, -1L);
                }
            }
            ixhVarWorkProgressDao.deleteAll();
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            return z || zReconcileJobs;
        } catch (Throwable th) {
            workDatabase.endTransaction();
            throw th;
        }
    }

    @mkh
    public void forceStopRunnable() {
        boolean zCleanUp = cleanUp();
        if (c()) {
            u59.get().debug(d, "Rescheduling Workers.", new Throwable[0]);
            this.b.rescheduleEligibleWork();
            this.b.getPreferenceUtils().setNeedsReschedule(false);
        } else if (isForceStopped()) {
            u59.get().debug(d, "Application was force-stopped, rescheduling.", new Throwable[0]);
            this.b.rescheduleEligibleWork();
        } else if (zCleanUp) {
            u59.get().debug(d, "Found unfinished work, scheduling it.", new Throwable[0]);
            w6e.schedule(this.b.getConfiguration(), this.b.getWorkDatabase(), this.b.getSchedulers());
        }
    }

    @mkh
    @nrf({"ClassVerificationFailure"})
    public boolean isForceStopped() {
        try {
            PendingIntent pendingIntent = getPendingIntent(this.a, we1.isAtLeastS() ? 570425344 : 536870912);
            if (Build.VERSION.SDK_INT >= 30) {
                if (pendingIntent != null) {
                    pendingIntent.cancel();
                }
                List historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    for (int i = 0; i < historicalProcessExitReasons.size(); i++) {
                        if (he6.a(historicalProcessExitReasons.get(i)).getReason() == 10) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntent == null) {
                b(this.a);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e2) {
            e = e2;
            u59.get().warning(d, "Ignoring exception", e);
            return true;
        } catch (SecurityException e3) {
            e = e3;
            u59.get().warning(d, "Ignoring exception", e);
            return true;
        }
    }

    @mkh
    public boolean multiProcessChecks() {
        a configuration = this.b.getConfiguration();
        if (TextUtils.isEmpty(configuration.getDefaultProcessName())) {
            u59.get().debug(d, "The default process name was not specified.", new Throwable[0]);
            return true;
        }
        boolean zIsDefaultProcess = nvc.isDefaultProcess(this.a, configuration);
        u59.get().debug(d, String.format("Is default app process = %s", Boolean.valueOf(zIsDefaultProcess)), new Throwable[0]);
        return zIsDefaultProcess;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        try {
            if (!multiProcessChecks()) {
                this.b.onForceStopRunnableCompleted();
                return;
            }
            while (true) {
                twh.migrateDatabase(this.a);
                u59.get().debug(d, "Performing cleanup operations.", new Throwable[0]);
                try {
                    forceStopRunnable();
                    break;
                } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e2) {
                    i = this.c + 1;
                    this.c = i;
                    if (i >= 3) {
                        u59 u59Var = u59.get();
                        String str = d;
                        u59Var.error(str, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e2);
                        IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e2);
                        yo7 exceptionHandler = this.b.getConfiguration().getExceptionHandler();
                        if (exceptionHandler == null) {
                            throw illegalStateException;
                        }
                        u59.get().debug(str, "Routing exception to the specified exception handler", illegalStateException);
                        exceptionHandler.handleException(illegalStateException);
                        break;
                    }
                    u59.get().debug(d, String.format("Retrying after %s", Long.valueOf(((long) i) * 300)), e2);
                    sleep(((long) this.c) * 300);
                }
                u59.get().debug(d, String.format("Retrying after %s", Long.valueOf(((long) i) * 300)), e2);
                sleep(((long) this.c) * 300);
            }
            this.b.onForceStopRunnableCompleted();
        } catch (Throwable th) {
            this.b.onForceStopRunnableCompleted();
            throw th;
        }
    }

    @mkh
    public void sleep(long duration) {
        try {
            Thread.sleep(duration);
        } catch (InterruptedException unused) {
        }
    }
}
