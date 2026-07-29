package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n1#2:542\n*E\n"})
public final class r3e {

    @dza
    public static final o3e<iz, Object> a = p3e.Saver(a.a, b.a);

    @dza
    public static final o3e<List<iz.c<? extends Object>>, Object> b = p3e.Saver(c.a, d.a);

    @dza
    public static final o3e<iz.c<? extends Object>, Object> c = p3e.Saver(e.a, f.a);

    @dza
    public static final o3e<sch, Object> d = p3e.Saver(r0.a, s0.a);

    @dza
    public static final o3e<m6h, Object> e = p3e.Saver(p0.a, q0.a);

    @dza
    public static final o3e<eu8.b, Object> f = p3e.Saver(o.a, p.a);

    @dza
    public static final o3e<eu8.a, Object> g = p3e.Saver(i.a, j.a);

    @dza
    public static final o3e<rwb, Object> h = p3e.Saver(x.a, y.a);

    @dza
    public static final o3e<eaf, Object> i = p3e.Saver(b0.a, c0.a);

    @dza
    public static final o3e<n5g, Object> j = p3e.Saver(j0.a, k0.a);

    @dza
    public static final o3e<o1g, Object> k = p3e.Saver(d0.a, e0.a);

    @dza
    public static final o3e<b4g, Object> l = p3e.Saver(f0.a, g0.a);

    @dza
    public static final o3e<j4g, Object> m = p3e.Saver(h0.a, i0.a);

    @dza
    public static final o3e<rd6, Object> n = p3e.Saver(m.a, n.a);

    @dza
    public static final o3e<et0, Object> o = p3e.Saver(g.a, h.a);

    @dza
    public static final o3e<e6g, Object> p = p3e.Saver(l0.a, m0.a);

    @dza
    public static final o3e<dpe, Object> q = p3e.Saver(z.a, a0.a);

    @dza
    public static final mya<e92, Object> r = NonNullValueClassSaver(k.a, l.a);

    @dza
    public static final mya<d7g, Object> s = NonNullValueClassSaver(n0.a, o0.a);

    @dza
    public static final mya<kib, Object> t = NonNullValueClassSaver(v.a, w.a);

    @dza
    public static final o3e<r19, Object> u = p3e.Saver(q.a, r.a);

    @dza
    public static final o3e<p19, Object> v = p3e.Saver(s.a, t.a);

