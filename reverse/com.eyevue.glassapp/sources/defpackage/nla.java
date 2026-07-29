package defpackage;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
@ex7
public abstract class nla extends xy8 {
    public static final Logger l = Logger.getLogger(nla.class.getName());
    public final xy8.f h;
    public boolean i;
    public ys2 k;
    public final Map<Object, c> g = new LinkedHashMap();
    public final yy8 j = new oec();

    public static class b {
        public final fhf a;
        public final List<c> b;

        public b(fhf fhfVar, List<c> list) {
            this.a = fhfVar;
            this.b = list;
        }
    }

    public class c {
        public final Object a;
        public xy8.i b;
        public final Object c;
        public final hw6 d;
        public final yy8 e;
        public ys2 f;
        public xy8.k g;
        public boolean h;

        public final class a extends pg6 {
            private a() {
            }

            @Override // defpackage.pg6
            public xy8.f a() {
                return nla.this.h;
            }

            @Override // defpackage.pg6, xy8.f
            public void updateBalancingState(ys2 ys2Var, xy8.k kVar) {
                if (nla.this.g.containsKey(c.this.a)) {
                    c.this.f = ys2Var;
                    c.this.g = kVar;
                    if (c.this.h) {
                        return;
                    }
                    nla nlaVar = nla.this;
                    if (nlaVar.i) {
                        return;
                    }
                    if (ys2Var == ys2.IDLE && nlaVar.t()) {
                        c.this.d.requestConnection();
                    }
                    nla.this.w();
                }
            }
        }

        public c(nla nlaVar, Object obj, yy8 yy8Var, Object obj2, xy8.k kVar) {
            this(obj, yy8Var, obj2, kVar, null, false);
        }

        public xy8.k getCurrentPicker() {
            return this.g;
        }

        public ys2 getCurrentState() {
            return this.f;
        }

        public nw4 getEag() {
            xy8.i iVar = this.b;
            if (iVar == null || iVar.getAddresses().isEmpty()) {
                return null;
            }
            return this.b.getAddresses().get(0);
        }

        public Object getKey() {
            return this.a;
        }

        public yy8 getPolicyProvider() {
            return this.e;
        }

        @nkh
        public xy8.i getResolvedAddresses() {
            return this.b;
        }

        public void h() {
            if (this.h) {
                return;
            }
            nla.this.g.remove(this.a);
            this.h = true;
            nla.l.log(Level.FINE, "Child balancer {0} deactivated", this.a);
        }

        public Object i() {
            return this.c;
        }

        public boolean isDeactivated() {
            return this.h;
        }

        public hw6 j() {
            return this.d;
        }

        public xy8.j k(xy8.h hVar) {
            if (getCurrentPicker() == null) {
                return null;
            }
            return getCurrentPicker().pickSubchannel(hVar).getSubchannel();
        }

        public void l() {
            this.h = false;
        }

        public void m(yy8 yy8Var) {
            this.h = false;
        }

        public void n() {
            this.h = true;
        }

        public void o(xy8.i iVar) {
            bqc.checkNotNull(iVar, "Missing address list for child");
            this.b = iVar;
        }

        public void p() {
            this.d.shutdown();
            this.f = ys2.SHUTDOWN;
            nla.l.log(Level.FINE, "Child balancer {0} deleted", this.a);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("Address = ");
            sb.append(this.a);
            sb.append(", state = ");
            sb.append(this.f);
            sb.append(", picker type: ");
            sb.append(this.g.getClass());
            sb.append(", lb: ");
            sb.append(this.d.a().getClass());
            sb.append(this.h ? ", deactivated" : "");
            return sb.toString();
        }

