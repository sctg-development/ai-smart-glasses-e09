package androidx.mediarouter.media;

import android.content.Context;
import android.content.Intent;
import android.media.MediaRoute2ProviderService;
import android.media.RouteDiscoveryPreference;
import android.media.RoutingSessionInfo;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import androidx.mediarouter.media.b;
import androidx.mediarouter.media.c;
import androidx.mediarouter.media.h;
import defpackage.d7a;
import defpackage.f7a;
import defpackage.k07;
import defpackage.k6a;
import defpackage.kya;
import defpackage.l1b;
import defpackage.l5a;
import defpackage.nrf;
import defpackage.q6a;
import defpackage.smd;
import defpackage.t60;
import defpackage.u5a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes3.dex */
@smd(api = 30)
public class b extends MediaRoute2ProviderService {

    @nrf({"InlinedApi"})
    public static final String C = "android.media.MediaRoute2ProviderService";
    public static final String f = "MR2ProviderService";
    public static final boolean m = Log.isLoggable(f, 3);
    public final MediaRouteProviderService.b b;
    public volatile e e;
    public final Object a = new Object();

    @k07("mLock")
    public final Map<String, d> c = new t60();
    public final SparseArray<String> d = new SparseArray<>();

    public class a extends g.d {
        public final /* synthetic */ String a;
        public final /* synthetic */ Intent b;
        public final /* synthetic */ Messenger c;
        public final /* synthetic */ int d;

        public a(String str, Intent intent, Messenger messenger, int i) {
            this.a = str;
            this.b = intent;
            this.c = messenger;
            this.d = i;
        }

        public void a(Messenger messenger, int i, int i2, int i3, Object obj, Bundle bundle) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.arg1 = i2;
            messageObtain.arg2 = i3;
            messageObtain.obj = obj;
            messageObtain.setData(bundle);
            try {
                messenger.send(messageObtain);
            } catch (DeadObjectException unused) {
            } catch (RemoteException e) {
                Log.e(b.f, "Could not send message to the client.", e);
            }
        }

