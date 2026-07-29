package defpackage;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class nvd {
    public static final b a;
    public static final int b = 4;
    public static final int c = 28;
    public static final int d = 2;
    public static final String e = "";
    public static final b f;
    public static final int g = 4;
    public static final int h = 28;
    public static final int i = 2;
    public static final String j = "";
    public static final String k;
    public static final Logger l;

    public static final class a extends RuntimeException {
        public a(String message) {
            super(message);
        }
    }

    public enum b {
        GOOGLE_INTERNAL,
        PUBLIC
    }

    static {
        b bVar = b.PUBLIC;
        a = bVar;
        f = bVar;
        k = versionString(4, 28, 2, "");
        l = Logger.getLogger(nvd.class.getName());
    }

    private nvd() {
    }

    private static boolean checkDisabled() {
        String str = System.getenv("TEMORARILY_DISABLE_PROTOBUF_VERSION_CHECK");
        return str != null && str.equals("true");
    }

    public static void validateProtobufGencodeVersion(b domain, int major, int minor, int patch, String suffix, String location) {
        if (checkDisabled()) {
            return;
        }
        validateProtobufGencodeVersionImpl(domain, major, minor, patch, suffix, location);
    }

    private static void validateProtobufGencodeVersionImpl(b domain, int major, int minor, int patch, String suffix, String location) {
        if (checkDisabled()) {
            return;
        }
        String strVersionString = versionString(major, minor, patch, suffix);
        if (major < 0 || minor < 0 || patch < 0) {
            throw new a("Invalid gencode version: " + strVersionString);
        }
        b bVar = f;
        if (domain != bVar) {
            throw new a(String.format("Detected mismatched Protobuf Gencode/Runtime domains when loading %s: gencode %s, runtime %s. Cross-domain usage of Protobuf is not supported.", location, domain, bVar));
        }
        if (major != 4) {
            if (major != 3) {
                throw new a(String.format("Detected mismatched Protobuf Gencode/Runtime major versions when loading %s: gencode %s, runtime %s. Same major version is required.", location, strVersionString, k));
            }
            l.warning(String.format(" Protobuf gencode version %s is exactly one major version older than the runtime version %s at %s. Please update the gencode to avoid compatibility violations in the next runtime release.", strVersionString, k, location));
        }
        if (28 < minor || (minor == 28 && 2 < patch)) {
            throw new a(String.format("Detected incompatible Protobuf Gencode/Runtime versions when loading %s: gencode %s, runtime %s. Runtime version cannot be older than the linked gencode version.", location, strVersionString, k));
        }
        if (28 > minor || 2 > patch) {
            l.warning(String.format(" Protobuf gencode version %s is older than the runtime version %s at %s. Please avoid checked-in Protobuf gencode that can be obsolete.", strVersionString, k, location));
        }
        if (!suffix.equals("")) {
            throw new a(String.format("Detected mismatched Protobuf Gencode/Runtime version suffixes when loading %s: gencode %s, runtime %s. Version suffixes must be the same.", location, strVersionString, k));
        }
    }

    private static String versionString(int major, int minor, int patch, String suffix) {
        return String.format("%d.%d.%d%s", Integer.valueOf(major), Integer.valueOf(minor), Integer.valueOf(patch), suffix);
    }
}
