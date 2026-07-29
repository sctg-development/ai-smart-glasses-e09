package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidFontListTypeface.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidFontListTypeface.android.kt\nandroidx/compose/ui/text/platform/AndroidFontListTypeface\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n235#2,3:175\n33#2,4:178\n238#2,2:182\n38#2:184\n240#2:185\n151#2,3:186\n33#2,4:189\n154#2,2:193\n38#2:195\n156#2:196\n461#2,4:197\n33#2,4:201\n465#2,3:205\n38#2:208\n468#2:209\n33#2,6:211\n1#3:210\n*S KotlinDebug\n*F\n+ 1 AndroidFontListTypeface.android.kt\nandroidx/compose/ui/text/platform/AndroidFontListTypeface\n*L\n66#1:175,3\n66#1:178,4\n66#1:182,2\n66#1:184\n66#1:185\n69#1:186,3\n69#1:189,4\n69#1:193,2\n69#1:195\n69#1:196\n71#1:197,4\n71#1:201,4\n71#1:205,3\n71#1:208\n71#1:209\n76#1:211,6\n*E\n"})
@qz3(message = "This is not supported after downloadable fonts.")
@ddf(parameters = 0)
public final class os implements rv {

    @dza
    public static final a d = new a(null);
    public static final int e = 8;

    @dza
    public static final xc6 f = new xc6();

    @dza
    public final xc6 a;

    @dza
    public final Map<fc6, Typeface> b;

    @dza
    public final lc6 c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final xc6 getFontMatcher() {
            return os.f;
        }

        private a() {
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00a3  */
    public os(@dza tc6 tc6Var, @dza Context context, @k1b List<zvb<rd6, nd6>> list, @dza xc6 xc6Var) {
        ArrayList arrayList;
        this.a = xc6Var;
        List<fc6> fonts = tc6Var.getFonts();
        ArrayList arrayList2 = new ArrayList(fonts.size());
        int size = fonts.size();
        for (int i = 0; i < size; i++) {
            fc6 fc6Var = fonts.get(i);
            if (wc6.m5017equalsimpl0(fc6Var.mo1789getLoadingStrategyPKNRLFQ(), wc6.b.m5022getBlockingPKNRLFQ())) {
                arrayList2.add(fc6Var);
            }
        }
        if (list != null) {
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                zvb<rd6, nd6> zvbVar = list.get(i2);
                arrayList3.add((fc6) d92.firstOrNull((List) this.a.m5185matchFontRetOiIg(arrayList2, zvbVar.component1(), zvbVar.component2().m3393unboximpl())));
            }
            List listFastFilterNotNull = ww8.fastFilterNotNull(arrayList3);
            if (listFastFilterNotNull != null) {
                HashSet hashSet = new HashSet(listFastFilterNotNull.size());
                arrayList = new ArrayList(listFastFilterNotNull.size());
                int size3 = listFastFilterNotNull.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    Object obj = listFastFilterNotNull.get(i3);
                    if (hashSet.add((fc6) obj)) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
        } else {
            arrayList = null;
        }
        arrayList2 = arrayList != null ? arrayList : arrayList2;
        if (arrayList2.isEmpty()) {
            throw new IllegalStateException("Could not match font");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size4 = arrayList2.size();
        for (int i4 = 0; i4 < size4; i4++) {
            fc6 fc6Var2 = (fc6) arrayList2.get(i4);
            try {
                linkedHashMap.put(fc6Var2, sv.a.getOrCreate(context, fc6Var2));
            } catch (Exception unused) {
                throw new IllegalStateException("Cannot create Typeface from " + fc6Var2);
            }
        }
        this.b = linkedHashMap;
        this.c = tc6Var;
    }

    @Override // defpackage.tvg
    @dza
    public lc6 getFontFamily() {
        return this.c;
    }

    @dza
    public final xc6 getFontMatcher() {
        return this.a;
    }

    @Override // defpackage.rv
    @dza
    /* JADX INFO: renamed from: getNativeTypeface-PYhJU0U, reason: not valid java name */
    public Typeface mo3800getNativeTypefacePYhJU0U(@dza rd6 rd6Var, int i, int i2) {
        fc6 fc6Var = (fc6) d92.firstOrNull((List) this.a.m5185matchFontRetOiIg(new ArrayList(this.b.keySet()), rd6Var, i));
        if (fc6Var == null) {
            throw new IllegalStateException("Could not load font");
        }
        Typeface typeface = this.b.get(fc6Var);
        if (typeface == null) {
            throw new IllegalStateException("Could not load typeface");
        }
        Object objM3852synthesizeTypefaceFxwP2eA = pd6.m3852synthesizeTypefaceFxwP2eA(i2, typeface, fc6Var, rd6Var, i);
        t08.checkNotNull(objM3852synthesizeTypefaceFxwP2eA, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) objM3852synthesizeTypefaceFxwP2eA;
    }

    public /* synthetic */ os(tc6 tc6Var, Context context, List list, xc6 xc6Var, int i, oo3 oo3Var) {
        this(tc6Var, context, (i & 4) != 0 ? null : list, (i & 8) != 0 ? f : xc6Var);
    }
}
