package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public interface igd {
    void add(doa doaVar, v7f v7fVar);

    doa get(fb4 fb4Var);

    Map<fb4, doa> getAll(Iterable<fb4> iterable);

    Map<fb4, doa> getAll(String str, kg5.a aVar, int i);

    Map<fb4, doa> getDocumentsMatchingQuery(d3d d3dVar, kg5.a aVar, @tya Set<fb4> set);

    Map<fb4, doa> getDocumentsMatchingQuery(d3d d3dVar, kg5.a aVar, @tya Set<fb4> set, @i1b f3d f3dVar);

    void removeAll(Collection<fb4> collection);

    void setIndexManager(qn7 qn7Var);
}
