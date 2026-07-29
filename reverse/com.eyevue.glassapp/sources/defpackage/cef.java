package defpackage;

import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public class cef<N, E> extends u3<N, E> {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final gp4<N> d;
    public final gp4<E> e;
    public final uf9<N, oua<N, E>> f;
    public final uf9<E, N> g;

    public cef(kua<? super N, ? super E> builder) {
        this(builder, builder.c.b(builder.e.or(10).intValue()), builder.g.b(builder.h.or(20).intValue()));
    }

    @Override // defpackage.jua
    public Set<N> adjacentNodes(N n) {
        return (Set<N>) i(l(n).adjacentNodes(), n);
    }

    @Override // defpackage.jua
    public boolean allowsParallelEdges() {
        return this.b;
    }

    @Override // defpackage.jua
    public boolean allowsSelfLoops() {
        return this.c;
    }

    @Override // defpackage.jua
    public gp4<E> edgeOrder() {
        return this.e;
    }

    @Override // defpackage.jua
    public Set<E> edges() {
        return this.g.k();
    }

    @Override // defpackage.u3, defpackage.jua
    public Set<E> edgesConnecting(N n, N n2) {
        oua<N, E> ouaVarL = l(n);
        if (!this.c && n == n2) {
            return ml7.of();
        }
        bqc.checkArgument(o(n2), yw6.f, n2);
        return (Set<E>) j(ouaVarL.edgesConnecting(n2), n, n2);
    }

    @Override // defpackage.jua
    public Set<E> inEdges(N n) {
        return (Set<E>) i(l(n).inEdges(), n);
    }

    @Override // defpackage.jua
    public Set<E> incidentEdges(N n) {
        return (Set<E>) i(l(n).incidentEdges(), n);
    }

    @Override // defpackage.jua
    public wt4<N> incidentNodes(E edge) {
        N nM = m(edge);
        oua<N, E> ouaVarF = this.f.f(nM);
        Objects.requireNonNull(ouaVarF);
        return wt4.b(this, nM, ouaVarF.adjacentNode(edge));
    }

    @Override // defpackage.jua
    public boolean isDirected() {
        return this.a;
    }

    public final oua<N, E> l(N node) {
        oua<N, E> ouaVarF = this.f.f(node);
        if (ouaVarF != null) {
            return ouaVarF;
        }
        bqc.checkNotNull(node);
        throw new IllegalArgumentException(String.format(yw6.f, node));
    }

    public final N m(E edge) {
        N nF = this.g.f(edge);
        if (nF != null) {
            return nF;
        }
        bqc.checkNotNull(edge);
        throw new IllegalArgumentException(String.format(yw6.g, edge));
    }

    public final boolean n(E edge) {
        return this.g.e(edge);
    }

    @Override // defpackage.jua
    public gp4<N> nodeOrder() {
        return this.d;
    }

    @Override // defpackage.jua
    public Set<N> nodes() {
        return this.f.k();
    }

    public final boolean o(N node) {
        return this.f.e(node);
    }

    @Override // defpackage.jua
    public Set<E> outEdges(N n) {
        return (Set<E>) i(l(n).outEdges(), n);
    }

    @Override // defpackage.jua, defpackage.lqc
    public Set<N> predecessors(N n) {
        return (Set<N>) i(l(n).predecessors(), n);
    }

    @Override // defpackage.jua, defpackage.gqf
    public Set<N> successors(N n) {
        return (Set<N>) i(l(n).successors(), n);
    }

    public cef(kua<? super N, ? super E> kuaVar, Map<N, oua<N, E>> map, Map<E, N> map2) {
        uf9<N, oua<N, E>> uf9Var;
        this.a = kuaVar.a;
        this.b = kuaVar.f;
        this.c = kuaVar.b;
        this.d = (gp4<N>) kuaVar.c.a();
        this.e = (gp4<E>) kuaVar.g.a();
        if (map instanceof TreeMap) {
            uf9Var = new bg9<>(map);
        } else {
            uf9Var = new uf9<>(map);
        }
        this.f = uf9Var;
        this.g = new uf9<>(map2);
    }
}
