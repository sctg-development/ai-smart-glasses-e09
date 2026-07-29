package com.google.firebase.firestore;

import com.google.firebase.Timestamp;
import defpackage.ale;
import defpackage.e41;
import defpackage.fah;
import defpackage.fb4;
import defpackage.fpd;
import defpackage.hh3;
import defpackage.k70;
import defpackage.n80;
import defpackage.scg;
import defpackage.ubh;
import defpackage.vq6;
import defpackage.wah;
import defpackage.x59;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class s {
    public final FirebaseFirestore a;
    public final d.a b;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.a.values().length];
            a = iArr;
            try {
                iArr[d.a.PREVIOUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[d.a.ESTIMATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public s(FirebaseFirestore firebaseFirestore, d.a aVar) {
        this.a = firebaseFirestore;
        this.b = aVar;
    }

    private List<Object> convertArray(k70 k70Var) {
        ArrayList arrayList = new ArrayList(k70Var.getValuesCount());
        Iterator<fah> it = k70Var.getValuesList().iterator();
        while (it.hasNext()) {
            arrayList.add(convertValue(it.next()));
        }
        return arrayList;
    }

    private Object convertReference(fah fahVar) {
        hh3 hh3VarFromName = hh3.fromName(fahVar.getReferenceValue());
        fb4 fb4VarFromName = fb4.fromName(fahVar.getReferenceValue());
        hh3 hh3VarP = this.a.p();
        if (!hh3VarFromName.equals(hh3VarP)) {
            x59.warn("DocumentSnapshot", "Document %s contains a document reference within a different database (%s/%s) which is not supported. It will be treated as a reference in the current database (%s/%s) instead.", fb4VarFromName.getPath(), hh3VarFromName.getProjectId(), hh3VarFromName.getDatabaseId(), hh3VarP.getProjectId(), hh3VarP.getDatabaseId());
        }
        return new c(fb4VarFromName, this.a);
    }

    private Object convertServerTimestamp(fah fahVar) {
        int i = a.a[this.b.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return convertTimestamp(ale.getLocalWriteTime(fahVar));
        }
        fah previousValue = ale.getPreviousValue(fahVar);
        if (previousValue == null) {
            return null;
        }
        return convertValue(previousValue);
    }

    private Object convertTimestamp(scg scgVar) {
        return new Timestamp(scgVar.getSeconds(), scgVar.getNanos());
    }

    public Map<String, Object> a(Map<String, fah> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, fah> entry : map.entrySet()) {
            map2.put(entry.getKey(), convertValue(entry.getValue()));
        }
        return map2;
    }

    public ubh b(Map<String, fah> map) {
        List<fah> valuesList = map.get("value").getArrayValue().getValuesList();
        double[] dArr = new double[valuesList.size()];
        for (int i = 0; i < valuesList.size(); i++) {
            dArr[i] = valuesList.get(i).getDoubleValue();
        }
        return new ubh(dArr);
    }

    public Object convertValue(fah fahVar) {
        switch (wah.typeOrder(fahVar)) {
            case 0:
                return null;
            case 1:
                return Boolean.valueOf(fahVar.getBooleanValue());
            case 2:
                return fahVar.getValueTypeCase().equals(fah.c.INTEGER_VALUE) ? Long.valueOf(fahVar.getIntegerValue()) : Double.valueOf(fahVar.getDoubleValue());
            case 3:
                return convertTimestamp(fahVar.getTimestampValue());
            case 4:
                return convertServerTimestamp(fahVar);
            case 5:
                return fahVar.getStringValue();
            case 6:
                return e41.fromByteString(fahVar.getBytesValue());
            case 7:
                return convertReference(fahVar);
            case 8:
                return new vq6(fahVar.getGeoPointValue().getLatitude(), fahVar.getGeoPointValue().getLongitude());
            case 9:
                return convertArray(fahVar.getArrayValue());
            case 10:
                return b(fahVar.getMapValue().getFieldsMap());
            case 11:
                return a(fahVar.getMapValue().getFieldsMap());
            default:
                throw n80.fail("Unknown value type: " + fahVar.getValueTypeCase(), new Object[0]);
        }
    }
}
