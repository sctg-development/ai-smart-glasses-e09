package androidx.mediarouter.media;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import androidx.mediarouter.media.c;
import androidx.mediarouter.media.d;
import defpackage.d7a;
import defpackage.f7a;
import defpackage.gx2;
import defpackage.kya;
import defpackage.mkh;
import defpackage.nrf;
import defpackage.smd;
import defpackage.t60;
import defpackage.w3b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MediaRouteProviderService extends Service {
    public static final String F = "android.media.MediaRouteProviderService";
    public static final int H = 1;
    public final e a;
    public final Messenger b;
    public final d c;
    public final androidx.mediarouter.media.d.a d;
    public androidx.mediarouter.media.d e;
    public final a f;
    public static final String m = "MediaRouteProviderSrv";
    public static final boolean C = Log.isLoggable(m, 3);

    public interface a {
        void attachBaseContext(Context context);

        androidx.mediarouter.media.d.a getProviderCallback();

        boolean onAddMemberRoute(Messenger messenger, int i, int i2, String str);

        IBinder onBind(Intent intent);

        void onBinderDied(Messenger messenger);

        boolean onCreateDynamicGroupRouteController(Messenger messenger, int i, int i2, String str);

        boolean onCreateRouteController(Messenger messenger, int i, int i2, String str, String str2);

        boolean onRegisterClient(Messenger messenger, int i, int i2, String str);

        boolean onReleaseRouteController(Messenger messenger, int i, int i2);

        boolean onRemoveMemberRoute(Messenger messenger, int i, int i2, String str);

        boolean onRouteControlRequest(Messenger messenger, int i, int i2, Intent intent);

        boolean onSelectRoute(Messenger messenger, int i, int i2);

        boolean onSetDiscoveryRequest(Messenger messenger, int i, d7a d7aVar);

        boolean onSetRouteVolume(Messenger messenger, int i, int i2, int i3);

        boolean onUnregisterClient(Messenger messenger, int i);

        boolean onUnselectRoute(Messenger messenger, int i, int i2, int i3);

        boolean onUpdateMemberRoutes(Messenger messenger, int i, int i2, List<String> list);

        boolean onUpdateRouteVolume(Messenger messenger, int i, int i2, int i3);
    }

    @smd(api = 30)
    public static class b extends c {
        public androidx.mediarouter.media.b e;
        public final androidx.mediarouter.media.d.b.e f;

        public class a extends c.b {
            public static final long l = 5000;
            public final Map<String, androidx.mediarouter.media.d.e> h;
            public final Handler i;
            public final Map<String, Integer> j;

            public a(Messenger messenger, int i, String str) {
                super(messenger, i, str);
                this.h = new t60();
                this.i = new Handler(Looper.getMainLooper());
                if (i < 4) {
                    this.j = new t60();
                } else {
                    this.j = Collections.emptyMap();
                }
            }

            private void disableRouteForReleasedRouteController(final String str, int i) {
                this.j.put(str, Integer.valueOf(i));
                this.i.postDelayed(new Runnable() { // from class: i7a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$disableRouteForReleasedRouteController$0(str);
                    }
                }, 5000L);
                d();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: enableRouteForReleasedRouteController, reason: merged with bridge method [inline-methods] */
            public void lambda$disableRouteForReleasedRouteController$0(String str) {
                if (this.j.remove(str) == null) {
                    return;
                }
                d();
            }

            @Override // androidx.mediarouter.media.MediaRouteProviderService.c.b
            public void a(androidx.mediarouter.media.d.b bVar, androidx.mediarouter.media.c cVar, Collection<androidx.mediarouter.media.d.b.C0167d> collection) {
                super.a(bVar, cVar, collection);
                androidx.mediarouter.media.b bVar2 = b.this.e;
                if (bVar2 != null) {
                    bVar2.setDynamicRouteDescriptor(bVar, cVar, collection);
                }
            }

            public void c(androidx.mediarouter.media.d.e eVar, String str) {
                int iFindControllerIdByController = findControllerIdByController(eVar);
                releaseRouteController(iFindControllerIdByController);
                if (this.b < 4) {
                    disableRouteForReleasedRouteController(str, iFindControllerIdByController);
                    return;
                }
                if (iFindControllerIdByController >= 0) {
                    MediaRouteProviderService.f(this.a, 8, 0, iFindControllerIdByController, null, null);
                    return;
                }
                Log.w(MediaRouteProviderService.m, "releaseControllerByProvider: Can't find the controller. route ID=" + str);
            }

            @Override // androidx.mediarouter.media.MediaRouteProviderService.c.b
            public Bundle createDescriptorBundle(androidx.mediarouter.media.e eVar) {
                if (this.j.isEmpty()) {
                    return super.createDescriptorBundle(eVar);
                }
                ArrayList arrayList = new ArrayList();
                for (androidx.mediarouter.media.c cVar : eVar.getRoutes()) {
                    if (this.j.containsKey(cVar.getId())) {
                        arrayList.add(new androidx.mediarouter.media.c.a(cVar).setEnabled(false).build());
                    } else {
                        arrayList.add(cVar);
                    }
                }
                return super.createDescriptorBundle(new androidx.mediarouter.media.e.a(eVar).a(arrayList).build());
            }

            @Override // androidx.mediarouter.media.MediaRouteProviderService.c.b
            public Bundle createDynamicGroupRouteController(String str, int i) {
                Bundle bundleCreateDynamicGroupRouteController = super.createDynamicGroupRouteController(str, i);
                if (bundleCreateDynamicGroupRouteController != null && this.c != null) {
                    b.this.e.f(this, this.e.get(i), i, this.c, str);
                }
                return bundleCreateDynamicGroupRouteController;
            }

            @Override // androidx.mediarouter.media.MediaRouteProviderService.c.b
            public boolean createRouteController(String str, String str2, int i) {
                androidx.mediarouter.media.d.e eVar = this.h.get(str);
                if (eVar != null) {
                    this.e.put(i, eVar);
                    return true;
                }
                boolean zCreateRouteController = super.createRouteController(str, str2, i);
                if (str2 == null && zCreateRouteController && this.c != null) {
                    b.this.e.f(this, this.e.get(i), i, this.c, str);
                }
                if (zCreateRouteController) {
                    this.h.put(str, this.e.get(i));
                }
                return zCreateRouteController;
            }

            public void d() {
                androidx.mediarouter.media.e descriptor = b.this.getService().getMediaRouteProvider().getDescriptor();
                if (descriptor != null) {
                    MediaRouteProviderService.f(this.a, 5, 0, 0, createDescriptorBundle(descriptor), null);
                }
            }

            public androidx.mediarouter.media.d.e findControllerByRouteId(String str) {
                return this.h.get(str);
            }

            public int findControllerIdByController(androidx.mediarouter.media.d.e eVar) {
                int iIndexOfValue = this.e.indexOfValue(eVar);
                if (iIndexOfValue < 0) {
                    return -1;
                }
                return this.e.keyAt(iIndexOfValue);
            }

            @Override // androidx.mediarouter.media.MediaRouteProviderService.c.b
            public boolean releaseRouteController(int i) {
                b.this.e.g(i);
                androidx.mediarouter.media.d.e eVar = this.e.get(i);
                if (eVar != null) {
                    for (Map.Entry<String, androidx.mediarouter.media.d.e> entry : this.h.entrySet()) {
                        if (entry.getValue() == eVar) {
                            this.h.remove(entry.getKey());
                            break;
                        }
                    }
                }
                for (Map.Entry<String, Integer> entry2 : this.j.entrySet()) {
                    if (entry2.getValue().intValue() == i) {
                        lambda$disableRouteForReleasedRouteController$0(entry2.getKey());
                        break;
                    }
                }
                return super.releaseRouteController(i);
            }
        }

        public b(MediaRouteProviderService mediaRouteProviderService) {
            super(mediaRouteProviderService);
            this.f = new androidx.mediarouter.media.d.b.e() { // from class: h7a
                @Override // androidx.mediarouter.media.d.b.e
                public final void onRoutesChanged(d.b bVar, c cVar, Collection collection) {
                    this.a.lambda$new$0(bVar, cVar, collection);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(androidx.mediarouter.media.d.b bVar, androidx.mediarouter.media.c cVar, Collection collection) {
            this.e.setDynamicRouteDescriptor(bVar, cVar, collection);
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.c
        public c.b a(Messenger messenger, int i, String str) {
            return new a(messenger, i, str);
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.c, androidx.mediarouter.media.MediaRouteProviderService.a
        public void attachBaseContext(Context context) {
            androidx.mediarouter.media.b bVar = this.e;
            if (bVar != null) {
                bVar.attachBaseContext(context);
            }
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.c
        public void c(androidx.mediarouter.media.e eVar) {
            super.c(eVar);
            this.e.setProviderDescriptor(eVar);
        }

        public void g(androidx.mediarouter.media.d.b bVar) {
            bVar.a(gx2.getMainExecutor(this.a.getApplicationContext()), this.f);
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.c, androidx.mediarouter.media.MediaRouteProviderService.a
        public IBinder onBind(Intent intent) {
            this.a.b();
            if (this.e == null) {
                this.e = new androidx.mediarouter.media.b(this);
                if (this.a.getBaseContext() != null) {
                    this.e.attachBaseContext(this.a);
                }
            }
            IBinder iBinderOnBind = super.onBind(intent);
            return iBinderOnBind != null ? iBinderOnBind : this.e.onBind(intent);
        }
    }

    public static class c implements a {
        public final MediaRouteProviderService a;
        public final ArrayList<b> b = new ArrayList<>();
        public d7a c;
        public d7a d;

        public class a extends g.d {
            public final /* synthetic */ b a;
            public final /* synthetic */ int b;
            public final /* synthetic */ Intent c;
            public final /* synthetic */ Messenger d;
            public final /* synthetic */ int e;

            public a(b bVar, int i, Intent intent, Messenger messenger, int i2) {
                this.a = bVar;
                this.b = i;
                this.c = intent;
                this.d = messenger;
                this.e = i2;
            }

            @Override // androidx.mediarouter.media.g.d
            public void onError(String str, Bundle bundle) {
                if (MediaRouteProviderService.C) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.a);
                    sb.append(": Route control request failed, controllerId=");
                    sb.append(this.b);
                    sb.append(", intent=");
                    sb.append(this.c);
                    sb.append(", error=");
                    sb.append(str);
                    sb.append(", data=");
                    sb.append(bundle);
                }
                if (c.this.b(this.d) >= 0) {
                    if (str == null) {
                        MediaRouteProviderService.f(this.d, 4, this.e, 0, bundle, null);
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("error", str);
                    MediaRouteProviderService.f(this.d, 4, this.e, 0, bundle, bundle2);
                }
            }

            @Override // androidx.mediarouter.media.g.d
            public void onResult(Bundle bundle) {
                if (MediaRouteProviderService.C) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.a);
                    sb.append(": Route control request succeeded, controllerId=");
                    sb.append(this.b);
                    sb.append(", intent=");
                    sb.append(this.c);
                    sb.append(", data=");
                    sb.append(bundle);
                }
                if (c.this.b(this.d) >= 0) {
                    MediaRouteProviderService.f(this.d, 3, this.e, 0, bundle, null);
                }
            }
        }

        public class b implements IBinder.DeathRecipient {
            public final Messenger a;
            public final int b;
            public final String c;
            public d7a d;
            public final SparseArray<androidx.mediarouter.media.d.e> e = new SparseArray<>();
            public final androidx.mediarouter.media.d.b.e f = new a();

            public class a implements androidx.mediarouter.media.d.b.e {
                public a() {
                }

                @Override // androidx.mediarouter.media.d.b.e
                public void onRoutesChanged(@kya androidx.mediarouter.media.d.b bVar, @kya androidx.mediarouter.media.c cVar, @kya Collection<androidx.mediarouter.media.d.b.C0167d> collection) {
                    b.this.a(bVar, cVar, collection);
                }
            }

            public b(Messenger messenger, int i, String str) {
                this.a = messenger;
                this.b = i;
                this.c = str;
            }

            public void a(androidx.mediarouter.media.d.b bVar, androidx.mediarouter.media.c cVar, Collection<androidx.mediarouter.media.d.b.C0167d> collection) {
                int iIndexOfValue = this.e.indexOfValue(bVar);
                if (iIndexOfValue < 0) {
                    Log.w(MediaRouteProviderService.m, "Ignoring unknown dynamic group route controller: " + bVar);
                    return;
                }
                int iKeyAt = this.e.keyAt(iIndexOfValue);
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                Iterator<androidx.mediarouter.media.d.b.C0167d> it = collection.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().b());
                }
                Bundle bundle = new Bundle();
                if (cVar != null) {
                    bundle.putParcelable(f7a.x, cVar.asBundle());
                }
                bundle.putParcelableArrayList(f7a.y, arrayList);
                MediaRouteProviderService.f(this.a, 7, 0, iKeyAt, bundle, null);
            }

            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                c.this.a.c.obtainMessage(1, this.a).sendToTarget();
            }

            public Bundle createDescriptorBundle(androidx.mediarouter.media.e eVar) {
                return MediaRouteProviderService.a(eVar, this.b);
            }

            public Bundle createDynamicGroupRouteController(String str, int i) {
                androidx.mediarouter.media.d.b bVarOnCreateDynamicGroupRouteController;
                if (this.e.indexOfKey(i) >= 0 || (bVarOnCreateDynamicGroupRouteController = c.this.a.getMediaRouteProvider().onCreateDynamicGroupRouteController(str)) == null) {
                    return null;
                }
                bVarOnCreateDynamicGroupRouteController.a(gx2.getMainExecutor(c.this.a.getApplicationContext()), this.f);
                this.e.put(i, bVarOnCreateDynamicGroupRouteController);
                Bundle bundle = new Bundle();
                bundle.putString(f7a.v, bVarOnCreateDynamicGroupRouteController.getGroupableSelectionTitle());
                bundle.putString(f7a.w, bVarOnCreateDynamicGroupRouteController.getTransferableSectionTitle());
                return bundle;
            }

            public boolean createRouteController(String str, String str2, int i) {
                if (this.e.indexOfKey(i) >= 0) {
                    return false;
                }
                androidx.mediarouter.media.d.e eVarOnCreateRouteController = str2 == null ? c.this.a.getMediaRouteProvider().onCreateRouteController(str) : c.this.a.getMediaRouteProvider().onCreateRouteController(str, str2);
                if (eVarOnCreateRouteController == null) {
                    return false;
                }
                this.e.put(i, eVarOnCreateRouteController);
                return true;
            }

            public void dispose() {
                int size = this.e.size();
                for (int i = 0; i < size; i++) {
                    this.e.valueAt(i).onRelease();
                }
                this.e.clear();
                this.a.getBinder().unlinkToDeath(this, 0);
                setDiscoveryRequest(null);
            }

            public androidx.mediarouter.media.d.e getRouteController(int i) {
                return this.e.get(i);
            }

            public boolean hasMessenger(Messenger messenger) {
                return this.a.getBinder() == messenger.getBinder();
            }

            public boolean register() {
                try {
                    this.a.getBinder().linkToDeath(this, 0);
                    return true;
                } catch (RemoteException unused) {
                    binderDied();
                    return false;
                }
            }

            public boolean releaseRouteController(int i) {
                androidx.mediarouter.media.d.e eVar = this.e.get(i);
                if (eVar == null) {
                    return false;
                }
                this.e.remove(i);
                eVar.onRelease();
                return true;
            }

            public boolean setDiscoveryRequest(d7a d7aVar) {
                if (w3b.equals(this.d, d7aVar)) {
                    return false;
                }
                this.d = d7aVar;
                return c.this.e();
            }

            public String toString() {
                return MediaRouteProviderService.c(this.a);
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.media.MediaRouteProviderService$c$c, reason: collision with other inner class name */
        public class C0162c extends androidx.mediarouter.media.d.a {
            public C0162c() {
            }

            @Override // androidx.mediarouter.media.d.a
            public void onDescriptorChanged(@kya androidx.mediarouter.media.d dVar, androidx.mediarouter.media.e eVar) {
                c.this.c(eVar);
            }
        }

        public c(MediaRouteProviderService mediaRouteProviderService) {
            this.a = mediaRouteProviderService;
        }

        private b getClient(Messenger messenger) {
            int iB = b(messenger);
            if (iB >= 0) {
                return this.b.get(iB);
            }
            return null;
        }

        public b a(Messenger messenger, int i, String str) {
            return new b(messenger, i, str);
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.a
        public void attachBaseContext(Context context) {
        }

        public int b(Messenger messenger) {
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                if (this.b.get(i).hasMessenger(messenger)) {
                    return i;
                }
            }
            return -1;
        }

        public void c(androidx.mediarouter.media.e eVar) {
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                b bVar = this.b.get(i);
                MediaRouteProviderService.f(bVar.a, 5, 0, 0, bVar.createDescriptorBundle(eVar), null);
                if (MediaRouteProviderService.C) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(bVar);
                    sb.append(": Sent descriptor change event, descriptor=");
                    sb.append(eVar);
                }
            }
        }

        public boolean d(d7a d7aVar) {
            if (w3b.equals(this.d, d7aVar)) {
                return false;
            }
            this.d = d7aVar;
            return e();
        }

        public boolean e() {
            f.a aVar;
            boolean zIsActiveScan;
            d7a d7aVar = this.d;
            if (d7aVar != null) {
                zIsActiveScan = d7aVar.isActiveScan();
                aVar = new f.a(this.d.getSelector());
            } else {
                aVar = null;
                zIsActiveScan = false;
            }
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                d7a d7aVar2 = this.b.get(i).d;
                if (d7aVar2 != null && (!d7aVar2.getSelector().isEmpty() || d7aVar2.isActiveScan())) {
                    zIsActiveScan |= d7aVar2.isActiveScan();
                    if (aVar == null) {
                        aVar = new f.a(d7aVar2.getSelector());
                    } else {
                        aVar.addSelector(d7aVar2.getSelector());
                    }
                }
            }
            d7a d7aVar3 = aVar != null ? new d7a(aVar.build(), zIsActiveScan) : null;
            if (w3b.equals(this.c, d7aVar3)) {
                return false;
            }
            this.c = d7aVar3;
            this.a.getMediaRouteProvider().setDiscoveryRequest(d7aVar3);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.a
        public androidx.mediarouter.media.d.a getProviderCallback() {
            return new C0162c();
        }

        public MediaRouteProviderService getService() {
            return this.a;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.a
        public boolean onAddMemberRoute(Messenger messenger, int i, int i2, String str) {
            b client = getClient(messenger);
            if (client == null) {
                return false;
            }
            androidx.mediarouter.media.d.e routeController = client.getRouteController(i2);
            if (!(routeController instanceof androidx.mediarouter.media.d.b)) {
                return false;
            }
            ((androidx.mediarouter.media.d.b) routeController).onAddMemberRoute(str);
            if (MediaRouteProviderService.C) {
                StringBuilder sb = new StringBuilder();
                sb.append(client);
                sb.append(": Added a member route, controllerId=");
                sb.append(i2);
                sb.append(", memberId=");
                sb.append(str);
            }
            MediaRouteProviderService.e(messenger, i);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.a
        public IBinder onBind(Intent intent) {
            if (!intent.getAction().equals("android.media.MediaRouteProviderService")) {
                return null;
            }
            this.a.b();
            if (this.a.getMediaRouteProvider() != null) {
                return this.a.b.getBinder();
            }
            return null;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.a
        public void onBinderDied(Messenger messenger) {
            int iB = b(messenger);
            if (iB >= 0) {
                b bVarRemove = this.b.remove(iB);
                if (MediaRouteProviderService.C) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(bVarRemove);
                    sb.append(": Binder died");
                }
                bVarRemove.dispose();
            }
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.a
        public boolean onCreateDynamicGroupRouteController(Messenger messenger, int i, int i2, String str) {
            Bundle bundleCreateDynamicGroupRouteController;
            b client = getClient(messenger);
            if (client == null || (bundleCreateDynamicGroupRouteController = client.createDynamicGroupRouteController(str, i2)) == null) {
                return false;
            }
            if (MediaRouteProviderService.C) {
                StringBuilder sb = new StringBuilder();
                sb.append(client);
                sb.append(": Route controller created, controllerId=");
                sb.append(i2);
                sb.append(", initialMemberRouteId=");
                sb.append(str);
            }
            MediaRouteProviderService.f(messenger, 6, i, 3, bundleCreateDynamicGroupRouteController, null);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.a
        public boolean onCreateRouteController(Messenger messenger, int i, int i2, String str, String str2) {
            b client = getClient(messenger);
            if (client == null || !client.createRouteController(str, str2, i2)) {
                return false;
            }
            if (MediaRouteProviderService.C) {
                StringBuilder sb = new StringBuilder();
                sb.append(client);
                sb.append(": Route controller created, controllerId=");
                sb.append(i2);
                sb.append(", routeId=");
                sb.append(str);
                sb.append(", routeGroupId=");
                sb.append(str2);
            }
            MediaRouteProviderService.e(messenger, i);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.a
        public boolean onRegisterClient(Messenger messenger, int i, int i2, String str) {
            if (i2 < 1 || b(messenger) >= 0) {
                return false;
            }
            b bVarA = a(messenger, i2, str);
            if (!bVarA.register()) {
                return false;
            }
            this.b.add(bVarA);
            if (MediaRouteProviderService.C) {
                StringBuilder sb = new StringBuilder();
                sb.append(bVarA);
                sb.append(": Registered, version=");
                sb.append(i2);
            }
            if (i != 0) {
                MediaRouteProviderService.f(messenger, 2, i, 3, MediaRouteProviderService.a(this.a.getMediaRouteProvider().getDescriptor(), bVarA.b), null);
            }
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.a
        public boolean onReleaseRouteController(Messenger messenger, int i, int i2) {
            b client = getClient(messenger);
            if (client == null || !client.releaseRouteController(i2)) {
                return false;
            }
            if (MediaRouteProviderService.C) {
                StringBuilder sb = new StringBuilder();
                sb.append(client);
                sb.append(": Route controller released, controllerId=");
                sb.append(i2);
            }
            MediaRouteProviderService.e(messenger, i);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.a
        public boolean onRemoveMemberRoute(Messenger messenger, int i, int i2, String str) {
            b client = getClient(messenger);
            if (client == null) {
                return false;
            }
            androidx.mediarouter.media.d.e routeController = client.getRouteController(i2);
            if (!(routeController instanceof androidx.mediarouter.media.d.b)) {
                return false;
            }
            ((androidx.mediarouter.media.d.b) routeController).onRemoveMemberRoute(str);
            if (MediaRouteProviderService.C) {
                StringBuilder sb = new StringBuilder();
                sb.append(client);
                sb.append(": Removed a member route, controllerId=");
                sb.append(i2);
                sb.append(", memberId=");
                sb.append(str);
            }
            MediaRouteProviderService.e(messenger, i);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.a
        public boolean onRouteControlRequest(Messenger messenger, int i, int i2, Intent intent) {
            androidx.mediarouter.media.d.e routeController;
            b client = getClient(messenger);
            if (client == null || (routeController = client.getRouteController(i2)) == null) {
                return false;
            }
            if (!routeController.onControlRequest(intent, i != 0 ? new a(client, i2, intent, messenger, i) : null)) {
                return false;
            }
            if (!MediaRouteProviderService.C) {
                return true;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(client);
            sb.append(": Route control request delivered, controllerId=");
            sb.append(i2);
            sb.append(", intent=");
            sb.append(intent);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.a
        public boolean onSelectRoute(Messenger messenger, int i, int i2) {
            androidx.mediarouter.media.d.e routeController;
            b client = getClient(messenger);
            if (client == null || (routeController = client.getRouteController(i2)) == null) {
                return false;
            }
            routeController.onSelect();
            if (MediaRouteProviderService.C) {
                StringBuilder sb = new StringBuilder();
                sb.append(client);
                sb.append(": Route selected, controllerId=");
                sb.append(i2);
            }
            MediaRouteProviderService.e(messenger, i);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.a
        public boolean onSetDiscoveryRequest(Messenger messenger, int i, d7a d7aVar) {
            b client = getClient(messenger);
            if (client == null) {
                return false;
            }
            boolean discoveryRequest = client.setDiscoveryRequest(d7aVar);
            if (MediaRouteProviderService.C) {
                StringBuilder sb = new StringBuilder();
                sb.append(client);
                sb.append(": Set discovery request, request=");
                sb.append(d7aVar);
                sb.append(", actuallyChanged=");
                sb.append(discoveryRequest);
                sb.append(", compositeDiscoveryRequest=");
                sb.append(this.c);
            }
            MediaRouteProviderService.e(messenger, i);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.a
        public boolean onSetRouteVolume(Messenger messenger, int i, int i2, int i3) {
            androidx.mediarouter.media.d.e routeController;
            b client = getClient(messenger);
            if (client == null || (routeController = client.getRouteController(i2)) == null) {
                return false;
            }
            routeController.onSetVolume(i3);
            if (MediaRouteProviderService.C) {
                StringBuilder sb = new StringBuilder();
                sb.append(client);
                sb.append(": Route volume changed, controllerId=");
                sb.append(i2);
                sb.append(", volume=");
                sb.append(i3);
            }
            MediaRouteProviderService.e(messenger, i);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.a
        public boolean onUnregisterClient(Messenger messenger, int i) {
            int iB = b(messenger);
            if (iB < 0) {
                return false;
            }
            b bVarRemove = this.b.remove(iB);
            if (MediaRouteProviderService.C) {
                StringBuilder sb = new StringBuilder();
                sb.append(bVarRemove);
                sb.append(": Unregistered");
            }
            bVarRemove.dispose();
            MediaRouteProviderService.e(messenger, i);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.a
        public boolean onUnselectRoute(Messenger messenger, int i, int i2, int i3) {
            androidx.mediarouter.media.d.e routeController;
            b client = getClient(messenger);
            if (client == null || (routeController = client.getRouteController(i2)) == null) {
                return false;
            }
            routeController.onUnselect(i3);
            if (MediaRouteProviderService.C) {
                StringBuilder sb = new StringBuilder();
                sb.append(client);
                sb.append(": Route unselected, controllerId=");
                sb.append(i2);
            }
            MediaRouteProviderService.e(messenger, i);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.a
        public boolean onUpdateMemberRoutes(Messenger messenger, int i, int i2, List<String> list) {
            b client = getClient(messenger);
            if (client == null) {
                return false;
            }
            androidx.mediarouter.media.d.e routeController = client.getRouteController(i2);
            if (!(routeController instanceof androidx.mediarouter.media.d.b)) {
                return false;
            }
            ((androidx.mediarouter.media.d.b) routeController).onUpdateMemberRoutes(list);
            if (MediaRouteProviderService.C) {
                StringBuilder sb = new StringBuilder();
                sb.append(client);
                sb.append(": Updated list of member routes, controllerId=");
                sb.append(i2);
                sb.append(", memberIds=");
                sb.append(list);
            }
            MediaRouteProviderService.e(messenger, i);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.a
        public boolean onUpdateRouteVolume(Messenger messenger, int i, int i2, int i3) {
            androidx.mediarouter.media.d.e routeController;
            b client = getClient(messenger);
            if (client == null || (routeController = client.getRouteController(i2)) == null) {
                return false;
            }
            routeController.onUpdateVolume(i3);
            if (MediaRouteProviderService.C) {
                StringBuilder sb = new StringBuilder();
                sb.append(client);
                sb.append(": Route volume updated, controllerId=");
                sb.append(i2);
                sb.append(", delta=");
                sb.append(i3);
            }
            MediaRouteProviderService.e(messenger, i);
            return true;
        }
    }

    public final class d extends Handler {
        public d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            MediaRouteProviderService.this.f.onBinderDied((Messenger) message.obj);
        }
    }

    public static final class e extends Handler {
        public final WeakReference<MediaRouteProviderService> a;

        public e(MediaRouteProviderService mediaRouteProviderService) {
            this.a = new WeakReference<>(mediaRouteProviderService);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private boolean processMessage(int i, Messenger messenger, int i2, int i3, Object obj, Bundle bundle, String str) {
            MediaRouteProviderService mediaRouteProviderService = this.a.get();
            if (mediaRouteProviderService != null) {
                switch (i) {
                    case 1:
                        return mediaRouteProviderService.f.onRegisterClient(messenger, i2, i3, str);
                    case 2:
                        return mediaRouteProviderService.f.onUnregisterClient(messenger, i2);
                    case 3:
                        String string = bundle.getString(f7a.p);
                        String string2 = bundle.getString(f7a.q);
                        if (string != null) {
                            return mediaRouteProviderService.f.onCreateRouteController(messenger, i2, i3, string, string2);
                        }
                        break;
                    case 4:
                        return mediaRouteProviderService.f.onReleaseRouteController(messenger, i2, i3);
                    case 5:
                        return mediaRouteProviderService.f.onSelectRoute(messenger, i2, i3);
                    case 6:
                        return mediaRouteProviderService.f.onUnselectRoute(messenger, i2, i3, bundle != null ? bundle.getInt(f7a.s, 0) : 0);
                    case 7:
                        int i4 = bundle.getInt("volume", -1);
                        if (i4 >= 0) {
                            return mediaRouteProviderService.f.onSetRouteVolume(messenger, i2, i3, i4);
                        }
                        break;
                    case 8:
                        int i5 = bundle.getInt("volume", 0);
                        if (i5 != 0) {
                            return mediaRouteProviderService.f.onUpdateRouteVolume(messenger, i2, i3, i5);
                        }
                        break;
                    case 9:
                        if (obj instanceof Intent) {
                            return mediaRouteProviderService.f.onRouteControlRequest(messenger, i2, i3, (Intent) obj);
                        }
                        break;
                    case 10:
                        if (obj == null || (obj instanceof Bundle)) {
                            d7a d7aVarFromBundle = d7a.fromBundle((Bundle) obj);
                            a aVar = mediaRouteProviderService.f;
                            if (d7aVarFromBundle == null || !d7aVarFromBundle.isValid()) {
                                d7aVarFromBundle = null;
                            }
                            return aVar.onSetDiscoveryRequest(messenger, i2, d7aVarFromBundle);
                        }
                        break;
                    case 11:
                        String string3 = bundle.getString(f7a.u);
                        if (string3 != null) {
                            return mediaRouteProviderService.f.onCreateDynamicGroupRouteController(messenger, i2, i3, string3);
                        }
                        break;
                    case 12:
                        String string4 = bundle.getString(f7a.u);
                        if (string4 != null) {
                            return mediaRouteProviderService.f.onAddMemberRoute(messenger, i2, i3, string4);
                        }
                        break;
                    case 13:
                        String string5 = bundle.getString(f7a.u);
                        if (string5 != null) {
                            return mediaRouteProviderService.f.onRemoveMemberRoute(messenger, i2, i3, string5);
                        }
                        break;
                    case 14:
                        ArrayList<String> stringArrayList = bundle.getStringArrayList(f7a.t);
                        if (stringArrayList != null) {
                            return mediaRouteProviderService.f.onUpdateMemberRoutes(messenger, i2, i3, stringArrayList);
                        }
                        break;
                }
            }
            return false;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String[] packagesForUid;
            Messenger messenger = message.replyTo;
            if (!f7a.isValidRemoteMessenger(messenger)) {
                boolean z = MediaRouteProviderService.C;
                return;
            }
            int i = message.what;
            int i2 = message.arg1;
            int i3 = message.arg2;
            Object obj = message.obj;
            Bundle bundlePeekData = message.peekData();
            if (processMessage(i, messenger, i2, i3, obj, bundlePeekData, (i != 1 || (packagesForUid = this.a.get().getPackageManager().getPackagesForUid(message.sendingUid)) == null || packagesForUid.length <= 0) ? null : packagesForUid[0])) {
                return;
            }
            if (MediaRouteProviderService.C) {
                StringBuilder sb = new StringBuilder();
                sb.append(MediaRouteProviderService.c(messenger));
                sb.append(": Message failed, what=");
                sb.append(i);
                sb.append(", requestId=");
                sb.append(i2);
                sb.append(", arg=");
                sb.append(i3);
                sb.append(", obj=");
                sb.append(obj);
                sb.append(", data=");
                sb.append(bundlePeekData);
            }
            MediaRouteProviderService.d(messenger, i2);
        }
    }

    @nrf({"NewApi"})
    public MediaRouteProviderService() {
        e eVar = new e(this);
        this.a = eVar;
        this.b = new Messenger(eVar);
        this.c = new d();
        if (Build.VERSION.SDK_INT >= 30) {
            this.f = new b(this);
        } else {
            this.f = new c(this);
        }
        this.d = this.f.getProviderCallback();
    }

    @mkh
    public static Bundle a(androidx.mediarouter.media.e eVar, int i) {
        if (eVar == null) {
            return null;
        }
        androidx.mediarouter.media.e.a aVar = new androidx.mediarouter.media.e.a(eVar);
        aVar.a(null);
        if (i < 4) {
            aVar.setSupportsDynamicGroupRoute(false);
        }
        for (androidx.mediarouter.media.c cVar : eVar.getRoutes()) {
            if (i >= cVar.getMinClientVersion() && i <= cVar.getMaxClientVersion()) {
                aVar.addRoute(cVar);
            }
        }
        return aVar.build().asBundle();
    }

    public static String c(Messenger messenger) {
        return "Client connection " + messenger.getBinder().toString();
    }

    public static void d(Messenger messenger, int i) {
        if (i != 0) {
            f(messenger, 0, i, 0, null, null);
        }
    }

    public static void e(Messenger messenger, int i) {
        if (i != 0) {
            f(messenger, 1, i, 0, null, null);
        }
    }

    public static void f(Messenger messenger, int i, int i2, int i3, Object obj, Bundle bundle) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.arg1 = i2;
        messageObtain.arg2 = i3;
        messageObtain.obj = obj;
        messageObtain.setData(bundle);
        try {
            messenger.send(messageObtain);
        } catch (DeadObjectException unused) {
        } catch (RemoteException e2) {
            Log.e(m, "Could not send message to " + c(messenger), e2);
        }
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(@kya Context context) {
        super.attachBaseContext(context);
        this.f.attachBaseContext(context);
    }

    public void b() {
        androidx.mediarouter.media.d dVarOnCreateMediaRouteProvider;
        if (this.e != null || (dVarOnCreateMediaRouteProvider = onCreateMediaRouteProvider()) == null) {
            return;
        }
        String packageName = dVarOnCreateMediaRouteProvider.getMetadata().getPackageName();
        if (packageName.equals(getPackageName())) {
            this.e = dVarOnCreateMediaRouteProvider;
            dVarOnCreateMediaRouteProvider.setCallback(this.d);
            return;
        }
        throw new IllegalStateException("onCreateMediaRouteProvider() returned a provider whose package name does not match the package name of the service.  A media route provider service can only export its own media route providers.  Provider package name: " + packageName + ".  Service package name: " + getPackageName() + ".");
    }

    public androidx.mediarouter.media.d getMediaRouteProvider() {
        return this.e;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f.onBind(intent);
    }

    public abstract androidx.mediarouter.media.d onCreateMediaRouteProvider();

    @Override // android.app.Service
    public void onDestroy() {
        androidx.mediarouter.media.d dVar = this.e;
        if (dVar != null) {
            dVar.setCallback(null);
        }
        super.onDestroy();
    }
}