        @Override // androidx.mediarouter.media.g.d
        public void onError(String str, Bundle bundle) {
            if (b.m) {
                StringBuilder sb = new StringBuilder();
                sb.append("Route control request failed, sessionId=");
                sb.append(this.a);
                sb.append(", intent=");
                sb.append(this.b);
                sb.append(", error=");
                sb.append(str);
                sb.append(", data=");
                sb.append(bundle);
            }
            if (str == null) {
                a(this.c, 4, this.d, 0, bundle, null);
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("error", str);
            a(this.c, 4, this.d, 0, bundle, bundle2);
        }

        @Override // androidx.mediarouter.media.g.d
        public void onResult(Bundle bundle) {
            if (b.m) {
                StringBuilder sb = new StringBuilder();
                sb.append("Route control request succeeded, sessionId=");
                sb.append(this.a);
                sb.append(", intent=");
                sb.append(this.b);
                sb.append(", data=");
                sb.append(bundle);
            }
            a(this.c, 3, this.d, 0, bundle, null);
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.media.b$b, reason: collision with other inner class name */
    public static class C0165b extends androidx.mediarouter.media.d.b {
        public final String f;
        public final androidx.mediarouter.media.d.e g;

        public C0165b(String str, androidx.mediarouter.media.d.e eVar) {
            this.f = str;
            this.g = eVar;
        }

        public String getRouteId() {
            return this.f;
        }

        @Override // androidx.mediarouter.media.d.b
        public void onAddMemberRoute(@kya String str) {
        }

        @Override // androidx.mediarouter.media.d.e
        public boolean onControlRequest(Intent intent, g.d dVar) {
            return this.g.onControlRequest(intent, dVar);
        }

        @Override // androidx.mediarouter.media.d.e
        public void onRelease() {
            this.g.onRelease();
        }

        @Override // androidx.mediarouter.media.d.b
        public void onRemoveMemberRoute(String str) {
        }

        @Override // androidx.mediarouter.media.d.e
        public void onSelect() {
            this.g.onSelect();
        }

        @Override // androidx.mediarouter.media.d.e
        public void onSetVolume(int i) {
            this.g.onSetVolume(i);
        }

        @Override // androidx.mediarouter.media.d.e
        public void onUnselect(int i) {
            this.g.onUnselect(i);
        }

        @Override // androidx.mediarouter.media.d.b
        public void onUpdateMemberRoutes(@l1b List<String> list) {
        }

        @Override // androidx.mediarouter.media.d.e
        public void onUpdateVolume(int i) {
            this.g.onUpdateVolume(i);
        }
    }

    public static class c extends Handler {
        public final b a;
        public final String b;

        public c(b bVar, String str) {
            super(Looper.myLooper());
            this.a = bVar;
            this.b = str;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Messenger messenger = message.replyTo;
            int i = message.what;
            int i2 = message.arg1;
            Object obj = message.obj;
            Bundle data = message.getData();
            if (i == 7) {
                int i3 = data.getInt("volume", -1);
                String string = data.getString(f7a.p);
                if (i3 < 0 || string == null) {
                    return;
                }
                this.a.i(string, i3);
                return;
            }
            if (i != 8) {
                if (i == 9 && (obj instanceof Intent)) {
                    this.a.h(messenger, i2, this.b, (Intent) obj);
                    return;
                }
                return;
            }
            int i4 = data.getInt("volume", 0);
            String string2 = data.getString(f7a.p);
            if (i4 == 0 || string2 == null) {
                return;
            }
            this.a.j(string2, i4);
        }
    }

    public final class d {
        public static final int l = 1;
        public static final int m = 2;
        public static final int n = 4;
        public final Map<String, androidx.mediarouter.media.d.e> a;
        public final androidx.mediarouter.media.d.b b;
        public final long c;
        public final int d;
        public final WeakReference<MediaRouteProviderService.b.a> e;
        public boolean f;
        public boolean g;
        public RoutingSessionInfo h;
        public String i;
        public String j;

        public d(b bVar, androidx.mediarouter.media.d.b bVar2, long j, int i) {
            this(bVar2, j, i, null);
        }

        private androidx.mediarouter.media.d.e getOrCreateRouteController(String str, String str2) {
            androidx.mediarouter.media.d.e eVar = this.a.get(str);
            if (eVar != null) {
                return eVar;
            }
            androidx.mediarouter.media.d.e eVarOnCreateRouteController = str2 == null ? b.this.e().onCreateRouteController(str) : b.this.e().onCreateRouteController(str, str2);
            if (eVarOnCreateRouteController != null) {
                this.a.put(str, eVarOnCreateRouteController);
            }
            return eVarOnCreateRouteController;
        }

        private void notifySessionCreated() {
            if (this.f) {
                Log.w(b.f, "notifySessionCreated: Routing session is already created.");
            } else {
                this.f = true;
                b.this.notifySessionCreated(this.c, this.h);
            }
        }

        private boolean releaseRouteControllerByRouteId(String str) {
            androidx.mediarouter.media.d.e eVarRemove = this.a.remove(str);
            if (eVarRemove == null) {
                return false;
            }
            eVarRemove.onUnselect(0);
            eVarRemove.onRelease();
            return true;
        }

        public androidx.mediarouter.media.d.e a(String str) {
            MediaRouteProviderService.b.a aVar = this.e.get();
            return aVar != null ? aVar.findControllerByRouteId(str) : this.a.get(str);
        }

        public androidx.mediarouter.media.d.b b() {
            return this.b;
        }

        public void c(@kya RoutingSessionInfo routingSessionInfo) {
            if (this.h != null) {
                Log.w(b.f, "setSessionInfo: This shouldn't be called after sesionInfo is set");
                return;
            }
            Messenger messenger = new Messenger(new c(b.this, this.i));
            RoutingSessionInfo.Builder builderA = q6a.a(routingSessionInfo);
            Bundle bundle = new Bundle();
            bundle.putParcelable(h.h, messenger);
            bundle.putString(h.i, routingSessionInfo.getName() != null ? routingSessionInfo.getName().toString() : null);
            this.h = builderA.setControlHints(bundle).build();
        }

        public int getFlags() {
            return this.d;
        }

        public void release(boolean z) {
            MediaRouteProviderService.b.a aVar;
            if (this.g) {
                return;
            }
            if ((this.d & 3) == 3) {
                updateMemberRouteControllers(null, this.h, null);
            }
            if (z) {
                this.b.onUnselect(2);
                this.b.onRelease();
                if ((this.d & 1) == 0 && (aVar = this.e.get()) != null) {
                    androidx.mediarouter.media.d.e eVar = this.b;
                    if (eVar instanceof C0165b) {
                        eVar = ((C0165b) eVar).g;
                    }
                    aVar.c(eVar, this.j);
                }
            }
            this.g = true;
            b.this.notifySessionReleased(this.i);
        }

        public void updateMemberRouteControllers(String str, RoutingSessionInfo routingSessionInfo, RoutingSessionInfo routingSessionInfo2) {
            List<String> listEmptyList = routingSessionInfo == null ? Collections.emptyList() : routingSessionInfo.getSelectedRoutes();
            List<String> listEmptyList2 = routingSessionInfo2 == null ? Collections.emptyList() : routingSessionInfo2.getSelectedRoutes();
            for (String str2 : listEmptyList2) {
                if (a(str2) == null) {
                    getOrCreateRouteController(str2, str).onSelect();
                }
            }
            for (String str3 : listEmptyList) {
                if (!listEmptyList2.contains(str3)) {
                    releaseRouteControllerByRouteId(str3);
                }
            }
        }

        public void updateSessionInfo(@l1b androidx.mediarouter.media.c cVar, @l1b Collection<androidx.mediarouter.media.d.b.C0167d> collection) {
            RoutingSessionInfo routingSessionInfo = this.h;
            if (routingSessionInfo == null) {
                Log.w(b.f, "updateSessionInfo: mSessionInfo is null. This shouldn't happen.");
                return;
            }
            if (cVar != null && !cVar.isEnabled()) {
                b.this.onReleaseSession(0L, this.i);
                return;
            }
            RoutingSessionInfo.Builder builderA = q6a.a(routingSessionInfo);
            if (cVar != null) {
                this.j = cVar.getId();
                builderA.setName(cVar.getName()).setVolume(cVar.getVolume()).setVolumeMax(cVar.getVolumeMax()).setVolumeHandling(cVar.getVolumeHandling());
                Bundle controlHints = routingSessionInfo.getControlHints();
                if (controlHints == null) {
                    Log.w(b.f, "updateSessionInfo: controlHints is null. This shouldn't happen.");
                    controlHints = new Bundle();
                }
                controlHints.putString(h.i, cVar.getName());
                controlHints.putBundle(h.j, cVar.asBundle());
                builderA.setControlHints(controlHints);
            }
            this.h = builderA.build();
            if (collection != null && !collection.isEmpty()) {
                builderA.clearSelectedRoutes();
                builderA.clearSelectableRoutes();
                builderA.clearDeselectableRoutes();
                builderA.clearTransferableRoutes();
                boolean z = false;
                for (androidx.mediarouter.media.d.b.C0167d c0167d : collection) {
                    String id = c0167d.getRouteDescriptor().getId();
                    int i = c0167d.b;
                    if (i == 2 || i == 3) {
                        builderA.addSelectedRoute(id);
                        z = true;
                    }
                    if (c0167d.isGroupable()) {
                        builderA.addSelectableRoute(id);
                    }
                    if (c0167d.isUnselectable()) {
                        builderA.addDeselectableRoute(id);
                    }
                    if (c0167d.isTransferable()) {
                        builderA.addTransferableRoute(id);
                    }
                }
                if (z) {
                    this.h = builderA.build();
                }
            }
            if ((this.d & 5) == 5 && cVar != null) {
                updateMemberRouteControllers(cVar.getId(), routingSessionInfo, this.h);
            }
            if (this.f) {
                b.this.notifySessionUpdated(this.h);
            } else {
                notifySessionCreated();
            }
        }

        public d(androidx.mediarouter.media.d.b bVar, long j, int i, MediaRouteProviderService.b.a aVar) {
            this.a = new t60();
            this.f = false;
            this.b = bVar;
            this.c = j;
            this.d = i;
            this.e = new WeakReference<>(aVar);
        }
    }

    public b(MediaRouteProviderService.b bVar) {
        this.b = bVar;
    }

    private String assignSessionId(d dVar) {
        String string;
        synchronized (this.a) {
            do {
                string = UUID.randomUUID().toString();
            } while (this.c.containsKey(string));
            dVar.i = string;
            this.c.put(string, dVar);
        }
        return string;
    }

    private androidx.mediarouter.media.d.e findControllerByRouteId(String str) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.a) {
            arrayList.addAll(this.c.values());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            androidx.mediarouter.media.d.e eVarA = ((d) it.next()).a(str);
            if (eVarA != null) {
                return eVarA;
            }
        }
        return null;
    }

