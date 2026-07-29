package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class w5h {
    public static final String j = "Uploader";
    public static final String k = "GDT_CLIENT_METRICS";
    public final Context a;
    public final zl0 b;
    public final ky4 c;
    public final qxh d;
    public final Executor e;
    public final zsf f;
    public final t22 g;
    public final t22 h;
    public final q12 i;

    @ip7
    public w5h(Context context, zl0 zl0Var, ky4 ky4Var, qxh qxhVar, Executor executor, zsf zsfVar, @joh t22 t22Var, @dia t22 t22Var2, q12 q12Var) {
        this.a = context;
        this.b = zl0Var;
        this.c = ky4Var;
        this.d = qxhVar;
        this.e = executor;
        this.f = zsfVar;
        this.g = t22Var;
        this.h = t22Var2;
        this.i = q12Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$logAndUpdateState$2(mqg mqgVar) {
        return Boolean.valueOf(this.c.hasPendingEventsFor(mqgVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Iterable lambda$logAndUpdateState$3(mqg mqgVar) {
        return this.c.loadBatch(mqgVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$logAndUpdateState$4(Iterable iterable, mqg mqgVar, long j2) {
        this.c.recordFailure(iterable);
        this.c.recordNextCallTime(mqgVar, this.g.getTime() + j2);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$logAndUpdateState$5(Iterable iterable) {
        this.c.recordSuccess(iterable);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$logAndUpdateState$6() {
        this.i.resetClientMetrics();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$logAndUpdateState$7(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            this.i.recordLogEventDropped(((Integer) entry.getValue()).intValue(), w49.b.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$logAndUpdateState$8(mqg mqgVar, long j2) {
        this.c.recordNextCallTime(mqgVar, this.g.getTime() + j2);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$upload$0(mqg mqgVar, int i) {
        this.d.schedule(mqgVar, i + 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$upload$1(final mqg mqgVar, final int i, Runnable runnable) {
        try {
            try {
                zsf zsfVar = this.f;
                final ky4 ky4Var = this.c;
                Objects.requireNonNull(ky4Var);
                zsfVar.runCriticalSection(new zsf.a() { // from class: l5h
                    @Override // zsf.a
                    public final Object execute() {
                        return Integer.valueOf(ky4Var.cleanUp());
                    }
                });
                if (j()) {
                    logAndUpdateState(mqgVar, i);
                } else {
                    this.f.runCriticalSection(new zsf.a() { // from class: n5h
                        @Override // zsf.a
                        public final Object execute() {
                            return this.a.lambda$upload$0(mqgVar, i);
                        }
                    });
                }
            } catch (ysf unused) {
                this.d.schedule(mqgVar, i + 1);
            }
        } finally {
            runnable.run();
        }
    }

    @mkh
    public ux4 createMetricsEvent(lqg lqgVar) {
        zsf zsfVar = this.f;
        final q12 q12Var = this.i;
        Objects.requireNonNull(q12Var);
        return lqgVar.decorate(ux4.builder().setEventMillis(this.g.getTime()).setUptimeMillis(this.h.getTime()).setTransportName(k).setEncodedPayload(new ct4(it4.of("proto"), ((u12) zsfVar.runCriticalSection(new zsf.a() { // from class: p5h
            @Override // zsf.a
            public final Object execute() {
                return q12Var.loadClientMetrics();
            }
        })).toByteArray())).build());
    }

    public boolean j() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @vn1
    @fpd({fpd.a.LIBRARY_GROUP})
    public cm0 logAndUpdateState(final mqg mqgVar, int i) {
        cm0 cm0VarSend;
        lqg lqgVar = this.b.get(mqgVar.getBackendName());
        long jMax = 0;
        cm0 cm0VarOk = cm0.ok(0L);
        while (true) {
            final long j2 = jMax;
            while (true) {
                if (!((Boolean) this.f.runCriticalSection(new zsf.a() { // from class: q5h
                    @Override // zsf.a
                    public final Object execute() {
                        return this.a.lambda$logAndUpdateState$2(mqgVar);
                    }
                })).booleanValue()) {
                    this.f.runCriticalSection(new zsf.a() { // from class: m5h
                        @Override // zsf.a
                        public final Object execute() {
                            return this.a.lambda$logAndUpdateState$8(mqgVar, j2);
                        }
                    });
                    return cm0VarOk;
                }
                final Iterable iterable = (Iterable) this.f.runCriticalSection(new zsf.a() { // from class: r5h
                    @Override // zsf.a
                    public final Object execute() {
                        return this.a.lambda$logAndUpdateState$3(mqgVar);
                    }
                });
                if (!iterable.iterator().hasNext()) {
                    return cm0VarOk;
                }
                if (lqgVar == null) {
                    l69.d(j, "Unknown backend for %s, deleting event batch for it...", mqgVar);
                    cm0VarSend = cm0.fatalError();
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((h9c) it.next()).getEvent());
                    }
                    if (mqgVar.shouldUploadClientHealthMetrics()) {
                        arrayList.add(createMetricsEvent(lqgVar));
                    }
                    cm0VarSend = lqgVar.send(bm0.builder().setEvents(arrayList).setExtras(mqgVar.getExtras()).build());
                }
                cm0VarOk = cm0VarSend;
                if (cm0VarOk.getStatus() == cm0.a.TRANSIENT_ERROR) {
                    this.f.runCriticalSection(new zsf.a() { // from class: s5h
                        @Override // zsf.a
                        public final Object execute() {
                            return this.a.lambda$logAndUpdateState$4(iterable, mqgVar, j2);
                        }
                    });
                    this.d.schedule(mqgVar, i + 1, true);
                    return cm0VarOk;
                }
                this.f.runCriticalSection(new zsf.a() { // from class: t5h
                    @Override // zsf.a
                    public final Object execute() {
                        return this.a.lambda$logAndUpdateState$5(iterable);
                    }
                });
                if (cm0VarOk.getStatus() == cm0.a.OK) {
                    break;
                }
                if (cm0VarOk.getStatus() == cm0.a.INVALID_PAYLOAD) {
                    final HashMap map = new HashMap();
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        String transportName = ((h9c) it2.next()).getEvent().getTransportName();
                        if (map.containsKey(transportName)) {
                            map.put(transportName, Integer.valueOf(((Integer) map.get(transportName)).intValue() + 1));
                        } else {
                            map.put(transportName, 1);
                        }
                    }
                    this.f.runCriticalSection(new zsf.a() { // from class: v5h
                        @Override // zsf.a
                        public final Object execute() {
                            return this.a.lambda$logAndUpdateState$7(map);
                        }
                    });
                }
            }
            jMax = Math.max(j2, cm0VarOk.getNextRequestWaitMillis());
            if (mqgVar.shouldUploadClientHealthMetrics()) {
                this.f.runCriticalSection(new zsf.a() { // from class: u5h
                    @Override // zsf.a
                    public final Object execute() {
                        return this.a.lambda$logAndUpdateState$6();
                    }
                });
            }
        }
    }

    public void upload(final mqg mqgVar, final int i, final Runnable runnable) {
        this.e.execute(new Runnable() { // from class: o5h
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$upload$1(mqgVar, i, runnable);
            }
        });
    }
}
