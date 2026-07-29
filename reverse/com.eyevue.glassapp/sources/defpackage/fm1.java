package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class fm1 {
    public static final b f = new a();
    public final jbg a;
    public final q79 b = r79.create();
    public final q79 c = r79.create();
    public final q79 d = r79.create();
    public volatile long e;

    public class a implements b {
        @Override // fm1.b
        public fm1 create() {
            return new fm1(jbg.a);
        }
    }

    public interface b {
        fm1 create();
    }

    public fm1(jbg jbgVar) {
        this.a = jbgVar;
    }

    public static b getDefaultFactory() {
        return f;
    }

    public void a(kx7.b.a aVar) {
        aVar.setCallsStarted(this.b.value()).setCallsSucceeded(this.c.value()).setCallsFailed(this.d.value()).setLastCallStartedNanos(this.e);
    }

    public void b(kx7.j.a aVar) {
        aVar.setCallsStarted(this.b.value()).setCallsSucceeded(this.c.value()).setCallsFailed(this.d.value()).setLastCallStartedNanos(this.e);
    }

    public void reportCallEnded(boolean z) {
        if (z) {
            this.c.add(1L);
        } else {
            this.d.add(1L);
        }
    }

    public void reportCallStarted() {
        this.b.add(1L);
        this.e = this.a.currentTimeNanos();
    }
}
