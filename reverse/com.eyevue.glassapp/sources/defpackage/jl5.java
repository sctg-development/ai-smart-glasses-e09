package defpackage;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public class jl5 {
    public static final String k = "FirebaseApp";

    @kya
    public static final String l = "[DEFAULT]";
    public static final Object m = new Object();

    @k07("LOCK")
    public static final Map<String, jl5> n = new t60();
    public final Context a;
    public final String b;
    public final yn5 c;
    public final pk2 d;
    public final ik8<ef3> g;
    public final zzc<hq3> h;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final AtomicBoolean f = new AtomicBoolean();
    public final List<a> i = new CopyOnWriteArrayList();
    public final List<ol5> j = new CopyOnWriteArrayList();

    @KeepForSdk
    public interface a {
        @KeepForSdk
        void onBackgroundStateChanged(boolean z);
    }

    @pxf(14)
    public static class b implements BackgroundDetector.BackgroundStateChangeListener {
        public static AtomicReference<b> a = new AtomicReference<>();

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void ensureBackgroundStateListenerRegistered(Context context) {
            if (PlatformVersion.isAtLeastIceCreamSandwich() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (a.get() == null) {
                    b bVar = new b();
                    if (fra.a(a, null, bVar)) {
                        BackgroundDetector.initialize(application);
                        BackgroundDetector.getInstance().addListener(bVar);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
        public void onBackgroundStateChanged(boolean z) {
            synchronized (jl5.m) {
                try {
                    for (jl5 jl5Var : new ArrayList(jl5.n.values())) {
                        if (jl5Var.e.get()) {
                            jl5Var.notifyBackgroundStateChangeListeners(z);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @pxf(24)
    public static class c extends BroadcastReceiver {
        public static AtomicReference<c> b = new AtomicReference<>();
        public final Context a;

        public c(Context context) {
            this.a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void ensureReceiverRegistered(Context context) {
            if (b.get() == null) {
                c cVar = new c(context);
                if (fra.a(b, null, cVar)) {
                    context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (jl5.m) {
                try {
                    Iterator<jl5> it = jl5.n.values().iterator();
                    while (it.hasNext()) {
                        it.next().initializeAllApis();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            unregister();
        }

        public void unregister() {
            this.a.unregisterReceiver(this);
        }
    }

    public jl5(final Context context, String str, yn5 yn5Var) {
        this.a = (Context) Preconditions.checkNotNull(context);
        this.b = Preconditions.checkNotEmpty(str);
        this.c = (yn5) Preconditions.checkNotNull(yn5Var);
        xef startupTime = FirebaseInitProvider.getStartupTime();
        lo5.pushTrace("Firebase");
        lo5.pushTrace(ck2.c);
        List<zzc<ComponentRegistrar>> listDiscoverLazy = ck2.forContext(context, ComponentDiscoveryService.class).discoverLazy();
        lo5.popTrace();
        lo5.pushTrace("Runtime");
        pk2.b processor = pk2.builder(tzg.INSTANCE).addLazyComponentRegistrars(listDiscoverLazy).addComponentRegistrar(new FirebaseCommonRegistrar()).addComponentRegistrar(new ExecutorsRegistrar()).addComponent(oj2.of(context, (Class<Context>) Context.class, (Class<? super Context>[]) new Class[0])).addComponent(oj2.of(this, (Class<jl5>) jl5.class, (Class<? super jl5>[]) new Class[0])).addComponent(oj2.of(yn5Var, (Class<yn5>) yn5.class, (Class<? super yn5>[]) new Class[0])).setProcessor(new gk2());
        if (k7h.isUserUnlocked(context) && FirebaseInitProvider.isCurrentlyInitializing()) {
            processor.addComponent(oj2.of(startupTime, (Class<xef>) xef.class, (Class<? super xef>[]) new Class[0]));
        }
        pk2 pk2VarBuild = processor.build();
        this.d = pk2VarBuild;
        lo5.popTrace();
        this.g = new ik8<>(new zzc() { // from class: hl5
            @Override // defpackage.zzc
            public final Object get() {
                return this.a.lambda$new$0(context);
            }
        });
        this.h = pk2VarBuild.getProvider(hq3.class);
        addBackgroundStateChangeListener(new a() { // from class: il5
            @Override // jl5.a
            public final void onBackgroundStateChanged(boolean z) {
                this.a.lambda$new$1(z);
            }
        });
        lo5.popTrace();
    }

    private void checkNotDeleted() {
        Preconditions.checkState(!this.f.get(), "FirebaseApp was deleted");
    }

    @mkh
    public static void clearInstancesForTest() {
        synchronized (m) {
            n.clear();
        }
    }

    private static List<String> getAllAppNames() {
        ArrayList arrayList = new ArrayList();
        synchronized (m) {
            try {
                Iterator<jl5> it = n.values().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getName());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    @kya
    public static List<jl5> getApps(@kya Context context) {
        ArrayList arrayList;
        synchronized (m) {
            arrayList = new ArrayList(n.values());
        }
        return arrayList;
    }

    @kya
    public static jl5 getInstance() {
        jl5 jl5Var;
        synchronized (m) {
            try {
                jl5Var = n.get(l);
                if (jl5Var == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + ProcessUtils.getMyProcessName() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                jl5Var.h.get().registerHeartBeat();
            } catch (Throwable th) {
                throw th;
            }
        }
        return jl5Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initializeAllApis() {
        if (!k7h.isUserUnlocked(this.a)) {
            Log.i(k, "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + getName());
            c.ensureReceiverRegistered(this.a);
            return;
        }
        Log.i(k, "Device unlocked: initializing all Firebase APIs for app " + getName());
        this.d.initializeEagerComponents(isDefaultApp());
        this.h.get().registerHeartBeat();
    }

    @l1b
    public static jl5 initializeApp(@kya Context context) {
        synchronized (m) {
            try {
                if (n.containsKey(l)) {
                    return getInstance();
                }
                yn5 yn5VarFromResource = yn5.fromResource(context);
                if (yn5VarFromResource == null) {
                    Log.w(k, "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return initializeApp(context, yn5VarFromResource);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ef3 lambda$new$0(Context context) {
        return new ef3(context, getPersistenceKey(), (q1d) this.d.get(q1d.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(boolean z) {
        if (z) {
            return;
        }
        this.h.get().registerHeartBeat();
    }

    private static String normalize(@kya String str) {
        return str.trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyBackgroundStateChangeListeners(boolean z) {
        Iterator<a> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().onBackgroundStateChanged(z);
        }
    }

    private void notifyOnAppDeleted() {
        Iterator<ol5> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().onDeleted(this.b, this.c);
        }
    }

    @KeepForSdk
    public void addBackgroundStateChangeListener(a aVar) {
        checkNotDeleted();
        if (this.e.get() && BackgroundDetector.getInstance().isInBackground()) {
            aVar.onBackgroundStateChanged(true);
        }
        this.i.add(aVar);
    }

    @KeepForSdk
    public void addLifecycleEventListener(@kya ol5 ol5Var) {
        checkNotDeleted();
        Preconditions.checkNotNull(ol5Var);
        this.j.add(ol5Var);
    }

    public void delete() {
        if (this.f.compareAndSet(false, true)) {
            synchronized (m) {
                n.remove(this.b);
            }
            notifyOnAppDeleted();
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof jl5) {
            return this.b.equals(((jl5) obj).getName());
        }
        return false;
    }

    @fpd({fpd.a.TESTS})
    @mkh
    public void g() {
        this.d.initializeAllComponentsForTests();
    }

    @KeepForSdk
    public <T> T get(Class<T> cls) {
        checkNotDeleted();
        return (T) this.d.get(cls);
    }

    @kya
    public Context getApplicationContext() {
        checkNotDeleted();
        return this.a;
    }

    @kya
    public String getName() {
        checkNotDeleted();
        return this.b;
    }

    @kya
    public yn5 getOptions() {
        checkNotDeleted();
        return this.c;
    }

    @KeepForSdk
    public String getPersistenceKey() {
        return Base64Utils.encodeUrlSafeNoPadding(getName().getBytes(Charset.defaultCharset())) + "+" + Base64Utils.encodeUrlSafeNoPadding(getOptions().getApplicationId().getBytes(Charset.defaultCharset()));
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    @KeepForSdk
    public boolean isDataCollectionDefaultEnabled() {
        checkNotDeleted();
        return this.g.get().isEnabled();
    }

    @KeepForSdk
    @mkh
    public boolean isDefaultApp() {
        return l.equals(getName());
    }

    @KeepForSdk
    public void removeBackgroundStateChangeListener(a aVar) {
        checkNotDeleted();
        this.i.remove(aVar);
    }

    @KeepForSdk
    public void removeLifecycleEventListener(@kya ol5 ol5Var) {
        checkNotDeleted();
        Preconditions.checkNotNull(ol5Var);
        this.j.remove(ol5Var);
    }

    public void setAutomaticResourceManagementEnabled(boolean z) {
        checkNotDeleted();
        if (this.e.compareAndSet(!z, z)) {
            boolean zIsInBackground = BackgroundDetector.getInstance().isInBackground();
            if (z && zIsInBackground) {
                notifyBackgroundStateChangeListeners(true);
            } else {
                if (z || !zIsInBackground) {
                    return;
                }
                notifyBackgroundStateChangeListeners(false);
            }
        }
    }

    @KeepForSdk
    public void setDataCollectionDefaultEnabled(Boolean bool) {
        checkNotDeleted();
        this.g.get().setEnabled(bool);
    }

    public String toString() {
        return Objects.toStringHelper(this).add("name", this.b).add("options", this.c).toString();
    }

    @KeepForSdk
    @Deprecated
    public void setDataCollectionDefaultEnabled(boolean z) {
        setDataCollectionDefaultEnabled(Boolean.valueOf(z));
    }

    @KeepForSdk
    public static String getPersistenceKey(String str, yn5 yn5Var) {
        return Base64Utils.encodeUrlSafeNoPadding(str.getBytes(Charset.defaultCharset())) + "+" + Base64Utils.encodeUrlSafeNoPadding(yn5Var.getApplicationId().getBytes(Charset.defaultCharset()));
    }

    @kya
    public static jl5 getInstance(@kya String str) {
        jl5 jl5Var;
        String str2;
        synchronized (m) {
            try {
                jl5Var = n.get(normalize(str));
                if (jl5Var != null) {
                    jl5Var.h.get().registerHeartBeat();
                } else {
                    List<String> allAppNames = getAllAppNames();
                    if (allAppNames.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", allAppNames);
                    }
                    throw new IllegalStateException(String.format("FirebaseApp with name %s doesn't exist. %s", str, str2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jl5Var;
    }

    @kya
    public static jl5 initializeApp(@kya Context context, @kya yn5 yn5Var) {
        return initializeApp(context, yn5Var, l);
    }

    @kya
    public static jl5 initializeApp(@kya Context context, @kya yn5 yn5Var, @kya String str) {
        jl5 jl5Var;
        b.ensureBackgroundStateListenerRegistered(context);
        String strNormalize = normalize(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (m) {
            Map<String, jl5> map = n;
            Preconditions.checkState(!map.containsKey(strNormalize), "FirebaseApp name " + strNormalize + " already exists!");
            Preconditions.checkNotNull(context, "Application context cannot be null.");
            jl5Var = new jl5(context, strNormalize, yn5Var);
            map.put(strNormalize, jl5Var);
        }
        jl5Var.initializeAllApis();
        return jl5Var;
    }
}
