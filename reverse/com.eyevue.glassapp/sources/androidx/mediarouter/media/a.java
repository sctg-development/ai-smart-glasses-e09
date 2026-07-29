package androidx.mediarouter.media;

import android.content.Context;
import android.content.Intent;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
import android.media.MediaRouter2$RouteCallback;
import android.media.MediaRouter2$TransferCallback;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.util.SparseArray;
import androidx.mediarouter.R;
import androidx.mediarouter.media.a;
import androidx.mediarouter.media.h;
import defpackage.cu3;
import defpackage.d7a;
import defpackage.f7a;
import defpackage.ip2;
import defpackage.kya;
import defpackage.l1b;
import defpackage.l5a;
import defpackage.r0a;
import defpackage.smd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes3.dex */
@smd(30)
public class a extends androidx.mediarouter.media.d {
    public static final String j1 = "MR2Provider";
    public static final boolean k1 = Log.isLoggable(j1, 3);
    public final MediaRouter2 L;
    public final AbstractC0163a M;
    public final Map<MediaRouter2.RoutingController, c> N;
    public final MediaRouter2$RouteCallback Q;
    public final MediaRouter2$TransferCallback X;
    public final MediaRouter2$ControllerCallback Y;
    public final Handler Z;
    public final Executor g1;
    public List<MediaRoute2Info> h1;
    public Map<String, String> i1;

    /* JADX INFO: renamed from: androidx.mediarouter.media.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0163a {
        public abstract void onReleaseController(@kya androidx.mediarouter.media.d.e eVar);

        public abstract void onSelectFallbackRoute(int i);

        public abstract void onSelectRoute(@kya String str, int i);
    }

    public class b extends MediaRouter2$ControllerCallback {
        public b() {
        }

        public void onControllerUpdated(@kya MediaRouter2.RoutingController routingController) {
            a.this.i(routingController);
        }
    }

    public class c extends androidx.mediarouter.media.d.b {
        public static final long p = 1000;
        public final String f;
        public final MediaRouter2.RoutingController g;

        @l1b
        public final Messenger h;

        @l1b
        public final Messenger i;
        public final Handler k;
        public final SparseArray<g.d> j = new SparseArray<>();
        public AtomicInteger l = new AtomicInteger(1);
        public final Runnable m = new Runnable() { // from class: r5a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$0();
            }
        };
        public int n = -1;

        /* JADX INFO: renamed from: androidx.mediarouter.media.a$c$a, reason: collision with other inner class name */
        public class HandlerC0164a extends Handler {
            public HandlerC0164a() {
                super(Looper.getMainLooper());
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                int i2 = message.arg1;
                Object obj = message.obj;
                Bundle bundlePeekData = message.peekData();
                g.d dVar = c.this.j.get(i2);
                if (dVar == null) {
                    Log.w(a.j1, "Pending callback not found for control request.");
                    return;
                }
                c.this.j.remove(i2);
                if (i == 3) {
                    dVar.onResult((Bundle) obj);
                } else {
                    if (i != 4) {
                        return;
                    }
                    dVar.onError(bundlePeekData == null ? null : bundlePeekData.getString("error"), (Bundle) obj);
                }
            }
        }

