package androidx.mediarouter.media;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import androidx.core.app.ActivityManagerCompat;
import defpackage.awb;
import defpackage.be9;
import defpackage.d7a;
import defpackage.fpd;
import defpackage.g2;
import defpackage.gx2;
import defpackage.i8a;
import defpackage.j9h;
import defpackage.kya;
import defpackage.l1b;
import defpackage.lx8;
import defpackage.m84;
import defpackage.nrf;
import defpackage.onh;
import defpackage.ou6;
import defpackage.r0a;
import defpackage.svg;
import defpackage.t60;
import defpackage.w3b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final String c = "MediaRouter";
    public static final boolean d = Log.isLoggable(c, 3);
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 3;
    public static e i = null;
    public static final int j = 1;
    public static final int k = 2;
    public static final int l = 4;
    public static final int m = 8;
    public static final int n = 1;
    public static final int o = 2;
    public final Context a;
    public final ArrayList<c> b = new ArrayList<>();

    public static abstract class b {
        public void onProviderAdded(g gVar, h hVar) {
        }

        public void onProviderChanged(g gVar, h hVar) {
        }

        public void onProviderRemoved(g gVar, h hVar) {
        }

        public void onRouteAdded(g gVar, i iVar) {
        }

        public void onRouteChanged(g gVar, i iVar) {
        }

        public void onRoutePresentationDisplayChanged(g gVar, i iVar) {
        }

        public void onRouteRemoved(g gVar, i iVar) {
        }

        @Deprecated
        public void onRouteSelected(g gVar, i iVar) {
        }

        @Deprecated
        public void onRouteUnselected(g gVar, i iVar) {
        }

        public void onRouteVolumeChanged(g gVar, i iVar) {
        }

        public void onRouteSelected(@kya g gVar, @kya i iVar, int i) {
            onRouteSelected(gVar, iVar);
        }

        public void onRouteUnselected(g gVar, i iVar, int i) {
            onRouteUnselected(gVar, iVar);
        }

        public void onRouteSelected(@kya g gVar, @kya i iVar, int i, @kya i iVar2) {
            onRouteSelected(gVar, iVar, i);
        }
    }

    public static final class c {
        public final g a;
        public final b b;
        public androidx.mediarouter.media.f c = androidx.mediarouter.media.f.d;
        public int d;

        public c(g gVar, b bVar) {
            this.a = gVar;
            this.b = bVar;
        }

        public boolean filterRouteEvent(i iVar, int i, i iVar2, int i2) {
            if ((this.d & 2) != 0 || iVar.matchesSelector(this.c)) {
                return true;
            }
            if (g.d() && iVar.isDefaultOrBluetooth() && i == 262 && i2 == 3 && iVar2 != null) {
                return !iVar2.isDefaultOrBluetooth();
            }
            return false;
        }
    }

    public static abstract class d {
        @nrf({"UnknownNullness"})
        public void onError(String str, Bundle bundle) {
        }

        public void onResult(Bundle bundle) {
        }
    }

    public static final class e implements q.f, n.c {
        public f A;
        public androidx.mediarouter.media.d.e B;
        public i C;
        public d D;
        public MediaSessionCompat E;
        public MediaSessionCompat F;
        public final Context a;
        public final boolean b;
        public final androidx.mediarouter.media.a c;
        public final m84 l;
        public final q m;
        public final boolean n;
        public i8a o;
        public n p;
        public i q;
        public i r;
        public i s;
        public androidx.mediarouter.media.d.e t;
        public i u;
        public androidx.mediarouter.media.d.e v;
        public d7a x;
        public d7a y;
        public int z;
        public final ArrayList<WeakReference<g>> d = new ArrayList<>();
        public final ArrayList<i> e = new ArrayList<>();
        public final Map<awb<String, String>, String> f = new HashMap();
        public final ArrayList<h> g = new ArrayList<>();
        public final ArrayList<C0172g> h = new ArrayList<>();
        public final o.c i = new o.c();
        public final f j = new f();
        public final c k = new c();
        public final Map<String, androidx.mediarouter.media.d.e> w = new HashMap();
        public MediaSessionCompat.OnActiveChangeListener G = new a();
        public androidx.mediarouter.media.d.b.e H = new b();

        public class a implements MediaSessionCompat.OnActiveChangeListener {
            public a() {
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.OnActiveChangeListener
            public void onActiveChanged() {
                MediaSessionCompat mediaSessionCompat = e.this.E;
                if (mediaSessionCompat != null) {
                    if (mediaSessionCompat.isActive()) {
                        e eVar = e.this;
                        eVar.addRemoteControlClient(eVar.E.getRemoteControlClient());
                    } else {
                        e eVar2 = e.this;
                        eVar2.removeRemoteControlClient(eVar2.E.getRemoteControlClient());
                    }
                }
            }
        }

        public class b implements androidx.mediarouter.media.d.b.e {
            public b() {
            }

            @Override // androidx.mediarouter.media.d.b.e
            public void onRoutesChanged(@kya androidx.mediarouter.media.d.b bVar, @l1b androidx.mediarouter.media.c cVar, @kya Collection<androidx.mediarouter.media.d.b.C0167d> collection) {
                e eVar = e.this;
                if (bVar != eVar.v || cVar == null) {
                    if (bVar == eVar.t) {
                        if (cVar != null) {
                            eVar.x(eVar.s, cVar);
                        }
                        e.this.s.f(collection);
                        return;
                    }
                    return;
                }
                h provider = eVar.u.getProvider();
                String id = cVar.getId();
                i iVar = new i(provider, id, e.this.c(provider, id));
                iVar.d(cVar);
                e eVar2 = e.this;
                eVar2.p(eVar2.u, iVar, collection);
            }
        }

        public final class c extends Handler {
            public static final int d = 65280;
            public static final int e = 256;
            public static final int f = 512;
            public static final int g = 257;
            public static final int h = 258;
            public static final int i = 259;
            public static final int j = 260;
            public static final int k = 261;
            public static final int l = 262;
            public static final int m = 263;
            public static final int n = 264;
            public static final int o = 513;
            public static final int p = 514;
            public static final int q = 515;
            public final ArrayList<c> a = new ArrayList<>();
            public final List<i> b = new ArrayList();

            public c() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            private void invokeCallback(c cVar, int i2, Object obj, int i3) {
                g gVar = cVar.a;
                b bVar = cVar.b;
                int i4 = 65280 & i2;
                if (i4 != 256) {
                    if (i4 != 512) {
                        return;
                    }
                    h hVar = (h) obj;
                    switch (i2) {
                        case 513:
                            bVar.onProviderAdded(gVar, hVar);
                            break;
                        case 514:
                            bVar.onProviderRemoved(gVar, hVar);
                            break;
                        case 515:
                            bVar.onProviderChanged(gVar, hVar);
                            break;
                    }
                }
                i iVar = (i2 == 264 || i2 == 262) ? (i) ((awb) obj).b : (i) obj;
                i iVar2 = (i2 == 264 || i2 == 262) ? (i) ((awb) obj).a : null;
                if (iVar == null || !cVar.filterRouteEvent(iVar, i2, iVar2, i3)) {
                    return;
                }
                switch (i2) {
                    case 257:
                        bVar.onRouteAdded(gVar, iVar);
                        break;
                    case 258:
                        bVar.onRouteRemoved(gVar, iVar);
                        break;
                    case 259:
                        bVar.onRouteChanged(gVar, iVar);
                        break;
                    case 260:
                        bVar.onRouteVolumeChanged(gVar, iVar);
                        break;
                    case 261:
                        bVar.onRoutePresentationDisplayChanged(gVar, iVar);
                        break;
                    case 262:
                        bVar.onRouteSelected(gVar, iVar, i3, iVar);
                        break;
                    case 263:
                        bVar.onRouteUnselected(gVar, iVar, i3);
                        break;
                    case n /* 264 */:
                        bVar.onRouteSelected(gVar, iVar, i3, iVar2);
                        break;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            private void syncWithSystemProvider(int i2, Object obj) {
                if (i2 == 262) {
                    i iVar = (i) ((awb) obj).b;
                    e.this.m.onSyncRouteSelected(iVar);
                    if (e.this.q == null || !iVar.isDefaultOrBluetooth()) {
                        return;
                    }
                    Iterator<i> it = this.b.iterator();
                    while (it.hasNext()) {
                        e.this.m.onSyncRouteRemoved(it.next());
                    }
                    this.b.clear();
                }
                if (i2 == 264) {
                    i iVar2 = (i) ((awb) obj).b;
                    this.b.add(iVar2);
                    e.this.m.onSyncRouteAdded(iVar2);
                    e.this.m.onSyncRouteSelected(iVar2);
                    return;
                }
                switch (i2) {
                    case 257:
                        e.this.m.onSyncRouteAdded((i) obj);
                        break;
                    case 258:
                        e.this.m.onSyncRouteRemoved((i) obj);
                        break;
                    case 259:
                        e.this.m.onSyncRouteChanged((i) obj);
                        break;
                }
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i2 = message.what;
                Object obj = message.obj;
                int i3 = message.arg1;
                if (i2 == 259 && e.this.k().getId().equals(((i) obj).getId())) {
                    e.this.y(true);
                }
                syncWithSystemProvider(i2, obj);
                try {
                    int size = e.this.d.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        g gVar = e.this.d.get(size).get();
                        if (gVar == null) {
                            e.this.d.remove(size);
                        } else {
                            this.a.addAll(gVar.b);
                        }
                    }
                    int size2 = this.a.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        invokeCallback(this.a.get(i4), i2, obj, i3);
                    }
                } finally {
                    this.a.clear();
                }
            }

            public void post(int i2, Object obj) {
                obtainMessage(i2, obj).sendToTarget();
            }

            public void post(int i2, Object obj, int i3) {
                Message messageObtainMessage = obtainMessage(i2, obj);
                messageObtainMessage.arg1 = i3;
                messageObtainMessage.sendToTarget();
            }
        }

        public final class d {
            public final MediaSessionCompat a;
            public int b;
            public int c;
            public onh d;

            public class a extends onh {

                /* JADX INFO: renamed from: androidx.mediarouter.media.g$e$d$a$a, reason: collision with other inner class name */
                public class RunnableC0170a implements Runnable {
                    public final /* synthetic */ int a;

                    public RunnableC0170a(int i) {
                        this.a = i;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        i iVar = e.this.s;
                        if (iVar != null) {
                            iVar.requestSetVolume(this.a);
                        }
                    }
                }

                public class b implements Runnable {
                    public final /* synthetic */ int a;

                    public b(int i) {
                        this.a = i;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        i iVar = e.this.s;
                        if (iVar != null) {
                            iVar.requestUpdateVolume(this.a);
                        }
                    }
                }

                public a(int i, int i2, int i3, String str) {
                    super(i, i2, i3, str);
                }

                @Override // defpackage.onh
                public void onAdjustVolume(int i) {
                    e.this.k.post(new b(i));
                }

                @Override // defpackage.onh
                public void onSetVolumeTo(int i) {
                    e.this.k.post(new RunnableC0170a(i));
                }
            }

            public d(e eVar, Object obj) {
                this(MediaSessionCompat.fromMediaSession(eVar.a, obj));
            }

            public void clearVolumeHandling() {
                MediaSessionCompat mediaSessionCompat = this.a;
                if (mediaSessionCompat != null) {
                    mediaSessionCompat.setPlaybackToLocal(e.this.i.d);
                    this.d = null;
                }
            }

            public void configureVolume(int i, int i2, int i3, @l1b String str) {
                if (this.a != null) {
                    onh onhVar = this.d;
                    if (onhVar != null && i == this.b && i2 == this.c) {
                        onhVar.setCurrentVolume(i3);
                        return;
                    }
                    a aVar = new a(i, i2, i3, str);
                    this.d = aVar;
                    this.a.setPlaybackToRemote(aVar);
                }
            }

            public MediaSessionCompat.Token getToken() {
                MediaSessionCompat mediaSessionCompat = this.a;
                if (mediaSessionCompat != null) {
                    return mediaSessionCompat.getSessionToken();
                }
                return null;
            }

            public d(MediaSessionCompat mediaSessionCompat) {
                this.a = mediaSessionCompat;
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.media.g$e$e, reason: collision with other inner class name */
        public final class C0171e extends androidx.mediarouter.media.a.AbstractC0163a {
            private C0171e() {
            }

            public void a(int i) {
                i iVarD = e.this.d();
                if (e.this.k() != iVarD) {
                    e.this.u(iVarD, i);
                }
            }

            @Override // androidx.mediarouter.media.a.AbstractC0163a
            public void onReleaseController(@kya androidx.mediarouter.media.d.e eVar) {
                if (eVar == e.this.t) {
                    a(2);
                } else if (g.d) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("A RouteController unrelated to the selected route is released. controller=");
                    sb.append(eVar);
                }
            }

            @Override // androidx.mediarouter.media.a.AbstractC0163a
            public void onSelectFallbackRoute(int i) {
                a(i);
            }

            @Override // androidx.mediarouter.media.a.AbstractC0163a
            public void onSelectRoute(@kya String str, int i) {
                i next;
                Iterator<i> it = e.this.getRoutes().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next.getProviderInstance() == e.this.c && TextUtils.equals(str, next.b())) {
                        break;
                    }
                }
                if (next != null) {
                    e.this.u(next, i);
                    return;
                }
                Log.w(g.c, "onSelectRoute: The target RouteInfo is not found for descriptorId=" + str);
            }
        }

        public final class f extends androidx.mediarouter.media.d.a {
            public f() {
            }

            @Override // androidx.mediarouter.media.d.a
            public void onDescriptorChanged(@kya androidx.mediarouter.media.d dVar, androidx.mediarouter.media.e eVar) {
                e.this.w(dVar, eVar);
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.media.g$e$g, reason: collision with other inner class name */
        public final class C0172g implements o.d {
            public final o a;
            public boolean b;

            public C0172g(Object obj) {
                o oVarObtain = o.obtain(e.this.a, obj);
                this.a = oVarObtain;
                oVarObtain.setVolumeCallback(this);
                updatePlaybackInfo();
            }

            public void disconnect() {
                this.b = true;
                this.a.setVolumeCallback(null);
            }

            public Object getRemoteControlClient() {
                return this.a.getRemoteControlClient();
            }

            @Override // androidx.mediarouter.media.o.d
            public void onVolumeSetRequest(int i) {
                i iVar;
                if (this.b || (iVar = e.this.s) == null) {
                    return;
                }
                iVar.requestSetVolume(i);
            }

            @Override // androidx.mediarouter.media.o.d
            public void onVolumeUpdateRequest(int i) {
                i iVar;
                if (this.b || (iVar = e.this.s) == null) {
                    return;
                }
                iVar.requestUpdateVolume(i);
            }

            public void updatePlaybackInfo() {
                this.a.setPlaybackInfo(e.this.i);
            }
        }

        @nrf({"SyntheticAccessor", "NewApi"})
        public e(Context context) {
            this.a = context;
            this.l = m84.getInstance(context);
            this.n = ActivityManagerCompat.isLowRamDevice((ActivityManager) context.getSystemService("activity"));
            if (Build.VERSION.SDK_INT >= 30) {
                this.b = MediaTransferReceiver.isDeclared(context);
            } else {
                this.b = false;
            }
            if (this.b) {
                this.c = new androidx.mediarouter.media.a(context, new C0171e());
            } else {
                this.c = null;
            }
            this.m = q.obtain(context, this);
        }

        private h findProviderInfo(androidx.mediarouter.media.d dVar) {
            int size = this.g.size();
            for (int i = 0; i < size; i++) {
                if (this.g.get(i).a == dVar) {
                    return this.g.get(i);
                }
            }
            return null;
        }

        private int findRemoteControlClientRecord(Object obj) {
            int size = this.h.size();
            for (int i = 0; i < size; i++) {
                if (this.h.get(i).getRemoteControlClient() == obj) {
                    return i;
                }
            }
            return -1;
        }

        private int findRouteByUniqueId(String str) {
            int size = this.e.size();
            for (int i = 0; i < size; i++) {
                if (this.e.get(i).c.equals(str)) {
                    return i;
                }
            }
            return -1;
        }

        private boolean isSystemDefaultRoute(i iVar) {
            return iVar.getProviderInstance() == this.m && iVar.b.equals(q.N);
        }

        private boolean isSystemLiveAudioOnlyRoute(i iVar) {
            return iVar.getProviderInstance() == this.m && iVar.supportsControlCategory(r0a.a) && !iVar.supportsControlCategory(r0a.b);
        }

        private void setMediaSessionRecord(d dVar) {
            d dVar2 = this.D;
            if (dVar2 != null) {
                dVar2.clearVolumeHandling();
            }
            this.D = dVar;
            if (dVar != null) {
                updatePlaybackInfoFromSelectedRoute();
            }
        }

        private void updateMr2ProviderDiscoveryRequest(@kya androidx.mediarouter.media.f fVar, boolean z) {
            if (m()) {
                d7a d7aVar = this.y;
                if (d7aVar != null && d7aVar.getSelector().equals(fVar) && this.y.isActiveScan() == z) {
                    return;
                }
                if (!fVar.isEmpty() || z) {
                    this.y = new d7a(fVar, z);
                } else if (this.y == null) {
                    return;
                } else {
                    this.y = null;
                }
                if (g.d) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Updated MediaRoute2Provider's discovery request: ");
                    sb.append(this.y);
                }
                this.c.setDiscoveryRequest(this.y);
            }
        }

        @nrf({"NewApi"})
        private void updatePlaybackInfoFromSelectedRoute() {
            i iVar = this.s;
            if (iVar == null) {
                d dVar = this.D;
                if (dVar != null) {
                    dVar.clearVolumeHandling();
                    return;
                }
                return;
            }
            this.i.a = iVar.getVolume();
            this.i.b = this.s.getVolumeMax();
            this.i.c = this.s.getVolumeHandling();
            this.i.d = this.s.getPlaybackStream();
            this.i.e = this.s.getPlaybackType();
            if (this.b && this.s.getProviderInstance() == this.c) {
                this.i.f = androidx.mediarouter.media.a.g(this.t);
            } else {
                this.i.f = null;
            }
            int size = this.h.size();
            for (int i = 0; i < size; i++) {
                this.h.get(i).updatePlaybackInfo();
            }
            if (this.D != null) {
                if (this.s == g() || this.s == e()) {
                    this.D.clearVolumeHandling();
                } else {
                    o.c cVar = this.i;
                    this.D.configureVolume(cVar.c == 1 ? 2 : 0, cVar.b, cVar.a, cVar.f);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void updateProviderContents(h hVar, androidx.mediarouter.media.e eVar) {
            boolean z;
            if (hVar.e(eVar)) {
                int i = 0;
                if (eVar == null || !(eVar.isValid() || eVar == this.m.getDescriptor())) {
                    Log.w(g.c, "Ignoring invalid provider descriptor: " + eVar);
                    z = false;
                } else {
                    List<androidx.mediarouter.media.c> routes = eVar.getRoutes();
                    ArrayList<awb> arrayList = new ArrayList();
                    ArrayList<awb> arrayList2 = new ArrayList();
                    z = false;
                    for (androidx.mediarouter.media.c cVar : routes) {
                        if (cVar == null || !cVar.isValid()) {
                            Log.w(g.c, "Ignoring invalid system route descriptor: " + cVar);
                        } else {
                            String id = cVar.getId();
                            int iB = hVar.b(id);
                            if (iB < 0) {
                                i iVar = new i(hVar, id, c(hVar, id));
                                int i2 = i + 1;
                                hVar.b.add(i, iVar);
                                this.e.add(iVar);
                                if (cVar.getGroupMemberIds().size() > 0) {
                                    arrayList.add(new awb(iVar, cVar));
                                } else {
                                    iVar.d(cVar);
                                    if (g.d) {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("Route added: ");
                                        sb.append(iVar);
                                    }
                                    this.k.post(257, iVar);
                                }
                                i = i2;
                            } else if (iB < i) {
                                Log.w(g.c, "Ignoring route descriptor with duplicate id: " + cVar);
                            } else {
                                i iVar2 = hVar.b.get(iB);
                                int i3 = i + 1;
                                Collections.swap(hVar.b, iB, i);
                                if (cVar.getGroupMemberIds().size() > 0) {
                                    arrayList2.add(new awb(iVar2, cVar));
                                } else if (x(iVar2, cVar) != 0 && iVar2 == this.s) {
                                    z = true;
                                }
                                i = i3;
                            }
                        }
                    }
                    for (awb awbVar : arrayList) {
                        i iVar3 = (i) awbVar.a;
                        iVar3.d((androidx.mediarouter.media.c) awbVar.b);
                        if (g.d) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Route added: ");
                            sb2.append(iVar3);
                        }
                        this.k.post(257, iVar3);
                    }
                    for (awb awbVar2 : arrayList2) {
                        i iVar4 = (i) awbVar2.a;
                        if (x(iVar4, (androidx.mediarouter.media.c) awbVar2.b) != 0 && iVar4 == this.s) {
                            z = true;
                        }
                    }
                }
                for (int size = hVar.b.size() - 1; size >= i; size--) {
                    i iVar5 = hVar.b.get(size);
                    iVar5.d(null);
                    this.e.remove(iVar5);
                }
                y(z);
                for (int size2 = hVar.b.size() - 1; size2 >= i; size2--) {
                    i iVarRemove = hVar.b.remove(size2);
                    if (g.d) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Route removed: ");
                        sb3.append(iVarRemove);
                    }
                    this.k.post(258, iVarRemove);
                }
                if (g.d) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Provider changed: ");
                    sb4.append(hVar);
                }
                this.k.post(515, hVar);
            }
        }

        @Override // androidx.mediarouter.media.n.c
        public void addProvider(androidx.mediarouter.media.d dVar) {
            if (findProviderInfo(dVar) == null) {
                h hVar = new h(dVar);
                this.g.add(hVar);
                if (g.d) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Provider added: ");
                    sb.append(hVar);
                }
                this.k.post(513, hVar);
                updateProviderContents(hVar, dVar.getDescriptor());
                dVar.setCallback(this.j);
                dVar.setDiscoveryRequest(this.x);
            }
        }

        public void addRemoteControlClient(Object obj) {
            if (findRemoteControlClientRecord(obj) < 0) {
                this.h.add(new C0172g(obj));
            }
        }

        public void b(@kya i iVar) {
            if (!(this.t instanceof androidx.mediarouter.media.d.b)) {
                throw new IllegalStateException("There is no currently selected dynamic group route.");
            }
            i.a aVarH = h(iVar);
            if (!this.s.getMemberRoutes().contains(iVar) && aVarH != null && aVarH.isGroupable()) {
                ((androidx.mediarouter.media.d.b) this.t).onAddMemberRoute(iVar.b());
                return;
            }
            Log.w(g.c, "Ignoring attemp to add a non-groupable route to dynamic group : " + iVar);
        }

        public String c(h hVar, String str) {
            String strFlattenToShortString = hVar.getComponentName().flattenToShortString();
            String str2 = strFlattenToShortString + j9h.c + str;
            if (findRouteByUniqueId(str2) < 0) {
                this.f.put(new awb<>(strFlattenToShortString, str), str2);
                return str2;
            }
            Log.w(g.c, "Either " + str + " isn't unique in " + strFlattenToShortString + " or we're trying to assign a unique ID for an already added route");
            int i = 2;
            while (true) {
                String str3 = String.format(Locale.US, "%s_%d", str2, Integer.valueOf(i));
                if (findRouteByUniqueId(str3) < 0) {
                    this.f.put(new awb<>(strFlattenToShortString, str), str3);
                    return str3;
                }
                i++;
            }
        }

        public i d() {
            for (i iVar : this.e) {
                if (iVar != this.q && isSystemLiveAudioOnlyRoute(iVar) && iVar.c()) {
                    return iVar;
                }
            }
            return this.q;
        }

        public i e() {
            return this.r;
        }

        public int f() {
            return this.z;
        }

        @kya
        public i g() {
            i iVar = this.q;
            if (iVar != null) {
                return iVar;
            }
            throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
        }

        public ContentResolver getContentResolver() {
            return this.a.getContentResolver();
        }

        public Display getDisplay(int i) {
            return this.l.getDisplay(i);
        }

        public MediaSessionCompat.Token getMediaSessionToken() {
            d dVar = this.D;
            if (dVar != null) {
                return dVar.getToken();
            }
            MediaSessionCompat mediaSessionCompat = this.F;
            if (mediaSessionCompat != null) {
                return mediaSessionCompat.getSessionToken();
            }
            return null;
        }

        public Context getProviderContext(String str) {
            if (str.equals("android")) {
                return this.a;
            }
            try {
                return this.a.createPackageContext(str, 4);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        public i getRoute(String str) {
            for (i iVar : this.e) {
                if (iVar.c.equals(str)) {
                    return iVar;
                }
            }
            return null;
        }

        public g getRouter(Context context) {
            int size = this.d.size();
            while (true) {
                size--;
                if (size < 0) {
                    g gVar = new g(context);
                    this.d.add(new WeakReference<>(gVar));
                    return gVar;
                }
                g gVar2 = this.d.get(size).get();
                if (gVar2 == null) {
                    this.d.remove(size);
                } else if (gVar2.a == context) {
                    return gVar2;
                }
            }
        }

        public List<i> getRoutes() {
            return this.e;
        }

        @l1b
        public i.a h(i iVar) {
            return this.s.getDynamicGroupState(iVar);
        }

        @l1b
        public List<h> i() {
            return this.g;
        }

        public boolean isRouteAvailable(androidx.mediarouter.media.f fVar, int i) {
            if (fVar.isEmpty()) {
                return false;
            }
            if ((i & 2) == 0 && this.n) {
                return true;
            }
            int size = this.e.size();
            for (int i2 = 0; i2 < size; i2++) {
                i iVar = this.e.get(i2);
                if (((i & 1) == 0 || !iVar.isDefaultOrBluetooth()) && iVar.matchesSelector(fVar)) {
                    return true;
                }
            }
            return false;
        }

        @l1b
        public i8a j() {
            return this.o;
        }

        @kya
        public i k() {
            i iVar = this.s;
            if (iVar != null) {
                return iVar;
            }
            throw new IllegalStateException("There is no currently selected route.  The media router has not yet been fully initialized.");
        }

        public String l(h hVar, String str) {
            return this.f.get(new awb(hVar.getComponentName().flattenToShortString(), str));
        }

        public boolean m() {
            return this.b;
        }

        public boolean n() {
            i8a i8aVar = this.o;
            if (i8aVar == null) {
                return false;
            }
            return i8aVar.isTransferToLocalEnabled();
        }

        public void o() {
            if (this.s.isGroup()) {
                List<i> memberRoutes = this.s.getMemberRoutes();
                HashSet hashSet = new HashSet();
                Iterator<i> it = memberRoutes.iterator();
                while (it.hasNext()) {
                    hashSet.add(it.next().c);
                }
                Iterator<Map.Entry<String, androidx.mediarouter.media.d.e>> it2 = this.w.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry<String, androidx.mediarouter.media.d.e> next = it2.next();
                    if (!hashSet.contains(next.getKey())) {
                        androidx.mediarouter.media.d.e value = next.getValue();
                        value.onUnselect(0);
                        value.onRelease();
                        it2.remove();
                    }
                }
                for (i iVar : memberRoutes) {
                    if (!this.w.containsKey(iVar.c)) {
                        androidx.mediarouter.media.d.e eVarOnCreateRouteController = iVar.getProviderInstance().onCreateRouteController(iVar.b, this.s.b);
                        eVarOnCreateRouteController.onSelect();
                        this.w.put(iVar.c, eVarOnCreateRouteController);
                    }
                }
            }
        }

        @Override // androidx.mediarouter.media.q.f
        public void onSystemRouteSelectedByDescriptorId(String str) {
            i iVarA;
            this.k.removeMessages(262);
            h hVarFindProviderInfo = findProviderInfo(this.m);
            if (hVarFindProviderInfo == null || (iVarA = hVarFindProviderInfo.a(str)) == null) {
                return;
            }
            iVarA.select();
        }

        public void p(i iVar, i iVar2, Collection<androidx.mediarouter.media.d.b.C0167d> collection) {
            if (this.s == iVar2) {
                return;
            }
            q(iVar2, 3);
            this.s = iVar2;
            this.t = this.v;
            this.u = null;
            this.v = null;
            this.k.post(c.n, new awb(iVar, iVar2), 3);
            this.w.clear();
            this.s.f(collection);
            o();
            updatePlaybackInfoFromSelectedRoute();
        }

        public void q(i iVar, int i) {
            f fVar;
            lx8<Void> lx8VarOnPrepareTransfer;
            if (this.s == null) {
                return;
            }
            final C0173g c0173g = new C0173g(this, i);
            i iVar2 = this.s;
            this.C = iVar2;
            this.B = this.t;
            if (i != 3 || (fVar = this.A) == null || (lx8VarOnPrepareTransfer = fVar.onPrepareTransfer(iVar2, iVar)) == null) {
                c0173g.lambda$new$0();
            } else {
                Runnable runnable = new Runnable() { // from class: j7a
                    @Override // java.lang.Runnable
                    public final void run() {
                        c0173g.lambda$new$0();
                    }
                };
                final c cVar = this.k;
                Objects.requireNonNull(cVar);
                lx8VarOnPrepareTransfer.addListener(runnable, new Executor() { // from class: k7a
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable2) {
                        cVar.post(runnable2);
                    }
                });
            }
            this.k.post(263, this.s, i);
            this.t = null;
            this.w.clear();
            this.s = null;
        }

        public void r(@kya i iVar) {
            if (!(this.t instanceof androidx.mediarouter.media.d.b)) {
                throw new IllegalStateException("There is no currently selected dynamic group route.");
            }
            i.a aVarH = h(iVar);
            if (this.s.getMemberRoutes().contains(iVar) && aVarH != null && aVarH.isUnselectable()) {
                if (this.s.getMemberRoutes().size() <= 1) {
                    Log.w(g.c, "Ignoring attempt to remove the last member route.");
                    return;
                } else {
                    ((androidx.mediarouter.media.d.b) this.t).onRemoveMemberRoute(iVar.b());
                    return;
                }
            }
            Log.w(g.c, "Ignoring attempt to remove a non-unselectable member route : " + iVar);
        }

        @Override // androidx.mediarouter.media.n.c
        public void releaseProviderController(@kya m mVar, @kya androidx.mediarouter.media.d.e eVar) {
            if (this.t == eVar) {
                s(d(), 2);
            }
        }

        @Override // androidx.mediarouter.media.n.c
        public void removeProvider(androidx.mediarouter.media.d dVar) {
            h hVarFindProviderInfo = findProviderInfo(dVar);
            if (hVarFindProviderInfo != null) {
                dVar.setCallback(null);
                dVar.setDiscoveryRequest(null);
                updateProviderContents(hVarFindProviderInfo, null);
                if (g.d) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Provider removed: ");
                    sb.append(hVarFindProviderInfo);
                }
                this.k.post(514, hVarFindProviderInfo);
                this.g.remove(hVarFindProviderInfo);
            }
        }

        public void removeRemoteControlClient(Object obj) {
            int iFindRemoteControlClientRecord = findRemoteControlClientRecord(obj);
            if (iFindRemoteControlClientRecord >= 0) {
                this.h.remove(iFindRemoteControlClientRecord).disconnect();
            }
        }

        public void requestSetVolume(i iVar, int i) {
            androidx.mediarouter.media.d.e eVar;
            androidx.mediarouter.media.d.e eVar2;
            if (iVar == this.s && (eVar2 = this.t) != null) {
                eVar2.onSetVolume(i);
            } else {
                if (this.w.isEmpty() || (eVar = this.w.get(iVar.c)) == null) {
                    return;
                }
                eVar.onSetVolume(i);
            }
        }

        public void requestUpdateVolume(i iVar, int i) {
            androidx.mediarouter.media.d.e eVar;
            androidx.mediarouter.media.d.e eVar2;
            if (iVar == this.s && (eVar2 = this.t) != null) {
                eVar2.onUpdateVolume(i);
            } else {
                if (this.w.isEmpty() || (eVar = this.w.get(iVar.c)) == null) {
                    return;
                }
                eVar.onUpdateVolume(i);
            }
        }

        public void s(@kya i iVar, int i) {
            if (!this.e.contains(iVar)) {
                Log.w(g.c, "Ignoring attempt to select removed route: " + iVar);
                return;
            }
            if (!iVar.g) {
                Log.w(g.c, "Ignoring attempt to select disabled route: " + iVar);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                androidx.mediarouter.media.d providerInstance = iVar.getProviderInstance();
                androidx.mediarouter.media.a aVar = this.c;
                if (providerInstance == aVar && this.s != iVar) {
                    aVar.transferTo(iVar.b());
                    return;
                }
            }
            u(iVar, i);
        }

        public void sendControlRequest(i iVar, Intent intent, d dVar) {
            androidx.mediarouter.media.d.e eVar;
            androidx.mediarouter.media.d.e eVar2;
            if (iVar == this.s && (eVar2 = this.t) != null && eVar2.onControlRequest(intent, dVar)) {
                return;
            }
            if ((iVar == this.C && (eVar = this.B) != null && eVar.onControlRequest(intent, dVar)) || dVar == null) {
                return;
            }
            dVar.onError(null, null);
        }

        public void setMediaSession(Object obj) {
            setMediaSessionRecord(obj != null ? new d(this, obj) : null);
        }

        public void setMediaSessionCompat(MediaSessionCompat mediaSessionCompat) {
            this.F = mediaSessionCompat;
            setMediaSessionRecord(mediaSessionCompat != null ? new d(mediaSessionCompat) : null);
        }

        public void start() {
            addProvider(this.m);
            androidx.mediarouter.media.a aVar = this.c;
            if (aVar != null) {
                addProvider(aVar);
            }
            n nVar = new n(this.a, this);
            this.p = nVar;
            nVar.start();
        }

        public void t(@l1b i8a i8aVar) {
            i8a i8aVar2 = this.o;
            this.o = i8aVar;
            if (m()) {
                if ((i8aVar2 == null ? false : i8aVar2.isTransferToLocalEnabled()) != (i8aVar != null ? i8aVar.isTransferToLocalEnabled() : false)) {
                    this.c.c(this.y);
                }
            }
        }

        public void u(@kya i iVar, int i) {
            if (g.i == null || (this.r != null && iVar.isDefault())) {
                StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                StringBuilder sb = new StringBuilder();
                for (int i2 = 3; i2 < stackTrace.length; i2++) {
                    StackTraceElement stackTraceElement = stackTrace[i2];
                    sb.append(stackTraceElement.getClassName());
                    sb.append(".");
                    sb.append(stackTraceElement.getMethodName());
                    sb.append(j9h.c);
                    sb.append(stackTraceElement.getLineNumber());
                    sb.append(ou6.a.d);
                }
                if (g.i == null) {
                    Log.w(g.c, "setSelectedRouteInternal is called while sGlobal is null: pkgName=" + this.a.getPackageName() + ", callers=" + sb.toString());
                } else {
                    Log.w(g.c, "Default route is selected while a BT route is available: pkgName=" + this.a.getPackageName() + ", callers=" + sb.toString());
                }
            }
            if (this.s == iVar) {
                return;
            }
            if (this.u != null) {
                this.u = null;
                androidx.mediarouter.media.d.e eVar = this.v;
                if (eVar != null) {
                    eVar.onUnselect(3);
                    this.v.onRelease();
                    this.v = null;
                }
            }
            if (m() && iVar.getProvider().d()) {
                androidx.mediarouter.media.d.b bVarOnCreateDynamicGroupRouteController = iVar.getProviderInstance().onCreateDynamicGroupRouteController(iVar.b);
                if (bVarOnCreateDynamicGroupRouteController != null) {
                    bVarOnCreateDynamicGroupRouteController.a(gx2.getMainExecutor(this.a), this.H);
                    this.u = iVar;
                    this.v = bVarOnCreateDynamicGroupRouteController;
                    bVarOnCreateDynamicGroupRouteController.onSelect();
                    return;
                }
                Log.w(g.c, "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + iVar);
            }
            i iVar2 = this.s;
            q(iVar, i);
            androidx.mediarouter.media.d.e eVarOnCreateRouteController = iVar.getProviderInstance().onCreateRouteController(iVar.b);
            this.t = eVarOnCreateRouteController;
            this.s = iVar;
            if (eVarOnCreateRouteController != null) {
                eVarOnCreateRouteController.onSelect();
            }
            if (g.d) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Route selected: ");
                sb2.append(this.s);
            }
            this.k.post(262, new awb(iVar2, this.s), i);
            this.w.clear();
            o();
            updatePlaybackInfoFromSelectedRoute();
        }

        public void updateDiscoveryRequest() {
            androidx.mediarouter.media.f.a aVar = new androidx.mediarouter.media.f.a();
            int size = this.d.size();
            int i = 0;
            boolean z = false;
            boolean z2 = false;
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                g gVar = this.d.get(size).get();
                if (gVar == null) {
                    this.d.remove(size);
                } else {
                    int size2 = gVar.b.size();
                    i += size2;
                    for (int i2 = 0; i2 < size2; i2++) {
                        c cVar = gVar.b.get(i2);
                        aVar.addSelector(cVar.c);
                        int i3 = cVar.d;
                        if ((i3 & 1) != 0) {
                            z = true;
                            z2 = true;
                        }
                        if ((i3 & 4) != 0 && !this.n) {
                            z = true;
                        }
                        if ((i3 & 8) != 0) {
                            z = true;
                        }
                    }
                }
            }
            this.z = i;
            androidx.mediarouter.media.f fVarBuild = z ? aVar.build() : androidx.mediarouter.media.f.d;
            updateMr2ProviderDiscoveryRequest(aVar.build(), z2);
            d7a d7aVar = this.x;
            if (d7aVar != null && d7aVar.getSelector().equals(fVarBuild) && this.x.isActiveScan() == z2) {
                return;
            }
            if (!fVarBuild.isEmpty() || z2) {
                this.x = new d7a(fVarBuild, z2);
            } else if (this.x == null) {
                return;
            } else {
                this.x = null;
            }
            if (g.d) {
                StringBuilder sb = new StringBuilder();
                sb.append("Updated discovery request: ");
                sb.append(this.x);
            }
            if (z && !z2 && this.n) {
                Log.i(g.c, "Forcing passive route discovery on a low-RAM device, system performance may be affected.  Please consider using CALLBACK_FLAG_REQUEST_DISCOVERY instead of CALLBACK_FLAG_FORCE_DISCOVERY.");
            }
            int size3 = this.g.size();
            for (int i4 = 0; i4 < size3; i4++) {
                androidx.mediarouter.media.d dVar = this.g.get(i4).a;
                if (dVar != this.c) {
                    dVar.setDiscoveryRequest(this.x);
                }
            }
        }

        public void v(@kya i iVar) {
            if (!(this.t instanceof androidx.mediarouter.media.d.b)) {
                throw new IllegalStateException("There is no currently selected dynamic group route.");
            }
            i.a aVarH = h(iVar);
            if (aVarH == null || !aVarH.isTransferable()) {
                Log.w(g.c, "Ignoring attempt to transfer to a non-transferable route.");
            } else {
                ((androidx.mediarouter.media.d.b) this.t).onUpdateMemberRoutes(Collections.singletonList(iVar.b()));
            }
        }

        public void w(androidx.mediarouter.media.d dVar, androidx.mediarouter.media.e eVar) {
            h hVarFindProviderInfo = findProviderInfo(dVar);
            if (hVarFindProviderInfo != null) {
                updateProviderContents(hVarFindProviderInfo, eVar);
            }
        }

        public int x(i iVar, androidx.mediarouter.media.c cVar) {
            int iD = iVar.d(cVar);
            if (iD != 0) {
                if ((iD & 1) != 0) {
                    if (g.d) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Route changed: ");
                        sb.append(iVar);
                    }
                    this.k.post(259, iVar);
                }
                if ((iD & 2) != 0) {
                    if (g.d) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Route volume changed: ");
                        sb2.append(iVar);
                    }
                    this.k.post(260, iVar);
                }
                if ((iD & 4) != 0) {
                    if (g.d) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Route presentation display changed: ");
                        sb3.append(iVar);
                    }
                    this.k.post(261, iVar);
                }
            }
            return iD;
        }

        public void y(boolean z) {
            i iVar = this.q;
            if (iVar != null && !iVar.c()) {
                Log.i(g.c, "Clearing the default route because it is no longer selectable: " + this.q);
                this.q = null;
            }
            if (this.q == null && !this.e.isEmpty()) {
                for (i iVar2 : this.e) {
                    if (isSystemDefaultRoute(iVar2) && iVar2.c()) {
                        this.q = iVar2;
                        Log.i(g.c, "Found default route: " + this.q);
                        break;
                    }
                }
            }
            i iVar3 = this.r;
            if (iVar3 != null && !iVar3.c()) {
                Log.i(g.c, "Clearing the bluetooth route because it is no longer selectable: " + this.r);
                this.r = null;
            }
            if (this.r == null && !this.e.isEmpty()) {
                for (i iVar4 : this.e) {
                    if (isSystemLiveAudioOnlyRoute(iVar4) && iVar4.c()) {
                        this.r = iVar4;
                        Log.i(g.c, "Found bluetooth route: " + this.r);
                        break;
                    }
                }
            }
            i iVar5 = this.s;
            if (iVar5 != null && iVar5.isEnabled()) {
                if (z) {
                    o();
                    updatePlaybackInfoFromSelectedRoute();
                    return;
                }
                return;
            }
            Log.i(g.c, "Unselecting the current route because it is no longer selectable: " + this.s);
            u(d(), 0);
        }
    }

    public interface f {
        @be9
        @l1b
        lx8<Void> onPrepareTransfer(@kya i iVar, @kya i iVar2);
    }

    /* JADX INFO: renamed from: androidx.mediarouter.media.g$g, reason: collision with other inner class name */
    public static final class C0173g {
        public static final long g = 15000;
        public final int a;
        public final i b;
        public final androidx.mediarouter.media.d.e c;
        public final Map<String, androidx.mediarouter.media.d.e> d;
        public final WeakReference<e> e;
        public boolean f;

        public C0173g(e eVar, int i) {
            HashMap map = new HashMap();
            this.d = map;
            this.f = false;
            this.a = i;
            this.b = eVar.s;
            this.c = eVar.t;
            map.putAll(eVar.w);
            this.e = new WeakReference<>(eVar);
            eVar.k.postDelayed(new Runnable() { // from class: l7a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$new$0();
                }
            }, 15000L);
        }

        /* JADX INFO: renamed from: notifyPrepareFinished, reason: merged with bridge method [inline-methods] */
        public void lambda$new$0() {
            g.a();
            if (this.f) {
                return;
            }
            this.f = true;
            e eVar = this.e.get();
            if (eVar != null && eVar.C == this.b) {
                eVar.C = null;
                eVar.B = null;
            }
            androidx.mediarouter.media.d.e eVar2 = this.c;
            if (eVar2 != null) {
                eVar2.onUnselect(this.a);
                this.c.onRelease();
            }
            if (this.d.isEmpty()) {
                return;
            }
            for (androidx.mediarouter.media.d.e eVar3 : this.d.values()) {
                eVar3.onUnselect(this.a);
                eVar3.onRelease();
            }
            this.d.clear();
        }
    }

    public static final class h {
        public final androidx.mediarouter.media.d a;
        public final List<i> b = new ArrayList();
        public final androidx.mediarouter.media.d.C0169d c;
        public androidx.mediarouter.media.e d;
        public Resources e;
        public boolean f;

        public h(androidx.mediarouter.media.d dVar) {
            this.a = dVar;
            this.c = dVar.getMetadata();
        }

        public i a(String str) {
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                if (this.b.get(i).b.equals(str)) {
                    return this.b.get(i);
                }
            }
            return null;
        }

        public int b(String str) {
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                if (this.b.get(i).b.equals(str)) {
                    return i;
                }
            }
            return -1;
        }

        public Resources c() {
            if (this.e == null && !this.f) {
                String packageName = getPackageName();
                Context providerContext = g.i.getProviderContext(packageName);
                if (providerContext != null) {
                    this.e = providerContext.getResources();
                } else {
                    Log.w(g.c, "Unable to obtain resources for route provider package: " + packageName);
                    this.f = true;
                }
            }
            return this.e;
        }

        public boolean d() {
            androidx.mediarouter.media.e eVar = this.d;
            return eVar != null && eVar.supportsDynamicGroupRoute();
        }

        public boolean e(androidx.mediarouter.media.e eVar) {
            if (this.d == eVar) {
                return false;
            }
            this.d = eVar;
            return true;
        }

        public ComponentName getComponentName() {
            return this.c.getComponentName();
        }

        public String getPackageName() {
            return this.c.getPackageName();
        }

        public androidx.mediarouter.media.d getProviderInstance() {
            g.a();
            return this.a;
        }

        public List<i> getRoutes() {
            g.a();
            return Collections.unmodifiableList(this.b);
        }

        public String toString() {
            return "MediaRouter.RouteProviderInfo{ packageName=" + getPackageName() + " }";
        }
    }

    public static class i {
        public static final int A = 0;
        public static final int B = 1;

        @fpd({fpd.a.LIBRARY})
        public static final int C = 0;
        public static final int D = 1;
        public static final int E = 2;

        @fpd({fpd.a.LIBRARY})
        public static final int F = 3;
        public static final int G = 0;
        public static final int H = 1;

        @fpd({fpd.a.LIBRARY})
        public static final int I = -1;
        public static final int J = 1;
        public static final int K = 2;
        public static final int L = 4;
        public static final String M = "android";
        public static final int x = 0;
        public static final int y = 1;
        public static final int z = 2;
        public final h a;
        public final String b;
        public final String c;
        public String d;
        public String e;
        public Uri f;
        public boolean g;
        public int h;
        public boolean i;
        public int k;
        public int l;
        public int m;
        public int n;
        public int o;
        public int p;
        public Display q;
        public Bundle s;
        public IntentSender t;
        public androidx.mediarouter.media.c u;
        public Map<String, androidx.mediarouter.media.d.b.C0167d> w;
        public final ArrayList<IntentFilter> j = new ArrayList<>();
        public int r = -1;
        public List<i> v = new ArrayList();

        @fpd({fpd.a.LIBRARY})
        public static final class a {
            public final androidx.mediarouter.media.d.b.C0167d a;

            public a(androidx.mediarouter.media.d.b.C0167d c0167d) {
                this.a = c0167d;
            }

            @fpd({fpd.a.LIBRARY})
            public int getSelectionState() {
                androidx.mediarouter.media.d.b.C0167d c0167d = this.a;
                if (c0167d != null) {
                    return c0167d.getSelectionState();
                }
                return 1;
            }

            @fpd({fpd.a.LIBRARY})
            public boolean isGroupable() {
                androidx.mediarouter.media.d.b.C0167d c0167d = this.a;
                return c0167d != null && c0167d.isGroupable();
            }

            @fpd({fpd.a.LIBRARY})
            public boolean isTransferable() {
                androidx.mediarouter.media.d.b.C0167d c0167d = this.a;
                return c0167d != null && c0167d.isTransferable();
            }

            @fpd({fpd.a.LIBRARY})
            public boolean isUnselectable() {
                androidx.mediarouter.media.d.b.C0167d c0167d = this.a;
                return c0167d == null || c0167d.isUnselectable();
            }
        }

        public i(h hVar, String str, String str2) {
            this.a = hVar;
            this.b = str;
            this.c = str2;
        }

        private boolean isSameControlFilter(IntentFilter intentFilter, IntentFilter intentFilter2) {
            int iCountActions;
            if (intentFilter == intentFilter2) {
                return true;
            }
            if (intentFilter == null || intentFilter2 == null || (iCountActions = intentFilter.countActions()) != intentFilter2.countActions()) {
                return false;
            }
            for (int i = 0; i < iCountActions; i++) {
                if (!intentFilter.getAction(i).equals(intentFilter2.getAction(i))) {
                    return false;
                }
            }
            int iCountCategories = intentFilter.countCategories();
            if (iCountCategories != intentFilter2.countCategories()) {
                return false;
            }
            for (int i2 = 0; i2 < iCountCategories; i2++) {
                if (!intentFilter.getCategory(i2).equals(intentFilter2.getCategory(i2))) {
                    return false;
                }
            }
            return true;
        }

        private boolean isSameControlFilters(List<IntentFilter> list, List<IntentFilter> list2) {
            if (list == list2) {
                return true;
            }
            if (list == null || list2 == null) {
                return false;
            }
            ListIterator<IntentFilter> listIterator = list.listIterator();
            ListIterator<IntentFilter> listIterator2 = list2.listIterator();
            while (listIterator.hasNext() && listIterator2.hasNext()) {
                if (!isSameControlFilter(listIterator.next(), listIterator2.next())) {
                    return false;
                }
            }
            return (listIterator.hasNext() || listIterator2.hasNext()) ? false : true;
        }

        private static boolean isSystemMediaRouteProvider(i iVar) {
            return TextUtils.equals(iVar.getProviderInstance().getMetadata().getPackageName(), "android");
        }

        public i a(androidx.mediarouter.media.d.b.C0167d c0167d) {
            return getProvider().a(c0167d.getRouteDescriptor().getId());
        }

        public String b() {
            return this.b;
        }

        public boolean c() {
            return this.u != null && this.g;
        }

        public boolean canDisconnect() {
            return this.i;
        }

        public int d(androidx.mediarouter.media.c cVar) {
            if (this.u != cVar) {
                return e(cVar);
            }
            return 0;
        }

        public int e(androidx.mediarouter.media.c cVar) {
            int i;
            this.u = cVar;
            if (cVar == null) {
                return 0;
            }
            if (w3b.equals(this.d, cVar.getName())) {
                i = 0;
            } else {
                this.d = cVar.getName();
                i = 1;
            }
            if (!w3b.equals(this.e, cVar.getDescription())) {
                this.e = cVar.getDescription();
                i = 1;
            }
            if (!w3b.equals(this.f, cVar.getIconUri())) {
                this.f = cVar.getIconUri();
                i = 1;
            }
            if (this.g != cVar.isEnabled()) {
                this.g = cVar.isEnabled();
                i = 1;
            }
            if (this.h != cVar.getConnectionState()) {
                this.h = cVar.getConnectionState();
                i = 1;
            }
            if (!isSameControlFilters(this.j, cVar.getControlFilters())) {
                this.j.clear();
                this.j.addAll(cVar.getControlFilters());
                i = 1;
            }
            if (this.k != cVar.getPlaybackType()) {
                this.k = cVar.getPlaybackType();
                i = 1;
            }
            if (this.l != cVar.getPlaybackStream()) {
                this.l = cVar.getPlaybackStream();
                i = 1;
            }
            if (this.m != cVar.getDeviceType()) {
                this.m = cVar.getDeviceType();
                i = 1;
            }
            int i2 = 3;
            if (this.n != cVar.getVolumeHandling()) {
                this.n = cVar.getVolumeHandling();
                i = 3;
            }
            if (this.o != cVar.getVolume()) {
                this.o = cVar.getVolume();
                i = 3;
            }
            if (this.p != cVar.getVolumeMax()) {
                this.p = cVar.getVolumeMax();
            } else {
                i2 = i;
            }
            if (this.r != cVar.getPresentationDisplayId()) {
                this.r = cVar.getPresentationDisplayId();
                this.q = null;
                i2 |= 5;
            }
            if (!w3b.equals(this.s, cVar.getExtras())) {
                this.s = cVar.getExtras();
                i2 |= 1;
            }
            if (!w3b.equals(this.t, cVar.getSettingsActivity())) {
                this.t = cVar.getSettingsActivity();
                i2 |= 1;
            }
            if (this.i != cVar.canDisconnectAndKeepPlaying()) {
                this.i = cVar.canDisconnectAndKeepPlaying();
                i2 |= 5;
            }
            List<String> groupMemberIds = cVar.getGroupMemberIds();
            ArrayList arrayList = new ArrayList();
            boolean z2 = groupMemberIds.size() != this.v.size();
            Iterator<String> it = groupMemberIds.iterator();
            while (it.hasNext()) {
                i route = g.i.getRoute(g.i.l(getProvider(), it.next()));
                if (route != null) {
                    arrayList.add(route);
                    if (!z2 && !this.v.contains(route)) {
                        z2 = true;
                    }
                }
            }
            if (!z2) {
                return i2;
            }
            this.v = arrayList;
            return i2 | 1;
        }

        public void f(Collection<androidx.mediarouter.media.d.b.C0167d> collection) {
            this.v.clear();
            if (this.w == null) {
                this.w = new t60();
            }
            this.w.clear();
            for (androidx.mediarouter.media.d.b.C0167d c0167d : collection) {
                i iVarA = a(c0167d);
                if (iVarA != null) {
                    this.w.put(iVarA.c, c0167d);
                    if (c0167d.getSelectionState() == 2 || c0167d.getSelectionState() == 3) {
                        this.v.add(iVarA);
                    }
                }
            }
            g.i.k.post(259, this);
        }

        public int getConnectionState() {
            return this.h;
        }

        public List<IntentFilter> getControlFilters() {
            return this.j;
        }

        @l1b
        public String getDescription() {
            return this.e;
        }

        public int getDeviceType() {
            return this.m;
        }

        @fpd({fpd.a.LIBRARY})
        @l1b
        public androidx.mediarouter.media.d.b getDynamicGroupController() {
            androidx.mediarouter.media.d.e eVar = g.i.t;
            if (eVar instanceof androidx.mediarouter.media.d.b) {
                return (androidx.mediarouter.media.d.b) eVar;
            }
            return null;
        }

        @fpd({fpd.a.LIBRARY})
        @l1b
        public a getDynamicGroupState(i iVar) {
            Map<String, androidx.mediarouter.media.d.b.C0167d> map = this.w;
            if (map == null || !map.containsKey(iVar.c)) {
                return null;
            }
            return new a(this.w.get(iVar.c));
        }

        @l1b
        public Bundle getExtras() {
            return this.s;
        }

        public Uri getIconUri() {
            return this.f;
        }

        @kya
        public String getId() {
            return this.c;
        }

        @kya
        @fpd({fpd.a.LIBRARY})
        public List<i> getMemberRoutes() {
            return Collections.unmodifiableList(this.v);
        }

        public String getName() {
            return this.d;
        }

        public int getPlaybackStream() {
            return this.l;
        }

        public int getPlaybackType() {
            return this.k;
        }

        @l1b
        public Display getPresentationDisplay() {
            g.a();
            int i = this.r;
            if (i >= 0 && this.q == null) {
                this.q = g.i.getDisplay(i);
            }
            return this.q;
        }

        @fpd({fpd.a.LIBRARY})
        public int getPresentationDisplayId() {
            return this.r;
        }

        public h getProvider() {
            return this.a;
        }

        @fpd({fpd.a.LIBRARY})
        public androidx.mediarouter.media.d getProviderInstance() {
            return this.a.getProviderInstance();
        }

        @l1b
        public IntentSender getSettingsIntent() {
            return this.t;
        }

        public int getVolume() {
            return this.o;
        }

        public int getVolumeHandling() {
            return this.n;
        }

        public int getVolumeMax() {
            return this.p;
        }

        public boolean isBluetooth() {
            g.a();
            return g.i.e() == this;
        }

        @Deprecated
        public boolean isConnecting() {
            return this.h == 1;
        }

        public boolean isDefault() {
            g.a();
            return g.i.g() == this;
        }

        @fpd({fpd.a.LIBRARY})
        public boolean isDefaultOrBluetooth() {
            if (isDefault() || this.m == 3) {
                return true;
            }
            return isSystemMediaRouteProvider(this) && supportsControlCategory(r0a.a) && !supportsControlCategory(r0a.b);
        }

        public boolean isDeviceSpeaker() {
            return isDefault() && TextUtils.equals(Resources.getSystem().getText(Resources.getSystem().getIdentifier("default_audio_route_name", svg.b.e, "android")), this.d);
        }

        public boolean isEnabled() {
            return this.g;
        }

        @fpd({fpd.a.LIBRARY})
        public boolean isGroup() {
            return getMemberRoutes().size() >= 1;
        }

        public boolean isSelected() {
            g.a();
            return g.i.k() == this;
        }

        public boolean matchesSelector(@kya androidx.mediarouter.media.f fVar) {
            if (fVar == null) {
                throw new IllegalArgumentException("selector must not be null");
            }
            g.a();
            return fVar.matchesControlFilters(this.j);
        }

        public void requestSetVolume(int i) {
            g.a();
            g.i.requestSetVolume(this, Math.min(this.p, Math.max(0, i)));
        }

        public void requestUpdateVolume(int i) {
            g.a();
            if (i != 0) {
                g.i.requestUpdateVolume(this, i);
            }
        }

        public void select() {
            g.a();
            g.i.s(this, 3);
        }

        public void sendControlRequest(@kya Intent intent, @l1b d dVar) {
            if (intent == null) {
                throw new IllegalArgumentException("intent must not be null");
            }
            g.a();
            g.i.sendControlRequest(this, intent, dVar);
        }

        public boolean supportsControlAction(@kya String str, @kya String str2) {
            if (str == null) {
                throw new IllegalArgumentException("category must not be null");
            }
            if (str2 == null) {
                throw new IllegalArgumentException("action must not be null");
            }
            g.a();
            int size = this.j.size();
            for (int i = 0; i < size; i++) {
                IntentFilter intentFilter = this.j.get(i);
                if (intentFilter.hasCategory(str) && intentFilter.hasAction(str2)) {
                    return true;
                }
            }
            return false;
        }

        public boolean supportsControlCategory(@kya String str) {
            if (str == null) {
                throw new IllegalArgumentException("category must not be null");
            }
            g.a();
            int size = this.j.size();
            for (int i = 0; i < size; i++) {
                if (this.j.get(i).hasCategory(str)) {
                    return true;
                }
            }
            return false;
        }

        public boolean supportsControlRequest(@kya Intent intent) {
            if (intent == null) {
                throw new IllegalArgumentException("intent must not be null");
            }
            g.a();
            ContentResolver contentResolver = g.i.getContentResolver();
            int size = this.j.size();
            for (int i = 0; i < size; i++) {
                if (this.j.get(i).match(contentResolver, intent, true, g.c) >= 0) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("MediaRouter.RouteInfo{ uniqueId=" + this.c + ", name=" + this.d + ", description=" + this.e + ", iconUri=" + this.f + ", enabled=" + this.g + ", connectionState=" + this.h + ", canDisconnect=" + this.i + ", playbackType=" + this.k + ", playbackStream=" + this.l + ", deviceType=" + this.m + ", volumeHandling=" + this.n + ", volume=" + this.o + ", volumeMax=" + this.p + ", presentationDisplayId=" + this.r + ", extras=" + this.s + ", settingsIntent=" + this.t + ", providerPackageName=" + this.a.getPackageName());
            if (isGroup()) {
                sb.append(", members=[");
                int size = this.v.size();
                for (int i = 0; i < size; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (this.v.get(i) != this) {
                        sb.append(this.v.get(i).getId());
                    }
                }
                sb.append(g2.l);
            }
            sb.append(" }");
            return sb.toString();
        }
    }

    public g(Context context) {
        this.a = context;
    }

    public static void a() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("The media router service must only be accessed on the application's main thread.");
        }
    }

    public static int b() {
        e eVar = i;
        if (eVar == null) {
            return 0;
        }
        return eVar.f();
    }

    public static boolean d() {
        e eVar = i;
        if (eVar == null) {
            return false;
        }
        return eVar.n();
    }

    private int findCallbackRecord(b bVar) {
        int size = this.b.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.b.get(i2).b == bVar) {
                return i2;
            }
        }
        return -1;
    }

    public static g getInstance(@kya Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        a();
        if (i == null) {
            e eVar = new e(context.getApplicationContext());
            i = eVar;
            eVar.start();
        }
        return i.getRouter(context);
    }

    @fpd({fpd.a.LIBRARY})
    public static boolean isMediaTransferEnabled() {
        e eVar = i;
        if (eVar == null) {
            return false;
        }
        return eVar.m();
    }

    public void addCallback(androidx.mediarouter.media.f fVar, b bVar) {
        addCallback(fVar, bVar, 0);
    }

    @fpd({fpd.a.LIBRARY})
    public void addMemberToDynamicGroup(i iVar) {
        a();
        i.b(iVar);
    }

    public void addProvider(@kya androidx.mediarouter.media.d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("providerInstance must not be null");
        }
        a();
        if (d) {
            StringBuilder sb = new StringBuilder();
            sb.append("addProvider: ");
            sb.append(dVar);
        }
        i.addProvider(dVar);
    }

    public void addRemoteControlClient(@kya Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("remoteControlClient must not be null");
        }
        a();
        if (d) {
            StringBuilder sb = new StringBuilder();
            sb.append("addRemoteControlClient: ");
            sb.append(obj);
        }
        i.addRemoteControlClient(obj);
    }

    @l1b
    public i c(String str) {
        a();
        return i.getRoute(str);
    }

    public i getBluetoothRoute() {
        a();
        return i.e();
    }

    @kya
    public i getDefaultRoute() {
        a();
        return i.g();
    }

    public MediaSessionCompat.Token getMediaSessionToken() {
        return i.getMediaSessionToken();
    }

    public List<h> getProviders() {
        a();
        return i.i();
    }

    @l1b
    public i8a getRouterParams() {
        a();
        return i.j();
    }

    public List<i> getRoutes() {
        a();
        return i.getRoutes();
    }

    @kya
    public i getSelectedRoute() {
        a();
        return i.k();
    }

    public boolean isRouteAvailable(@kya androidx.mediarouter.media.f fVar, int i2) {
        if (fVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        a();
        return i.isRouteAvailable(fVar, i2);
    }

    public void removeCallback(@kya b bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        a();
        if (d) {
            StringBuilder sb = new StringBuilder();
            sb.append("removeCallback: callback=");
            sb.append(bVar);
        }
        int iFindCallbackRecord = findCallbackRecord(bVar);
        if (iFindCallbackRecord >= 0) {
            this.b.remove(iFindCallbackRecord);
            i.updateDiscoveryRequest();
        }
    }

    @fpd({fpd.a.LIBRARY})
    public void removeMemberFromDynamicGroup(i iVar) {
        a();
        i.r(iVar);
    }

    public void removeProvider(@kya androidx.mediarouter.media.d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("providerInstance must not be null");
        }
        a();
        if (d) {
            StringBuilder sb = new StringBuilder();
            sb.append("removeProvider: ");
            sb.append(dVar);
        }
        i.removeProvider(dVar);
    }

    public void removeRemoteControlClient(@kya Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("remoteControlClient must not be null");
        }
        if (d) {
            StringBuilder sb = new StringBuilder();
            sb.append("removeRemoteControlClient: ");
            sb.append(obj);
        }
        i.removeRemoteControlClient(obj);
    }

    public void selectRoute(@kya i iVar) {
        if (iVar == null) {
            throw new IllegalArgumentException("route must not be null");
        }
        a();
        if (d) {
            StringBuilder sb = new StringBuilder();
            sb.append("selectRoute: ");
            sb.append(iVar);
        }
        i.s(iVar, 3);
    }

    public void setMediaSession(Object obj) {
        if (d) {
            StringBuilder sb = new StringBuilder();
            sb.append("addMediaSession: ");
            sb.append(obj);
        }
        i.setMediaSession(obj);
    }

    public void setMediaSessionCompat(MediaSessionCompat mediaSessionCompat) {
        if (d) {
            StringBuilder sb = new StringBuilder();
            sb.append("addMediaSessionCompat: ");
            sb.append(mediaSessionCompat);
        }
        i.setMediaSessionCompat(mediaSessionCompat);
    }

    @be9
    public void setOnPrepareTransferListener(@l1b f fVar) {
        a();
        i.A = fVar;
    }

    public void setRouterParams(@l1b i8a i8aVar) {
        a();
        i.t(i8aVar);
    }

    @fpd({fpd.a.LIBRARY})
    public void transferToRoute(@kya i iVar) {
        a();
        i.v(iVar);
    }

    public void unselect(int i2) {
        if (i2 < 0 || i2 > 3) {
            throw new IllegalArgumentException("Unsupported reason to unselect route");
        }
        a();
        i iVarD = i.d();
        if (i.k() != iVarD) {
            i.s(iVarD, i2);
        } else {
            e eVar = i;
            eVar.s(eVar.g(), i2);
        }
    }

    @kya
    public i updateSelectedRoute(@kya androidx.mediarouter.media.f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        a();
        if (d) {
            StringBuilder sb = new StringBuilder();
            sb.append("updateSelectedRoute: ");
            sb.append(fVar);
        }
        i iVarK = i.k();
        if (iVarK.isDefaultOrBluetooth() || iVarK.matchesSelector(fVar)) {
            return iVarK;
        }
        i iVarD = i.d();
        i.s(iVarD, 3);
        return iVarD;
    }

    public void addCallback(@kya androidx.mediarouter.media.f fVar, @kya b bVar, int i2) {
        c cVar;
        boolean z;
        if (fVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (bVar == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        a();
        if (d) {
            StringBuilder sb = new StringBuilder();
            sb.append("addCallback: selector=");
            sb.append(fVar);
            sb.append(", callback=");
            sb.append(bVar);
            sb.append(", flags=");
            sb.append(Integer.toHexString(i2));
        }
        int iFindCallbackRecord = findCallbackRecord(bVar);
        if (iFindCallbackRecord < 0) {
            cVar = new c(this, bVar);
            this.b.add(cVar);
        } else {
            cVar = this.b.get(iFindCallbackRecord);
        }
        boolean z2 = true;
        if (i2 != cVar.d) {
            cVar.d = i2;
            z = true;
        } else {
            z = false;
        }
        if (cVar.c.contains(fVar)) {
            z2 = z;
        } else {
            cVar.c = new androidx.mediarouter.media.f.a(cVar.c).addSelector(fVar).build();
        }
        if (z2) {
            i.updateDiscoveryRequest();
        }
    }
}
