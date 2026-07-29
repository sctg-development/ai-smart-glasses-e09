package defpackage;

import androidx.media3.common.a;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class yka implements wp4 {
    public static final int o = 0;
    public static final int p = 1;
    public static final int q = 2;
    public static final int r = 4;
    public final o0c a;
    public final zka.a b;

    @l1b
    public final String c;
    public final int d;
    public final String e;
    public rgg f;
    public String g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public yka(String str) {
        this(null, 0, str);
    }

    private void findHeader(o0c o0cVar) {
        byte[] data = o0cVar.getData();
        int iLimit = o0cVar.limit();
        for (int position = o0cVar.getPosition(); position < iLimit; position++) {
            byte b = data[position];
            boolean z = (b & 255) == 255;
            boolean z2 = this.k && (b & 224) == 224;
            this.k = z;
            if (z2) {
                o0cVar.setPosition(position + 1);
                this.k = false;
                this.a.getData()[1] = data[position];
                this.i = 2;
                this.h = 1;
                return;
            }
        }
        o0cVar.setPosition(iLimit);
    }

    @wmd({"output"})
    private void readFrameRemainder(o0c o0cVar) {
        int iMin = Math.min(o0cVar.bytesLeft(), this.m - this.i);
        this.f.sampleData(o0cVar, iMin);
        int i = this.i + iMin;
        this.i = i;
        if (i < this.m) {
            return;
        }
        r80.checkState(this.n != ij1.b);
        this.f.sampleMetadata(this.n, 1, this.m, 0, null);
        this.n += this.l;
        this.i = 0;
        this.h = 0;
    }

    @wmd({"output"})
    private void readHeaderRemainder(o0c o0cVar) {
        int iMin = Math.min(o0cVar.bytesLeft(), 4 - this.i);
        o0cVar.readBytes(this.a.getData(), this.i, iMin);
        int i = this.i + iMin;
        this.i = i;
        if (i < 4) {
            return;
        }
        this.a.setPosition(0);
        if (!this.b.setForHeaderData(this.a.readInt())) {
            this.i = 0;
            this.h = 1;
            return;
        }
        zka.a aVar = this.b;
        this.m = aVar.c;
        if (!this.j) {
            this.l = (((long) aVar.g) * 1000000) / ((long) aVar.d);
            this.f.format(new a.b().setId(this.g).setContainerMimeType(this.e).setSampleMimeType(this.b.b).setMaxInputSize(4096).setChannelCount(this.b.e).setSampleRate(this.b.d).setLanguage(this.c).setRoleFlags(this.d).build());
            this.j = true;
        }
        this.a.setPosition(0);
        this.f.sampleData(this.a, 4);
        this.h = 2;
    }

    @Override // defpackage.wp4
    public void consume(o0c o0cVar) {
        r80.checkStateNotNull(this.f);
        while (o0cVar.bytesLeft() > 0) {
            int i = this.h;
            if (i == 0) {
                findHeader(o0cVar);
            } else if (i == 1) {
                readHeaderRemainder(o0cVar);
            } else {
                if (i != 2) {
                    throw new IllegalStateException();
                }
                readFrameRemainder(o0cVar);
            }
        }
    }

    @Override // defpackage.wp4
    public void createTracks(r85 r85Var, gtg.e eVar) {
        eVar.generateNewId();
        this.g = eVar.getFormatId();
        this.f = r85Var.track(eVar.getTrackId(), 1);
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
        this.k = false;
        this.n = ij1.b;
    }

    public yka(@l1b String str, int i, String str2) {
        this.h = 0;
        o0c o0cVar = new o0c(4);
        this.a = o0cVar;
        o0cVar.getData()[0] = -1;
        this.b = new zka.a();
        this.n = ij1.b;
        this.c = str;
        this.d = i;
        this.e = str2;
    }
}
