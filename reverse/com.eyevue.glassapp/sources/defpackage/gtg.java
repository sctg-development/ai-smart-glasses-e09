package defpackage;

import android.util.SparseArray;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface gtg {
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 4;

    public static final class a {
        public final String a;
        public final int b;
        public final byte[] c;

        public a(String str, int i, byte[] bArr) {
            this.a = str;
            this.b = i;
            this.c = bArr;
        }
    }

    public static final class b {
        public static final int f = 0;
        public static final int g = 1;
        public static final int h = 2;
        public static final int i = 3;
        public final int a;

        @l1b
        public final String b;
        public final int c;
        public final List<a> d;
        public final byte[] e;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        public b(int i2, @l1b String str, int i3, @l1b List<a> list, byte[] bArr) {
            this.a = i2;
            this.b = str;
            this.c = i3;
            this.d = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
            this.e = bArr;
        }

        public int getRoleFlags() {
            int i2 = this.c;
            if (i2 != 2) {
                return i2 != 3 ? 0 : 512;
            }
            return 2048;
        }
    }

    public interface c {
        SparseArray<gtg> createInitialPayloadReaders();

        @l1b
        gtg createPayloadReader(int i, b bVar);
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    public static final class e {
        public static final int f = Integer.MIN_VALUE;
        public final String a;
        public final int b;
        public final int c;
        public int d;
        public String e;

        public e(int i, int i2) {
            this(Integer.MIN_VALUE, i, i2);
        }

        private void maybeThrowUninitializedError() {
            if (this.d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public void generateNewId() {
            int i = this.d;
            this.d = i == Integer.MIN_VALUE ? this.b : i + this.c;
            this.e = this.a + this.d;
        }

        public String getFormatId() {
            maybeThrowUninitializedError();
            return this.e;
        }

        public int getTrackId() {
            maybeThrowUninitializedError();
            return this.d;
        }

        public e(int i, int i2, int i3) {
            String str;
            if (i != Integer.MIN_VALUE) {
                str = i + rc4.b;
            } else {
                str = "";
            }
            this.a = str;
            this.b = i2;
            this.c = i3;
            this.d = Integer.MIN_VALUE;
            this.e = "";
        }
    }

    void consume(o0c o0cVar, int i) throws b1c;

    void init(tcg tcgVar, r85 r85Var, e eVar);

    void seek();
}
