package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class yee {

    @dza
    public static final yee a = new yee();

    @dza
    public static final cfe<List<String>> b = afe.AccessibilityKey("ContentDescription", b.a);

    @dza
    public static final cfe<String> c = afe.AccessibilityKey("StateDescription");

    @dza
    public static final cfe<nwc> d = afe.AccessibilityKey("ProgressBarRangeInfo");

    @dza
    public static final cfe<String> e = afe.AccessibilityKey("PaneTitle", g.a);

    @dza
    public static final cfe<u1h> f = afe.AccessibilityKey("SelectableGroup");

    @dza
    public static final cfe<e82> g = afe.AccessibilityKey("CollectionInfo");

    @dza
    public static final cfe<g82> h = afe.AccessibilityKey("CollectionItemInfo");

    @dza
    public static final cfe<u1h> i = afe.AccessibilityKey("Heading");

    @dza
    public static final cfe<u1h> j = afe.AccessibilityKey("Disabled");

    @dza
    public static final cfe<wy8> k = afe.AccessibilityKey("LiveRegion");

    @dza
    public static final cfe<Boolean> l = afe.AccessibilityKey("Focused");

    @dza
    public static final cfe<Boolean> m = afe.AccessibilityKey("IsTraversalGroup");

    @dza
    public static final cfe<u1h> n = new cfe<>("InvisibleToUser", d.a);

    @dza
    public static final cfe<vw2> o = new cfe<>("ContentType", c.a);

    @dza
    public static final cfe<kv2> p = new cfe<>("ContentDataType", a.a);

    @dza
    public static final cfe<Float> q = afe.AccessibilityKey("TraversalIndex", k.a);

    @dza
    public static final cfe<p8e> r = afe.AccessibilityKey("HorizontalScrollAxisRange");

    @dza
    public static final cfe<p8e> s = afe.AccessibilityKey("VerticalScrollAxisRange");

    @dza
    public static final cfe<u1h> t = afe.AccessibilityKey("IsPopup", f.a);

    @dza
    public static final cfe<u1h> u = afe.AccessibilityKey("IsDialog", e.a);

    @dza
    public static final cfe<asd> v = afe.AccessibilityKey("Role", h.a);

    @dza
    public static final cfe<String> w = new cfe<>("TestTag", false, i.a);

    @dza
    public static final cfe<List<iz>> x = afe.AccessibilityKey("Text", j.a);

    @dza
    public static final cfe<iz> y = new cfe<>("TextSubstitution", null, 2, null);

    @dza
    public static final cfe<Boolean> z = new cfe<>("IsShowingTextSubstitution", null, 2, null);

    @dza
    public static final cfe<iz> A = afe.AccessibilityKey("EditableText");

    @dza
    public static final cfe<e6g> B = afe.AccessibilityKey("TextSelectionRange");

    @dza
    public static final cfe<sj7> C = afe.AccessibilityKey("ImeAction");

    @dza
    public static final cfe<Boolean> D = afe.AccessibilityKey("Selected");

    @dza
    public static final cfe<ydg> E = afe.AccessibilityKey("ToggleableState");

    @dza
    public static final cfe<u1h> F = afe.AccessibilityKey("Password");

    @dza
    public static final cfe<String> G = afe.AccessibilityKey("Error");

    @dza
    public static final cfe<gm6<Object, Integer>> H = new cfe<>("IndexForKey", null, 2, null);

    @dza
    public static final cfe<Boolean> I = new cfe<>("IsEditable", null, 2, null);

    @dza
    public static final cfe<Integer> J = new cfe<>("MaxTextLength", null, 2, null);
    public static final int K = 8;

    public static final class a extends ah8 implements wm6<kv2, kv2, kv2> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ kv2 invoke(kv2 kv2Var, kv2 kv2Var2) {
            return m5422invokex33U9Dw(kv2Var, kv2Var2.m2991unboximpl());
        }

        @k1b
        /* JADX INFO: renamed from: invoke-x33U9Dw, reason: not valid java name */
        public final kv2 m5422invokex33U9Dw(@k1b kv2 kv2Var, int i) {
            return kv2Var;
        }
    }

    @p9f({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsProperties$ContentDescription$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1617:1\n1#2:1618\n*E\n"})
    public static final class b extends ah8 implements wm6<List<? extends String>, List<? extends String>, List<? extends String>> {
        public static final b a = new b();

        public b() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ List<? extends String> invoke(List<? extends String> list, List<? extends String> list2) {
            return invoke2((List<String>) list, (List<String>) list2);
        }

        @k1b
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final List<String> invoke2(@k1b List<String> list, @dza List<String> list2) {
            List<String> mutableList;
            if (list == null || (mutableList = d92.toMutableList((Collection) list)) == null) {
                return list2;
            }
            mutableList.addAll(list2);
            return mutableList;
        }
    }

    public static final class c extends ah8 implements wm6<vw2, vw2, vw2> {
        public static final c a = new c();

        public c() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final vw2 invoke(@k1b vw2 vw2Var, @dza vw2 vw2Var2) {
            return vw2Var;
        }
    }

    public static final class d extends ah8 implements wm6<u1h, u1h, u1h> {
        public static final d a = new d();

        public d() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final u1h invoke(@k1b u1h u1hVar, @dza u1h u1hVar2) {
            return u1hVar;
        }
    }

    public static final class e extends ah8 implements wm6<u1h, u1h, u1h> {
        public static final e a = new e();

        public e() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final u1h invoke(@k1b u1h u1hVar, @dza u1h u1hVar2) {
            throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
        }
    }

    public static final class f extends ah8 implements wm6<u1h, u1h, u1h> {
        public static final f a = new f();

        public f() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final u1h invoke(@k1b u1h u1hVar, @dza u1h u1hVar2) {
            throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
        }
    }

    public static final class g extends ah8 implements wm6<String, String, String> {
        public static final g a = new g();

        public g() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final String invoke(@k1b String str, @dza String str2) {
            throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
        }
    }

    public static final class h extends ah8 implements wm6<asd, asd, asd> {
        public static final h a = new h();

        public h() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ asd invoke(asd asdVar, asd asdVar2) {
            return m5423invokeqtAw6s(asdVar, asdVar2.m770unboximpl());
        }

        @k1b
        /* JADX INFO: renamed from: invoke-qtA-w6s, reason: not valid java name */
        public final asd m5423invokeqtAw6s(@k1b asd asdVar, int i) {
            return asdVar;
        }
    }

    public static final class i extends ah8 implements wm6<String, String, String> {
        public static final i a = new i();

        public i() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final String invoke(@k1b String str, @dza String str2) {
            return str;
        }
    }

    @p9f({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsProperties$Text$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1617:1\n1#2:1618\n*E\n"})
    public static final class j extends ah8 implements wm6<List<? extends iz>, List<? extends iz>, List<? extends iz>> {
        public static final j a = new j();

        public j() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ List<? extends iz> invoke(List<? extends iz> list, List<? extends iz> list2) {
            return invoke2((List<iz>) list, (List<iz>) list2);
        }

        @k1b
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final List<iz> invoke2(@k1b List<iz> list, @dza List<iz> list2) {
            List<iz> mutableList;
            if (list == null || (mutableList = d92.toMutableList((Collection) list)) == null) {
                return list2;
            }
            mutableList.addAll(list2);
            return mutableList;
        }
    }

    public static final class k extends ah8 implements wm6<Float, Float, Float> {
        public static final k a = new k();

        public k() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Float invoke(Float f, Float f2) {
            return invoke(f, f2.floatValue());
        }

        @k1b
        public final Float invoke(@k1b Float f, float f2) {
            return f;
        }
    }

    private yee() {
    }

    @o55
    public static /* synthetic */ void getInvisibleToUser$annotations() {
    }

    @qz3(message = "Use `isTraversalGroup` instead.", replaceWith = @bkd(expression = "IsTraversalGroup", imports = {}))
    public static /* synthetic */ void getIsContainer$annotations() {
    }

    @dza
    public final cfe<e82> getCollectionInfo() {
        return g;
    }

    @dza
    public final cfe<g82> getCollectionItemInfo() {
        return h;
    }

    @dza
    public final cfe<kv2> getContentDataType$ui_release() {
        return p;
    }

    @dza
    public final cfe<List<String>> getContentDescription() {
        return b;
    }

    @dza
    public final cfe<vw2> getContentType$ui_release() {
        return o;
    }

    @dza
    public final cfe<u1h> getDisabled() {
        return j;
    }

    @dza
    public final cfe<iz> getEditableText() {
        return A;
    }

    @dza
    public final cfe<String> getError() {
        return G;
    }

    @dza
    public final cfe<Boolean> getFocused() {
        return l;
    }

    @dza
    public final cfe<u1h> getHeading() {
        return i;
    }

    @dza
    public final cfe<p8e> getHorizontalScrollAxisRange() {
        return r;
    }

    @dza
    public final cfe<sj7> getImeAction() {
        return C;
    }

    @dza
    public final cfe<gm6<Object, Integer>> getIndexForKey() {
        return H;
    }

    @dza
    public final cfe<u1h> getInvisibleToUser() {
        return n;
    }

    @dza
    public final cfe<Boolean> getIsContainer() {
        return m;
    }

    @dza
    public final cfe<u1h> getIsDialog() {
        return u;
    }

    @dza
    public final cfe<Boolean> getIsEditable() {
        return I;
    }

    @dza
    public final cfe<u1h> getIsPopup() {
        return t;
    }

    @dza
    public final cfe<Boolean> getIsShowingTextSubstitution() {
        return z;
    }

    @dza
    public final cfe<Boolean> getIsTraversalGroup() {
        return m;
    }

    @dza
    public final cfe<wy8> getLiveRegion() {
        return k;
    }

    @dza
    public final cfe<Integer> getMaxTextLength() {
        return J;
    }

    @dza
    public final cfe<String> getPaneTitle() {
        return e;
    }

    @dza
    public final cfe<u1h> getPassword() {
        return F;
    }

    @dza
    public final cfe<nwc> getProgressBarRangeInfo() {
        return d;
    }

    @dza
    public final cfe<asd> getRole() {
        return v;
    }

    @dza
    public final cfe<u1h> getSelectableGroup() {
        return f;
    }

    @dza
    public final cfe<Boolean> getSelected() {
        return D;
    }

    @dza
    public final cfe<String> getStateDescription() {
        return c;
    }

    @dza
    public final cfe<String> getTestTag() {
        return w;
    }

    @dza
    public final cfe<List<iz>> getText() {
        return x;
    }

    @dza
    public final cfe<e6g> getTextSelectionRange() {
        return B;
    }

    @dza
    public final cfe<iz> getTextSubstitution() {
        return y;
    }

    @dza
    public final cfe<ydg> getToggleableState() {
        return E;
    }

    @dza
    public final cfe<Float> getTraversalIndex() {
        return q;
    }

    @dza
    public final cfe<p8e> getVerticalScrollAxisRange() {
        return s;
    }
}
