package defpackage;

import androidx.media3.common.a;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class rk4 implements wp4 {
    public static final int A = 5408;
    public static final int r = 0;
    public static final int s = 1;
    public static final int t = 2;
    public static final int u = 3;
    public static final int v = 4;
    public static final int w = 5;
    public static final int x = 6;
    public static final int y = 18;
    public static final int z = 4096;
    public final o0c a;

    @l1b
    public final String c;
    public final int d;
    public final String e;
    public String f;
    public rgg g;
    public int i;
    public int j;
    public long k;
    public a l;
    public int m;
    public int n;
    public int h = 0;
    public long q = ij1.b;
    public final AtomicInteger b = new AtomicInteger();
    public int o = -1;
    public int p = -1;

    public rk4(@l1b String str, int i, int i2, String str2) {
        this.a = new o0c(new byte[i2]);
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    private boolean continueRead(o0c o0cVar, byte[] bArr, int i) {
        int iMin = Math.min(o0cVar.bytesLeft(), i - this.i);
        o0cVar.readBytes(bArr, this.i, iMin);
        int i2 = this.i + iMin;
        this.i = i2;
        return i2 == i;
    }

    @wmd({"output"})
    private void parseCoreHeader() {
        byte[] data = this.a.getData();
        if (this.l == null) {
            a dtsFormat = sk4.parseDtsFormat(data, this.f, this.c, this.d, this.e, null);
            this.l = dtsFormat;
            this.g.format(dtsFormat);
        }
        this.m = sk4.getDtsFrameSize(data);
        this.k = y08.checkedCast(x8h.sampleCountToDurationUs(sk4.parseDtsAudioSampleCount(data), this.l.H));
    }

    @wmd({"output"})
    private void parseExtensionSubstreamHeader() throws b1c {
        sk4.c dtsHdHeader = sk4.parseDtsHdHeader(this.a.getData());
        updateFormatWithDtsHeaderInfo(dtsHdHeader);
        this.m = dtsHdHeader.d;
        long j = dtsHdHeader.e;
        if (j == ij1.b) {
            j = 0;
        }
        this.k = j;
    }

    @wmd({"output"})
    private void parseUhdHeader() throws b1c {
        sk4.c dtsUhdHeader = sk4.parseDtsUhdHeader(this.a.getData(), this.b);
        if (this.n == 3) {
            updateFormatWithDtsHeaderInfo(dtsUhdHeader);
        }
        this.m = dtsUhdHeader.d;
        long j = dtsUhdHeader.e;
        if (j == ij1.b) {
            j = 0;
        }
        this.k = j;
    }

    private boolean skipToNextSyncWord(o0c o0cVar) {
        while (o0cVar.bytesLeft() > 0) {
            int i = this.j << 8;
            this.j = i;
            int unsignedByte = i | o0cVar.readUnsignedByte();
            this.j = unsignedByte;
            int frameType = sk4.getFrameType(unsignedByte);
            this.n = frameType;
            if (frameType != 0) {
                byte[] data = this.a.getData();
                int i2 = this.j;
                data[0] = (byte) ((i2 >> 24) & 255);
                data[1] = (byte) ((i2 >> 16) & 255);
                data[2] = (byte) ((i2 >> 8) & 255);
                data[3] = (byte) (i2 & 255);
                this.i = 4;
                this.j = 0;
                return true;
            }
        }
        return false;
    }

    @wmd({"output"})
    private void updateFormatWithDtsHeaderInfo(sk4.c cVar) {
        int i;
        int i2 = cVar.b;
        if (i2 == -2147483647 || (i = cVar.c) == -1) {
            return;
        }
        a aVar = this.l;
        if (aVar != null && i == aVar.G && i2 == aVar.H && Objects.equals(cVar.a, aVar.o)) {
            return;
        }
        a aVar2 = this.l;
        a aVarBuild = (aVar2 == null ? new a.b() : aVar2.buildUpon()).setId(this.f).setContainerMimeType(this.e).setSampleMimeType(cVar.a).setChannelCount(cVar.c).setSampleRate(cVar.b).setLanguage(this.c).setRoleFlags(this.d).build();
        this.l = aVarBuild;
        this.g.format(aVarBuild);
    }

    @Override // defpackage.wp4
    public void consume(o0c o0cVar) throws b1c {
        r80.checkStateNotNull(this.g);
        while (o0cVar.bytesLeft() > 0) {
            switch (this.h) {
                case 0:
                    if (skipToNextSyncWord(o0cVar)) {
                        int i = this.n;
                        if (i == 3 || i == 4) {
                            this.h = 4;
                        } else if (i != 1) {
                            this.h = 2;
                        } else {
                            this.h = 1;
                        }
                    }
                    break;
                case 1:
                    if (continueRead(o0cVar, this.a.getData(), 18)) {
                        parseCoreHeader();
                        this.a.setPosition(0);
                        this.g.sampleData(this.a, 18);
                        this.h = 6;
                    }
                    break;
                case 2:
                    if (continueRead(o0cVar, this.a.getData(), 7)) {
                        this.o = sk4.parseDtsHdHeaderSize(this.a.getData());
                        this.h = 3;
                    }
                    break;
                case 3:
                    if (continueRead(o0cVar, this.a.getData(), this.o)) {
                        parseExtensionSubstreamHeader();
                        this.a.setPosition(0);
                        this.g.sampleData(this.a, this.o);
                        this.h = 6;
                    }
                    break;
                case 4:
                    if (continueRead(o0cVar, this.a.getData(), 6)) {
                        int dtsUhdHeaderSize = sk4.parseDtsUhdHeaderSize(this.a.getData());
                        this.p = dtsUhdHeaderSize;
                        int i2 = this.i;
                        if (i2 > dtsUhdHeaderSize) {
                            int i3 = i2 - dtsUhdHeaderSize;
                            this.i = i2 - i3;
                            o0cVar.setPosition(o0cVar.getPosition() - i3);
                        }
                        this.h = 5;
                    }
                    break;
                case 5:
                    if (continueRead(o0cVar, this.a.getData(), this.p)) {
                        parseUhdHeader();
                        this.a.setPosition(0);
                        this.g.sampleData(this.a, this.p);
                        this.h = 6;
                    }
                    break;
                case 6:
                    int iMin = Math.min(o0cVar.bytesLeft(), this.m - this.i);
                    this.g.sampleData(o0cVar, iMin);
                    int i4 = this.i + iMin;
                    this.i = i4;
                    if (i4 == this.m) {
                        r80.checkState(this.q != ij1.b);
                        this.g.sampleMetadata(this.q, this.n == 4 ? 0 : 1, this.m, 0, null);
                        this.q += this.k;
                        this.h = 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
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
        this.q = j;
    }

    @Override // defpackage.wp4
    public void seek() {
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.q = ij1.b;
        this.b.set(0);
    }
}
