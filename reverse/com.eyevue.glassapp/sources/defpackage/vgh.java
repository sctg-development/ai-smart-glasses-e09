package defpackage;

import android.database.Cursor;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public final class vgh {

    @dza
    public static final a c = new a(null);

    @dza
    @cb8
    public final String a;

    @cb8
    @k1b
    public final String b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final vgh read(@dza brf brfVar, @dza String str) {
            vgh vghVar;
            t08.checkNotNullParameter(brfVar, "database");
            t08.checkNotNullParameter(str, "viewName");
            Cursor cursorQuery = brfVar.query("SELECT name, sql FROM sqlite_master WHERE type = 'view' AND name = '" + str + '\'');
            try {
                if (cursorQuery.moveToFirst()) {
                    String string = cursorQuery.getString(0);
                    t08.checkNotNullExpressionValue(string, "cursor.getString(0)");
                    vghVar = new vgh(string, cursorQuery.getString(1));
                } else {
                    vghVar = new vgh(str, null);
                }
                g32.closeFinally(cursorQuery, null);
                return vghVar;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    g32.closeFinally(cursorQuery, th);
                    throw th2;
                }
            }
        }

        private a() {
        }
    }

    public vgh(@dza String str, @k1b String str2) {
        t08.checkNotNullParameter(str, "name");
        this.a = str;
        this.b = str2;
    }

    @lb8
    @dza
    public static final vgh read(@dza brf brfVar, @dza String str) {
        return c.read(brfVar, str);
    }

    public boolean equals(@k1b Object obj) {
        boolean zAreEqual;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vgh)) {
            return false;
        }
        vgh vghVar = (vgh) obj;
        if (t08.areEqual(this.a, vghVar.a)) {
            String str = this.b;
            String str2 = vghVar.b;
            if (str != null) {
                zAreEqual = t08.areEqual(str, str2);
            } else {
                zAreEqual = str2 == null;
            }
            if (zAreEqual) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @dza
    public String toString() {
        return "ViewInfo{name='" + this.a + "', sql='" + this.b + "'}";
    }
}
