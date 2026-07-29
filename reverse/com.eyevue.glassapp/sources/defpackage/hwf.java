package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public final class hwf {
    private static final Map<String, gwf.a> readColumns(brf brfVar, String str) {
        Cursor cursorQuery = brfVar.query("PRAGMA table_info(`" + str + "`)");
        try {
            if (cursorQuery.getColumnCount() <= 0) {
                Map<String, gwf.a> mapEmptyMap = pg9.emptyMap();
                g32.closeFinally(cursorQuery, null);
                return mapEmptyMap;
            }
            int columnIndex = cursorQuery.getColumnIndex("name");
            int columnIndex2 = cursorQuery.getColumnIndex("type");
            int columnIndex3 = cursorQuery.getColumnIndex("notnull");
            int columnIndex4 = cursorQuery.getColumnIndex("pk");
            int columnIndex5 = cursorQuery.getColumnIndex("dflt_value");
            Map mapCreateMapBuilder = og9.createMapBuilder();
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(columnIndex);
                String string2 = cursorQuery.getString(columnIndex2);
                boolean z = cursorQuery.getInt(columnIndex3) != 0;
                int i = cursorQuery.getInt(columnIndex4);
                String string3 = cursorQuery.getString(columnIndex5);
                t08.checkNotNullExpressionValue(string, "name");
                t08.checkNotNullExpressionValue(string2, "type");
                mapCreateMapBuilder.put(string, new gwf.a(string, string2, z, i, string3, 2));
            }
            Map<String, gwf.a> mapBuild = og9.build(mapCreateMapBuilder);
            g32.closeFinally(cursorQuery, null);
            return mapBuild;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(cursorQuery, th);
                throw th2;
            }
        }
    }

    private static final List<gwf.e> readForeignKeyFieldMappings(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex(svg.h.c);
        int columnIndex4 = cursor.getColumnIndex("to");
        List listCreateListBuilder = s82.createListBuilder();
        while (cursor.moveToNext()) {
            int i = cursor.getInt(columnIndex);
            int i2 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            t08.checkNotNullExpressionValue(string, "cursor.getString(fromColumnIndex)");
            String string2 = cursor.getString(columnIndex4);
            t08.checkNotNullExpressionValue(string2, "cursor.getString(toColumnIndex)");
            listCreateListBuilder.add(new gwf.e(i, i2, string, string2));
        }
        return d92.sorted(s82.build(listCreateListBuilder));
    }

    private static final Set<gwf.d> readForeignKeys(brf brfVar, String str) {
        Cursor cursorQuery = brfVar.query("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = cursorQuery.getColumnIndex("id");
            int columnIndex2 = cursorQuery.getColumnIndex("seq");
            int columnIndex3 = cursorQuery.getColumnIndex("table");
            int columnIndex4 = cursorQuery.getColumnIndex("on_delete");
            int columnIndex5 = cursorQuery.getColumnIndex("on_update");
            List<gwf.e> foreignKeyFieldMappings = readForeignKeyFieldMappings(cursorQuery);
            cursorQuery.moveToPosition(-1);
            Set setCreateSetBuilder = une.createSetBuilder();
            while (cursorQuery.moveToNext()) {
                if (cursorQuery.getInt(columnIndex2) == 0) {
                    int i = cursorQuery.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<gwf.e> arrayList3 = new ArrayList();
                    for (Object obj : foreignKeyFieldMappings) {
                        if (((gwf.e) obj).getId() == i) {
                            arrayList3.add(obj);
                        }
                    }
                    for (gwf.e eVar : arrayList3) {
                        arrayList.add(eVar.getFrom());
                        arrayList2.add(eVar.getTo());
                    }
                    String string = cursorQuery.getString(columnIndex3);
                    t08.checkNotNullExpressionValue(string, "cursor.getString(tableColumnIndex)");
                    String string2 = cursorQuery.getString(columnIndex4);
                    t08.checkNotNullExpressionValue(string2, "cursor.getString(onDeleteColumnIndex)");
                    String string3 = cursorQuery.getString(columnIndex5);
                    t08.checkNotNullExpressionValue(string3, "cursor.getString(onUpdateColumnIndex)");
                    setCreateSetBuilder.add(new gwf.d(string, string2, string3, arrayList, arrayList2));
                }
            }
            Set<gwf.d> setBuild = une.build(setCreateSetBuilder);
            g32.closeFinally(cursorQuery, null);
            return setBuild;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(cursorQuery, th);
                throw th2;
            }
        }
    }

    private static final gwf.f readIndex(brf brfVar, String str, boolean z) {
        Cursor cursorQuery = brfVar.query("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorQuery.getColumnIndex("seqno");
            int columnIndex2 = cursorQuery.getColumnIndex(u32.m);
            int columnIndex3 = cursorQuery.getColumnIndex("name");
            int columnIndex4 = cursorQuery.getColumnIndex(ax4.g);
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (cursorQuery.moveToNext()) {
                    if (cursorQuery.getInt(columnIndex2) >= 0) {
                        int i = cursorQuery.getInt(columnIndex);
                        String string = cursorQuery.getString(columnIndex3);
                        String str2 = cursorQuery.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer numValueOf = Integer.valueOf(i);
                        t08.checkNotNullExpressionValue(string, "columnName");
                        treeMap.put(numValueOf, string);
                        treeMap2.put(Integer.valueOf(i), str2);
                    }
                }
                Collection collectionValues = treeMap.values();
                t08.checkNotNullExpressionValue(collectionValues, "columnsMap.values");
                List list = d92.toList(collectionValues);
                Collection collectionValues2 = treeMap2.values();
                t08.checkNotNullExpressionValue(collectionValues2, "ordersMap.values");
                gwf.f fVar = new gwf.f(str, z, list, d92.toList(collectionValues2));
                g32.closeFinally(cursorQuery, null);
                return fVar;
            }
            g32.closeFinally(cursorQuery, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(cursorQuery, th);
                throw th2;
            }
        }
    }

    private static final Set<gwf.f> readIndices(brf brfVar, String str) {
        Cursor cursorQuery = brfVar.query("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = cursorQuery.getColumnIndex("name");
            int columnIndex2 = cursorQuery.getColumnIndex("origin");
            int columnIndex3 = cursorQuery.getColumnIndex(iv4.b);
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                Set setCreateSetBuilder = une.createSetBuilder();
                while (cursorQuery.moveToNext()) {
                    if (t08.areEqual("c", cursorQuery.getString(columnIndex2))) {
                        String string = cursorQuery.getString(columnIndex);
                        boolean z = true;
                        if (cursorQuery.getInt(columnIndex3) != 1) {
                            z = false;
                        }
                        t08.checkNotNullExpressionValue(string, "name");
                        gwf.f index = readIndex(brfVar, string, z);
                        if (index == null) {
                            g32.closeFinally(cursorQuery, null);
                            return null;
                        }
                        setCreateSetBuilder.add(index);
                    }
                }
                Set<gwf.f> setBuild = une.build(setCreateSetBuilder);
                g32.closeFinally(cursorQuery, null);
                return setBuild;
            }
            g32.closeFinally(cursorQuery, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(cursorQuery, th);
                throw th2;
            }
        }
    }

    @dza
    public static final gwf readTableInfo(@dza brf brfVar, @dza String str) {
        t08.checkNotNullParameter(brfVar, "database");
        t08.checkNotNullParameter(str, "tableName");
        return new gwf(str, readColumns(brfVar, str), readForeignKeys(brfVar, str), readIndices(brfVar, str));
    }
}
