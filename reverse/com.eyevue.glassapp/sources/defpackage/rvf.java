package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class rvf extends rc3 {
    public boolean f;
    public a g;

    public enum a {
        LEFT,
        CENTER,
        RIGHT
    }

    public a getAlignment() {
        return this.g;
    }

    public boolean isHeader() {
        return this.f;
    }

    public void setAlignment(a aVar) {
        this.g = aVar;
    }

    public void setHeader(boolean z) {
        this.f = z;
    }
}
