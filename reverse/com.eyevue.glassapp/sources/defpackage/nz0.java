package defpackage;

import java.math.BigDecimal;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@up4
public class nz0 {

    public static class a extends rdg<BigDecimal> {
        public static final a a = new a();

        private a() {
        }

        @Override // defpackage.rdg
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public BigDecimal a(BigDecimal a2, BigDecimal b) {
            return a2.subtract(b);
        }

        @Override // defpackage.rdg
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public double c(BigDecimal bigDecimal) {
            return bigDecimal.doubleValue();
        }

        @Override // defpackage.rdg
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public int d(BigDecimal bigDecimal) {
            return bigDecimal.signum();
        }

        @Override // defpackage.rdg
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public BigDecimal e(double d, RoundingMode mode) {
            return new BigDecimal(d);
        }
    }

    private nz0() {
    }

    public static double roundToDouble(BigDecimal x, RoundingMode mode) {
        return a.a.b(x, mode);
    }
}
