package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class de7 implements ada.a {
    public final byte[] a;

    @l1b
    public final String b;

    @l1b
    public final String c;

    public de7(byte[] bArr, @l1b String str, @l1b String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || de7.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((de7) obj).a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    @Override // ada.a
    public void populateMediaMetadata(q1a.b bVar) {
        String str = this.b;
        if (str != null) {
            bVar.setTitle(str);
        }
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.b, this.c, Integer.valueOf(this.a.length));
    }
}
