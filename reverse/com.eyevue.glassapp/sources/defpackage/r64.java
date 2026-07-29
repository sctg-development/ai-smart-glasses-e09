package defpackage;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public final class r64<N, E> extends c1<N, E> {
    public r64(Map<E, N> inEdgeMap, Map<E, N> outEdgeMap, int selfLoopCount) {
        super(inEdgeMap, outEdgeMap, selfLoopCount);
    }

    public static <N, E> r64<N, E> b() {
        return new r64<>(a57.create(2), a57.create(2), 0);
    }

    public static <N, E> r64<N, E> c(Map<E, N> inEdges, Map<E, N> outEdges, int selfLoopCount) {
        return new r64<>(dk7.copyOf((Map) inEdges), dk7.copyOf((Map) outEdges), selfLoopCount);
    }

    @Override // defpackage.oua
    public Set<E> edgesConnecting(N node) {
        return new fo4(((gz0) this.b).inverse(), node);
    }

    @Override // defpackage.oua
    public Set<N> predecessors() {
        return Collections.unmodifiableSet(((gz0) this.a).values());
    }

    @Override // defpackage.oua
    public Set<N> successors() {
        return Collections.unmodifiableSet(((gz0) this.b).values());
    }
}
