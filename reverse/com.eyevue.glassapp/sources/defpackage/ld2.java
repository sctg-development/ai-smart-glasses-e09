package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class ld2 {
    public static final ld2 a = new a();
    public static final ld2 b = new b(-1);
    public static final ld2 c = new b(1);

    public class a extends ld2 {
        public a() {
            super(null);
        }

        @Override // defpackage.ld2
        public ld2 compare(Comparable<?> left, Comparable<?> right) {
            return d(left.compareTo(right));
        }

        @Override // defpackage.ld2
        public ld2 compareFalseFirst(boolean left, boolean right) {
            return d(Boolean.compare(left, right));
        }

        @Override // defpackage.ld2
        public ld2 compareTrueFirst(boolean left, boolean right) {
            return d(Boolean.compare(right, left));
        }

        public ld2 d(int result) {
            if (result < 0) {
                return ld2.b;
            }
            return result > 0 ? ld2.c : ld2.a;
        }

        @Override // defpackage.ld2
        public int result() {
            return 0;
        }

        @Override // defpackage.ld2
        public <T> ld2 compare(@kzb T left, @kzb T right, Comparator<T> comparator) {
            return d(comparator.compare(left, right));
        }

        @Override // defpackage.ld2
        public ld2 compare(int left, int right) {
            return d(Integer.compare(left, right));
        }

        @Override // defpackage.ld2
        public ld2 compare(long left, long right) {
            return d(Long.compare(left, right));
        }

        @Override // defpackage.ld2
        public ld2 compare(float left, float right) {
            return d(Float.compare(left, right));
        }

        @Override // defpackage.ld2
        public ld2 compare(double left, double right) {
            return d(Double.compare(left, right));
        }
    }

    public static final class b extends ld2 {
        public final int d;

        public b(int result) {
            super(null);
            this.d = result;
        }

        @Override // defpackage.ld2
        public ld2 compare(Comparable<?> left, Comparable<?> right) {
            return this;
        }

        @Override // defpackage.ld2
        public ld2 compareFalseFirst(boolean left, boolean right) {
            return this;
        }

        @Override // defpackage.ld2
        public ld2 compareTrueFirst(boolean left, boolean right) {
            return this;
        }

        @Override // defpackage.ld2
        public int result() {
            return this.d;
        }

        @Override // defpackage.ld2
        public <T> ld2 compare(@kzb T left, @kzb T right, Comparator<T> comparator) {
            return this;
        }

        @Override // defpackage.ld2
        public ld2 compare(int left, int right) {
            return this;
        }

        @Override // defpackage.ld2
        public ld2 compare(long left, long right) {
            return this;
        }

        @Override // defpackage.ld2
        public ld2 compare(float left, float right) {
            return this;
        }

        @Override // defpackage.ld2
        public ld2 compare(double left, double right) {
            return this;
        }
    }

    public /* synthetic */ ld2(a aVar) {
        this();
    }

    public static ld2 start() {
        return a;
    }

    public abstract ld2 compare(double left, double right);

    public abstract ld2 compare(float left, float right);

    public abstract ld2 compare(int left, int right);

    public abstract ld2 compare(long left, long right);

    @Deprecated
    public final ld2 compare(Boolean left, Boolean right) {
        return compareFalseFirst(left.booleanValue(), right.booleanValue());
    }

    public abstract ld2 compare(Comparable<?> left, Comparable<?> right);

    public abstract <T> ld2 compare(@kzb T left, @kzb T right, Comparator<T> comparator);

    public abstract ld2 compareFalseFirst(boolean left, boolean right);

    public abstract ld2 compareTrueFirst(boolean left, boolean right);

    public abstract int result();

    private ld2() {
    }
}
