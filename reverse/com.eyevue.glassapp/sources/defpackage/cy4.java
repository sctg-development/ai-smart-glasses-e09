package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class cy4 implements wsf.c {
    public final wsf a;
    public final Set<vx4<Void>> c = new HashSet();
    public job d = job.UNKNOWN;
    public final Map<d3d, e> b = new HashMap();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[c.values().length];
            b = iArr;
            try {
                iArr[c.TERMINATE_LOCAL_LISTEN_AND_REQUIRE_WATCH_DISCONNECTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[c.TERMINATE_LOCAL_LISTEN_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[c.REQUIRE_WATCH_DISCONNECTION_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[d.values().length];
            a = iArr2;
            try {
                iArr2[d.INITIALIZE_LOCAL_LISTEN_AND_REQUIRE_WATCH_CONNECTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[d.INITIALIZE_LOCAL_LISTEN_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[d.REQUIRE_WATCH_CONNECTION_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static class b {
        public boolean a;
        public boolean b;
        public boolean c;
        public kx8 d = kx8.DEFAULT;
    }

    public enum c {
        TERMINATE_LOCAL_LISTEN_AND_REQUIRE_WATCH_DISCONNECTION,
        TERMINATE_LOCAL_LISTEN_ONLY,
        REQUIRE_WATCH_DISCONNECTION_ONLY,
        NO_ACTION_REQUIRED
    }

    public enum d {
        INITIALIZE_LOCAL_LISTEN_AND_REQUIRE_WATCH_CONNECTION,
        INITIALIZE_LOCAL_LISTEN_ONLY,
        REQUIRE_WATCH_CONNECTION_ONLY,
        NO_ACTION_REQUIRED
    }

    public static class e {
        public final List<d4d> a = new ArrayList();
        public sih b;
        public int c;

        public boolean f() {
            Iterator<d4d> it = this.a.iterator();
            while (it.hasNext()) {
                if (it.next().listensToRemoteStore()) {
                    return true;
                }
            }
            return false;
        }
    }

    public cy4(wsf wsfVar) {
        this.a = wsfVar;
        wsfVar.setCallback(this);
    }

    private void raiseSnapshotsInSyncEvent() {
        Iterator<vx4<Void>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onEvent(null, null);
        }
    }

    public int addQueryListener(d4d d4dVar) {
        d3d query = d4dVar.getQuery();
        d dVar = d.NO_ACTION_REQUIRED;
        e eVar = this.b.get(query);
        if (eVar == null) {
            eVar = new e();
            this.b.put(query, eVar);
            dVar = d4dVar.listensToRemoteStore() ? d.INITIALIZE_LOCAL_LISTEN_AND_REQUIRE_WATCH_CONNECTION : d.INITIALIZE_LOCAL_LISTEN_ONLY;
        } else if (!eVar.f() && d4dVar.listensToRemoteStore()) {
            dVar = d.REQUIRE_WATCH_CONNECTION_ONLY;
        }
        eVar.a.add(d4dVar);
        n80.hardAssert(!d4dVar.onOnlineStateChanged(this.d), "onOnlineStateChanged() shouldn't raise an event for brand-new listeners.", new Object[0]);
        if (eVar.b != null && d4dVar.onViewSnapshot(eVar.b)) {
            raiseSnapshotsInSyncEvent();
        }
        int i = a.a[dVar.ordinal()];
        if (i == 1) {
            eVar.c = this.a.listen(query, true);
        } else if (i == 2) {
            eVar.c = this.a.listen(query, false);
        } else if (i == 3) {
            this.a.listenToRemoteStore(query);
        }
        return eVar.c;
    }

    public void addSnapshotsInSyncListener(vx4<Void> vx4Var) {
        this.c.add(vx4Var);
        vx4Var.onEvent(null, null);
    }

    @Override // wsf.c
    public void handleOnlineStateChange(job jobVar) {
        this.d = jobVar;
        Iterator<e> it = this.b.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            Iterator it2 = it.next().a.iterator();
            while (it2.hasNext()) {
                if (((d4d) it2.next()).onOnlineStateChanged(jobVar)) {
                    z = true;
                }
            }
        }
        if (z) {
            raiseSnapshotsInSyncEvent();
        }
    }

    @Override // wsf.c
    public void onError(d3d d3dVar, fhf fhfVar) {
        e eVar = this.b.get(d3dVar);
        if (eVar != null) {
            Iterator it = eVar.a.iterator();
            while (it.hasNext()) {
                ((d4d) it.next()).onError(v8h.exceptionFromStatus(fhfVar));
            }
        }
        this.b.remove(d3dVar);
    }

    @Override // wsf.c
    public void onViewSnapshots(List<sih> list) {
        boolean z = false;
        for (sih sihVar : list) {
            e eVar = this.b.get(sihVar.getQuery());
            if (eVar != null) {
                Iterator it = eVar.a.iterator();
                while (it.hasNext()) {
                    if (((d4d) it.next()).onViewSnapshot(sihVar)) {
                        z = true;
                    }
                }
                eVar.b = sihVar;
            }
        }
        if (z) {
            raiseSnapshotsInSyncEvent();
        }
    }

    public void removeQueryListener(d4d d4dVar) {
        d3d query = d4dVar.getQuery();
        e eVar = this.b.get(query);
        c cVar = c.NO_ACTION_REQUIRED;
        if (eVar == null) {
            return;
        }
        eVar.a.remove(d4dVar);
        if (eVar.a.isEmpty()) {
            cVar = d4dVar.listensToRemoteStore() ? c.TERMINATE_LOCAL_LISTEN_AND_REQUIRE_WATCH_DISCONNECTION : c.TERMINATE_LOCAL_LISTEN_ONLY;
        } else if (!eVar.f() && d4dVar.listensToRemoteStore()) {
            cVar = c.REQUIRE_WATCH_DISCONNECTION_ONLY;
        }
        int i = a.b[cVar.ordinal()];
        if (i == 1) {
            this.b.remove(query);
            this.a.a(query, true);
        } else if (i == 2) {
            this.b.remove(query);
            this.a.a(query, false);
        } else {
            if (i != 3) {
                return;
            }
            this.a.b(query);
        }
    }

    public void removeSnapshotsInSyncListener(vx4<Void> vx4Var) {
        this.c.remove(vx4Var);
    }
}
