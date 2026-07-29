package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class ihf extends Exception {
    private static final long serialVersionUID = -660954903976144640L;
    public final fhf a;
    public final bda b;
    public final boolean c;

    public ihf(fhf fhfVar) {
        this(fhfVar, null);
    }

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        return this.c ? super.fillInStackTrace() : this;
    }

    public final fhf getStatus() {
        return this.a;
    }

    public final bda getTrailers() {
        return this.b;
    }

    public ihf(fhf fhfVar, @i1b bda bdaVar) {
        this(fhfVar, bdaVar, true);
    }

    public ihf(fhf fhfVar, @i1b bda bdaVar, boolean z) {
        super(fhf.c(fhfVar), fhfVar.getCause());
        this.a = fhfVar;
        this.b = bdaVar;
        this.c = z;
        fillInStackTrace();
    }
}
