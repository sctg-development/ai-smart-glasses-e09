package defpackage;

import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nURLSpanCache.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 URLSpanCache.android.kt\nandroidx/compose/ui/text/platform/URLSpanCache\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,82:1\n361#2,7:83\n361#2,7:90\n361#2,7:97\n*S KotlinDebug\n*F\n+ 1 URLSpanCache.android.kt\nandroidx/compose/ui/text/platform/URLSpanCache\n*L\n59#1:83,7\n63#1:90,7\n72#1:97,7\n*E\n"})
@cz7
@fpd({fpd.a.LIBRARY_GROUP})
@ddf(parameters = 0)
public final class wyg {
    public static final int d = 8;

    @dza
    public final WeakHashMap<m6h, URLSpan> a = new WeakHashMap<>();

    @dza
    public final WeakHashMap<iz.c<eu8.b>, URLSpan> b = new WeakHashMap<>();

    @dza
    public final WeakHashMap<iz.c<eu8>, ol2> c = new WeakHashMap<>();

    @k1b
    public final ClickableSpan toClickableSpan(@dza iz.c<eu8> cVar) {
        WeakHashMap<iz.c<eu8>, ol2> weakHashMap = this.c;
        ol2 ol2Var = weakHashMap.get(cVar);
        if (ol2Var == null) {
            ol2Var = new ol2(cVar.getItem());
            weakHashMap.put(cVar, ol2Var);
        }
        return ol2Var;
    }

    @dza
    public final URLSpan toURLSpan(@dza m6h m6hVar) {
        WeakHashMap<m6h, URLSpan> weakHashMap = this.a;
        URLSpan uRLSpan = weakHashMap.get(m6hVar);
        if (uRLSpan == null) {
            uRLSpan = new URLSpan(m6hVar.getUrl());
            weakHashMap.put(m6hVar, uRLSpan);
        }
        return uRLSpan;
    }

    @dza
    public final URLSpan toURLSpan(@dza iz.c<eu8.b> cVar) {
        WeakHashMap<iz.c<eu8.b>, URLSpan> weakHashMap = this.b;
        URLSpan uRLSpan = weakHashMap.get(cVar);
        if (uRLSpan == null) {
            uRLSpan = new URLSpan(cVar.getItem().getUrl());
            weakHashMap.put(cVar, uRLSpan);
        }
        return uRLSpan;
    }
}
