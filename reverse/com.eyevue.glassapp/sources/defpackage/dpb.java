package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class dpb extends RuntimeException {
    public dpb() {
        this(null);
    }

    public dpb(@l1b String str) {
        super(w3b.toString(str, "The operation has been canceled."));
    }
}
