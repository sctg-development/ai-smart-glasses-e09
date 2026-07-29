package defpackage;

import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public class iga<A, B> {
    public static final int b = 250;
    public final fc9<b<A>, B> a;

    public class a extends fc9<b<A>, B> {
        public a(long j) {
            super(j);
        }

        @Override // defpackage.fc9
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(@kya b<A> bVar, @l1b B b) {
            bVar.release();
        }
    }

    @mkh
    public static final class b<A> {
        public static final Queue<b<?>> d = z8h.createQueue(0);
        public int a;
        public int b;
        public A c;

        private b() {
        }

        public static <A> b<A> a(A a, int i, int i2) {
            b<A> bVar;
            Queue<b<?>> queue = d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.init(a, i, i2);
            return bVar;
        }

        private void init(A a, int i, int i2) {
            this.c = a;
            this.b = i;
            this.a = i2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.b == bVar.b && this.a == bVar.a && this.c.equals(bVar.c);
        }

        public int hashCode() {
            return (((this.a * 31) + this.b) * 31) + this.c.hashCode();
        }

        public void release() {
            Queue<b<?>> queue = d;
            synchronized (queue) {
                queue.offer(this);
            }
        }
    }

    public iga() {
        this(250L);
    }

    public void clear() {
        this.a.clearMemory();
    }

    @l1b
    public B get(A a2, int i, int i2) {
        b<A> bVarA = b.a(a2, i, i2);
        B b2 = this.a.get(bVarA);
        bVarA.release();
        return b2;
    }

    public void put(A a2, int i, int i2, B b2) {
        this.a.put(b.a(a2, i, i2), b2);
    }

    public iga(long j) {
        this.a = new a(j);
    }
}
