package defpackage;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class ck2<T> {
    public static final String c = "ComponentDiscovery";
    public static final String d = "com.google.firebase.components.ComponentRegistrar";
    public static final String e = "com.google.firebase.components:";
    public final T a;
    public final c<T> b;

    public static class b implements c<Context> {
        public final Class<? extends Service> a;

        private Bundle getMetadata(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w(ck2.c, "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, this.a), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w(ck2.c, this.a + " has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w(ck2.c, "Application info not found.");
                return null;
            }
        }

        private b(Class<? extends Service> cls) {
            this.a = cls;
        }

        @Override // ck2.c
        public List<String> retrieve(Context context) {
            Bundle metadata = getMetadata(context);
            if (metadata == null) {
                Log.w(ck2.c, "Could not retrieve metadata, returning empty list of registrars.");
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (String str : metadata.keySet()) {
                if (ck2.d.equals(metadata.get(str)) && str.startsWith(ck2.e)) {
                    arrayList.add(str.substring(31));
                }
            }
            return arrayList;
        }
    }

    @mkh
    public interface c<T> {
        List<String> retrieve(T t);
    }

    @mkh
    public ck2(T t, c<T> cVar) {
        this.a = t;
        this.b = cVar;
    }

    public static ck2<Context> forContext(Context context, Class<? extends Service> cls) {
        return new ck2<>(context, new b(cls));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @l1b
    public static ComponentRegistrar instantiate(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
            }
            throw new k18(String.format("Class %s is not an instance of %s", str, d));
        } catch (ClassNotFoundException unused) {
            Log.w(c, String.format("Class %s is not an found.", str));
            return null;
        } catch (IllegalAccessException e2) {
            throw new k18(String.format("Could not instantiate %s.", str), e2);
        } catch (InstantiationException e3) {
            throw new k18(String.format("Could not instantiate %s.", str), e3);
        } catch (NoSuchMethodException e4) {
            throw new k18(String.format("Could not instantiate %s", str), e4);
        } catch (InvocationTargetException e5) {
            throw new k18(String.format("Could not instantiate %s", str), e5);
        }
    }

    @Deprecated
    public List<ComponentRegistrar> discover() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.b.retrieve(this.a).iterator();
        while (it.hasNext()) {
            try {
                ComponentRegistrar componentRegistrarInstantiate = instantiate(it.next());
                if (componentRegistrarInstantiate != null) {
                    arrayList.add(componentRegistrarInstantiate);
                }
            } catch (k18 e2) {
                Log.w(c, "Invalid component registrar.", e2);
            }
        }
        return arrayList;
    }

    public List<zzc<ComponentRegistrar>> discoverLazy() {
        ArrayList arrayList = new ArrayList();
        for (final String str : this.b.retrieve(this.a)) {
            arrayList.add(new zzc() { // from class: bk2
                @Override // defpackage.zzc
                public final Object get() {
                    return ck2.instantiate(str);
                }
            });
        }
        return arrayList;
    }
}
