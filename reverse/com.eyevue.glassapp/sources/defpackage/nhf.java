package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class nhf extends RuntimeException {
    private static final long serialVersionUID = 1950934672280720624L;
    public final fhf a;
    public final bda b;
    public final boolean c;

    public nhf(fhf fhfVar) {
        this(fhfVar, null);
    }

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        return this.c ? super.fillInStackTrace() : this;
    }

    public final fhf getStatus() {
        return this.a;
    }

    @i1b
    public final bda getTrailers() {
        return this.b;
    }

    public nhf(fhf fhfVar, @i1b bda bdaVar) {
        this(fhfVar, bdaVar, true);
    }

    public nhf(fhf fhfVar, @i1b bda bdaVar, boolean z) {
        super(fhf.c(fhfVar), fhfVar.getCause());
        this.a = fhfVar;
        this.b = bdaVar;
        this.c = z;
        fillInStackTrace();
    }
}
