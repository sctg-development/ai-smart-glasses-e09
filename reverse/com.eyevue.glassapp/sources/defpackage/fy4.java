package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class fy4 {
    public final ByteArrayOutputStream a;
    public final DataOutputStream b;

    public fy4() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.a = byteArrayOutputStream;
        this.b = new DataOutputStream(byteArrayOutputStream);
    }

    private static void writeNullTerminatedString(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    public byte[] encode(dy4 dy4Var) {
        this.a.reset();
        try {
            writeNullTerminatedString(this.b, dy4Var.a);
            String str = dy4Var.b;
            if (str == null) {
                str = "";
            }
            writeNullTerminatedString(this.b, str);
            this.b.writeLong(dy4Var.c);
            this.b.writeLong(dy4Var.d);
            this.b.write(dy4Var.e);
            this.b.flush();
            return this.a.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
