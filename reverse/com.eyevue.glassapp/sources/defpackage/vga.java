package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class vga extends ns7 implements uga {

    @dza
    public final gm6<eha, u1h> d;

    /* JADX WARN: Multi-variable type inference failed */
    public vga(@dza gm6<? super eha, u1h> gm6Var, @dza gm6<? super ms7, u1h> gm6Var2) {
        super(gm6Var2);
        this.d = gm6Var;
    }

    public boolean equals(@k1b Object obj) {
        return (obj instanceof vga) && ((vga) obj).d == this.d;
    }

    @dza
    public final gm6<eha, u1h> getConsumer() {
        return this.d;
    }

    public int hashCode() {
        return this.d.hashCode();
    }

    @Override // defpackage.uga
    public void onModifierLocalsUpdated(@dza eha ehaVar) {
        this.d.invoke(ehaVar);
    }
}
