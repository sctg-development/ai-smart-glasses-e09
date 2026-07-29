package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzpu;
import defpackage.ayh;
import defpackage.t60;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class zzad extends zzos {
    private String zza;
    private Set zzb;
    private Map zzc;
    private Long zzd;
    private Long zze;

    public zzad(zzpg zzpgVar) {
        super(zzpgVar);
    }

    private final zzy zzc(Integer num) {
        if (this.zzc.containsKey(num)) {
            return (zzy) this.zzc.get(num);
        }
        zzy zzyVar = new zzy(this, this.zza, null);
        this.zzc.put(num, zzyVar);
        return zzyVar;
    }

    private final boolean zzd(int i, int i2) {
        zzy zzyVar = (zzy) this.zzc.get(Integer.valueOf(i));
        if (zzyVar == null) {
            return false;
        }
        return zzyVar.zzc().get(i2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0256  */
    /* JADX WARN: Code duplicated, block: B:101:0x025e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0269  */
    /* JADX WARN: Code duplicated, block: B:107:0x0295 A[Catch: all -> 0x02b0, SQLiteException -> 0x02b3, LOOP:11: B:107:0x0295->B:509:?, LOOP_START, TryCatch #9 {all -> 0x02b0, blocks: (B:105:0x028f, B:107:0x0295, B:109:0x02a6, B:115:0x02b5, B:118:0x02ca, B:126:0x02d7), top: B:442:0x0285 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x02a6 A[Catch: all -> 0x02b0, SQLiteException -> 0x02b3, TryCatch #9 {all -> 0x02b0, blocks: (B:105:0x028f, B:107:0x0295, B:109:0x02a6, B:115:0x02b5, B:118:0x02ca, B:126:0x02d7), top: B:442:0x0285 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x02ca A[Catch: all -> 0x02b0, SQLiteException -> 0x02b3, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x02b0, blocks: (B:105:0x028f, B:107:0x0295, B:109:0x02a6, B:115:0x02b5, B:118:0x02ca, B:126:0x02d7), top: B:442:0x0285 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0306  */
    /* JADX WARN: Code duplicated, block: B:135:0x0314  */
    /* JADX WARN: Code duplicated, block: B:137:0x032b  */
    /* JADX WARN: Code duplicated, block: B:161:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:163:0x0400  */
    /* JADX WARN: Code duplicated, block: B:167:0x040d  */
    /* JADX WARN: Code duplicated, block: B:169:0x042e  */
    /* JADX WARN: Code duplicated, block: B:175:0x0443  */
    /* JADX WARN: Code duplicated, block: B:179:0x045d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0466  */
    /* JADX WARN: Code duplicated, block: B:184:0x0472  */
    /* JADX WARN: Code duplicated, block: B:190:0x0489  */
    /* JADX WARN: Code duplicated, block: B:196:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:199:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:201:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:203:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:204:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:209:0x0510 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:234:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:237:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:239:0x05db  */
    /* JADX WARN: Code duplicated, block: B:243:0x0602  */
    /* JADX WARN: Code duplicated, block: B:251:0x0645 A[Catch: all -> 0x0676, SQLiteException -> 0x0682, LOOP:8: B:251:0x0645->B:271:0x06a5, LOOP_START, PHI: r5
      0x0645: PHI (r5v32 java.lang.String) = (r5v24 java.lang.String), (r5v36 java.lang.String) binds: [B:250:0x0643, B:271:0x06a5] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #15 {all -> 0x0676, blocks: (B:249:0x063f, B:251:0x0645, B:252:0x064a, B:254:0x065b, B:257:0x066d, B:263:0x067e, B:268:0x069a, B:267:0x0687, B:273:0x06aa), top: B:448:0x063f }] */
    /* JADX WARN: Code duplicated, block: B:256:0x066b  */
    /* JADX WARN: Code duplicated, block: B:262:0x067a  */
    /* JADX WARN: Code duplicated, block: B:271:0x06a5 A[LOOP:8: B:251:0x0645->B:271:0x06a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:272:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:289:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:293:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:295:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:299:0x070b  */
    /* JADX WARN: Code duplicated, block: B:305:0x073c  */
    /* JADX WARN: Code duplicated, block: B:307:0x076b A[LOOP:10: B:303:0x0736->B:307:0x076b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:311:0x0783  */
    /* JADX WARN: Code duplicated, block: B:316:0x079f  */
    /* JADX WARN: Code duplicated, block: B:319:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:322:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:324:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:330:0x0804 A[Catch: all -> 0x0833, SQLiteException -> 0x0835, LOOP:3: B:330:0x0804->B:349:0x0862, LOOP_START, PHI: r3
      0x0804: PHI (r3v59 java.util.Iterator) = (r3v52 java.util.Iterator), (r3v61 java.util.Iterator) binds: [B:329:0x0802, B:349:0x0862] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #10 {all -> 0x0833, blocks: (B:328:0x07fe, B:330:0x0804, B:331:0x0809, B:333:0x081a, B:335:0x082a, B:341:0x083b, B:346:0x0857, B:343:0x0842, B:345:0x0850, B:364:0x0881, B:353:0x0869), top: B:443:0x07fe }] */
    /* JADX WARN: Code duplicated, block: B:335:0x082a A[Catch: all -> 0x0833, SQLiteException -> 0x0835, TryCatch #10 {all -> 0x0833, blocks: (B:328:0x07fe, B:330:0x0804, B:331:0x0809, B:333:0x081a, B:335:0x082a, B:341:0x083b, B:346:0x0857, B:343:0x0842, B:345:0x0850, B:364:0x0881, B:353:0x0869), top: B:443:0x07fe }] */
    /* JADX WARN: Code duplicated, block: B:340:0x0839  */
    /* JADX WARN: Code duplicated, block: B:349:0x0862 A[LOOP:3: B:330:0x0804->B:349:0x0862, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:352:0x0867  */
    /* JADX WARN: Code duplicated, block: B:371:0x08a3  */
    /* JADX WARN: Code duplicated, block: B:375:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:379:0x08da  */
    /* JADX WARN: Code duplicated, block: B:382:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:384:0x0902  */
    /* JADX WARN: Code duplicated, block: B:386:0x0910  */
    /* JADX WARN: Code duplicated, block: B:387:0x091b  */
    /* JADX WARN: Code duplicated, block: B:389:0x0949  */
    /* JADX WARN: Code duplicated, block: B:392:0x0953  */
    /* JADX WARN: Code duplicated, block: B:401:0x099c  */
    /* JADX WARN: Code duplicated, block: B:402:0x09a5  */
    /* JADX WARN: Code duplicated, block: B:406:0x09b6 A[PHI: r16 r31
      0x09b6: PHI (r16v13 java.lang.String) = (r16v14 java.lang.String), (r1v18 java.lang.String) binds: [B:405:0x09b4, B:403:0x09a6] A[DONT_GENERATE, DONT_INLINE]
      0x09b6: PHI (r31v6 java.util.Map) = (r31v7 java.util.Map), (r31v9 java.util.Map) binds: [B:405:0x09b4, B:403:0x09a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:411:0x09db  */
    /* JADX WARN: Code duplicated, block: B:416:0x0a37 A[Catch: SQLiteException -> 0x0a4d, TRY_LEAVE, TryCatch #32 {SQLiteException -> 0x0a4d, blocks: (B:414:0x0a2d, B:416:0x0a37), top: B:465:0x0a2d }] */
    /* JADX WARN: Code duplicated, block: B:424:0x0a66  */
    /* JADX WARN: Code duplicated, block: B:480:0x085d A[EDGE_INSN: B:480:0x085d->B:348:0x085d BREAK  A[LOOP:3: B:330:0x0804->B:349:0x0862], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:481:0x08c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:483:0x09bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:484:0x0988 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:487:0x09b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:490:0x0a4a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:493:0x0799 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:494:0x0799 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:495:0x05f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:499:0x06a0 A[EDGE_INSN: B:499:0x06a0->B:270:0x06a0 BREAK  A[LOOP:8: B:251:0x0645->B:271:0x06a5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:501:0x072b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:502:0x071d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:506:0x077d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:507:0x0777 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:511:0x056e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:517:0x044f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:520:0x043d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:523:0x0495 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:526:0x0483 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:538:0x0331 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:552:0x0213 A[EDGE_INSN: B:552:0x0213->B:81:0x0213 BREAK  A[LOOP:20: B:70:0x01c7->B:82:0x0219], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0175  */
    /* JADX WARN: Code duplicated, block: B:62:0x01aa A[Catch: all -> 0x01b8, SQLiteException -> 0x01bb, TRY_LEAVE, TryCatch #19 {all -> 0x01b8, blocks: (B:60:0x01a4, B:62:0x01aa, B:69:0x01c2, B:70:0x01c7, B:71:0x01d1, B:72:0x01e1, B:79:0x020d, B:74:0x01f0, B:76:0x0200, B:78:0x0206, B:94:0x0233), top: B:456:0x01a4 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01c2 A[Catch: all -> 0x01b8, SQLiteException -> 0x01bb, TRY_ENTER, TryCatch #19 {all -> 0x01b8, blocks: (B:60:0x01a4, B:62:0x01aa, B:69:0x01c2, B:70:0x01c7, B:71:0x01d1, B:72:0x01e1, B:79:0x020d, B:74:0x01f0, B:76:0x0200, B:78:0x0206, B:94:0x0233), top: B:456:0x01a4 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0219 A[LOOP:20: B:70:0x01c7->B:82:0x0219, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x024c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v56, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.database.Cursor] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    @ayh
    public final List zzb(String str, List list, List list2, Long l, Long l2, boolean z) throws Throwable {
        int i;
        int i2;
        boolean z2;
        String str2;
        Map map;
        Cursor cursor;
        String str3;
        Cursor cursorQuery;
        Map map2;
        String str4;
        Map map3;
        String str5;
        String str6;
        String str7;
        com.google.android.gms.internal.measurement.zzii zziiVar;
        BitSet bitSet;
        BitSet bitSet2;
        t60 t60Var;
        List<com.google.android.gms.internal.measurement.zzff> list3;
        int i3;
        String str8;
        Iterator it;
        com.google.android.gms.internal.measurement.zzik zzikVar;
        Long lValueOf;
        String str9;
        Map t60Var2;
        SQLiteDatabase sQLiteDatabaseZze;
        ?? r5;
        Cursor cursorRawQuery;
        t60 t60Var3;
        Iterator it2;
        Integer num;
        com.google.android.gms.internal.measurement.zzii zziiVar2;
        List list4;
        Map map4;
        Iterator it3;
        String str10;
        Integer numValueOf;
        List arrayList;
        String str11;
        zzz zzzVar;
        t60 t60Var4;
        Iterator it4;
        com.google.android.gms.internal.measurement.zzhs zzhsVar;
        com.google.android.gms.internal.measurement.zzhs zzhsVarZza;
        zzpg zzpgVar;
        zzbc zzbcVarZzaf;
        long j;
        String strZzd;
        Map mapEmptyMap;
        long j2;
        String str12;
        Iterator it5;
        Integer num2;
        int iIntValue;
        Iterator it6;
        boolean zZzd;
        Map map5;
        Iterator it7;
        zzaa zzaaVar;
        zzav zzavVarZzj;
        String str13;
        t60 t60Var5;
        Cursor cursor2;
        Cursor cursorQuery2;
        Integer numValueOf2;
        List list5;
        List arrayList2;
        String str14;
        String str15;
        ArrayList arrayList3;
        zzav zzavVarZzj2;
        String str16;
        ContentValues contentValues;
        t60 t60Var6;
        Iterator it8;
        String strZzc;
        Map mapEmptyMap2;
        String str17;
        Iterator it9;
        boolean zZzd2;
        com.google.android.gms.internal.measurement.zzfn zzfnVar;
        zzic zzicVar;
        Integer numValueOf3;
        zzac zzacVar;
        Integer numValueOf4;
        zzav zzavVarZzj3;
        String str18;
        t60 t60Var7;
        Cursor cursor3;
        Cursor cursorQuery3;
        Integer numValueOf5;
        List list6;
        List arrayList4;
        t60 t60Var8;
        int i4;
        ?? r6;
        Cursor cursorQuery4;
        List arrayList5;
        String str19 = "current_results";
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(list);
        Preconditions.checkNotNull(list2);
        this.zza = str;
        this.zzb = new HashSet();
        this.zzc = new t60();
        this.zzd = l;
        this.zze = l2;
        Iterator it10 = list.iterator();
        while (true) {
            i = 0;
            i2 = 1;
            if (!it10.hasNext()) {
                z2 = false;
                break;
            }
            if ("_s".equals(((com.google.android.gms.internal.measurement.zzhs) it10.next()).zzd())) {
                z2 = true;
                break;
            }
        }
        zzpu.zza();
        zzic zzicVar2 = this.zzu;
        boolean zZzp = zzicVar2.zzc().zzp(this.zza, zzfy.zzaF);
        zzpu.zza();
        boolean zZzp2 = zzicVar2.zzc().zzp(this.zza, zzfy.zzaE);
        if (z2) {
            zzav zzavVarZzj4 = this.zzg.zzj();
            String str20 = this.zza;
            zzavVarZzj4.zzaw();
            zzavVarZzj4.zzg();
            Preconditions.checkNotEmpty(str20);
            ContentValues contentValues2 = new ContentValues();
            String str21 = "current_session_count";
            contentValues2.put("current_session_count", (Integer) 0);
            try {
                str21 = "events";
                zzavVarZzj4.zze().update("events", contentValues2, "app_id = ?", new String[]{str20});
                str2 = "events";
            } catch (SQLiteException e) {
                zzavVarZzj4.zzu.zzaV().zzb().zzc("Error resetting session-scoped event counts. appId", zzgu.zzl(str20), e);
                str2 = str21;
            }
        }
        Map mapEmptyMap3 = Collections.emptyMap();
        String str22 = "Failed to merge filter. appId";
        String str23 = "Database error querying filters. appId";
        String str24 = "data";
        String str25 = "audience_id";
        if (zZzp2 && zZzp) {
            zzav zzavVarZzj5 = this.zzg.zzj();
            String str26 = this.zza;
            Preconditions.checkNotEmpty(str26);
            t60 t60Var9 = new t60();
            try {
                try {
                    cursorQuery4 = zzavVarZzj5.zze().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str26}, null, null, null);
                    try {
                        if (cursorQuery4.moveToFirst()) {
                            while (true) {
                                try {
                                    com.google.android.gms.internal.measurement.zzff zzffVar = (com.google.android.gms.internal.measurement.zzff) ((com.google.android.gms.internal.measurement.zzfe) zzpk.zzw(com.google.android.gms.internal.measurement.zzff.zzn(), cursorQuery4.getBlob(i2))).zzbc();
                                    if (zzffVar.zzg()) {
                                        Integer numValueOf6 = Integer.valueOf(cursorQuery4.getInt(i));
                                        List list7 = (List) t60Var9.get(numValueOf6);
                                        if (list7 == null) {
                                            arrayList5 = new ArrayList();
                                            t60Var9.put(numValueOf6, arrayList5);
                                        } else {
                                            arrayList5 = list7;
                                        }
                                        arrayList5.add(zzffVar);
                                    }
                                } catch (IOException e2) {
                                    zzavVarZzj5.zzu.zzaV().zzb().zzc("Failed to merge filter. appId", zzgu.zzl(str26), e2);
                                }
                                if (!cursorQuery4.moveToNext()) {
                                    break;
                                }
                                i = 0;
                                i2 = 1;
                            }
                            cursorQuery4.close();
                            map = t60Var9;
                        } else {
                            mapEmptyMap3 = Collections.emptyMap();
                            cursorQuery4.close();
                            map = mapEmptyMap3;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        zzavVarZzj5.zzu.zzaV().zzb().zzc("Database error querying filters. appId", zzgu.zzl(str26), e);
                        mapEmptyMap3 = Collections.emptyMap();
                        if (cursorQuery4 != null) {
                        }
                        map = mapEmptyMap3;
                        zzav zzavVarZzj6 = this.zzg.zzj();
                        String str27 = this.zza;
                        zzavVarZzj6.zzaw();
                        zzavVarZzj6.zzg();
                        Preconditions.checkNotEmpty(str27);
                        cursorQuery = zzavVarZzj6.zze().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str27}, null, null, null);
                        try {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    t60Var8 = new t60();
                                    while (true) {
                                        i4 = cursorQuery.getInt(0);
                                        try {
                                            t60Var8.put(Integer.valueOf(i4), (com.google.android.gms.internal.measurement.zzii) ((com.google.android.gms.internal.measurement.zzih) zzpk.zzw(com.google.android.gms.internal.measurement.zzii.zzi(), cursorQuery.getBlob(1))).zzbc());
                                            str3 = str25;
                                        } catch (IOException e4) {
                                            str3 = str25;
                                            try {
                                                zzavVarZzj6.zzu.zzaV().zzb().zzd("Failed to merge filter results. appId, audienceId, error", zzgu.zzl(str27), Integer.valueOf(i4), e4);
                                            } catch (SQLiteException e5) {
                                                e = e5;
                                                str24 = str24;
                                                zzavVarZzj6.zzu.zzaV().zzb().zzc("Database error querying filter results. appId", zzgu.zzl(str27), e);
                                                Map mapEmptyMap4 = Collections.emptyMap();
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                                map2 = mapEmptyMap4;
                                                if (map2.isEmpty()) {
                                                    str7 = "Database error querying filters. appId";
                                                    str5 = "Failed to merge filter. appId";
                                                    str6 = str3;
                                                } else {
                                                    HashSet<Integer> hashSet = new HashSet(map2.keySet());
                                                    if (z2) {
                                                        String str28 = this.zza;
                                                        zzav zzavVarZzj7 = this.zzg.zzj();
                                                        str9 = this.zza;
                                                        zzavVarZzj7.zzaw();
                                                        zzavVarZzj7.zzg();
                                                        Preconditions.checkNotEmpty(str9);
                                                        t60Var2 = new t60();
                                                        sQLiteDatabaseZze = zzavVarZzj7.zze();
                                                        try {
                                                            try {
                                                                cursorRawQuery = sQLiteDatabaseZze.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str9, str9});
                                                                try {
                                                                    if (cursorRawQuery.moveToFirst()) {
                                                                        do {
                                                                            numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                            arrayList = (List) t60Var2.get(numValueOf);
                                                                            if (arrayList == null) {
                                                                                arrayList = new ArrayList();
                                                                                t60Var2.put(numValueOf, arrayList);
                                                                            }
                                                                            arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                                        } while (cursorRawQuery.moveToNext());
                                                                    } else {
                                                                        t60Var2 = Collections.emptyMap();
                                                                    }
                                                                } catch (SQLiteException e6) {
                                                                    e = e6;
                                                                    zzavVarZzj7.zzu.zzaV().zzb().zzc("Database error querying scoped filters. appId", zzgu.zzl(str9), e);
                                                                    t60Var2 = Collections.emptyMap();
                                                                    if (cursorRawQuery != null) {
                                                                    }
                                                                    Preconditions.checkNotEmpty(str28);
                                                                    Preconditions.checkNotNull(map2);
                                                                    t60Var3 = new t60();
                                                                    if (!map2.isEmpty()) {
                                                                        it2 = map2.keySet().iterator();
                                                                        while (it2.hasNext()) {
                                                                            num = (Integer) it2.next();
                                                                            num.intValue();
                                                                            zziiVar2 = (com.google.android.gms.internal.measurement.zzii) map2.get(num);
                                                                            list4 = (List) t60Var2.get(num);
                                                                            if (list4 != null) {
                                                                            }
                                                                            map4 = t60Var2;
                                                                            it3 = it2;
                                                                            str10 = str23;
                                                                            t60Var3.put(num, zziiVar2);
                                                                            t60Var2 = map4;
                                                                            it2 = it3;
                                                                            str23 = str10;
                                                                        }
                                                                    }
                                                                    str4 = str23;
                                                                    map3 = t60Var3;
                                                                    for (Integer num3 : hashSet) {
                                                                        num3.intValue();
                                                                        zziiVar = (com.google.android.gms.internal.measurement.zzii) map3.get(num3);
                                                                        bitSet = new BitSet();
                                                                        bitSet2 = new BitSet();
                                                                        t60Var = new t60();
                                                                        if (zziiVar != null) {
                                                                            for (com.google.android.gms.internal.measurement.zzhq zzhqVar : zziiVar.zze()) {
                                                                                if (zzhqVar.zza()) {
                                                                                    Integer numValueOf7 = Integer.valueOf(zzhqVar.zzb());
                                                                                    if (zzhqVar.zzc()) {
                                                                                        lValueOf = Long.valueOf(zzhqVar.zzd());
                                                                                    } else {
                                                                                        lValueOf = null;
                                                                                    }
                                                                                    t60Var.put(numValueOf7, lValueOf);
                                                                                }
                                                                            }
                                                                        }
                                                                        t60 t60Var10 = new t60();
                                                                        if (zziiVar != null) {
                                                                            it = zziiVar.zzg().iterator();
                                                                            while (it.hasNext()) {
                                                                                zzikVar = (com.google.android.gms.internal.measurement.zzik) it.next();
                                                                                if (!zzikVar.zza()) {
                                                                                }
                                                                            }
                                                                        }
                                                                        Map map6 = map3;
                                                                        if (zziiVar != null) {
                                                                            i3 = 0;
                                                                            while (i3 < zziiVar.zzb() * 64) {
                                                                                if (zzpk.zzn(zziiVar.zza(), i3)) {
                                                                                    str8 = str22;
                                                                                    this.zzu.zzaV().zzk().zzc("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i3));
                                                                                    bitSet2.set(i3);
                                                                                    if (zzpk.zzn(zziiVar.zzc(), i3)) {
                                                                                        bitSet.set(i3);
                                                                                    }
                                                                                    i3++;
                                                                                    str22 = str8;
                                                                                } else {
                                                                                    str8 = str22;
                                                                                }
                                                                                t60Var.remove(Integer.valueOf(i3));
                                                                                i3++;
                                                                                str22 = str8;
                                                                            }
                                                                        }
                                                                        String str29 = str22;
                                                                        com.google.android.gms.internal.measurement.zzii zziiVar3 = (com.google.android.gms.internal.measurement.zzii) map2.get(num3);
                                                                        if (!zZzp2) {
                                                                        }
                                                                        this.zzc.put(num3, new zzy(this, this.zza, zziiVar3, bitSet, bitSet2, t60Var, t60Var10, null));
                                                                        str22 = str29;
                                                                        zZzp = zZzp;
                                                                        map = map;
                                                                        map3 = map6;
                                                                        str3 = str3;
                                                                        map2 = map2;
                                                                    }
                                                                    str5 = str22;
                                                                    str6 = str3;
                                                                    str7 = str4;
                                                                    str11 = "Skipping failed audience ID";
                                                                    if (!list.isEmpty()) {
                                                                        zzzVar = new zzz(this, null);
                                                                        t60Var4 = new t60();
                                                                        it4 = list.iterator();
                                                                        while (it4.hasNext()) {
                                                                            zzhsVar = (com.google.android.gms.internal.measurement.zzhs) it4.next();
                                                                            zzhsVarZza = zzzVar.zza(this.zza, zzhsVar);
                                                                            if (zzhsVarZza != null) {
                                                                                zzpgVar = this.zzg;
                                                                                zzbcVarZzaf = zzpgVar.zzj().zzaf(this.zza, zzhsVar, zzhsVarZza.zzd());
                                                                                zzpgVar.zzj().zzh(zzbcVarZzaf);
                                                                                if (!z) {
                                                                                    j = zzbcVarZzaf.zzc;
                                                                                    strZzd = zzhsVarZza.zzd();
                                                                                    mapEmptyMap = (Map) t60Var4.get(strZzd);
                                                                                    if (mapEmptyMap == null) {
                                                                                        zzavVarZzj = zzpgVar.zzj();
                                                                                        str13 = this.zza;
                                                                                        zzavVarZzj.zzaw();
                                                                                        zzavVarZzj.zzg();
                                                                                        Preconditions.checkNotEmpty(str13);
                                                                                        Preconditions.checkNotEmpty(strZzd);
                                                                                        t60Var5 = new t60();
                                                                                        str12 = str6;
                                                                                        str24 = str24;
                                                                                        try {
                                                                                            try {
                                                                                                j2 = j;
                                                                                                try {
                                                                                                    cursorQuery2 = zzavVarZzj.zze().query("event_filters", new String[]{str12, str24}, "app_id=? AND event_name=?", new String[]{str13, strZzd}, null, null, null);
                                                                                                    try {
                                                                                                        try {
                                                                                                            if (cursorQuery2.moveToFirst()) {
                                                                                                                while (true) {
                                                                                                                    try {
                                                                                                                        com.google.android.gms.internal.measurement.zzff zzffVar2 = (com.google.android.gms.internal.measurement.zzff) ((com.google.android.gms.internal.measurement.zzfe) zzpk.zzw(com.google.android.gms.internal.measurement.zzff.zzn(), cursorQuery2.getBlob(1))).zzbc();
                                                                                                                        numValueOf2 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                                                        list5 = (List) t60Var5.get(numValueOf2);
                                                                                                                        if (list5 == null) {
                                                                                                                            str24 = str24;
                                                                                                                            try {
                                                                                                                                arrayList2 = new ArrayList();
                                                                                                                                t60Var5.put(numValueOf2, arrayList2);
                                                                                                                            } catch (SQLiteException e7) {
                                                                                                                                e = e7;
                                                                                                                                cursor2 = cursorQuery2;
                                                                                                                                try {
                                                                                                                                    zzavVarZzj.zzu.zzaV().zzb().zzc(str7, zzgu.zzl(str13), e);
                                                                                                                                    mapEmptyMap = Collections.emptyMap();
                                                                                                                                    if (cursor2 != null) {
                                                                                                                                        cursor2.close();
                                                                                                                                    }
                                                                                                                                } catch (Throwable th) {
                                                                                                                                    th = th;
                                                                                                                                    if (cursor2 != null) {
                                                                                                                                        cursor2.close();
                                                                                                                                    }
                                                                                                                                    throw th;
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            str24 = str24;
                                                                                                                            arrayList2 = list5;
                                                                                                                        }
                                                                                                                        arrayList2.add(zzffVar2);
                                                                                                                    } catch (IOException e8) {
                                                                                                                        str24 = str24;
                                                                                                                        zzavVarZzj.zzu.zzaV().zzb().zzc(str5, zzgu.zzl(str13), e8);
                                                                                                                    }
                                                                                                                    if (!cursorQuery2.moveToNext()) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    str24 = str24;
                                                                                                                }
                                                                                                                cursorQuery2.close();
                                                                                                                mapEmptyMap = t60Var5;
                                                                                                            } else {
                                                                                                                str24 = str24;
                                                                                                                mapEmptyMap = Collections.emptyMap();
                                                                                                                cursorQuery2.close();
                                                                                                            }
                                                                                                        } catch (Throwable th2) {
                                                                                                            th = th2;
                                                                                                            cursor2 = cursorQuery2;
                                                                                                            if (cursor2 != null) {
                                                                                                                cursor2.close();
                                                                                                            }
                                                                                                            throw th;
                                                                                                        }
                                                                                                    } catch (SQLiteException e9) {
                                                                                                        e = e9;
                                                                                                        str24 = str24;
                                                                                                    }
                                                                                                } catch (SQLiteException e10) {
                                                                                                    e = e10;
                                                                                                    cursor2 = null;
                                                                                                    zzavVarZzj.zzu.zzaV().zzb().zzc(str7, zzgu.zzl(str13), e);
                                                                                                    mapEmptyMap = Collections.emptyMap();
                                                                                                    if (cursor2 != null) {
                                                                                                        cursor2.close();
                                                                                                    }
                                                                                                    t60Var4.put(strZzd, mapEmptyMap);
                                                                                                    it5 = mapEmptyMap.keySet().iterator();
                                                                                                    while (it5.hasNext()) {
                                                                                                        num2 = (Integer) it5.next();
                                                                                                        iIntValue = num2.intValue();
                                                                                                        if (this.zzb.contains(num2)) {
                                                                                                            this.zzu.zzaV().zzk().zzb("Skipping failed audience ID", num2);
                                                                                                        } else {
                                                                                                            it6 = ((List) mapEmptyMap.get(num2)).iterator();
                                                                                                            zZzd = true;
                                                                                                            while (true) {
                                                                                                                if (!it6.hasNext()) {
                                                                                                                    map5 = mapEmptyMap;
                                                                                                                    it7 = it5;
                                                                                                                    break;
                                                                                                                }
                                                                                                                com.google.android.gms.internal.measurement.zzff zzffVar3 = (com.google.android.gms.internal.measurement.zzff) it6.next();
                                                                                                                zzaaVar = new zzaa(this, this.zza, iIntValue, zzffVar3);
                                                                                                                map5 = mapEmptyMap;
                                                                                                                it7 = it5;
                                                                                                                zZzd = zzaaVar.zzd(this.zzd, this.zze, zzhsVarZza, j2, zzbcVarZzaf, zzd(iIntValue, zzffVar3.zzb()));
                                                                                                                if (!zZzd) {
                                                                                                                    this.zzb.add(num2);
                                                                                                                    break;
                                                                                                                }
                                                                                                                zzc(num2).zza(zzaaVar);
                                                                                                                mapEmptyMap = map5;
                                                                                                                it5 = it7;
                                                                                                            }
                                                                                                            if (!zZzd) {
                                                                                                                this.zzb.add(num2);
                                                                                                            }
                                                                                                            mapEmptyMap = map5;
                                                                                                            it5 = it7;
                                                                                                        }
                                                                                                    }
                                                                                                    zzzVar = zzzVar;
                                                                                                    it4 = it4;
                                                                                                    str6 = str12;
                                                                                                    str19 = str19;
                                                                                                }
                                                                                            } catch (Throwable th3) {
                                                                                                th = th3;
                                                                                                cursor2 = null;
                                                                                            }
                                                                                        } catch (SQLiteException e11) {
                                                                                            e = e11;
                                                                                            j2 = j;
                                                                                        }
                                                                                        t60Var4.put(strZzd, mapEmptyMap);
                                                                                    } else {
                                                                                        j2 = j;
                                                                                        str12 = str6;
                                                                                    }
                                                                                    it5 = mapEmptyMap.keySet().iterator();
                                                                                    while (it5.hasNext()) {
                                                                                        num2 = (Integer) it5.next();
                                                                                        iIntValue = num2.intValue();
                                                                                        if (this.zzb.contains(num2)) {
                                                                                            this.zzu.zzaV().zzk().zzb("Skipping failed audience ID", num2);
                                                                                        } else {
                                                                                            it6 = ((List) mapEmptyMap.get(num2)).iterator();
                                                                                            zZzd = true;
                                                                                            while (true) {
                                                                                                if (!it6.hasNext()) {
                                                                                                    map5 = mapEmptyMap;
                                                                                                    it7 = it5;
                                                                                                    break;
                                                                                                }
                                                                                                com.google.android.gms.internal.measurement.zzff zzffVar4 = (com.google.android.gms.internal.measurement.zzff) it6.next();
                                                                                                zzaaVar = new zzaa(this, this.zza, iIntValue, zzffVar4);
                                                                                                map5 = mapEmptyMap;
                                                                                                it7 = it5;
                                                                                                zZzd = zzaaVar.zzd(this.zzd, this.zze, zzhsVarZza, j2, zzbcVarZzaf, zzd(iIntValue, zzffVar4.zzb()));
                                                                                                if (!zZzd) {
                                                                                                    this.zzb.add(num2);
                                                                                                    break;
                                                                                                }
                                                                                                zzc(num2).zza(zzaaVar);
                                                                                                mapEmptyMap = map5;
                                                                                                it5 = it7;
                                                                                            }
                                                                                            if (!zZzd) {
                                                                                                this.zzb.add(num2);
                                                                                            }
                                                                                            mapEmptyMap = map5;
                                                                                            it5 = it7;
                                                                                        }
                                                                                    }
                                                                                    zzzVar = zzzVar;
                                                                                    it4 = it4;
                                                                                    str6 = str12;
                                                                                    str19 = str19;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    str14 = str19;
                                                                    str15 = str6;
                                                                    if (!z) {
                                                                        return new ArrayList();
                                                                    }
                                                                    if (!list2.isEmpty()) {
                                                                        t60Var6 = new t60();
                                                                        it8 = list2.iterator();
                                                                        while (it8.hasNext()) {
                                                                            com.google.android.gms.internal.measurement.zziu zziuVar = (com.google.android.gms.internal.measurement.zziu) it8.next();
                                                                            strZzc = zziuVar.zzc();
                                                                            mapEmptyMap2 = (Map) t60Var6.get(strZzc);
                                                                            if (mapEmptyMap2 == null) {
                                                                                zzavVarZzj3 = this.zzg.zzj();
                                                                                str18 = this.zza;
                                                                                zzavVarZzj3.zzaw();
                                                                                zzavVarZzj3.zzg();
                                                                                Preconditions.checkNotEmpty(str18);
                                                                                Preconditions.checkNotEmpty(strZzc);
                                                                                t60Var7 = new t60();
                                                                                str17 = str24;
                                                                                try {
                                                                                    cursorQuery3 = zzavVarZzj3.zze().query("property_filters", new String[]{str15, str17}, "app_id=? AND property_name=?", new String[]{str18, strZzc}, null, null, null);
                                                                                    try {
                                                                                        try {
                                                                                            if (cursorQuery3.moveToFirst()) {
                                                                                                while (true) {
                                                                                                    try {
                                                                                                        com.google.android.gms.internal.measurement.zzfn zzfnVar2 = (com.google.android.gms.internal.measurement.zzfn) ((com.google.android.gms.internal.measurement.zzfm) zzpk.zzw(com.google.android.gms.internal.measurement.zzfn.zzi(), cursorQuery3.getBlob(1))).zzbc();
                                                                                                        numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                                                        list6 = (List) t60Var7.get(numValueOf5);
                                                                                                        if (list6 == null) {
                                                                                                            arrayList4 = new ArrayList();
                                                                                                            t60Var7.put(numValueOf5, arrayList4);
                                                                                                        } else {
                                                                                                            arrayList4 = list6;
                                                                                                        }
                                                                                                        arrayList4.add(zzfnVar2);
                                                                                                    } catch (IOException e12) {
                                                                                                        zzavVarZzj3.zzu.zzaV().zzb().zzc("Failed to merge filter", zzgu.zzl(str18), e12);
                                                                                                    }
                                                                                                    try {
                                                                                                        if (!cursorQuery3.moveToNext()) {
                                                                                                            break;
                                                                                                        }
                                                                                                        it8 = it8;
                                                                                                    } catch (SQLiteException e13) {
                                                                                                        e = e13;
                                                                                                        zzavVarZzj3.zzu.zzaV().zzb().zzc(str7, zzgu.zzl(str18), e);
                                                                                                        mapEmptyMap2 = Collections.emptyMap();
                                                                                                        if (cursorQuery3 != null) {
                                                                                                            cursorQuery3.close();
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                cursorQuery3.close();
                                                                                                mapEmptyMap2 = t60Var7;
                                                                                            } else {
                                                                                                it8 = it8;
                                                                                                mapEmptyMap2 = Collections.emptyMap();
                                                                                                cursorQuery3.close();
                                                                                            }
                                                                                        } catch (Throwable th4) {
                                                                                            th = th4;
                                                                                            cursor3 = cursorQuery3;
                                                                                            if (cursor3 != null) {
                                                                                                cursor3.close();
                                                                                            }
                                                                                            throw th;
                                                                                        }
                                                                                    } catch (SQLiteException e14) {
                                                                                        e = e14;
                                                                                        it8 = it8;
                                                                                    }
                                                                                } catch (SQLiteException e15) {
                                                                                    e = e15;
                                                                                    it8 = it8;
                                                                                    cursorQuery3 = null;
                                                                                } catch (Throwable th5) {
                                                                                    th = th5;
                                                                                    cursor3 = null;
                                                                                }
                                                                                t60Var6.put(strZzc, mapEmptyMap2);
                                                                            } else {
                                                                                it8 = it8;
                                                                                str17 = str24;
                                                                            }
                                                                            for (Integer num4 : mapEmptyMap2.keySet()) {
                                                                                int iIntValue2 = num4.intValue();
                                                                                if (this.zzb.contains(num4)) {
                                                                                    this.zzu.zzaV().zzk().zzb(str11, num4);
                                                                                    break;
                                                                                }
                                                                                it9 = ((List) mapEmptyMap2.get(num4)).iterator();
                                                                                zZzd2 = true;
                                                                                while (true) {
                                                                                    if (it9.hasNext()) {
                                                                                        zzfnVar = (com.google.android.gms.internal.measurement.zzfn) it9.next();
                                                                                        zzicVar = this.zzu;
                                                                                        if (Log.isLoggable(zzicVar.zzaV().zzn(), 2)) {
                                                                                            zzgs zzgsVarZzk = zzicVar.zzaV().zzk();
                                                                                            if (zzfnVar.zza()) {
                                                                                                numValueOf4 = Integer.valueOf(zzfnVar.zzb());
                                                                                            } else {
                                                                                                numValueOf4 = null;
                                                                                            }
                                                                                            zzgsVarZzk.zzd("Evaluating filter. audience, filter, property", num4, numValueOf4, zzicVar.zzl().zzc(zzfnVar.zzc()));
                                                                                            zzicVar.zzaV().zzk().zzb("Filter definition", this.zzg.zzp().zzk(zzfnVar));
                                                                                        } else {
                                                                                            mapEmptyMap2 = mapEmptyMap2;
                                                                                        }
                                                                                        if (zzfnVar.zza()) {
                                                                                        }
                                                                                        zzgs zzgsVarZze = zzicVar.zzaV().zze();
                                                                                        Object objZzl = zzgu.zzl(this.zza);
                                                                                        if (zzfnVar.zza()) {
                                                                                            numValueOf3 = Integer.valueOf(zzfnVar.zzb());
                                                                                        } else {
                                                                                            numValueOf3 = null;
                                                                                        }
                                                                                        zzgsVarZze.zzc("Invalid property filter ID. appId, id", objZzl, String.valueOf(numValueOf3));
                                                                                        this.zzb.add(num4);
                                                                                        mapEmptyMap2 = mapEmptyMap2;
                                                                                        str11 = str11;
                                                                                    } else {
                                                                                        mapEmptyMap2 = mapEmptyMap2;
                                                                                        str11 = str11;
                                                                                    }
                                                                                    if (!zZzd2) {
                                                                                        this.zzb.add(num4);
                                                                                    }
                                                                                    mapEmptyMap2 = mapEmptyMap2;
                                                                                    str11 = str11;
                                                                                    zzc(num4).zza(zzacVar);
                                                                                    mapEmptyMap2 = mapEmptyMap2;
                                                                                    str11 = str11;
                                                                                }
                                                                            }
                                                                            it8 = it8;
                                                                            str24 = str17;
                                                                        }
                                                                    }
                                                                    arrayList3 = new ArrayList();
                                                                    Set<Integer> setKeySet = this.zzc.keySet();
                                                                    setKeySet.removeAll(this.zzb);
                                                                    for (Integer num5 : setKeySet) {
                                                                        int iIntValue3 = num5.intValue();
                                                                        zzy zzyVar = (zzy) this.zzc.get(num5);
                                                                        Preconditions.checkNotNull(zzyVar);
                                                                        com.google.android.gms.internal.measurement.zzhg zzhgVarZzb = zzyVar.zzb(iIntValue3);
                                                                        arrayList3.add(zzhgVarZzb);
                                                                        zzavVarZzj2 = this.zzg.zzj();
                                                                        str16 = this.zza;
                                                                        com.google.android.gms.internal.measurement.zzii zziiVarZzc = zzhgVarZzb.zzc();
                                                                        zzavVarZzj2.zzaw();
                                                                        zzavVarZzj2.zzg();
                                                                        Preconditions.checkNotEmpty(str16);
                                                                        Preconditions.checkNotNull(zziiVarZzc);
                                                                        byte[] bArrZzcc = zziiVarZzc.zzcc();
                                                                        contentValues = new ContentValues();
                                                                        contentValues.put("app_id", str16);
                                                                        contentValues.put(str15, num5);
                                                                        String str30 = str14;
                                                                        contentValues.put(str30, bArrZzcc);
                                                                        try {
                                                                            try {
                                                                                if (zzavVarZzj2.zze().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                                    zzavVarZzj2.zzu.zzaV().zzb().zzb("Failed to insert filter results (got -1). appId", zzgu.zzl(str16));
                                                                                }
                                                                            } catch (SQLiteException e16) {
                                                                                e = e16;
                                                                                zzavVarZzj2.zzu.zzaV().zzb().zzc("Error storing filter results. appId", zzgu.zzl(str16), e);
                                                                            }
                                                                        } catch (SQLiteException e17) {
                                                                            e = e17;
                                                                        }
                                                                        str14 = str30;
                                                                    }
                                                                    return arrayList3;
                                                                }
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                r5 = sQLiteDatabaseZze;
                                                                if (r5 != 0) {
                                                                    r5.close();
                                                                }
                                                                throw th;
                                                            }
                                                        } catch (SQLiteException e18) {
                                                            e = e18;
                                                            cursorRawQuery = null;
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            r5 = 0;
                                                            if (r5 != 0) {
                                                                r5.close();
                                                            }
                                                            throw th;
                                                        }
                                                        cursorRawQuery.close();
                                                        Preconditions.checkNotEmpty(str28);
                                                        Preconditions.checkNotNull(map2);
                                                        t60Var3 = new t60();
                                                        if (!map2.isEmpty()) {
                                                            it2 = map2.keySet().iterator();
                                                            while (it2.hasNext()) {
                                                                num = (Integer) it2.next();
                                                                num.intValue();
                                                                zziiVar2 = (com.google.android.gms.internal.measurement.zzii) map2.get(num);
                                                                list4 = (List) t60Var2.get(num);
                                                                if (list4 != null) {
                                                                }
                                                                map4 = t60Var2;
                                                                it3 = it2;
                                                                str10 = str23;
                                                                t60Var3.put(num, zziiVar2);
                                                                t60Var2 = map4;
                                                                it2 = it3;
                                                                str23 = str10;
                                                            }
                                                        }
                                                        str4 = str23;
                                                        map3 = t60Var3;
                                                    } else {
                                                        str4 = "Database error querying filters. appId";
                                                        map3 = map2;
                                                    }
                                                    while (r16.hasNext()) {
                                                        num3.intValue();
                                                        zziiVar = (com.google.android.gms.internal.measurement.zzii) map3.get(num3);
                                                        bitSet = new BitSet();
                                                        bitSet2 = new BitSet();
                                                        t60Var = new t60();
                                                        if (zziiVar != null) {
                                                            while (r2.hasNext()) {
                                                                if (zzhqVar.zza()) {
                                                                    Integer numValueOf8 = Integer.valueOf(zzhqVar.zzb());
                                                                    if (zzhqVar.zzc()) {
                                                                        lValueOf = Long.valueOf(zzhqVar.zzd());
                                                                    } else {
                                                                        lValueOf = null;
                                                                    }
                                                                    t60Var.put(numValueOf8, lValueOf);
                                                                }
                                                            }
                                                        }
                                                        t60 t60Var11 = new t60();
                                                        if (zziiVar != null) {
                                                            it = zziiVar.zzg().iterator();
                                                            while (it.hasNext()) {
                                                                zzikVar = (com.google.android.gms.internal.measurement.zzik) it.next();
                                                                if (!zzikVar.zza()) {
                                                                }
                                                            }
                                                        }
                                                        Map map7 = map3;
                                                        if (zziiVar != null) {
                                                            i3 = 0;
                                                            while (i3 < zziiVar.zzb() * 64) {
                                                                if (zzpk.zzn(zziiVar.zza(), i3)) {
                                                                    str8 = str22;
                                                                    this.zzu.zzaV().zzk().zzc("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i3));
                                                                    bitSet2.set(i3);
                                                                    if (zzpk.zzn(zziiVar.zzc(), i3)) {
                                                                        bitSet.set(i3);
                                                                    }
                                                                    i3++;
                                                                    str22 = str8;
                                                                } else {
                                                                    str8 = str22;
                                                                }
                                                                t60Var.remove(Integer.valueOf(i3));
                                                                i3++;
                                                                str22 = str8;
                                                            }
                                                        }
                                                        String str210 = str22;
                                                        com.google.android.gms.internal.measurement.zzii zziiVar4 = (com.google.android.gms.internal.measurement.zzii) map2.get(num3);
                                                        if (!zZzp2) {
                                                        }
                                                        this.zzc.put(num3, new zzy(this, this.zza, zziiVar4, bitSet, bitSet2, t60Var, t60Var11, null));
                                                        str22 = str210;
                                                        zZzp = zZzp;
                                                        map = map;
                                                        map3 = map7;
                                                        str3 = str3;
                                                        map2 = map2;
                                                    }
                                                    str5 = str22;
                                                    str6 = str3;
                                                    str7 = str4;
                                                }
                                                str11 = "Skipping failed audience ID";
                                                if (!list.isEmpty()) {
                                                    zzzVar = new zzz(this, null);
                                                    t60Var4 = new t60();
                                                    it4 = list.iterator();
                                                    while (it4.hasNext()) {
                                                        zzhsVar = (com.google.android.gms.internal.measurement.zzhs) it4.next();
                                                        zzhsVarZza = zzzVar.zza(this.zza, zzhsVar);
                                                        if (zzhsVarZza != null) {
                                                            zzpgVar = this.zzg;
                                                            zzbcVarZzaf = zzpgVar.zzj().zzaf(this.zza, zzhsVar, zzhsVarZza.zzd());
                                                            zzpgVar.zzj().zzh(zzbcVarZzaf);
                                                            if (!z) {
                                                                j = zzbcVarZzaf.zzc;
                                                                strZzd = zzhsVarZza.zzd();
                                                                mapEmptyMap = (Map) t60Var4.get(strZzd);
                                                                if (mapEmptyMap == null) {
                                                                    zzavVarZzj = zzpgVar.zzj();
                                                                    str13 = this.zza;
                                                                    zzavVarZzj.zzaw();
                                                                    zzavVarZzj.zzg();
                                                                    Preconditions.checkNotEmpty(str13);
                                                                    Preconditions.checkNotEmpty(strZzd);
                                                                    t60Var5 = new t60();
                                                                    str12 = str6;
                                                                    str24 = str24;
                                                                    j2 = j;
                                                                    cursorQuery2 = zzavVarZzj.zze().query("event_filters", new String[]{str12, str24}, "app_id=? AND event_name=?", new String[]{str13, strZzd}, null, null, null);
                                                                    if (cursorQuery2.moveToFirst()) {
                                                                        while (true) {
                                                                            com.google.android.gms.internal.measurement.zzff zzffVar5 = (com.google.android.gms.internal.measurement.zzff) ((com.google.android.gms.internal.measurement.zzfe) zzpk.zzw(com.google.android.gms.internal.measurement.zzff.zzn(), cursorQuery2.getBlob(1))).zzbc();
                                                                            numValueOf2 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                            list5 = (List) t60Var5.get(numValueOf2);
                                                                            if (list5 == null) {
                                                                                str24 = str24;
                                                                                arrayList2 = new ArrayList();
                                                                                t60Var5.put(numValueOf2, arrayList2);
                                                                            } else {
                                                                                str24 = str24;
                                                                                arrayList2 = list5;
                                                                            }
                                                                            arrayList2.add(zzffVar5);
                                                                            if (!cursorQuery2.moveToNext()) {
                                                                                break;
                                                                                break;
                                                                            }
                                                                            str24 = str24;
                                                                        }
                                                                        cursorQuery2.close();
                                                                        mapEmptyMap = t60Var5;
                                                                    } else {
                                                                        str24 = str24;
                                                                        mapEmptyMap = Collections.emptyMap();
                                                                        cursorQuery2.close();
                                                                    }
                                                                    t60Var4.put(strZzd, mapEmptyMap);
                                                                } else {
                                                                    j2 = j;
                                                                    str12 = str6;
                                                                }
                                                                it5 = mapEmptyMap.keySet().iterator();
                                                                while (it5.hasNext()) {
                                                                    num2 = (Integer) it5.next();
                                                                    iIntValue = num2.intValue();
                                                                    if (this.zzb.contains(num2)) {
                                                                        this.zzu.zzaV().zzk().zzb("Skipping failed audience ID", num2);
                                                                    } else {
                                                                        it6 = ((List) mapEmptyMap.get(num2)).iterator();
                                                                        zZzd = true;
                                                                        while (true) {
                                                                            if (!it6.hasNext()) {
                                                                                map5 = mapEmptyMap;
                                                                                it7 = it5;
                                                                                break;
                                                                            }
                                                                            com.google.android.gms.internal.measurement.zzff zzffVar6 = (com.google.android.gms.internal.measurement.zzff) it6.next();
                                                                            zzaaVar = new zzaa(this, this.zza, iIntValue, zzffVar6);
                                                                            map5 = mapEmptyMap;
                                                                            it7 = it5;
                                                                            zZzd = zzaaVar.zzd(this.zzd, this.zze, zzhsVarZza, j2, zzbcVarZzaf, zzd(iIntValue, zzffVar6.zzb()));
                                                                            if (!zZzd) {
                                                                                this.zzb.add(num2);
                                                                                break;
                                                                            }
                                                                            zzc(num2).zza(zzaaVar);
                                                                            mapEmptyMap = map5;
                                                                            it5 = it7;
                                                                        }
                                                                        if (!zZzd) {
                                                                            this.zzb.add(num2);
                                                                        }
                                                                        mapEmptyMap = map5;
                                                                        it5 = it7;
                                                                    }
                                                                }
                                                                zzzVar = zzzVar;
                                                                it4 = it4;
                                                                str6 = str12;
                                                                str19 = str19;
                                                            }
                                                        }
                                                    }
                                                }
                                                str14 = str19;
                                                str15 = str6;
                                                if (!z) {
                                                    return new ArrayList();
                                                }
                                                if (!list2.isEmpty()) {
                                                    t60Var6 = new t60();
                                                    it8 = list2.iterator();
                                                    while (it8.hasNext()) {
                                                        com.google.android.gms.internal.measurement.zziu zziuVar2 = (com.google.android.gms.internal.measurement.zziu) it8.next();
                                                        strZzc = zziuVar2.zzc();
                                                        mapEmptyMap2 = (Map) t60Var6.get(strZzc);
                                                        if (mapEmptyMap2 == null) {
                                                            zzavVarZzj3 = this.zzg.zzj();
                                                            str18 = this.zza;
                                                            zzavVarZzj3.zzaw();
                                                            zzavVarZzj3.zzg();
                                                            Preconditions.checkNotEmpty(str18);
                                                            Preconditions.checkNotEmpty(strZzc);
                                                            t60Var7 = new t60();
                                                            str17 = str24;
                                                            cursorQuery3 = zzavVarZzj3.zze().query("property_filters", new String[]{str15, str17}, "app_id=? AND property_name=?", new String[]{str18, strZzc}, null, null, null);
                                                            if (cursorQuery3.moveToFirst()) {
                                                                while (true) {
                                                                    com.google.android.gms.internal.measurement.zzfn zzfnVar3 = (com.google.android.gms.internal.measurement.zzfn) ((com.google.android.gms.internal.measurement.zzfm) zzpk.zzw(com.google.android.gms.internal.measurement.zzfn.zzi(), cursorQuery3.getBlob(1))).zzbc();
                                                                    numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                    list6 = (List) t60Var7.get(numValueOf5);
                                                                    if (list6 == null) {
                                                                        arrayList4 = new ArrayList();
                                                                        t60Var7.put(numValueOf5, arrayList4);
                                                                    } else {
                                                                        arrayList4 = list6;
                                                                    }
                                                                    arrayList4.add(zzfnVar3);
                                                                    if (!cursorQuery3.moveToNext()) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    it8 = it8;
                                                                }
                                                                cursorQuery3.close();
                                                                mapEmptyMap2 = t60Var7;
                                                            } else {
                                                                it8 = it8;
                                                                mapEmptyMap2 = Collections.emptyMap();
                                                                cursorQuery3.close();
                                                            }
                                                            t60Var6.put(strZzc, mapEmptyMap2);
                                                        } else {
                                                            it8 = it8;
                                                            str17 = str24;
                                                        }
                                                        while (r3.hasNext()) {
                                                            int iIntValue4 = num4.intValue();
                                                            if (this.zzb.contains(num4)) {
                                                                this.zzu.zzaV().zzk().zzb(str11, num4);
                                                                break;
                                                                break;
                                                            }
                                                            it9 = ((List) mapEmptyMap2.get(num4)).iterator();
                                                            zZzd2 = true;
                                                            while (true) {
                                                                if (it9.hasNext()) {
                                                                    zzfnVar = (com.google.android.gms.internal.measurement.zzfn) it9.next();
                                                                    zzicVar = this.zzu;
                                                                    if (Log.isLoggable(zzicVar.zzaV().zzn(), 2)) {
                                                                        zzgs zzgsVarZzk2 = zzicVar.zzaV().zzk();
                                                                        if (zzfnVar.zza()) {
                                                                            numValueOf4 = Integer.valueOf(zzfnVar.zzb());
                                                                        } else {
                                                                            numValueOf4 = null;
                                                                        }
                                                                        zzgsVarZzk2.zzd("Evaluating filter. audience, filter, property", num4, numValueOf4, zzicVar.zzl().zzc(zzfnVar.zzc()));
                                                                        zzicVar.zzaV().zzk().zzb("Filter definition", this.zzg.zzp().zzk(zzfnVar));
                                                                    } else {
                                                                        mapEmptyMap2 = mapEmptyMap2;
                                                                    }
                                                                    if (zzfnVar.zza()) {
                                                                    }
                                                                    zzgs zzgsVarZze2 = zzicVar.zzaV().zze();
                                                                    Object objZzl2 = zzgu.zzl(this.zza);
                                                                    if (zzfnVar.zza()) {
                                                                        numValueOf3 = Integer.valueOf(zzfnVar.zzb());
                                                                    } else {
                                                                        numValueOf3 = null;
                                                                    }
                                                                    zzgsVarZze2.zzc("Invalid property filter ID. appId, id", objZzl2, String.valueOf(numValueOf3));
                                                                    this.zzb.add(num4);
                                                                    mapEmptyMap2 = mapEmptyMap2;
                                                                    str11 = str11;
                                                                } else {
                                                                    mapEmptyMap2 = mapEmptyMap2;
                                                                    str11 = str11;
                                                                }
                                                                if (!zZzd2) {
                                                                    this.zzb.add(num4);
                                                                }
                                                                mapEmptyMap2 = mapEmptyMap2;
                                                                str11 = str11;
                                                                zzc(num4).zza(zzacVar);
                                                                mapEmptyMap2 = mapEmptyMap2;
                                                                str11 = str11;
                                                            }
                                                        }
                                                        it8 = it8;
                                                        str24 = str17;
                                                    }
                                                }
                                                arrayList3 = new ArrayList();
                                                Set<Integer> setKeySet2 = this.zzc.keySet();
                                                setKeySet2.removeAll(this.zzb);
                                                while (r2.hasNext()) {
                                                    int iIntValue5 = num5.intValue();
                                                    zzy zzyVar2 = (zzy) this.zzc.get(num5);
                                                    Preconditions.checkNotNull(zzyVar2);
                                                    com.google.android.gms.internal.measurement.zzhg zzhgVarZzb2 = zzyVar2.zzb(iIntValue5);
                                                    arrayList3.add(zzhgVarZzb2);
                                                    zzavVarZzj2 = this.zzg.zzj();
                                                    str16 = this.zza;
                                                    com.google.android.gms.internal.measurement.zzii zziiVarZzc2 = zzhgVarZzb2.zzc();
                                                    zzavVarZzj2.zzaw();
                                                    zzavVarZzj2.zzg();
                                                    Preconditions.checkNotEmpty(str16);
                                                    Preconditions.checkNotNull(zziiVarZzc2);
                                                    byte[] bArrZzcc2 = zziiVarZzc2.zzcc();
                                                    contentValues = new ContentValues();
                                                    contentValues.put("app_id", str16);
                                                    contentValues.put(str15, num5);
                                                    String str31 = str14;
                                                    contentValues.put(str31, bArrZzcc2);
                                                    if (zzavVarZzj2.zze().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                        zzavVarZzj2.zzu.zzaV().zzb().zzb("Failed to insert filter results (got -1). appId", zzgu.zzl(str16));
                                                    }
                                                    str14 = str31;
                                                }
                                                return arrayList3;
                                            }
                                        }
                                        try {
                                            if (!cursorQuery.moveToNext()) {
                                                break;
                                            }
                                            t60Var8 = t60Var8;
                                            str25 = str3;
                                            str24 = str24;
                                        } catch (SQLiteException e19) {
                                            e = e19;
                                            zzavVarZzj6.zzu.zzaV().zzb().zzc("Database error querying filter results. appId", zzgu.zzl(str27), e);
                                            Map mapEmptyMap5 = Collections.emptyMap();
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            map2 = mapEmptyMap5;
                                        }
                                    }
                                    cursorQuery.close();
                                    map2 = t60Var8;
                                } else {
                                    Map mapEmptyMap6 = Collections.emptyMap();
                                    cursorQuery.close();
                                    map2 = mapEmptyMap6;
                                    str3 = "audience_id";
                                    str24 = "data";
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                cursor = cursorQuery;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e20) {
                            e = e20;
                            str3 = "audience_id";
                        }
                        if (map2.isEmpty()) {
                            str7 = "Database error querying filters. appId";
                            str5 = "Failed to merge filter. appId";
                            str6 = str3;
                        } else {
                            HashSet<Integer> hashSet2 = new HashSet(map2.keySet());
                            if (z2) {
                                String str211 = this.zza;
                                zzav zzavVarZzj8 = this.zzg.zzj();
                                str9 = this.zza;
                                zzavVarZzj8.zzaw();
                                zzavVarZzj8.zzg();
                                Preconditions.checkNotEmpty(str9);
                                t60Var2 = new t60();
                                sQLiteDatabaseZze = zzavVarZzj8.zze();
                                cursorRawQuery = sQLiteDatabaseZze.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str9, str9});
                                if (cursorRawQuery.moveToFirst()) {
                                    do {
                                        numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                        arrayList = (List) t60Var2.get(numValueOf);
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            t60Var2.put(numValueOf, arrayList);
                                        }
                                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                    } while (cursorRawQuery.moveToNext());
                                } else {
                                    t60Var2 = Collections.emptyMap();
                                }
                                cursorRawQuery.close();
                                Preconditions.checkNotEmpty(str211);
                                Preconditions.checkNotNull(map2);
                                t60Var3 = new t60();
                                if (!map2.isEmpty()) {
                                    it2 = map2.keySet().iterator();
                                    while (it2.hasNext()) {
                                        num = (Integer) it2.next();
                                        num.intValue();
                                        zziiVar2 = (com.google.android.gms.internal.measurement.zzii) map2.get(num);
                                        list4 = (List) t60Var2.get(num);
                                        if (list4 != null) {
                                        }
                                        map4 = t60Var2;
                                        it3 = it2;
                                        str10 = str23;
                                        t60Var3.put(num, zziiVar2);
                                        t60Var2 = map4;
                                        it2 = it3;
                                        str23 = str10;
                                    }
                                }
                                str4 = str23;
                                map3 = t60Var3;
                            } else {
                                str4 = "Database error querying filters. appId";
                                map3 = map2;
                            }
                            while (r16.hasNext()) {
                                num3.intValue();
                                zziiVar = (com.google.android.gms.internal.measurement.zzii) map3.get(num3);
                                bitSet = new BitSet();
                                bitSet2 = new BitSet();
                                t60Var = new t60();
                                if (zziiVar != null) {
                                    while (r2.hasNext()) {
                                        if (zzhqVar.zza()) {
                                            Integer numValueOf9 = Integer.valueOf(zzhqVar.zzb());
                                            if (zzhqVar.zzc()) {
                                                lValueOf = Long.valueOf(zzhqVar.zzd());
                                            } else {
                                                lValueOf = null;
                                            }
                                            t60Var.put(numValueOf9, lValueOf);
                                        }
                                    }
                                }
                                t60 t60Var12 = new t60();
                                if (zziiVar != null) {
                                    it = zziiVar.zzg().iterator();
                                    while (it.hasNext()) {
                                        zzikVar = (com.google.android.gms.internal.measurement.zzik) it.next();
                                        if (!zzikVar.zza()) {
                                        }
                                    }
                                }
                                Map map8 = map3;
                                if (zziiVar != null) {
                                    i3 = 0;
                                    while (i3 < zziiVar.zzb() * 64) {
                                        if (zzpk.zzn(zziiVar.zza(), i3)) {
                                            str8 = str22;
                                            this.zzu.zzaV().zzk().zzc("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i3));
                                            bitSet2.set(i3);
                                            if (zzpk.zzn(zziiVar.zzc(), i3)) {
                                                bitSet.set(i3);
                                            }
                                            i3++;
                                            str22 = str8;
                                        } else {
                                            str8 = str22;
                                        }
                                        t60Var.remove(Integer.valueOf(i3));
                                        i3++;
                                        str22 = str8;
                                    }
                                }
                                String str212 = str22;
                                com.google.android.gms.internal.measurement.zzii zziiVar5 = (com.google.android.gms.internal.measurement.zzii) map2.get(num3);
                                if (!zZzp2) {
                                }
                                this.zzc.put(num3, new zzy(this, this.zza, zziiVar5, bitSet, bitSet2, t60Var, t60Var12, null));
                                str22 = str212;
                                zZzp = zZzp;
                                map = map;
                                map3 = map8;
                                str3 = str3;
                                map2 = map2;
                            }
                            str5 = str22;
                            str6 = str3;
                            str7 = str4;
                        }
                        str11 = "Skipping failed audience ID";
                        if (!list.isEmpty()) {
                            zzzVar = new zzz(this, null);
                            t60Var4 = new t60();
                            it4 = list.iterator();
                            while (it4.hasNext()) {
                                zzhsVar = (com.google.android.gms.internal.measurement.zzhs) it4.next();
                                zzhsVarZza = zzzVar.zza(this.zza, zzhsVar);
                                if (zzhsVarZza != null) {
                                    zzpgVar = this.zzg;
                                    zzbcVarZzaf = zzpgVar.zzj().zzaf(this.zza, zzhsVar, zzhsVarZza.zzd());
                                    zzpgVar.zzj().zzh(zzbcVarZzaf);
                                    if (!z) {
                                        j = zzbcVarZzaf.zzc;
                                        strZzd = zzhsVarZza.zzd();
                                        mapEmptyMap = (Map) t60Var4.get(strZzd);
                                        if (mapEmptyMap == null) {
                                            zzavVarZzj = zzpgVar.zzj();
                                            str13 = this.zza;
                                            zzavVarZzj.zzaw();
                                            zzavVarZzj.zzg();
                                            Preconditions.checkNotEmpty(str13);
                                            Preconditions.checkNotEmpty(strZzd);
                                            t60Var5 = new t60();
                                            str12 = str6;
                                            str24 = str24;
                                            j2 = j;
                                            cursorQuery2 = zzavVarZzj.zze().query("event_filters", new String[]{str12, str24}, "app_id=? AND event_name=?", new String[]{str13, strZzd}, null, null, null);
                                            if (cursorQuery2.moveToFirst()) {
                                                while (true) {
                                                    com.google.android.gms.internal.measurement.zzff zzffVar7 = (com.google.android.gms.internal.measurement.zzff) ((com.google.android.gms.internal.measurement.zzfe) zzpk.zzw(com.google.android.gms.internal.measurement.zzff.zzn(), cursorQuery2.getBlob(1))).zzbc();
                                                    numValueOf2 = Integer.valueOf(cursorQuery2.getInt(0));
                                                    list5 = (List) t60Var5.get(numValueOf2);
                                                    if (list5 == null) {
                                                        str24 = str24;
                                                        arrayList2 = new ArrayList();
                                                        t60Var5.put(numValueOf2, arrayList2);
                                                    } else {
                                                        str24 = str24;
                                                        arrayList2 = list5;
                                                    }
                                                    arrayList2.add(zzffVar7);
                                                    if (!cursorQuery2.moveToNext()) {
                                                        break;
                                                        break;
                                                    }
                                                    str24 = str24;
                                                }
                                                cursorQuery2.close();
                                                mapEmptyMap = t60Var5;
                                            } else {
                                                str24 = str24;
                                                mapEmptyMap = Collections.emptyMap();
                                                cursorQuery2.close();
                                            }
                                            t60Var4.put(strZzd, mapEmptyMap);
                                        } else {
                                            j2 = j;
                                            str12 = str6;
                                        }
                                        it5 = mapEmptyMap.keySet().iterator();
                                        while (it5.hasNext()) {
                                            num2 = (Integer) it5.next();
                                            iIntValue = num2.intValue();
                                            if (this.zzb.contains(num2)) {
                                                this.zzu.zzaV().zzk().zzb("Skipping failed audience ID", num2);
                                            } else {
                                                it6 = ((List) mapEmptyMap.get(num2)).iterator();
                                                zZzd = true;
                                                while (true) {
                                                    if (!it6.hasNext()) {
                                                        map5 = mapEmptyMap;
                                                        it7 = it5;
                                                        break;
                                                    }
                                                    com.google.android.gms.internal.measurement.zzff zzffVar8 = (com.google.android.gms.internal.measurement.zzff) it6.next();
                                                    zzaaVar = new zzaa(this, this.zza, iIntValue, zzffVar8);
                                                    map5 = mapEmptyMap;
                                                    it7 = it5;
                                                    zZzd = zzaaVar.zzd(this.zzd, this.zze, zzhsVarZza, j2, zzbcVarZzaf, zzd(iIntValue, zzffVar8.zzb()));
                                                    if (!zZzd) {
                                                        this.zzb.add(num2);
                                                        break;
                                                    }
                                                    zzc(num2).zza(zzaaVar);
                                                    mapEmptyMap = map5;
                                                    it5 = it7;
                                                }
                                                if (!zZzd) {
                                                    this.zzb.add(num2);
                                                }
                                                mapEmptyMap = map5;
                                                it5 = it7;
                                            }
                                        }
                                        zzzVar = zzzVar;
                                        it4 = it4;
                                        str6 = str12;
                                        str19 = str19;
                                    }
                                }
                            }
                        }
                        str14 = str19;
                        str15 = str6;
                        if (!z) {
                            return new ArrayList();
                        }
                        if (!list2.isEmpty()) {
                            t60Var6 = new t60();
                            it8 = list2.iterator();
                            while (it8.hasNext()) {
                                com.google.android.gms.internal.measurement.zziu zziuVar3 = (com.google.android.gms.internal.measurement.zziu) it8.next();
                                strZzc = zziuVar3.zzc();
                                mapEmptyMap2 = (Map) t60Var6.get(strZzc);
                                if (mapEmptyMap2 == null) {
                                    zzavVarZzj3 = this.zzg.zzj();
                                    str18 = this.zza;
                                    zzavVarZzj3.zzaw();
                                    zzavVarZzj3.zzg();
                                    Preconditions.checkNotEmpty(str18);
                                    Preconditions.checkNotEmpty(strZzc);
                                    t60Var7 = new t60();
                                    str17 = str24;
                                    cursorQuery3 = zzavVarZzj3.zze().query("property_filters", new String[]{str15, str17}, "app_id=? AND property_name=?", new String[]{str18, strZzc}, null, null, null);
                                    if (cursorQuery3.moveToFirst()) {
                                        while (true) {
                                            com.google.android.gms.internal.measurement.zzfn zzfnVar4 = (com.google.android.gms.internal.measurement.zzfn) ((com.google.android.gms.internal.measurement.zzfm) zzpk.zzw(com.google.android.gms.internal.measurement.zzfn.zzi(), cursorQuery3.getBlob(1))).zzbc();
                                            numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                            list6 = (List) t60Var7.get(numValueOf5);
                                            if (list6 == null) {
                                                arrayList4 = new ArrayList();
                                                t60Var7.put(numValueOf5, arrayList4);
                                            } else {
                                                arrayList4 = list6;
                                            }
                                            arrayList4.add(zzfnVar4);
                                            if (!cursorQuery3.moveToNext()) {
                                                break;
                                                break;
                                            }
                                            it8 = it8;
                                        }
                                        cursorQuery3.close();
                                        mapEmptyMap2 = t60Var7;
                                    } else {
                                        it8 = it8;
                                        mapEmptyMap2 = Collections.emptyMap();
                                        cursorQuery3.close();
                                    }
                                    t60Var6.put(strZzc, mapEmptyMap2);
                                } else {
                                    it8 = it8;
                                    str17 = str24;
                                }
                                while (r3.hasNext()) {
                                    int iIntValue6 = num4.intValue();
                                    if (this.zzb.contains(num4)) {
                                        this.zzu.zzaV().zzk().zzb(str11, num4);
                                        break;
                                        break;
                                    }
                                    it9 = ((List) mapEmptyMap2.get(num4)).iterator();
                                    zZzd2 = true;
                                    while (true) {
                                        if (it9.hasNext()) {
                                            zzfnVar = (com.google.android.gms.internal.measurement.zzfn) it9.next();
                                            zzicVar = this.zzu;
                                            if (Log.isLoggable(zzicVar.zzaV().zzn(), 2)) {
                                                zzgs zzgsVarZzk3 = zzicVar.zzaV().zzk();
                                                if (zzfnVar.zza()) {
                                                    numValueOf4 = Integer.valueOf(zzfnVar.zzb());
                                                } else {
                                                    numValueOf4 = null;
                                                }
                                                zzgsVarZzk3.zzd("Evaluating filter. audience, filter, property", num4, numValueOf4, zzicVar.zzl().zzc(zzfnVar.zzc()));
                                                zzicVar.zzaV().zzk().zzb("Filter definition", this.zzg.zzp().zzk(zzfnVar));
                                            } else {
                                                mapEmptyMap2 = mapEmptyMap2;
                                            }
                                            if (zzfnVar.zza()) {
                                            }
                                            zzgs zzgsVarZze3 = zzicVar.zzaV().zze();
                                            Object objZzl3 = zzgu.zzl(this.zza);
                                            if (zzfnVar.zza()) {
                                                numValueOf3 = Integer.valueOf(zzfnVar.zzb());
                                            } else {
                                                numValueOf3 = null;
                                            }
                                            zzgsVarZze3.zzc("Invalid property filter ID. appId, id", objZzl3, String.valueOf(numValueOf3));
                                            this.zzb.add(num4);
                                            mapEmptyMap2 = mapEmptyMap2;
                                            str11 = str11;
                                        } else {
                                            mapEmptyMap2 = mapEmptyMap2;
                                            str11 = str11;
                                        }
                                        if (!zZzd2) {
                                            this.zzb.add(num4);
                                        }
                                        mapEmptyMap2 = mapEmptyMap2;
                                        str11 = str11;
                                        zzc(num4).zza(zzacVar);
                                        mapEmptyMap2 = mapEmptyMap2;
                                        str11 = str11;
                                    }
                                }
                                it8 = it8;
                                str24 = str17;
                            }
                        }
                        arrayList3 = new ArrayList();
                        Set<Integer> setKeySet3 = this.zzc.keySet();
                        setKeySet3.removeAll(this.zzb);
                        while (r2.hasNext()) {
                            int iIntValue7 = num5.intValue();
                            zzy zzyVar3 = (zzy) this.zzc.get(num5);
                            Preconditions.checkNotNull(zzyVar3);
                            com.google.android.gms.internal.measurement.zzhg zzhgVarZzb3 = zzyVar3.zzb(iIntValue7);
                            arrayList3.add(zzhgVarZzb3);
                            zzavVarZzj2 = this.zzg.zzj();
                            str16 = this.zza;
                            com.google.android.gms.internal.measurement.zzii zziiVarZzc3 = zzhgVarZzb3.zzc();
                            zzavVarZzj2.zzaw();
                            zzavVarZzj2.zzg();
                            Preconditions.checkNotEmpty(str16);
                            Preconditions.checkNotNull(zziiVarZzc3);
                            byte[] bArrZzcc3 = zziiVarZzc3.zzcc();
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str16);
                            contentValues.put(str15, num5);
                            String str32 = str14;
                            contentValues.put(str32, bArrZzcc3);
                            if (zzavVarZzj2.zze().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                zzavVarZzj2.zzu.zzaV().zzb().zzb("Failed to insert filter results (got -1). appId", zzgu.zzl(str16));
                            }
                            str14 = str32;
                        }
                        return arrayList3;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    r6 = str2;
                    if (r6 != 0) {
                        r6.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e21) {
                e = e21;
                cursorQuery4 = null;
            } catch (Throwable th10) {
                th = th10;
                r6 = 0;
                if (r6 != 0) {
                    r6.close();
                }
                throw th;
            }
        } else {
            map = mapEmptyMap3;
        }
        zzav zzavVarZzj9 = this.zzg.zzj();
        String str213 = this.zza;
        zzavVarZzj9.zzaw();
        zzavVarZzj9.zzg();
        Preconditions.checkNotEmpty(str213);
        try {
            cursorQuery = zzavVarZzj9.zze().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str213}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                Map mapEmptyMap7 = Collections.emptyMap();
                cursorQuery.close();
                map2 = mapEmptyMap7;
                str3 = "audience_id";
                str24 = "data";
            } else {
                t60Var8 = new t60();
                while (true) {
                    i4 = cursorQuery.getInt(0);
                    t60Var8.put(Integer.valueOf(i4), (com.google.android.gms.internal.measurement.zzii) ((com.google.android.gms.internal.measurement.zzih) zzpk.zzw(com.google.android.gms.internal.measurement.zzii.zzi(), cursorQuery.getBlob(1))).zzbc());
                    str3 = str25;
                    if (!cursorQuery.moveToNext()) {
                        break;
                        break;
                    }
                    t60Var8 = t60Var8;
                    str25 = str3;
                    str24 = str24;
                }
                cursorQuery.close();
                map2 = t60Var8;
            }
        } catch (SQLiteException e22) {
            e = e22;
            str3 = "audience_id";
            str24 = "data";
            cursorQuery = null;
        } catch (Throwable th11) {
            th = th11;
            cursor = null;
        }
        if (map2.isEmpty()) {
            str7 = "Database error querying filters. appId";
            str5 = "Failed to merge filter. appId";
            str6 = str3;
        } else {
            HashSet<Integer> hashSet3 = new HashSet(map2.keySet());
            if (z2) {
                String str214 = this.zza;
                zzav zzavVarZzj10 = this.zzg.zzj();
                str9 = this.zza;
                zzavVarZzj10.zzaw();
                zzavVarZzj10.zzg();
                Preconditions.checkNotEmpty(str9);
                t60Var2 = new t60();
                sQLiteDatabaseZze = zzavVarZzj10.zze();
                cursorRawQuery = sQLiteDatabaseZze.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str9, str9});
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                        arrayList = (List) t60Var2.get(numValueOf);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            t60Var2.put(numValueOf, arrayList);
                        }
                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                    } while (cursorRawQuery.moveToNext());
                } else {
                    t60Var2 = Collections.emptyMap();
                }
                cursorRawQuery.close();
                Preconditions.checkNotEmpty(str214);
                Preconditions.checkNotNull(map2);
                t60Var3 = new t60();
                if (!map2.isEmpty()) {
                    it2 = map2.keySet().iterator();
                    while (it2.hasNext()) {
                        num = (Integer) it2.next();
                        num.intValue();
                        zziiVar2 = (com.google.android.gms.internal.measurement.zzii) map2.get(num);
                        list4 = (List) t60Var2.get(num);
                        if (list4 != null || list4.isEmpty()) {
                            map4 = t60Var2;
                            it3 = it2;
                            str10 = str23;
                            t60Var3.put(num, zziiVar2);
                            t60Var2 = map4;
                            it2 = it3;
                            str23 = str10;
                        } else {
                            zzpg zzpgVar2 = this.zzg;
                            map4 = t60Var2;
                            it3 = it2;
                            List listZzq = zzpgVar2.zzp().zzq(zziiVar2.zzc(), list4);
                            if (listZzq.isEmpty()) {
                                t60Var2 = map4;
                                it2 = it3;
                            } else {
                                com.google.android.gms.internal.measurement.zzih zzihVar = (com.google.android.gms.internal.measurement.zzih) zziiVar2.zzcl();
                                zzihVar.zzd();
                                zzihVar.zzc(listZzq);
                                List listZzq2 = zzpgVar2.zzp().zzq(zziiVar2.zza(), list4);
                                zzihVar.zzb();
                                zzihVar.zza(listZzq2);
                                ArrayList arrayList6 = new ArrayList();
                                Iterator it11 = zziiVar2.zze().iterator();
                                while (it11.hasNext()) {
                                    Iterator it12 = it11;
                                    com.google.android.gms.internal.measurement.zzhq zzhqVar2 = (com.google.android.gms.internal.measurement.zzhq) it11.next();
                                    String str33 = str23;
                                    if (!list4.contains(Integer.valueOf(zzhqVar2.zzb()))) {
                                        arrayList6.add(zzhqVar2);
                                    }
                                    it11 = it12;
                                    str23 = str33;
                                }
                                str10 = str23;
                                zzihVar.zzf();
                                zzihVar.zze(arrayList6);
                                ArrayList arrayList7 = new ArrayList();
                                for (com.google.android.gms.internal.measurement.zzik zzikVar2 : zziiVar2.zzg()) {
                                    if (!list4.contains(Integer.valueOf(zzikVar2.zzb()))) {
                                        arrayList7.add(zzikVar2);
                                    }
                                }
                                zzihVar.zzh();
                                zzihVar.zzg(arrayList7);
                                t60Var3.put(num, (com.google.android.gms.internal.measurement.zzii) zzihVar.zzbc());
                                t60Var2 = map4;
                                it2 = it3;
                                str23 = str10;
                            }
                        }
                    }
                }
                str4 = str23;
                map3 = t60Var3;
            } else {
                str4 = "Database error querying filters. appId";
                map3 = map2;
            }
            while (r16.hasNext()) {
                num3.intValue();
                zziiVar = (com.google.android.gms.internal.measurement.zzii) map3.get(num3);
                bitSet = new BitSet();
                bitSet2 = new BitSet();
                t60Var = new t60();
                if (zziiVar != null && zziiVar.zzf() != 0) {
                    while (r2.hasNext()) {
                        if (zzhqVar.zza()) {
                            Integer numValueOf10 = Integer.valueOf(zzhqVar.zzb());
                            if (zzhqVar.zzc()) {
                                lValueOf = Long.valueOf(zzhqVar.zzd());
                            } else {
                                lValueOf = null;
                            }
                            t60Var.put(numValueOf10, lValueOf);
                        }
                    }
                }
                t60 t60Var13 = new t60();
                if (zziiVar != null && zziiVar.zzh() != 0) {
                    it = zziiVar.zzg().iterator();
                    while (it.hasNext()) {
                        zzikVar = (com.google.android.gms.internal.measurement.zzik) it.next();
                        if (!zzikVar.zza() && zzikVar.zzd() > 0) {
                            t60Var13.put(Integer.valueOf(zzikVar.zzb()), Long.valueOf(zzikVar.zze(zzikVar.zzd() - 1)));
                            map3 = map3;
                            it = it;
                        }
                    }
                }
                Map map9 = map3;
                if (zziiVar != null) {
                    i3 = 0;
                    while (i3 < zziiVar.zzb() * 64) {
                        if (zzpk.zzn(zziiVar.zza(), i3)) {
                            str8 = str22;
                            this.zzu.zzaV().zzk().zzc("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i3));
                            bitSet2.set(i3);
                            if (zzpk.zzn(zziiVar.zzc(), i3)) {
                                bitSet.set(i3);
                            }
                            i3++;
                            str22 = str8;
                        } else {
                            str8 = str22;
                        }
                        t60Var.remove(Integer.valueOf(i3));
                        i3++;
                        str22 = str8;
                    }
                }
                String str215 = str22;
                com.google.android.gms.internal.measurement.zzii zziiVar6 = (com.google.android.gms.internal.measurement.zzii) map2.get(num3);
                if (!zZzp2 && zZzp && (list3 = (List) map.get(num3)) != null && this.zze != null && this.zzd != null) {
                    for (com.google.android.gms.internal.measurement.zzff zzffVar9 : list3) {
                        int iZzb = zzffVar9.zzb();
                        long jLongValue = this.zze.longValue() / 1000;
                        if (zzffVar9.zzj()) {
                            jLongValue = this.zzd.longValue() / 1000;
                        }
                        Integer numValueOf11 = Integer.valueOf(iZzb);
                        if (t60Var.containsKey(numValueOf11)) {
                            t60Var.put(numValueOf11, Long.valueOf(jLongValue));
                        }
                        if (t60Var13.containsKey(numValueOf11)) {
                            t60Var13.put(numValueOf11, Long.valueOf(jLongValue));
                        }
                    }
                }
                this.zzc.put(num3, new zzy(this, this.zza, zziiVar6, bitSet, bitSet2, t60Var, t60Var13, null));
                str22 = str215;
                zZzp = zZzp;
                map = map;
                map3 = map9;
                str3 = str3;
                map2 = map2;
            }
            str5 = str22;
            str6 = str3;
            str7 = str4;
        }
        str11 = "Skipping failed audience ID";
        if (!list.isEmpty()) {
            zzzVar = new zzz(this, null);
            t60Var4 = new t60();
            it4 = list.iterator();
            while (it4.hasNext()) {
                zzhsVar = (com.google.android.gms.internal.measurement.zzhs) it4.next();
                zzhsVarZza = zzzVar.zza(this.zza, zzhsVar);
                if (zzhsVarZza != null) {
                    zzpgVar = this.zzg;
                    zzbcVarZzaf = zzpgVar.zzj().zzaf(this.zza, zzhsVar, zzhsVarZza.zzd());
                    zzpgVar.zzj().zzh(zzbcVarZzaf);
                    if (!z) {
                        j = zzbcVarZzaf.zzc;
                        strZzd = zzhsVarZza.zzd();
                        mapEmptyMap = (Map) t60Var4.get(strZzd);
                        if (mapEmptyMap == null) {
                            zzavVarZzj = zzpgVar.zzj();
                            str13 = this.zza;
                            zzavVarZzj.zzaw();
                            zzavVarZzj.zzg();
                            Preconditions.checkNotEmpty(str13);
                            Preconditions.checkNotEmpty(strZzd);
                            t60Var5 = new t60();
                            str12 = str6;
                            str24 = str24;
                            j2 = j;
                            cursorQuery2 = zzavVarZzj.zze().query("event_filters", new String[]{str12, str24}, "app_id=? AND event_name=?", new String[]{str13, strZzd}, null, null, null);
                            if (cursorQuery2.moveToFirst()) {
                                while (true) {
                                    com.google.android.gms.internal.measurement.zzff zzffVar10 = (com.google.android.gms.internal.measurement.zzff) ((com.google.android.gms.internal.measurement.zzfe) zzpk.zzw(com.google.android.gms.internal.measurement.zzff.zzn(), cursorQuery2.getBlob(1))).zzbc();
                                    numValueOf2 = Integer.valueOf(cursorQuery2.getInt(0));
                                    list5 = (List) t60Var5.get(numValueOf2);
                                    if (list5 == null) {
                                        str24 = str24;
                                        arrayList2 = new ArrayList();
                                        t60Var5.put(numValueOf2, arrayList2);
                                    } else {
                                        str24 = str24;
                                        arrayList2 = list5;
                                    }
                                    arrayList2.add(zzffVar10);
                                    if (!cursorQuery2.moveToNext()) {
                                        break;
                                        break;
                                    }
                                    str24 = str24;
                                }
                                cursorQuery2.close();
                                mapEmptyMap = t60Var5;
                            } else {
                                str24 = str24;
                                mapEmptyMap = Collections.emptyMap();
                                cursorQuery2.close();
                            }
                            t60Var4.put(strZzd, mapEmptyMap);
                        } else {
                            j2 = j;
                            str12 = str6;
                        }
                        it5 = mapEmptyMap.keySet().iterator();
                        while (it5.hasNext()) {
                            num2 = (Integer) it5.next();
                            iIntValue = num2.intValue();
                            if (this.zzb.contains(num2)) {
                                this.zzu.zzaV().zzk().zzb("Skipping failed audience ID", num2);
                            } else {
                                it6 = ((List) mapEmptyMap.get(num2)).iterator();
                                zZzd = true;
                                while (true) {
                                    if (!it6.hasNext()) {
                                        map5 = mapEmptyMap;
                                        it7 = it5;
                                        break;
                                    }
                                    com.google.android.gms.internal.measurement.zzff zzffVar11 = (com.google.android.gms.internal.measurement.zzff) it6.next();
                                    zzaaVar = new zzaa(this, this.zza, iIntValue, zzffVar11);
                                    map5 = mapEmptyMap;
                                    it7 = it5;
                                    zZzd = zzaaVar.zzd(this.zzd, this.zze, zzhsVarZza, j2, zzbcVarZzaf, zzd(iIntValue, zzffVar11.zzb()));
                                    if (!zZzd) {
                                        this.zzb.add(num2);
                                        break;
                                    }
                                    zzc(num2).zza(zzaaVar);
                                    mapEmptyMap = map5;
                                    it5 = it7;
                                }
                                if (!zZzd) {
                                    this.zzb.add(num2);
                                }
                                mapEmptyMap = map5;
                                it5 = it7;
                            }
                        }
                        zzzVar = zzzVar;
                        it4 = it4;
                        str6 = str12;
                        str19 = str19;
                    }
                }
            }
        }
        str14 = str19;
        str15 = str6;
        if (!z) {
            return new ArrayList();
        }
        if (!list2.isEmpty()) {
            t60Var6 = new t60();
            it8 = list2.iterator();
            while (it8.hasNext()) {
                com.google.android.gms.internal.measurement.zziu zziuVar4 = (com.google.android.gms.internal.measurement.zziu) it8.next();
                strZzc = zziuVar4.zzc();
                mapEmptyMap2 = (Map) t60Var6.get(strZzc);
                if (mapEmptyMap2 == null) {
                    zzavVarZzj3 = this.zzg.zzj();
                    str18 = this.zza;
                    zzavVarZzj3.zzaw();
                    zzavVarZzj3.zzg();
                    Preconditions.checkNotEmpty(str18);
                    Preconditions.checkNotEmpty(strZzc);
                    t60Var7 = new t60();
                    str17 = str24;
                    cursorQuery3 = zzavVarZzj3.zze().query("property_filters", new String[]{str15, str17}, "app_id=? AND property_name=?", new String[]{str18, strZzc}, null, null, null);
                    if (cursorQuery3.moveToFirst()) {
                        while (true) {
                            com.google.android.gms.internal.measurement.zzfn zzfnVar5 = (com.google.android.gms.internal.measurement.zzfn) ((com.google.android.gms.internal.measurement.zzfm) zzpk.zzw(com.google.android.gms.internal.measurement.zzfn.zzi(), cursorQuery3.getBlob(1))).zzbc();
                            numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                            list6 = (List) t60Var7.get(numValueOf5);
                            if (list6 == null) {
                                arrayList4 = new ArrayList();
                                t60Var7.put(numValueOf5, arrayList4);
                            } else {
                                arrayList4 = list6;
                            }
                            arrayList4.add(zzfnVar5);
                            if (!cursorQuery3.moveToNext()) {
                                break;
                                break;
                            }
                            it8 = it8;
                        }
                        cursorQuery3.close();
                        mapEmptyMap2 = t60Var7;
                    } else {
                        it8 = it8;
                        mapEmptyMap2 = Collections.emptyMap();
                        cursorQuery3.close();
                    }
                    t60Var6.put(strZzc, mapEmptyMap2);
                } else {
                    it8 = it8;
                    str17 = str24;
                }
                while (r3.hasNext()) {
                    int iIntValue8 = num4.intValue();
                    if (this.zzb.contains(num4)) {
                        this.zzu.zzaV().zzk().zzb(str11, num4);
                        break;
                        break;
                    }
                    it9 = ((List) mapEmptyMap2.get(num4)).iterator();
                    zZzd2 = true;
                    while (true) {
                        if (it9.hasNext()) {
                            zzfnVar = (com.google.android.gms.internal.measurement.zzfn) it9.next();
                            zzicVar = this.zzu;
                            if (Log.isLoggable(zzicVar.zzaV().zzn(), 2)) {
                                zzgs zzgsVarZzk4 = zzicVar.zzaV().zzk();
                                if (zzfnVar.zza()) {
                                    numValueOf4 = Integer.valueOf(zzfnVar.zzb());
                                } else {
                                    numValueOf4 = null;
                                }
                                zzgsVarZzk4.zzd("Evaluating filter. audience, filter, property", num4, numValueOf4, zzicVar.zzl().zzc(zzfnVar.zzc()));
                                zzicVar.zzaV().zzk().zzb("Filter definition", this.zzg.zzp().zzk(zzfnVar));
                            } else {
                                mapEmptyMap2 = mapEmptyMap2;
                            }
                            if (zzfnVar.zza() || zzfnVar.zzb() > 256) {
                                zzgs zzgsVarZze4 = zzicVar.zzaV().zze();
                                Object objZzl4 = zzgu.zzl(this.zza);
                                if (zzfnVar.zza()) {
                                    numValueOf3 = Integer.valueOf(zzfnVar.zzb());
                                } else {
                                    numValueOf3 = null;
                                }
                                zzgsVarZze4.zzc("Invalid property filter ID. appId, id", objZzl4, String.valueOf(numValueOf3));
                                this.zzb.add(num4);
                                mapEmptyMap2 = mapEmptyMap2;
                                str11 = str11;
                            } else {
                                zzacVar = new zzac(this, this.zza, iIntValue8, zzfnVar);
                                zZzd2 = zzacVar.zzd(this.zzd, this.zze, zziuVar4, zzd(iIntValue8, zzfnVar.zzb()));
                                if (zZzd2) {
                                    zzc(num4).zza(zzacVar);
                                    mapEmptyMap2 = mapEmptyMap2;
                                    str11 = str11;
                                } else {
                                    this.zzb.add(num4);
                                }
                            }
                        } else {
                            mapEmptyMap2 = mapEmptyMap2;
                            str11 = str11;
                        }
                        if (!zZzd2) {
                            this.zzb.add(num4);
                        }
                        mapEmptyMap2 = mapEmptyMap2;
                        str11 = str11;
                    }
                }
                it8 = it8;
                str24 = str17;
            }
        }
        arrayList3 = new ArrayList();
        Set<Integer> setKeySet4 = this.zzc.keySet();
        setKeySet4.removeAll(this.zzb);
        while (r2.hasNext()) {
            int iIntValue9 = num5.intValue();
            zzy zzyVar4 = (zzy) this.zzc.get(num5);
            Preconditions.checkNotNull(zzyVar4);
            com.google.android.gms.internal.measurement.zzhg zzhgVarZzb4 = zzyVar4.zzb(iIntValue9);
            arrayList3.add(zzhgVarZzb4);
            zzavVarZzj2 = this.zzg.zzj();
            str16 = this.zza;
            com.google.android.gms.internal.measurement.zzii zziiVarZzc4 = zzhgVarZzb4.zzc();
            zzavVarZzj2.zzaw();
            zzavVarZzj2.zzg();
            Preconditions.checkNotEmpty(str16);
            Preconditions.checkNotNull(zziiVarZzc4);
            byte[] bArrZzcc4 = zziiVarZzc4.zzcc();
            contentValues = new ContentValues();
            contentValues.put("app_id", str16);
            contentValues.put(str15, num5);
            String str34 = str14;
            contentValues.put(str34, bArrZzcc4);
            if (zzavVarZzj2.zze().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                zzavVarZzj2.zzu.zzaV().zzb().zzb("Failed to insert filter results (got -1). appId", zzgu.zzl(str16));
            }
            str14 = str34;
        }
        return arrayList3;
    }

    @Override // com.google.android.gms.measurement.internal.zzos
    public final boolean zzbb() {
        return false;
    }
}
