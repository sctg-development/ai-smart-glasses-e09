package defpackage;

import java.nio.charset.Charset;
import okhttp3.internal.http2.Header;

/* JADX INFO: loaded from: classes6.dex */
public abstract class da7 extends q0.c {
    public static final my7.a<Integer> x;
    public static final bda.i<Integer> y;
    public fhf t;
    public bda u;
    public Charset v;
    public boolean w;

    public class a implements my7.a<Integer> {
        @Override // bda.m
        public Integer parseAsciiString(byte[] bArr) {
            if (bArr.length >= 3) {
                return Integer.valueOf(((bArr[0] - 48) * 100) + ((bArr[1] - 48) * 10) + (bArr[2] - 48));
            }
            throw new NumberFormatException("Malformed status code " + new String(bArr, my7.a));
        }

        @Override // bda.m
        public byte[] toAsciiString(Integer num) {
            throw new UnsupportedOperationException();
        }
    }

    static {
        a aVar = new a();
        x = aVar;
        y = my7.keyOf(Header.RESPONSE_STATUS_UTF8, aVar);
    }

    public da7(int i, chf chfVar, brg brgVar) {
        super(i, chfVar, brgVar);
        this.v = uu1.c;
    }

    private static Charset extractCharset(bda bdaVar) {
        String str = (String) bdaVar.get(b07.j);
        if (str != null) {
            String[] strArrSplit = str.split("charset=", 2);
            try {
                return Charset.forName(strArrSplit[strArrSplit.length - 1].trim());
            } catch (Exception unused) {
            }
        }
        return uu1.c;
    }

    private fhf statusFromTrailers(bda bdaVar) {
        fhf fhfVar = (fhf) bdaVar.get(az7.b);
        if (fhfVar != null) {
            return fhfVar.withDescription((String) bdaVar.get(az7.a));
        }
        if (this.w) {
            return fhf.g.withDescription("missing GRPC status in response");
        }
        Integer num = (Integer) bdaVar.get(y);
        return (num != null ? b07.httpStatusToGrpcStatus(num.intValue()) : fhf.s.withDescription("missing HTTP status code")).augmentDescription("missing GRPC status, inferred error from HTTP status code");
    }

    private static void stripTransportDetails(bda bdaVar) {
        bdaVar.discardAll(y);
        bdaVar.discardAll(az7.b);
        bdaVar.discardAll(az7.a);
    }

    @i1b
    private fhf validateInitialMetadata(bda bdaVar) {
        Integer num = (Integer) bdaVar.get(y);
        if (num == null) {
            return fhf.s.withDescription("Missing HTTP status code");
        }
        String str = (String) bdaVar.get(b07.j);
        if (b07.isGrpcContentType(str)) {
            return null;
        }
        return b07.httpStatusToGrpcStatus(num.intValue()).augmentDescription("invalid content-type: " + str);
    }

    @Override // q0.c, cca.b
    public /* bridge */ /* synthetic */ void deframerClosed(boolean z) {
        super.deframerClosed(z);
    }

    public abstract void w(fhf fhfVar, boolean z, bda bdaVar);

    public void x(z8d z8dVar, boolean z) throws Throwable {
        fhf fhfVar = this.t;
        if (fhfVar != null) {
            this.t = fhfVar.augmentDescription("DATA-----------------------------\n" + a9d.readAsString(z8dVar, this.v));
            z8dVar.close();
            if (this.t.getDescription().length() > 1000 || z) {
                w(this.t, false, this.u);
                return;
            }
            return;
        }
        if (!this.w) {
            w(fhf.s.withDescription("headers not received before payload"), false, new bda());
            return;
        }
        int i = z8dVar.readableBytes();
        r(z8dVar);
        if (z) {
            if (i > 0) {
                this.t = fhf.s.withDescription("Received unexpected EOS on non-empty DATA frame from server");
            } else {
                this.t = fhf.s.withDescription("Received unexpected EOS on empty DATA frame from server");
            }
            bda bdaVar = new bda();
            this.u = bdaVar;
            transportReportStatus(this.t, false, bdaVar);
        }
    }

    public void y(bda bdaVar) {
        bqc.checkNotNull(bdaVar, "headers");
        fhf fhfVar = this.t;
        if (fhfVar != null) {
            this.t = fhfVar.augmentDescription("headers: " + bdaVar);
            return;
        }
        try {
            if (this.w) {
                fhf fhfVarWithDescription = fhf.s.withDescription("Received headers twice");
                this.t = fhfVarWithDescription;
                if (fhfVarWithDescription != null) {
                    this.t = fhfVarWithDescription.augmentDescription("headers: " + bdaVar);
                    this.u = bdaVar;
                    this.v = extractCharset(bdaVar);
                    return;
                }
                return;
            }
            Integer num = (Integer) bdaVar.get(y);
            if (num != null && num.intValue() >= 100 && num.intValue() < 200) {
                fhf fhfVar2 = this.t;
                if (fhfVar2 != null) {
                    this.t = fhfVar2.augmentDescription("headers: " + bdaVar);
                    this.u = bdaVar;
                    this.v = extractCharset(bdaVar);
                    return;
                }
                return;
            }
            this.w = true;
            fhf fhfVarValidateInitialMetadata = validateInitialMetadata(bdaVar);
            this.t = fhfVarValidateInitialMetadata;
            if (fhfVarValidateInitialMetadata != null) {
                if (fhfVarValidateInitialMetadata != null) {
                    this.t = fhfVarValidateInitialMetadata.augmentDescription("headers: " + bdaVar);
                    this.u = bdaVar;
                    this.v = extractCharset(bdaVar);
                    return;
                }
                return;
            }
            stripTransportDetails(bdaVar);
            s(bdaVar);
            fhf fhfVar3 = this.t;
            if (fhfVar3 != null) {
                this.t = fhfVar3.augmentDescription("headers: " + bdaVar);
                this.u = bdaVar;
                this.v = extractCharset(bdaVar);
            }
        } catch (Throwable th) {
            fhf fhfVar4 = this.t;
            if (fhfVar4 != null) {
                this.t = fhfVar4.augmentDescription("headers: " + bdaVar);
                this.u = bdaVar;
                this.v = extractCharset(bdaVar);
            }
            throw th;
        }
    }

    public void z(bda bdaVar) {
        bqc.checkNotNull(bdaVar, b07.q);
        if (this.t == null && !this.w) {
            fhf fhfVarValidateInitialMetadata = validateInitialMetadata(bdaVar);
            this.t = fhfVarValidateInitialMetadata;
            if (fhfVarValidateInitialMetadata != null) {
                this.u = bdaVar;
            }
        }
        fhf fhfVar = this.t;
        if (fhfVar == null) {
            fhf fhfVarStatusFromTrailers = statusFromTrailers(bdaVar);
            stripTransportDetails(bdaVar);
            t(bdaVar, fhfVarStatusFromTrailers);
        } else {
            fhf fhfVarAugmentDescription = fhfVar.augmentDescription("trailers: " + bdaVar);
            this.t = fhfVarAugmentDescription;
            w(fhfVarAugmentDescription, false, this.u);
        }
    }
}
