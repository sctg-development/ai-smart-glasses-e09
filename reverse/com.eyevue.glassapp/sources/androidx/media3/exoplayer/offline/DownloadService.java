package androidx.media3.exoplayer.offline;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.media3.exoplayer.scheduler.Requirements;
import defpackage.be4;
import defpackage.f4h;
import defpackage.f6e;
import defpackage.l1b;
import defpackage.nrf;
import defpackage.q49;
import defpackage.r0b;
import defpackage.r80;
import defpackage.tkf;
import defpackage.wmd;
import defpackage.x8h;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class DownloadService extends Service {
    public static final String L = "androidx.media3.exoplayer.downloadService.action.INIT";
    public static final String M = "androidx.media3.exoplayer.downloadService.action.RESTART";
    public static final String N = "androidx.media3.exoplayer.downloadService.action.ADD_DOWNLOAD";
    public static final String Q = "androidx.media3.exoplayer.downloadService.action.REMOVE_DOWNLOAD";
    public static final String X = "androidx.media3.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS";
    public static final String Y = "androidx.media3.exoplayer.downloadService.action.RESUME_DOWNLOADS";
    public static final String Z = "androidx.media3.exoplayer.downloadService.action.PAUSE_DOWNLOADS";
    public static final String g1 = "androidx.media3.exoplayer.downloadService.action.SET_STOP_REASON";
    public static final String h1 = "androidx.media3.exoplayer.downloadService.action.SET_REQUIREMENTS";
    public static final String i1 = "download_request";
    public static final String j1 = "content_id";
    public static final String k1 = "stop_reason";
    public static final String l1 = "requirements";
    public static final String m1 = "foreground";
    public static final int n1 = 0;
    public static final long o1 = 1000;
    public static final String p1 = "DownloadService";
    public static final HashMap<Class<? extends DownloadService>, b> q1 = new HashMap<>();
    public boolean C;
    public boolean F;
    public boolean H;

    @l1b
    public final c a;

    @l1b
    public final String b;

    @tkf
    public final int c;

    @tkf
    public final int d;
    public b e;
    public int f;
    public boolean m;

    public static final class b implements d.InterfaceC0153d {
        public final Context a;
        public final d b;
        public final boolean c;

        @l1b
        public final f6e d;
        public final Class<? extends DownloadService> e;

        @l1b
        public DownloadService f;
        public Requirements g;

        @wmd({"scheduler"})
        private void cancelScheduler() {
            Requirements requirements = new Requirements(0);
            if (schedulerNeedsUpdate(requirements)) {
                this.d.cancel();
                this.g = requirements;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$attachService$0(DownloadService downloadService) {
            downloadService.notifyDownloads(this.b.getCurrentDownloads());
        }

        private void restartService() {
            if (this.c) {
                try {
                    x8h.startForegroundService(this.a, DownloadService.getIntent(this.a, this.e, DownloadService.M));
                    return;
                } catch (IllegalStateException unused) {
                    q49.w(DownloadService.p1, "Failed to restart (foreground launch restriction)");
                    return;
                }
            }
            try {
                this.a.startService(DownloadService.getIntent(this.a, this.e, DownloadService.L));
            } catch (IllegalStateException unused2) {
                q49.w(DownloadService.p1, "Failed to restart (process is idle)");
            }
        }

        private boolean schedulerNeedsUpdate(Requirements requirements) {
            return !Objects.equals(this.g, requirements);
        }

        private boolean serviceMayNeedRestart() {
            DownloadService downloadService = this.f;
            return downloadService == null || downloadService.isStopped();
        }

        public void attachService(final DownloadService downloadService) {
            r80.checkState(this.f == null);
            this.f = downloadService;
            if (this.b.isInitialized()) {
                x8h.createHandlerForCurrentOrMainLooper().postAtFrontOfQueue(new Runnable() { // from class: mf4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$attachService$0(downloadService);
                    }
                });
            }
        }

        public void detachService(DownloadService downloadService) {
            r80.checkState(this.f == downloadService);
            this.f = null;
        }

        @Override // androidx.media3.exoplayer.offline.d.InterfaceC0153d
        public void onDownloadChanged(d dVar, be4 be4Var, @l1b Exception exc) {
            DownloadService downloadService = this.f;
            if (downloadService != null) {
                downloadService.notifyDownloadChanged(be4Var);
            }
            if (serviceMayNeedRestart() && DownloadService.needsStartedService(be4Var.b)) {
                q49.w(DownloadService.p1, "DownloadService wasn't running. Restarting.");
                restartService();
            }
        }

        @Override // androidx.media3.exoplayer.offline.d.InterfaceC0153d
        public void onDownloadRemoved(d dVar, be4 be4Var) {
            DownloadService downloadService = this.f;
            if (downloadService != null) {
                downloadService.notifyDownloadRemoved();
            }
        }

        @Override // androidx.media3.exoplayer.offline.d.InterfaceC0153d
        public final void onIdle(d dVar) {
            DownloadService downloadService = this.f;
            if (downloadService != null) {
                downloadService.onIdle();
            }
        }

        @Override // androidx.media3.exoplayer.offline.d.InterfaceC0153d
        public void onInitialized(d dVar) {
            DownloadService downloadService = this.f;
            if (downloadService != null) {
                downloadService.notifyDownloads(dVar.getCurrentDownloads());
            }
        }

        @Override // androidx.media3.exoplayer.offline.d.InterfaceC0153d
        public void onRequirementsStateChanged(d dVar, Requirements requirements, int i) {
            updateScheduler();
        }

        @Override // androidx.media3.exoplayer.offline.d.InterfaceC0153d
        public void onWaitingForRequirementsChanged(d dVar, boolean z) {
            if (z || dVar.getDownloadsPaused() || !serviceMayNeedRestart()) {
                return;
            }
            List<be4> currentDownloads = dVar.getCurrentDownloads();
            for (int i = 0; i < currentDownloads.size(); i++) {
                if (currentDownloads.get(i).b == 0) {
                    restartService();
                    return;
                }
            }
        }

        public boolean updateScheduler() {
            boolean zIsWaitingForRequirements = this.b.isWaitingForRequirements();
            if (this.d == null) {
                return !zIsWaitingForRequirements;
            }
            if (!zIsWaitingForRequirements) {
                cancelScheduler();
                return true;
            }
            Requirements requirements = this.b.getRequirements();
            if (!this.d.getSupportedRequirements(requirements).equals(requirements)) {
                cancelScheduler();
                return false;
            }
            if (!schedulerNeedsUpdate(requirements)) {
                return true;
            }
            if (this.d.schedule(requirements, this.a.getPackageName(), DownloadService.M)) {
                this.g = requirements;
                return true;
            }
            q49.w(DownloadService.p1, "Failed to schedule restart");
            cancelScheduler();
            return false;
        }

        private b(Context context, d dVar, boolean z, @l1b f6e f6eVar, Class<? extends DownloadService> cls) {
            this.a = context;
            this.b = dVar;
            this.c = z;
            this.d = f6eVar;
            this.e = cls;
            dVar.addListener(this);
            updateScheduler();
        }
    }

    public final class c {
        public final int a;
        public final long b;
        public final Handler c = new Handler(Looper.getMainLooper());
        public boolean d;
        public boolean e;

        public c(int i, long j) {
            this.a = i;
            this.b = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @nrf({"InlinedApi"})
        public void update() {
            d dVar = ((b) r80.checkNotNull(DownloadService.this.e)).b;
            Notification notificationJ = DownloadService.this.j(dVar.getCurrentDownloads(), dVar.getNotMetRequirements());
            if (this.e) {
                ((NotificationManager) DownloadService.this.getSystemService("notification")).notify(this.a, notificationJ);
            } else {
                x8h.setForegroundServiceNotification(DownloadService.this, this.a, notificationJ, 1, "dataSync");
                this.e = true;
            }
            if (this.d) {
                this.c.removeCallbacksAndMessages(null);
                this.c.postDelayed(new Runnable() { // from class: nf4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.update();
                    }
                }, this.b);
            }
        }

        public void invalidate() {
            if (this.e) {
                update();
            }
        }

        public void showNotificationIfNotAlready() {
            if (this.e) {
                return;
            }
            update();
        }

        public void startPeriodicUpdates() {
            this.d = true;
            update();
        }

        public void stopPeriodicUpdates() {
            this.d = false;
            this.c.removeCallbacksAndMessages(null);
        }
    }

    public DownloadService(int i) {
        this(i, 1000L);
    }

    public static Intent buildAddDownloadIntent(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, boolean z) {
        return buildAddDownloadIntent(context, cls, downloadRequest, 0, z);
    }

    public static Intent buildPauseDownloadsIntent(Context context, Class<? extends DownloadService> cls, boolean z) {
        return getIntent(context, cls, Z, z);
    }

    public static Intent buildRemoveAllDownloadsIntent(Context context, Class<? extends DownloadService> cls, boolean z) {
        return getIntent(context, cls, X, z);
    }

    public static Intent buildRemoveDownloadIntent(Context context, Class<? extends DownloadService> cls, String str, boolean z) {
        return getIntent(context, cls, Q, z).putExtra(j1, str);
    }

    public static Intent buildResumeDownloadsIntent(Context context, Class<? extends DownloadService> cls, boolean z) {
        return getIntent(context, cls, Y, z);
    }

    public static Intent buildSetRequirementsIntent(Context context, Class<? extends DownloadService> cls, Requirements requirements, boolean z) {
        return getIntent(context, cls, h1, z).putExtra("requirements", requirements);
    }

    public static Intent buildSetStopReasonIntent(Context context, Class<? extends DownloadService> cls, @l1b String str, int i, boolean z) {
        return getIntent(context, cls, g1, z).putExtra(j1, str).putExtra("stop_reason", i);
    }

    public static void clearDownloadManagerHelpers() {
        q1.clear();
    }

    private static Intent getIntent(Context context, Class<? extends DownloadService> cls, String str, boolean z) {
        return getIntent(context, cls, str).putExtra(m1, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isStopped() {
        return this.F;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean needsStartedService(int i) {
        return i == 2 || i == 5 || i == 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDownloadChanged(be4 be4Var) {
        if (this.a != null) {
            if (needsStartedService(be4Var.b)) {
                this.a.startPeriodicUpdates();
            } else {
                this.a.invalidate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDownloadRemoved() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDownloads(List<be4> list) {
        if (this.a != null) {
            for (int i = 0; i < list.size(); i++) {
                if (needsStartedService(list.get(i).b)) {
                    this.a.startPeriodicUpdates();
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onIdle() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.stopPeriodicUpdates();
        }
        if (((b) r80.checkNotNull(this.e)).updateScheduler()) {
            if (Build.VERSION.SDK_INT >= 28 || !this.C) {
                this.F |= stopSelfResult(this.f);
            } else {
                stopSelf();
                this.F = true;
            }
        }
    }

    public static void sendAddDownload(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, boolean z) {
        startService(context, buildAddDownloadIntent(context, cls, downloadRequest, z), z);
    }

    public static void sendPauseDownloads(Context context, Class<? extends DownloadService> cls, boolean z) {
        startService(context, buildPauseDownloadsIntent(context, cls, z), z);
    }

    public static void sendRemoveAllDownloads(Context context, Class<? extends DownloadService> cls, boolean z) {
        startService(context, buildRemoveAllDownloadsIntent(context, cls, z), z);
    }

    public static void sendRemoveDownload(Context context, Class<? extends DownloadService> cls, String str, boolean z) {
        startService(context, buildRemoveDownloadIntent(context, cls, str, z), z);
    }

    public static void sendResumeDownloads(Context context, Class<? extends DownloadService> cls, boolean z) {
        startService(context, buildResumeDownloadsIntent(context, cls, z), z);
    }

    public static void sendSetRequirements(Context context, Class<? extends DownloadService> cls, Requirements requirements, boolean z) {
        startService(context, buildSetRequirementsIntent(context, cls, requirements, z), z);
    }

    public static void sendSetStopReason(Context context, Class<? extends DownloadService> cls, @l1b String str, int i, boolean z) {
        startService(context, buildSetStopReasonIntent(context, cls, str, i, z), z);
    }

    public static void start(Context context, Class<? extends DownloadService> cls) {
        context.startService(getIntent(context, cls, L));
    }

    public static void startForeground(Context context, Class<? extends DownloadService> cls) {
        x8h.startForegroundService(context, getIntent(context, cls, L, true));
    }

    private static void startService(Context context, Intent intent, boolean z) {
        if (z) {
            x8h.startForegroundService(context, intent);
        } else {
            context.startService(intent);
        }
    }

    public abstract d i();

    public abstract Notification j(List<be4> list, int i);

    @l1b
    public abstract f6e k();

    public final void l() {
        c cVar = this.a;
        if (cVar == null || this.H) {
            return;
        }
        cVar.invalidate();
    }

    @Override // android.app.Service
    @l1b
    public final IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public void onCreate() {
        String str = this.b;
        if (str != null) {
            r0b.createNotificationChannel(this, str, this.c, this.d, 2);
        }
        Class<?> cls = getClass();
        HashMap<Class<? extends DownloadService>, b> map = q1;
        b bVar = map.get(cls);
        if (bVar == null) {
            boolean z = this.a != null;
            f6e f6eVarK = (z && (Build.VERSION.SDK_INT < 31)) ? k() : null;
            d dVarI = i();
            dVarI.resumeDownloads();
            bVar = new b(getApplicationContext(), dVarI, z, f6eVarK, cls);
            map.put((Class<? extends DownloadService>) cls, bVar);
        }
        this.e = bVar;
        bVar.attachService(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.H = true;
        ((b) r80.checkNotNull(this.e)).detachService(this);
        c cVar = this.a;
        if (cVar != null) {
            cVar.stopPeriodicUpdates();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(@l1b Intent intent, int i, int i2) {
        String action;
        String stringExtra;
        c cVar;
        this.f = i2;
        this.C = false;
        if (intent != null) {
            action = intent.getAction();
            stringExtra = intent.getStringExtra(j1);
            this.m |= intent.getBooleanExtra(m1, false) || M.equals(action);
        } else {
            action = null;
            stringExtra = null;
        }
        if (action == null) {
            action = L;
        }
        d dVar = ((b) r80.checkNotNull(this.e)).b;
        switch (action) {
            case "androidx.media3.exoplayer.downloadService.action.SET_STOP_REASON":
                if (!((Intent) r80.checkNotNull(intent)).hasExtra("stop_reason")) {
                    q49.e(p1, "Ignored SET_STOP_REASON: Missing stop_reason extra");
                    break;
                } else {
                    dVar.setStopReason(stringExtra, intent.getIntExtra("stop_reason", 0));
                    break;
                }
                break;
            case "androidx.media3.exoplayer.downloadService.action.REMOVE_DOWNLOAD":
                if (stringExtra != null) {
                    dVar.removeDownload(stringExtra);
                    break;
                } else {
                    q49.e(p1, "Ignored REMOVE_DOWNLOAD: Missing content_id extra");
                    break;
                }
                break;
            case "androidx.media3.exoplayer.downloadService.action.RESTART":
            case "androidx.media3.exoplayer.downloadService.action.INIT":
                break;
            case "androidx.media3.exoplayer.downloadService.action.RESUME_DOWNLOADS":
                dVar.resumeDownloads();
                break;
            case "androidx.media3.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS":
                dVar.removeAllDownloads();
                break;
            case "androidx.media3.exoplayer.downloadService.action.ADD_DOWNLOAD":
                DownloadRequest downloadRequest = (DownloadRequest) ((Intent) r80.checkNotNull(intent)).getParcelableExtra(i1);
                if (downloadRequest != null) {
                    dVar.addDownload(downloadRequest, intent.getIntExtra("stop_reason", 0));
                    break;
                } else {
                    q49.e(p1, "Ignored ADD_DOWNLOAD: Missing download_request extra");
                    break;
                }
                break;
            case "androidx.media3.exoplayer.downloadService.action.SET_REQUIREMENTS":
                Requirements requirements = (Requirements) ((Intent) r80.checkNotNull(intent)).getParcelableExtra("requirements");
                if (requirements != null) {
                    dVar.setRequirements(requirements);
                    break;
                } else {
                    q49.e(p1, "Ignored SET_REQUIREMENTS: Missing requirements extra");
                    break;
                }
                break;
            case "androidx.media3.exoplayer.downloadService.action.PAUSE_DOWNLOADS":
                dVar.pauseDownloads();
                break;
            default:
                q49.e(p1, "Ignored unrecognized action: " + action);
                break;
        }
        if (this.m && (cVar = this.a) != null) {
            cVar.showNotificationIfNotAlready();
        }
        this.F = false;
        if (dVar.isIdle()) {
            onIdle();
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        this.C = true;
    }

    public DownloadService(int i, long j) {
        this(i, j, null, 0, 0);
    }

    public static Intent buildAddDownloadIntent(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, int i, boolean z) {
        return getIntent(context, cls, N, z).putExtra(i1, downloadRequest).putExtra("stop_reason", i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Intent getIntent(Context context, Class<? extends DownloadService> cls, String str) {
        return new Intent(context, cls).setAction(str);
    }

    public DownloadService(int i, long j, @l1b String str, @tkf int i2, @tkf int i3) {
        if (i == 0) {
            this.a = null;
            this.b = null;
            this.c = 0;
            this.d = 0;
            return;
        }
        this.a = new c(i, j);
        this.b = str;
        this.c = i2;
        this.d = i3;
    }

    public static void sendAddDownload(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, int i, boolean z) {
        startService(context, buildAddDownloadIntent(context, cls, downloadRequest, i, z), z);
    }
}
