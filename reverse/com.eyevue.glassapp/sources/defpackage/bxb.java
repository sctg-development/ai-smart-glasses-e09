package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public enum bxb implements ez0<Long, Throwable, bxb> {
    STOP,
    ERROR,
    SKIP,
    RETRY;

    @Override // defpackage.ez0
    public bxb apply(Long t1, Throwable t2) {
        return this;
    }
}
