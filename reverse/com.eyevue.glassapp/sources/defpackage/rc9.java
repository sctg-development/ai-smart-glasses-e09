package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class rc9 extends fc9<md8, jnd<?>> implements eaa {
    public eaa.a e;

    public rc9(long j) {
        super(j);
    }

    @Override // defpackage.fc9
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int b(@l1b jnd<?> jndVar) {
        return jndVar == null ? super.b(null) : jndVar.getSize();
    }

    @Override // defpackage.fc9
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void c(@kya md8 md8Var, @l1b jnd<?> jndVar) {
        eaa.a aVar = this.e;
        if (aVar == null || jndVar == null) {
            return;
        }
        aVar.onResourceRemoved(jndVar);
    }

    @Override // defpackage.eaa
    @l1b
    public /* bridge */ /* synthetic */ jnd put(@kya md8 md8Var, @l1b jnd jndVar) {
        return (jnd) super.put(md8Var, jndVar);
    }

    @Override // defpackage.eaa
    @l1b
    public /* bridge */ /* synthetic */ jnd remove(@kya md8 md8Var) {
        return (jnd) super.remove(md8Var);
    }

    @Override // defpackage.eaa
    public void setResourceRemovedListener(@kya eaa.a aVar) {
        this.e = aVar;
    }

    @Override // defpackage.eaa
    @nrf({"InlinedApi"})
    public void trimMemory(int i) {
        if (i >= 40) {
            clearMemory();
        } else if (i >= 20 || i == 15) {
            d(getMaxSize() / 2);
        }
    }
}
