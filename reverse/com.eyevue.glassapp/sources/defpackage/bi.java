package defpackage;

import androidx.media3.common.a;
import java.util.Arrays;
import java.util.Collections;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class bi implements wp4 {
    public static final int A = 2;
    public static final int B = 3;
    public static final int C = 4;
    public static final int D = 5;
    public static final int E = 2;
    public static final int F = 8;
    public static final int G = 256;
    public static final int H = 512;
    public static final int I = 768;
    public static final int J = 1024;
    public static final int K = 10;
    public static final int L = 6;
    public static final byte[] M = {BuiltinOptions.RangeOptions, BuiltinOptions.FillOptions, 51};
    public static final int N = -1;
    public static final String x = "AdtsReader";
    public static final int y = 0;
    public static final int z = 1;
    public final boolean a;
    public final n0c b;
    public final o0c c;

    @l1b
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public rgg h;
    public rgg i;
    public int j;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public long s;
    public int t;
    public long u;
    public rgg v;
    public long w;

    public bi(boolean z2, String str) {
        this(z2, null, 0, str);
    }

    @su4({"output", "currentOutput", "id3Output"})
    private void assertTracksCreated() {
        r80.checkNotNull(this.h);
        x8h.castNonNull(this.v);
        x8h.castNonNull(this.i);
    }

    private void checkAdtsHeader(o0c o0cVar) {
        if (o0cVar.bytesLeft() == 0) {
            return;
        }
        this.b.a[0] = o0cVar.getData()[o0cVar.getPosition()];
        this.b.setPosition(2);
        int bits = this.b.readBits(4);
        int i = this.p;
        if (i != -1 && bits != i) {
            resetSync();
            return;
        }
        if (!this.n) {
            this.n = true;
            this.o = this.q;
            this.p = bits;
        }
        setReadingAdtsHeaderState();
    }

    private boolean checkSyncPositionValid(o0c o0cVar, int i) {
        o0cVar.setPosition(i + 1);
        if (!tryRead(o0cVar, this.b.a, 1)) {
            return false;
        }
        this.b.setPosition(4);
        int bits = this.b.readBits(1);
        int i2 = this.o;
        if (i2 != -1 && bits != i2) {
            return false;
        }
        if (this.p != -1) {
            if (!tryRead(o0cVar, this.b.a, 1)) {
                return true;
            }
            this.b.setPosition(2);
            if (this.b.readBits(4) != this.p) {
                return false;
            }
            o0cVar.setPosition(i + 2);
        }
        if (!tryRead(o0cVar, this.b.a, 4)) {
            return true;
        }
        this.b.setPosition(14);
        int bits2 = this.b.readBits(13);
        if (bits2 < 7) {
            return false;
        }
        byte[] data = o0cVar.getData();
        int iLimit = o0cVar.limit();
        int i3 = i + bits2;
        if (i3 >= iLimit) {
            return true;
        }
        byte b = data[i3];
        if (b == -1) {
            int i4 = i3 + 1;
            if (i4 == iLimit) {
                return true;
            }
            return isAdtsSyncBytes((byte) -1, data[i4]) && ((data[i4] & 8) >> 3) == bits;
        }
        if (b != 73) {
            return false;
        }
        int i5 = i3 + 1;
        if (i5 == iLimit) {
            return true;
        }
        if (data[i5] != 68) {
            return false;
        }
        int i6 = i3 + 2;
        return i6 == iLimit || data[i6] == 51;
    }

    private boolean continueRead(o0c o0cVar, byte[] bArr, int i) {
        int iMin = Math.min(o0cVar.bytesLeft(), i - this.k);
        o0cVar.readBytes(bArr, this.k, iMin);
        int i2 = this.k + iMin;
        this.k = i2;
        return i2 == i;
    }

    private void findNextSample(o0c o0cVar) {
        byte[] data = o0cVar.getData();
        int position = o0cVar.getPosition();
        int iLimit = o0cVar.limit();
        while (position < iLimit) {
            int i = position + 1;
            byte b = data[position];
            int i2 = b & 255;
            if (this.l == 512 && isAdtsSyncBytes((byte) -1, (byte) i2) && (this.n || checkSyncPositionValid(o0cVar, position - 1))) {
                this.q = (b & 8) >> 3;
                this.m = (b & 1) == 0;
                if (this.n) {
                    setReadingAdtsHeaderState();
                } else {
                    setCheckingAdtsHeaderState();
                }
                o0cVar.setPosition(i);
                return;
            }
            int i3 = this.l;
            int i4 = i2 | i3;
            if (i4 == 329) {
                this.l = 768;
            } else if (i4 == 511) {
                this.l = 512;
            } else if (i4 == 836) {
                this.l = 1024;
            } else if (i4 == 1075) {
                setReadingId3HeaderState();
                o0cVar.setPosition(i);
                return;
            } else if (i3 != 256) {
                this.l = 256;
            }
            position = i;
        }
        o0cVar.setPosition(position);
    }

    private boolean isAdtsSyncBytes(byte b, byte b2) {
        return isAdtsSyncWord(((b & 255) << 8) | (b2 & 255));
    }

    public static boolean isAdtsSyncWord(int i) {
        return (i & 65526) == 65520;
    }

    @wmd({"output"})
    private void parseAdtsHeader() throws b1c {
        this.b.setPosition(0);
        if (this.r) {
            this.b.skipBits(10);
        } else {
            int i = 2;
            int bits = this.b.readBits(2) + 1;
            if (bits != 2) {
                q49.w(x, "Detected audio object type: " + bits + ", but assuming AAC LC.");
            } else {
                i = bits;
            }
            this.b.skipBits(5);
            byte[] bArrBuildAudioSpecificConfig = j.buildAudioSpecificConfig(i, this.p, this.b.readBits(3));
            j.c audioSpecificConfig = j.parseAudioSpecificConfig(bArrBuildAudioSpecificConfig);
            a aVarBuild = new a.b().setId(this.g).setContainerMimeType(this.f).setSampleMimeType(hfa.H).setCodecs(audioSpecificConfig.c).setChannelCount(audioSpecificConfig.b).setSampleRate(audioSpecificConfig.a).setInitializationData(Collections.singletonList(bArrBuildAudioSpecificConfig)).setLanguage(this.d).setRoleFlags(this.e).build();
            this.s = 1024000000 / ((long) aVarBuild.H);
            this.h.format(aVarBuild);
            this.r = true;
        }
        this.b.skipBits(4);
        int bits2 = this.b.readBits(13);
        int i2 = bits2 - 7;
        if (this.m) {
            i2 = bits2 - 9;
        }
        setReadingSampleState(this.h, this.s, 0, i2);
    }

    @wmd({"id3Output"})
    private void parseId3Header() {
        this.i.sampleData(this.c, 10);
        this.c.setPosition(6);
        setReadingSampleState(this.i, 0L, 10, this.c.readSynchSafeInt() + 10);
    }

    @wmd({"currentOutput"})
    private void readSample(o0c o0cVar) {
        int iMin = Math.min(o0cVar.bytesLeft(), this.t - this.k);
        this.v.sampleData(o0cVar, iMin);
        int i = this.k + iMin;
        this.k = i;
        if (i == this.t) {
            r80.checkState(this.u != ij1.b);
            this.v.sampleMetadata(this.u, 1, this.t, 0, null);
            this.u += this.w;
            setFindingSampleState();
        }
    }

    private void resetSync() {
        this.n = false;
        setFindingSampleState();
    }

    private void setCheckingAdtsHeaderState() {
        this.j = 1;
        this.k = 0;
    }

    private void setFindingSampleState() {
        this.j = 0;
        this.k = 0;
        this.l = 256;
    }

    private void setReadingAdtsHeaderState() {
        this.j = 3;
        this.k = 0;
    }

    private void setReadingId3HeaderState() {
        this.j = 2;
        this.k = M.length;
        this.t = 0;
        this.c.setPosition(0);
    }

    private void setReadingSampleState(rgg rggVar, long j, int i, int i2) {
        this.j = 4;
        this.k = i;
        this.v = rggVar;
        this.w = j;
        this.t = i2;
    }

    private boolean tryRead(o0c o0cVar, byte[] bArr, int i) {
        if (o0cVar.bytesLeft() < i) {
            return false;
        }
        o0cVar.readBytes(bArr, 0, i);
        return true;
    }

    @Override // defpackage.wp4
    public void consume(o0c o0cVar) throws b1c {
        assertTracksCreated();
        while (o0cVar.bytesLeft() > 0) {
            int i = this.j;
            if (i == 0) {
                findNextSample(o0cVar);
            } else if (i == 1) {
                checkAdtsHeader(o0cVar);
            } else if (i != 2) {
                if (i == 3) {
                    if (continueRead(o0cVar, this.b.a, this.m ? 7 : 5)) {
                        parseAdtsHeader();
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException();
                    }
                    readSample(o0cVar);
                }
            } else if (continueRead(o0cVar, this.c.getData(), 10)) {
                parseId3Header();
            }
        }
    }

    @Override // defpackage.wp4
    public void createTracks(r85 r85Var, gtg.e eVar) {
        eVar.generateNewId();
        this.g = eVar.getFormatId();
        rgg rggVarTrack = r85Var.track(eVar.getTrackId(), 1);
        this.h = rggVarTrack;
        this.v = rggVarTrack;
        if (!this.a) {
            this.i = new b74();
            return;
        }
        eVar.generateNewId();
        rgg rggVarTrack2 = r85Var.track(eVar.getTrackId(), 5);
        this.i = rggVarTrack2;
        rggVarTrack2.format(new a.b().setId(eVar.getFormatId()).setContainerMimeType(this.f).setSampleMimeType(hfa.y0).build());
    }

    public long getSampleDurationUs() {
        return this.s;
    }

    @Override // defpackage.wp4
    public void packetFinished(boolean z2) {
    }

    @Override // defpackage.wp4
    public void packetStarted(long j, int i) {
        this.u = j;
    }

    @Override // defpackage.wp4
    public void seek() {
        this.u = ij1.b;
        resetSync();
    }

    public bi(boolean z2, @l1b String str, int i, String str2) {
        this.b = new n0c(new byte[7]);
        this.c = new o0c(Arrays.copyOf(M, 10));
        this.o = -1;
        this.p = -1;
        this.s = ij1.b;
        this.u = ij1.b;
        this.a = z2;
        this.d = str;
        this.e = i;
        this.f = str2;
        setFindingSampleState();
    }
}
