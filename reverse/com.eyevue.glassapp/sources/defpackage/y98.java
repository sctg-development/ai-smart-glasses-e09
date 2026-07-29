package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nTreeJsonDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TreeJsonDecoder.kt\nkotlinx/serialization/json/internal/JsonTreeDecoder\n+ 2 JsonNamesMap.kt\nkotlinx/serialization/json/internal/JsonNamesMapKt\n+ 3 JsonNamesMap.kt\nkotlinx/serialization/json/internal/JsonNamesMapKt$tryCoerceValue$1\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 TreeJsonDecoder.kt\nkotlinx/serialization/json/internal/AbstractJsonTreeDecoder\n+ 6 TreeJsonEncoder.kt\nkotlinx/serialization/json/internal/TreeJsonEncoderKt\n*L\n1#1,334:1\n125#2,22:335\n147#2,4:358\n131#3:357\n1#4:362\n74#5:363\n271#6,8:364\n*S KotlinDebug\n*F\n+ 1 TreeJsonDecoder.kt\nkotlinx/serialization/json/internal/JsonTreeDecoder\n*L\n200#1:335,22\n200#1:358,4\n200#1:357\n262#1:363\n262#1:364,8\n*E\n"})
public class y98 extends h2 {

    @dza
    public final i98 j;

    @k1b
    public final hhe k;
    public int l;
    public boolean m;

    public /* synthetic */ y98(j78 j78Var, i98 i98Var, String str, hhe hheVar, int i, oo3 oo3Var) {
        this(j78Var, i98Var, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : hheVar);
    }

    private final boolean absenceIsNull(hhe hheVar, int i) {
        boolean z = (getJson().getConfiguration().getExplicitNulls() || hheVar.isElementOptional(i) || !hheVar.getElementDescriptor(i).isNullable()) ? false : true;
        this.m = z;
        return z;
    }

    private final boolean coerceInputValue(hhe hheVar, int i, String str) {
        j78 json = getJson();
        boolean zIsElementOptional = hheVar.isElementOptional(i);
        hhe elementDescriptor = hheVar.getElementDescriptor(i);
        if (zIsElementOptional && !elementDescriptor.isNullable() && (o(str) instanceof f98)) {
            return true;
        }
        if (t08.areEqual(elementDescriptor.getKind(), whe.b.a) && (!elementDescriptor.isNullable() || !(o(str) instanceof f98))) {
            a88 a88VarO = o(str);
            n98 n98Var = a88VarO instanceof n98 ? (n98) a88VarO : null;
            String contentOrNull = n98Var != null ? c88.getContentOrNull(n98Var) : null;
            if (contentOrNull != null) {
                int jsonNameIndex = d98.getJsonNameIndex(elementDescriptor, json, contentOrNull);
                boolean z = !json.getConfiguration().getExplicitNulls() && elementDescriptor.isNullable();
                if (jsonNameIndex == -3 && (zIsElementOptional || z)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.h2, defpackage.xwf, defpackage.vj3
    @dza
    public vm2 beginStructure(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        if (hheVar != this.k) {
            return super.beginStructure(hheVar);
        }
        j78 json = getJson();
        a88 a88VarP = p();
        String serialName = this.k.getSerialName();
        if (a88VarP instanceof i98) {
            return new y98(json, (i98) a88VarP, D(), this.k);
        }
        throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(i98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarP.getClass()).getSimpleName() + " as the serialized body of " + serialName + " at element: " + n(), a88VarP.toString());
    }

    public int decodeElementIndex(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        while (this.l < hheVar.getElementsCount()) {
            int i = this.l;
            this.l = i + 1;
            String tag = getTag(hheVar, i);
            int i2 = this.l - 1;
            this.m = false;
            if (getValue().containsKey((Object) tag) || absenceIsNull(hheVar, i2)) {
                if (!this.i.getCoerceInputValues() || !coerceInputValue(hheVar, i2, tag)) {
                    return i2;
                }
            }
        }
        return -1;
    }

    @Override // defpackage.h2, defpackage.xwf, defpackage.vj3
    public boolean decodeNotNullMark() {
        return !this.m && super.decodeNotNullMark();
    }

    @Override // defpackage.h2, defpackage.xwf, defpackage.vm2
    public void endStructure(@dza hhe hheVar) {
        Set<String> setPlus;
        t08.checkNotNullParameter(hheVar, "descriptor");
        if (this.i.getIgnoreUnknownKeys() || (hheVar.getKind() instanceof dmc)) {
            return;
        }
        e98 e98VarNamingStrategy = d98.namingStrategy(hheVar, getJson());
        if (e98VarNamingStrategy == null && !this.i.getUseAlternativeNames()) {
            setPlus = t88.jsonCachedSerialNames(hheVar);
        } else if (e98VarNamingStrategy != null) {
            setPlus = d98.deserializationNamesMap(getJson(), hheVar).keySet();
        } else {
            Set<String> setJsonCachedSerialNames = t88.jsonCachedSerialNames(hheVar);
            Map map = (Map) s98.getSchemaCache(getJson()).get(hheVar, d98.getJsonDeserializationNamesKey());
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = vne.emptySet();
            }
            setPlus = wne.plus((Set) setJsonCachedSerialNames, (Iterable) setKeySet);
        }
        for (String str : getValue().keySet()) {
            if (!setPlus.contains(str) && !t08.areEqual(str, D())) {
                throw q88.UnknownKeyException(str, getValue().toString());
            }
        }
    }

    @Override // defpackage.osa
    @dza
    public String k(@dza hhe hheVar, int i) {
        Object next;
        t08.checkNotNullParameter(hheVar, "descriptor");
        e98 e98VarNamingStrategy = d98.namingStrategy(hheVar, getJson());
        String elementName = hheVar.getElementName(i);
        if (e98VarNamingStrategy == null && (!this.i.getUseAlternativeNames() || getValue().keySet().contains(elementName))) {
            return elementName;
        }
        Map<String, Integer> mapDeserializationNamesMap = d98.deserializationNamesMap(getJson(), hheVar);
        Iterator<T> it = getValue().keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Integer num = mapDeserializationNamesMap.get((String) next);
            if (num != null && num.intValue() == i) {
                break;
            }
        }
        String str = (String) next;
        if (str != null) {
            return str;
        }
        String strSerialNameForJson = e98VarNamingStrategy != null ? e98VarNamingStrategy.serialNameForJson(hheVar, i, elementName) : null;
        return strSerialNameForJson == null ? elementName : strSerialNameForJson;
    }

    @Override // defpackage.h2
    @dza
    public a88 o(@dza String str) {
        t08.checkNotNullParameter(str, "tag");
        return (a88) pg9.getValue(getValue(), str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y98(@dza j78 j78Var, @dza i98 i98Var, @k1b String str, @k1b hhe hheVar) {
        super(j78Var, i98Var, str, null);
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(i98Var, "value");
        this.j = i98Var;
        this.k = hheVar;
    }

    @Override // defpackage.h2
    @dza
    public i98 getValue() {
        return this.j;
    }
}
