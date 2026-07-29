package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@hp4
@zj7
public final class mz7 {
    public static final ut1 e = ut1.anyOf(".。．｡");
    public static final dcf f = dcf.on(jo7.c);
    public static final g78 g = g78.on(jo7.c);
    public static final int h = -1;
    public static final int i = -2;
    public static final int j = 127;
    public static final int k = 253;
    public static final int l = 63;
    public static final ut1 m;
    public static final ut1 n;
    public static final ut1 o;
    public static final ut1 p;
    public final String a;
    public final qk7<String> b;

    @jm8
    public int c = -2;

    @jm8
    public int d = -2;

    static {
        ut1 ut1VarAnyOf = ut1.anyOf("-_");
        m = ut1VarAnyOf;
        ut1 ut1VarInRange = ut1.inRange('0', '9');
        n = ut1VarInRange;
        ut1 ut1VarOr = ut1.inRange(t2c.s, t2c.a).or(ut1.inRange(t2c.t, t2c.b));
        o = ut1VarOr;
        p = ut1VarInRange.or(ut1VarOr).or(ut1VarAnyOf);
    }

    public mz7(String name) {
        String lowerCase = e80.toLowerCase(e.replaceFrom(name, jo7.c));
        lowerCase = lowerCase.endsWith(".") ? lowerCase.substring(0, lowerCase.length() - 1) : lowerCase;
        bqc.checkArgument(lowerCase.length() <= 253, "Domain name too long: '%s':", lowerCase);
        this.a = lowerCase;
        qk7<String> qk7VarCopyOf = qk7.copyOf(f.split(lowerCase));
        this.b = qk7VarCopyOf;
        bqc.checkArgument(qk7VarCopyOf.size() <= 127, "Domain has too many parts: '%s'", lowerCase);
        bqc.checkArgument(validateSyntax(qk7VarCopyOf), "Not a valid domain name: '%s'", lowerCase);
    }

    private mz7 ancestor(int levels) {
        qk7<String> qk7Var = this.b;
        qk7<String> qk7VarSubList = qk7Var.subList(levels, qk7Var.size());
        int length = levels;
        for (int i2 = 0; i2 < levels; i2++) {
            length += this.b.get(i2).length();
        }
        return new mz7(this.a.substring(length), qk7VarSubList);
    }

    private int findSuffixOfType(cqb<i1d> desiredType) {
        int size = this.b.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strJoin = g.join(this.b.subList(i2, size));
            if (i2 > 0 && matchesType(desiredType, cqb.fromNullable(h1d.b.get(strJoin)))) {
                return i2 - 1;
            }
            if (matchesType(desiredType, cqb.fromNullable(h1d.a.get(strJoin)))) {
                return i2;
            }
            if (h1d.c.containsKey(strJoin)) {
                return i2 + 1;
            }
        }
        return -1;
    }

    @vn1
    public static mz7 from(String domain) {
        return new mz7((String) bqc.checkNotNull(domain));
    }

    public static boolean isValid(String name) {
        try {
            from(name);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    private static boolean matchesType(cqb<i1d> desiredType, cqb<i1d> actualType) {
        return desiredType.isPresent() ? desiredType.equals(actualType) : actualType.isPresent();
    }

    private int publicSuffixIndex() {
        int i2 = this.c;
        if (i2 != -2) {
            return i2;
        }
        int iFindSuffixOfType = findSuffixOfType(cqb.absent());
        this.c = iFindSuffixOfType;
        return iFindSuffixOfType;
    }

    private int registrySuffixIndex() {
        int i2 = this.d;
        if (i2 != -2) {
            return i2;
        }
        int iFindSuffixOfType = findSuffixOfType(cqb.of(i1d.REGISTRY));
        this.d = iFindSuffixOfType;
        return iFindSuffixOfType;
    }

    private static boolean validatePart(String part, boolean isFinalPart) {
        if (part.length() >= 1 && part.length() <= 63) {
            if (!p.matchesAllOf(ut1.ascii().retainFrom(part))) {
                return false;
            }
            ut1 ut1Var = m;
            if (!ut1Var.matches(part.charAt(0)) && !ut1Var.matches(part.charAt(part.length() - 1))) {
                return (isFinalPart && n.matches(part.charAt(0))) ? false : true;
            }
        }
        return false;
    }

    private static boolean validateSyntax(List<String> parts) {
        int size = parts.size() - 1;
        if (!validatePart(parts.get(size), true)) {
            return false;
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (!validatePart(parts.get(i2), false)) {
                return false;
            }
        }
        return true;
    }

    public mz7 child(String leftParts) {
        return from(((String) bqc.checkNotNull(leftParts)) + "." + this.a);
    }

    public boolean equals(@tv1 Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof mz7) {
            return this.a.equals(((mz7) object).a);
        }
        return false;
    }

    public boolean hasParent() {
        return this.b.size() > 1;
    }

    public boolean hasPublicSuffix() {
        return publicSuffixIndex() != -1;
    }

    public boolean hasRegistrySuffix() {
        return registrySuffixIndex() != -1;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public boolean isPublicSuffix() {
        return publicSuffixIndex() == 0;
    }

    public boolean isRegistrySuffix() {
        return registrySuffixIndex() == 0;
    }

    public boolean isTopDomainUnderRegistrySuffix() {
        return registrySuffixIndex() == 1;
    }

    public boolean isTopPrivateDomain() {
        return publicSuffixIndex() == 1;
    }

    public boolean isUnderPublicSuffix() {
        return publicSuffixIndex() > 0;
    }

    public boolean isUnderRegistrySuffix() {
        return registrySuffixIndex() > 0;
    }

    public mz7 parent() {
        bqc.checkState(hasParent(), "Domain '%s' has no parent", this.a);
        return ancestor(1);
    }

    public qk7<String> parts() {
        return this.b;
    }

    @tv1
    public mz7 publicSuffix() {
        if (hasPublicSuffix()) {
            return ancestor(publicSuffixIndex());
        }
        return null;
    }

    @tv1
    public mz7 registrySuffix() {
        if (hasRegistrySuffix()) {
            return ancestor(registrySuffixIndex());
        }
        return null;
    }

    public String toString() {
        return this.a;
    }

    public mz7 topDomainUnderRegistrySuffix() {
        if (isTopDomainUnderRegistrySuffix()) {
            return this;
        }
        bqc.checkState(isUnderRegistrySuffix(), "Not under a registry suffix: %s", this.a);
        return ancestor(registrySuffixIndex() - 1);
    }

    public mz7 topPrivateDomain() {
        if (isTopPrivateDomain()) {
            return this;
        }
        bqc.checkState(isUnderPublicSuffix(), "Not under a public suffix: %s", this.a);
        return ancestor(publicSuffixIndex() - 1);
    }

    private mz7(String name, qk7<String> parts) {
        bqc.checkArgument(!parts.isEmpty(), "Cannot create an InternetDomainName with zero parts.");
        this.a = name;
        this.b = parts;
    }
}
