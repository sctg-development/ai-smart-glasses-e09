package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class oka implements ada.a {
    public final int a;

    public oka(int i) {
        this.a = i;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oka) && this.a == ((oka) obj).a;
    }

    public int hashCode() {
        return this.a;
    }

    public String toString() {
        return "Mp4AlternateGroup: " + this.a;
    }
}
