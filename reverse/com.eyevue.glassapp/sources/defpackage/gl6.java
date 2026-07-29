package defpackage;

import android.adservices.common.FrequencyCapFilters;
import android.adservices.common.KeyedFrequencyCap;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@s55.d
public final class gl6 {

    @dza
    public static final b e = new b(null);
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 3;

    @dza
    public final List<of8> a;

    @dza
    public final List<of8> b;

    @dza
    public final List<of8> c;

    @dza
    public final List<of8> d;

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    @aqd(mz.SOURCE)
    public @interface a {
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        private b() {
        }
    }

    @gb8
    public gl6() {
        this(null, null, null, null, 15, null);
    }

    @umd.a({@umd(extension = 1000000, version = 8), @umd(extension = 31, version = 9)})
    private final List<KeyedFrequencyCap> convertToAdServices(List<of8> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<of8> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().convertToAdServices$ads_adservices_release());
        }
        return arrayList;
    }

    @umd.a({@umd(extension = 1000000, version = 8), @umd(extension = 31, version = 9)})
    @dza
    @fpd({fpd.a.LIBRARY})
    public final FrequencyCapFilters convertToAdServices$ads_adservices_release() {
        FrequencyCapFilters frequencyCapFiltersBuild = fl6.a().setKeyedFrequencyCapsForWinEvents(convertToAdServices(this.a)).setKeyedFrequencyCapsForImpressionEvents(convertToAdServices(this.b)).setKeyedFrequencyCapsForViewEvents(convertToAdServices(this.c)).setKeyedFrequencyCapsForClickEvents(convertToAdServices(this.d)).build();
        t08.checkNotNullExpressionValue(frequencyCapFiltersBuild, "Builder()\n            .s…   )\n            .build()");
        return frequencyCapFiltersBuild;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gl6)) {
            return false;
        }
        gl6 gl6Var = (gl6) obj;
        return t08.areEqual(this.a, gl6Var.a) && t08.areEqual(this.b, gl6Var.b) && t08.areEqual(this.c, gl6Var.c) && t08.areEqual(this.d, gl6Var.d);
    }

    @dza
    public final List<of8> getKeyedFrequencyCapsForClickEvents() {
        return this.d;
    }

    @dza
    public final List<of8> getKeyedFrequencyCapsForImpressionEvents() {
        return this.b;
    }

    @dza
    public final List<of8> getKeyedFrequencyCapsForViewEvents() {
        return this.c;
    }

    @dza
    public final List<of8> getKeyedFrequencyCapsForWinEvents() {
        return this.a;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @dza
    public String toString() {
        return "FrequencyCapFilters: keyedFrequencyCapsForWinEvents=" + this.a + ", keyedFrequencyCapsForImpressionEvents=" + this.b + ", keyedFrequencyCapsForViewEvents=" + this.c + ", keyedFrequencyCapsForClickEvents=" + this.d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public gl6(@dza List<of8> list) {
        this(list, null, null, null, 14, null);
        t08.checkNotNullParameter(list, "keyedFrequencyCapsForWinEvents");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public gl6(@dza List<of8> list, @dza List<of8> list2) {
        this(list, list2, null, null, 12, null);
        t08.checkNotNullParameter(list, "keyedFrequencyCapsForWinEvents");
        t08.checkNotNullParameter(list2, "keyedFrequencyCapsForImpressionEvents");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public gl6(@dza List<of8> list, @dza List<of8> list2, @dza List<of8> list3) {
        this(list, list2, list3, null, 8, null);
        t08.checkNotNullParameter(list, "keyedFrequencyCapsForWinEvents");
        t08.checkNotNullParameter(list2, "keyedFrequencyCapsForImpressionEvents");
        t08.checkNotNullParameter(list3, "keyedFrequencyCapsForViewEvents");
    }

    @gb8
    public gl6(@dza List<of8> list, @dza List<of8> list2, @dza List<of8> list3, @dza List<of8> list4) {
        t08.checkNotNullParameter(list, "keyedFrequencyCapsForWinEvents");
        t08.checkNotNullParameter(list2, "keyedFrequencyCapsForImpressionEvents");
        t08.checkNotNullParameter(list3, "keyedFrequencyCapsForViewEvents");
        t08.checkNotNullParameter(list4, "keyedFrequencyCapsForClickEvents");
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
    }

    public /* synthetic */ gl6(List list, List list2, List list3, List list4, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? t82.emptyList() : list, (i2 & 2) != 0 ? t82.emptyList() : list2, (i2 & 4) != 0 ? t82.emptyList() : list3, (i2 & 8) != 0 ? t82.emptyList() : list4);
    }
}
