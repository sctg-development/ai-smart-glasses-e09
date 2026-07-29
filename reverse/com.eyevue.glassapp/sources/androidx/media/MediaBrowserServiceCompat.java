package androidx.media;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.service.media.MediaBrowserService;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.BundleCompat;
import defpackage.awb;
import defpackage.fpd;
import defpackage.iz9;
import defpackage.jz9;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nrf;
import defpackage.smd;
import defpackage.t60;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MediaBrowserServiceCompat extends Service {
    public static final String C = "MBServiceCompat";
    public static final boolean F = Log.isLoggable(C, 3);
    public static final float H = 1.0E-5f;
    public static final String L = "android.media.browse.MediaBrowserService";

    @fpd({fpd.a.LIBRARY})
    public static final String M = "media_item";

    @fpd({fpd.a.LIBRARY})
    public static final String N = "search_results";
    public static final int Q = 1;
    public static final int X = 2;
    public static final int Y = 4;

    @fpd({fpd.a.LIBRARY})
    public static final int Z = -1;

    @fpd({fpd.a.LIBRARY})
    public static final int g1 = 0;

    @fpd({fpd.a.LIBRARY})
    public static final int h1 = 1;
    public g a;
    public f e;
    public MediaSessionCompat.Token m;
    public final f b = new f(androidx.media.b.C0142b.b, -1, -1, null, null);
    public final ArrayList<f> c = new ArrayList<>();
    public final t60<IBinder, f> d = new t60<>();
    public final r f = new r();

    public class a extends m<List<MediaBrowserCompat.MediaItem>> {
        public final /* synthetic */ f f;
        public final /* synthetic */ String g;
        public final /* synthetic */ Bundle h;
        public final /* synthetic */ Bundle i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, f fVar, String str, Bundle bundle, Bundle bundle2) {
            super(obj);
            this.f = fVar;
            this.g = str;
            this.h = bundle;
            this.i = bundle2;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.m
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(List<MediaBrowserCompat.MediaItem> list) {
            if (MediaBrowserServiceCompat.this.d.get(this.f.f.asBinder()) != this.f) {
                if (MediaBrowserServiceCompat.F) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Not sending onLoadChildren result for connection that has been disconnected. pkg=");
                    sb.append(this.f.a);
                    sb.append(" id=");
                    sb.append(this.g);
                    return;
                }
                return;
            }
            if ((a() & 1) != 0) {
                list = MediaBrowserServiceCompat.this.b(list, this.h);
            }
            try {
                this.f.f.onLoadChildren(this.g, list, this.h, this.i);
            } catch (RemoteException unused) {
                Log.w(MediaBrowserServiceCompat.C, "Calling onLoadChildren() failed for id=" + this.g + " package=" + this.f.a);
            }
        }
    }

    public class b extends m<MediaBrowserCompat.MediaItem> {
        public final /* synthetic */ ResultReceiver f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f = resultReceiver;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.m
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(MediaBrowserCompat.MediaItem mediaItem) {
            if ((a() & 2) != 0) {
                this.f.send(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable(MediaBrowserServiceCompat.M, mediaItem);
            this.f.send(0, bundle);
        }
    }

    public class c extends m<List<MediaBrowserCompat.MediaItem>> {
        public final /* synthetic */ ResultReceiver f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f = resultReceiver;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.m
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(List<MediaBrowserCompat.MediaItem> list) {
            if ((a() & 4) != 0 || list == null) {
                this.f.send(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelableArray(MediaBrowserServiceCompat.N, (Parcelable[]) list.toArray(new MediaBrowserCompat.MediaItem[0]));
            this.f.send(0, bundle);
        }
    }

    public class d extends m<Bundle> {
        public final /* synthetic */ ResultReceiver f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f = resultReceiver;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.m
        public void c(Bundle bundle) {
            this.f.send(-1, bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.m
        public void d(Bundle bundle) {
            this.f.send(1, bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.m
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(Bundle bundle) {
            this.f.send(0, bundle);
        }
    }

    public static final class e {
        public static final String c = "android.service.media.extra.RECENT";
        public static final String d = "android.service.media.extra.OFFLINE";
        public static final String e = "android.service.media.extra.SUGGESTED";

        @Deprecated
        public static final String f = "android.service.media.extra.SUGGESTION_KEYWORDS";
        public final String a;
        public final Bundle b;

        public e(@kya String str, @l1b Bundle bundle) {
            if (str == null) {
                throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead");
            }
            this.a = str;
            this.b = bundle;
        }

        public Bundle getExtras() {
            return this.b;
        }

        public String getRootId() {
            return this.a;
        }
    }

    public class f implements IBinder.DeathRecipient {
        public final String a;
        public final int b;
        public final int c;
        public final androidx.media.b.C0142b d;
        public final Bundle e;
        public final p f;
        public final HashMap<String, List<awb<IBinder, Bundle>>> g = new HashMap<>();
        public e h;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = f.this;
                MediaBrowserServiceCompat.this.d.remove(fVar.f.asBinder());
            }
        }

        public f(String str, int i, int i2, Bundle bundle, p pVar) {
            this.a = str;
            this.b = i;
            this.c = i2;
            this.d = new androidx.media.b.C0142b(str, i, i2);
            this.e = bundle;
            this.f = pVar;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            MediaBrowserServiceCompat.this.f.post(new a());
        }
    }

    public interface g {
        Bundle getBrowserRootHints();

        androidx.media.b.C0142b getCurrentBrowserInfo();

        void notifyChildrenChanged(androidx.media.b.C0142b c0142b, String str, Bundle bundle);

        void notifyChildrenChanged(String str, Bundle bundle);

        IBinder onBind(Intent intent);

        void onCreate();

        void setSessionToken(MediaSessionCompat.Token token);
    }

    @smd(23)
    public class i extends h {

        public class a extends m<MediaBrowserCompat.MediaItem> {
            public final /* synthetic */ n f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Object obj, n nVar) {
                super(obj);
                this.f = nVar;
            }

            @Override // androidx.media.MediaBrowserServiceCompat.m
            public void detach() {
                this.f.detach();
            }

            @Override // androidx.media.MediaBrowserServiceCompat.m
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public void e(MediaBrowserCompat.MediaItem mediaItem) {
                if (mediaItem == null) {
                    this.f.sendResult(null);
                    return;
                }
                Parcel parcelObtain = Parcel.obtain();
                mediaItem.writeToParcel(parcelObtain, 0);
                this.f.sendResult(parcelObtain);
            }
        }

        public class b extends h.e {
            public b(Context context) {
                super(context);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadItem(String str, MediaBrowserService.Result<MediaBrowser.MediaItem> result) {
                i.this.onLoadItem(str, new n<>(result));
            }
        }

        public i() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public void onCreate() {
            b bVar = new b(MediaBrowserServiceCompat.this);
            this.b = bVar;
            bVar.onCreate();
        }

        public void onLoadItem(String str, n<Parcel> nVar) {
            a aVar = new a(str, nVar);
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.e = mediaBrowserServiceCompat.b;
            mediaBrowserServiceCompat.onLoadItem(str, aVar);
            MediaBrowserServiceCompat.this.e = null;
        }
    }

    @smd(26)
    public class j extends i {

        public class a extends m<List<MediaBrowserCompat.MediaItem>> {
            public final /* synthetic */ n f;
            public final /* synthetic */ Bundle g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Object obj, n nVar, Bundle bundle) {
                super(obj);
                this.f = nVar;
                this.g = bundle;
            }

            @Override // androidx.media.MediaBrowserServiceCompat.m
            public void detach() {
                this.f.detach();
            }

            @Override // androidx.media.MediaBrowserServiceCompat.m
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public void e(List<MediaBrowserCompat.MediaItem> list) {
                if (list == null) {
                    this.f.sendResult(null);
                    return;
                }
                if ((a() & 1) != 0) {
                    list = MediaBrowserServiceCompat.this.b(list, this.g);
                }
                ArrayList arrayList = new ArrayList();
                for (MediaBrowserCompat.MediaItem mediaItem : list) {
                    Parcel parcelObtain = Parcel.obtain();
                    mediaItem.writeToParcel(parcelObtain, 0);
                    arrayList.add(parcelObtain);
                }
                this.f.sendResult(arrayList);
            }
        }

        public class b extends i.b {
            public b(Context context) {
                super(context);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result, Bundle bundle) {
                MediaSessionCompat.ensureClassLoader(bundle);
                j jVar = j.this;
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat.e = mediaBrowserServiceCompat.b;
                jVar.onLoadChildren(str, new n<>(result), bundle);
                MediaBrowserServiceCompat.this.e = null;
            }
        }

        public j() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.h
        public void d(String str, Bundle bundle) {
            if (bundle != null) {
                this.b.notifyChildrenChanged(str, bundle);
            } else {
                super.d(str, bundle);
            }
        }

        @Override // androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public Bundle getBrowserRootHints() {
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            f fVar = mediaBrowserServiceCompat.e;
            if (fVar == null) {
                throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            }
            if (fVar == mediaBrowserServiceCompat.b) {
                return this.b.getBrowserRootHints();
            }
            if (fVar.e == null) {
                return null;
            }
            return new Bundle(MediaBrowserServiceCompat.this.e.e);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.i, androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public void onCreate() {
            b bVar = new b(MediaBrowserServiceCompat.this);
            this.b = bVar;
            bVar.onCreate();
        }

        public void onLoadChildren(String str, n<List<Parcel>> nVar, Bundle bundle) {
            a aVar = new a(str, nVar, bundle);
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.e = mediaBrowserServiceCompat.b;
            mediaBrowserServiceCompat.onLoadChildren(str, aVar, bundle);
            MediaBrowserServiceCompat.this.e = null;
        }
    }

    @smd(28)
    public class k extends j {
        public k() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public androidx.media.b.C0142b getCurrentBrowserInfo() {
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            f fVar = mediaBrowserServiceCompat.e;
            if (fVar != null) {
                return fVar == mediaBrowserServiceCompat.b ? new androidx.media.b.C0142b(this.b.getCurrentBrowserInfo()) : fVar.d;
            }
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }
    }

    public class l implements g {
        public Messenger a;

        public class a implements Runnable {
            public final /* synthetic */ MediaSessionCompat.Token a;

            public a(MediaSessionCompat.Token token) {
                this.a = token;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator<f> it = MediaBrowserServiceCompat.this.d.values().iterator();
                while (it.hasNext()) {
                    f next = it.next();
                    try {
                        next.f.onConnect(next.h.getRootId(), this.a, next.h.getExtras());
                    } catch (RemoteException unused) {
                        Log.w(MediaBrowserServiceCompat.C, "Connection for " + next.a + " is no longer valid.");
                        it.remove();
                    }
                }
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ Bundle b;

            public b(String str, Bundle bundle) {
                this.a = str;
                this.b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator<IBinder> it = MediaBrowserServiceCompat.this.d.keySet().iterator();
                while (it.hasNext()) {
                    l.this.a(MediaBrowserServiceCompat.this.d.get(it.next()), this.a, this.b);
                }
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ androidx.media.b.C0142b a;
            public final /* synthetic */ String b;
            public final /* synthetic */ Bundle c;

            public c(androidx.media.b.C0142b c0142b, String str, Bundle bundle) {
                this.a = c0142b;
                this.b = str;
                this.c = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                for (int i = 0; i < MediaBrowserServiceCompat.this.d.size(); i++) {
                    f fVarValueAt = MediaBrowserServiceCompat.this.d.valueAt(i);
                    if (fVarValueAt.d.equals(this.a)) {
                        l.this.a(fVarValueAt, this.b, this.c);
                        return;
                    }
                }
            }
        }

        public l() {
        }

        public void a(f fVar, String str, Bundle bundle) {
            List<awb<IBinder, Bundle>> list = fVar.g.get(str);
            if (list != null) {
                for (awb<IBinder, Bundle> awbVar : list) {
                    if (iz9.hasDuplicatedItems(bundle, awbVar.b)) {
                        MediaBrowserServiceCompat.this.e(str, fVar, awbVar.b, bundle);
                    }
                }
            }
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public Bundle getBrowserRootHints() {
            f fVar = MediaBrowserServiceCompat.this.e;
            if (fVar == null) {
                throw new IllegalStateException("This should be called inside of onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            }
            if (fVar.e == null) {
                return null;
            }
            return new Bundle(MediaBrowserServiceCompat.this.e.e);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public androidx.media.b.C0142b getCurrentBrowserInfo() {
            f fVar = MediaBrowserServiceCompat.this.e;
            if (fVar != null) {
                return fVar.d;
            }
            throw new IllegalStateException("This should be called inside of onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void notifyChildrenChanged(@kya String str, Bundle bundle) {
            MediaBrowserServiceCompat.this.f.post(new b(str, bundle));
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public IBinder onBind(Intent intent) {
            if (MediaBrowserServiceCompat.L.equals(intent.getAction())) {
                return this.a.getBinder();
            }
            return null;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void onCreate() {
            this.a = new Messenger(MediaBrowserServiceCompat.this.f);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void setSessionToken(MediaSessionCompat.Token token) {
            MediaBrowserServiceCompat.this.f.post(new a(token));
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void notifyChildrenChanged(@kya androidx.media.b.C0142b c0142b, @kya String str, Bundle bundle) {
            MediaBrowserServiceCompat.this.f.post(new c(c0142b, str, bundle));
        }
    }

    public static class m<T> {
        public final Object a;
        public boolean b;
        public boolean c;
        public boolean d;
        public int e;

        public m(Object obj) {
            this.a = obj;
        }

        private void checkExtraFields(Bundle bundle) {
            if (bundle != null && bundle.containsKey(MediaBrowserCompat.EXTRA_DOWNLOAD_PROGRESS)) {
                float f = bundle.getFloat(MediaBrowserCompat.EXTRA_DOWNLOAD_PROGRESS);
                if (f < -1.0E-5f || f > 1.00001f) {
                    throw new IllegalArgumentException("The value of the EXTRA_DOWNLOAD_PROGRESS field must be a float number within [0.0, 1.0]");
                }
            }
        }

        public int a() {
            return this.e;
        }

        public boolean b() {
            return this.b || this.c || this.d;
        }

        public void c(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.a);
        }

        public void d(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an interim update for " + this.a);
        }

        public void detach() {
            if (this.b) {
                throw new IllegalStateException("detach() called when detach() had already been called for: " + this.a);
            }
            if (this.c) {
                throw new IllegalStateException("detach() called when sendResult() had already been called for: " + this.a);
            }
            if (!this.d) {
                this.b = true;
                return;
            }
            throw new IllegalStateException("detach() called when sendError() had already been called for: " + this.a);
        }

        public void e(T t) {
        }

        public void f(int i) {
            this.e = i;
        }

        public void sendError(Bundle bundle) {
            if (!this.c && !this.d) {
                this.d = true;
                c(bundle);
            } else {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.a);
            }
        }

        public void sendProgressUpdate(Bundle bundle) {
            if (!this.c && !this.d) {
                checkExtraFields(bundle);
                d(bundle);
            } else {
                throw new IllegalStateException("sendProgressUpdate() called when either sendResult() or sendError() had already been called for: " + this.a);
            }
        }

        public void sendResult(T t) {
            if (!this.c && !this.d) {
                this.c = true;
                e(t);
            } else {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.a);
            }
        }
    }

    @smd(21)
    public static class n<T> {
        public MediaBrowserService.Result a;

        public n(MediaBrowserService.Result result) {
            this.a = result;
        }

        public List<MediaBrowser.MediaItem> a(List<Parcel> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Parcel parcel : list) {
                parcel.setDataPosition(0);
                arrayList.add((MediaBrowser.MediaItem) MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            }
            return arrayList;
        }

        public void detach() {
            this.a.detach();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void sendResult(T t) {
            if (t instanceof List) {
                this.a.sendResult(a((List) t));
                return;
            }
            if (!(t instanceof Parcel)) {
                this.a.sendResult(null);
                return;
            }
            Parcel parcel = (Parcel) t;
            parcel.setDataPosition(0);
            this.a.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
            parcel.recycle();
        }
    }

    public class o {

        public class a implements Runnable {
            public final /* synthetic */ p a;
            public final /* synthetic */ String b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;
            public final /* synthetic */ Bundle e;

            public a(p pVar, String str, int i, int i2, Bundle bundle) {
                this.a = pVar;
                this.b = str;
                this.c = i;
                this.d = i2;
                this.e = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinderAsBinder = this.a.asBinder();
                MediaBrowserServiceCompat.this.d.remove(iBinderAsBinder);
                f fVar = MediaBrowserServiceCompat.this.new f(this.b, this.c, this.d, this.e, this.a);
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat.e = fVar;
                e eVarOnGetRoot = mediaBrowserServiceCompat.onGetRoot(this.b, this.d, this.e);
                fVar.h = eVarOnGetRoot;
                MediaBrowserServiceCompat mediaBrowserServiceCompat2 = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat2.e = null;
                if (eVarOnGetRoot != null) {
                    try {
                        mediaBrowserServiceCompat2.d.put(iBinderAsBinder, fVar);
                        iBinderAsBinder.linkToDeath(fVar, 0);
                        if (MediaBrowserServiceCompat.this.m != null) {
                            this.a.onConnect(fVar.h.getRootId(), MediaBrowserServiceCompat.this.m, fVar.h.getExtras());
                            return;
                        }
                        return;
                    } catch (RemoteException unused) {
                        Log.w(MediaBrowserServiceCompat.C, "Calling onConnect() failed. Dropping client. pkg=" + this.b);
                        MediaBrowserServiceCompat.this.d.remove(iBinderAsBinder);
                        return;
                    }
                }
                Log.i(MediaBrowserServiceCompat.C, "No root for client " + this.b + " from service " + getClass().getName());
                try {
                    this.a.onConnectFailed();
                } catch (RemoteException unused2) {
                    Log.w(MediaBrowserServiceCompat.C, "Calling onConnectFailed() failed. Ignoring. pkg=" + this.b);
                }
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ p a;

            public b(p pVar) {
                this.a = pVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVarRemove = MediaBrowserServiceCompat.this.d.remove(this.a.asBinder());
                if (fVarRemove != null) {
                    fVarRemove.f.asBinder().unlinkToDeath(fVarRemove, 0);
                }
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ p a;
            public final /* synthetic */ String b;
            public final /* synthetic */ IBinder c;
            public final /* synthetic */ Bundle d;

            public c(p pVar, String str, IBinder iBinder, Bundle bundle) {
                this.a = pVar;
                this.b = str;
                this.c = iBinder;
                this.d = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = MediaBrowserServiceCompat.this.d.get(this.a.asBinder());
                if (fVar != null) {
                    MediaBrowserServiceCompat.this.a(this.b, fVar, this.c, this.d);
                    return;
                }
                Log.w(MediaBrowserServiceCompat.C, "addSubscription for callback that isn't registered id=" + this.b);
            }
        }

        public class d implements Runnable {
            public final /* synthetic */ p a;
            public final /* synthetic */ String b;
            public final /* synthetic */ IBinder c;

            public d(p pVar, String str, IBinder iBinder) {
                this.a = pVar;
                this.b = str;
                this.c = iBinder;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = MediaBrowserServiceCompat.this.d.get(this.a.asBinder());
                if (fVar == null) {
                    Log.w(MediaBrowserServiceCompat.C, "removeSubscription for callback that isn't registered id=" + this.b);
                    return;
                }
                if (MediaBrowserServiceCompat.this.h(this.b, fVar, this.c)) {
                    return;
                }
                Log.w(MediaBrowserServiceCompat.C, "removeSubscription called for " + this.b + " which is not subscribed");
            }
        }

        public class e implements Runnable {
            public final /* synthetic */ p a;
            public final /* synthetic */ String b;
            public final /* synthetic */ ResultReceiver c;

            public e(p pVar, String str, ResultReceiver resultReceiver) {
                this.a = pVar;
                this.b = str;
                this.c = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = MediaBrowserServiceCompat.this.d.get(this.a.asBinder());
                if (fVar != null) {
                    MediaBrowserServiceCompat.this.f(this.b, fVar, this.c);
                    return;
                }
                Log.w(MediaBrowserServiceCompat.C, "getMediaItem for callback that isn't registered id=" + this.b);
            }
        }

        public class f implements Runnable {
            public final /* synthetic */ p a;
            public final /* synthetic */ int b;
            public final /* synthetic */ String c;
            public final /* synthetic */ int d;
            public final /* synthetic */ Bundle e;

            public f(p pVar, int i, String str, int i2, Bundle bundle) {
                this.a = pVar;
                this.b = i;
                this.c = str;
                this.d = i2;
                this.e = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinderAsBinder = this.a.asBinder();
                MediaBrowserServiceCompat.this.d.remove(iBinderAsBinder);
                Iterator<f> it = MediaBrowserServiceCompat.this.c.iterator();
                f fVar = null;
                while (it.hasNext()) {
                    f next = it.next();
                    if (next.c == this.b) {
                        if (TextUtils.isEmpty(this.c) || this.d <= 0) {
                            fVar = MediaBrowserServiceCompat.this.new f(next.a, next.b, next.c, this.e, this.a);
                        }
                        it.remove();
                    }
                }
                if (fVar == null) {
                    fVar = MediaBrowserServiceCompat.this.new f(this.c, this.d, this.b, this.e, this.a);
                }
                MediaBrowserServiceCompat.this.d.put(iBinderAsBinder, fVar);
                try {
                    iBinderAsBinder.linkToDeath(fVar, 0);
                } catch (RemoteException unused) {
                    Log.w(MediaBrowserServiceCompat.C, "IBinder is already dead.");
                }
            }
        }

        public class g implements Runnable {
            public final /* synthetic */ p a;

            public g(p pVar) {
                this.a = pVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinderAsBinder = this.a.asBinder();
                f fVarRemove = MediaBrowserServiceCompat.this.d.remove(iBinderAsBinder);
                if (fVarRemove != null) {
                    iBinderAsBinder.unlinkToDeath(fVarRemove, 0);
                }
            }
        }

        public class h implements Runnable {
            public final /* synthetic */ p a;
            public final /* synthetic */ String b;
            public final /* synthetic */ Bundle c;
            public final /* synthetic */ ResultReceiver d;

            public h(p pVar, String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.a = pVar;
                this.b = str;
                this.c = bundle;
                this.d = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = MediaBrowserServiceCompat.this.d.get(this.a.asBinder());
                if (fVar != null) {
                    MediaBrowserServiceCompat.this.g(this.b, this.c, fVar, this.d);
                    return;
                }
                Log.w(MediaBrowserServiceCompat.C, "search for callback that isn't registered query=" + this.b);
            }
        }

        public class i implements Runnable {
            public final /* synthetic */ p a;
            public final /* synthetic */ String b;
            public final /* synthetic */ Bundle c;
            public final /* synthetic */ ResultReceiver d;

            public i(p pVar, String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.a = pVar;
                this.b = str;
                this.c = bundle;
                this.d = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = MediaBrowserServiceCompat.this.d.get(this.a.asBinder());
                if (fVar != null) {
                    MediaBrowserServiceCompat.this.d(this.b, this.c, fVar, this.d);
                    return;
                }
                Log.w(MediaBrowserServiceCompat.C, "sendCustomAction for callback that isn't registered action=" + this.b + ", extras=" + this.c);
            }
        }

        public o() {
        }

        public void addSubscription(String str, IBinder iBinder, Bundle bundle, p pVar) {
            MediaBrowserServiceCompat.this.f.postOrRun(new c(pVar, str, iBinder, bundle));
        }

        public void connect(String str, int i2, int i3, Bundle bundle, p pVar) {
            if (MediaBrowserServiceCompat.this.c(str, i3)) {
                MediaBrowserServiceCompat.this.f.postOrRun(new a(pVar, str, i2, i3, bundle));
                return;
            }
            throw new IllegalArgumentException("Package/uid mismatch: uid=" + i3 + " package=" + str);
        }

        public void disconnect(p pVar) {
            MediaBrowserServiceCompat.this.f.postOrRun(new b(pVar));
        }

        public void getMediaItem(String str, ResultReceiver resultReceiver, p pVar) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.f.postOrRun(new e(pVar, str, resultReceiver));
        }

        public void registerCallbacks(p pVar, String str, int i2, int i3, Bundle bundle) {
            MediaBrowserServiceCompat.this.f.postOrRun(new f(pVar, i3, str, i2, bundle));
        }

        public void removeSubscription(String str, IBinder iBinder, p pVar) {
            MediaBrowserServiceCompat.this.f.postOrRun(new d(pVar, str, iBinder));
        }

        public void search(String str, Bundle bundle, ResultReceiver resultReceiver, p pVar) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.f.postOrRun(new h(pVar, str, bundle, resultReceiver));
        }

        public void sendCustomAction(String str, Bundle bundle, ResultReceiver resultReceiver, p pVar) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.f.postOrRun(new i(pVar, str, bundle, resultReceiver));
        }

        public void unregisterCallbacks(p pVar) {
            MediaBrowserServiceCompat.this.f.postOrRun(new g(pVar));
        }
    }

    public interface p {
        IBinder asBinder();

        void onConnect(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException;

        void onConnectFailed() throws RemoteException;

        void onLoadChildren(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException;
    }

    public static class q implements p {
        public final Messenger a;

        public q(Messenger messenger) {
            this.a = messenger;
        }

        private void sendRequest(int i, Bundle bundle) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.arg1 = 2;
            messageObtain.setData(bundle);
            this.a.send(messageObtain);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.p
        public IBinder asBinder() {
            return this.a.getBinder();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.p
        public void onConnect(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt(jz9.r, 2);
            Bundle bundle2 = new Bundle();
            bundle2.putString(jz9.d, str);
            bundle2.putParcelable(jz9.f, token);
            bundle2.putBundle(jz9.k, bundle);
            sendRequest(1, bundle2);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.p
        public void onConnectFailed() throws RemoteException {
            sendRequest(2, null);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.p
        public void onLoadChildren(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString(jz9.d, str);
            bundle3.putBundle(jz9.g, bundle);
            bundle3.putBundle(jz9.h, bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList(jz9.e, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
            }
            sendRequest(3, bundle3);
        }
    }

    public final class r extends Handler {
        public final o a;

        public r() {
            this.a = MediaBrowserServiceCompat.this.new o();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data = message.getData();
            switch (message.what) {
                case 1:
                    Bundle bundle = data.getBundle(jz9.k);
                    MediaSessionCompat.ensureClassLoader(bundle);
                    this.a.connect(data.getString(jz9.i), data.getInt(jz9.c), data.getInt(jz9.b), bundle, new q(message.replyTo));
                    break;
                case 2:
                    this.a.disconnect(new q(message.replyTo));
                    break;
                case 3:
                    Bundle bundle2 = data.getBundle(jz9.g);
                    MediaSessionCompat.ensureClassLoader(bundle2);
                    this.a.addSubscription(data.getString(jz9.d), BundleCompat.getBinder(data, jz9.a), bundle2, new q(message.replyTo));
                    break;
                case 4:
                    this.a.removeSubscription(data.getString(jz9.d), BundleCompat.getBinder(data, jz9.a), new q(message.replyTo));
                    break;
                case 5:
                    this.a.getMediaItem(data.getString(jz9.d), (ResultReceiver) data.getParcelable(jz9.j), new q(message.replyTo));
                    break;
                case 6:
                    Bundle bundle3 = data.getBundle(jz9.k);
                    MediaSessionCompat.ensureClassLoader(bundle3);
                    this.a.registerCallbacks(new q(message.replyTo), data.getString(jz9.i), data.getInt(jz9.c), data.getInt(jz9.b), bundle3);
                    break;
                case 7:
                    this.a.unregisterCallbacks(new q(message.replyTo));
                    break;
                case 8:
                    Bundle bundle4 = data.getBundle(jz9.l);
                    MediaSessionCompat.ensureClassLoader(bundle4);
                    this.a.search(data.getString(jz9.m), bundle4, (ResultReceiver) data.getParcelable(jz9.j), new q(message.replyTo));
                    break;
                case 9:
                    Bundle bundle5 = data.getBundle(jz9.o);
                    MediaSessionCompat.ensureClassLoader(bundle5);
                    this.a.sendCustomAction(data.getString(jz9.n), bundle5, (ResultReceiver) data.getParcelable(jz9.j), new q(message.replyTo));
                    break;
                default:
                    Log.w(MediaBrowserServiceCompat.C, "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                    break;
            }
        }

        public void postOrRun(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message message, long j) {
            Bundle data = message.getData();
            data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            data.putInt(jz9.b, Binder.getCallingUid());
            int callingPid = Binder.getCallingPid();
            if (callingPid > 0) {
                data.putInt(jz9.c, callingPid);
            } else if (!data.containsKey(jz9.c)) {
                data.putInt(jz9.c, -1);
            }
            return super.sendMessageAtTime(message, j);
        }
    }

    public void a(String str, f fVar, IBinder iBinder, Bundle bundle) {
        List<awb<IBinder, Bundle>> arrayList = fVar.g.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        for (awb<IBinder, Bundle> awbVar : arrayList) {
            if (iBinder == awbVar.a && iz9.areSameOptions(bundle, awbVar.b)) {
                return;
            }
        }
        arrayList.add(new awb<>(iBinder, bundle));
        fVar.g.put(str, arrayList);
        e(str, fVar, bundle, null);
        this.e = fVar;
        onSubscribe(str, bundle);
        this.e = null;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void attachToBaseContext(Context context) {
        attachBaseContext(context);
    }

    public List<MediaBrowserCompat.MediaItem> b(List<MediaBrowserCompat.MediaItem> list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        int i2 = bundle.getInt(MediaBrowserCompat.EXTRA_PAGE, -1);
        int i3 = bundle.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1);
        if (i2 == -1 && i3 == -1) {
            return list;
        }
        int i4 = i3 * i2;
        int size = i4 + i3;
        if (i2 < 0 || i3 < 1 || i4 >= list.size()) {
            return Collections.emptyList();
        }
        if (size > list.size()) {
            size = list.size();
        }
        return list.subList(i4, size);
    }

    public boolean c(String str, int i2) {
        if (str == null) {
            return false;
        }
        for (String str2 : getPackageManager().getPackagesForUid(i2)) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public void d(String str, Bundle bundle, f fVar, ResultReceiver resultReceiver) {
        d dVar = new d(str, resultReceiver);
        this.e = fVar;
        onCustomAction(str, bundle, dVar);
        this.e = null;
        if (dVar.b()) {
            return;
        }
        throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public void e(String str, f fVar, Bundle bundle, Bundle bundle2) {
        a aVar = new a(str, fVar, str, bundle, bundle2);
        this.e = fVar;
        if (bundle == null) {
            onLoadChildren(str, aVar);
        } else {
            onLoadChildren(str, aVar, bundle);
        }
        this.e = null;
        if (aVar.b()) {
            return;
        }
        throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + fVar.a + " id=" + str);
    }

    public void f(String str, f fVar, ResultReceiver resultReceiver) {
        b bVar = new b(str, resultReceiver);
        this.e = fVar;
        onLoadItem(str, bVar);
        this.e = null;
        if (bVar.b()) {
            return;
        }
        throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + str);
    }

    public void g(String str, Bundle bundle, f fVar, ResultReceiver resultReceiver) {
        c cVar = new c(str, resultReceiver);
        this.e = fVar;
        onSearch(str, bundle, cVar);
        this.e = null;
        if (cVar.b()) {
            return;
        }
        throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + str);
    }

    public final Bundle getBrowserRootHints() {
        return this.a.getBrowserRootHints();
    }

    @kya
    public final androidx.media.b.C0142b getCurrentBrowserInfo() {
        return this.a.getCurrentBrowserInfo();
    }

    @l1b
    public MediaSessionCompat.Token getSessionToken() {
        return this.m;
    }

    public boolean h(String str, f fVar, IBinder iBinder) {
        boolean z = false;
        try {
            if (iBinder != null) {
                List<awb<IBinder, Bundle>> list = fVar.g.get(str);
                if (list != null) {
                    Iterator<awb<IBinder, Bundle>> it = list.iterator();
                    while (it.hasNext()) {
                        if (iBinder == it.next().a) {
                            it.remove();
                            z = true;
                        }
                    }
                    if (list.size() == 0) {
                        fVar.g.remove(str);
                    }
                }
            } else if (fVar.g.remove(str) != null) {
                z = true;
            }
            this.e = fVar;
            onUnsubscribe(str);
            this.e = null;
            return z;
        } catch (Throwable th) {
            this.e = fVar;
            onUnsubscribe(str);
            this.e = null;
            throw th;
        }
    }

    public void notifyChildrenChanged(@kya String str) {
        if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        }
        this.a.notifyChildrenChanged(str, null);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.a.onBind(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new k();
        } else {
            this.a = new j();
        }
        this.a.onCreate();
    }

    public void onCustomAction(@kya String str, Bundle bundle, @kya m<Bundle> mVar) {
        mVar.sendError(null);
    }

    @l1b
    public abstract e onGetRoot(@kya String str, int i2, @l1b Bundle bundle);

    public abstract void onLoadChildren(@kya String str, @kya m<List<MediaBrowserCompat.MediaItem>> mVar);

    public void onLoadChildren(@kya String str, @kya m<List<MediaBrowserCompat.MediaItem>> mVar, @kya Bundle bundle) {
        mVar.f(1);
        onLoadChildren(str, mVar);
    }

    public void onLoadItem(String str, @kya m<MediaBrowserCompat.MediaItem> mVar) {
        mVar.f(2);
        mVar.sendResult(null);
    }

    public void onSearch(@kya String str, Bundle bundle, @kya m<List<MediaBrowserCompat.MediaItem>> mVar) {
        mVar.f(4);
        mVar.sendResult(null);
    }

    @fpd({fpd.a.LIBRARY})
    public void onSubscribe(String str, Bundle bundle) {
    }

    @fpd({fpd.a.LIBRARY})
    public void onUnsubscribe(String str) {
    }

    public void setSessionToken(MediaSessionCompat.Token token) {
        if (token == null) {
            throw new IllegalArgumentException("Session token may not be null");
        }
        if (this.m != null) {
            throw new IllegalStateException("The session token has already been set");
        }
        this.m = token;
        this.a.setSessionToken(token);
    }

    @smd(21)
    public class h implements g {
        public final List<Bundle> a = new ArrayList();
        public MediaBrowserService b;
        public Messenger c;

        public class a implements Runnable {
            public final /* synthetic */ MediaSessionCompat.Token a;

            public a(MediaSessionCompat.Token token) {
                this.a = token;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!h.this.a.isEmpty()) {
                    IMediaSession extraBinder = this.a.getExtraBinder();
                    if (extraBinder != null) {
                        Iterator<Bundle> it = h.this.a.iterator();
                        while (it.hasNext()) {
                            BundleCompat.putBinder(it.next(), jz9.t, extraBinder.asBinder());
                        }
                    }
                    h.this.a.clear();
                }
                h.this.b.setSessionToken((MediaSession.Token) this.a.getToken());
            }
        }

        public class b extends m<List<MediaBrowserCompat.MediaItem>> {
            public final /* synthetic */ n f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Object obj, n nVar) {
                super(obj);
                this.f = nVar;
            }

            @Override // androidx.media.MediaBrowserServiceCompat.m
            public void detach() {
                this.f.detach();
            }

            @Override // androidx.media.MediaBrowserServiceCompat.m
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public void e(List<MediaBrowserCompat.MediaItem> list) {
                ArrayList arrayList;
                if (list != null) {
                    arrayList = new ArrayList();
                    for (MediaBrowserCompat.MediaItem mediaItem : list) {
                        Parcel parcelObtain = Parcel.obtain();
                        mediaItem.writeToParcel(parcelObtain, 0);
                        arrayList.add(parcelObtain);
                    }
                } else {
                    arrayList = null;
                }
                this.f.sendResult(arrayList);
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ Bundle b;

            public c(String str, Bundle bundle) {
                this.a = str;
                this.b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator<IBinder> it = MediaBrowserServiceCompat.this.d.keySet().iterator();
                while (it.hasNext()) {
                    h.this.c(MediaBrowserServiceCompat.this.d.get(it.next()), this.a, this.b);
                }
            }
        }

        public class d implements Runnable {
            public final /* synthetic */ androidx.media.b.C0142b a;
            public final /* synthetic */ String b;
            public final /* synthetic */ Bundle c;

            public d(androidx.media.b.C0142b c0142b, String str, Bundle bundle) {
                this.a = c0142b;
                this.b = str;
                this.c = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                for (int i = 0; i < MediaBrowserServiceCompat.this.d.size(); i++) {
                    f fVarValueAt = MediaBrowserServiceCompat.this.d.valueAt(i);
                    if (fVarValueAt.d.equals(this.a)) {
                        h.this.c(fVarValueAt, this.b, this.c);
                    }
                }
            }
        }

        public class e extends MediaBrowserService {
            public e(Context context) {
                attachBaseContext(context);
            }

            @Override // android.service.media.MediaBrowserService
            @nrf({"SyntheticAccessor"})
            public MediaBrowserService.BrowserRoot onGetRoot(String str, int i, Bundle bundle) {
                MediaSessionCompat.ensureClassLoader(bundle);
                e eVarOnGetRoot = h.this.onGetRoot(str, i, bundle == null ? null : new Bundle(bundle));
                if (eVarOnGetRoot == null) {
                    return null;
                }
                return new MediaBrowserService.BrowserRoot(eVarOnGetRoot.a, eVarOnGetRoot.b);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result) {
                h.this.onLoadChildren(str, new n<>(result));
            }
        }

        public h() {
        }

        public void a(androidx.media.b.C0142b c0142b, String str, Bundle bundle) {
            MediaBrowserServiceCompat.this.f.post(new d(c0142b, str, bundle));
        }

        public void b(String str, Bundle bundle) {
            MediaBrowserServiceCompat.this.f.post(new c(str, bundle));
        }

        public void c(f fVar, String str, Bundle bundle) {
            List<awb<IBinder, Bundle>> list = fVar.g.get(str);
            if (list != null) {
                for (awb<IBinder, Bundle> awbVar : list) {
                    if (iz9.hasDuplicatedItems(bundle, awbVar.b)) {
                        MediaBrowserServiceCompat.this.e(str, fVar, awbVar.b, bundle);
                    }
                }
            }
        }

        public void d(String str, Bundle bundle) {
            this.b.notifyChildrenChanged(str);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public Bundle getBrowserRootHints() {
            if (this.c == null) {
                return null;
            }
            f fVar = MediaBrowserServiceCompat.this.e;
            if (fVar == null) {
                throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            }
            if (fVar.e == null) {
                return null;
            }
            return new Bundle(MediaBrowserServiceCompat.this.e.e);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public androidx.media.b.C0142b getCurrentBrowserInfo() {
            f fVar = MediaBrowserServiceCompat.this.e;
            if (fVar != null) {
                return fVar.d;
            }
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void notifyChildrenChanged(String str, Bundle bundle) {
            d(str, bundle);
            b(str, bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public IBinder onBind(Intent intent) {
            return this.b.onBind(intent);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void onCreate() {
            e eVar = new e(MediaBrowserServiceCompat.this);
            this.b = eVar;
            eVar.onCreate();
        }

        public e onGetRoot(String str, int i, Bundle bundle) {
            Bundle extras;
            int i2 = -1;
            if (bundle == null || bundle.getInt(jz9.p, 0) == 0) {
                extras = null;
            } else {
                bundle.remove(jz9.p);
                this.c = new Messenger(MediaBrowserServiceCompat.this.f);
                extras = new Bundle();
                extras.putInt(jz9.r, 2);
                BundleCompat.putBinder(extras, jz9.s, this.c.getBinder());
                MediaSessionCompat.Token token = MediaBrowserServiceCompat.this.m;
                if (token != null) {
                    IMediaSession extraBinder = token.getExtraBinder();
                    BundleCompat.putBinder(extras, jz9.t, extraBinder == null ? null : extraBinder.asBinder());
                } else {
                    this.a.add(extras);
                }
                i2 = bundle.getInt(jz9.q, -1);
                bundle.remove(jz9.q);
            }
            f fVar = MediaBrowserServiceCompat.this.new f(str, i2, i, bundle, null);
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.e = fVar;
            e eVarOnGetRoot = mediaBrowserServiceCompat.onGetRoot(str, i, bundle);
            MediaBrowserServiceCompat mediaBrowserServiceCompat2 = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat2.e = null;
            if (eVarOnGetRoot == null) {
                return null;
            }
            if (this.c != null) {
                mediaBrowserServiceCompat2.c.add(fVar);
            }
            if (extras == null) {
                extras = eVarOnGetRoot.getExtras();
            } else if (eVarOnGetRoot.getExtras() != null) {
                extras.putAll(eVarOnGetRoot.getExtras());
            }
            return new e(eVarOnGetRoot.getRootId(), extras);
        }

        public void onLoadChildren(String str, n<List<Parcel>> nVar) {
            b bVar = new b(str, nVar);
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.e = mediaBrowserServiceCompat.b;
            mediaBrowserServiceCompat.onLoadChildren(str, bVar);
            MediaBrowserServiceCompat.this.e = null;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void setSessionToken(MediaSessionCompat.Token token) {
            MediaBrowserServiceCompat.this.f.postOrRun(new a(token));
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void notifyChildrenChanged(androidx.media.b.C0142b c0142b, String str, Bundle bundle) {
            a(c0142b, str, bundle);
        }
    }

    public void notifyChildrenChanged(@kya String str, @kya Bundle bundle) {
        if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        }
        if (bundle != null) {
            this.a.notifyChildrenChanged(str, bundle);
            return;
        }
        throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void notifyChildrenChanged(@kya androidx.media.b.C0142b c0142b, @kya String str, @kya Bundle bundle) {
        if (c0142b == null) {
            throw new IllegalArgumentException("remoteUserInfo cannot be null in notifyChildrenChanged");
        }
        if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        }
        if (bundle != null) {
            this.a.notifyChildrenChanged(c0142b, str, bundle);
            return;
        }
        throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
    }
}
