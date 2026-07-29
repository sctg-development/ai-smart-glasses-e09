package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes5.dex */
@pp4
public abstract class d84 {

    public static final class b extends d84 {
        public static final b a = new b();

        private b() {
        }

        @Override // defpackage.d84
        public void a(Object event, Iterator<lof> subscribers) {
            bqc.checkNotNull(event);
            while (subscribers.hasNext()) {
                subscribers.next().c(event);
            }
        }
    }

    public static final class c extends d84 {
        public final ConcurrentLinkedQueue<a> a;

        public static final class a {
            public final Object a;
            public final lof b;

            private a(Object event, lof subscriber) {
                this.a = event;
                this.b = subscriber;
            }
        }

        private c() {
            this.a = t5d.newConcurrentLinkedQueue();
        }

        @Override // defpackage.d84
        public void a(Object event, Iterator<lof> subscribers) {
            bqc.checkNotNull(event);
            while (subscribers.hasNext()) {
                this.a.add(new a(event, subscribers.next()));
            }
            while (true) {
                a aVarPoll = this.a.poll();
                if (aVarPoll == null) {
                    return;
                } else {
                    aVarPoll.b.c(aVarPoll.a);
                }
            }
        }
    }

    public static final class d extends d84 {
        public final ThreadLocal<Queue<c>> a;
        public final ThreadLocal<Boolean> b;

        public class a extends ThreadLocal<Queue<c>> {
            public a() {
            }

            @Override // java.lang.ThreadLocal
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Queue<c> initialValue() {
                return t5d.newArrayDeque();
            }
        }

        public class b extends ThreadLocal<Boolean> {
            public b() {
            }

            @Override // java.lang.ThreadLocal
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean initialValue() {
                return Boolean.FALSE;
            }
        }

        public static final class c {
            public final Object a;
            public final Iterator<lof> b;

            private c(Object event, Iterator<lof> subscribers) {
                this.a = event;
                this.b = subscribers;
            }
        }

        private d() {
            this.a = new a();
            this.b = new b();
        }

        @Override // defpackage.d84
        public void a(Object event, Iterator<lof> subscribers) {
            bqc.checkNotNull(event);
            bqc.checkNotNull(subscribers);
            Queue<c> queue = this.a.get();
            Objects.requireNonNull(queue);
            Queue<c> queue2 = queue;
            queue2.offer(new c(event, subscribers));
            if (this.b.get().booleanValue()) {
                return;
            }
            this.b.set(Boolean.TRUE);
            while (true) {
                try {
                    c cVarPoll = queue2.poll();
                    if (cVarPoll == null) {
                        this.b.remove();
                        this.a.remove();
                        return;
                    } else {
                        while (cVarPoll.b.hasNext()) {
                            ((lof) cVarPoll.b.next()).c(cVarPoll.a);
                        }
                    }
                } catch (Throwable th) {
                    this.b.remove();
                    this.a.remove();
                    throw th;
                }
            }
        }
    }

    public static d84 b() {
        return b.a;
    }

    public static d84 c() {
        return new c();
    }

    public static d84 d() {
        return new d();
    }

    public abstract void a(Object event, Iterator<lof> subscribers);
}