        public c(@kya MediaRouter2.RoutingController routingController, String str) {
            this.g = routingController;
            this.f = str;
            Messenger messengerE = a.e(routingController);
            this.h = messengerE;
            this.i = messengerE == null ? null : new Messenger(new HandlerC0164a());
            this.k = new Handler(Looper.getMainLooper());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0() {
            this.n = -1;
        }

        private void scheduleClearOptimisticVolume() {
            this.k.removeCallbacks(this.m);
            this.k.postDelayed(this.m, 1000L);
        }

        public void c(@kya String str, int i) {
            int andIncrement = this.l.getAndIncrement();
            Message messageObtain = Message.obtain();
            messageObtain.what = 7;
            messageObtain.arg1 = andIncrement;
            Bundle bundle = new Bundle();
            bundle.putInt("volume", i);
            bundle.putString(f7a.p, str);
            messageObtain.setData(bundle);
            messageObtain.replyTo = this.i;
            try {
                this.h.send(messageObtain);
            } catch (DeadObjectException unused) {
            } catch (RemoteException e) {
                Log.e(a.j1, "Could not send control request to service.", e);
            }
        }

        public void d(@kya String str, int i) {
            int andIncrement = this.l.getAndIncrement();
            Message messageObtain = Message.obtain();
            messageObtain.what = 8;
            messageObtain.arg1 = andIncrement;
            Bundle bundle = new Bundle();
            bundle.putInt("volume", i);
            bundle.putString(f7a.p, str);
            messageObtain.setData(bundle);
            messageObtain.replyTo = this.i;
            try {
                this.h.send(messageObtain);
            } catch (DeadObjectException unused) {
            } catch (RemoteException e) {
                Log.e(a.j1, "Could not send control request to service.", e);
            }
        }

        @Override // androidx.mediarouter.media.d.b
        public void onAddMemberRoute(@kya String str) {
            if (str == null || str.isEmpty()) {
                Log.w(a.j1, "onAddMemberRoute: Ignoring null or empty routeId.");
                return;
            }
            MediaRoute2Info mediaRoute2InfoF = a.this.f(str);
            if (mediaRoute2InfoF != null) {
                this.g.selectRoute(mediaRoute2InfoF);
                return;
            }
            Log.w(a.j1, "onAddMemberRoute: Specified route not found. routeId=" + str);
        }

        @Override // androidx.mediarouter.media.d.e
        public boolean onControlRequest(Intent intent, @l1b g.d dVar) {
            MediaRouter2.RoutingController routingController = this.g;
            if (routingController != null && !routingController.isReleased() && this.h != null) {
                int andIncrement = this.l.getAndIncrement();
                Message messageObtain = Message.obtain();
                messageObtain.what = 9;
                messageObtain.arg1 = andIncrement;
                messageObtain.obj = intent;
                messageObtain.replyTo = this.i;
                try {
                    this.h.send(messageObtain);
                    if (dVar == null) {
                        return true;
                    }
                    this.j.put(andIncrement, dVar);
                    return true;
                } catch (DeadObjectException unused) {
                } catch (RemoteException e) {
                    Log.e(a.j1, "Could not send control request to service.", e);
                }
            }
            return false;
        }

        @Override // androidx.mediarouter.media.d.e
        public void onRelease() {
            this.g.release();
        }

        @Override // androidx.mediarouter.media.d.b
        public void onRemoveMemberRoute(String str) {
            if (str == null || str.isEmpty()) {
                Log.w(a.j1, "onRemoveMemberRoute: Ignoring null or empty routeId.");
                return;
            }
            MediaRoute2Info mediaRoute2InfoF = a.this.f(str);
            if (mediaRoute2InfoF != null) {
                this.g.deselectRoute(mediaRoute2InfoF);
                return;
            }
            Log.w(a.j1, "onRemoveMemberRoute: Specified route not found. routeId=" + str);
        }

        @Override // androidx.mediarouter.media.d.e
        public void onSetVolume(int i) {
            MediaRouter2.RoutingController routingController = this.g;
            if (routingController == null) {
                return;
            }
            routingController.setVolume(i);
            this.n = i;
            scheduleClearOptimisticVolume();
        }

        @Override // androidx.mediarouter.media.d.b
        public void onUpdateMemberRoutes(@l1b List<String> list) {
            if (list == null || list.isEmpty()) {
                Log.w(a.j1, "onUpdateMemberRoutes: Ignoring null or empty routeIds.");
                return;
            }
            String str = list.get(0);
            MediaRoute2Info mediaRoute2InfoF = a.this.f(str);
            if (mediaRoute2InfoF != null) {
                a.this.L.transferTo(mediaRoute2InfoF);
                return;
            }
            Log.w(a.j1, "onUpdateMemberRoutes: Specified route not found. routeId=" + str);
        }

        @Override // androidx.mediarouter.media.d.e
        public void onUpdateVolume(int i) {
            MediaRouter2.RoutingController routingController = this.g;
            if (routingController == null) {
                return;
            }
            int volume = this.n;
            if (volume < 0) {
                volume = routingController.getVolume();
            }
            int iMax = Math.max(0, Math.min(volume + i, this.g.getVolumeMax()));
            this.n = iMax;
            this.g.setVolume(iMax);
            scheduleClearOptimisticVolume();
        }
    }

    public class d extends androidx.mediarouter.media.d.e {
        public final String a;
        public final c b;

        public d(@l1b String str, c cVar) {
            this.a = str;
            this.b = cVar;
        }

        @Override // androidx.mediarouter.media.d.e
        public void onSetVolume(int i) {
            c cVar;
            String str = this.a;
            if (str == null || (cVar = this.b) == null) {
                return;
            }
            cVar.c(str, i);
        }

        @Override // androidx.mediarouter.media.d.e
        public void onUpdateVolume(int i) {
            c cVar;
            String str = this.a;
            if (str == null || (cVar = this.b) == null) {
                return;
            }
            cVar.d(str, i);
        }
    }

    public class e extends MediaRouter2$RouteCallback {
        public e() {
        }

