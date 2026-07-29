package defpackage;

import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nTypesJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/TypesJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,230:1\n1#2:231\n1557#3:232\n1628#3,3:233\n1557#3:236\n1628#3,3:237\n1557#3:240\n1628#3,3:241\n*S KotlinDebug\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/TypesJVMKt\n*L\n69#1:232\n69#1:233,3\n71#1:236\n71#1:237,3\n77#1:240\n77#1:241,3\n*E\n"})
public final class qwg {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[zc8.values().length];
            try {
                iArr[zc8.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[zc8.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[zc8.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public /* synthetic */ class b extends eo6 implements gm6<Class<?>, Class<?>> {
        public static final b a = new b();

        public b() {
            super(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);
        }

        @Override // defpackage.gm6
        public final Class<?> invoke(Class<?> cls) {
            t08.checkNotNullParameter(cls, "p0");
            return cls.getComponentType();
        }
    }

    public static /* synthetic */ Type a(uc8 uc8Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return computeJavaType(uc8Var, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @l65
    public static final Type computeJavaType(uc8 uc8Var, boolean z) {
        zb8 classifier = uc8Var.getClassifier();
        if (classifier instanceof wc8) {
            return new lvg((wc8) classifier);
        }
        if (!(classifier instanceof wb8)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + uc8Var);
        }
        wb8 wb8Var = (wb8) classifier;
        Class javaObjectType = z ? pa8.getJavaObjectType(wb8Var) : pa8.getJavaClass(wb8Var);
        List<xc8> arguments = uc8Var.getArguments();
        if (arguments.isEmpty()) {
            return javaObjectType;
        }
        if (!javaObjectType.isArray()) {
            return createPossiblyInnerType(javaObjectType, arguments);
        }
        if (javaObjectType.getComponentType().isPrimitive()) {
            return javaObjectType;
        }
        xc8 xc8Var = (xc8) d92.singleOrNull((List) arguments);
        if (xc8Var == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + uc8Var);
        }
        zc8 zc8VarComponent1 = xc8Var.component1();
        uc8 uc8VarComponent2 = xc8Var.component2();
        int i = zc8VarComponent1 == null ? -1 : a.a[zc8VarComponent1.ordinal()];
        if (i == -1 || i == 1) {
            return javaObjectType;
        }
        if (i != 2 && i != 3) {
            throw new ixa();
        }
        t08.checkNotNull(uc8VarComponent2);
        Type typeA = a(uc8VarComponent2, false, 1, null);
        return typeA instanceof Class ? javaObjectType : new qq6(typeA);
    }

    @l65
    private static final Type createPossiblyInnerType(Class<?> cls, List<xc8> list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            List<xc8> list2 = list;
            ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(getJavaType((xc8) it.next()));
            }
            return new xyb(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            List<xc8> list3 = list;
            ArrayList arrayList2 = new ArrayList(u82.collectionSizeOrDefault(list3, 10));
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(getJavaType((xc8) it2.next()));
            }
            return new xyb(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        Type typeCreatePossiblyInnerType = createPossiblyInnerType(declaringClass, list.subList(length, list.size()));
        List<xc8> listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(u82.collectionSizeOrDefault(listSubList, 10));
        Iterator<T> it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(getJavaType((xc8) it3.next()));
        }
        return new xyb(cls, typeCreatePossiblyInnerType, arrayList3);
    }

    @dza
    public static final Type getJavaType(@dza uc8 uc8Var) {
        Type javaType;
        t08.checkNotNullParameter(uc8Var, "<this>");
        return (!(uc8Var instanceof vc8) || (javaType = ((vc8) uc8Var).getJavaType()) == null) ? a(uc8Var, false, 1, null) : javaType;
    }

    @l65
    @zb9
    @nxe(version = "1.4")
    public static /* synthetic */ void getJavaType$annotations(uc8 uc8Var) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String typeToString(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            String name = cls.getName();
            t08.checkNotNullExpressionValue(name, "getName(...)");
            return name;
        }
        yfe yfeVarGenerateSequence = kge.generateSequence(type, b.a);
        return ((Class) xge.last(yfeVarGenerateSequence)).getName() + ulf.repeat(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, xge.count(yfeVarGenerateSequence));
    }

    @l65
    private static /* synthetic */ void getJavaType$annotations(xc8 xc8Var) {
    }

    private static final Type getJavaType(xc8 xc8Var) {
        zc8 variance = xc8Var.getVariance();
        if (variance == null) {
            return msh.c.getSTAR();
        }
        uc8 type = xc8Var.getType();
        t08.checkNotNull(type);
        int i = a.a[variance.ordinal()];
        if (i == 1) {
            return new msh(null, computeJavaType(type, true));
        }
        if (i == 2) {
            return computeJavaType(type, true);
        }
        if (i == 3) {
            return new msh(computeJavaType(type, true), null);
        }
        throw new ixa();
    }
}
