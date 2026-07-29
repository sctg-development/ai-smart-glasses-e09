package defpackage;

import android.content.Context;
import android.os.Handler;
import android.support.v4.media.session.PlaybackStateCompat;
import com.eyevue.glassapp.view.setting.EyevueTOtaActivity;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.zxing.client.result.ExpandedProductParsedResult;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.tensorflow.lite.schema.BuiltinOperator;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class jo3 implements xn0, zmg {
    public static final int A = 1;
    public static final int B = 2;
    public static final int C = 3;
    public static final int D = 4;
    public static final int E = 5;

    @l1b
    @nrf({"NonFinalStaticField", "StaticFieldLeak"})
    public static jo3 F = null;
    public static final int G = 2000;
    public static final int H = 524288;
    public static final qk7<Long> r = qk7.of(4300000L, 3200000L, 2400000L, 1700000L, 860000L);
    public static final qk7<Long> s = qk7.of(1500000L, 980000L, 750000L, 520000L, 290000L);
    public static final qk7<Long> t;
    public static final qk7<Long> u;
    public static final qk7<Long> v;
    public static final qk7<Long> w;
    public static final long x = 1000000;
    public static final int y = 2000;
    public static final int z = 0;

    @l1b
    public final Context a;
    public final uk7<Integer, Long> b;
    public final xn0.a.C0776a c;
    public final v22 d;
    public final boolean e;

    @k07("this")
    public final w4f f;

    @k07("this")
    public int g;

    @k07("this")
    public long h;

    @k07("this")
    public long i;

    @k07("this")
    public long j;

    @k07("this")
    public long k;

    @k07("this")
    public long l;

    @k07("this")
    public long m;
    public int n;
    public boolean o;
    public int p;
    public String q;

    static {
        Long lValueOf = Long.valueOf(ote.A);
        t = qk7.of((long) lValueOf, 1300000L, 1000000L, 860000L, 610000L);
        u = qk7.of(2500000L, 1700000L, 1200000L, 970000L, 680000L);
        v = qk7.of(4700000L, 2800000L, 2100000L, 1700000L, 980000L);
        w = qk7.of(2700000L, (long) lValueOf, 1600000L, 1300000L, 1000000L);
    }

    private static int[] getInitialBitrateCountryGroupAssignment(String str) {
        byte b2 = 4;
        str.hashCode();
        switch (str.hashCode()) {
            case 2083:
                b2 = !str.equals("AD") ? (byte) -1 : (byte) 0;
                break;
            case 2084:
                b2 = !str.equals("AE") ? (byte) -1 : (byte) 1;
                break;
            case 2085:
                b2 = !str.equals("AF") ? (byte) -1 : (byte) 2;
                break;
            case 2086:
                b2 = !str.equals("AG") ? (byte) -1 : (byte) 3;
                break;
            case 2088:
                if (!str.equals("AI")) {
                    b2 = -1;
                }
                break;
            case 2091:
                b2 = !str.equals("AL") ? (byte) -1 : (byte) 5;
                break;
            case 2092:
                b2 = !str.equals("AM") ? (byte) -1 : (byte) 6;
                break;
            case 2094:
                b2 = !str.equals("AO") ? (byte) -1 : (byte) 7;
                break;
            case 2096:
                b2 = !str.equals("AQ") ? (byte) -1 : (byte) 8;
                break;
            case 2097:
                b2 = !str.equals("AR") ? (byte) -1 : (byte) 9;
                break;
            case 2098:
                b2 = !str.equals("AS") ? (byte) -1 : (byte) 10;
                break;
            case com.haibin.calendarview.b.U0 /* 2099 */:
                b2 = !str.equals("AT") ? (byte) -1 : (byte) 11;
                break;
            case 2100:
                b2 = !str.equals("AU") ? (byte) -1 : (byte) 12;
                break;
            case 2102:
                b2 = !str.equals("AW") ? (byte) -1 : (byte) 13;
                break;
            case 2103:
                b2 = !str.equals("AX") ? (byte) -1 : (byte) 14;
                break;
            case 2105:
                b2 = !str.equals("AZ") ? (byte) -1 : (byte) 15;
                break;
            case 2111:
                b2 = !str.equals("BA") ? (byte) -1 : (byte) 16;
                break;
            case 2112:
                b2 = !str.equals("BB") ? (byte) -1 : (byte) 17;
                break;
            case 2114:
                b2 = !str.equals("BD") ? (byte) -1 : (byte) 18;
                break;
            case 2115:
                b2 = !str.equals("BE") ? (byte) -1 : (byte) 19;
                break;
            case 2116:
                b2 = !str.equals("BF") ? (byte) -1 : (byte) 20;
                break;
            case 2117:
                b2 = !str.equals("BG") ? (byte) -1 : (byte) 21;
                break;
            case 2118:
                b2 = !str.equals("BH") ? (byte) -1 : (byte) 22;
                break;
            case 2119:
                b2 = !str.equals("BI") ? (byte) -1 : (byte) 23;
                break;
            case 2120:
                b2 = !str.equals("BJ") ? (byte) -1 : (byte) 24;
                break;
            case 2122:
                b2 = !str.equals("BL") ? (byte) -1 : (byte) 25;
                break;
            case 2123:
                b2 = !str.equals("BM") ? (byte) -1 : (byte) 26;
                break;
            case 2124:
                b2 = !str.equals("BN") ? (byte) -1 : (byte) 27;
                break;
            case 2125:
                b2 = !str.equals("BO") ? (byte) -1 : (byte) 28;
                break;
            case 2127:
                b2 = !str.equals("BQ") ? (byte) -1 : (byte) 29;
                break;
            case 2128:
                b2 = !str.equals("BR") ? (byte) -1 : (byte) 30;
                break;
            case 2129:
                b2 = !str.equals("BS") ? (byte) -1 : (byte) 31;
                break;
            case 2130:
                b2 = !str.equals("BT") ? (byte) -1 : (byte) 32;
                break;
            case 2133:
                b2 = !str.equals("BW") ? (byte) -1 : (byte) 33;
                break;
            case 2135:
                b2 = !str.equals("BY") ? (byte) -1 : BuiltinOptions.TopKV2Options;
                break;
            case 2136:
                b2 = !str.equals("BZ") ? (byte) -1 : BuiltinOptions.SplitOptions;
                break;
            case 2142:
                b2 = !str.equals("CA") ? (byte) -1 : (byte) 36;
                break;
            case 2145:
                b2 = !str.equals("CD") ? (byte) -1 : (byte) 37;
                break;
            case 2147:
                b2 = !str.equals("CF") ? (byte) -1 : (byte) 38;
                break;
            case 2148:
                b2 = !str.equals("CG") ? (byte) -1 : (byte) 39;
                break;
            case 2149:
                b2 = !str.equals("CH") ? (byte) -1 : (byte) 40;
                break;
            case 2150:
                b2 = !str.equals("CI") ? (byte) -1 : (byte) 41;
                break;
            case 2152:
                b2 = !str.equals("CK") ? (byte) -1 : (byte) 42;
                break;
            case 2153:
                b2 = !str.equals("CL") ? (byte) -1 : (byte) 43;
                break;
            case 2154:
                b2 = !str.equals("CM") ? (byte) -1 : (byte) 44;
                break;
            case 2155:
                b2 = !str.equals("CN") ? (byte) -1 : (byte) 45;
                break;
            case 2156:
                b2 = !str.equals("CO") ? (byte) -1 : (byte) 46;
                break;
            case 2159:
                b2 = !str.equals("CR") ? (byte) -1 : (byte) 47;
                break;
            case 2162:
                b2 = !str.equals("CU") ? (byte) -1 : (byte) 48;
                break;
            case 2163:
                b2 = !str.equals("CV") ? (byte) -1 : (byte) 49;
                break;
            case 2164:
                b2 = !str.equals("CW") ? (byte) -1 : (byte) 50;
                break;
            case 2165:
                b2 = !str.equals("CX") ? (byte) -1 : (byte) 51;
                break;
            case 2166:
                b2 = !str.equals("CY") ? (byte) -1 : (byte) 52;
                break;
            case 2167:
                b2 = !str.equals("CZ") ? (byte) -1 : (byte) 53;
                break;
            case 2177:
                b2 = !str.equals("DE") ? (byte) -1 : (byte) 54;
                break;
            case 2182:
                b2 = !str.equals("DJ") ? (byte) -1 : (byte) 55;
                break;
            case 2183:
                b2 = !str.equals("DK") ? (byte) -1 : (byte) 56;
                break;
            case 2185:
                b2 = !str.equals("DM") ? (byte) -1 : BuiltinOptions.ArgMinOptions;
                break;
            case 2187:
                b2 = !str.equals("DO") ? (byte) -1 : BuiltinOptions.FakeQuantOptions;
                break;
            case 2198:
                b2 = !str.equals("DZ") ? (byte) -1 : BuiltinOptions.PackOptions;
                break;
            case 2206:
                b2 = !str.equals("EC") ? (byte) -1 : BuiltinOptions.LogicalOrOptions;
                break;
            case 2208:
                b2 = !str.equals("EE") ? (byte) -1 : (byte) 61;
                break;
            case 2210:
                b2 = !str.equals("EG") ? (byte) -1 : BuiltinOptions.LogicalAndOptions;
                break;
            case 2221:
                b2 = !str.equals("ER") ? (byte) -1 : (byte) 63;
                break;
            case 2222:
                b2 = !str.equals("ES") ? (byte) -1 : (byte) 64;
                break;
            case 2223:
                b2 = !str.equals("ET") ? (byte) -1 : BuiltinOptions.FloorDivOptions;
                break;
            case 2243:
                b2 = !str.equals("FI") ? (byte) -1 : BuiltinOptions.SquareOptions;
                break;
            case 2244:
                b2 = !str.equals("FJ") ? (byte) -1 : BuiltinOptions.ZerosLikeOptions;
                break;
            case 2245:
                b2 = !str.equals("FK") ? (byte) -1 : BuiltinOptions.FillOptions;
                break;
            case 2247:
                b2 = !str.equals("FM") ? (byte) -1 : BuiltinOptions.BidirectionalSequenceLSTMOptions;
                break;
            case 2249:
                b2 = !str.equals("FO") ? (byte) -1 : BuiltinOptions.BidirectionalSequenceRNNOptions;
                break;
            case 2252:
                b2 = !str.equals("FR") ? (byte) -1 : BuiltinOptions.UnidirectionalSequenceLSTMOptions;
                break;
            case 2266:
                b2 = !str.equals("GA") ? (byte) -1 : BuiltinOptions.FloorModOptions;
                break;
            case 2267:
                b2 = !str.equals("GB") ? (byte) -1 : BuiltinOptions.RangeOptions;
                break;
            case 2269:
                b2 = !str.equals("GD") ? (byte) -1 : BuiltinOptions.ResizeNearestNeighborOptions;
                break;
            case 2270:
                b2 = !str.equals("GE") ? (byte) -1 : (byte) 75;
                break;
            case 2271:
                b2 = !str.equals("GF") ? (byte) -1 : (byte) 76;
                break;
            case 2272:
                b2 = !str.equals("GG") ? (byte) -1 : (byte) 77;
                break;
            case 2273:
                b2 = !str.equals("GH") ? (byte) -1 : BuiltinOptions.AbsOptions;
                break;
            case 2274:
                b2 = !str.equals("GI") ? (byte) -1 : BuiltinOptions.SplitVOptions;
                break;
            case 2277:
                b2 = !str.equals("GL") ? (byte) -1 : BuiltinOptions.UniqueOptions;
                break;
            case 2278:
                b2 = !str.equals("GM") ? (byte) -1 : BuiltinOptions.ReverseV2Options;
                break;
            case 2279:
                b2 = !str.equals("GN") ? (byte) -1 : BuiltinOptions.AddNOptions;
                break;
            case 2281:
                b2 = !str.equals("GP") ? (byte) -1 : (byte) 83;
                break;
            case 2282:
                b2 = !str.equals("GQ") ? (byte) -1 : BuiltinOptions.CosOptions;
                break;
            case 2283:
                b2 = !str.equals("GR") ? (byte) -1 : BuiltinOptions.WhereOptions;
                break;
            case 2285:
                b2 = !str.equals("GT") ? (byte) -1 : BuiltinOptions.RankOptions;
                break;
            case 2286:
                b2 = !str.equals("GU") ? (byte) -1 : BuiltinOptions.ReverseSequenceOptions;
                break;
            case 2288:
                b2 = !str.equals("GW") ? (byte) -1 : (byte) 88;
                break;
            case 2290:
                b2 = !str.equals("GY") ? (byte) -1 : BuiltinOptions.QuantizeOptions;
                break;
            case 2307:
                b2 = !str.equals("HK") ? (byte) -1 : BuiltinOptions.MatrixSetDiagOptions;
                break;
            case 2314:
                b2 = !str.equals("HR") ? (byte) -1 : BuiltinOptions.HardSwishOptions;
                break;
            case 2316:
                b2 = !str.equals("HT") ? (byte) -1 : BuiltinOptions.IfOptions;
                break;
            case 2317:
                b2 = !str.equals("HU") ? (byte) -1 : BuiltinOptions.WhileOptions;
                break;
            case 2331:
                b2 = !str.equals("ID") ? (byte) -1 : BuiltinOptions.DepthToSpaceOptions;
                break;
            case 2332:
                b2 = !str.equals("IE") ? (byte) -1 : BuiltinOptions.NonMaxSuppressionV4Options;
                break;
            case 2339:
                b2 = !str.equals("IL") ? (byte) -1 : BuiltinOptions.NonMaxSuppressionV5Options;
                break;
            case 2340:
                b2 = !str.equals("IM") ? (byte) -1 : BuiltinOptions.ScatterNdOptions;
                break;
            case 2341:
                b2 = !str.equals("IN") ? (byte) -1 : BuiltinOptions.SelectV2Options;
                break;
            case 2342:
                b2 = !str.equals("IO") ? (byte) -1 : BuiltinOptions.DensifyOptions;
                break;
            case 2344:
                b2 = !str.equals("IQ") ? (byte) -1 : (byte) 100;
                break;
            case 2345:
                b2 = !str.equals("IR") ? (byte) -1 : BuiltinOptions.BatchMatMulOptions;
                break;
            case 2346:
                b2 = !str.equals("IS") ? (byte) -1 : BuiltinOptions.CumsumOptions;
                break;
            case 2347:
                b2 = !str.equals("IT") ? (byte) -1 : (byte) 103;
                break;
            case 2363:
                b2 = !str.equals("JE") ? (byte) -1 : BuiltinOptions.BroadcastToOptions;
                break;
            case 2371:
                b2 = !str.equals("JM") ? (byte) -1 : BuiltinOptions.Rfft2dOptions;
                break;
            case 2373:
                b2 = !str.equals("JO") ? (byte) -1 : BuiltinOptions.Conv3DOptions;
                break;
            case 2374:
                b2 = !str.equals("JP") ? (byte) -1 : BuiltinOptions.HashtableOptions;
                break;
            case 2394:
                b2 = !str.equals("KE") ? (byte) -1 : BuiltinOptions.HashtableFindOptions;
                break;
            case 2396:
                b2 = !str.equals(ExpandedProductParsedResult.KILOGRAM) ? (byte) -1 : BuiltinOptions.HashtableImportOptions;
                break;
            case 2397:
                b2 = !str.equals("KH") ? (byte) -1 : BuiltinOptions.HashtableSizeOptions;
                break;
            case 2398:
                b2 = !str.equals("KI") ? (byte) -1 : BuiltinOptions.VarHandleOptions;
                break;
            case 2402:
                b2 = !str.equals("KM") ? (byte) -1 : BuiltinOptions.ReadVariableOptions;
                break;
            case 2403:
                b2 = !str.equals("KN") ? (byte) -1 : (byte) 113;
                break;
            case 2407:
                b2 = !str.equals("KR") ? (byte) -1 : BuiltinOptions.RandomOptions;
                break;
            case 2412:
                b2 = !str.equals("KW") ? (byte) -1 : BuiltinOptions.BucketizeOptions;
                break;
            case 2414:
                b2 = !str.equals("KY") ? (byte) -1 : BuiltinOptions.GeluOptions;
                break;
            case 2415:
                b2 = !str.equals("KZ") ? (byte) -1 : BuiltinOptions.DynamicUpdateSliceOptions;
                break;
            case 2421:
                b2 = !str.equals("LA") ? (byte) -1 : BuiltinOptions.UnsortedSegmentProdOptions;
                break;
            case 2422:
                b2 = !str.equals(ExpandedProductParsedResult.POUND) ? (byte) -1 : BuiltinOptions.UnsortedSegmentMaxOptions;
                break;
            case 2423:
                b2 = !str.equals("LC") ? (byte) -1 : (byte) 120;
                break;
            case 2429:
                b2 = !str.equals("LI") ? (byte) -1 : BuiltinOptions.UnsortedSegmentSumOptions;
                break;
            case 2431:
                b2 = !str.equals("LK") ? (byte) -1 : BuiltinOptions.ATan2Options;
                break;
            case 2438:
                b2 = !str.equals("LR") ? (byte) -1 : BuiltinOptions.SignOptions;
                break;
            case 2439:
                b2 = !str.equals("LS") ? (byte) -1 : BuiltinOptions.BitcastOptions;
                break;
            case 2440:
                b2 = !str.equals("LT") ? (byte) -1 : BuiltinOptions.BitwiseXorOptions;
                break;
            case 2441:
                b2 = !str.equals("LU") ? (byte) -1 : BuiltinOptions.RightShiftOptions;
                break;
            case 2442:
                b2 = !str.equals("LV") ? (byte) -1 : (byte) 127;
                break;
            case 2445:
                b2 = !str.equals("LY") ? (byte) -1 : (byte) 128;
                break;
            case 2452:
                b2 = !str.equals("MA") ? (byte) -1 : (byte) 129;
                break;
            case 2454:
                b2 = !str.equals("MC") ? (byte) -1 : (byte) 130;
                break;
            case 2455:
                b2 = !str.equals("MD") ? (byte) -1 : (byte) 131;
                break;
            case 2456:
                b2 = !str.equals("ME") ? (byte) -1 : (byte) 132;
                break;
            case 2457:
                b2 = !str.equals("MF") ? (byte) -1 : (byte) 133;
                break;
            case 2458:
                b2 = !str.equals("MG") ? (byte) -1 : (byte) 134;
                break;
            case 2459:
                b2 = !str.equals("MH") ? (byte) -1 : (byte) 135;
                break;
            case 2462:
                b2 = !str.equals("MK") ? (byte) -1 : (byte) 136;
                break;
            case 2463:
                b2 = !str.equals("ML") ? (byte) -1 : (byte) 137;
                break;
            case 2464:
                b2 = !str.equals("MM") ? (byte) -1 : (byte) 138;
                break;
            case 2465:
                b2 = !str.equals("MN") ? (byte) -1 : (byte) 139;
                break;
            case 2466:
                b2 = !str.equals("MO") ? (byte) -1 : (byte) 140;
                break;
            case 2467:
                b2 = !str.equals("MP") ? (byte) -1 : (byte) 141;
                break;
            case 2468:
                b2 = !str.equals("MQ") ? (byte) -1 : (byte) 142;
                break;
            case 2469:
                b2 = !str.equals("MR") ? (byte) -1 : (byte) 143;
                break;
            case 2470:
                b2 = !str.equals("MS") ? (byte) -1 : (byte) 144;
                break;
            case 2471:
                b2 = !str.equals("MT") ? (byte) -1 : (byte) 145;
                break;
            case 2472:
                b2 = !str.equals("MU") ? (byte) -1 : (byte) 146;
                break;
            case 2473:
                b2 = !str.equals("MV") ? (byte) -1 : (byte) 147;
                break;
            case 2474:
                b2 = !str.equals("MW") ? (byte) -1 : (byte) 148;
                break;
            case 2475:
                b2 = !str.equals("MX") ? (byte) -1 : (byte) 149;
                break;
            case 2476:
                b2 = !str.equals("MY") ? (byte) -1 : (byte) 150;
                break;
            case 2477:
                b2 = !str.equals("MZ") ? (byte) -1 : (byte) 151;
                break;
            case 2483:
                b2 = !str.equals("NA") ? (byte) -1 : (byte) 152;
                break;
            case 2485:
                b2 = !str.equals("NC") ? (byte) -1 : (byte) 153;
                break;
            case 2487:
                b2 = !str.equals("NE") ? (byte) -1 : (byte) 154;
                break;
            case 2488:
                b2 = !str.equals("NF") ? (byte) -1 : (byte) 155;
                break;
            case 2489:
                b2 = !str.equals("NG") ? (byte) -1 : (byte) 156;
                break;
            case 2491:
                b2 = !str.equals("NI") ? (byte) -1 : (byte) 157;
                break;
            case 2494:
                b2 = !str.equals("NL") ? (byte) -1 : (byte) 158;
                break;
            case 2497:
                b2 = !str.equals("NO") ? (byte) -1 : (byte) 159;
                break;
            case 2498:
                b2 = !str.equals("NP") ? (byte) -1 : EyevueTOtaActivity.E1;
                break;
            case 2500:
                b2 = !str.equals("NR") ? (byte) -1 : EyevueTOtaActivity.F1;
                break;
            case 2503:
                b2 = !str.equals("NU") ? (byte) -1 : (byte) 162;
                break;
            case 2508:
                b2 = !str.equals("NZ") ? (byte) -1 : (byte) 163;
                break;
            case 2526:
                b2 = !str.equals("OM") ? (byte) -1 : (byte) 164;
                break;
            case 2545:
                b2 = !str.equals("PA") ? (byte) -1 : (byte) 165;
                break;
            case 2549:
                b2 = !str.equals("PE") ? (byte) -1 : (byte) 166;
                break;
            case 2550:
                b2 = !str.equals("PF") ? (byte) -1 : (byte) 167;
                break;
            case 2551:
                b2 = !str.equals("PG") ? (byte) -1 : (byte) 168;
                break;
            case 2552:
                b2 = !str.equals("PH") ? (byte) -1 : (byte) 169;
                break;
            case 2555:
                b2 = !str.equals("PK") ? (byte) -1 : (byte) 170;
                break;
            case 2556:
                b2 = !str.equals("PL") ? (byte) -1 : (byte) 171;
                break;
            case 2557:
                b2 = !str.equals("PM") ? (byte) -1 : (byte) 172;
                break;
            case 2562:
                b2 = !str.equals("PR") ? (byte) -1 : (byte) 173;
                break;
            case 2563:
                b2 = !str.equals("PS") ? (byte) -1 : (byte) 174;
                break;
            case 2564:
                b2 = !str.equals("PT") ? (byte) -1 : (byte) 175;
                break;
            case 2567:
                b2 = !str.equals("PW") ? (byte) -1 : (byte) 176;
                break;
            case 2569:
                b2 = !str.equals("PY") ? (byte) -1 : (byte) 177;
                break;
            case 2576:
                b2 = !str.equals("QA") ? (byte) -1 : (byte) 178;
                break;
            case 2611:
                b2 = !str.equals("RE") ? (byte) -1 : (byte) 179;
                break;
            case 2621:
                b2 = !str.equals("RO") ? (byte) -1 : (byte) 180;
                break;
            case 2625:
                b2 = !str.equals("RS") ? (byte) -1 : (byte) 181;
                break;
            case 2627:
                b2 = !str.equals("RU") ? (byte) -1 : (byte) 182;
                break;
            case 2629:
                b2 = !str.equals("RW") ? (byte) -1 : (byte) 183;
                break;
            case 2638:
                b2 = !str.equals("SA") ? (byte) -1 : (byte) 184;
                break;
            case 2639:
                b2 = !str.equals("SB") ? (byte) -1 : (byte) 185;
                break;
            case 2640:
                b2 = !str.equals("SC") ? (byte) -1 : (byte) 186;
                break;
            case 2641:
                b2 = !str.equals("SD") ? (byte) -1 : (byte) 187;
                break;
            case 2642:
                b2 = !str.equals("SE") ? (byte) -1 : (byte) 188;
                break;
            case 2644:
                b2 = !str.equals("SG") ? (byte) -1 : (byte) 189;
                break;
            case 2645:
                b2 = !str.equals("SH") ? (byte) -1 : (byte) 190;
                break;
            case 2646:
                b2 = !str.equals("SI") ? (byte) -1 : (byte) 191;
                break;
            case 2647:
                b2 = !str.equals("SJ") ? (byte) -1 : b15.o7;
                break;
            case 2648:
                b2 = !str.equals("SK") ? (byte) -1 : b15.p7;
                break;
            case 2649:
                b2 = !str.equals("SL") ? (byte) -1 : b15.q7;
                break;
            case 2650:
                b2 = !str.equals("SM") ? (byte) -1 : b15.r7;
                break;
            case 2651:
                b2 = !str.equals("SN") ? (byte) -1 : (byte) 196;
                break;
            case 2652:
                b2 = !str.equals("SO") ? (byte) -1 : b15.s7;
                break;
            case 2655:
                b2 = !str.equals("SR") ? (byte) -1 : b15.t7;
                break;
            case 2656:
                b2 = !str.equals("SS") ? (byte) -1 : b15.u7;
                break;
            case 2657:
                b2 = !str.equals("ST") ? (byte) -1 : (byte) 200;
                break;
            case 2659:
                b2 = !str.equals("SV") ? (byte) -1 : b15.v7;
                break;
            case 2661:
                b2 = !str.equals("SX") ? (byte) -1 : b15.w7;
                break;
            case 2662:
                b2 = !str.equals("SY") ? (byte) -1 : b15.x7;
                break;
            case 2663:
                b2 = !str.equals("SZ") ? (byte) -1 : (byte) 204;
                break;
            case 2671:
                b2 = !str.equals("TC") ? (byte) -1 : b15.y7;
                break;
            case 2672:
                b2 = !str.equals("TD") ? (byte) -1 : b15.z7;
                break;
            case 2675:
                b2 = !str.equals("TG") ? (byte) -1 : b15.A7;
                break;
            case 2676:
                b2 = !str.equals("TH") ? (byte) -1 : (byte) 208;
                break;
            case 2678:
                b2 = !str.equals("TJ") ? (byte) -1 : (byte) 209;
                break;
            case 2680:
                b2 = !str.equals("TL") ? (byte) -1 : (byte) 210;
                break;
            case 2681:
                b2 = !str.equals("TM") ? (byte) -1 : (byte) 211;
                break;
            case 2682:
                b2 = !str.equals("TN") ? (byte) -1 : (byte) 212;
                break;
            case 2683:
                b2 = !str.equals("TO") ? (byte) -1 : (byte) 213;
                break;
            case 2686:
                b2 = !str.equals("TR") ? (byte) -1 : (byte) 214;
                break;
            case 2688:
                b2 = !str.equals("TT") ? (byte) -1 : (byte) 215;
                break;
            case 2690:
                b2 = !str.equals("TV") ? (byte) -1 : b15.n7;
                break;
            case 2691:
                b2 = !str.equals("TW") ? (byte) -1 : b15.E7;
                break;
            case 2694:
                b2 = !str.equals("TZ") ? (byte) -1 : b15.B7;
                break;
            case 2700:
                b2 = !str.equals("UA") ? (byte) -1 : (byte) 219;
                break;
            case 2706:
                b2 = !str.equals("UG") ? (byte) -1 : (byte) 220;
                break;
            case 2718:
                b2 = !str.equals("US") ? (byte) -1 : (byte) 221;
                break;
            case 2724:
                b2 = !str.equals("UY") ? (byte) -1 : (byte) 222;
                break;
            case 2725:
                b2 = !str.equals("UZ") ? (byte) -1 : (byte) 223;
                break;
            case 2731:
                b2 = !str.equals("VA") ? (byte) -1 : (byte) 224;
                break;
            case 2733:
                b2 = !str.equals("VC") ? (byte) -1 : b15.C7;
                break;
            case 2735:
                b2 = !str.equals("VE") ? (byte) -1 : (byte) 226;
                break;
            case 2737:
                b2 = !str.equals("VG") ? (byte) -1 : (byte) 227;
                break;
            case 2739:
                b2 = !str.equals("VI") ? (byte) -1 : (byte) 228;
                break;
            case 2744:
                b2 = !str.equals("VN") ? (byte) -1 : (byte) 229;
                break;
            case 2751:
                b2 = !str.equals("VU") ? (byte) -1 : (byte) 230;
                break;
            case 2767:
                b2 = !str.equals("WF") ? (byte) -1 : (byte) 231;
                break;
            case 2780:
                b2 = !str.equals("WS") ? (byte) -1 : sk4.B;
                break;
            case 2803:
                b2 = !str.equals("XK") ? (byte) -1 : (byte) 233;
                break;
            case 2828:
                b2 = !str.equals("YE") ? (byte) -1 : (byte) 234;
                break;
            case 2843:
                b2 = !str.equals("YT") ? (byte) -1 : (byte) 235;
                break;
            case 2855:
                b2 = !str.equals("ZA") ? (byte) -1 : (byte) 236;
                break;
            case 2867:
                b2 = !str.equals("ZM") ? (byte) -1 : (byte) 237;
                break;
            case 2877:
                b2 = !str.equals("ZW") ? (byte) -1 : (byte) 238;
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
            case 4:
            case 17:
            case 29:
            case 50:
            case 57:
            case 113:
            case 116:
            case 202:
            case 225:
                return new int[]{1, 2, 0, 0, 2, 2};
            case 1:
                return new int[]{1, 4, 2, 3, 4, 1};
            case 2:
            case qm2.m /* 204 */:
                return new int[]{4, 4, 3, 4, 2, 2};
            case 3:
            case 41:
                return new int[]{2, 4, 3, 4, 2, 2};
            case 5:
                return new int[]{1, 1, 1, 2, 2, 2};
            case 6:
            case uq9.A1 /* 165 */:
                return new int[]{2, 3, 2, 3, 2, 2};
            case 7:
                return new int[]{3, 4, 4, 3, 2, 2};
            case 8:
            case 63:
            case 162:
            case uq9.V1 /* 186 */:
            case 190:
                return new int[]{4, 2, 2, 2, 2, 2};
            case 9:
                return new int[]{2, 2, 2, 2, 1, 2};
            case 10:
                return new int[]{2, 2, 3, 3, 2, 2};
            case 11:
            case 61:
            case 93:
            case 102:
            case 127:
            case 145:
            case ftg.D /* 188 */:
                return new int[]{0, 0, 0, 0, 0, 2};
            case 12:
                return new int[]{0, 3, 1, 1, 3, 0};
            case 13:
                return new int[]{2, 2, 3, 4, 2, 2};
            case 14:
            case 51:
            case 121:
            case 144:
            case ftg.N /* 172 */:
            case rb2.s /* 195 */:
            case 224:
                return new int[]{0, 2, 2, 2, 2, 2};
            case 15:
            case 55:
            case 128:
            case rb2.r /* 194 */:
                return new int[]{4, 2, 3, 3, 2, 2};
            case 16:
            case 106:
            case 214:
                return new int[]{1, 1, 1, 1, 2, 2};
            case 18:
                return new int[]{2, 1, 3, 2, 4, 2};
            case 19:
                return new int[]{0, 0, 1, 0, 1, 2};
            case 20:
            case uq9.q2 /* 187 */:
            case 203:
            case qm2.o /* 206 */:
                return new int[]{4, 3, 4, 4, 2, 2};
            case 21:
            case HideBottomViewOnScrollBehavior.p /* 175 */:
            case 191:
                return new int[]{0, 0, 0, 0, 1, 2};
            case 22:
                return new int[]{1, 3, 1, 3, 4, 2};
            case 23:
            case 84:
            case 92:
            case 154:
            case rb2.h /* 226 */:
            case 234:
                return new int[]{4, 4, 4, 4, 2, 2};
            case 24:
                return new int[]{4, 4, 2, 3, 2, 2};
            case 25:
            case 141:
            case 177:
                return new int[]{1, 2, 2, 2, 2, 2};
            case 26:
                return new int[]{0, 2, 0, 0, 2, 2};
            case 27:
                return new int[]{3, 2, 0, 0, 2, 2};
            case 28:
                return new int[]{1, 2, 4, 4, 2, 2};
            case 30:
                return new int[]{1, 1, 1, 1, 2, 4};
            case 31:
                return new int[]{3, 2, 1, 1, 2, 2};
            case 32:
                return new int[]{3, 1, 2, 2, 3, 2};
            case 33:
                return new int[]{3, 2, 1, 0, 2, 2};
            case 34:
                return new int[]{1, 2, 3, 3, 2, 2};
            case 35:
            case 42:
                return new int[]{2, 2, 2, 1, 2, 2};
            case 36:
            case 219:
                return new int[]{0, 2, 1, 2, 3, 3};
            case 37:
            case 137:
                return new int[]{3, 3, 2, 2, 2, 2};
            case 38:
                return new int[]{4, 2, 4, 2, 2, 2};
            case 39:
            case 62:
            case 134:
                return new int[]{3, 4, 3, 3, 2, 2};
            case 40:
                return new int[]{0, 1, 0, 0, 0, 2};
            case 43:
            case 208:
                return new int[]{0, 1, 2, 2, 2, 2};
            case 44:
            case 143:
                return new int[]{4, 3, 3, 4, 2, 2};
            case 45:
                return new int[]{2, 0, 1, 1, 3, 1};
            case 46:
                return new int[]{2, 3, 3, 2, 2, 2};
            case 47:
            case 157:
                return new int[]{2, 4, 4, 4, 2, 2};
            case 48:
            case 111:
            case 161:
            case 210:
                return new int[]{4, 2, 4, 4, 2, 2};
            case 49:
                return new int[]{2, 3, 0, 1, 2, 2};
            case 52:
                return new int[]{1, 0, 1, 0, 0, 2};
            case 53:
                return new int[]{0, 0, 2, 0, 1, 2};
            case 54:
                return new int[]{0, 1, 4, 2, 2, 1};
            case 56:
                return new int[]{0, 0, 2, 0, 0, 2};
            case 58:
            case 123:
                return new int[]{3, 4, 4, 4, 2, 2};
            case 59:
            case 209:
                return new int[]{3, 3, 4, 4, 2, 2};
            case 60:
                return new int[]{1, 3, 2, 1, 2, 2};
            case 64:
                return new int[]{0, 0, 0, 0, 1, 0};
            case 65:
                return new int[]{4, 3, 4, 4, 4, 2};
            case 66:
                return new int[]{0, 0, 0, 1, 0, 2};
            case 67:
                return new int[]{3, 2, 2, 3, 2, 2};
            case 68:
            case 155:
            case u0d.x /* 192 */:
                return new int[]{3, 2, 2, 2, 2, 2};
            case 69:
                return new int[]{4, 2, 4, 0, 2, 2};
            case 70:
                return new int[]{0, 2, 2, 0, 2, 2};
            case 71:
                return new int[]{1, 1, 1, 1, 0, 2};
            case 72:
                return new int[]{3, 4, 0, 0, 2, 2};
            case 73:
                return new int[]{1, 1, 3, 2, 2, 2};
            case 74:
                return new int[]{2, 2, 0, 0, 2, 2};
            case 75:
                return new int[]{1, 1, 0, 2, 2, 2};
            case 76:
                return new int[]{3, 2, 3, 3, 2, 2};
            case 77:
                return new int[]{0, 2, 1, 1, 2, 2};
            case 78:
                return new int[]{3, 3, 3, 2, 2, 2};
            case 79:
            case 97:
            case 104:
                return new int[]{0, 2, 0, 1, 2, 2};
            case 80:
            case 130:
                return new int[]{1, 2, 2, 0, 2, 2};
            case 81:
            case u8c.b /* 199 */:
                return new int[]{4, 3, 2, 4, 2, 2};
            case 82:
                return new int[]{3, 4, 4, 2, 2, 2};
            case 83:
                return new int[]{2, 1, 1, 3, 2, 2};
            case 85:
                return new int[]{1, 0, 0, 0, 1, 2};
            case 86:
                return new int[]{2, 1, 2, 1, 2, 2};
            case 87:
                return new int[]{2, 2, 4, 3, 3, 2};
            case 88:
                return new int[]{4, 4, 1, 2, 2, 2};
            case 89:
                return new int[]{3, 1, 1, 3, 2, 2};
            case 90:
                return new int[]{0, 1, 0, 1, 1, 0};
            case 91:
            case BuiltinOperator.MATRIX_SET_DIAG /* 115 */:
                return new int[]{1, 0, 0, 0, 0, 2};
            case 94:
                return new int[]{3, 1, 3, 3, 2, 4};
            case 95:
                return new int[]{1, 1, 1, 1, 1, 2};
            case 96:
                return new int[]{1, 2, 2, 3, 4, 2};
            case 98:
                return new int[]{1, 1, 3, 2, 2, 3};
            case 99:
                return new int[]{3, 2, 2, 0, 2, 2};
            case 100:
                return new int[]{3, 2, 3, 2, 2, 2};
            case 101:
                return new int[]{4, 2, 3, 3, 4, 3};
            case 103:
                return new int[]{0, 1, 1, 2, 1, 2};
            case 105:
                return new int[]{2, 4, 3, 1, 2, 2};
            case BuiltinOperator.GATHER_ND /* 107 */:
                return new int[]{0, 3, 2, 3, 4, 2};
            case 108:
                return new int[]{3, 2, 1, 1, 1, 2};
            case 109:
                return new int[]{2, 1, 1, 2, 2, 2};
            case BuiltinOperator.RANK /* 110 */:
                return new int[]{1, 0, 4, 2, 2, 2};
            case 112:
            case rb2.l /* 230 */:
                return new int[]{4, 3, 3, 2, 2, 2};
            case 114:
                return new int[]{0, 2, 2, 4, 4, 4};
            case 117:
                return new int[]{2, 1, 2, 2, 3, 2};
            case 118:
                return new int[]{1, 2, 1, 3, 2, 2};
            case 119:
                return new int[]{3, 1, 1, 2, 2, 2};
            case 120:
                return new int[]{2, 2, 1, 1, 2, 2};
            case 122:
            case 138:
                return new int[]{3, 2, 3, 3, 4, 2};
            case 124:
            case 168:
                return new int[]{4, 3, 3, 3, 2, 2};
            case 125:
                return new int[]{0, 1, 0, 1, 0, 2};
            case 126:
                return new int[]{4, 0, 3, 2, 1, 3};
            case 129:
                return new int[]{3, 3, 1, 1, 2, 2};
            case 131:
                return new int[]{1, 0, 0, 0, 2, 2};
            case 132:
                return new int[]{2, 0, 0, 1, 3, 2};
            case 133:
                return new int[]{1, 2, 2, 3, 2, 2};
            case 135:
            case 211:
            case 216:
            case 231:
                return new int[]{4, 2, 2, 4, 2, 2};
            case 136:
                return new int[]{1, 0, 0, 1, 3, 2};
            case 139:
                return new int[]{2, 0, 2, 2, 2, 2};
            case 140:
                return new int[]{0, 2, 4, 4, 3, 1};
            case 142:
                return new int[]{2, 1, 2, 3, 2, 2};
            case 146:
                return new int[]{3, 1, 0, 2, 2, 2};
            case BuiltinOperator.BUCKETIZE /* 147 */:
                return new int[]{3, 2, 1, 3, 4, 2};
            case 148:
                return new int[]{3, 2, 2, 1, 2, 2};
            case 149:
                return new int[]{2, 4, 4, 4, 3, 2};
            case 150:
                return new int[]{1, 0, 4, 1, 1, 0};
            case 151:
            case rb2.n /* 232 */:
                return new int[]{3, 1, 2, 2, 2, 2};
            case 152:
                return new int[]{3, 4, 3, 2, 2, 2};
            case 153:
            case 235:
                return new int[]{2, 3, 3, 4, 2, 2};
            case 156:
                return new int[]{3, 4, 2, 1, 2, 2};
            case 158:
                return new int[]{2, 1, 4, 3, 0, 4};
            case 159:
                return new int[]{0, 0, 3, 0, 0, 2};
            case 160:
                return new int[]{2, 2, 4, 3, 2, 2};
            case uq9.t1 /* 163 */:
                return new int[]{0, 0, 1, 2, 4, 2};
            case 164:
                return new int[]{2, 3, 1, 2, 4, 2};
            case uq9.y1 /* 166 */:
                return new int[]{1, 2, 4, 4, 3, 2};
            case 167:
                return new int[]{2, 2, 3, 1, 2, 2};
            case cea.F /* 169 */:
                return new int[]{2, 1, 2, 3, 2, 1};
            case ld4.f /* 170 */:
                return new int[]{3, 3, 3, 3, 2, 2};
            case 171:
                return new int[]{1, 0, 2, 2, 4, 4};
            case 173:
                return new int[]{2, 0, 2, 1, 2, 0};
            case uq9.D1 /* 174 */:
                return new int[]{3, 4, 1, 3, 2, 2};
            case 176:
                return new int[]{2, 2, 4, 1, 2, 2};
            case 178:
                return new int[]{1, 4, 4, 4, 4, 2};
            case 179:
                return new int[]{0, 3, 2, 3, 1, 2};
            case 180:
                return new int[]{0, 0, 1, 1, 3, 2};
            case 181:
                return new int[]{1, 0, 0, 1, 2, 2};
            case l17.r /* 182 */:
                return new int[]{1, 0, 0, 1, 3, 3};
            case 183:
                return new int[]{3, 3, 2, 0, 2, 2};
            case k17.u /* 184 */:
                return new int[]{3, 1, 1, 2, 2, 0};
            case 185:
            case uq9.z1 /* 238 */:
                return new int[]{4, 2, 4, 3, 2, 2};
            case u0d.w /* 189 */:
                return new int[]{2, 3, 3, 3, 1, 1};
            case zv6.u /* 193 */:
                return new int[]{0, 1, 1, 1, 2, 2};
            case rb2.t /* 196 */:
                return new int[]{4, 4, 3, 2, 2, 2};
            case 197:
                return new int[]{2, 2, 3, 4, 4, 2};
            case 198:
                return new int[]{2, 4, 4, 1, 2, 2};
            case 200:
                return new int[]{2, 2, 1, 2, 2, 2};
            case 201:
                return new int[]{2, 3, 2, 1, 2, 2};
            case 205:
                return new int[]{3, 2, 1, 2, 2, 2};
            case qm2.q /* 207 */:
                return new int[]{3, 4, 1, 0, 2, 2};
            case rb2.p /* 212 */:
                return new int[]{3, 1, 1, 1, 2, 2};
            case 213:
                return new int[]{3, 2, 4, 3, 2, 2};
            case uq9.E1 /* 215 */:
                return new int[]{2, 4, 1, 0, 2, 2};
            case 217:
                return new int[]{0, 0, 0, 0, 0, 0};
            case lq3.j /* 218 */:
                return new int[]{3, 4, 2, 1, 3, 2};
            case 220:
                return new int[]{3, 3, 2, 3, 4, 2};
            case 221:
                return new int[]{2, 2, 4, 1, 3, 1};
            case 222:
                return new int[]{2, 1, 1, 2, 1, 2};
            case 223:
                return new int[]{1, 2, 3, 4, 3, 2};
            case rb2.i /* 227 */:
                return new int[]{2, 2, 1, 1, 2, 4};
            case rb2.j /* 228 */:
                return new int[]{0, 2, 1, 2, 2, 2};
            case rb2.k /* 229 */:
                return new int[]{0, 0, 1, 2, 2, 2};
            case 233:
                return new int[]{1, 2, 1, 1, 2, 2};
            case 236:
                return new int[]{2, 4, 2, 1, 1, 2};
            case 237:
                return new int[]{4, 4, 4, 3, 2, 2};
            default:
                return new int[]{2, 2, 2, 2, 2, 2};
        }
    }

    private long getInitialBitrateEstimateForNetworkType(int i) {
        Long lValueOf = this.b.get(Integer.valueOf(i));
        if (lValueOf == null) {
            lValueOf = this.b.get(0);
        } else if (lValueOf.longValue() == ij1.b) {
            lValueOf = Long.valueOf(getInitialBitrateEstimatesForCountry(this.q, i));
        }
        if (lValueOf == null) {
            lValueOf = 1000000L;
        }
        return lValueOf.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long getInitialBitrateEstimatesForCountry(@l1b String str, int i) {
        int[] initialBitrateCountryGroupAssignment = getInitialBitrateCountryGroupAssignment(hlf.nullToEmpty(str));
        if (i != 2) {
            if (i == 3) {
                return s.get(initialBitrateCountryGroupAssignment[1]).longValue();
            }
            if (i == 4) {
                return t.get(initialBitrateCountryGroupAssignment[2]).longValue();
            }
            if (i == 5) {
                return u.get(initialBitrateCountryGroupAssignment[3]).longValue();
            }
            if (i != 7) {
                if (i == 9) {
                    return w.get(initialBitrateCountryGroupAssignment[5]).longValue();
                }
                if (i != 10) {
                    return 1000000L;
                }
                return v.get(initialBitrateCountryGroupAssignment[4]).longValue();
            }
        }
        return r.get(initialBitrateCountryGroupAssignment[0]).longValue();
    }

    public static synchronized jo3 getSingletonInstance(Context context) {
        try {
            if (F == null) {
                F = new b(context).build();
            }
        } catch (Throwable th) {
            throw th;
        }
        return F;
    }

    private static boolean isTransferAtFullNetworkSpeed(qg3 qg3Var, boolean z2) {
        return z2 && !qg3Var.isFlagSet(8);
    }

    @k07("this")
    private void maybeNotifyBandwidthSample(int i, long j, long j2) {
        if (i == 0 && j == 0 && j2 == this.m) {
            return;
        }
        this.m = j2;
        this.c.bandwidthSample(i, j, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onNetworkTypeChanged(int i) {
        int i2 = this.n;
        if (i2 == 0 || this.e) {
            if (this.o) {
                i = this.p;
            }
            if (i2 != i || this.q == null) {
                this.n = i;
                if (i != 1 && i != 0 && i != 8) {
                    if (this.q == null) {
                        this.q = x8h.getCountryCode(this.a);
                    }
                    this.l = getInitialBitrateEstimateForNetworkType(i);
                    long jElapsedRealtime = this.d.elapsedRealtime();
                    maybeNotifyBandwidthSample(this.g > 0 ? (int) (jElapsedRealtime - this.h) : 0, this.i, this.l);
                    this.h = jElapsedRealtime;
                    this.i = 0L;
                    this.k = 0L;
                    this.j = 0L;
                    this.f.reset();
                }
            }
        }
    }

    @Override // defpackage.xn0
    public void addEventListener(Handler handler, xn0.a aVar) {
        r80.checkNotNull(handler);
        r80.checkNotNull(aVar);
        this.c.addListener(handler, aVar);
    }

    @Override // defpackage.xn0
    public synchronized long getBitrateEstimate() {
        return this.l;
    }

    @Override // defpackage.xn0
    public zmg getTransferListener() {
        return this;
    }

    @Override // defpackage.zmg
    public synchronized void onBytesTransferred(hg3 hg3Var, qg3 qg3Var, boolean z2, int i) {
        if (isTransferAtFullNetworkSpeed(qg3Var, z2)) {
            this.i += (long) i;
        }
    }

    @Override // defpackage.zmg
    public synchronized void onTransferEnd(hg3 hg3Var, qg3 qg3Var, boolean z2) {
        try {
            if (isTransferAtFullNetworkSpeed(qg3Var, z2)) {
                r80.checkState(this.g > 0);
                long jElapsedRealtime = this.d.elapsedRealtime();
                int i = (int) (jElapsedRealtime - this.h);
                this.j += (long) i;
                long j = this.k;
                long j2 = this.i;
                this.k = j + j2;
                if (i > 0) {
                    this.f.addSample((int) Math.sqrt(j2), (j2 * 8000.0f) / i);
                    if (this.j >= 2000 || this.k >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                        this.l = (long) this.f.getPercentile(0.5f);
                    }
                    maybeNotifyBandwidthSample(i, this.i, this.l);
                    this.h = jElapsedRealtime;
                    this.i = 0L;
                }
                this.g--;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.zmg
    public void onTransferInitializing(hg3 hg3Var, qg3 qg3Var, boolean z2) {
    }

    @Override // defpackage.zmg
    public synchronized void onTransferStart(hg3 hg3Var, qg3 qg3Var, boolean z2) {
        try {
            if (isTransferAtFullNetworkSpeed(qg3Var, z2)) {
                if (this.g == 0) {
                    this.h = this.d.elapsedRealtime();
                }
                this.g++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.xn0
    public void removeEventListener(xn0.a aVar) {
        this.c.removeListener(aVar);
    }

    public synchronized void setNetworkTypeOverride(int i) {
        this.p = i;
        this.o = true;
        onNetworkTypeChanged(i);
    }

    public static final class b {

        @l1b
        public final Context a;
        public final Map<Integer, Long> b;
        public int c;
        public v22 d;
        public boolean e;

        public b(Context context) {
            this.a = context == null ? null : context.getApplicationContext();
            this.c = 2000;
            this.d = v22.a;
            this.e = true;
            HashMap map = new HashMap(8);
            this.b = map;
            map.put(0, 1000000L);
            map.put(2, Long.valueOf(ij1.b));
            map.put(3, Long.valueOf(ij1.b));
            map.put(4, Long.valueOf(ij1.b));
            map.put(5, Long.valueOf(ij1.b));
            map.put(10, Long.valueOf(ij1.b));
            map.put(9, Long.valueOf(ij1.b));
            map.put(7, Long.valueOf(ij1.b));
        }

        public jo3 build() {
            return new jo3(this.a, this.b, this.c, this.d, this.e);
        }

        @vn1
        public b setClock(v22 v22Var) {
            this.d = v22Var;
            return this;
        }

        @vn1
        public b setInitialBitrateEstimate(long j) {
            Iterator<Integer> it = this.b.keySet().iterator();
            while (it.hasNext()) {
                setInitialBitrateEstimate(it.next().intValue(), j);
            }
            return this;
        }

        @vn1
        public b setResetOnNetworkTypeChange(boolean z) {
            this.e = z;
            return this;
        }

        @vn1
        public b setSlidingWindowMaxWeight(int i) {
            this.c = i;
            return this;
        }

        @vn1
        public b setInitialBitrateEstimate(int i, long j) {
            this.b.put(Integer.valueOf(i), Long.valueOf(j));
            return this;
        }

        @vn1
        public b setInitialBitrateEstimate(String str) {
            String upperCase = e80.toUpperCase(str);
            for (Integer num : this.b.keySet()) {
                setInitialBitrateEstimate(num.intValue(), jo3.getInitialBitrateEstimatesForCountry(upperCase, num.intValue()));
            }
            return this;
        }
    }

    private jo3(@l1b Context context, Map<Integer, Long> map, int i, v22 v22Var, boolean z2) {
        this.a = context == null ? null : context.getApplicationContext();
        this.b = uk7.copyOf((Map) map);
        this.c = new xn0.a.C0776a();
        this.f = new w4f(i);
        this.d = v22Var;
        this.e = z2;
        if (context == null) {
            this.n = 0;
            this.l = 1000000L;
            return;
        }
        iva ivaVar = iva.getInstance(context);
        int networkType = ivaVar.getNetworkType();
        this.n = networkType;
        this.l = getInitialBitrateEstimateForNetworkType(networkType);
        ivaVar.register(new iva.c() { // from class: io3
            @Override // iva.c
            public final void onNetworkTypeChanged(int i2) {
                this.a.onNetworkTypeChanged(i2);
            }
        }, gm0.get());
    }
}
