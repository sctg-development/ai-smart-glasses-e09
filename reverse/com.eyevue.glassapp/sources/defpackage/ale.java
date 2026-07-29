package defpackage;

import com.google.firebase.Timestamp;

/* JADX INFO: loaded from: classes5.dex */
public final class ale {
    public static final String a = "server_timestamp";
    public static final String b = "__type__";
    public static final String c = "__previous_value__";
    public static final String d = "__local_write_time__";

    private ale() {
    }

    public static scg getLocalWriteTime(fah fahVar) {
        return fahVar.getMapValue().getFieldsOrThrow(d).getTimestampValue();
    }

    @l1b
    public static fah getPreviousValue(fah fahVar) {
        fah fieldsOrDefault = fahVar.getMapValue().getFieldsOrDefault(c, null);
        return isServerTimestamp(fieldsOrDefault) ? getPreviousValue(fieldsOrDefault) : fieldsOrDefault;
    }

    public static boolean isServerTimestamp(@l1b fah fahVar) {
        fah fieldsOrDefault = fahVar != null ? fahVar.getMapValue().getFieldsOrDefault("__type__", null) : null;
        return fieldsOrDefault != null && a.equals(fieldsOrDefault.getStringValue());
    }

    public static fah valueOf(Timestamp timestamp, @l1b fah fahVar) {
        fah fahVarBuild = fah.newBuilder().setStringValue(a).build();
        fg9.b bVarPutFields = fg9.newBuilder().putFields("__type__", fahVarBuild).putFields(d, fah.newBuilder().setTimestampValue(scg.newBuilder().setSeconds(timestamp.getSeconds()).setNanos(timestamp.getNanoseconds())).build());
        if (isServerTimestamp(fahVar)) {
            fahVar = getPreviousValue(fahVar);
        }
        if (fahVar != null) {
            bVarPutFields.putFields(c, fahVar);
        }
        return fah.newBuilder().setMapValue(bVarPutFields).build();
    }
}
