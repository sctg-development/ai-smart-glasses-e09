package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import androidx.browser.trusted.TrustedWebActivityService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ysg {
    public static final String c = "TWAConnectionPool";
    public final Context a;
    public final Map<Uri, vr2> b = new HashMap();

    public static class a extends AsyncTask<Void, Void, Exception> {
        public final Context a;
        public final Intent b;
        public final vr2 c;

        public a(Context context, Intent intent, vr2 vr2Var) {
            this.a = context.getApplicationContext();
            this.b = intent;
            this.c = vr2Var;
        }

        @Override // android.os.AsyncTask
        @l1b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Exception doInBackground(Void... voidArr) {
            try {
                if (this.a.bindService(this.b, this.c, 4097)) {
                    return null;
                }
                this.a.unbindService(this.c);
                return new IllegalStateException("Could not bind to the service");
            } catch (SecurityException e) {
                Log.w(ysg.c, "SecurityException while binding.", e);
                return e;
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Exception exc) {
            if (exc != null) {
                this.c.cancel(exc);
            }
        }
    }

    private ysg(@kya Context context) {
        this.a = context.getApplicationContext();
    }

    @kya
    public static ysg create(@kya Context context) {
        return new ysg(context);
    }

    @l1b
    private Intent createServiceIntent(Context context, Uri uri, Set<ceg> set, boolean z) {
        if (set == null || set.size() == 0) {
            return null;
        }
        Intent intent = new Intent();
        intent.setData(uri);
        intent.setAction("android.intent.action.VIEW");
        Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent, 65536).iterator();
        String str = null;
        while (it.hasNext()) {
            String str2 = it.next().activityInfo.packageName;
            Iterator<ceg> it2 = set.iterator();
            while (it2.hasNext()) {
                if (it2.next().matches(str2, context.getPackageManager())) {
                    str = str2;
                    break;
                }
            }
        }
        if (str == null) {
            if (z) {
                Log.w(c, "No TWA candidates for " + uri + " have been registered.");
            }
            return null;
        }
        Intent intent2 = new Intent();
        intent2.setPackage(str);
        intent2.setAction(TrustedWebActivityService.d);
        ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent2, 131072);
        if (resolveInfoResolveService == null) {
            if (z) {
                Log.w(c, "Could not find TWAService for " + str);
            }
            return null;
        }
        if (z) {
            Log.i(c, "Found " + resolveInfoResolveService.serviceInfo.name + " to handle request for " + uri);
        }
        Intent intent3 = new Intent();
        intent3.setComponent(new ComponentName(str, resolveInfoResolveService.serviceInfo.name));
        return intent3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$connect$0(Uri uri) {
        this.b.remove(uri);
    }

    public void b() {
        Iterator<vr2> it = this.b.values().iterator();
        while (it.hasNext()) {
            this.a.unbindService(it.next());
        }
        this.b.clear();
    }

    @be9
    @kya
    public lx8<androidx.browser.trusted.a> connect(@kya final Uri uri, @kya Set<ceg> set, @kya Executor executor) {
        vr2 vr2Var = this.b.get(uri);
        if (vr2Var != null) {
            return vr2Var.getServiceWrapper();
        }
        Intent intentCreateServiceIntent = createServiceIntent(this.a, uri, set, true);
        if (intentCreateServiceIntent == null) {
            return kp6.a(new IllegalArgumentException("No service exists for scope"));
        }
        vr2 vr2Var2 = new vr2(new Runnable() { // from class: xsg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$connect$0(uri);
            }
        });
        this.b.put(uri, vr2Var2);
        new a(this.a, intentCreateServiceIntent, vr2Var2).executeOnExecutor(executor, new Void[0]);
        return vr2Var2.getServiceWrapper();
    }

    @be9
    public boolean serviceExistsForScope(@kya Uri uri, @kya Set<ceg> set) {
        return (this.b.get(uri) == null && createServiceIntent(this.a, uri, set, false) == null) ? false : true;
    }
}
