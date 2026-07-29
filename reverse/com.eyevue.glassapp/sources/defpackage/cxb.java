package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public enum cxb implements fz0<Long, Throwable, cxb> {
    STOP,
    ERROR,
    SKIP,
    RETRY;

    @Override // defpackage.fz0
    public cxb apply(Long l, Throwable th) {
        return this;
    }
}
