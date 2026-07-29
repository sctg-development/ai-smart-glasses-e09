package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class le1 {
    public int a;

    public final boolean a(int i) {
        return (this.a & i) == i;
    }

    public final void addFlag(int i) {
        this.a = i | this.a;
    }

    @em1
    public void clear() {
        this.a = 0;
    }

    public final void clearFlag(int i) {
        this.a = (~i) & this.a;
    }

    public final boolean hasSupplementalData() {
        return a(268435456);
    }

    public final boolean isEndOfStream() {
        return a(4);
    }

    public final boolean isFirstSample() {
        return a(134217728);
    }

    public final boolean isKeyFrame() {
        return a(1);
    }

    public final boolean isLastSample() {
        return a(536870912);
    }

    public final boolean notDependedOn() {
        return a(67108864);
    }

    public final void setFlags(int i) {
        this.a = i;
    }
}
