package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public abstract class xt4<N> extends d2<wt4<N>> {
    public final ip0<N> c;
    public final Iterator<N> d;

    @tv1
    public N e;
    public Iterator<N> f;

    public static final class b<N> extends xt4<N> {
        @Override // defpackage.d2
        @tv1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public wt4<N> computeNext() {
            while (!this.f.hasNext()) {
                if (!b()) {
                    return a();
                }
            }
            N n = this.e;
            Objects.requireNonNull(n);
            return wt4.ordered(n, this.f.next());
        }

        private b(ip0<N> graph) {
            super(graph);
        }
    }

    public static final class c<N> extends xt4<N> {

        @tv1
        public Set<N> m;

        @Override // defpackage.d2
        @tv1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public wt4<N> computeNext() {
            do {
                Objects.requireNonNull(this.m);
                while (this.f.hasNext()) {
                    N next = this.f.next();
                    if (!this.m.contains(next)) {
                        N n = this.e;
                        Objects.requireNonNull(n);
                        return wt4.unordered(n, next);
                    }
                }
                this.m.add(this.e);
            } while (b());
            this.m = null;
            return a();
        }

        private c(ip0<N> graph) {
            super(graph);
            this.m = sne.newHashSetWithExpectedSize(graph.nodes().size() + 1);
        }
    }

    public static <N> xt4<N> c(ip0<N> graph) {
        return graph.isDirected() ? new b(graph) : new c(graph);
    }

    public final boolean b() {
        bqc.checkState(!this.f.hasNext());
        if (!this.d.hasNext()) {
            return false;
        }
        N next = this.d.next();
        this.e = next;
        this.f = this.c.successors((Object) next).iterator();
        return true;
    }

    private xt4(ip0<N> graph) {
        this.e = null;
        this.f = ml7.of().iterator();
        this.c = graph;
        this.d = graph.nodes().iterator();
    }
}
