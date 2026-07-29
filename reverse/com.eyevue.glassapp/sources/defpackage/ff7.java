package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class ff7 extends ivd {
    public final Class<?> a;

    public ff7(Class<?> cls) {
        this.a = cls;
    }

    @Override // defpackage.ivd, defpackage.g04
    public j04 getDescription() {
        return j04.createSuiteDescription(this.a);
    }

    @Override // defpackage.ivd
    public void run(rud rudVar) {
        rudVar.fireTestIgnored(getDescription());
    }
}
