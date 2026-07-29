package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public interface pbe extends lbe {

    public static class a extends lbe.b implements pbe {
        public a() {
            super(ij1.b);
        }

        @Override // defpackage.pbe
        public int getAverageBitrate() {
            return ij1.f;
        }

        @Override // defpackage.pbe
        public long getDataEndPosition() {
            return -1L;
        }

        @Override // defpackage.pbe
        public long getDataStartPosition() {
            return 0L;
        }

        @Override // defpackage.pbe
        public long getTimeUs(long j) {
            return 0L;
        }
    }

    int getAverageBitrate();

    long getDataEndPosition();

    long getDataStartPosition();

    long getTimeUs(long j);
}
