package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class r0d extends f01 {
    public static final long f = 100000;
    public static final int g = 1000;
    public static final int h = 20000;

    public static final class b implements f01.f {
        public final tcg a;
        public final o0c b;

        private f01.e searchForScrValueInBuffer(o0c o0cVar, long j, long j2) {
            int position = -1;
            int position2 = -1;
            long j3 = -9223372036854775807L;
            while (o0cVar.bytesLeft() >= 4) {
                if (r0d.peekIntAtPosition(o0cVar.getData(), o0cVar.getPosition()) != 442) {
                    o0cVar.skipBytes(1);
                } else {
                    o0cVar.skipBytes(4);
                    long scrValueFromPack = s0d.readScrValueFromPack(o0cVar);
                    if (scrValueFromPack != ij1.b) {
                        long jAdjustTsTimestamp = this.a.adjustTsTimestamp(scrValueFromPack);
                        if (jAdjustTsTimestamp > j) {
                            return j3 == ij1.b ? f01.e.overestimatedResult(jAdjustTsTimestamp, j2) : f01.e.targetFoundResult(j2 + ((long) position2));
                        }
                        if (100000 + jAdjustTsTimestamp > j) {
                            return f01.e.targetFoundResult(j2 + ((long) o0cVar.getPosition()));
                        }
                        position2 = o0cVar.getPosition();
                        j3 = jAdjustTsTimestamp;
                    }
                    skipToEndOfCurrentPack(o0cVar);
                    position = o0cVar.getPosition();
                }
            }
            return j3 != ij1.b ? f01.e.underestimatedResult(j3, j2 + ((long) position)) : f01.e.h;
        }

        private static void skipToEndOfCurrentPack(o0c o0cVar) {
            int iPeekIntAtPosition;
            int iLimit = o0cVar.limit();
            if (o0cVar.bytesLeft() < 10) {
                o0cVar.setPosition(iLimit);
                return;
            }
            o0cVar.skipBytes(9);
            int unsignedByte = o0cVar.readUnsignedByte() & 7;
            if (o0cVar.bytesLeft() < unsignedByte) {
                o0cVar.setPosition(iLimit);
                return;
            }
            o0cVar.skipBytes(unsignedByte);
            if (o0cVar.bytesLeft() < 4) {
                o0cVar.setPosition(iLimit);
                return;
            }
            if (r0d.peekIntAtPosition(o0cVar.getData(), o0cVar.getPosition()) == 443) {
                o0cVar.skipBytes(4);
                int unsignedShort = o0cVar.readUnsignedShort();
                if (o0cVar.bytesLeft() < unsignedShort) {
                    o0cVar.setPosition(iLimit);
                    return;
                }
                o0cVar.skipBytes(unsignedShort);
            }
            while (o0cVar.bytesLeft() >= 4 && (iPeekIntAtPosition = r0d.peekIntAtPosition(o0cVar.getData(), o0cVar.getPosition())) != 442 && iPeekIntAtPosition != 441 && (iPeekIntAtPosition >>> 8) == 1) {
                o0cVar.skipBytes(4);
                if (o0cVar.bytesLeft() < 2) {
                    o0cVar.setPosition(iLimit);
                    return;
                }
                o0cVar.setPosition(Math.min(o0cVar.limit(), o0cVar.getPosition() + o0cVar.readUnsignedShort()));
            }
        }

        @Override // f01.f
        public void onSeekFinished() {
            this.b.reset(x8h.f);
        }

        @Override // f01.f
        public f01.e searchForTimestamp(q85 q85Var, long j) throws IOException {
            long position = q85Var.getPosition();
            int iMin = (int) Math.min(20000L, q85Var.getLength() - position);
            this.b.reset(iMin);
            q85Var.peekFully(this.b.getData(), 0, iMin);
            return searchForScrValueInBuffer(this.b, j, position);
        }

        private b(tcg tcgVar) {
            this.a = tcgVar;
            this.b = new o0c();
        }
    }

    public r0d(tcg tcgVar, long j, long j2) {
        super(new f01.b(), new b(tcgVar), j, 0L, j + 1, 0L, j2, 188L, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int peekIntAtPosition(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