    private androidx.mediarouter.media.d.b findControllerBySessionId(String str) {
        androidx.mediarouter.media.d.b bVarB;
        synchronized (this.a) {
            d dVar = this.c.get(str);
            bVarB = dVar == null ? null : dVar.b();
        }
        return bVarB;
    }

    private d findSessionRecordByController(androidx.mediarouter.media.d.b bVar) {
        synchronized (this.a) {
            try {
                Iterator<Map.Entry<String, d>> it = this.c.entrySet().iterator();
                while (it.hasNext()) {
                    d value = it.next().getValue();
                    if (value.b() == bVar) {
                        return value;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private androidx.mediarouter.media.c getRouteDescriptor(String str, String str2) {
        if (e() == null || this.e == null) {
            Log.w(f, str2 + ": no provider info");
            return null;
        }
        for (androidx.mediarouter.media.c cVar : this.e.getRoutes()) {
            if (TextUtils.equals(cVar.getId(), str)) {
                return cVar;
            }
        }
        Log.w(f, str2 + ": Couldn't find a route : " + str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ androidx.mediarouter.media.c lambda$setProviderDescriptor$1(androidx.mediarouter.media.c cVar) {
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ androidx.mediarouter.media.c lambda$setProviderDescriptor$2(androidx.mediarouter.media.c cVar, androidx.mediarouter.media.c cVar2) {
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$updateStaticSessions$3(d dVar) {
        return (dVar.getFlags() & 4) == 0;
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public androidx.mediarouter.media.d e() {
        MediaRouteProviderService service = this.b.getService();
        if (service == null) {
            return null;
        }
        return service.getMediaRouteProvider();
    }

    public void f(MediaRouteProviderService.b.a aVar, androidx.mediarouter.media.d.e eVar, int i, String str, String str2) {
        int i2;
        androidx.mediarouter.media.d.b c0165b;
        androidx.mediarouter.media.c routeDescriptor = getRouteDescriptor(str2, "notifyRouteControllerAdded");
        if (routeDescriptor == null) {
            return;
        }
        if (eVar instanceof androidx.mediarouter.media.d.b) {
            c0165b = (androidx.mediarouter.media.d.b) eVar;
            i2 = 6;
        } else {
            i2 = !routeDescriptor.getGroupMemberIds().isEmpty() ? 2 : 0;
            c0165b = new C0165b(str2, eVar);
        }
        d dVar = new d(c0165b, 0L, i2, aVar);
        dVar.j = str2;
        String strAssignSessionId = assignSessionId(dVar);
        this.d.put(i, strAssignSessionId);
        dVar.c(u5a.a(strAssignSessionId, str).addSelectedRoute(str2).setName(routeDescriptor.getName()).setVolumeHandling(routeDescriptor.getVolumeHandling()).setVolume(routeDescriptor.getVolume()).setVolumeMax(routeDescriptor.getVolumeMax()).build());
    }

    public void g(int i) {
        d dVarRemove;
        String str = this.d.get(i);
        if (str == null) {
            return;
        }
        this.d.remove(i);
        synchronized (this.a) {
            dVarRemove = this.c.remove(str);
        }
        if (dVarRemove != null) {
            dVarRemove.release(false);
        }
    }

    public void h(Messenger messenger, int i, String str, Intent intent) {
        if (getSessionInfo(str) == null) {
            Log.w(f, "onCustomCommand: Couldn't find a session");
            return;
        }
        androidx.mediarouter.media.d.b bVarFindControllerBySessionId = findControllerBySessionId(str);
        if (bVarFindControllerBySessionId != null) {
            bVarFindControllerBySessionId.onControlRequest(intent, new a(str, intent, messenger, i));
        } else {
            Log.w(f, "onControlRequest: Couldn't find a controller");
            notifyRequestFailed(i, 3);
        }
    }

    public void i(@kya String str, int i) {
        androidx.mediarouter.media.d.e eVarFindControllerByRouteId = findControllerByRouteId(str);
        if (eVarFindControllerByRouteId != null) {
            eVarFindControllerByRouteId.onSetVolume(i);
            return;
        }
        Log.w(f, "setRouteVolume: Couldn't find a controller for routeId=" + str);
    }

    public void j(@kya String str, int i) {
        androidx.mediarouter.media.d.e eVarFindControllerByRouteId = findControllerByRouteId(str);
        if (eVarFindControllerByRouteId != null) {
            eVarFindControllerByRouteId.onUpdateVolume(i);
            return;
        }
        Log.w(f, "updateRouteVolume: Couldn't find a controller for routeId=" + str);
    }

    public void k(Map<String, androidx.mediarouter.media.c> map) {
        List<d> list;
        synchronized (this.a) {
            list = (List) this.c.values().stream().filter(new Predicate() { // from class: e6a
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return b.lambda$updateStaticSessions$3((b.d) obj);
                }
            }).collect(Collectors.toList());
        }
        for (d dVar : list) {
            C0165b c0165b = (C0165b) dVar.b();
            if (map.containsKey(c0165b.getRouteId())) {
                dVar.updateSessionInfo(map.get(c0165b.getRouteId()), null);
            }
        }
    }

    public void onCreateSession(long j, @kya String str, @kya String str2, @l1b Bundle bundle) {
        int i;
        androidx.mediarouter.media.d.b c0165b;
        androidx.mediarouter.media.d dVarE = e();
        androidx.mediarouter.media.c routeDescriptor = getRouteDescriptor(str2, "onCreateSession");
        if (routeDescriptor == null) {
            notifyRequestFailed(j, 3);
            return;
        }
        if (this.e.supportsDynamicGroupRoute()) {
            c0165b = dVarE.onCreateDynamicGroupRouteController(str2);
            if (c0165b == null) {
                Log.w(f, "onCreateSession: Couldn't create a dynamic controller");
                notifyRequestFailed(j, 1);
                return;
            }
            i = 7;
        } else {
            androidx.mediarouter.media.d.e eVarOnCreateRouteController = dVarE.onCreateRouteController(str2);
            if (eVarOnCreateRouteController == null) {
                Log.w(f, "onCreateSession: Couldn't create a controller");
                notifyRequestFailed(j, 1);
                return;
            } else {
                i = routeDescriptor.getGroupMemberIds().isEmpty() ? 1 : 3;
                c0165b = new C0165b(str2, eVarOnCreateRouteController);
            }
        }
        c0165b.onSelect();
        d dVar = new d(this, c0165b, j, i);
        RoutingSessionInfo.Builder volumeMax = u5a.a(assignSessionId(dVar), str).setName(routeDescriptor.getName()).setVolumeHandling(routeDescriptor.getVolumeHandling()).setVolume(routeDescriptor.getVolume()).setVolumeMax(routeDescriptor.getVolumeMax());
        if (routeDescriptor.getGroupMemberIds().isEmpty()) {
            volumeMax.addSelectedRoute(str2);
        } else {
            Iterator<String> it = routeDescriptor.getGroupMemberIds().iterator();
            while (it.hasNext()) {
                volumeMax.addSelectedRoute(it.next());
            }
        }
        RoutingSessionInfo routingSessionInfoBuild = volumeMax.build();
        dVar.c(routingSessionInfoBuild);
        if ((i & 6) == 2) {
            dVar.updateMemberRouteControllers(str2, null, routingSessionInfoBuild);
        }
        this.b.g(c0165b);
    }

    public void onDeselectRoute(long j, @kya String str, @kya String str2) {
        if (getSessionInfo(str) == null) {
            Log.w(f, "onDeselectRoute: Couldn't find a session");
            notifyRequestFailed(j, 4);
        } else {
            if (getRouteDescriptor(str2, "onDeselectRoute") == null) {
                notifyRequestFailed(j, 3);
                return;
            }
            androidx.mediarouter.media.d.b bVarFindControllerBySessionId = findControllerBySessionId(str);
            if (bVarFindControllerBySessionId != null) {
                bVarFindControllerBySessionId.onRemoveMemberRoute(str2);
            } else {
                Log.w(f, "onDeselectRoute: Couldn't find a controller");
                notifyRequestFailed(j, 3);
            }
        }
    }

    public void onDiscoveryPreferenceChanged(@kya RouteDiscoveryPreference routeDiscoveryPreference) {
        this.b.d(new d7a(new f.a().addControlCategories((Collection) routeDiscoveryPreference.getPreferredFeatures().stream().map(new Function() { // from class: f6a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return h.c((String) obj);
            }
        }).collect(Collectors.toList())).build(), routeDiscoveryPreference.shouldPerformActiveScan()));
    }

    public void onReleaseSession(long j, @kya String str) {
        d dVarRemove;
        if (getSessionInfo(str) == null) {
            return;
        }
        synchronized (this.a) {
            dVarRemove = this.c.remove(str);
        }
        if (dVarRemove != null) {
            dVarRemove.release(true);
        } else {
            Log.w(f, "onReleaseSession: Couldn't find a session");
            notifyRequestFailed(j, 4);
        }
    }

    public void onSelectRoute(long j, @kya String str, @kya String str2) {
        if (getSessionInfo(str) == null) {
            Log.w(f, "onSelectRoute: Couldn't find a session");
            notifyRequestFailed(j, 4);
        } else {
            if (getRouteDescriptor(str2, "onSelectRoute") == null) {
                notifyRequestFailed(j, 3);
                return;
            }
            androidx.mediarouter.media.d.b bVarFindControllerBySessionId = findControllerBySessionId(str);
            if (bVarFindControllerBySessionId != null) {
                bVarFindControllerBySessionId.onAddMemberRoute(str2);
            } else {
                Log.w(f, "onSelectRoute: Couldn't find a controller");
                notifyRequestFailed(j, 3);
            }
        }
    }

    public void onSetRouteVolume(long j, @kya String str, int i) {
        androidx.mediarouter.media.d.e eVarFindControllerByRouteId = findControllerByRouteId(str);
        if (eVarFindControllerByRouteId != null) {
            eVarFindControllerByRouteId.onSetVolume(i);
            return;
        }
        Log.w(f, "onSetRouteVolume: Couldn't find a controller for routeId=" + str);
        notifyRequestFailed(j, 3);
    }

    public void onSetSessionVolume(long j, @kya String str, int i) {
        if (getSessionInfo(str) == null) {
            Log.w(f, "onSetSessionVolume: Couldn't find a session");
            notifyRequestFailed(j, 4);
            return;
        }
        androidx.mediarouter.media.d.b bVarFindControllerBySessionId = findControllerBySessionId(str);
        if (bVarFindControllerBySessionId != null) {
            bVarFindControllerBySessionId.onSetVolume(i);
        } else {
            Log.w(f, "onSetSessionVolume: Couldn't find a controller");
            notifyRequestFailed(j, 3);
        }
    }

    public void onTransferToRoute(long j, @kya String str, @kya String str2) {
        if (getSessionInfo(str) == null) {
            Log.w(f, "onTransferToRoute: Couldn't find a session");
            notifyRequestFailed(j, 4);
        } else {
            if (getRouteDescriptor(str2, "onTransferToRoute") == null) {
                notifyRequestFailed(j, 3);
                return;
            }
            androidx.mediarouter.media.d.b bVarFindControllerBySessionId = findControllerBySessionId(str);
            if (bVarFindControllerBySessionId != null) {
                bVarFindControllerBySessionId.onUpdateMemberRoutes(Collections.singletonList(str2));
            } else {
                Log.w(f, "onTransferToRoute: Couldn't find a controller");
                notifyRequestFailed(j, 3);
            }
        }
    }

    public void setDynamicRouteDescriptor(androidx.mediarouter.media.d.b bVar, androidx.mediarouter.media.c cVar, Collection<androidx.mediarouter.media.d.b.C0167d> collection) {
        d dVarFindSessionRecordByController = findSessionRecordByController(bVar);
        if (dVarFindSessionRecordByController == null) {
            Log.w(f, "setDynamicRouteDescriptor: Ignoring unknown controller");
        } else {
            dVarFindSessionRecordByController.updateSessionInfo(cVar, collection);
        }
    }

    public void setProviderDescriptor(@l1b e eVar) {
        this.e = eVar;
        Map<String, androidx.mediarouter.media.c> map = (Map) (eVar == null ? Collections.emptyList() : eVar.getRoutes()).stream().filter(new l5a()).collect(Collectors.toMap(new Function() { // from class: g6a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((c) obj).getId();
            }
        }, new Function() { // from class: h6a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return b.lambda$setProviderDescriptor$1((c) obj);
            }
        }, new BinaryOperator() { // from class: i6a
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return b.lambda$setProviderDescriptor$2((c) obj, (c) obj2);
            }
        }));
        k(map);
        notifyRoutes((Collection) map.values().stream().map(new Function() { // from class: j6a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return h.toFwkMediaRoute2Info((c) obj);
            }
        }).filter(new k6a()).collect(Collectors.toList()));
    }
}
