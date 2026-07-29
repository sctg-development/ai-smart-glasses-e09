package defpackage;

import java.net.InetAddress;
import java.text.ParseException;

/* JADX INFO: loaded from: classes5.dex */
@g17
@hp4
@i48
public final class c97 {
    public final String a;

    private c97(String canonicalForm) {
        this.a = canonicalForm;
    }

    @vn1
    public static c97 from(String specifier) throws ParseException {
        try {
            return fromValid(specifier);
        } catch (IllegalArgumentException e) {
            ParseException parseException = new ParseException("Invalid host specifier: " + specifier, 0);
            parseException.initCause(e);
            throw parseException;
        }
    }

    public static c97 fromValid(String specifier) {
        InetAddress inetAddressForString;
        b97 b97VarFromString = b97.fromString(specifier);
        bqc.checkArgument(!b97VarFromString.hasPort());
        String host = b97VarFromString.getHost();
        try {
            inetAddressForString = jo7.forString(host);
        } catch (IllegalArgumentException unused) {
            inetAddressForString = null;
        }
        if (inetAddressForString != null) {
            return new c97(jo7.toUriString(inetAddressForString));
        }
        mz7 mz7VarFrom = mz7.from(host);
        if (mz7VarFrom.hasPublicSuffix()) {
            return new c97(mz7VarFrom.toString());
        }
        throw new IllegalArgumentException("Domain name does not have a recognized public suffix: " + host);
    }

    public static boolean isValid(String specifier) {
        try {
            fromValid(specifier);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public boolean equals(@tv1 Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof c97) {
            return this.a.equals(((c97) other).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a;
    }
}
