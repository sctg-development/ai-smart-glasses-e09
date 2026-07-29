package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nDeviceFontFamilyNameFont.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceFontFamilyNameFont.android.kt\nandroidx/compose/ui/text/font/DeviceFontFamilyName\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n1#2:137\n*E\n"})
public final class h14 {

    @dza
    public final String a;

    private /* synthetic */ h14(String str) {
        this.a = str;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ h14 m2122boximpl(String str) {
        return new h14(str);
    }

    @dza
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m2123constructorimpl(@dza String str) {
        if (str.length() > 0) {
            return str;
        }
        throw new IllegalArgumentException("name may not be empty");
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2124equalsimpl(String str, Object obj) {
        return (obj instanceof h14) && t08.areEqual(str, ((h14) obj).m2128unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2125equalsimpl0(String str, String str2) {
        return t08.areEqual(str, str2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2126hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2127toStringimpl(String str) {
        return "DeviceFontFamilyName(name=" + str + ')';
    }

    public boolean equals(Object obj) {
        return m2124equalsimpl(this.a, obj);
    }

    @dza
    public final String getName() {
        return this.a;
    }

    public int hashCode() {
        return m2126hashCodeimpl(this.a);
    }

    public String toString() {
        return m2127toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m2128unboximpl() {
        return this.a;
    }
}
