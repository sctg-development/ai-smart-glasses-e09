package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class cbe implements gtg {
    public static final int j = 3;
    public static final int k = 32;
    public static final int l = 4098;
    public final bbe d;
    public final o0c e = new o0c(32);
    public int f;
    public int g;
    public boolean h;
    public boolean i;

    public cbe(bbe bbeVar) {
        this.d = bbeVar;
    }

    @Override // defpackage.gtg
    public void consume(o0c o0cVar, int i) {
        int position;
        boolean z = (i & 1) != 0;
        if (z) {
            position = o0cVar.getPosition() + o0cVar.readUnsignedByte();
        } else {
            position = -1;
        }
        if (this.i) {
            if (!z) {
                return;
            }
            this.i = false;
            o0cVar.setPosition(position);
            this.g = 0;
        }
        while (o0cVar.bytesLeft() > 0) {
            int i2 = this.g;
            if (i2 < 3) {
                if (i2 == 0) {
                    int unsignedByte = o0cVar.readUnsignedByte();
                    o0cVar.setPosition(o0cVar.getPosition() - 1);
                    if (unsignedByte == 255) {
                        this.i = true;
                        return;
                    }
                }
                int iMin = Math.min(o0cVar.bytesLeft(), 3 - this.g);
                o0cVar.readBytes(this.e.getData(), this.g, iMin);
                int i3 = this.g + iMin;
                this.g = i3;
                if (i3 == 3) {
                    this.e.setPosition(0);
                    this.e.setLimit(3);
                    this.e.skipBytes(1);
                    int unsignedByte2 = this.e.readUnsignedByte();
                    int unsignedByte3 = this.e.readUnsignedByte();
                    this.h = (unsignedByte2 & 128) != 0;
                    this.f = (((unsignedByte2 & 15) << 8) | unsignedByte3) + 3;
                    int iCapacity = this.e.capacity();
                    int i4 = this.f;
                    if (iCapacity < i4) {
                        this.e.ensureCapacity(Math.min(4098, Math.max(i4, this.e.capacity() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(o0cVar.bytesLeft(), this.f - this.g);
                o0cVar.readBytes(this.e.getData(), this.g, iMin2);
                int i5 = this.g + iMin2;
                this.g = i5;
                int i6 = this.f;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.h) {
                        this.e.setLimit(i6);
                    } else {
                        if (x8h.crc32(this.e.getData(), 0, this.f, -1) != 0) {
                            this.i = true;
                            return;
                        }
                        this.e.setLimit(this.f - 4);
                    }
                    this.e.setPosition(0);
                    this.d.consume(this.e);
                    this.g = 0;
                }
            }
        }
    }

    @Override // defpackage.gtg
    public void init(tcg tcgVar, r85 r85Var, gtg.e eVar) {
        this.d.init(tcgVar, r85Var, eVar);
        this.i = true;
    }

    @Override // defpackage.gtg
    public void seek() {
        this.i = true;
    }
}
