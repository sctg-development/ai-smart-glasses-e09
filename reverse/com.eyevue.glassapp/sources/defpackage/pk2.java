package defpackage;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public class pk2 implements wj2, ek2 {
    public static final zzc<Set<Object>> i = new zzc() { // from class: lk2
        @Override // defpackage.zzc
        public final Object get() {
            return Collections.emptySet();
        }
    };
    public final Map<oj2<?>, zzc<?>> a;
    public final Map<f2d<?>, zzc<?>> b;
    public final Map<f2d<?>, zo8<?>> c;
    public final List<zzc<ComponentRegistrar>> d;
    public Set<String> e;
    public final mx4 f;
    public final AtomicReference<Boolean> g;
    public final jk2 h;

    public static final class b {
        public final Executor a;
        public final List<zzc<ComponentRegistrar>> b = new ArrayList();
        public final List<oj2<?>> c = new ArrayList();
        public jk2 d = jk2.a;

        public b(Executor executor) {
            this.a = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ ComponentRegistrar lambda$addComponentRegistrar$0(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }

        @vn1
        public b addComponent(oj2<?> oj2Var) {
            this.c.add(oj2Var);
            return this;
        }

        @vn1
        public b addComponentRegistrar(final ComponentRegistrar componentRegistrar) {
            this.b.add(new zzc() { // from class: qk2
                @Override // defpackage.zzc
                public final Object get() {
                    return pk2.b.lambda$addComponentRegistrar$0(componentRegistrar);
                }
            });
            return this;
        }

        @vn1
        public b addLazyComponentRegistrars(Collection<zzc<ComponentRegistrar>> collection) {
            this.b.addAll(collection);
            return this;
        }

        public pk2 build() {
            return new pk2(this.a, this.b, this.c, this.d);
        }

        @vn1
        public b setProcessor(jk2 jk2Var) {
            this.d = jk2Var;
            return this;
        }
    }

    public static b builder(Executor executor) {
        return new b(executor);
    }

    private void discoverComponents(List<oj2<?>> list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<zzc<ComponentRegistrar>> it = this.d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = it.next().get();
                    if (componentRegistrar != null) {
                        list.addAll(this.h.processRegistrar(componentRegistrar));
                        it.remove();
                    }
                } catch (k18 e) {
                    it.remove();
                    Log.w(ck2.c, "Invalid component registrar.", e);
                }
            }
            Iterator<oj2<?>> it2 = list.iterator();
            while (it2.hasNext()) {
                for (Object obj : it2.next().getProvidedInterfaces().toArray()) {
                    if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (this.e.contains(obj.toString())) {
                            it2.remove();
                            break;
                        }
                        this.e.add(obj.toString());
                    }
                }
            }
            if (this.a.isEmpty()) {
                yd3.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.a.keySet());
                arrayList2.addAll(list);
                yd3.a(arrayList2);
            }
            for (final oj2<?> oj2Var : list) {
                this.a.put(oj2Var, new ik8(new zzc() { // from class: mk2
                    @Override // defpackage.zzc
                    public final Object get() {
                        return this.a.lambda$discoverComponents$0(oj2Var);
                    }
                }));
            }
            arrayList.addAll(processInstanceComponents(list));
            arrayList.addAll(processSetComponents());
            processDependencies();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((Runnable) it3.next()).run();
        }
        maybeInitializeEagerComponents();
    }

    private void doInitializeEagerComponents(Map<oj2<?>, zzc<?>> map, boolean z) {
        for (Map.Entry<oj2<?>, zzc<?>> entry : map.entrySet()) {
            oj2<?> key = entry.getKey();
            zzc<?> value = entry.getValue();
            if (key.isAlwaysEager() || (key.isEagerInDefaultApp() && z)) {
                value.get();
            }
        }
        this.f.b();
    }

    private static <T> List<T> iterableToList(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$discoverComponents$0(oj2 oj2Var) {
        return oj2Var.getFactory().create(new hpd(oj2Var, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ComponentRegistrar lambda$toProviders$1(ComponentRegistrar componentRegistrar) {
        return componentRegistrar;
    }

    private void maybeInitializeEagerComponents() {
        Boolean bool = this.g.get();
        if (bool != null) {
            doInitializeEagerComponents(this.a, bool.booleanValue());
        }
    }

    private void processDependencies() {
        for (oj2<?> oj2Var : this.a.keySet()) {
            for (iz3 iz3Var : oj2Var.getDependencies()) {
                if (iz3Var.isSet() && !this.c.containsKey(iz3Var.getInterface())) {
                    this.c.put(iz3Var.getInterface(), zo8.b(Collections.emptySet()));
                } else if (this.b.containsKey(iz3Var.getInterface())) {
                    continue;
                } else {
                    if (iz3Var.isRequired()) {
                        throw new sfa(String.format("Unsatisfied dependency for component %s: %s", oj2Var, iz3Var.getInterface()));
                    }
                    if (!iz3Var.isSet()) {
                        this.b.put(iz3Var.getInterface(), mqb.d());
                    }
                }
            }
        }
    }

    private List<Runnable> processInstanceComponents(List<oj2<?>> list) {
        ArrayList arrayList = new ArrayList();
        for (oj2<?> oj2Var : list) {
            if (oj2Var.isValue()) {
                final zzc<?> zzcVar = this.a.get(oj2Var);
                for (f2d<? super Object> f2dVar : oj2Var.getProvidedInterfaces()) {
                    if (this.b.containsKey(f2dVar)) {
                        final mqb mqbVar = (mqb) this.b.get(f2dVar);
                        arrayList.add(new Runnable() { // from class: nk2
                            @Override // java.lang.Runnable
                            public final void run() {
                                mqbVar.f(zzcVar);
                            }
                        });
                    } else {
                        this.b.put(f2dVar, zzcVar);
                    }
                }
            }
        }
        return arrayList;
    }

    private List<Runnable> processSetComponents() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry<oj2<?>, zzc<?>> entry : this.a.entrySet()) {
            oj2<?> key = entry.getKey();
            if (!key.isValue()) {
                zzc<?> value = entry.getValue();
                for (f2d<? super Object> f2dVar : key.getProvidedInterfaces()) {
                    if (!map.containsKey(f2dVar)) {
                        map.put(f2dVar, new HashSet());
                    }
                    ((Set) map.get(f2dVar)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.c.containsKey(entry2.getKey())) {
                final zo8<?> zo8Var = this.c.get(entry2.getKey());
                for (final zzc zzcVar : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: ok2
                        @Override // java.lang.Runnable
                        public final void run() {
                            zo8Var.a(zzcVar);
                        }
                    });
                }
            } else {
                this.c.put((f2d) entry2.getKey(), zo8.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    private static Iterable<zzc<ComponentRegistrar>> toProviders(Iterable<ComponentRegistrar> iterable) {
        ArrayList arrayList = new ArrayList();
        for (final ComponentRegistrar componentRegistrar : iterable) {
            arrayList.add(new zzc() { // from class: kk2
                @Override // defpackage.zzc
                public final Object get() {
                    return pk2.lambda$toProviders$1(componentRegistrar);
                }
            });
        }
        return arrayList;
    }

    @mkh
    public Collection<oj2<?>> e() {
        return this.a.keySet();
    }

    @Override // defpackage.wj2
    public <T> aw3<T> getDeferred(f2d<T> f2dVar) {
        zzc<T> provider = getProvider(f2dVar);
        if (provider == null) {
            return mqb.d();
        }
        return provider instanceof mqb ? (mqb) provider : mqb.e(provider);
    }

    @Override // defpackage.wj2
    public synchronized <T> zzc<T> getProvider(f2d<T> f2dVar) {
        cqc.checkNotNull(f2dVar, "Null interface requested.");
        return (zzc) this.b.get(f2dVar);
    }

    @fpd({fpd.a.TESTS})
    @mkh
    public void initializeAllComponentsForTests() {
        Iterator<zzc<?>> it = this.a.values().iterator();
        while (it.hasNext()) {
            it.next().get();
        }
    }

    public void initializeEagerComponents(boolean z) {
        HashMap map;
        if (fra.a(this.g, null, Boolean.valueOf(z))) {
            synchronized (this) {
                map = new HashMap(this.a);
            }
            doInitializeEagerComponents(map, z);
        }
    }

    @Override // defpackage.wj2
    public synchronized <T> zzc<Set<T>> setOfProvider(f2d<T> f2dVar) {
        zo8<?> zo8Var = this.c.get(f2dVar);
        if (zo8Var != null) {
            return zo8Var;
        }
        return (zzc<Set<T>>) i;
    }

    @Deprecated
    public pk2(Executor executor, Iterable<ComponentRegistrar> iterable, oj2<?>... oj2VarArr) {
        this(executor, toProviders(iterable), Arrays.asList(oj2VarArr), jk2.a);
    }

    private pk2(Executor executor, Iterable<zzc<ComponentRegistrar>> iterable, Collection<oj2<?>> collection, jk2 jk2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.e = new HashSet();
        this.g = new AtomicReference<>();
        mx4 mx4Var = new mx4(executor);
        this.f = mx4Var;
        this.h = jk2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(oj2.of(mx4Var, (Class<mx4>) mx4.class, (Class<? super mx4>[]) new Class[]{mof.class, q1d.class}));
        arrayList.add(oj2.of(this, (Class<pk2>) ek2.class, (Class<? super pk2>[]) new Class[0]));
        for (oj2<?> oj2Var : collection) {
            if (oj2Var != null) {
                arrayList.add(oj2Var);
            }
        }
        this.d = iterableToList(iterable);
        discoverComponents(arrayList);
    }

    @Override // defpackage.ek2
    public void discoverComponents() {
        synchronized (this) {
            try {
                if (this.d.isEmpty()) {
                    return;
                }
                discoverComponents(new ArrayList());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
