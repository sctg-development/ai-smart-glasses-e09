package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public abstract class sla<E> extends AbstractSet<E> {
    public final Map<E, ?> a;
    public final Object b;

    public class a extends d2<E> {
        public final /* synthetic */ Iterator c;
        public final /* synthetic */ sla d;

        public a(final sla this$0, final Iterator val$entries) {
            this.c = val$entries;
            this.d = this$0;
        }

        @Override // defpackage.d2
        @tv1
        public E computeNext() {
            while (this.c.hasNext()) {
                Map.Entry entry = (Map.Entry) this.c.next();
                if (this.d.b.equals(entry.getValue())) {
                    return (E) entry.getKey();
                }
            }
            return a();
        }
    }

    public sla(Map<E, ?> outEdgeToNode, Object targetNode) {
        this.a = (Map) bqc.checkNotNull(outEdgeToNode);
        this.b = bqc.checkNotNull(targetNode);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tv1 Object edge) {
        return this.b.equals(this.a.get(edge));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public i3h<E> iterator() {
        return new a(this, this.a.entrySet().iterator());
    }
}
