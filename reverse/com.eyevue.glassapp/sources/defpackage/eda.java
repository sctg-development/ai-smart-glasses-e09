package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@p3f
public class eda implements zl0 {
    public static final String d = "BackendRegistry";
    public static final String e = "backend:";
    public final a a;
    public final c63 b;
    public final Map<String, lqg> c;

    public static class a {
        public final Context a;
        public Map<String, String> b = null;

        public a(Context context) {
            this.a = context;
        }

        private Map<String, String> discover(Context context) {
            Bundle metadata = getMetadata(context);
            if (metadata == null) {
                Log.w(eda.d, "Could not retrieve metadata, returning empty list of transport backends.");
                return Collections.emptyMap();
            }
            HashMap map = new HashMap();
            for (String str : metadata.keySet()) {
                Object obj = metadata.get(str);
                if ((obj instanceof String) && str.startsWith(eda.e)) {
                    for (String str2 : ((String) obj).split(",", -1)) {
                        String strTrim = str2.trim();
                        if (!strTrim.isEmpty()) {
                            map.put(strTrim, str.substring(8));
                        }
                    }
                }
            }
            return map;
        }

        private Map<String, String> getBackendProviders() {
            if (this.b == null) {
                this.b = discover(this.a);
            }
            return this.b;
        }

        private static Bundle getMetadata(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w(eda.d, "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w(eda.d, "TransportBackendDiscovery has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w(eda.d, "Application info not found.");
                return null;
            }
        }

        @l1b
        public wl0 a(String str) {
            String str2 = getBackendProviders().get(str);
            if (str2 == null) {
                return null;
            }
            try {
                return (wl0) Class.forName(str2).asSubclass(wl0.class).getDeclaredConstructor(null).newInstance(null);
            } catch (ClassNotFoundException e) {
                Log.w(eda.d, String.format("Class %s is not found.", str2), e);
                return null;
            } catch (IllegalAccessException e2) {
                Log.w(eda.d, String.format("Could not instantiate %s.", str2), e2);
                return null;
            } catch (InstantiationException e3) {
                Log.w(eda.d, String.format("Could not instantiate %s.", str2), e3);
                return null;
            } catch (NoSuchMethodException e4) {
                Log.w(eda.d, String.format("Could not instantiate %s", str2), e4);
                return null;
            } catch (InvocationTargetException e5) {
                Log.w(eda.d, String.format("Could not instantiate %s", str2), e5);
                return null;
            }
        }
    }

    @ip7
    public eda(Context context, c63 c63Var) {
        this(new a(context), c63Var);
    }

    @Override // defpackage.zl0
    @l1b
    public synchronized lqg get(String str) {
        if (this.c.containsKey(str)) {
            return this.c.get(str);
        }
        wl0 wl0VarA = this.a.a(str);
        if (wl0VarA == null) {
            return null;
        }
        lqg lqgVarCreate = wl0VarA.create(this.b.a(str));
        this.c.put(str, lqgVarCreate);
        return lqgVarCreate;
    }

    public eda(a aVar, c63 c63Var) {
        this.c = new HashMap();
        this.a = aVar;
        this.b = c63Var;
    }
}
