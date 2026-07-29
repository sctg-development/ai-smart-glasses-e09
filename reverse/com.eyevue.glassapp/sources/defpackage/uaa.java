package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class uaa implements igd {
    public tl7<fb4, sa4> a = xa4.emptyDocumentMap();
    public qn7 b;

    public class b implements Iterable<sa4> {

        public class a implements Iterator<sa4> {
            public final /* synthetic */ Iterator a;

            public a(Iterator it) {
                this.a = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            public sa4 next() {
                return (sa4) ((Map.Entry) this.a.next()).getValue();
            }
        }

        private b() {
        }

        @Override // java.lang.Iterable
        @kya
        public Iterator<sa4> iterator() {
            return new a(uaa.this.a.iterator());
        }
    }

    @Override // defpackage.igd
    public void add(doa doaVar, v7f v7fVar) {
        n80.hardAssert(this.b != null, "setIndexManager() not called", new Object[0]);
        n80.hardAssert(!v7fVar.equals(v7f.b), "Cannot add document to the RemoteDocumentCache with a read time of zero", new Object[0]);
        this.a = this.a.insert(doaVar.getKey(), doaVar.mutableCopy().setReadTime(v7fVar));
        this.b.addToCollectionParentIndex(doaVar.getKey().getCollectionPath());
    }

    public long b(n09 n09Var) {
        Iterator<sa4> it = new b().iterator();
        long serializedSize = 0;
        while (it.hasNext()) {
            serializedSize += (long) n09Var.d(it.next()).getSerializedSize();
        }
        return serializedSize;
    }

    public Iterable<sa4> c() {
        return new b();
    }

    @Override // defpackage.igd
    public doa get(fb4 fb4Var) {
        sa4 sa4Var = this.a.get(fb4Var);
        return sa4Var != null ? sa4Var.mutableCopy() : doa.newInvalidDocument(fb4Var);
    }

    @Override // defpackage.igd
    public Map<fb4, doa> getAll(Iterable<fb4> iterable) {
        HashMap map = new HashMap();
        for (fb4 fb4Var : iterable) {
            map.put(fb4Var, get(fb4Var));
        }
        return map;
    }

    @Override // defpackage.igd
    public Map<fb4, doa> getDocumentsMatchingQuery(d3d d3dVar, kg5.a aVar, @kya Set<fb4> set, @l1b f3d f3dVar) {
        HashMap map = new HashMap();
        Iterator<Map.Entry<fb4, sa4>> itIteratorFrom = this.a.iteratorFrom(fb4.fromPath(d3dVar.getPath().append("")));
        while (itIteratorFrom.hasNext()) {
            Map.Entry<fb4, sa4> next = itIteratorFrom.next();
            sa4 value = next.getValue();
            fb4 key = next.getKey();
            if (!d3dVar.getPath().isPrefixOf(key.getPath())) {
                break;
            }
            if (key.getPath().length() <= d3dVar.getPath().length() + 1 && kg5.a.fromDocument(value).compareTo(aVar) > 0 && (set.contains(value.getKey()) || d3dVar.matches(value))) {
                map.put(value.getKey(), value.mutableCopy());
            }
        }
        return map;
    }

    @Override // defpackage.igd
    public void removeAll(Collection<fb4> collection) {
        n80.hardAssert(this.b != null, "setIndexManager() not called", new Object[0]);
        tl7<fb4, sa4> tl7VarEmptyDocumentMap = xa4.emptyDocumentMap();
        for (fb4 fb4Var : collection) {
            this.a = this.a.remove(fb4Var);
            tl7VarEmptyDocumentMap = tl7VarEmptyDocumentMap.insert(fb4Var, doa.newNoDocument(fb4Var, v7f.b));
        }
        this.b.updateIndexEntries(tl7VarEmptyDocumentMap);
    }

    @Override // defpackage.igd
    public void setIndexManager(qn7 qn7Var) {
        this.b = qn7Var;
    }

    @Override // defpackage.igd
    public Map<fb4, doa> getAll(String str, kg5.a aVar, int i) {
        throw new UnsupportedOperationException("getAll(String, IndexOffset, int) is not supported.");
    }

    @Override // defpackage.igd
    public Map<fb4, doa> getDocumentsMatchingQuery(d3d d3dVar, kg5.a aVar, @kya Set<fb4> set) {
        return getDocumentsMatchingQuery(d3dVar, aVar, set, null);
    }
}
