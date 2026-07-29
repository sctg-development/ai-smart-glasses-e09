package defpackage;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import okio.BufferedSink;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nPreferencesSerializer.jvmAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreferencesSerializer.jvmAndroid.kt\nandroidx/datastore/preferences/core/PreferencesSerializer\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,114:1\n215#2,2:115\n*S KotlinDebug\n*F\n+ 1 PreferencesSerializer.jvmAndroid.kt\nandroidx/datastore/preferences/core/PreferencesSerializer\n*L\n50#1:115,2\n*E\n"})
public final class src implements hkb<jrc> {

    @dza
    public static final src a = new src();

    @dza
    public static final String b = "preferences_pb";

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[rrc.f.b.values().length];
            try {
                iArr[rrc.f.b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[rrc.f.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[rrc.f.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[rrc.f.b.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[rrc.f.b.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[rrc.f.b.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[rrc.f.b.STRING_SET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[rrc.f.b.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[rrc.f.b.VALUE_NOT_SET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            a = iArr;
        }
    }

    private src() {
    }

    private final void addProtoEntryToPreferences(String str, rrc.f fVar, spa spaVar) throws x13 {
        rrc.f.b valueCase = fVar.getValueCase();
        switch (valueCase == null ? -1 : a.a[valueCase.ordinal()]) {
            case -1:
                throw new x13("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new ixa();
            case 1:
                spaVar.set(orc.booleanKey(str), Boolean.valueOf(fVar.getBoolean()));
                return;
            case 2:
                spaVar.set(orc.floatKey(str), Float.valueOf(fVar.getFloat()));
                return;
            case 3:
                spaVar.set(orc.doubleKey(str), Double.valueOf(fVar.getDouble()));
                return;
            case 4:
                spaVar.set(orc.intKey(str), Integer.valueOf(fVar.getInteger()));
                return;
            case 5:
                spaVar.set(orc.longKey(str), Long.valueOf(fVar.getLong()));
                return;
            case 6:
                jrc.a<String> aVarStringKey = orc.stringKey(str);
                String string = fVar.getString();
                t08.checkNotNullExpressionValue(string, "value.string");
                spaVar.set(aVarStringKey, string);
                return;
            case 7:
                jrc.a<Set<String>> aVarStringSetKey = orc.stringSetKey(str);
                List<String> stringsList = fVar.getStringSet().getStringsList();
                t08.checkNotNullExpressionValue(stringsList, "value.stringSet.stringsList");
                spaVar.set(aVarStringSetKey, d92.toSet(stringsList));
                return;
            case 8:
                jrc.a<byte[]> aVarByteArrayKey = orc.byteArrayKey(str);
                byte[] byteArray = fVar.getBytes().toByteArray();
                t08.checkNotNullExpressionValue(byteArray, "value.bytes.toByteArray()");
                spaVar.set(aVarByteArrayKey, byteArray);
                return;
            case 9:
                throw new x13("Value not set.", null, 2, null);
        }
    }

    private final rrc.f getValueProto(Object obj) {
        if (obj instanceof Boolean) {
            rrc.f fVarBuild = rrc.f.newBuilder().setBoolean(((Boolean) obj).booleanValue()).build();
            t08.checkNotNullExpressionValue(fVarBuild, "newBuilder().setBoolean(value).build()");
            return fVarBuild;
        }
        if (obj instanceof Float) {
            rrc.f fVarBuild2 = rrc.f.newBuilder().setFloat(((Number) obj).floatValue()).build();
            t08.checkNotNullExpressionValue(fVarBuild2, "newBuilder().setFloat(value).build()");
            return fVarBuild2;
        }
        if (obj instanceof Double) {
            rrc.f fVarBuild3 = rrc.f.newBuilder().setDouble(((Number) obj).doubleValue()).build();
            t08.checkNotNullExpressionValue(fVarBuild3, "newBuilder().setDouble(value).build()");
            return fVarBuild3;
        }
        if (obj instanceof Integer) {
            rrc.f fVarBuild4 = rrc.f.newBuilder().setInteger(((Number) obj).intValue()).build();
            t08.checkNotNullExpressionValue(fVarBuild4, "newBuilder().setInteger(value).build()");
            return fVarBuild4;
        }
        if (obj instanceof Long) {
            rrc.f fVarBuild5 = rrc.f.newBuilder().setLong(((Number) obj).longValue()).build();
            t08.checkNotNullExpressionValue(fVarBuild5, "newBuilder().setLong(value).build()");
            return fVarBuild5;
        }
        if (obj instanceof String) {
            rrc.f fVarBuild6 = rrc.f.newBuilder().setString((String) obj).build();
            t08.checkNotNullExpressionValue(fVarBuild6, "newBuilder().setString(value).build()");
            return fVarBuild6;
        }
        if (obj instanceof Set) {
            rrc.f.a aVarNewBuilder = rrc.f.newBuilder();
            rrc.d.a aVarNewBuilder2 = rrc.d.newBuilder();
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            rrc.f fVarBuild7 = aVarNewBuilder.setStringSet(aVarNewBuilder2.addAllStrings((Set) obj)).build();
            t08.checkNotNullExpressionValue(fVarBuild7, "newBuilder()\n           …                 .build()");
            return fVarBuild7;
        }
        if (obj instanceof byte[]) {
            rrc.f fVarBuild8 = rrc.f.newBuilder().setBytes(vi1.copyFrom((byte[]) obj)).build();
            t08.checkNotNullExpressionValue(fVarBuild8, "newBuilder().setBytes(By….copyFrom(value)).build()");
            return fVarBuild8;
        }
        throw new IllegalStateException("PreferencesSerializer does not support type: " + obj.getClass().getName());
    }

    @Override // defpackage.hkb
    @k1b
    public Object readFrom(@dza BufferedSource bufferedSource, @dza uy2<? super jrc> uy2Var) throws IOException {
        rrc.b from = qrc.a.readFrom(bufferedSource.inputStream());
        spa spaVarCreateMutable = lrc.createMutable(new jrc.b[0]);
        Map<String, rrc.f> preferencesMap = from.getPreferencesMap();
        t08.checkNotNullExpressionValue(preferencesMap, "preferencesProto.preferencesMap");
        for (Map.Entry<String, rrc.f> entry : preferencesMap.entrySet()) {
            String key = entry.getKey();
            rrc.f value = entry.getValue();
            src srcVar = a;
            t08.checkNotNullExpressionValue(key, "name");
            t08.checkNotNullExpressionValue(value, "value");
            srcVar.addProtoEntryToPreferences(key, value, spaVarCreateMutable);
        }
        return spaVarCreateMutable.toPreferences();
    }

    @Override // defpackage.hkb
    public /* bridge */ /* synthetic */ Object writeTo(jrc jrcVar, BufferedSink bufferedSink, uy2 uy2Var) {
        return writeTo2(jrcVar, bufferedSink, (uy2<? super u1h>) uy2Var);
    }

    @Override // defpackage.hkb
    @dza
    public jrc getDefaultValue() {
        return lrc.createEmpty();
    }

    @k1b
    /* JADX INFO: renamed from: writeTo, reason: avoid collision after fix types in other method */
    public Object writeTo2(@dza jrc jrcVar, @dza BufferedSink bufferedSink, @dza uy2<? super u1h> uy2Var) throws IOException {
        Map<jrc.a<?>, Object> mapAsMap = jrcVar.asMap();
        rrc.b.a aVarNewBuilder = rrc.b.newBuilder();
        for (Map.Entry<jrc.a<?>, Object> entry : mapAsMap.entrySet()) {
            aVarNewBuilder.putPreferences(entry.getKey().getName(), getValueProto(entry.getValue()));
        }
        aVarNewBuilder.build().writeTo(bufferedSink.outputStream());
        return u1h.a;
    }
}
