package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class c31 extends d31 {
    public static final int c = -1;

    @kya
    public final String a;
    public final int b;

    @Deprecated
    public c31() {
        this("", -1);
    }

    public static c31 adapterDisabled(String str) {
        return new c31(new l21(), str, -1);
    }

    private static String createMessage(@l1b String str, int i) {
        return "Disconnected from " + h69.commonMacMessage(str) + " with status " + i + " (" + gq6.getGattCallbackStatusDescription(i) + wja.d;
    }

    @Deprecated
    public c31(Throwable th, @kya String str) {
        this(th, str, -1);
    }

    @Deprecated
    public c31(@kya String str) {
        this(str, -1);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public c31(Throwable th, @kya String str, int i) {
        super(createMessage(str, i), th);
        this.a = str;
        this.b = i;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public c31(@kya String str, int i) {
        super(createMessage(str, i));
        this.a = str;
        this.b = i;
    }
}
