package defpackage;

import android.os.LocaleList;
import android.text.style.LocaleSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nLocaleExtensions.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocaleExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/LocaleListHelperMethods\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,47:1\n1549#2:48\n1620#2,3:49\n1549#2:54\n1620#2,3:55\n37#3,2:52\n37#3,2:58\n*S KotlinDebug\n*F\n+ 1 LocaleExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/LocaleListHelperMethods\n*L\n36#1:48\n36#1:49,3\n43#1:54\n43#1:55,3\n36#1:52,2\n43#1:58,2\n*E\n"})
@smd(24)
public final class w19 {

    @dza
    public static final w19 a = new w19();
    public static final int b = 0;

    private w19() {
    }

    @la4
    @smd(24)
    @dza
    public final Object localeSpan(@dza r19 r19Var) {
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(r19Var, 10));
        Iterator<p19> it = r19Var.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getPlatformLocale());
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    @la4
    @smd(24)
    public final void setTextLocales(@dza kv kvVar, @dza r19 r19Var) {
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(r19Var, 10));
        Iterator<p19> it = r19Var.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getPlatformLocale());
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        kvVar.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}
