package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class kr4 implements tm7 {
    public final boolean a;

    public kr4(boolean z) {
        this.a = z;
    }

    @Override // defpackage.tm7
    @k1b
    public sxa getList() {
        return null;
    }

    @Override // defpackage.tm7
    public boolean isActive() {
        return this.a;
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(isActive() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
