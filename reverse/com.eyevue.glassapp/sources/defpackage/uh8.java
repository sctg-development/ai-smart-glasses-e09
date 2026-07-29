package defpackage;

import androidx.media3.common.a;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class uh8 implements wp4 {
    public static final int A = 3;
    public static final int B = 1024;
    public static final int C = 86;
    public static final int D = 224;
    public static final int x = 0;
    public static final int y = 1;
    public static final int z = 2;

    @l1b
    public final String a;
    public final int b;
    public final String c;
    public final o0c d;
    public final n0c e;
    public rgg f;
    public String g;
    public a h;
    public int i;
    public int j;
    public int k;
    public int l;
    public long m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public long s;
    public int t;
    public long u;
    public int v;

    @l1b
    public String w;

    public uh8(@l1b String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
        o0c o0cVar = new o0c(1024);
        this.d = o0cVar;
        this.e = new n0c(o0cVar.getData());
        this.m = ij1.b;
    }

    private static long latmGetValue(n0c n0cVar) {
        return n0cVar.readBits((n0cVar.readBits(2) + 1) * 8);
    }

    @wmd({"output"})
    private void parseAudioMuxElement(n0c n0cVar) throws b1c {
        if (!n0cVar.readBit()) {
            this.n = true;
            parseStreamMuxConfig(n0cVar);
        } else if (!this.n) {
            return;
        }
        if (this.o != 0) {
            throw b1c.createForMalformedContainer(null, null);
        }
        if (this.p != 0) {
            throw b1c.createForMalformedContainer(null, null);
        }
        parsePayloadMux(n0cVar, parsePayloadLengthInfo(n0cVar));
        if (this.r) {
            n0cVar.skipBits((int) this.s);
        }
    }

    private int parseAudioSpecificConfig(n0c n0cVar) throws b1c {
        int iBitsLeft = n0cVar.bitsLeft();
        j.c audioSpecificConfig = j.parseAudioSpecificConfig(n0cVar, true);
        this.w = audioSpecificConfig.c;
        this.t = audioSpecificConfig.a;
        this.v = audioSpecificConfig.b;
        return iBitsLeft - n0cVar.bitsLeft();
    }

    private void parseFrameLength(n0c n0cVar) {
        int bits = n0cVar.readBits(3);
        this.q = bits;
        if (bits == 0) {
            n0cVar.skipBits(8);
            return;
        }
        if (bits == 1) {
            n0cVar.skipBits(9);
            return;
        }
        if (bits == 3 || bits == 4 || bits == 5) {
            n0cVar.skipBits(6);
        } else {
            if (bits != 6 && bits != 7) {
                throw new IllegalStateException();
            }
            n0cVar.skipBits(1);
        }
    }

    private int parsePayloadLengthInfo(n0c n0cVar) throws b1c {
        int bits;
        if (this.q != 0) {
            throw b1c.createForMalformedContainer(null, null);
        }
        int i = 0;
        do {
            bits = n0cVar.readBits(8);
            i += bits;
        } while (bits == 255);
        return i;
    }

    @wmd({"output"})
    private void parsePayloadMux(n0c n0cVar, int i) {
        int position = n0cVar.getPosition();
        if ((position & 7) == 0) {
            this.d.setPosition(position >> 3);
        } else {
            n0cVar.readBits(this.d.getData(), 0, i * 8);
            this.d.setPosition(0);
        }
        this.f.sampleData(this.d, i);
        r80.checkState(this.m != ij1.b);
        this.f.sampleMetadata(this.m, 1, i, 0, null);
        this.m += this.u;
    }

    @wmd({"output"})
    private void parseStreamMuxConfig(n0c n0cVar) throws b1c {
        boolean bit;
        int bits = n0cVar.readBits(1);
        int bits2 = bits == 1 ? n0cVar.readBits(1) : 0;
        this.o = bits2;
        if (bits2 != 0) {
            throw b1c.createForMalformedContainer(null, null);
        }
        if (bits == 1) {
            latmGetValue(n0cVar);
        }
        if (!n0cVar.readBit()) {
            throw b1c.createForMalformedContainer(null, null);
        }
        this.p = n0cVar.readBits(6);
        int bits3 = n0cVar.readBits(4);
        int bits4 = n0cVar.readBits(3);
        if (bits3 != 0 || bits4 != 0) {
            throw b1c.createForMalformedContainer(null, null);
        }
        if (bits == 0) {
            int position = n0cVar.getPosition();
            int audioSpecificConfig = parseAudioSpecificConfig(n0cVar);
            n0cVar.setPosition(position);
            byte[] bArr = new byte[(audioSpecificConfig + 7) / 8];
            n0cVar.readBits(bArr, 0, audioSpecificConfig);
            a aVarBuild = new a.b().setId(this.g).setContainerMimeType(this.c).setSampleMimeType(hfa.H).setCodecs(this.w).setChannelCount(this.v).setSampleRate(this.t).setInitializationData(Collections.singletonList(bArr)).setLanguage(this.a).setRoleFlags(this.b).build();
            if (!aVarBuild.equals(this.h)) {
                this.h = aVarBuild;
                this.u = 1024000000 / ((long) aVarBuild.H);
                this.f.format(aVarBuild);
            }
        } else {
            n0cVar.skipBits(((int) latmGetValue(n0cVar)) - parseAudioSpecificConfig(n0cVar));
        }
        parseFrameLength(n0cVar);
        boolean bit2 = n0cVar.readBit();
        this.r = bit2;
        this.s = 0L;
        if (bit2) {
            if (bits == 1) {
                this.s = latmGetValue(n0cVar);
            } else {
                do {
                    bit = n0cVar.readBit();
                    this.s = (this.s << 8) + ((long) n0cVar.readBits(8));
                } while (bit);
            }
        }
        if (n0cVar.readBit()) {
            n0cVar.skipBits(8);
        }
    }

    private void resetBufferForSize(int i) {
        this.d.reset(i);
        this.e.reset(this.d.getData());
    }

    @Override // defpackage.wp4
    public void consume(o0c o0cVar) throws b1c {
        r80.checkStateNotNull(this.f);
        while (o0cVar.bytesLeft() > 0) {
            int i = this.i;
            if (i != 0) {
                if (i == 1) {
                    int unsignedByte = o0cVar.readUnsignedByte();
                    if ((unsignedByte & 224) == 224) {
                        this.l = unsignedByte;
                        this.i = 2;
                    } else if (unsignedByte != 86) {
                        this.i = 0;
                    }
                } else if (i == 2) {
                    int unsignedByte2 = ((this.l & (-225)) << 8) | o0cVar.readUnsignedByte();
                    this.k = unsignedByte2;
                    if (unsignedByte2 > this.d.getData().length) {
                        resetBufferForSize(this.k);
                    }
                    this.j = 0;
                    this.i = 3;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(o0cVar.bytesLeft(), this.k - this.j);
                    o0cVar.readBytes(this.e.a, this.j, iMin);
                    int i2 = this.j + iMin;
                    this.j = i2;
                    if (i2 == this.k) {
                        this.e.setPosition(0);
                        parseAudioMuxElement(this.e);
                        this.i = 0;
                    }
                }
            } else if (o0cVar.readUnsignedByte() == 86) {
                this.i = 1;
            }
        }
    }

    @Override // defpackage.wp4
    public void createTracks(r85 r85Var, gtg.e eVar) {
        eVar.generateNewId();
        this.f = r85Var.track(eVar.getTrackId(), 1);
        this.g = eVar.getFormatId();
    }

    @Override // defpackage.wp4
    public void packetFinished(boolean z2) {
    }

    @Override // defpackage.wp4
    public void packetStarted(long j, int i) {
        this.m = j;
    }

    @Override // defpackage.wp4
    public void seek() {
        this.i = 0;
        this.m = ij1.b;
        this.n = false;
    }
}
