package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import defpackage.be9;
import defpackage.cxh;
import defpackage.d05;
import defpackage.fpd;
import defpackage.ke6;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.pwh;
import defpackage.pyf;
import defpackage.qwh;
import defpackage.rxh;
import defpackage.u59;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class a implements pwh, d05 {
    public static final String L = u59.tagWithPrefix("SystemFgDispatcher");
    public static final String M = "KEY_NOTIFICATION";
    public static final String N = "KEY_NOTIFICATION_ID";
    public static final String Q = "KEY_FOREGROUND_SERVICE_TYPE";
    public static final String X = "KEY_WORKSPEC_ID";
    public static final String Y = "ACTION_START_FOREGROUND";
    public static final String Z = "ACTION_NOTIFY";
    public static final String g1 = "ACTION_CANCEL_WORK";
    public static final String h1 = "ACTION_STOP_FOREGROUND";
    public final Set<rxh> C;
    public final qwh F;

    @l1b
    public b H;
    public Context a;
    public cxh b;
    public final pyf c;
    public final Object d;
    public String e;
    public final Map<String, ke6> f;
    public final Map<String, rxh> m;

    /* JADX INFO: renamed from: androidx.work.impl.foreground.a$a, reason: collision with other inner class name */
    public class RunnableC0190a implements Runnable {
        public final /* synthetic */ WorkDatabase a;
        public final /* synthetic */ String b;

        public RunnableC0190a(final WorkDatabase val$database, final String val$workSpecId) {
            this.a = val$database;
            this.b = val$workSpecId;
        }

        @Override // java.lang.Runnable
        public void run() {
            rxh workSpec = this.a.workSpecDao().getWorkSpec(this.b);
            if (workSpec == null || !workSpec.hasConstraints()) {
                return;
            }
            synchronized (a.this.d) {
                a.this.m.put(this.b, workSpec);
                a.this.C.add(workSpec);
                a aVar = a.this;
                aVar.F.replace(aVar.C);
            }
        }
    }

    public interface b {
        void cancelNotification(int notificationId);

        void notify(int notificationId, @kya Notification notification);

        void startForeground(int notificationId, int notificationType, @kya Notification notification);

        void stop();
    }

    public a(@kya Context context) {
        this.a = context;
        this.d = new Object();
        cxh cxhVar = cxh.getInstance(context);
        this.b = cxhVar;
        pyf workTaskExecutor = cxhVar.getWorkTaskExecutor();
        this.c = workTaskExecutor;
        this.e = null;
        this.f = new LinkedHashMap();
        this.C = new HashSet();
        this.m = new HashMap();
        this.F = new qwh(this.a, workTaskExecutor, this);
        this.b.getProcessor().addExecutionListener(this);
    }

    @kya
    public static Intent createCancelWorkIntent(@kya Context context, @kya String workSpecId) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction(g1);
        intent.setData(Uri.parse(String.format("workspec://%s", workSpecId)));
        intent.putExtra("KEY_WORKSPEC_ID", workSpecId);
        return intent;
    }

    @kya
    public static Intent createNotifyIntent(@kya Context context, @kya String workSpecId, @kya ke6 info) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction(Z);
        intent.putExtra(N, info.getNotificationId());
        intent.putExtra(Q, info.getForegroundServiceType());
        intent.putExtra(M, info.getNotification());
        intent.putExtra("KEY_WORKSPEC_ID", workSpecId);
        return intent;
    }

    @kya
    public static Intent createStartForegroundIntent(@kya Context context, @kya String workSpecId, @kya ke6 info) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction(Y);
        intent.putExtra("KEY_WORKSPEC_ID", workSpecId);
        intent.putExtra(N, info.getNotificationId());
        intent.putExtra(Q, info.getForegroundServiceType());
        intent.putExtra(M, info.getNotification());
        intent.putExtra("KEY_WORKSPEC_ID", workSpecId);
        return intent;
    }

    @kya
    public static Intent createStopForegroundIntent(@kya Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction(h1);
        return intent;
    }

    @be9
    private void handleCancelWork(@kya Intent intent) {
        u59.get().info(L, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.b.cancelWorkById(UUID.fromString(stringExtra));
    }

    @be9
    private void handleNotify(@kya Intent intent) {
        int foregroundServiceType = 0;
        int intExtra = intent.getIntExtra(N, 0);
        int intExtra2 = intent.getIntExtra(Q, 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra(M);
        u59.get().debug(L, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2)), new Throwable[0]);
        if (notification == null || this.H == null) {
            return;
        }
        this.f.put(stringExtra, new ke6(intExtra, notification, intExtra2));
        if (TextUtils.isEmpty(this.e)) {
            this.e = stringExtra;
            this.H.startForeground(intExtra, intExtra2, notification);
            return;
        }
        this.H.notify(intExtra, notification);
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator<Map.Entry<String, ke6>> it = this.f.entrySet().iterator();
        while (it.hasNext()) {
            foregroundServiceType |= it.next().getValue().getForegroundServiceType();
        }
        ke6 ke6Var = this.f.get(this.e);
        if (ke6Var != null) {
            this.H.startForeground(ke6Var.getNotificationId(), foregroundServiceType, ke6Var.getNotification());
        }
    }

    @be9
    private void handleStartForeground(@kya Intent intent) {
        u59.get().info(L, String.format("Started foreground service %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        this.c.executeOnBackgroundThread(new RunnableC0190a(this.b.getWorkDatabase(), stringExtra));
    }

    public cxh a() {
        return this.b;
    }

    @be9
    public void b(@kya Intent intent) {
        u59.get().info(L, "Stopping foreground service", new Throwable[0]);
        b bVar = this.H;
        if (bVar != null) {
            bVar.stop();
        }
    }

    @be9
    public void c() {
        this.H = null;
        synchronized (this.d) {
            this.F.reset();
        }
        this.b.getProcessor().removeExecutionListener(this);
    }

    public void d(@kya Intent intent) {
        String action = intent.getAction();
        if (Y.equals(action)) {
            handleStartForeground(intent);
            handleNotify(intent);
        } else if (Z.equals(action)) {
            handleNotify(intent);
        } else if (g1.equals(action)) {
            handleCancelWork(intent);
        } else if (h1.equals(action)) {
            b(intent);
        }
    }

    @be9
    public void e(@kya b callback) {
        if (this.H != null) {
            u59.get().error(L, "A callback already exists.", new Throwable[0]);
        } else {
            this.H = callback;
        }
    }

    @Override // defpackage.pwh
    public void onAllConstraintsMet(@kya List<String> workSpecIds) {
    }

    @Override // defpackage.pwh
    public void onAllConstraintsNotMet(@kya List<String> workSpecIds) {
        if (workSpecIds.isEmpty()) {
            return;
        }
        for (String str : workSpecIds) {
            u59.get().debug(L, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
            this.b.stopForegroundWork(str);
        }
    }

    @Override // defpackage.d05
    @be9
    public void onExecuted(@kya String workSpecId, boolean needsReschedule) {
        Map.Entry<String, ke6> entry;
        synchronized (this.d) {
            try {
                rxh rxhVarRemove = this.m.remove(workSpecId);
                if (rxhVarRemove != null ? this.C.remove(rxhVarRemove) : false) {
                    this.F.replace(this.C);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ke6 ke6VarRemove = this.f.remove(workSpecId);
        if (workSpecId.equals(this.e) && this.f.size() > 0) {
            Iterator<Map.Entry<String, ke6>> it = this.f.entrySet().iterator();
            Map.Entry<String, ke6> next = it.next();
            while (true) {
                entry = next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.e = entry.getKey();
            if (this.H != null) {
                ke6 value = entry.getValue();
                this.H.startForeground(value.getNotificationId(), value.getForegroundServiceType(), value.getNotification());
                this.H.cancelNotification(value.getNotificationId());
            }
        }
        b bVar = this.H;
        if (ke6VarRemove == null || bVar == null) {
            return;
        }
        u59.get().debug(L, String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", Integer.valueOf(ke6VarRemove.getNotificationId()), workSpecId, Integer.valueOf(ke6VarRemove.getForegroundServiceType())), new Throwable[0]);
        bVar.cancelNotification(ke6VarRemove.getNotificationId());
    }

    @mkh
    public a(@kya Context context, @kya cxh workManagerImpl, @kya qwh tracker) {
        this.a = context;
        this.d = new Object();
        this.b = workManagerImpl;
        this.c = workManagerImpl.getWorkTaskExecutor();
        this.e = null;
        this.f = new LinkedHashMap();
        this.C = new HashSet();
        this.m = new HashMap();
        this.F = tracker;
        this.b.getProcessor().addExecutionListener(this);
    }
}
