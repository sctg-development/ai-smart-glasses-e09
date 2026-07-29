package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nJsonNamesMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonNamesMap.kt\nkotlinx/serialization/json/internal/JsonNamesMapKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n808#2,11:153\n13409#3,2:164\n1#4:166\n*S KotlinDebug\n*F\n+ 1 JsonNamesMap.kt\nkotlinx/serialization/json/internal/JsonNamesMapKt\n*L\n35#1:153,11\n35#1:164,2\n*E\n"})
public final class d98 {

    @dza
    public static final p04.a<Map<String, Integer>> a = new p04.a<>();

    @dza
    public static final p04.a<String[]> b = new p04.a<>();

    public static final class a implements dm6<u1h> {
        public static final a a = new a();

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Integer> buildDeserializationNamesMap(hhe hheVar, j78 j78Var) {
        String strSerialNameForJson;
        String[] strArrNames;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zDecodeCaseInsensitive = decodeCaseInsensitive(j78Var, hheVar);
        e98 e98VarNamingStrategy = namingStrategy(hheVar, j78Var);
        int elementsCount = hheVar.getElementsCount();
        for (int i = 0; i < elementsCount; i++) {
            List<Annotation> elementAnnotations = hheVar.getElementAnnotations(i);
            ArrayList arrayList = new ArrayList();
            for (Object obj : elementAnnotations) {
                if (obj instanceof a98) {
                    arrayList.add(obj);
                }
            }
            a98 a98Var = (a98) d92.singleOrNull((List) arrayList);
            if (a98Var != null && (strArrNames = a98Var.names()) != null) {
                for (String lowerCase : strArrNames) {
                    if (zDecodeCaseInsensitive) {
                        lowerCase = lowerCase.toLowerCase(Locale.ROOT);
                        t08.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    }
                    buildDeserializationNamesMap$putOrThrow(linkedHashMap, hheVar, lowerCase, i);
                }
            }
            if (zDecodeCaseInsensitive) {
                strSerialNameForJson = hheVar.getElementName(i).toLowerCase(Locale.ROOT);
                t08.checkNotNullExpressionValue(strSerialNameForJson, "toLowerCase(...)");
            } else {
                strSerialNameForJson = e98VarNamingStrategy != null ? e98VarNamingStrategy.serialNameForJson(hheVar, i, hheVar.getElementName(i)) : null;
            }
            if (strSerialNameForJson != null) {
                buildDeserializationNamesMap$putOrThrow(linkedHashMap, hheVar, strSerialNameForJson, i);
            }
        }
        return linkedHashMap.isEmpty() ? pg9.emptyMap() : linkedHashMap;
    }

