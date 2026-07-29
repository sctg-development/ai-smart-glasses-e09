package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class efa {
    public final int endVersion;
    public final int startVersion;

    public efa(int i, int i2) {
        this.startVersion = i;
        this.endVersion = i2;
    }

    public abstract void migrate(@kya brf brfVar);
}
