package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class or5 extends uif {
    public static final byte t = -1;
    public static final int u = 4;

    @l1b
    public qr5 r;

    @l1b
    public a s;

    public static final class a implements zib {
        public qr5 a;
        public qr5.a b;
        public long c = -1;
        public long d = -1;

        public a(qr5 qr5Var, qr5.a aVar) {
            this.a = qr5Var;
            this.b = aVar;
        }

        @Override // defpackage.zib
        public lbe createSeekMap() {
            r80.checkState(this.c != -1);
            return new pr5(this.a, this.c);
        }

        @Override // defpackage.zib
        public long read(q85 q85Var) {
            long j = this.d;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.d = -1L;
            return j2;
        }

        public void setFirstFrameOffset(long j) {
            this.c = j;
        }

        @Override // defpackage.zib
        public void startSeek(long j) {
            long[] jArr = this.b.a;
            this.d = jArr[x8h.binarySearchFloor(jArr, j, true, true)];
        }
    }

    private int getFlacFrameBlockSize(o0c o0cVar) {
        int i = (o0cVar.getData()[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            o0cVar.skipBytes(4);
            o0cVar.readUtf8EncodedLong();
        }
        int frameBlockSizeSamplesFromKey = mr5.readFrameBlockSizeSamplesFromKey(o0cVar, i);
        o0cVar.setPosition(0);
        return frameBlockSizeSamplesFromKey;
    }

    private static boolean isAudioPacket(byte[] bArr) {
        return bArr[0] == -1;
    }

    public static boolean verifyBitstreamType(o0c o0cVar) {
        return o0cVar.bytesLeft() >= 5 && o0cVar.readUnsignedByte() == 127 && o0cVar.readUnsignedInt() == 1179402563;
    }

    @Override // defpackage.uif
    public long e(o0c o0cVar) {
        if (isAudioPacket(o0cVar.getData())) {
            return getFlacFrameBlockSize(o0cVar);
        }
        return -1L;
    }

    @Override // defpackage.uif
    @tu4(expression = {"#3.format"}, result = false)
    public boolean g(o0c o0cVar, long j, uif.b bVar) {
        byte[] data = o0cVar.getData();
        qr5 qr5Var = this.r;
        if (qr5Var == null) {
            qr5 qr5Var2 = new qr5(data, 17);
            this.r = qr5Var2;
            bVar.a = qr5Var2.getFormat(Arrays.copyOfRange(data, 9, o0cVar.limit()), null).buildUpon().setContainerMimeType(hfa.j0).build();
            return true;
        }
        if ((data[0] & 127) == 3) {
            qr5.a seekTableMetadataBlock = nr5.readSeekTableMetadataBlock(o0cVar);
            qr5 qr5VarCopyWithSeekTable = qr5Var.copyWithSeekTable(seekTableMetadataBlock);
            this.r = qr5VarCopyWithSeekTable;
            this.s = new a(qr5VarCopyWithSeekTable, seekTableMetadataBlock);
            return true;
        }
        if (!isAudioPacket(data)) {
            return true;
        }
        a aVar = this.s;
        if (aVar != null) {
            aVar.setFirstFrameOffset(j);
            bVar.b = this.s;
        }
        r80.checkNotNull(bVar.a);
        return false;
    }

    @Override // defpackage.uif
    public void h(boolean z) {
        super.h(z);
        if (z) {
            this.r = null;
            this.s = null;
        }
    }
}
