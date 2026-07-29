package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class pu2 implements uga {

    @dza
    public final gm6<ysh, u1h> a;

    @k1b
    public ysh b;

    /* JADX WARN: Multi-variable type inference failed */
    public pu2(@dza gm6<? super ysh, u1h> gm6Var) {
        this.a = gm6Var;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pu2) && ((pu2) obj).a == this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.uga
    public void onModifierLocalsUpdated(@dza eha ehaVar) {
        ysh yshVar = (ysh) ehaVar.getCurrent(vvh.getModifierLocalConsumedWindowInsets());
        if (t08.areEqual(yshVar, this.b)) {
            return;
        }
        this.b = yshVar;
        this.a.invoke(yshVar);
    }
}
