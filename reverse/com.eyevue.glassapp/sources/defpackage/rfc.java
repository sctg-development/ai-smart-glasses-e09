package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@op4
public final class rfc {
    public static final ThreadLocal<char[]> a = new a();

    public class a extends ThreadLocal<char[]> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public char[] initialValue() {
            return new char[1024];
        }
    }

    private rfc() {
    }

    public static char[] a() {
        char[] cArr = a.get();
        Objects.requireNonNull(cArr);
        return cArr;
    }
}
