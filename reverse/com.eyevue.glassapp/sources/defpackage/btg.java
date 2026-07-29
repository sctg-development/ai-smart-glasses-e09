package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class btg extends f01 {
    public static final long f = 100000;
    public static final int g = 940;

    public static final class a implements f01.f {
        public final tcg a;
        public final o0c b = new o0c();
        public final int c;
        public final int d;

        public a(int i, tcg tcgVar, int i2) {
            this.c = i;
            this.a = tcgVar;
            this.d = i2;
        }

        private f01.e searchForPcrValueInBuffer(o0c o0cVar, long j, long j2) {
            int iFindSyncBytePosition;
            int iFindSyncBytePosition2;
            int iLimit = o0cVar.limit();
            long j3 = -1;
            long j4 = -1;
            long j5 = -9223372036854775807L;
            while (o0cVar.bytesLeft() >= 188 && (iFindSyncBytePosition2 = (iFindSyncBytePosition = htg.findSyncBytePosition(o0cVar.getData(), o0cVar.getPosition(), iLimit)) + ftg.D) <= iLimit) {
                long pcrFromPacket = htg.readPcrFromPacket(o0cVar, iFindSyncBytePosition, this.c);
                if (pcrFromPacket != ij1.b) {
                    long jAdjustTsTimestamp = this.a.adjustTsTimestamp(pcrFromPacket);
                    if (jAdjustTsTimestamp > j) {
                        return j5 == ij1.b ? f01.e.overestimatedResult(jAdjustTsTimestamp, j2) : f01.e.targetFoundResult(j2 + j4);
                    }
                    if (100000 + jAdjustTsTimestamp > j) {
                        return f01.e.targetFoundResult(j2 + ((long) iFindSyncBytePosition));
                    }
                    j4 = iFindSyncBytePosition;
                    j5 = jAdjustTsTimestamp;
                }
                o0cVar.setPosition(iFindSyncBytePosition2);
                j3 = iFindSyncBytePosition2;
            }
            return j5 != ij1.b ? f01.e.underestimatedResult(j5, j2 + j3) : f01.e.h;
        }

        @Override // f01.f
        public void onSeekFinished() {
            this.b.reset(x8h.f);
        }

        @Override // f01.f
        public f01.e searchForTimestamp(q85 q85Var, long j) throws IOException {
            long position = q85Var.getPosition();
            int iMin = (int) Math.min(this.d, q85Var.getLength() - position);
            this.b.reset(iMin);
            q85Var.peekFully(this.b.getData(), 0, iMin);
            return searchForPcrValueInBuffer(this.b, j, position);
        }
    }

    public btg(tcg tcgVar, long j, long j2, int i, int i2) {
        super(new f01.b(), new a(i, tcgVar, i2), j, 0L, j + 1, 0L, j2, 188L, g);
    }
}
