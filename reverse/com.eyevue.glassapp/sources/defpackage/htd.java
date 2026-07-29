package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
@ex7
public class htd extends nla {
    public final AtomicInteger m;
    public xy8.k n;

    @nkh
    public static final class a extends xy8.k {
        public boolean equals(Object obj) {
            return obj instanceof a;
        }

        public int hashCode() {
            return a.class.hashCode();
        }

        @Override // xy8.k
        public xy8.g pickSubchannel(xy8.h hVar) {
            return xy8.g.withNoResult();
        }
    }

    @nkh
    public static class b extends xy8.k {
        public final List<xy8.k> a;
        public final AtomicInteger b;
        public final int c;

        public b(List<xy8.k> list, AtomicInteger atomicInteger) {
            bqc.checkArgument(!list.isEmpty(), "empty list");
            this.a = list;
            this.b = (AtomicInteger) bqc.checkNotNull(atomicInteger, "index");
            Iterator<xy8.k> it = list.iterator();
            int iHashCode = 0;
            while (it.hasNext()) {
                iHashCode += it.next().hashCode();
            }
            this.c = iHashCode;
        }

        private int nextIndex() {
            return (this.b.getAndIncrement() & Integer.MAX_VALUE) % this.a.size();
        }

        @nkh
        public List<xy8.k> a() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (bVar == this) {
                return true;
            }
            return this.c == bVar.c && this.b == bVar.b && this.a.size() == bVar.a.size() && new HashSet(this.a).containsAll(bVar.a);
        }

        public int hashCode() {
            return this.c;
        }

        @Override // xy8.k
        public xy8.g pickSubchannel(xy8.h hVar) {
            return this.a.get(nextIndex()).pickSubchannel(hVar);
        }

        public String toString() {
            return tia.toStringHelper((Class<?>) b.class).add("subchannelPickers", this.a).toString();
        }
    }

    public htd(xy8.f fVar) {
        super(fVar);
        this.m = new AtomicInteger(new Random().nextInt());
        this.n = new a();
    }

    private void updateBalancingState(ys2 ys2Var, xy8.k kVar) {
        if (ys2Var == this.k && kVar.equals(this.n)) {
            return;
        }
        m().updateBalancingState(ys2Var, kVar);
        this.k = ys2Var;
        this.n = kVar;
    }

    @Override // defpackage.nla
    public xy8.k q(Map<Object, xy8.k> map) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.nla
    public void w() {
        List<nla.c> listP = p();
        if (!listP.isEmpty()) {
            updateBalancingState(ys2.READY, x(listP));
            return;
        }
        Iterator<nla.c> it = k().iterator();
        while (it.hasNext()) {
            ys2 currentState = it.next().getCurrentState();
            ys2 ys2Var = ys2.CONNECTING;
            if (currentState == ys2Var || currentState == ys2.IDLE) {
                updateBalancingState(ys2Var, new a());
                return;
            }
        }
        updateBalancingState(ys2.TRANSIENT_FAILURE, x(k()));
    }

    public xy8.k x(Collection<nla.c> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<nla.c> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getCurrentPicker());
        }
        return new b(arrayList, this.m);
    }
}
