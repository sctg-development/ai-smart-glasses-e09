package defpackage;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class ir5 extends f01 {

    public static final class b implements f01.f {
        public final qr5 a;
        public final int b;
        public final mr5.a c;

        private long findNextFrame(q85 q85Var) throws IOException {
            while (q85Var.getPeekPosition() < q85Var.getLength() - 6 && !mr5.checkFrameHeaderFromPeek(q85Var, this.a, this.b, this.c)) {
                q85Var.advancePeekPosition(1);
            }
            if (q85Var.getPeekPosition() < q85Var.getLength() - 6) {
                return this.c.a;
            }
            q85Var.advancePeekPosition((int) (q85Var.getLength() - q85Var.getPeekPosition()));
            return this.a.j;
        }

        @Override // f01.f
        public f01.e searchForTimestamp(q85 q85Var, long j) throws IOException {
            long position = q85Var.getPosition();
            long jFindNextFrame = findNextFrame(q85Var);
            long peekPosition = q85Var.getPeekPosition();
            q85Var.advancePeekPosition(Math.max(6, this.a.c));
            long jFindNextFrame2 = findNextFrame(q85Var);
            long peekPosition2 = q85Var.getPeekPosition();
            if (jFindNextFrame > j || jFindNextFrame2 <= j) {
                return jFindNextFrame2 <= j ? f01.e.underestimatedResult(jFindNextFrame2, peekPosition2) : f01.e.overestimatedResult(jFindNextFrame, position);
            }
            return f01.e.targetFoundResult(peekPosition);
        }

        private b(qr5 qr5Var, int i) {
            this.a = qr5Var;
            this.b = i;
            this.c = new mr5.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir5(final qr5 qr5Var, int i, long j, long j2) {
        super(new f01.d() { // from class: hr5
            @Override // f01.d
            public final long timeUsToTargetTime(long j3) {
                return qr5Var.getSampleNumber(j3);
            }
        }, new b(qr5Var, i), qr5Var.getDurationUs(), 0L, qr5Var.j, j, j2, qr5Var.getApproxBytesPerFrame(), Math.max(6, qr5Var.c));
        Objects.requireNonNull(qr5Var);
    }
}
