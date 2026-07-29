package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class i18 extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;
    public lca a;
    public boolean b;

    public static class a extends i18 {
        private static final long serialVersionUID = 3283890091615336259L;

        public a(String description) {
            super(description);
        }
    }

    public i18(String description) {
        super(description);
        this.a = null;
    }

    public static i18 b() {
        return new i18("Protocol message end-group tag did not match expected tag.");
    }

    public static i18 c() {
        return new i18("Protocol message contained an invalid tag (zero).");
    }

    public static i18 d() {
        return new i18("Protocol message had invalid UTF-8.");
    }

    public static a e() {
        return new a("Protocol message tag had invalid wire type.");
    }

    public static i18 f() {
        return new i18("CodedInputStream encountered a malformed varint.");
    }

    public static i18 g() {
        return new i18("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static i18 h() {
        return new i18("Failed to parse the message.");
    }

    public static i18 i() {
        return new i18("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public static i18 k() {
        return new i18("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public static i18 l() {
        return new i18("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public boolean a() {
        return this.b;
    }

    public lca getUnfinishedMessage() {
        return this.a;
    }

    public void j() {
        this.b = true;
    }

    public i18 setUnfinishedMessage(lca unfinishedMessage) {
        this.a = unfinishedMessage;
        return this;
    }

    public IOException unwrapIOException() {
        return getCause() instanceof IOException ? (IOException) getCause() : this;
    }

    public i18(Exception e) {
        super(e.getMessage(), e);
        this.a = null;
    }

    public i18(String description, Exception e) {
        super(description, e);
        this.a = null;
    }

    public i18(IOException e) {
        super(e.getMessage(), e);
        this.a = null;
    }

    public i18(String description, IOException e) {
        super(description, e);
        this.a = null;
    }
}
