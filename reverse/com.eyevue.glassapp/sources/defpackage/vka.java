package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class vka implements ada.a {
    public final int a;

    public vka(int i) {
        r80.checkArgument(i == 0 || i == 90 || i == 180 || i == 270, "Unsupported orientation");
        this.a = i;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vka) && this.a == ((vka) obj).a;
    }

    public int hashCode() {
        return 527 + Integer.hashCode(this.a);
    }

    public String toString() {
        return "Orientation= " + this.a;
    }
}