    private static final void buildDeserializationNamesMap$putOrThrow(Map<String, Integer> map, hhe hheVar, String str, int i) {
        String str2 = t08.areEqual(hheVar.getKind(), whe.b.a) ? "enum value" : "property";
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i));
            return;
        }
        throw new p88("The suggested name '" + str + "' for " + str2 + ' ' + hheVar.getElementName(i) + " is already one of the names for " + str2 + ' ' + hheVar.getElementName(((Number) pg9.getValue(map, str)).intValue()) + " in " + hheVar);
    }

    private static final boolean decodeCaseInsensitive(j78 j78Var, hhe hheVar) {
        return j78Var.getConfiguration().getDecodeEnumsCaseInsensitive() && t08.areEqual(hheVar.getKind(), whe.b.a);
    }

    @dza
    public static final Map<String, Integer> deserializationNamesMap(@dza final j78 j78Var, @dza final hhe hheVar) {
        t08.checkNotNullParameter(j78Var, "<this>");
        t08.checkNotNullParameter(hheVar, "descriptor");
        return (Map) s98.getSchemaCache(j78Var).getOrPut(hheVar, a, new dm6() { // from class: b98
            @Override // defpackage.dm6
            public final Object invoke() {
                return d98.buildDeserializationNamesMap(hheVar, j78Var);
            }
        });
    }

    @dza
    public static final p04.a<Map<String, Integer>> getJsonDeserializationNamesKey() {
        return a;
    }

    @dza
    public static final String getJsonElementName(@dza hhe hheVar, @dza j78 j78Var, int i) {
        t08.checkNotNullParameter(hheVar, "<this>");
        t08.checkNotNullParameter(j78Var, "json");
        e98 e98VarNamingStrategy = namingStrategy(hheVar, j78Var);
        return e98VarNamingStrategy == null ? hheVar.getElementName(i) : serializationNamesIndices(hheVar, j78Var, e98VarNamingStrategy)[i];
    }

    public static final int getJsonNameIndex(@dza hhe hheVar, @dza j78 j78Var, @dza String str) {
        t08.checkNotNullParameter(hheVar, "<this>");
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(str, "name");
        if (decodeCaseInsensitive(j78Var, hheVar)) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            t08.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return getJsonNameIndexSlowPath(hheVar, j78Var, lowerCase);
        }
        if (namingStrategy(hheVar, j78Var) != null) {
            return getJsonNameIndexSlowPath(hheVar, j78Var, str);
        }
        int elementIndex = hheVar.getElementIndex(str);
        return (elementIndex == -3 && j78Var.getConfiguration().getUseAlternativeNames()) ? getJsonNameIndexSlowPath(hheVar, j78Var, str) : elementIndex;
    }

    public static final int getJsonNameIndexOrThrow(@dza hhe hheVar, @dza j78 j78Var, @dza String str, @dza String str2) {
        t08.checkNotNullParameter(hheVar, "<this>");
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(str2, "suffix");
        int jsonNameIndex = getJsonNameIndex(hheVar, j78Var, str);
        if (jsonNameIndex != -3) {
            return jsonNameIndex;
        }
        throw new fie(hheVar.getSerialName() + " does not contain element with name '" + str + '\'' + str2);
    }

    public static /* synthetic */ int getJsonNameIndexOrThrow$default(hhe hheVar, j78 j78Var, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        return getJsonNameIndexOrThrow(hheVar, j78Var, str, str2);
    }

    private static final int getJsonNameIndexSlowPath(hhe hheVar, j78 j78Var, String str) {
        Integer num = deserializationNamesMap(j78Var, hheVar).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @dza
    public static final p04.a<String[]> getJsonSerializationNamesKey() {
        return b;
    }

    @k1b
    public static final e98 namingStrategy(@dza hhe hheVar, @dza j78 j78Var) {
        t08.checkNotNullParameter(hheVar, "<this>");
        t08.checkNotNullParameter(j78Var, "json");
        if (t08.areEqual(hheVar.getKind(), knf.a.a)) {
            return j78Var.getConfiguration().getNamingStrategy();
        }
        return null;
    }

    @dza
    public static final String[] serializationNamesIndices(@dza final hhe hheVar, @dza j78 j78Var, @dza final e98 e98Var) {
        t08.checkNotNullParameter(hheVar, "<this>");
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(e98Var, "strategy");
        return (String[]) s98.getSchemaCache(j78Var).getOrPut(hheVar, b, new dm6() { // from class: c98
            @Override // defpackage.dm6
            public final Object invoke() {
                return d98.serializationNamesIndices$lambda$4(hheVar, e98Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String[] serializationNamesIndices$lambda$4(hhe hheVar, e98 e98Var) {
        int elementsCount = hheVar.getElementsCount();
        String[] strArr = new String[elementsCount];
        for (int i = 0; i < elementsCount; i++) {
            strArr[i] = e98Var.serialNameForJson(hheVar, i, hheVar.getElementName(i));
        }
        return strArr;
    }

    public static final boolean tryCoerceValue(@dza j78 j78Var, @dza hhe hheVar, int i, @dza gm6<? super Boolean, Boolean> gm6Var, @dza dm6<String> dm6Var, @dza dm6<u1h> dm6Var2) {
        String strInvoke;
        t08.checkNotNullParameter(j78Var, "<this>");
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(gm6Var, "peekNull");
        t08.checkNotNullParameter(dm6Var, "peekString");
        t08.checkNotNullParameter(dm6Var2, "onEnumCoercing");
        boolean zIsElementOptional = hheVar.isElementOptional(i);
        hhe elementDescriptor = hheVar.getElementDescriptor(i);
        if (zIsElementOptional && !elementDescriptor.isNullable() && gm6Var.invoke(Boolean.TRUE).booleanValue()) {
            return true;
        }
        if (!t08.areEqual(elementDescriptor.getKind(), whe.b.a) || ((elementDescriptor.isNullable() && gm6Var.invoke(Boolean.FALSE).booleanValue()) || (strInvoke = dm6Var.invoke()) == null)) {
            return false;
        }
        int jsonNameIndex = getJsonNameIndex(elementDescriptor, j78Var, strInvoke);
        boolean z = !j78Var.getConfiguration().getExplicitNulls() && elementDescriptor.isNullable();
        if (jsonNameIndex == -3 && (zIsElementOptional || z)) {
            dm6Var2.invoke();
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean tryCoerceValue$default(j78 j78Var, hhe hheVar, int i, gm6 gm6Var, dm6 dm6Var, dm6 dm6Var2, int i2, Object obj) {
        String str;
        if ((i2 & 16) != 0) {
            dm6Var2 = a.a;
        }
        t08.checkNotNullParameter(j78Var, "<this>");
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(gm6Var, "peekNull");
        t08.checkNotNullParameter(dm6Var, "peekString");
        t08.checkNotNullParameter(dm6Var2, "onEnumCoercing");
        boolean zIsElementOptional = hheVar.isElementOptional(i);
        hhe elementDescriptor = hheVar.getElementDescriptor(i);
        if (zIsElementOptional && !elementDescriptor.isNullable() && ((Boolean) gm6Var.invoke(Boolean.TRUE)).booleanValue()) {
            return true;
        }
        if (!t08.areEqual(elementDescriptor.getKind(), whe.b.a) || ((elementDescriptor.isNullable() && ((Boolean) gm6Var.invoke(Boolean.FALSE)).booleanValue()) || (str = (String) dm6Var.invoke()) == null)) {
            return false;
        }
        int jsonNameIndex = getJsonNameIndex(elementDescriptor, j78Var, str);
        boolean z = !j78Var.getConfiguration().getExplicitNulls() && elementDescriptor.isNullable();
        if (jsonNameIndex == -3 && (zIsElementOptional || z)) {
            dm6Var2.invoke();
            return true;
        }
        return false;
    }
}
