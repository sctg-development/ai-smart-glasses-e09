package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@qp4
public abstract class oy6 {
    public static <N> Set<N> reachableNodes(vw6<N> graph, N node) {
        return my6.reachableNodes((vw6) graph, (Object) node);
    }

    public static <N> vw6<N> transitiveClosure(vw6<N> graph) {
        return my6.transitiveClosure((vw6) graph);
    }
}
