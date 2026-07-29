package defpackage;

import androidx.media3.common.a;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class a6 implements wp4 {
    public static final int p = 0;
    public static final int q = 1;
    public static final int r = 2;
    public final n0c a;
    public final o0c b;

    @l1b
    public final String c;
    public final int d;
    public final String e;
    public String f;
    public rgg g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public a m;
    public int n;
    public long o;

    public a6(String str) {
        this(null, 0, str);
    }

    private boolean continueRead(o0c o0cVar, byte[] bArr, int i) {
        int iMin = Math.min(o0cVar.bytesLeft(), i - this.i);
        o0cVar.readBytes(bArr, this.i, iMin);
        int i2 = this.i + iMin;
        this.i = i2;
        return i2 == i;
    }

    @wmd({"output"})
    private void parseHeader() {
        this.a.setPosition(0);
        b6.c ac4SyncframeInfo = b6.parseAc4SyncframeInfo(this.a);
        a aVar = this.m;
        if (aVar == null || ac4SyncframeInfo.c != aVar.G || ac4SyncframeInfo.b != aVar.H || !hfa.V.equals(aVar.o)) {
            a aVarBuild = new a.b().setId(this.f).setContainerMimeType(this.e).setSampleMimeType(hfa.V).setChannelCount(ac4SyncframeInfo.c).setSampleRate(ac4SyncframeInfo.b).setLanguage(this.c).setRoleFlags(this.d).build();
            this.m = aVarBuild;
            this.g.format(aVarBuild);
        }
        this.n = ac4SyncframeInfo.d;
        this.l = (((long) ac4SyncframeInfo.e) * 1000000) / ((long) this.m.H);
    }

    private boolean skipToNextSync(o0c o0cVar) {
        while (true) {
            if (o0cVar.bytesLeft() <= 0) {
                return false;
            }
            if (this.j) {
                int unsignedByte = o0cVar.readUnsignedByte();
                this.j = unsignedByte == 172;
                if (unsignedByte == 64 || unsignedByte == 65) {
                    this.k = unsignedByte == 65;
                    return true;
                }
            } else {
                this.j = o0cVar.readUnsignedByte() == 172;
            }
        }
    }

    @Override // defpackage.wp4
    public void consume(o0c o0cVar) {
        r80.checkStateNotNull(this.g);
        while (o0cVar.bytesLeft() > 0) {
            int i = this.h;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int iMin = Math.min(o0cVar.bytesLeft(), this.n - this.i);
                        this.g.sampleData(o0cVar, iMin);
                        int i2 = this.i + iMin;
                        this.i = i2;
                        if (i2 == this.n) {
                            r80.checkState(this.o != ij1.b);
                            this.g.sampleMetadata(this.o, 1, this.n, 0, null);
                            this.o += this.l;
                            this.h = 0;
                        }
                    }
                } else if (continueRead(o0cVar, this.b.getData(), 16)) {
                    parseHeader();
                    this.b.setPosition(0);
                    this.g.sampleData(this.b, 16);
                    this.h = 2;
                }
            } else if (skipToNextSync(o0cVar)) {
                this.h = 1;
                this.b.getData()[0] = -84;
                this.b.getData()[1] = (byte) (this.k ? 65 : 64);
                this.i = 2;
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
    public void packetFinished(boolean z) {
    }

    @Override // defpackage.wp4
    public void packetStarted(long j, int i) {
        this.o = j;
    }

    @Override // defpackage.wp4
    public void seek() {
        this.h = 0;
        this.i = 0;
        this.j = false;
        this.k = false;
        this.o = ij1.b;
    }

    public a6(@l1b String str, int i, String str2) {
        n0c n0cVar = new n0c(new byte[16]);
        this.a = n0cVar;
        this.b = new o0c(n0cVar.a);
        this.h = 0;
        this.i = 0;
        this.j = false;
        this.k = false;
        this.o = ij1.b;
        this.c = str;
        this.d = i;
        this.e = str2;
    }
}
