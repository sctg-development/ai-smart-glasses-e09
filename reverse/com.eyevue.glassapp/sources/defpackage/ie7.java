package defpackage;

import androidx.media3.common.a;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ie7 implements wp4 {
    public static final String h = "Id3Reader";
    public final String a;
    public rgg c;
    public boolean d;
    public int f;
    public int g;
    public final o0c b = new o0c(10);
    public long e = ij1.b;

    public ie7(String str) {
        this.a = str;
    }

    @Override // defpackage.wp4
    public void consume(o0c o0cVar) {
        r80.checkStateNotNull(this.c);
        if (this.d) {
            int iBytesLeft = o0cVar.bytesLeft();
            int i = this.g;
            if (i < 10) {
                int iMin = Math.min(iBytesLeft, 10 - i);
                System.arraycopy(o0cVar.getData(), o0cVar.getPosition(), this.b.getData(), this.g, iMin);
                if (this.g + iMin == 10) {
                    this.b.setPosition(0);
                    if (73 != this.b.readUnsignedByte() || 68 != this.b.readUnsignedByte() || 51 != this.b.readUnsignedByte()) {
                        q49.w(h, "Discarding invalid ID3 tag");
                        this.d = false;
                        return;
                    } else {
                        this.b.skipBytes(3);
                        this.f = this.b.readSynchSafeInt() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iBytesLeft, this.f - this.g);
            this.c.sampleData(o0cVar, iMin2);
            this.g += iMin2;
        }
    }

    @Override // defpackage.wp4
    public void createTracks(r85 r85Var, gtg.e eVar) {
        eVar.generateNewId();
        rgg rggVarTrack = r85Var.track(eVar.getTrackId(), 5);
        this.c = rggVarTrack;
        rggVarTrack.format(new a.b().setId(eVar.getFormatId()).setContainerMimeType(this.a).setSampleMimeType(hfa.y0).build());
    }

    @Override // defpackage.wp4
    public void packetFinished(boolean z) {
        int i;
        r80.checkStateNotNull(this.c);
        if (this.d && (i = this.f) != 0 && this.g == i) {
            r80.checkState(this.e != ij1.b);
            this.c.sampleMetadata(this.e, 1, this.f, 0, null);
            this.d = false;
        }
    }

    @Override // defpackage.wp4
    public void packetStarted(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.d = true;
        this.e = j;
        this.f = 0;
        this.g = 0;
    }

    @Override // defpackage.wp4
    public void seek() {
        this.d = false;
        this.e = ij1.b;
    }
}
