package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class yd3 {

    public static class b {
        public final oj2<?> a;
        public final Set<b> b = new HashSet();
        public final Set<b> c = new HashSet();

        public b(oj2<?> oj2Var) {
            this.a = oj2Var;
        }

        public void a(b bVar) {
            this.b.add(bVar);
        }

        public void b(b bVar) {
            this.c.add(bVar);
        }

        public oj2<?> c() {
            return this.a;
        }

        public Set<b> d() {
            return this.b;
        }

        public boolean e() {
            return this.b.isEmpty();
        }

        public boolean f() {
            return this.c.isEmpty();
        }

        public void g(b bVar) {
            this.c.remove(bVar);
        }
    }

    public static class c {
        public final f2d<?> a;
        public final boolean b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.a.equals(this.a) && cVar.b == this.b;
        }

        public int hashCode() {
            return ((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ Boolean.valueOf(this.b).hashCode();
        }

        private c(f2d<?> f2dVar, boolean z) {
            this.a = f2dVar;
            this.b = z;
        }
    }

    public static void a(List<oj2<?>> list) {
        Set<b> graph = toGraph(list);
        Set<b> roots = getRoots(graph);
        int i = 0;
        while (!roots.isEmpty()) {
            b next = roots.iterator().next();
            roots.remove(next);
            i++;
            for (b bVar : next.d()) {
                bVar.g(next);
                if (bVar.f()) {
                    roots.add(bVar);
                }
            }
        }
        if (i == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar2 : graph) {
            if (!bVar2.f() && !bVar2.e()) {
                arrayList.add(bVar2.c());
            }
        }
        throw new kz3(arrayList);
    }

    private static Set<b> getRoots(Set<b> set) {
        HashSet hashSet = new HashSet();
        for (b bVar : set) {
            if (bVar.f()) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }

    private static Set<b> toGraph(List<oj2<?>> list) {
        Set<b> set;
        HashMap map = new HashMap(list.size());
        Iterator<oj2<?>> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (b bVar : (Set) it2.next()) {
                        for (iz3 iz3Var : bVar.c().getDependencies()) {
                            if (iz3Var.isDirectInjection() && (set = (Set) map.get(new c(iz3Var.getInterface(), iz3Var.isSet()))) != null) {
                                for (b bVar2 : set) {
                                    bVar.a(bVar2);
                                    bVar2.b(bVar);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                return hashSet;
            }
            oj2<?> next = it.next();
            b bVar3 = new b(next);
            for (f2d<? super Object> f2dVar : next.getProvidedInterfaces()) {
                c cVar = new c(f2dVar, !next.isValue());
                if (!map.containsKey(cVar)) {
                    map.put(cVar, new HashSet());
                }
                Set set2 = (Set) map.get(cVar);
                if (!set2.isEmpty() && !cVar.b) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", f2dVar));
                }
                set2.add(bVar3);
            }
        }
    }
}
