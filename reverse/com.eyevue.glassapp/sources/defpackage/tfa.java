package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@j65
public final class tfa extends fie {

    @dza
    public final List<String> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tfa(@dza List<String> list, @k1b String str, @k1b Throwable th) {
        super(str, th);
        t08.checkNotNullParameter(list, "missingFields");
        this.a = list;
    }

    @dza
    public final List<String> getMissingFields() {
        return this.a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public tfa(@dza List<String> list, @dza String str) {
        String str2;
        t08.checkNotNullParameter(list, "missingFields");
        t08.checkNotNullParameter(str, "serialName");
        if (list.size() == 1) {
            str2 = "Field '" + list.get(0) + "' is required for type with serial name '" + str + "', but it was missing";
        } else {
            str2 = "Fields " + list + " are required for type with serial name '" + str + "', but they were missing";
        }
        this(list, str2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public tfa(@dza String str, @dza String str2) {
        this(s82.listOf(str), "Field '" + str + "' is required for type with serial name '" + str2 + "', but it was missing", null);
        t08.checkNotNullParameter(str, "missingField");
        t08.checkNotNullParameter(str2, "serialName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @o1d
    public tfa(@dza String str) {
        this(s82.listOf(str), "Field '" + str + "' is required, but it was missing", null);
        t08.checkNotNullParameter(str, "missingField");
    }
}
