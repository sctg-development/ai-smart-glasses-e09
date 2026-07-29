package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@ma4
@qp4
public final class ww6<N> extends t1<N> {
    private ww6(boolean directed) {
        super(directed);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N1 extends N> ww6<N1> cast() {
        return this;
    }

    public static ww6<Object> directed() {
        return new ww6<>(true);
    }

    public static <N> ww6<N> from(vw6<N> graph) {
        return new ww6(graph.isDirected()).allowsSelfLoops(graph.allowsSelfLoops()).nodeOrder(graph.nodeOrder()).incidentEdgeOrder(graph.incidentEdgeOrder());
    }

    public static ww6<Object> undirected() {
        return new ww6<>(false);
    }

    public ww6<N> a() {
        ww6<N> ww6Var = new ww6<>(this.a);
        ww6Var.b = this.b;
        ww6Var.c = this.c;
        ww6Var.e = this.e;
        ww6Var.d = this.d;
        return ww6Var;
    }

    @vn1
    public ww6<N> allowsSelfLoops(boolean allowsSelfLoops) {
        this.b = allowsSelfLoops;
        return this;
    }

    public <N1 extends N> moa<N1> build() {
        return new zdf(this);
    }

    @vn1
    public ww6<N> expectedNodeCount(int expectedNodeCount) {
        this.e = cqb.of(Integer.valueOf(my6.a(expectedNodeCount)));
        return this;
    }

    public <N1 extends N> nk7.a<N1> immutable() {
        return new nk7.a<>(cast());
    }

    public <N1 extends N> ww6<N1> incidentEdgeOrder(gp4<N1> incidentEdgeOrder) {
        bqc.checkArgument(incidentEdgeOrder.type() == gp4.a.UNORDERED || incidentEdgeOrder.type() == gp4.a.STABLE, "The given elementOrder (%s) is unsupported. incidentEdgeOrder() only supports ElementOrder.unordered() and ElementOrder.stable().", incidentEdgeOrder);
        ww6<N1> ww6VarCast = cast();
        ww6VarCast.d = (gp4) bqc.checkNotNull(incidentEdgeOrder);
        return ww6VarCast;
    }

    public <N1 extends N> ww6<N1> nodeOrder(gp4<N1> nodeOrder) {
        ww6<N1> ww6VarCast = cast();
        ww6VarCast.c = (gp4) bqc.checkNotNull(nodeOrder);
        return ww6VarCast;
    }
}
