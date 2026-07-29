package androidx.mediarouter.media;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.media.AudioManager;
import android.view.Display;
import androidx.mediarouter.R;
import defpackage.d7a;
import defpackage.r0a;
import defpackage.smd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q extends androidx.mediarouter.media.d {
    public static final String L = "SystemMediaRouteProvider";
    public static final String M = "android";
    public static final String N = "DEFAULT_ROUTE";

    @smd(24)
    public static class a extends d {
        public a(Context context, f fVar) {
            super(context, fVar);
        }

        @Override // androidx.mediarouter.media.q.d, androidx.mediarouter.media.q.c, androidx.mediarouter.media.q.b
        public void m(b.C0177b c0177b, androidx.mediarouter.media.c.a aVar) {
            super.m(c0177b, aVar);
            aVar.setDeviceType(i.a.getDeviceType(c0177b.a));
        }
    }

    @smd(16)
    public static class b extends q implements j.a, j.i {
        public static final ArrayList<IntentFilter> o1;
        public static final ArrayList<IntentFilter> p1;
        public final f Q;
        public final Object X;
        public final Object Y;
        public final Object Z;
        public final Object g1;
        public int h1;
        public boolean i1;
        public boolean j1;
        public final ArrayList<C0177b> k1;
        public final ArrayList<c> l1;
        public j.g m1;
        public j.c n1;

        public static final class a extends androidx.mediarouter.media.d.e {
            public final Object a;

            public a(Object obj) {
                this.a = obj;
            }

            @Override // androidx.mediarouter.media.d.e
            public void onSetVolume(int i) {
                j.f.requestSetVolume(this.a, i);
            }

            @Override // androidx.mediarouter.media.d.e
            public void onUpdateVolume(int i) {
                j.f.requestUpdateVolume(this.a, i);
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.media.q$b$b, reason: collision with other inner class name */
        public static final class C0177b {
            public final Object a;
            public final String b;
            public androidx.mediarouter.media.c c;

            public C0177b(Object obj, String str) {
                this.a = obj;
                this.b = str;
            }
        }

        public static final class c {
            public final g.i a;
            public final Object b;

            public c(g.i iVar, Object obj) {
                this.a = iVar;
                this.b = obj;
            }
        }

        static {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addCategory(r0a.a);
            ArrayList<IntentFilter> arrayList = new ArrayList<>();
            o1 = arrayList;
            arrayList.add(intentFilter);
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addCategory(r0a.b);
            ArrayList<IntentFilter> arrayList2 = new ArrayList<>();
            p1 = arrayList2;
            arrayList2.add(intentFilter2);
        }

        public b(Context context, f fVar) {
            super(context);
            this.k1 = new ArrayList<>();
            this.l1 = new ArrayList<>();
            this.Q = fVar;
            Object mediaRouter = j.getMediaRouter(context);
            this.X = mediaRouter;
            this.Y = f();
            this.Z = g();
            this.g1 = j.createRouteCategory(mediaRouter, context.getResources().getString(R.string.mr_user_route_category_name), false);
            updateSystemRoutes();
        }

        private boolean addSystemRouteNoPublish(Object obj) {
            if (l(obj) != null || h(obj) >= 0) {
                return false;
            }
            C0177b c0177b = new C0177b(obj, assignRouteId(obj));
            q(c0177b);
            this.k1.add(c0177b);
            return true;
        }

        private String assignRouteId(Object obj) {
            String str = d() == obj ? q.N : String.format(Locale.US, "ROUTE_%08x", Integer.valueOf(k(obj).hashCode()));
            if (i(str) < 0) {
                return str;
            }
            int i = 2;
            while (true) {
                String str2 = String.format(Locale.US, "%s_%d", str, Integer.valueOf(i));
                if (i(str2) < 0) {
                    return str2;
                }
                i++;
            }
        }

        private void updateSystemRoutes() {
            p();
            Iterator it = j.getRoutes(this.X).iterator();
            boolean zAddSystemRouteNoPublish = false;
            while (it.hasNext()) {
                zAddSystemRouteNoPublish |= addSystemRouteNoPublish(it.next());
            }
            if (zAddSystemRouteNoPublish) {
                n();
            }
        }

        @Override // androidx.mediarouter.media.q
        public Object d() {
            if (this.n1 == null) {
                this.n1 = new j.c();
            }
            return this.n1.getDefaultRoute(this.X);
        }

        @Override // androidx.mediarouter.media.q
        public Object e(g.i iVar) {
            int i;
            if (iVar != null && (i = i(iVar.b())) >= 0) {
                return this.k1.get(i).a;
            }
            return null;
        }

        public Object f() {
            return j.createCallback(this);
        }

        public Object g() {
            return j.createVolumeCallback(this);
        }

        public int h(Object obj) {
            int size = this.k1.size();
            for (int i = 0; i < size; i++) {
                if (this.k1.get(i).a == obj) {
                    return i;
                }
            }
            return -1;
        }

        public int i(String str) {
            int size = this.k1.size();
            for (int i = 0; i < size; i++) {
                if (this.k1.get(i).b.equals(str)) {
                    return i;
                }
            }
            return -1;
        }

        public int j(g.i iVar) {
            int size = this.l1.size();
            for (int i = 0; i < size; i++) {
                if (this.l1.get(i).a == iVar) {
                    return i;
                }
            }
            return -1;
        }

        public String k(Object obj) {
            CharSequence name = j.f.getName(obj, getContext());
            return name != null ? name.toString() : "";
        }

        public c l(Object obj) {
            Object tag = j.f.getTag(obj);
            if (tag instanceof c) {
                return (c) tag;
            }
            return null;
        }

        public void m(C0177b c0177b, androidx.mediarouter.media.c.a aVar) {
            int supportedTypes = j.f.getSupportedTypes(c0177b.a);
            if ((supportedTypes & 1) != 0) {
                aVar.addControlFilters(o1);
            }
            if ((supportedTypes & 2) != 0) {
                aVar.addControlFilters(p1);
            }
            aVar.setPlaybackType(j.f.getPlaybackType(c0177b.a));
            aVar.setPlaybackStream(j.f.getPlaybackStream(c0177b.a));
            aVar.setVolume(j.f.getVolume(c0177b.a));
            aVar.setVolumeMax(j.f.getVolumeMax(c0177b.a));
            aVar.setVolumeHandling(j.f.getVolumeHandling(c0177b.a));
        }

        public void n() {
            androidx.mediarouter.media.e.a aVar = new androidx.mediarouter.media.e.a();
            int size = this.k1.size();
            for (int i = 0; i < size; i++) {
                aVar.addRoute(this.k1.get(i).c);
            }
            setDescriptor(aVar.build());
        }

        public void o(Object obj) {
            if (this.m1 == null) {
                this.m1 = new j.g();
            }
            this.m1.selectRoute(this.X, 8388611, obj);
        }

        @Override // androidx.mediarouter.media.d
        public androidx.mediarouter.media.d.e onCreateRouteController(String str) {
            int i = i(str);
            if (i >= 0) {
                return new a(this.k1.get(i).a);
            }
            return null;
        }

        @Override // androidx.mediarouter.media.d
        public void onDiscoveryRequestChanged(d7a d7aVar) {
            boolean zIsActiveScan;
            int i = 0;
            if (d7aVar != null) {
                List<String> controlCategories = d7aVar.getSelector().getControlCategories();
                int size = controlCategories.size();
                int i2 = 0;
                while (i < size) {
                    String str = controlCategories.get(i);
                    if (str.equals(r0a.a)) {
                        i2 |= 1;
                    } else {
                        i2 = str.equals(r0a.b) ? i2 | 2 : i2 | 8388608;
                    }
                    i++;
                }
                zIsActiveScan = d7aVar.isActiveScan();
                i = i2;
            } else {
                zIsActiveScan = false;
            }
            if (this.h1 == i && this.i1 == zIsActiveScan) {
                return;
            }
            this.h1 = i;
            this.i1 = zIsActiveScan;
            updateSystemRoutes();
        }

        @Override // androidx.mediarouter.media.j.a
        public void onRouteAdded(Object obj) {
            if (addSystemRouteNoPublish(obj)) {
                n();
            }
        }

        @Override // androidx.mediarouter.media.j.a
        public void onRouteChanged(Object obj) {
            int iH;
            if (l(obj) != null || (iH = h(obj)) < 0) {
                return;
            }
            q(this.k1.get(iH));
            n();
        }

        @Override // androidx.mediarouter.media.j.a
        public void onRouteGrouped(Object obj, Object obj2, int i) {
        }

        @Override // androidx.mediarouter.media.j.a
        public void onRouteRemoved(Object obj) {
            int iH;
            if (l(obj) != null || (iH = h(obj)) < 0) {
                return;
            }
            this.k1.remove(iH);
            n();
        }

        @Override // androidx.mediarouter.media.j.a
        public void onRouteSelected(int i, Object obj) {
            if (obj != j.getSelectedRoute(this.X, 8388611)) {
                return;
            }
            c cVarL = l(obj);
            if (cVarL != null) {
                cVarL.a.select();
                return;
            }
            int iH = h(obj);
            if (iH >= 0) {
                this.Q.onSystemRouteSelectedByDescriptorId(this.k1.get(iH).b);
            }
        }

        @Override // androidx.mediarouter.media.j.a
        public void onRouteUngrouped(Object obj, Object obj2) {
        }

        @Override // androidx.mediarouter.media.j.a
        public void onRouteUnselected(int i, Object obj) {
        }

        @Override // androidx.mediarouter.media.j.a
        public void onRouteVolumeChanged(Object obj) {
            int iH;
            if (l(obj) != null || (iH = h(obj)) < 0) {
                return;
            }
            C0177b c0177b = this.k1.get(iH);
            int volume = j.f.getVolume(obj);
            if (volume != c0177b.c.getVolume()) {
                c0177b.c = new androidx.mediarouter.media.c.a(c0177b.c).setVolume(volume).build();
                n();
            }
        }

        @Override // androidx.mediarouter.media.q
        public void onSyncRouteAdded(g.i iVar) {
            if (iVar.getProviderInstance() == this) {
                int iH = h(j.getSelectedRoute(this.X, 8388611));
                if (iH < 0 || !this.k1.get(iH).b.equals(iVar.b())) {
                    return;
                }
                iVar.select();
                return;
            }
            Object objCreateUserRoute = j.createUserRoute(this.X, this.g1);
            c cVar = new c(iVar, objCreateUserRoute);
            j.f.setTag(objCreateUserRoute, cVar);
            j.h.setVolumeCallback(objCreateUserRoute, this.Z);
            r(cVar);
            this.l1.add(cVar);
            j.addUserRoute(this.X, objCreateUserRoute);
        }

        @Override // androidx.mediarouter.media.q
        public void onSyncRouteChanged(g.i iVar) {
            int iJ;
            if (iVar.getProviderInstance() == this || (iJ = j(iVar)) < 0) {
                return;
            }
            r(this.l1.get(iJ));
        }

        @Override // androidx.mediarouter.media.q
        public void onSyncRouteRemoved(g.i iVar) {
            int iJ;
            if (iVar.getProviderInstance() == this || (iJ = j(iVar)) < 0) {
                return;
            }
            c cVarRemove = this.l1.remove(iJ);
            j.f.setTag(cVarRemove.b, null);
            j.h.setVolumeCallback(cVarRemove.b, null);
            j.removeUserRoute(this.X, cVarRemove.b);
        }

        @Override // androidx.mediarouter.media.q
        public void onSyncRouteSelected(g.i iVar) {
            if (iVar.isSelected()) {
                if (iVar.getProviderInstance() != this) {
                    int iJ = j(iVar);
                    if (iJ >= 0) {
                        o(this.l1.get(iJ).b);
                        return;
                    }
                    return;
                }
                int i = i(iVar.b());
                if (i >= 0) {
                    o(this.k1.get(i).a);
                }
            }
        }

        @Override // androidx.mediarouter.media.j.i
        public void onVolumeSetRequest(Object obj, int i) {
            c cVarL = l(obj);
            if (cVarL != null) {
                cVarL.a.requestSetVolume(i);
            }
        }

        @Override // androidx.mediarouter.media.j.i
        public void onVolumeUpdateRequest(Object obj, int i) {
            c cVarL = l(obj);
            if (cVarL != null) {
                cVarL.a.requestUpdateVolume(i);
            }
        }

        public void p() {
            if (this.j1) {
                this.j1 = false;
                j.removeCallback(this.X, this.Y);
            }
            int i = this.h1;
            if (i != 0) {
                this.j1 = true;
                j.addCallback(this.X, i, this.Y);
            }
        }

        public void q(C0177b c0177b) {
            androidx.mediarouter.media.c.a aVar = new androidx.mediarouter.media.c.a(c0177b.b, k(c0177b.a));
            m(c0177b, aVar);
            c0177b.c = aVar.build();
        }

        public void r(c cVar) {
            j.h.setName(cVar.b, cVar.a.getName());
            j.h.setPlaybackType(cVar.b, cVar.a.getPlaybackType());
            j.h.setPlaybackStream(cVar.b, cVar.a.getPlaybackStream());
            j.h.setVolume(cVar.b, cVar.a.getVolume());
            j.h.setVolumeMax(cVar.b, cVar.a.getVolumeMax());
            j.h.setVolumeHandling(cVar.b, cVar.a.getVolumeHandling());
        }
    }

    @smd(17)
    public static class c extends b implements k.b {
        public k.a q1;
        public k.d r1;

        public c(Context context, f fVar) {
            super(context, fVar);
        }

        @Override // androidx.mediarouter.media.q.b
        public Object f() {
            return k.createCallback(this);
        }

        @Override // androidx.mediarouter.media.q.b
        public void m(b.C0177b c0177b, androidx.mediarouter.media.c.a aVar) {
            super.m(c0177b, aVar);
            if (!k.e.isEnabled(c0177b.a)) {
                aVar.setEnabled(false);
            }
            if (s(c0177b)) {
                aVar.setConnectionState(1);
            }
            Display presentationDisplay = k.e.getPresentationDisplay(c0177b.a);
            if (presentationDisplay != null) {
                aVar.setPresentationDisplayId(presentationDisplay.getDisplayId());
            }
        }

        @Override // androidx.mediarouter.media.k.b
        public void onRoutePresentationDisplayChanged(Object obj) {
            int iH = h(obj);
            if (iH >= 0) {
                b.C0177b c0177b = this.k1.get(iH);
                Display presentationDisplay = k.e.getPresentationDisplay(obj);
                int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
                if (displayId != c0177b.c.getPresentationDisplayId()) {
                    c0177b.c = new androidx.mediarouter.media.c.a(c0177b.c).setPresentationDisplayId(displayId).build();
                    n();
                }
            }
        }

        @Override // androidx.mediarouter.media.q.b
        public void p() {
            super.p();
            if (this.q1 == null) {
                this.q1 = new k.a(getContext(), getHandler());
            }
            this.q1.setActiveScanRouteTypes(this.i1 ? this.h1 : 0);
        }

        public boolean s(b.C0177b c0177b) {
            if (this.r1 == null) {
                this.r1 = new k.d();
            }
            return this.r1.isConnecting(c0177b.a);
        }
    }

    @smd(18)
    public static class d extends c {
        public d(Context context, f fVar) {
            super(context, fVar);
        }

        @Override // androidx.mediarouter.media.q.b, androidx.mediarouter.media.q
        public Object d() {
            return l.getDefaultRoute(this.X);
        }

        @Override // androidx.mediarouter.media.q.c, androidx.mediarouter.media.q.b
        public void m(b.C0177b c0177b, androidx.mediarouter.media.c.a aVar) {
            super.m(c0177b, aVar);
            CharSequence description = l.a.getDescription(c0177b.a);
            if (description != null) {
                aVar.setDescription(description.toString());
            }
        }

        @Override // androidx.mediarouter.media.q.b
        public void o(Object obj) {
            j.selectRoute(this.X, 8388611, obj);
        }

        @Override // androidx.mediarouter.media.q.c, androidx.mediarouter.media.q.b
        public void p() {
            if (this.j1) {
                j.removeCallback(this.X, this.Y);
            }
            this.j1 = true;
            l.addCallback(this.X, this.h1, this.Y, (this.i1 ? 1 : 0) | 2);
        }

        @Override // androidx.mediarouter.media.q.b
        public void r(b.c cVar) {
            super.r(cVar);
            l.b.setDescription(cVar.b, cVar.a.getDescription());
        }

        @Override // androidx.mediarouter.media.q.c
        public boolean s(b.C0177b c0177b) {
            return l.a.isConnecting(c0177b.a);
        }
    }

    public static class e extends q {
        public static final int Z = 3;
        public static final ArrayList<IntentFilter> g1;
        public final AudioManager Q;
        public final b X;
        public int Y;

        public final class a extends androidx.mediarouter.media.d.e {
            public a() {
            }

            @Override // androidx.mediarouter.media.d.e
            public void onSetVolume(int i) {
                e.this.Q.setStreamVolume(3, i, 0);
                e.this.f();
            }

            @Override // androidx.mediarouter.media.d.e
            public void onUpdateVolume(int i) {
                int streamVolume = e.this.Q.getStreamVolume(3);
                if (Math.min(e.this.Q.getStreamMaxVolume(3), Math.max(0, i + streamVolume)) != streamVolume) {
                    e.this.Q.setStreamVolume(3, streamVolume, 0);
                }
                e.this.f();
            }
        }

        public final class b extends BroadcastReceiver {
            public static final String b = "android.media.VOLUME_CHANGED_ACTION";
            public static final String c = "android.media.EXTRA_VOLUME_STREAM_TYPE";
            public static final String d = "android.media.EXTRA_VOLUME_STREAM_VALUE";

            public b() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                int intExtra;
                if (intent.getAction().equals("android.media.VOLUME_CHANGED_ACTION") && intent.getIntExtra(c, -1) == 3 && (intExtra = intent.getIntExtra(d, -1)) >= 0) {
                    e eVar = e.this;
                    if (intExtra != eVar.Y) {
                        eVar.f();
                    }
                }
            }
        }

        static {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addCategory(r0a.a);
            intentFilter.addCategory(r0a.b);
            ArrayList<IntentFilter> arrayList = new ArrayList<>();
            g1 = arrayList;
            arrayList.add(intentFilter);
        }

        public e(Context context) {
            super(context);
            this.Y = -1;
            this.Q = (AudioManager) context.getSystemService("audio");
            b bVar = new b();
            this.X = bVar;
            context.registerReceiver(bVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            f();
        }

        public void f() {
            Resources resources = getContext().getResources();
            int streamMaxVolume = this.Q.getStreamMaxVolume(3);
            this.Y = this.Q.getStreamVolume(3);
            setDescriptor(new androidx.mediarouter.media.e.a().addRoute(new androidx.mediarouter.media.c.a(q.N, resources.getString(R.string.mr_system_route_name)).addControlFilters(g1).setPlaybackStream(3).setPlaybackType(0).setVolumeHandling(1).setVolumeMax(streamMaxVolume).setVolume(this.Y).build()).build());
        }

        @Override // androidx.mediarouter.media.d
        public androidx.mediarouter.media.d.e onCreateRouteController(String str) {
            if (str.equals(q.N)) {
                return new a();
            }
            return null;
        }
    }

    public interface f {
        void onSystemRouteSelectedByDescriptorId(String str);
    }

    public q(Context context) {
        super(context, new androidx.mediarouter.media.d.C0169d(new ComponentName("android", q.class.getName())));
    }

    public static q obtain(Context context, f fVar) {
        return new a(context, fVar);
    }

    public Object d() {
        return null;
    }

    public Object e(g.i iVar) {
        return null;
    }

    public void onSyncRouteAdded(g.i iVar) {
    }

    public void onSyncRouteChanged(g.i iVar) {
    }

    public void onSyncRouteRemoved(g.i iVar) {
    }

    public void onSyncRouteSelected(g.i iVar) {
    }
}
