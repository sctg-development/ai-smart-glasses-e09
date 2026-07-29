package defpackage;

import android.media.MediaCodec;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class rz9 extends zj3 {

    @l1b
    public final sz9 a;

    @l1b
    public final String b;
    public final int c;

    public rz9(Throwable th, @l1b sz9 sz9Var) {
        StringBuilder sb = new StringBuilder();
        sb.append("Decoder failed: ");
        sb.append(sz9Var == null ? null : sz9Var.a);
        super(sb.toString(), th);
        this.a = sz9Var;
        this.b = th instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th).getDiagnosticInfo() : null;
        this.c = getErrorCodeV23(th);
    }

    @smd(23)
    private static int getErrorCodeV23(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getErrorCode();
        }
        return 0;
    }
}
