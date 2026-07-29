package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@d17
@hp4
@zj7
public final class b97 implements Serializable {
    public static final int d = -1;
    private static final long serialVersionUID = 0;
    public final String a;
    public final int b;
    public final boolean c;

    private b97(String host, int port, boolean hasBracketlessColons) {
        this.a = host;
        this.b = port;
        this.c = hasBracketlessColons;
    }

    public static b97 fromHost(String host) {
        b97 b97VarFromString = fromString(host);
        bqc.checkArgument(!b97VarFromString.hasPort(), "Host has a port: %s", host);
        return b97VarFromString;
    }

    public static b97 fromParts(String host, int port) {
        bqc.checkArgument(isValidPort(port), "Port out of range: %s", port);
        b97 b97VarFromString = fromString(host);
        bqc.checkArgument(!b97VarFromString.hasPort(), "Host has a port: %s", host);
        return new b97(b97VarFromString.a, port, b97VarFromString.c);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    @vn1
    public static b97 fromString(String hostPortString) {
        String str;
        boolean z;
        String strSubstring;
        String strSubstring2;
        bqc.checkNotNull(hostPortString);
        int i = -1;
        if (!hostPortString.startsWith("[")) {
            int iIndexOf = hostPortString.indexOf(58);
            if (iIndexOf >= 0) {
                int i2 = iIndexOf + 1;
                if (hostPortString.indexOf(58, i2) == -1) {
                    strSubstring2 = hostPortString.substring(0, iIndexOf);
                    strSubstring = hostPortString.substring(i2);
                }
                if (!hlf.isNullOrEmpty(strSubstring)) {
                    bqc.checkArgument(strSubstring.startsWith("+") && ut1.ascii().matchesAllOf(strSubstring), "Unparseable port number: %s", hostPortString);
                    try {
                        i = Integer.parseInt(strSubstring);
                        bqc.checkArgument(isValidPort(i), "Port number out of range: %s", hostPortString);
                    } catch (NumberFormatException unused) {
                        throw new IllegalArgumentException("Unparseable port number: " + hostPortString);
                    }
                }
                return new b97(str, i, z);
            }
            str = hostPortString;
            z = iIndexOf >= 0;
            strSubstring = null;
            if (!hlf.isNullOrEmpty(strSubstring)) {
                bqc.checkArgument(strSubstring.startsWith("+") && ut1.ascii().matchesAllOf(strSubstring), "Unparseable port number: %s", hostPortString);
                i = Integer.parseInt(strSubstring);
                bqc.checkArgument(isValidPort(i), "Port number out of range: %s", hostPortString);
            }
            return new b97(str, i, z);
        }
        String[] hostAndPortFromBracketedHost = getHostAndPortFromBracketedHost(hostPortString);
        strSubstring2 = hostAndPortFromBracketedHost[0];
        strSubstring = hostAndPortFromBracketedHost[1];
        str = strSubstring2;
        z = false;
        if (!hlf.isNullOrEmpty(strSubstring)) {
            bqc.checkArgument(strSubstring.startsWith("+") && ut1.ascii().matchesAllOf(strSubstring), "Unparseable port number: %s", hostPortString);
            i = Integer.parseInt(strSubstring);
            bqc.checkArgument(isValidPort(i), "Port number out of range: %s", hostPortString);
        }
        return new b97(str, i, z);
    }

    private static String[] getHostAndPortFromBracketedHost(String hostPortString) {
        bqc.checkArgument(hostPortString.charAt(0) == '[', "Bracketed host-port string must start with a bracket: %s", hostPortString);
        int iIndexOf = hostPortString.indexOf(58);
        int iLastIndexOf = hostPortString.lastIndexOf(93);
        bqc.checkArgument(iIndexOf > -1 && iLastIndexOf > iIndexOf, "Invalid bracketed host/port: %s", hostPortString);
        String strSubstring = hostPortString.substring(1, iLastIndexOf);
        int i = iLastIndexOf + 1;
        if (i == hostPortString.length()) {
            return new String[]{strSubstring, ""};
        }
        bqc.checkArgument(hostPortString.charAt(i) == ':', "Only a colon may follow a close bracket: %s", hostPortString);
        int i2 = iLastIndexOf + 2;
        for (int i3 = i2; i3 < hostPortString.length(); i3++) {
            bqc.checkArgument(Character.isDigit(hostPortString.charAt(i3)), "Port must be numeric: %s", hostPortString);
        }
        return new String[]{strSubstring, hostPortString.substring(i2)};
    }

    private static boolean isValidPort(int port) {
        return port >= 0 && port <= 65535;
    }

    public boolean equals(@tv1 Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof b97)) {
            return false;
        }
        b97 b97Var = (b97) other;
        return v3b.equal(this.a, b97Var.a) && this.b == b97Var.b;
    }

    public String getHost() {
        return this.a;
    }

    public int getPort() {
        bqc.checkState(hasPort());
        return this.b;
    }

    public int getPortOrDefault(int defaultPort) {
        return hasPort() ? this.b : defaultPort;
    }

    public boolean hasPort() {
        return this.b >= 0;
    }

    public int hashCode() {
        return v3b.hashCode(this.a, Integer.valueOf(this.b));
    }

    @vn1
    public b97 requireBracketsForIPv6() {
        bqc.checkArgument(!this.c, "Possible bracketless IPv6 literal: %s", this.a);
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.a.length() + 8);
        if (this.a.indexOf(58) >= 0) {
            sb.append(g2.k);
            sb.append(this.a);
            sb.append(g2.l);
        } else {
            sb.append(this.a);
        }
        if (hasPort()) {
            sb.append(':');
            sb.append(this.b);
        }
        return sb.toString();
    }

    public b97 withDefaultPort(int defaultPort) {
        bqc.checkArgument(isValidPort(defaultPort));
        return hasPort() ? this : new b97(this.a, defaultPort, this.c);
    }
}
