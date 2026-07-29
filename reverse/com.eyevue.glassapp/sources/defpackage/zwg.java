package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\n_UArrays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _UArrays.kt\nkotlin/collections/unsigned/UArraysKt___UArraysKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,10766:1\n3824#1:10816\n3832#1:10817\n3840#1:10818\n3848#1:10819\n3824#1:10820\n3832#1:10821\n3840#1:10822\n3848#1:10823\n3824#1:10824\n3832#1:10825\n3840#1:10826\n3848#1:10827\n3824#1:10884\n3832#1:10885\n3840#1:10886\n3848#1:10887\n3824#1:10888\n3832#1:10889\n3840#1:10890\n3848#1:10891\n3824#1:10892\n3832#1:10893\n3840#1:10894\n3848#1:10895\n3824#1:10896\n3832#1:10897\n3840#1:10898\n3848#1:10899\n3824#1:10900\n3832#1:10901\n3840#1:10902\n3848#1:10903\n3824#1:10904\n3832#1:10905\n3840#1:10906\n3848#1:10907\n3824#1:10908\n3832#1:10909\n3840#1:10910\n3848#1:10911\n3824#1:10912\n3832#1:10913\n3840#1:10914\n3848#1:10915\n3824#1:10916\n3832#1:10917\n3840#1:10918\n3848#1:10919\n3824#1:10920\n3832#1:10921\n3840#1:10922\n3848#1:10923\n3824#1:10924\n3832#1:10925\n3840#1:10926\n3848#1:10927\n3824#1:10928\n3832#1:10929\n3840#1:10930\n3848#1:10931\n3824#1:10932\n3832#1:10933\n3840#1:10934\n3848#1:10935\n3824#1:10936\n3832#1:10937\n3840#1:10938\n3848#1:10939\n3824#1:10940\n3832#1:10941\n3840#1:10942\n3848#1:10943\n3824#1:10944\n3832#1:10945\n3840#1:10946\n3848#1:10947\n3824#1:10948\n3832#1:10949\n3840#1:10950\n3848#1:10951\n3824#1:10952\n3832#1:10953\n3840#1:10954\n3848#1:10955\n3824#1:10956\n3832#1:10957\n3840#1:10958\n3848#1:10959\n3824#1:10960\n3832#1:10961\n3840#1:10962\n3848#1:10963\n3824#1:10964\n3832#1:10965\n3840#1:10966\n3848#1:10967\n3824#1:10968\n3832#1:10969\n3840#1:10970\n3848#1:10971\n3824#1:10972\n3832#1:10973\n3840#1:10974\n3848#1:10975\n3824#1:10976\n3832#1:10977\n3840#1:10978\n3848#1:10979\n3824#1:10980\n3832#1:10981\n3840#1:10982\n3848#1:10983\n3824#1:10984\n3832#1:10985\n3840#1:10986\n3848#1:10987\n3824#1:10988\n3832#1:10989\n3840#1:10990\n3848#1:10991\n3824#1:10992\n3832#1:10993\n3840#1:10994\n3848#1:10995\n3824#1:10996\n3832#1:10997\n3840#1:10998\n3848#1:10999\n3824#1:11000\n3832#1:11001\n3840#1:11002\n3848#1:11003\n3824#1:11004\n3832#1:11005\n3840#1:11006\n3848#1:11007\n3824#1:11008\n3832#1:11009\n3840#1:11010\n3848#1:11011\n3824#1:11012\n3832#1:11013\n3840#1:11014\n3848#1:11015\n3824#1:11016\n3832#1:11017\n3840#1:11018\n3848#1:11019\n3824#1:11020\n3832#1:11021\n3840#1:11022\n3848#1:11023\n3824#1:11024\n3832#1:11025\n3840#1:11026\n3848#1:11027\n3824#1:11028\n3832#1:11029\n3840#1:11030\n3848#1:11031\n3824#1:11032\n3832#1:11033\n3840#1:11034\n3848#1:11035\n1718#2,6:10767\n1730#2,6:10773\n1694#2,6:10779\n1706#2,6:10785\n1826#2,6:10791\n1838#2,6:10797\n1802#2,6:10803\n1814#2,6:10809\n1#3:10815\n381#4,7:10828\n381#4,7:10835\n381#4,7:10842\n381#4,7:10849\n381#4,7:10856\n381#4,7:10863\n381#4,7:10870\n381#4,7:10877\n*S KotlinDebug\n*F\n+ 1 _UArrays.kt\nkotlin/collections/unsigned/UArraysKt___UArraysKt\n*L\n1735#1:10816\n1752#1:10817\n1769#1:10818\n1786#1:10819\n2563#1:10820\n2580#1:10821\n2597#1:10822\n2614#1:10823\n2930#1:10824\n2946#1:10825\n2962#1:10826\n2978#1:10827\n5622#1:10884\n5642#1:10885\n5662#1:10886\n5682#1:10887\n5703#1:10888\n5725#1:10889\n5747#1:10890\n5769#1:10891\n5882#1:10892\n5901#1:10893\n5920#1:10894\n5939#1:10895\n5961#1:10896\n5990#1:10897\n6019#1:10898\n6048#1:10899\n6073#1:10900\n6098#1:10901\n6123#1:10902\n6148#1:10903\n6178#1:10904\n6201#1:10905\n6224#1:10906\n6247#1:10907\n6270#1:10908\n6293#1:10909\n6316#1:10910\n6339#1:10911\n6360#1:10912\n6383#1:10913\n6406#1:10914\n6429#1:10915\n6452#1:10916\n6473#1:10917\n6494#1:10918\n6515#1:10919\n6536#1:10920\n6557#1:10921\n6578#1:10922\n6599#1:10923\n6618#1:10924\n6639#1:10925\n6660#1:10926\n6681#1:10927\n6704#1:10928\n6727#1:10929\n6750#1:10930\n6773#1:10931\n6794#1:10932\n6815#1:10933\n6836#1:10934\n6857#1:10935\n6874#1:10936\n6889#1:10937\n6904#1:10938\n6919#1:10939\n6938#1:10940\n6957#1:10941\n6976#1:10942\n6995#1:10943\n7010#1:10944\n7025#1:10945\n7040#1:10946\n7055#1:10947\n7074#1:10948\n7093#1:10949\n7112#1:10950\n7131#1:10951\n7153#1:10952\n7182#1:10953\n7211#1:10954\n7240#1:10955\n7265#1:10956\n7290#1:10957\n7315#1:10958\n7340#1:10959\n7370#1:10960\n7393#1:10961\n7416#1:10962\n7439#1:10963\n7462#1:10964\n7485#1:10965\n7508#1:10966\n7531#1:10967\n7552#1:10968\n7575#1:10969\n7598#1:10970\n7621#1:10971\n7644#1:10972\n7665#1:10973\n7686#1:10974\n7707#1:10975\n7728#1:10976\n7749#1:10977\n7770#1:10978\n7791#1:10979\n7810#1:10980\n7831#1:10981\n7852#1:10982\n7873#1:10983\n7896#1:10984\n7919#1:10985\n7942#1:10986\n7965#1:10987\n7986#1:10988\n8007#1:10989\n8028#1:10990\n8049#1:10991\n8066#1:10992\n8081#1:10993\n8096#1:10994\n8111#1:10995\n8130#1:10996\n8149#1:10997\n8168#1:10998\n8187#1:10999\n8202#1:11000\n8217#1:11001\n8232#1:11002\n8247#1:11003\n8465#1:11004\n8490#1:11005\n8515#1:11006\n8540#1:11007\n8565#1:11008\n8590#1:11009\n8615#1:11010\n8640#1:11011\n8664#1:11012\n8688#1:11013\n8712#1:11014\n8736#1:11015\n8760#1:11016\n8784#1:11017\n8808#1:11018\n8832#1:11019\n8854#1:11020\n8879#1:11021\n8904#1:11022\n8929#1:11023\n8954#1:11024\n8980#1:11025\n9006#1:11026\n9032#1:11027\n9057#1:11028\n9082#1:11029\n9107#1:11030\n9132#1:11031\n9157#1:11032\n9181#1:11033\n9205#1:11034\n9229#1:11035\n841#1:10767,6\n851#1:10773,6\n861#1:10779,6\n871#1:10785,6\n881#1:10791,6\n891#1:10797,6\n901#1:10803,6\n911#1:10809,6\n4840#1:10828,7\n4860#1:10835,7\n4880#1:10842,7\n4900#1:10849,7\n4921#1:10856,7\n4942#1:10863,7\n4963#1:10870,7\n4984#1:10877,7\n*E\n"})
public class zwg extends uwg {
    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: all-JOV_ifY, reason: not valid java name */
    private static final boolean m5685allJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$all");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            if (!gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: all-MShoTSo, reason: not valid java name */
    private static final boolean m5686allMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$all");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            if (!gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: all-jgv0xPQ, reason: not valid java name */
    private static final boolean m5687alljgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$all");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            if (!gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: all-xTcfx_M, reason: not valid java name */
    private static final boolean m5688allxTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$all");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            if (!gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: any--ajY-9A, reason: not valid java name */
    private static final boolean m5689anyajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$any");
        return a80.any(iArr);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: any-GBYM_sE, reason: not valid java name */
    private static final boolean m5690anyGBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$any");
        return a80.any(bArr);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: any-JOV_ifY, reason: not valid java name */
    private static final boolean m5691anyJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$any");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            if (gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: any-MShoTSo, reason: not valid java name */
    private static final boolean m5692anyMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$any");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            if (gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: any-QwZRm1k, reason: not valid java name */
    private static final boolean m5693anyQwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$any");
        return a80.any(jArr);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: any-jgv0xPQ, reason: not valid java name */
    private static final boolean m5694anyjgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$any");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            if (gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: any-rL5Bavg, reason: not valid java name */
    private static final boolean m5695anyrL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$any");
        return a80.any(sArr);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: any-xTcfx_M, reason: not valid java name */
    private static final boolean m5696anyxTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$any");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            if (gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: asByteArray-GBYM_sE, reason: not valid java name */
    private static final byte[] m5697asByteArrayGBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$asByteArray");
        return bArr;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: asIntArray--ajY-9A, reason: not valid java name */
    private static final int[] m5698asIntArrayajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$asIntArray");
        return iArr;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: asLongArray-QwZRm1k, reason: not valid java name */
    private static final long[] m5699asLongArrayQwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$asLongArray");
        return jArr;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: asShortArray-rL5Bavg, reason: not valid java name */
    private static final short[] m5700asShortArrayrL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$asShortArray");
        return sArr;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    private static final byte[] asUByteArray(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return bxg.m954constructorimpl(bArr);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    private static final int[] asUIntArray(int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return zxg.m6339constructorimpl(iArr);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    private static final long[] asULongArray(long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return jyg.m2510constructorimpl(jArr);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    private static final short[] asUShortArray(short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return dzg.m1501constructorimpl(sArr);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: associateWith-JOV_ifY, reason: not valid java name */
    private static final <V> Map<axg, V> m5701associateWithJOV_ifY(byte[] bArr, gm6<? super axg, ? extends V> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$associateWith");
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(bxg.m960getSizeimpl(bArr)), 16));
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            linkedHashMap.put(axg.m796boximpl(bM959getw2LRezQ), gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ)));
        }
        return linkedHashMap;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: associateWith-MShoTSo, reason: not valid java name */
    private static final <V> Map<iyg, V> m5702associateWithMShoTSo(long[] jArr, gm6<? super iyg, ? extends V> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$associateWith");
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(jyg.m2516getSizeimpl(jArr)), 16));
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            linkedHashMap.put(iyg.m2341boximpl(jM2515getsVKNKU), gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU)));
        }
        return linkedHashMap;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: associateWith-jgv0xPQ, reason: not valid java name */
    private static final <V> Map<qxg, V> m5703associateWithjgv0xPQ(int[] iArr, gm6<? super qxg, ? extends V> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$associateWith");
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(zxg.m6345getSizeimpl(iArr)), 16));
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            linkedHashMap.put(qxg.m4023boximpl(iM6344getpVg5ArA), gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA)));
        }
        return linkedHashMap;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: associateWith-xTcfx_M, reason: not valid java name */
    private static final <V> Map<czg, V> m5704associateWithxTcfx_M(short[] sArr, gm6<? super czg, ? extends V> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$associateWith");
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(dzg.m1507getSizeimpl(sArr)), 16));
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            linkedHashMap.put(czg.m1148boximpl(sM1506getMh2AYeg), gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg)));
        }
        return linkedHashMap;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: associateWithTo-4D70W2E, reason: not valid java name */
    private static final <V, M extends Map<? super qxg, ? super V>> M m5705associateWithTo4D70W2E(int[] iArr, M m, gm6<? super qxg, ? extends V> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$associateWithTo");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            m.put(qxg.m4023boximpl(iM6344getpVg5ArA), gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA)));
        }
        return m;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: associateWithTo-H21X9dk, reason: not valid java name */
    private static final <V, M extends Map<? super axg, ? super V>> M m5706associateWithToH21X9dk(byte[] bArr, M m, gm6<? super axg, ? extends V> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$associateWithTo");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            m.put(axg.m796boximpl(bM959getw2LRezQ), gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ)));
        }
        return m;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: associateWithTo-X6OPwNk, reason: not valid java name */
    private static final <V, M extends Map<? super iyg, ? super V>> M m5707associateWithToX6OPwNk(long[] jArr, M m, gm6<? super iyg, ? extends V> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$associateWithTo");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            m.put(iyg.m2341boximpl(jM2515getsVKNKU), gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU)));
        }
        return m;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: associateWithTo-ciTST-8, reason: not valid java name */
    private static final <V, M extends Map<? super czg, ? super V>> M m5708associateWithTociTST8(short[] sArr, M m, gm6<? super czg, ? extends V> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$associateWithTo");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            m.put(czg.m1148boximpl(sM1506getMh2AYeg), gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg)));
        }
        return m;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component1--ajY-9A, reason: not valid java name */
    private static final int m5709component1ajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$component1");
        return zxg.m6344getpVg5ArA(iArr, 0);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component1-GBYM_sE, reason: not valid java name */
    private static final byte m5710component1GBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$component1");
        return bxg.m959getw2LRezQ(bArr, 0);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component1-QwZRm1k, reason: not valid java name */
    private static final long m5711component1QwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$component1");
        return jyg.m2515getsVKNKU(jArr, 0);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component1-rL5Bavg, reason: not valid java name */
    private static final short m5712component1rL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$component1");
        return dzg.m1506getMh2AYeg(sArr, 0);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component2--ajY-9A, reason: not valid java name */
    private static final int m5713component2ajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$component2");
        return zxg.m6344getpVg5ArA(iArr, 1);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component2-GBYM_sE, reason: not valid java name */
    private static final byte m5714component2GBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$component2");
        return bxg.m959getw2LRezQ(bArr, 1);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component2-QwZRm1k, reason: not valid java name */
    private static final long m5715component2QwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$component2");
        return jyg.m2515getsVKNKU(jArr, 1);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component2-rL5Bavg, reason: not valid java name */
    private static final short m5716component2rL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$component2");
        return dzg.m1506getMh2AYeg(sArr, 1);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component3--ajY-9A, reason: not valid java name */
    private static final int m5717component3ajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$component3");
        return zxg.m6344getpVg5ArA(iArr, 2);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component3-GBYM_sE, reason: not valid java name */
    private static final byte m5718component3GBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$component3");
        return bxg.m959getw2LRezQ(bArr, 2);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component3-QwZRm1k, reason: not valid java name */
    private static final long m5719component3QwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$component3");
        return jyg.m2515getsVKNKU(jArr, 2);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component3-rL5Bavg, reason: not valid java name */
    private static final short m5720component3rL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$component3");
        return dzg.m1506getMh2AYeg(sArr, 2);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component4--ajY-9A, reason: not valid java name */
    private static final int m5721component4ajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$component4");
        return zxg.m6344getpVg5ArA(iArr, 3);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component4-GBYM_sE, reason: not valid java name */
    private static final byte m5722component4GBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$component4");
        return bxg.m959getw2LRezQ(bArr, 3);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component4-QwZRm1k, reason: not valid java name */
    private static final long m5723component4QwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$component4");
        return jyg.m2515getsVKNKU(jArr, 3);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component4-rL5Bavg, reason: not valid java name */
    private static final short m5724component4rL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$component4");
        return dzg.m1506getMh2AYeg(sArr, 3);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component5--ajY-9A, reason: not valid java name */
    private static final int m5725component5ajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$component5");
        return zxg.m6344getpVg5ArA(iArr, 4);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component5-GBYM_sE, reason: not valid java name */
    private static final byte m5726component5GBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$component5");
        return bxg.m959getw2LRezQ(bArr, 4);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component5-QwZRm1k, reason: not valid java name */
    private static final long m5727component5QwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$component5");
        return jyg.m2515getsVKNKU(jArr, 4);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: component5-rL5Bavg, reason: not valid java name */
    private static final short m5728component5rL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$component5");
        return dzg.m1506getMh2AYeg(sArr, 4);
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: contentEquals-FGO6Aew, reason: not valid java name */
    public static boolean m5729contentEqualsFGO6Aew(@k1b short[] sArr, @k1b short[] sArr2) {
        if (sArr == null) {
            sArr = null;
        }
        if (sArr2 == null) {
            sArr2 = null;
        }
        return Arrays.equals(sArr, sArr2);
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: contentEquals-KJPZfPQ, reason: not valid java name */
    public static boolean m5730contentEqualsKJPZfPQ(@k1b int[] iArr, @k1b int[] iArr2) {
        if (iArr == null) {
            iArr = null;
        }
        if (iArr2 == null) {
            iArr2 = null;
        }
        return Arrays.equals(iArr, iArr2);
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: contentEquals-kV0jMPg, reason: not valid java name */
    public static boolean m5731contentEqualskV0jMPg(@k1b byte[] bArr, @k1b byte[] bArr2) {
        if (bArr == null) {
            bArr = null;
        }
        if (bArr2 == null) {
            bArr2 = null;
        }
        return Arrays.equals(bArr, bArr2);
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: contentEquals-lec5QzE, reason: not valid java name */
    public static boolean m5732contentEqualslec5QzE(@k1b long[] jArr, @k1b long[] jArr2) {
        if (jArr == null) {
            jArr = null;
        }
        if (jArr2 == null) {
            jArr2 = null;
        }
        return Arrays.equals(jArr, jArr2);
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: contentHashCode-2csIQuQ, reason: not valid java name */
    public static final int m5733contentHashCode2csIQuQ(@k1b byte[] bArr) {
        if (bArr == null) {
            bArr = null;
        }
        return Arrays.hashCode(bArr);
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: contentHashCode-XUkPCBk, reason: not valid java name */
    public static final int m5734contentHashCodeXUkPCBk(@k1b int[] iArr) {
        if (iArr == null) {
            iArr = null;
        }
        return Arrays.hashCode(iArr);
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: contentHashCode-d-6D3K8, reason: not valid java name */
    public static final int m5735contentHashCoded6D3K8(@k1b short[] sArr) {
        if (sArr == null) {
            sArr = null;
        }
        return Arrays.hashCode(sArr);
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: contentHashCode-uLth9ew, reason: not valid java name */
    public static final int m5736contentHashCodeuLth9ew(@k1b long[] jArr) {
        if (jArr == null) {
            jArr = null;
        }
        return Arrays.hashCode(jArr);
    }

    @s65
    @dza
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: contentToString-2csIQuQ, reason: not valid java name */
    public static String m5737contentToString2csIQuQ(@k1b byte[] bArr) {
        String strJoinToString$default;
        return (bArr == null || (strJoinToString$default = d92.joinToString$default(bxg.m952boximpl(bArr), ", ", "[", "]", 0, null, null, 56, null)) == null) ? "null" : strJoinToString$default;
    }

    @s65
    @dza
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: contentToString-XUkPCBk, reason: not valid java name */
    public static String m5738contentToStringXUkPCBk(@k1b int[] iArr) {
        String strJoinToString$default;
        return (iArr == null || (strJoinToString$default = d92.joinToString$default(zxg.m6337boximpl(iArr), ", ", "[", "]", 0, null, null, 56, null)) == null) ? "null" : strJoinToString$default;
    }

    @s65
    @dza
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: contentToString-d-6D3K8, reason: not valid java name */
    public static String m5739contentToStringd6D3K8(@k1b short[] sArr) {
        String strJoinToString$default;
        return (sArr == null || (strJoinToString$default = d92.joinToString$default(dzg.m1499boximpl(sArr), ", ", "[", "]", 0, null, null, 56, null)) == null) ? "null" : strJoinToString$default;
    }

    @s65
    @dza
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: contentToString-uLth9ew, reason: not valid java name */
    public static String m5740contentToStringuLth9ew(@k1b long[] jArr) {
        String strJoinToString$default;
        return (jArr == null || (strJoinToString$default = d92.joinToString$default(jyg.m2508boximpl(jArr), ", ", "[", "]", 0, null, null, 56, null)) == null) ? "null" : strJoinToString$default;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: copyInto--B0-L2c, reason: not valid java name */
    private static final long[] m5741copyIntoB0L2c(long[] jArr, long[] jArr2, int i, int i2, int i3) {
        t08.checkNotNullParameter(jArr, "$this$copyInto");
        t08.checkNotNullParameter(jArr2, FirebaseAnalytics.d.z);
        q70.copyInto(jArr, jArr2, i, i2, i3);
        return jArr2;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: copyInto-9-ak10g, reason: not valid java name */
    private static final short[] m5742copyInto9ak10g(short[] sArr, short[] sArr2, int i, int i2, int i3) {
        t08.checkNotNullParameter(sArr, "$this$copyInto");
        t08.checkNotNullParameter(sArr2, FirebaseAnalytics.d.z);
        q70.copyInto(sArr, sArr2, i, i2, i3);
        return sArr2;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: copyInto-FUQE5sA, reason: not valid java name */
    private static final byte[] m5743copyIntoFUQE5sA(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        t08.checkNotNullParameter(bArr, "$this$copyInto");
        t08.checkNotNullParameter(bArr2, FirebaseAnalytics.d.z);
        q70.copyInto(bArr, bArr2, i, i2, i3);
        return bArr2;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: copyInto-sIZ3KeM, reason: not valid java name */
    private static final int[] m5744copyIntosIZ3KeM(int[] iArr, int[] iArr2, int i, int i2, int i3) {
        t08.checkNotNullParameter(iArr, "$this$copyInto");
        t08.checkNotNullParameter(iArr2, FirebaseAnalytics.d.z);
        q70.copyInto(iArr, iArr2, i, i2, i3);
        return iArr2;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: copyOf--ajY-9A, reason: not valid java name */
    private static final int[] m5745copyOfajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$copyOf");
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        return zxg.m6339constructorimpl(iArrCopyOf);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: copyOf-GBYM_sE, reason: not valid java name */
    private static final byte[] m5746copyOfGBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$copyOf");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bxg.m954constructorimpl(bArrCopyOf);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: copyOf-PpDY95g, reason: not valid java name */
    private static final byte[] m5747copyOfPpDY95g(byte[] bArr, int i) {
        t08.checkNotNullParameter(bArr, "$this$copyOf");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
        t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bxg.m954constructorimpl(bArrCopyOf);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: copyOf-QwZRm1k, reason: not valid java name */
    private static final long[] m5748copyOfQwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$copyOf");
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return jyg.m2510constructorimpl(jArrCopyOf);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: copyOf-nggk6HY, reason: not valid java name */
    private static final short[] m5749copyOfnggk6HY(short[] sArr, int i) {
        t08.checkNotNullParameter(sArr, "$this$copyOf");
        short[] sArrCopyOf = Arrays.copyOf(sArr, i);
        t08.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return dzg.m1501constructorimpl(sArrCopyOf);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: copyOf-qFRl0hI, reason: not valid java name */
    private static final int[] m5750copyOfqFRl0hI(int[] iArr, int i) {
        t08.checkNotNullParameter(iArr, "$this$copyOf");
        int[] iArrCopyOf = Arrays.copyOf(iArr, i);
        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        return zxg.m6339constructorimpl(iArrCopyOf);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: copyOf-r7IrZao, reason: not valid java name */
    private static final long[] m5751copyOfr7IrZao(long[] jArr, int i) {
        t08.checkNotNullParameter(jArr, "$this$copyOf");
        long[] jArrCopyOf = Arrays.copyOf(jArr, i);
        t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return jyg.m2510constructorimpl(jArrCopyOf);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: copyOf-rL5Bavg, reason: not valid java name */
    private static final short[] m5752copyOfrL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$copyOf");
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        t08.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return dzg.m1501constructorimpl(sArrCopyOf);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: copyOfRange--nroSd4, reason: not valid java name */
    private static final long[] m5753copyOfRangenroSd4(long[] jArr, int i, int i2) {
        long[] jArrCopyOfRange;
        t08.checkNotNullParameter(jArr, "$this$copyOfRange");
        if (bgc.apiVersionIsAtLeast(1, 3, 0)) {
            jArrCopyOfRange = q70.copyOfRange(jArr, i, i2);
        } else {
            if (i2 > jArr.length) {
                throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + jArr.length);
            }
            jArrCopyOfRange = Arrays.copyOfRange(jArr, i, i2);
            t08.checkNotNull(jArrCopyOfRange);
        }
        return jyg.m2510constructorimpl(jArrCopyOfRange);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: copyOfRange-4UcCI2c, reason: not valid java name */
    private static final byte[] m5754copyOfRange4UcCI2c(byte[] bArr, int i, int i2) {
        byte[] bArrCopyOfRange;
        t08.checkNotNullParameter(bArr, "$this$copyOfRange");
        if (bgc.apiVersionIsAtLeast(1, 3, 0)) {
            bArrCopyOfRange = q70.copyOfRange(bArr, i, i2);
        } else {
            if (i2 > bArr.length) {
                throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + bArr.length);
            }
            bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
            t08.checkNotNull(bArrCopyOfRange);
        }
        return bxg.m954constructorimpl(bArrCopyOfRange);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: copyOfRange-Aa5vz7o, reason: not valid java name */
    private static final short[] m5755copyOfRangeAa5vz7o(short[] sArr, int i, int i2) {
        short[] sArrCopyOfRange;
        t08.checkNotNullParameter(sArr, "$this$copyOfRange");
        if (bgc.apiVersionIsAtLeast(1, 3, 0)) {
            sArrCopyOfRange = q70.copyOfRange(sArr, i, i2);
        } else {
            if (i2 > sArr.length) {
                throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + sArr.length);
            }
            sArrCopyOfRange = Arrays.copyOfRange(sArr, i, i2);
            t08.checkNotNull(sArrCopyOfRange);
        }
        return dzg.m1501constructorimpl(sArrCopyOfRange);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: copyOfRange-oBK06Vg, reason: not valid java name */
    private static final int[] m5756copyOfRangeoBK06Vg(int[] iArr, int i, int i2) {
        int[] iArrCopyOfRange;
        t08.checkNotNullParameter(iArr, "$this$copyOfRange");
        if (bgc.apiVersionIsAtLeast(1, 3, 0)) {
            iArrCopyOfRange = q70.copyOfRange(iArr, i, i2);
        } else {
            if (i2 > iArr.length) {
                throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + iArr.length);
            }
            iArrCopyOfRange = Arrays.copyOfRange(iArr, i, i2);
            t08.checkNotNull(iArrCopyOfRange);
        }
        return zxg.m6339constructorimpl(iArrCopyOfRange);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: count-JOV_ifY, reason: not valid java name */
    private static final int m5757countJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$count");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        int i = 0;
        for (int i2 = 0; i2 < iM960getSizeimpl; i2++) {
            if (gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i2))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: count-MShoTSo, reason: not valid java name */
    private static final int m5758countMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$count");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        int i = 0;
        for (int i2 = 0; i2 < iM2516getSizeimpl; i2++) {
            if (gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i2))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: count-jgv0xPQ, reason: not valid java name */
    private static final int m5759countjgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$count");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        int i = 0;
        for (int i2 = 0; i2 < iM6345getSizeimpl; i2++) {
            if (gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i2))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: count-xTcfx_M, reason: not valid java name */
    private static final int m5760countxTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$count");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        int i = 0;
        for (int i2 = 0; i2 < iM1507getSizeimpl; i2++) {
            if (gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i2))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: drop-PpDY95g, reason: not valid java name */
    public static final List<axg> m5761dropPpDY95g(@dza byte[] bArr, int i) {
        t08.checkNotNullParameter(bArr, "$this$drop");
        if (i >= 0) {
            return m6289takeLastPpDY95g(bArr, y6d.coerceAtLeast(bxg.m960getSizeimpl(bArr) - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: drop-nggk6HY, reason: not valid java name */
    public static final List<czg> m5762dropnggk6HY(@dza short[] sArr, int i) {
        t08.checkNotNullParameter(sArr, "$this$drop");
        if (i >= 0) {
            return m6290takeLastnggk6HY(sArr, y6d.coerceAtLeast(dzg.m1507getSizeimpl(sArr) - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: drop-qFRl0hI, reason: not valid java name */
    public static final List<qxg> m5763dropqFRl0hI(@dza int[] iArr, int i) {
        t08.checkNotNullParameter(iArr, "$this$drop");
        if (i >= 0) {
            return m6291takeLastqFRl0hI(iArr, y6d.coerceAtLeast(zxg.m6345getSizeimpl(iArr) - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: drop-r7IrZao, reason: not valid java name */
    public static final List<iyg> m5764dropr7IrZao(@dza long[] jArr, int i) {
        t08.checkNotNullParameter(jArr, "$this$drop");
        if (i >= 0) {
            return m6292takeLastr7IrZao(jArr, y6d.coerceAtLeast(jyg.m2516getSizeimpl(jArr) - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: dropLast-PpDY95g, reason: not valid java name */
    public static final List<axg> m5765dropLastPpDY95g(@dza byte[] bArr, int i) {
        t08.checkNotNullParameter(bArr, "$this$dropLast");
        if (i >= 0) {
            return m6285takePpDY95g(bArr, y6d.coerceAtLeast(bxg.m960getSizeimpl(bArr) - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: dropLast-nggk6HY, reason: not valid java name */
    public static final List<czg> m5766dropLastnggk6HY(@dza short[] sArr, int i) {
        t08.checkNotNullParameter(sArr, "$this$dropLast");
        if (i >= 0) {
            return m6286takenggk6HY(sArr, y6d.coerceAtLeast(dzg.m1507getSizeimpl(sArr) - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: dropLast-qFRl0hI, reason: not valid java name */
    public static final List<qxg> m5767dropLastqFRl0hI(@dza int[] iArr, int i) {
        t08.checkNotNullParameter(iArr, "$this$dropLast");
        if (i >= 0) {
            return m6287takeqFRl0hI(iArr, y6d.coerceAtLeast(zxg.m6345getSizeimpl(iArr) - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: dropLast-r7IrZao, reason: not valid java name */
    public static final List<iyg> m5768dropLastr7IrZao(@dza long[] jArr, int i) {
        t08.checkNotNullParameter(jArr, "$this$dropLast");
        if (i >= 0) {
            return m6288taker7IrZao(jArr, y6d.coerceAtLeast(jyg.m2516getSizeimpl(jArr) - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: dropLastWhile-JOV_ifY, reason: not valid java name */
    private static final List<axg> m5769dropLastWhileJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$dropLastWhile");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = a80.getLastIndex(bArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, lastIndex))).booleanValue()) {
                return m6285takePpDY95g(bArr, lastIndex + 1);
            }
        }
        return t82.emptyList();
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: dropLastWhile-MShoTSo, reason: not valid java name */
    private static final List<iyg> m5770dropLastWhileMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$dropLastWhile");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = a80.getLastIndex(jArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, lastIndex))).booleanValue()) {
                return m6288taker7IrZao(jArr, lastIndex + 1);
            }
        }
        return t82.emptyList();
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: dropLastWhile-jgv0xPQ, reason: not valid java name */
    private static final List<qxg> m5771dropLastWhilejgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$dropLastWhile");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = a80.getLastIndex(iArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, lastIndex))).booleanValue()) {
                return m6287takeqFRl0hI(iArr, lastIndex + 1);
            }
        }
        return t82.emptyList();
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: dropLastWhile-xTcfx_M, reason: not valid java name */
    private static final List<czg> m5772dropLastWhilexTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$dropLastWhile");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = a80.getLastIndex(sArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, lastIndex))).booleanValue()) {
                return m6286takenggk6HY(sArr, lastIndex + 1);
            }
        }
        return t82.emptyList();
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: dropWhile-JOV_ifY, reason: not valid java name */
    private static final List<axg> m5773dropWhileJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$dropWhile");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        boolean z = false;
        for (int i = 0; i < iM960getSizeimpl; i++) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            if (z) {
                arrayList.add(axg.m796boximpl(bM959getw2LRezQ));
            } else if (!gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ)).booleanValue()) {
                arrayList.add(axg.m796boximpl(bM959getw2LRezQ));
                z = true;
            }
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: dropWhile-MShoTSo, reason: not valid java name */
    private static final List<iyg> m5774dropWhileMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$dropWhile");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        boolean z = false;
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            if (z) {
                arrayList.add(iyg.m2341boximpl(jM2515getsVKNKU));
            } else if (!gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU)).booleanValue()) {
                arrayList.add(iyg.m2341boximpl(jM2515getsVKNKU));
                z = true;
            }
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: dropWhile-jgv0xPQ, reason: not valid java name */
    private static final List<qxg> m5775dropWhilejgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$dropWhile");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        boolean z = false;
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            if (z) {
                arrayList.add(qxg.m4023boximpl(iM6344getpVg5ArA));
            } else if (!gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA)).booleanValue()) {
                arrayList.add(qxg.m4023boximpl(iM6344getpVg5ArA));
                z = true;
            }
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: dropWhile-xTcfx_M, reason: not valid java name */
    private static final List<czg> m5776dropWhilexTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$dropWhile");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        boolean z = false;
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            if (z) {
                arrayList.add(czg.m1148boximpl(sM1506getMh2AYeg));
            } else if (!gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg)).booleanValue()) {
                arrayList.add(czg.m1148boximpl(sM1506getMh2AYeg));
                z = true;
            }
        }
        return arrayList;
    }

    public static /* synthetic */ long[] e(long[] jArr, long[] jArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = jyg.m2516getSizeimpl(jArr);
        }
        t08.checkNotNullParameter(jArr, "$this$copyInto");
        t08.checkNotNullParameter(jArr2, FirebaseAnalytics.d.z);
        q70.copyInto(jArr, jArr2, i, i2, i3);
        return jArr2;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: elementAtOrElse-CVVdw08, reason: not valid java name */
    private static final short m5777elementAtOrElseCVVdw08(short[] sArr, int i, gm6<? super Integer, czg> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$elementAtOrElse");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i < 0 || i >= dzg.m1507getSizeimpl(sArr)) ? gm6Var.invoke(Integer.valueOf(i)).m1204unboximpl() : dzg.m1506getMh2AYeg(sArr, i);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: elementAtOrElse-QxvSvLU, reason: not valid java name */
    private static final int m5778elementAtOrElseQxvSvLU(int[] iArr, int i, gm6<? super Integer, qxg> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$elementAtOrElse");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i < 0 || i >= zxg.m6345getSizeimpl(iArr)) ? gm6Var.invoke(Integer.valueOf(i)).m4081unboximpl() : zxg.m6344getpVg5ArA(iArr, i);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: elementAtOrElse-Xw8i6dc, reason: not valid java name */
    private static final long m5779elementAtOrElseXw8i6dc(long[] jArr, int i, gm6<? super Integer, iyg> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$elementAtOrElse");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i < 0 || i >= jyg.m2516getSizeimpl(jArr)) ? gm6Var.invoke(Integer.valueOf(i)).m2399unboximpl() : jyg.m2515getsVKNKU(jArr, i);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: elementAtOrElse-cO-VybQ, reason: not valid java name */
    private static final byte m5780elementAtOrElsecOVybQ(byte[] bArr, int i, gm6<? super Integer, axg> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$elementAtOrElse");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i < 0 || i >= bxg.m960getSizeimpl(bArr)) ? gm6Var.invoke(Integer.valueOf(i)).m852unboximpl() : bxg.m959getw2LRezQ(bArr, i);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: elementAtOrNull-PpDY95g, reason: not valid java name */
    private static final axg m5781elementAtOrNullPpDY95g(byte[] bArr, int i) {
        t08.checkNotNullParameter(bArr, "$this$elementAtOrNull");
        return m5901getOrNullPpDY95g(bArr, i);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: elementAtOrNull-nggk6HY, reason: not valid java name */
    private static final czg m5782elementAtOrNullnggk6HY(short[] sArr, int i) {
        t08.checkNotNullParameter(sArr, "$this$elementAtOrNull");
        return m5902getOrNullnggk6HY(sArr, i);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: elementAtOrNull-qFRl0hI, reason: not valid java name */
    private static final qxg m5783elementAtOrNullqFRl0hI(int[] iArr, int i) {
        t08.checkNotNullParameter(iArr, "$this$elementAtOrNull");
        return m5903getOrNullqFRl0hI(iArr, i);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: elementAtOrNull-r7IrZao, reason: not valid java name */
    private static final iyg m5784elementAtOrNullr7IrZao(long[] jArr, int i) {
        t08.checkNotNullParameter(jArr, "$this$elementAtOrNull");
        return m5904getOrNullr7IrZao(jArr, i);
    }

    public static /* synthetic */ short[] f(short[] sArr, short[] sArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = dzg.m1507getSizeimpl(sArr);
        }
        t08.checkNotNullParameter(sArr, "$this$copyInto");
        t08.checkNotNullParameter(sArr2, FirebaseAnalytics.d.z);
        q70.copyInto(sArr, sArr2, i, i2, i3);
        return sArr2;
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: fill-2fe2U9s, reason: not valid java name */
    public static final void m5785fill2fe2U9s(@dza int[] iArr, int i, int i2, int i3) {
        t08.checkNotNullParameter(iArr, "$this$fill");
        q70.fill(iArr, i, i2, i3);
    }

    /* JADX INFO: renamed from: fill-2fe2U9s$default, reason: not valid java name */
    public static /* synthetic */ void m5786fill2fe2U9s$default(int[] iArr, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = zxg.m6345getSizeimpl(iArr);
        }
        m5785fill2fe2U9s(iArr, i, i2, i3);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: fill-EtDCXyQ, reason: not valid java name */
    public static final void m5787fillEtDCXyQ(@dza short[] sArr, short s, int i, int i2) {
        t08.checkNotNullParameter(sArr, "$this$fill");
        q70.fill(sArr, s, i, i2);
    }

    /* JADX INFO: renamed from: fill-EtDCXyQ$default, reason: not valid java name */
    public static /* synthetic */ void m5788fillEtDCXyQ$default(short[] sArr, short s, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dzg.m1507getSizeimpl(sArr);
        }
        m5787fillEtDCXyQ(sArr, s, i, i2);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: fill-K6DWlUc, reason: not valid java name */
    public static final void m5789fillK6DWlUc(@dza long[] jArr, long j, int i, int i2) {
        t08.checkNotNullParameter(jArr, "$this$fill");
        q70.fill(jArr, j, i, i2);
    }

    /* JADX INFO: renamed from: fill-K6DWlUc$default, reason: not valid java name */
    public static /* synthetic */ void m5790fillK6DWlUc$default(long[] jArr, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jyg.m2516getSizeimpl(jArr);
        }
        m5789fillK6DWlUc(jArr, j, i, i2);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: fill-WpHrYlw, reason: not valid java name */
    public static final void m5791fillWpHrYlw(@dza byte[] bArr, byte b, int i, int i2) {
        t08.checkNotNullParameter(bArr, "$this$fill");
        q70.fill(bArr, b, i, i2);
    }

    /* JADX INFO: renamed from: fill-WpHrYlw$default, reason: not valid java name */
    public static /* synthetic */ void m5792fillWpHrYlw$default(byte[] bArr, byte b, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bxg.m960getSizeimpl(bArr);
        }
        m5791fillWpHrYlw(bArr, b, i, i2);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filter-JOV_ifY, reason: not valid java name */
    private static final List<axg> m5793filterJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$filter");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            if (gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ)).booleanValue()) {
                arrayList.add(axg.m796boximpl(bM959getw2LRezQ));
            }
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filter-MShoTSo, reason: not valid java name */
    private static final List<iyg> m5794filterMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$filter");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            if (gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU)).booleanValue()) {
                arrayList.add(iyg.m2341boximpl(jM2515getsVKNKU));
            }
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filter-jgv0xPQ, reason: not valid java name */
    private static final List<qxg> m5795filterjgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$filter");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            if (gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA)).booleanValue()) {
                arrayList.add(qxg.m4023boximpl(iM6344getpVg5ArA));
            }
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filter-xTcfx_M, reason: not valid java name */
    private static final List<czg> m5796filterxTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$filter");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            if (gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg)).booleanValue()) {
                arrayList.add(czg.m1148boximpl(sM1506getMh2AYeg));
            }
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterIndexed-ELGow60, reason: not valid java name */
    private static final List<axg> m5797filterIndexedELGow60(byte[] bArr, wm6<? super Integer, ? super axg, Boolean> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$filterIndexed");
        t08.checkNotNullParameter(wm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        int i = 0;
        int i2 = 0;
        while (i < iM960getSizeimpl) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            int i3 = i2 + 1;
            if (wm6Var.invoke(Integer.valueOf(i2), axg.m796boximpl(bM959getw2LRezQ)).booleanValue()) {
                arrayList.add(axg.m796boximpl(bM959getw2LRezQ));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterIndexed-WyvcNBI, reason: not valid java name */
    private static final List<qxg> m5798filterIndexedWyvcNBI(int[] iArr, wm6<? super Integer, ? super qxg, Boolean> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$filterIndexed");
        t08.checkNotNullParameter(wm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        int i = 0;
        int i2 = 0;
        while (i < iM6345getSizeimpl) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            int i3 = i2 + 1;
            if (wm6Var.invoke(Integer.valueOf(i2), qxg.m4023boximpl(iM6344getpVg5ArA)).booleanValue()) {
                arrayList.add(qxg.m4023boximpl(iM6344getpVg5ArA));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterIndexed-s8dVfGU, reason: not valid java name */
    private static final List<iyg> m5799filterIndexeds8dVfGU(long[] jArr, wm6<? super Integer, ? super iyg, Boolean> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$filterIndexed");
        t08.checkNotNullParameter(wm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        int i = 0;
        int i2 = 0;
        while (i < iM2516getSizeimpl) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            int i3 = i2 + 1;
            if (wm6Var.invoke(Integer.valueOf(i2), iyg.m2341boximpl(jM2515getsVKNKU)).booleanValue()) {
                arrayList.add(iyg.m2341boximpl(jM2515getsVKNKU));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterIndexed-xzaTVY8, reason: not valid java name */
    private static final List<czg> m5800filterIndexedxzaTVY8(short[] sArr, wm6<? super Integer, ? super czg, Boolean> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$filterIndexed");
        t08.checkNotNullParameter(wm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        int i = 0;
        int i2 = 0;
        while (i < iM1507getSizeimpl) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            int i3 = i2 + 1;
            if (wm6Var.invoke(Integer.valueOf(i2), czg.m1148boximpl(sM1506getMh2AYeg)).booleanValue()) {
                arrayList.add(czg.m1148boximpl(sM1506getMh2AYeg));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterIndexedTo--6EtJGI, reason: not valid java name */
    private static final <C extends Collection<? super qxg>> C m5801filterIndexedTo6EtJGI(int[] iArr, C c, wm6<? super Integer, ? super qxg, Boolean> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$filterIndexedTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "predicate");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        int i = 0;
        int i2 = 0;
        while (i < iM6345getSizeimpl) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            int i3 = i2 + 1;
            if (wm6Var.invoke(Integer.valueOf(i2), qxg.m4023boximpl(iM6344getpVg5ArA)).booleanValue()) {
                c.add(qxg.m4023boximpl(iM6344getpVg5ArA));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterIndexedTo-QqktQ3k, reason: not valid java name */
    private static final <C extends Collection<? super czg>> C m5802filterIndexedToQqktQ3k(short[] sArr, C c, wm6<? super Integer, ? super czg, Boolean> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$filterIndexedTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "predicate");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        int i = 0;
        int i2 = 0;
        while (i < iM1507getSizeimpl) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            int i3 = i2 + 1;
            if (wm6Var.invoke(Integer.valueOf(i2), czg.m1148boximpl(sM1506getMh2AYeg)).booleanValue()) {
                c.add(czg.m1148boximpl(sM1506getMh2AYeg));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterIndexedTo-eNpIKz8, reason: not valid java name */
    private static final <C extends Collection<? super axg>> C m5803filterIndexedToeNpIKz8(byte[] bArr, C c, wm6<? super Integer, ? super axg, Boolean> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$filterIndexedTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "predicate");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        int i = 0;
        int i2 = 0;
        while (i < iM960getSizeimpl) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            int i3 = i2 + 1;
            if (wm6Var.invoke(Integer.valueOf(i2), axg.m796boximpl(bM959getw2LRezQ)).booleanValue()) {
                c.add(axg.m796boximpl(bM959getw2LRezQ));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterIndexedTo-pe2Q0Dw, reason: not valid java name */
    private static final <C extends Collection<? super iyg>> C m5804filterIndexedTope2Q0Dw(long[] jArr, C c, wm6<? super Integer, ? super iyg, Boolean> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$filterIndexedTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "predicate");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        int i = 0;
        int i2 = 0;
        while (i < iM2516getSizeimpl) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            int i3 = i2 + 1;
            if (wm6Var.invoke(Integer.valueOf(i2), iyg.m2341boximpl(jM2515getsVKNKU)).booleanValue()) {
                c.add(iyg.m2341boximpl(jM2515getsVKNKU));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterNot-JOV_ifY, reason: not valid java name */
    private static final List<axg> m5805filterNotJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$filterNot");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            if (!gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ)).booleanValue()) {
                arrayList.add(axg.m796boximpl(bM959getw2LRezQ));
            }
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterNot-MShoTSo, reason: not valid java name */
    private static final List<iyg> m5806filterNotMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$filterNot");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            if (!gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU)).booleanValue()) {
                arrayList.add(iyg.m2341boximpl(jM2515getsVKNKU));
            }
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterNot-jgv0xPQ, reason: not valid java name */
    private static final List<qxg> m5807filterNotjgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$filterNot");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            if (!gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA)).booleanValue()) {
                arrayList.add(qxg.m4023boximpl(iM6344getpVg5ArA));
            }
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterNot-xTcfx_M, reason: not valid java name */
    private static final List<czg> m5808filterNotxTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$filterNot");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            if (!gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg)).booleanValue()) {
                arrayList.add(czg.m1148boximpl(sM1506getMh2AYeg));
            }
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterNotTo-HqK1JgA, reason: not valid java name */
    private static final <C extends Collection<? super iyg>> C m5809filterNotToHqK1JgA(long[] jArr, C c, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$filterNotTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            if (!gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU)).booleanValue()) {
                c.add(iyg.m2341boximpl(jM2515getsVKNKU));
            }
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterNotTo-oEOeDjA, reason: not valid java name */
    private static final <C extends Collection<? super czg>> C m5810filterNotTooEOeDjA(short[] sArr, C c, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$filterNotTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            if (!gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg)).booleanValue()) {
                c.add(czg.m1148boximpl(sM1506getMh2AYeg));
            }
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterNotTo-wU5IKMo, reason: not valid java name */
    private static final <C extends Collection<? super qxg>> C m5811filterNotTowU5IKMo(int[] iArr, C c, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$filterNotTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            if (!gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA)).booleanValue()) {
                c.add(qxg.m4023boximpl(iM6344getpVg5ArA));
            }
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterNotTo-wzUQCXU, reason: not valid java name */
    private static final <C extends Collection<? super axg>> C m5812filterNotTowzUQCXU(byte[] bArr, C c, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$filterNotTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            if (!gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ)).booleanValue()) {
                c.add(axg.m796boximpl(bM959getw2LRezQ));
            }
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterTo-HqK1JgA, reason: not valid java name */
    private static final <C extends Collection<? super iyg>> C m5813filterToHqK1JgA(long[] jArr, C c, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$filterTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            if (gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU)).booleanValue()) {
                c.add(iyg.m2341boximpl(jM2515getsVKNKU));
            }
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterTo-oEOeDjA, reason: not valid java name */
    private static final <C extends Collection<? super czg>> C m5814filterTooEOeDjA(short[] sArr, C c, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$filterTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            if (gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg)).booleanValue()) {
                c.add(czg.m1148boximpl(sM1506getMh2AYeg));
            }
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterTo-wU5IKMo, reason: not valid java name */
    private static final <C extends Collection<? super qxg>> C m5815filterTowU5IKMo(int[] iArr, C c, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$filterTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            if (gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA)).booleanValue()) {
                c.add(qxg.m4023boximpl(iM6344getpVg5ArA));
            }
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: filterTo-wzUQCXU, reason: not valid java name */
    private static final <C extends Collection<? super axg>> C m5816filterTowzUQCXU(byte[] bArr, C c, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$filterTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            if (gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ)).booleanValue()) {
                c.add(axg.m796boximpl(bM959getw2LRezQ));
            }
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: find-JOV_ifY, reason: not valid java name */
    private static final axg m5817findJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$find");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            if (gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ)).booleanValue()) {
                return axg.m796boximpl(bM959getw2LRezQ);
            }
        }
        return null;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: find-MShoTSo, reason: not valid java name */
    private static final iyg m5818findMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$find");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            if (gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU)).booleanValue()) {
                return iyg.m2341boximpl(jM2515getsVKNKU);
            }
        }
        return null;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: find-jgv0xPQ, reason: not valid java name */
    private static final qxg m5819findjgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$find");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            if (gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA)).booleanValue()) {
                return qxg.m4023boximpl(iM6344getpVg5ArA);
            }
        }
        return null;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: find-xTcfx_M, reason: not valid java name */
    private static final czg m5820findxTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$find");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            if (gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg)).booleanValue()) {
                return czg.m1148boximpl(sM1506getMh2AYeg);
            }
        }
        return null;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: findLast-JOV_ifY, reason: not valid java name */
    private static final axg m5821findLastJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$findLast");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr) - 1;
        if (iM960getSizeimpl >= 0) {
            while (true) {
                int i = iM960getSizeimpl - 1;
                byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, iM960getSizeimpl);
                if (gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ)).booleanValue()) {
                    return axg.m796boximpl(bM959getw2LRezQ);
                }
                if (i >= 0) {
                    iM960getSizeimpl = i;
                }
            }
        }
        return null;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: findLast-MShoTSo, reason: not valid java name */
    private static final iyg m5822findLastMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$findLast");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr) - 1;
        if (iM2516getSizeimpl >= 0) {
            while (true) {
                int i = iM2516getSizeimpl - 1;
                long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, iM2516getSizeimpl);
                if (gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU)).booleanValue()) {
                    return iyg.m2341boximpl(jM2515getsVKNKU);
                }
                if (i >= 0) {
                    iM2516getSizeimpl = i;
                }
            }
        }
        return null;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: findLast-jgv0xPQ, reason: not valid java name */
    private static final qxg m5823findLastjgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$findLast");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr) - 1;
        if (iM6345getSizeimpl >= 0) {
            while (true) {
                int i = iM6345getSizeimpl - 1;
                int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, iM6345getSizeimpl);
                if (gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA)).booleanValue()) {
                    return qxg.m4023boximpl(iM6344getpVg5ArA);
                }
                if (i >= 0) {
                    iM6345getSizeimpl = i;
                }
            }
        }
        return null;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: findLast-xTcfx_M, reason: not valid java name */
    private static final czg m5824findLastxTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$findLast");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr) - 1;
        if (iM1507getSizeimpl >= 0) {
            while (true) {
                int i = iM1507getSizeimpl - 1;
                short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, iM1507getSizeimpl);
                if (gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg)).booleanValue()) {
                    return czg.m1148boximpl(sM1506getMh2AYeg);
                }
                if (i >= 0) {
                    iM1507getSizeimpl = i;
                }
            }
        }
        return null;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: first--ajY-9A, reason: not valid java name */
    private static final int m5825firstajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$first");
        return qxg.m4029constructorimpl(a80.first(iArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: first-GBYM_sE, reason: not valid java name */
    private static final byte m5826firstGBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$first");
        return axg.m802constructorimpl(a80.first(bArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: first-JOV_ifY, reason: not valid java name */
    private static final byte m5827firstJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$first");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            if (gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ)).booleanValue()) {
                return bM959getw2LRezQ;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: first-MShoTSo, reason: not valid java name */
    private static final long m5828firstMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$first");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            if (gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU)).booleanValue()) {
                return jM2515getsVKNKU;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: first-QwZRm1k, reason: not valid java name */
    private static final long m5829firstQwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$first");
        return iyg.m2347constructorimpl(a80.first(jArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: first-jgv0xPQ, reason: not valid java name */
    private static final int m5830firstjgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$first");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            if (gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA)).booleanValue()) {
                return iM6344getpVg5ArA;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: first-rL5Bavg, reason: not valid java name */
    private static final short m5831firstrL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$first");
        return czg.m1154constructorimpl(a80.first(sArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: first-xTcfx_M, reason: not valid java name */
    private static final short m5832firstxTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$first");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            if (gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg)).booleanValue()) {
                return sM1506getMh2AYeg;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @s65
    @nxe(version = "1.3")
    @k1b
    /* JADX INFO: renamed from: firstOrNull--ajY-9A, reason: not valid java name */
    public static final qxg m5833firstOrNullajY9A(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$firstOrNull");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        return qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0));
    }

    @s65
    @nxe(version = "1.3")
    @k1b
    /* JADX INFO: renamed from: firstOrNull-GBYM_sE, reason: not valid java name */
    public static final axg m5834firstOrNullGBYM_sE(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$firstOrNull");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        return axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: firstOrNull-JOV_ifY, reason: not valid java name */
    private static final axg m5835firstOrNullJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$firstOrNull");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            if (gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ)).booleanValue()) {
                return axg.m796boximpl(bM959getw2LRezQ);
            }
        }
        return null;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: firstOrNull-MShoTSo, reason: not valid java name */
    private static final iyg m5836firstOrNullMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$firstOrNull");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            if (gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU)).booleanValue()) {
                return iyg.m2341boximpl(jM2515getsVKNKU);
            }
        }
        return null;
    }

    @s65
    @nxe(version = "1.3")
    @k1b
    /* JADX INFO: renamed from: firstOrNull-QwZRm1k, reason: not valid java name */
    public static final iyg m5837firstOrNullQwZRm1k(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$firstOrNull");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        return iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: firstOrNull-jgv0xPQ, reason: not valid java name */
    private static final qxg m5838firstOrNulljgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$firstOrNull");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            if (gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA)).booleanValue()) {
                return qxg.m4023boximpl(iM6344getpVg5ArA);
            }
        }
        return null;
    }

    @s65
    @nxe(version = "1.3")
    @k1b
    /* JADX INFO: renamed from: firstOrNull-rL5Bavg, reason: not valid java name */
    public static final czg m5839firstOrNullrL5Bavg(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$firstOrNull");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        return czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: firstOrNull-xTcfx_M, reason: not valid java name */
    private static final czg m5840firstOrNullxTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$firstOrNull");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            if (gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg)).booleanValue()) {
                return czg.m1148boximpl(sM1506getMh2AYeg);
            }
        }
        return null;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: flatMap-JOV_ifY, reason: not valid java name */
    private static final <R> List<R> m5841flatMapJOV_ifY(byte[] bArr, gm6<? super axg, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$flatMap");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            y82.addAll(arrayList, gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: flatMap-MShoTSo, reason: not valid java name */
    private static final <R> List<R> m5842flatMapMShoTSo(long[] jArr, gm6<? super iyg, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$flatMap");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            y82.addAll(arrayList, gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: flatMap-jgv0xPQ, reason: not valid java name */
    private static final <R> List<R> m5843flatMapjgv0xPQ(int[] iArr, gm6<? super qxg, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$flatMap");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            y82.addAll(arrayList, gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: flatMap-xTcfx_M, reason: not valid java name */
    private static final <R> List<R> m5844flatMapxTcfx_M(short[] sArr, gm6<? super czg, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$flatMap");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            y82.addAll(arrayList, gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))));
        }
        return arrayList;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: flatMapIndexed-ELGow60, reason: not valid java name */
    private static final <R> List<R> m5845flatMapIndexedELGow60(byte[] bArr, wm6<? super Integer, ? super axg, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$flatMapIndexed");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        int i = 0;
        int i2 = 0;
        while (i < iM960getSizeimpl) {
            y82.addAll(arrayList, wm6Var.invoke(Integer.valueOf(i2), axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: flatMapIndexed-WyvcNBI, reason: not valid java name */
    private static final <R> List<R> m5846flatMapIndexedWyvcNBI(int[] iArr, wm6<? super Integer, ? super qxg, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$flatMapIndexed");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        int i = 0;
        int i2 = 0;
        while (i < iM6345getSizeimpl) {
            y82.addAll(arrayList, wm6Var.invoke(Integer.valueOf(i2), qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: flatMapIndexed-s8dVfGU, reason: not valid java name */
    private static final <R> List<R> m5847flatMapIndexeds8dVfGU(long[] jArr, wm6<? super Integer, ? super iyg, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$flatMapIndexed");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        int i = 0;
        int i2 = 0;
        while (i < iM2516getSizeimpl) {
            y82.addAll(arrayList, wm6Var.invoke(Integer.valueOf(i2), iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: flatMapIndexed-xzaTVY8, reason: not valid java name */
    private static final <R> List<R> m5848flatMapIndexedxzaTVY8(short[] sArr, wm6<? super Integer, ? super czg, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$flatMapIndexed");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        int i = 0;
        int i2 = 0;
        while (i < iM1507getSizeimpl) {
            y82.addAll(arrayList, wm6Var.invoke(Integer.valueOf(i2), czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: flatMapIndexedTo--6EtJGI, reason: not valid java name */
    private static final <R, C extends Collection<? super R>> C m5849flatMapIndexedTo6EtJGI(int[] iArr, C c, wm6<? super Integer, ? super qxg, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$flatMapIndexedTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        int i = 0;
        int i2 = 0;
        while (i < iM6345getSizeimpl) {
            y82.addAll(c, wm6Var.invoke(Integer.valueOf(i2), qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))));
            i++;
            i2++;
        }
        return c;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: flatMapIndexedTo-QqktQ3k, reason: not valid java name */
    private static final <R, C extends Collection<? super R>> C m5850flatMapIndexedToQqktQ3k(short[] sArr, C c, wm6<? super Integer, ? super czg, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$flatMapIndexedTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        int i = 0;
        int i2 = 0;
        while (i < iM1507getSizeimpl) {
            y82.addAll(c, wm6Var.invoke(Integer.valueOf(i2), czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))));
            i++;
            i2++;
        }
        return c;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: flatMapIndexedTo-eNpIKz8, reason: not valid java name */
    private static final <R, C extends Collection<? super R>> C m5851flatMapIndexedToeNpIKz8(byte[] bArr, C c, wm6<? super Integer, ? super axg, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$flatMapIndexedTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        int i = 0;
        int i2 = 0;
        while (i < iM960getSizeimpl) {
            y82.addAll(c, wm6Var.invoke(Integer.valueOf(i2), axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))));
            i++;
            i2++;
        }
        return c;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: flatMapIndexedTo-pe2Q0Dw, reason: not valid java name */
    private static final <R, C extends Collection<? super R>> C m5852flatMapIndexedTope2Q0Dw(long[] jArr, C c, wm6<? super Integer, ? super iyg, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$flatMapIndexedTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        int i = 0;
        int i2 = 0;
        while (i < iM2516getSizeimpl) {
            y82.addAll(c, wm6Var.invoke(Integer.valueOf(i2), iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))));
            i++;
            i2++;
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: flatMapTo-HqK1JgA, reason: not valid java name */
    private static final <R, C extends Collection<? super R>> C m5853flatMapToHqK1JgA(long[] jArr, C c, gm6<? super iyg, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$flatMapTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            y82.addAll(c, gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))));
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: flatMapTo-oEOeDjA, reason: not valid java name */
    private static final <R, C extends Collection<? super R>> C m5854flatMapTooEOeDjA(short[] sArr, C c, gm6<? super czg, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$flatMapTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            y82.addAll(c, gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))));
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: flatMapTo-wU5IKMo, reason: not valid java name */
    private static final <R, C extends Collection<? super R>> C m5855flatMapTowU5IKMo(int[] iArr, C c, gm6<? super qxg, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$flatMapTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            y82.addAll(c, gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))));
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: flatMapTo-wzUQCXU, reason: not valid java name */
    private static final <R, C extends Collection<? super R>> C m5856flatMapTowzUQCXU(byte[] bArr, C c, gm6<? super axg, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$flatMapTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            y82.addAll(c, gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))));
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: fold-A8wKCXQ, reason: not valid java name */
    private static final <R> R m5857foldA8wKCXQ(long[] jArr, R r, wm6<? super R, ? super iyg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$fold");
        t08.checkNotNullParameter(wm6Var, "operation");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            r = wm6Var.invoke(r, iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)));
        }
        return r;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: fold-yXmHNn8, reason: not valid java name */
    private static final <R> R m5858foldyXmHNn8(byte[] bArr, R r, wm6<? super R, ? super axg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$fold");
        t08.checkNotNullParameter(wm6Var, "operation");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            r = wm6Var.invoke(r, axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)));
        }
        return r;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: fold-zi1B2BA, reason: not valid java name */
    private static final <R> R m5859foldzi1B2BA(int[] iArr, R r, wm6<? super R, ? super qxg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$fold");
        t08.checkNotNullParameter(wm6Var, "operation");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            r = wm6Var.invoke(r, qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)));
        }
        return r;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: fold-zww5nb8, reason: not valid java name */
    private static final <R> R m5860foldzww5nb8(short[] sArr, R r, wm6<? super R, ? super czg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$fold");
        t08.checkNotNullParameter(wm6Var, "operation");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            r = wm6Var.invoke(r, czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)));
        }
        return r;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: foldIndexed-3iWJZGE, reason: not valid java name */
    private static final <R> R m5861foldIndexed3iWJZGE(byte[] bArr, R r, an6<? super Integer, ? super R, ? super axg, ? extends R> an6Var) {
        t08.checkNotNullParameter(bArr, "$this$foldIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        int i = 0;
        int i2 = 0;
        while (i < iM960getSizeimpl) {
            r = an6Var.invoke(Integer.valueOf(i2), r, axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)));
            i++;
            i2++;
        }
        return r;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: foldIndexed-bzxtMww, reason: not valid java name */
    private static final <R> R m5862foldIndexedbzxtMww(short[] sArr, R r, an6<? super Integer, ? super R, ? super czg, ? extends R> an6Var) {
        t08.checkNotNullParameter(sArr, "$this$foldIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        int i = 0;
        int i2 = 0;
        while (i < iM1507getSizeimpl) {
            r = an6Var.invoke(Integer.valueOf(i2), r, czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)));
            i++;
            i2++;
        }
        return r;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: foldIndexed-mwnnOCs, reason: not valid java name */
    private static final <R> R m5863foldIndexedmwnnOCs(long[] jArr, R r, an6<? super Integer, ? super R, ? super iyg, ? extends R> an6Var) {
        t08.checkNotNullParameter(jArr, "$this$foldIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        int i = 0;
        int i2 = 0;
        while (i < iM2516getSizeimpl) {
            r = an6Var.invoke(Integer.valueOf(i2), r, iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)));
            i++;
            i2++;
        }
        return r;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: foldIndexed-yVwIW0Q, reason: not valid java name */
    private static final <R> R m5864foldIndexedyVwIW0Q(int[] iArr, R r, an6<? super Integer, ? super R, ? super qxg, ? extends R> an6Var) {
        t08.checkNotNullParameter(iArr, "$this$foldIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        int i = 0;
        int i2 = 0;
        while (i < iM6345getSizeimpl) {
            r = an6Var.invoke(Integer.valueOf(i2), r, qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)));
            i++;
            i2++;
        }
        return r;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: foldRight-A8wKCXQ, reason: not valid java name */
    private static final <R> R m5865foldRightA8wKCXQ(long[] jArr, R r, wm6<? super iyg, ? super R, ? extends R> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$foldRight");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (int lastIndex = a80.getLastIndex(jArr); lastIndex >= 0; lastIndex--) {
            r = wm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, lastIndex)), r);
        }
        return r;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: foldRight-yXmHNn8, reason: not valid java name */
    private static final <R> R m5866foldRightyXmHNn8(byte[] bArr, R r, wm6<? super axg, ? super R, ? extends R> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$foldRight");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (int lastIndex = a80.getLastIndex(bArr); lastIndex >= 0; lastIndex--) {
            r = wm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, lastIndex)), r);
        }
        return r;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: foldRight-zi1B2BA, reason: not valid java name */
    private static final <R> R m5867foldRightzi1B2BA(int[] iArr, R r, wm6<? super qxg, ? super R, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$foldRight");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (int lastIndex = a80.getLastIndex(iArr); lastIndex >= 0; lastIndex--) {
            r = wm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, lastIndex)), r);
        }
        return r;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: foldRight-zww5nb8, reason: not valid java name */
    private static final <R> R m5868foldRightzww5nb8(short[] sArr, R r, wm6<? super czg, ? super R, ? extends R> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$foldRight");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (int lastIndex = a80.getLastIndex(sArr); lastIndex >= 0; lastIndex--) {
            r = wm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, lastIndex)), r);
        }
        return r;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: foldRightIndexed-3iWJZGE, reason: not valid java name */
    private static final <R> R m5869foldRightIndexed3iWJZGE(byte[] bArr, R r, an6<? super Integer, ? super axg, ? super R, ? extends R> an6Var) {
        t08.checkNotNullParameter(bArr, "$this$foldRightIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        for (int lastIndex = a80.getLastIndex(bArr); lastIndex >= 0; lastIndex--) {
            r = an6Var.invoke(Integer.valueOf(lastIndex), axg.m796boximpl(bxg.m959getw2LRezQ(bArr, lastIndex)), r);
        }
        return r;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: foldRightIndexed-bzxtMww, reason: not valid java name */
    private static final <R> R m5870foldRightIndexedbzxtMww(short[] sArr, R r, an6<? super Integer, ? super czg, ? super R, ? extends R> an6Var) {
        t08.checkNotNullParameter(sArr, "$this$foldRightIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        for (int lastIndex = a80.getLastIndex(sArr); lastIndex >= 0; lastIndex--) {
            r = an6Var.invoke(Integer.valueOf(lastIndex), czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, lastIndex)), r);
        }
        return r;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: foldRightIndexed-mwnnOCs, reason: not valid java name */
    private static final <R> R m5871foldRightIndexedmwnnOCs(long[] jArr, R r, an6<? super Integer, ? super iyg, ? super R, ? extends R> an6Var) {
        t08.checkNotNullParameter(jArr, "$this$foldRightIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        for (int lastIndex = a80.getLastIndex(jArr); lastIndex >= 0; lastIndex--) {
            r = an6Var.invoke(Integer.valueOf(lastIndex), iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, lastIndex)), r);
        }
        return r;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: foldRightIndexed-yVwIW0Q, reason: not valid java name */
    private static final <R> R m5872foldRightIndexedyVwIW0Q(int[] iArr, R r, an6<? super Integer, ? super qxg, ? super R, ? extends R> an6Var) {
        t08.checkNotNullParameter(iArr, "$this$foldRightIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        for (int lastIndex = a80.getLastIndex(iArr); lastIndex >= 0; lastIndex--) {
            r = an6Var.invoke(Integer.valueOf(lastIndex), qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, lastIndex)), r);
        }
        return r;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: forEach-JOV_ifY, reason: not valid java name */
    private static final void m5873forEachJOV_ifY(byte[] bArr, gm6<? super axg, u1h> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$forEach");
        t08.checkNotNullParameter(gm6Var, "action");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)));
        }
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: forEach-MShoTSo, reason: not valid java name */
    private static final void m5874forEachMShoTSo(long[] jArr, gm6<? super iyg, u1h> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$forEach");
        t08.checkNotNullParameter(gm6Var, "action");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)));
        }
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: forEach-jgv0xPQ, reason: not valid java name */
    private static final void m5875forEachjgv0xPQ(int[] iArr, gm6<? super qxg, u1h> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$forEach");
        t08.checkNotNullParameter(gm6Var, "action");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)));
        }
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: forEach-xTcfx_M, reason: not valid java name */
    private static final void m5876forEachxTcfx_M(short[] sArr, gm6<? super czg, u1h> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$forEach");
        t08.checkNotNullParameter(gm6Var, "action");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)));
        }
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: forEachIndexed-ELGow60, reason: not valid java name */
    private static final void m5877forEachIndexedELGow60(byte[] bArr, wm6<? super Integer, ? super axg, u1h> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$forEachIndexed");
        t08.checkNotNullParameter(wm6Var, "action");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        int i = 0;
        int i2 = 0;
        while (i < iM960getSizeimpl) {
            wm6Var.invoke(Integer.valueOf(i2), axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)));
            i++;
            i2++;
        }
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: forEachIndexed-WyvcNBI, reason: not valid java name */
    private static final void m5878forEachIndexedWyvcNBI(int[] iArr, wm6<? super Integer, ? super qxg, u1h> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$forEachIndexed");
        t08.checkNotNullParameter(wm6Var, "action");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        int i = 0;
        int i2 = 0;
        while (i < iM6345getSizeimpl) {
            wm6Var.invoke(Integer.valueOf(i2), qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)));
            i++;
            i2++;
        }
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: forEachIndexed-s8dVfGU, reason: not valid java name */
    private static final void m5879forEachIndexeds8dVfGU(long[] jArr, wm6<? super Integer, ? super iyg, u1h> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$forEachIndexed");
        t08.checkNotNullParameter(wm6Var, "action");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        int i = 0;
        int i2 = 0;
        while (i < iM2516getSizeimpl) {
            wm6Var.invoke(Integer.valueOf(i2), iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)));
            i++;
            i2++;
        }
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: forEachIndexed-xzaTVY8, reason: not valid java name */
    private static final void m5880forEachIndexedxzaTVY8(short[] sArr, wm6<? super Integer, ? super czg, u1h> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$forEachIndexed");
        t08.checkNotNullParameter(wm6Var, "action");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        int i = 0;
        int i2 = 0;
        while (i < iM1507getSizeimpl) {
            wm6Var.invoke(Integer.valueOf(i2), czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)));
            i++;
            i2++;
        }
    }

    public static /* synthetic */ byte[] g(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bxg.m960getSizeimpl(bArr);
        }
        t08.checkNotNullParameter(bArr, "$this$copyInto");
        t08.checkNotNullParameter(bArr2, FirebaseAnalytics.d.z);
        q70.copyInto(bArr, bArr2, i, i2, i3);
        return bArr2;
    }

    @dza
    /* JADX INFO: renamed from: getIndices--ajY-9A, reason: not valid java name */
    public static final lu7 m5881getIndicesajY9A(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$indices");
        return a80.getIndices(iArr);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: getIndices--ajY-9A$annotations, reason: not valid java name */
    public static /* synthetic */ void m5882getIndicesajY9A$annotations(int[] iArr) {
    }

    @dza
    /* JADX INFO: renamed from: getIndices-GBYM_sE, reason: not valid java name */
    public static final lu7 m5883getIndicesGBYM_sE(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$indices");
        return a80.getIndices(bArr);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: getIndices-GBYM_sE$annotations, reason: not valid java name */
    public static /* synthetic */ void m5884getIndicesGBYM_sE$annotations(byte[] bArr) {
    }

    @dza
    /* JADX INFO: renamed from: getIndices-QwZRm1k, reason: not valid java name */
    public static final lu7 m5885getIndicesQwZRm1k(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$indices");
        return a80.getIndices(jArr);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: getIndices-QwZRm1k$annotations, reason: not valid java name */
    public static /* synthetic */ void m5886getIndicesQwZRm1k$annotations(long[] jArr) {
    }

    @dza
    /* JADX INFO: renamed from: getIndices-rL5Bavg, reason: not valid java name */
    public static final lu7 m5887getIndicesrL5Bavg(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$indices");
        return a80.getIndices(sArr);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: getIndices-rL5Bavg$annotations, reason: not valid java name */
    public static /* synthetic */ void m5888getIndicesrL5Bavg$annotations(short[] sArr) {
    }

    /* JADX INFO: renamed from: getLastIndex--ajY-9A, reason: not valid java name */
    public static final int m5889getLastIndexajY9A(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$lastIndex");
        return a80.getLastIndex(iArr);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: getLastIndex--ajY-9A$annotations, reason: not valid java name */
    public static /* synthetic */ void m5890getLastIndexajY9A$annotations(int[] iArr) {
    }

    /* JADX INFO: renamed from: getLastIndex-GBYM_sE, reason: not valid java name */
    public static final int m5891getLastIndexGBYM_sE(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$lastIndex");
        return a80.getLastIndex(bArr);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: getLastIndex-GBYM_sE$annotations, reason: not valid java name */
    public static /* synthetic */ void m5892getLastIndexGBYM_sE$annotations(byte[] bArr) {
    }

    /* JADX INFO: renamed from: getLastIndex-QwZRm1k, reason: not valid java name */
    public static final int m5893getLastIndexQwZRm1k(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$lastIndex");
        return a80.getLastIndex(jArr);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: getLastIndex-QwZRm1k$annotations, reason: not valid java name */
    public static /* synthetic */ void m5894getLastIndexQwZRm1k$annotations(long[] jArr) {
    }

    /* JADX INFO: renamed from: getLastIndex-rL5Bavg, reason: not valid java name */
    public static final int m5895getLastIndexrL5Bavg(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$lastIndex");
        return a80.getLastIndex(sArr);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: getLastIndex-rL5Bavg$annotations, reason: not valid java name */
    public static /* synthetic */ void m5896getLastIndexrL5Bavg$annotations(short[] sArr) {
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: getOrElse-CVVdw08, reason: not valid java name */
    private static final short m5897getOrElseCVVdw08(short[] sArr, int i, gm6<? super Integer, czg> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$getOrElse");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i < 0 || i >= dzg.m1507getSizeimpl(sArr)) ? gm6Var.invoke(Integer.valueOf(i)).m1204unboximpl() : dzg.m1506getMh2AYeg(sArr, i);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: getOrElse-QxvSvLU, reason: not valid java name */
    private static final int m5898getOrElseQxvSvLU(int[] iArr, int i, gm6<? super Integer, qxg> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$getOrElse");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i < 0 || i >= zxg.m6345getSizeimpl(iArr)) ? gm6Var.invoke(Integer.valueOf(i)).m4081unboximpl() : zxg.m6344getpVg5ArA(iArr, i);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: getOrElse-Xw8i6dc, reason: not valid java name */
    private static final long m5899getOrElseXw8i6dc(long[] jArr, int i, gm6<? super Integer, iyg> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$getOrElse");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i < 0 || i >= jyg.m2516getSizeimpl(jArr)) ? gm6Var.invoke(Integer.valueOf(i)).m2399unboximpl() : jyg.m2515getsVKNKU(jArr, i);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: getOrElse-cO-VybQ, reason: not valid java name */
    private static final byte m5900getOrElsecOVybQ(byte[] bArr, int i, gm6<? super Integer, axg> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$getOrElse");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i < 0 || i >= bxg.m960getSizeimpl(bArr)) ? gm6Var.invoke(Integer.valueOf(i)).m852unboximpl() : bxg.m959getw2LRezQ(bArr, i);
    }

    @s65
    @nxe(version = "1.3")
    @k1b
    /* JADX INFO: renamed from: getOrNull-PpDY95g, reason: not valid java name */
    public static final axg m5901getOrNullPpDY95g(@dza byte[] bArr, int i) {
        t08.checkNotNullParameter(bArr, "$this$getOrNull");
        if (i < 0 || i >= bxg.m960getSizeimpl(bArr)) {
            return null;
        }
        return axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i));
    }

    @s65
    @nxe(version = "1.3")
    @k1b
    /* JADX INFO: renamed from: getOrNull-nggk6HY, reason: not valid java name */
    public static final czg m5902getOrNullnggk6HY(@dza short[] sArr, int i) {
        t08.checkNotNullParameter(sArr, "$this$getOrNull");
        if (i < 0 || i >= dzg.m1507getSizeimpl(sArr)) {
            return null;
        }
        return czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i));
    }

    @s65
    @nxe(version = "1.3")
    @k1b
    /* JADX INFO: renamed from: getOrNull-qFRl0hI, reason: not valid java name */
    public static final qxg m5903getOrNullqFRl0hI(@dza int[] iArr, int i) {
        t08.checkNotNullParameter(iArr, "$this$getOrNull");
        if (i < 0 || i >= zxg.m6345getSizeimpl(iArr)) {
            return null;
        }
        return qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i));
    }

    @s65
    @nxe(version = "1.3")
    @k1b
    /* JADX INFO: renamed from: getOrNull-r7IrZao, reason: not valid java name */
    public static final iyg m5904getOrNullr7IrZao(@dza long[] jArr, int i) {
        t08.checkNotNullParameter(jArr, "$this$getOrNull");
        if (i < 0 || i >= jyg.m2516getSizeimpl(jArr)) {
            return null;
        }
        return iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: groupBy--_j2Y-Q, reason: not valid java name */
    private static final <K, V> Map<K, List<V>> m5905groupBy_j2YQ(long[] jArr, gm6<? super iyg, ? extends K> gm6Var, gm6<? super iyg, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(jArr, "$this$groupBy");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            K kInvoke = gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(gm6Var2.invoke(iyg.m2341boximpl(jM2515getsVKNKU)));
        }
        return linkedHashMap;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: groupBy-3bBvP4M, reason: not valid java name */
    private static final <K, V> Map<K, List<V>> m5906groupBy3bBvP4M(short[] sArr, gm6<? super czg, ? extends K> gm6Var, gm6<? super czg, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(sArr, "$this$groupBy");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            K kInvoke = gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(gm6Var2.invoke(czg.m1148boximpl(sM1506getMh2AYeg)));
        }
        return linkedHashMap;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: groupBy-JOV_ifY, reason: not valid java name */
    private static final <K> Map<K, List<axg>> m5907groupByJOV_ifY(byte[] bArr, gm6<? super axg, ? extends K> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$groupBy");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            K kInvoke = gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(axg.m796boximpl(bM959getw2LRezQ));
        }
        return linkedHashMap;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: groupBy-L4rlFek, reason: not valid java name */
    private static final <K, V> Map<K, List<V>> m5908groupByL4rlFek(int[] iArr, gm6<? super qxg, ? extends K> gm6Var, gm6<? super qxg, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(iArr, "$this$groupBy");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            K kInvoke = gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(gm6Var2.invoke(qxg.m4023boximpl(iM6344getpVg5ArA)));
        }
        return linkedHashMap;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: groupBy-MShoTSo, reason: not valid java name */
    private static final <K> Map<K, List<iyg>> m5909groupByMShoTSo(long[] jArr, gm6<? super iyg, ? extends K> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$groupBy");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            K kInvoke = gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(iyg.m2341boximpl(jM2515getsVKNKU));
        }
        return linkedHashMap;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: groupBy-bBsjw1Y, reason: not valid java name */
    private static final <K, V> Map<K, List<V>> m5910groupBybBsjw1Y(byte[] bArr, gm6<? super axg, ? extends K> gm6Var, gm6<? super axg, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(bArr, "$this$groupBy");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            K kInvoke = gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(gm6Var2.invoke(axg.m796boximpl(bM959getw2LRezQ)));
        }
        return linkedHashMap;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: groupBy-jgv0xPQ, reason: not valid java name */
    private static final <K> Map<K, List<qxg>> m5911groupByjgv0xPQ(int[] iArr, gm6<? super qxg, ? extends K> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$groupBy");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            K kInvoke = gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(qxg.m4023boximpl(iM6344getpVg5ArA));
        }
        return linkedHashMap;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: groupBy-xTcfx_M, reason: not valid java name */
    private static final <K> Map<K, List<czg>> m5912groupByxTcfx_M(short[] sArr, gm6<? super czg, ? extends K> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$groupBy");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            K kInvoke = gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(czg.m1148boximpl(sM1506getMh2AYeg));
        }
        return linkedHashMap;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: groupByTo-4D70W2E, reason: not valid java name */
    private static final <K, M extends Map<? super K, List<qxg>>> M m5913groupByTo4D70W2E(int[] iArr, M m, gm6<? super qxg, ? extends K> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$groupByTo");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            K kInvoke = gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA));
            Object arrayList = m.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(qxg.m4023boximpl(iM6344getpVg5ArA));
        }
        return m;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: groupByTo-H21X9dk, reason: not valid java name */
    private static final <K, M extends Map<? super K, List<axg>>> M m5914groupByToH21X9dk(byte[] bArr, M m, gm6<? super axg, ? extends K> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$groupByTo");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            K kInvoke = gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ));
            Object arrayList = m.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(axg.m796boximpl(bM959getw2LRezQ));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: groupByTo-JM6gNCM, reason: not valid java name */
    private static final <K, V, M extends Map<? super K, List<V>>> M m5915groupByToJM6gNCM(int[] iArr, M m, gm6<? super qxg, ? extends K> gm6Var, gm6<? super qxg, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(iArr, "$this$groupByTo");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            K kInvoke = gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA));
            Object arrayList = m.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(gm6Var2.invoke(qxg.m4023boximpl(iM6344getpVg5ArA)));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: groupByTo-QxgOkWg, reason: not valid java name */
    private static final <K, V, M extends Map<? super K, List<V>>> M m5916groupByToQxgOkWg(long[] jArr, M m, gm6<? super iyg, ? extends K> gm6Var, gm6<? super iyg, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(jArr, "$this$groupByTo");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            K kInvoke = gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU));
            Object arrayList = m.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(gm6Var2.invoke(iyg.m2341boximpl(jM2515getsVKNKU)));
        }
        return m;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: groupByTo-X6OPwNk, reason: not valid java name */
    private static final <K, M extends Map<? super K, List<iyg>>> M m5917groupByToX6OPwNk(long[] jArr, M m, gm6<? super iyg, ? extends K> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$groupByTo");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            K kInvoke = gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU));
            Object arrayList = m.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(iyg.m2341boximpl(jM2515getsVKNKU));
        }
        return m;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: groupByTo-ciTST-8, reason: not valid java name */
    private static final <K, M extends Map<? super K, List<czg>>> M m5918groupByTociTST8(short[] sArr, M m, gm6<? super czg, ? extends K> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$groupByTo");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            K kInvoke = gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg));
            Object arrayList = m.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(czg.m1148boximpl(sM1506getMh2AYeg));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: groupByTo-q8RuPII, reason: not valid java name */
    private static final <K, V, M extends Map<? super K, List<V>>> M m5919groupByToq8RuPII(short[] sArr, M m, gm6<? super czg, ? extends K> gm6Var, gm6<? super czg, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(sArr, "$this$groupByTo");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            K kInvoke = gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg));
            Object arrayList = m.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(gm6Var2.invoke(czg.m1148boximpl(sM1506getMh2AYeg)));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: groupByTo-qOZmbk8, reason: not valid java name */
    private static final <K, V, M extends Map<? super K, List<V>>> M m5920groupByToqOZmbk8(byte[] bArr, M m, gm6<? super axg, ? extends K> gm6Var, gm6<? super axg, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(bArr, "$this$groupByTo");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            K kInvoke = gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ));
            Object arrayList = m.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(gm6Var2.invoke(axg.m796boximpl(bM959getw2LRezQ)));
        }
        return m;
    }

    public static /* synthetic */ int[] h(int[] iArr, int[] iArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = zxg.m6345getSizeimpl(iArr);
        }
        t08.checkNotNullParameter(iArr, "$this$copyInto");
        t08.checkNotNullParameter(iArr2, FirebaseAnalytics.d.z);
        q70.copyInto(iArr, iArr2, i, i2, i3);
        return iArr2;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: indexOf-3uqUaXg, reason: not valid java name */
    private static final int m5921indexOf3uqUaXg(long[] jArr, long j) {
        t08.checkNotNullParameter(jArr, "$this$indexOf");
        return a80.indexOf(jArr, j);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: indexOf-XzdR7RA, reason: not valid java name */
    private static final int m5922indexOfXzdR7RA(short[] sArr, short s) {
        t08.checkNotNullParameter(sArr, "$this$indexOf");
        return a80.indexOf(sArr, s);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: indexOf-gMuBH34, reason: not valid java name */
    private static final int m5923indexOfgMuBH34(byte[] bArr, byte b) {
        t08.checkNotNullParameter(bArr, "$this$indexOf");
        return a80.indexOf(bArr, b);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: indexOf-uWY9BYg, reason: not valid java name */
    private static final int m5924indexOfuWY9BYg(int[] iArr, int i) {
        t08.checkNotNullParameter(iArr, "$this$indexOf");
        return a80.indexOf(iArr, i);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: indexOfFirst-JOV_ifY, reason: not valid java name */
    private static final int m5925indexOfFirstJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$indexOfFirst");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            if (gm6Var.invoke(axg.m796boximpl(axg.m802constructorimpl(bArr[i]))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: indexOfFirst-MShoTSo, reason: not valid java name */
    private static final int m5926indexOfFirstMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$indexOfFirst");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            if (gm6Var.invoke(iyg.m2341boximpl(iyg.m2347constructorimpl(jArr[i]))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: indexOfFirst-jgv0xPQ, reason: not valid java name */
    private static final int m5927indexOfFirstjgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$indexOfFirst");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            if (gm6Var.invoke(qxg.m4023boximpl(qxg.m4029constructorimpl(iArr[i]))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: indexOfFirst-xTcfx_M, reason: not valid java name */
    private static final int m5928indexOfFirstxTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$indexOfFirst");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            if (gm6Var.invoke(czg.m1148boximpl(czg.m1154constructorimpl(sArr[i]))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: indexOfLast-JOV_ifY, reason: not valid java name */
    private static final int m5929indexOfLastJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$indexOfLast");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = bArr.length - 1;
        if (length < 0) {
            return -1;
        }
        while (true) {
            int i = length - 1;
            if (gm6Var.invoke(axg.m796boximpl(axg.m802constructorimpl(bArr[length]))).booleanValue()) {
                return length;
            }
            if (i < 0) {
                return -1;
            }
            length = i;
        }
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: indexOfLast-MShoTSo, reason: not valid java name */
    private static final int m5930indexOfLastMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$indexOfLast");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = jArr.length - 1;
        if (length < 0) {
            return -1;
        }
        while (true) {
            int i = length - 1;
            if (gm6Var.invoke(iyg.m2341boximpl(iyg.m2347constructorimpl(jArr[length]))).booleanValue()) {
                return length;
            }
            if (i < 0) {
                return -1;
            }
            length = i;
        }
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: indexOfLast-jgv0xPQ, reason: not valid java name */
    private static final int m5931indexOfLastjgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$indexOfLast");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = iArr.length - 1;
        if (length < 0) {
            return -1;
        }
        while (true) {
            int i = length - 1;
            if (gm6Var.invoke(qxg.m4023boximpl(qxg.m4029constructorimpl(iArr[length]))).booleanValue()) {
                return length;
            }
            if (i < 0) {
                return -1;
            }
            length = i;
        }
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: indexOfLast-xTcfx_M, reason: not valid java name */
    private static final int m5932indexOfLastxTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$indexOfLast");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = sArr.length - 1;
        if (length < 0) {
            return -1;
        }
        while (true) {
            int i = length - 1;
            if (gm6Var.invoke(czg.m1148boximpl(czg.m1154constructorimpl(sArr[length]))).booleanValue()) {
                return length;
            }
            if (i < 0) {
                return -1;
            }
            length = i;
        }
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: last--ajY-9A, reason: not valid java name */
    private static final int m5933lastajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$last");
        return qxg.m4029constructorimpl(a80.last(iArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: last-GBYM_sE, reason: not valid java name */
    private static final byte m5934lastGBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$last");
        return axg.m802constructorimpl(a80.last(bArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: last-JOV_ifY, reason: not valid java name */
    private static final byte m5935lastJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$last");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr) - 1;
        if (iM960getSizeimpl >= 0) {
            while (true) {
                int i = iM960getSizeimpl - 1;
                byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, iM960getSizeimpl);
                if (gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ)).booleanValue()) {
                    return bM959getw2LRezQ;
                }
                if (i >= 0) {
                    iM960getSizeimpl = i;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: last-MShoTSo, reason: not valid java name */
    private static final long m5936lastMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$last");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr) - 1;
        if (iM2516getSizeimpl >= 0) {
            while (true) {
                int i = iM2516getSizeimpl - 1;
                long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, iM2516getSizeimpl);
                if (gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU)).booleanValue()) {
                    return jM2515getsVKNKU;
                }
                if (i >= 0) {
                    iM2516getSizeimpl = i;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: last-QwZRm1k, reason: not valid java name */
    private static final long m5937lastQwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$last");
        return iyg.m2347constructorimpl(a80.last(jArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: last-jgv0xPQ, reason: not valid java name */
    private static final int m5938lastjgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$last");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr) - 1;
        if (iM6345getSizeimpl >= 0) {
            while (true) {
                int i = iM6345getSizeimpl - 1;
                int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, iM6345getSizeimpl);
                if (gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA)).booleanValue()) {
                    return iM6344getpVg5ArA;
                }
                if (i >= 0) {
                    iM6345getSizeimpl = i;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: last-rL5Bavg, reason: not valid java name */
    private static final short m5939lastrL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$last");
        return czg.m1154constructorimpl(a80.last(sArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: last-xTcfx_M, reason: not valid java name */
    private static final short m5940lastxTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$last");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr) - 1;
        if (iM1507getSizeimpl >= 0) {
            while (true) {
                int i = iM1507getSizeimpl - 1;
                short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, iM1507getSizeimpl);
                if (gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg)).booleanValue()) {
                    return sM1506getMh2AYeg;
                }
                if (i >= 0) {
                    iM1507getSizeimpl = i;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: lastIndexOf-3uqUaXg, reason: not valid java name */
    private static final int m5941lastIndexOf3uqUaXg(long[] jArr, long j) {
        t08.checkNotNullParameter(jArr, "$this$lastIndexOf");
        return a80.lastIndexOf(jArr, j);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: lastIndexOf-XzdR7RA, reason: not valid java name */
    private static final int m5942lastIndexOfXzdR7RA(short[] sArr, short s) {
        t08.checkNotNullParameter(sArr, "$this$lastIndexOf");
        return a80.lastIndexOf(sArr, s);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: lastIndexOf-gMuBH34, reason: not valid java name */
    private static final int m5943lastIndexOfgMuBH34(byte[] bArr, byte b) {
        t08.checkNotNullParameter(bArr, "$this$lastIndexOf");
        return a80.lastIndexOf(bArr, b);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: lastIndexOf-uWY9BYg, reason: not valid java name */
    private static final int m5944lastIndexOfuWY9BYg(int[] iArr, int i) {
        t08.checkNotNullParameter(iArr, "$this$lastIndexOf");
        return a80.lastIndexOf(iArr, i);
    }

    @s65
    @nxe(version = "1.3")
    @k1b
    /* JADX INFO: renamed from: lastOrNull--ajY-9A, reason: not valid java name */
    public static final qxg m5945lastOrNullajY9A(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$lastOrNull");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        return qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, zxg.m6345getSizeimpl(iArr) - 1));
    }

    @s65
    @nxe(version = "1.3")
    @k1b
    /* JADX INFO: renamed from: lastOrNull-GBYM_sE, reason: not valid java name */
    public static final axg m5946lastOrNullGBYM_sE(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$lastOrNull");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        return axg.m796boximpl(bxg.m959getw2LRezQ(bArr, bxg.m960getSizeimpl(bArr) - 1));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: lastOrNull-JOV_ifY, reason: not valid java name */
    private static final axg m5947lastOrNullJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$lastOrNull");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr) - 1;
        if (iM960getSizeimpl < 0) {
            return null;
        }
        while (true) {
            int i = iM960getSizeimpl - 1;
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, iM960getSizeimpl);
            if (gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ)).booleanValue()) {
                return axg.m796boximpl(bM959getw2LRezQ);
            }
            if (i < 0) {
                return null;
            }
            iM960getSizeimpl = i;
        }
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: lastOrNull-MShoTSo, reason: not valid java name */
    private static final iyg m5948lastOrNullMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$lastOrNull");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr) - 1;
        if (iM2516getSizeimpl < 0) {
            return null;
        }
        while (true) {
            int i = iM2516getSizeimpl - 1;
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, iM2516getSizeimpl);
            if (gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU)).booleanValue()) {
                return iyg.m2341boximpl(jM2515getsVKNKU);
            }
            if (i < 0) {
                return null;
            }
            iM2516getSizeimpl = i;
        }
    }

    @s65
    @nxe(version = "1.3")
    @k1b
    /* JADX INFO: renamed from: lastOrNull-QwZRm1k, reason: not valid java name */
    public static final iyg m5949lastOrNullQwZRm1k(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$lastOrNull");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        return iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, jyg.m2516getSizeimpl(jArr) - 1));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: lastOrNull-jgv0xPQ, reason: not valid java name */
    private static final qxg m5950lastOrNulljgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$lastOrNull");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr) - 1;
        if (iM6345getSizeimpl < 0) {
            return null;
        }
        while (true) {
            int i = iM6345getSizeimpl - 1;
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, iM6345getSizeimpl);
            if (gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA)).booleanValue()) {
                return qxg.m4023boximpl(iM6344getpVg5ArA);
            }
            if (i < 0) {
                return null;
            }
            iM6345getSizeimpl = i;
        }
    }

    @s65
    @nxe(version = "1.3")
    @k1b
    /* JADX INFO: renamed from: lastOrNull-rL5Bavg, reason: not valid java name */
    public static final czg m5951lastOrNullrL5Bavg(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$lastOrNull");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        return czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, dzg.m1507getSizeimpl(sArr) - 1));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: lastOrNull-xTcfx_M, reason: not valid java name */
    private static final czg m5952lastOrNullxTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$lastOrNull");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr) - 1;
        if (iM1507getSizeimpl < 0) {
            return null;
        }
        while (true) {
            int i = iM1507getSizeimpl - 1;
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, iM1507getSizeimpl);
            if (gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg)).booleanValue()) {
                return czg.m1148boximpl(sM1506getMh2AYeg);
            }
            if (i < 0) {
                return null;
            }
            iM1507getSizeimpl = i;
        }
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: map-JOV_ifY, reason: not valid java name */
    private static final <R> List<R> m5953mapJOV_ifY(byte[] bArr, gm6<? super axg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$map");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList(bxg.m960getSizeimpl(bArr));
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            arrayList.add(gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: map-MShoTSo, reason: not valid java name */
    private static final <R> List<R> m5954mapMShoTSo(long[] jArr, gm6<? super iyg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$map");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList(jyg.m2516getSizeimpl(jArr));
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            arrayList.add(gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: map-jgv0xPQ, reason: not valid java name */
    private static final <R> List<R> m5955mapjgv0xPQ(int[] iArr, gm6<? super qxg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$map");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList(zxg.m6345getSizeimpl(iArr));
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            arrayList.add(gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: map-xTcfx_M, reason: not valid java name */
    private static final <R> List<R> m5956mapxTcfx_M(short[] sArr, gm6<? super czg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$map");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList(dzg.m1507getSizeimpl(sArr));
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            arrayList.add(gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: mapIndexed-ELGow60, reason: not valid java name */
    private static final <R> List<R> m5957mapIndexedELGow60(byte[] bArr, wm6<? super Integer, ? super axg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$mapIndexed");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList(bxg.m960getSizeimpl(bArr));
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        int i = 0;
        int i2 = 0;
        while (i < iM960getSizeimpl) {
            arrayList.add(wm6Var.invoke(Integer.valueOf(i2), axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: mapIndexed-WyvcNBI, reason: not valid java name */
    private static final <R> List<R> m5958mapIndexedWyvcNBI(int[] iArr, wm6<? super Integer, ? super qxg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$mapIndexed");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList(zxg.m6345getSizeimpl(iArr));
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        int i = 0;
        int i2 = 0;
        while (i < iM6345getSizeimpl) {
            arrayList.add(wm6Var.invoke(Integer.valueOf(i2), qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: mapIndexed-s8dVfGU, reason: not valid java name */
    private static final <R> List<R> m5959mapIndexeds8dVfGU(long[] jArr, wm6<? super Integer, ? super iyg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$mapIndexed");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList(jyg.m2516getSizeimpl(jArr));
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        int i = 0;
        int i2 = 0;
        while (i < iM2516getSizeimpl) {
            arrayList.add(wm6Var.invoke(Integer.valueOf(i2), iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: mapIndexed-xzaTVY8, reason: not valid java name */
    private static final <R> List<R> m5960mapIndexedxzaTVY8(short[] sArr, wm6<? super Integer, ? super czg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$mapIndexed");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList(dzg.m1507getSizeimpl(sArr));
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        int i = 0;
        int i2 = 0;
        while (i < iM1507getSizeimpl) {
            arrayList.add(wm6Var.invoke(Integer.valueOf(i2), czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: mapIndexedTo--6EtJGI, reason: not valid java name */
    private static final <R, C extends Collection<? super R>> C m5961mapIndexedTo6EtJGI(int[] iArr, C c, wm6<? super Integer, ? super qxg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$mapIndexedTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        int i = 0;
        int i2 = 0;
        while (i < iM6345getSizeimpl) {
            c.add(wm6Var.invoke(Integer.valueOf(i2), qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))));
            i++;
            i2++;
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: mapIndexedTo-QqktQ3k, reason: not valid java name */
    private static final <R, C extends Collection<? super R>> C m5962mapIndexedToQqktQ3k(short[] sArr, C c, wm6<? super Integer, ? super czg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$mapIndexedTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        int i = 0;
        int i2 = 0;
        while (i < iM1507getSizeimpl) {
            c.add(wm6Var.invoke(Integer.valueOf(i2), czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))));
            i++;
            i2++;
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: mapIndexedTo-eNpIKz8, reason: not valid java name */
    private static final <R, C extends Collection<? super R>> C m5963mapIndexedToeNpIKz8(byte[] bArr, C c, wm6<? super Integer, ? super axg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$mapIndexedTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        int i = 0;
        int i2 = 0;
        while (i < iM960getSizeimpl) {
            c.add(wm6Var.invoke(Integer.valueOf(i2), axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))));
            i++;
            i2++;
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: mapIndexedTo-pe2Q0Dw, reason: not valid java name */
    private static final <R, C extends Collection<? super R>> C m5964mapIndexedTope2Q0Dw(long[] jArr, C c, wm6<? super Integer, ? super iyg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$mapIndexedTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        int i = 0;
        int i2 = 0;
        while (i < iM2516getSizeimpl) {
            c.add(wm6Var.invoke(Integer.valueOf(i2), iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))));
            i++;
            i2++;
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: mapTo-HqK1JgA, reason: not valid java name */
    private static final <R, C extends Collection<? super R>> C m5965mapToHqK1JgA(long[] jArr, C c, gm6<? super iyg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$mapTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            c.add(gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))));
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: mapTo-oEOeDjA, reason: not valid java name */
    private static final <R, C extends Collection<? super R>> C m5966mapTooEOeDjA(short[] sArr, C c, gm6<? super czg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$mapTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            c.add(gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))));
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: mapTo-wU5IKMo, reason: not valid java name */
    private static final <R, C extends Collection<? super R>> C m5967mapTowU5IKMo(int[] iArr, C c, gm6<? super qxg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$mapTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            c.add(gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))));
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: mapTo-wzUQCXU, reason: not valid java name */
    private static final <R, C extends Collection<? super R>> C m5968mapTowzUQCXU(byte[] bArr, C c, gm6<? super axg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$mapTo");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            c.add(gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))));
        }
        return c;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxByOrNull-JOV_ifY, reason: not valid java name */
    private static final <R extends Comparable<? super R>> axg m5969maxByOrNullJOV_ifY(byte[] bArr, gm6<? super axg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$maxByOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
        int lastIndex = a80.getLastIndex(bArr);
        if (lastIndex == 0) {
            return axg.m796boximpl(bM959getw2LRezQ);
        }
        R rInvoke = gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte bM959getw2LRezQ2 = bxg.m959getw2LRezQ(bArr, i);
                R rInvoke2 = gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    bM959getw2LRezQ = bM959getw2LRezQ2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return axg.m796boximpl(bM959getw2LRezQ);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxByOrNull-MShoTSo, reason: not valid java name */
    private static final <R extends Comparable<? super R>> iyg m5970maxByOrNullMShoTSo(long[] jArr, gm6<? super iyg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$maxByOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
        int lastIndex = a80.getLastIndex(jArr);
        if (lastIndex == 0) {
            return iyg.m2341boximpl(jM2515getsVKNKU);
        }
        R rInvoke = gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long jM2515getsVKNKU2 = jyg.m2515getsVKNKU(jArr, i);
                R rInvoke2 = gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    jM2515getsVKNKU = jM2515getsVKNKU2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return iyg.m2341boximpl(jM2515getsVKNKU);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxByOrNull-jgv0xPQ, reason: not valid java name */
    private static final <R extends Comparable<? super R>> qxg m5971maxByOrNulljgv0xPQ(int[] iArr, gm6<? super qxg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$maxByOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        int lastIndex = a80.getLastIndex(iArr);
        if (lastIndex == 0) {
            return qxg.m4023boximpl(iM6344getpVg5ArA);
        }
        R rInvoke = gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM6344getpVg5ArA2 = zxg.m6344getpVg5ArA(iArr, i);
                R rInvoke2 = gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    iM6344getpVg5ArA = iM6344getpVg5ArA2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return qxg.m4023boximpl(iM6344getpVg5ArA);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxByOrNull-xTcfx_M, reason: not valid java name */
    private static final <R extends Comparable<? super R>> czg m5972maxByOrNullxTcfx_M(short[] sArr, gm6<? super czg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$maxByOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
        int lastIndex = a80.getLastIndex(sArr);
        if (lastIndex == 0) {
            return czg.m1148boximpl(sM1506getMh2AYeg);
        }
        R rInvoke = gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short sM1506getMh2AYeg2 = dzg.m1506getMh2AYeg(sArr, i);
                R rInvoke2 = gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    sM1506getMh2AYeg = sM1506getMh2AYeg2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return czg.m1148boximpl(sM1506getMh2AYeg);
    }

    @s65
    @bq7
    @fb8(name = "maxByOrThrow-U")
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: maxByOrThrow-U, reason: not valid java name */
    private static final <R extends Comparable<? super R>> int m5974maxByOrThrowU(int[] iArr, gm6<? super qxg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$maxBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zxg.m6347isEmptyimpl(iArr)) {
            throw new NoSuchElementException();
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        int lastIndex = a80.getLastIndex(iArr);
        if (lastIndex == 0) {
            return iM6344getpVg5ArA;
        }
        R rInvoke = gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM6344getpVg5ArA2 = zxg.m6344getpVg5ArA(iArr, i);
                R rInvoke2 = gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    iM6344getpVg5ArA = iM6344getpVg5ArA2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return iM6344getpVg5ArA;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf-JOV_ifY, reason: not valid java name */
    private static final double m5977maxOfJOV_ifY(byte[] bArr, gm6<? super axg, Double> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$maxOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bxg.m962isEmptyimpl(bArr)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0))).doubleValue();
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return dDoubleValue;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf-MShoTSo, reason: not valid java name */
    private static final double m5980maxOfMShoTSo(long[] jArr, gm6<? super iyg, Double> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$maxOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jyg.m2518isEmptyimpl(jArr)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0))).doubleValue();
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return dDoubleValue;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf-jgv0xPQ, reason: not valid java name */
    private static final double m5983maxOfjgv0xPQ(int[] iArr, gm6<? super qxg, Double> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$maxOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zxg.m6347isEmptyimpl(iArr)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0))).doubleValue();
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return dDoubleValue;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf-xTcfx_M, reason: not valid java name */
    private static final double m5986maxOfxTcfx_M(short[] sArr, gm6<? super czg, Double> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$maxOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dzg.m1509isEmptyimpl(sArr)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0))).doubleValue();
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return dDoubleValue;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull-JOV_ifY, reason: not valid java name */
    private static final Double m5990maxOfOrNullJOV_ifY(byte[] bArr, gm6<? super axg, Double> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$maxOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0))).doubleValue();
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull-MShoTSo, reason: not valid java name */
    private static final Double m5993maxOfOrNullMShoTSo(long[] jArr, gm6<? super iyg, Double> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$maxOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0))).doubleValue();
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull-jgv0xPQ, reason: not valid java name */
    private static final Double m5996maxOfOrNulljgv0xPQ(int[] iArr, gm6<? super qxg, Double> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$maxOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0))).doubleValue();
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull-xTcfx_M, reason: not valid java name */
    private static final Double m5999maxOfOrNullxTcfx_M(short[] sArr, gm6<? super czg, Double> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$maxOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0))).doubleValue();
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfWith-5NtCtWE, reason: not valid java name */
    private static final <R> R m6001maxOfWith5NtCtWE(long[] jArr, Comparator<? super R> comparator, gm6<? super iyg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$maxOfWith");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jyg.m2518isEmptyimpl(jArr)) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0)));
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)));
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfWith-LTi4i_s, reason: not valid java name */
    private static final <R> R m6002maxOfWithLTi4i_s(byte[] bArr, Comparator<? super R> comparator, gm6<? super axg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$maxOfWith");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bxg.m962isEmptyimpl(bArr)) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0)));
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)));
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfWith-l8EHGbQ, reason: not valid java name */
    private static final <R> R m6003maxOfWithl8EHGbQ(short[] sArr, Comparator<? super R> comparator, gm6<? super czg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$maxOfWith");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dzg.m1509isEmptyimpl(sArr)) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0)));
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)));
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfWith-myNOsp4, reason: not valid java name */
    private static final <R> R m6004maxOfWithmyNOsp4(int[] iArr, Comparator<? super R> comparator, gm6<? super qxg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$maxOfWith");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zxg.m6347isEmptyimpl(iArr)) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0)));
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)));
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfWithOrNull-5NtCtWE, reason: not valid java name */
    private static final <R> R m6005maxOfWithOrNull5NtCtWE(long[] jArr, Comparator<? super R> comparator, gm6<? super iyg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$maxOfWithOrNull");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        R rInvoke = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0)));
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)));
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfWithOrNull-LTi4i_s, reason: not valid java name */
    private static final <R> R m6006maxOfWithOrNullLTi4i_s(byte[] bArr, Comparator<? super R> comparator, gm6<? super axg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$maxOfWithOrNull");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        R rInvoke = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0)));
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)));
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfWithOrNull-l8EHGbQ, reason: not valid java name */
    private static final <R> R m6007maxOfWithOrNulll8EHGbQ(short[] sArr, Comparator<? super R> comparator, gm6<? super czg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$maxOfWithOrNull");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        R rInvoke = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0)));
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)));
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfWithOrNull-myNOsp4, reason: not valid java name */
    private static final <R> R m6008maxOfWithOrNullmyNOsp4(int[] iArr, Comparator<? super R> comparator, gm6<? super qxg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$maxOfWithOrNull");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        R rInvoke = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0)));
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)));
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: maxOrNull--ajY-9A, reason: not valid java name */
    public static final qxg m6009maxOrNullajY9A(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$maxOrNull");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM6344getpVg5ArA2 = zxg.m6344getpVg5ArA(iArr, i);
                if (Integer.compareUnsigned(iM6344getpVg5ArA, iM6344getpVg5ArA2) < 0) {
                    iM6344getpVg5ArA = iM6344getpVg5ArA2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return qxg.m4023boximpl(iM6344getpVg5ArA);
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: maxOrNull-GBYM_sE, reason: not valid java name */
    public static final axg m6010maxOrNullGBYM_sE(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$maxOrNull");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte bM959getw2LRezQ2 = bxg.m959getw2LRezQ(bArr, i);
                if (t08.compare(bM959getw2LRezQ & 255, bM959getw2LRezQ2 & 255) < 0) {
                    bM959getw2LRezQ = bM959getw2LRezQ2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return axg.m796boximpl(bM959getw2LRezQ);
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: maxOrNull-QwZRm1k, reason: not valid java name */
    public static final iyg m6011maxOrNullQwZRm1k(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$maxOrNull");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long jM2515getsVKNKU2 = jyg.m2515getsVKNKU(jArr, i);
                if (Long.compareUnsigned(jM2515getsVKNKU, jM2515getsVKNKU2) < 0) {
                    jM2515getsVKNKU = jM2515getsVKNKU2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return iyg.m2341boximpl(jM2515getsVKNKU);
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: maxOrNull-rL5Bavg, reason: not valid java name */
    public static final czg m6012maxOrNullrL5Bavg(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$maxOrNull");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short sM1506getMh2AYeg2 = dzg.m1506getMh2AYeg(sArr, i);
                if (t08.compare(sM1506getMh2AYeg & czg.d, 65535 & sM1506getMh2AYeg2) < 0) {
                    sM1506getMh2AYeg = sM1506getMh2AYeg2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return czg.m1148boximpl(sM1506getMh2AYeg);
    }

    @fb8(name = "maxOrThrow-U")
    @s65
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: maxOrThrow-U, reason: not valid java name */
    public static final int m6014maxOrThrowU(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$max");
        if (zxg.m6347isEmptyimpl(iArr)) {
            throw new NoSuchElementException();
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM6344getpVg5ArA2 = zxg.m6344getpVg5ArA(iArr, i);
                if (Integer.compareUnsigned(iM6344getpVg5ArA, iM6344getpVg5ArA2) < 0) {
                    iM6344getpVg5ArA = iM6344getpVg5ArA2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return iM6344getpVg5ArA;
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: maxWithOrNull-XMRcp5o, reason: not valid java name */
    public static final axg m6017maxWithOrNullXMRcp5o(@dza byte[] bArr, @dza Comparator<? super axg> comparator) {
        t08.checkNotNullParameter(bArr, "$this$maxWithOrNull");
        t08.checkNotNullParameter(comparator, "comparator");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte bM959getw2LRezQ2 = bxg.m959getw2LRezQ(bArr, i);
                if (comparator.compare(axg.m796boximpl(bM959getw2LRezQ), axg.m796boximpl(bM959getw2LRezQ2)) < 0) {
                    bM959getw2LRezQ = bM959getw2LRezQ2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return axg.m796boximpl(bM959getw2LRezQ);
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: maxWithOrNull-YmdZ_VM, reason: not valid java name */
    public static final qxg m6018maxWithOrNullYmdZ_VM(@dza int[] iArr, @dza Comparator<? super qxg> comparator) {
        t08.checkNotNullParameter(iArr, "$this$maxWithOrNull");
        t08.checkNotNullParameter(comparator, "comparator");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM6344getpVg5ArA2 = zxg.m6344getpVg5ArA(iArr, i);
                if (comparator.compare(qxg.m4023boximpl(iM6344getpVg5ArA), qxg.m4023boximpl(iM6344getpVg5ArA2)) < 0) {
                    iM6344getpVg5ArA = iM6344getpVg5ArA2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return qxg.m4023boximpl(iM6344getpVg5ArA);
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: maxWithOrNull-eOHTfZs, reason: not valid java name */
    public static final czg m6019maxWithOrNulleOHTfZs(@dza short[] sArr, @dza Comparator<? super czg> comparator) {
        t08.checkNotNullParameter(sArr, "$this$maxWithOrNull");
        t08.checkNotNullParameter(comparator, "comparator");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short sM1506getMh2AYeg2 = dzg.m1506getMh2AYeg(sArr, i);
                if (comparator.compare(czg.m1148boximpl(sM1506getMh2AYeg), czg.m1148boximpl(sM1506getMh2AYeg2)) < 0) {
                    sM1506getMh2AYeg = sM1506getMh2AYeg2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return czg.m1148boximpl(sM1506getMh2AYeg);
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: maxWithOrNull-zrEWJaI, reason: not valid java name */
    public static final iyg m6020maxWithOrNullzrEWJaI(@dza long[] jArr, @dza Comparator<? super iyg> comparator) {
        t08.checkNotNullParameter(jArr, "$this$maxWithOrNull");
        t08.checkNotNullParameter(comparator, "comparator");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long jM2515getsVKNKU2 = jyg.m2515getsVKNKU(jArr, i);
                if (comparator.compare(iyg.m2341boximpl(jM2515getsVKNKU), iyg.m2341boximpl(jM2515getsVKNKU2)) < 0) {
                    jM2515getsVKNKU = jM2515getsVKNKU2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return iyg.m2341boximpl(jM2515getsVKNKU);
    }

    @fb8(name = "maxWithOrThrow-U")
    @s65
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: maxWithOrThrow-U, reason: not valid java name */
    public static final int m6022maxWithOrThrowU(@dza int[] iArr, @dza Comparator<? super qxg> comparator) {
        t08.checkNotNullParameter(iArr, "$this$maxWith");
        t08.checkNotNullParameter(comparator, "comparator");
        if (zxg.m6347isEmptyimpl(iArr)) {
            throw new NoSuchElementException();
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM6344getpVg5ArA2 = zxg.m6344getpVg5ArA(iArr, i);
                if (comparator.compare(qxg.m4023boximpl(iM6344getpVg5ArA), qxg.m4023boximpl(iM6344getpVg5ArA2)) < 0) {
                    iM6344getpVg5ArA = iM6344getpVg5ArA2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return iM6344getpVg5ArA;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minByOrNull-JOV_ifY, reason: not valid java name */
    private static final <R extends Comparable<? super R>> axg m6025minByOrNullJOV_ifY(byte[] bArr, gm6<? super axg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$minByOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
        int lastIndex = a80.getLastIndex(bArr);
        if (lastIndex == 0) {
            return axg.m796boximpl(bM959getw2LRezQ);
        }
        R rInvoke = gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte bM959getw2LRezQ2 = bxg.m959getw2LRezQ(bArr, i);
                R rInvoke2 = gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    bM959getw2LRezQ = bM959getw2LRezQ2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return axg.m796boximpl(bM959getw2LRezQ);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minByOrNull-MShoTSo, reason: not valid java name */
    private static final <R extends Comparable<? super R>> iyg m6026minByOrNullMShoTSo(long[] jArr, gm6<? super iyg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$minByOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
        int lastIndex = a80.getLastIndex(jArr);
        if (lastIndex == 0) {
            return iyg.m2341boximpl(jM2515getsVKNKU);
        }
        R rInvoke = gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long jM2515getsVKNKU2 = jyg.m2515getsVKNKU(jArr, i);
                R rInvoke2 = gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    jM2515getsVKNKU = jM2515getsVKNKU2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return iyg.m2341boximpl(jM2515getsVKNKU);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minByOrNull-jgv0xPQ, reason: not valid java name */
    private static final <R extends Comparable<? super R>> qxg m6027minByOrNulljgv0xPQ(int[] iArr, gm6<? super qxg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$minByOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        int lastIndex = a80.getLastIndex(iArr);
        if (lastIndex == 0) {
            return qxg.m4023boximpl(iM6344getpVg5ArA);
        }
        R rInvoke = gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM6344getpVg5ArA2 = zxg.m6344getpVg5ArA(iArr, i);
                R rInvoke2 = gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    iM6344getpVg5ArA = iM6344getpVg5ArA2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return qxg.m4023boximpl(iM6344getpVg5ArA);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minByOrNull-xTcfx_M, reason: not valid java name */
    private static final <R extends Comparable<? super R>> czg m6028minByOrNullxTcfx_M(short[] sArr, gm6<? super czg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$minByOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
        int lastIndex = a80.getLastIndex(sArr);
        if (lastIndex == 0) {
            return czg.m1148boximpl(sM1506getMh2AYeg);
        }
        R rInvoke = gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short sM1506getMh2AYeg2 = dzg.m1506getMh2AYeg(sArr, i);
                R rInvoke2 = gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    sM1506getMh2AYeg = sM1506getMh2AYeg2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return czg.m1148boximpl(sM1506getMh2AYeg);
    }

    @s65
    @bq7
    @fb8(name = "minByOrThrow-U")
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: minByOrThrow-U, reason: not valid java name */
    private static final <R extends Comparable<? super R>> int m6030minByOrThrowU(int[] iArr, gm6<? super qxg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$minBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zxg.m6347isEmptyimpl(iArr)) {
            throw new NoSuchElementException();
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        int lastIndex = a80.getLastIndex(iArr);
        if (lastIndex == 0) {
            return iM6344getpVg5ArA;
        }
        R rInvoke = gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM6344getpVg5ArA2 = zxg.m6344getpVg5ArA(iArr, i);
                R rInvoke2 = gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    iM6344getpVg5ArA = iM6344getpVg5ArA2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return iM6344getpVg5ArA;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf-JOV_ifY, reason: not valid java name */
    private static final double m6033minOfJOV_ifY(byte[] bArr, gm6<? super axg, Double> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$minOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bxg.m962isEmptyimpl(bArr)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0))).doubleValue();
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return dDoubleValue;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf-MShoTSo, reason: not valid java name */
    private static final double m6036minOfMShoTSo(long[] jArr, gm6<? super iyg, Double> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$minOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jyg.m2518isEmptyimpl(jArr)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0))).doubleValue();
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return dDoubleValue;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf-jgv0xPQ, reason: not valid java name */
    private static final double m6039minOfjgv0xPQ(int[] iArr, gm6<? super qxg, Double> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$minOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zxg.m6347isEmptyimpl(iArr)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0))).doubleValue();
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return dDoubleValue;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf-xTcfx_M, reason: not valid java name */
    private static final double m6042minOfxTcfx_M(short[] sArr, gm6<? super czg, Double> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$minOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dzg.m1509isEmptyimpl(sArr)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0))).doubleValue();
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return dDoubleValue;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull-JOV_ifY, reason: not valid java name */
    private static final Double m6046minOfOrNullJOV_ifY(byte[] bArr, gm6<? super axg, Double> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$minOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0))).doubleValue();
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull-MShoTSo, reason: not valid java name */
    private static final Double m6049minOfOrNullMShoTSo(long[] jArr, gm6<? super iyg, Double> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$minOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0))).doubleValue();
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull-jgv0xPQ, reason: not valid java name */
    private static final Double m6052minOfOrNulljgv0xPQ(int[] iArr, gm6<? super qxg, Double> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$minOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0))).doubleValue();
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull-xTcfx_M, reason: not valid java name */
    private static final Double m6055minOfOrNullxTcfx_M(short[] sArr, gm6<? super czg, Double> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$minOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0))).doubleValue();
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfWith-5NtCtWE, reason: not valid java name */
    private static final <R> R m6057minOfWith5NtCtWE(long[] jArr, Comparator<? super R> comparator, gm6<? super iyg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$minOfWith");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jyg.m2518isEmptyimpl(jArr)) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0)));
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)));
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfWith-LTi4i_s, reason: not valid java name */
    private static final <R> R m6058minOfWithLTi4i_s(byte[] bArr, Comparator<? super R> comparator, gm6<? super axg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$minOfWith");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bxg.m962isEmptyimpl(bArr)) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0)));
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)));
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfWith-l8EHGbQ, reason: not valid java name */
    private static final <R> R m6059minOfWithl8EHGbQ(short[] sArr, Comparator<? super R> comparator, gm6<? super czg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$minOfWith");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dzg.m1509isEmptyimpl(sArr)) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0)));
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)));
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfWith-myNOsp4, reason: not valid java name */
    private static final <R> R m6060minOfWithmyNOsp4(int[] iArr, Comparator<? super R> comparator, gm6<? super qxg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$minOfWith");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zxg.m6347isEmptyimpl(iArr)) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0)));
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)));
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfWithOrNull-5NtCtWE, reason: not valid java name */
    private static final <R> R m6061minOfWithOrNull5NtCtWE(long[] jArr, Comparator<? super R> comparator, gm6<? super iyg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$minOfWithOrNull");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        R rInvoke = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0)));
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)));
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfWithOrNull-LTi4i_s, reason: not valid java name */
    private static final <R> R m6062minOfWithOrNullLTi4i_s(byte[] bArr, Comparator<? super R> comparator, gm6<? super axg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$minOfWithOrNull");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        R rInvoke = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0)));
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)));
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfWithOrNull-l8EHGbQ, reason: not valid java name */
    private static final <R> R m6063minOfWithOrNulll8EHGbQ(short[] sArr, Comparator<? super R> comparator, gm6<? super czg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$minOfWithOrNull");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        R rInvoke = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0)));
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)));
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfWithOrNull-myNOsp4, reason: not valid java name */
    private static final <R> R m6064minOfWithOrNullmyNOsp4(int[] iArr, Comparator<? super R> comparator, gm6<? super qxg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$minOfWithOrNull");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        R rInvoke = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0)));
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)));
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: minOrNull--ajY-9A, reason: not valid java name */
    public static final qxg m6065minOrNullajY9A(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$minOrNull");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM6344getpVg5ArA2 = zxg.m6344getpVg5ArA(iArr, i);
                if (Integer.compareUnsigned(iM6344getpVg5ArA, iM6344getpVg5ArA2) > 0) {
                    iM6344getpVg5ArA = iM6344getpVg5ArA2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return qxg.m4023boximpl(iM6344getpVg5ArA);
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: minOrNull-GBYM_sE, reason: not valid java name */
    public static final axg m6066minOrNullGBYM_sE(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$minOrNull");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte bM959getw2LRezQ2 = bxg.m959getw2LRezQ(bArr, i);
                if (t08.compare(bM959getw2LRezQ & 255, bM959getw2LRezQ2 & 255) > 0) {
                    bM959getw2LRezQ = bM959getw2LRezQ2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return axg.m796boximpl(bM959getw2LRezQ);
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: minOrNull-QwZRm1k, reason: not valid java name */
    public static final iyg m6067minOrNullQwZRm1k(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$minOrNull");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long jM2515getsVKNKU2 = jyg.m2515getsVKNKU(jArr, i);
                if (Long.compareUnsigned(jM2515getsVKNKU, jM2515getsVKNKU2) > 0) {
                    jM2515getsVKNKU = jM2515getsVKNKU2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return iyg.m2341boximpl(jM2515getsVKNKU);
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: minOrNull-rL5Bavg, reason: not valid java name */
    public static final czg m6068minOrNullrL5Bavg(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$minOrNull");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short sM1506getMh2AYeg2 = dzg.m1506getMh2AYeg(sArr, i);
                if (t08.compare(sM1506getMh2AYeg & czg.d, 65535 & sM1506getMh2AYeg2) > 0) {
                    sM1506getMh2AYeg = sM1506getMh2AYeg2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return czg.m1148boximpl(sM1506getMh2AYeg);
    }

    @fb8(name = "minOrThrow-U")
    @s65
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: minOrThrow-U, reason: not valid java name */
    public static final int m6070minOrThrowU(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$min");
        if (zxg.m6347isEmptyimpl(iArr)) {
            throw new NoSuchElementException();
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM6344getpVg5ArA2 = zxg.m6344getpVg5ArA(iArr, i);
                if (Integer.compareUnsigned(iM6344getpVg5ArA, iM6344getpVg5ArA2) > 0) {
                    iM6344getpVg5ArA = iM6344getpVg5ArA2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return iM6344getpVg5ArA;
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: minWithOrNull-XMRcp5o, reason: not valid java name */
    public static final axg m6073minWithOrNullXMRcp5o(@dza byte[] bArr, @dza Comparator<? super axg> comparator) {
        t08.checkNotNullParameter(bArr, "$this$minWithOrNull");
        t08.checkNotNullParameter(comparator, "comparator");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte bM959getw2LRezQ2 = bxg.m959getw2LRezQ(bArr, i);
                if (comparator.compare(axg.m796boximpl(bM959getw2LRezQ), axg.m796boximpl(bM959getw2LRezQ2)) > 0) {
                    bM959getw2LRezQ = bM959getw2LRezQ2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return axg.m796boximpl(bM959getw2LRezQ);
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: minWithOrNull-YmdZ_VM, reason: not valid java name */
    public static final qxg m6074minWithOrNullYmdZ_VM(@dza int[] iArr, @dza Comparator<? super qxg> comparator) {
        t08.checkNotNullParameter(iArr, "$this$minWithOrNull");
        t08.checkNotNullParameter(comparator, "comparator");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM6344getpVg5ArA2 = zxg.m6344getpVg5ArA(iArr, i);
                if (comparator.compare(qxg.m4023boximpl(iM6344getpVg5ArA), qxg.m4023boximpl(iM6344getpVg5ArA2)) > 0) {
                    iM6344getpVg5ArA = iM6344getpVg5ArA2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return qxg.m4023boximpl(iM6344getpVg5ArA);
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: minWithOrNull-eOHTfZs, reason: not valid java name */
    public static final czg m6075minWithOrNulleOHTfZs(@dza short[] sArr, @dza Comparator<? super czg> comparator) {
        t08.checkNotNullParameter(sArr, "$this$minWithOrNull");
        t08.checkNotNullParameter(comparator, "comparator");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short sM1506getMh2AYeg2 = dzg.m1506getMh2AYeg(sArr, i);
                if (comparator.compare(czg.m1148boximpl(sM1506getMh2AYeg), czg.m1148boximpl(sM1506getMh2AYeg2)) > 0) {
                    sM1506getMh2AYeg = sM1506getMh2AYeg2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return czg.m1148boximpl(sM1506getMh2AYeg);
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: minWithOrNull-zrEWJaI, reason: not valid java name */
    public static final iyg m6076minWithOrNullzrEWJaI(@dza long[] jArr, @dza Comparator<? super iyg> comparator) {
        t08.checkNotNullParameter(jArr, "$this$minWithOrNull");
        t08.checkNotNullParameter(comparator, "comparator");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long jM2515getsVKNKU2 = jyg.m2515getsVKNKU(jArr, i);
                if (comparator.compare(iyg.m2341boximpl(jM2515getsVKNKU), iyg.m2341boximpl(jM2515getsVKNKU2)) > 0) {
                    jM2515getsVKNKU = jM2515getsVKNKU2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return iyg.m2341boximpl(jM2515getsVKNKU);
    }

    @fb8(name = "minWithOrThrow-U")
    @s65
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: minWithOrThrow-U, reason: not valid java name */
    public static final int m6078minWithOrThrowU(@dza int[] iArr, @dza Comparator<? super qxg> comparator) {
        t08.checkNotNullParameter(iArr, "$this$minWith");
        t08.checkNotNullParameter(comparator, "comparator");
        if (zxg.m6347isEmptyimpl(iArr)) {
            throw new NoSuchElementException();
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM6344getpVg5ArA2 = zxg.m6344getpVg5ArA(iArr, i);
                if (comparator.compare(qxg.m4023boximpl(iM6344getpVg5ArA), qxg.m4023boximpl(iM6344getpVg5ArA2)) > 0) {
                    iM6344getpVg5ArA = iM6344getpVg5ArA2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return iM6344getpVg5ArA;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: none--ajY-9A, reason: not valid java name */
    private static final boolean m6081noneajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$none");
        return zxg.m6347isEmptyimpl(iArr);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: none-GBYM_sE, reason: not valid java name */
    private static final boolean m6082noneGBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$none");
        return bxg.m962isEmptyimpl(bArr);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: none-JOV_ifY, reason: not valid java name */
    private static final boolean m6083noneJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$none");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            if (gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: none-MShoTSo, reason: not valid java name */
    private static final boolean m6084noneMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$none");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            if (gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: none-QwZRm1k, reason: not valid java name */
    private static final boolean m6085noneQwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$none");
        return jyg.m2518isEmptyimpl(jArr);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: none-jgv0xPQ, reason: not valid java name */
    private static final boolean m6086nonejgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$none");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            if (gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: none-rL5Bavg, reason: not valid java name */
    private static final boolean m6087nonerL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$none");
        return dzg.m1509isEmptyimpl(sArr);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: none-xTcfx_M, reason: not valid java name */
    private static final boolean m6088nonexTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$none");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            if (gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: onEach-JOV_ifY, reason: not valid java name */
    private static final byte[] m6089onEachJOV_ifY(byte[] bArr, gm6<? super axg, u1h> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$onEach");
        t08.checkNotNullParameter(gm6Var, "action");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)));
        }
        return bArr;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: onEach-MShoTSo, reason: not valid java name */
    private static final long[] m6090onEachMShoTSo(long[] jArr, gm6<? super iyg, u1h> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$onEach");
        t08.checkNotNullParameter(gm6Var, "action");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)));
        }
        return jArr;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: onEach-jgv0xPQ, reason: not valid java name */
    private static final int[] m6091onEachjgv0xPQ(int[] iArr, gm6<? super qxg, u1h> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$onEach");
        t08.checkNotNullParameter(gm6Var, "action");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)));
        }
        return iArr;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: onEach-xTcfx_M, reason: not valid java name */
    private static final short[] m6092onEachxTcfx_M(short[] sArr, gm6<? super czg, u1h> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$onEach");
        t08.checkNotNullParameter(gm6Var, "action");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)));
        }
        return sArr;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: onEachIndexed-ELGow60, reason: not valid java name */
    private static final byte[] m6093onEachIndexedELGow60(byte[] bArr, wm6<? super Integer, ? super axg, u1h> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$onEachIndexed");
        t08.checkNotNullParameter(wm6Var, "action");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        int i = 0;
        int i2 = 0;
        while (i < iM960getSizeimpl) {
            wm6Var.invoke(Integer.valueOf(i2), axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)));
            i++;
            i2++;
        }
        return bArr;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: onEachIndexed-WyvcNBI, reason: not valid java name */
    private static final int[] m6094onEachIndexedWyvcNBI(int[] iArr, wm6<? super Integer, ? super qxg, u1h> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$onEachIndexed");
        t08.checkNotNullParameter(wm6Var, "action");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        int i = 0;
        int i2 = 0;
        while (i < iM6345getSizeimpl) {
            wm6Var.invoke(Integer.valueOf(i2), qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)));
            i++;
            i2++;
        }
        return iArr;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: onEachIndexed-s8dVfGU, reason: not valid java name */
    private static final long[] m6095onEachIndexeds8dVfGU(long[] jArr, wm6<? super Integer, ? super iyg, u1h> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$onEachIndexed");
        t08.checkNotNullParameter(wm6Var, "action");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        int i = 0;
        int i2 = 0;
        while (i < iM2516getSizeimpl) {
            wm6Var.invoke(Integer.valueOf(i2), iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)));
            i++;
            i2++;
        }
        return jArr;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: onEachIndexed-xzaTVY8, reason: not valid java name */
    private static final short[] m6096onEachIndexedxzaTVY8(short[] sArr, wm6<? super Integer, ? super czg, u1h> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$onEachIndexed");
        t08.checkNotNullParameter(wm6Var, "action");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        int i = 0;
        int i2 = 0;
        while (i < iM1507getSizeimpl) {
            wm6Var.invoke(Integer.valueOf(i2), czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)));
            i++;
            i2++;
        }
        return sArr;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: plus-3uqUaXg, reason: not valid java name */
    private static final long[] m6097plus3uqUaXg(long[] jArr, long j) {
        t08.checkNotNullParameter(jArr, "$this$plus");
        return jyg.m2510constructorimpl(q70.plus(jArr, j));
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: plus-CFIt9YE, reason: not valid java name */
    public static final int[] m6098plusCFIt9YE(@dza int[] iArr, @dza Collection<qxg> collection) {
        t08.checkNotNullParameter(iArr, "$this$plus");
        t08.checkNotNullParameter(collection, "elements");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        int[] iArrCopyOf = Arrays.copyOf(iArr, zxg.m6345getSizeimpl(iArr) + collection.size());
        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        Iterator<qxg> it = collection.iterator();
        while (it.hasNext()) {
            iArrCopyOf[iM6345getSizeimpl] = it.next().m4081unboximpl();
            iM6345getSizeimpl++;
        }
        return zxg.m6339constructorimpl(iArrCopyOf);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: plus-XzdR7RA, reason: not valid java name */
    private static final short[] m6099plusXzdR7RA(short[] sArr, short s) {
        t08.checkNotNullParameter(sArr, "$this$plus");
        return dzg.m1501constructorimpl(q70.plus(sArr, s));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: plus-ctEhBpI, reason: not valid java name */
    private static final int[] m6100plusctEhBpI(int[] iArr, int[] iArr2) {
        t08.checkNotNullParameter(iArr, "$this$plus");
        t08.checkNotNullParameter(iArr2, "elements");
        return zxg.m6339constructorimpl(q70.plus(iArr, iArr2));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: plus-gMuBH34, reason: not valid java name */
    private static final byte[] m6101plusgMuBH34(byte[] bArr, byte b) {
        t08.checkNotNullParameter(bArr, "$this$plus");
        return bxg.m954constructorimpl(q70.plus(bArr, b));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: plus-kdPth3s, reason: not valid java name */
    private static final byte[] m6102pluskdPth3s(byte[] bArr, byte[] bArr2) {
        t08.checkNotNullParameter(bArr, "$this$plus");
        t08.checkNotNullParameter(bArr2, "elements");
        return bxg.m954constructorimpl(q70.plus(bArr, bArr2));
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: plus-kzHmqpY, reason: not valid java name */
    public static final long[] m6103pluskzHmqpY(@dza long[] jArr, @dza Collection<iyg> collection) {
        t08.checkNotNullParameter(jArr, "$this$plus");
        t08.checkNotNullParameter(collection, "elements");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        long[] jArrCopyOf = Arrays.copyOf(jArr, jyg.m2516getSizeimpl(jArr) + collection.size());
        t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        Iterator<iyg> it = collection.iterator();
        while (it.hasNext()) {
            jArrCopyOf[iM2516getSizeimpl] = it.next().m2399unboximpl();
            iM2516getSizeimpl++;
        }
        return jyg.m2510constructorimpl(jArrCopyOf);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: plus-mazbYpA, reason: not valid java name */
    private static final short[] m6104plusmazbYpA(short[] sArr, short[] sArr2) {
        t08.checkNotNullParameter(sArr, "$this$plus");
        t08.checkNotNullParameter(sArr2, "elements");
        return dzg.m1501constructorimpl(q70.plus(sArr, sArr2));
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: plus-ojwP5H8, reason: not valid java name */
    public static final short[] m6105plusojwP5H8(@dza short[] sArr, @dza Collection<czg> collection) {
        t08.checkNotNullParameter(sArr, "$this$plus");
        t08.checkNotNullParameter(collection, "elements");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        short[] sArrCopyOf = Arrays.copyOf(sArr, dzg.m1507getSizeimpl(sArr) + collection.size());
        t08.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        Iterator<czg> it = collection.iterator();
        while (it.hasNext()) {
            sArrCopyOf[iM1507getSizeimpl] = it.next().m1204unboximpl();
            iM1507getSizeimpl++;
        }
        return dzg.m1501constructorimpl(sArrCopyOf);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: plus-uWY9BYg, reason: not valid java name */
    private static final int[] m6106plusuWY9BYg(int[] iArr, int i) {
        t08.checkNotNullParameter(iArr, "$this$plus");
        return zxg.m6339constructorimpl(q70.plus(iArr, i));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: plus-us8wMrg, reason: not valid java name */
    private static final long[] m6107plusus8wMrg(long[] jArr, long[] jArr2) {
        t08.checkNotNullParameter(jArr, "$this$plus");
        t08.checkNotNullParameter(jArr2, "elements");
        return jyg.m2510constructorimpl(q70.plus(jArr, jArr2));
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: plus-xo_DsdI, reason: not valid java name */
    public static final byte[] m6108plusxo_DsdI(@dza byte[] bArr, @dza Collection<axg> collection) {
        t08.checkNotNullParameter(bArr, "$this$plus");
        t08.checkNotNullParameter(collection, "elements");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bxg.m960getSizeimpl(bArr) + collection.size());
        t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        Iterator<axg> it = collection.iterator();
        while (it.hasNext()) {
            bArrCopyOf[iM960getSizeimpl] = it.next().m852unboximpl();
            iM960getSizeimpl++;
        }
        return bxg.m954constructorimpl(bArrCopyOf);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: random--ajY-9A, reason: not valid java name */
    private static final int m6109randomajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$random");
        return m6110random2D5oskM(iArr, j6d.a);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: random-2D5oskM, reason: not valid java name */
    public static final int m6110random2D5oskM(@dza int[] iArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(iArr, "$this$random");
        t08.checkNotNullParameter(j6dVar, "random");
        if (zxg.m6347isEmptyimpl(iArr)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return zxg.m6344getpVg5ArA(iArr, j6dVar.nextInt(zxg.m6345getSizeimpl(iArr)));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: random-GBYM_sE, reason: not valid java name */
    private static final byte m6111randomGBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$random");
        return m6114randomoSF2wD8(bArr, j6d.a);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: random-JzugnMA, reason: not valid java name */
    public static final long m6112randomJzugnMA(@dza long[] jArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(jArr, "$this$random");
        t08.checkNotNullParameter(j6dVar, "random");
        if (jyg.m2518isEmptyimpl(jArr)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return jyg.m2515getsVKNKU(jArr, j6dVar.nextInt(jyg.m2516getSizeimpl(jArr)));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: random-QwZRm1k, reason: not valid java name */
    private static final long m6113randomQwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$random");
        return m6112randomJzugnMA(jArr, j6d.a);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: random-oSF2wD8, reason: not valid java name */
    public static final byte m6114randomoSF2wD8(@dza byte[] bArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(bArr, "$this$random");
        t08.checkNotNullParameter(j6dVar, "random");
        if (bxg.m962isEmptyimpl(bArr)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return bxg.m959getw2LRezQ(bArr, j6dVar.nextInt(bxg.m960getSizeimpl(bArr)));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: random-rL5Bavg, reason: not valid java name */
    private static final short m6115randomrL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$random");
        return m6116randoms5X_as8(sArr, j6d.a);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: random-s5X_as8, reason: not valid java name */
    public static final short m6116randoms5X_as8(@dza short[] sArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(sArr, "$this$random");
        t08.checkNotNullParameter(j6dVar, "random");
        if (dzg.m1509isEmptyimpl(sArr)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return dzg.m1506getMh2AYeg(sArr, j6dVar.nextInt(dzg.m1507getSizeimpl(sArr)));
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: randomOrNull--ajY-9A, reason: not valid java name */
    private static final qxg m6117randomOrNullajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$randomOrNull");
        return m6118randomOrNull2D5oskM(iArr, j6d.a);
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: randomOrNull-2D5oskM, reason: not valid java name */
    public static final qxg m6118randomOrNull2D5oskM(@dza int[] iArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(iArr, "$this$randomOrNull");
        t08.checkNotNullParameter(j6dVar, "random");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        return qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, j6dVar.nextInt(zxg.m6345getSizeimpl(iArr))));
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: randomOrNull-GBYM_sE, reason: not valid java name */
    private static final axg m6119randomOrNullGBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$randomOrNull");
        return m6122randomOrNulloSF2wD8(bArr, j6d.a);
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: randomOrNull-JzugnMA, reason: not valid java name */
    public static final iyg m6120randomOrNullJzugnMA(@dza long[] jArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(jArr, "$this$randomOrNull");
        t08.checkNotNullParameter(j6dVar, "random");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        return iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, j6dVar.nextInt(jyg.m2516getSizeimpl(jArr))));
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: randomOrNull-QwZRm1k, reason: not valid java name */
    private static final iyg m6121randomOrNullQwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$randomOrNull");
        return m6120randomOrNullJzugnMA(jArr, j6d.a);
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: randomOrNull-oSF2wD8, reason: not valid java name */
    public static final axg m6122randomOrNulloSF2wD8(@dza byte[] bArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(bArr, "$this$randomOrNull");
        t08.checkNotNullParameter(j6dVar, "random");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        return axg.m796boximpl(bxg.m959getw2LRezQ(bArr, j6dVar.nextInt(bxg.m960getSizeimpl(bArr))));
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: randomOrNull-rL5Bavg, reason: not valid java name */
    private static final czg m6123randomOrNullrL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$randomOrNull");
        return m6124randomOrNulls5X_as8(sArr, j6d.a);
    }

    @s65
    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: randomOrNull-s5X_as8, reason: not valid java name */
    public static final czg m6124randomOrNulls5X_as8(@dza short[] sArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(sArr, "$this$randomOrNull");
        t08.checkNotNullParameter(j6dVar, "random");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        return czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, j6dVar.nextInt(dzg.m1507getSizeimpl(sArr))));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reduce-ELGow60, reason: not valid java name */
    private static final byte m6125reduceELGow60(byte[] bArr, wm6<? super axg, ? super axg, axg> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$reduce");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (bxg.m962isEmptyimpl(bArr)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                bM959getw2LRezQ = wm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ), axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).m852unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return bM959getw2LRezQ;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reduce-WyvcNBI, reason: not valid java name */
    private static final int m6126reduceWyvcNBI(int[] iArr, wm6<? super qxg, ? super qxg, qxg> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$reduce");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (zxg.m6347isEmptyimpl(iArr)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                iM6344getpVg5ArA = wm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA), qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).m4081unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return iM6344getpVg5ArA;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reduce-s8dVfGU, reason: not valid java name */
    private static final long m6127reduces8dVfGU(long[] jArr, wm6<? super iyg, ? super iyg, iyg> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$reduce");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (jyg.m2518isEmptyimpl(jArr)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                jM2515getsVKNKU = wm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU), iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).m2399unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return jM2515getsVKNKU;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reduce-xzaTVY8, reason: not valid java name */
    private static final short m6128reducexzaTVY8(short[] sArr, wm6<? super czg, ? super czg, czg> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$reduce");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (dzg.m1509isEmptyimpl(sArr)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                sM1506getMh2AYeg = wm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg), czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).m1204unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return sM1506getMh2AYeg;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reduceIndexed-D40WMg8, reason: not valid java name */
    private static final int m6129reduceIndexedD40WMg8(int[] iArr, an6<? super Integer, ? super qxg, ? super qxg, qxg> an6Var) {
        t08.checkNotNullParameter(iArr, "$this$reduceIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        if (zxg.m6347isEmptyimpl(iArr)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                iM6344getpVg5ArA = an6Var.invoke(Integer.valueOf(i), qxg.m4023boximpl(iM6344getpVg5ArA), qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).m4081unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return iM6344getpVg5ArA;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reduceIndexed-EOyYB1Y, reason: not valid java name */
    private static final byte m6130reduceIndexedEOyYB1Y(byte[] bArr, an6<? super Integer, ? super axg, ? super axg, axg> an6Var) {
        t08.checkNotNullParameter(bArr, "$this$reduceIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        if (bxg.m962isEmptyimpl(bArr)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                bM959getw2LRezQ = an6Var.invoke(Integer.valueOf(i), axg.m796boximpl(bM959getw2LRezQ), axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).m852unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return bM959getw2LRezQ;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reduceIndexed-aLgx1Fo, reason: not valid java name */
    private static final short m6131reduceIndexedaLgx1Fo(short[] sArr, an6<? super Integer, ? super czg, ? super czg, czg> an6Var) {
        t08.checkNotNullParameter(sArr, "$this$reduceIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        if (dzg.m1509isEmptyimpl(sArr)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                sM1506getMh2AYeg = an6Var.invoke(Integer.valueOf(i), czg.m1148boximpl(sM1506getMh2AYeg), czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).m1204unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return sM1506getMh2AYeg;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reduceIndexed-z1zDJgo, reason: not valid java name */
    private static final long m6132reduceIndexedz1zDJgo(long[] jArr, an6<? super Integer, ? super iyg, ? super iyg, iyg> an6Var) {
        t08.checkNotNullParameter(jArr, "$this$reduceIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        if (jyg.m2518isEmptyimpl(jArr)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                jM2515getsVKNKU = an6Var.invoke(Integer.valueOf(i), iyg.m2341boximpl(jM2515getsVKNKU), iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).m2399unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return jM2515getsVKNKU;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reduceIndexedOrNull-D40WMg8, reason: not valid java name */
    private static final qxg m6133reduceIndexedOrNullD40WMg8(int[] iArr, an6<? super Integer, ? super qxg, ? super qxg, qxg> an6Var) {
        t08.checkNotNullParameter(iArr, "$this$reduceIndexedOrNull");
        t08.checkNotNullParameter(an6Var, "operation");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                iM6344getpVg5ArA = an6Var.invoke(Integer.valueOf(i), qxg.m4023boximpl(iM6344getpVg5ArA), qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).m4081unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return qxg.m4023boximpl(iM6344getpVg5ArA);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reduceIndexedOrNull-EOyYB1Y, reason: not valid java name */
    private static final axg m6134reduceIndexedOrNullEOyYB1Y(byte[] bArr, an6<? super Integer, ? super axg, ? super axg, axg> an6Var) {
        t08.checkNotNullParameter(bArr, "$this$reduceIndexedOrNull");
        t08.checkNotNullParameter(an6Var, "operation");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                bM959getw2LRezQ = an6Var.invoke(Integer.valueOf(i), axg.m796boximpl(bM959getw2LRezQ), axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).m852unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return axg.m796boximpl(bM959getw2LRezQ);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reduceIndexedOrNull-aLgx1Fo, reason: not valid java name */
    private static final czg m6135reduceIndexedOrNullaLgx1Fo(short[] sArr, an6<? super Integer, ? super czg, ? super czg, czg> an6Var) {
        t08.checkNotNullParameter(sArr, "$this$reduceIndexedOrNull");
        t08.checkNotNullParameter(an6Var, "operation");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                sM1506getMh2AYeg = an6Var.invoke(Integer.valueOf(i), czg.m1148boximpl(sM1506getMh2AYeg), czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).m1204unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return czg.m1148boximpl(sM1506getMh2AYeg);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reduceIndexedOrNull-z1zDJgo, reason: not valid java name */
    private static final iyg m6136reduceIndexedOrNullz1zDJgo(long[] jArr, an6<? super Integer, ? super iyg, ? super iyg, iyg> an6Var) {
        t08.checkNotNullParameter(jArr, "$this$reduceIndexedOrNull");
        t08.checkNotNullParameter(an6Var, "operation");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                jM2515getsVKNKU = an6Var.invoke(Integer.valueOf(i), iyg.m2341boximpl(jM2515getsVKNKU), iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).m2399unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return iyg.m2341boximpl(jM2515getsVKNKU);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reduceOrNull-ELGow60, reason: not valid java name */
    private static final axg m6137reduceOrNullELGow60(byte[] bArr, wm6<? super axg, ? super axg, axg> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$reduceOrNull");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                bM959getw2LRezQ = wm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ), axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).m852unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return axg.m796boximpl(bM959getw2LRezQ);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reduceOrNull-WyvcNBI, reason: not valid java name */
    private static final qxg m6138reduceOrNullWyvcNBI(int[] iArr, wm6<? super qxg, ? super qxg, qxg> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$reduceOrNull");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                iM6344getpVg5ArA = wm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA), qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).m4081unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return qxg.m4023boximpl(iM6344getpVg5ArA);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reduceOrNull-s8dVfGU, reason: not valid java name */
    private static final iyg m6139reduceOrNulls8dVfGU(long[] jArr, wm6<? super iyg, ? super iyg, iyg> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$reduceOrNull");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                jM2515getsVKNKU = wm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU), iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).m2399unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return iyg.m2341boximpl(jM2515getsVKNKU);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reduceOrNull-xzaTVY8, reason: not valid java name */
    private static final czg m6140reduceOrNullxzaTVY8(short[] sArr, wm6<? super czg, ? super czg, czg> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$reduceOrNull");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                sM1506getMh2AYeg = wm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg), czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).m1204unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return czg.m1148boximpl(sM1506getMh2AYeg);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reduceRight-ELGow60, reason: not valid java name */
    private static final byte m6141reduceRightELGow60(byte[] bArr, wm6<? super axg, ? super axg, axg> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$reduceRight");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = a80.getLastIndex(bArr);
        if (lastIndex < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            bM959getw2LRezQ = wm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)), axg.m796boximpl(bM959getw2LRezQ)).m852unboximpl();
        }
        return bM959getw2LRezQ;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reduceRight-WyvcNBI, reason: not valid java name */
    private static final int m6142reduceRightWyvcNBI(int[] iArr, wm6<? super qxg, ? super qxg, qxg> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$reduceRight");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = a80.getLastIndex(iArr);
        if (lastIndex < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            iM6344getpVg5ArA = wm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)), qxg.m4023boximpl(iM6344getpVg5ArA)).m4081unboximpl();
        }
        return iM6344getpVg5ArA;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reduceRight-s8dVfGU, reason: not valid java name */
    private static final long m6143reduceRights8dVfGU(long[] jArr, wm6<? super iyg, ? super iyg, iyg> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$reduceRight");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = a80.getLastIndex(jArr);
        if (lastIndex < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            jM2515getsVKNKU = wm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)), iyg.m2341boximpl(jM2515getsVKNKU)).m2399unboximpl();
        }
        return jM2515getsVKNKU;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reduceRight-xzaTVY8, reason: not valid java name */
    private static final short m6144reduceRightxzaTVY8(short[] sArr, wm6<? super czg, ? super czg, czg> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$reduceRight");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = a80.getLastIndex(sArr);
        if (lastIndex < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            sM1506getMh2AYeg = wm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)), czg.m1148boximpl(sM1506getMh2AYeg)).m1204unboximpl();
        }
        return sM1506getMh2AYeg;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reduceRightIndexed-D40WMg8, reason: not valid java name */
    private static final int m6145reduceRightIndexedD40WMg8(int[] iArr, an6<? super Integer, ? super qxg, ? super qxg, qxg> an6Var) {
        t08.checkNotNullParameter(iArr, "$this$reduceRightIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = a80.getLastIndex(iArr);
        if (lastIndex < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            iM6344getpVg5ArA = an6Var.invoke(Integer.valueOf(i), qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)), qxg.m4023boximpl(iM6344getpVg5ArA)).m4081unboximpl();
        }
        return iM6344getpVg5ArA;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reduceRightIndexed-EOyYB1Y, reason: not valid java name */
    private static final byte m6146reduceRightIndexedEOyYB1Y(byte[] bArr, an6<? super Integer, ? super axg, ? super axg, axg> an6Var) {
        t08.checkNotNullParameter(bArr, "$this$reduceRightIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = a80.getLastIndex(bArr);
        if (lastIndex < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            bM959getw2LRezQ = an6Var.invoke(Integer.valueOf(i), axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)), axg.m796boximpl(bM959getw2LRezQ)).m852unboximpl();
        }
        return bM959getw2LRezQ;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reduceRightIndexed-aLgx1Fo, reason: not valid java name */
    private static final short m6147reduceRightIndexedaLgx1Fo(short[] sArr, an6<? super Integer, ? super czg, ? super czg, czg> an6Var) {
        t08.checkNotNullParameter(sArr, "$this$reduceRightIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = a80.getLastIndex(sArr);
        if (lastIndex < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            sM1506getMh2AYeg = an6Var.invoke(Integer.valueOf(i), czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)), czg.m1148boximpl(sM1506getMh2AYeg)).m1204unboximpl();
        }
        return sM1506getMh2AYeg;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reduceRightIndexed-z1zDJgo, reason: not valid java name */
    private static final long m6148reduceRightIndexedz1zDJgo(long[] jArr, an6<? super Integer, ? super iyg, ? super iyg, iyg> an6Var) {
        t08.checkNotNullParameter(jArr, "$this$reduceRightIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = a80.getLastIndex(jArr);
        if (lastIndex < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            jM2515getsVKNKU = an6Var.invoke(Integer.valueOf(i), iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)), iyg.m2341boximpl(jM2515getsVKNKU)).m2399unboximpl();
        }
        return jM2515getsVKNKU;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reduceRightIndexedOrNull-D40WMg8, reason: not valid java name */
    private static final qxg m6149reduceRightIndexedOrNullD40WMg8(int[] iArr, an6<? super Integer, ? super qxg, ? super qxg, qxg> an6Var) {
        t08.checkNotNullParameter(iArr, "$this$reduceRightIndexedOrNull");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = a80.getLastIndex(iArr);
        if (lastIndex < 0) {
            return null;
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            iM6344getpVg5ArA = an6Var.invoke(Integer.valueOf(i), qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)), qxg.m4023boximpl(iM6344getpVg5ArA)).m4081unboximpl();
        }
        return qxg.m4023boximpl(iM6344getpVg5ArA);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reduceRightIndexedOrNull-EOyYB1Y, reason: not valid java name */
    private static final axg m6150reduceRightIndexedOrNullEOyYB1Y(byte[] bArr, an6<? super Integer, ? super axg, ? super axg, axg> an6Var) {
        t08.checkNotNullParameter(bArr, "$this$reduceRightIndexedOrNull");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = a80.getLastIndex(bArr);
        if (lastIndex < 0) {
            return null;
        }
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            bM959getw2LRezQ = an6Var.invoke(Integer.valueOf(i), axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)), axg.m796boximpl(bM959getw2LRezQ)).m852unboximpl();
        }
        return axg.m796boximpl(bM959getw2LRezQ);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reduceRightIndexedOrNull-aLgx1Fo, reason: not valid java name */
    private static final czg m6151reduceRightIndexedOrNullaLgx1Fo(short[] sArr, an6<? super Integer, ? super czg, ? super czg, czg> an6Var) {
        t08.checkNotNullParameter(sArr, "$this$reduceRightIndexedOrNull");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = a80.getLastIndex(sArr);
        if (lastIndex < 0) {
            return null;
        }
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            sM1506getMh2AYeg = an6Var.invoke(Integer.valueOf(i), czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)), czg.m1148boximpl(sM1506getMh2AYeg)).m1204unboximpl();
        }
        return czg.m1148boximpl(sM1506getMh2AYeg);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reduceRightIndexedOrNull-z1zDJgo, reason: not valid java name */
    private static final iyg m6152reduceRightIndexedOrNullz1zDJgo(long[] jArr, an6<? super Integer, ? super iyg, ? super iyg, iyg> an6Var) {
        t08.checkNotNullParameter(jArr, "$this$reduceRightIndexedOrNull");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = a80.getLastIndex(jArr);
        if (lastIndex < 0) {
            return null;
        }
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            jM2515getsVKNKU = an6Var.invoke(Integer.valueOf(i), iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)), iyg.m2341boximpl(jM2515getsVKNKU)).m2399unboximpl();
        }
        return iyg.m2341boximpl(jM2515getsVKNKU);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reduceRightOrNull-ELGow60, reason: not valid java name */
    private static final axg m6153reduceRightOrNullELGow60(byte[] bArr, wm6<? super axg, ? super axg, axg> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$reduceRightOrNull");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = a80.getLastIndex(bArr);
        if (lastIndex < 0) {
            return null;
        }
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            bM959getw2LRezQ = wm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)), axg.m796boximpl(bM959getw2LRezQ)).m852unboximpl();
        }
        return axg.m796boximpl(bM959getw2LRezQ);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reduceRightOrNull-WyvcNBI, reason: not valid java name */
    private static final qxg m6154reduceRightOrNullWyvcNBI(int[] iArr, wm6<? super qxg, ? super qxg, qxg> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$reduceRightOrNull");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = a80.getLastIndex(iArr);
        if (lastIndex < 0) {
            return null;
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            iM6344getpVg5ArA = wm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)), qxg.m4023boximpl(iM6344getpVg5ArA)).m4081unboximpl();
        }
        return qxg.m4023boximpl(iM6344getpVg5ArA);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reduceRightOrNull-s8dVfGU, reason: not valid java name */
    private static final iyg m6155reduceRightOrNulls8dVfGU(long[] jArr, wm6<? super iyg, ? super iyg, iyg> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$reduceRightOrNull");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = a80.getLastIndex(jArr);
        if (lastIndex < 0) {
            return null;
        }
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            jM2515getsVKNKU = wm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)), iyg.m2341boximpl(jM2515getsVKNKU)).m2399unboximpl();
        }
        return iyg.m2341boximpl(jM2515getsVKNKU);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reduceRightOrNull-xzaTVY8, reason: not valid java name */
    private static final czg m6156reduceRightOrNullxzaTVY8(short[] sArr, wm6<? super czg, ? super czg, czg> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$reduceRightOrNull");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = a80.getLastIndex(sArr);
        if (lastIndex < 0) {
            return null;
        }
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            sM1506getMh2AYeg = wm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)), czg.m1148boximpl(sM1506getMh2AYeg)).m1204unboximpl();
        }
        return czg.m1148boximpl(sM1506getMh2AYeg);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reverse--ajY-9A, reason: not valid java name */
    private static final void m6157reverseajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$reverse");
        a80.reverse(iArr);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reverse--nroSd4, reason: not valid java name */
    private static final void m6158reversenroSd4(long[] jArr, int i, int i2) {
        t08.checkNotNullParameter(jArr, "$this$reverse");
        a80.reverse(jArr, i, i2);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reverse-4UcCI2c, reason: not valid java name */
    private static final void m6159reverse4UcCI2c(byte[] bArr, int i, int i2) {
        t08.checkNotNullParameter(bArr, "$this$reverse");
        a80.reverse(bArr, i, i2);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reverse-Aa5vz7o, reason: not valid java name */
    private static final void m6160reverseAa5vz7o(short[] sArr, int i, int i2) {
        t08.checkNotNullParameter(sArr, "$this$reverse");
        a80.reverse(sArr, i, i2);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reverse-GBYM_sE, reason: not valid java name */
    private static final void m6161reverseGBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$reverse");
        a80.reverse(bArr);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reverse-QwZRm1k, reason: not valid java name */
    private static final void m6162reverseQwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$reverse");
        a80.reverse(jArr);
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: reverse-oBK06Vg, reason: not valid java name */
    private static final void m6163reverseoBK06Vg(int[] iArr, int i, int i2) {
        t08.checkNotNullParameter(iArr, "$this$reverse");
        a80.reverse(iArr, i, i2);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reverse-rL5Bavg, reason: not valid java name */
    private static final void m6164reverserL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$reverse");
        a80.reverse(sArr);
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reversed--ajY-9A, reason: not valid java name */
    public static final List<qxg> m6165reversedajY9A(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$reversed");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return t82.emptyList();
        }
        List<qxg> mutableList = d92.toMutableList((Collection) zxg.m6337boximpl(iArr));
        a92.reverse(mutableList);
        return mutableList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reversed-GBYM_sE, reason: not valid java name */
    public static final List<axg> m6166reversedGBYM_sE(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$reversed");
        if (bxg.m962isEmptyimpl(bArr)) {
            return t82.emptyList();
        }
        List<axg> mutableList = d92.toMutableList((Collection) bxg.m952boximpl(bArr));
        a92.reverse(mutableList);
        return mutableList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reversed-QwZRm1k, reason: not valid java name */
    public static final List<iyg> m6167reversedQwZRm1k(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$reversed");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return t82.emptyList();
        }
        List<iyg> mutableList = d92.toMutableList((Collection) jyg.m2508boximpl(jArr));
        a92.reverse(mutableList);
        return mutableList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reversed-rL5Bavg, reason: not valid java name */
    public static final List<czg> m6168reversedrL5Bavg(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$reversed");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return t82.emptyList();
        }
        List<czg> mutableList = d92.toMutableList((Collection) dzg.m1499boximpl(sArr));
        a92.reverse(mutableList);
        return mutableList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reversedArray--ajY-9A, reason: not valid java name */
    private static final int[] m6169reversedArrayajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$reversedArray");
        return zxg.m6339constructorimpl(a80.reversedArray(iArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reversedArray-GBYM_sE, reason: not valid java name */
    private static final byte[] m6170reversedArrayGBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$reversedArray");
        return bxg.m954constructorimpl(a80.reversedArray(bArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reversedArray-QwZRm1k, reason: not valid java name */
    private static final long[] m6171reversedArrayQwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$reversedArray");
        return jyg.m2510constructorimpl(a80.reversedArray(jArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: reversedArray-rL5Bavg, reason: not valid java name */
    private static final short[] m6172reversedArrayrL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$reversedArray");
        return dzg.m1501constructorimpl(a80.reversedArray(sArr));
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: runningFold-A8wKCXQ, reason: not valid java name */
    private static final <R> List<R> m6173runningFoldA8wKCXQ(long[] jArr, R r, wm6<? super R, ? super iyg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$runningFold");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(jyg.m2516getSizeimpl(jArr) + 1);
        arrayList.add(r);
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            r = wm6Var.invoke(r, iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: runningFold-yXmHNn8, reason: not valid java name */
    private static final <R> List<R> m6174runningFoldyXmHNn8(byte[] bArr, R r, wm6<? super R, ? super axg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$runningFold");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (bxg.m962isEmptyimpl(bArr)) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(bxg.m960getSizeimpl(bArr) + 1);
        arrayList.add(r);
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            r = wm6Var.invoke(r, axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: runningFold-zi1B2BA, reason: not valid java name */
    private static final <R> List<R> m6175runningFoldzi1B2BA(int[] iArr, R r, wm6<? super R, ? super qxg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$runningFold");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(zxg.m6345getSizeimpl(iArr) + 1);
        arrayList.add(r);
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            r = wm6Var.invoke(r, qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: runningFold-zww5nb8, reason: not valid java name */
    private static final <R> List<R> m6176runningFoldzww5nb8(short[] sArr, R r, wm6<? super R, ? super czg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$runningFold");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(dzg.m1507getSizeimpl(sArr) + 1);
        arrayList.add(r);
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            r = wm6Var.invoke(r, czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: runningFoldIndexed-3iWJZGE, reason: not valid java name */
    private static final <R> List<R> m6177runningFoldIndexed3iWJZGE(byte[] bArr, R r, an6<? super Integer, ? super R, ? super axg, ? extends R> an6Var) {
        t08.checkNotNullParameter(bArr, "$this$runningFoldIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        if (bxg.m962isEmptyimpl(bArr)) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(bxg.m960getSizeimpl(bArr) + 1);
        arrayList.add(r);
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            r = an6Var.invoke(Integer.valueOf(i), r, axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: runningFoldIndexed-bzxtMww, reason: not valid java name */
    private static final <R> List<R> m6178runningFoldIndexedbzxtMww(short[] sArr, R r, an6<? super Integer, ? super R, ? super czg, ? extends R> an6Var) {
        t08.checkNotNullParameter(sArr, "$this$runningFoldIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(dzg.m1507getSizeimpl(sArr) + 1);
        arrayList.add(r);
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            r = an6Var.invoke(Integer.valueOf(i), r, czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: runningFoldIndexed-mwnnOCs, reason: not valid java name */
    private static final <R> List<R> m6179runningFoldIndexedmwnnOCs(long[] jArr, R r, an6<? super Integer, ? super R, ? super iyg, ? extends R> an6Var) {
        t08.checkNotNullParameter(jArr, "$this$runningFoldIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(jyg.m2516getSizeimpl(jArr) + 1);
        arrayList.add(r);
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            r = an6Var.invoke(Integer.valueOf(i), r, iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: runningFoldIndexed-yVwIW0Q, reason: not valid java name */
    private static final <R> List<R> m6180runningFoldIndexedyVwIW0Q(int[] iArr, R r, an6<? super Integer, ? super R, ? super qxg, ? extends R> an6Var) {
        t08.checkNotNullParameter(iArr, "$this$runningFoldIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(zxg.m6345getSizeimpl(iArr) + 1);
        arrayList.add(r);
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            r = an6Var.invoke(Integer.valueOf(i), r, qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: runningReduce-ELGow60, reason: not valid java name */
    private static final List<axg> m6181runningReduceELGow60(byte[] bArr, wm6<? super axg, ? super axg, axg> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$runningReduce");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (bxg.m962isEmptyimpl(bArr)) {
            return t82.emptyList();
        }
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
        ArrayList arrayList = new ArrayList(bxg.m960getSizeimpl(bArr));
        arrayList.add(axg.m796boximpl(bM959getw2LRezQ));
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 1; i < iM960getSizeimpl; i++) {
            bM959getw2LRezQ = wm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ), axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).m852unboximpl();
            arrayList.add(axg.m796boximpl(bM959getw2LRezQ));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: runningReduce-WyvcNBI, reason: not valid java name */
    private static final List<qxg> m6182runningReduceWyvcNBI(int[] iArr, wm6<? super qxg, ? super qxg, qxg> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$runningReduce");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return t82.emptyList();
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        ArrayList arrayList = new ArrayList(zxg.m6345getSizeimpl(iArr));
        arrayList.add(qxg.m4023boximpl(iM6344getpVg5ArA));
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 1; i < iM6345getSizeimpl; i++) {
            iM6344getpVg5ArA = wm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA), qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).m4081unboximpl();
            arrayList.add(qxg.m4023boximpl(iM6344getpVg5ArA));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: runningReduce-s8dVfGU, reason: not valid java name */
    private static final List<iyg> m6183runningReduces8dVfGU(long[] jArr, wm6<? super iyg, ? super iyg, iyg> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$runningReduce");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return t82.emptyList();
        }
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
        ArrayList arrayList = new ArrayList(jyg.m2516getSizeimpl(jArr));
        arrayList.add(iyg.m2341boximpl(jM2515getsVKNKU));
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 1; i < iM2516getSizeimpl; i++) {
            jM2515getsVKNKU = wm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU), iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).m2399unboximpl();
            arrayList.add(iyg.m2341boximpl(jM2515getsVKNKU));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: runningReduce-xzaTVY8, reason: not valid java name */
    private static final List<czg> m6184runningReducexzaTVY8(short[] sArr, wm6<? super czg, ? super czg, czg> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$runningReduce");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return t82.emptyList();
        }
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
        ArrayList arrayList = new ArrayList(dzg.m1507getSizeimpl(sArr));
        arrayList.add(czg.m1148boximpl(sM1506getMh2AYeg));
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 1; i < iM1507getSizeimpl; i++) {
            sM1506getMh2AYeg = wm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg), czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).m1204unboximpl();
            arrayList.add(czg.m1148boximpl(sM1506getMh2AYeg));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: runningReduceIndexed-D40WMg8, reason: not valid java name */
    private static final List<qxg> m6185runningReduceIndexedD40WMg8(int[] iArr, an6<? super Integer, ? super qxg, ? super qxg, qxg> an6Var) {
        t08.checkNotNullParameter(iArr, "$this$runningReduceIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return t82.emptyList();
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        ArrayList arrayList = new ArrayList(zxg.m6345getSizeimpl(iArr));
        arrayList.add(qxg.m4023boximpl(iM6344getpVg5ArA));
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 1; i < iM6345getSizeimpl; i++) {
            iM6344getpVg5ArA = an6Var.invoke(Integer.valueOf(i), qxg.m4023boximpl(iM6344getpVg5ArA), qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).m4081unboximpl();
            arrayList.add(qxg.m4023boximpl(iM6344getpVg5ArA));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: runningReduceIndexed-EOyYB1Y, reason: not valid java name */
    private static final List<axg> m6186runningReduceIndexedEOyYB1Y(byte[] bArr, an6<? super Integer, ? super axg, ? super axg, axg> an6Var) {
        t08.checkNotNullParameter(bArr, "$this$runningReduceIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        if (bxg.m962isEmptyimpl(bArr)) {
            return t82.emptyList();
        }
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
        ArrayList arrayList = new ArrayList(bxg.m960getSizeimpl(bArr));
        arrayList.add(axg.m796boximpl(bM959getw2LRezQ));
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 1; i < iM960getSizeimpl; i++) {
            bM959getw2LRezQ = an6Var.invoke(Integer.valueOf(i), axg.m796boximpl(bM959getw2LRezQ), axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).m852unboximpl();
            arrayList.add(axg.m796boximpl(bM959getw2LRezQ));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: runningReduceIndexed-aLgx1Fo, reason: not valid java name */
    private static final List<czg> m6187runningReduceIndexedaLgx1Fo(short[] sArr, an6<? super Integer, ? super czg, ? super czg, czg> an6Var) {
        t08.checkNotNullParameter(sArr, "$this$runningReduceIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return t82.emptyList();
        }
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
        ArrayList arrayList = new ArrayList(dzg.m1507getSizeimpl(sArr));
        arrayList.add(czg.m1148boximpl(sM1506getMh2AYeg));
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 1; i < iM1507getSizeimpl; i++) {
            sM1506getMh2AYeg = an6Var.invoke(Integer.valueOf(i), czg.m1148boximpl(sM1506getMh2AYeg), czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).m1204unboximpl();
            arrayList.add(czg.m1148boximpl(sM1506getMh2AYeg));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: runningReduceIndexed-z1zDJgo, reason: not valid java name */
    private static final List<iyg> m6188runningReduceIndexedz1zDJgo(long[] jArr, an6<? super Integer, ? super iyg, ? super iyg, iyg> an6Var) {
        t08.checkNotNullParameter(jArr, "$this$runningReduceIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return t82.emptyList();
        }
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
        ArrayList arrayList = new ArrayList(jyg.m2516getSizeimpl(jArr));
        arrayList.add(iyg.m2341boximpl(jM2515getsVKNKU));
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 1; i < iM2516getSizeimpl; i++) {
            jM2515getsVKNKU = an6Var.invoke(Integer.valueOf(i), iyg.m2341boximpl(jM2515getsVKNKU), iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).m2399unboximpl();
            arrayList.add(iyg.m2341boximpl(jM2515getsVKNKU));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: scan-A8wKCXQ, reason: not valid java name */
    private static final <R> List<R> m6189scanA8wKCXQ(long[] jArr, R r, wm6<? super R, ? super iyg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$scan");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(jyg.m2516getSizeimpl(jArr) + 1);
        arrayList.add(r);
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            r = wm6Var.invoke(r, iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: scan-yXmHNn8, reason: not valid java name */
    private static final <R> List<R> m6190scanyXmHNn8(byte[] bArr, R r, wm6<? super R, ? super axg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$scan");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (bxg.m962isEmptyimpl(bArr)) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(bxg.m960getSizeimpl(bArr) + 1);
        arrayList.add(r);
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            r = wm6Var.invoke(r, axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: scan-zi1B2BA, reason: not valid java name */
    private static final <R> List<R> m6191scanzi1B2BA(int[] iArr, R r, wm6<? super R, ? super qxg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$scan");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(zxg.m6345getSizeimpl(iArr) + 1);
        arrayList.add(r);
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            r = wm6Var.invoke(r, qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: scan-zww5nb8, reason: not valid java name */
    private static final <R> List<R> m6192scanzww5nb8(short[] sArr, R r, wm6<? super R, ? super czg, ? extends R> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$scan");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(dzg.m1507getSizeimpl(sArr) + 1);
        arrayList.add(r);
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            r = wm6Var.invoke(r, czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: scanIndexed-3iWJZGE, reason: not valid java name */
    private static final <R> List<R> m6193scanIndexed3iWJZGE(byte[] bArr, R r, an6<? super Integer, ? super R, ? super axg, ? extends R> an6Var) {
        t08.checkNotNullParameter(bArr, "$this$scanIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        if (bxg.m962isEmptyimpl(bArr)) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(bxg.m960getSizeimpl(bArr) + 1);
        arrayList.add(r);
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            r = an6Var.invoke(Integer.valueOf(i), r, axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: scanIndexed-bzxtMww, reason: not valid java name */
    private static final <R> List<R> m6194scanIndexedbzxtMww(short[] sArr, R r, an6<? super Integer, ? super R, ? super czg, ? extends R> an6Var) {
        t08.checkNotNullParameter(sArr, "$this$scanIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(dzg.m1507getSizeimpl(sArr) + 1);
        arrayList.add(r);
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            r = an6Var.invoke(Integer.valueOf(i), r, czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: scanIndexed-mwnnOCs, reason: not valid java name */
    private static final <R> List<R> m6195scanIndexedmwnnOCs(long[] jArr, R r, an6<? super Integer, ? super R, ? super iyg, ? extends R> an6Var) {
        t08.checkNotNullParameter(jArr, "$this$scanIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(jyg.m2516getSizeimpl(jArr) + 1);
        arrayList.add(r);
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            r = an6Var.invoke(Integer.valueOf(i), r, iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: scanIndexed-yVwIW0Q, reason: not valid java name */
    private static final <R> List<R> m6196scanIndexedyVwIW0Q(int[] iArr, R r, an6<? super Integer, ? super R, ? super qxg, ? extends R> an6Var) {
        t08.checkNotNullParameter(iArr, "$this$scanIndexed");
        t08.checkNotNullParameter(an6Var, "operation");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(zxg.m6345getSizeimpl(iArr) + 1);
        arrayList.add(r);
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            r = an6Var.invoke(Integer.valueOf(i), r, qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: shuffle--ajY-9A, reason: not valid java name */
    public static final void m6197shuffleajY9A(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$shuffle");
        m6198shuffle2D5oskM(iArr, j6d.a);
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: shuffle-2D5oskM, reason: not valid java name */
    public static final void m6198shuffle2D5oskM(@dza int[] iArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(iArr, "$this$shuffle");
        t08.checkNotNullParameter(j6dVar, "random");
        for (int lastIndex = a80.getLastIndex(iArr); lastIndex > 0; lastIndex--) {
            int iNextInt = j6dVar.nextInt(lastIndex + 1);
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, lastIndex);
            zxg.m6349setVXSXFK8(iArr, lastIndex, zxg.m6344getpVg5ArA(iArr, iNextInt));
            zxg.m6349setVXSXFK8(iArr, iNextInt, iM6344getpVg5ArA);
        }
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: shuffle-GBYM_sE, reason: not valid java name */
    public static final void m6199shuffleGBYM_sE(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$shuffle");
        m6202shuffleoSF2wD8(bArr, j6d.a);
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: shuffle-JzugnMA, reason: not valid java name */
    public static final void m6200shuffleJzugnMA(@dza long[] jArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(jArr, "$this$shuffle");
        t08.checkNotNullParameter(j6dVar, "random");
        for (int lastIndex = a80.getLastIndex(jArr); lastIndex > 0; lastIndex--) {
            int iNextInt = j6dVar.nextInt(lastIndex + 1);
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, lastIndex);
            jyg.m2520setk8EXiF4(jArr, lastIndex, jyg.m2515getsVKNKU(jArr, iNextInt));
            jyg.m2520setk8EXiF4(jArr, iNextInt, jM2515getsVKNKU);
        }
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: shuffle-QwZRm1k, reason: not valid java name */
    public static final void m6201shuffleQwZRm1k(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$shuffle");
        m6200shuffleJzugnMA(jArr, j6d.a);
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: shuffle-oSF2wD8, reason: not valid java name */
    public static final void m6202shuffleoSF2wD8(@dza byte[] bArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(bArr, "$this$shuffle");
        t08.checkNotNullParameter(j6dVar, "random");
        for (int lastIndex = a80.getLastIndex(bArr); lastIndex > 0; lastIndex--) {
            int iNextInt = j6dVar.nextInt(lastIndex + 1);
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, lastIndex);
            bxg.m964setVurrAj0(bArr, lastIndex, bxg.m959getw2LRezQ(bArr, iNextInt));
            bxg.m964setVurrAj0(bArr, iNextInt, bM959getw2LRezQ);
        }
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: shuffle-rL5Bavg, reason: not valid java name */
    public static final void m6203shufflerL5Bavg(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$shuffle");
        m6204shuffles5X_as8(sArr, j6d.a);
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: shuffle-s5X_as8, reason: not valid java name */
    public static final void m6204shuffles5X_as8(@dza short[] sArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(sArr, "$this$shuffle");
        t08.checkNotNullParameter(j6dVar, "random");
        for (int lastIndex = a80.getLastIndex(sArr); lastIndex > 0; lastIndex--) {
            int iNextInt = j6dVar.nextInt(lastIndex + 1);
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, lastIndex);
            dzg.m1511set01HTLdE(sArr, lastIndex, dzg.m1506getMh2AYeg(sArr, iNextInt));
            dzg.m1511set01HTLdE(sArr, iNextInt, sM1506getMh2AYeg);
        }
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: single--ajY-9A, reason: not valid java name */
    private static final int m6205singleajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$single");
        return qxg.m4029constructorimpl(a80.single(iArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: single-GBYM_sE, reason: not valid java name */
    private static final byte m6206singleGBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$single");
        return axg.m802constructorimpl(a80.single(bArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: single-JOV_ifY, reason: not valid java name */
    private static final byte m6207singleJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$single");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        axg axgVarM796boximpl = null;
        boolean z = false;
        for (int i = 0; i < iM960getSizeimpl; i++) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            if (gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ)).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                axgVarM796boximpl = axg.m796boximpl(bM959getw2LRezQ);
                z = true;
            }
        }
        if (z) {
            return axgVarM796boximpl.m852unboximpl();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: single-MShoTSo, reason: not valid java name */
    private static final long m6208singleMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$single");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        iyg iygVarM2341boximpl = null;
        boolean z = false;
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            if (gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU)).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                iygVarM2341boximpl = iyg.m2341boximpl(jM2515getsVKNKU);
                z = true;
            }
        }
        if (z) {
            return iygVarM2341boximpl.m2399unboximpl();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: single-QwZRm1k, reason: not valid java name */
    private static final long m6209singleQwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$single");
        return iyg.m2347constructorimpl(a80.single(jArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: single-jgv0xPQ, reason: not valid java name */
    private static final int m6210singlejgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$single");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        qxg qxgVarM4023boximpl = null;
        boolean z = false;
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            if (gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA)).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                qxgVarM4023boximpl = qxg.m4023boximpl(iM6344getpVg5ArA);
                z = true;
            }
        }
        if (z) {
            return qxgVarM4023boximpl.m4081unboximpl();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: single-rL5Bavg, reason: not valid java name */
    private static final short m6211singlerL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$single");
        return czg.m1154constructorimpl(a80.single(sArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: single-xTcfx_M, reason: not valid java name */
    private static final short m6212singlexTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$single");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        czg czgVarM1148boximpl = null;
        boolean z = false;
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            if (gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg)).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                czgVarM1148boximpl = czg.m1148boximpl(sM1506getMh2AYeg);
                z = true;
            }
        }
        if (z) {
            return czgVarM1148boximpl.m1204unboximpl();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @s65
    @nxe(version = "1.3")
    @k1b
    /* JADX INFO: renamed from: singleOrNull--ajY-9A, reason: not valid java name */
    public static final qxg m6213singleOrNullajY9A(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$singleOrNull");
        if (zxg.m6345getSizeimpl(iArr) == 1) {
            return qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0));
        }
        return null;
    }

    @s65
    @nxe(version = "1.3")
    @k1b
    /* JADX INFO: renamed from: singleOrNull-GBYM_sE, reason: not valid java name */
    public static final axg m6214singleOrNullGBYM_sE(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$singleOrNull");
        if (bxg.m960getSizeimpl(bArr) == 1) {
            return axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0));
        }
        return null;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: singleOrNull-JOV_ifY, reason: not valid java name */
    private static final axg m6215singleOrNullJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$singleOrNull");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        axg axgVarM796boximpl = null;
        boolean z = false;
        for (int i = 0; i < iM960getSizeimpl; i++) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            if (gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ)).booleanValue()) {
                if (z) {
                    return null;
                }
                axgVarM796boximpl = axg.m796boximpl(bM959getw2LRezQ);
                z = true;
            }
        }
        if (z) {
            return axgVarM796boximpl;
        }
        return null;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: singleOrNull-MShoTSo, reason: not valid java name */
    private static final iyg m6216singleOrNullMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$singleOrNull");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        iyg iygVarM2341boximpl = null;
        boolean z = false;
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            if (gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU)).booleanValue()) {
                if (z) {
                    return null;
                }
                iygVarM2341boximpl = iyg.m2341boximpl(jM2515getsVKNKU);
                z = true;
            }
        }
        if (z) {
            return iygVarM2341boximpl;
        }
        return null;
    }

    @s65
    @nxe(version = "1.3")
    @k1b
    /* JADX INFO: renamed from: singleOrNull-QwZRm1k, reason: not valid java name */
    public static final iyg m6217singleOrNullQwZRm1k(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$singleOrNull");
        if (jyg.m2516getSizeimpl(jArr) == 1) {
            return iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0));
        }
        return null;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: singleOrNull-jgv0xPQ, reason: not valid java name */
    private static final qxg m6218singleOrNulljgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$singleOrNull");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        qxg qxgVarM4023boximpl = null;
        boolean z = false;
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            if (gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA)).booleanValue()) {
                if (z) {
                    return null;
                }
                qxgVarM4023boximpl = qxg.m4023boximpl(iM6344getpVg5ArA);
                z = true;
            }
        }
        if (z) {
            return qxgVarM4023boximpl;
        }
        return null;
    }

    @s65
    @nxe(version = "1.3")
    @k1b
    /* JADX INFO: renamed from: singleOrNull-rL5Bavg, reason: not valid java name */
    public static final czg m6219singleOrNullrL5Bavg(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$singleOrNull");
        if (dzg.m1507getSizeimpl(sArr) == 1) {
            return czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0));
        }
        return null;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: singleOrNull-xTcfx_M, reason: not valid java name */
    private static final czg m6220singleOrNullxTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$singleOrNull");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        czg czgVarM1148boximpl = null;
        boolean z = false;
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            if (gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg)).booleanValue()) {
                if (z) {
                    return null;
                }
                czgVarM1148boximpl = czg.m1148boximpl(sM1506getMh2AYeg);
                z = true;
            }
        }
        if (z) {
            return czgVarM1148boximpl;
        }
        return null;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: slice-F7u83W8, reason: not valid java name */
    public static final List<iyg> m6221sliceF7u83W8(@dza long[] jArr, @dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(jArr, "$this$slice");
        t08.checkNotNullParameter(iterable, "indices");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, it.next().intValue())));
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: slice-HwE9HBo, reason: not valid java name */
    public static final List<qxg> m6222sliceHwE9HBo(@dza int[] iArr, @dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(iArr, "$this$slice");
        t08.checkNotNullParameter(iterable, "indices");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, it.next().intValue())));
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: slice-JGPC0-M, reason: not valid java name */
    public static final List<czg> m6223sliceJGPC0M(@dza short[] sArr, @dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(sArr, "$this$slice");
        t08.checkNotNullParameter(iterable, "indices");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, it.next().intValue())));
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: slice-JQknh5Q, reason: not valid java name */
    public static final List<axg> m6224sliceJQknh5Q(@dza byte[] bArr, @dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(bArr, "$this$slice");
        t08.checkNotNullParameter(iterable, "indices");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, it.next().intValue())));
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: slice-Q6IL4kU, reason: not valid java name */
    public static final List<czg> m6225sliceQ6IL4kU(@dza short[] sArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(sArr, "$this$slice");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? t82.emptyList() : uwg.m4715asListrL5Bavg(dzg.m1501constructorimpl(q70.copyOfRange(sArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1)));
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: slice-ZRhS8yI, reason: not valid java name */
    public static final List<iyg> m6226sliceZRhS8yI(@dza long[] jArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(jArr, "$this$slice");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? t82.emptyList() : uwg.m4714asListQwZRm1k(jyg.m2510constructorimpl(q70.copyOfRange(jArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1)));
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: slice-c0bezYM, reason: not valid java name */
    public static final List<axg> m6227slicec0bezYM(@dza byte[] bArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(bArr, "$this$slice");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? t82.emptyList() : uwg.m4713asListGBYM_sE(bxg.m954constructorimpl(q70.copyOfRange(bArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1)));
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: slice-tAntMlw, reason: not valid java name */
    public static final List<qxg> m6228slicetAntMlw(@dza int[] iArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(iArr, "$this$slice");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? t82.emptyList() : uwg.m4712asListajY9A(zxg.m6339constructorimpl(q70.copyOfRange(iArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1)));
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sliceArray-CFIt9YE, reason: not valid java name */
    public static final int[] m6229sliceArrayCFIt9YE(@dza int[] iArr, @dza Collection<Integer> collection) {
        t08.checkNotNullParameter(iArr, "$this$sliceArray");
        t08.checkNotNullParameter(collection, "indices");
        return zxg.m6339constructorimpl(a80.sliceArray(iArr, collection));
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sliceArray-Q6IL4kU, reason: not valid java name */
    public static final short[] m6230sliceArrayQ6IL4kU(@dza short[] sArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(sArr, "$this$sliceArray");
        t08.checkNotNullParameter(lu7Var, "indices");
        return dzg.m1501constructorimpl(a80.sliceArray(sArr, lu7Var));
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sliceArray-ZRhS8yI, reason: not valid java name */
    public static final long[] m6231sliceArrayZRhS8yI(@dza long[] jArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(jArr, "$this$sliceArray");
        t08.checkNotNullParameter(lu7Var, "indices");
        return jyg.m2510constructorimpl(a80.sliceArray(jArr, lu7Var));
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sliceArray-c0bezYM, reason: not valid java name */
    public static final byte[] m6232sliceArrayc0bezYM(@dza byte[] bArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(bArr, "$this$sliceArray");
        t08.checkNotNullParameter(lu7Var, "indices");
        return bxg.m954constructorimpl(a80.sliceArray(bArr, lu7Var));
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sliceArray-kzHmqpY, reason: not valid java name */
    public static final long[] m6233sliceArraykzHmqpY(@dza long[] jArr, @dza Collection<Integer> collection) {
        t08.checkNotNullParameter(jArr, "$this$sliceArray");
        t08.checkNotNullParameter(collection, "indices");
        return jyg.m2510constructorimpl(a80.sliceArray(jArr, collection));
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sliceArray-ojwP5H8, reason: not valid java name */
    public static final short[] m6234sliceArrayojwP5H8(@dza short[] sArr, @dza Collection<Integer> collection) {
        t08.checkNotNullParameter(sArr, "$this$sliceArray");
        t08.checkNotNullParameter(collection, "indices");
        return dzg.m1501constructorimpl(a80.sliceArray(sArr, collection));
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sliceArray-tAntMlw, reason: not valid java name */
    public static final int[] m6235sliceArraytAntMlw(@dza int[] iArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(iArr, "$this$sliceArray");
        t08.checkNotNullParameter(lu7Var, "indices");
        return zxg.m6339constructorimpl(a80.sliceArray(iArr, lu7Var));
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sliceArray-xo_DsdI, reason: not valid java name */
    public static final byte[] m6236sliceArrayxo_DsdI(@dza byte[] bArr, @dza Collection<Integer> collection) {
        t08.checkNotNullParameter(bArr, "$this$sliceArray");
        t08.checkNotNullParameter(collection, "indices");
        return bxg.m954constructorimpl(a80.sliceArray(bArr, collection));
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sort--ajY-9A, reason: not valid java name */
    public static final void m6237sortajY9A(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$sort");
        if (zxg.m6345getSizeimpl(iArr) > 1) {
            swg.m4453sortArrayoBK06Vg(iArr, 0, zxg.m6345getSizeimpl(iArr));
        }
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: sort--nroSd4, reason: not valid java name */
    public static final void m6238sortnroSd4(@dza long[] jArr, int i, int i2) {
        t08.checkNotNullParameter(jArr, "$this$sort");
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, jyg.m2516getSizeimpl(jArr));
        if (i < i2 - 1) {
            swg.m4450sortArraynroSd4(jArr, i, i2);
        }
    }

    /* JADX INFO: renamed from: sort--nroSd4$default, reason: not valid java name */
    public static /* synthetic */ void m6239sortnroSd4$default(long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = jyg.m2516getSizeimpl(jArr);
        }
        m6238sortnroSd4(jArr, i, i2);
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: sort-4UcCI2c, reason: not valid java name */
    public static final void m6240sort4UcCI2c(@dza byte[] bArr, int i, int i2) {
        t08.checkNotNullParameter(bArr, "$this$sort");
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, bxg.m960getSizeimpl(bArr));
        if (i < i2 - 1) {
            swg.m4451sortArray4UcCI2c(bArr, i, i2);
        }
    }

    /* JADX INFO: renamed from: sort-4UcCI2c$default, reason: not valid java name */
    public static /* synthetic */ void m6241sort4UcCI2c$default(byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = bxg.m960getSizeimpl(bArr);
        }
        m6240sort4UcCI2c(bArr, i, i2);
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: sort-Aa5vz7o, reason: not valid java name */
    public static final void m6242sortAa5vz7o(@dza short[] sArr, int i, int i2) {
        t08.checkNotNullParameter(sArr, "$this$sort");
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, dzg.m1507getSizeimpl(sArr));
        if (i < i2 - 1) {
            swg.m4452sortArrayAa5vz7o(sArr, i, i2);
        }
    }

    /* JADX INFO: renamed from: sort-Aa5vz7o$default, reason: not valid java name */
    public static /* synthetic */ void m6243sortAa5vz7o$default(short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = dzg.m1507getSizeimpl(sArr);
        }
        m6242sortAa5vz7o(sArr, i, i2);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sort-GBYM_sE, reason: not valid java name */
    public static final void m6244sortGBYM_sE(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$sort");
        if (bxg.m960getSizeimpl(bArr) > 1) {
            swg.m4451sortArray4UcCI2c(bArr, 0, bxg.m960getSizeimpl(bArr));
        }
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sort-QwZRm1k, reason: not valid java name */
    public static final void m6245sortQwZRm1k(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$sort");
        if (jyg.m2516getSizeimpl(jArr) > 1) {
            swg.m4450sortArraynroSd4(jArr, 0, jyg.m2516getSizeimpl(jArr));
        }
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: sort-oBK06Vg, reason: not valid java name */
    public static final void m6246sortoBK06Vg(@dza int[] iArr, int i, int i2) {
        t08.checkNotNullParameter(iArr, "$this$sort");
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, zxg.m6345getSizeimpl(iArr));
        if (i < i2 - 1) {
            swg.m4453sortArrayoBK06Vg(iArr, i, i2);
        }
    }

    /* JADX INFO: renamed from: sort-oBK06Vg$default, reason: not valid java name */
    public static /* synthetic */ void m6247sortoBK06Vg$default(int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = zxg.m6345getSizeimpl(iArr);
        }
        m6246sortoBK06Vg(iArr, i, i2);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sort-rL5Bavg, reason: not valid java name */
    public static final void m6248sortrL5Bavg(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$sort");
        if (dzg.m1507getSizeimpl(sArr) > 1) {
            swg.m4452sortArrayAa5vz7o(sArr, 0, dzg.m1507getSizeimpl(sArr));
        }
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sortDescending--ajY-9A, reason: not valid java name */
    public static final void m6249sortDescendingajY9A(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$sortDescending");
        if (zxg.m6345getSizeimpl(iArr) > 1) {
            m6237sortajY9A(iArr);
            a80.reverse(iArr);
        }
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: sortDescending--nroSd4, reason: not valid java name */
    public static final void m6250sortDescendingnroSd4(@dza long[] jArr, int i, int i2) {
        t08.checkNotNullParameter(jArr, "$this$sortDescending");
        m6238sortnroSd4(jArr, i, i2);
        a80.reverse(jArr, i, i2);
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: sortDescending-4UcCI2c, reason: not valid java name */
    public static final void m6251sortDescending4UcCI2c(@dza byte[] bArr, int i, int i2) {
        t08.checkNotNullParameter(bArr, "$this$sortDescending");
        m6240sort4UcCI2c(bArr, i, i2);
        a80.reverse(bArr, i, i2);
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: sortDescending-Aa5vz7o, reason: not valid java name */
    public static final void m6252sortDescendingAa5vz7o(@dza short[] sArr, int i, int i2) {
        t08.checkNotNullParameter(sArr, "$this$sortDescending");
        m6242sortAa5vz7o(sArr, i, i2);
        a80.reverse(sArr, i, i2);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sortDescending-GBYM_sE, reason: not valid java name */
    public static final void m6253sortDescendingGBYM_sE(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$sortDescending");
        if (bxg.m960getSizeimpl(bArr) > 1) {
            m6244sortGBYM_sE(bArr);
            a80.reverse(bArr);
        }
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sortDescending-QwZRm1k, reason: not valid java name */
    public static final void m6254sortDescendingQwZRm1k(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$sortDescending");
        if (jyg.m2516getSizeimpl(jArr) > 1) {
            m6245sortQwZRm1k(jArr);
            a80.reverse(jArr);
        }
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: sortDescending-oBK06Vg, reason: not valid java name */
    public static final void m6255sortDescendingoBK06Vg(@dza int[] iArr, int i, int i2) {
        t08.checkNotNullParameter(iArr, "$this$sortDescending");
        m6246sortoBK06Vg(iArr, i, i2);
        a80.reverse(iArr, i, i2);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sortDescending-rL5Bavg, reason: not valid java name */
    public static final void m6256sortDescendingrL5Bavg(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$sortDescending");
        if (dzg.m1507getSizeimpl(sArr) > 1) {
            m6248sortrL5Bavg(sArr);
            a80.reverse(sArr);
        }
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sorted--ajY-9A, reason: not valid java name */
    public static final List<qxg> m6257sortedajY9A(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$sorted");
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        int[] iArrM6339constructorimpl = zxg.m6339constructorimpl(iArrCopyOf);
        m6237sortajY9A(iArrM6339constructorimpl);
        return uwg.m4712asListajY9A(iArrM6339constructorimpl);
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sorted-GBYM_sE, reason: not valid java name */
    public static final List<axg> m6258sortedGBYM_sE(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$sorted");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        byte[] bArrM954constructorimpl = bxg.m954constructorimpl(bArrCopyOf);
        m6244sortGBYM_sE(bArrM954constructorimpl);
        return uwg.m4713asListGBYM_sE(bArrM954constructorimpl);
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sorted-QwZRm1k, reason: not valid java name */
    public static final List<iyg> m6259sortedQwZRm1k(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$sorted");
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        long[] jArrM2510constructorimpl = jyg.m2510constructorimpl(jArrCopyOf);
        m6245sortQwZRm1k(jArrM2510constructorimpl);
        return uwg.m4714asListQwZRm1k(jArrM2510constructorimpl);
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sorted-rL5Bavg, reason: not valid java name */
    public static final List<czg> m6260sortedrL5Bavg(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$sorted");
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        t08.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        short[] sArrM1501constructorimpl = dzg.m1501constructorimpl(sArrCopyOf);
        m6248sortrL5Bavg(sArrM1501constructorimpl);
        return uwg.m4715asListrL5Bavg(sArrM1501constructorimpl);
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sortedArray--ajY-9A, reason: not valid java name */
    public static final int[] m6261sortedArrayajY9A(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$sortedArray");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return iArr;
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        int[] iArrM6339constructorimpl = zxg.m6339constructorimpl(iArrCopyOf);
        m6237sortajY9A(iArrM6339constructorimpl);
        return iArrM6339constructorimpl;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sortedArray-GBYM_sE, reason: not valid java name */
    public static final byte[] m6262sortedArrayGBYM_sE(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$sortedArray");
        if (bxg.m962isEmptyimpl(bArr)) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        byte[] bArrM954constructorimpl = bxg.m954constructorimpl(bArrCopyOf);
        m6244sortGBYM_sE(bArrM954constructorimpl);
        return bArrM954constructorimpl;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sortedArray-QwZRm1k, reason: not valid java name */
    public static final long[] m6263sortedArrayQwZRm1k(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$sortedArray");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return jArr;
        }
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        long[] jArrM2510constructorimpl = jyg.m2510constructorimpl(jArrCopyOf);
        m6245sortQwZRm1k(jArrM2510constructorimpl);
        return jArrM2510constructorimpl;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sortedArray-rL5Bavg, reason: not valid java name */
    public static final short[] m6264sortedArrayrL5Bavg(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$sortedArray");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return sArr;
        }
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        t08.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        short[] sArrM1501constructorimpl = dzg.m1501constructorimpl(sArrCopyOf);
        m6248sortrL5Bavg(sArrM1501constructorimpl);
        return sArrM1501constructorimpl;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sortedArrayDescending--ajY-9A, reason: not valid java name */
    public static final int[] m6265sortedArrayDescendingajY9A(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$sortedArrayDescending");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return iArr;
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        int[] iArrM6339constructorimpl = zxg.m6339constructorimpl(iArrCopyOf);
        m6249sortDescendingajY9A(iArrM6339constructorimpl);
        return iArrM6339constructorimpl;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sortedArrayDescending-GBYM_sE, reason: not valid java name */
    public static final byte[] m6266sortedArrayDescendingGBYM_sE(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$sortedArrayDescending");
        if (bxg.m962isEmptyimpl(bArr)) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        byte[] bArrM954constructorimpl = bxg.m954constructorimpl(bArrCopyOf);
        m6253sortDescendingGBYM_sE(bArrM954constructorimpl);
        return bArrM954constructorimpl;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sortedArrayDescending-QwZRm1k, reason: not valid java name */
    public static final long[] m6267sortedArrayDescendingQwZRm1k(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$sortedArrayDescending");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return jArr;
        }
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        long[] jArrM2510constructorimpl = jyg.m2510constructorimpl(jArrCopyOf);
        m6254sortDescendingQwZRm1k(jArrM2510constructorimpl);
        return jArrM2510constructorimpl;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sortedArrayDescending-rL5Bavg, reason: not valid java name */
    public static final short[] m6268sortedArrayDescendingrL5Bavg(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$sortedArrayDescending");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return sArr;
        }
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        t08.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        short[] sArrM1501constructorimpl = dzg.m1501constructorimpl(sArrCopyOf);
        m6256sortDescendingrL5Bavg(sArrM1501constructorimpl);
        return sArrM1501constructorimpl;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sortedDescending--ajY-9A, reason: not valid java name */
    public static final List<qxg> m6269sortedDescendingajY9A(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$sortedDescending");
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        int[] iArrM6339constructorimpl = zxg.m6339constructorimpl(iArrCopyOf);
        m6237sortajY9A(iArrM6339constructorimpl);
        return m6165reversedajY9A(iArrM6339constructorimpl);
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sortedDescending-GBYM_sE, reason: not valid java name */
    public static final List<axg> m6270sortedDescendingGBYM_sE(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$sortedDescending");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        byte[] bArrM954constructorimpl = bxg.m954constructorimpl(bArrCopyOf);
        m6244sortGBYM_sE(bArrM954constructorimpl);
        return m6166reversedGBYM_sE(bArrM954constructorimpl);
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sortedDescending-QwZRm1k, reason: not valid java name */
    public static final List<iyg> m6271sortedDescendingQwZRm1k(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$sortedDescending");
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        long[] jArrM2510constructorimpl = jyg.m2510constructorimpl(jArrCopyOf);
        m6245sortQwZRm1k(jArrM2510constructorimpl);
        return m6167reversedQwZRm1k(jArrM2510constructorimpl);
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sortedDescending-rL5Bavg, reason: not valid java name */
    public static final List<czg> m6272sortedDescendingrL5Bavg(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$sortedDescending");
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        t08.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        short[] sArrM1501constructorimpl = dzg.m1501constructorimpl(sArrCopyOf);
        m6248sortrL5Bavg(sArrM1501constructorimpl);
        return m6168reversedrL5Bavg(sArrM1501constructorimpl);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sum--ajY-9A, reason: not valid java name */
    private static final int m6273sumajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$sum");
        return qxg.m4029constructorimpl(a80.sum(iArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sum-GBYM_sE, reason: not valid java name */
    private static final int m6274sumGBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$sum");
        int iM4029constructorimpl = qxg.m4029constructorimpl(0);
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + qxg.m4029constructorimpl(bxg.m959getw2LRezQ(bArr, i) & 255));
        }
        return iM4029constructorimpl;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sum-QwZRm1k, reason: not valid java name */
    private static final long m6275sumQwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$sum");
        return iyg.m2347constructorimpl(a80.sum(jArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: sum-rL5Bavg, reason: not valid java name */
    private static final int m6276sumrL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$sum");
        int iM4029constructorimpl = qxg.m4029constructorimpl(0);
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + qxg.m4029constructorimpl(dzg.m1506getMh2AYeg(sArr, i) & czg.d));
        }
        return iM4029constructorimpl;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @s65
    @bq7
    @nxe(version = "1.3")
    @tz3(warningSince = "1.5")
    /* JADX INFO: renamed from: sumBy-JOV_ifY, reason: not valid java name */
    private static final int m6277sumByJOV_ifY(byte[] bArr, gm6<? super axg, qxg> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$sumBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        int iM4029constructorimpl = 0;
        for (int i = 0; i < iM960getSizeimpl; i++) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @s65
    @bq7
    @nxe(version = "1.3")
    @tz3(warningSince = "1.5")
    /* JADX INFO: renamed from: sumBy-MShoTSo, reason: not valid java name */
    private static final int m6278sumByMShoTSo(long[] jArr, gm6<? super iyg, qxg> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$sumBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        int iM4029constructorimpl = 0;
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @s65
    @bq7
    @nxe(version = "1.3")
    @tz3(warningSince = "1.5")
    /* JADX INFO: renamed from: sumBy-jgv0xPQ, reason: not valid java name */
    private static final int m6279sumByjgv0xPQ(int[] iArr, gm6<? super qxg, qxg> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$sumBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        int iM4029constructorimpl = 0;
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @s65
    @bq7
    @nxe(version = "1.3")
    @tz3(warningSince = "1.5")
    /* JADX INFO: renamed from: sumBy-xTcfx_M, reason: not valid java name */
    private static final int m6280sumByxTcfx_M(short[] sArr, gm6<? super czg, qxg> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$sumBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        int iM4029constructorimpl = 0;
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @s65
    @bq7
    @nxe(version = "1.3")
    @tz3(warningSince = "1.5")
    /* JADX INFO: renamed from: sumByDouble-JOV_ifY, reason: not valid java name */
    private static final double m6281sumByDoubleJOV_ifY(byte[] bArr, gm6<? super axg, Double> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$sumByDouble");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iM960getSizeimpl; i++) {
            dDoubleValue += gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @s65
    @bq7
    @nxe(version = "1.3")
    @tz3(warningSince = "1.5")
    /* JADX INFO: renamed from: sumByDouble-MShoTSo, reason: not valid java name */
    private static final double m6282sumByDoubleMShoTSo(long[] jArr, gm6<? super iyg, Double> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$sumByDouble");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            dDoubleValue += gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @s65
    @bq7
    @nxe(version = "1.3")
    @tz3(warningSince = "1.5")
    /* JADX INFO: renamed from: sumByDouble-jgv0xPQ, reason: not valid java name */
    private static final double m6283sumByDoublejgv0xPQ(int[] iArr, gm6<? super qxg, Double> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$sumByDouble");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            dDoubleValue += gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @s65
    @bq7
    @nxe(version = "1.3")
    @tz3(warningSince = "1.5")
    /* JADX INFO: renamed from: sumByDouble-xTcfx_M, reason: not valid java name */
    private static final double m6284sumByDoublexTcfx_M(short[] sArr, gm6<? super czg, Double> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$sumByDouble");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            dDoubleValue += gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfDouble")
    @nxe(version = "1.4")
    private static final double sumOfDouble(int[] iArr, gm6<? super qxg, Double> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            dDoubleValue += gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfInt")
    @nxe(version = "1.4")
    private static final int sumOfInt(int[] iArr, gm6<? super qxg, Integer> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        int iIntValue = 0;
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            iIntValue += gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).intValue();
        }
        return iIntValue;
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfLong")
    @nxe(version = "1.4")
    private static final long sumOfLong(int[] iArr, gm6<? super qxg, Long> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        long jLongValue = 0;
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            jLongValue += gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).longValue();
        }
        return jLongValue;
    }

    @fb8(name = "sumOfUByte")
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final int sumOfUByte(@dza axg[] axgVarArr) {
        t08.checkNotNullParameter(axgVarArr, "<this>");
        int iM4029constructorimpl = 0;
        for (axg axgVar : axgVarArr) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + qxg.m4029constructorimpl(axgVar.m852unboximpl() & 255));
        }
        return iM4029constructorimpl;
    }

    @ysb
    @s65
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfUInt")
    @nxe(version = "1.5")
    private static final int sumOfUInt(int[] iArr, gm6<? super qxg, qxg> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM4029constructorimpl = qxg.m4029constructorimpl(0);
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @ysb
    @s65
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfULong")
    @nxe(version = "1.5")
    private static final long sumOfULong(int[] iArr, gm6<? super qxg, iyg> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jM2347constructorimpl = iyg.m2347constructorimpl(0L);
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @fb8(name = "sumOfUShort")
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final int sumOfUShort(@dza czg[] czgVarArr) {
        t08.checkNotNullParameter(czgVarArr, "<this>");
        int iM4029constructorimpl = 0;
        for (czg czgVar : czgVarArr) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + qxg.m4029constructorimpl(czgVar.m1204unboximpl() & czg.d));
        }
        return iM4029constructorimpl;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: take-PpDY95g, reason: not valid java name */
    public static final List<axg> m6285takePpDY95g(@dza byte[] bArr, int i) {
        t08.checkNotNullParameter(bArr, "$this$take");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return t82.emptyList();
        }
        if (i >= bxg.m960getSizeimpl(bArr)) {
            return d92.toList(bxg.m952boximpl(bArr));
        }
        if (i == 1) {
            return s82.listOf(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0)));
        }
        ArrayList arrayList = new ArrayList(i);
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        int i2 = 0;
        for (int i3 = 0; i3 < iM960getSizeimpl; i3++) {
            arrayList.add(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i3)));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: take-nggk6HY, reason: not valid java name */
    public static final List<czg> m6286takenggk6HY(@dza short[] sArr, int i) {
        t08.checkNotNullParameter(sArr, "$this$take");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return t82.emptyList();
        }
        if (i >= dzg.m1507getSizeimpl(sArr)) {
            return d92.toList(dzg.m1499boximpl(sArr));
        }
        if (i == 1) {
            return s82.listOf(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0)));
        }
        ArrayList arrayList = new ArrayList(i);
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        int i2 = 0;
        for (int i3 = 0; i3 < iM1507getSizeimpl; i3++) {
            arrayList.add(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i3)));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: take-qFRl0hI, reason: not valid java name */
    public static final List<qxg> m6287takeqFRl0hI(@dza int[] iArr, int i) {
        t08.checkNotNullParameter(iArr, "$this$take");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return t82.emptyList();
        }
        if (i >= zxg.m6345getSizeimpl(iArr)) {
            return d92.toList(zxg.m6337boximpl(iArr));
        }
        if (i == 1) {
            return s82.listOf(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0)));
        }
        ArrayList arrayList = new ArrayList(i);
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        int i2 = 0;
        for (int i3 = 0; i3 < iM6345getSizeimpl; i3++) {
            arrayList.add(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i3)));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: take-r7IrZao, reason: not valid java name */
    public static final List<iyg> m6288taker7IrZao(@dza long[] jArr, int i) {
        t08.checkNotNullParameter(jArr, "$this$take");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return t82.emptyList();
        }
        if (i >= jyg.m2516getSizeimpl(jArr)) {
            return d92.toList(jyg.m2508boximpl(jArr));
        }
        if (i == 1) {
            return s82.listOf(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0)));
        }
        ArrayList arrayList = new ArrayList(i);
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        int i2 = 0;
        for (int i3 = 0; i3 < iM2516getSizeimpl; i3++) {
            arrayList.add(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i3)));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: takeLast-PpDY95g, reason: not valid java name */
    public static final List<axg> m6289takeLastPpDY95g(@dza byte[] bArr, int i) {
        t08.checkNotNullParameter(bArr, "$this$takeLast");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return t82.emptyList();
        }
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        if (i >= iM960getSizeimpl) {
            return d92.toList(bxg.m952boximpl(bArr));
        }
        if (i == 1) {
            return s82.listOf(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, iM960getSizeimpl - 1)));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = iM960getSizeimpl - i; i2 < iM960getSizeimpl; i2++) {
            arrayList.add(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i2)));
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: takeLast-nggk6HY, reason: not valid java name */
    public static final List<czg> m6290takeLastnggk6HY(@dza short[] sArr, int i) {
        t08.checkNotNullParameter(sArr, "$this$takeLast");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return t82.emptyList();
        }
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        if (i >= iM1507getSizeimpl) {
            return d92.toList(dzg.m1499boximpl(sArr));
        }
        if (i == 1) {
            return s82.listOf(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, iM1507getSizeimpl - 1)));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = iM1507getSizeimpl - i; i2 < iM1507getSizeimpl; i2++) {
            arrayList.add(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i2)));
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: takeLast-qFRl0hI, reason: not valid java name */
    public static final List<qxg> m6291takeLastqFRl0hI(@dza int[] iArr, int i) {
        t08.checkNotNullParameter(iArr, "$this$takeLast");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return t82.emptyList();
        }
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        if (i >= iM6345getSizeimpl) {
            return d92.toList(zxg.m6337boximpl(iArr));
        }
        if (i == 1) {
            return s82.listOf(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, iM6345getSizeimpl - 1)));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = iM6345getSizeimpl - i; i2 < iM6345getSizeimpl; i2++) {
            arrayList.add(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i2)));
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: takeLast-r7IrZao, reason: not valid java name */
    public static final List<iyg> m6292takeLastr7IrZao(@dza long[] jArr, int i) {
        t08.checkNotNullParameter(jArr, "$this$takeLast");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return t82.emptyList();
        }
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        if (i >= iM2516getSizeimpl) {
            return d92.toList(jyg.m2508boximpl(jArr));
        }
        if (i == 1) {
            return s82.listOf(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, iM2516getSizeimpl - 1)));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = iM2516getSizeimpl - i; i2 < iM2516getSizeimpl; i2++) {
            arrayList.add(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i2)));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: takeLastWhile-JOV_ifY, reason: not valid java name */
    private static final List<axg> m6293takeLastWhileJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$takeLastWhile");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = a80.getLastIndex(bArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, lastIndex))).booleanValue()) {
                return m5761dropPpDY95g(bArr, lastIndex + 1);
            }
        }
        return d92.toList(bxg.m952boximpl(bArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: takeLastWhile-MShoTSo, reason: not valid java name */
    private static final List<iyg> m6294takeLastWhileMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$takeLastWhile");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = a80.getLastIndex(jArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, lastIndex))).booleanValue()) {
                return m5764dropr7IrZao(jArr, lastIndex + 1);
            }
        }
        return d92.toList(jyg.m2508boximpl(jArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: takeLastWhile-jgv0xPQ, reason: not valid java name */
    private static final List<qxg> m6295takeLastWhilejgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$takeLastWhile");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = a80.getLastIndex(iArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, lastIndex))).booleanValue()) {
                return m5763dropqFRl0hI(iArr, lastIndex + 1);
            }
        }
        return d92.toList(zxg.m6337boximpl(iArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: takeLastWhile-xTcfx_M, reason: not valid java name */
    private static final List<czg> m6296takeLastWhilexTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$takeLastWhile");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = a80.getLastIndex(sArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, lastIndex))).booleanValue()) {
                return m5762dropnggk6HY(sArr, lastIndex + 1);
            }
        }
        return d92.toList(dzg.m1499boximpl(sArr));
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: takeWhile-JOV_ifY, reason: not valid java name */
    private static final List<axg> m6297takeWhileJOV_ifY(byte[] bArr, gm6<? super axg, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$takeWhile");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            if (!gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ)).booleanValue()) {
                break;
            }
            arrayList.add(axg.m796boximpl(bM959getw2LRezQ));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: takeWhile-MShoTSo, reason: not valid java name */
    private static final List<iyg> m6298takeWhileMShoTSo(long[] jArr, gm6<? super iyg, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$takeWhile");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            if (!gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU)).booleanValue()) {
                break;
            }
            arrayList.add(iyg.m2341boximpl(jM2515getsVKNKU));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: takeWhile-jgv0xPQ, reason: not valid java name */
    private static final List<qxg> m6299takeWhilejgv0xPQ(int[] iArr, gm6<? super qxg, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$takeWhile");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            if (!gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA)).booleanValue()) {
                break;
            }
            arrayList.add(qxg.m4023boximpl(iM6344getpVg5ArA));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: takeWhile-xTcfx_M, reason: not valid java name */
    private static final List<czg> m6300takeWhilexTcfx_M(short[] sArr, gm6<? super czg, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$takeWhile");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            if (!gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg)).booleanValue()) {
                break;
            }
            arrayList.add(czg.m1148boximpl(sM1506getMh2AYeg));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: toByteArray-GBYM_sE, reason: not valid java name */
    private static final byte[] m6301toByteArrayGBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$toByteArray");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: toIntArray--ajY-9A, reason: not valid java name */
    private static final int[] m6302toIntArrayajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$toIntArray");
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: toLongArray-QwZRm1k, reason: not valid java name */
    private static final long[] m6303toLongArrayQwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$toLongArray");
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: toShortArray-rL5Bavg, reason: not valid java name */
    private static final short[] m6304toShortArrayrL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$toShortArray");
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        t08.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: toTypedArray--ajY-9A, reason: not valid java name */
    public static final qxg[] m6305toTypedArrayajY9A(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$toTypedArray");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        qxg[] qxgVarArr = new qxg[iM6345getSizeimpl];
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            qxgVarArr[i] = qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i));
        }
        return qxgVarArr;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: toTypedArray-GBYM_sE, reason: not valid java name */
    public static final axg[] m6306toTypedArrayGBYM_sE(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$toTypedArray");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        axg[] axgVarArr = new axg[iM960getSizeimpl];
        for (int i = 0; i < iM960getSizeimpl; i++) {
            axgVarArr[i] = axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i));
        }
        return axgVarArr;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: toTypedArray-QwZRm1k, reason: not valid java name */
    public static final iyg[] m6307toTypedArrayQwZRm1k(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$toTypedArray");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        iyg[] iygVarArr = new iyg[iM2516getSizeimpl];
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            iygVarArr[i] = iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i));
        }
        return iygVarArr;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: toTypedArray-rL5Bavg, reason: not valid java name */
    public static final czg[] m6308toTypedArrayrL5Bavg(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$toTypedArray");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        czg[] czgVarArr = new czg[iM1507getSizeimpl];
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            czgVarArr[i] = czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i));
        }
        return czgVarArr;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    public static final byte[] toUByteArray(@dza axg[] axgVarArr) {
        t08.checkNotNullParameter(axgVarArr, "<this>");
        int length = axgVarArr.length;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = axgVarArr[i].m852unboximpl();
        }
        return bxg.m954constructorimpl(bArr);
    }

    @s65
    @dza
    @nxe(version = "1.3")
    public static final int[] toUIntArray(@dza qxg[] qxgVarArr) {
        t08.checkNotNullParameter(qxgVarArr, "<this>");
        int length = qxgVarArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = qxgVarArr[i].m4081unboximpl();
        }
        return zxg.m6339constructorimpl(iArr);
    }

    @s65
    @dza
    @nxe(version = "1.3")
    public static final long[] toULongArray(@dza iyg[] iygVarArr) {
        t08.checkNotNullParameter(iygVarArr, "<this>");
        int length = iygVarArr.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            jArr[i] = iygVarArr[i].m2399unboximpl();
        }
        return jyg.m2510constructorimpl(jArr);
    }

    @s65
    @dza
    @nxe(version = "1.3")
    public static final short[] toUShortArray(@dza czg[] czgVarArr) {
        t08.checkNotNullParameter(czgVarArr, "<this>");
        int length = czgVarArr.length;
        short[] sArr = new short[length];
        for (int i = 0; i < length; i++) {
            sArr[i] = czgVarArr[i].m1204unboximpl();
        }
        return dzg.m1501constructorimpl(sArr);
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: withIndex--ajY-9A, reason: not valid java name */
    public static final Iterable<zn7<qxg>> m6309withIndexajY9A(@dza final int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$withIndex");
        return new ao7(new dm6() { // from class: vwg
            @Override // defpackage.dm6
            public final Object invoke() {
                return zxg.m6348iteratorimpl(iArr);
            }
        });
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: withIndex-GBYM_sE, reason: not valid java name */
    public static final Iterable<zn7<axg>> m6310withIndexGBYM_sE(@dza final byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$withIndex");
        return new ao7(new dm6() { // from class: xwg
            @Override // defpackage.dm6
            public final Object invoke() {
                return bxg.m963iteratorimpl(bArr);
            }
        });
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: withIndex-QwZRm1k, reason: not valid java name */
    public static final Iterable<zn7<iyg>> m6311withIndexQwZRm1k(@dza final long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$withIndex");
        return new ao7(new dm6() { // from class: wwg
            @Override // defpackage.dm6
            public final Object invoke() {
                return jyg.m2519iteratorimpl(jArr);
            }
        });
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: withIndex-rL5Bavg, reason: not valid java name */
    public static final Iterable<zn7<czg>> m6312withIndexrL5Bavg(@dza final short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$withIndex");
        return new ao7(new dm6() { // from class: ywg
            @Override // defpackage.dm6
            public final Object invoke() {
                return dzg.m1510iteratorimpl(sArr);
            }
        });
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-7znnbtw, reason: not valid java name */
    private static final <R, V> List<V> m6313zip7znnbtw(int[] iArr, Iterable<? extends R> iterable, wm6<? super qxg, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$zip");
        t08.checkNotNullParameter(iterable, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), iM6345getSizeimpl));
        int i = 0;
        for (R r : iterable) {
            if (i >= iM6345getSizeimpl) {
                break;
            }
            arrayList.add(wm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)), r));
            i++;
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-8LME4QE, reason: not valid java name */
    private static final <R, V> List<V> m6314zip8LME4QE(long[] jArr, R[] rArr, wm6<? super iyg, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$zip");
        t08.checkNotNullParameter(rArr, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(jyg.m2516getSizeimpl(jArr), rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(wm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)), rArr[i]));
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-C-E_24M, reason: not valid java name */
    public static final <R> List<zvb<qxg, R>> m6315zipCE_24M(@dza int[] iArr, @dza R[] rArr) {
        t08.checkNotNullParameter(iArr, "$this$zip");
        t08.checkNotNullParameter(rArr, "other");
        int iMin = Math.min(zxg.m6345getSizeimpl(iArr), rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, i);
            arrayList.add(rtg.to(qxg.m4023boximpl(iM6344getpVg5ArA), rArr[i]));
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-F7u83W8, reason: not valid java name */
    public static final <R> List<zvb<iyg, R>> m6316zipF7u83W8(@dza long[] jArr, @dza Iterable<? extends R> iterable) {
        t08.checkNotNullParameter(jArr, "$this$zip");
        t08.checkNotNullParameter(iterable, "other");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), iM2516getSizeimpl));
        int i = 0;
        for (R r : iterable) {
            if (i >= iM2516getSizeimpl) {
                break;
            }
            arrayList.add(rtg.to(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)), r));
            i++;
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-HwE9HBo, reason: not valid java name */
    public static final <R> List<zvb<qxg, R>> m6317zipHwE9HBo(@dza int[] iArr, @dza Iterable<? extends R> iterable) {
        t08.checkNotNullParameter(iArr, "$this$zip");
        t08.checkNotNullParameter(iterable, "other");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), iM6345getSizeimpl));
        int i = 0;
        for (R r : iterable) {
            if (i >= iM6345getSizeimpl) {
                break;
            }
            arrayList.add(rtg.to(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)), r));
            i++;
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-JAKpvQM, reason: not valid java name */
    private static final <V> List<V> m6318zipJAKpvQM(byte[] bArr, byte[] bArr2, wm6<? super axg, ? super axg, ? extends V> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$zip");
        t08.checkNotNullParameter(bArr2, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(bxg.m960getSizeimpl(bArr), bxg.m960getSizeimpl(bArr2));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(wm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)), axg.m796boximpl(bxg.m959getw2LRezQ(bArr2, i))));
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-JGPC0-M, reason: not valid java name */
    public static final <R> List<zvb<czg, R>> m6319zipJGPC0M(@dza short[] sArr, @dza Iterable<? extends R> iterable) {
        t08.checkNotNullParameter(sArr, "$this$zip");
        t08.checkNotNullParameter(iterable, "other");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), iM1507getSizeimpl));
        int i = 0;
        for (R r : iterable) {
            if (i >= iM1507getSizeimpl) {
                break;
            }
            arrayList.add(rtg.to(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)), r));
            i++;
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-JQknh5Q, reason: not valid java name */
    public static final <R> List<zvb<axg, R>> m6320zipJQknh5Q(@dza byte[] bArr, @dza Iterable<? extends R> iterable) {
        t08.checkNotNullParameter(bArr, "$this$zip");
        t08.checkNotNullParameter(iterable, "other");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), iM960getSizeimpl));
        int i = 0;
        for (R r : iterable) {
            if (i >= iM960getSizeimpl) {
                break;
            }
            arrayList.add(rtg.to(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)), r));
            i++;
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-L83TJbI, reason: not valid java name */
    private static final <V> List<V> m6321zipL83TJbI(int[] iArr, int[] iArr2, wm6<? super qxg, ? super qxg, ? extends V> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$zip");
        t08.checkNotNullParameter(iArr2, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(zxg.m6345getSizeimpl(iArr), zxg.m6345getSizeimpl(iArr2));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(wm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)), qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr2, i))));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-LuipOMY, reason: not valid java name */
    private static final <R, V> List<V> m6322zipLuipOMY(byte[] bArr, R[] rArr, wm6<? super axg, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$zip");
        t08.checkNotNullParameter(rArr, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(bxg.m960getSizeimpl(bArr), rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(wm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)), rArr[i]));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-PabeH-Q, reason: not valid java name */
    private static final <V> List<V> m6323zipPabeHQ(long[] jArr, long[] jArr2, wm6<? super iyg, ? super iyg, ? extends V> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$zip");
        t08.checkNotNullParameter(jArr2, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(jyg.m2516getSizeimpl(jArr), jyg.m2516getSizeimpl(jArr2));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(wm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)), iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr2, i))));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-TUPTUsU, reason: not valid java name */
    private static final <R, V> List<V> m6324zipTUPTUsU(long[] jArr, Iterable<? extends R> iterable, wm6<? super iyg, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(jArr, "$this$zip");
        t08.checkNotNullParameter(iterable, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), iM2516getSizeimpl));
        int i = 0;
        for (R r : iterable) {
            if (i >= iM2516getSizeimpl) {
                break;
            }
            arrayList.add(wm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)), r));
            i++;
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-UCnP4_w, reason: not valid java name */
    private static final <R, V> List<V> m6325zipUCnP4_w(byte[] bArr, Iterable<? extends R> iterable, wm6<? super axg, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(bArr, "$this$zip");
        t08.checkNotNullParameter(iterable, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), iM960getSizeimpl));
        int i = 0;
        for (R r : iterable) {
            if (i >= iM960getSizeimpl) {
                break;
            }
            arrayList.add(wm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)), r));
            i++;
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-ZjwqOic, reason: not valid java name */
    private static final <R, V> List<V> m6326zipZjwqOic(int[] iArr, R[] rArr, wm6<? super qxg, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(iArr, "$this$zip");
        t08.checkNotNullParameter(rArr, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(zxg.m6345getSizeimpl(iArr), rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(wm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)), rArr[i]));
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-ctEhBpI, reason: not valid java name */
    public static final List<zvb<qxg, qxg>> m6327zipctEhBpI(@dza int[] iArr, @dza int[] iArr2) {
        t08.checkNotNullParameter(iArr, "$this$zip");
        t08.checkNotNullParameter(iArr2, "other");
        int iMin = Math.min(zxg.m6345getSizeimpl(iArr), zxg.m6345getSizeimpl(iArr2));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(rtg.to(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)), qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr2, i))));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-ePBmRWY, reason: not valid java name */
    private static final <R, V> List<V> m6328zipePBmRWY(short[] sArr, R[] rArr, wm6<? super czg, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$zip");
        t08.checkNotNullParameter(rArr, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(dzg.m1507getSizeimpl(sArr), rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(wm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)), rArr[i]));
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-f7H3mmw, reason: not valid java name */
    public static final <R> List<zvb<iyg, R>> m6329zipf7H3mmw(@dza long[] jArr, @dza R[] rArr) {
        t08.checkNotNullParameter(jArr, "$this$zip");
        t08.checkNotNullParameter(rArr, "other");
        int iMin = Math.min(jyg.m2516getSizeimpl(jArr), rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, i);
            arrayList.add(rtg.to(iyg.m2341boximpl(jM2515getsVKNKU), rArr[i]));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-gVVukQo, reason: not valid java name */
    private static final <V> List<V> m6330zipgVVukQo(short[] sArr, short[] sArr2, wm6<? super czg, ? super czg, ? extends V> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$zip");
        t08.checkNotNullParameter(sArr2, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(dzg.m1507getSizeimpl(sArr), dzg.m1507getSizeimpl(sArr2));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(wm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)), czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr2, i))));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-kBb4a-s, reason: not valid java name */
    private static final <R, V> List<V> m6331zipkBb4as(short[] sArr, Iterable<? extends R> iterable, wm6<? super czg, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(sArr, "$this$zip");
        t08.checkNotNullParameter(iterable, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), iM1507getSizeimpl));
        int i = 0;
        for (R r : iterable) {
            if (i >= iM1507getSizeimpl) {
                break;
            }
            arrayList.add(wm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)), r));
            i++;
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-kdPth3s, reason: not valid java name */
    public static final List<zvb<axg, axg>> m6332zipkdPth3s(@dza byte[] bArr, @dza byte[] bArr2) {
        t08.checkNotNullParameter(bArr, "$this$zip");
        t08.checkNotNullParameter(bArr2, "other");
        int iMin = Math.min(bxg.m960getSizeimpl(bArr), bxg.m960getSizeimpl(bArr2));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(rtg.to(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)), axg.m796boximpl(bxg.m959getw2LRezQ(bArr2, i))));
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-mazbYpA, reason: not valid java name */
    public static final List<zvb<czg, czg>> m6333zipmazbYpA(@dza short[] sArr, @dza short[] sArr2) {
        t08.checkNotNullParameter(sArr, "$this$zip");
        t08.checkNotNullParameter(sArr2, "other");
        int iMin = Math.min(dzg.m1507getSizeimpl(sArr), dzg.m1507getSizeimpl(sArr2));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(rtg.to(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)), czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr2, i))));
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-nl983wc, reason: not valid java name */
    public static final <R> List<zvb<axg, R>> m6334zipnl983wc(@dza byte[] bArr, @dza R[] rArr) {
        t08.checkNotNullParameter(bArr, "$this$zip");
        t08.checkNotNullParameter(rArr, "other");
        int iMin = Math.min(bxg.m960getSizeimpl(bArr), rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, i);
            arrayList.add(rtg.to(axg.m796boximpl(bM959getw2LRezQ), rArr[i]));
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-uaTIQ5s, reason: not valid java name */
    public static final <R> List<zvb<czg, R>> m6335zipuaTIQ5s(@dza short[] sArr, @dza R[] rArr) {
        t08.checkNotNullParameter(sArr, "$this$zip");
        t08.checkNotNullParameter(rArr, "other");
        int iMin = Math.min(dzg.m1507getSizeimpl(sArr), rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i);
            arrayList.add(rtg.to(czg.m1148boximpl(sM1506getMh2AYeg), rArr[i]));
        }
        return arrayList;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: zip-us8wMrg, reason: not valid java name */
    public static final List<zvb<iyg, iyg>> m6336zipus8wMrg(@dza long[] jArr, @dza long[] jArr2) {
        t08.checkNotNullParameter(jArr, "$this$zip");
        t08.checkNotNullParameter(jArr2, "other");
        int iMin = Math.min(jyg.m2516getSizeimpl(jArr), jyg.m2516getSizeimpl(jArr2));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(rtg.to(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)), iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr2, i))));
        }
        return arrayList;
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    private static final byte[] toUByteArray(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bxg.m954constructorimpl(bArrCopyOf);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    private static final int[] toUIntArray(int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        return zxg.m6339constructorimpl(iArrCopyOf);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    private static final long[] toULongArray(long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return jyg.m2510constructorimpl(jArrCopyOf);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    private static final short[] toUShortArray(short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        t08.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return dzg.m1501constructorimpl(sArrCopyOf);
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfDouble")
    @nxe(version = "1.4")
    private static final double sumOfDouble(long[] jArr, gm6<? super iyg, Double> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            dDoubleValue += gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfInt")
    @nxe(version = "1.4")
    private static final int sumOfInt(long[] jArr, gm6<? super iyg, Integer> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        int iIntValue = 0;
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            iIntValue += gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).intValue();
        }
        return iIntValue;
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfLong")
    @nxe(version = "1.4")
    private static final long sumOfLong(long[] jArr, gm6<? super iyg, Long> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        long jLongValue = 0;
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            jLongValue += gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).longValue();
        }
        return jLongValue;
    }

    @ysb
    @s65
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfUInt")
    @nxe(version = "1.5")
    private static final int sumOfUInt(long[] jArr, gm6<? super iyg, qxg> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM4029constructorimpl = qxg.m4029constructorimpl(0);
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @ysb
    @s65
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfULong")
    @nxe(version = "1.5")
    private static final long sumOfULong(long[] jArr, gm6<? super iyg, iyg> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jM2347constructorimpl = iyg.m2347constructorimpl(0L);
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfDouble")
    @nxe(version = "1.4")
    private static final double sumOfDouble(byte[] bArr, gm6<? super axg, Double> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iM960getSizeimpl; i++) {
            dDoubleValue += gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfInt")
    @nxe(version = "1.4")
    private static final int sumOfInt(byte[] bArr, gm6<? super axg, Integer> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        int iIntValue = 0;
        for (int i = 0; i < iM960getSizeimpl; i++) {
            iIntValue += gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).intValue();
        }
        return iIntValue;
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfLong")
    @nxe(version = "1.4")
    private static final long sumOfLong(byte[] bArr, gm6<? super axg, Long> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        long jLongValue = 0;
        for (int i = 0; i < iM960getSizeimpl; i++) {
            jLongValue += gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).longValue();
        }
        return jLongValue;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf-JOV_ifY, reason: not valid java name */
    private static final float m5978maxOfJOV_ifY(byte[] bArr, gm6<? super axg, Float> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$maxOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!bxg.m962isEmptyimpl(bArr)) {
            float fFloatValue = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0))).floatValue();
            int lastIndex = a80.getLastIndex(bArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf-MShoTSo, reason: not valid java name */
    private static final float m5981maxOfMShoTSo(long[] jArr, gm6<? super iyg, Float> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$maxOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!jyg.m2518isEmptyimpl(jArr)) {
            float fFloatValue = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0))).floatValue();
            int lastIndex = a80.getLastIndex(jArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf-jgv0xPQ, reason: not valid java name */
    private static final float m5984maxOfjgv0xPQ(int[] iArr, gm6<? super qxg, Float> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$maxOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!zxg.m6347isEmptyimpl(iArr)) {
            float fFloatValue = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0))).floatValue();
            int lastIndex = a80.getLastIndex(iArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf-xTcfx_M, reason: not valid java name */
    private static final float m5987maxOfxTcfx_M(short[] sArr, gm6<? super czg, Float> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$maxOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!dzg.m1509isEmptyimpl(sArr)) {
            float fFloatValue = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0))).floatValue();
            int lastIndex = a80.getLastIndex(sArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull-JOV_ifY, reason: not valid java name */
    private static final Float m5991maxOfOrNullJOV_ifY(byte[] bArr, gm6<? super axg, Float> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$maxOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0))).floatValue();
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull-MShoTSo, reason: not valid java name */
    private static final Float m5994maxOfOrNullMShoTSo(long[] jArr, gm6<? super iyg, Float> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$maxOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0))).floatValue();
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull-jgv0xPQ, reason: not valid java name */
    private static final Float m5997maxOfOrNulljgv0xPQ(int[] iArr, gm6<? super qxg, Float> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$maxOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0))).floatValue();
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull-xTcfx_M, reason: not valid java name */
    private static final Float m6000maxOfOrNullxTcfx_M(short[] sArr, gm6<? super czg, Float> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$maxOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0))).floatValue();
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @fb8(name = "maxOrThrow-U")
    @s65
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: maxOrThrow-U, reason: not valid java name */
    public static final long m6015maxOrThrowU(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$max");
        if (!jyg.m2518isEmptyimpl(jArr)) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
            int lastIndex = a80.getLastIndex(jArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long jM2515getsVKNKU2 = jyg.m2515getsVKNKU(jArr, i);
                    if (Long.compareUnsigned(jM2515getsVKNKU, jM2515getsVKNKU2) < 0) {
                        jM2515getsVKNKU = jM2515getsVKNKU2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return jM2515getsVKNKU;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "maxWithOrThrow-U")
    @s65
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: maxWithOrThrow-U, reason: not valid java name */
    public static final long m6023maxWithOrThrowU(@dza long[] jArr, @dza Comparator<? super iyg> comparator) {
        t08.checkNotNullParameter(jArr, "$this$maxWith");
        t08.checkNotNullParameter(comparator, "comparator");
        if (!jyg.m2518isEmptyimpl(jArr)) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
            int lastIndex = a80.getLastIndex(jArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long jM2515getsVKNKU2 = jyg.m2515getsVKNKU(jArr, i);
                    if (comparator.compare(iyg.m2341boximpl(jM2515getsVKNKU), iyg.m2341boximpl(jM2515getsVKNKU2)) < 0) {
                        jM2515getsVKNKU = jM2515getsVKNKU2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return jM2515getsVKNKU;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf-JOV_ifY, reason: not valid java name */
    private static final float m6034minOfJOV_ifY(byte[] bArr, gm6<? super axg, Float> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$minOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!bxg.m962isEmptyimpl(bArr)) {
            float fFloatValue = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0))).floatValue();
            int lastIndex = a80.getLastIndex(bArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf-MShoTSo, reason: not valid java name */
    private static final float m6037minOfMShoTSo(long[] jArr, gm6<? super iyg, Float> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$minOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!jyg.m2518isEmptyimpl(jArr)) {
            float fFloatValue = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0))).floatValue();
            int lastIndex = a80.getLastIndex(jArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf-jgv0xPQ, reason: not valid java name */
    private static final float m6040minOfjgv0xPQ(int[] iArr, gm6<? super qxg, Float> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$minOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!zxg.m6347isEmptyimpl(iArr)) {
            float fFloatValue = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0))).floatValue();
            int lastIndex = a80.getLastIndex(iArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf-xTcfx_M, reason: not valid java name */
    private static final float m6043minOfxTcfx_M(short[] sArr, gm6<? super czg, Float> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$minOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!dzg.m1509isEmptyimpl(sArr)) {
            float fFloatValue = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0))).floatValue();
            int lastIndex = a80.getLastIndex(sArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull-JOV_ifY, reason: not valid java name */
    private static final Float m6047minOfOrNullJOV_ifY(byte[] bArr, gm6<? super axg, Float> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$minOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0))).floatValue();
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull-MShoTSo, reason: not valid java name */
    private static final Float m6050minOfOrNullMShoTSo(long[] jArr, gm6<? super iyg, Float> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$minOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0))).floatValue();
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))).floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull-jgv0xPQ, reason: not valid java name */
    private static final Float m6053minOfOrNulljgv0xPQ(int[] iArr, gm6<? super qxg, Float> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$minOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0))).floatValue();
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))).floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull-xTcfx_M, reason: not valid java name */
    private static final Float m6056minOfOrNullxTcfx_M(short[] sArr, gm6<? super czg, Float> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$minOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0))).floatValue();
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @fb8(name = "minOrThrow-U")
    @s65
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: minOrThrow-U, reason: not valid java name */
    public static final long m6071minOrThrowU(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$min");
        if (!jyg.m2518isEmptyimpl(jArr)) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
            int lastIndex = a80.getLastIndex(jArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long jM2515getsVKNKU2 = jyg.m2515getsVKNKU(jArr, i);
                    if (Long.compareUnsigned(jM2515getsVKNKU, jM2515getsVKNKU2) > 0) {
                        jM2515getsVKNKU = jM2515getsVKNKU2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return jM2515getsVKNKU;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minWithOrThrow-U")
    @s65
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: minWithOrThrow-U, reason: not valid java name */
    public static final long m6079minWithOrThrowU(@dza long[] jArr, @dza Comparator<? super iyg> comparator) {
        t08.checkNotNullParameter(jArr, "$this$minWith");
        t08.checkNotNullParameter(comparator, "comparator");
        if (!jyg.m2518isEmptyimpl(jArr)) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
            int lastIndex = a80.getLastIndex(jArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long jM2515getsVKNKU2 = jyg.m2515getsVKNKU(jArr, i);
                    if (comparator.compare(iyg.m2341boximpl(jM2515getsVKNKU), iyg.m2341boximpl(jM2515getsVKNKU2)) > 0) {
                        jM2515getsVKNKU = jM2515getsVKNKU2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return jM2515getsVKNKU;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfDouble")
    @nxe(version = "1.4")
    private static final double sumOfDouble(short[] sArr, gm6<? super czg, Double> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            dDoubleValue += gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfInt")
    @nxe(version = "1.4")
    private static final int sumOfInt(short[] sArr, gm6<? super czg, Integer> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        int iIntValue = 0;
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            iIntValue += gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).intValue();
        }
        return iIntValue;
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfLong")
    @nxe(version = "1.4")
    private static final long sumOfLong(short[] sArr, gm6<? super czg, Long> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        long jLongValue = 0;
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            jLongValue += gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).longValue();
        }
        return jLongValue;
    }

    @ysb
    @s65
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfUInt")
    @nxe(version = "1.5")
    private static final int sumOfUInt(byte[] bArr, gm6<? super axg, qxg> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM4029constructorimpl = qxg.m4029constructorimpl(0);
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @ysb
    @s65
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfULong")
    @nxe(version = "1.5")
    private static final long sumOfULong(byte[] bArr, gm6<? super axg, iyg> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jM2347constructorimpl = iyg.m2347constructorimpl(0L);
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))).m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @s65
    @bq7
    @fb8(name = "maxByOrThrow-U")
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: maxByOrThrow-U, reason: not valid java name */
    private static final <R extends Comparable<? super R>> long m5975maxByOrThrowU(long[] jArr, gm6<? super iyg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$maxBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!jyg.m2518isEmptyimpl(jArr)) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
            int lastIndex = a80.getLastIndex(jArr);
            if (lastIndex == 0) {
                return jM2515getsVKNKU;
            }
            R rInvoke = gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long jM2515getsVKNKU2 = jyg.m2515getsVKNKU(jArr, i);
                    R rInvoke2 = gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU2));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        jM2515getsVKNKU = jM2515getsVKNKU2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return jM2515getsVKNKU;
        }
        throw new NoSuchElementException();
    }

    @s65
    @bq7
    @fb8(name = "minByOrThrow-U")
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: minByOrThrow-U, reason: not valid java name */
    private static final <R extends Comparable<? super R>> long m6031minByOrThrowU(long[] jArr, gm6<? super iyg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$minBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!jyg.m2518isEmptyimpl(jArr)) {
            long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
            int lastIndex = a80.getLastIndex(jArr);
            if (lastIndex == 0) {
                return jM2515getsVKNKU;
            }
            R rInvoke = gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long jM2515getsVKNKU2 = jyg.m2515getsVKNKU(jArr, i);
                    R rInvoke2 = gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU2));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        jM2515getsVKNKU = jM2515getsVKNKU2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return jM2515getsVKNKU;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfUInt")
    @nxe(version = "1.5")
    private static final int sumOfUInt(short[] sArr, gm6<? super czg, qxg> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM4029constructorimpl = qxg.m4029constructorimpl(0);
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @ysb
    @s65
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfULong")
    @nxe(version = "1.5")
    private static final long sumOfULong(short[] sArr, gm6<? super czg, iyg> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jM2347constructorimpl = iyg.m2347constructorimpl(0L);
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))).m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf-JOV_ifY, reason: not valid java name */
    private static final <R extends Comparable<? super R>> R m5979maxOfJOV_ifY(byte[] bArr, gm6<? super axg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$maxOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!bxg.m962isEmptyimpl(bArr)) {
            R rInvoke = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0)));
            int lastIndex = a80.getLastIndex(bArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf-MShoTSo, reason: not valid java name */
    private static final <R extends Comparable<? super R>> R m5982maxOfMShoTSo(long[] jArr, gm6<? super iyg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$maxOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!jyg.m2518isEmptyimpl(jArr)) {
            R rInvoke = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0)));
            int lastIndex = a80.getLastIndex(jArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf-jgv0xPQ, reason: not valid java name */
    private static final <R extends Comparable<? super R>> R m5985maxOfjgv0xPQ(int[] iArr, gm6<? super qxg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$maxOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!zxg.m6347isEmptyimpl(iArr)) {
            R rInvoke = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0)));
            int lastIndex = a80.getLastIndex(iArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf-xTcfx_M, reason: not valid java name */
    private static final <R extends Comparable<? super R>> R m5988maxOfxTcfx_M(short[] sArr, gm6<? super czg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$maxOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!dzg.m1509isEmptyimpl(sArr)) {
            R rInvoke = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0)));
            int lastIndex = a80.getLastIndex(sArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull-JOV_ifY, reason: not valid java name */
    private static final <R extends Comparable<? super R>> R m5989maxOfOrNullJOV_ifY(byte[] bArr, gm6<? super axg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$maxOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        R rInvoke = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0)));
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull-MShoTSo, reason: not valid java name */
    private static final <R extends Comparable<? super R>> R m5992maxOfOrNullMShoTSo(long[] jArr, gm6<? super iyg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$maxOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        R rInvoke = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0)));
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull-jgv0xPQ, reason: not valid java name */
    private static final <R extends Comparable<? super R>> R m5995maxOfOrNulljgv0xPQ(int[] iArr, gm6<? super qxg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$maxOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        R rInvoke = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0)));
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull-xTcfx_M, reason: not valid java name */
    private static final <R extends Comparable<? super R>> R m5998maxOfOrNullxTcfx_M(short[] sArr, gm6<? super czg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$maxOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        R rInvoke = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0)));
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @fb8(name = "maxOrThrow-U")
    @s65
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: maxOrThrow-U, reason: not valid java name */
    public static final byte m6013maxOrThrowU(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$max");
        if (!bxg.m962isEmptyimpl(bArr)) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
            int lastIndex = a80.getLastIndex(bArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte bM959getw2LRezQ2 = bxg.m959getw2LRezQ(bArr, i);
                    if (t08.compare(bM959getw2LRezQ & 255, bM959getw2LRezQ2 & 255) < 0) {
                        bM959getw2LRezQ = bM959getw2LRezQ2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return bM959getw2LRezQ;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "maxWithOrThrow-U")
    @s65
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: maxWithOrThrow-U, reason: not valid java name */
    public static final byte m6021maxWithOrThrowU(@dza byte[] bArr, @dza Comparator<? super axg> comparator) {
        t08.checkNotNullParameter(bArr, "$this$maxWith");
        t08.checkNotNullParameter(comparator, "comparator");
        if (!bxg.m962isEmptyimpl(bArr)) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
            int lastIndex = a80.getLastIndex(bArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte bM959getw2LRezQ2 = bxg.m959getw2LRezQ(bArr, i);
                    if (comparator.compare(axg.m796boximpl(bM959getw2LRezQ), axg.m796boximpl(bM959getw2LRezQ2)) < 0) {
                        bM959getw2LRezQ = bM959getw2LRezQ2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return bM959getw2LRezQ;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf-JOV_ifY, reason: not valid java name */
    private static final <R extends Comparable<? super R>> R m6035minOfJOV_ifY(byte[] bArr, gm6<? super axg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$minOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!bxg.m962isEmptyimpl(bArr)) {
            R rInvoke = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0)));
            int lastIndex = a80.getLastIndex(bArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf-MShoTSo, reason: not valid java name */
    private static final <R extends Comparable<? super R>> R m6038minOfMShoTSo(long[] jArr, gm6<? super iyg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$minOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!jyg.m2518isEmptyimpl(jArr)) {
            R rInvoke = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0)));
            int lastIndex = a80.getLastIndex(jArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf-jgv0xPQ, reason: not valid java name */
    private static final <R extends Comparable<? super R>> R m6041minOfjgv0xPQ(int[] iArr, gm6<? super qxg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$minOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!zxg.m6347isEmptyimpl(iArr)) {
            R rInvoke = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0)));
            int lastIndex = a80.getLastIndex(iArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf-xTcfx_M, reason: not valid java name */
    private static final <R extends Comparable<? super R>> R m6044minOfxTcfx_M(short[] sArr, gm6<? super czg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$minOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!dzg.m1509isEmptyimpl(sArr)) {
            R rInvoke = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0)));
            int lastIndex = a80.getLastIndex(sArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull-JOV_ifY, reason: not valid java name */
    private static final <R extends Comparable<? super R>> R m6045minOfOrNullJOV_ifY(byte[] bArr, gm6<? super axg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$minOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        R rInvoke = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, 0)));
        int lastIndex = a80.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull-MShoTSo, reason: not valid java name */
    private static final <R extends Comparable<? super R>> R m6048minOfOrNullMShoTSo(long[] jArr, gm6<? super iyg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$minOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        R rInvoke = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, 0)));
        int lastIndex = a80.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull-jgv0xPQ, reason: not valid java name */
    private static final <R extends Comparable<? super R>> R m6051minOfOrNulljgv0xPQ(int[] iArr, gm6<? super qxg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$minOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        R rInvoke = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, 0)));
        int lastIndex = a80.getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @s65
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull-xTcfx_M, reason: not valid java name */
    private static final <R extends Comparable<? super R>> R m6054minOfOrNullxTcfx_M(short[] sArr, gm6<? super czg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$minOfOrNull");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        R rInvoke = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, 0)));
        int lastIndex = a80.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @fb8(name = "minOrThrow-U")
    @s65
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: minOrThrow-U, reason: not valid java name */
    public static final byte m6069minOrThrowU(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$min");
        if (!bxg.m962isEmptyimpl(bArr)) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
            int lastIndex = a80.getLastIndex(bArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte bM959getw2LRezQ2 = bxg.m959getw2LRezQ(bArr, i);
                    if (t08.compare(bM959getw2LRezQ & 255, bM959getw2LRezQ2 & 255) > 0) {
                        bM959getw2LRezQ = bM959getw2LRezQ2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return bM959getw2LRezQ;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minWithOrThrow-U")
    @s65
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: minWithOrThrow-U, reason: not valid java name */
    public static final byte m6077minWithOrThrowU(@dza byte[] bArr, @dza Comparator<? super axg> comparator) {
        t08.checkNotNullParameter(bArr, "$this$minWith");
        t08.checkNotNullParameter(comparator, "comparator");
        if (!bxg.m962isEmptyimpl(bArr)) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
            int lastIndex = a80.getLastIndex(bArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte bM959getw2LRezQ2 = bxg.m959getw2LRezQ(bArr, i);
                    if (comparator.compare(axg.m796boximpl(bM959getw2LRezQ), axg.m796boximpl(bM959getw2LRezQ2)) > 0) {
                        bM959getw2LRezQ = bM959getw2LRezQ2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return bM959getw2LRezQ;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "sumOfUInt")
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final int sumOfUInt(@dza qxg[] qxgVarArr) {
        t08.checkNotNullParameter(qxgVarArr, "<this>");
        int iM4029constructorimpl = 0;
        for (qxg qxgVar : qxgVarArr) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + qxgVar.m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @fb8(name = "sumOfULong")
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final long sumOfULong(@dza iyg[] iygVarArr) {
        t08.checkNotNullParameter(iygVarArr, "<this>");
        long jM2347constructorimpl = 0;
        for (iyg iygVar : iygVarArr) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + iygVar.m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @s65
    @bq7
    @fb8(name = "maxByOrThrow-U")
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: maxByOrThrow-U, reason: not valid java name */
    private static final <R extends Comparable<? super R>> byte m5973maxByOrThrowU(byte[] bArr, gm6<? super axg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$maxBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!bxg.m962isEmptyimpl(bArr)) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
            int lastIndex = a80.getLastIndex(bArr);
            if (lastIndex == 0) {
                return bM959getw2LRezQ;
            }
            R rInvoke = gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte bM959getw2LRezQ2 = bxg.m959getw2LRezQ(bArr, i);
                    R rInvoke2 = gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ2));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        bM959getw2LRezQ = bM959getw2LRezQ2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return bM959getw2LRezQ;
        }
        throw new NoSuchElementException();
    }

    @s65
    @bq7
    @fb8(name = "minByOrThrow-U")
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: minByOrThrow-U, reason: not valid java name */
    private static final <R extends Comparable<? super R>> byte m6029minByOrThrowU(byte[] bArr, gm6<? super axg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$minBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!bxg.m962isEmptyimpl(bArr)) {
            byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
            int lastIndex = a80.getLastIndex(bArr);
            if (lastIndex == 0) {
                return bM959getw2LRezQ;
            }
            R rInvoke = gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte bM959getw2LRezQ2 = bxg.m959getw2LRezQ(bArr, i);
                    R rInvoke2 = gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ2));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        bM959getw2LRezQ = bM959getw2LRezQ2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return bM959getw2LRezQ;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "maxOrThrow-U")
    @s65
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: maxOrThrow-U, reason: not valid java name */
    public static final short m6016maxOrThrowU(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$max");
        if (!dzg.m1509isEmptyimpl(sArr)) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
            int lastIndex = a80.getLastIndex(sArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short sM1506getMh2AYeg2 = dzg.m1506getMh2AYeg(sArr, i);
                    if (t08.compare(sM1506getMh2AYeg & czg.d, 65535 & sM1506getMh2AYeg2) < 0) {
                        sM1506getMh2AYeg = sM1506getMh2AYeg2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return sM1506getMh2AYeg;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "maxWithOrThrow-U")
    @s65
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: maxWithOrThrow-U, reason: not valid java name */
    public static final short m6024maxWithOrThrowU(@dza short[] sArr, @dza Comparator<? super czg> comparator) {
        t08.checkNotNullParameter(sArr, "$this$maxWith");
        t08.checkNotNullParameter(comparator, "comparator");
        if (!dzg.m1509isEmptyimpl(sArr)) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
            int lastIndex = a80.getLastIndex(sArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short sM1506getMh2AYeg2 = dzg.m1506getMh2AYeg(sArr, i);
                    if (comparator.compare(czg.m1148boximpl(sM1506getMh2AYeg), czg.m1148boximpl(sM1506getMh2AYeg2)) < 0) {
                        sM1506getMh2AYeg = sM1506getMh2AYeg2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return sM1506getMh2AYeg;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minOrThrow-U")
    @s65
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: minOrThrow-U, reason: not valid java name */
    public static final short m6072minOrThrowU(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$min");
        if (!dzg.m1509isEmptyimpl(sArr)) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
            int lastIndex = a80.getLastIndex(sArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short sM1506getMh2AYeg2 = dzg.m1506getMh2AYeg(sArr, i);
                    if (t08.compare(sM1506getMh2AYeg & czg.d, 65535 & sM1506getMh2AYeg2) > 0) {
                        sM1506getMh2AYeg = sM1506getMh2AYeg2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return sM1506getMh2AYeg;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minWithOrThrow-U")
    @s65
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: minWithOrThrow-U, reason: not valid java name */
    public static final short m6080minWithOrThrowU(@dza short[] sArr, @dza Comparator<? super czg> comparator) {
        t08.checkNotNullParameter(sArr, "$this$minWith");
        t08.checkNotNullParameter(comparator, "comparator");
        if (!dzg.m1509isEmptyimpl(sArr)) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
            int lastIndex = a80.getLastIndex(sArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short sM1506getMh2AYeg2 = dzg.m1506getMh2AYeg(sArr, i);
                    if (comparator.compare(czg.m1148boximpl(sM1506getMh2AYeg), czg.m1148boximpl(sM1506getMh2AYeg2)) > 0) {
                        sM1506getMh2AYeg = sM1506getMh2AYeg2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return sM1506getMh2AYeg;
        }
        throw new NoSuchElementException();
    }

    @s65
    @bq7
    @fb8(name = "maxByOrThrow-U")
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: maxByOrThrow-U, reason: not valid java name */
    private static final <R extends Comparable<? super R>> short m5976maxByOrThrowU(short[] sArr, gm6<? super czg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$maxBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!dzg.m1509isEmptyimpl(sArr)) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
            int lastIndex = a80.getLastIndex(sArr);
            if (lastIndex == 0) {
                return sM1506getMh2AYeg;
            }
            R rInvoke = gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short sM1506getMh2AYeg2 = dzg.m1506getMh2AYeg(sArr, i);
                    R rInvoke2 = gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg2));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        sM1506getMh2AYeg = sM1506getMh2AYeg2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return sM1506getMh2AYeg;
        }
        throw new NoSuchElementException();
    }

    @s65
    @bq7
    @fb8(name = "minByOrThrow-U")
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: minByOrThrow-U, reason: not valid java name */
    private static final <R extends Comparable<? super R>> short m6032minByOrThrowU(short[] sArr, gm6<? super czg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$minBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (!dzg.m1509isEmptyimpl(sArr)) {
            short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
            int lastIndex = a80.getLastIndex(sArr);
            if (lastIndex == 0) {
                return sM1506getMh2AYeg;
            }
            R rInvoke = gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short sM1506getMh2AYeg2 = dzg.m1506getMh2AYeg(sArr, i);
                    R rInvoke2 = gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg2));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        sM1506getMh2AYeg = sM1506getMh2AYeg2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return sM1506getMh2AYeg;
        }
        throw new NoSuchElementException();
    }
}
