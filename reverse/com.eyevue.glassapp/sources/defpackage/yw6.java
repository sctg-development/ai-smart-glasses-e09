package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public final class yw6 {
    public static final int a = 2;
    public static final int b = 10;
    public static final int c = 20;
    public static final float d = 1.0f;
    public static final int e = 2;
    public static final String f = "Node %s is not an element of this graph.";
    public static final String g = "Edge %s is not an element of this graph.";
    public static final String h = "Node %s that was used to generate this set is no longer in the graph.";
    public static final String i = "Node %s or node %s that were used to generate this set are no longer in the graph.";
    public static final String j = "Edge %s that was used to generate this set is no longer in the graph.";
    public static final String k = "Edge %s already exists between the following nodes: %s, so it cannot be reused to connect the following nodes: %s.";
    public static final String l = "Cannot call edgeConnecting() when parallel edges exist between %s and %s. Consider calling edgesConnecting() instead.";
    public static final String m = "Nodes %s and %s are already connected by a different edge. To construct a graph that allows parallel edges, call allowsParallelEdges(true) on the Builder.";
    public static final String n = "Cannot add self-loop edge on node %s, as self-loops are not allowed. To construct a graph that allows self-loops, call allowsSelfLoops(true) on the Builder.";
    public static final String o = "Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.";
    public static final String p = "Edge %s already exists in the graph.";
    public static final String q = "Mismatch: endpoints' ordering is not compatible with directionality of the graph";

    public enum a {
        EDGE_EXISTS
    }

    private yw6() {
    }
}
