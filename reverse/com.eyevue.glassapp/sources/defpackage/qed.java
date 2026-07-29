package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "RegexExtensionsJDK8Kt")
public final class qed {
    @nxe(version = "1.2")
    @k1b
    public static final ji9 get(@dza ki9 ki9Var, @dza String str) {
        t08.checkNotNullParameter(ki9Var, "<this>");
        t08.checkNotNullParameter(str, "name");
        li9 li9Var = ki9Var instanceof li9 ? (li9) ki9Var : null;
        if (li9Var != null) {
            return li9Var.get(str);
        }
        throw new UnsupportedOperationException("Retrieving groups by name is not supported on this platform.");
    }
}
