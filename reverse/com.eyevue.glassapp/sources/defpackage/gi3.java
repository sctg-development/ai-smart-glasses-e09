package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@pp4
public class gi3 {
    public final Object a;
    public final Object b;

    public gi3(Object source, Object event) {
        this.a = bqc.checkNotNull(source);
        this.b = bqc.checkNotNull(event);
    }

    public Object getEvent() {
        return this.b;
    }

    public Object getSource() {
        return this.a;
    }

    public String toString() {
        return tia.toStringHelper(this).add("source", this.a).add("event", this.b).toString();
    }
}
