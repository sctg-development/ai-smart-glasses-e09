package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@s55.b
public final class ot4 {

    @dza
    public final byte[] a;

    @dza
    public final String b;

    @dza
    public final byte[] c;

    public ot4(@dza byte[] bArr, @dza String str, @dza byte[] bArr2) {
        t08.checkNotNullParameter(bArr, "encryptedTopic");
        t08.checkNotNullParameter(str, "keyIdentifier");
        t08.checkNotNullParameter(bArr2, "encapsulatedKey");
        this.a = bArr;
        this.b = str;
        this.c = bArr2;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ot4)) {
            return false;
        }
        ot4 ot4Var = (ot4) obj;
        return Arrays.equals(this.a, ot4Var.a) && this.b.contentEquals(ot4Var.b) && Arrays.equals(this.c, ot4Var.c);
    }

    @dza
    public final byte[] getEncapsulatedKey() {
        return this.c;
    }

    @dza
    public final byte[] getEncryptedTopic() {
        return this.a;
    }

    @dza
    public final String getKeyIdentifier() {
        return this.b;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(Arrays.hashCode(this.a)), this.b, Integer.valueOf(Arrays.hashCode(this.c)));
    }

    @dza
    public String toString() {
        return "EncryptedTopic { " + ("EncryptedTopic=" + ulf.decodeToString(this.a) + ", KeyIdentifier=" + this.b + ", EncapsulatedKey=" + ulf.decodeToString(this.c) + " }");
    }
}
