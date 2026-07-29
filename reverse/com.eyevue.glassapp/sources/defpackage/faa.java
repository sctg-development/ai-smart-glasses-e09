package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class faa implements eaa {
    public eaa.a a;

    @Override // defpackage.eaa
    public void clearMemory() {
    }

    @Override // defpackage.eaa
    public long getCurrentSize() {
        return 0L;
    }

    @Override // defpackage.eaa
    public long getMaxSize() {
        return 0L;
    }

    @Override // defpackage.eaa
    @l1b
    public jnd<?> put(@kya md8 md8Var, @l1b jnd<?> jndVar) {
        if (jndVar == null) {
            return null;
        }
        this.a.onResourceRemoved(jndVar);
        return null;
    }

    @Override // defpackage.eaa
    @l1b
    public jnd<?> remove(@kya md8 md8Var) {
        return null;
    }

    @Override // defpackage.eaa
    public void setResourceRemovedListener(@kya eaa.a aVar) {
        this.a = aVar;
    }

    @Override // defpackage.eaa
    public void setSizeMultiplier(float f) {
    }

    @Override // defpackage.eaa
    public void trimMemory(int i) {
    }
}
