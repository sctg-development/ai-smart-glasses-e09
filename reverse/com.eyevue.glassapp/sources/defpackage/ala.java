package defpackage;

import androidx.media3.common.a;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ala implements wp4 {
    public static final int A = 2;
    public static final int B = 15;
    public static final int w = 0;
    public static final int x = 1;
    public static final int y = 2;
    public static final int z = 3;
    public final String a;
    public String f;
    public rgg g;
    public boolean j;
    public int l;
    public int m;
    public int o;
    public int p;
    public int t;
    public boolean v;
    public int e = 0;
    public final o0c b = new o0c(new byte[15], 2);
    public final n0c c = new n0c();
    public final o0c d = new o0c();
    public bla.b q = new bla.b();
    public int r = ij1.f;
    public int s = -1;
    public long u = -1;
    public boolean k = true;
    public boolean n = true;
    public double h = -9.223372036854776E18d;
    public double i = -9.223372036854776E18d;

    public ala(String str) {
        this.a = str;
    }

    private void copyData(o0c o0cVar, o0c o0cVar2, boolean z2) {
        int position = o0cVar.getPosition();
        int iMin = Math.min(o0cVar.bytesLeft(), o0cVar2.bytesLeft());
        o0cVar.readBytes(o0cVar2.getData(), o0cVar2.getPosition(), iMin);
        o0cVar2.skipBytes(iMin);
        if (z2) {
            o0cVar.setPosition(position);
        }
    }

    @wmd({"output"})
    private void finalizeFrame() {
        int i;
        if (this.v) {
            this.k = false;
            i = 1;
        } else {
            i = 0;
        }
        double d = (((double) (this.s - this.t)) * 1000000.0d) / ((double) this.r);
        long jRound = Math.round(this.h);
        if (this.j) {
            this.j = false;
            this.h = this.i;
        } else {
            this.h += d;
        }
        this.g.sampleMetadata(jRound, i, this.p, 0, null);
        this.v = false;
        this.t = 0;
        this.p = 0;
    }

    @wmd({"output"})
    private void parseConfig(n0c n0cVar) throws b1c {
        bla.c mpegh3daConfig = bla.parseMpegh3daConfig(n0cVar);
        this.r = mpegh3daConfig.b;
        this.s = mpegh3daConfig.c;
        long j = this.u;
        long j2 = this.q.b;
        if (j != j2) {
            this.u = j2;
            String str = "mhm1";
            if (mpegh3daConfig.a != -1) {
                str = "mhm1" + String.format(".%02X", Integer.valueOf(mpegh3daConfig.a));
            }
            byte[] bArr = mpegh3daConfig.d;
            this.g.format(new a.b().setId(this.f).setContainerMimeType(this.a).setSampleMimeType(hfa.O).setSampleRate(this.r).setCodecs(str).setInitializationData((bArr == null || bArr.length <= 0) ? null : qk7.of(x8h.f, bArr)).build());
        }
        this.v = true;
    }

    private boolean parseHeader() throws b1c {
        int iLimit = this.b.limit();
        this.c.reset(this.b.getData(), iLimit);
        boolean mhasPacketHeader = bla.parseMhasPacketHeader(this.c, this.q);
        if (mhasPacketHeader) {
            this.o = 0;
            this.p += this.q.c + iLimit;
        }
        return mhasPacketHeader;
    }

    private boolean shouldParsePacket(int i) {
        return i == 1 || i == 17;
    }

    private boolean skipToNextSync(o0c o0cVar) {
        int i = this.l;
        if ((i & 2) == 0) {
            o0cVar.setPosition(o0cVar.limit());
            return false;
        }
        if ((i & 4) != 0) {
            return true;
        }
        while (o0cVar.bytesLeft() > 0) {
            int i2 = this.m << 8;
            this.m = i2;
            int unsignedByte = i2 | o0cVar.readUnsignedByte();
            this.m = unsignedByte;
            if (bla.isSyncWord(unsignedByte)) {
                o0cVar.setPosition(o0cVar.getPosition() - 3);
                this.m = 0;
                return true;
            }
        }
        return false;
    }

    @wmd({"output"})
    private void writeSampleData(o0c o0cVar) {
        int iMin = Math.min(o0cVar.bytesLeft(), this.q.c - this.o);
        this.g.sampleData(o0cVar, iMin);
        this.o += iMin;
    }

    @Override // defpackage.wp4
    public void consume(o0c o0cVar) throws b1c {
        r80.checkStateNotNull(this.g);
        while (o0cVar.bytesLeft() > 0) {
            int i = this.e;
            if (i != 0) {
                if (i == 1) {
                    copyData(o0cVar, this.b, false);
                    if (this.b.bytesLeft() != 0) {
                        this.n = false;
                    } else if (parseHeader()) {
                        this.b.setPosition(0);
                        rgg rggVar = this.g;
                        o0c o0cVar2 = this.b;
                        rggVar.sampleData(o0cVar2, o0cVar2.limit());
                        this.b.reset(2);
                        this.d.reset(this.q.c);
                        this.n = true;
                        this.e = 2;
                    } else if (this.b.limit() < 15) {
                        o0c o0cVar3 = this.b;
                        o0cVar3.setLimit(o0cVar3.limit() + 1);
                        this.n = false;
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException();
                    }
                    if (shouldParsePacket(this.q.a)) {
                        copyData(o0cVar, this.d, true);
                    }
                    writeSampleData(o0cVar);
                    int i2 = this.o;
                    bla.b bVar = this.q;
                    if (i2 == bVar.c) {
                        int i3 = bVar.a;
                        if (i3 == 1) {
                            parseConfig(new n0c(this.d.getData()));
                        } else if (i3 == 17) {
                            this.t = bla.parseAudioTruncationInfo(new n0c(this.d.getData()));
                        } else if (i3 == 2) {
                            finalizeFrame();
                        }
                        this.e = 1;
                    }
                }
            } else if (skipToNextSync(o0cVar)) {
                this.e = 1;
            }
        }
    }

    @Override // defpackage.wp4
    public void createTracks(r85 r85Var, gtg.e eVar) {
        eVar.generateNewId();
        this.f = eVar.getFormatId();
        this.g = r85Var.track(eVar.getTrackId(), 1);
    }

    @Override // defpackage.wp4
    public void packetFinished(boolean z2) {
    }

    @Override // defpackage.wp4
    public void packetStarted(long j, int i) {
        this.l = i;
        if (!this.k && (this.p != 0 || !this.n)) {
            this.j = true;
        }
        if (j != ij1.b) {
            if (this.j) {
                this.i = j;
            } else {
                this.h = j;
            }
        }
    }

    @Override // defpackage.wp4
    public void seek() {
        this.e = 0;
        this.m = 0;
        this.b.reset(2);
        this.o = 0;
        this.p = 0;
        this.r = ij1.f;
        this.s = -1;
        this.t = 0;
        this.u = -1L;
        this.v = false;
        this.j = false;
        this.n = true;
        this.k = true;
        this.h = -9.223372036854776E18d;
        this.i = -9.223372036854776E18d;
    }
}