        public c(Object obj, yy8 yy8Var, Object obj2, xy8.k kVar, xy8.i iVar, boolean z) {
            this.a = obj;
            this.e = yy8Var;
            this.h = z;
            this.g = kVar;
            this.c = obj2;
            hw6 hw6Var = new hw6(new a());
            this.d = hw6Var;
            this.f = z ? ys2.IDLE : ys2.CONNECTING;
            this.b = iVar;
            if (z) {
                return;
            }
            hw6Var.switchTo(yy8Var);
        }
    }

    public static class d {
        public final String[] a;
        public final int b;

        public d(nw4 nw4Var) {
            bqc.checkNotNull(nw4Var, "eag");
            this.a = new String[nw4Var.getAddresses().size()];
            Iterator<SocketAddress> it = nw4Var.getAddresses().iterator();
            int i = 0;
            while (it.hasNext()) {
                this.a[i] = it.next().toString();
                i++;
            }
            Arrays.sort(this.a);
            this.b = Arrays.hashCode(this.a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (dVar.b == this.b) {
                String[] strArr = dVar.a;
                int length = strArr.length;
                String[] strArr2 = this.a;
                if (length == strArr2.length) {
                    return Arrays.equals(strArr, strArr2);
                }
            }
            return false;
        }

        public int hashCode() {
            return this.b;
        }

        public String toString() {
            return Arrays.toString(this.a);
        }
    }

    public nla(xy8.f fVar) {
        this.h = (xy8.f) bqc.checkNotNull(fVar, "helper");
        l.log(Level.FINE, "Created");
    }

    @i1b
    public static ys2 e(@i1b ys2 ys2Var, ys2 ys2Var2) {
        if (ys2Var == null) {
            return ys2Var2;
        }
        ys2 ys2Var3 = ys2.READY;
        return (ys2Var == ys2Var3 || ys2Var2 == ys2Var3 || ys2Var == (ys2Var3 = ys2.CONNECTING) || ys2Var2 == ys2Var3 || ys2Var == (ys2Var3 = ys2.IDLE) || ys2Var2 == ys2Var3) ? ys2Var3 : ys2Var;
    }

    public b a(xy8.i iVar) {
        l.log(Level.FINE, "Received resolution result: {0}", iVar);
        Map<Object, c> mapF = f(iVar);
        if (mapF.isEmpty()) {
            fhf fhfVarWithDescription = fhf.t.withDescription("NameResolver returned no usable address. " + iVar);
            handleNameResolutionError(fhfVarWithDescription);
            return new b(fhfVarWithDescription, null);
        }
        for (Map.Entry<Object, c> entry : mapF.entrySet()) {
            Object key = entry.getKey();
            yy8 policyProvider = entry.getValue().getPolicyProvider();
            Object objI = entry.getValue().i();
            if (this.g.containsKey(key)) {
                c cVar = this.g.get(key);
                if (cVar.isDeactivated() && s()) {
                    cVar.m(policyProvider);
                }
            } else {
                this.g.put(key, entry.getValue());
            }
            c cVar2 = this.g.get(key);
            xy8.i iVarH = h(key, iVar, objI);
            this.g.get(key).o(iVarH);
            if (!cVar2.h) {
                cVar2.d.handleResolvedAddresses(iVarH);
            }
        }
        ArrayList arrayList = new ArrayList();
        i3h it = qk7.copyOf((Collection) this.g.keySet()).iterator();
        while (it.hasNext()) {
            E next = it.next();
            if (!mapF.containsKey(next)) {
                c cVar3 = this.g.get(next);
                cVar3.h();
                arrayList.add(cVar3);
            }
        }
        return new b(fhf.e, arrayList);
    }

    @Override // defpackage.xy8
    public fhf acceptResolvedAddresses(xy8.i iVar) {
        try {
            this.i = true;
            b bVarA = a(iVar);
            if (!bVarA.a.isOk()) {
                return bVarA.a;
            }
            w();
            v(bVarA.b);
            return bVarA.a;
        } finally {
            this.i = false;
        }
    }

