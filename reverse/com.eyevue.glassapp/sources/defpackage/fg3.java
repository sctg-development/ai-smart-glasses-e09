package defpackage;

import android.net.Uri;
import android.util.Base64;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class fg3 extends yo0 {
    public static final String j = "data";

    @l1b
    public qg3 f;

    @l1b
    public byte[] g;
    public int h;
    public int i;

    public fg3() {
        super(false);
    }

    @Override // defpackage.hg3, defpackage.ka7
    public void close() {
        if (this.g != null) {
            this.g = null;
            c();
        }
        this.f = null;
    }

    @Override // defpackage.hg3
    @l1b
    public Uri getUri() {
        qg3 qg3Var = this.f;
        if (qg3Var != null) {
            return qg3Var.a;
        }
        return null;
    }

    @Override // defpackage.hg3, defpackage.ka7
    public long open(qg3 qg3Var) throws IOException {
        d(qg3Var);
        this.f = qg3Var;
        Uri uriNormalizeScheme = qg3Var.a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        r80.checkArgument("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] strArrSplit = x8h.split(uriNormalizeScheme.getSchemeSpecificPart(), ",");
        if (strArrSplit.length != 2) {
            throw b1c.createForMalformedDataOfUnknownType("Unexpected URI format: " + uriNormalizeScheme, null);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(ch3.c)) {
            try {
                this.g = Base64.decode(str, 0);
            } catch (IllegalArgumentException e) {
                throw b1c.createForMalformedDataOfUnknownType("Error while parsing Base64 encoded string: " + str, e);
            }
        } else {
            this.g = x8h.getUtf8Bytes(URLDecoder.decode(str, StandardCharsets.US_ASCII.name()));
        }
        long j2 = qg3Var.g;
        byte[] bArr = this.g;
        if (j2 > bArr.length) {
            this.g = null;
            throw new ng3(2008);
        }
        int i = (int) j2;
        this.h = i;
        int length = bArr.length - i;
        this.i = length;
        long j3 = qg3Var.h;
        if (j3 != -1) {
            this.i = (int) Math.min(length, j3);
        }
        e(qg3Var);
        long j4 = qg3Var.h;
        return j4 != -1 ? j4 : this.i;
    }

    @Override // defpackage.eg3, defpackage.ka7
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.i;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        System.arraycopy(x8h.castNonNull(this.g), this.h, bArr, i, iMin);
        this.h += iMin;
        this.i -= iMin;
        b(iMin);
        return iMin;
    }
}
