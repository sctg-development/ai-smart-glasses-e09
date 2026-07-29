package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
@f4h
public final class qjd {
    public final b a;
    public final ArrayDeque<o0c> b = new ArrayDeque<>();
    public final ArrayDeque<a> c = new ArrayDeque<>();
    public final PriorityQueue<a> d = new PriorityQueue<>();
    public int e = -1;

    @l1b
    public a f;

    public static final class a implements Comparable<a> {
        public long b = ij1.b;
        public final List<o0c> a = new ArrayList();

        public void init(long j, o0c o0cVar) {
            r80.checkArgument(j != ij1.b);
            r80.checkState(this.a.isEmpty());
            this.b = j;
            this.a.add(o0cVar);
        }

        @Override // java.lang.Comparable
        public int compareTo(a aVar) {
            return Long.compare(this.b, aVar.b);
        }
    }

    public interface b {
        void consume(long j, o0c o0cVar);
    }

    public qjd(b bVar) {
        this.a = bVar;
    }

    private o0c copy(o0c o0cVar) {
        o0c o0cVar2 = this.b.isEmpty() ? new o0c() : this.b.pop();
        o0cVar2.reset(o0cVar.bytesLeft());
        System.arraycopy(o0cVar.getData(), o0cVar.getPosition(), o0cVar2.getData(), 0, o0cVar2.bytesLeft());
        return o0cVar2;
    }

    private void flushQueueDownToSize(int i) {
        while (this.d.size() > i) {
            a aVar = (a) x8h.castNonNull(this.d.poll());
            for (int i2 = 0; i2 < aVar.a.size(); i2++) {
                this.a.consume(aVar.b, aVar.a.get(i2));
                this.b.push(aVar.a.get(i2));
            }
            aVar.a.clear();
            a aVar2 = this.f;
            if (aVar2 != null && aVar2.b == aVar.b) {
                this.f = null;
            }
            this.c.push(aVar);
        }
    }

    public void add(long j, o0c o0cVar) {
        int i = this.e;
        if (i == 0 || (i != -1 && this.d.size() >= this.e && j < ((a) x8h.castNonNull(this.d.peek())).b)) {
            this.a.consume(j, o0cVar);
            return;
        }
        o0c o0cVarCopy = copy(o0cVar);
        a aVar = this.f;
        if (aVar != null && j == aVar.b) {
            aVar.a.add(o0cVarCopy);
            return;
        }
        a aVar2 = this.c.isEmpty() ? new a() : this.c.pop();
        aVar2.init(j, o0cVarCopy);
        this.d.add(aVar2);
        this.f = aVar2;
        int i2 = this.e;
        if (i2 != -1) {
            flushQueueDownToSize(i2);
        }
    }

    public void clear() {
        this.d.clear();
    }

    public void flush() {
        flushQueueDownToSize(0);
    }

    public int getMaxSize() {
        return this.e;
    }

    public void setMaxSize(int i) {
        r80.checkState(i >= 0);
        this.e = i;
        flushQueueDownToSize(i);
    }
}
