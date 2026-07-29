package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
@pp4
public class qof {
    public final lx4 a;
    public final Object b;
    public final Object c;
    public final Method d;

    public qof(lx4 eventBus, Object event, Object subscriber, Method subscriberMethod) {
        this.a = (lx4) bqc.checkNotNull(eventBus);
        this.b = bqc.checkNotNull(event);
        this.c = bqc.checkNotNull(subscriber);
        this.d = (Method) bqc.checkNotNull(subscriberMethod);
    }

    public Object getEvent() {
        return this.b;
    }

    public lx4 getEventBus() {
        return this.a;
    }

    public Object getSubscriber() {
        return this.c;
    }

    public Method getSubscriberMethod() {
        return this.d;
    }
}
