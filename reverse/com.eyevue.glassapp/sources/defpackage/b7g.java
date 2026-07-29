package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class b7g {
    public static final int j = 0;
    public final int a;

    @dza
    public final String b;

    @dza
    public final String c;
    public final long d;
    public final long e;
    public final long f;
    public final boolean g;

    @dza
    public final a2g h;

    @dza
    public static final b i = new b(null);

    @dza
    public static final o3e<b7g, Object> k = new a();

    public static final class a implements o3e<b7g, Object> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.o3e
        @dza
        public b7g restore(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            t08.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj2).intValue();
            Object obj3 = list.get(1);
            t08.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj3;
            Object obj4 = list.get(2);
            t08.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
            String str2 = (String) obj4;
            Object obj5 = list.get(3);
            t08.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue2 = ((Integer) obj5).intValue();
            Object obj6 = list.get(4);
            t08.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Int");
            long jTextRange = f6g.TextRange(iIntValue2, ((Integer) obj6).intValue());
            Object obj7 = list.get(5);
            t08.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue3 = ((Integer) obj7).intValue();
            Object obj8 = list.get(6);
            t08.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Int");
            long jTextRange2 = f6g.TextRange(iIntValue3, ((Integer) obj8).intValue());
            Object obj9 = list.get(7);
            t08.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.Long");
            return new b7g(iIntValue, str, str2, jTextRange, jTextRange2, ((Long) obj9).longValue(), false, 64, null);
        }

        @Override // defpackage.o3e
        @dza
        public Object save(@dza q3e q3eVar, @dza b7g b7gVar) {
            return t82.listOf(Integer.valueOf(b7gVar.getIndex()), b7gVar.getPreText(), b7gVar.getPostText(), Integer.valueOf(e6g.m1553getStartimpl(b7gVar.m875getPreSelectiond9O1mEE())), Integer.valueOf(e6g.m1548getEndimpl(b7gVar.m875getPreSelectiond9O1mEE())), Integer.valueOf(e6g.m1553getStartimpl(b7gVar.m874getPostSelectiond9O1mEE())), Integer.valueOf(e6g.m1548getEndimpl(b7gVar.m874getPostSelectiond9O1mEE())), Long.valueOf(b7gVar.getTimeInMillis()));
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @dza
        public final o3e<b7g, Object> getSaver() {
            return b7g.k;
        }

        private b() {
        }
    }

    public /* synthetic */ b7g(int i2, String str, String str2, long j2, long j3, long j4, boolean z, oo3 oo3Var) {
        this(i2, str, str2, j2, j3, j4, z);
    }

    public final boolean getCanMerge() {
        return this.g;
    }

    @dza
    public final t1g getDeletionType() {
        if (this.h == a2g.Delete && e6g.m1547getCollapsedimpl(this.e)) {
            if (e6g.m1547getCollapsedimpl(this.d)) {
                return e6g.m1553getStartimpl(this.d) > e6g.m1553getStartimpl(this.e) ? t1g.Start : t1g.End;
            }
            return (e6g.m1553getStartimpl(this.d) == e6g.m1553getStartimpl(this.e) && e6g.m1553getStartimpl(this.d) == this.a) ? t1g.Inner : t1g.NotByUser;
        }
        return t1g.NotByUser;
    }

    public final int getIndex() {
        return this.a;
    }

    /* JADX INFO: renamed from: getPostSelection-d9O1mEE, reason: not valid java name */
    public final long m874getPostSelectiond9O1mEE() {
        return this.e;
    }

    @dza
    public final String getPostText() {
        return this.c;
    }

    /* JADX INFO: renamed from: getPreSelection-d9O1mEE, reason: not valid java name */
    public final long m875getPreSelectiond9O1mEE() {
        return this.d;
    }

    @dza
    public final String getPreText() {
        return this.b;
    }

    @dza
    public final a2g getTextEditType() {
        return this.h;
    }

    public final long getTimeInMillis() {
        return this.f;
    }

    private b7g(int i2, String str, String str2, long j2, long j3, long j4, boolean z) {
        this.a = i2;
        this.b = str;
        this.c = str2;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        this.g = z;
        if (str.length() == 0 && str2.length() == 0) {
            throw new IllegalArgumentException("Either pre or post text must not be empty");
        }
        this.h = (str.length() != 0 || str2.length() <= 0) ? (str.length() <= 0 || str2.length() != 0) ? a2g.Replace : a2g.Delete : a2g.Insert;
    }

    public /* synthetic */ b7g(int i2, String str, String str2, long j2, long j3, long j4, boolean z, int i3, oo3 oo3Var) {
        this(i2, str, str2, j2, j3, (i3 & 32) != 0 ? d1h.timeNowMillis() : j4, (i3 & 64) != 0 ? true : z, null);
    }
}
