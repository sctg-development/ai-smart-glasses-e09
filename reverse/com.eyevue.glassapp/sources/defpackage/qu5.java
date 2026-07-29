package defpackage;

import java.util.Objects;
import java.util.concurrent.Flow;

/* JADX INFO: loaded from: classes7.dex */
public final class qu5 {

    public static final class a<T> implements Flow.Publisher<T> {
        public final p1d<? extends T> a;

        public a(p1d<? extends T> p1dVar) {
            this.a = p1dVar;
        }

        @Override // java.util.concurrent.Flow.Publisher
        public void subscribe(Flow.Subscriber<? super T> subscriber) {
            this.a.subscribe(subscriber == null ? null : new g(subscriber));
        }
    }

    public static final class b<T, U> implements Flow.Processor<T, U> {
        public final qvc<? super T, ? extends U> a;

        public b(qvc<? super T, ? extends U> qvcVar) {
            this.a = qvcVar;
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onSubscribe(Flow.Subscription subscription) {
            this.a.onSubscribe(subscription == null ? null : new h(subscription));
        }

        @Override // java.util.concurrent.Flow.Publisher
        public void subscribe(Flow.Subscriber<? super U> subscriber) {
            this.a.subscribe(subscriber == null ? null : new g(subscriber));
        }
    }

    public static final class c<T> implements Flow.Subscriber<T> {
        public final oof<? super T> a;

        public c(oof<? super T> oofVar) {
            this.a = oofVar;
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onSubscribe(Flow.Subscription subscription) {
            this.a.onSubscribe(subscription == null ? null : new h(subscription));
        }
    }

    public static final class d implements Flow.Subscription {
        public final vof a;

        public d(vof vofVar) {
            this.a = vofVar;
        }

        @Override // java.util.concurrent.Flow.Subscription
        public void cancel() {
            this.a.cancel();
        }

        @Override // java.util.concurrent.Flow.Subscription
        public void request(long j) {
            this.a.request(j);
        }
    }

    public static final class e<T> implements p1d<T> {
        public final Flow.Publisher<? extends T> a;

        public e(Flow.Publisher<? extends T> publisher) {
            this.a = publisher;
        }

        @Override // defpackage.p1d
        public void subscribe(oof<? super T> oofVar) {
            this.a.subscribe(oofVar == null ? null : new c(oofVar));
        }
    }

    public static final class f<T, U> implements qvc<T, U> {
        public final Flow.Processor<? super T, ? extends U> a;

        public f(Flow.Processor<? super T, ? extends U> processor) {
            this.a = processor;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.oof
        public void onSubscribe(vof vofVar) {
            this.a.onSubscribe(vofVar == null ? null : new d(vofVar));
        }

        @Override // defpackage.p1d
        public void subscribe(oof<? super U> oofVar) {
            this.a.subscribe(oofVar == null ? null : new c(oofVar));
        }
    }

    public static final class g<T> implements oof<T> {
        public final Flow.Subscriber<? super T> a;

        public g(Flow.Subscriber<? super T> subscriber) {
            this.a = subscriber;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.oof
        public void onSubscribe(vof vofVar) {
            this.a.onSubscribe(vofVar == null ? null : new d(vofVar));
        }
    }

    public static final class h implements vof {
        public final Flow.Subscription a;

        public h(Flow.Subscription subscription) {
            this.a = subscription;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.a.cancel();
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.a.request(j);
        }
    }

    private qu5() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> Flow.Processor<T, U> toFlowProcessor(qvc<? super T, ? extends U> qvcVar) {
        Objects.requireNonNull(qvcVar, "reactiveStreamsProcessor");
        if (qvcVar instanceof f) {
            return ((f) qvcVar).a;
        }
        return ou5.a(qvcVar) ? pu5.a(qvcVar) : new b(qvcVar);
    }

    public static <T> Flow.Publisher<T> toFlowPublisher(p1d<? extends T> p1dVar) {
        Objects.requireNonNull(p1dVar, "reactiveStreamsPublisher");
        if (p1dVar instanceof e) {
            return ((e) p1dVar).a;
        }
        return ku5.a(p1dVar) ? lu5.a(p1dVar) : new a(p1dVar);
    }

    public static <T> Flow.Subscriber<T> toFlowSubscriber(oof<T> oofVar) {
        Objects.requireNonNull(oofVar, "reactiveStreamsSubscriber");
        if (oofVar instanceof g) {
            return ((g) oofVar).a;
        }
        return mu5.a(oofVar) ? nu5.a(oofVar) : new c(oofVar);
    }

    public static <T, U> qvc<T, U> toProcessor(Flow.Processor<? super T, ? extends U> processor) {
        Objects.requireNonNull(processor, "flowProcessor");
        if (processor instanceof b) {
            return ((b) processor).a;
        }
        return processor instanceof qvc ? (qvc) processor : new f(processor);
    }

    public static <T> p1d<T> toPublisher(Flow.Publisher<? extends T> publisher) {
        Objects.requireNonNull(publisher, "flowPublisher");
        if (publisher instanceof a) {
            return ((a) publisher).a;
        }
        return publisher instanceof p1d ? (p1d) publisher : new e(publisher);
    }

    public static <T> oof<T> toSubscriber(Flow.Subscriber<T> subscriber) {
        Objects.requireNonNull(subscriber, "flowSubscriber");
        if (subscriber instanceof c) {
            return ((c) subscriber).a;
        }
        return subscriber instanceof oof ? (oof) subscriber : new g(subscriber);
    }
}
