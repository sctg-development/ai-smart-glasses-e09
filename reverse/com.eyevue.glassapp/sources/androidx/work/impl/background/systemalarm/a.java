package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import defpackage.ayh;
import defpackage.d05;
import defpackage.fpd;
import defpackage.hm;
import defpackage.kya;
import defpackage.l1b;
import defpackage.rxh;
import defpackage.u59;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class a implements d05 {
    public static final String C = "ACTION_CONSTRAINTS_CHANGED";
    public static final String F = "ACTION_RESCHEDULE";
    public static final String H = "ACTION_EXECUTION_COMPLETED";
    public static final String L = "KEY_WORKSPEC_ID";
    public static final String M = "KEY_NEEDS_RESCHEDULE";
    public static final long N = 600000;
    public static final String d = u59.tagWithPrefix("CommandHandler");
    public static final String e = "ACTION_SCHEDULE_WORK";
    public static final String f = "ACTION_DELAY_MET";
    public static final String m = "ACTION_STOP_WORK";
    public final Context a;
    public final Map<String, d05> b = new HashMap();
    public final Object c = new Object();

    public a(@kya Context context) {
        this.a = context;
    }

    public static Intent a(@kya Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction(C);
        return intent;
    }

    public static Intent b(@kya Context context, @kya String workSpecId) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction(f);
        intent.putExtra("KEY_WORKSPEC_ID", workSpecId);
        return intent;
    }

    public static Intent c(@kya Context context, @kya String workSpecId, boolean needsReschedule) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction(H);
        intent.putExtra("KEY_WORKSPEC_ID", workSpecId);
        intent.putExtra(M, needsReschedule);
        return intent;
    }

    public static Intent d(@kya Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction(F);
        return intent;
    }

    public static Intent e(@kya Context context, @kya String workSpecId) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction(e);
        intent.putExtra("KEY_WORKSPEC_ID", workSpecId);
        return intent;
    }

    public static Intent f(@kya Context context, @kya String workSpecId) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction(m);
        intent.putExtra("KEY_WORKSPEC_ID", workSpecId);
        return intent;
    }

    private void handleConstraintsChanged(@kya Intent intent, int startId, @kya d dispatcher) {
        u59.get().debug(d, String.format("Handling constraints changed %s", intent), new Throwable[0]);
        new b(this.a, startId, dispatcher).a();
    }

    private void handleDelayMet(@kya Intent intent, int startId, @kya d dispatcher) {
        Bundle extras = intent.getExtras();
        synchronized (this.c) {
            try {
                String string = extras.getString("KEY_WORKSPEC_ID");
                u59 u59Var = u59.get();
                String str = d;
                u59Var.debug(str, String.format("Handing delay met for %s", string), new Throwable[0]);
                if (this.b.containsKey(string)) {
                    u59.get().debug(str, String.format("WorkSpec %s is already being handled for ACTION_DELAY_MET", string), new Throwable[0]);
                } else {
                    c cVar = new c(this.a, startId, string, dispatcher);
                    this.b.put(string, cVar);
                    cVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void handleExecutionCompleted(@kya Intent intent, int startId) {
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        boolean z = extras.getBoolean(M);
        u59.get().debug(d, String.format("Handling onExecutionCompleted %s, %s", intent, Integer.valueOf(startId)), new Throwable[0]);
        onExecuted(string, z);
    }

    private void handleReschedule(@kya Intent intent, int startId, @kya d dispatcher) {
        u59.get().debug(d, String.format("Handling reschedule %s, %s", intent, Integer.valueOf(startId)), new Throwable[0]);
        dispatcher.d().rescheduleEligibleWork();
    }

    private void handleScheduleWorkIntent(@kya Intent intent, int startId, @kya d dispatcher) {
        String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
        u59 u59Var = u59.get();
        String str = d;
        u59Var.debug(str, String.format("Handling schedule work for %s", string), new Throwable[0]);
        WorkDatabase workDatabase = dispatcher.d().getWorkDatabase();
        workDatabase.beginTransaction();
        try {
            rxh workSpec = workDatabase.workSpecDao().getWorkSpec(string);
            if (workSpec == null) {
                u59.get().warning(str, "Skipping scheduling " + string + " because it's no longer in the DB", new Throwable[0]);
                return;
            }
            if (workSpec.b.isFinished()) {
                u59.get().warning(str, "Skipping scheduling " + string + "because it is finished.", new Throwable[0]);
                return;
            }
            long jCalculateNextRunTime = workSpec.calculateNextRunTime();
            if (workSpec.hasConstraints()) {
                u59.get().debug(str, String.format("Opportunistically setting an alarm for %s at %s", string, Long.valueOf(jCalculateNextRunTime)), new Throwable[0]);
                hm.setAlarm(this.a, dispatcher.d(), string, jCalculateNextRunTime);
                dispatcher.g(new d.b(dispatcher, a(this.a), startId));
            } else {
                u59.get().debug(str, String.format("Setting up Alarms for %s at %s", string, Long.valueOf(jCalculateNextRunTime)), new Throwable[0]);
                hm.setAlarm(this.a, dispatcher.d(), string, jCalculateNextRunTime);
            }
            workDatabase.setTransactionSuccessful();
        } finally {
            workDatabase.endTransaction();
        }
    }

    private void handleStopWork(@kya Intent intent, @kya d dispatcher) {
        String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
        u59.get().debug(d, String.format("Handing stopWork work for %s", string), new Throwable[0]);
        dispatcher.d().stopWork(string);
        hm.cancelAlarm(this.a, dispatcher.d(), string);
        dispatcher.onExecuted(string, false);
    }

    private static boolean hasKeys(@l1b Bundle bundle, @kya String... keys) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : keys) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    public boolean g() {
        boolean z;
        synchronized (this.c) {
            z = !this.b.isEmpty();
        }
        return z;
    }

    @ayh
    public void h(@kya Intent intent, int startId, @kya d dispatcher) {
        String action = intent.getAction();
        if (C.equals(action)) {
            handleConstraintsChanged(intent, startId, dispatcher);
            return;
        }
        if (F.equals(action)) {
            handleReschedule(intent, startId, dispatcher);
            return;
        }
        if (!hasKeys(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            u59.get().error(d, String.format("Invalid request for %s, requires %s.", action, "KEY_WORKSPEC_ID"), new Throwable[0]);
            return;
        }
        if (e.equals(action)) {
            handleScheduleWorkIntent(intent, startId, dispatcher);
            return;
        }
        if (f.equals(action)) {
            handleDelayMet(intent, startId, dispatcher);
            return;
        }
        if (m.equals(action)) {
            handleStopWork(intent, dispatcher);
        } else if (H.equals(action)) {
            handleExecutionCompleted(intent, startId);
        } else {
            u59.get().warning(d, String.format("Ignoring intent %s", intent), new Throwable[0]);
        }
    }

    @Override // defpackage.d05
    public void onExecuted(@kya String workSpecId, boolean needsReschedule) {
        synchronized (this.c) {
            try {
                d05 d05VarRemove = this.b.remove(workSpecId);
                if (d05VarRemove != null) {
                    d05VarRemove.onExecuted(workSpecId, needsReschedule);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
