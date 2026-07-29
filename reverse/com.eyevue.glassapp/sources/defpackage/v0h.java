package defpackage;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public final class v0h<N, E> extends o5<N, E> {
    public v0h(Map<E, N> incidentEdgeMap) {
        super(incidentEdgeMap);
    }

    public static <N, E> v0h<N, E> a() {
        return new v0h<>(a57.create(2));
    }

    public static <N, E> v0h<N, E> b(Map<E, N> incidentEdges) {
        return new v0h<>(dk7.copyOf((Map) incidentEdges));
    }

    @Override // defpackage.oua
    public Set<N> adjacentNodes() {
        return Collections.unmodifiableSet(((gz0) this.a).values());
    }

    @Override // defpackage.oua
    public Set<E> edgesConnecting(N node) {
        return new fo4(((gz0) this.a).inverse(), node);
    }
}
