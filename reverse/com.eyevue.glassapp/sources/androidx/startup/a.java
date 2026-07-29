package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import defpackage.dp7;
import defpackage.kya;
import defpackage.l1b;
import defpackage.vef;
import defpackage.zfg;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final String d = "Startup";
    public static volatile a e;
    public static final Object f = new Object();

    @kya
    public final Context c;

    @kya
    public final Set<Class<? extends dp7<?>>> b = new HashSet();

    @kya
    public final Map<Class<?>, Object> a = new HashMap();

    public a(@kya Context context) {
        this.c = context.getApplicationContext();
    }

    public static void d(@kya a aVar) {
        synchronized (f) {
            e = aVar;
        }
    }

    @kya
    private <T> T doInitialize(@kya Class<? extends dp7<?>> cls, @kya Set<Class<?>> set) {
        T t;
        if (zfg.isEnabled()) {
            try {
                zfg.beginSection(cls.getSimpleName());
            } catch (Throwable th) {
                zfg.endSection();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.a.containsKey(cls)) {
            t = (T) this.a.get(cls);
        } else {
            set.add(cls);
            try {
                dp7<?> dp7VarNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                List<Class<? extends dp7<?>>> listDependencies = dp7VarNewInstance.dependencies();
                if (!listDependencies.isEmpty()) {
                    for (Class<? extends dp7<?>> cls2 : listDependencies) {
                        if (!this.a.containsKey(cls2)) {
                            doInitialize(cls2, set);
                        }
                    }
                }
                t = (T) dp7VarNewInstance.create(this.c);
                set.remove(cls);
                this.a.put(cls, t);
            } catch (Throwable th2) {
                throw new vef(th2);
            }
        }
        zfg.endSection();
        return t;
    }

    @kya
    public static a getInstance(@kya Context context) {
        if (e == null) {
            synchronized (f) {
                try {
                    if (e == null) {
                        e = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    public void a() {
        try {
            try {
                zfg.beginSection(d);
                b(this.c.getPackageManager().getProviderInfo(new ComponentName(this.c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
                zfg.endSection();
            } catch (PackageManager.NameNotFoundException e2) {
                throw new vef(e2);
            }
        } catch (Throwable th) {
            zfg.endSection();
            throw th;
        }
    }

    public void b(@l1b Bundle bundle) {
        String string = this.c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (dp7.class.isAssignableFrom(cls)) {
                            this.b.add((Class<? extends dp7<?>>) cls);
                        }
                    }
                }
                Iterator<Class<? extends dp7<?>>> it = this.b.iterator();
                while (it.hasNext()) {
                    doInitialize(it.next(), hashSet);
                }
            } catch (ClassNotFoundException e2) {
                throw new vef(e2);
            }
        }
    }

    @kya
    public <T> T c(@kya Class<? extends dp7<?>> cls) {
        T t;
        synchronized (f) {
            try {
                t = (T) this.a.get(cls);
                if (t == null) {
                    t = (T) doInitialize(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t;
    }

    @kya
    public <T> T initializeComponent(@kya Class<? extends dp7<T>> cls) {
        return (T) c(cls);
    }

    public boolean isEagerlyInitialized(@kya Class<? extends dp7<?>> cls) {
        return this.b.contains(cls);
    }
}
