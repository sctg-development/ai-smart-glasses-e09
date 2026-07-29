package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public interface vke extends fif {
    void cancel(fhf fhfVar);

    void close(fhf fhfVar, bda bdaVar);

    cc0 getAttributes();

    @i1b
    String getAuthority();

    void setDecompressor(fk3 fk3Var);

    void setListener(wke wkeVar);

    chf statsTraceContext();

    int streamId();

    void writeHeaders(bda bdaVar, boolean z);
}
