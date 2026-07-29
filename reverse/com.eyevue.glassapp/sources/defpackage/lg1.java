package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class lg1 {
    public static final int g = 1024;
    public static final Charset h = Charset.forName("UTF-8");
    public final mg1 a;
    public final InputStream b;
    public final InputStreamReader c;

    @l1b
    public ig1 d;
    public ByteBuffer e;
    public long f;

    public lg1(mg1 mg1Var, InputStream inputStream) {
        this.a = mg1Var;
        this.b = inputStream;
        this.c = new InputStreamReader(inputStream);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1024);
        this.e = byteBufferAllocate;
        byteBufferAllocate.flip();
    }

    private IllegalArgumentException abort(String str) throws IOException {
        close();
        throw new IllegalArgumentException("Invalid bundle: " + str);
    }

    private bg1 decodeBundleElement(String str) throws JSONException, IOException {
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("metadata")) {
            ig1 ig1VarDecodeBundleMetadata = this.a.decodeBundleMetadata(jSONObject.getJSONObject("metadata"));
            x59.debug("BundleElement", "BundleMetadata element loaded", new Object[0]);
            return ig1VarDecodeBundleMetadata;
        }
        if (jSONObject.has("namedQuery")) {
            ksa ksaVarDecodeNamedQuery = this.a.decodeNamedQuery(jSONObject.getJSONObject("namedQuery"));
            x59.debug("BundleElement", "Query loaded: " + ksaVarDecodeNamedQuery.getName(), new Object[0]);
            return ksaVarDecodeNamedQuery;
        }
        if (jSONObject.has("documentMetadata")) {
            pg1 pg1VarDecodeBundledDocumentMetadata = this.a.decodeBundledDocumentMetadata(jSONObject.getJSONObject("documentMetadata"));
            x59.debug("BundleElement", "Document metadata loaded: " + pg1VarDecodeBundledDocumentMetadata.getKey(), new Object[0]);
            return pg1VarDecodeBundledDocumentMetadata;
        }
        if (!jSONObject.has("document")) {
            throw abort("Cannot decode unknown Bundle element: " + str);
        }
        zf1 zf1VarA = this.a.a(jSONObject.getJSONObject("document"));
        x59.debug("BundleElement", "Document loaded: " + zf1VarA.getKey(), new Object[0]);
        return zf1VarA;
    }

    private int indexOfOpenBracket() {
        this.e.mark();
        for (int i = 0; i < this.e.remaining(); i++) {
            try {
                if (this.e.get() == 123) {
                    return i;
                }
            } finally {
                this.e.reset();
            }
        }
        return -1;
    }

    private boolean pullMoreData() throws IOException {
        this.e.compact();
        int i = this.b.read(this.e.array(), this.e.arrayOffset() + this.e.position(), this.e.remaining());
        boolean z = i > 0;
        if (z) {
            ByteBuffer byteBuffer = this.e;
            byteBuffer.position(byteBuffer.position() + i);
        }
        this.e.flip();
        return z;
    }

    private String readJsonString(int i) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (i > 0) {
            if (this.e.remaining() == 0 && !pullMoreData()) {
                throw abort("Reached the end of bundle when more data was expected.");
            }
            int iMin = Math.min(i, this.e.remaining());
            byteArrayOutputStream.write(this.e.array(), this.e.arrayOffset() + this.e.position(), iMin);
            ByteBuffer byteBuffer = this.e;
            byteBuffer.position(byteBuffer.position() + iMin);
            i -= iMin;
        }
        return byteArrayOutputStream.toString(h.name());
    }

    @l1b
    private String readLengthPrefix() throws IOException {
        int iIndexOfOpenBracket;
        do {
            iIndexOfOpenBracket = indexOfOpenBracket();
            if (iIndexOfOpenBracket != -1) {
                break;
            }
        } while (pullMoreData());
        if (this.e.remaining() == 0) {
            return null;
        }
        if (iIndexOfOpenBracket == -1) {
            throw abort("Reached the end of bundle when a length string is expected.");
        }
        byte[] bArr = new byte[iIndexOfOpenBracket];
        this.e.get(bArr);
        return h.decode(ByteBuffer.wrap(bArr)).toString();
    }

    @l1b
    private bg1 readNextElement() throws JSONException, IOException {
        String lengthPrefix = readLengthPrefix();
        if (lengthPrefix == null) {
            return null;
        }
        int i = Integer.parseInt(lengthPrefix);
        String jsonString = readJsonString(i);
        this.f += (long) (lengthPrefix.getBytes(h).length + i);
        return decodeBundleElement(jsonString);
    }

    public void close() throws IOException {
        this.b.close();
    }

    public ig1 getBundleMetadata() throws JSONException, IOException {
        ig1 ig1Var = this.d;
        if (ig1Var != null) {
            return ig1Var;
        }
        bg1 nextElement = readNextElement();
        if (!(nextElement instanceof ig1)) {
            throw abort("Expected first element in bundle to be a metadata object");
        }
        ig1 ig1Var2 = (ig1) nextElement;
        this.d = ig1Var2;
        this.f = 0L;
        return ig1Var2;
    }

    public long getBytesRead() {
        return this.f;
    }

    public bg1 getNextElement() throws JSONException, IOException {
        getBundleMetadata();
        return readNextElement();
    }
}
