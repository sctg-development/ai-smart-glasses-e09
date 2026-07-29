package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class jmd {

    @dza
    public static final a a = new a(null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @fpd({fpd.a.LIBRARY})
        public final boolean isValidJSON(@dza String str) {
            t08.checkNotNullParameter(str, "jsonString");
            if (str.length() == 0) {
                return false;
            }
            try {
                new JSONObject(str);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        private a() {
        }
    }

    @lb8
    @fpd({fpd.a.LIBRARY})
    public static final boolean isValidJSON(@dza String str) {
        return a.isValidJSON(str);
    }
}
