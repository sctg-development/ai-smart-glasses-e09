package defpackage;

import com.iflytek.aikit.core.AiHelper;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
@t65
@nxe(version = AiHelper.i)
public final class p9h implements Serializable {
    public static final int e = 16;
    public static final int f = 128;
    public final long a;
    public final long b;

    @dza
    public static final a c = new a(null);

    @dza
    public static final p9h d = new p9h(0, 0);

    @dza
    public static final Comparator<p9h> m = new Comparator() { // from class: o9h
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return p9h.LEXICAL_ORDER$lambda$0((p9h) obj, (p9h) obj2);
        }
    };

    @p9f({"SMAP\nUuid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Uuid.kt\nkotlin/uuid/Uuid$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,452:1\n1#2:453\n*E\n"})
    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final p9h fromByteArray(@dza byte[] bArr) {
            t08.checkNotNullParameter(bArr, "byteArray");
            if (bArr.length == 16) {
                return fromLongs(u9h.toLong$UuidKt__UuidKt(bArr, 0), u9h.toLong$UuidKt__UuidKt(bArr, 8));
            }
            throw new IllegalArgumentException("Expected exactly 16 bytes");
        }

        @dza
        public final p9h fromLongs(long j, long j2) {
            return (j == 0 && j2 == 0) ? getNIL() : new p9h(j, j2);
        }

        @dza
        /* JADX INFO: renamed from: fromULongs-eb3DHEI, reason: not valid java name */
        public final p9h m3840fromULongseb3DHEI(long j, long j2) {
            return fromLongs(j, j2);
        }

        @dza
        public final Comparator<p9h> getLEXICAL_ORDER() {
            return p9h.m;
        }

        @dza
        public final p9h getNIL() {
            return p9h.d;
        }

        @dza
        public final p9h parse(@dza String str) {
            t08.checkNotNullParameter(str, "uuidString");
            if (str.length() != 36) {
                throw new IllegalArgumentException("Expected a 36-char string in the standard uuid format.");
            }
            long jHexToLong$default = i77.hexToLong$default(str, 0, 8, null, 4, null);
            u9h.checkHyphenAt$UuidKt__UuidKt(str, 8);
            long jHexToLong$default2 = i77.hexToLong$default(str, 9, 13, null, 4, null);
            u9h.checkHyphenAt$UuidKt__UuidKt(str, 13);
            long jHexToLong$default3 = i77.hexToLong$default(str, 14, 18, null, 4, null);
            u9h.checkHyphenAt$UuidKt__UuidKt(str, 18);
            long jHexToLong$default4 = i77.hexToLong$default(str, 19, 23, null, 4, null);
            u9h.checkHyphenAt$UuidKt__UuidKt(str, 23);
            return fromLongs((jHexToLong$default << 32) | (jHexToLong$default2 << 16) | jHexToLong$default3, i77.hexToLong$default(str, 24, 36, null, 4, null) | (jHexToLong$default4 << 48));
        }

        @dza
        public final p9h parseHex(@dza String str) {
            t08.checkNotNullParameter(str, "hexString");
            if (str.length() == 32) {
                return fromLongs(i77.hexToLong$default(str, 0, 16, null, 4, null), i77.hexToLong$default(str, 16, 32, null, 4, null));
            }
            throw new IllegalArgumentException("Expected a 32-char hexadecimal string.");
        }

        @dza
        public final p9h random() {
            return t9h.secureRandomUuid();
        }

        private a() {
        }
    }

    public p9h(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int LEXICAL_ORDER$lambda$0(p9h p9hVar, p9h p9hVar2) {
        t08.checkNotNullParameter(p9hVar, "a");
        t08.checkNotNullParameter(p9hVar2, tqh.r);
        long j = p9hVar.a;
        return j != p9hVar2.a ? Long.compareUnsigned(iyg.m2347constructorimpl(j), iyg.m2347constructorimpl(p9hVar2.a)) : Long.compareUnsigned(iyg.m2347constructorimpl(p9hVar.b), iyg.m2347constructorimpl(p9hVar2.b));
    }

    @o1d
    public static /* synthetic */ void getLeastSignificantBits$annotations() {
    }

    @o1d
    public static /* synthetic */ void getMostSignificantBits$annotations() {
    }

    @bq7
    private final <T> T toLongs(wm6<? super Long, ? super Long, ? extends T> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "action");
        return wm6Var.invoke(Long.valueOf(getMostSignificantBits()), Long.valueOf(getLeastSignificantBits()));
    }

    @bq7
    private final <T> T toULongs(wm6<? super iyg, ? super iyg, ? extends T> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "action");
        return wm6Var.invoke(iyg.m2341boximpl(iyg.m2347constructorimpl(getMostSignificantBits())), iyg.m2341boximpl(iyg.m2347constructorimpl(getLeastSignificantBits())));
    }

    private final Object writeReplace() {
        return t9h.serializedUuid(this);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p9h)) {
            return false;
        }
        p9h p9hVar = (p9h) obj;
        return this.a == p9hVar.a && this.b == p9hVar.b;
    }

    public final long getLeastSignificantBits() {
        return this.b;
    }

    public final long getMostSignificantBits() {
        return this.a;
    }

    public int hashCode() {
        long j = this.a ^ this.b;
        return ((int) j) ^ ((int) (j >> 32));
    }

    @dza
    public final byte[] toByteArray() {
        byte[] bArr = new byte[16];
        u9h.toByteArray$UuidKt__UuidKt(this.a, bArr, 0);
        u9h.toByteArray$UuidKt__UuidKt(this.b, bArr, 8);
        return bArr;
    }

    @dza
    public final String toHexString() {
        byte[] bArr = new byte[32];
        u9h.formatBytesInto$UuidKt__UuidKt(this.b, bArr, 16, 8);
        u9h.formatBytesInto$UuidKt__UuidKt(this.a, bArr, 0, 8);
        return ulf.decodeToString(bArr);
    }

    @dza
    public String toString() {
        byte[] bArr = new byte[36];
        u9h.formatBytesInto$UuidKt__UuidKt(this.b, bArr, 24, 6);
        bArr[23] = 45;
        u9h.formatBytesInto$UuidKt__UuidKt(this.b >>> 48, bArr, 19, 2);
        bArr[18] = 45;
        u9h.formatBytesInto$UuidKt__UuidKt(this.a, bArr, 14, 2);
        bArr[13] = 45;
        u9h.formatBytesInto$UuidKt__UuidKt(this.a >>> 16, bArr, 9, 2);
        bArr[8] = 45;
        u9h.formatBytesInto$UuidKt__UuidKt(this.a >>> 32, bArr, 0, 4);
        return ulf.decodeToString(bArr);
    }
}
