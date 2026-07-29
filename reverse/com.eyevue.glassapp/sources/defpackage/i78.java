package defpackage;

import androidx.media3.common.a;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class i78 implements p85 {
    public static final int n = 0;
    public static final int o = 1;
    public static final int p = 2;
    public static final int q = 4;
    public static final int r = 5;
    public static final int s = 6;
    public static final int t = 65496;
    public static final int u = 65498;
    public static final int v = 65504;
    public static final int w = 65505;
    public static final String x = "http://ns.adobe.com/xap/1.0/";
    public r85 e;
    public int f;
    public int g;
    public int h;

    @l1b
    public sja j;
    public q85 k;
    public oef l;

    @l1b
    public tka m;
    public final o0c d = new o0c(2);
    public long i = -1;

    private void advancePeekPositionToNextSegment(q85 q85Var) throws IOException {
        this.d.reset(2);
        q85Var.peekFully(this.d.getData(), 0, 2);
        q85Var.advancePeekPosition(this.d.readUnsignedShort() - 2);
    }

    private void endReading() {
        ((r85) r80.checkNotNull(this.e)).endTracks();
        this.e.seekMap(new lbe.b(ij1.b));
        this.f = 6;
    }

    @l1b
    private static sja getMotionPhotoMetadata(String str, long j) throws IOException {
        rja rjaVar;
        if (j == -1 || (rjaVar = e0i.parse(str)) == null) {
            return null;
        }
        return rjaVar.getMotionPhotoMetadata(j);
    }

    private void outputImageTrack(sja sjaVar) {
        ((r85) r80.checkNotNull(this.e)).track(1024, 4).format(new a.b().setContainerMimeType(hfa.V0).setMetadata(new ada(sjaVar)).build());
    }

    private int peekMarker(q85 q85Var) throws IOException {
        this.d.reset(2);
        q85Var.peekFully(this.d.getData(), 0, 2);
        return this.d.readUnsignedShort();
    }

    private void readMarker(q85 q85Var) throws IOException {
        this.d.reset(2);
        q85Var.readFully(this.d.getData(), 0, 2);
        int unsignedShort = this.d.readUnsignedShort();
        this.g = unsignedShort;
        if (unsignedShort == 65498) {
            if (this.i != -1) {
                this.f = 4;
                return;
            } else {
                endReading();
                return;
            }
        }
        if ((unsignedShort < 65488 || unsignedShort > 65497) && unsignedShort != 65281) {
            this.f = 1;
        }
    }

    private void readSegment(q85 q85Var) throws IOException {
        String nullTerminatedString;
        if (this.g == 65505) {
            o0c o0cVar = new o0c(this.h);
            q85Var.readFully(o0cVar.getData(), 0, this.h);
            if (this.j == null && x.equals(o0cVar.readNullTerminatedString()) && (nullTerminatedString = o0cVar.readNullTerminatedString()) != null) {
                sja motionPhotoMetadata = getMotionPhotoMetadata(nullTerminatedString, q85Var.getLength());
                this.j = motionPhotoMetadata;
                if (motionPhotoMetadata != null) {
                    this.i = motionPhotoMetadata.d;
                }
            }
        } else {
            q85Var.skipFully(this.h);
        }
        this.f = 0;
    }

    private void readSegmentLength(q85 q85Var) throws IOException {
        this.d.reset(2);
        q85Var.readFully(this.d.getData(), 0, 2);
        this.h = this.d.readUnsignedShort() - 2;
        this.f = 2;
    }

    private void sniffMotionPhotoVideo(q85 q85Var) throws IOException {
        if (!q85Var.peekFully(this.d.getData(), 0, 1, true)) {
            endReading();
            return;
        }
        q85Var.resetPeekPosition();
        if (this.m == null) {
            this.m = new tka(xpf.a.a, 8);
        }
        oef oefVar = new oef(q85Var, this.i);
        this.l = oefVar;
        if (!this.m.sniff(oefVar)) {
            endReading();
        } else {
            this.m.init(new pef(this.i, (r85) r80.checkNotNull(this.e)));
            startReadingMotionPhoto();
        }
    }

    private void startReadingMotionPhoto() {
        outputImageTrack((sja) r80.checkNotNull(this.j));
        this.f = 5;
    }

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        this.e = r85Var;
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        int i = this.f;
        if (i == 0) {
            readMarker(q85Var);
            return 0;
        }
        if (i == 1) {
            readSegmentLength(q85Var);
            return 0;
        }
        if (i == 2) {
            readSegment(q85Var);
            return 0;
        }
        if (i == 4) {
            long position = q85Var.getPosition();
            long j = this.i;
            if (position != j) {
                jncVar.a = j;
                return 1;
            }
            sniffMotionPhotoVideo(q85Var);
            return 0;
        }
        if (i != 5) {
            if (i == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.l == null || q85Var != this.k) {
            this.k = q85Var;
            this.l = new oef(q85Var, this.i);
        }
        int i2 = ((tka) r80.checkNotNull(this.m)).read(this.l, jncVar);
        if (i2 == 1) {
            jncVar.a += this.i;
        }
        return i2;
    }

    @Override // defpackage.p85
    public void release() {
        tka tkaVar = this.m;
        if (tkaVar != null) {
            tkaVar.release();
        }
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        if (j == 0) {
            this.f = 0;
            this.m = null;
        } else if (this.f == 5) {
            ((tka) r80.checkNotNull(this.m)).seek(j, j2);
        }
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        if (peekMarker(q85Var) != 65496) {
            return false;
        }
        int iPeekMarker = peekMarker(q85Var);
        this.g = iPeekMarker;
        if (iPeekMarker == 65504) {
            advancePeekPositionToNextSegment(q85Var);
            this.g = peekMarker(q85Var);
        }
        return this.g == 65505;
    }
}
