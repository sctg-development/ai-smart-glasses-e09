package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class o9c {

    @kya
    public up5 a;

    @fpd({fpd.a.LIBRARY})
    public o9c(up5 up5Var) {
        this.a = up5Var;
    }

    public void deleteAllIndexes() {
        this.a.g(new uu2() { // from class: n9c
            @Override // defpackage.uu2
            public final void accept(Object obj) {
                ((sp5) obj).deleteAllFieldIndexes();
            }
        });
    }

    public void disableIndexAutoCreation() {
        this.a.g(new uu2() { // from class: m9c
            @Override // defpackage.uu2
            public final void accept(Object obj) {
                ((sp5) obj).setIndexAutoCreationEnabled(false);
            }
        });
    }

    public void enableIndexAutoCreation() {
        this.a.g(new uu2() { // from class: l9c
            @Override // defpackage.uu2
            public final void accept(Object obj) {
                ((sp5) obj).setIndexAutoCreationEnabled(true);
            }
        });
    }
}
