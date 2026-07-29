package defpackage;

import android.database.Cursor;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public final class ol6 {

    @dza
    public static final a d = new a(null);

    @dza
    public static final String[] e = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    @dza
    @cb8
    public final String a;

    @dza
    @cb8
    public final Set<String> b;

    @dza
    @cb8
    public final Set<String> c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private final Set<String> readColumns(brf brfVar, String str) {
            Set setCreateSetBuilder = une.createSetBuilder();
            Cursor cursorQuery = brfVar.query("PRAGMA table_info(`" + str + "`)");
            try {
                if (cursorQuery.getColumnCount() > 0) {
                    int columnIndex = cursorQuery.getColumnIndex("name");
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(columnIndex);
                        t08.checkNotNullExpressionValue(string, "cursor.getString(nameIndex)");
                        setCreateSetBuilder.add(string);
                    }
                }
                u1h u1hVar = u1h.a;
                g32.closeFinally(cursorQuery, null);
                return une.build(setCreateSetBuilder);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    g32.closeFinally(cursorQuery, th);
                    throw th2;
                }
            }
        }

        private final Set<String> readOptions(brf brfVar, String str) {
            Cursor cursorQuery = brfVar.query("SELECT * FROM sqlite_master WHERE `name` = '" + str + '\'');
            try {
                String string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("sql")) : "";
                g32.closeFinally(cursorQuery, null);
                t08.checkNotNullExpressionValue(string, "sql");
                return parseOptions(string);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    g32.closeFinally(cursorQuery, th);
                    throw th2;
                }
            }
        }

        @lb8
        @dza
        @mkh
        public final Set<String> parseOptions(@dza String str) {
            Character ch;
            t08.checkNotNullParameter(str, "createStatement");
            if (str.length() == 0) {
                return vne.emptySet();
            }
            String strSubstring = str.substring(zlf.indexOf$default((CharSequence) str, '(', 0, false, 6, (Object) null) + 1, zlf.lastIndexOf$default((CharSequence) str, ')', 0, false, 6, (Object) null));
            t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            ArrayList arrayList = new ArrayList();
            ArrayDeque arrayDeque = new ArrayDeque();
            int i = -1;
            int i2 = 0;
            int i3 = 0;
            while (i2 < strSubstring.length()) {
                char cCharAt = strSubstring.charAt(i2);
                int i4 = i3 + 1;
                if (cCharAt == '\'' || cCharAt == '\"' || cCharAt == '`') {
                    if (arrayDeque.isEmpty()) {
                        arrayDeque.push(Character.valueOf(cCharAt));
                    } else {
                        Character ch2 = (Character) arrayDeque.peek();
                        if (ch2 != null && ch2.charValue() == cCharAt) {
                            arrayDeque.pop();
                        }
                    }
                } else if (cCharAt == '[') {
                    if (arrayDeque.isEmpty()) {
                        arrayDeque.push(Character.valueOf(cCharAt));
                    }
                } else if (cCharAt == ']') {
                    if (!arrayDeque.isEmpty() && (ch = (Character) arrayDeque.peek()) != null && ch.charValue() == '[') {
                        arrayDeque.pop();
                    }
                } else if (cCharAt == ',' && arrayDeque.isEmpty()) {
                    String strSubstring2 = strSubstring.substring(i + 1, i3);
                    t08.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    int length = strSubstring2.length() - 1;
                    int i5 = 0;
                    boolean z = false;
                    while (i5 <= length) {
                        boolean z2 = t08.compare((int) strSubstring2.charAt(!z ? i5 : length), 32) <= 0;
                        if (z) {
                            if (!z2) {
                                break;
                            }
                            length--;
                        } else if (z2) {
                            i5++;
                        } else {
                            z = true;
                        }
                    }
                    arrayList.add(strSubstring2.subSequence(i5, length + 1).toString());
                    i = i3;
                }
                i2++;
                i3 = i4;
            }
            String strSubstring3 = strSubstring.substring(i + 1);
            t08.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String).substring(startIndex)");
            arrayList.add(zlf.trim((CharSequence) strSubstring3).toString());
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                String str2 = (String) obj;
                for (String str3 : ol6.e) {
                    if (ulf.startsWith$default(str2, str3, false, 2, null)) {
                        arrayList2.add(obj);
                        break;
                    }
                }
            }
            return d92.toSet(arrayList2);
        }

        @lb8
        @dza
        @nrf({"SyntheticAccessor"})
        public final ol6 read(@dza brf brfVar, @dza String str) {
            t08.checkNotNullParameter(brfVar, "database");
            t08.checkNotNullParameter(str, "tableName");
            return new ol6(str, readColumns(brfVar, str), readOptions(brfVar, str));
        }

        private a() {
        }
    }

    public ol6(@dza String str, @dza Set<String> set, @dza Set<String> set2) {
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(set, "columns");
        t08.checkNotNullParameter(set2, "options");
        this.a = str;
        this.b = set;
        this.c = set2;
    }

    @lb8
    @dza
    @mkh
    public static final Set<String> parseOptions(@dza String str) {
        return d.parseOptions(str);
    }

    @lb8
    @dza
    @nrf({"SyntheticAccessor"})
    public static final ol6 read(@dza brf brfVar, @dza String str) {
        return d.read(brfVar, str);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ol6)) {
            return false;
        }
        ol6 ol6Var = (ol6) obj;
        if (t08.areEqual(this.a, ol6Var.a) && t08.areEqual(this.b, ol6Var.b)) {
            return t08.areEqual(this.c, ol6Var.c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @dza
    public String toString() {
        return "FtsTableInfo{name='" + this.a + "', columns=" + this.b + ", options=" + this.c + "'}";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ol6(@dza String str, @dza Set<String> set, @dza String str2) {
        this(str, set, d.parseOptions(str2));
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(set, "columns");
        t08.checkNotNullParameter(str2, "createSql");
    }
}
