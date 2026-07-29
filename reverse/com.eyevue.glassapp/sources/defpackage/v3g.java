package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class v3g {
    public static final int e = 0;

    @dza
    public final iz a;
    public final long b;

    @k1b
    public final e6g c;

    @dza
    public static final c d = new c(null);

    @dza
    public static final o3e<v3g, Object> f = p3e.Saver(a.a, b.a);

    public static final class a extends ah8 implements wm6<q3e, v3g, Object> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, @dza v3g v3gVar) {
            return t82.arrayListOf(r3e.save(v3gVar.getAnnotatedString(), r3e.getAnnotatedStringSaver(), q3eVar), r3e.save(e6g.m1541boximpl(v3gVar.m4833getSelectiond9O1mEE()), r3e.getSaver(e6g.b), q3eVar));
        }
    }

    @p9f({"SMAP\nTextFieldValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldValue.kt\nandroidx/compose/ui/text/input/TextFieldValue$Companion$Saver$2\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,202:1\n62#2,2:203\n62#2,2:206\n1#3:205\n1#3:208\n*S KotlinDebug\n*F\n+ 1 TextFieldValue.kt\nandroidx/compose/ui/text/input/TextFieldValue$Companion$Saver$2\n*L\n168#1:203,2\n169#1:206,2\n168#1:205\n169#1:208\n*E\n"})
    public static final class b extends ah8 implements gm6<Object, v3g> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final v3g invoke(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            o3e<iz, Object> annotatedStringSaver = r3e.getAnnotatedStringSaver();
            Boolean bool = Boolean.FALSE;
            e6g e6gVarRestore = null;
            iz izVarRestore = ((!t08.areEqual(obj2, bool) || (annotatedStringSaver instanceof mya)) && obj2 != null) ? annotatedStringSaver.restore(obj2) : null;
            t08.checkNotNull(izVarRestore);
            Object obj3 = list.get(1);
            o3e<e6g, Object> saver = r3e.getSaver(e6g.b);
            if ((!t08.areEqual(obj3, bool) || (saver instanceof mya)) && obj3 != null) {
                e6gVarRestore = saver.restore(obj3);
            }
            t08.checkNotNull(e6gVarRestore);
            return new v3g(izVarRestore, e6gVarRestore.m1557unboximpl(), (e6g) null, 4, (oo3) null);
        }
    }

    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        @dza
        public final o3e<v3g, Object> getSaver() {
            return v3g.f;
        }

        private c() {
        }
    }

    public /* synthetic */ v3g(iz izVar, long j, e6g e6gVar, oo3 oo3Var) {
        this(izVar, j, e6gVar);
    }

    /* JADX INFO: renamed from: copy-3r_uNRQ$default, reason: not valid java name */
    public static /* synthetic */ v3g m4828copy3r_uNRQ$default(v3g v3gVar, iz izVar, long j, e6g e6gVar, int i, Object obj) {
        if ((i & 1) != 0) {
            izVar = v3gVar.a;
        }
        if ((i & 2) != 0) {
            j = v3gVar.b;
        }
        if ((i & 4) != 0) {
            e6gVar = v3gVar.c;
        }
        return v3gVar.m4830copy3r_uNRQ(izVar, j, e6gVar);
    }

    @dza
    /* JADX INFO: renamed from: copy-3r_uNRQ, reason: not valid java name */
    public final v3g m4830copy3r_uNRQ(@dza iz izVar, long j, @k1b e6g e6gVar) {
        return new v3g(izVar, j, e6gVar, (oo3) null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v3g)) {
            return false;
        }
        v3g v3gVar = (v3g) obj;
        return e6g.m1546equalsimpl0(this.b, v3gVar.b) && t08.areEqual(this.c, v3gVar.c) && t08.areEqual(this.a, v3gVar.a);
    }

    @dza
    public final iz getAnnotatedString() {
        return this.a;
    }

    @k1b
    /* JADX INFO: renamed from: getComposition-MzsxiRA, reason: not valid java name */
    public final e6g m4832getCompositionMzsxiRA() {
        return this.c;
    }

    /* JADX INFO: renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m4833getSelectiond9O1mEE() {
        return this.b;
    }

    @dza
    public final String getText() {
        return this.a.getText();
    }

    public int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + e6g.m1554hashCodeimpl(this.b)) * 31;
        e6g e6gVar = this.c;
        return iHashCode + (e6gVar != null ? e6g.m1554hashCodeimpl(e6gVar.m1557unboximpl()) : 0);
    }

    @dza
    public String toString() {
        return "TextFieldValue(text='" + ((Object) this.a) + "', selection=" + ((Object) e6g.m1556toStringimpl(this.b)) + ", composition=" + this.c + ')';
    }

    public /* synthetic */ v3g(String str, long j, e6g e6gVar, oo3 oo3Var) {
        this(str, j, e6gVar);
    }

    @dza
    /* JADX INFO: renamed from: copy-3r_uNRQ, reason: not valid java name */
    public final v3g m4831copy3r_uNRQ(@dza String str, long j, @k1b e6g e6gVar) {
        return new v3g(new iz(str, null, null, 6, null), j, e6gVar, (oo3) null);
    }

    private v3g(iz izVar, long j, e6g e6gVar) {
        this.a = izVar;
        this.b = f6g.m1768coerceIn8ffj60Q(j, 0, getText().length());
        this.c = e6gVar != null ? e6g.m1541boximpl(f6g.m1768coerceIn8ffj60Q(e6gVar.m1557unboximpl(), 0, getText().length())) : null;
    }

    /* JADX INFO: renamed from: copy-3r_uNRQ$default, reason: not valid java name */
    public static /* synthetic */ v3g m4829copy3r_uNRQ$default(v3g v3gVar, String str, long j, e6g e6gVar, int i, Object obj) {
        if ((i & 2) != 0) {
            j = v3gVar.b;
        }
        if ((i & 4) != 0) {
            e6gVar = v3gVar.c;
        }
        return v3gVar.m4831copy3r_uNRQ(str, j, e6gVar);
    }

    public /* synthetic */ v3g(iz izVar, long j, e6g e6gVar, int i, oo3 oo3Var) {
        this(izVar, (i & 2) != 0 ? e6g.b.m1558getZerod9O1mEE() : j, (i & 4) != 0 ? null : e6gVar, (oo3) null);
    }

    public /* synthetic */ v3g(String str, long j, e6g e6gVar, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? e6g.b.m1558getZerod9O1mEE() : j, (i & 4) != 0 ? null : e6gVar, (oo3) null);
    }

    private v3g(String str, long j, e6g e6gVar) {
        this(new iz(str, null, null, 6, null), j, e6gVar, (oo3) null);
    }
}
