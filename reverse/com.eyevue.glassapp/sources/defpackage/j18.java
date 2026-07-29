package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class j18 extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;
    public mca a;
    public boolean b;

    public static class a extends j18 {
        private static final long serialVersionUID = 3283890091615336259L;

        public a(String description) {
            super(description);
        }
    }

    public j18(String description) {
        super(description);
        this.a = null;
    }

    public static j18 b() {
        return new j18("Protocol message end-group tag did not match expected tag.");
    }

    public static j18 c() {
        return new j18("Protocol message contained an invalid tag (zero).");
    }

    public static j18 d() {
        return new j18("Protocol message had invalid UTF-8.");
    }

    public static a e() {
        return new a("Protocol message tag had invalid wire type.");
    }

    public static j18 f() {
        return new j18("CodedInputStream encountered a malformed varint.");
    }

    public static j18 g() {
        return new j18("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static j18 h() {
        return new j18("Failed to parse the message.");
    }

    public static j18 i() {
        return new j18("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public static j18 k() {
        return new j18("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public static j18 l() {
        return new j18("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public boolean a() {
        return this.b;
    }

    public mca getUnfinishedMessage() {
        return this.a;
    }

    public void j() {
        this.b = true;
    }

    public j18 setUnfinishedMessage(mca unfinishedMessage) {
        this.a = unfinishedMessage;
        return this;
    }

    public IOException unwrapIOException() {
        return getCause() instanceof IOException ? (IOException) getCause() : this;
    }

    public j18(Exception e) {
        super(e.getMessage(), e);
        this.a = null;
    }

    public j18(String description, Exception e) {
        super(description, e);
        this.a = null;
    }

    public j18(IOException e) {
        super(e.getMessage(), e);
        this.a = null;
    }

    public j18(String description, IOException e) {
        super(description, e);
        this.a = null;
    }
}