        public void onRoutesAdded(@kya List<MediaRoute2Info> list) {
            a.this.h();
        }

        public void onRoutesChanged(@kya List<MediaRoute2Info> list) {
            a.this.h();
        }

        public void onRoutesRemoved(@kya List<MediaRoute2Info> list) {
            a.this.h();
        }
    }

    public class f extends MediaRouter2$TransferCallback {
        public f() {
        }

        public void onStop(@kya MediaRouter2.RoutingController routingController) {
            c cVarRemove = a.this.N.remove(routingController);
            if (cVarRemove != null) {
                a.this.M.onReleaseController(cVarRemove);
                return;
            }
            Log.w(a.j1, "onStop: No matching routeController found. routingController=" + routingController);
        }

        public void onTransfer(@kya MediaRouter2.RoutingController routingController, @kya MediaRouter2.RoutingController routingController2) {
            a.this.N.remove(routingController);
            if (routingController2 == a.this.L.getSystemController()) {
                a.this.M.onSelectFallbackRoute(3);
                return;
            }
            List selectedRoutes = routingController2.getSelectedRoutes();
            if (selectedRoutes.isEmpty()) {
                Log.w(a.j1, "Selected routes are empty. This shouldn't happen.");
                return;
            }
            String id = cu3.a(selectedRoutes.get(0)).getId();
            a.this.N.put(routingController2, a.this.new c(routingController2, id));
            a.this.M.onSelectRoute(id, 3);
            a.this.i(routingController2);
        }

        public void onTransferFailure(@kya MediaRoute2Info mediaRoute2Info) {
            Log.w(a.j1, "Transfer failed. requestedRoute=" + mediaRoute2Info);
        }
    }

    public a(@kya Context context, @kya AbstractC0163a abstractC0163a) {
        super(context);
        this.N = new ArrayMap();
        this.Q = new e();
        this.X = new f();
        this.Y = new b();
        this.h1 = new ArrayList();
        this.i1 = new ArrayMap();
        this.L = MediaRouter2.getInstance(context);
        this.M = abstractC0163a;
        Handler handler = new Handler(Looper.getMainLooper());
        this.Z = handler;
        Objects.requireNonNull(handler);
        this.g1 = new ip2(handler);
    }

