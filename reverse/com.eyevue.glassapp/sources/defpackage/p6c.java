package defpackage;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes7.dex */
public class p6c extends lo2 {
    public static final String f = "permessage-deflate";
    public static final String g = "server_no_context_takeover";
    public static final String h = "client_no_context_takeover";
    public static final String i = "server_max_window_bits";
    public static final String j = "client_max_window_bits";
    public static final int k = 32768;
    public static final int l = 32768;
    public static final byte[] m = {0, 0, -1, -1};
    public static final int n = 1024;
    public boolean a = true;
    public boolean b = false;
    public Map<String, String> c = new LinkedHashMap();
    public Inflater d = new Inflater(true);
    public Deflater e = new Deflater(-1, true);

    private void decompress(byte[] bArr, ByteArrayOutputStream byteArrayOutputStream) throws DataFormatException {
        this.d.setInput(bArr);
        byte[] bArr2 = new byte[1024];
        while (true) {
            int iInflate = this.d.inflate(bArr2);
            if (iInflate <= 0) {
                return;
            } else {
                byteArrayOutputStream.write(bArr2, 0, iInflate);
            }
        }
    }

    private boolean endsWithTail(byte[] bArr) {
        if (bArr.length < 4) {
            return false;
        }
        int length = bArr.length;
        int i2 = 0;
        while (true) {
            byte[] bArr2 = m;
            if (i2 >= bArr2.length) {
                return true;
            }
            if (bArr2[i2] != bArr[(length - bArr2.length) + i2]) {
                return false;
            }
            i2++;
        }
    }

    @Override // defpackage.mp3, defpackage.bd7
    public boolean acceptProvidedExtensionAsClient(String str) {
        for (String str2 : str.split(",")) {
            s75 extensionRequest = s75.parseExtensionRequest(str2);
            if (f.equalsIgnoreCase(extensionRequest.getExtensionName())) {
                extensionRequest.getExtensionParameters();
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.mp3, defpackage.bd7
    public boolean acceptProvidedExtensionAsServer(String str) {
        for (String str2 : str.split(",")) {
            s75 extensionRequest = s75.parseExtensionRequest(str2);
            if (f.equalsIgnoreCase(extensionRequest.getExtensionName())) {
                this.c.putAll(extensionRequest.getExtensionParameters());
                if (this.c.containsKey(h)) {
                    this.b = true;
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.mp3, defpackage.bd7
    public bd7 copyInstance() {
        return new p6c();
    }

    @Override // defpackage.mp3, defpackage.bd7
    public void decodeFrame(jj6 jj6Var) throws b18 {
        if (jj6Var instanceof nf3) {
            if (jj6Var.getOpcode() == qob.CONTINUOUS && jj6Var.isRSV1()) {
                throw new b18(1008, "RSV1 bit can only be set for the first frame.");
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                decompress(jj6Var.getPayloadData().array(), byteArrayOutputStream);
                if (this.d.getRemaining() > 0) {
                    this.d = new Inflater(true);
                    decompress(jj6Var.getPayloadData().array(), byteArrayOutputStream);
                }
                if (jj6Var.isFin()) {
                    decompress(m, byteArrayOutputStream);
                    if (this.b) {
                        this.d = new Inflater(true);
                    }
                }
                if (jj6Var.isRSV1()) {
                    ((nf3) jj6Var).setRSV1(false);
                }
                ((kj6) jj6Var).setPayload(ByteBuffer.wrap(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size()));
            } catch (DataFormatException e) {
                throw new b18(1008, e.getMessage());
            }
        }
    }

    @Override // defpackage.mp3, defpackage.bd7
    public void encodeFrame(jj6 jj6Var) {
        if (jj6Var instanceof nf3) {
            if (!(jj6Var instanceof cz2)) {
                ((nf3) jj6Var).setRSV1(true);
            }
            this.e.setInput(jj6Var.getPayloadData().array());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int iDeflate = this.e.deflate(bArr, 0, 1024, 2);
                if (iDeflate <= 0) {
                    break;
                } else {
                    byteArrayOutputStream.write(bArr, 0, iDeflate);
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            int length = byteArray.length;
            if (jj6Var.isFin()) {
                if (endsWithTail(byteArray)) {
                    length -= m.length;
                }
                if (this.a) {
                    this.e.end();
                    this.e = new Deflater(-1, true);
                }
            }
            ((kj6) jj6Var).setPayload(ByteBuffer.wrap(byteArray, 0, length));
        }
    }

    @Override // defpackage.mp3, defpackage.bd7
    public String getProvidedExtensionAsClient() {
        this.c.put(h, s75.c);
        this.c.put(g, s75.c);
        return "permessage-deflate; server_no_context_takeover; client_no_context_takeover";
    }

    @Override // defpackage.mp3, defpackage.bd7
    public String getProvidedExtensionAsServer() {
        StringBuilder sb = new StringBuilder();
        sb.append("permessage-deflate; server_no_context_takeover");
        sb.append(this.b ? "; client_no_context_takeover" : "");
        return sb.toString();
    }

    @Override // defpackage.lo2, defpackage.mp3, defpackage.bd7
    public void isFrameValid(jj6 jj6Var) throws b18 {
        if (((jj6Var instanceof a4g) || (jj6Var instanceof xz0)) && !jj6Var.isRSV1()) {
            throw new e18("RSV1 bit must be set for DataFrames.");
        }
        if (!(jj6Var instanceof cz2) || (!jj6Var.isRSV1() && !jj6Var.isRSV2() && !jj6Var.isRSV3())) {
            super.isFrameValid(jj6Var);
            return;
        }
        throw new e18("bad rsv RSV1: " + jj6Var.isRSV1() + " RSV2: " + jj6Var.isRSV2() + " RSV3: " + jj6Var.isRSV3());
    }

    @Override // defpackage.mp3, defpackage.bd7
    public String toString() {
        return "PerMessageDeflateExtension";
    }
}
