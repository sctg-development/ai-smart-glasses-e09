package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@qp4
public final class kua<N, E> extends t1<N> {
    public boolean f;
    public gp4<? super E> g;
    public cqb<Integer> h;

    private kua(boolean directed) {
        super(directed);
        this.f = false;
        this.g = gp4.insertion();
        this.h = cqb.absent();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N1 extends N, E1 extends E> kua<N1, E1> cast() {
        return this;
    }

    public static kua<Object, Object> directed() {
        return new kua<>(true);
    }

    public static <N, E> kua<N, E> from(jua<N, E> network) {
        return new kua(network.isDirected()).allowsParallelEdges(network.allowsParallelEdges()).allowsSelfLoops(network.allowsSelfLoops()).nodeOrder(network.nodeOrder()).edgeOrder(network.edgeOrder());
    }

    public static kua<Object, Object> undirected() {
        return new kua<>(false);
    }

    @vn1
    public kua<N, E> allowsParallelEdges(boolean allowsParallelEdges) {
        this.f = allowsParallelEdges;
        return this;
    }

    @vn1
    public kua<N, E> allowsSelfLoops(boolean allowsSelfLoops) {
        this.b = allowsSelfLoops;
        return this;
    }

    public <N1 extends N, E1 extends E> mpa<N1, E1> build() {
        return new aef(this);
    }

    public <E1 extends E> kua<N, E1> edgeOrder(gp4<E1> gp4Var) {
        kua<N, E1> kuaVar = (kua<N, E1>) cast();
        kuaVar.g = (gp4) bqc.checkNotNull(gp4Var);
        return kuaVar;
    }

    @vn1
    public kua<N, E> expectedEdgeCount(int expectedEdgeCount) {
        this.h = cqb.of(Integer.valueOf(my6.a(expectedEdgeCount)));
        return this;
    }

    @vn1
    public kua<N, E> expectedNodeCount(int expectedNodeCount) {
        this.e = cqb.of(Integer.valueOf(my6.a(expectedNodeCount)));
        return this;
    }

    public <N1 extends N, E1 extends E> hl7.a<N1, E1> immutable() {
        return new hl7.a<>(cast());
    }

    public <N1 extends N> kua<N1, E> nodeOrder(gp4<N1> gp4Var) {
        kua<N1, E> kuaVar = (kua<N1, E>) cast();
        kuaVar.c = (gp4) bqc.checkNotNull(gp4Var);
        return kuaVar;
    }
}
