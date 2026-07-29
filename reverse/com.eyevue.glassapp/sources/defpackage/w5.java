package defpackage;

import androidx.media3.common.a;
import java.util.Objects;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class w5 implements wp4 {
    public static final int o = 0;
    public static final int p = 1;
    public static final int q = 2;
    public static final int r = 128;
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
    public long k;
    public a l;
    public int m;
    public long n;

    public w5(String str) {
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
        x5.b ac3SyncframeInfo = x5.parseAc3SyncframeInfo(this.a);
        a aVar = this.l;
        if (aVar == null || ac3SyncframeInfo.d != aVar.G || ac3SyncframeInfo.c != aVar.H || !Objects.equals(ac3SyncframeInfo.a, aVar.o)) {
            a.b peakBitrate = new a.b().setId(this.f).setContainerMimeType(this.e).setSampleMimeType(ac3SyncframeInfo.a).setChannelCount(ac3SyncframeInfo.d).setSampleRate(ac3SyncframeInfo.c).setLanguage(this.c).setRoleFlags(this.d).setPeakBitrate(ac3SyncframeInfo.g);
            if (hfa.S.equals(ac3SyncframeInfo.a)) {
                peakBitrate.setAverageBitrate(ac3SyncframeInfo.g);
            }
            a aVarBuild = peakBitrate.build();
            this.l = aVarBuild;
            this.g.format(aVarBuild);
        }
        this.m = ac3SyncframeInfo.e;
        this.k = (((long) ac3SyncframeInfo.f) * 1000000) / ((long) this.l.H);
    }

    private boolean skipToNextSync(o0c o0cVar) {
        while (true) {
            if (o0cVar.bytesLeft() <= 0) {
                return false;
            }
            if (this.j) {
                int unsignedByte = o0cVar.readUnsignedByte();
                if (unsignedByte == 119) {
                    this.j = false;
                    return true;
                }
                this.j = unsignedByte == 11;
            } else {
                this.j = o0cVar.readUnsignedByte() == 11;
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
                        int iMin = Math.min(o0cVar.bytesLeft(), this.m - this.i);
                        this.g.sampleData(o0cVar, iMin);
                        int i2 = this.i + iMin;
                        this.i = i2;
                        if (i2 == this.m) {
                            r80.checkState(this.n != ij1.b);
                            this.g.sampleMetadata(this.n, 1, this.m, 0, null);
                            this.n += this.k;
                            this.h = 0;
                        }
                    }
                } else if (continueRead(o0cVar, this.b.getData(), 128)) {
                    parseHeader();
                    this.b.setPosition(0);
                    this.g.sampleData(this.b, 128);
                    this.h = 2;
                }
            } else if (skipToNextSync(o0cVar)) {
                this.h = 1;
                this.b.getData()[0] = 11;
                this.b.getData()[1] = BuiltinOptions.UnsortedSegmentMaxOptions;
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
        this.n = j;
    }

    @Override // defpackage.wp4
    public void seek() {
        this.h = 0;
        this.i = 0;
        this.j = false;
        this.n = ij1.b;
    }

    public w5(@l1b String str, int i, String str2) {
        n0c n0cVar = new n0c(new byte[128]);
        this.a = n0cVar;
        this.b = new o0c(n0cVar.a);
        this.h = 0;
        this.n = ij1.b;
        this.c = str;
        this.d = i;
        this.e = str2;
    }
}
