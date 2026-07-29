package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dad extends cad {

    @dza
    public final had c;

    public dad(@dza had hadVar) {
        this.c = hadVar;
    }

    public static /* synthetic */ dad copy$default(dad dadVar, had hadVar, int i, Object obj) {
        if ((i & 1) != 0) {
            hadVar = dadVar.c;
        }
        return dadVar.copy(hadVar);
    }

    @dza
    public final had component1() {
        return this.c;
    }

    @dza
    public final dad copy(@dza had hadVar) {
        return new dad(hadVar);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dad) && t08.areEqual(this.c, ((dad) obj).c);
    }

    @Override // defpackage.cad
    @dza
    public had getReceiveContentListener() {
        return this.c;
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    @dza
    public String toString() {
        return "ReceiveContentConfigurationImpl(receiveContentListener=" + this.c + ')';
    }
}
