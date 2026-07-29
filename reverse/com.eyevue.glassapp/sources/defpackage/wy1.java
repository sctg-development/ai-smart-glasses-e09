package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nClassReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,205:1\n1567#2:206\n1598#2,4:207\n1261#2,4:211\n1246#2,4:217\n462#3:215\n412#3:216\n*S KotlinDebug\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference\n*L\n107#1:206\n107#1:207,4\n155#1:211,4\n163#1:217,4\n163#1:215\n163#1:216\n*E\n"})
public final class wy1 implements wb8<Object>, jy1 {

    @dza
    public static final a b = new a(null);

    @dza
    public static final Map<Class<? extends km6<?>>, Integer> c;

    @dza
    public static final HashMap<String, String> d;

    @dza
    public static final HashMap<String, String> e;

    @dza
    public static final HashMap<String, String> f;

    @dza
    public static final Map<String, String> m;

    @dza
    public final Class<?> a;

    @p9f({"SMAP\nClassReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n"})
    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @k1b
        public final String getClassQualifiedName(@dza Class<?> cls) {
            String str;
            t08.checkNotNullParameter(cls, "jClass");
            String str2 = null;
            if (cls.isAnonymousClass() || cls.isLocalClass()) {
                return null;
            }
            if (!cls.isArray()) {
                String str3 = (String) wy1.f.get(cls.getName());
                return str3 == null ? cls.getCanonicalName() : str3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) wy1.f.get(componentType.getName())) != null) {
                str2 = str + "Array";
            }
            return str2 == null ? c82.a : str2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
        
            if (r2 == null) goto L13;
         */
        @defpackage.k1b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String getClassSimpleName(@defpackage.dza java.lang.Class<?> r7) {
            /*
                r6 = this;
                java.lang.String r0 = "jClass"
                defpackage.t08.checkNotNullParameter(r7, r0)
                boolean r0 = r7.isAnonymousClass()
                r1 = 0
                if (r0 == 0) goto Le
                goto Lb3
            Le:
                boolean r0 = r7.isLocalClass()
                if (r0 == 0) goto L6a
                java.lang.String r0 = r7.getSimpleName()
                java.lang.reflect.Method r2 = r7.getEnclosingMethod()
                r3 = 2
                r4 = 36
                if (r2 == 0) goto L41
                defpackage.t08.checkNotNull(r0)
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r2 = r2.getName()
                r5.append(r2)
                r5.append(r4)
                java.lang.String r2 = r5.toString()
                java.lang.String r2 = defpackage.zlf.substringAfter$default(r0, r2, r1, r3, r1)
                if (r2 != 0) goto L3e
                goto L41
            L3e:
                r1 = r2
                goto Lb3
            L41:
                java.lang.reflect.Constructor r7 = r7.getEnclosingConstructor()
                if (r7 == 0) goto L62
                defpackage.t08.checkNotNull(r0)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r7 = r7.getName()
                r2.append(r7)
                r2.append(r4)
                java.lang.String r7 = r2.toString()
                java.lang.String r1 = defpackage.zlf.substringAfter$default(r0, r7, r1, r3, r1)
                goto Lb3
            L62:
                defpackage.t08.checkNotNull(r0)
                java.lang.String r1 = defpackage.zlf.substringAfter$default(r0, r4, r1, r3, r1)
                goto Lb3
            L6a:
                boolean r0 = r7.isArray()
                if (r0 == 0) goto L9e
                java.lang.Class r7 = r7.getComponentType()
                boolean r0 = r7.isPrimitive()
                java.lang.String r2 = "Array"
                if (r0 == 0) goto L9b
                java.util.Map r0 = defpackage.wy1.access$getSimpleNames$cp()
                java.lang.String r7 = r7.getName()
                java.lang.Object r7 = r0.get(r7)
                java.lang.String r7 = (java.lang.String) r7
                if (r7 == 0) goto L9b
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r7)
                r0.append(r2)
                java.lang.String r1 = r0.toString()
            L9b:
                if (r1 != 0) goto Lb3
                goto L3e
            L9e:
                java.util.Map r0 = defpackage.wy1.access$getSimpleNames$cp()
                java.lang.String r1 = r7.getName()
                java.lang.Object r0 = r0.get(r1)
                r1 = r0
                java.lang.String r1 = (java.lang.String) r1
                if (r1 != 0) goto Lb3
                java.lang.String r1 = r7.getSimpleName()
            Lb3:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: wy1.a.getClassSimpleName(java.lang.Class):java.lang.String");
        }

        public final boolean isInstance(@k1b Object obj, @dza Class<?> cls) {
            t08.checkNotNullParameter(cls, "jClass");
            Map map = wy1.c;
            t08.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
            Integer num = (Integer) map.get(cls);
            if (num != null) {
                return kug.isFunctionOfArity(obj, num.intValue());
            }
            if (cls.isPrimitive()) {
                cls = pa8.getJavaObjectType(pa8.getKotlinClass(cls));
            }
            return cls.isInstance(obj);
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        List listListOf = t82.listOf((Object[]) new Class[]{dm6.class, gm6.class, wm6.class, an6.class, en6.class, hn6.class, kn6.class, nn6.class, qn6.class, tn6.class, em6.class, hm6.class, jm6.class, lm6.class, mm6.class, nm6.class, om6.class, pm6.class, qm6.class, rm6.class, tm6.class, um6.class, vm6.class});
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(listListOf, 10));
        int i = 0;
        for (Object obj : listListOf) {
            int i2 = i + 1;
            if (i < 0) {
                t82.throwIndexOverflow();
            }
            arrayList.add(rtg.to((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        c = pg9.toMap(arrayList);
        HashMap<String, String> map = new HashMap<>();
        map.put(svg.b.f, "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put(svg.b.c, "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        d = map;
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        e = map2;
        HashMap<String, String> map3 = new HashMap<>();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        t08.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            t08.checkNotNull(str);
            sb.append(zlf.substringAfterLast$default(str, jo7.c, (String) null, 2, (Object) null));
            sb.append("CompanionObject");
            zvb zvbVar = rtg.to(sb.toString(), str + ".Companion");
            map3.put(zvbVar.getFirst(), zvbVar.getSecond());
        }
        for (Map.Entry<Class<? extends km6<?>>, Integer> entry : c.entrySet()) {
            map3.put(entry.getKey().getName(), "kotlin.Function" + entry.getValue().intValue());
        }
        f = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(og9.mapCapacity(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            Object key = entry2.getKey();
            String str2 = (String) entry2.getValue();
            t08.checkNotNull(str2);
            linkedHashMap.put(key, zlf.substringAfterLast$default(str2, jo7.c, (String) null, 2, (Object) null));
        }
        m = linkedHashMap;
    }

    public wy1(@dza Class<?> cls) {
        t08.checkNotNullParameter(cls, "jClass");
        this.a = cls;
    }

    private final Void error() {
        throw new eg8();
    }

    @nxe(version = "1.3")
    public static /* synthetic */ void getSealedSubclasses$annotations() {
    }

    @nxe(version = "1.1")
    public static /* synthetic */ void getSupertypes$annotations() {
    }

    @nxe(version = "1.1")
    public static /* synthetic */ void getTypeParameters$annotations() {
    }

    @nxe(version = "1.1")
    public static /* synthetic */ void getVisibility$annotations() {
    }

    @nxe(version = "1.1")
    public static /* synthetic */ void isAbstract$annotations() {
    }

    @nxe(version = "1.1")
    public static /* synthetic */ void isCompanion$annotations() {
    }

    @nxe(version = "1.1")
    public static /* synthetic */ void isData$annotations() {
    }

    @nxe(version = "1.1")
    public static /* synthetic */ void isFinal$annotations() {
    }

    @nxe(version = "1.4")
    public static /* synthetic */ void isFun$annotations() {
    }

    @nxe(version = "1.1")
    public static /* synthetic */ void isInner$annotations() {
    }

    @nxe(version = "1.1")
    public static /* synthetic */ void isOpen$annotations() {
    }

    @nxe(version = "1.1")
    public static /* synthetic */ void isSealed$annotations() {
    }

    @nxe(version = "1.5")
    public static /* synthetic */ void isValue$annotations() {
    }

    @Override // defpackage.wb8
    public boolean equals(@k1b Object obj) {
        return (obj instanceof wy1) && t08.areEqual(pa8.getJavaObjectType(this), pa8.getJavaObjectType((wb8) obj));
    }

    @Override // defpackage.ub8
    @dza
    public List<Annotation> getAnnotations() {
        error();
        throw new bg8();
    }

    @Override // defpackage.wb8
    @dza
    public Collection<bc8<Object>> getConstructors() {
        error();
        throw new bg8();
    }

    @Override // defpackage.jy1
    @dza
    public Class<?> getJClass() {
        return this.a;
    }

    @Override // defpackage.wb8, defpackage.ac8
    @dza
    public Collection<vb8<?>> getMembers() {
        error();
        throw new bg8();
    }

    @Override // defpackage.wb8
    @dza
    public Collection<wb8<?>> getNestedClasses() {
        error();
        throw new bg8();
    }

    @Override // defpackage.wb8
    @k1b
    public Object getObjectInstance() {
        error();
        throw new bg8();
    }

    @Override // defpackage.wb8
    @k1b
    public String getQualifiedName() {
        return b.getClassQualifiedName(getJClass());
    }

    @Override // defpackage.wb8
    @dza
    public List<wb8<? extends Object>> getSealedSubclasses() {
        error();
        throw new bg8();
    }

    @Override // defpackage.wb8
    @k1b
    public String getSimpleName() {
        return b.getClassSimpleName(getJClass());
    }

    @Override // defpackage.wb8
    @dza
    public List<uc8> getSupertypes() {
        error();
        throw new bg8();
    }

    @Override // defpackage.wb8
    @dza
    public List<wc8> getTypeParameters() {
        error();
        throw new bg8();
    }

    @Override // defpackage.wb8
    @k1b
    public ad8 getVisibility() {
        error();
        throw new bg8();
    }

    @Override // defpackage.wb8
    public int hashCode() {
        return pa8.getJavaObjectType(this).hashCode();
    }

    @Override // defpackage.wb8
    public boolean isAbstract() {
        error();
        throw new bg8();
    }

    @Override // defpackage.wb8
    public boolean isCompanion() {
        error();
        throw new bg8();
    }

    @Override // defpackage.wb8
    public boolean isData() {
        error();
        throw new bg8();
    }

    @Override // defpackage.wb8
    public boolean isFinal() {
        error();
        throw new bg8();
    }

    @Override // defpackage.wb8
    public boolean isFun() {
        error();
        throw new bg8();
    }

    @Override // defpackage.wb8
    public boolean isInner() {
        error();
        throw new bg8();
    }

    @Override // defpackage.wb8
    @nxe(version = "1.1")
    public boolean isInstance(@k1b Object obj) {
        return b.isInstance(obj, getJClass());
    }

    @Override // defpackage.wb8
    public boolean isOpen() {
        error();
        throw new bg8();
    }

    @Override // defpackage.wb8
    public boolean isSealed() {
        error();
        throw new bg8();
    }

    @Override // defpackage.wb8
    public boolean isValue() {
        error();
        throw new bg8();
    }

    @dza
    public String toString() {
        return getJClass() + sdd.b;
    }
}
