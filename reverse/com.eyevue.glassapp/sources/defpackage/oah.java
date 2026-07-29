package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@qp4
public final class oah<N, V> extends t1<N> {
    private oah(boolean directed) {
        super(directed);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N1 extends N, V1 extends V> oah<N1, V1> cast() {
        return this;
    }

    public static oah<Object, Object> directed() {
        return new oah<>(true);
    }

    public static <N, V> oah<N, V> from(nah<N, V> graph) {
        return new oah(graph.isDirected()).allowsSelfLoops(graph.allowsSelfLoops()).nodeOrder(graph.nodeOrder()).incidentEdgeOrder(graph.incidentEdgeOrder());
    }

    public static oah<Object, Object> undirected() {
        return new oah<>(false);
    }

    public oah<N, V> a() {
        oah<N, V> oahVar = new oah<>(this.a);
        oahVar.b = this.b;
        oahVar.c = this.c;
        oahVar.e = this.e;
        oahVar.d = this.d;
        return oahVar;
    }

    @vn1
    public oah<N, V> allowsSelfLoops(boolean allowsSelfLoops) {
        this.b = allowsSelfLoops;
        return this;
    }

    public <N1 extends N, V1 extends V> oqa<N1, V1> build() {
        return new bef(this);
    }

    @vn1
    public oah<N, V> expectedNodeCount(int expectedNodeCount) {
        this.e = cqb.of(Integer.valueOf(my6.a(expectedNodeCount)));
        return this;
    }

    public <N1 extends N, V1 extends V> hm7.a<N1, V1> immutable() {
        return new hm7.a<>(cast());
    }

    public <N1 extends N> oah<N1, V> incidentEdgeOrder(gp4<N1> gp4Var) {
        bqc.checkArgument(gp4Var.type() == gp4.a.UNORDERED || gp4Var.type() == gp4.a.STABLE, "The given elementOrder (%s) is unsupported. incidentEdgeOrder() only supports ElementOrder.unordered() and ElementOrder.stable().", gp4Var);
        oah<N1, V> oahVar = (oah<N1, V>) cast();
        oahVar.d = (gp4) bqc.checkNotNull(gp4Var);
        return oahVar;
    }

    public <N1 extends N> oah<N1, V> nodeOrder(gp4<N1> gp4Var) {
        oah<N1, V> oahVar = (oah<N1, V>) cast();
        oahVar.c = (gp4) bqc.checkNotNull(gp4Var);
        return oahVar;
    }
}
