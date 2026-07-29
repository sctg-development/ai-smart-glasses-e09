package androidx.mediarouter.media;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import defpackage.n1a;
import defpackage.p8a;
import defpackage.r0a;
import defpackage.w3b;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class p {
    public static final String n = "RemotePlaybackClient";
    public static final boolean o = Log.isLoggable(n, 3);
    public final Context a;
    public final androidx.mediarouter.media.g.i b;
    public final d c;
    public final PendingIntent d;
    public final PendingIntent e;
    public final PendingIntent f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public String k;
    public h l;
    public f m;

    public class a extends androidx.mediarouter.media.g.d {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ Intent c;
        public final /* synthetic */ e d;

        public a(String str, String str2, Intent intent, e eVar) {
            this.a = str;
            this.b = str2;
            this.c = intent;
            this.d = eVar;
        }

        @Override // androidx.mediarouter.media.g.d
        public void onError(String str, Bundle bundle) {
            p.this.c(this.c, this.d, str, bundle);
        }

        @Override // androidx.mediarouter.media.g.d
        public void onResult(Bundle bundle) {
            if (bundle != null) {
                String strE = p.e(this.a, bundle.getString(r0a.p));
                p8a p8aVarFromBundle = p8a.fromBundle(bundle.getBundle(r0a.q));
                String strE2 = p.e(this.b, bundle.getString(r0a.t));
                n1a n1aVarFromBundle = n1a.fromBundle(bundle.getBundle(r0a.u));
                p.this.a(strE);
                if (strE != null && strE2 != null && n1aVarFromBundle != null) {
                    if (p.o) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Received result from ");
                        sb.append(this.c.getAction());
                        sb.append(": data=");
                        sb.append(p.b(bundle));
                        sb.append(", sessionId=");
                        sb.append(strE);
                        sb.append(", sessionStatus=");
                        sb.append(p8aVarFromBundle);
                        sb.append(", itemId=");
                        sb.append(strE2);
                        sb.append(", itemStatus=");
                        sb.append(n1aVarFromBundle);
                    }
                    this.d.onResult(bundle, strE, p8aVarFromBundle, strE2, n1aVarFromBundle);
                    return;
                }
            }
            p.this.d(this.c, this.d, bundle);
        }
    }

    public class b extends androidx.mediarouter.media.g.d {
        public final /* synthetic */ String a;
        public final /* synthetic */ Intent b;
        public final /* synthetic */ g c;

        public b(String str, Intent intent, g gVar) {
            this.a = str;
            this.b = intent;
            this.c = gVar;
        }

        @Override // androidx.mediarouter.media.g.d
        public void onError(String str, Bundle bundle) {
            p.this.c(this.b, this.c, str, bundle);
        }

        @Override // androidx.mediarouter.media.g.d
        public void onResult(Bundle bundle) {
            boolean zEquals;
            boolean zEquals2;
            if (bundle != null) {
                String strE = p.e(this.a, bundle.getString(r0a.p));
                p8a p8aVarFromBundle = p8a.fromBundle(bundle.getBundle(r0a.q));
                p.this.a(strE);
                if (strE != null) {
                    if (p.o) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Received result from ");
                        sb.append(this.b.getAction());
                        sb.append(": data=");
                        sb.append(p.b(bundle));
                        sb.append(", sessionId=");
                        sb.append(strE);
                        sb.append(", sessionStatus=");
                        sb.append(p8aVarFromBundle);
                    }
                    try {
                        this.c.onResult(bundle, strE, p8aVarFromBundle);
                        if (zEquals) {
                            if (zEquals2) {
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } finally {
                        if (this.b.getAction().equals(r0a.n) && strE.equals(p.this.k)) {
                            p.this.setSessionId(null);
                        }
                    }
                }
            }
            p.this.d(this.b, this.c, bundle);
        }
    }

    public static abstract class c {
        public void onError(String str, int i, Bundle bundle) {
        }
    }

    public final class d extends BroadcastReceiver {
        public static final String b = "androidx.mediarouter.media.actions.ACTION_ITEM_STATUS_CHANGED";
        public static final String c = "androidx.mediarouter.media.actions.ACTION_SESSION_STATUS_CHANGED";
        public static final String d = "androidx.mediarouter.media.actions.ACTION_MESSAGE_RECEIVED";

        public d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String stringExtra = intent.getStringExtra(r0a.p);
            if (stringExtra == null || !stringExtra.equals(p.this.k)) {
                Log.w(p.n, "Discarding spurious status callback with missing or invalid session id: sessionId=" + stringExtra);
                return;
            }
            p8a p8aVarFromBundle = p8a.fromBundle(intent.getBundleExtra(r0a.q));
            String action = intent.getAction();
            if (action.equals(b)) {
                String stringExtra2 = intent.getStringExtra(r0a.t);
                if (stringExtra2 == null) {
                    Log.w(p.n, "Discarding spurious status callback with missing item id.");
                    return;
                }
                n1a n1aVarFromBundle = n1a.fromBundle(intent.getBundleExtra(r0a.u));
                if (n1aVarFromBundle == null) {
                    Log.w(p.n, "Discarding spurious status callback with missing item status.");
                    return;
                }
                if (p.o) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Received item status callback: sessionId=");
                    sb.append(stringExtra);
                    sb.append(", sessionStatus=");
                    sb.append(p8aVarFromBundle);
                    sb.append(", itemId=");
                    sb.append(stringExtra2);
                    sb.append(", itemStatus=");
                    sb.append(n1aVarFromBundle);
                }
                h hVar = p.this.l;
                if (hVar != null) {
                    hVar.onItemStatusChanged(intent.getExtras(), stringExtra, p8aVarFromBundle, stringExtra2, n1aVarFromBundle);
                    return;
                }
                return;
            }
            if (!action.equals(c)) {
                if (action.equals(d)) {
                    if (p.o) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Received message callback: sessionId=");
                        sb2.append(stringExtra);
                    }
                    f fVar = p.this.m;
                    if (fVar != null) {
                        fVar.onMessageReceived(stringExtra, intent.getBundleExtra(r0a.z));
                        return;
                    }
                    return;
                }
                return;
            }
            if (p8aVarFromBundle == null) {
                Log.w(p.n, "Discarding spurious media status callback with missing session status.");
                return;
            }
            if (p.o) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Received session status callback: sessionId=");
                sb3.append(stringExtra);
                sb3.append(", sessionStatus=");
                sb3.append(p8aVarFromBundle);
            }
            h hVar2 = p.this.l;
            if (hVar2 != null) {
                hVar2.onSessionStatusChanged(intent.getExtras(), stringExtra, p8aVarFromBundle);
            }
        }
    }

    public static abstract class e extends c {
        public void onResult(Bundle bundle, String str, p8a p8aVar, String str2, n1a n1aVar) {
        }
    }

    public interface f {
        void onMessageReceived(String str, Bundle bundle);
    }

    public static abstract class g extends c {
        public void onResult(Bundle bundle, String str, p8a p8aVar) {
        }
    }

    public static abstract class h {
        public void onItemStatusChanged(Bundle bundle, String str, p8a p8aVar, String str2, n1a n1aVar) {
        }

        public void onSessionChanged(String str) {
        }

        public void onSessionStatusChanged(Bundle bundle, String str, p8a p8aVar) {
        }
    }

    public p(Context context, androidx.mediarouter.media.g.i iVar) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        if (iVar == null) {
            throw new IllegalArgumentException("route must not be null");
        }
        this.a = context;
        this.b = iVar;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(d.b);
        intentFilter.addAction(d.c);
        intentFilter.addAction(d.d);
        d dVar = new d();
        this.c = dVar;
        context.registerReceiver(dVar, intentFilter);
        Intent intent = new Intent(d.b);
        intent.setPackage(context.getPackageName());
        this.d = PendingIntent.getBroadcast(context, 0, intent, 0);
        Intent intent2 = new Intent(d.c);
        intent2.setPackage(context.getPackageName());
        this.e = PendingIntent.getBroadcast(context, 0, intent2, 0);
        Intent intent3 = new Intent(d.d);
        intent3.setPackage(context.getPackageName());
        this.f = PendingIntent.getBroadcast(context, 0, intent3, 0);
        detectFeatures();
    }

    public static String b(Bundle bundle) {
        if (bundle == null) {
            return "null";
        }
        bundle.size();
        return bundle.toString();
    }

    private void detectFeatures() {
        boolean z = false;
        boolean z2 = routeSupportsAction(r0a.d) && routeSupportsAction(r0a.f) && routeSupportsAction(r0a.g) && routeSupportsAction(r0a.i) && routeSupportsAction(r0a.j) && routeSupportsAction(r0a.k);
        this.g = z2;
        this.h = z2 && routeSupportsAction(r0a.e) && routeSupportsAction(r0a.h);
        if (this.g && routeSupportsAction(r0a.l) && routeSupportsAction(r0a.m) && routeSupportsAction(r0a.n)) {
            z = true;
        }
        this.i = z;
        this.j = doesRouteSupportMessaging();
    }

    private boolean doesRouteSupportMessaging() {
        Iterator<IntentFilter> it = this.b.getControlFilters().iterator();
        while (it.hasNext()) {
            if (it.next().hasAction(r0a.o)) {
                return true;
            }
        }
        return false;
    }

    public static String e(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        if (str == null || str.equals(str2)) {
            return str2;
        }
        return null;
    }

    private static void logRequest(Intent intent) {
        if (o) {
            StringBuilder sb = new StringBuilder();
            sb.append("Sending request: ");
            sb.append(intent);
        }
    }

    private void performItemAction(Intent intent, String str, String str2, Bundle bundle, e eVar) {
        intent.addCategory(r0a.c);
        if (str != null) {
            intent.putExtra(r0a.p, str);
        }
        if (str2 != null) {
            intent.putExtra(r0a.t, str2);
        }
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        logRequest(intent);
        this.b.sendControlRequest(intent, new a(str, str2, intent, eVar));
    }

    private void performSessionAction(Intent intent, String str, Bundle bundle, g gVar) {
        intent.addCategory(r0a.c);
        if (str != null) {
            intent.putExtra(r0a.p, str);
        }
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        logRequest(intent);
        this.b.sendControlRequest(intent, new b(str, intent, gVar));
    }

    private void playOrEnqueue(Uri uri, String str, Bundle bundle, long j, Bundle bundle2, e eVar, String str2) {
        if (uri == null) {
            throw new IllegalArgumentException("contentUri must not be null");
        }
        throwIfRemotePlaybackNotSupported();
        if (str2.equals(r0a.e)) {
            throwIfQueuingNotSupported();
        }
        Intent intent = new Intent(str2);
        intent.setDataAndType(uri, str);
        intent.putExtra(r0a.y, this.d);
        if (bundle != null) {
            intent.putExtra(r0a.w, bundle);
        }
        if (j != 0) {
            intent.putExtra(r0a.v, j);
        }
        performItemAction(intent, this.k, null, bundle2, eVar);
    }

    private boolean routeSupportsAction(String str) {
        return this.b.supportsControlAction(r0a.c, str);
    }

    private void throwIfMessageNotSupported() {
        if (!this.j) {
            throw new UnsupportedOperationException("The route does not support message.");
        }
    }

    private void throwIfNoCurrentSession() {
        if (this.k == null) {
            throw new IllegalStateException("There is no current session.");
        }
    }

    private void throwIfQueuingNotSupported() {
        if (!this.h) {
            throw new UnsupportedOperationException("The route does not support queuing.");
        }
    }

    private void throwIfRemotePlaybackNotSupported() {
        if (!this.g) {
            throw new UnsupportedOperationException("The route does not support remote playback.");
        }
    }

    private void throwIfSessionManagementNotSupported() {
        if (!this.i) {
            throw new UnsupportedOperationException("The route does not support session management.");
        }
    }

    public void a(String str) {
        if (str != null) {
            setSessionId(str);
        }
    }

    public void c(Intent intent, c cVar, String str, Bundle bundle) {
        int i = bundle != null ? bundle.getInt(r0a.A, 0) : 0;
        if (o) {
            Log.w(n, "Received error from " + intent.getAction() + ": error=" + str + ", code=" + i + ", data=" + b(bundle));
        }
        cVar.onError(str, i, bundle);
    }

    public void d(Intent intent, c cVar, Bundle bundle) {
        Log.w(n, "Received invalid result data from " + intent.getAction() + ": data=" + b(bundle));
        cVar.onError(null, 0, bundle);
    }

    public void endSession(Bundle bundle, g gVar) {
        throwIfSessionManagementNotSupported();
        throwIfNoCurrentSession();
        performSessionAction(new Intent(r0a.n), this.k, bundle, gVar);
    }

    public void enqueue(Uri uri, String str, Bundle bundle, long j, Bundle bundle2, e eVar) {
        playOrEnqueue(uri, str, bundle, j, bundle2, eVar, r0a.e);
    }

    public String getSessionId() {
        return this.k;
    }

    public void getSessionStatus(Bundle bundle, g gVar) {
        throwIfSessionManagementNotSupported();
        throwIfNoCurrentSession();
        performSessionAction(new Intent(r0a.m), this.k, bundle, gVar);
    }

    public void getStatus(String str, Bundle bundle, e eVar) {
        if (str == null) {
            throw new IllegalArgumentException("itemId must not be null");
        }
        throwIfNoCurrentSession();
        performItemAction(new Intent(r0a.g), this.k, str, bundle, eVar);
    }

    public boolean hasSession() {
        return this.k != null;
    }

    public boolean isMessagingSupported() {
        return this.j;
    }

    public boolean isQueuingSupported() {
        return this.h;
    }

    public boolean isRemotePlaybackSupported() {
        return this.g;
    }

    public boolean isSessionManagementSupported() {
        return this.i;
    }

    public void pause(Bundle bundle, g gVar) {
        throwIfNoCurrentSession();
        performSessionAction(new Intent(r0a.i), this.k, bundle, gVar);
    }

    public void play(Uri uri, String str, Bundle bundle, long j, Bundle bundle2, e eVar) {
        playOrEnqueue(uri, str, bundle, j, bundle2, eVar, r0a.d);
    }

    public void release() {
        this.a.unregisterReceiver(this.c);
    }

    public void remove(String str, Bundle bundle, e eVar) {
        if (str == null) {
            throw new IllegalArgumentException("itemId must not be null");
        }
        throwIfQueuingNotSupported();
        throwIfNoCurrentSession();
        performItemAction(new Intent(r0a.h), this.k, str, bundle, eVar);
    }

    public void resume(Bundle bundle, g gVar) {
        throwIfNoCurrentSession();
        performSessionAction(new Intent(r0a.j), this.k, bundle, gVar);
    }

    public void seek(String str, long j, Bundle bundle, e eVar) {
        if (str == null) {
            throw new IllegalArgumentException("itemId must not be null");
        }
        throwIfNoCurrentSession();
        Intent intent = new Intent(r0a.f);
        intent.putExtra(r0a.v, j);
        performItemAction(intent, this.k, str, bundle, eVar);
    }

    public void sendMessage(Bundle bundle, g gVar) {
        throwIfNoCurrentSession();
        throwIfMessageNotSupported();
        performSessionAction(new Intent(r0a.o), this.k, bundle, gVar);
    }

    public void setOnMessageReceivedListener(f fVar) {
        this.m = fVar;
    }

    public void setSessionId(String str) {
        if (w3b.equals(this.k, str)) {
            return;
        }
        if (o) {
            StringBuilder sb = new StringBuilder();
            sb.append("Session id is now: ");
            sb.append(str);
        }
        this.k = str;
        h hVar = this.l;
        if (hVar != null) {
            hVar.onSessionChanged(str);
        }
    }

    public void setStatusCallback(h hVar) {
        this.l = hVar;
    }

    public void startSession(Bundle bundle, g gVar) {
        throwIfSessionManagementNotSupported();
        Intent intent = new Intent(r0a.l);
        intent.putExtra(r0a.r, this.e);
        if (this.j) {
            intent.putExtra(r0a.s, this.f);
        }
        performSessionAction(intent, null, bundle, gVar);
    }

    public void stop(Bundle bundle, g gVar) {
        throwIfNoCurrentSession();
        performSessionAction(new Intent(r0a.k), this.k, bundle, gVar);
    }
}
