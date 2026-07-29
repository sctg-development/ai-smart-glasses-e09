package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nTypeParameterReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeParameterReference.kt\nkotlin/jvm/internal/TypeParameterReference\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
@nxe(version = "1.4")
public final class qug implements wc8 {

    @dza
    public static final a f = new a(null);

    @k1b
    public final Object a;

    @dza
    public final String b;

    @dza
    public final zc8 c;
    public final boolean d;

    @k1b
    public volatile List<? extends uc8> e;

    public static final class a {

        /* JADX INFO: renamed from: qug$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0621a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[zc8.values().length];
                try {
                    iArr[zc8.INVARIANT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[zc8.IN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[zc8.OUT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final String toString(@dza wc8 wc8Var) {
            t08.checkNotNullParameter(wc8Var, "typeParameter");
            StringBuilder sb = new StringBuilder();
            int i = C0621a.a[wc8Var.getVariance().ordinal()];
            if (i == 1) {
                u1h u1hVar = u1h.a;
            } else if (i == 2) {
                sb.append("in ");
            } else {
                if (i != 3) {
                    throw new ixa();
                }
                sb.append("out ");
            }
            sb.append(wc8Var.getName());
            return sb.toString();
        }

        private a() {
        }
    }

    public qug(@k1b Object obj, @dza String str, @dza zc8 zc8Var, boolean z) {
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(zc8Var, "variance");
        this.a = obj;
        this.b = str;
        this.c = zc8Var;
        this.d = z;
    }

    public static /* synthetic */ void getUpperBounds$annotations() {
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof qug) {
            qug qugVar = (qug) obj;
            if (t08.areEqual(this.a, qugVar.a) && t08.areEqual(getName(), qugVar.getName())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.wc8
    @dza
    public String getName() {
        return this.b;
    }

    @Override // defpackage.wc8
    @dza
    public List<uc8> getUpperBounds() {
        List list = this.e;
        if (list != null) {
            return list;
        }
        List<uc8> listListOf = s82.listOf(sdd.nullableTypeOf(Object.class));
        this.e = listListOf;
        return listListOf;
    }

    @Override // defpackage.wc8
    @dza
    public zc8 getVariance() {
        return this.c;
    }

    public int hashCode() {
        Object obj = this.a;
        return ((obj != null ? obj.hashCode() : 0) * 31) + getName().hashCode();
    }

    @Override // defpackage.wc8
    public boolean isReified() {
        return this.d;
    }

    public final void setUpperBounds(@dza List<? extends uc8> list) {
        t08.checkNotNullParameter(list, "upperBounds");
        if (this.e == null) {
            this.e = list;
            return;
        }
        throw new IllegalStateException(("Upper bounds of type parameter '" + this + "' have already been initialized.").toString());
    }

    @dza
    public String toString() {
        return f.toString(this);
    }
}
