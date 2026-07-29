package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public interface e22 extends pif {

    public enum a {
        PROCESSED,
        REFUSED,
        DROPPED,
        MISCARRIED
    }

    void closed(fhf fhfVar, a aVar, bda bdaVar);

    void headersRead(bda bdaVar);
}
