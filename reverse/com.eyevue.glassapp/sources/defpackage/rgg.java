package defpackage;

import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface rgg {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;

    public static final class a {
        public final int a;
        public final byte[] b;
        public final int c;
        public final int d;

        public a(int i, byte[] bArr, int i2, int i3) {
            this.a = i;
            this.b = bArr;
            this.c = i2;
            this.d = i3;
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.c == aVar.c && this.d == aVar.d && Arrays.equals(this.b, aVar.b);
        }

        public int hashCode() {
            return (((((this.a * 31) + Arrays.hashCode(this.b)) * 31) + this.c) * 31) + this.d;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    default void durationUs(long j) {
    }

    void format(androidx.media3.common.a aVar);

    default int sampleData(eg3 eg3Var, int i, boolean z) throws IOException {
        return sampleData(eg3Var, i, z, 0);
    }

    int sampleData(eg3 eg3Var, int i, boolean z, int i2) throws IOException;

    void sampleData(o0c o0cVar, int i, int i2);

    void sampleMetadata(long j, int i, int i2, int i3, @l1b a aVar);

    default void sampleData(o0c o0cVar, int i) {
        sampleData(o0cVar, i, 0);
    }
}
