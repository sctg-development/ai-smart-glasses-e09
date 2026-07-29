package defpackage;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.c;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class g7h {
    public final hh3 a;

    public g7h(hh3 hh3Var) {
        this.a = hh3Var;
    }

    private t3b convertAndParseDocumentData(Object obj, e7h.c cVar) {
        if (obj.getClass().isArray()) {
            throw new IllegalArgumentException("Invalid data. Data must be a Map<String, Object> or a suitable POJO object, but it was an array");
        }
        fah data = parseData(ac3.convertToPlainJavaTypes(obj), cVar);
        if (data.getValueTypeCase() == fah.c.MAP_VALUE) {
            return new t3b(data);
        }
        throw new IllegalArgumentException("Invalid data. Data must be a Map<String, Object> or a suitable POJO object, but it was of type: " + v8h.typeName(obj));
    }

    private List<fah> parseArrayTransformElements(List<Object> list) {
        e7h.b bVar = new e7h.b(e7h.f.Argument);
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(convertAndParseFieldData(list.get(i), bVar.rootContext().childContext(i)));
        }
        return arrayList;
    }

    @l1b
    private fah parseData(Object obj, e7h.c cVar) {
        if (obj instanceof Map) {
            return parseMap((Map) obj, cVar);
        }
        if (obj instanceof hh5) {
            parseSentinelFieldValue((hh5) obj, cVar);
            return null;
        }
        if (cVar.getPath() != null) {
            cVar.addToFieldMask(cVar.getPath());
        }
        if (!(obj instanceof List)) {
            return parseScalarValue(obj, cVar);
        }
        if (!cVar.isArrayElement() || cVar.getDataSource() == e7h.f.ArrayArgument) {
            return parseList((List) obj, cVar);
        }
        throw cVar.createError("Nested arrays are not supported");
    }

    private <T> fah parseList(List<T> list, e7h.c cVar) {
        k70.b bVarNewBuilder = k70.newBuilder();
        Iterator<T> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            fah data = parseData(it.next(), cVar.childContext(i));
            if (data == null) {
                data = fah.newBuilder().setNullValue(f1b.NULL_VALUE).build();
            }
            bVarNewBuilder.addValues(data);
            i++;
        }
        return fah.newBuilder().setArrayValue(bVarNewBuilder).build();
    }

    private <K, V> fah parseMap(Map<K, V> map, e7h.c cVar) {
        if (map.isEmpty()) {
            if (cVar.getPath() != null && !cVar.getPath().isEmpty()) {
                cVar.addToFieldMask(cVar.getPath());
            }
            return fah.newBuilder().setMapValue(fg9.getDefaultInstance()).build();
        }
        fg9.b bVarNewBuilder = fg9.newBuilder();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (!(entry.getKey() instanceof String)) {
                throw cVar.createError(String.format("Non-String Map key (%s) is not allowed", entry.getValue()));
            }
            String str = (String) entry.getKey();
            fah data = parseData(entry.getValue(), cVar.childContext(str));
            if (data != null) {
                bVarNewBuilder.putFields(str, data);
            }
        }
        return fah.newBuilder().setMapValue(bVarNewBuilder).build();
    }

    private fah parseScalarValue(Object obj, e7h.c cVar) {
        if (obj == null) {
            return fah.newBuilder().setNullValue(f1b.NULL_VALUE).build();
        }
        if (obj instanceof Integer) {
            return fah.newBuilder().setIntegerValue(((Integer) obj).intValue()).build();
        }
        if (obj instanceof Long) {
            return fah.newBuilder().setIntegerValue(((Long) obj).longValue()).build();
        }
        if (obj instanceof Float) {
            return fah.newBuilder().setDoubleValue(((Float) obj).doubleValue()).build();
        }
        if (obj instanceof Double) {
            return fah.newBuilder().setDoubleValue(((Double) obj).doubleValue()).build();
        }
        if (obj instanceof Boolean) {
            return fah.newBuilder().setBooleanValue(((Boolean) obj).booleanValue()).build();
        }
        if (obj instanceof String) {
            return fah.newBuilder().setStringValue((String) obj).build();
        }
        if (obj instanceof Date) {
            return parseTimestamp(new Timestamp((Date) obj));
        }
        if (obj instanceof Timestamp) {
            return parseTimestamp((Timestamp) obj);
        }
        if (obj instanceof vq6) {
            vq6 vq6Var = (vq6) obj;
            return fah.newBuilder().setGeoPointValue(ph8.newBuilder().setLatitude(vq6Var.getLatitude()).setLongitude(vq6Var.getLongitude())).build();
        }
        if (obj instanceof e41) {
            return fah.newBuilder().setBytesValue(((e41) obj).toByteString()).build();
        }
        if (obj instanceof c) {
            c cVar2 = (c) obj;
            if (cVar2.getFirestore() != null) {
                hh3 hh3VarP = cVar2.getFirestore().p();
                if (!hh3VarP.equals(this.a)) {
                    throw cVar.createError(String.format("Document reference is for database %s/%s but should be for database %s/%s", hh3VarP.getProjectId(), hh3VarP.getDatabaseId(), this.a.getProjectId(), this.a.getDatabaseId()));
                }
            }
            return fah.newBuilder().setReferenceValue(String.format("projects/%s/databases/%s/documents/%s", this.a.getProjectId(), this.a.getDatabaseId(), cVar2.getPath())).build();
        }
        if (obj instanceof ubh) {
            return parseVectorValue((ubh) obj, cVar);
        }
        if (obj.getClass().isArray()) {
            throw cVar.createError("Arrays are not supported; use a List instead");
        }
        throw cVar.createError("Unsupported type: " + v8h.typeName(obj));
    }

    private void parseSentinelFieldValue(hh5 hh5Var, e7h.c cVar) {
        if (!cVar.isWrite()) {
            throw cVar.createError(String.format("%s() can only be used with set() and update()", hh5Var.a()));
        }
        if (cVar.getPath() == null) {
            throw cVar.createError(String.format("%s() is not currently supported inside arrays", hh5Var.a()));
        }
        if (hh5Var instanceof hh5.c) {
            if (cVar.getDataSource() == e7h.f.MergeSet) {
                cVar.addToFieldMask(cVar.getPath());
                return;
            } else {
                if (cVar.getDataSource() != e7h.f.Update) {
                    throw cVar.createError("FieldValue.delete() can only be used with update() and set() with SetOptions.merge()");
                }
                n80.hardAssert(cVar.getPath().length() > 0, "FieldValue.delete() at the top level should have already been handled.", new Object[0]);
                throw cVar.createError("FieldValue.delete() can only appear at the top level of your update data");
            }
        }
        if (hh5Var instanceof hh5.e) {
            cVar.addToFieldTransforms(cVar.getPath(), zke.getInstance());
            return;
        }
        if (hh5Var instanceof hh5.b) {
            cVar.addToFieldTransforms(cVar.getPath(), new i70.b(parseArrayTransformElements(((hh5.b) hh5Var).b())));
        } else if (hh5Var instanceof hh5.a) {
            cVar.addToFieldTransforms(cVar.getPath(), new i70.a(parseArrayTransformElements(((hh5.a) hh5Var).b())));
        } else {
            if (!(hh5Var instanceof hh5.d)) {
                throw n80.fail("Unknown FieldValue type: %s", v8h.typeName(hh5Var));
            }
            cVar.addToFieldTransforms(cVar.getPath(), new n2b(parseQueryValue(((hh5.d) hh5Var).b())));
        }
    }

    private fah parseTimestamp(Timestamp timestamp) {
        return fah.newBuilder().setTimestampValue(scg.newBuilder().setSeconds(timestamp.getSeconds()).setNanos((timestamp.getNanoseconds() / 1000) * 1000)).build();
    }

    private fah parseVectorValue(ubh ubhVar, e7h.c cVar) {
        fg9.b bVarNewBuilder = fg9.newBuilder();
        bVarNewBuilder.putFields("__type__", wah.g);
        bVarNewBuilder.putFields("value", parseData(ubhVar.a(), cVar));
        return fah.newBuilder().setMapValue(bVarNewBuilder).build();
    }

    public fah convertAndParseFieldData(Object obj, e7h.c cVar) {
        return parseData(ac3.convertToPlainJavaTypes(obj), cVar);
    }

    public e7h.d parseMergeData(Object obj, @l1b qg5 qg5Var) {
        e7h.b bVar = new e7h.b(e7h.f.MergeSet);
        t3b t3bVarConvertAndParseDocumentData = convertAndParseDocumentData(obj, bVar.rootContext());
        if (qg5Var == null) {
            return bVar.toMergeData(t3bVarConvertAndParseDocumentData);
        }
        for (yg5 yg5Var : qg5Var.getMask()) {
            if (!bVar.contains(yg5Var)) {
                throw new IllegalArgumentException("Field '" + yg5Var.toString() + "' is specified in your field mask but not in your input data.");
            }
        }
        return bVar.toMergeData(t3bVarConvertAndParseDocumentData, qg5Var);
    }

    public fah parseQueryValue(Object obj) {
        return parseQueryValue(obj, false);
    }

    public e7h.d parseSetData(Object obj) {
        e7h.b bVar = new e7h.b(e7h.f.Set);
        return bVar.toSetData(convertAndParseDocumentData(obj, bVar.rootContext()));
    }

    public e7h.e parseUpdateData(Map<String, Object> map) {
        dqc.checkNotNull(map, "Provided update data must not be null.");
        e7h.b bVar = new e7h.b(e7h.f.Update);
        e7h.c cVarRootContext = bVar.rootContext();
        t3b t3bVar = new t3b();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            yg5 yg5VarB = zg5.a(entry.getKey()).b();
            Object value = entry.getValue();
            if (value instanceof hh5.c) {
                cVarRootContext.addToFieldMask(yg5VarB);
            } else {
                fah fahVarConvertAndParseFieldData = convertAndParseFieldData(value, cVarRootContext.childContext(yg5VarB));
                if (fahVarConvertAndParseFieldData != null) {
                    cVarRootContext.addToFieldMask(yg5VarB);
                    t3bVar.set(yg5VarB, fahVarConvertAndParseFieldData);
                }
            }
        }
        return bVar.toUpdateData(t3bVar);
    }

    public fah parseQueryValue(Object obj, boolean z) {
        e7h.b bVar = new e7h.b(z ? e7h.f.ArrayArgument : e7h.f.Argument);
        fah fahVarConvertAndParseFieldData = convertAndParseFieldData(obj, bVar.rootContext());
        n80.hardAssert(fahVarConvertAndParseFieldData != null, "Parsed data should not be null.", new Object[0]);
        n80.hardAssert(bVar.getFieldTransforms().isEmpty(), "Field transforms should have been disallowed.", new Object[0]);
        return fahVarConvertAndParseFieldData;
    }

    public e7h.e parseUpdateData(List<Object> list) {
        yg5 yg5VarB;
        n80.hardAssert(list.size() % 2 == 0, "Expected fieldAndValues to contain an even number of elements", new Object[0]);
        e7h.b bVar = new e7h.b(e7h.f.Update);
        e7h.c cVarRootContext = bVar.rootContext();
        t3b t3bVar = new t3b();
        Iterator<Object> it = list.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Object next2 = it.next();
            boolean z = next instanceof String;
            n80.hardAssert(z || (next instanceof zg5), "Expected argument to be String or FieldPath.", new Object[0]);
            if (z) {
                yg5VarB = zg5.a((String) next).b();
            } else {
                yg5VarB = ((zg5) next).b();
            }
            if (next2 instanceof hh5.c) {
                cVarRootContext.addToFieldMask(yg5VarB);
            } else {
                fah fahVarConvertAndParseFieldData = convertAndParseFieldData(next2, cVarRootContext.childContext(yg5VarB));
                if (fahVarConvertAndParseFieldData != null) {
                    cVarRootContext.addToFieldMask(yg5VarB);
                    t3bVar.set(yg5VarB, fahVarConvertAndParseFieldData);
                }
            }
        }
        return bVar.toUpdateData(t3bVar);
    }
}
