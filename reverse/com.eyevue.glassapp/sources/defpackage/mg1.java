package defpackage;

import android.util.Base64;
import androidx.constraintlayout.widget.d;
import androidx.lifecycle.x;
import com.google.firebase.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class mg1 {
    public static final long c = 1000;
    public final SimpleDateFormat a;
    public final lgd b;

    public mg1(lgd lgdVar) {
        this.b = lgdVar;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.ENGLISH);
        this.a = simpleDateFormat;
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone(s7h.a));
        gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
        simpleDateFormat.setCalendar(gregorianCalendar);
    }

    private void decodeArrayValue(fah.b bVar, @l1b JSONArray jSONArray) throws JSONException {
        k70.b bVarNewBuilder = k70.newBuilder();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                bVarNewBuilder.addValues(decodeValue(jSONArray.getJSONObject(i)));
            }
        }
        bVar.setArrayValue(bVarNewBuilder);
    }

    private ug1 decodeBundledQuery(JSONObject jSONObject) throws JSONException {
        String string;
        JSONObject jSONObject2 = jSONObject.getJSONObject("structuredQuery");
        verifyNoSelect(jSONObject2);
        iod iodVarDecodeName = decodeName(jSONObject.getString(d.V1));
        JSONArray jSONArray = jSONObject2.getJSONArray(svg.h.c);
        verifyCollectionSelector(jSONArray);
        JSONObject jSONObject3 = jSONArray.getJSONObject(0);
        if (jSONObject3.optBoolean("allDescendants", false)) {
            string = jSONObject3.getString("collectionId");
        } else {
            iodVarDecodeName = iodVarDecodeName.append(jSONObject3.getString("collectionId"));
            string = null;
        }
        iod iodVar = iodVarDecodeName;
        String str = string;
        List<tj5> listDecodeWhere = decodeWhere(jSONObject2.optJSONObject("where"));
        List<rqb> listDecodeOrderBy = decodeOrderBy(jSONObject2.optJSONArray("orderBy"));
        na1 na1VarDecodeStartAtBound = decodeStartAtBound(jSONObject2.optJSONObject("startAt"));
        na1 na1VarDecodeEndAtBound = decodeEndAtBound(jSONObject2.optJSONObject("endAt"));
        verifyNoOffset(jSONObject2);
        return new ug1(new d3d(iodVar, str, listDecodeWhere, listDecodeOrderBy, decodeLimit(jSONObject2), d3d.a.LIMIT_TO_FIRST, na1VarDecodeStartAtBound, na1VarDecodeEndAtBound).toTarget(), decodeLimitType(jSONObject));
    }

    private void decodeCompositeFilter(List<tj5> list, JSONObject jSONObject) throws JSONException {
        if (!jSONObject.getString("op").equals("AND")) {
            throw new IllegalArgumentException("The Android SDK only supports composite filters of type 'AND'");
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("filters");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                decodeFilter(list, jSONArrayOptJSONArray.getJSONObject(i));
            }
        }
    }

    private na1 decodeEndAtBound(@l1b JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        return new na1(decodePosition(jSONObject), !jSONObject.optBoolean(itg.d0, false));
    }

    private void decodeFieldFilter(List<tj5> list, JSONObject jSONObject) throws JSONException {
        list.add(hg5.create(decodeFieldReference(jSONObject.getJSONObject("field")), decodeFieldFilterOperator(jSONObject.getString("op")), decodeValue(jSONObject.getJSONObject("value"))));
    }

    private hg5.b decodeFieldFilterOperator(String str) {
        return hg5.b.valueOf(str);
    }

    private yg5 decodeFieldReference(JSONObject jSONObject) throws JSONException {
        return yg5.fromServerFormat(jSONObject.getString("fieldPath"));
    }

    private void decodeFilter(List<tj5> list, JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("compositeFilter")) {
            decodeCompositeFilter(list, jSONObject.getJSONObject("compositeFilter"));
        } else if (jSONObject.has("fieldFilter")) {
            decodeFieldFilter(list, jSONObject.getJSONObject("fieldFilter"));
        } else if (jSONObject.has("unaryFilter")) {
            decodeUnaryFilter(list, jSONObject.getJSONObject("unaryFilter"));
        }
    }

    private void decodeGeoPoint(fah.b bVar, JSONObject jSONObject) {
        bVar.setGeoPointValue(ph8.newBuilder().setLatitude(jSONObject.optDouble("latitude")).setLongitude(jSONObject.optDouble("longitude")));
    }

    private int decodeLimit(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("limit");
        return jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("value", -1) : jSONObject.optInt("limit", -1);
    }

    private d3d.a decodeLimitType(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("limitType", "FIRST");
        if (strOptString.equals("FIRST")) {
            return d3d.a.LIMIT_TO_FIRST;
        }
        if (strOptString.equals("LAST")) {
            return d3d.a.LIMIT_TO_LAST;
        }
        throw new IllegalArgumentException("Invalid limit type for bundle query: " + strOptString);
    }

    private void decodeMapValue(fah.b bVar, @l1b JSONObject jSONObject) throws JSONException {
        fg9.b bVarNewBuilder = fg9.newBuilder();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bVarNewBuilder.putFields(next, decodeValue(jSONObject.getJSONObject(next)));
            }
        }
        bVar.setMapValue(bVarNewBuilder);
    }

    private iod decodeName(String str) {
        iod iodVarFromString = iod.fromString(str);
        if (this.b.isLocalResourceName(iodVarFromString)) {
            return iodVarFromString.popFirst(5);
        }
        throw new IllegalArgumentException("Resource name is not valid for current instance: " + str);
    }

    private List<rqb> decodeOrderBy(@l1b JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                arrayList.add(rqb.getInstance(jSONObject.optString("direction", "ASCENDING").equals("ASCENDING") ? rqb.a.ASCENDING : rqb.a.DESCENDING, decodeFieldReference(jSONObject.getJSONObject("field"))));
            }
        }
        return arrayList;
    }

    private List<fah> decodePosition(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(x.g);
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(decodeValue(jSONArrayOptJSONArray.getJSONObject(i)));
            }
        }
        return arrayList;
    }

    private v7f decodeSnapshotVersion(Object obj) throws JSONException {
        return new v7f(decodeTimestamp(obj));
    }

    private na1 decodeStartAtBound(@l1b JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        return new na1(decodePosition(jSONObject), jSONObject.optBoolean(itg.d0, false));
    }

    private Timestamp decodeTimestamp(JSONObject jSONObject) {
        return new Timestamp(jSONObject.optLong("seconds"), jSONObject.optInt("nanos"));
    }

    private static long decodeTimezoneOffset(String str) {
        int iIndexOf = str.indexOf(58);
        if (iIndexOf != -1) {
            return ((Long.parseLong(str.substring(0, iIndexOf)) * 60) + Long.parseLong(str.substring(iIndexOf + 1))) * 60;
        }
        throw new IllegalArgumentException("Invalid offset value: " + str);
    }

    private void decodeUnaryFilter(List<tj5> list, JSONObject jSONObject) throws JSONException {
        yg5 yg5VarDecodeFieldReference = decodeFieldReference(jSONObject.getJSONObject("field"));
        String string = jSONObject.getString("op");
        string.hashCode();
        switch (string) {
            case "IS_NAN":
                list.add(hg5.create(yg5VarDecodeFieldReference, hg5.b.EQUAL, wah.b));
                return;
            case "IS_NULL":
                list.add(hg5.create(yg5VarDecodeFieldReference, hg5.b.EQUAL, wah.c));
                return;
            case "IS_NOT_NAN":
                list.add(hg5.create(yg5VarDecodeFieldReference, hg5.b.NOT_EQUAL, wah.b));
                return;
            case "IS_NOT_NULL":
                list.add(hg5.create(yg5VarDecodeFieldReference, hg5.b.NOT_EQUAL, wah.c));
                return;
            default:
                throw new IllegalArgumentException("Unexpected unary filter: " + string);
        }
    }

    private fah decodeValue(JSONObject jSONObject) throws JSONException {
        fah.b bVarNewBuilder = fah.newBuilder();
        if (jSONObject.has("nullValue")) {
            bVarNewBuilder.setNullValue(f1b.NULL_VALUE);
        } else if (jSONObject.has("booleanValue")) {
            bVarNewBuilder.setBooleanValue(jSONObject.optBoolean("booleanValue", false));
        } else if (jSONObject.has("integerValue")) {
            bVarNewBuilder.setIntegerValue(jSONObject.optLong("integerValue"));
        } else if (jSONObject.has("doubleValue")) {
            bVarNewBuilder.setDoubleValue(jSONObject.optDouble("doubleValue"));
        } else if (jSONObject.has("timestampValue")) {
            decodeTimestamp(bVarNewBuilder, jSONObject.get("timestampValue"));
        } else if (jSONObject.has("stringValue")) {
            bVarNewBuilder.setStringValue(jSONObject.optString("stringValue", ""));
        } else if (jSONObject.has("bytesValue")) {
            bVarNewBuilder.setBytesValue(ui1.copyFrom(Base64.decode(jSONObject.getString("bytesValue"), 0)));
        } else if (jSONObject.has("referenceValue")) {
            bVarNewBuilder.setReferenceValue(jSONObject.getString("referenceValue"));
        } else if (jSONObject.has("geoPointValue")) {
            decodeGeoPoint(bVarNewBuilder, jSONObject.getJSONObject("geoPointValue"));
        } else if (jSONObject.has("arrayValue")) {
            decodeArrayValue(bVarNewBuilder, jSONObject.getJSONObject("arrayValue").optJSONArray(x.g));
        } else {
            if (!jSONObject.has("mapValue")) {
                throw new IllegalArgumentException("Unexpected value type: " + jSONObject);
            }
            decodeMapValue(bVarNewBuilder, jSONObject.getJSONObject("mapValue").optJSONObject("fields"));
        }
        return bVarNewBuilder.build();
    }

    private List<tj5> decodeWhere(@l1b JSONObject jSONObject) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null) {
            decodeFilter(arrayList, jSONObject);
        }
        return arrayList;
    }

    private static int parseNanos(String str) {
        int iCharAt = 0;
        for (int i = 0; i < 9; i++) {
            iCharAt *= 10;
            if (i < str.length()) {
                if (str.charAt(i) < '0' || str.charAt(i) > '9') {
                    throw new IllegalArgumentException("Invalid nanoseconds: " + str);
                }
                iCharAt += str.charAt(i) - '0';
            }
        }
        return iCharAt;
    }

    private void verifyCollectionSelector(JSONArray jSONArray) {
        if (jSONArray.length() != 1) {
            throw new IllegalArgumentException("Only queries with a single 'from' clause are supported by the Android SDK");
        }
    }

    private void verifyNoOffset(JSONObject jSONObject) {
        if (jSONObject.has(svg.c.R)) {
            throw new IllegalArgumentException("Queries with offsets are not supported by the Android SDK");
        }
    }

    private void verifyNoSelect(JSONObject jSONObject) {
        if (jSONObject.has("select")) {
            throw new IllegalArgumentException("Queries with 'select' statements are not supported by the Android SDK");
        }
    }

    public zf1 a(JSONObject jSONObject) throws JSONException {
        fb4 fb4VarFromPath = fb4.fromPath(decodeName(jSONObject.getString("name")));
        v7f v7fVarDecodeSnapshotVersion = decodeSnapshotVersion(jSONObject.get("updateTime"));
        fah.b bVarNewBuilder = fah.newBuilder();
        decodeMapValue(bVarNewBuilder, jSONObject.getJSONObject("fields"));
        return new zf1(doa.newFoundDocument(fb4VarFromPath, v7fVarDecodeSnapshotVersion, t3b.fromMap(bVarNewBuilder.getMapValue().getFieldsMap())));
    }

    public ig1 decodeBundleMetadata(JSONObject jSONObject) throws JSONException {
        return new ig1(jSONObject.getString("id"), jSONObject.getInt("version"), decodeSnapshotVersion(jSONObject.get("createTime")), jSONObject.getInt("totalDocuments"), jSONObject.getLong("totalBytes"));
    }

    public pg1 decodeBundledDocumentMetadata(JSONObject jSONObject) throws JSONException {
        fb4 fb4VarFromPath = fb4.fromPath(decodeName(jSONObject.getString("name")));
        v7f v7fVarDecodeSnapshotVersion = decodeSnapshotVersion(jSONObject.get("readTime"));
        boolean zOptBoolean = jSONObject.optBoolean("exists", false);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("queries");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(jSONArrayOptJSONArray.getString(i));
            }
        }
        return new pg1(fb4VarFromPath, v7fVarDecodeSnapshotVersion, zOptBoolean, arrayList);
    }

    public ksa decodeNamedQuery(JSONObject jSONObject) throws JSONException {
        return new ksa(jSONObject.getString("name"), decodeBundledQuery(jSONObject.getJSONObject("bundledQuery")), decodeSnapshotVersion(jSONObject.get("readTime")));
    }

    private Timestamp decodeTimestamp(String str) {
        try {
            int iIndexOf = str.indexOf(84);
            if (iIndexOf == -1) {
                throw new IllegalArgumentException("Invalid timestamp: " + str);
            }
            int iIndexOf2 = str.indexOf(90, iIndexOf);
            if (iIndexOf2 == -1) {
                iIndexOf2 = str.indexOf(43, iIndexOf);
            }
            if (iIndexOf2 == -1) {
                iIndexOf2 = str.indexOf(45, iIndexOf);
            }
            if (iIndexOf2 == -1) {
                throw new IllegalArgumentException("Invalid timestamp: Missing valid timezone offset: " + str);
            }
            int nanos = 0;
            String strSubstring = str.substring(0, iIndexOf2);
            String strSubstring2 = "";
            int iIndexOf3 = strSubstring.indexOf(46);
            if (iIndexOf3 != -1) {
                String strSubstring3 = strSubstring.substring(0, iIndexOf3);
                strSubstring2 = strSubstring.substring(iIndexOf3 + 1);
                strSubstring = strSubstring3;
            }
            long time = this.a.parse(strSubstring).getTime() / 1000;
            if (!strSubstring2.isEmpty()) {
                nanos = parseNanos(strSubstring2);
            }
            if (str.charAt(iIndexOf2) != 'Z') {
                long jDecodeTimezoneOffset = decodeTimezoneOffset(str.substring(iIndexOf2 + 1));
                time = str.charAt(iIndexOf2) == '+' ? time - jDecodeTimezoneOffset : time + jDecodeTimezoneOffset;
            } else if (str.length() != iIndexOf2 + 1) {
                throw new IllegalArgumentException("Invalid timestamp: Invalid trailing data \"" + str.substring(iIndexOf2) + "\"");
            }
            return new Timestamp(time, nanos);
        } catch (ParseException e) {
            throw new IllegalArgumentException("Failed to parse timestamp", e);
        }
    }

    private Timestamp decodeTimestamp(Object obj) throws JSONException {
        if (obj instanceof String) {
            return decodeTimestamp((String) obj);
        }
        if (obj instanceof JSONObject) {
            return decodeTimestamp((JSONObject) obj);
        }
        throw new IllegalArgumentException("Timestamps must be either ISO 8601-formatted strings or JSON objects");
    }

    private void decodeTimestamp(fah.b bVar, Object obj) throws JSONException {
        Timestamp timestampDecodeTimestamp = decodeTimestamp(obj);
        bVar.setTimestampValue(scg.newBuilder().setSeconds(timestampDecodeTimestamp.getSeconds()).setNanos(timestampDecodeTimestamp.getNanoseconds()));
    }
}
