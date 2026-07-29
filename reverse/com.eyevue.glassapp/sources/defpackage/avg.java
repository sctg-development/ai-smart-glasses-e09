package defpackage;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.4")
public final class avg implements uc8 {
    public static final int C = 4;

    @dza
    public static final a e = new a(null);
    public static final int f = 1;
    public static final int m = 2;

    @dza
    public final zb8 a;

    @dza
    public final List<xc8> b;

    @k1b
    public final uc8 c;
    public final int d;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {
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

    @nxe(version = "1.6")
    public avg(@dza zb8 zb8Var, @dza List<xc8> list, @k1b uc8 uc8Var, int i) {
        t08.checkNotNullParameter(zb8Var, "classifier");
        t08.checkNotNullParameter(list, "arguments");
        this.a = zb8Var;
        this.b = list;
        this.c = uc8Var;
        this.d = i;
    }

    private final String asString(boolean z) {
        String name;
        zb8 classifier = getClassifier();
        wb8 wb8Var = classifier instanceof wb8 ? (wb8) classifier : null;
        Class<?> javaClass = wb8Var != null ? pa8.getJavaClass(wb8Var) : null;
        if (javaClass == null) {
            name = getClassifier().toString();
        } else if ((this.d & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (javaClass.isArray()) {
            name = getArrayClassName(javaClass);
        } else if (z && javaClass.isPrimitive()) {
            zb8 classifier2 = getClassifier();
            t08.checkNotNull(classifier2, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = pa8.getJavaObjectType((wb8) classifier2).getName();
        } else {
            name = javaClass.getName();
        }
        String str = name + (getArguments().isEmpty() ? "" : d92.joinToString$default(getArguments(), ", ", "<", ">", 0, null, new gm6() { // from class: zug
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return avg.asString$lambda$0(this.a, (xc8) obj);
            }
        }, 24, null)) + (isMarkedNullable() ? "?" : "");
        uc8 uc8Var = this.c;
        if (!(uc8Var instanceof avg)) {
            return str;
        }
        String strAsString = ((avg) uc8Var).asString(true);
        if (t08.areEqual(strAsString, str)) {
            return str;
        }
        if (t08.areEqual(strAsString, str + '?')) {
            return str + '!';
        }
        return '(' + str + ".." + strAsString + ')';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence asString$lambda$0(avg avgVar, xc8 xc8Var) {
        t08.checkNotNullParameter(xc8Var, "it");
        return avgVar.asString(xc8Var);
    }

    private final String getArrayClassName(Class<?> cls) {
        if (t08.areEqual(cls, boolean[].class)) {
            return "kotlin.BooleanArray";
        }
        if (t08.areEqual(cls, char[].class)) {
            return "kotlin.CharArray";
        }
        if (t08.areEqual(cls, byte[].class)) {
            return "kotlin.ByteArray";
        }
        if (t08.areEqual(cls, short[].class)) {
            return "kotlin.ShortArray";
        }
        if (t08.areEqual(cls, int[].class)) {
            return "kotlin.IntArray";
        }
        if (t08.areEqual(cls, float[].class)) {
            return "kotlin.FloatArray";
        }
        if (t08.areEqual(cls, long[].class)) {
            return "kotlin.LongArray";
        }
        return t08.areEqual(cls, double[].class) ? "kotlin.DoubleArray" : c82.a;
    }

    @nxe(version = "1.6")
    public static /* synthetic */ void getFlags$kotlin_stdlib$annotations() {
    }

    @nxe(version = "1.6")
    public static /* synthetic */ void getPlatformTypeUpperBound$kotlin_stdlib$annotations() {
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof avg) {
            avg avgVar = (avg) obj;
            if (t08.areEqual(getClassifier(), avgVar.getClassifier()) && t08.areEqual(getArguments(), avgVar.getArguments()) && t08.areEqual(this.c, avgVar.c) && this.d == avgVar.d) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ub8
    @dza
    public List<Annotation> getAnnotations() {
        return t82.emptyList();
    }

    @Override // defpackage.uc8
    @dza
    public List<xc8> getArguments() {
        return this.b;
    }

    @Override // defpackage.uc8
    @dza
    public zb8 getClassifier() {
        return this.a;
    }

    public final int getFlags$kotlin_stdlib() {
        return this.d;
    }

    @k1b
    public final uc8 getPlatformTypeUpperBound$kotlin_stdlib() {
        return this.c;
    }

    public int hashCode() {
        return (((getClassifier().hashCode() * 31) + getArguments().hashCode()) * 31) + Integer.hashCode(this.d);
    }

    @Override // defpackage.uc8
    public boolean isMarkedNullable() {
        return (this.d & 1) != 0;
    }

    @dza
    public String toString() {
        return asString(false) + sdd.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public avg(@dza zb8 zb8Var, @dza List<xc8> list, boolean z) {
        this(zb8Var, list, null, z ? 1 : 0);
        t08.checkNotNullParameter(zb8Var, "classifier");
        t08.checkNotNullParameter(list, "arguments");
    }

    private final String asString(xc8 xc8Var) {
        String strValueOf;
        if (xc8Var.getVariance() == null) {
            return "*";
        }
        uc8 type = xc8Var.getType();
        avg avgVar = type instanceof avg ? (avg) type : null;
        if (avgVar == null || (strValueOf = avgVar.asString(true)) == null) {
            strValueOf = String.valueOf(xc8Var.getType());
        }
        zc8 variance = xc8Var.getVariance();
        int i = variance == null ? -1 : b.a[variance.ordinal()];
        if (i == 1) {
            return strValueOf;
        }
        if (i == 2) {
            return "in " + strValueOf;
        }
        if (i == 3) {
            return "out " + strValueOf;
        }
        throw new ixa();
    }
}
