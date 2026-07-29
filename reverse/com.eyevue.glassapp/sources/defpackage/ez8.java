package defpackage;

import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface ez8 {
    public static final int a = 1;
    public static final int b = 2;

    public static final class a {
        public final int a;
        public final int b;
        public final int c;
        public final int d;

        public a(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }

        public boolean isFallbackAvailable(int i) {
            if (i == 1) {
                if (this.a - this.b <= 1) {
                    return false;
                }
            } else if (this.c - this.d <= 1) {
                return false;
            }
            return true;
        }
    }

    public static final class b {
        public final int a;
        public final long b;

        public b(int i, long j) {
            r80.checkArgument(j >= 0);
            this.a = i;
            this.b = j;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public static final class d {
        public final fz8 a;
        public final p1a b;
        public final IOException c;
        public final int d;

        public d(fz8 fz8Var, p1a p1aVar, IOException iOException, int i) {
            this.a = fz8Var;
            this.b = p1aVar;
            this.c = iOException;
            this.d = i;
        }
    }

    @l1b
    b getFallbackSelectionFor(a aVar, d dVar);

    int getMinimumLoadableRetryCount(int i);

    long getRetryDelayMsFor(d dVar);

    default void onLoadTaskConcluded(long j) {
    }
}
