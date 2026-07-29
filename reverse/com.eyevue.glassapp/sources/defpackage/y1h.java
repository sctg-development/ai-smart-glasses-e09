package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class y1h implements tc8<u1h> {

    @dza
    public static final y1h b = new y1h();
    public final /* synthetic */ q3b<u1h> a = new q3b<>("kotlin.Unit", u1h.a);

    private y1h() {
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public void m5356deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        this.a.deserialize(vj3Var);
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return this.a.getDescriptor();
    }

    @Override // defpackage.gie
    public void serialize(@dza et4 et4Var, @dza u1h u1hVar) {
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(u1hVar, "value");
        this.a.serialize(et4Var, u1hVar);
    }

    @Override // defpackage.t04
    public /* bridge */ /* synthetic */ Object deserialize(vj3 vj3Var) {
        m5356deserialize(vj3Var);
        return u1h.a;
    }
}
