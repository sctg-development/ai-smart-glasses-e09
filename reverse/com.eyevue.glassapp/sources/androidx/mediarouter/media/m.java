package androidx.mediarouter.media;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import defpackage.d7a;
import defpackage.f7a;
import defpackage.kya;
import defpackage.l1b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends androidx.mediarouter.media.d implements ServiceConnection {
    public static final String h1 = "MediaRouteProviderProxy";
    public static final boolean i1 = Log.isLoggable(h1, 3);
    public final ComponentName L;
    public final d M;
    public final ArrayList<c> N;
    public boolean Q;
    public boolean X;
    public a Y;
    public boolean Z;
    public b g1;

    public final class a implements IBinder.DeathRecipient {
        public final Messenger a;
        public final e b;
        public final Messenger c;
        public int f;
        public int g;
        public int d = 1;
        public int e = 1;
        public final SparseArray<androidx.mediarouter.media.g.d> h = new SparseArray<>();

        /* JADX INFO: renamed from: androidx.mediarouter.media.m$a$a, reason: collision with other inner class name */
        public class RunnableC0175a implements Runnable {
            public RunnableC0175a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.a();
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                m.this.f(aVar);
            }
        }

        public a(Messenger messenger) {
            this.a = messenger;
            e eVar = new e(this);
            this.b = eVar;
            this.c = new Messenger(eVar);
        }

        private boolean sendRequest(int i, int i2, int i3, Object obj, Bundle bundle) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.arg1 = i2;
            messageObtain.arg2 = i3;
            messageObtain.obj = obj;
            messageObtain.setData(bundle);
            messageObtain.replyTo = this.c;
            try {
                this.a.send(messageObtain);
                return true;
            } catch (DeadObjectException unused) {
                return false;
            } catch (RemoteException e) {
                if (i == 2) {
                    return false;
                }
                Log.e(m.h1, "Could not send message to service.", e);
                return false;
            }
        }

        public void a() {
            int size = this.h.size();
            for (int i = 0; i < size; i++) {
                this.h.valueAt(i).onError(null, null);
            }
            this.h.clear();
        }

        public void addMemberRoute(int i, String str) {
            Bundle bundle = new Bundle();
            bundle.putString(f7a.u, str);
            int i2 = this.d;
            this.d = i2 + 1;
            sendRequest(12, i2, i, null, bundle);
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            m.this.M.post(new b());
        }

        public int createDynamicGroupRouteController(String str, androidx.mediarouter.media.g.d dVar) {
            int i = this.e;
            this.e = i + 1;
            int i2 = this.d;
            this.d = i2 + 1;
            Bundle bundle = new Bundle();
            bundle.putString(f7a.u, str);
            sendRequest(11, i2, i, null, bundle);
            this.h.put(i2, dVar);
            return i;
        }

        public int createRouteController(String str, String str2) {
            int i = this.e;
            this.e = i + 1;
            Bundle bundle = new Bundle();
            bundle.putString(f7a.p, str);
            bundle.putString(f7a.q, str2);
            int i2 = this.d;
            this.d = i2 + 1;
            sendRequest(3, i2, i, null, bundle);
            return i;
        }

        public void dispose() {
            sendRequest(2, 0, 0, null, null);
            this.b.dispose();
            this.a.getBinder().unlinkToDeath(this, 0);
            m.this.M.post(new RunnableC0175a());
        }

        public boolean onControlRequestFailed(int i, String str, Bundle bundle) {
            androidx.mediarouter.media.g.d dVar = this.h.get(i);
            if (dVar == null) {
                return false;
            }
            this.h.remove(i);
            dVar.onError(str, bundle);
            return true;
        }

        public boolean onControlRequestSucceeded(int i, Bundle bundle) {
            androidx.mediarouter.media.g.d dVar = this.h.get(i);
            if (dVar == null) {
                return false;
            }
            this.h.remove(i);
            dVar.onResult(bundle);
            return true;
        }

        public void onControllerReleasedByProvider(int i) {
            m.this.d(this, i);
        }

        public boolean onDescriptorChanged(Bundle bundle) {
            if (this.f == 0) {
                return false;
            }
            m.this.e(this, androidx.mediarouter.media.e.fromBundle(bundle));
            return true;
        }

        public void onDynamicGroupRouteControllerCreated(int i, Bundle bundle) {
            androidx.mediarouter.media.g.d dVar = this.h.get(i);
            if (bundle == null || !bundle.containsKey(f7a.p)) {
                dVar.onError("DynamicGroupRouteController is created without valid route id.", bundle);
            } else {
                this.h.remove(i);
                dVar.onResult(bundle);
            }
        }

        public boolean onDynamicRouteDescriptorsChanged(int i, Bundle bundle) {
            if (this.f == 0) {
                return false;
            }
            Bundle bundle2 = (Bundle) bundle.getParcelable(f7a.x);
            androidx.mediarouter.media.c cVarFromBundle = bundle2 != null ? androidx.mediarouter.media.c.fromBundle(bundle2) : null;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f7a.y);
            ArrayList arrayList = new ArrayList();
            Iterator it = parcelableArrayList.iterator();
            while (it.hasNext()) {
                arrayList.add(androidx.mediarouter.media.d.b.C0167d.a((Bundle) it.next()));
            }
            m.this.j(this, i, cVarFromBundle, arrayList);
            return true;
        }

        public boolean onGenericFailure(int i) {
            if (i == this.g) {
                this.g = 0;
                m.this.g(this, "Registration failed");
            }
            androidx.mediarouter.media.g.d dVar = this.h.get(i);
            if (dVar == null) {
                return true;
            }
            this.h.remove(i);
            dVar.onError(null, null);
            return true;
        }

        public boolean onGenericSuccess(int i) {
            return true;
        }

        public boolean onRegistered(int i, int i2, Bundle bundle) {
            if (this.f != 0 || i != this.g || i2 < 1) {
                return false;
            }
            this.g = 0;
            this.f = i2;
            m.this.e(this, androidx.mediarouter.media.e.fromBundle(bundle));
            m.this.h(this);
            return true;
        }

        public boolean register() {
            int i = this.d;
            this.d = i + 1;
            this.g = i;
            if (!sendRequest(1, i, 4, null, null)) {
                return false;
            }
            try {
                this.a.getBinder().linkToDeath(this, 0);
                return true;
            } catch (RemoteException unused) {
                binderDied();
                return false;
            }
        }

        public void releaseRouteController(int i) {
            int i2 = this.d;
            this.d = i2 + 1;
            sendRequest(4, i2, i, null, null);
        }

        public void removeMemberRoute(int i, String str) {
            Bundle bundle = new Bundle();
            bundle.putString(f7a.u, str);
            int i2 = this.d;
            this.d = i2 + 1;
            sendRequest(13, i2, i, null, bundle);
        }

        public void selectRoute(int i) {
            int i2 = this.d;
            this.d = i2 + 1;
            sendRequest(5, i2, i, null, null);
        }

        public boolean sendControlRequest(int i, Intent intent, androidx.mediarouter.media.g.d dVar) {
            int i2 = this.d;
            this.d = i2 + 1;
            if (!sendRequest(9, i2, i, intent, null)) {
                return false;
            }
            if (dVar == null) {
                return true;
            }
            this.h.put(i2, dVar);
            return true;
        }

        public void setDiscoveryRequest(d7a d7aVar) {
            int i = this.d;
            this.d = i + 1;
            sendRequest(10, i, 0, d7aVar != null ? d7aVar.asBundle() : null, null);
        }

        public void setVolume(int i, int i2) {
            Bundle bundle = new Bundle();
            bundle.putInt("volume", i2);
            int i3 = this.d;
            this.d = i3 + 1;
            sendRequest(7, i3, i, null, bundle);
        }

        public void unselectRoute(int i, int i2) {
            Bundle bundle = new Bundle();
            bundle.putInt(f7a.s, i2);
            int i3 = this.d;
            this.d = i3 + 1;
            sendRequest(6, i3, i, null, bundle);
        }

        public void updateMemberRoutes(int i, List<String> list) {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList(f7a.t, new ArrayList<>(list));
            int i2 = this.d;
            this.d = i2 + 1;
            sendRequest(14, i2, i, null, bundle);
        }

        public void updateVolume(int i, int i2) {
            Bundle bundle = new Bundle();
            bundle.putInt("volume", i2);
            int i3 = this.d;
            this.d = i3 + 1;
            sendRequest(8, i3, i, null, bundle);
        }
    }

    public interface b {
        void onControllerReleasedByProvider(androidx.mediarouter.media.d.e eVar);
    }

    public interface c {
        void attachConnection(a aVar);

        void detachConnection();

        int getControllerId();
    }

    public static final class d extends Handler {
    }

    public static final class e extends Handler {
        public final WeakReference<a> a;

        public e(a aVar) {
            this.a = new WeakReference<>(aVar);
        }

        private boolean processMessage(a aVar, int i, int i2, int i3, Object obj, Bundle bundle) {
            switch (i) {
                case 0:
                    aVar.onGenericFailure(i2);
                    return true;
                case 1:
                    aVar.onGenericSuccess(i2);
                    return true;
                case 2:
                    if (obj == null || (obj instanceof Bundle)) {
                        return aVar.onRegistered(i2, i3, (Bundle) obj);
                    }
                    return false;
                case 3:
                    if (obj == null || (obj instanceof Bundle)) {
                        return aVar.onControlRequestSucceeded(i2, (Bundle) obj);
                    }
                    return false;
                case 4:
                    if (obj == null || (obj instanceof Bundle)) {
                        return aVar.onControlRequestFailed(i2, bundle == null ? null : bundle.getString("error"), (Bundle) obj);
                    }
                    return false;
                case 5:
                    if (obj == null || (obj instanceof Bundle)) {
                        return aVar.onDescriptorChanged((Bundle) obj);
                    }
                    return false;
                case 6:
                    if (obj instanceof Bundle) {
                        aVar.onDynamicGroupRouteControllerCreated(i2, (Bundle) obj);
                        return false;
                    }
                    Log.w(m.h1, "No further information on the dynamic group controller");
                    return false;
                case 7:
                    if (obj == null || (obj instanceof Bundle)) {
                        return aVar.onDynamicRouteDescriptorsChanged(i3, (Bundle) obj);
                    }
                    return false;
                case 8:
                    aVar.onControllerReleasedByProvider(i3);
                    return false;
                default:
                    return false;
            }
        }

        public void dispose() {
            this.a.clear();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            a aVar = this.a.get();
            if (aVar == null || processMessage(aVar, message.what, message.arg1, message.arg2, message.obj, message.peekData()) || !m.i1) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Unhandled message from server: ");
            sb.append(message);
        }
    }

    public final class f extends androidx.mediarouter.media.d.b implements c {
        public final String f;
        public String g;
        public String h;
        public boolean i;
        public int k;
        public a l;
        public int j = -1;
        public int m = -1;

        public class a extends androidx.mediarouter.media.g.d {
            public a() {
            }

            @Override // androidx.mediarouter.media.g.d
            public void onError(String str, Bundle bundle) {
                StringBuilder sb = new StringBuilder();
                sb.append("Error: ");
                sb.append(str);
                sb.append(", data: ");
                sb.append(bundle);
            }

            @Override // androidx.mediarouter.media.g.d
            public void onResult(Bundle bundle) {
                f.this.g = bundle.getString(f7a.v);
                f.this.h = bundle.getString(f7a.w);
            }
        }

        public f(String str) {
            this.f = str;
        }

        @Override // androidx.mediarouter.media.m.c
        public void attachConnection(a aVar) {
            a aVar2 = new a();
            this.l = aVar;
            int iCreateDynamicGroupRouteController = aVar.createDynamicGroupRouteController(this.f, aVar2);
            this.m = iCreateDynamicGroupRouteController;
            if (this.i) {
                aVar.selectRoute(iCreateDynamicGroupRouteController);
                int i = this.j;
                if (i >= 0) {
                    aVar.setVolume(this.m, i);
                    this.j = -1;
                }
                int i2 = this.k;
                if (i2 != 0) {
                    aVar.updateVolume(this.m, i2);
                    this.k = 0;
                }
            }
        }

        public void b(androidx.mediarouter.media.c cVar, List<androidx.mediarouter.media.d.b.C0167d> list) {
            notifyDynamicRoutesChanged(cVar, list);
        }

        @Override // androidx.mediarouter.media.m.c
        public void detachConnection() {
            a aVar = this.l;
            if (aVar != null) {
                aVar.releaseRouteController(this.m);
                this.l = null;
                this.m = 0;
            }
        }

        @Override // androidx.mediarouter.media.m.c
        public int getControllerId() {
            return this.m;
        }

        @Override // androidx.mediarouter.media.d.b
        public String getGroupableSelectionTitle() {
            return this.g;
        }

        @Override // androidx.mediarouter.media.d.b
        public String getTransferableSectionTitle() {
            return this.h;
        }

        @Override // androidx.mediarouter.media.d.b
        public void onAddMemberRoute(@kya String str) {
            a aVar = this.l;
            if (aVar != null) {
                aVar.addMemberRoute(this.m, str);
            }
        }

        @Override // androidx.mediarouter.media.d.e
        public boolean onControlRequest(Intent intent, androidx.mediarouter.media.g.d dVar) {
            a aVar = this.l;
            if (aVar != null) {
                return aVar.sendControlRequest(this.m, intent, dVar);
            }
            return false;
        }

        @Override // androidx.mediarouter.media.d.e
        public void onRelease() {
            m.this.i(this);
        }

        @Override // androidx.mediarouter.media.d.b
        public void onRemoveMemberRoute(@kya String str) {
            a aVar = this.l;
            if (aVar != null) {
                aVar.removeMemberRoute(this.m, str);
            }
        }

        @Override // androidx.mediarouter.media.d.e
        public void onSelect() {
            this.i = true;
            a aVar = this.l;
            if (aVar != null) {
                aVar.selectRoute(this.m);
            }
        }

        @Override // androidx.mediarouter.media.d.e
        public void onSetVolume(int i) {
            a aVar = this.l;
            if (aVar != null) {
                aVar.setVolume(this.m, i);
            } else {
                this.j = i;
                this.k = 0;
            }
        }

        @Override // androidx.mediarouter.media.d.e
        public void onUnselect() {
            onUnselect(0);
        }

        @Override // androidx.mediarouter.media.d.b
        public void onUpdateMemberRoutes(@l1b List<String> list) {
            a aVar = this.l;
            if (aVar != null) {
                aVar.updateMemberRoutes(this.m, list);
            }
        }

        @Override // androidx.mediarouter.media.d.e
        public void onUpdateVolume(int i) {
            a aVar = this.l;
            if (aVar != null) {
                aVar.updateVolume(this.m, i);
            } else {
                this.k += i;
            }
        }

        @Override // androidx.mediarouter.media.d.e
        public void onUnselect(int i) {
            this.i = false;
            a aVar = this.l;
            if (aVar != null) {
                aVar.unselectRoute(this.m, i);
            }
        }
    }

    public final class g extends androidx.mediarouter.media.d.e implements c {
        public final String a;
        public final String b;
        public boolean c;
        public int d = -1;
        public int e;
        public a f;
        public int g;

        public g(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // androidx.mediarouter.media.m.c
        public void attachConnection(a aVar) {
            this.f = aVar;
            int iCreateRouteController = aVar.createRouteController(this.a, this.b);
            this.g = iCreateRouteController;
            if (this.c) {
                aVar.selectRoute(iCreateRouteController);
                int i = this.d;
                if (i >= 0) {
                    aVar.setVolume(this.g, i);
                    this.d = -1;
                }
                int i2 = this.e;
                if (i2 != 0) {
                    aVar.updateVolume(this.g, i2);
                    this.e = 0;
                }
            }
        }

        @Override // androidx.mediarouter.media.m.c
        public void detachConnection() {
            a aVar = this.f;
            if (aVar != null) {
                aVar.releaseRouteController(this.g);
                this.f = null;
                this.g = 0;
            }
        }

        @Override // androidx.mediarouter.media.m.c
        public int getControllerId() {
            return this.g;
        }

        @Override // androidx.mediarouter.media.d.e
        public boolean onControlRequest(Intent intent, androidx.mediarouter.media.g.d dVar) {
            a aVar = this.f;
            if (aVar != null) {
                return aVar.sendControlRequest(this.g, intent, dVar);
            }
            return false;
        }

        @Override // androidx.mediarouter.media.d.e
        public void onRelease() {
            m.this.i(this);
        }

        @Override // androidx.mediarouter.media.d.e
        public void onSelect() {
            this.c = true;
            a aVar = this.f;
            if (aVar != null) {
                aVar.selectRoute(this.g);
            }
        }

        @Override // androidx.mediarouter.media.d.e
        public void onSetVolume(int i) {
            a aVar = this.f;
            if (aVar != null) {
                aVar.setVolume(this.g, i);
            } else {
                this.d = i;
                this.e = 0;
            }
        }

        @Override // androidx.mediarouter.media.d.e
        public void onUnselect() {
            onUnselect(0);
        }

        @Override // androidx.mediarouter.media.d.e
        public void onUpdateVolume(int i) {
            a aVar = this.f;
            if (aVar != null) {
                aVar.updateVolume(this.g, i);
            } else {
                this.e += i;
            }
        }

        @Override // androidx.mediarouter.media.d.e
        public void onUnselect(int i) {
            this.c = false;
            a aVar = this.f;
            if (aVar != null) {
                aVar.unselectRoute(this.g, i);
            }
        }
    }

    public m(Context context, ComponentName componentName) {
        super(context, new androidx.mediarouter.media.d.C0169d(componentName));
        this.N = new ArrayList<>();
        this.L = componentName;
        this.M = new d();
    }

    private void attachControllersToConnection() {
        int size = this.N.size();
        for (int i = 0; i < size; i++) {
            this.N.get(i).attachConnection(this.Y);
        }
    }

    private void bind() {
        if (this.X) {
            return;
        }
        boolean z = i1;
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append(this);
            sb.append(": Binding");
        }
        Intent intent = new Intent("android.media.MediaRouteProviderService");
        intent.setComponent(this.L);
        try {
            boolean zBindService = getContext().bindService(intent, this, Build.VERSION.SDK_INT >= 29 ? 4097 : 1);
            this.X = zBindService;
            if (zBindService || !z) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this);
            sb2.append(": Bind failed");
        } catch (SecurityException unused) {
            if (i1) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this);
                sb3.append(": Bind failed");
            }
        }
    }

    private androidx.mediarouter.media.d.b createDynamicGroupRouteController(String str) {
        androidx.mediarouter.media.e descriptor = getDescriptor();
        if (descriptor == null) {
            return null;
        }
        List<androidx.mediarouter.media.c> routes = descriptor.getRoutes();
        int size = routes.size();
        for (int i = 0; i < size; i++) {
            if (routes.get(i).getId().equals(str)) {
                f fVar = new f(str);
                this.N.add(fVar);
                if (this.Z) {
                    fVar.attachConnection(this.Y);
                }
                updateBinding();
                return fVar;
            }
        }
        return null;
    }

    private androidx.mediarouter.media.d.e createRouteController(String str, String str2) {
        androidx.mediarouter.media.e descriptor = getDescriptor();
        if (descriptor == null) {
            return null;
        }
        List<androidx.mediarouter.media.c> routes = descriptor.getRoutes();
        int size = routes.size();
        for (int i = 0; i < size; i++) {
            if (routes.get(i).getId().equals(str)) {
                g gVar = new g(str, str2);
                this.N.add(gVar);
                if (this.Z) {
                    gVar.attachConnection(this.Y);
                }
                updateBinding();
                return gVar;
            }
        }
        return null;
    }

    private void detachControllersFromConnection() {
        int size = this.N.size();
        for (int i = 0; i < size; i++) {
            this.N.get(i).detachConnection();
        }
    }

    private void disconnect() {
        if (this.Y != null) {
            setDescriptor(null);
            this.Z = false;
            detachControllersFromConnection();
            this.Y.dispose();
            this.Y = null;
        }
    }

    private c findControllerById(int i) {
        for (c cVar : this.N) {
            if (cVar.getControllerId() == i) {
                return cVar;
            }
        }
        return null;
    }

    private boolean shouldBind() {
        if (this.Q) {
            return (getDiscoveryRequest() == null && this.N.isEmpty()) ? false : true;
        }
        return false;
    }

    private void unbind() {
        if (this.X) {
            if (i1) {
                StringBuilder sb = new StringBuilder();
                sb.append(this);
                sb.append(": Unbinding");
            }
            this.X = false;
            disconnect();
            try {
                getContext().unbindService(this);
            } catch (IllegalArgumentException e2) {
                Log.e(h1, this + ": unbindService failed", e2);
            }
        }
    }

    private void updateBinding() {
        if (shouldBind()) {
            bind();
        } else {
            unbind();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(a aVar, int i) {
        if (this.Y == aVar) {
            c cVarFindControllerById = findControllerById(i);
            b bVar = this.g1;
            if (bVar != null && (cVarFindControllerById instanceof androidx.mediarouter.media.d.e)) {
                bVar.onControllerReleasedByProvider((androidx.mediarouter.media.d.e) cVarFindControllerById);
            }
            i(cVarFindControllerById);
        }
    }

    public void e(a aVar, androidx.mediarouter.media.e eVar) {
        if (this.Y == aVar) {
            if (i1) {
                StringBuilder sb = new StringBuilder();
                sb.append(this);
                sb.append(": Descriptor changed, descriptor=");
                sb.append(eVar);
            }
            setDescriptor(eVar);
        }
    }

    public void f(a aVar) {
        if (this.Y == aVar) {
            if (i1) {
                StringBuilder sb = new StringBuilder();
                sb.append(this);
                sb.append(": Service connection died");
            }
            disconnect();
        }
    }

    public void g(a aVar, String str) {
        if (this.Y == aVar) {
            if (i1) {
                StringBuilder sb = new StringBuilder();
                sb.append(this);
                sb.append(": Service connection error - ");
                sb.append(str);
            }
            unbind();
        }
    }

    public void h(a aVar) {
        if (this.Y == aVar) {
            this.Z = true;
            attachControllersToConnection();
            d7a discoveryRequest = getDiscoveryRequest();
            if (discoveryRequest != null) {
                this.Y.setDiscoveryRequest(discoveryRequest);
            }
        }
    }

    public boolean hasComponentName(String str, String str2) {
        return this.L.getPackageName().equals(str) && this.L.getClassName().equals(str2);
    }

    public void i(c cVar) {
        this.N.remove(cVar);
        cVar.detachConnection();
        updateBinding();
    }

    public void j(a aVar, int i, androidx.mediarouter.media.c cVar, List<androidx.mediarouter.media.d.b.C0167d> list) {
        if (this.Y == aVar) {
            if (i1) {
                StringBuilder sb = new StringBuilder();
                sb.append(this);
                sb.append(": DynamicRouteDescriptors changed, descriptors=");
                sb.append(list);
            }
            c cVarFindControllerById = findControllerById(i);
            if (cVarFindControllerById instanceof f) {
                ((f) cVarFindControllerById).b(cVar, list);
            }
        }
    }

    @Override // androidx.mediarouter.media.d
    public androidx.mediarouter.media.d.b onCreateDynamicGroupRouteController(@kya String str) {
        if (str != null) {
            return createDynamicGroupRouteController(str);
        }
        throw new IllegalArgumentException("initialMemberRouteId cannot be null.");
    }

    @Override // androidx.mediarouter.media.d
    public androidx.mediarouter.media.d.e onCreateRouteController(@kya String str) {
        if (str != null) {
            return createRouteController(str, null);
        }
        throw new IllegalArgumentException("routeId cannot be null");
    }

    @Override // androidx.mediarouter.media.d
    public void onDiscoveryRequestChanged(d7a d7aVar) {
        if (this.Z) {
            this.Y.setDiscoveryRequest(d7aVar);
        }
        updateBinding();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean z = i1;
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append(this);
            sb.append(": Connected");
        }
        if (this.X) {
            disconnect();
            Messenger messenger = iBinder != null ? new Messenger(iBinder) : null;
            if (!f7a.isValidRemoteMessenger(messenger)) {
                Log.e(h1, this + ": Service returned invalid messenger binder");
                return;
            }
            a aVar = new a(messenger);
            if (aVar.register()) {
                this.Y = aVar;
            } else if (z) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this);
                sb2.append(": Registration failed");
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (i1) {
            StringBuilder sb = new StringBuilder();
            sb.append(this);
            sb.append(": Service disconnected");
        }
        disconnect();
    }

    public void rebindIfDisconnected() {
        if (this.Y == null && shouldBind()) {
            unbind();
            bind();
        }
    }

    public void setControllerCallback(@l1b b bVar) {
        this.g1 = bVar;
    }

    public void start() {
        if (this.Q) {
            return;
        }
        if (i1) {
            StringBuilder sb = new StringBuilder();
            sb.append(this);
            sb.append(": Starting");
        }
        this.Q = true;
        updateBinding();
    }

    public void stop() {
        if (this.Q) {
            if (i1) {
                StringBuilder sb = new StringBuilder();
                sb.append(this);
                sb.append(": Stopping");
            }
            this.Q = false;
            updateBinding();
        }
    }

    public String toString() {
        return "Service connection " + this.L.flattenToShortString();
    }

    @Override // androidx.mediarouter.media.d
    public androidx.mediarouter.media.d.e onCreateRouteController(@kya String str, @kya String str2) {
        if (str == null) {
            throw new IllegalArgumentException("routeId cannot be null");
        }
        if (str2 != null) {
            return createRouteController(str, str2);
        }
        throw new IllegalArgumentException("routeGroupId cannot be null");
    }
}
