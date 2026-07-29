package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class kxe<Z> extends gs0<Z> {
    private final int height;
    private final int width;

    public kxe() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // defpackage.kxf
    public final void getSize(@kya e4f e4fVar) {
        if (z8h.isValidDimensions(this.width, this.height)) {
            e4fVar.onSizeReady(this.width, this.height);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.width + " and height: " + this.height + ", either provide dimensions in the constructor or call override()");
    }

    @Override // defpackage.kxf
    public void removeCallback(@kya e4f e4fVar) {
    }

    public kxe(int i, int i2) {
        this.width = i;
        this.height = i2;
    }
}
