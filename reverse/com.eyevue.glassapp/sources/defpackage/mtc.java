package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class mtc extends kw8 {

    @dza
    public final String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mtc(@dza hhe hheVar) {
        super(hheVar, null);
        t08.checkNotNullParameter(hheVar, mrg.a);
        this.c = hheVar.getSerialName() + "Array";
    }

    @Override // defpackage.hhe
    @dza
    public String getSerialName() {
        return this.c;
    }
}
