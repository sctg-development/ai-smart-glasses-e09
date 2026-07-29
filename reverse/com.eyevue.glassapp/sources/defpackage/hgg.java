package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class hgg {
    public static final int m = 0;
    public static final int n = 1;
    public final int a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final androidx.media3.common.a g;
    public final int h;

    @l1b
    public final long[] i;

    @l1b
    public final long[] j;
    public final int k;

    @l1b
    public final igg[] l;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public hgg(int i, int i2, long j, long j2, long j3, long j4, androidx.media3.common.a aVar, int i3, @l1b igg[] iggVarArr, int i4, @l1b long[] jArr, @l1b long[] jArr2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        this.g = aVar;
        this.h = i3;
        this.l = iggVarArr;
        this.k = i4;
        this.i = jArr;
        this.j = jArr2;
    }

    public hgg copyWithFormat(androidx.media3.common.a aVar) {
        return new hgg(this.a, this.b, this.c, this.d, this.e, this.f, aVar, this.h, this.l, this.k, this.i, this.j);
    }

    public hgg copyWithoutEditLists() {
        return new hgg(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.l, this.k, null, null);
    }

    @l1b
    public igg getSampleDescriptionEncryptionBox(int i) {
        igg[] iggVarArr = this.l;
        if (iggVarArr == null) {
            return null;
        }
        return iggVarArr[i];
    }
}
