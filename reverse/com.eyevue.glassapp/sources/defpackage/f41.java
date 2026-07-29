package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f41 extends jxa {
    @Override // defpackage.jxa
    public void a(jxa jxaVar) {
        if (!(jxaVar instanceof f41)) {
            throw new IllegalArgumentException("Parent of block must also be block (can not be inline)");
        }
        super.a(jxaVar);
    }

    @Override // defpackage.jxa
    public f41 getParent() {
        return (f41) super.getParent();
    }
}
