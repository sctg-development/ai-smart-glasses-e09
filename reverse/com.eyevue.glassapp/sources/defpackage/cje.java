package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public enum cje {
    QuoteFieldNames,
    UseSingleQuotes,
    WriteMapNullValue,
    WriteEnumUsingToString,
    UseISO8601DateFormat,
    WriteNullListAsEmpty,
    WriteNullStringAsEmpty,
    WriteNullNumberAsZero,
    WriteNullBooleanAsFalse,
    SkipTransientField,
    SortField,
    WriteTabAsSpecial,
    PrettyFormat,
    WriteClassName,
    DisableCircularReferenceDetect,
    WriteSlashAsSpecial,
    BrowserCompatible,
    WriteDateUseDateFormat,
    NotWriteRootClassName,
    DisableCheckSpecialChar,
    BeanToArray,
    WriteNonStringKeyAsString,
    NotWriteDefaultValue;

    public static final cje[] n1 = new cje[0];
    public final int a = 1 << ordinal();

    cje() {
    }

    public static int of(cje[] cjeVarArr) {
        if (cjeVarArr == null) {
            return 0;
        }
        int i = 0;
        for (cje cjeVar : cjeVarArr) {
            i |= cjeVar.a;
        }
        return i;
    }
}