    public Map<Object, c> f(xy8.i iVar) {
        HashMap map = new HashMap();
        Iterator<nw4> it = iVar.getAddresses().iterator();
        while (it.hasNext()) {
            d dVar = new d(it.next());
            c cVar = this.g.get(dVar);
            if (cVar != null) {
                map.put(dVar, cVar);
            } else {
                map.put(dVar, g(dVar, null, o(), iVar));
            }
        }
        return map;
    }

    public c g(Object obj, Object obj2, xy8.k kVar, xy8.i iVar) {
        return new c(this, obj, this.j, obj2, kVar);
    }

    public xy8.i h(Object obj, xy8.i iVar, Object obj2) {
        d dVar;
        if (obj instanceof nw4) {
            dVar = new d((nw4) obj);
        } else {
            bqc.checkArgument(obj instanceof d, "key is wrong type");
            dVar = (d) obj;
        }
        for (nw4 nw4Var : iVar.getAddresses()) {
            if (dVar.equals(new d(nw4Var))) {
                bqc.checkNotNull(nw4Var, obj + " no longer present in load balancer children");
                return iVar.toBuilder().setAddresses(Collections.singletonList(nw4Var)).setAttributes(cc0.newBuilder().set(xy8.e, Boolean.TRUE).build()).setLoadBalancingPolicyConfig(obj2).build();
            }
        }
        nw4Var = null;
        bqc.checkNotNull(nw4Var, obj + " no longer present in load balancer children");
        return iVar.toBuilder().setAddresses(Collections.singletonList(nw4Var)).setAttributes(cc0.newBuilder().set(xy8.e, Boolean.TRUE).build()).setLoadBalancingPolicyConfig(obj2).build();
    }

    @Override // defpackage.xy8
    public void handleNameResolutionError(fhf fhfVar) {
        if (this.k != ys2.READY) {
            this.h.updateBalancingState(ys2.TRANSIENT_FAILURE, l(fhfVar));
        }
    }

    public c i(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof nw4) {
            obj = new d((nw4) obj);
        }
        return this.g.get(obj);
    }

    public c j(nw4 nw4Var) {
        return i(new d(nw4Var));
    }

    @nkh
    public Collection<c> k() {
        return this.g.values();
    }

    public xy8.k l(fhf fhfVar) {
        return new xy8.e(xy8.g.withError(fhfVar));
    }

    public xy8.f m() {
        return this.h;
    }

    public uk7<Object, c> n() {
        return uk7.copyOf((Map) this.g);
    }

    public xy8.k o() {
        return new xy8.e(xy8.g.withNoResult());
    }

    public List<c> p() {
        ArrayList arrayList = new ArrayList();
        for (c cVar : k()) {
            if (!cVar.isDeactivated() && cVar.getCurrentState() == ys2.READY) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    public abstract xy8.k q(Map<Object, xy8.k> map);

    public void r(c cVar, fhf fhfVar) {
        cVar.d.handleNameResolutionError(fhfVar);
    }

    public boolean s() {
        return true;
    }

    @Override // defpackage.xy8
    public void shutdown() {
        l.log(Level.FINE, "Shutdown");
        Iterator<c> it = this.g.values().iterator();
        while (it.hasNext()) {
            it.next().p();
        }
        this.g.clear();
    }

    public boolean t() {
        return true;
    }

    public void u(Object obj) {
        this.g.remove(obj);
    }

    public void v(List<c> list) {
        Iterator<c> it = list.iterator();
        while (it.hasNext()) {
            it.next().p();
        }
    }

    public void w() {
        HashMap map = new HashMap();
        ys2 ys2VarE = null;
        for (c cVar : k()) {
            if (!cVar.h) {
                map.put(cVar.a, cVar.g);
                ys2VarE = e(ys2VarE, cVar.f);
            }
        }
        if (ys2VarE != null) {
            this.h.updateBalancingState(ys2VarE, q(map));
            this.k = ys2VarE;
        }
    }
}