    @l1b
    public static Messenger e(@l1b MediaRouter2.RoutingController routingController) {
        Bundle controlHints;
        if (routingController == null || (controlHints = routingController.getControlHints()) == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable(h.h);
    }

    @l1b
    public static String g(@l1b androidx.mediarouter.media.d.e eVar) {
        MediaRouter2.RoutingController routingController;
        if ((eVar instanceof c) && (routingController = ((c) eVar).g) != null) {
            return routingController.getId();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$refreshRoutes$0(MediaRoute2Info mediaRoute2Info) {
        return !mediaRoute2Info.isSystemRoute();
    }

    private d7a updateDiscoveryRequest(@l1b d7a d7aVar, boolean z) {
        if (d7aVar == null) {
            d7aVar = new d7a(androidx.mediarouter.media.f.d, false);
        }
        List<String> controlCategories = d7aVar.getSelector().getControlCategories();
        if (!z) {
            controlCategories.remove(r0a.a);
        } else if (!controlCategories.contains(r0a.a)) {
            controlCategories.add(r0a.a);
        }
        return new d7a(new androidx.mediarouter.media.f.a().addControlCategories(controlCategories).build(), d7aVar.isActiveScan());
    }

    @l1b
    public MediaRoute2Info f(@l1b String str) {
        if (str == null) {
            return null;
        }
        Iterator<MediaRoute2Info> it = this.h1.iterator();
        while (it.hasNext()) {
            MediaRoute2Info mediaRoute2InfoA = cu3.a(it.next());
            if (TextUtils.equals(mediaRoute2InfoA.getId(), str)) {
                return mediaRoute2InfoA;
            }
        }
        return null;
    }

    public void h() {
        List<MediaRoute2Info> list = (List) this.L.getRoutes().stream().distinct().filter(new Predicate() { // from class: j5a
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return a.lambda$refreshRoutes$0((MediaRoute2Info) obj);
            }
        }).collect(Collectors.toList());
        if (list.equals(this.h1)) {
            return;
        }
        this.h1 = list;
        this.i1.clear();
        Iterator<MediaRoute2Info> it = this.h1.iterator();
        while (it.hasNext()) {
            MediaRoute2Info mediaRoute2InfoA = cu3.a(it.next());
            Bundle extras = mediaRoute2InfoA.getExtras();
            if (extras == null || extras.getString(h.g) == null) {
                Log.w(j1, "Cannot find the original route Id. route=" + mediaRoute2InfoA);
            } else {
                this.i1.put(mediaRoute2InfoA.getId(), extras.getString(h.g));
            }
        }
        setDescriptor(new androidx.mediarouter.media.e.a().setSupportsDynamicGroupRoute(true).addRoutes((List) this.h1.stream().map(new Function() { // from class: k5a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return h.toMediaRouteDescriptor((MediaRoute2Info) obj);
            }
        }).filter(new l5a()).collect(Collectors.toList())).build());
    }

    public void i(MediaRouter2.RoutingController routingController) {
        c cVar = this.N.get(routingController);
        if (cVar == null) {
            Log.w(j1, "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<String> listB = h.b(routingController.getSelectedRoutes());
        androidx.mediarouter.media.c mediaRouteDescriptor = h.toMediaRouteDescriptor(cu3.a(routingController.getSelectedRoutes().get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = getContext().getString(R.string.mr_dialog_default_group_name);
        androidx.mediarouter.media.c cVarFromBundle = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString(h.i);
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle(h.j);
                if (bundle != null) {
                    cVarFromBundle = androidx.mediarouter.media.c.fromBundle(bundle);
                }
            } catch (Exception e2) {
                Log.w(j1, "Exception while unparceling control hints.", e2);
            }
        }
        if (cVarFromBundle == null) {
            cVarFromBundle = new androidx.mediarouter.media.c.a(routingController.getId(), string).setConnectionState(2).setPlaybackType(1).setVolume(routingController.getVolume()).setVolumeMax(routingController.getVolumeMax()).setVolumeHandling(routingController.getVolumeHandling()).addControlFilters(mediaRouteDescriptor.getControlFilters()).addGroupMemberIds(listB).build();
        }
        List<String> listB2 = h.b(routingController.getSelectableRoutes());
        List<String> listB3 = h.b(routingController.getDeselectableRoutes());
        androidx.mediarouter.media.e descriptor = getDescriptor();
        if (descriptor == null) {
            Log.w(j1, "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<androidx.mediarouter.media.c> routes = descriptor.getRoutes();
        if (!routes.isEmpty()) {
            for (androidx.mediarouter.media.c cVar2 : routes) {
                String id = cVar2.getId();
                arrayList.add(new androidx.mediarouter.media.d.b.C0167d.a(cVar2).setSelectionState(listB.contains(id) ? 3 : 1).setIsGroupable(listB2.contains(id)).setIsUnselectable(listB3.contains(id)).setIsTransferable(true).build());
            }
        }
        cVar.notifyDynamicRoutesChanged(cVarFromBundle, arrayList);
    }

    @Override // androidx.mediarouter.media.d
    @l1b
    public androidx.mediarouter.media.d.b onCreateDynamicGroupRouteController(@kya String str) {
        Iterator<Map.Entry<MediaRouter2.RoutingController, c>> it = this.N.entrySet().iterator();
        while (it.hasNext()) {
            c value = it.next().getValue();
            if (TextUtils.equals(str, value.f)) {
                return value;
            }
        }
        return null;
    }

    @Override // androidx.mediarouter.media.d
    @l1b
    public androidx.mediarouter.media.d.e onCreateRouteController(@kya String str) {
        return new d(this.i1.get(str), null);
    }

    @Override // androidx.mediarouter.media.d
    public void onDiscoveryRequestChanged(@l1b d7a d7aVar) {
        if (g.b() <= 0) {
            this.L.unregisterRouteCallback(this.Q);
            this.L.unregisterTransferCallback(this.X);
            this.L.unregisterControllerCallback(this.Y);
        } else {
            this.L.registerRouteCallback(this.g1, this.Q, h.e(updateDiscoveryRequest(d7aVar, g.d())));
            this.L.registerTransferCallback(this.g1, this.X);
            this.L.registerControllerCallback(this.g1, this.Y);
        }
    }

    public void transferTo(@kya String str) {
        MediaRoute2Info mediaRoute2InfoF = f(str);
        if (mediaRoute2InfoF != null) {
            this.L.transferTo(mediaRoute2InfoF);
            return;
        }
        Log.w(j1, "transferTo: Specified route not found. routeId=" + str);
    }

    @Override // androidx.mediarouter.media.d
    @l1b
    public androidx.mediarouter.media.d.e onCreateRouteController(@kya String str, @kya String str2) {
        String str3 = this.i1.get(str);
        for (c cVar : this.N.values()) {
            if (TextUtils.equals(str2, cVar.g.getId())) {
                return new d(str3, cVar);
            }
        }
        Log.w(j1, "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new d(str3, null);
    }
}
