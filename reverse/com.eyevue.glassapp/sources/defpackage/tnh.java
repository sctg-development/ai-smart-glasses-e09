package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class tnh extends uif {

    @l1b
    public a r;
    public int s;
    public boolean t;

    @l1b
    public unh.c u;

    @l1b
    public unh.a v;

    public static final class a {
        public final unh.c a;
        public final unh.a b;
        public final byte[] c;
        public final unh.b[] d;
        public final int e;

        public a(unh.c cVar, unh.a aVar, byte[] bArr, unh.b[] bVarArr, int i) {
            this.a = cVar;
            this.b = aVar;
            this.c = bArr;
            this.d = bVarArr;
            this.e = i;
        }
    }

    private static int decodeBlockSize(byte b, a aVar) {
        return !aVar.d[k(b, aVar.e, 1)].a ? aVar.a.g : aVar.a.h;
    }

    @mkh
    public static void j(o0c o0cVar, long j) {
        if (o0cVar.capacity() < o0cVar.limit() + 4) {
            o0cVar.reset(Arrays.copyOf(o0cVar.getData(), o0cVar.limit() + 4));
        } else {
            o0cVar.setLimit(o0cVar.limit() + 4);
        }
        byte[] data = o0cVar.getData();
        data[o0cVar.limit() - 4] = (byte) (j & 255);
        data[o0cVar.limit() - 3] = (byte) ((j >>> 8) & 255);
        data[o0cVar.limit() - 2] = (byte) ((j >>> 16) & 255);
        data[o0cVar.limit() - 1] = (byte) ((j >>> 24) & 255);
    }

    @mkh
    public static int k(byte b, int i, int i2) {
        return (b >> i2) & (255 >>> (8 - i));
    }

    public static boolean verifyBitstreamType(o0c o0cVar) {
        try {
            return unh.verifyVorbisHeaderCapturePattern(1, o0cVar, true);
        } catch (b1c unused) {
            return false;
        }
    }

    @Override // defpackage.uif
    public void d(long j) {
        super.d(j);
        this.t = j != 0;
        unh.c cVar = this.u;
        this.s = cVar != null ? cVar.g : 0;
    }

    @Override // defpackage.uif
    public long e(o0c o0cVar) {
        if ((o0cVar.getData()[0] & 1) == 1) {
            return -1L;
        }
        int iDecodeBlockSize = decodeBlockSize(o0cVar.getData()[0], (a) r80.checkStateNotNull(this.r));
        long j = this.t ? (this.s + iDecodeBlockSize) / 4 : 0;
        j(o0cVar, j);
        this.t = true;
        this.s = iDecodeBlockSize;
        return j;
    }

    @Override // defpackage.uif
    @tu4(expression = {"#3.format"}, result = false)
    public boolean g(o0c o0cVar, long j, uif.b bVar) throws IOException {
        if (this.r != null) {
            r80.checkNotNull(bVar.a);
            return false;
        }
        a aVarL = l(o0cVar);
        this.r = aVarL;
        if (aVarL == null) {
            return true;
        }
        unh.c cVar = aVarL.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar.j);
        arrayList.add(aVarL.c);
        bVar.a = new androidx.media3.common.a.b().setContainerMimeType(hfa.j0).setSampleMimeType(hfa.b0).setAverageBitrate(cVar.e).setPeakBitrate(cVar.d).setChannelCount(cVar.b).setSampleRate(cVar.c).setInitializationData(arrayList).setMetadata(unh.parseVorbisComments(qk7.copyOf(aVarL.b.b))).build();
        return true;
    }

    @Override // defpackage.uif
    public void h(boolean z) {
        super.h(z);
        if (z) {
            this.r = null;
            this.u = null;
            this.v = null;
        }
        this.s = 0;
        this.t = false;
    }

    @l1b
    @mkh
    public a l(o0c o0cVar) throws IOException {
        unh.c cVar = this.u;
        if (cVar == null) {
            this.u = unh.readVorbisIdentificationHeader(o0cVar);
            return null;
        }
        unh.a aVar = this.v;
        if (aVar == null) {
            this.v = unh.readVorbisCommentHeader(o0cVar);
            return null;
        }
        byte[] bArr = new byte[o0cVar.limit()];
        System.arraycopy(o0cVar.getData(), 0, bArr, 0, o0cVar.limit());
        unh.b[] vorbisModes = unh.readVorbisModes(o0cVar, cVar.b);
        return new a(cVar, aVar, bArr, vorbisModes, unh.iLog(vorbisModes.length - 1));
    }
}
