package defpackage;

import androidx.media3.common.a;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class sl4 implements wp4 {
    public final List<gtg.a> a;
    public final String b;
    public final rgg[] c;
    public boolean d;
    public int e;
    public int f;
    public long g = ij1.b;

    public sl4(List<gtg.a> list, String str) {
        this.a = list;
        this.b = str;
        this.c = new rgg[list.size()];
    }

    private boolean checkNextByte(o0c o0cVar, int i) {
        if (o0cVar.bytesLeft() == 0) {
            return false;
        }
        if (o0cVar.readUnsignedByte() != i) {
            this.d = false;
        }
        this.e--;
        return this.d;
    }

    @Override // defpackage.wp4
    public void consume(o0c o0cVar) {
        if (this.d) {
            if (this.e != 2 || checkNextByte(o0cVar, 32)) {
                if (this.e != 1 || checkNextByte(o0cVar, 0)) {
                    int position = o0cVar.getPosition();
                    int iBytesLeft = o0cVar.bytesLeft();
                    for (rgg rggVar : this.c) {
                        o0cVar.setPosition(position);
                        rggVar.sampleData(o0cVar, iBytesLeft);
                    }
                    this.f += iBytesLeft;
                }
            }
        }
    }

    @Override // defpackage.wp4
    public void createTracks(r85 r85Var, gtg.e eVar) {
        for (int i = 0; i < this.c.length; i++) {
            gtg.a aVar = this.a.get(i);
            eVar.generateNewId();
            rgg rggVarTrack = r85Var.track(eVar.getTrackId(), 3);
            rggVarTrack.format(new a.b().setId(eVar.getFormatId()).setContainerMimeType(this.b).setSampleMimeType(hfa.O0).setInitializationData(Collections.singletonList(aVar.c)).setLanguage(aVar.a).build());
            this.c[i] = rggVarTrack;
        }
    }

    @Override // defpackage.wp4
    public void packetFinished(boolean z) {
        if (this.d) {
            r80.checkState(this.g != ij1.b);
            for (rgg rggVar : this.c) {
                rggVar.sampleMetadata(this.g, 1, this.f, 0, null);
            }
            this.d = false;
        }
    }

    @Override // defpackage.wp4
    public void packetStarted(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.d = true;
        this.g = j;
        this.f = 0;
        this.e = 2;
    }

    @Override // defpackage.wp4
    public void seek() {
        this.d = false;
        this.g = ij1.b;
    }
}
