package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class rbc implements gtg {
    public static final String p = "PesReader";
    public static final int q = 0;
    public static final int r = 1;
    public static final int s = 2;
    public static final int t = 3;
    public static final int u = 9;
    public static final int v = 10;
    public static final int w = 10;
    public final wp4 d;
    public final n0c e = new n0c(new byte[10]);
    public int f = 0;
    public int g;
    public tcg h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public boolean n;
    public long o;

    public rbc(wp4 wp4Var) {
        this.d = wp4Var;
    }

    private boolean continueRead(o0c o0cVar, @l1b byte[] bArr, int i) {
        int iMin = Math.min(o0cVar.bytesLeft(), i - this.g);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            o0cVar.skipBytes(iMin);
        } else {
            o0cVar.readBytes(bArr, this.g, iMin);
        }
        int i2 = this.g + iMin;
        this.g = i2;
        return i2 == i;
    }

    private boolean parseHeader() {
        this.e.setPosition(0);
        int bits = this.e.readBits(24);
        if (bits != 1) {
            q49.w(p, "Unexpected start code prefix: " + bits);
            this.m = -1;
            return false;
        }
        this.e.skipBits(8);
        int bits2 = this.e.readBits(16);
        this.e.skipBits(5);
        this.n = this.e.readBit();
        this.e.skipBits(2);
        this.i = this.e.readBit();
        this.j = this.e.readBit();
        this.e.skipBits(6);
        int bits3 = this.e.readBits(8);
        this.l = bits3;
        if (bits2 == 0) {
            this.m = -1;
        } else {
            int i = (bits2 - 3) - bits3;
            this.m = i;
            if (i < 0) {
                q49.w(p, "Found negative packet payload size: " + this.m);
                this.m = -1;
            }
        }
        return true;
    }

    @wmd({"timestampAdjuster"})
    private void parseHeaderExtension() {
        this.e.setPosition(0);
        this.o = ij1.b;
        if (this.i) {
            this.e.skipBits(4);
            long bits = ((long) this.e.readBits(3)) << 30;
            this.e.skipBits(1);
            long bits2 = bits | ((long) (this.e.readBits(15) << 15));
            this.e.skipBits(1);
            long bits3 = bits2 | ((long) this.e.readBits(15));
            this.e.skipBits(1);
            if (!this.k && this.j) {
                this.e.skipBits(4);
                long bits4 = ((long) this.e.readBits(3)) << 30;
                this.e.skipBits(1);
                long bits5 = bits4 | ((long) (this.e.readBits(15) << 15));
                this.e.skipBits(1);
                long bits6 = bits5 | ((long) this.e.readBits(15));
                this.e.skipBits(1);
                this.h.adjustTsTimestamp(bits6);
                this.k = true;
            }
            this.o = this.h.adjustTsTimestamp(bits3);
        }
    }

    private void setState(int i) {
        this.f = i;
        this.g = 0;
    }

    public boolean canConsumeSynthesizedEmptyPusi(boolean z) {
        return this.f == 3 && this.m == -1 && !(z && (this.d instanceof k17)) && (!z || parseHeader());
    }

    @Override // defpackage.gtg
    public void consume(o0c o0cVar, int i) throws b1c {
        r80.checkStateNotNull(this.h);
        if ((i & 1) != 0) {
            int i2 = this.f;
            if (i2 != 0 && i2 != 1) {
                if (i2 == 2) {
                    q49.w(p, "Unexpected start indicator reading extended header");
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.m != -1) {
                        q49.w(p, "Unexpected start indicator: expected " + this.m + " more bytes");
                    }
                    this.d.packetFinished(o0cVar.limit() == 0);
                }
            }
            setState(1);
        }
        while (o0cVar.bytesLeft() > 0) {
            int i3 = this.f;
            if (i3 == 0) {
                o0cVar.skipBytes(o0cVar.bytesLeft());
            } else if (i3 != 1) {
                if (i3 == 2) {
                    if (continueRead(o0cVar, this.e.a, Math.min(10, this.l)) && continueRead(o0cVar, null, this.l)) {
                        parseHeaderExtension();
                        i |= this.n ? 4 : 0;
                        this.d.packetStarted(this.o, i);
                        setState(3);
                    }
                } else {
                    if (i3 != 3) {
                        throw new IllegalStateException();
                    }
                    int iBytesLeft = o0cVar.bytesLeft();
                    int i4 = this.m;
                    int i5 = i4 == -1 ? 0 : iBytesLeft - i4;
                    if (i5 > 0) {
                        iBytesLeft -= i5;
                        o0cVar.setLimit(o0cVar.getPosition() + iBytesLeft);
                    }
                    this.d.consume(o0cVar);
                    int i6 = this.m;
                    if (i6 != -1) {
                        int i7 = i6 - iBytesLeft;
                        this.m = i7;
                        if (i7 == 0) {
                            this.d.packetFinished(false);
                            setState(1);
                        }
                    }
                }
            } else if (continueRead(o0cVar, this.e.a, 9)) {
                setState(parseHeader() ? 2 : 0);
            }
        }
    }

    @Override // defpackage.gtg
    public void init(tcg tcgVar, r85 r85Var, gtg.e eVar) {
        this.h = tcgVar;
        this.d.createTracks(r85Var, eVar);
    }

    @Override // defpackage.gtg
    public void seek() {
        this.f = 0;
        this.g = 0;
        this.k = false;
        this.d.seek();
    }
}