    public static final class a extends ah8 implements wm6<q3e, iz, Object> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @dza iz izVar) {
            return t82.arrayListOf(r3e.save(izVar.getText()), r3e.save(izVar.getSpanStyles(), r3e.b, q3eVar), r3e.save(izVar.getParagraphStyles(), r3e.b, q3eVar), r3e.save(izVar.getAnnotations$ui_text_release(), r3e.b, q3eVar));
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$ShadowSaver$2\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n62#2,2:542\n62#2,2:545\n93#2:548\n1#3:544\n1#3:547\n1#3:549\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$ShadowSaver$2\n*L\n456#1:542,2\n457#1:545,2\n458#1:548\n456#1:544\n457#1:547\n458#1:549\n*E\n"})
    public static final class a0 extends ah8 implements gm6<Object, dpe> {
        public static final a0 a = new a0();

        public a0() {
            super(1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @k1b
        public final dpe invoke(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            o3e<e92, Object> saver = r3e.getSaver(e92.b);
            Boolean bool = Boolean.FALSE;
            e92 e92VarRestore = ((!t08.areEqual(obj2, bool) || (saver instanceof mya)) && obj2 != null) ? saver.restore(obj2) : null;
            t08.checkNotNull(e92VarRestore);
            long jM1594unboximpl = e92VarRestore.m1594unboximpl();
            Object obj3 = list.get(1);
            o3e<kib, Object> saver2 = r3e.getSaver(kib.b);
            kib kibVarRestore = ((!t08.areEqual(obj3, bool) || (saver2 instanceof mya)) && obj3 != null) ? saver2.restore(obj3) : null;
            t08.checkNotNull(kibVarRestore);
            long jM2909unboximpl = kibVarRestore.m2909unboximpl();
            Object obj4 = list.get(2);
            Float f = obj4 != null ? (Float) obj4 : null;
            t08.checkNotNull(f);
            return new dpe(jM1594unboximpl, jM2909unboximpl, f.floatValue(), null);
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$AnnotatedStringSaver$2\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n62#2,2:542\n62#2,2:545\n93#2:548\n62#2,2:551\n1#3:544\n1#3:547\n1#3:549\n1#3:550\n1#3:553\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$AnnotatedStringSaver$2\n*L\n109#1:542,2\n111#1:545,2\n113#1:548\n116#1:551,2\n109#1:544\n111#1:547\n113#1:549\n116#1:553\n*E\n"})
    public static final class b extends ah8 implements gm6<Object, iz> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @k1b
        public final iz invoke(@dza Object obj) {
            List list;
            List list2;
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list3 = (List) obj;
            Object obj2 = list3.get(1);
            o3e o3eVar = r3e.b;
            Boolean bool = Boolean.FALSE;
            List list4 = null;
            List list5 = ((!t08.areEqual(obj2, bool) || (o3eVar instanceof mya)) && obj2 != null) ? (List) o3eVar.restore(obj2) : null;
            Object obj3 = list3.get(2);
            o3e o3eVar2 = r3e.b;
            List list6 = ((!t08.areEqual(obj3, bool) || (o3eVar2 instanceof mya)) && obj3 != null) ? (List) o3eVar2.restore(obj3) : null;
            Object obj4 = list3.get(0);
            String str = obj4 != null ? (String) obj4 : null;
            t08.checkNotNull(str);
            if (list5 != null) {
                List list7 = list5;
                if (list7.isEmpty()) {
                    list7 = null;
                }
                list = list7;
            } else {
                list = null;
            }
            if (list6 != null) {
                List list8 = list6;
                if (list8.isEmpty()) {
                    list8 = null;
                }
                list2 = list8;
            } else {
                list2 = null;
            }
            Object obj5 = list3.get(3);
            o3e o3eVar3 = r3e.b;
            if ((!t08.areEqual(obj5, bool) || (o3eVar3 instanceof mya)) && obj5 != null) {
                list4 = (List) o3eVar3.restore(obj5);
            }
            return new iz(str, list, list2, list4);
        }
    }

    public static final class b0 extends ah8 implements wm6<q3e, eaf, Object> {
        public static final b0 a = new b0();

        public b0() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @dza eaf eafVar) {
            e92 e92VarM1574boximpl = e92.m1574boximpl(eafVar.m1648getColor0d7_KjU());
            e92.a aVar = e92.b;
            Object objSave = r3e.save(e92VarM1574boximpl, r3e.getSaver(aVar), q3eVar);
            d7g d7gVarM1246boximpl = d7g.m1246boximpl(eafVar.m1649getFontSizeXSAIIZE());
            d7g.a aVar2 = d7g.b;
            return t82.arrayListOf(objSave, r3e.save(d7gVarM1246boximpl, r3e.getSaver(aVar2), q3eVar), r3e.save(eafVar.getFontWeight(), r3e.getSaver(rd6.b), q3eVar), r3e.save(eafVar.m1650getFontStyle4Lr2A7w()), r3e.save(eafVar.m1651getFontSynthesisZQGJjVo()), r3e.save(-1), r3e.save(eafVar.getFontFeatureSettings()), r3e.save(d7g.m1246boximpl(eafVar.m1652getLetterSpacingXSAIIZE()), r3e.getSaver(aVar2), q3eVar), r3e.save(eafVar.m1647getBaselineShift5SSeXJ0(), r3e.getSaver(et0.b), q3eVar), r3e.save(eafVar.getTextGeometricTransform(), r3e.getSaver(b4g.c), q3eVar), r3e.save(eafVar.getLocaleList(), r3e.getSaver(r19.c), q3eVar), r3e.save(e92.m1574boximpl(eafVar.m1646getBackground0d7_KjU()), r3e.getSaver(aVar), q3eVar), r3e.save(eafVar.getTextDecoration(), r3e.getSaver(o1g.b), q3eVar), r3e.save(eafVar.getShadow(), r3e.getSaver(dpe.d), q3eVar));
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$AnnotationRangeListSaver$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,541:1\n151#2,3:542\n33#2,4:545\n154#2,2:549\n38#2:551\n156#2:552\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$AnnotationRangeListSaver$1\n*L\n123#1:542,3\n123#1:545,4\n123#1:549,2\n123#1:551\n123#1:552\n*E\n"})
    public static final class c extends ah8 implements wm6<q3e, List<? extends iz.c<? extends Object>>, Object> {
        public static final c a = new c();

        public c() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @dza List<? extends iz.c<? extends Object>> list) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(r3e.save(list.get(i), r3e.c, q3eVar));
            }
            return arrayList;
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$SpanStyleSaver$2\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n62#2,2:542\n62#2,2:545\n62#2,2:548\n93#2:551\n93#2:553\n93#2:555\n62#2,2:557\n62#2,2:560\n62#2,2:563\n62#2,2:566\n62#2,2:569\n62#2,2:572\n62#2,2:575\n1#3:544\n1#3:547\n1#3:550\n1#3:552\n1#3:554\n1#3:556\n1#3:559\n1#3:562\n1#3:565\n1#3:568\n1#3:571\n1#3:574\n1#3:577\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$SpanStyleSaver$2\n*L\n327#1:542,2\n328#1:545,2\n329#1:548,2\n330#1:551\n331#1:553\n333#1:555\n334#1:557,2\n335#1:560,2\n336#1:563,2\n337#1:566,2\n338#1:569,2\n339#1:572,2\n340#1:575,2\n327#1:544\n328#1:547\n329#1:550\n330#1:552\n331#1:554\n333#1:556\n334#1:559\n335#1:562\n336#1:565\n337#1:568\n338#1:571\n339#1:574\n340#1:577\n*E\n"})
    public static final class c0 extends ah8 implements gm6<Object, eaf> {
        public static final c0 a = new c0();

        public c0() {
            super(1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @k1b
        public final eaf invoke(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            e92.a aVar = e92.b;
            o3e<e92, Object> saver = r3e.getSaver(aVar);
            Boolean bool = Boolean.FALSE;
            e92 e92VarRestore = ((!t08.areEqual(obj2, bool) || (saver instanceof mya)) && obj2 != null) ? saver.restore(obj2) : null;
            t08.checkNotNull(e92VarRestore);
            long jM1594unboximpl = e92VarRestore.m1594unboximpl();
            Object obj3 = list.get(1);
            d7g.a aVar2 = d7g.b;
            o3e<d7g, Object> saver2 = r3e.getSaver(aVar2);
            d7g d7gVarRestore = ((!t08.areEqual(obj3, bool) || (saver2 instanceof mya)) && obj3 != null) ? saver2.restore(obj3) : null;
            t08.checkNotNull(d7gVarRestore);
            long jM1265unboximpl = d7gVarRestore.m1265unboximpl();
            Object obj4 = list.get(2);
            o3e<rd6, Object> saver3 = r3e.getSaver(rd6.b);
            rd6 rd6VarRestore = ((!t08.areEqual(obj4, bool) || (saver3 instanceof mya)) && obj4 != null) ? saver3.restore(obj4) : null;
            Object obj5 = list.get(3);
            nd6 nd6Var = obj5 != null ? (nd6) obj5 : null;
            Object obj6 = list.get(4);
            od6 od6Var = obj6 != null ? (od6) obj6 : null;
            Object obj7 = list.get(6);
            String str = obj7 != null ? (String) obj7 : null;
            Object obj8 = list.get(7);
            o3e<d7g, Object> saver4 = r3e.getSaver(aVar2);
            d7g d7gVarRestore2 = ((!t08.areEqual(obj8, bool) || (saver4 instanceof mya)) && obj8 != null) ? saver4.restore(obj8) : null;
            t08.checkNotNull(d7gVarRestore2);
            long jM1265unboximpl2 = d7gVarRestore2.m1265unboximpl();
            Object obj9 = list.get(8);
            o3e<et0, Object> saver5 = r3e.getSaver(et0.b);
            et0 et0VarRestore = ((!t08.areEqual(obj9, bool) || (saver5 instanceof mya)) && obj9 != null) ? saver5.restore(obj9) : null;
            Object obj10 = list.get(9);
            o3e<b4g, Object> saver6 = r3e.getSaver(b4g.c);
            b4g b4gVarRestore = ((!t08.areEqual(obj10, bool) || (saver6 instanceof mya)) && obj10 != null) ? saver6.restore(obj10) : null;
            Object obj11 = list.get(10);
            o3e<r19, Object> saver7 = r3e.getSaver(r19.c);
            r19 r19VarRestore = ((!t08.areEqual(obj11, bool) || (saver7 instanceof mya)) && obj11 != null) ? saver7.restore(obj11) : null;
            Object obj12 = list.get(11);
            o3e<e92, Object> saver8 = r3e.getSaver(aVar);
            e92 e92VarRestore2 = ((!t08.areEqual(obj12, bool) || (saver8 instanceof mya)) && obj12 != null) ? saver8.restore(obj12) : null;
            t08.checkNotNull(e92VarRestore2);
            long jM1594unboximpl2 = e92VarRestore2.m1594unboximpl();
            Object obj13 = list.get(12);
            o3e<o1g, Object> saver9 = r3e.getSaver(o1g.b);
            o1g o1gVarRestore = ((!t08.areEqual(obj13, bool) || (saver9 instanceof mya)) && obj13 != null) ? saver9.restore(obj13) : null;
            Object obj14 = list.get(13);
            o3e<dpe, Object> saver10 = r3e.getSaver(dpe.d);
            return new eaf(jM1594unboximpl, jM1265unboximpl, rd6VarRestore, nd6Var, od6Var, (lc6) null, str, jM1265unboximpl2, et0VarRestore, b4gVarRestore, r19VarRestore, jM1594unboximpl2, o1gVarRestore, ((!t08.areEqual(obj14, bool) || (saver10 instanceof mya)) && obj14 != null) ? saver10.restore(obj14) : null, (ogc) null, (fi4) null, 49184, (oo3) null);
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$AnnotationRangeListSaver$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n151#2,3:542\n33#2,4:545\n154#2:549\n155#2:553\n38#2:554\n156#2:555\n62#3,2:550\n1#4:552\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$AnnotationRangeListSaver$2\n*L\n130#1:542,3\n130#1:545,4\n130#1:549\n130#1:553\n130#1:554\n130#1:555\n131#1:550,2\n131#1:552\n*E\n"})
    public static final class d extends ah8 implements gm6<Object, List<? extends iz.c<? extends Object>>> {
        public static final d a = new d();

        public d() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final List<? extends iz.c<? extends Object>> invoke(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                o3e o3eVar = r3e.c;
                iz.c cVar = null;
                if ((!t08.areEqual(obj2, Boolean.FALSE) || (o3eVar instanceof mya)) && obj2 != null) {
                    cVar = (iz.c) o3eVar.restore(obj2);
                }
                t08.checkNotNull(cVar);
                arrayList.add(cVar);
            }
            return arrayList;
        }
    }

    public static final class d0 extends ah8 implements wm6<q3e, o1g, Object> {
        public static final d0 a = new d0();

        public d0() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @dza o1g o1gVar) {
            return Integer.valueOf(o1gVar.getMask());
        }
    }

    public static final class e extends ah8 implements wm6<q3e, iz.c<? extends Object>, Object> {
        public static final e a = new e();

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[pz.values().length];
                try {
                    iArr[pz.Paragraph.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[pz.Span.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[pz.VerbatimTts.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[pz.Url.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[pz.Link.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[pz.Clickable.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[pz.String.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                a = iArr;
            }
        }

        public e() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @dza iz.c<? extends Object> cVar) {
            pz pzVar;
            Object objSave;
            Object item = cVar.getItem();
            if (item instanceof rwb) {
                pzVar = pz.Paragraph;
            } else if (item instanceof eaf) {
                pzVar = pz.Span;
            } else if (item instanceof sch) {
                pzVar = pz.VerbatimTts;
            } else if (item instanceof m6h) {
                pzVar = pz.Url;
            } else if (item instanceof eu8.b) {
                pzVar = pz.Link;
            } else {
                pzVar = item instanceof eu8.a ? pz.Clickable : pz.String;
            }
            switch (a.a[pzVar.ordinal()]) {
                case 1:
                    Object item2 = cVar.getItem();
                    t08.checkNotNull(item2, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                    objSave = r3e.save((rwb) item2, r3e.getParagraphStyleSaver(), q3eVar);
                    break;
                case 2:
                    Object item3 = cVar.getItem();
                    t08.checkNotNull(item3, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                    objSave = r3e.save((eaf) item3, r3e.getSpanStyleSaver(), q3eVar);
                    break;
                case 3:
                    Object item4 = cVar.getItem();
                    t08.checkNotNull(item4, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                    objSave = r3e.save((sch) item4, r3e.d, q3eVar);
                    break;
                case 4:
                    Object item5 = cVar.getItem();
                    t08.checkNotNull(item5, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                    objSave = r3e.save((m6h) item5, r3e.e, q3eVar);
                    break;
                case 5:
                    Object item6 = cVar.getItem();
                    t08.checkNotNull(item6, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                    objSave = r3e.save((eu8.b) item6, r3e.f, q3eVar);
                    break;
                case 6:
                    Object item7 = cVar.getItem();
                    t08.checkNotNull(item7, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                    objSave = r3e.save((eu8.a) item7, r3e.g, q3eVar);
                    break;
                case 7:
                    objSave = r3e.save(cVar.getItem());
                    break;
                default:
                    throw new ixa();
            }
            return t82.arrayListOf(r3e.save(pzVar), objSave, r3e.save(Integer.valueOf(cVar.getStart())), r3e.save(Integer.valueOf(cVar.getEnd())), r3e.save(cVar.getTag()));
        }
    }

    public static final class e0 extends ah8 implements gm6<Object, o1g> {
        public static final e0 a = new e0();

        public e0() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final o1g invoke(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            return new o1g(((Integer) obj).intValue());
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$AnnotationRangeSaver$2\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n93#2:542\n93#2:544\n93#2:546\n93#2:548\n62#2,2:550\n62#2,2:553\n62#2,2:556\n62#2,2:559\n62#2,2:562\n62#2,2:565\n93#2:568\n1#3:543\n1#3:545\n1#3:547\n1#3:549\n1#3:552\n1#3:555\n1#3:558\n1#3:561\n1#3:564\n1#3:567\n1#3:569\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$AnnotationRangeSaver$2\n*L\n197#1:542\n198#1:544\n199#1:546\n200#1:548\n204#1:550,2\n208#1:553,2\n212#1:556,2\n216#1:559,2\n220#1:562,2\n224#1:565,2\n228#1:568\n197#1:543\n198#1:545\n199#1:547\n200#1:549\n204#1:552\n208#1:555\n212#1:558\n216#1:561\n220#1:564\n224#1:567\n228#1:569\n*E\n"})
    public static final class f extends ah8 implements gm6<Object, iz.c<? extends Object>> {
        public static final f a = new f();

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[pz.values().length];
                try {
                    iArr[pz.Paragraph.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[pz.Span.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[pz.VerbatimTts.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[pz.Url.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[pz.Link.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[pz.Clickable.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[pz.String.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                a = iArr;
            }
        }

        public f() {
            super(1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @k1b
        public final iz.c<? extends Object> invoke(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            rwb rwbVarRestore = null;
            pz pzVar = obj2 != null ? (pz) obj2 : null;
            t08.checkNotNull(pzVar);
            Object obj3 = list.get(2);
            Integer num = obj3 != null ? (Integer) obj3 : null;
            t08.checkNotNull(num);
            int iIntValue = num.intValue();
            Object obj4 = list.get(3);
            Integer num2 = obj4 != null ? (Integer) obj4 : null;
            t08.checkNotNull(num2);
            int iIntValue2 = num2.intValue();
            Object obj5 = list.get(4);
            String str = obj5 != null ? (String) obj5 : null;
            t08.checkNotNull(str);
            switch (a.a[pzVar.ordinal()]) {
                case 1:
                    Object obj6 = list.get(1);
                    o3e<rwb, Object> paragraphStyleSaver = r3e.getParagraphStyleSaver();
                    if ((!t08.areEqual(obj6, Boolean.FALSE) || (paragraphStyleSaver instanceof mya)) && obj6 != null) {
                        rwbVarRestore = paragraphStyleSaver.restore(obj6);
                    }
                    t08.checkNotNull(rwbVarRestore);
                    return new iz.c<>(rwbVarRestore, iIntValue, iIntValue2, str);
                case 2:
                    Object obj7 = list.get(1);
                    o3e<eaf, Object> spanStyleSaver = r3e.getSpanStyleSaver();
                    if ((!t08.areEqual(obj7, Boolean.FALSE) || (spanStyleSaver instanceof mya)) && obj7 != null) {
                        rwbVarRestore = spanStyleSaver.restore(obj7);
                    }
                    t08.checkNotNull(rwbVarRestore);
                    return new iz.c<>(rwbVarRestore, iIntValue, iIntValue2, str);
                case 3:
                    Object obj8 = list.get(1);
                    o3e o3eVar = r3e.d;
                    if ((!t08.areEqual(obj8, Boolean.FALSE) || (o3eVar instanceof mya)) && obj8 != null) {
                        rwbVarRestore = (sch) o3eVar.restore(obj8);
                    }
                    t08.checkNotNull(rwbVarRestore);
                    return new iz.c<>(rwbVarRestore, iIntValue, iIntValue2, str);
                case 4:
                    Object obj9 = list.get(1);
                    o3e o3eVar2 = r3e.e;
                    if ((!t08.areEqual(obj9, Boolean.FALSE) || (o3eVar2 instanceof mya)) && obj9 != null) {
                        rwbVarRestore = (m6h) o3eVar2.restore(obj9);
                    }
                    t08.checkNotNull(rwbVarRestore);
                    return new iz.c<>(rwbVarRestore, iIntValue, iIntValue2, str);
                case 5:
                    Object obj10 = list.get(1);
                    o3e o3eVar3 = r3e.f;
                    if ((!t08.areEqual(obj10, Boolean.FALSE) || (o3eVar3 instanceof mya)) && obj10 != null) {
                        rwbVarRestore = (eu8.b) o3eVar3.restore(obj10);
                    }
                    t08.checkNotNull(rwbVarRestore);
                    return new iz.c<>(rwbVarRestore, iIntValue, iIntValue2, str);
                case 6:
                    Object obj11 = list.get(1);
                    o3e o3eVar4 = r3e.g;
                    if ((!t08.areEqual(obj11, Boolean.FALSE) || (o3eVar4 instanceof mya)) && obj11 != null) {
                        rwbVarRestore = (eu8.a) o3eVar4.restore(obj11);
                    }
                    t08.checkNotNull(rwbVarRestore);
                    return new iz.c<>(rwbVarRestore, iIntValue, iIntValue2, str);
                case 7:
                    Object obj12 = list.get(1);
                    rwbVarRestore = obj12 != null ? (String) obj12 : null;
                    t08.checkNotNull(rwbVarRestore);
                    return new iz.c<>(rwbVarRestore, iIntValue, iIntValue2, str);
                default:
                    throw new ixa();
            }
        }
    }

    public static final class f0 extends ah8 implements wm6<q3e, b4g, Object> {
        public static final f0 a = new f0();

        public f0() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @dza b4g b4gVar) {
            return t82.arrayListOf(Float.valueOf(b4gVar.getScaleX()), Float.valueOf(b4gVar.getSkewX()));
        }
    }

    public static final class g extends ah8 implements wm6<q3e, et0, Object> {
        public static final g a = new g();

        public g() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Object invoke(q3e q3eVar, et0 et0Var) {
            return m4091invoke8a2Sb4w(q3eVar, et0Var.m1733unboximpl());
        }

        @k1b
        /* JADX INFO: renamed from: invoke-8a2Sb4w, reason: not valid java name */
        public final Object m4091invoke8a2Sb4w(@dza q3e q3eVar, float f) {
            return Float.valueOf(f);
        }
    }

    public static final class g0 extends ah8 implements gm6<Object, b4g> {
        public static final g0 a = new g0();

        public g0() {
            super(1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @k1b
        public final b4g invoke(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
            List list = (List) obj;
            return new b4g(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
        }
    }

    public static final class h extends ah8 implements gm6<Object, et0> {
        public static final h a = new h();

        public h() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        /* JADX INFO: renamed from: invoke-jTk7eUs, reason: not valid java name and merged with bridge method [inline-methods] */
        public final et0 invoke(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
            return et0.m1727boximpl(et0.m1728constructorimpl(((Float) obj).floatValue()));
        }
    }

    public static final class h0 extends ah8 implements wm6<q3e, j4g, Object> {
        public static final h0 a = new h0();

        public h0() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @dza j4g j4gVar) {
            d7g d7gVarM1246boximpl = d7g.m1246boximpl(j4gVar.m2417getFirstLineXSAIIZE());
            d7g.a aVar = d7g.b;
            return t82.arrayListOf(r3e.save(d7gVarM1246boximpl, r3e.getSaver(aVar), q3eVar), r3e.save(d7g.m1246boximpl(j4gVar.m2418getRestLineXSAIIZE()), r3e.getSaver(aVar), q3eVar));
        }
    }

    public static final class i extends ah8 implements wm6<q3e, eu8.a, Object> {
        public static final i a = new i();

        public i() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @dza eu8.a aVar) {
            return t82.arrayListOf(r3e.save(aVar.getTag()), r3e.save(aVar.getStyles(), r3e.getTextLinkStylesSaver(), q3eVar));
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$TextIndentSaver$2\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n62#2,2:542\n62#2,2:545\n1#3:544\n1#3:547\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$TextIndentSaver$2\n*L\n403#1:542,2\n404#1:545,2\n403#1:544\n404#1:547\n*E\n"})
    public static final class i0 extends ah8 implements gm6<Object, j4g> {
        public static final i0 a = new i0();

        public i0() {
            super(1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @k1b
        public final j4g invoke(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            d7g.a aVar = d7g.b;
            o3e<d7g, Object> saver = r3e.getSaver(aVar);
            Boolean bool = Boolean.FALSE;
            d7g d7gVarRestore = null;
            d7g d7gVarRestore2 = ((!t08.areEqual(obj2, bool) || (saver instanceof mya)) && obj2 != null) ? saver.restore(obj2) : null;
            t08.checkNotNull(d7gVarRestore2);
            long jM1265unboximpl = d7gVarRestore2.m1265unboximpl();
            Object obj3 = list.get(1);
            o3e<d7g, Object> saver2 = r3e.getSaver(aVar);
            if ((!t08.areEqual(obj3, bool) || (saver2 instanceof mya)) && obj3 != null) {
                d7gVarRestore = saver2.restore(obj3);
            }
            t08.checkNotNull(d7gVarRestore);
            return new j4g(jM1265unboximpl, d7gVarRestore.m1265unboximpl(), null);
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$ClickableSaver$2\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n93#2:542\n62#2,2:544\n1#3:543\n1#3:546\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$ClickableSaver$2\n*L\n275#1:542\n276#1:544,2\n275#1:543\n276#1:546\n*E\n"})
    public static final class j extends ah8 implements gm6<Object, eu8.a> {
        public static final j a = new j();

        public j() {
            super(1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @k1b
        public final eu8.a invoke(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            String str = obj2 != null ? (String) obj2 : null;
            t08.checkNotNull(str);
            Object obj3 = list.get(1);
            o3e<n5g, Object> textLinkStylesSaver = r3e.getTextLinkStylesSaver();
            return new eu8.a(str, ((!t08.areEqual(obj3, Boolean.FALSE) || (textLinkStylesSaver instanceof mya)) && obj3 != null) ? textLinkStylesSaver.restore(obj3) : null, null);
        }
    }

    public static final class j0 extends ah8 implements wm6<q3e, n5g, Object> {
        public static final j0 a = new j0();

        public j0() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @dza n5g n5gVar) {
            return t82.arrayListOf(r3e.save(n5gVar.getStyle(), r3e.getSpanStyleSaver(), q3eVar), r3e.save(n5gVar.getFocusedStyle(), r3e.getSpanStyleSaver(), q3eVar), r3e.save(n5gVar.getHoveredStyle(), r3e.getSpanStyleSaver(), q3eVar), r3e.save(n5gVar.getPressedStyle(), r3e.getSpanStyleSaver(), q3eVar));
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$ColorSaver$1\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,541:1\n702#2:542\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$ColorSaver$1\n*L\n468#1:542\n*E\n"})
    public static final class k extends ah8 implements wm6<q3e, e92, Object> {
        public static final k a = new k();

        public k() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Object invoke(q3e q3eVar, e92 e92Var) {
            return m4093invoke4WTKRHQ(q3eVar, e92Var.m1594unboximpl());
        }

        @k1b
        /* JADX INFO: renamed from: invoke-4WTKRHQ, reason: not valid java name */
        public final Object m4093invoke4WTKRHQ(@dza q3e q3eVar, long j) {
            return j == 16 ? Boolean.FALSE : Integer.valueOf(p92.m3839toArgb8_81llA(j));
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$TextLinkStylesSaver$2\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n62#2,2:542\n62#2,2:545\n62#2,2:548\n62#2,2:551\n1#3:544\n1#3:547\n1#3:550\n1#3:553\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$TextLinkStylesSaver$2\n*L\n356#1:542,2\n357#1:545,2\n358#1:548,2\n359#1:551,2\n356#1:544\n357#1:547\n358#1:550\n359#1:553\n*E\n"})
    public static final class k0 extends ah8 implements gm6<Object, n5g> {
        public static final k0 a = new k0();

        public k0() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final n5g invoke(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            o3e<eaf, Object> spanStyleSaver = r3e.getSpanStyleSaver();
            Boolean bool = Boolean.FALSE;
            eaf eafVarRestore = null;
            eaf eafVarRestore2 = ((!t08.areEqual(obj2, bool) || (spanStyleSaver instanceof mya)) && obj2 != null) ? spanStyleSaver.restore(obj2) : null;
            Object obj3 = list.get(1);
            o3e<eaf, Object> spanStyleSaver2 = r3e.getSpanStyleSaver();
            eaf eafVarRestore3 = ((!t08.areEqual(obj3, bool) || (spanStyleSaver2 instanceof mya)) && obj3 != null) ? spanStyleSaver2.restore(obj3) : null;
            Object obj4 = list.get(2);
            o3e<eaf, Object> spanStyleSaver3 = r3e.getSpanStyleSaver();
            eaf eafVarRestore4 = ((!t08.areEqual(obj4, bool) || (spanStyleSaver3 instanceof mya)) && obj4 != null) ? spanStyleSaver3.restore(obj4) : null;
            Object obj5 = list.get(3);
            o3e<eaf, Object> spanStyleSaver4 = r3e.getSpanStyleSaver();
            if ((!t08.areEqual(obj5, bool) || (spanStyleSaver4 instanceof mya)) && obj5 != null) {
                eafVarRestore = spanStyleSaver4.restore(obj5);
            }
            return new n5g(eafVarRestore2, eafVarRestore3, eafVarRestore4, eafVarRestore);
        }
    }

    public static final class l extends ah8 implements gm6<Object, e92> {
        public static final l a = new l();

        public l() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        /* JADX INFO: renamed from: invoke-ijrfgN4, reason: not valid java name and merged with bridge method [inline-methods] */
        public final e92 invoke(@dza Object obj) {
            long jColor;
            if (t08.areEqual(obj, Boolean.FALSE)) {
                jColor = e92.b.m1620getUnspecified0d7_KjU();
            } else {
                t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                jColor = p92.Color(((Integer) obj).intValue());
            }
            return e92.m1574boximpl(jColor);
        }
    }

    public static final class l0 extends ah8 implements wm6<q3e, e6g, Object> {
        public static final l0 a = new l0();

        public l0() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Object invoke(q3e q3eVar, e6g e6gVar) {
            return m4095invokeFDrldGo(q3eVar, e6gVar.m1557unboximpl());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @k1b
        /* JADX INFO: renamed from: invoke-FDrldGo, reason: not valid java name */
        public final Object m4095invokeFDrldGo(@dza q3e q3eVar, long j) {
            return t82.arrayListOf(r3e.save(Integer.valueOf(e6g.m1553getStartimpl(j))), r3e.save(Integer.valueOf(e6g.m1548getEndimpl(j))));
        }
    }

    public static final class m extends ah8 implements wm6<q3e, rd6, Object> {
        public static final m a = new m();

        public m() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @dza rd6 rd6Var) {
            return Integer.valueOf(rd6Var.getWeight());
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$TextRangeSaver$2\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n93#2:542\n1#3:543\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$TextRangeSaver$2\n*L\n437#1:542\n437#1:543\n*E\n"})
    public static final class m0 extends ah8 implements gm6<Object, e6g> {
        public static final m0 a = new m0();

        public m0() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        /* JADX INFO: renamed from: invoke-VqIyPBM, reason: not valid java name and merged with bridge method [inline-methods] */
        public final e6g invoke(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Integer num = obj2 != null ? (Integer) obj2 : null;
            t08.checkNotNull(num);
            int iIntValue = num.intValue();
            Object obj3 = list.get(1);
            Integer num2 = obj3 != null ? (Integer) obj3 : null;
            t08.checkNotNull(num2);
            return e6g.m1541boximpl(f6g.TextRange(iIntValue, num2.intValue()));
        }
    }

    public static final class n extends ah8 implements gm6<Object, rd6> {
        public static final n a = new n();

        public n() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final rd6 invoke(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            return new rd6(((Integer) obj).intValue());
        }
    }

    public static final class n0 extends ah8 implements wm6<q3e, d7g, Object> {
        public static final n0 a = new n0();

        public n0() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Object invoke(q3e q3eVar, d7g d7gVar) {
            return m4097invokempE4wyQ(q3eVar, d7gVar.m1265unboximpl());
        }

        @k1b
        /* JADX INFO: renamed from: invoke-mpE4wyQ, reason: not valid java name */
        public final Object m4097invokempE4wyQ(@dza q3e q3eVar, long j) {
            return d7g.m1253equalsimpl0(j, d7g.b.m1267getUnspecifiedXSAIIZE()) ? Boolean.FALSE : t82.arrayListOf(r3e.save(Float.valueOf(d7g.m1256getValueimpl(j))), r3e.save(f7g.m1770boximpl(d7g.m1255getTypeUIouoOA(j))));
        }
    }

    public static final class o extends ah8 implements wm6<q3e, eu8.b, Object> {
        public static final o a = new o();

        public o() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @dza eu8.b bVar) {
            return t82.arrayListOf(r3e.save(bVar.getUrl()), r3e.save(bVar.getStyles(), r3e.getTextLinkStylesSaver(), q3eVar));
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$TextUnitSaver$2\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n93#2:542\n1#3:543\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$TextUnitSaver$2\n*L\n492#1:542\n492#1:543\n*E\n"})
    public static final class o0 extends ah8 implements gm6<Object, d7g> {
        public static final o0 a = new o0();

        public o0() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        /* JADX INFO: renamed from: invoke-XNhUCwk, reason: not valid java name and merged with bridge method [inline-methods] */
        public final d7g invoke(@dza Object obj) {
            if (t08.areEqual(obj, Boolean.FALSE)) {
                return d7g.m1246boximpl(d7g.b.m1267getUnspecifiedXSAIIZE());
            }
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Float f = obj2 != null ? (Float) obj2 : null;
            t08.checkNotNull(f);
            float fFloatValue = f.floatValue();
            Object obj3 = list.get(1);
            f7g f7gVar = obj3 != null ? (f7g) obj3 : null;
            t08.checkNotNull(f7gVar);
            return d7g.m1246boximpl(e7g.m1559TextUnitanM5pPY(fFloatValue, f7gVar.m1776unboximpl()));
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$LinkSaver$2\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n93#2:542\n62#2,2:544\n1#3:543\n1#3:546\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$LinkSaver$2\n*L\n256#1:542\n257#1:544,2\n256#1:543\n257#1:546\n*E\n"})
    public static final class p extends ah8 implements gm6<Object, eu8.b> {
        public static final p a = new p();

        public p() {
            super(1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @k1b
        public final eu8.b invoke(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            n5g n5gVarRestore = null;
            String str = obj2 != null ? (String) obj2 : null;
            t08.checkNotNull(str);
            Object obj3 = list.get(1);
            o3e<n5g, Object> textLinkStylesSaver = r3e.getTextLinkStylesSaver();
            if ((!t08.areEqual(obj3, Boolean.FALSE) || (textLinkStylesSaver instanceof mya)) && obj3 != null) {
                n5gVarRestore = textLinkStylesSaver.restore(obj3);
            }
            return new eu8.b(str, n5gVarRestore, null, 4, null);
        }
    }

    public static final class p0 extends ah8 implements wm6<q3e, m6h, Object> {
        public static final p0 a = new p0();

        public p0() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @dza m6h m6hVar) {
            return r3e.save(m6hVar.getUrl());
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$LocaleListSaver$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,541:1\n151#2,3:542\n33#2,4:545\n154#2,2:549\n38#2:551\n156#2:552\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$LocaleListSaver$1\n*L\n523#1:542,3\n523#1:545,4\n523#1:549,2\n523#1:551\n523#1:552\n*E\n"})
    public static final class q extends ah8 implements wm6<q3e, r19, Object> {
        public static final q a = new q();

        public q() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @dza r19 r19Var) {
            List<p19> localeList = r19Var.getLocaleList();
            ArrayList arrayList = new ArrayList(localeList.size());
            int size = localeList.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(r3e.save(localeList.get(i), r3e.getSaver(p19.b), q3eVar));
            }
            return arrayList;
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$UrlAnnotationSaver$2\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n93#2:542\n1#3:543\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$UrlAnnotationSaver$2\n*L\n243#1:542\n243#1:543\n*E\n"})
    public static final class q0 extends ah8 implements gm6<Object, m6h> {
        public static final q0 a = new q0();

        public q0() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final m6h invoke(@dza Object obj) {
            String str = obj != null ? (String) obj : null;
            t08.checkNotNull(str);
            return new m6h(str);
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$LocaleListSaver$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n151#2,3:542\n33#2,4:545\n154#2:549\n155#2:553\n38#2:554\n156#2:555\n62#3,2:550\n1#4:552\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$LocaleListSaver$2\n*L\n530#1:542,3\n530#1:545,4\n530#1:549\n530#1:553\n530#1:554\n530#1:555\n530#1:550,2\n530#1:552\n*E\n"})
    public static final class r extends ah8 implements gm6<Object, r19> {
        public static final r a = new r();

        public r() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final r19 invoke(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                o3e<p19, Object> saver = r3e.getSaver(p19.b);
                p19 p19VarRestore = null;
                if ((!t08.areEqual(obj2, Boolean.FALSE) || (saver instanceof mya)) && obj2 != null) {
                    p19VarRestore = saver.restore(obj2);
                }
                t08.checkNotNull(p19VarRestore);
                arrayList.add(p19VarRestore);
            }
            return new r19(arrayList);
        }
    }

    public static final class r0 extends ah8 implements wm6<q3e, sch, Object> {
        public static final r0 a = new r0();

        public r0() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @dza sch schVar) {
            return r3e.save(schVar.getVerbatim());
        }
    }

    public static final class s extends ah8 implements wm6<q3e, p19, Object> {
        public static final s a = new s();

        public s() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @dza p19 p19Var) {
            return p19Var.toLanguageTag();
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$VerbatimTtsAnnotationSaver$2\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n93#2:542\n1#3:543\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$VerbatimTtsAnnotationSaver$2\n*L\n237#1:542\n237#1:543\n*E\n"})
    public static final class s0 extends ah8 implements gm6<Object, sch> {
        public static final s0 a = new s0();

        public s0() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final sch invoke(@dza Object obj) {
            String str = obj != null ? (String) obj : null;
            t08.checkNotNull(str);
            return new sch(str);
        }
    }

    public static final class t extends ah8 implements gm6<Object, p19> {
        public static final t a = new t();

        public t() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final p19 invoke(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            return new p19((String) obj);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [Saveable, Original] */
    public static final class u<Original, Saveable> implements mya<Original, Saveable> {
        public final /* synthetic */ wm6<q3e, Original, Saveable> a;
        public final /* synthetic */ gm6<Saveable, Original> b;

        /* JADX WARN: Multi-variable type inference failed */
        public u(wm6<? super q3e, ? super Original, ? extends Saveable> wm6Var, gm6<? super Saveable, ? extends Original> gm6Var) {
            this.a = wm6Var;
            this.b = gm6Var;
        }

        @Override // defpackage.o3e
        @k1b
        public Original restore(@dza Saveable saveable) {
            return this.b.invoke(saveable);
        }

        @Override // defpackage.o3e
        @k1b
        public Saveable save(@dza q3e q3eVar, Original original) {
            return this.a.invoke(q3eVar, original);
        }
    }

    public static final class v extends ah8 implements wm6<q3e, kib, Object> {
        public static final v a = new v();

        public v() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Object invoke(q3e q3eVar, kib kibVar) {
            return m4099invokeUv8p0NA(q3eVar, kibVar.m2909unboximpl());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @k1b
        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
        public final Object m4099invokeUv8p0NA(@dza q3e q3eVar, long j) {
            return kib.m2896equalsimpl0(j, kib.b.m2914getUnspecifiedF1C5BW0()) ? Boolean.FALSE : t82.arrayListOf(r3e.save(Float.valueOf(kib.m2899getXimpl(j))), r3e.save(Float.valueOf(kib.m2900getYimpl(j))));
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$OffsetSaver$2\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n93#2:542\n1#3:543\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$OffsetSaver$2\n*L\n513#1:542\n513#1:543\n*E\n"})
    public static final class w extends ah8 implements gm6<Object, kib> {
        public static final w a = new w();

        public w() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        /* JADX INFO: renamed from: invoke-x-9fifI, reason: not valid java name and merged with bridge method [inline-methods] */
        public final kib invoke(@dza Object obj) {
            if (t08.areEqual(obj, Boolean.FALSE)) {
                return kib.m2888boximpl(kib.b.m2914getUnspecifiedF1C5BW0());
            }
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Float f = obj2 != null ? (Float) obj2 : null;
            t08.checkNotNull(f);
            float fFloatValue = f.floatValue();
            Object obj3 = list.get(1);
            Float f2 = obj3 != null ? (Float) obj3 : null;
            t08.checkNotNull(f2);
            return kib.m2888boximpl(oib.Offset(fFloatValue, f2.floatValue()));
        }
    }

    public static final class x extends ah8 implements wm6<q3e, rwb, Object> {
        public static final x a = new x();

        public x() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @dza rwb rwbVar) {
            return t82.arrayListOf(r3e.save(a1g.m0boximpl(rwbVar.m4232getTextAligne0LSkKk())), r3e.save(u1g.m4563boximpl(rwbVar.m4234getTextDirections_7Xco())), r3e.save(d7g.m1246boximpl(rwbVar.m4230getLineHeightXSAIIZE()), r3e.getSaver(d7g.b), q3eVar), r3e.save(rwbVar.getTextIndent(), r3e.getSaver(j4g.c), q3eVar));
        }
    }

    @p9f({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$ParagraphStyleSaver$2\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n93#2:542\n93#2:544\n62#2,2:546\n62#2,2:549\n1#3:543\n1#3:545\n1#3:548\n1#3:551\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$ParagraphStyleSaver$2\n*L\n297#1:542\n298#1:544\n299#1:546,2\n300#1:549,2\n297#1:543\n298#1:545\n299#1:548\n300#1:551\n*E\n"})
    public static final class y extends ah8 implements gm6<Object, rwb> {
        public static final y a = new y();

        public y() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final rwb invoke(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            a1g a1gVar = obj2 != null ? (a1g) obj2 : null;
            t08.checkNotNull(a1gVar);
            int iM6unboximpl = a1gVar.m6unboximpl();
            Object obj3 = list.get(1);
            u1g u1gVar = obj3 != null ? (u1g) obj3 : null;
            t08.checkNotNull(u1gVar);
            int iM4569unboximpl = u1gVar.m4569unboximpl();
            Object obj4 = list.get(2);
            o3e<d7g, Object> saver = r3e.getSaver(d7g.b);
            Boolean bool = Boolean.FALSE;
            d7g d7gVarRestore = ((!t08.areEqual(obj4, bool) || (saver instanceof mya)) && obj4 != null) ? saver.restore(obj4) : null;
            t08.checkNotNull(d7gVarRestore);
            long jM1265unboximpl = d7gVarRestore.m1265unboximpl();
            Object obj5 = list.get(3);
            o3e<j4g, Object> saver2 = r3e.getSaver(j4g.c);
            return new rwb(iM6unboximpl, iM4569unboximpl, jM1265unboximpl, ((!t08.areEqual(obj5, bool) || (saver2 instanceof mya)) && obj5 != null) ? saver2.restore(obj5) : null, (kgc) null, (kt8) null, 0, 0, (t5g) null, 496, (oo3) null);
        }
    }

    public static final class z extends ah8 implements wm6<q3e, dpe, Object> {
        public static final z a = new z();

        public z() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @dza dpe dpeVar) {
            return t82.arrayListOf(r3e.save(e92.m1574boximpl(dpeVar.m1466getColor0d7_KjU()), r3e.getSaver(e92.b), q3eVar), r3e.save(kib.m2888boximpl(dpeVar.m1467getOffsetF1C5BW0()), r3e.getSaver(kib.b), q3eVar), r3e.save(Float.valueOf(dpeVar.getBlurRadius())));
        }
    }

    private static final <Original, Saveable> mya<Original, Saveable> NonNullValueClassSaver(wm6<? super q3e, ? super Original, ? extends Saveable> wm6Var, gm6<? super Saveable, ? extends Original> gm6Var) {
        return new u(wm6Var, gm6Var);
    }

    @dza
    public static final o3e<iz, Object> getAnnotatedStringSaver() {
        return a;
    }

    private static /* synthetic */ void getAnnotationRangeSaver$annotations() {
    }

    @dza
    public static final o3e<rwb, Object> getParagraphStyleSaver() {
        return h;
    }

    @dza
    public static final o3e<o1g, Object> getSaver(@dza o1g.a aVar) {
        return k;
    }

    @dza
    public static final o3e<eaf, Object> getSpanStyleSaver() {
        return i;
    }

    @dza
    public static final o3e<n5g, Object> getTextLinkStylesSaver() {
        return j;
    }

    private static /* synthetic */ void getUrlAnnotationSaver$annotations() {
    }

    public static final /* synthetic */ <T extends o3e<Original, Saveable>, Original, Saveable, Result> Result restore(Saveable saveable, T t2) {
        if ((t08.areEqual(saveable, Boolean.FALSE) && !(t2 instanceof mya)) || saveable == null) {
            return null;
        }
        Result result = (Result) t2.restore(saveable);
        t08.reifiedOperationMarker(1, "Result");
        return result;
    }

    @dza
    public static final <T extends o3e<Original, Saveable>, Original, Saveable> Object save(@k1b Original original, @dza T t2, @dza q3e q3eVar) {
        Object objSave;
        return (original == null || (objSave = t2.save(q3eVar, original)) == null) ? Boolean.FALSE : objSave;
    }

    @dza
    public static final o3e<b4g, Object> getSaver(@dza b4g.a aVar) {
        return l;
    }

    @k1b
    public static final <T> T save(@k1b T t2) {
        return t2;
    }

    @dza
    public static final o3e<j4g, Object> getSaver(@dza j4g.a aVar) {
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ <Result> Result restore(Object obj) {
        if (obj == 0) {
            return null;
        }
        t08.reifiedOperationMarker(1, "Result");
        return obj;
    }

    @dza
    public static final o3e<rd6, Object> getSaver(@dza rd6.a aVar) {
        return n;
    }

    @dza
    public static final o3e<et0, Object> getSaver(@dza et0.a aVar) {
        return o;
    }

    @dza
    public static final o3e<e6g, Object> getSaver(@dza e6g.a aVar) {
        return p;
    }

    @dza
    public static final o3e<dpe, Object> getSaver(@dza dpe.a aVar) {
        return q;
    }

    @dza
    public static final o3e<e92, Object> getSaver(@dza e92.a aVar) {
        return r;
    }

    @dza
    public static final o3e<d7g, Object> getSaver(@dza d7g.a aVar) {
        return s;
    }

    @dza
    public static final o3e<kib, Object> getSaver(@dza kib.a aVar) {
        return t;
    }

    @dza
    public static final o3e<r19, Object> getSaver(@dza r19.a aVar) {
        return u;
    }

    @dza
    public static final o3e<p19, Object> getSaver(@dza p19.a aVar) {
        return v;
    }
}
