package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\n_Arrays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,24479:1\n12617#1,2:24480\n12627#1,2:24482\n1310#1,2:24484\n1318#1,2:24486\n1326#1,2:24488\n1334#1,2:24490\n1342#1,2:24492\n1350#1,2:24494\n1358#1,2:24496\n1366#1,2:24498\n1374#1,2:24500\n2353#1,5:24502\n2366#1,5:24507\n2379#1,5:24512\n2392#1,5:24517\n2405#1,5:24522\n2418#1,5:24527\n2431#1,5:24532\n2444#1,5:24537\n2457#1,5:24542\n4344#1,2:24548\n4354#1,2:24550\n4364#1,2:24552\n4374#1,2:24554\n4384#1,2:24556\n4394#1,2:24558\n4404#1,2:24560\n4414#1,2:24562\n4424#1,2:24564\n4011#1:24566\n13467#1,2:24567\n4012#1,2:24569\n13469#1:24571\n4014#1:24572\n4025#1:24573\n13477#1,2:24574\n4026#1,2:24576\n13479#1:24578\n4028#1:24579\n4039#1:24580\n13487#1,2:24581\n4040#1,2:24583\n13489#1:24585\n4042#1:24586\n4053#1:24587\n13497#1,2:24588\n4054#1,2:24590\n13499#1:24592\n4056#1:24593\n4067#1:24594\n13507#1,2:24595\n4068#1,2:24597\n13509#1:24599\n4070#1:24600\n4081#1:24601\n13517#1,2:24602\n4082#1,2:24604\n13519#1:24606\n4084#1:24607\n4095#1:24608\n13527#1,2:24609\n4096#1,2:24611\n13529#1:24613\n4098#1:24614\n4109#1:24615\n13537#1,2:24616\n4110#1,2:24618\n13539#1:24620\n4112#1:24621\n4123#1:24622\n13547#1,2:24623\n4124#1,2:24625\n13549#1:24627\n4126#1:24628\n13467#1,3:24629\n13477#1,3:24632\n13487#1,3:24635\n13497#1,3:24638\n13507#1,3:24641\n13517#1,3:24644\n13527#1,3:24647\n13537#1,3:24650\n13547#1,3:24653\n4144#1,2:24656\n4254#1,2:24658\n4264#1,2:24660\n4274#1,2:24662\n4284#1,2:24664\n4294#1,2:24666\n4304#1,2:24668\n4314#1,2:24670\n4324#1,2:24672\n4334#1,2:24674\n9181#1,4:24676\n9196#1,4:24680\n9211#1,4:24684\n9226#1,4:24688\n9241#1,4:24692\n9256#1,4:24696\n9271#1,4:24700\n9286#1,4:24704\n9301#1,4:24708\n8894#1,4:24712\n8910#1,4:24716\n8926#1,4:24720\n8942#1,4:24724\n8958#1,4:24728\n8974#1,4:24732\n8990#1,4:24736\n9006#1,4:24740\n9022#1,4:24744\n9038#1,4:24748\n9054#1,4:24752\n9070#1,4:24756\n9086#1,4:24760\n9102#1,4:24764\n9118#1,4:24768\n9134#1,4:24772\n9150#1,4:24776\n9166#1,4:24780\n9469#1,4:24784\n10487#1,5:24788\n10498#1,5:24793\n10509#1,5:24798\n10520#1,5:24803\n10531#1,5:24808\n10542#1,5:24813\n10553#1,5:24818\n10564#1,5:24823\n10575#1,5:24828\n10590#1,5:24833\n10831#1,3:24838\n10834#1,3:24848\n10848#1,3:24851\n10851#1,3:24861\n10865#1,3:24864\n10868#1,3:24874\n10882#1,3:24877\n10885#1,3:24887\n10899#1,3:24890\n10902#1,3:24900\n10916#1,3:24903\n10919#1,3:24913\n10933#1,3:24916\n10936#1,3:24926\n10950#1,3:24929\n10953#1,3:24939\n10967#1,3:24942\n10970#1,3:24952\n10985#1,3:24955\n10988#1,3:24965\n11003#1,3:24968\n11006#1,3:24978\n11021#1,3:24981\n11024#1,3:24991\n11039#1,3:24994\n11042#1,3:25004\n11057#1,3:25007\n11060#1,3:25017\n11075#1,3:25020\n11078#1,3:25030\n11093#1,3:25033\n11096#1,3:25043\n11111#1,3:25046\n11114#1,3:25056\n11129#1,3:25059\n11132#1,3:25069\n11493#1,3:25198\n11503#1,3:25201\n11513#1,3:25204\n11523#1,3:25207\n11533#1,3:25210\n11543#1,3:25213\n11553#1,3:25216\n11563#1,3:25219\n11573#1,3:25222\n11359#1,4:25225\n11372#1,4:25229\n11385#1,4:25233\n11398#1,4:25237\n11411#1,4:25241\n11424#1,4:25245\n11437#1,4:25249\n11450#1,4:25253\n11463#1,4:25257\n11348#1:25261\n13467#1,2:25262\n13469#1:25265\n11349#1:25266\n13467#1,3:25267\n11484#1:25270\n13402#1:25271\n13403#1:25273\n11485#1:25274\n13402#1,2:25275\n13467#1,3:25277\n13477#1,3:25280\n13487#1,3:25283\n13497#1,3:25286\n13507#1,3:25289\n13517#1,3:25292\n13527#1,3:25295\n13537#1,3:25298\n13547#1,3:25301\n20698#1,2:25304\n20700#1,6:25307\n20914#1,2:25313\n20916#1,6:25316\n23091#1,6:25322\n23107#1,6:25328\n23123#1,6:25334\n23139#1,6:25340\n23155#1,6:25346\n23171#1,6:25352\n23187#1,6:25358\n23203#1,6:25364\n23219#1,6:25370\n23325#1,8:25376\n23343#1,8:25384\n23361#1,8:25392\n23379#1,8:25400\n23397#1,8:25408\n23415#1,8:25416\n23433#1,8:25424\n23451#1,8:25432\n23469#1,8:25440\n23567#1,6:25448\n23583#1,6:25454\n23599#1,6:25460\n23615#1,6:25466\n23631#1,6:25472\n23647#1,6:25478\n23663#1,6:25484\n23679#1,6:25490\n1#2:24547\n1#2:25264\n1#2:25272\n1#2:25306\n1#2:25315\n381#3,7:24841\n381#3,7:24854\n381#3,7:24867\n381#3,7:24880\n381#3,7:24893\n381#3,7:24906\n381#3,7:24919\n381#3,7:24932\n381#3,7:24945\n381#3,7:24958\n381#3,7:24971\n381#3,7:24984\n381#3,7:24997\n381#3,7:25010\n381#3,7:25023\n381#3,7:25036\n381#3,7:25049\n381#3,7:25062\n381#3,7:25072\n381#3,7:25079\n381#3,7:25086\n381#3,7:25093\n381#3,7:25100\n381#3,7:25107\n381#3,7:25114\n381#3,7:25121\n381#3,7:25128\n381#3,7:25135\n381#3,7:25142\n381#3,7:25149\n381#3,7:25156\n381#3,7:25163\n381#3,7:25170\n381#3,7:25177\n381#3,7:25184\n381#3,7:25191\n*S KotlinDebug\n*F\n+ 1 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n557#1:24480,2\n566#1:24482,2\n860#1:24484,2\n870#1:24486,2\n880#1:24488,2\n890#1:24490,2\n900#1:24492,2\n910#1:24494,2\n920#1:24496,2\n930#1:24498,2\n940#1:24500,2\n950#1:24502,5\n960#1:24507,5\n970#1:24512,5\n980#1:24517,5\n990#1:24522,5\n1000#1:24527,5\n1010#1:24532,5\n1020#1:24537,5\n1030#1:24542,5\n3829#1:24548,2\n3838#1:24550,2\n3847#1:24552,2\n3856#1:24554,2\n3865#1:24556,2\n3874#1:24558,2\n3883#1:24560,2\n3892#1:24562,2\n3901#1:24564,2\n3912#1:24566\n3912#1:24567,2\n3912#1:24569,2\n3912#1:24571\n3912#1:24572\n3923#1:24573\n3923#1:24574,2\n3923#1:24576,2\n3923#1:24578\n3923#1:24579\n3934#1:24580\n3934#1:24581,2\n3934#1:24583,2\n3934#1:24585\n3934#1:24586\n3945#1:24587\n3945#1:24588,2\n3945#1:24590,2\n3945#1:24592\n3945#1:24593\n3956#1:24594\n3956#1:24595,2\n3956#1:24597,2\n3956#1:24599\n3956#1:24600\n3967#1:24601\n3967#1:24602,2\n3967#1:24604,2\n3967#1:24606\n3967#1:24607\n3978#1:24608\n3978#1:24609,2\n3978#1:24611,2\n3978#1:24613\n3978#1:24614\n3989#1:24615\n3989#1:24616,2\n3989#1:24618,2\n3989#1:24620\n3989#1:24621\n4000#1:24622\n4000#1:24623,2\n4000#1:24625,2\n4000#1:24627\n4000#1:24628\n4011#1:24629,3\n4025#1:24632,3\n4039#1:24635,3\n4053#1:24638,3\n4067#1:24641,3\n4081#1:24644,3\n4095#1:24647,3\n4109#1:24650,3\n4123#1:24653,3\n4135#1:24656,2\n4154#1:24658,2\n4163#1:24660,2\n4172#1:24662,2\n4181#1:24664,2\n4190#1:24666,2\n4199#1:24668,2\n4208#1:24670,2\n4217#1:24672,2\n4226#1:24674,2\n8500#1:24676,4\n8515#1:24680,4\n8530#1:24684,4\n8545#1:24688,4\n8560#1:24692,4\n8575#1:24696,4\n8590#1:24700,4\n8605#1:24704,4\n8620#1:24708,4\n8635#1:24712,4\n8650#1:24716,4\n8665#1:24720,4\n8680#1:24724,4\n8695#1:24728,4\n8710#1:24732,4\n8725#1:24736,4\n8740#1:24740,4\n8755#1:24744,4\n8769#1:24748,4\n8783#1:24752,4\n8797#1:24756,4\n8811#1:24760,4\n8825#1:24764,4\n8839#1:24768,4\n8853#1:24772,4\n8867#1:24776,4\n8881#1:24780,4\n9320#1:24784,4\n10065#1:24788,5\n10074#1:24793,5\n10083#1:24798,5\n10092#1:24803,5\n10101#1:24808,5\n10110#1:24813,5\n10119#1:24818,5\n10128#1:24823,5\n10137#1:24828,5\n10150#1:24833,5\n10606#1:24838,3\n10606#1:24848,3\n10618#1:24851,3\n10618#1:24861,3\n10630#1:24864,3\n10630#1:24874,3\n10642#1:24877,3\n10642#1:24887,3\n10654#1:24890,3\n10654#1:24900,3\n10666#1:24903,3\n10666#1:24913,3\n10678#1:24916,3\n10678#1:24926,3\n10690#1:24929,3\n10690#1:24939,3\n10702#1:24942,3\n10702#1:24952,3\n10715#1:24955,3\n10715#1:24965,3\n10728#1:24968,3\n10728#1:24978,3\n10741#1:24981,3\n10741#1:24991,3\n10754#1:24994,3\n10754#1:25004,3\n10767#1:25007,3\n10767#1:25017,3\n10780#1:25020,3\n10780#1:25030,3\n10793#1:25033,3\n10793#1:25043,3\n10806#1:25046,3\n10806#1:25056,3\n10819#1:25059,3\n10819#1:25069,3\n11158#1:25198,3\n11168#1:25201,3\n11178#1:25204,3\n11188#1:25207,3\n11198#1:25210,3\n11208#1:25213,3\n11218#1:25216,3\n11228#1:25219,3\n11238#1:25222,3\n11248#1:25225,4\n11258#1:25229,4\n11268#1:25233,4\n11278#1:25237,4\n11288#1:25241,4\n11298#1:25245,4\n11308#1:25249,4\n11318#1:25253,4\n11328#1:25257,4\n11338#1:25261\n11338#1:25262,2\n11338#1:25265\n11338#1:25266\n11348#1:25267,3\n11476#1:25270\n11476#1:25271\n11476#1:25273\n11476#1:25274\n11484#1:25275,2\n18984#1:25277,3\n18996#1:25280,3\n19008#1:25283,3\n19020#1:25286,3\n19032#1:25289,3\n19044#1:25292,3\n19056#1:25295,3\n19068#1:25298,3\n19080#1:25301,3\n21528#1:25304,2\n21528#1:25307,6\n21681#1:25313,2\n21681#1:25316,6\n23000#1:25322,6\n23010#1:25328,6\n23020#1:25334,6\n23030#1:25340,6\n23040#1:25346,6\n23050#1:25352,6\n23060#1:25358,6\n23070#1:25364,6\n23080#1:25370,6\n23234#1:25376,8\n23244#1:25384,8\n23254#1:25392,8\n23264#1:25400,8\n23274#1:25408,8\n23284#1:25416,8\n23294#1:25424,8\n23304#1:25432,8\n23314#1:25440,8\n23486#1:25448,6\n23496#1:25454,6\n23506#1:25460,6\n23516#1:25466,6\n23526#1:25472,6\n23536#1:25478,6\n23546#1:25484,6\n23556#1:25490,6\n11338#1:25264\n11476#1:25272\n21528#1:25306\n21681#1:25315\n10606#1:24841,7\n10618#1:24854,7\n10630#1:24867,7\n10642#1:24880,7\n10654#1:24893,7\n10666#1:24906,7\n10678#1:24919,7\n10690#1:24932,7\n10702#1:24945,7\n10715#1:24958,7\n10728#1:24971,7\n10741#1:24984,7\n10754#1:24997,7\n10767#1:25010,7\n10780#1:25023,7\n10793#1:25036,7\n10806#1:25049,7\n10819#1:25062,7\n10833#1:25072,7\n10850#1:25079,7\n10867#1:25086,7\n10884#1:25093,7\n10901#1:25100,7\n10918#1:25107,7\n10935#1:25114,7\n10952#1:25121,7\n10969#1:25128,7\n10987#1:25135,7\n11005#1:25142,7\n11023#1:25149,7\n11041#1:25156,7\n11059#1:25163,7\n11077#1:25170,7\n11095#1:25177,7\n11113#1:25184,7\n11131#1:25191,7\n*E\n"})
public class a80 extends q70 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,17:1\n24022#2:18\n*E\n"})
    public static final class a<T> implements Iterable<T>, cc8 {
        public final /* synthetic */ Object[] a;

        public a(Object[] objArr) {
            this.a = objArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return h60.iterator(this.a);
        }
    }

    @p9f({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,17:1\n24030#2:18\n*E\n"})
    public static final class b implements Iterable<Byte>, cc8 {
        public final /* synthetic */ byte[] a;

        public b(byte[] bArr) {
            this.a = bArr;
        }

        @Override // java.lang.Iterable
        public Iterator<Byte> iterator() {
            return i60.iterator(this.a);
        }
    }

    @p9f({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,17:1\n24038#2:18\n*E\n"})
    public static final class c implements Iterable<Short>, cc8 {
        public final /* synthetic */ short[] a;

        public c(short[] sArr) {
            this.a = sArr;
        }

        @Override // java.lang.Iterable
        public Iterator<Short> iterator() {
            return i60.iterator(this.a);
        }
    }

    @p9f({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,17:1\n24046#2:18\n*E\n"})
    public static final class d implements Iterable<Integer>, cc8 {
        public final /* synthetic */ int[] a;

        public d(int[] iArr) {
            this.a = iArr;
        }

        @Override // java.lang.Iterable
        public Iterator<Integer> iterator() {
            return i60.iterator(this.a);
        }
    }

    @p9f({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,17:1\n24054#2:18\n*E\n"})
    public static final class e implements Iterable<Long>, cc8 {
        public final /* synthetic */ long[] a;

        public e(long[] jArr) {
            this.a = jArr;
        }

        @Override // java.lang.Iterable
        public Iterator<Long> iterator() {
            return i60.iterator(this.a);
        }
    }

    @p9f({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,17:1\n24062#2:18\n*E\n"})
    public static final class f implements Iterable<Float>, cc8 {
        public final /* synthetic */ float[] a;

        public f(float[] fArr) {
            this.a = fArr;
        }

        @Override // java.lang.Iterable
        public Iterator<Float> iterator() {
            return i60.iterator(this.a);
        }
    }

    @p9f({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,17:1\n24070#2:18\n*E\n"})
    public static final class g implements Iterable<Double>, cc8 {
        public final /* synthetic */ double[] a;

        public g(double[] dArr) {
            this.a = dArr;
        }

        @Override // java.lang.Iterable
        public Iterator<Double> iterator() {
            return i60.iterator(this.a);
        }
    }

    @p9f({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,17:1\n24078#2:18\n*E\n"})
    public static final class h implements Iterable<Boolean>, cc8 {
        public final /* synthetic */ boolean[] a;

        public h(boolean[] zArr) {
            this.a = zArr;
        }

        @Override // java.lang.Iterable
        public Iterator<Boolean> iterator() {
            return i60.iterator(this.a);
        }
    }

    @p9f({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,17:1\n24086#2:18\n*E\n"})
    public static final class i implements Iterable<Character>, cc8 {
        public final /* synthetic */ char[] a;

        public i(char[] cArr) {
            this.a = cArr;
        }

        @Override // java.lang.Iterable
        public Iterator<Character> iterator() {
            return i60.iterator(this.a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,22:1\n24096#2:23\n*E\n"})
    public static final class j<T> implements yfe<T> {
        public final /* synthetic */ Object[] a;

        public j(Object[] objArr) {
            this.a = objArr;
        }

        @Override // defpackage.yfe
        public Iterator<T> iterator() {
            return h60.iterator(this.a);
        }
    }

    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,22:1\n24106#2:23\n*E\n"})
    public static final class k implements yfe<Byte> {
        public final /* synthetic */ byte[] a;

        public k(byte[] bArr) {
            this.a = bArr;
        }

        @Override // defpackage.yfe
        public Iterator<Byte> iterator() {
            return i60.iterator(this.a);
        }
    }

    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,22:1\n24116#2:23\n*E\n"})
    public static final class l implements yfe<Short> {
        public final /* synthetic */ short[] a;

        public l(short[] sArr) {
            this.a = sArr;
        }

        @Override // defpackage.yfe
        public Iterator<Short> iterator() {
            return i60.iterator(this.a);
        }
    }

    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,22:1\n24126#2:23\n*E\n"})
    public static final class m implements yfe<Integer> {
        public final /* synthetic */ int[] a;

        public m(int[] iArr) {
            this.a = iArr;
        }

        @Override // defpackage.yfe
        public Iterator<Integer> iterator() {
            return i60.iterator(this.a);
        }
    }

    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,22:1\n24136#2:23\n*E\n"})
    public static final class n implements yfe<Long> {
        public final /* synthetic */ long[] a;

        public n(long[] jArr) {
            this.a = jArr;
        }

        @Override // defpackage.yfe
        public Iterator<Long> iterator() {
            return i60.iterator(this.a);
        }
    }

    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,22:1\n24146#2:23\n*E\n"})
    public static final class o implements yfe<Float> {
        public final /* synthetic */ float[] a;

        public o(float[] fArr) {
            this.a = fArr;
        }

        @Override // defpackage.yfe
        public Iterator<Float> iterator() {
            return i60.iterator(this.a);
        }
    }

    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,22:1\n24156#2:23\n*E\n"})
    public static final class p implements yfe<Double> {
        public final /* synthetic */ double[] a;

        public p(double[] dArr) {
            this.a = dArr;
        }

        @Override // defpackage.yfe
        public Iterator<Double> iterator() {
            return i60.iterator(this.a);
        }
    }

    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,22:1\n24166#2:23\n*E\n"})
    public static final class q implements yfe<Boolean> {
        public final /* synthetic */ boolean[] a;

        public q(boolean[] zArr) {
            this.a = zArr;
        }

        @Override // defpackage.yfe
        public Iterator<Boolean> iterator() {
            return i60.iterator(this.a);
        }
    }

    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,22:1\n24176#2:23\n*E\n"})
    public static final class r implements yfe<Character> {
        public final /* synthetic */ char[] a;

        public r(char[] cArr) {
            this.a = cArr;
        }

        @Override // defpackage.yfe
        public Iterator<Character> iterator() {
            return i60.iterator(this.a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, K] */
    public static final class s<K, T> implements jz6<T, K> {
        public final /* synthetic */ T[] a;
        public final /* synthetic */ gm6<T, K> b;

        /* JADX WARN: Multi-variable type inference failed */
        public s(T[] tArr, gm6<? super T, ? extends K> gm6Var) {
            this.a = tArr;
            this.b = gm6Var;
        }

        @Override // defpackage.jz6
        public K keyOf(T t) {
            return this.b.invoke(t);
        }

        @Override // defpackage.jz6
        public Iterator<T> sourceIterator() {
            return h60.iterator(this.a);
        }
    }

    public static final <T> boolean all(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (T t : tArr) {
            if (!gm6Var.invoke(t).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final <T> boolean any(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return !(tArr.length == 0);
    }

    @dza
    public static <T> Iterable<T> asIterable(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return tArr.length == 0 ? t82.emptyList() : new a(tArr);
    }

    @dza
    public static <T> yfe<T> asSequence(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return tArr.length == 0 ? kge.emptySequence() : new j(tArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <T, K, V> Map<K, V> associate(@dza T[] tArr, @dza gm6<? super T, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(tArr.length), 16));
        for (a05 a05Var : tArr) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(a05Var);
            linkedHashMap.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @dza
    public static final <T, K> Map<K, T> associateBy(@dza T[] tArr, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(tArr.length), 16));
        for (T t : tArr) {
            linkedHashMap.put(gm6Var.invoke(t), t);
        }
        return linkedHashMap;
    }

    @dza
    public static final <T, K, M extends Map<? super K, ? super T>> M associateByTo(@dza T[] tArr, @dza M m2, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (T t : tArr) {
            m2.put(gm6Var.invoke(t), t);
        }
        return m2;
    }

    @dza
    public static final <T, K, V, M extends Map<? super K, ? super V>> M associateTo(@dza T[] tArr, @dza M m2, @dza gm6<? super T, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (T t : tArr) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(t);
            m2.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return m2;
    }

    @dza
    @nxe(version = "1.4")
    public static final <K, V> Map<K, V> associateWith(@dza K[] kArr, @dza gm6<? super K, ? extends V> gm6Var) {
        t08.checkNotNullParameter(kArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(kArr.length), 16));
        for (K k2 : kArr) {
            linkedHashMap.put(k2, gm6Var.invoke(k2));
        }
        return linkedHashMap;
    }

    @dza
    @nxe(version = "1.4")
    public static final <K, V, M extends Map<? super K, ? super V>> M associateWithTo(@dza K[] kArr, @dza M m2, @dza gm6<? super K, ? extends V> gm6Var) {
        t08.checkNotNullParameter(kArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        for (K k2 : kArr) {
            m2.put(k2, gm6Var.invoke(k2));
        }
        return m2;
    }

    public static final double average(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        double d2 = 0.0d;
        int i2 = 0;
        for (byte b2 : bArr) {
            d2 += (double) b2;
            i2++;
        }
        if (i2 == 0) {
            return Double.NaN;
        }
        return d2 / ((double) i2);
    }

    @fb8(name = "averageOfByte")
    public static final double averageOfByte(@dza Byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        double dByteValue = 0.0d;
        int i2 = 0;
        for (Byte b2 : bArr) {
            dByteValue += (double) b2.byteValue();
            i2++;
        }
        if (i2 == 0) {
            return Double.NaN;
        }
        return dByteValue / ((double) i2);
    }

    @fb8(name = "averageOfDouble")
    public static final double averageOfDouble(@dza Double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        double dDoubleValue = 0.0d;
        int i2 = 0;
        for (Double d2 : dArr) {
            dDoubleValue += d2.doubleValue();
            i2++;
        }
        if (i2 == 0) {
            return Double.NaN;
        }
        return dDoubleValue / ((double) i2);
    }

    @fb8(name = "averageOfFloat")
    public static final double averageOfFloat(@dza Float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        double dFloatValue = 0.0d;
        int i2 = 0;
        for (Float f2 : fArr) {
            dFloatValue += (double) f2.floatValue();
            i2++;
        }
        if (i2 == 0) {
            return Double.NaN;
        }
        return dFloatValue / ((double) i2);
    }

    @fb8(name = "averageOfInt")
    public static final double averageOfInt(@dza Integer[] numArr) {
        t08.checkNotNullParameter(numArr, "<this>");
        double dIntValue = 0.0d;
        int i2 = 0;
        for (Integer num : numArr) {
            dIntValue += (double) num.intValue();
            i2++;
        }
        if (i2 == 0) {
            return Double.NaN;
        }
        return dIntValue / ((double) i2);
    }

    @fb8(name = "averageOfLong")
    public static final double averageOfLong(@dza Long[] lArr) {
        t08.checkNotNullParameter(lArr, "<this>");
        double dLongValue = 0.0d;
        int i2 = 0;
        for (Long l2 : lArr) {
            dLongValue += l2.longValue();
            i2++;
        }
        if (i2 == 0) {
            return Double.NaN;
        }
        return dLongValue / ((double) i2);
    }

    @fb8(name = "averageOfShort")
    public static final double averageOfShort(@dza Short[] shArr) {
        t08.checkNotNullParameter(shArr, "<this>");
        double dShortValue = 0.0d;
        int i2 = 0;
        for (Short sh : shArr) {
            dShortValue += (double) sh.shortValue();
            i2++;
        }
        if (i2 == 0) {
            return Double.NaN;
        }
        return dShortValue / ((double) i2);
    }

    @bq7
    private static final <T> T component1(T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return tArr[0];
    }

    @bq7
    private static final <T> T component2(T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return tArr[1];
    }

    @bq7
    private static final <T> T component3(T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return tArr[2];
    }

    @bq7
    private static final <T> T component4(T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return tArr[3];
    }

    @bq7
    private static final <T> T component5(T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return tArr[4];
    }

    public static <T> boolean contains(@dza T[] tArr, T t) {
        t08.checkNotNullParameter(tArr, "<this>");
        return indexOf(tArr, t) >= 0;
    }

    @bq7
    private static final <T> int count(T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return tArr.length;
    }

    @dza
    public static final <T> List<T> distinct(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return d92.toList(toMutableSet(tArr));
    }

    @dza
    public static final <T, K> List<T> distinctBy(@dza T[] tArr, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            if (hashSet.add(gm6Var.invoke(t))) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @dza
    public static <T> List<T> drop(@dza T[] tArr, int i2) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (i2 >= 0) {
            return takeLast(tArr, y6d.coerceAtLeast(tArr.length - i2, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @dza
    public static final <T> List<T> dropLast(@dza T[] tArr, int i2) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (i2 >= 0) {
            return take(tArr, y6d.coerceAtLeast(tArr.length - i2, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @dza
    public static final <T> List<T> dropLastWhile(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = getLastIndex(tArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(tArr[lastIndex]).booleanValue()) {
                return take(tArr, lastIndex + 1);
            }
        }
        return t82.emptyList();
    }

    @dza
    public static final <T> List<T> dropWhile(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (T t : tArr) {
            if (z) {
                arrayList.add(t);
            } else if (!gm6Var.invoke(t).booleanValue()) {
                arrayList.add(t);
                z = true;
            }
        }
        return arrayList;
    }

    @bq7
    private static final <T> T elementAtOrElse(T[] tArr, int i2, gm6<? super Integer, ? extends T> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i2 < 0 || i2 >= tArr.length) ? gm6Var.invoke(Integer.valueOf(i2)) : tArr[i2];
    }

    @bq7
    private static final <T> T elementAtOrNull(T[] tArr, int i2) {
        t08.checkNotNullParameter(tArr, "<this>");
        return (T) getOrNull(tArr, i2);
    }

    @dza
    public static final <T> List<T> filter(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            if (gm6Var.invoke(t).booleanValue()) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @dza
    public static final <T> List<T> filterIndexed(@dza T[] tArr, @dza wm6<? super Integer, ? super T, Boolean> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = tArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            T t = tArr[i2];
            int i4 = i3 + 1;
            if (wm6Var.invoke(Integer.valueOf(i3), t).booleanValue()) {
                arrayList.add(t);
            }
            i2++;
            i3 = i4;
        }
        return arrayList;
    }

    @dza
    public static final <T, C extends Collection<? super T>> C filterIndexedTo(@dza T[] tArr, @dza C c2, @dza wm6<? super Integer, ? super T, Boolean> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "predicate");
        int length = tArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            T t = tArr[i2];
            int i4 = i3 + 1;
            if (wm6Var.invoke(Integer.valueOf(i3), t).booleanValue()) {
                c2.add(t);
            }
            i2++;
            i3 = i4;
        }
        return c2;
    }

    public static final /* synthetic */ <R> List<R> filterIsInstance(Object[] objArr) {
        t08.checkNotNullParameter(objArr, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            t08.reifiedOperationMarker(3, "R");
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final /* synthetic */ <R, C extends Collection<? super R>> C filterIsInstanceTo(Object[] objArr, C c2) {
        t08.checkNotNullParameter(objArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        for (Object obj : objArr) {
            t08.reifiedOperationMarker(3, "R");
            if (obj != null) {
                c2.add(obj);
            }
        }
        return c2;
    }

    @dza
    public static final <T> List<T> filterNot(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            if (!gm6Var.invoke(t).booleanValue()) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @dza
    public static <T> List<T> filterNotNull(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return (List) filterNotNullTo(tArr, new ArrayList());
    }

    @dza
    public static final <C extends Collection<? super T>, T> C filterNotNullTo(@dza T[] tArr, @dza C c2) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        for (T t : tArr) {
            if (t != null) {
                c2.add(t);
            }
        }
        return c2;
    }

    @dza
    public static final <T, C extends Collection<? super T>> C filterNotTo(@dza T[] tArr, @dza C c2, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (T t : tArr) {
            if (!gm6Var.invoke(t).booleanValue()) {
                c2.add(t);
            }
        }
        return c2;
    }

    @dza
    public static final <T, C extends Collection<? super T>> C filterTo(@dza T[] tArr, @dza C c2, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (T t : tArr) {
            if (gm6Var.invoke(t).booleanValue()) {
                c2.add(t);
            }
        }
        return c2;
    }

    @bq7
    private static final <T> T find(T[] tArr, gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (T t : tArr) {
            if (gm6Var.invoke(t).booleanValue()) {
                return t;
            }
        }
        return null;
    }

    @bq7
    private static final <T> T findLast(T[] tArr, gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = tArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                T t = tArr[length];
                if (gm6Var.invoke(t).booleanValue()) {
                    return t;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return null;
    }

    public static <T> T first(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c A[RETURN] */
    @bq7
    @nxe(version = "1.5")
    private static final <T, R> R firstNotNullOf(T[] tArr, gm6<? super T, ? extends R> gm6Var) {
        R rInvoke;
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        for (T t : tArr) {
            rInvoke = gm6Var.invoke(t);
            if (rInvoke != null) {
                if (rInvoke != null) {
                    return rInvoke;
                }
                throw new NoSuchElementException("No element of the array was transformed to a non-null value.");
            }
        }
        rInvoke = null;
        if (rInvoke != null) {
            return rInvoke;
        }
        throw new NoSuchElementException("No element of the array was transformed to a non-null value.");
    }

    @bq7
    @nxe(version = "1.5")
    private static final <T, R> R firstNotNullOfOrNull(T[] tArr, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        for (T t : tArr) {
            R rInvoke = gm6Var.invoke(t);
            if (rInvoke != null) {
                return rInvoke;
            }
        }
        return null;
    }

    @k1b
    public static <T> T firstOrNull(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[0];
    }

    @dza
    public static final <T, R> List<R> flatMap(@dza T[] tArr, @dza gm6<? super T, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            y82.addAll(arrayList, gm6Var.invoke(t));
        }
        return arrayList;
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterable")
    @nxe(version = "1.4")
    private static final <T, R> List<R> flatMapIndexedIterable(T[] tArr, wm6<? super Integer, ? super T, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int length = tArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(arrayList, wm6Var.invoke(Integer.valueOf(i3), tArr[i2]));
            i2++;
            i3++;
        }
        return arrayList;
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterableTo")
    @nxe(version = "1.4")
    private static final <T, R, C extends Collection<? super R>> C flatMapIndexedIterableTo(T[] tArr, C c2, wm6<? super Integer, ? super T, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = tArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(c2, wm6Var.invoke(Integer.valueOf(i3), tArr[i2]));
            i2++;
            i3++;
        }
        return c2;
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedSequence")
    @nxe(version = "1.4")
    private static final <T, R> List<R> flatMapIndexedSequence(T[] tArr, wm6<? super Integer, ? super T, ? extends yfe<? extends R>> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int length = tArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(arrayList, wm6Var.invoke(Integer.valueOf(i3), tArr[i2]));
            i2++;
            i3++;
        }
        return arrayList;
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedSequenceTo")
    @nxe(version = "1.4")
    private static final <T, R, C extends Collection<? super R>> C flatMapIndexedSequenceTo(T[] tArr, C c2, wm6<? super Integer, ? super T, ? extends yfe<? extends R>> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = tArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(c2, wm6Var.invoke(Integer.valueOf(i3), tArr[i2]));
            i2++;
            i3++;
        }
        return c2;
    }

    @ysb
    @dza
    @fb8(name = "flatMapSequence")
    @nxe(version = "1.4")
    public static final <T, R> List<R> flatMapSequence(@dza T[] tArr, @dza gm6<? super T, ? extends yfe<? extends R>> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            y82.addAll(arrayList, gm6Var.invoke(t));
        }
        return arrayList;
    }

    @ysb
    @dza
    @fb8(name = "flatMapSequenceTo")
    @nxe(version = "1.4")
    public static final <T, R, C extends Collection<? super R>> C flatMapSequenceTo(@dza T[] tArr, @dza C c2, @dza gm6<? super T, ? extends yfe<? extends R>> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (T t : tArr) {
            y82.addAll(c2, gm6Var.invoke(t));
        }
        return c2;
    }

    @dza
    public static final <T, R, C extends Collection<? super R>> C flatMapTo(@dza T[] tArr, @dza C c2, @dza gm6<? super T, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (T t : tArr) {
            y82.addAll(c2, gm6Var.invoke(t));
        }
        return c2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, R> R fold(@dza T[] tArr, R r2, @dza wm6<? super R, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (a05 a05Var : tArr) {
            r2 = wm6Var.invoke(r2, a05Var);
        }
        return r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, R> R foldIndexed(@dza T[] tArr, R r2, @dza an6<? super Integer, ? super R, ? super T, ? extends R> an6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int length = tArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            r2 = an6Var.invoke(Integer.valueOf(i3), r2, tArr[i2]);
            i2++;
            i3++;
        }
        return r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, R> R foldRight(@dza T[] tArr, R r2, @dza wm6<? super T, ? super R, ? extends R> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (int lastIndex = getLastIndex(tArr); lastIndex >= 0; lastIndex--) {
            r2 = wm6Var.invoke(tArr[lastIndex], r2);
        }
        return r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, R> R foldRightIndexed(@dza T[] tArr, R r2, @dza an6<? super Integer, ? super T, ? super R, ? extends R> an6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        for (int lastIndex = getLastIndex(tArr); lastIndex >= 0; lastIndex--) {
            r2 = an6Var.invoke(Integer.valueOf(lastIndex), tArr[lastIndex], r2);
        }
        return r2;
    }

    public static final <T> void forEach(@dza T[] tArr, @dza gm6<? super T, u1h> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (T t : tArr) {
            gm6Var.invoke(t);
        }
    }

    public static final <T> void forEachIndexed(@dza T[] tArr, @dza wm6<? super Integer, ? super T, u1h> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int length = tArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            wm6Var.invoke(Integer.valueOf(i3), tArr[i2]);
            i2++;
            i3++;
        }
    }

    @dza
    public static <T> lu7 getIndices(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return new lu7(0, getLastIndex(tArr));
    }

    public static <T> int getLastIndex(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return tArr.length - 1;
    }

    @bq7
    private static final <T> T getOrElse(T[] tArr, int i2, gm6<? super Integer, ? extends T> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i2 < 0 || i2 >= tArr.length) ? gm6Var.invoke(Integer.valueOf(i2)) : tArr[i2];
    }

    @k1b
    public static <T> T getOrNull(@dza T[] tArr, int i2) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (i2 < 0 || i2 >= tArr.length) {
            return null;
        }
        return tArr[i2];
    }

    @dza
    public static final <T, K> Map<K, List<T>> groupBy(@dza T[] tArr, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : tArr) {
            K kInvoke = gm6Var.invoke(t);
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(t);
        }
        return linkedHashMap;
    }

    @dza
    public static final <T, K, M extends Map<? super K, List<T>>> M groupByTo(@dza T[] tArr, @dza M m2, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (T t : tArr) {
            K kInvoke = gm6Var.invoke(t);
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(t);
        }
        return m2;
    }

    @dza
    @nxe(version = "1.1")
    public static final <T, K> jz6<T, K> groupingBy(@dza T[] tArr, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        return new s(tArr, gm6Var);
    }

    public static <T> int indexOf(@dza T[] tArr, T t) {
        t08.checkNotNullParameter(tArr, "<this>");
        int i2 = 0;
        if (t == null) {
            int length = tArr.length;
            while (i2 < length) {
                if (tArr[i2] == null) {
                    return i2;
                }
                i2++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i2 < length2) {
            if (t08.areEqual(t, tArr[i2])) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static final <T> int indexOfFirst(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = tArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (gm6Var.invoke(tArr[i2]).booleanValue()) {
                return i2;
            }
        }
        return -1;
    }

    public static final <T> int indexOfLast(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = tArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (gm6Var.invoke(tArr[length]).booleanValue()) {
                    return length;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return -1;
    }

    @dza
    public static final <T> Set<T> intersect(@dza T[] tArr, @dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<T> mutableSet = toMutableSet(tArr);
        y82.retainAll(mutableSet, iterable);
        return mutableSet;
    }

    @bq7
    private static final <T> boolean isEmpty(T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return tArr.length == 0;
    }

    @bq7
    private static final <T> boolean isNotEmpty(T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return !(tArr.length == 0);
    }

    @dza
    public static final <T, A extends Appendable> A joinTo(@dza T[] tArr, @dza A a2, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super T, ? extends CharSequence> gm6Var) throws IOException {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(a2, "buffer");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        a2.append(charSequence2);
        int i3 = 0;
        for (T t : tArr) {
            i3++;
            if (i3 > 1) {
                a2.append(charSequence);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            jlf.appendElement(a2, t, gm6Var);
        }
        if (i2 >= 0 && i3 > i2) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    @dza
    public static final <T> String joinToString(@dza T[] tArr, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super T, ? extends CharSequence> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        return ((StringBuilder) joinTo(tArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i2, charSequence4, gm6Var)).toString();
    }

    public static /* synthetic */ String joinToString$default(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, gm6 gm6Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i3 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i3 & 4) == 0 ? charSequence3 : "";
        if ((i3 & 8) != 0) {
            i2 = -1;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i3 & 32) != 0) {
            gm6Var = null;
        }
        return joinToString(objArr, charSequence, charSequence5, charSequence6, i4, charSequence7, gm6Var);
    }

    public static <T> T last(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[getLastIndex(tArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static <T> int lastIndexOf(@dza T[] tArr, T t) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (t == null) {
            int length = tArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i2 = length - 1;
                    if (tArr[length] == null) {
                        return length;
                    }
                    if (i2 >= 0) {
                        length = i2;
                    }
                }
            }
        } else {
            int length2 = tArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i3 = length2 - 1;
                    if (t08.areEqual(t, tArr[length2])) {
                        return length2;
                    }
                    if (i3 < 0) {
                        break;
                    }
                    length2 = i3;
                }
            }
        }
        return -1;
    }

    @k1b
    public static <T> T lastOrNull(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[tArr.length - 1];
    }

    @dza
    public static final <T, R> List<R> map(@dza T[] tArr, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList(tArr.length);
        for (T t : tArr) {
            arrayList.add(gm6Var.invoke(t));
        }
        return arrayList;
    }

    @dza
    public static final <T, R> List<R> mapIndexed(@dza T[] tArr, @dza wm6<? super Integer, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList(tArr.length);
        int length = tArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            arrayList.add(wm6Var.invoke(Integer.valueOf(i3), tArr[i2]));
            i2++;
            i3++;
        }
        return arrayList;
    }

    @dza
    public static final <T, R> List<R> mapIndexedNotNull(@dza T[] tArr, @dza wm6<? super Integer, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int length = tArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = i3 + 1;
            R rInvoke = wm6Var.invoke(Integer.valueOf(i3), tArr[i2]);
            if (rInvoke != null) {
                arrayList.add(rInvoke);
            }
            i2++;
            i3 = i4;
        }
        return arrayList;
    }

    @dza
    public static final <T, R, C extends Collection<? super R>> C mapIndexedNotNullTo(@dza T[] tArr, @dza C c2, @dza wm6<? super Integer, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = tArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = i3 + 1;
            R rInvoke = wm6Var.invoke(Integer.valueOf(i3), tArr[i2]);
            if (rInvoke != null) {
                c2.add(rInvoke);
            }
            i2++;
            i3 = i4;
        }
        return c2;
    }

    @dza
    public static final <T, R, C extends Collection<? super R>> C mapIndexedTo(@dza T[] tArr, @dza C c2, @dza wm6<? super Integer, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = tArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            c2.add(wm6Var.invoke(Integer.valueOf(i3), tArr[i2]));
            i2++;
            i3++;
        }
        return c2;
    }

    @dza
    public static final <T, R> List<R> mapNotNull(@dza T[] tArr, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            R rInvoke = gm6Var.invoke(t);
            if (rInvoke != null) {
                arrayList.add(rInvoke);
            }
        }
        return arrayList;
    }

    @dza
    public static final <T, R, C extends Collection<? super R>> C mapNotNullTo(@dza T[] tArr, @dza C c2, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (T t : tArr) {
            R rInvoke = gm6Var.invoke(t);
            if (rInvoke != null) {
                c2.add(rInvoke);
            }
        }
        return c2;
    }

    @dza
    public static final <T, R, C extends Collection<? super R>> C mapTo(@dza T[] tArr, @dza C c2, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (T t : tArr) {
            c2.add(gm6Var.invoke(t));
        }
        return c2;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <T, R extends Comparable<? super R>> T maxByOrNull(@dza T[] tArr, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        int lastIndex = getLastIndex(tArr);
        if (lastIndex == 0) {
            return t;
        }
        R rInvoke = gm6Var.invoke(t);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                T t2 = tArr[i2];
                R rInvoke2 = gm6Var.invoke(t2);
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    t = t2;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return t;
    }

    @fb8(name = "maxByOrThrow")
    @nxe(version = "1.7")
    public static final <T, R extends Comparable<? super R>> T maxByOrThrow(@dza T[] tArr, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        T t = tArr[0];
        int lastIndex = getLastIndex(tArr);
        if (lastIndex == 0) {
            return t;
        }
        R rInvoke = gm6Var.invoke(t);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                T t2 = tArr[i2];
                R rInvoke2 = gm6Var.invoke(t2);
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    t = t2;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return t;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T> double maxOf(T[] tArr, gm6<? super T, Double> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = gm6Var.invoke(tArr[0]).doubleValue();
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(tArr[i2]).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final <T> Double m55maxOfOrNull(T[] tArr, gm6<? super T, Double> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(tArr[0]).doubleValue();
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(tArr[i2]).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T, R> R maxOfWith(T[] tArr, Comparator<? super R> comparator, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke(tArr[0]);
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(tArr[i2]);
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T, R> R maxOfWithOrNull(T[] tArr, Comparator<? super R> comparator, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(tArr[0]);
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(tArr[i2]);
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Double maxOrNull(@dza Double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = dArr[0].doubleValue();
        int lastIndex = getLastIndex(dArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, dArr[i2].doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @fb8(name = "maxOrThrow")
    @nxe(version = "1.7")
    public static final double maxOrThrow(@dza Double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = dArr[0].doubleValue();
        int lastIndex = getLastIndex(dArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, dArr[i2].doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return dDoubleValue;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <T> T maxWithOrNull(@dza T[] tArr, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                T t2 = tArr[i2];
                if (comparator.compare(t, t2) < 0) {
                    t = t2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return t;
    }

    @fb8(name = "maxWithOrThrow")
    @nxe(version = "1.7")
    public static final <T> T maxWithOrThrow(@dza T[] tArr, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        T t = tArr[0];
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                T t2 = tArr[i2];
                if (comparator.compare(t, t2) < 0) {
                    t = t2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return t;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <T, R extends Comparable<? super R>> T minByOrNull(@dza T[] tArr, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        int lastIndex = getLastIndex(tArr);
        if (lastIndex == 0) {
            return t;
        }
        R rInvoke = gm6Var.invoke(t);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                T t2 = tArr[i2];
                R rInvoke2 = gm6Var.invoke(t2);
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    t = t2;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return t;
    }

    @fb8(name = "minByOrThrow")
    @nxe(version = "1.7")
    public static final <T, R extends Comparable<? super R>> T minByOrThrow(@dza T[] tArr, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        T t = tArr[0];
        int lastIndex = getLastIndex(tArr);
        if (lastIndex == 0) {
            return t;
        }
        R rInvoke = gm6Var.invoke(t);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                T t2 = tArr[i2];
                R rInvoke2 = gm6Var.invoke(t2);
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    t = t2;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return t;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T> double minOf(T[] tArr, gm6<? super T, Double> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = gm6Var.invoke(tArr[0]).doubleValue();
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(tArr[i2]).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final <T> Double m91minOfOrNull(T[] tArr, gm6<? super T, Double> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(tArr[0]).doubleValue();
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(tArr[i2]).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T, R> R minOfWith(T[] tArr, Comparator<? super R> comparator, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke(tArr[0]);
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(tArr[i2]);
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T, R> R minOfWithOrNull(T[] tArr, Comparator<? super R> comparator, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(tArr[0]);
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(tArr[i2]);
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Double minOrNull(@dza Double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = dArr[0].doubleValue();
        int lastIndex = getLastIndex(dArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, dArr[i2].doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @fb8(name = "minOrThrow")
    @nxe(version = "1.7")
    public static final double minOrThrow(@dza Double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = dArr[0].doubleValue();
        int lastIndex = getLastIndex(dArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, dArr[i2].doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return dDoubleValue;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <T> T minWithOrNull(@dza T[] tArr, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                T t2 = tArr[i2];
                if (comparator.compare(t, t2) > 0) {
                    t = t2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return t;
    }

    @fb8(name = "minWithOrThrow")
    @nxe(version = "1.7")
    public static final <T> T minWithOrThrow(@dza T[] tArr, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        T t = tArr[0];
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                T t2 = tArr[i2];
                if (comparator.compare(t, t2) > 0) {
                    t = t2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return t;
    }

    public static final <T> boolean none(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return tArr.length == 0;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <T> T[] onEach(T[] tArr, gm6<? super T, u1h> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (T t : tArr) {
            gm6Var.invoke(t);
        }
        return tArr;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <T> T[] onEachIndexed(T[] tArr, wm6<? super Integer, ? super T, u1h> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int length = tArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            wm6Var.invoke(Integer.valueOf(i3), tArr[i2]);
            i2++;
            i3++;
        }
        return tArr;
    }

    @dza
    public static final <T> zvb<List<T>, List<T>> partition(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (T t : tArr) {
            if (gm6Var.invoke(t).booleanValue()) {
                arrayList.add(t);
            } else {
                arrayList2.add(t);
            }
        }
        return new zvb<>(arrayList, arrayList2);
    }

    @bq7
    @nxe(version = "1.3")
    private static final <T> T random(T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return (T) random(tArr, j6d.a);
    }

    @bq7
    @nxe(version = "1.4")
    private static final <T> T randomOrNull(T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return (T) randomOrNull(tArr, j6d.a);
    }

    public static final <S, T extends S> S reduce(@dza T[] tArr, @dza wm6<? super S, ? super T, ? extends S> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (tArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        S sInvoke = (Object) tArr[0];
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                sInvoke = wm6Var.invoke(sInvoke, (Object) tArr[i2]);
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return sInvoke;
    }

    public static final <S, T extends S> S reduceIndexed(@dza T[] tArr, @dza an6<? super Integer, ? super S, ? super T, ? extends S> an6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (tArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        S sInvoke = (Object) tArr[0];
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                sInvoke = an6Var.invoke(Integer.valueOf(i2), sInvoke, (Object) tArr[i2]);
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return sInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <S, T extends S> S reduceIndexedOrNull(@dza T[] tArr, @dza an6<? super Integer, ? super S, ? super T, ? extends S> an6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (tArr.length == 0) {
            return null;
        }
        S sInvoke = (Object) tArr[0];
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                sInvoke = an6Var.invoke(Integer.valueOf(i2), sInvoke, (Object) tArr[i2]);
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return sInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <S, T extends S> S reduceOrNull(@dza T[] tArr, @dza wm6<? super S, ? super T, ? extends S> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (tArr.length == 0) {
            return null;
        }
        S sInvoke = (Object) tArr[0];
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                sInvoke = wm6Var.invoke(sInvoke, (Object) tArr[i2]);
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return sInvoke;
    }

    public static final <S, T extends S> S reduceRight(@dza T[] tArr, @dza wm6<? super T, ? super S, ? extends S> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = getLastIndex(tArr);
        if (lastIndex < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        S sInvoke = (S) tArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            sInvoke = wm6Var.invoke((Object) tArr[i2], sInvoke);
        }
        return sInvoke;
    }

    public static final <S, T extends S> S reduceRightIndexed(@dza T[] tArr, @dza an6<? super Integer, ? super T, ? super S, ? extends S> an6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = getLastIndex(tArr);
        if (lastIndex < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        S sInvoke = (S) tArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            sInvoke = an6Var.invoke(Integer.valueOf(i2), (Object) tArr[i2], sInvoke);
        }
        return sInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <S, T extends S> S reduceRightIndexedOrNull(@dza T[] tArr, @dza an6<? super Integer, ? super T, ? super S, ? extends S> an6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = getLastIndex(tArr);
        if (lastIndex < 0) {
            return null;
        }
        S sInvoke = (S) tArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            sInvoke = an6Var.invoke(Integer.valueOf(i2), (Object) tArr[i2], sInvoke);
        }
        return sInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <S, T extends S> S reduceRightOrNull(@dza T[] tArr, @dza wm6<? super T, ? super S, ? extends S> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = getLastIndex(tArr);
        if (lastIndex < 0) {
            return null;
        }
        S sInvoke = (S) tArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            sInvoke = wm6Var.invoke((Object) tArr[i2], sInvoke);
        }
        return sInvoke;
    }

    @dza
    public static final <T> T[] requireNoNulls(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        for (T t : tArr) {
            if (t == null) {
                throw new IllegalArgumentException("null element found in " + tArr + jo7.c);
            }
        }
        return tArr;
    }

    public static final <T> void reverse(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        int length = (tArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int lastIndex = getLastIndex(tArr);
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            T t = tArr[i2];
            tArr[i2] = tArr[lastIndex];
            tArr[lastIndex] = t;
            lastIndex--;
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    @dza
    public static final <T> List<T> reversed(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (tArr.length == 0) {
            return t82.emptyList();
        }
        List<T> mutableList = toMutableList(tArr);
        a92.reverse(mutableList);
        return mutableList;
    }

    @dza
    public static final <T> T[] reversedArray(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) o70.arrayOfNulls(tArr, tArr.length);
        int lastIndex = getLastIndex(tArr);
        if (lastIndex >= 0) {
            int i2 = 0;
            while (true) {
                tArr2[lastIndex - i2] = tArr[i2];
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return tArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    @nxe(version = "1.4")
    public static final <T, R> List<R> runningFold(@dza T[] tArr, R r2, @dza wm6<? super R, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (tArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(tArr.length + 1);
        arrayList.add(r2);
        for (a05 a05Var : tArr) {
            r2 = wm6Var.invoke(r2, a05Var);
            arrayList.add(r2);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    @nxe(version = "1.4")
    public static final <T, R> List<R> runningFoldIndexed(@dza T[] tArr, R r2, @dza an6<? super Integer, ? super R, ? super T, ? extends R> an6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (tArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(tArr.length + 1);
        arrayList.add(r2);
        int length = tArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, tArr[i2]);
            arrayList.add(r2);
        }
        return arrayList;
    }

    @dza
    @nxe(version = "1.4")
    public static final <S, T extends S> List<S> runningReduce(@dza T[] tArr, @dza wm6<? super S, ? super T, ? extends S> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (tArr.length == 0) {
            return t82.emptyList();
        }
        S sInvoke = (Object) tArr[0];
        ArrayList arrayList = new ArrayList(tArr.length);
        arrayList.add(sInvoke);
        int length = tArr.length;
        for (int i2 = 1; i2 < length; i2++) {
            sInvoke = wm6Var.invoke(sInvoke, (Object) tArr[i2]);
            arrayList.add(sInvoke);
        }
        return arrayList;
    }

    @dza
    @nxe(version = "1.4")
    public static final <S, T extends S> List<S> runningReduceIndexed(@dza T[] tArr, @dza an6<? super Integer, ? super S, ? super T, ? extends S> an6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (tArr.length == 0) {
            return t82.emptyList();
        }
        S sInvoke = (Object) tArr[0];
        ArrayList arrayList = new ArrayList(tArr.length);
        arrayList.add(sInvoke);
        int length = tArr.length;
        for (int i2 = 1; i2 < length; i2++) {
            sInvoke = an6Var.invoke(Integer.valueOf(i2), sInvoke, (Object) tArr[i2]);
            arrayList.add(sInvoke);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> scan(byte[] bArr, R r2, wm6<? super R, ? super Byte, ? extends R> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (bArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(bArr.length + 1);
        arrayList.add(r2);
        for (byte b2 : bArr) {
            r2 = wm6Var.invoke(r2, Byte.valueOf(b2));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> scanIndexed(byte[] bArr, R r2, an6<? super Integer, ? super R, ? super Byte, ? extends R> an6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (bArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(bArr.length + 1);
        arrayList.add(r2);
        int length = bArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, Byte.valueOf(bArr[i2]));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @nxe(version = "1.4")
    public static final <T> void shuffle(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        shuffle(tArr, j6d.a);
    }

    public static final <T> T single(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return tArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @k1b
    public static <T> T singleOrNull(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    @dza
    public static <T> List<T> slice(@dza T[] tArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? t82.emptyList() : q70.asList(q70.copyOfRange(tArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1));
    }

    @dza
    public static final <T> T[] sliceArray(@dza T[] tArr, @dza Collection<Integer> collection) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(collection, "indices");
        T[] tArr2 = (T[]) o70.arrayOfNulls(tArr, collection.size());
        Iterator<Integer> it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            tArr2[i2] = tArr[it.next().intValue()];
            i2++;
        }
        return tArr2;
    }

    public static final <T, R extends Comparable<? super R>> void sortBy(@dza T[] tArr, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length > 1) {
            q70.sortWith(tArr, new wd2.a(gm6Var));
        }
    }

    public static final <T, R extends Comparable<? super R>> void sortByDescending(@dza T[] tArr, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length > 1) {
            q70.sortWith(tArr, new wd2.c(gm6Var));
        }
    }

    public static final <T extends Comparable<? super T>> void sortDescending(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        q70.sortWith(tArr, wd2.reverseOrder());
    }

    @dza
    public static final <T extends Comparable<? super T>> List<T> sorted(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return q70.asList(sortedArray(tArr));
    }

    @dza
    public static final <T extends Comparable<? super T>> T[] sortedArray(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (tArr.length == 0) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        T[] tArr2 = (T[]) ((Comparable[]) objArrCopyOf);
        q70.sort((Object[]) tArr2);
        return tArr2;
    }

    @dza
    public static final <T extends Comparable<? super T>> T[] sortedArrayDescending(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (tArr.length == 0) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        T[] tArr2 = (T[]) ((Comparable[]) objArrCopyOf);
        q70.sortWith(tArr2, wd2.reverseOrder());
        return tArr2;
    }

    @dza
    public static final <T> T[] sortedArrayWith(@dza T[] tArr, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length);
        t08.checkNotNullExpressionValue(tArr2, "copyOf(...)");
        q70.sortWith(tArr2, comparator);
        return tArr2;
    }

    @dza
    public static final <T, R extends Comparable<? super R>> List<T> sortedBy(@dza T[] tArr, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(tArr, new wd2.a(gm6Var));
    }

    @dza
    public static final <T, R extends Comparable<? super R>> List<T> sortedByDescending(@dza T[] tArr, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(tArr, new wd2.c(gm6Var));
    }

    @dza
    public static final <T extends Comparable<? super T>> List<T> sortedDescending(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return sortedWith(tArr, wd2.reverseOrder());
    }

    @dza
    public static <T> List<T> sortedWith(@dza T[] tArr, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return q70.asList(sortedArrayWith(tArr, comparator));
    }

    @dza
    public static final <T> Set<T> subtract(@dza T[] tArr, @dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<T> mutableSet = toMutableSet(tArr);
        y82.removeAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final int sum(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        int i2 = 0;
        for (byte b2 : bArr) {
            i2 += b2;
        }
        return i2;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final <T> int sumBy(@dza T[] tArr, @dza gm6<? super T, Integer> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (T t : tArr) {
            iIntValue += gm6Var.invoke(t).intValue();
        }
        return iIntValue;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final <T> double sumByDouble(@dza T[] tArr, @dza gm6<? super T, Double> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (T t : tArr) {
            dDoubleValue += gm6Var.invoke(t).doubleValue();
        }
        return dDoubleValue;
    }

    @fb8(name = "sumOfByte")
    public static final int sumOfByte(@dza Byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        int iByteValue = 0;
        for (Byte b2 : bArr) {
            iByteValue += b2.byteValue();
        }
        return iByteValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfDouble")
    @nxe(version = "1.4")
    private static final <T> double sumOfDouble(T[] tArr, gm6<? super T, Double> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (T t : tArr) {
            dDoubleValue += gm6Var.invoke(t).doubleValue();
        }
        return dDoubleValue;
    }

    @fb8(name = "sumOfFloat")
    public static final float sumOfFloat(@dza Float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        float fFloatValue = 0.0f;
        for (Float f2 : fArr) {
            fFloatValue += f2.floatValue();
        }
        return fFloatValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfInt")
    @nxe(version = "1.4")
    private static final <T> int sumOfInt(T[] tArr, gm6<? super T, Integer> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (T t : tArr) {
            iIntValue += gm6Var.invoke(t).intValue();
        }
        return iIntValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfLong")
    @nxe(version = "1.4")
    private static final <T> long sumOfLong(T[] tArr, gm6<? super T, Long> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jLongValue = 0;
        for (T t : tArr) {
            jLongValue += gm6Var.invoke(t).longValue();
        }
        return jLongValue;
    }

    @fb8(name = "sumOfShort")
    public static final int sumOfShort(@dza Short[] shArr) {
        t08.checkNotNullParameter(shArr, "<this>");
        int iShortValue = 0;
        for (Short sh : shArr) {
            iShortValue += sh.shortValue();
        }
        return iShortValue;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfUInt")
    @nxe(version = "1.5")
    private static final <T> int sumOfUInt(T[] tArr, gm6<? super T, qxg> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM4029constructorimpl = qxg.m4029constructorimpl(0);
        for (T t : tArr) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(t).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfULong")
    @nxe(version = "1.5")
    private static final <T> long sumOfULong(T[] tArr, gm6<? super T, iyg> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jM2347constructorimpl = iyg.m2347constructorimpl(0L);
        for (T t : tArr) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + gm6Var.invoke(t).m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @dza
    public static final <T> List<T> take(@dza T[] tArr, int i2) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t82.emptyList();
        }
        if (i2 >= tArr.length) {
            return toList(tArr);
        }
        if (i2 == 1) {
            return s82.listOf(tArr[0]);
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        for (T t : tArr) {
            arrayList.add(t);
            i3++;
            if (i3 == i2) {
                break;
            }
        }
        return arrayList;
    }

    @dza
    public static final <T> List<T> takeLast(@dza T[] tArr, int i2) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t82.emptyList();
        }
        int length = tArr.length;
        if (i2 >= length) {
            return toList(tArr);
        }
        if (i2 == 1) {
            return s82.listOf(tArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = length - i2; i3 < length; i3++) {
            arrayList.add(tArr[i3]);
        }
        return arrayList;
    }

    @dza
    public static final <T> List<T> takeLastWhile(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = getLastIndex(tArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(tArr[lastIndex]).booleanValue()) {
                return drop(tArr, lastIndex + 1);
            }
        }
        return toList(tArr);
    }

    @dza
    public static final <T> List<T> takeWhile(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            if (!gm6Var.invoke(t).booleanValue()) {
                break;
            }
            arrayList.add(t);
        }
        return arrayList;
    }

    @dza
    public static final boolean[] toBooleanArray(@dza Boolean[] boolArr) {
        t08.checkNotNullParameter(boolArr, "<this>");
        int length = boolArr.length;
        boolean[] zArr = new boolean[length];
        for (int i2 = 0; i2 < length; i2++) {
            zArr[i2] = boolArr[i2].booleanValue();
        }
        return zArr;
    }

    @dza
    public static final byte[] toByteArray(@dza Byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            bArr2[i2] = bArr[i2].byteValue();
        }
        return bArr2;
    }

    @dza
    public static final char[] toCharArray(@dza Character[] chArr) {
        t08.checkNotNullParameter(chArr, "<this>");
        int length = chArr.length;
        char[] cArr = new char[length];
        for (int i2 = 0; i2 < length; i2++) {
            cArr[i2] = chArr[i2].charValue();
        }
        return cArr;
    }

    @dza
    public static final <T, C extends Collection<? super T>> C toCollection(@dza T[] tArr, @dza C c2) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        for (T t : tArr) {
            c2.add(t);
        }
        return c2;
    }

    @dza
    public static final double[] toDoubleArray(@dza Double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        int length = dArr.length;
        double[] dArr2 = new double[length];
        for (int i2 = 0; i2 < length; i2++) {
            dArr2[i2] = dArr[i2].doubleValue();
        }
        return dArr2;
    }

    @dza
    public static final float[] toFloatArray(@dza Float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        int length = fArr.length;
        float[] fArr2 = new float[length];
        for (int i2 = 0; i2 < length; i2++) {
            fArr2[i2] = fArr[i2].floatValue();
        }
        return fArr2;
    }

    @dza
    public static final <T> HashSet<T> toHashSet(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return (HashSet) toCollection(tArr, new HashSet(og9.mapCapacity(tArr.length)));
    }

    @dza
    public static final int[] toIntArray(@dza Integer[] numArr) {
        t08.checkNotNullParameter(numArr, "<this>");
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = numArr[i2].intValue();
        }
        return iArr;
    }

    @dza
    public static <T> List<T> toList(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? toMutableList(tArr) : s82.listOf(tArr[0]);
        }
        return t82.emptyList();
    }

    @dza
    public static final long[] toLongArray(@dza Long[] lArr) {
        t08.checkNotNullParameter(lArr, "<this>");
        int length = lArr.length;
        long[] jArr = new long[length];
        for (int i2 = 0; i2 < length; i2++) {
            jArr[i2] = lArr[i2].longValue();
        }
        return jArr;
    }

    @dza
    public static <T> List<T> toMutableList(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return new ArrayList(t82.asCollection(tArr));
    }

    @dza
    public static final <T> Set<T> toMutableSet(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return (Set) toCollection(tArr, new LinkedHashSet(og9.mapCapacity(tArr.length)));
    }

    @dza
    public static final <T> Set<T> toSet(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? (Set) toCollection(tArr, new LinkedHashSet(og9.mapCapacity(tArr.length))) : une.setOf(tArr[0]);
        }
        return vne.emptySet();
    }

    @dza
    public static final short[] toShortArray(@dza Short[] shArr) {
        t08.checkNotNullParameter(shArr, "<this>");
        int length = shArr.length;
        short[] sArr = new short[length];
        for (int i2 = 0; i2 < length; i2++) {
            sArr[i2] = shArr[i2].shortValue();
        }
        return sArr;
    }

    @dza
    public static final <T> Set<T> union(@dza T[] tArr, @dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<T> mutableSet = toMutableSet(tArr);
        y82.addAll(mutableSet, iterable);
        return mutableSet;
    }

    @dza
    public static <T> Iterable<zn7<T>> withIndex(@dza final T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return new ao7(new dm6() { // from class: x70
            @Override // defpackage.dm6
            public final Object invoke() {
                return h60.iterator(tArr);
            }
        });
    }

    @dza
    public static final <T, R, V> List<V> zip(@dza T[] tArr, @dza R[] rArr, @dza wm6<? super T, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(tArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(wm6Var.invoke(tArr[i2], rArr[i2]));
        }
        return arrayList;
    }

    public static final boolean all(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (byte b2 : bArr) {
            if (!gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static boolean any(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return !(bArr.length == 0);
    }

    public static final double average(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        double d2 = 0.0d;
        int i2 = 0;
        for (short s2 : sArr) {
            d2 += (double) s2;
            i2++;
        }
        if (i2 == 0) {
            return Double.NaN;
        }
        return d2 / ((double) i2);
    }

    @bq7
    private static final byte component1(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return bArr[0];
    }

    @bq7
    private static final byte component2(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return bArr[1];
    }

    @bq7
    private static final byte component3(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return bArr[2];
    }

    @bq7
    private static final byte component4(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return bArr[3];
    }

    @bq7
    private static final byte component5(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return bArr[4];
    }

    public static boolean contains(@dza byte[] bArr, byte b2) {
        t08.checkNotNullParameter(bArr, "<this>");
        return indexOf(bArr, b2) >= 0;
    }

    @bq7
    private static final int count(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return bArr.length;
    }

    @dza
    public static final List<Byte> distinct(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return d92.toList(toMutableSet(bArr));
    }

    @bq7
    private static final byte elementAtOrElse(byte[] bArr, int i2, gm6<? super Integer, Byte> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i2 < 0 || i2 >= bArr.length) ? gm6Var.invoke(Integer.valueOf(i2)).byteValue() : bArr[i2];
    }

    @bq7
    private static final Byte elementAtOrNull(byte[] bArr, int i2) {
        t08.checkNotNullParameter(bArr, "<this>");
        return getOrNull(bArr, i2);
    }

    @dza
    public static final <C extends Collection<? super Byte>> C filterNotTo(@dza byte[] bArr, @dza C c2, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (byte b2 : bArr) {
            if (!gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                c2.add(Byte.valueOf(b2));
            }
        }
        return c2;
    }

    @dza
    public static final <C extends Collection<? super Byte>> C filterTo(@dza byte[] bArr, @dza C c2, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (byte b2 : bArr) {
            if (gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                c2.add(Byte.valueOf(b2));
            }
        }
        return c2;
    }

    @bq7
    private static final Byte find(byte[] bArr, gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (byte b2 : bArr) {
            if (gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                return Byte.valueOf(b2);
            }
        }
        return null;
    }

    @k1b
    public static final Byte firstOrNull(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (bArr.length == 0) {
            return null;
        }
        return Byte.valueOf(bArr[0]);
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterable")
    @nxe(version = "1.4")
    private static final <R> List<R> flatMapIndexedIterable(byte[] bArr, wm6<? super Integer, ? super Byte, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(arrayList, wm6Var.invoke(Integer.valueOf(i3), Byte.valueOf(bArr[i2])));
            i2++;
            i3++;
        }
        return arrayList;
    }

    public static final <R> R fold(@dza byte[] bArr, R r2, @dza wm6<? super R, ? super Byte, ? extends R> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (byte b2 : bArr) {
            r2 = wm6Var.invoke(r2, Byte.valueOf(b2));
        }
        return r2;
    }

    public static final <R> R foldIndexed(@dza byte[] bArr, R r2, @dza an6<? super Integer, ? super R, ? super Byte, ? extends R> an6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            r2 = an6Var.invoke(Integer.valueOf(i3), r2, Byte.valueOf(bArr[i2]));
            i2++;
            i3++;
        }
        return r2;
    }

    public static final void forEach(@dza byte[] bArr, @dza gm6<? super Byte, u1h> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (byte b2 : bArr) {
            gm6Var.invoke(Byte.valueOf(b2));
        }
    }

    public static final void forEachIndexed(@dza byte[] bArr, @dza wm6<? super Integer, ? super Byte, u1h> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            wm6Var.invoke(Integer.valueOf(i3), Byte.valueOf(bArr[i2]));
            i2++;
            i3++;
        }
    }

    @dza
    public static lu7 getIndices(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return new lu7(0, getLastIndex(bArr));
    }

    public static int getLastIndex(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return bArr.length - 1;
    }

    @bq7
    private static final byte getOrElse(byte[] bArr, int i2, gm6<? super Integer, Byte> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i2 < 0 || i2 >= bArr.length) ? gm6Var.invoke(Integer.valueOf(i2)).byteValue() : bArr[i2];
    }

    @k1b
    public static final Byte getOrNull(@dza byte[] bArr, int i2) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (i2 < 0 || i2 >= bArr.length) {
            return null;
        }
        return Byte.valueOf(bArr[i2]);
    }

    @bq7
    private static final boolean isEmpty(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return bArr.length == 0;
    }

    @bq7
    private static final boolean isNotEmpty(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return !(bArr.length == 0);
    }

    @dza
    public static final String joinToString(@dza byte[] bArr, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super Byte, ? extends CharSequence> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        return ((StringBuilder) joinTo(bArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i2, charSequence4, gm6Var)).toString();
    }

    public static /* synthetic */ String joinToString$default(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, gm6 gm6Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i3 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i3 & 4) == 0 ? charSequence3 : "";
        if ((i3 & 8) != 0) {
            i2 = -1;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i3 & 32) != 0) {
            gm6Var = null;
        }
        return joinToString(bArr, charSequence, charSequence5, charSequence6, i4, charSequence7, (gm6<? super Byte, ? extends CharSequence>) gm6Var);
    }

    @k1b
    public static final Byte lastOrNull(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (bArr.length == 0) {
            return null;
        }
        return Byte.valueOf(bArr[bArr.length - 1]);
    }

    public static final boolean none(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return bArr.length == 0;
    }

    @bq7
    @nxe(version = "1.4")
    private static final byte[] onEach(byte[] bArr, gm6<? super Byte, u1h> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (byte b2 : bArr) {
            gm6Var.invoke(Byte.valueOf(b2));
        }
        return bArr;
    }

    @bq7
    @nxe(version = "1.4")
    private static final byte[] onEachIndexed(byte[] bArr, wm6<? super Integer, ? super Byte, u1h> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            wm6Var.invoke(Integer.valueOf(i3), Byte.valueOf(bArr[i2]));
            i2++;
            i3++;
        }
        return bArr;
    }

    @bq7
    @nxe(version = "1.3")
    private static final byte random(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return random(bArr, (j6d) j6d.a);
    }

    @bq7
    @nxe(version = "1.4")
    private static final Byte randomOrNull(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return randomOrNull(bArr, (j6d) j6d.a);
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> scan(short[] sArr, R r2, wm6<? super R, ? super Short, ? extends R> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (sArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(sArr.length + 1);
        arrayList.add(r2);
        for (short s2 : sArr) {
            r2 = wm6Var.invoke(r2, Short.valueOf(s2));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> scanIndexed(short[] sArr, R r2, an6<? super Integer, ? super R, ? super Short, ? extends R> an6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (sArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(sArr.length + 1);
        arrayList.add(r2);
        int length = sArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, Short.valueOf(sArr[i2]));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @nxe(version = "1.4")
    public static final void shuffle(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        shuffle(bArr, (j6d) j6d.a);
    }

    @k1b
    public static final Byte singleOrNull(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (bArr.length == 1) {
            return Byte.valueOf(bArr[0]);
        }
        return null;
    }

    public static final void sortDescending(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (bArr.length > 1) {
            q70.sort(bArr);
            reverse(bArr);
        }
    }

    @dza
    public static final List<Byte> sorted(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        Byte[] typedArray = q70.toTypedArray(bArr);
        q70.sort((Object[]) typedArray);
        return q70.asList(typedArray);
    }

    @dza
    public static final <R extends Comparable<? super R>> List<Byte> sortedBy(@dza byte[] bArr, @dza gm6<? super Byte, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(bArr, (Comparator<? super Byte>) new wd2.a(gm6Var));
    }

    @dza
    public static final <R extends Comparable<? super R>> List<Byte> sortedByDescending(@dza byte[] bArr, @dza gm6<? super Byte, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(bArr, (Comparator<? super Byte>) new wd2.c(gm6Var));
    }

    @dza
    public static final List<Byte> sortedDescending(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        q70.sort(bArrCopyOf);
        return reversed(bArrCopyOf);
    }

    @dza
    public static final List<Byte> sortedWith(@dza byte[] bArr, @dza Comparator<? super Byte> comparator) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        Byte[] typedArray = q70.toTypedArray(bArr);
        q70.sortWith(typedArray, comparator);
        return q70.asList(typedArray);
    }

    public static final int sum(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        int i2 = 0;
        for (short s2 : sArr) {
            i2 += s2;
        }
        return i2;
    }

    @dza
    public static final HashSet<Byte> toHashSet(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return (HashSet) toCollection(bArr, new HashSet(og9.mapCapacity(bArr.length)));
    }

    @dza
    public static final List<Byte> toMutableList(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b2 : bArr) {
            arrayList.add(Byte.valueOf(b2));
        }
        return arrayList;
    }

    @dza
    public static final Set<Byte> toMutableSet(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return (Set) toCollection(bArr, new LinkedHashSet(og9.mapCapacity(bArr.length)));
    }

    @dza
    public static final Iterable<zn7<Byte>> withIndex(@dza final byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return new ao7(new dm6() { // from class: w70
            @Override // defpackage.dm6
            public final Object invoke() {
                return i60.iterator(bArr);
            }
        });
    }

    public static final boolean all(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (short s2 : sArr) {
            if (!gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static boolean any(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return !(sArr.length == 0);
    }

    @dza
    public static final Iterable<Byte> asIterable(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return bArr.length == 0 ? t82.emptyList() : new b(bArr);
    }

    @dza
    public static final yfe<Byte> asSequence(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return bArr.length == 0 ? kge.emptySequence() : new k(bArr);
    }

    @dza
    public static final <K, M extends Map<? super K, ? super Byte>> M associateByTo(@dza byte[] bArr, @dza M m2, @dza gm6<? super Byte, ? extends K> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (byte b2 : bArr) {
            m2.put(gm6Var.invoke(Byte.valueOf(b2)), Byte.valueOf(b2));
        }
        return m2;
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M associateTo(@dza byte[] bArr, @dza M m2, @dza gm6<? super Byte, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (byte b2 : bArr) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(Byte.valueOf(b2));
            m2.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return m2;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <V, M extends Map<? super Byte, ? super V>> M associateWithTo(byte[] bArr, M m2, gm6<? super Byte, ? extends V> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        for (byte b2 : bArr) {
            m2.put(Byte.valueOf(b2), gm6Var.invoke(Byte.valueOf(b2)));
        }
        return m2;
    }

    public static final double average(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        double d2 = 0.0d;
        int i2 = 0;
        for (int i3 : iArr) {
            d2 += (double) i3;
            i2++;
        }
        if (i2 == 0) {
            return Double.NaN;
        }
        return d2 / ((double) i2);
    }

    @bq7
    private static final short component1(short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return sArr[0];
    }

    @bq7
    private static final short component2(short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return sArr[1];
    }

    @bq7
    private static final short component3(short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return sArr[2];
    }

    @bq7
    private static final short component4(short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return sArr[3];
    }

    @bq7
    private static final short component5(short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return sArr[4];
    }

    public static boolean contains(@dza short[] sArr, short s2) {
        t08.checkNotNullParameter(sArr, "<this>");
        return indexOf(sArr, s2) >= 0;
    }

    @bq7
    private static final int count(short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return sArr.length;
    }

    @dza
    public static final List<Short> distinct(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return d92.toList(toMutableSet(sArr));
    }

    @dza
    public static final List<Byte> drop(@dza byte[] bArr, int i2) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (i2 >= 0) {
            return takeLast(bArr, y6d.coerceAtLeast(bArr.length - i2, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @dza
    public static final List<Byte> dropLast(@dza byte[] bArr, int i2) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (i2 >= 0) {
            return take(bArr, y6d.coerceAtLeast(bArr.length - i2, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @bq7
    private static final short elementAtOrElse(short[] sArr, int i2, gm6<? super Integer, Short> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i2 < 0 || i2 >= sArr.length) ? gm6Var.invoke(Integer.valueOf(i2)).shortValue() : sArr[i2];
    }

    @bq7
    private static final Short elementAtOrNull(short[] sArr, int i2) {
        t08.checkNotNullParameter(sArr, "<this>");
        return getOrNull(sArr, i2);
    }

    @dza
    public static final List<Byte> filter(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (byte b2 : bArr) {
            if (gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                arrayList.add(Byte.valueOf(b2));
            }
        }
        return arrayList;
    }

    @dza
    public static final <C extends Collection<? super Byte>> C filterIndexedTo(@dza byte[] bArr, @dza C c2, @dza wm6<? super Integer, ? super Byte, Boolean> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "predicate");
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            byte b2 = bArr[i2];
            int i4 = i3 + 1;
            if (wm6Var.invoke(Integer.valueOf(i3), Byte.valueOf(b2)).booleanValue()) {
                c2.add(Byte.valueOf(b2));
            }
            i2++;
            i3 = i4;
        }
        return c2;
    }

    @dza
    public static final List<Byte> filterNot(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (byte b2 : bArr) {
            if (!gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                arrayList.add(Byte.valueOf(b2));
            }
        }
        return arrayList;
    }

    @dza
    public static final <C extends Collection<? super Short>> C filterNotTo(@dza short[] sArr, @dza C c2, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (short s2 : sArr) {
            if (!gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                c2.add(Short.valueOf(s2));
            }
        }
        return c2;
    }

    @dza
    public static final <C extends Collection<? super Short>> C filterTo(@dza short[] sArr, @dza C c2, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (short s2 : sArr) {
            if (gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                c2.add(Short.valueOf(s2));
            }
        }
        return c2;
    }

    @bq7
    private static final Short find(short[] sArr, gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (short s2 : sArr) {
            if (gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                return Short.valueOf(s2);
            }
        }
        return null;
    }

    @k1b
    public static final Short firstOrNull(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (sArr.length == 0) {
            return null;
        }
        return Short.valueOf(sArr[0]);
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterable")
    @nxe(version = "1.4")
    private static final <R> List<R> flatMapIndexedIterable(short[] sArr, wm6<? super Integer, ? super Short, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int length = sArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(arrayList, wm6Var.invoke(Integer.valueOf(i3), Short.valueOf(sArr[i2])));
            i2++;
            i3++;
        }
        return arrayList;
    }

    public static final <R> R fold(@dza short[] sArr, R r2, @dza wm6<? super R, ? super Short, ? extends R> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (short s2 : sArr) {
            r2 = wm6Var.invoke(r2, Short.valueOf(s2));
        }
        return r2;
    }

    public static final <R> R foldIndexed(@dza short[] sArr, R r2, @dza an6<? super Integer, ? super R, ? super Short, ? extends R> an6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int length = sArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            r2 = an6Var.invoke(Integer.valueOf(i3), r2, Short.valueOf(sArr[i2]));
            i2++;
            i3++;
        }
        return r2;
    }

    public static final <R> R foldRight(@dza byte[] bArr, R r2, @dza wm6<? super Byte, ? super R, ? extends R> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (int lastIndex = getLastIndex(bArr); lastIndex >= 0; lastIndex--) {
            r2 = wm6Var.invoke(Byte.valueOf(bArr[lastIndex]), r2);
        }
        return r2;
    }

    public static final <R> R foldRightIndexed(@dza byte[] bArr, R r2, @dza an6<? super Integer, ? super Byte, ? super R, ? extends R> an6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        for (int lastIndex = getLastIndex(bArr); lastIndex >= 0; lastIndex--) {
            r2 = an6Var.invoke(Integer.valueOf(lastIndex), Byte.valueOf(bArr[lastIndex]), r2);
        }
        return r2;
    }

    public static final void forEach(@dza short[] sArr, @dza gm6<? super Short, u1h> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (short s2 : sArr) {
            gm6Var.invoke(Short.valueOf(s2));
        }
    }

    public static final void forEachIndexed(@dza short[] sArr, @dza wm6<? super Integer, ? super Short, u1h> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int length = sArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            wm6Var.invoke(Integer.valueOf(i3), Short.valueOf(sArr[i2]));
            i2++;
            i3++;
        }
    }

    @dza
    public static lu7 getIndices(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return new lu7(0, getLastIndex(sArr));
    }

    public static int getLastIndex(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return sArr.length - 1;
    }

    @bq7
    private static final short getOrElse(short[] sArr, int i2, gm6<? super Integer, Short> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i2 < 0 || i2 >= sArr.length) ? gm6Var.invoke(Integer.valueOf(i2)).shortValue() : sArr[i2];
    }

    @k1b
    public static final Short getOrNull(@dza short[] sArr, int i2) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (i2 < 0 || i2 >= sArr.length) {
            return null;
        }
        return Short.valueOf(sArr[i2]);
    }

    public static final int indexOfFirst(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = bArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (gm6Var.invoke(Byte.valueOf(bArr[i2])).booleanValue()) {
                return i2;
            }
        }
        return -1;
    }

    public static final int indexOfLast(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = bArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (gm6Var.invoke(Byte.valueOf(bArr[length])).booleanValue()) {
                    return length;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return -1;
    }

    @dza
    public static final Set<Byte> intersect(@dza byte[] bArr, @dza Iterable<Byte> iterable) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Byte> mutableSet = toMutableSet(bArr);
        y82.retainAll(mutableSet, iterable);
        return mutableSet;
    }

    @bq7
    private static final boolean isEmpty(short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return sArr.length == 0;
    }

    @bq7
    private static final boolean isNotEmpty(short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return !(sArr.length == 0);
    }

    @dza
    public static final String joinToString(@dza short[] sArr, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super Short, ? extends CharSequence> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        return ((StringBuilder) joinTo(sArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i2, charSequence4, gm6Var)).toString();
    }

    public static /* synthetic */ String joinToString$default(short[] sArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, gm6 gm6Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i3 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i3 & 4) == 0 ? charSequence3 : "";
        if ((i3 & 8) != 0) {
            i2 = -1;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i3 & 32) != 0) {
            gm6Var = null;
        }
        return joinToString(sArr, charSequence, charSequence5, charSequence6, i4, charSequence7, (gm6<? super Short, ? extends CharSequence>) gm6Var);
    }

    @k1b
    public static final Short lastOrNull(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (sArr.length == 0) {
            return null;
        }
        return Short.valueOf(sArr[sArr.length - 1]);
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapIndexedTo(@dza byte[] bArr, @dza C c2, @dza wm6<? super Integer, ? super Byte, ? extends R> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            c2.add(wm6Var.invoke(Integer.valueOf(i3), Byte.valueOf(bArr[i2])));
            i2++;
            i3++;
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapTo(@dza byte[] bArr, @dza C c2, @dza gm6<? super Byte, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (byte b2 : bArr) {
            c2.add(gm6Var.invoke(Byte.valueOf(b2)));
        }
        return c2;
    }

    public static final boolean none(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return sArr.length == 0;
    }

    @bq7
    @nxe(version = "1.4")
    private static final short[] onEach(short[] sArr, gm6<? super Short, u1h> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (short s2 : sArr) {
            gm6Var.invoke(Short.valueOf(s2));
        }
        return sArr;
    }

    @bq7
    @nxe(version = "1.4")
    private static final short[] onEachIndexed(short[] sArr, wm6<? super Integer, ? super Short, u1h> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int length = sArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            wm6Var.invoke(Integer.valueOf(i3), Short.valueOf(sArr[i2]));
            i2++;
            i3++;
        }
        return sArr;
    }

    @bq7
    @nxe(version = "1.3")
    private static final short random(short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return random(sArr, (j6d) j6d.a);
    }

    @bq7
    @nxe(version = "1.4")
    private static final Short randomOrNull(short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return randomOrNull(sArr, (j6d) j6d.a);
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> scan(int[] iArr, R r2, wm6<? super R, ? super Integer, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (iArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(iArr.length + 1);
        arrayList.add(r2);
        for (int i2 : iArr) {
            r2 = wm6Var.invoke(r2, Integer.valueOf(i2));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> scanIndexed(int[] iArr, R r2, an6<? super Integer, ? super R, ? super Integer, ? extends R> an6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (iArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(iArr.length + 1);
        arrayList.add(r2);
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, Integer.valueOf(iArr[i2]));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @nxe(version = "1.4")
    public static final void shuffle(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        shuffle(sArr, (j6d) j6d.a);
    }

    @k1b
    public static final Short singleOrNull(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (sArr.length == 1) {
            return Short.valueOf(sArr[0]);
        }
        return null;
    }

    @dza
    public static final List<Byte> slice(@dza byte[] bArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? t82.emptyList() : q70.asList(q70.copyOfRange(bArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1));
    }

    @dza
    public static final List<Short> sorted(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        Short[] typedArray = q70.toTypedArray(sArr);
        q70.sort((Object[]) typedArray);
        return q70.asList(typedArray);
    }

    @dza
    public static final byte[] sortedArray(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (bArr.length == 0) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        q70.sort(bArrCopyOf);
        return bArrCopyOf;
    }

    @dza
    public static final byte[] sortedArrayDescending(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (bArr.length == 0) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        sortDescending(bArrCopyOf);
        return bArrCopyOf;
    }

    @dza
    public static final <R extends Comparable<? super R>> List<Short> sortedBy(@dza short[] sArr, @dza gm6<? super Short, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(sArr, (Comparator<? super Short>) new wd2.a(gm6Var));
    }

    @dza
    public static final <R extends Comparable<? super R>> List<Short> sortedByDescending(@dza short[] sArr, @dza gm6<? super Short, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(sArr, (Comparator<? super Short>) new wd2.c(gm6Var));
    }

    @dza
    public static final List<Short> sortedDescending(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        t08.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        q70.sort(sArrCopyOf);
        return reversed(sArrCopyOf);
    }

    @dza
    public static final List<Short> sortedWith(@dza short[] sArr, @dza Comparator<? super Short> comparator) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        Short[] typedArray = q70.toTypedArray(sArr);
        q70.sortWith(typedArray, comparator);
        return q70.asList(typedArray);
    }

    @dza
    public static final Set<Byte> subtract(@dza byte[] bArr, @dza Iterable<Byte> iterable) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Byte> mutableSet = toMutableSet(bArr);
        y82.removeAll(mutableSet, iterable);
        return mutableSet;
    }

    public static int sum(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        int i2 = 0;
        for (int i3 : iArr) {
            i2 += i3;
        }
        return i2;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final int sumBy(@dza byte[] bArr, @dza gm6<? super Byte, Integer> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (byte b2 : bArr) {
            iIntValue += gm6Var.invoke(Byte.valueOf(b2)).intValue();
        }
        return iIntValue;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final double sumByDouble(@dza byte[] bArr, @dza gm6<? super Byte, Double> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (byte b2 : bArr) {
            dDoubleValue += gm6Var.invoke(Byte.valueOf(b2)).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfDouble")
    @nxe(version = "1.4")
    private static final double sumOfDouble(byte[] bArr, gm6<? super Byte, Double> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (byte b2 : bArr) {
            dDoubleValue += gm6Var.invoke(Byte.valueOf(b2)).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfInt")
    @nxe(version = "1.4")
    private static final int sumOfInt(byte[] bArr, gm6<? super Byte, Integer> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (byte b2 : bArr) {
            iIntValue += gm6Var.invoke(Byte.valueOf(b2)).intValue();
        }
        return iIntValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfLong")
    @nxe(version = "1.4")
    private static final long sumOfLong(byte[] bArr, gm6<? super Byte, Long> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jLongValue = 0;
        for (byte b2 : bArr) {
            jLongValue += gm6Var.invoke(Byte.valueOf(b2)).longValue();
        }
        return jLongValue;
    }

    @dza
    public static final <C extends Collection<? super Byte>> C toCollection(@dza byte[] bArr, @dza C c2) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        for (byte b2 : bArr) {
            c2.add(Byte.valueOf(b2));
        }
        return c2;
    }

    @dza
    public static final HashSet<Short> toHashSet(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return (HashSet) toCollection(sArr, new HashSet(og9.mapCapacity(sArr.length)));
    }

    @dza
    public static final Set<Short> toMutableSet(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return (Set) toCollection(sArr, new LinkedHashSet(og9.mapCapacity(sArr.length)));
    }

    @dza
    public static final Set<Byte> union(@dza byte[] bArr, @dza Iterable<Byte> iterable) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Byte> mutableSet = toMutableSet(bArr);
        y82.addAll(mutableSet, iterable);
        return mutableSet;
    }

    @dza
    public static final Iterable<zn7<Short>> withIndex(@dza final short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return new ao7(new dm6() { // from class: s70
            @Override // defpackage.dm6
            public final Object invoke() {
                return i60.iterator(sArr);
            }
        });
    }

    public static final boolean all(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int i2 : iArr) {
            if (!gm6Var.invoke(Integer.valueOf(i2)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static boolean any(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return !(iArr.length == 0);
    }

    @bq7
    @nxe(version = "1.4")
    private static final <V> Map<Byte, V> associateWith(byte[] bArr, gm6<? super Byte, ? extends V> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(bArr.length), 16));
        for (byte b2 : bArr) {
            linkedHashMap.put(Byte.valueOf(b2), gm6Var.invoke(Byte.valueOf(b2)));
        }
        return linkedHashMap;
    }

    public static final double average(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        double d2 = 0.0d;
        int i2 = 0;
        for (long j2 : jArr) {
            d2 += j2;
            i2++;
        }
        if (i2 == 0) {
            return Double.NaN;
        }
        return d2 / ((double) i2);
    }

    @bq7
    private static final int component1(int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return iArr[0];
    }

    @bq7
    private static final int component2(int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return iArr[1];
    }

    @bq7
    private static final int component3(int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return iArr[2];
    }

    @bq7
    private static final int component4(int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return iArr[3];
    }

    @bq7
    private static final int component5(int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return iArr[4];
    }

    public static boolean contains(@dza int[] iArr, int i2) {
        t08.checkNotNullParameter(iArr, "<this>");
        return indexOf(iArr, i2) >= 0;
    }

    @bq7
    private static final int count(int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return iArr.length;
    }

    @dza
    public static final List<Integer> distinct(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return d92.toList(toMutableSet(iArr));
    }

    @bq7
    private static final int elementAtOrElse(int[] iArr, int i2, gm6<? super Integer, Integer> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i2 < 0 || i2 >= iArr.length) ? gm6Var.invoke(Integer.valueOf(i2)).intValue() : iArr[i2];
    }

    @bq7
    private static final Integer elementAtOrNull(int[] iArr, int i2) {
        t08.checkNotNullParameter(iArr, "<this>");
        return getOrNull(iArr, i2);
    }

    @dza
    public static final List<Byte> filterIndexed(@dza byte[] bArr, @dza wm6<? super Integer, ? super Byte, Boolean> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            byte b2 = bArr[i2];
            int i4 = i3 + 1;
            if (wm6Var.invoke(Integer.valueOf(i3), Byte.valueOf(b2)).booleanValue()) {
                arrayList.add(Byte.valueOf(b2));
            }
            i2++;
            i3 = i4;
        }
        return arrayList;
    }

    @dza
    public static final <C extends Collection<? super Integer>> C filterNotTo(@dza int[] iArr, @dza C c2, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int i2 : iArr) {
            if (!gm6Var.invoke(Integer.valueOf(i2)).booleanValue()) {
                c2.add(Integer.valueOf(i2));
            }
        }
        return c2;
    }

    @dza
    public static final <C extends Collection<? super Integer>> C filterTo(@dza int[] iArr, @dza C c2, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int i2 : iArr) {
            if (gm6Var.invoke(Integer.valueOf(i2)).booleanValue()) {
                c2.add(Integer.valueOf(i2));
            }
        }
        return c2;
    }

    @bq7
    private static final Integer find(int[] iArr, gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int i2 : iArr) {
            if (gm6Var.invoke(Integer.valueOf(i2)).booleanValue()) {
                return Integer.valueOf(i2);
            }
        }
        return null;
    }

    @bq7
    private static final Byte findLast(byte[] bArr, gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = bArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                byte b2 = bArr[length];
                if (gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                    return Byte.valueOf(b2);
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return null;
    }

    public static byte first(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (bArr.length != 0) {
            return bArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @k1b
    public static final Integer firstOrNull(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        return Integer.valueOf(iArr[0]);
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterable")
    @nxe(version = "1.4")
    private static final <R> List<R> flatMapIndexedIterable(int[] iArr, wm6<? super Integer, ? super Integer, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(arrayList, wm6Var.invoke(Integer.valueOf(i3), Integer.valueOf(iArr[i2])));
            i2++;
            i3++;
        }
        return arrayList;
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterableTo")
    @nxe(version = "1.4")
    private static final <R, C extends Collection<? super R>> C flatMapIndexedIterableTo(byte[] bArr, C c2, wm6<? super Integer, ? super Byte, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(c2, wm6Var.invoke(Integer.valueOf(i3), Byte.valueOf(bArr[i2])));
            i2++;
            i3++;
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C flatMapTo(@dza byte[] bArr, @dza C c2, @dza gm6<? super Byte, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (byte b2 : bArr) {
            y82.addAll(c2, gm6Var.invoke(Byte.valueOf(b2)));
        }
        return c2;
    }

    public static final <R> R fold(@dza int[] iArr, R r2, @dza wm6<? super R, ? super Integer, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (int i2 : iArr) {
            r2 = wm6Var.invoke(r2, Integer.valueOf(i2));
        }
        return r2;
    }

    public static final <R> R foldIndexed(@dza int[] iArr, R r2, @dza an6<? super Integer, ? super R, ? super Integer, ? extends R> an6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            r2 = an6Var.invoke(Integer.valueOf(i3), r2, Integer.valueOf(iArr[i2]));
            i2++;
            i3++;
        }
        return r2;
    }

    public static final void forEach(@dza int[] iArr, @dza gm6<? super Integer, u1h> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (int i2 : iArr) {
            gm6Var.invoke(Integer.valueOf(i2));
        }
    }

    public static final void forEachIndexed(@dza int[] iArr, @dza wm6<? super Integer, ? super Integer, u1h> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            wm6Var.invoke(Integer.valueOf(i3), Integer.valueOf(iArr[i2]));
            i2++;
            i3++;
        }
    }

    @dza
    public static lu7 getIndices(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return new lu7(0, getLastIndex(iArr));
    }

    public static int getLastIndex(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return iArr.length - 1;
    }

    @bq7
    private static final int getOrElse(int[] iArr, int i2, gm6<? super Integer, Integer> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i2 < 0 || i2 >= iArr.length) ? gm6Var.invoke(Integer.valueOf(i2)).intValue() : iArr[i2];
    }

    @k1b
    public static Integer getOrNull(@dza int[] iArr, int i2) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (i2 < 0 || i2 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i2]);
    }

    @bq7
    private static final boolean isEmpty(int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return iArr.length == 0;
    }

    @bq7
    private static final boolean isNotEmpty(int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return !(iArr.length == 0);
    }

    @dza
    public static final String joinToString(@dza int[] iArr, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super Integer, ? extends CharSequence> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        return ((StringBuilder) joinTo(iArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i2, charSequence4, gm6Var)).toString();
    }

    public static /* synthetic */ String joinToString$default(int[] iArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, gm6 gm6Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i3 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i3 & 4) == 0 ? charSequence3 : "";
        if ((i3 & 8) != 0) {
            i2 = -1;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i3 & 32) != 0) {
            gm6Var = null;
        }
        return joinToString(iArr, charSequence, charSequence5, charSequence6, i4, charSequence7, (gm6<? super Integer, ? extends CharSequence>) gm6Var);
    }

    public static byte last(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (bArr.length != 0) {
            return bArr[getLastIndex(bArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @k1b
    public static final Integer lastOrNull(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        return Integer.valueOf(iArr[iArr.length - 1]);
    }

    @dza
    public static final <R> List<R> map(@dza byte[] bArr, @dza gm6<? super Byte, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b2 : bArr) {
            arrayList.add(gm6Var.invoke(Byte.valueOf(b2)));
        }
        return arrayList;
    }

    @dza
    public static final <R> List<R> mapIndexed(@dza byte[] bArr, @dza wm6<? super Integer, ? super Byte, ? extends R> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList(bArr.length);
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            arrayList.add(wm6Var.invoke(Integer.valueOf(i3), Byte.valueOf(bArr[i2])));
            i2++;
            i3++;
        }
        return arrayList;
    }

    public static final boolean none(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return iArr.length == 0;
    }

    @bq7
    @nxe(version = "1.4")
    private static final int[] onEach(int[] iArr, gm6<? super Integer, u1h> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (int i2 : iArr) {
            gm6Var.invoke(Integer.valueOf(i2));
        }
        return iArr;
    }

    @bq7
    @nxe(version = "1.4")
    private static final int[] onEachIndexed(int[] iArr, wm6<? super Integer, ? super Integer, u1h> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            wm6Var.invoke(Integer.valueOf(i3), Integer.valueOf(iArr[i2]));
            i2++;
            i3++;
        }
        return iArr;
    }

    @bq7
    @nxe(version = "1.3")
    private static final int random(int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return random(iArr, (j6d) j6d.a);
    }

    @bq7
    @nxe(version = "1.4")
    private static final Integer randomOrNull(int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return randomOrNull(iArr, (j6d) j6d.a);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Byte reduceRightIndexedOrNull(@dza byte[] bArr, @dza an6<? super Integer, ? super Byte, ? super Byte, Byte> an6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = getLastIndex(bArr);
        if (lastIndex < 0) {
            return null;
        }
        byte bByteValue = bArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            bByteValue = an6Var.invoke(Integer.valueOf(i2), Byte.valueOf(bArr[i2]), Byte.valueOf(bByteValue)).byteValue();
        }
        return Byte.valueOf(bByteValue);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Byte reduceRightOrNull(@dza byte[] bArr, @dza wm6<? super Byte, ? super Byte, Byte> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = getLastIndex(bArr);
        if (lastIndex < 0) {
            return null;
        }
        byte bByteValue = bArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            bByteValue = wm6Var.invoke(Byte.valueOf(bArr[i2]), Byte.valueOf(bByteValue)).byteValue();
        }
        return Byte.valueOf(bByteValue);
    }

    @dza
    public static final List<Byte> reversed(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (bArr.length == 0) {
            return t82.emptyList();
        }
        List<Byte> mutableList = toMutableList(bArr);
        a92.reverse(mutableList);
        return mutableList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> scan(long[] jArr, R r2, wm6<? super R, ? super Long, ? extends R> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (jArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(jArr.length + 1);
        arrayList.add(r2);
        for (long j2 : jArr) {
            r2 = wm6Var.invoke(r2, Long.valueOf(j2));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> scanIndexed(long[] jArr, R r2, an6<? super Integer, ? super R, ? super Long, ? extends R> an6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (jArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(jArr.length + 1);
        arrayList.add(r2);
        int length = jArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, Long.valueOf(jArr[i2]));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @nxe(version = "1.4")
    public static final void shuffle(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        shuffle(iArr, (j6d) j6d.a);
    }

    @k1b
    public static final Integer singleOrNull(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (iArr.length == 1) {
            return Integer.valueOf(iArr[0]);
        }
        return null;
    }

    @dza
    public static byte[] sliceArray(@dza byte[] bArr, @dza Collection<Integer> collection) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(collection, "indices");
        byte[] bArr2 = new byte[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            bArr2[i2] = bArr[it.next().intValue()];
            i2++;
        }
        return bArr2;
    }

    @dza
    public static final List<Integer> sorted(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        Integer[] typedArray = q70.toTypedArray(iArr);
        q70.sort((Object[]) typedArray);
        return q70.asList(typedArray);
    }

    @dza
    public static final <R extends Comparable<? super R>> List<Integer> sortedBy(@dza int[] iArr, @dza gm6<? super Integer, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(iArr, (Comparator<? super Integer>) new wd2.a(gm6Var));
    }

    @dza
    public static final <R extends Comparable<? super R>> List<Integer> sortedByDescending(@dza int[] iArr, @dza gm6<? super Integer, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(iArr, (Comparator<? super Integer>) new wd2.c(gm6Var));
    }

    @dza
    public static final List<Integer> sortedDescending(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        q70.sort(iArrCopyOf);
        return reversed(iArrCopyOf);
    }

    @dza
    public static final List<Integer> sortedWith(@dza int[] iArr, @dza Comparator<? super Integer> comparator) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        Integer[] typedArray = q70.toTypedArray(iArr);
        q70.sortWith(typedArray, comparator);
        return q70.asList(typedArray);
    }

    public static long sum(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        long j2 = 0;
        for (long j3 : jArr) {
            j2 += j3;
        }
        return j2;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfUInt")
    @nxe(version = "1.5")
    private static final int sumOfUInt(byte[] bArr, gm6<? super Byte, qxg> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM4029constructorimpl = qxg.m4029constructorimpl(0);
        for (byte b2 : bArr) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(Byte.valueOf(b2)).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfULong")
    @nxe(version = "1.5")
    private static final long sumOfULong(byte[] bArr, gm6<? super Byte, iyg> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jM2347constructorimpl = iyg.m2347constructorimpl(0L);
        for (byte b2 : bArr) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + gm6Var.invoke(Byte.valueOf(b2)).m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @dza
    public static final HashSet<Integer> toHashSet(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return (HashSet) toCollection(iArr, new HashSet(og9.mapCapacity(iArr.length)));
    }

    @dza
    public static final List<Short> toMutableList(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s2 : sArr) {
            arrayList.add(Short.valueOf(s2));
        }
        return arrayList;
    }

    @dza
    public static final Set<Integer> toMutableSet(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return (Set) toCollection(iArr, new LinkedHashSet(og9.mapCapacity(iArr.length)));
    }

    @dza
    public static final Iterable<zn7<Integer>> withIndex(@dza final int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return new ao7(new dm6() { // from class: y70
            @Override // defpackage.dm6
            public final Object invoke() {
                return i60.iterator(iArr);
            }
        });
    }

    @dza
    public static final <R, V> List<V> zip(@dza byte[] bArr, @dza R[] rArr, @dza wm6<? super Byte, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(bArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(wm6Var.invoke(Byte.valueOf(bArr[i2]), rArr[i2]));
        }
        return arrayList;
    }

    public static final boolean all(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (long j2 : jArr) {
            if (!gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static boolean any(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return !(jArr.length == 0);
    }

    @dza
    public static final Iterable<Short> asIterable(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return sArr.length == 0 ? t82.emptyList() : new c(sArr);
    }

    @dza
    public static final yfe<Short> asSequence(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return sArr.length == 0 ? kge.emptySequence() : new l(sArr);
    }

    @dza
    public static final <K, V> Map<K, V> associate(@dza byte[] bArr, @dza gm6<? super Byte, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(bArr.length), 16));
        for (byte b2 : bArr) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(Byte.valueOf(b2));
            linkedHashMap.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @dza
    public static final <K> Map<K, Byte> associateBy(@dza byte[] bArr, @dza gm6<? super Byte, ? extends K> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(bArr.length), 16));
        for (byte b2 : bArr) {
            linkedHashMap.put(gm6Var.invoke(Byte.valueOf(b2)), Byte.valueOf(b2));
        }
        return linkedHashMap;
    }

    @dza
    public static final <K, M extends Map<? super K, ? super Short>> M associateByTo(@dza short[] sArr, @dza M m2, @dza gm6<? super Short, ? extends K> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (short s2 : sArr) {
            m2.put(gm6Var.invoke(Short.valueOf(s2)), Short.valueOf(s2));
        }
        return m2;
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M associateTo(@dza short[] sArr, @dza M m2, @dza gm6<? super Short, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (short s2 : sArr) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(Short.valueOf(s2));
            m2.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return m2;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <V, M extends Map<? super Short, ? super V>> M associateWithTo(short[] sArr, M m2, gm6<? super Short, ? extends V> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        for (short s2 : sArr) {
            m2.put(Short.valueOf(s2), gm6Var.invoke(Short.valueOf(s2)));
        }
        return m2;
    }

    public static final double average(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        double d2 = 0.0d;
        int i2 = 0;
        for (float f2 : fArr) {
            d2 += (double) f2;
            i2++;
        }
        if (i2 == 0) {
            return Double.NaN;
        }
        return d2 / ((double) i2);
    }

    @bq7
    private static final long component1(long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return jArr[0];
    }

    @bq7
    private static final long component2(long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return jArr[1];
    }

    @bq7
    private static final long component3(long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return jArr[2];
    }

    @bq7
    private static final long component4(long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return jArr[3];
    }

    @bq7
    private static final long component5(long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return jArr[4];
    }

    public static boolean contains(@dza long[] jArr, long j2) {
        t08.checkNotNullParameter(jArr, "<this>");
        return indexOf(jArr, j2) >= 0;
    }

    @bq7
    private static final int count(long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return jArr.length;
    }

    @dza
    public static final List<Long> distinct(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return d92.toList(toMutableSet(jArr));
    }

    @dza
    public static final List<Short> drop(@dza short[] sArr, int i2) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (i2 >= 0) {
            return takeLast(sArr, y6d.coerceAtLeast(sArr.length - i2, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @dza
    public static final List<Short> dropLast(@dza short[] sArr, int i2) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (i2 >= 0) {
            return take(sArr, y6d.coerceAtLeast(sArr.length - i2, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @dza
    public static final List<Byte> dropLastWhile(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = getLastIndex(bArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Byte.valueOf(bArr[lastIndex])).booleanValue()) {
                return take(bArr, lastIndex + 1);
            }
        }
        return t82.emptyList();
    }

    @bq7
    private static final long elementAtOrElse(long[] jArr, int i2, gm6<? super Integer, Long> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i2 < 0 || i2 >= jArr.length) ? gm6Var.invoke(Integer.valueOf(i2)).longValue() : jArr[i2];
    }

    @bq7
    private static final Long elementAtOrNull(long[] jArr, int i2) {
        t08.checkNotNullParameter(jArr, "<this>");
        return getOrNull(jArr, i2);
    }

    @dza
    public static final List<Short> filter(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (short s2 : sArr) {
            if (gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                arrayList.add(Short.valueOf(s2));
            }
        }
        return arrayList;
    }

    @dza
    public static final <C extends Collection<? super Short>> C filterIndexedTo(@dza short[] sArr, @dza C c2, @dza wm6<? super Integer, ? super Short, Boolean> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "predicate");
        int length = sArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            short s2 = sArr[i2];
            int i4 = i3 + 1;
            if (wm6Var.invoke(Integer.valueOf(i3), Short.valueOf(s2)).booleanValue()) {
                c2.add(Short.valueOf(s2));
            }
            i2++;
            i3 = i4;
        }
        return c2;
    }

    @dza
    public static final List<Short> filterNot(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (short s2 : sArr) {
            if (!gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                arrayList.add(Short.valueOf(s2));
            }
        }
        return arrayList;
    }

    @dza
    public static final <C extends Collection<? super Long>> C filterNotTo(@dza long[] jArr, @dza C c2, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (long j2 : jArr) {
            if (!gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                c2.add(Long.valueOf(j2));
            }
        }
        return c2;
    }

    @dza
    public static final <C extends Collection<? super Long>> C filterTo(@dza long[] jArr, @dza C c2, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (long j2 : jArr) {
            if (gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                c2.add(Long.valueOf(j2));
            }
        }
        return c2;
    }

    @bq7
    private static final Long find(long[] jArr, gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (long j2 : jArr) {
            if (gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                return Long.valueOf(j2);
            }
        }
        return null;
    }

    @k1b
    public static final Long firstOrNull(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (jArr.length == 0) {
            return null;
        }
        return Long.valueOf(jArr[0]);
    }

    @dza
    public static final <R> List<R> flatMap(@dza byte[] bArr, @dza gm6<? super Byte, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        for (byte b2 : bArr) {
            y82.addAll(arrayList, gm6Var.invoke(Byte.valueOf(b2)));
        }
        return arrayList;
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterable")
    @nxe(version = "1.4")
    private static final <R> List<R> flatMapIndexedIterable(long[] jArr, wm6<? super Integer, ? super Long, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int length = jArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(arrayList, wm6Var.invoke(Integer.valueOf(i3), Long.valueOf(jArr[i2])));
            i2++;
            i3++;
        }
        return arrayList;
    }

    public static final <R> R fold(@dza long[] jArr, R r2, @dza wm6<? super R, ? super Long, ? extends R> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (long j2 : jArr) {
            r2 = wm6Var.invoke(r2, Long.valueOf(j2));
        }
        return r2;
    }

    public static final <R> R foldIndexed(@dza long[] jArr, R r2, @dza an6<? super Integer, ? super R, ? super Long, ? extends R> an6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int length = jArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            r2 = an6Var.invoke(Integer.valueOf(i3), r2, Long.valueOf(jArr[i2]));
            i2++;
            i3++;
        }
        return r2;
    }

    public static final <R> R foldRight(@dza short[] sArr, R r2, @dza wm6<? super Short, ? super R, ? extends R> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (int lastIndex = getLastIndex(sArr); lastIndex >= 0; lastIndex--) {
            r2 = wm6Var.invoke(Short.valueOf(sArr[lastIndex]), r2);
        }
        return r2;
    }

    public static final <R> R foldRightIndexed(@dza short[] sArr, R r2, @dza an6<? super Integer, ? super Short, ? super R, ? extends R> an6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        for (int lastIndex = getLastIndex(sArr); lastIndex >= 0; lastIndex--) {
            r2 = an6Var.invoke(Integer.valueOf(lastIndex), Short.valueOf(sArr[lastIndex]), r2);
        }
        return r2;
    }

    public static final void forEach(@dza long[] jArr, @dza gm6<? super Long, u1h> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (long j2 : jArr) {
            gm6Var.invoke(Long.valueOf(j2));
        }
    }

    public static final void forEachIndexed(@dza long[] jArr, @dza wm6<? super Integer, ? super Long, u1h> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int length = jArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            wm6Var.invoke(Integer.valueOf(i3), Long.valueOf(jArr[i2]));
            i2++;
            i3++;
        }
    }

    @dza
    public static lu7 getIndices(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return new lu7(0, getLastIndex(jArr));
    }

    public static int getLastIndex(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return jArr.length - 1;
    }

    @bq7
    private static final long getOrElse(long[] jArr, int i2, gm6<? super Integer, Long> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i2 < 0 || i2 >= jArr.length) ? gm6Var.invoke(Integer.valueOf(i2)).longValue() : jArr[i2];
    }

    @k1b
    public static final Long getOrNull(@dza long[] jArr, int i2) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (i2 < 0 || i2 >= jArr.length) {
            return null;
        }
        return Long.valueOf(jArr[i2]);
    }

    public static int indexOf(@dza byte[] bArr, byte b2) {
        t08.checkNotNullParameter(bArr, "<this>");
        int length = bArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (b2 == bArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public static final int indexOfFirst(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = sArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (gm6Var.invoke(Short.valueOf(sArr[i2])).booleanValue()) {
                return i2;
            }
        }
        return -1;
    }

    public static final int indexOfLast(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = sArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (gm6Var.invoke(Short.valueOf(sArr[length])).booleanValue()) {
                    return length;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return -1;
    }

    @dza
    public static final Set<Short> intersect(@dza short[] sArr, @dza Iterable<Short> iterable) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Short> mutableSet = toMutableSet(sArr);
        y82.retainAll(mutableSet, iterable);
        return mutableSet;
    }

    @bq7
    private static final boolean isEmpty(long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return jArr.length == 0;
    }

    @bq7
    private static final boolean isNotEmpty(long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return !(jArr.length == 0);
    }

    @dza
    public static final String joinToString(@dza long[] jArr, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super Long, ? extends CharSequence> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        return ((StringBuilder) joinTo(jArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i2, charSequence4, gm6Var)).toString();
    }

    public static /* synthetic */ String joinToString$default(long[] jArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, gm6 gm6Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i3 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i3 & 4) == 0 ? charSequence3 : "";
        if ((i3 & 8) != 0) {
            i2 = -1;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i3 & 32) != 0) {
            gm6Var = null;
        }
        return joinToString(jArr, charSequence, charSequence5, charSequence6, i4, charSequence7, (gm6<? super Long, ? extends CharSequence>) gm6Var);
    }

    public static int lastIndexOf(@dza byte[] bArr, byte b2) {
        t08.checkNotNullParameter(bArr, "<this>");
        int length = bArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (b2 == bArr[length]) {
                    return length;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return -1;
    }

    @k1b
    public static final Long lastOrNull(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (jArr.length == 0) {
            return null;
        }
        return Long.valueOf(jArr[jArr.length - 1]);
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapIndexedTo(@dza short[] sArr, @dza C c2, @dza wm6<? super Integer, ? super Short, ? extends R> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = sArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            c2.add(wm6Var.invoke(Integer.valueOf(i3), Short.valueOf(sArr[i2])));
            i2++;
            i3++;
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapTo(@dza short[] sArr, @dza C c2, @dza gm6<? super Short, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (short s2 : sArr) {
            c2.add(gm6Var.invoke(Short.valueOf(s2)));
        }
        return c2;
    }

    public static final boolean none(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return jArr.length == 0;
    }

    @bq7
    @nxe(version = "1.4")
    private static final long[] onEach(long[] jArr, gm6<? super Long, u1h> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (long j2 : jArr) {
            gm6Var.invoke(Long.valueOf(j2));
        }
        return jArr;
    }

    @bq7
    @nxe(version = "1.4")
    private static final long[] onEachIndexed(long[] jArr, wm6<? super Integer, ? super Long, u1h> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int length = jArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            wm6Var.invoke(Integer.valueOf(i3), Long.valueOf(jArr[i2]));
            i2++;
            i3++;
        }
        return jArr;
    }

    @bq7
    @nxe(version = "1.3")
    private static final long random(long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return random(jArr, (j6d) j6d.a);
    }

    @bq7
    @nxe(version = "1.4")
    private static final Long randomOrNull(long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return randomOrNull(jArr, (j6d) j6d.a);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Byte reduceIndexedOrNull(@dza byte[] bArr, @dza an6<? super Integer, ? super Byte, ? super Byte, Byte> an6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (bArr.length == 0) {
            return null;
        }
        byte bByteValue = bArr[0];
        int lastIndex = getLastIndex(bArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                bByteValue = an6Var.invoke(Integer.valueOf(i2), Byte.valueOf(bByteValue), Byte.valueOf(bArr[i2])).byteValue();
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Byte.valueOf(bByteValue);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Byte reduceOrNull(@dza byte[] bArr, @dza wm6<? super Byte, ? super Byte, Byte> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (bArr.length == 0) {
            return null;
        }
        byte bByteValue = bArr[0];
        int lastIndex = getLastIndex(bArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                bByteValue = wm6Var.invoke(Byte.valueOf(bByteValue), Byte.valueOf(bArr[i2])).byteValue();
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Byte.valueOf(bByteValue);
    }

    public static final byte reduceRight(@dza byte[] bArr, @dza wm6<? super Byte, ? super Byte, Byte> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = getLastIndex(bArr);
        if (lastIndex >= 0) {
            byte bByteValue = bArr[lastIndex];
            for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
                bByteValue = wm6Var.invoke(Byte.valueOf(bArr[i2]), Byte.valueOf(bByteValue)).byteValue();
            }
            return bByteValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final byte reduceRightIndexed(@dza byte[] bArr, @dza an6<? super Integer, ? super Byte, ? super Byte, Byte> an6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = getLastIndex(bArr);
        if (lastIndex >= 0) {
            byte bByteValue = bArr[lastIndex];
            for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
                bByteValue = an6Var.invoke(Integer.valueOf(i2), Byte.valueOf(bArr[i2]), Byte.valueOf(bByteValue)).byteValue();
            }
            return bByteValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    @dza
    public static byte[] reversedArray(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (bArr.length == 0) {
            return bArr;
        }
        byte[] bArr2 = new byte[bArr.length];
        int lastIndex = getLastIndex(bArr);
        if (lastIndex >= 0) {
            int i2 = 0;
            while (true) {
                bArr2[lastIndex - i2] = bArr[i2];
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return bArr2;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> scan(float[] fArr, R r2, wm6<? super R, ? super Float, ? extends R> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (fArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(fArr.length + 1);
        arrayList.add(r2);
        for (float f2 : fArr) {
            r2 = wm6Var.invoke(r2, Float.valueOf(f2));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> scanIndexed(float[] fArr, R r2, an6<? super Integer, ? super R, ? super Float, ? extends R> an6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (fArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(fArr.length + 1);
        arrayList.add(r2);
        int length = fArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, Float.valueOf(fArr[i2]));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @nxe(version = "1.4")
    public static final void shuffle(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        shuffle(jArr, (j6d) j6d.a);
    }

    public static byte single(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        int length = bArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return bArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @k1b
    public static final Long singleOrNull(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (jArr.length == 1) {
            return Long.valueOf(jArr[0]);
        }
        return null;
    }

    @dza
    public static final List<Short> slice(@dza short[] sArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? t82.emptyList() : q70.asList(q70.copyOfRange(sArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1));
    }

    public static final void sortDescending(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (sArr.length > 1) {
            q70.sort(sArr);
            reverse(sArr);
        }
    }

    @dza
    public static final List<Long> sorted(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        Long[] typedArray = q70.toTypedArray(jArr);
        q70.sort((Object[]) typedArray);
        return q70.asList(typedArray);
    }

    @dza
    public static final short[] sortedArray(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (sArr.length == 0) {
            return sArr;
        }
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        t08.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        q70.sort(sArrCopyOf);
        return sArrCopyOf;
    }

    @dza
    public static final short[] sortedArrayDescending(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (sArr.length == 0) {
            return sArr;
        }
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        t08.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        sortDescending(sArrCopyOf);
        return sArrCopyOf;
    }

    @dza
    public static final <R extends Comparable<? super R>> List<Long> sortedBy(@dza long[] jArr, @dza gm6<? super Long, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(jArr, (Comparator<? super Long>) new wd2.a(gm6Var));
    }

    @dza
    public static final <R extends Comparable<? super R>> List<Long> sortedByDescending(@dza long[] jArr, @dza gm6<? super Long, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(jArr, (Comparator<? super Long>) new wd2.c(gm6Var));
    }

    @dza
    public static final List<Long> sortedDescending(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        q70.sort(jArrCopyOf);
        return reversed(jArrCopyOf);
    }

    @dza
    public static final List<Long> sortedWith(@dza long[] jArr, @dza Comparator<? super Long> comparator) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        Long[] typedArray = q70.toTypedArray(jArr);
        q70.sortWith(typedArray, comparator);
        return q70.asList(typedArray);
    }

    @dza
    public static final Set<Short> subtract(@dza short[] sArr, @dza Iterable<Short> iterable) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Short> mutableSet = toMutableSet(sArr);
        y82.removeAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final float sum(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        float f2 = 0.0f;
        for (float f3 : fArr) {
            f2 += f3;
        }
        return f2;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final int sumBy(@dza short[] sArr, @dza gm6<? super Short, Integer> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (short s2 : sArr) {
            iIntValue += gm6Var.invoke(Short.valueOf(s2)).intValue();
        }
        return iIntValue;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final double sumByDouble(@dza short[] sArr, @dza gm6<? super Short, Double> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (short s2 : sArr) {
            dDoubleValue += gm6Var.invoke(Short.valueOf(s2)).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfDouble")
    @nxe(version = "1.4")
    private static final double sumOfDouble(short[] sArr, gm6<? super Short, Double> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (short s2 : sArr) {
            dDoubleValue += gm6Var.invoke(Short.valueOf(s2)).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfInt")
    @nxe(version = "1.4")
    private static final int sumOfInt(short[] sArr, gm6<? super Short, Integer> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (short s2 : sArr) {
            iIntValue += gm6Var.invoke(Short.valueOf(s2)).intValue();
        }
        return iIntValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfLong")
    @nxe(version = "1.4")
    private static final long sumOfLong(short[] sArr, gm6<? super Short, Long> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jLongValue = 0;
        for (short s2 : sArr) {
            jLongValue += gm6Var.invoke(Short.valueOf(s2)).longValue();
        }
        return jLongValue;
    }

    @dza
    public static final List<Byte> takeLastWhile(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = getLastIndex(bArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Byte.valueOf(bArr[lastIndex])).booleanValue()) {
                return drop(bArr, lastIndex + 1);
            }
        }
        return toList(bArr);
    }

    @dza
    public static final List<Byte> takeWhile(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (byte b2 : bArr) {
            if (!gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                break;
            }
            arrayList.add(Byte.valueOf(b2));
        }
        return arrayList;
    }

    @dza
    public static final <C extends Collection<? super Short>> C toCollection(@dza short[] sArr, @dza C c2) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        for (short s2 : sArr) {
            c2.add(Short.valueOf(s2));
        }
        return c2;
    }

    @dza
    public static final HashSet<Long> toHashSet(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return (HashSet) toCollection(jArr, new HashSet(og9.mapCapacity(jArr.length)));
    }

    @dza
    public static List<Byte> toList(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        int length = bArr.length;
        if (length == 0) {
            return t82.emptyList();
        }
        if (length != 1) {
            return toMutableList(bArr);
        }
        return s82.listOf(Byte.valueOf(bArr[0]));
    }

    @dza
    public static final Set<Long> toMutableSet(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return (Set) toCollection(jArr, new LinkedHashSet(og9.mapCapacity(jArr.length)));
    }

    @dza
    public static final Set<Byte> toSet(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        int length = bArr.length;
        if (length == 0) {
            return vne.emptySet();
        }
        if (length != 1) {
            return (Set) toCollection(bArr, new LinkedHashSet(og9.mapCapacity(bArr.length)));
        }
        return une.setOf(Byte.valueOf(bArr[0]));
    }

    @dza
    public static final Set<Short> union(@dza short[] sArr, @dza Iterable<Short> iterable) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Short> mutableSet = toMutableSet(sArr);
        y82.addAll(mutableSet, iterable);
        return mutableSet;
    }

    @dza
    public static final Iterable<zn7<Long>> withIndex(@dza final long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return new ao7(new dm6() { // from class: v70
            @Override // defpackage.dm6
            public final Object invoke() {
                return i60.iterator(jArr);
            }
        });
    }

    public static final boolean all(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (float f2 : fArr) {
            if (!gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean any(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return !(fArr.length == 0);
    }

    @bq7
    @nxe(version = "1.4")
    private static final <V> Map<Short, V> associateWith(short[] sArr, gm6<? super Short, ? extends V> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(sArr.length), 16));
        for (short s2 : sArr) {
            linkedHashMap.put(Short.valueOf(s2), gm6Var.invoke(Short.valueOf(s2)));
        }
        return linkedHashMap;
    }

    public static final double average(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        double d2 = 0.0d;
        int i2 = 0;
        for (double d3 : dArr) {
            d2 += d3;
            i2++;
        }
        if (i2 == 0) {
            return Double.NaN;
        }
        return d2 / ((double) i2);
    }

    @bq7
    private static final float component1(float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return fArr[0];
    }

    @bq7
    private static final float component2(float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return fArr[1];
    }

    @bq7
    private static final float component3(float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return fArr[2];
    }

    @bq7
    private static final float component4(float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return fArr[3];
    }

    @bq7
    private static final float component5(float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return fArr[4];
    }

    public static final boolean contains(@dza boolean[] zArr, boolean z) {
        t08.checkNotNullParameter(zArr, "<this>");
        return indexOf(zArr, z) >= 0;
    }

    @bq7
    private static final int count(float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return fArr.length;
    }

    @dza
    public static final List<Float> distinct(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return d92.toList(toMutableSet(fArr));
    }

    @dza
    public static final List<Byte> dropWhile(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (byte b2 : bArr) {
            if (z) {
                arrayList.add(Byte.valueOf(b2));
            } else if (!gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                arrayList.add(Byte.valueOf(b2));
                z = true;
            }
        }
        return arrayList;
    }

    @bq7
    private static final float elementAtOrElse(float[] fArr, int i2, gm6<? super Integer, Float> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i2 < 0 || i2 >= fArr.length) ? gm6Var.invoke(Integer.valueOf(i2)).floatValue() : fArr[i2];
    }

    @bq7
    private static final Float elementAtOrNull(float[] fArr, int i2) {
        t08.checkNotNullParameter(fArr, "<this>");
        return getOrNull(fArr, i2);
    }

    @dza
    public static final <C extends Collection<? super Float>> C filterNotTo(@dza float[] fArr, @dza C c2, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (float f2 : fArr) {
            if (!gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                c2.add(Float.valueOf(f2));
            }
        }
        return c2;
    }

    @dza
    public static final <C extends Collection<? super Float>> C filterTo(@dza float[] fArr, @dza C c2, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (float f2 : fArr) {
            if (gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                c2.add(Float.valueOf(f2));
            }
        }
        return c2;
    }

    @bq7
    private static final Float find(float[] fArr, gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (float f2 : fArr) {
            if (gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                return Float.valueOf(f2);
            }
        }
        return null;
    }

    @k1b
    public static final Float firstOrNull(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[0]);
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterable")
    @nxe(version = "1.4")
    private static final <R> List<R> flatMapIndexedIterable(float[] fArr, wm6<? super Integer, ? super Float, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int length = fArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(arrayList, wm6Var.invoke(Integer.valueOf(i3), Float.valueOf(fArr[i2])));
            i2++;
            i3++;
        }
        return arrayList;
    }

    public static final <R> R fold(@dza float[] fArr, R r2, @dza wm6<? super R, ? super Float, ? extends R> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (float f2 : fArr) {
            r2 = wm6Var.invoke(r2, Float.valueOf(f2));
        }
        return r2;
    }

    public static final <R> R foldIndexed(@dza float[] fArr, R r2, @dza an6<? super Integer, ? super R, ? super Float, ? extends R> an6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int length = fArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            r2 = an6Var.invoke(Integer.valueOf(i3), r2, Float.valueOf(fArr[i2]));
            i2++;
            i3++;
        }
        return r2;
    }

    public static final void forEach(@dza float[] fArr, @dza gm6<? super Float, u1h> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (float f2 : fArr) {
            gm6Var.invoke(Float.valueOf(f2));
        }
    }

    public static final void forEachIndexed(@dza float[] fArr, @dza wm6<? super Integer, ? super Float, u1h> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int length = fArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            wm6Var.invoke(Integer.valueOf(i3), Float.valueOf(fArr[i2]));
            i2++;
            i3++;
        }
    }

    @dza
    public static final lu7 getIndices(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return new lu7(0, getLastIndex(fArr));
    }

    public static int getLastIndex(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return fArr.length - 1;
    }

    @bq7
    private static final float getOrElse(float[] fArr, int i2, gm6<? super Integer, Float> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i2 < 0 || i2 >= fArr.length) ? gm6Var.invoke(Integer.valueOf(i2)).floatValue() : fArr[i2];
    }

    @k1b
    public static final Float getOrNull(@dza float[] fArr, int i2) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (i2 < 0 || i2 >= fArr.length) {
            return null;
        }
        return Float.valueOf(fArr[i2]);
    }

    @bq7
    private static final boolean isEmpty(float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return fArr.length == 0;
    }

    @bq7
    private static final boolean isNotEmpty(float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return !(fArr.length == 0);
    }

    @dza
    public static final String joinToString(@dza float[] fArr, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super Float, ? extends CharSequence> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        return ((StringBuilder) joinTo(fArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i2, charSequence4, gm6Var)).toString();
    }

    public static /* synthetic */ String joinToString$default(float[] fArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, gm6 gm6Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i3 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i3 & 4) == 0 ? charSequence3 : "";
        if ((i3 & 8) != 0) {
            i2 = -1;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i3 & 32) != 0) {
            gm6Var = null;
        }
        return joinToString(fArr, charSequence, charSequence5, charSequence6, i4, charSequence7, (gm6<? super Float, ? extends CharSequence>) gm6Var);
    }

    @k1b
    public static final Float lastOrNull(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[fArr.length - 1]);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R maxOfWithOrNull(byte[] bArr, Comparator<? super R> comparator, gm6<? super Byte, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Byte.valueOf(bArr[0]));
        int lastIndex = getLastIndex(bArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Byte.valueOf(bArr[i2]));
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Byte maxWithOrNull(@dza byte[] bArr, @dza Comparator<? super Byte> comparator) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (bArr.length == 0) {
            return null;
        }
        byte b2 = bArr[0];
        int lastIndex = getLastIndex(bArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte b3 = bArr[i2];
                if (comparator.compare(Byte.valueOf(b2), Byte.valueOf(b3)) < 0) {
                    b2 = b3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Byte.valueOf(b2);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R minOfWithOrNull(byte[] bArr, Comparator<? super R> comparator, gm6<? super Byte, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Byte.valueOf(bArr[0]));
        int lastIndex = getLastIndex(bArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Byte.valueOf(bArr[i2]));
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Byte minWithOrNull(@dza byte[] bArr, @dza Comparator<? super Byte> comparator) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (bArr.length == 0) {
            return null;
        }
        byte b2 = bArr[0];
        int lastIndex = getLastIndex(bArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte b3 = bArr[i2];
                if (comparator.compare(Byte.valueOf(b2), Byte.valueOf(b3)) > 0) {
                    b2 = b3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Byte.valueOf(b2);
    }

    public static final boolean none(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return fArr.length == 0;
    }

    @bq7
    @nxe(version = "1.4")
    private static final float[] onEach(float[] fArr, gm6<? super Float, u1h> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (float f2 : fArr) {
            gm6Var.invoke(Float.valueOf(f2));
        }
        return fArr;
    }

    @bq7
    @nxe(version = "1.4")
    private static final float[] onEachIndexed(float[] fArr, wm6<? super Integer, ? super Float, u1h> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int length = fArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            wm6Var.invoke(Integer.valueOf(i3), Float.valueOf(fArr[i2]));
            i2++;
            i3++;
        }
        return fArr;
    }

    @bq7
    @nxe(version = "1.3")
    private static final float random(float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return random(fArr, (j6d) j6d.a);
    }

    @bq7
    @nxe(version = "1.4")
    private static final Float randomOrNull(float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return randomOrNull(fArr, (j6d) j6d.a);
    }

    public static final byte reduce(@dza byte[] bArr, @dza wm6<? super Byte, ? super Byte, Byte> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (bArr.length != 0) {
            byte bByteValue = bArr[0];
            int lastIndex = getLastIndex(bArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    bByteValue = wm6Var.invoke(Byte.valueOf(bByteValue), Byte.valueOf(bArr[i2])).byteValue();
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return bByteValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final byte reduceIndexed(@dza byte[] bArr, @dza an6<? super Integer, ? super Byte, ? super Byte, Byte> an6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (bArr.length != 0) {
            byte bByteValue = bArr[0];
            int lastIndex = getLastIndex(bArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    bByteValue = an6Var.invoke(Integer.valueOf(i2), Byte.valueOf(bByteValue), Byte.valueOf(bArr[i2])).byteValue();
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return bByteValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static void reverse(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        int length = (bArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int lastIndex = getLastIndex(bArr);
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            byte b2 = bArr[i2];
            bArr[i2] = bArr[lastIndex];
            bArr[lastIndex] = b2;
            lastIndex--;
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> runningFold(byte[] bArr, R r2, wm6<? super R, ? super Byte, ? extends R> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (bArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(bArr.length + 1);
        arrayList.add(r2);
        for (byte b2 : bArr) {
            r2 = wm6Var.invoke(r2, Byte.valueOf(b2));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> runningFoldIndexed(byte[] bArr, R r2, an6<? super Integer, ? super R, ? super Byte, ? extends R> an6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (bArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(bArr.length + 1);
        arrayList.add(r2);
        int length = bArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, Byte.valueOf(bArr[i2]));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> scan(double[] dArr, R r2, wm6<? super R, ? super Double, ? extends R> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (dArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(dArr.length + 1);
        arrayList.add(r2);
        for (double d2 : dArr) {
            r2 = wm6Var.invoke(r2, Double.valueOf(d2));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> scanIndexed(double[] dArr, R r2, an6<? super Integer, ? super R, ? super Double, ? extends R> an6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (dArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(dArr.length + 1);
        arrayList.add(r2);
        int length = dArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, Double.valueOf(dArr[i2]));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @nxe(version = "1.4")
    public static final void shuffle(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        shuffle(fArr, (j6d) j6d.a);
    }

    @k1b
    public static final Float singleOrNull(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length == 1) {
            return Float.valueOf(fArr[0]);
        }
        return null;
    }

    @dza
    public static final List<Float> sorted(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        Float[] typedArray = q70.toTypedArray(fArr);
        q70.sort((Object[]) typedArray);
        return q70.asList(typedArray);
    }

    @dza
    public static final <R extends Comparable<? super R>> List<Float> sortedBy(@dza float[] fArr, @dza gm6<? super Float, ? extends R> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(fArr, (Comparator<? super Float>) new wd2.a(gm6Var));
    }

    @dza
    public static final <R extends Comparable<? super R>> List<Float> sortedByDescending(@dza float[] fArr, @dza gm6<? super Float, ? extends R> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(fArr, (Comparator<? super Float>) new wd2.c(gm6Var));
    }

    @dza
    public static final List<Float> sortedDescending(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        t08.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
        q70.sort(fArrCopyOf);
        return reversed(fArrCopyOf);
    }

    @dza
    public static final List<Float> sortedWith(@dza float[] fArr, @dza Comparator<? super Float> comparator) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        Float[] typedArray = q70.toTypedArray(fArr);
        q70.sortWith(typedArray, comparator);
        return q70.asList(typedArray);
    }

    public static final double sum(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        double d2 = 0.0d;
        for (double d3 : dArr) {
            d2 += d3;
        }
        return d2;
    }

    @dza
    public static final HashSet<Float> toHashSet(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return (HashSet) toCollection(fArr, new HashSet(og9.mapCapacity(fArr.length)));
    }

    @dza
    public static final List<Integer> toMutableList(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i2 : iArr) {
            arrayList.add(Integer.valueOf(i2));
        }
        return arrayList;
    }

    @dza
    public static final Set<Float> toMutableSet(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return (Set) toCollection(fArr, new LinkedHashSet(og9.mapCapacity(fArr.length)));
    }

    @dza
    public static final Iterable<zn7<Float>> withIndex(@dza final float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return new ao7(new dm6() { // from class: t70
            @Override // defpackage.dm6
            public final Object invoke() {
                return i60.iterator(fArr);
            }
        });
    }

    public static final boolean all(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (double d2 : dArr) {
            if (!gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean any(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return !(dArr.length == 0);
    }

    @dza
    public static Iterable<Integer> asIterable(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return iArr.length == 0 ? t82.emptyList() : new d(iArr);
    }

    @dza
    public static final yfe<Integer> asSequence(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return iArr.length == 0 ? kge.emptySequence() : new m(iArr);
    }

    @dza
    public static final <K, M extends Map<? super K, ? super Integer>> M associateByTo(@dza int[] iArr, @dza M m2, @dza gm6<? super Integer, ? extends K> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (int i2 : iArr) {
            m2.put(gm6Var.invoke(Integer.valueOf(i2)), Integer.valueOf(i2));
        }
        return m2;
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M associateTo(@dza int[] iArr, @dza M m2, @dza gm6<? super Integer, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (int i2 : iArr) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(Integer.valueOf(i2));
            m2.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return m2;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <V, M extends Map<? super Integer, ? super V>> M associateWithTo(int[] iArr, M m2, gm6<? super Integer, ? extends V> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        for (int i2 : iArr) {
            m2.put(Integer.valueOf(i2), gm6Var.invoke(Integer.valueOf(i2)));
        }
        return m2;
    }

    @bq7
    private static final double component1(double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return dArr[0];
    }

    @bq7
    private static final double component2(double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return dArr[1];
    }

    @bq7
    private static final double component3(double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return dArr[2];
    }

    @bq7
    private static final double component4(double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return dArr[3];
    }

    @bq7
    private static final double component5(double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return dArr[4];
    }

    public static boolean contains(@dza char[] cArr, char c2) {
        t08.checkNotNullParameter(cArr, "<this>");
        return indexOf(cArr, c2) >= 0;
    }

    @bq7
    private static final int count(double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return dArr.length;
    }

    @dza
    public static final List<Double> distinct(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return d92.toList(toMutableSet(dArr));
    }

    @dza
    public static final <K> List<Byte> distinctBy(@dza byte[] bArr, @dza gm6<? super Byte, ? extends K> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (byte b2 : bArr) {
            if (hashSet.add(gm6Var.invoke(Byte.valueOf(b2)))) {
                arrayList.add(Byte.valueOf(b2));
            }
        }
        return arrayList;
    }

    @dza
    public static final List<Integer> drop(@dza int[] iArr, int i2) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (i2 >= 0) {
            return takeLast(iArr, y6d.coerceAtLeast(iArr.length - i2, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @dza
    public static final List<Integer> dropLast(@dza int[] iArr, int i2) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (i2 >= 0) {
            return take(iArr, y6d.coerceAtLeast(iArr.length - i2, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @bq7
    private static final double elementAtOrElse(double[] dArr, int i2, gm6<? super Integer, Double> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i2 < 0 || i2 >= dArr.length) ? gm6Var.invoke(Integer.valueOf(i2)).doubleValue() : dArr[i2];
    }

    @bq7
    private static final Double elementAtOrNull(double[] dArr, int i2) {
        t08.checkNotNullParameter(dArr, "<this>");
        return getOrNull(dArr, i2);
    }

    @dza
    public static final List<Integer> filter(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (int i2 : iArr) {
            if (gm6Var.invoke(Integer.valueOf(i2)).booleanValue()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        return arrayList;
    }

    @dza
    public static final List<Short> filterIndexed(@dza short[] sArr, @dza wm6<? super Integer, ? super Short, Boolean> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = sArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            short s2 = sArr[i2];
            int i4 = i3 + 1;
            if (wm6Var.invoke(Integer.valueOf(i3), Short.valueOf(s2)).booleanValue()) {
                arrayList.add(Short.valueOf(s2));
            }
            i2++;
            i3 = i4;
        }
        return arrayList;
    }

    @dza
    public static final <C extends Collection<? super Integer>> C filterIndexedTo(@dza int[] iArr, @dza C c2, @dza wm6<? super Integer, ? super Integer, Boolean> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "predicate");
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            int i5 = i3 + 1;
            if (wm6Var.invoke(Integer.valueOf(i3), Integer.valueOf(i4)).booleanValue()) {
                c2.add(Integer.valueOf(i4));
            }
            i2++;
            i3 = i5;
        }
        return c2;
    }

    @dza
    public static final List<Integer> filterNot(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (int i2 : iArr) {
            if (!gm6Var.invoke(Integer.valueOf(i2)).booleanValue()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        return arrayList;
    }

    @dza
    public static final <C extends Collection<? super Double>> C filterNotTo(@dza double[] dArr, @dza C c2, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (double d2 : dArr) {
            if (!gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                c2.add(Double.valueOf(d2));
            }
        }
        return c2;
    }

    @dza
    public static final <C extends Collection<? super Double>> C filterTo(@dza double[] dArr, @dza C c2, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (double d2 : dArr) {
            if (gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                c2.add(Double.valueOf(d2));
            }
        }
        return c2;
    }

    @bq7
    private static final Double find(double[] dArr, gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (double d2 : dArr) {
            if (gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                return Double.valueOf(d2);
            }
        }
        return null;
    }

    @bq7
    private static final Short findLast(short[] sArr, gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = sArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                short s2 = sArr[length];
                if (gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                    return Short.valueOf(s2);
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return null;
    }

    public static short first(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (sArr.length != 0) {
            return sArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @k1b
    public static final Double firstOrNull(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length == 0) {
            return null;
        }
        return Double.valueOf(dArr[0]);
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterable")
    @nxe(version = "1.4")
    private static final <R> List<R> flatMapIndexedIterable(double[] dArr, wm6<? super Integer, ? super Double, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int length = dArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(arrayList, wm6Var.invoke(Integer.valueOf(i3), Double.valueOf(dArr[i2])));
            i2++;
            i3++;
        }
        return arrayList;
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterableTo")
    @nxe(version = "1.4")
    private static final <R, C extends Collection<? super R>> C flatMapIndexedIterableTo(short[] sArr, C c2, wm6<? super Integer, ? super Short, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = sArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(c2, wm6Var.invoke(Integer.valueOf(i3), Short.valueOf(sArr[i2])));
            i2++;
            i3++;
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C flatMapTo(@dza short[] sArr, @dza C c2, @dza gm6<? super Short, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (short s2 : sArr) {
            y82.addAll(c2, gm6Var.invoke(Short.valueOf(s2)));
        }
        return c2;
    }

    public static final <R> R fold(@dza double[] dArr, R r2, @dza wm6<? super R, ? super Double, ? extends R> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (double d2 : dArr) {
            r2 = wm6Var.invoke(r2, Double.valueOf(d2));
        }
        return r2;
    }

    public static final <R> R foldIndexed(@dza double[] dArr, R r2, @dza an6<? super Integer, ? super R, ? super Double, ? extends R> an6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int length = dArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            r2 = an6Var.invoke(Integer.valueOf(i3), r2, Double.valueOf(dArr[i2]));
            i2++;
            i3++;
        }
        return r2;
    }

    public static final <R> R foldRight(@dza int[] iArr, R r2, @dza wm6<? super Integer, ? super R, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (int lastIndex = getLastIndex(iArr); lastIndex >= 0; lastIndex--) {
            r2 = wm6Var.invoke(Integer.valueOf(iArr[lastIndex]), r2);
        }
        return r2;
    }

    public static final <R> R foldRightIndexed(@dza int[] iArr, R r2, @dza an6<? super Integer, ? super Integer, ? super R, ? extends R> an6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        for (int lastIndex = getLastIndex(iArr); lastIndex >= 0; lastIndex--) {
            r2 = an6Var.invoke(Integer.valueOf(lastIndex), Integer.valueOf(iArr[lastIndex]), r2);
        }
        return r2;
    }

    public static final void forEach(@dza double[] dArr, @dza gm6<? super Double, u1h> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (double d2 : dArr) {
            gm6Var.invoke(Double.valueOf(d2));
        }
    }

    public static final void forEachIndexed(@dza double[] dArr, @dza wm6<? super Integer, ? super Double, u1h> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int length = dArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            wm6Var.invoke(Integer.valueOf(i3), Double.valueOf(dArr[i2]));
            i2++;
            i3++;
        }
    }

    @dza
    public static final lu7 getIndices(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return new lu7(0, getLastIndex(dArr));
    }

    public static final int getLastIndex(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return dArr.length - 1;
    }

    @bq7
    private static final double getOrElse(double[] dArr, int i2, gm6<? super Integer, Double> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i2 < 0 || i2 >= dArr.length) ? gm6Var.invoke(Integer.valueOf(i2)).doubleValue() : dArr[i2];
    }

    @k1b
    public static final Double getOrNull(@dza double[] dArr, int i2) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (i2 < 0 || i2 >= dArr.length) {
            return null;
        }
        return Double.valueOf(dArr[i2]);
    }

    public static int indexOf(@dza short[] sArr, short s2) {
        t08.checkNotNullParameter(sArr, "<this>");
        int length = sArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (s2 == sArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public static final int indexOfFirst(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (gm6Var.invoke(Integer.valueOf(iArr[i2])).booleanValue()) {
                return i2;
            }
        }
        return -1;
    }

    public static final int indexOfLast(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (gm6Var.invoke(Integer.valueOf(iArr[length])).booleanValue()) {
                    return length;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return -1;
    }

    @dza
    public static final Set<Integer> intersect(@dza int[] iArr, @dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Integer> mutableSet = toMutableSet(iArr);
        y82.retainAll(mutableSet, iterable);
        return mutableSet;
    }

    @bq7
    private static final boolean isEmpty(double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return dArr.length == 0;
    }

    @bq7
    private static final boolean isNotEmpty(double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return !(dArr.length == 0);
    }

    @dza
    public static final <A extends Appendable> A joinTo(@dza byte[] bArr, @dza A a2, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super Byte, ? extends CharSequence> gm6Var) throws IOException {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(a2, "buffer");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        a2.append(charSequence2);
        int i3 = 0;
        for (byte b2 : bArr) {
            i3++;
            if (i3 > 1) {
                a2.append(charSequence);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            if (gm6Var != null) {
                a2.append(gm6Var.invoke(Byte.valueOf(b2)));
            } else {
                a2.append(String.valueOf((int) b2));
            }
        }
        if (i2 >= 0 && i3 > i2) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    @dza
    public static final String joinToString(@dza double[] dArr, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super Double, ? extends CharSequence> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        return ((StringBuilder) joinTo(dArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i2, charSequence4, gm6Var)).toString();
    }

    public static /* synthetic */ String joinToString$default(double[] dArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, gm6 gm6Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i3 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i3 & 4) == 0 ? charSequence3 : "";
        if ((i3 & 8) != 0) {
            i2 = -1;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i3 & 32) != 0) {
            gm6Var = null;
        }
        return joinToString(dArr, charSequence, charSequence5, charSequence6, i4, charSequence7, (gm6<? super Double, ? extends CharSequence>) gm6Var);
    }

    public static short last(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (sArr.length != 0) {
            return sArr[getLastIndex(sArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static int lastIndexOf(@dza short[] sArr, short s2) {
        t08.checkNotNullParameter(sArr, "<this>");
        int length = sArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (s2 == sArr[length]) {
                    return length;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return -1;
    }

    @k1b
    public static final Double lastOrNull(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length == 0) {
            return null;
        }
        return Double.valueOf(dArr[dArr.length - 1]);
    }

    @dza
    public static final <R> List<R> map(@dza short[] sArr, @dza gm6<? super Short, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s2 : sArr) {
            arrayList.add(gm6Var.invoke(Short.valueOf(s2)));
        }
        return arrayList;
    }

    @dza
    public static final <R> List<R> mapIndexed(@dza short[] sArr, @dza wm6<? super Integer, ? super Short, ? extends R> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList(sArr.length);
        int length = sArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            arrayList.add(wm6Var.invoke(Integer.valueOf(i3), Short.valueOf(sArr[i2])));
            i2++;
            i3++;
        }
        return arrayList;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapIndexedTo(@dza int[] iArr, @dza C c2, @dza wm6<? super Integer, ? super Integer, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            c2.add(wm6Var.invoke(Integer.valueOf(i3), Integer.valueOf(iArr[i2])));
            i2++;
            i3++;
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapTo(@dza int[] iArr, @dza C c2, @dza gm6<? super Integer, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (int i2 : iArr) {
            c2.add(gm6Var.invoke(Integer.valueOf(i2)));
        }
        return c2;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final double maxOf(byte[] bArr, gm6<? super Byte, Double> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length != 0) {
            double dDoubleValue = gm6Var.invoke(Byte.valueOf(bArr[0])).doubleValue();
            int lastIndex = getLastIndex(bArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(Byte.valueOf(bArr[i2])).doubleValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final Double m49maxOfOrNull(byte[] bArr, gm6<? super Byte, Double> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(Byte.valueOf(bArr[0])).doubleValue();
        int lastIndex = getLastIndex(bArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(Byte.valueOf(bArr[i2])).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R maxOfWith(byte[] bArr, Comparator<? super R> comparator, gm6<? super Byte, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length != 0) {
            R rInvoke = gm6Var.invoke(Byte.valueOf(bArr[0]));
            int lastIndex = getLastIndex(bArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Byte.valueOf(bArr[i2]));
                    if (comparator.compare(rInvoke, rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @nxe(version = "1.4")
    @k1b
    public static final Float maxOrNull(@dza Float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = fArr[0].floatValue();
        int lastIndex = getLastIndex(fArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, fArr[i2].floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @fb8(name = "maxOrThrow")
    @nxe(version = "1.7")
    public static final float maxOrThrow(@dza Float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length != 0) {
            float fFloatValue = fArr[0].floatValue();
            int lastIndex = getLastIndex(fArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, fArr[i2].floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "maxWithOrThrow")
    @nxe(version = "1.7")
    public static final byte maxWithOrThrow(@dza byte[] bArr, @dza Comparator<? super Byte> comparator) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (bArr.length != 0) {
            byte b2 = bArr[0];
            int lastIndex = getLastIndex(bArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte b3 = bArr[i2];
                    if (comparator.compare(Byte.valueOf(b2), Byte.valueOf(b3)) < 0) {
                        b2 = b3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return b2;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final double minOf(byte[] bArr, gm6<? super Byte, Double> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length != 0) {
            double dDoubleValue = gm6Var.invoke(Byte.valueOf(bArr[0])).doubleValue();
            int lastIndex = getLastIndex(bArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(Byte.valueOf(bArr[i2])).doubleValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final Double m85minOfOrNull(byte[] bArr, gm6<? super Byte, Double> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(Byte.valueOf(bArr[0])).doubleValue();
        int lastIndex = getLastIndex(bArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(Byte.valueOf(bArr[i2])).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R minOfWith(byte[] bArr, Comparator<? super R> comparator, gm6<? super Byte, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length != 0) {
            R rInvoke = gm6Var.invoke(Byte.valueOf(bArr[0]));
            int lastIndex = getLastIndex(bArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Byte.valueOf(bArr[i2]));
                    if (comparator.compare(rInvoke, rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @nxe(version = "1.4")
    @k1b
    public static final Float minOrNull(@dza Float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = fArr[0].floatValue();
        int lastIndex = getLastIndex(fArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, fArr[i2].floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @fb8(name = "minOrThrow")
    @nxe(version = "1.7")
    public static final float minOrThrow(@dza Float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length != 0) {
            float fFloatValue = fArr[0].floatValue();
            int lastIndex = getLastIndex(fArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, fArr[i2].floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minWithOrThrow")
    @nxe(version = "1.7")
    public static final byte minWithOrThrow(@dza byte[] bArr, @dza Comparator<? super Byte> comparator) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (bArr.length != 0) {
            byte b2 = bArr[0];
            int lastIndex = getLastIndex(bArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte b3 = bArr[i2];
                    if (comparator.compare(Byte.valueOf(b2), Byte.valueOf(b3)) > 0) {
                        b2 = b3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return b2;
        }
        throw new NoSuchElementException();
    }

    public static final boolean none(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return dArr.length == 0;
    }

    @bq7
    @nxe(version = "1.4")
    private static final double[] onEach(double[] dArr, gm6<? super Double, u1h> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (double d2 : dArr) {
            gm6Var.invoke(Double.valueOf(d2));
        }
        return dArr;
    }

    @bq7
    @nxe(version = "1.4")
    private static final double[] onEachIndexed(double[] dArr, wm6<? super Integer, ? super Double, u1h> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int length = dArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            wm6Var.invoke(Integer.valueOf(i3), Double.valueOf(dArr[i2]));
            i2++;
            i3++;
        }
        return dArr;
    }

    @bq7
    @nxe(version = "1.3")
    private static final double random(double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return random(dArr, j6d.a);
    }

    @bq7
    @nxe(version = "1.4")
    private static final Double randomOrNull(double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return randomOrNull(dArr, j6d.a);
    }

    @dza
    public static final List<Short> reversed(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (sArr.length == 0) {
            return t82.emptyList();
        }
        List<Short> mutableList = toMutableList(sArr);
        a92.reverse(mutableList);
        return mutableList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final List<Byte> runningReduce(byte[] bArr, wm6<? super Byte, ? super Byte, Byte> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (bArr.length == 0) {
            return t82.emptyList();
        }
        byte bByteValue = bArr[0];
        ArrayList arrayList = new ArrayList(bArr.length);
        arrayList.add(Byte.valueOf(bByteValue));
        int length = bArr.length;
        for (int i2 = 1; i2 < length; i2++) {
            bByteValue = wm6Var.invoke(Byte.valueOf(bByteValue), Byte.valueOf(bArr[i2])).byteValue();
            arrayList.add(Byte.valueOf(bByteValue));
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final List<Byte> runningReduceIndexed(byte[] bArr, an6<? super Integer, ? super Byte, ? super Byte, Byte> an6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (bArr.length == 0) {
            return t82.emptyList();
        }
        byte bByteValue = bArr[0];
        ArrayList arrayList = new ArrayList(bArr.length);
        arrayList.add(Byte.valueOf(bByteValue));
        int length = bArr.length;
        for (int i2 = 1; i2 < length; i2++) {
            bByteValue = an6Var.invoke(Integer.valueOf(i2), Byte.valueOf(bByteValue), Byte.valueOf(bArr[i2])).byteValue();
            arrayList.add(Byte.valueOf(bByteValue));
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> scan(boolean[] zArr, R r2, wm6<? super R, ? super Boolean, ? extends R> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (zArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(zArr.length + 1);
        arrayList.add(r2);
        for (boolean z : zArr) {
            r2 = wm6Var.invoke(r2, Boolean.valueOf(z));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> scanIndexed(boolean[] zArr, R r2, an6<? super Integer, ? super R, ? super Boolean, ? extends R> an6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (zArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(zArr.length + 1);
        arrayList.add(r2);
        int length = zArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, Boolean.valueOf(zArr[i2]));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @nxe(version = "1.4")
    public static final void shuffle(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        shuffle(dArr, j6d.a);
    }

    @k1b
    public static final Double singleOrNull(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length == 1) {
            return Double.valueOf(dArr[0]);
        }
        return null;
    }

    @dza
    public static final List<Integer> slice(@dza int[] iArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? t82.emptyList() : q70.asList(q70.copyOfRange(iArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1));
    }

    @dza
    public static short[] sliceArray(@dza short[] sArr, @dza Collection<Integer> collection) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(collection, "indices");
        short[] sArr2 = new short[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            sArr2[i2] = sArr[it.next().intValue()];
            i2++;
        }
        return sArr2;
    }

    @dza
    public static final List<Double> sorted(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        Double[] typedArray = q70.toTypedArray(dArr);
        q70.sort((Object[]) typedArray);
        return q70.asList(typedArray);
    }

    @dza
    public static final int[] sortedArray(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (iArr.length == 0) {
            return iArr;
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        q70.sort(iArrCopyOf);
        return iArrCopyOf;
    }

    @dza
    public static final int[] sortedArrayDescending(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (iArr.length == 0) {
            return iArr;
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        sortDescending(iArrCopyOf);
        return iArrCopyOf;
    }

    @dza
    public static final <R extends Comparable<? super R>> List<Double> sortedBy(@dza double[] dArr, @dza gm6<? super Double, ? extends R> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(dArr, new wd2.a(gm6Var));
    }

    @dza
    public static final <R extends Comparable<? super R>> List<Double> sortedByDescending(@dza double[] dArr, @dza gm6<? super Double, ? extends R> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(dArr, new wd2.c(gm6Var));
    }

    @dza
    public static final List<Double> sortedDescending(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        double[] dArrCopyOf = Arrays.copyOf(dArr, dArr.length);
        t08.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
        q70.sort(dArrCopyOf);
        return reversed(dArrCopyOf);
    }

    @dza
    public static final List<Double> sortedWith(@dza double[] dArr, @dza Comparator<? super Double> comparator) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        Double[] typedArray = q70.toTypedArray(dArr);
        q70.sortWith(typedArray, comparator);
        return q70.asList(typedArray);
    }

    @dza
    public static final Set<Integer> subtract(@dza int[] iArr, @dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Integer> mutableSet = toMutableSet(iArr);
        y82.removeAll(mutableSet, iterable);
        return mutableSet;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final int sumBy(@dza int[] iArr, @dza gm6<? super Integer, Integer> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (int i2 : iArr) {
            iIntValue += gm6Var.invoke(Integer.valueOf(i2)).intValue();
        }
        return iIntValue;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final double sumByDouble(@dza int[] iArr, @dza gm6<? super Integer, Double> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (int i2 : iArr) {
            dDoubleValue += gm6Var.invoke(Integer.valueOf(i2)).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfDouble")
    @nxe(version = "1.4")
    private static final double sumOfDouble(int[] iArr, gm6<? super Integer, Double> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (int i2 : iArr) {
            dDoubleValue += gm6Var.invoke(Integer.valueOf(i2)).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfInt")
    @nxe(version = "1.4")
    private static final int sumOfInt(int[] iArr, gm6<? super Integer, Integer> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (int i2 : iArr) {
            iIntValue += gm6Var.invoke(Integer.valueOf(i2)).intValue();
        }
        return iIntValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfLong")
    @nxe(version = "1.4")
    private static final long sumOfLong(int[] iArr, gm6<? super Integer, Long> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jLongValue = 0;
        for (int i2 : iArr) {
            jLongValue += gm6Var.invoke(Integer.valueOf(i2)).longValue();
        }
        return jLongValue;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfUInt")
    @nxe(version = "1.5")
    private static final int sumOfUInt(short[] sArr, gm6<? super Short, qxg> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM4029constructorimpl = qxg.m4029constructorimpl(0);
        for (short s2 : sArr) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(Short.valueOf(s2)).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfULong")
    @nxe(version = "1.5")
    private static final long sumOfULong(short[] sArr, gm6<? super Short, iyg> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jM2347constructorimpl = iyg.m2347constructorimpl(0L);
        for (short s2 : sArr) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + gm6Var.invoke(Short.valueOf(s2)).m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @dza
    public static final <C extends Collection<? super Integer>> C toCollection(@dza int[] iArr, @dza C c2) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        for (int i2 : iArr) {
            c2.add(Integer.valueOf(i2));
        }
        return c2;
    }

    @dza
    public static final HashSet<Double> toHashSet(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return (HashSet) toCollection(dArr, new HashSet(og9.mapCapacity(dArr.length)));
    }

    @dza
    public static final Set<Double> toMutableSet(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return (Set) toCollection(dArr, new LinkedHashSet(og9.mapCapacity(dArr.length)));
    }

    @dza
    public static final Set<Integer> union(@dza int[] iArr, @dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Integer> mutableSet = toMutableSet(iArr);
        y82.addAll(mutableSet, iterable);
        return mutableSet;
    }

    @dza
    public static final Iterable<zn7<Double>> withIndex(@dza final double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return new ao7(new dm6() { // from class: z70
            @Override // defpackage.dm6
            public final Object invoke() {
                return i60.iterator(dArr);
            }
        });
    }

    @dza
    public static final <R, V> List<V> zip(@dza short[] sArr, @dza R[] rArr, @dza wm6<? super Short, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(sArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(wm6Var.invoke(Short.valueOf(sArr[i2]), rArr[i2]));
        }
        return arrayList;
    }

    public static final boolean all(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (boolean z : zArr) {
            if (!gm6Var.invoke(Boolean.valueOf(z)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean any(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return !(zArr.length == 0);
    }

    @bq7
    @nxe(version = "1.4")
    private static final <V> Map<Integer, V> associateWith(int[] iArr, gm6<? super Integer, ? extends V> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(iArr.length), 16));
        for (int i2 : iArr) {
            linkedHashMap.put(Integer.valueOf(i2), gm6Var.invoke(Integer.valueOf(i2)));
        }
        return linkedHashMap;
    }

    @bq7
    private static final boolean component1(boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return zArr[0];
    }

    @bq7
    private static final boolean component2(boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return zArr[1];
    }

    @bq7
    private static final boolean component3(boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return zArr[2];
    }

    @bq7
    private static final boolean component4(boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return zArr[3];
    }

    @bq7
    private static final boolean component5(boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return zArr[4];
    }

    @qz3(message = "The function has unclear behavior when searching for NaN or zero values and will be removed soon. Use 'any { it == element }' instead to continue using this behavior, or '.asList().contains(element: T)' to get the same search behavior as in a list.", replaceWith = @bkd(expression = "any { it == element }", imports = {}))
    @tz3(errorSince = "1.6", hiddenSince = "1.7", warningSince = "1.4")
    public static final /* synthetic */ boolean contains(float[] fArr, float f2) {
        t08.checkNotNullParameter(fArr, "<this>");
        for (float f3 : fArr) {
            if (f3 == f2) {
                return true;
            }
        }
        return false;
    }

    @bq7
    private static final int count(boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return zArr.length;
    }

    @dza
    public static final List<Boolean> distinct(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return d92.toList(toMutableSet(zArr));
    }

    @bq7
    private static final boolean elementAtOrElse(boolean[] zArr, int i2, gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i2 < 0 || i2 >= zArr.length) ? gm6Var.invoke(Integer.valueOf(i2)).booleanValue() : zArr[i2];
    }

    @bq7
    private static final Boolean elementAtOrNull(boolean[] zArr, int i2) {
        t08.checkNotNullParameter(zArr, "<this>");
        return getOrNull(zArr, i2);
    }

    @dza
    public static final <C extends Collection<? super Boolean>> C filterNotTo(@dza boolean[] zArr, @dza C c2, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (boolean z : zArr) {
            if (!gm6Var.invoke(Boolean.valueOf(z)).booleanValue()) {
                c2.add(Boolean.valueOf(z));
            }
        }
        return c2;
    }

    @dza
    public static final <C extends Collection<? super Boolean>> C filterTo(@dza boolean[] zArr, @dza C c2, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (boolean z : zArr) {
            if (gm6Var.invoke(Boolean.valueOf(z)).booleanValue()) {
                c2.add(Boolean.valueOf(z));
            }
        }
        return c2;
    }

    @bq7
    private static final Boolean find(boolean[] zArr, gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (boolean z : zArr) {
            if (gm6Var.invoke(Boolean.valueOf(z)).booleanValue()) {
                return Boolean.valueOf(z);
            }
        }
        return null;
    }

    @k1b
    public static final Boolean firstOrNull(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        if (zArr.length == 0) {
            return null;
        }
        return Boolean.valueOf(zArr[0]);
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterable")
    @nxe(version = "1.4")
    private static final <R> List<R> flatMapIndexedIterable(boolean[] zArr, wm6<? super Integer, ? super Boolean, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int length = zArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(arrayList, wm6Var.invoke(Integer.valueOf(i3), Boolean.valueOf(zArr[i2])));
            i2++;
            i3++;
        }
        return arrayList;
    }

    public static final <R> R fold(@dza boolean[] zArr, R r2, @dza wm6<? super R, ? super Boolean, ? extends R> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (boolean z : zArr) {
            r2 = wm6Var.invoke(r2, Boolean.valueOf(z));
        }
        return r2;
    }

    public static final <R> R foldIndexed(@dza boolean[] zArr, R r2, @dza an6<? super Integer, ? super R, ? super Boolean, ? extends R> an6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int length = zArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            r2 = an6Var.invoke(Integer.valueOf(i3), r2, Boolean.valueOf(zArr[i2]));
            i2++;
            i3++;
        }
        return r2;
    }

    public static final void forEach(@dza boolean[] zArr, @dza gm6<? super Boolean, u1h> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (boolean z : zArr) {
            gm6Var.invoke(Boolean.valueOf(z));
        }
    }

    public static final void forEachIndexed(@dza boolean[] zArr, @dza wm6<? super Integer, ? super Boolean, u1h> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int length = zArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            wm6Var.invoke(Integer.valueOf(i3), Boolean.valueOf(zArr[i2]));
            i2++;
            i3++;
        }
    }

    @dza
    public static final lu7 getIndices(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return new lu7(0, getLastIndex(zArr));
    }

    public static final int getLastIndex(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return zArr.length - 1;
    }

    @bq7
    private static final boolean getOrElse(boolean[] zArr, int i2, gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i2 < 0 || i2 >= zArr.length) ? gm6Var.invoke(Integer.valueOf(i2)).booleanValue() : zArr[i2];
    }

    @k1b
    public static final Boolean getOrNull(@dza boolean[] zArr, int i2) {
        t08.checkNotNullParameter(zArr, "<this>");
        if (i2 < 0 || i2 >= zArr.length) {
            return null;
        }
        return Boolean.valueOf(zArr[i2]);
    }

    @dza
    public static final <K, M extends Map<? super K, List<Byte>>> M groupByTo(@dza byte[] bArr, @dza M m2, @dza gm6<? super Byte, ? extends K> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (byte b2 : bArr) {
            K kInvoke = gm6Var.invoke(Byte.valueOf(b2));
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Byte.valueOf(b2));
        }
        return m2;
    }

    @bq7
    private static final boolean isEmpty(boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return zArr.length == 0;
    }

    @bq7
    private static final boolean isNotEmpty(boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return !(zArr.length == 0);
    }

    @dza
    public static final String joinToString(@dza boolean[] zArr, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super Boolean, ? extends CharSequence> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        return ((StringBuilder) joinTo(zArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i2, charSequence4, gm6Var)).toString();
    }

    public static /* synthetic */ String joinToString$default(boolean[] zArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, gm6 gm6Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i3 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i3 & 4) == 0 ? charSequence3 : "";
        if ((i3 & 8) != 0) {
            i2 = -1;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i3 & 32) != 0) {
            gm6Var = null;
        }
        return joinToString(zArr, charSequence, charSequence5, charSequence6, i4, charSequence7, (gm6<? super Boolean, ? extends CharSequence>) gm6Var);
    }

    @k1b
    public static final Boolean lastOrNull(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        if (zArr.length == 0) {
            return null;
        }
        return Boolean.valueOf(zArr[zArr.length - 1]);
    }

    @nxe(version = "1.4")
    @k1b
    public static final <R extends Comparable<? super R>> Byte maxByOrNull(@dza byte[] bArr, @dza gm6<? super Byte, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length == 0) {
            return null;
        }
        byte b2 = bArr[0];
        int lastIndex = getLastIndex(bArr);
        if (lastIndex == 0) {
            return Byte.valueOf(b2);
        }
        R rInvoke = gm6Var.invoke(Byte.valueOf(b2));
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte b3 = bArr[i2];
                R rInvoke2 = gm6Var.invoke(Byte.valueOf(b3));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    b2 = b3;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Byte.valueOf(b2);
    }

    @nxe(version = "1.4")
    @k1b
    public static final <R extends Comparable<? super R>> Byte minByOrNull(@dza byte[] bArr, @dza gm6<? super Byte, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length == 0) {
            return null;
        }
        byte b2 = bArr[0];
        int lastIndex = getLastIndex(bArr);
        if (lastIndex == 0) {
            return Byte.valueOf(b2);
        }
        R rInvoke = gm6Var.invoke(Byte.valueOf(b2));
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte b3 = bArr[i2];
                R rInvoke2 = gm6Var.invoke(Byte.valueOf(b3));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    b2 = b3;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Byte.valueOf(b2);
    }

    public static final boolean none(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return zArr.length == 0;
    }

    @bq7
    @nxe(version = "1.4")
    private static final boolean[] onEach(boolean[] zArr, gm6<? super Boolean, u1h> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (boolean z : zArr) {
            gm6Var.invoke(Boolean.valueOf(z));
        }
        return zArr;
    }

    @bq7
    @nxe(version = "1.4")
    private static final boolean[] onEachIndexed(boolean[] zArr, wm6<? super Integer, ? super Boolean, u1h> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int length = zArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            wm6Var.invoke(Integer.valueOf(i3), Boolean.valueOf(zArr[i2]));
            i2++;
            i3++;
        }
        return zArr;
    }

    @dza
    public static final zvb<List<Byte>, List<Byte>> partition(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (byte b2 : bArr) {
            if (gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                arrayList.add(Byte.valueOf(b2));
            } else {
                arrayList2.add(Byte.valueOf(b2));
            }
        }
        return new zvb<>(arrayList, arrayList2);
    }

    @bq7
    @nxe(version = "1.3")
    private static final boolean random(boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return random(zArr, j6d.a);
    }

    @bq7
    @nxe(version = "1.4")
    private static final Boolean randomOrNull(boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return randomOrNull(zArr, j6d.a);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Short reduceRightIndexedOrNull(@dza short[] sArr, @dza an6<? super Integer, ? super Short, ? super Short, Short> an6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = getLastIndex(sArr);
        if (lastIndex < 0) {
            return null;
        }
        short sShortValue = sArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            sShortValue = an6Var.invoke(Integer.valueOf(i2), Short.valueOf(sArr[i2]), Short.valueOf(sShortValue)).shortValue();
        }
        return Short.valueOf(sShortValue);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Short reduceRightOrNull(@dza short[] sArr, @dza wm6<? super Short, ? super Short, Short> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = getLastIndex(sArr);
        if (lastIndex < 0) {
            return null;
        }
        short sShortValue = sArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            sShortValue = wm6Var.invoke(Short.valueOf(sArr[i2]), Short.valueOf(sShortValue)).shortValue();
        }
        return Short.valueOf(sShortValue);
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> scan(char[] cArr, R r2, wm6<? super R, ? super Character, ? extends R> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (cArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(cArr.length + 1);
        arrayList.add(r2);
        for (char c2 : cArr) {
            r2 = wm6Var.invoke(r2, Character.valueOf(c2));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> scanIndexed(char[] cArr, R r2, an6<? super Integer, ? super R, ? super Character, ? extends R> an6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (cArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(cArr.length + 1);
        arrayList.add(r2);
        int length = cArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, Character.valueOf(cArr[i2]));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @nxe(version = "1.4")
    public static final void shuffle(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        shuffle(zArr, j6d.a);
    }

    @k1b
    public static final Boolean singleOrNull(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        if (zArr.length == 1) {
            return Boolean.valueOf(zArr[0]);
        }
        return null;
    }

    public static final void sortDescending(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (iArr.length > 1) {
            q70.sort(iArr);
            reverse(iArr);
        }
    }

    @dza
    public static final List<Character> sorted(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        Character[] typedArray = q70.toTypedArray(cArr);
        q70.sort((Object[]) typedArray);
        return q70.asList(typedArray);
    }

    @dza
    public static final <R extends Comparable<? super R>> List<Boolean> sortedBy(@dza boolean[] zArr, @dza gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(zArr, new wd2.a(gm6Var));
    }

    @dza
    public static final <R extends Comparable<? super R>> List<Boolean> sortedByDescending(@dza boolean[] zArr, @dza gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(zArr, new wd2.c(gm6Var));
    }

    @dza
    public static final List<Character> sortedDescending(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length);
        t08.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
        q70.sort(cArrCopyOf);
        return reversed(cArrCopyOf);
    }

    @dza
    public static final List<Boolean> sortedWith(@dza boolean[] zArr, @dza Comparator<? super Boolean> comparator) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        Boolean[] typedArray = q70.toTypedArray(zArr);
        q70.sortWith(typedArray, comparator);
        return q70.asList(typedArray);
    }

    @dza
    public static final List<Byte> take(@dza byte[] bArr, int i2) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t82.emptyList();
        }
        if (i2 >= bArr.length) {
            return toList(bArr);
        }
        if (i2 == 1) {
            return s82.listOf(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        for (byte b2 : bArr) {
            arrayList.add(Byte.valueOf(b2));
            i3++;
            if (i3 == i2) {
                break;
            }
        }
        return arrayList;
    }

    @dza
    public static final List<Byte> takeLast(@dza byte[] bArr, int i2) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t82.emptyList();
        }
        int length = bArr.length;
        if (i2 >= length) {
            return toList(bArr);
        }
        if (i2 == 1) {
            return s82.listOf(Byte.valueOf(bArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = length - i2; i3 < length; i3++) {
            arrayList.add(Byte.valueOf(bArr[i3]));
        }
        return arrayList;
    }

    @dza
    public static final HashSet<Boolean> toHashSet(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return (HashSet) toCollection(zArr, new HashSet(og9.mapCapacity(zArr.length)));
    }

    @dza
    public static final List<Long> toMutableList(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j2 : jArr) {
            arrayList.add(Long.valueOf(j2));
        }
        return arrayList;
    }

    @dza
    public static final Set<Boolean> toMutableSet(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return (Set) toCollection(zArr, new LinkedHashSet(og9.mapCapacity(zArr.length)));
    }

    @dza
    public static final Iterable<zn7<Boolean>> withIndex(@dza final boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return new ao7(new dm6() { // from class: u70
            @Override // defpackage.dm6
            public final Object invoke() {
                return i60.iterator(zArr);
            }
        });
    }

    public static final boolean all(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (char c2 : cArr) {
            if (!gm6Var.invoke(Character.valueOf(c2)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean any(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return !(cArr.length == 0);
    }

    @dza
    public static Iterable<Long> asIterable(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return jArr.length == 0 ? t82.emptyList() : new e(jArr);
    }

    @dza
    public static final yfe<Long> asSequence(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return jArr.length == 0 ? kge.emptySequence() : new n(jArr);
    }

    @dza
    public static final <K, V> Map<K, V> associate(@dza short[] sArr, @dza gm6<? super Short, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(sArr.length), 16));
        for (short s2 : sArr) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(Short.valueOf(s2));
            linkedHashMap.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @dza
    public static final <K> Map<K, Short> associateBy(@dza short[] sArr, @dza gm6<? super Short, ? extends K> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(sArr.length), 16));
        for (short s2 : sArr) {
            linkedHashMap.put(gm6Var.invoke(Short.valueOf(s2)), Short.valueOf(s2));
        }
        return linkedHashMap;
    }

    @dza
    public static final <K, M extends Map<? super K, ? super Long>> M associateByTo(@dza long[] jArr, @dza M m2, @dza gm6<? super Long, ? extends K> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (long j2 : jArr) {
            m2.put(gm6Var.invoke(Long.valueOf(j2)), Long.valueOf(j2));
        }
        return m2;
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M associateTo(@dza long[] jArr, @dza M m2, @dza gm6<? super Long, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (long j2 : jArr) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(Long.valueOf(j2));
            m2.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return m2;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <V, M extends Map<? super Long, ? super V>> M associateWithTo(long[] jArr, M m2, gm6<? super Long, ? extends V> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        for (long j2 : jArr) {
            m2.put(Long.valueOf(j2), gm6Var.invoke(Long.valueOf(j2)));
        }
        return m2;
    }

    @bq7
    private static final char component1(char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return cArr[0];
    }

    @bq7
    private static final char component2(char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return cArr[1];
    }

    @bq7
    private static final char component3(char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return cArr[2];
    }

    @bq7
    private static final char component4(char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return cArr[3];
    }

    @bq7
    private static final char component5(char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return cArr[4];
    }

    @qz3(message = "The function has unclear behavior when searching for NaN or zero values and will be removed soon. Use 'any { it == element }' instead to continue using this behavior, or '.asList().contains(element: T)' to get the same search behavior as in a list.", replaceWith = @bkd(expression = "any { it == element }", imports = {}))
    @tz3(errorSince = "1.6", hiddenSince = "1.7", warningSince = "1.4")
    public static final /* synthetic */ boolean contains(double[] dArr, double d2) {
        t08.checkNotNullParameter(dArr, "<this>");
        for (double d3 : dArr) {
            if (d3 == d2) {
                return true;
            }
        }
        return false;
    }

    @bq7
    private static final int count(char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return cArr.length;
    }

    @dza
    public static final List<Character> distinct(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return d92.toList(toMutableSet(cArr));
    }

    @dza
    public static final List<Long> drop(@dza long[] jArr, int i2) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (i2 >= 0) {
            return takeLast(jArr, y6d.coerceAtLeast(jArr.length - i2, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @dza
    public static final List<Long> dropLast(@dza long[] jArr, int i2) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (i2 >= 0) {
            return take(jArr, y6d.coerceAtLeast(jArr.length - i2, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @dza
    public static final List<Short> dropLastWhile(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = getLastIndex(sArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Short.valueOf(sArr[lastIndex])).booleanValue()) {
                return take(sArr, lastIndex + 1);
            }
        }
        return t82.emptyList();
    }

    @bq7
    private static final char elementAtOrElse(char[] cArr, int i2, gm6<? super Integer, Character> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i2 < 0 || i2 >= cArr.length) ? gm6Var.invoke(Integer.valueOf(i2)).charValue() : cArr[i2];
    }

    @bq7
    private static final Character elementAtOrNull(char[] cArr, int i2) {
        t08.checkNotNullParameter(cArr, "<this>");
        return getOrNull(cArr, i2);
    }

    @dza
    public static final List<Long> filter(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (long j2 : jArr) {
            if (gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                arrayList.add(Long.valueOf(j2));
            }
        }
        return arrayList;
    }

    @dza
    public static final <C extends Collection<? super Long>> C filterIndexedTo(@dza long[] jArr, @dza C c2, @dza wm6<? super Integer, ? super Long, Boolean> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "predicate");
        int length = jArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            long j2 = jArr[i2];
            int i4 = i3 + 1;
            if (wm6Var.invoke(Integer.valueOf(i3), Long.valueOf(j2)).booleanValue()) {
                c2.add(Long.valueOf(j2));
            }
            i2++;
            i3 = i4;
        }
        return c2;
    }

    @dza
    public static final List<Long> filterNot(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (long j2 : jArr) {
            if (!gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                arrayList.add(Long.valueOf(j2));
            }
        }
        return arrayList;
    }

    @dza
    public static final <C extends Collection<? super Character>> C filterNotTo(@dza char[] cArr, @dza C c2, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (char c3 : cArr) {
            if (!gm6Var.invoke(Character.valueOf(c3)).booleanValue()) {
                c2.add(Character.valueOf(c3));
            }
        }
        return c2;
    }

    @dza
    public static final <C extends Collection<? super Character>> C filterTo(@dza char[] cArr, @dza C c2, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (char c3 : cArr) {
            if (gm6Var.invoke(Character.valueOf(c3)).booleanValue()) {
                c2.add(Character.valueOf(c3));
            }
        }
        return c2;
    }

    @bq7
    private static final Character find(char[] cArr, gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (char c2 : cArr) {
            if (gm6Var.invoke(Character.valueOf(c2)).booleanValue()) {
                return Character.valueOf(c2);
            }
        }
        return null;
    }

    @k1b
    public static final Character firstOrNull(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (cArr.length == 0) {
            return null;
        }
        return Character.valueOf(cArr[0]);
    }

    @dza
    public static final <R> List<R> flatMap(@dza short[] sArr, @dza gm6<? super Short, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        for (short s2 : sArr) {
            y82.addAll(arrayList, gm6Var.invoke(Short.valueOf(s2)));
        }
        return arrayList;
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterable")
    @nxe(version = "1.4")
    private static final <R> List<R> flatMapIndexedIterable(char[] cArr, wm6<? super Integer, ? super Character, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int length = cArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(arrayList, wm6Var.invoke(Integer.valueOf(i3), Character.valueOf(cArr[i2])));
            i2++;
            i3++;
        }
        return arrayList;
    }

    public static final <R> R fold(@dza char[] cArr, R r2, @dza wm6<? super R, ? super Character, ? extends R> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (char c2 : cArr) {
            r2 = wm6Var.invoke(r2, Character.valueOf(c2));
        }
        return r2;
    }

    public static final <R> R foldIndexed(@dza char[] cArr, R r2, @dza an6<? super Integer, ? super R, ? super Character, ? extends R> an6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int length = cArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            r2 = an6Var.invoke(Integer.valueOf(i3), r2, Character.valueOf(cArr[i2]));
            i2++;
            i3++;
        }
        return r2;
    }

    public static final <R> R foldRight(@dza long[] jArr, R r2, @dza wm6<? super Long, ? super R, ? extends R> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (int lastIndex = getLastIndex(jArr); lastIndex >= 0; lastIndex--) {
            r2 = wm6Var.invoke(Long.valueOf(jArr[lastIndex]), r2);
        }
        return r2;
    }

    public static final <R> R foldRightIndexed(@dza long[] jArr, R r2, @dza an6<? super Integer, ? super Long, ? super R, ? extends R> an6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        for (int lastIndex = getLastIndex(jArr); lastIndex >= 0; lastIndex--) {
            r2 = an6Var.invoke(Integer.valueOf(lastIndex), Long.valueOf(jArr[lastIndex]), r2);
        }
        return r2;
    }

    public static final void forEach(@dza char[] cArr, @dza gm6<? super Character, u1h> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (char c2 : cArr) {
            gm6Var.invoke(Character.valueOf(c2));
        }
    }

    public static final void forEachIndexed(@dza char[] cArr, @dza wm6<? super Integer, ? super Character, u1h> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int length = cArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            wm6Var.invoke(Integer.valueOf(i3), Character.valueOf(cArr[i2]));
            i2++;
            i3++;
        }
    }

    @dza
    public static final lu7 getIndices(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return new lu7(0, getLastIndex(cArr));
    }

    public static final int getLastIndex(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return cArr.length - 1;
    }

    @bq7
    private static final char getOrElse(char[] cArr, int i2, gm6<? super Integer, Character> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i2 < 0 || i2 >= cArr.length) ? gm6Var.invoke(Integer.valueOf(i2)).charValue() : cArr[i2];
    }

    @k1b
    public static final Character getOrNull(@dza char[] cArr, int i2) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (i2 < 0 || i2 >= cArr.length) {
            return null;
        }
        return Character.valueOf(cArr[i2]);
    }

    @dza
    public static final <K> Map<K, List<Byte>> groupBy(@dza byte[] bArr, @dza gm6<? super Byte, ? extends K> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (byte b2 : bArr) {
            K kInvoke = gm6Var.invoke(Byte.valueOf(b2));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Byte.valueOf(b2));
        }
        return linkedHashMap;
    }

    public static int indexOf(@dza int[] iArr, int i2) {
        t08.checkNotNullParameter(iArr, "<this>");
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (i2 == iArr[i3]) {
                return i3;
            }
        }
        return -1;
    }

    public static final int indexOfFirst(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = jArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (gm6Var.invoke(Long.valueOf(jArr[i2])).booleanValue()) {
                return i2;
            }
        }
        return -1;
    }

    public static final int indexOfLast(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = jArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (gm6Var.invoke(Long.valueOf(jArr[length])).booleanValue()) {
                    return length;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return -1;
    }

    @dza
    public static final Set<Long> intersect(@dza long[] jArr, @dza Iterable<Long> iterable) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Long> mutableSet = toMutableSet(jArr);
        y82.retainAll(mutableSet, iterable);
        return mutableSet;
    }

    @bq7
    private static final boolean isEmpty(char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return cArr.length == 0;
    }

    @bq7
    private static final boolean isNotEmpty(char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return !(cArr.length == 0);
    }

    @dza
    public static final String joinToString(@dza char[] cArr, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super Character, ? extends CharSequence> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        return ((StringBuilder) joinTo(cArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i2, charSequence4, gm6Var)).toString();
    }

    public static /* synthetic */ String joinToString$default(char[] cArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, gm6 gm6Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i3 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i3 & 4) == 0 ? charSequence3 : "";
        if ((i3 & 8) != 0) {
            i2 = -1;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i3 & 32) != 0) {
            gm6Var = null;
        }
        return joinToString(cArr, charSequence, charSequence5, charSequence6, i4, charSequence7, (gm6<? super Character, ? extends CharSequence>) gm6Var);
    }

    public static int lastIndexOf(@dza int[] iArr, int i2) {
        t08.checkNotNullParameter(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i3 = length - 1;
                if (i2 == iArr[length]) {
                    return length;
                }
                if (i3 >= 0) {
                    length = i3;
                }
            }
        }
        return -1;
    }

    @k1b
    public static final Character lastOrNull(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (cArr.length == 0) {
            return null;
        }
        return Character.valueOf(cArr[cArr.length - 1]);
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapIndexedTo(@dza long[] jArr, @dza C c2, @dza wm6<? super Integer, ? super Long, ? extends R> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = jArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            c2.add(wm6Var.invoke(Integer.valueOf(i3), Long.valueOf(jArr[i2])));
            i2++;
            i3++;
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapTo(@dza long[] jArr, @dza C c2, @dza gm6<? super Long, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (long j2 : jArr) {
            c2.add(gm6Var.invoke(Long.valueOf(j2)));
        }
        return c2;
    }

    @fb8(name = "maxByOrThrow")
    @nxe(version = "1.7")
    public static final <R extends Comparable<? super R>> byte maxByOrThrow(@dza byte[] bArr, @dza gm6<? super Byte, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length != 0) {
            byte b2 = bArr[0];
            int lastIndex = getLastIndex(bArr);
            if (lastIndex == 0) {
                return b2;
            }
            R rInvoke = gm6Var.invoke(Byte.valueOf(b2));
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte b3 = bArr[i2];
                    R rInvoke2 = gm6Var.invoke(Byte.valueOf(b3));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        b2 = b3;
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return b2;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minByOrThrow")
    @nxe(version = "1.7")
    public static final <R extends Comparable<? super R>> byte minByOrThrow(@dza byte[] bArr, @dza gm6<? super Byte, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length != 0) {
            byte b2 = bArr[0];
            int lastIndex = getLastIndex(bArr);
            if (lastIndex == 0) {
                return b2;
            }
            R rInvoke = gm6Var.invoke(Byte.valueOf(b2));
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte b3 = bArr[i2];
                    R rInvoke2 = gm6Var.invoke(Byte.valueOf(b3));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        b2 = b3;
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return b2;
        }
        throw new NoSuchElementException();
    }

    public static final boolean none(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return cArr.length == 0;
    }

    @bq7
    @nxe(version = "1.4")
    private static final char[] onEach(char[] cArr, gm6<? super Character, u1h> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (char c2 : cArr) {
            gm6Var.invoke(Character.valueOf(c2));
        }
        return cArr;
    }

    @bq7
    @nxe(version = "1.4")
    private static final char[] onEachIndexed(char[] cArr, wm6<? super Integer, ? super Character, u1h> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int length = cArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            wm6Var.invoke(Integer.valueOf(i3), Character.valueOf(cArr[i2]));
            i2++;
            i3++;
        }
        return cArr;
    }

    @bq7
    @nxe(version = "1.3")
    private static final char random(char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return random(cArr, (j6d) j6d.a);
    }

    @bq7
    @nxe(version = "1.4")
    private static final Character randomOrNull(char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return randomOrNull(cArr, (j6d) j6d.a);
    }

    public static final short reduceRight(@dza short[] sArr, @dza wm6<? super Short, ? super Short, Short> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = getLastIndex(sArr);
        if (lastIndex >= 0) {
            short sShortValue = sArr[lastIndex];
            for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
                sShortValue = wm6Var.invoke(Short.valueOf(sArr[i2]), Short.valueOf(sShortValue)).shortValue();
            }
            return sShortValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final short reduceRightIndexed(@dza short[] sArr, @dza an6<? super Integer, ? super Short, ? super Short, Short> an6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = getLastIndex(sArr);
        if (lastIndex >= 0) {
            short sShortValue = sArr[lastIndex];
            for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
                sShortValue = an6Var.invoke(Integer.valueOf(i2), Short.valueOf(sArr[i2]), Short.valueOf(sShortValue)).shortValue();
            }
            return sShortValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    @dza
    public static short[] reversedArray(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (sArr.length == 0) {
            return sArr;
        }
        short[] sArr2 = new short[sArr.length];
        int lastIndex = getLastIndex(sArr);
        if (lastIndex >= 0) {
            int i2 = 0;
            while (true) {
                sArr2[lastIndex - i2] = sArr[i2];
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return sArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    @nxe(version = "1.4")
    public static final <T, R> List<R> scan(@dza T[] tArr, R r2, @dza wm6<? super R, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (tArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(tArr.length + 1);
        arrayList.add(r2);
        for (a05 a05Var : tArr) {
            r2 = wm6Var.invoke(r2, a05Var);
            arrayList.add(r2);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    @nxe(version = "1.4")
    public static final <T, R> List<R> scanIndexed(@dza T[] tArr, R r2, @dza an6<? super Integer, ? super R, ? super T, ? extends R> an6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (tArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(tArr.length + 1);
        arrayList.add(r2);
        int length = tArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, tArr[i2]);
            arrayList.add(r2);
        }
        return arrayList;
    }

    @nxe(version = "1.4")
    public static final void shuffle(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        shuffle(cArr, (j6d) j6d.a);
    }

    public static short single(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        int length = sArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return sArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @k1b
    public static final Character singleOrNull(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (cArr.length == 1) {
            return Character.valueOf(cArr[0]);
        }
        return null;
    }

    @dza
    public static final List<Long> slice(@dza long[] jArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? t82.emptyList() : q70.asList(q70.copyOfRange(jArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1));
    }

    @dza
    public static final long[] sortedArray(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (jArr.length == 0) {
            return jArr;
        }
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        q70.sort(jArrCopyOf);
        return jArrCopyOf;
    }

    @dza
    public static final long[] sortedArrayDescending(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (jArr.length == 0) {
            return jArr;
        }
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        sortDescending(jArrCopyOf);
        return jArrCopyOf;
    }

    @dza
    public static final <R extends Comparable<? super R>> List<Character> sortedBy(@dza char[] cArr, @dza gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(cArr, (Comparator<? super Character>) new wd2.a(gm6Var));
    }

    @dza
    public static final <R extends Comparable<? super R>> List<Character> sortedByDescending(@dza char[] cArr, @dza gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(cArr, (Comparator<? super Character>) new wd2.c(gm6Var));
    }

    @dza
    public static final List<Character> sortedWith(@dza char[] cArr, @dza Comparator<? super Character> comparator) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        Character[] typedArray = q70.toTypedArray(cArr);
        q70.sortWith(typedArray, comparator);
        return q70.asList(typedArray);
    }

    @dza
    public static final Set<Long> subtract(@dza long[] jArr, @dza Iterable<Long> iterable) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Long> mutableSet = toMutableSet(jArr);
        y82.removeAll(mutableSet, iterable);
        return mutableSet;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final int sumBy(@dza long[] jArr, @dza gm6<? super Long, Integer> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (long j2 : jArr) {
            iIntValue += gm6Var.invoke(Long.valueOf(j2)).intValue();
        }
        return iIntValue;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final double sumByDouble(@dza long[] jArr, @dza gm6<? super Long, Double> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (long j2 : jArr) {
            dDoubleValue += gm6Var.invoke(Long.valueOf(j2)).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfDouble")
    @nxe(version = "1.4")
    private static final double sumOfDouble(long[] jArr, gm6<? super Long, Double> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (long j2 : jArr) {
            dDoubleValue += gm6Var.invoke(Long.valueOf(j2)).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfInt")
    @nxe(version = "1.4")
    private static final int sumOfInt(long[] jArr, gm6<? super Long, Integer> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (long j2 : jArr) {
            iIntValue += gm6Var.invoke(Long.valueOf(j2)).intValue();
        }
        return iIntValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfLong")
    @nxe(version = "1.4")
    private static final long sumOfLong(long[] jArr, gm6<? super Long, Long> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jLongValue = 0;
        for (long j2 : jArr) {
            jLongValue += gm6Var.invoke(Long.valueOf(j2)).longValue();
        }
        return jLongValue;
    }

    @dza
    public static final List<Short> takeLastWhile(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = getLastIndex(sArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Short.valueOf(sArr[lastIndex])).booleanValue()) {
                return drop(sArr, lastIndex + 1);
            }
        }
        return toList(sArr);
    }

    @dza
    public static final List<Short> takeWhile(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (short s2 : sArr) {
            if (!gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                break;
            }
            arrayList.add(Short.valueOf(s2));
        }
        return arrayList;
    }

    @dza
    public static final <C extends Collection<? super Long>> C toCollection(@dza long[] jArr, @dza C c2) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        for (long j2 : jArr) {
            c2.add(Long.valueOf(j2));
        }
        return c2;
    }

    @dza
    public static final HashSet<Character> toHashSet(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return (HashSet) toCollection(cArr, new HashSet(og9.mapCapacity(y6d.coerceAtMost(cArr.length, 128))));
    }

    @dza
    public static List<Short> toList(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        int length = sArr.length;
        if (length == 0) {
            return t82.emptyList();
        }
        if (length != 1) {
            return toMutableList(sArr);
        }
        return s82.listOf(Short.valueOf(sArr[0]));
    }

    @dza
    public static final Set<Character> toMutableSet(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return (Set) toCollection(cArr, new LinkedHashSet(og9.mapCapacity(y6d.coerceAtMost(cArr.length, 128))));
    }

    @dza
    public static final Set<Short> toSet(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        int length = sArr.length;
        if (length == 0) {
            return vne.emptySet();
        }
        if (length != 1) {
            return (Set) toCollection(sArr, new LinkedHashSet(og9.mapCapacity(sArr.length)));
        }
        return une.setOf(Short.valueOf(sArr[0]));
    }

    @dza
    public static final Set<Long> union(@dza long[] jArr, @dza Iterable<Long> iterable) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Long> mutableSet = toMutableSet(jArr);
        y82.addAll(mutableSet, iterable);
        return mutableSet;
    }

    @dza
    public static final Iterable<zn7<Character>> withIndex(@dza final char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return new ao7(new dm6() { // from class: r70
            @Override // defpackage.dm6
            public final Object invoke() {
                return i60.iterator(cArr);
            }
        });
    }

    public static final <T> boolean any(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (T t : tArr) {
            if (gm6Var.invoke(t).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <V> Map<Long, V> associateWith(long[] jArr, gm6<? super Long, ? extends V> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(jArr.length), 16));
        for (long j2 : jArr) {
            linkedHashMap.put(Long.valueOf(j2), gm6Var.invoke(Long.valueOf(j2)));
        }
        return linkedHashMap;
    }

    public static final <T> int count(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int i2 = 0;
        for (T t : tArr) {
            if (gm6Var.invoke(t).booleanValue()) {
                i2++;
            }
        }
        return i2;
    }

    @dza
    public static final List<Integer> filterIndexed(@dza int[] iArr, @dza wm6<? super Integer, ? super Integer, Boolean> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            int i5 = i3 + 1;
            if (wm6Var.invoke(Integer.valueOf(i3), Integer.valueOf(i4)).booleanValue()) {
                arrayList.add(Integer.valueOf(i4));
            }
            i2++;
            i3 = i5;
        }
        return arrayList;
    }

    @bq7
    private static final Integer findLast(int[] iArr, gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                int i3 = iArr[length];
                if (gm6Var.invoke(Integer.valueOf(i3)).booleanValue()) {
                    return Integer.valueOf(i3);
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return null;
    }

    public static int first(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (iArr.length != 0) {
            return iArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @k1b
    public static final <T> T firstOrNull(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (T t : tArr) {
            if (gm6Var.invoke(t).booleanValue()) {
                return t;
            }
        }
        return null;
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterableTo")
    @nxe(version = "1.4")
    private static final <R, C extends Collection<? super R>> C flatMapIndexedIterableTo(int[] iArr, C c2, wm6<? super Integer, ? super Integer, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(c2, wm6Var.invoke(Integer.valueOf(i3), Integer.valueOf(iArr[i2])));
            i2++;
            i3++;
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C flatMapTo(@dza int[] iArr, @dza C c2, @dza gm6<? super Integer, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (int i2 : iArr) {
            y82.addAll(c2, gm6Var.invoke(Integer.valueOf(i2)));
        }
        return c2;
    }

    public static int last(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (iArr.length != 0) {
            return iArr[getLastIndex(iArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @k1b
    public static final <T> T lastOrNull(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = tArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i2 = length - 1;
            T t = tArr[length];
            if (gm6Var.invoke(t).booleanValue()) {
                return t;
            }
            if (i2 < 0) {
                return null;
            }
            length = i2;
        }
    }

    @dza
    public static final <R> List<R> map(@dza int[] iArr, @dza gm6<? super Integer, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i2 : iArr) {
            arrayList.add(gm6Var.invoke(Integer.valueOf(i2)));
        }
        return arrayList;
    }

    @dza
    public static final <R> List<R> mapIndexed(@dza int[] iArr, @dza wm6<? super Integer, ? super Integer, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList(iArr.length);
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            arrayList.add(wm6Var.invoke(Integer.valueOf(i3), Integer.valueOf(iArr[i2])));
            i2++;
            i3++;
        }
        return arrayList;
    }

    public static final <T> boolean none(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (T t : tArr) {
            if (gm6Var.invoke(t).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @nxe(version = "1.3")
    public static final <T> T random(@dza T[] tArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (tArr.length != 0) {
            return tArr[j6dVar.nextInt(tArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @nxe(version = "1.4")
    @k1b
    public static final <T> T randomOrNull(@dza T[] tArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[j6dVar.nextInt(tArr.length)];
    }

    @nxe(version = "1.4")
    @k1b
    public static final Short reduceIndexedOrNull(@dza short[] sArr, @dza an6<? super Integer, ? super Short, ? super Short, Short> an6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (sArr.length == 0) {
            return null;
        }
        short sShortValue = sArr[0];
        int lastIndex = getLastIndex(sArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                sShortValue = an6Var.invoke(Integer.valueOf(i2), Short.valueOf(sShortValue), Short.valueOf(sArr[i2])).shortValue();
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Short.valueOf(sShortValue);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Short reduceOrNull(@dza short[] sArr, @dza wm6<? super Short, ? super Short, Short> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (sArr.length == 0) {
            return null;
        }
        short sShortValue = sArr[0];
        int lastIndex = getLastIndex(sArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                sShortValue = wm6Var.invoke(Short.valueOf(sShortValue), Short.valueOf(sArr[i2])).shortValue();
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Short.valueOf(sShortValue);
    }

    @dza
    public static final List<Integer> reversed(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (iArr.length == 0) {
            return t82.emptyList();
        }
        List<Integer> mutableList = toMutableList(iArr);
        a92.reverse(mutableList);
        return mutableList;
    }

    @nxe(version = "1.4")
    public static final <T> void shuffle(@dza T[] tArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        for (int lastIndex = getLastIndex(tArr); lastIndex > 0; lastIndex--) {
            int iNextInt = j6dVar.nextInt(lastIndex + 1);
            T t = tArr[lastIndex];
            tArr[lastIndex] = tArr[iNextInt];
            tArr[iNextInt] = t;
        }
    }

    @k1b
    public static final <T> T singleOrNull(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        T t = null;
        boolean z = false;
        for (T t2 : tArr) {
            if (gm6Var.invoke(t2).booleanValue()) {
                if (z) {
                    return null;
                }
                z = true;
                t = t2;
            }
        }
        if (z) {
            return t;
        }
        return null;
    }

    @dza
    public static int[] sliceArray(@dza int[] iArr, @dza Collection<Integer> collection) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(collection, "indices");
        int[] iArr2 = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            iArr2[i2] = iArr[it.next().intValue()];
            i2++;
        }
        return iArr2;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfUInt")
    @nxe(version = "1.5")
    private static final int sumOfUInt(int[] iArr, gm6<? super Integer, qxg> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM4029constructorimpl = qxg.m4029constructorimpl(0);
        for (int i2 : iArr) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(Integer.valueOf(i2)).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfULong")
    @nxe(version = "1.5")
    private static final long sumOfULong(int[] iArr, gm6<? super Integer, iyg> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jM2347constructorimpl = iyg.m2347constructorimpl(0L);
        for (int i2 : iArr) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + gm6Var.invoke(Integer.valueOf(i2)).m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @dza
    public static final List<Float> toMutableList(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f2 : fArr) {
            arrayList.add(Float.valueOf(f2));
        }
        return arrayList;
    }

    @dza
    public static final <R, V> List<V> zip(@dza int[] iArr, @dza R[] rArr, @dza wm6<? super Integer, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(iArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(wm6Var.invoke(Integer.valueOf(iArr[i2]), rArr[i2]));
        }
        return arrayList;
    }

    public static final boolean any(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (byte b2 : bArr) {
            if (gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @dza
    public static Iterable<Float> asIterable(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return fArr.length == 0 ? t82.emptyList() : new f(fArr);
    }

    @dza
    public static final yfe<Float> asSequence(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return fArr.length == 0 ? kge.emptySequence() : new o(fArr);
    }

    @dza
    public static final <K, M extends Map<? super K, ? super Float>> M associateByTo(@dza float[] fArr, @dza M m2, @dza gm6<? super Float, ? extends K> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (float f2 : fArr) {
            m2.put(gm6Var.invoke(Float.valueOf(f2)), Float.valueOf(f2));
        }
        return m2;
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M associateTo(@dza float[] fArr, @dza M m2, @dza gm6<? super Float, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (float f2 : fArr) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(Float.valueOf(f2));
            m2.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return m2;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <V, M extends Map<? super Float, ? super V>> M associateWithTo(float[] fArr, M m2, gm6<? super Float, ? extends V> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        for (float f2 : fArr) {
            m2.put(Float.valueOf(f2), gm6Var.invoke(Float.valueOf(f2)));
        }
        return m2;
    }

    public static final int count(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int i2 = 0;
        for (byte b2 : bArr) {
            if (gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                i2++;
            }
        }
        return i2;
    }

    @dza
    public static final List<Float> drop(@dza float[] fArr, int i2) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (i2 >= 0) {
            return takeLast(fArr, y6d.coerceAtLeast(fArr.length - i2, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @dza
    public static final List<Float> dropLast(@dza float[] fArr, int i2) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (i2 >= 0) {
            return take(fArr, y6d.coerceAtLeast(fArr.length - i2, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @dza
    public static final List<Short> dropWhile(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (short s2 : sArr) {
            if (z) {
                arrayList.add(Short.valueOf(s2));
            } else if (!gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                arrayList.add(Short.valueOf(s2));
                z = true;
            }
        }
        return arrayList;
    }

    @dza
    public static final List<Float> filter(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (float f2 : fArr) {
            if (gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                arrayList.add(Float.valueOf(f2));
            }
        }
        return arrayList;
    }

    @dza
    public static final <C extends Collection<? super Float>> C filterIndexedTo(@dza float[] fArr, @dza C c2, @dza wm6<? super Integer, ? super Float, Boolean> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "predicate");
        int length = fArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            float f2 = fArr[i2];
            int i4 = i3 + 1;
            if (wm6Var.invoke(Integer.valueOf(i3), Float.valueOf(f2)).booleanValue()) {
                c2.add(Float.valueOf(f2));
            }
            i2++;
            i3 = i4;
        }
        return c2;
    }

    @dza
    public static final List<Float> filterNot(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (float f2 : fArr) {
            if (!gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                arrayList.add(Float.valueOf(f2));
            }
        }
        return arrayList;
    }

    @k1b
    public static final Byte firstOrNull(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (byte b2 : bArr) {
            if (gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                return Byte.valueOf(b2);
            }
        }
        return null;
    }

    public static final <R> R foldRight(@dza float[] fArr, R r2, @dza wm6<? super Float, ? super R, ? extends R> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (int lastIndex = getLastIndex(fArr); lastIndex >= 0; lastIndex--) {
            r2 = wm6Var.invoke(Float.valueOf(fArr[lastIndex]), r2);
        }
        return r2;
    }

    public static final <R> R foldRightIndexed(@dza float[] fArr, R r2, @dza an6<? super Integer, ? super Float, ? super R, ? extends R> an6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        for (int lastIndex = getLastIndex(fArr); lastIndex >= 0; lastIndex--) {
            r2 = an6Var.invoke(Integer.valueOf(lastIndex), Float.valueOf(fArr[lastIndex]), r2);
        }
        return r2;
    }

    public static int indexOf(@dza long[] jArr, long j2) {
        t08.checkNotNullParameter(jArr, "<this>");
        int length = jArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (j2 == jArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public static final int indexOfFirst(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = fArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (gm6Var.invoke(Float.valueOf(fArr[i2])).booleanValue()) {
                return i2;
            }
        }
        return -1;
    }

    public static final int indexOfLast(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = fArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (gm6Var.invoke(Float.valueOf(fArr[length])).booleanValue()) {
                    return length;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return -1;
    }

    @dza
    public static final Set<Float> intersect(@dza float[] fArr, @dza Iterable<Float> iterable) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Float> mutableSet = toMutableSet(fArr);
        y82.retainAll(mutableSet, iterable);
        return mutableSet;
    }

    public static int lastIndexOf(@dza long[] jArr, long j2) {
        t08.checkNotNullParameter(jArr, "<this>");
        int length = jArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (j2 == jArr[length]) {
                    return length;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return -1;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapIndexedTo(@dza float[] fArr, @dza C c2, @dza wm6<? super Integer, ? super Float, ? extends R> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = fArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            c2.add(wm6Var.invoke(Integer.valueOf(i3), Float.valueOf(fArr[i2])));
            i2++;
            i3++;
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapTo(@dza float[] fArr, @dza C c2, @dza gm6<? super Float, ? extends R> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (float f2 : fArr) {
            c2.add(gm6Var.invoke(Float.valueOf(f2)));
        }
        return c2;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R maxOfWithOrNull(short[] sArr, Comparator<? super R> comparator, gm6<? super Short, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Short.valueOf(sArr[0]));
        int lastIndex = getLastIndex(sArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Short.valueOf(sArr[i2]));
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R minOfWithOrNull(short[] sArr, Comparator<? super R> comparator, gm6<? super Short, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Short.valueOf(sArr[0]));
        int lastIndex = getLastIndex(sArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Short.valueOf(sArr[i2]));
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    public static final boolean none(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (byte b2 : bArr) {
            if (gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final short reduce(@dza short[] sArr, @dza wm6<? super Short, ? super Short, Short> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (sArr.length != 0) {
            short sShortValue = sArr[0];
            int lastIndex = getLastIndex(sArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    sShortValue = wm6Var.invoke(Short.valueOf(sShortValue), Short.valueOf(sArr[i2])).shortValue();
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return sShortValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final short reduceIndexed(@dza short[] sArr, @dza an6<? super Integer, ? super Short, ? super Short, Short> an6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (sArr.length != 0) {
            short sShortValue = sArr[0];
            int lastIndex = getLastIndex(sArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    sShortValue = an6Var.invoke(Integer.valueOf(i2), Short.valueOf(sShortValue), Short.valueOf(sArr[i2])).shortValue();
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return sShortValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static void reverse(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        int length = (sArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int lastIndex = getLastIndex(sArr);
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            short s2 = sArr[i2];
            sArr[i2] = sArr[lastIndex];
            sArr[lastIndex] = s2;
            lastIndex--;
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> runningFold(short[] sArr, R r2, wm6<? super R, ? super Short, ? extends R> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (sArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(sArr.length + 1);
        arrayList.add(r2);
        for (short s2 : sArr) {
            r2 = wm6Var.invoke(r2, Short.valueOf(s2));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> runningFoldIndexed(short[] sArr, R r2, an6<? super Integer, ? super R, ? super Short, ? extends R> an6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (sArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(sArr.length + 1);
        arrayList.add(r2);
        int length = sArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, Short.valueOf(sArr[i2]));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @dza
    public static final List<Float> slice(@dza float[] fArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? t82.emptyList() : q70.asList(q70.copyOfRange(fArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1));
    }

    public static final void sortDescending(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (jArr.length > 1) {
            q70.sort(jArr);
            reverse(jArr);
        }
    }

    @dza
    public static final float[] sortedArray(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length == 0) {
            return fArr;
        }
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        t08.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
        q70.sort(fArrCopyOf);
        return fArrCopyOf;
    }

    @dza
    public static final float[] sortedArrayDescending(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length == 0) {
            return fArr;
        }
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        t08.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
        sortDescending(fArrCopyOf);
        return fArrCopyOf;
    }

    @dza
    public static final Set<Float> subtract(@dza float[] fArr, @dza Iterable<Float> iterable) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Float> mutableSet = toMutableSet(fArr);
        y82.removeAll(mutableSet, iterable);
        return mutableSet;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final int sumBy(@dza float[] fArr, @dza gm6<? super Float, Integer> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (float f2 : fArr) {
            iIntValue += gm6Var.invoke(Float.valueOf(f2)).intValue();
        }
        return iIntValue;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final double sumByDouble(@dza float[] fArr, @dza gm6<? super Float, Double> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (float f2 : fArr) {
            dDoubleValue += gm6Var.invoke(Float.valueOf(f2)).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfDouble")
    @nxe(version = "1.4")
    private static final double sumOfDouble(float[] fArr, gm6<? super Float, Double> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (float f2 : fArr) {
            dDoubleValue += gm6Var.invoke(Float.valueOf(f2)).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfInt")
    @nxe(version = "1.4")
    private static final int sumOfInt(float[] fArr, gm6<? super Float, Integer> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (float f2 : fArr) {
            iIntValue += gm6Var.invoke(Float.valueOf(f2)).intValue();
        }
        return iIntValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfLong")
    @nxe(version = "1.4")
    private static final long sumOfLong(float[] fArr, gm6<? super Float, Long> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jLongValue = 0;
        for (float f2 : fArr) {
            jLongValue += gm6Var.invoke(Float.valueOf(f2)).longValue();
        }
        return jLongValue;
    }

    @dza
    public static final <C extends Collection<? super Float>> C toCollection(@dza float[] fArr, @dza C c2) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        for (float f2 : fArr) {
            c2.add(Float.valueOf(f2));
        }
        return c2;
    }

    @dza
    public static final Set<Float> union(@dza float[] fArr, @dza Iterable<Float> iterable) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Float> mutableSet = toMutableSet(fArr);
        y82.addAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final boolean any(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (short s2 : sArr) {
            if (gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <V> Map<Float, V> associateWith(float[] fArr, gm6<? super Float, ? extends V> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(fArr.length), 16));
        for (float f2 : fArr) {
            linkedHashMap.put(Float.valueOf(f2), gm6Var.invoke(Float.valueOf(f2)));
        }
        return linkedHashMap;
    }

    public static final int count(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int i2 = 0;
        for (short s2 : sArr) {
            if (gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                i2++;
            }
        }
        return i2;
    }

    @k1b
    public static final Short firstOrNull(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (short s2 : sArr) {
            if (gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                return Short.valueOf(s2);
            }
        }
        return null;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Short maxWithOrNull(@dza short[] sArr, @dza Comparator<? super Short> comparator) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (sArr.length == 0) {
            return null;
        }
        short s2 = sArr[0];
        int lastIndex = getLastIndex(sArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s3 = sArr[i2];
                if (comparator.compare(Short.valueOf(s2), Short.valueOf(s3)) < 0) {
                    s2 = s3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Short.valueOf(s2);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Short minWithOrNull(@dza short[] sArr, @dza Comparator<? super Short> comparator) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (sArr.length == 0) {
            return null;
        }
        short s2 = sArr[0];
        int lastIndex = getLastIndex(sArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s3 = sArr[i2];
                if (comparator.compare(Short.valueOf(s2), Short.valueOf(s3)) > 0) {
                    s2 = s3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Short.valueOf(s2);
    }

    public static final boolean none(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (short s2 : sArr) {
            if (gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Byte randomOrNull(@dza byte[] bArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (bArr.length == 0) {
            return null;
        }
        return Byte.valueOf(bArr[j6dVar.nextInt(bArr.length)]);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Integer reduceRightIndexedOrNull(@dza int[] iArr, @dza an6<? super Integer, ? super Integer, ? super Integer, Integer> an6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = getLastIndex(iArr);
        if (lastIndex < 0) {
            return null;
        }
        int iIntValue = iArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            iIntValue = an6Var.invoke(Integer.valueOf(i2), Integer.valueOf(iArr[i2]), Integer.valueOf(iIntValue)).intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Integer reduceRightOrNull(@dza int[] iArr, @dza wm6<? super Integer, ? super Integer, Integer> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = getLastIndex(iArr);
        if (lastIndex < 0) {
            return null;
        }
        int iIntValue = iArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            iIntValue = wm6Var.invoke(Integer.valueOf(iArr[i2]), Integer.valueOf(iIntValue)).intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    @k1b
    public static final Byte singleOrNull(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Byte bValueOf = null;
        boolean z = false;
        for (byte b2 : bArr) {
            if (gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                if (z) {
                    return null;
                }
                bValueOf = Byte.valueOf(b2);
                z = true;
            }
        }
        if (z) {
            return bValueOf;
        }
        return null;
    }

    @dza
    public static final List<Double> toMutableList(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d2 : dArr) {
            arrayList.add(Double.valueOf(d2));
        }
        return arrayList;
    }

    public static final boolean any(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int i2 : iArr) {
            if (gm6Var.invoke(Integer.valueOf(i2)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @dza
    public static Iterable<Double> asIterable(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return dArr.length == 0 ? t82.emptyList() : new g(dArr);
    }

    @dza
    public static final yfe<Double> asSequence(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return dArr.length == 0 ? kge.emptySequence() : new p(dArr);
    }

    @dza
    public static final <K, V> Map<K, V> associate(@dza int[] iArr, @dza gm6<? super Integer, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(iArr.length), 16));
        for (int i2 : iArr) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(Integer.valueOf(i2));
            linkedHashMap.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @dza
    public static final <K> Map<K, Integer> associateBy(@dza int[] iArr, @dza gm6<? super Integer, ? extends K> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(iArr.length), 16));
        for (int i2 : iArr) {
            linkedHashMap.put(gm6Var.invoke(Integer.valueOf(i2)), Integer.valueOf(i2));
        }
        return linkedHashMap;
    }

    @dza
    public static final <K, M extends Map<? super K, ? super Double>> M associateByTo(@dza double[] dArr, @dza M m2, @dza gm6<? super Double, ? extends K> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (double d2 : dArr) {
            m2.put(gm6Var.invoke(Double.valueOf(d2)), Double.valueOf(d2));
        }
        return m2;
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M associateTo(@dza double[] dArr, @dza M m2, @dza gm6<? super Double, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (double d2 : dArr) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(Double.valueOf(d2));
            m2.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return m2;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <V, M extends Map<? super Double, ? super V>> M associateWithTo(double[] dArr, M m2, gm6<? super Double, ? extends V> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        for (double d2 : dArr) {
            m2.put(Double.valueOf(d2), gm6Var.invoke(Double.valueOf(d2)));
        }
        return m2;
    }

    public static final int count(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int i2 = 0;
        for (int i3 : iArr) {
            if (gm6Var.invoke(Integer.valueOf(i3)).booleanValue()) {
                i2++;
            }
        }
        return i2;
    }

    @dza
    public static final <K> List<Short> distinctBy(@dza short[] sArr, @dza gm6<? super Short, ? extends K> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (short s2 : sArr) {
            if (hashSet.add(gm6Var.invoke(Short.valueOf(s2)))) {
                arrayList.add(Short.valueOf(s2));
            }
        }
        return arrayList;
    }

    @dza
    public static final List<Double> drop(@dza double[] dArr, int i2) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (i2 >= 0) {
            return takeLast(dArr, y6d.coerceAtLeast(dArr.length - i2, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @dza
    public static final List<Double> dropLast(@dza double[] dArr, int i2) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (i2 >= 0) {
            return take(dArr, y6d.coerceAtLeast(dArr.length - i2, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @dza
    public static final List<Integer> dropLastWhile(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = getLastIndex(iArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Integer.valueOf(iArr[lastIndex])).booleanValue()) {
                return take(iArr, lastIndex + 1);
            }
        }
        return t82.emptyList();
    }

    @dza
    public static final List<Double> filter(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (double d2 : dArr) {
            if (gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                arrayList.add(Double.valueOf(d2));
            }
        }
        return arrayList;
    }

    @dza
    public static final List<Long> filterIndexed(@dza long[] jArr, @dza wm6<? super Integer, ? super Long, Boolean> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = jArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            long j2 = jArr[i2];
            int i4 = i3 + 1;
            if (wm6Var.invoke(Integer.valueOf(i3), Long.valueOf(j2)).booleanValue()) {
                arrayList.add(Long.valueOf(j2));
            }
            i2++;
            i3 = i4;
        }
        return arrayList;
    }

    @dza
    public static final <C extends Collection<? super Double>> C filterIndexedTo(@dza double[] dArr, @dza C c2, @dza wm6<? super Integer, ? super Double, Boolean> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "predicate");
        int length = dArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            double d2 = dArr[i2];
            int i4 = i3 + 1;
            if (wm6Var.invoke(Integer.valueOf(i3), Double.valueOf(d2)).booleanValue()) {
                c2.add(Double.valueOf(d2));
            }
            i2++;
            i3 = i4;
        }
        return c2;
    }

    @dza
    public static final List<Double> filterNot(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (double d2 : dArr) {
            if (!gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                arrayList.add(Double.valueOf(d2));
            }
        }
        return arrayList;
    }

    @bq7
    private static final Long findLast(long[] jArr, gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = jArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                long j2 = jArr[length];
                if (gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                    return Long.valueOf(j2);
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return null;
    }

    public static long first(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (jArr.length != 0) {
            return jArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @k1b
    public static final Integer firstOrNull(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int i2 : iArr) {
            if (gm6Var.invoke(Integer.valueOf(i2)).booleanValue()) {
                return Integer.valueOf(i2);
            }
        }
        return null;
    }

    @dza
    public static final <R> List<R> flatMap(@dza int[] iArr, @dza gm6<? super Integer, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        for (int i2 : iArr) {
            y82.addAll(arrayList, gm6Var.invoke(Integer.valueOf(i2)));
        }
        return arrayList;
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterableTo")
    @nxe(version = "1.4")
    private static final <R, C extends Collection<? super R>> C flatMapIndexedIterableTo(long[] jArr, C c2, wm6<? super Integer, ? super Long, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = jArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(c2, wm6Var.invoke(Integer.valueOf(i3), Long.valueOf(jArr[i2])));
            i2++;
            i3++;
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C flatMapTo(@dza long[] jArr, @dza C c2, @dza gm6<? super Long, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (long j2 : jArr) {
            y82.addAll(c2, gm6Var.invoke(Long.valueOf(j2)));
        }
        return c2;
    }

    public static final <R> R foldRight(@dza double[] dArr, R r2, @dza wm6<? super Double, ? super R, ? extends R> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (int lastIndex = getLastIndex(dArr); lastIndex >= 0; lastIndex--) {
            r2 = wm6Var.invoke(Double.valueOf(dArr[lastIndex]), r2);
        }
        return r2;
    }

    public static final <R> R foldRightIndexed(@dza double[] dArr, R r2, @dza an6<? super Integer, ? super Double, ? super R, ? extends R> an6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        for (int lastIndex = getLastIndex(dArr); lastIndex >= 0; lastIndex--) {
            r2 = an6Var.invoke(Integer.valueOf(lastIndex), Double.valueOf(dArr[lastIndex]), r2);
        }
        return r2;
    }

    @qz3(message = "The function has unclear behavior when searching for NaN or zero values and will be removed soon. Use 'indexOfFirst { it == element }' instead to continue using this behavior, or '.asList().indexOf(element: T)' to get the same search behavior as in a list.", replaceWith = @bkd(expression = "indexOfFirst { it == element }", imports = {}))
    @tz3(errorSince = "1.6", hiddenSince = "1.7", warningSince = "1.4")
    public static final /* synthetic */ int indexOf(float[] fArr, float f2) {
        t08.checkNotNullParameter(fArr, "<this>");
        int length = fArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (f2 == fArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public static final int indexOfFirst(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = dArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (gm6Var.invoke(Double.valueOf(dArr[i2])).booleanValue()) {
                return i2;
            }
        }
        return -1;
    }

    public static final int indexOfLast(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = dArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (gm6Var.invoke(Double.valueOf(dArr[length])).booleanValue()) {
                    return length;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return -1;
    }

    @dza
    public static final Set<Double> intersect(@dza double[] dArr, @dza Iterable<Double> iterable) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Double> mutableSet = toMutableSet(dArr);
        y82.retainAll(mutableSet, iterable);
        return mutableSet;
    }

    public static long last(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (jArr.length != 0) {
            return jArr[getLastIndex(jArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @qz3(message = "The function has unclear behavior when searching for NaN or zero values and will be removed soon. Use 'indexOfLast { it == element }' instead to continue using this behavior, or '.asList().lastIndexOf(element: T)' to get the same search behavior as in a list.", replaceWith = @bkd(expression = "indexOfLast { it == element }", imports = {}))
    @tz3(errorSince = "1.6", hiddenSince = "1.7", warningSince = "1.4")
    public static final /* synthetic */ int lastIndexOf(float[] fArr, float f2) {
        t08.checkNotNullParameter(fArr, "<this>");
        int length = fArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (f2 == fArr[length]) {
                    return length;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return -1;
    }

    @k1b
    public static final Byte lastOrNull(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = bArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i2 = length - 1;
            byte b2 = bArr[length];
            if (gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                return Byte.valueOf(b2);
            }
            if (i2 < 0) {
                return null;
            }
            length = i2;
        }
    }

    @dza
    public static final <R> List<R> map(@dza long[] jArr, @dza gm6<? super Long, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j2 : jArr) {
            arrayList.add(gm6Var.invoke(Long.valueOf(j2)));
        }
        return arrayList;
    }

    @dza
    public static final <R> List<R> mapIndexed(@dza long[] jArr, @dza wm6<? super Integer, ? super Long, ? extends R> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList(jArr.length);
        int length = jArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            arrayList.add(wm6Var.invoke(Integer.valueOf(i3), Long.valueOf(jArr[i2])));
            i2++;
            i3++;
        }
        return arrayList;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapIndexedTo(@dza double[] dArr, @dza C c2, @dza wm6<? super Integer, ? super Double, ? extends R> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = dArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            c2.add(wm6Var.invoke(Integer.valueOf(i3), Double.valueOf(dArr[i2])));
            i2++;
            i3++;
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapTo(@dza double[] dArr, @dza C c2, @dza gm6<? super Double, ? extends R> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (double d2 : dArr) {
            c2.add(gm6Var.invoke(Double.valueOf(d2)));
        }
        return c2;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final double maxOf(short[] sArr, gm6<? super Short, Double> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length != 0) {
            double dDoubleValue = gm6Var.invoke(Short.valueOf(sArr[0])).doubleValue();
            int lastIndex = getLastIndex(sArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(Short.valueOf(sArr[i2])).doubleValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final Double m56maxOfOrNull(short[] sArr, gm6<? super Short, Double> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(Short.valueOf(sArr[0])).doubleValue();
        int lastIndex = getLastIndex(sArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(Short.valueOf(sArr[i2])).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R maxOfWith(short[] sArr, Comparator<? super R> comparator, gm6<? super Short, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length != 0) {
            R rInvoke = gm6Var.invoke(Short.valueOf(sArr[0]));
            int lastIndex = getLastIndex(sArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Short.valueOf(sArr[i2]));
                    if (comparator.compare(rInvoke, rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @nxe(version = "1.4")
    @k1b
    public static final <T extends Comparable<? super T>> T maxOrNull(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                T t2 = tArr[i2];
                if (t.compareTo(t2) < 0) {
                    t = t2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return t;
    }

    @fb8(name = "maxOrThrow")
    @dza
    @nxe(version = "1.7")
    public static final <T extends Comparable<? super T>> T maxOrThrow(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (tArr.length != 0) {
            T t = tArr[0];
            int lastIndex = getLastIndex(tArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    T t2 = tArr[i2];
                    if (t.compareTo(t2) < 0) {
                        t = t2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return t;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "maxWithOrThrow")
    @nxe(version = "1.7")
    public static final short maxWithOrThrow(@dza short[] sArr, @dza Comparator<? super Short> comparator) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (sArr.length != 0) {
            short s2 = sArr[0];
            int lastIndex = getLastIndex(sArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short s3 = sArr[i2];
                    if (comparator.compare(Short.valueOf(s2), Short.valueOf(s3)) < 0) {
                        s2 = s3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return s2;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final double minOf(short[] sArr, gm6<? super Short, Double> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length != 0) {
            double dDoubleValue = gm6Var.invoke(Short.valueOf(sArr[0])).doubleValue();
            int lastIndex = getLastIndex(sArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(Short.valueOf(sArr[i2])).doubleValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final Double m92minOfOrNull(short[] sArr, gm6<? super Short, Double> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(Short.valueOf(sArr[0])).doubleValue();
        int lastIndex = getLastIndex(sArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(Short.valueOf(sArr[i2])).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R minOfWith(short[] sArr, Comparator<? super R> comparator, gm6<? super Short, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length != 0) {
            R rInvoke = gm6Var.invoke(Short.valueOf(sArr[0]));
            int lastIndex = getLastIndex(sArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Short.valueOf(sArr[i2]));
                    if (comparator.compare(rInvoke, rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @nxe(version = "1.4")
    @k1b
    public static final <T extends Comparable<? super T>> T minOrNull(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                T t2 = tArr[i2];
                if (t.compareTo(t2) > 0) {
                    t = t2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return t;
    }

    @fb8(name = "minOrThrow")
    @dza
    @nxe(version = "1.7")
    public static final <T extends Comparable<? super T>> T minOrThrow(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (tArr.length != 0) {
            T t = tArr[0];
            int lastIndex = getLastIndex(tArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    T t2 = tArr[i2];
                    if (t.compareTo(t2) > 0) {
                        t = t2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return t;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minWithOrThrow")
    @nxe(version = "1.7")
    public static final short minWithOrThrow(@dza short[] sArr, @dza Comparator<? super Short> comparator) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (sArr.length != 0) {
            short s2 = sArr[0];
            int lastIndex = getLastIndex(sArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short s3 = sArr[i2];
                    if (comparator.compare(Short.valueOf(s2), Short.valueOf(s3)) > 0) {
                        s2 = s3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return s2;
        }
        throw new NoSuchElementException();
    }

    public static final boolean none(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int i2 : iArr) {
            if (gm6Var.invoke(Integer.valueOf(i2)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @nxe(version = "1.3")
    public static final byte random(@dza byte[] bArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (bArr.length != 0) {
            return bArr[j6dVar.nextInt(bArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final int reduceRight(@dza int[] iArr, @dza wm6<? super Integer, ? super Integer, Integer> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = getLastIndex(iArr);
        if (lastIndex >= 0) {
            int iIntValue = iArr[lastIndex];
            for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
                iIntValue = wm6Var.invoke(Integer.valueOf(iArr[i2]), Integer.valueOf(iIntValue)).intValue();
            }
            return iIntValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final int reduceRightIndexed(@dza int[] iArr, @dza an6<? super Integer, ? super Integer, ? super Integer, Integer> an6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = getLastIndex(iArr);
        if (lastIndex >= 0) {
            int iIntValue = iArr[lastIndex];
            for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
                iIntValue = an6Var.invoke(Integer.valueOf(i2), Integer.valueOf(iArr[i2]), Integer.valueOf(iIntValue)).intValue();
            }
            return iIntValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    @dza
    public static final List<Long> reversed(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (jArr.length == 0) {
            return t82.emptyList();
        }
        List<Long> mutableList = toMutableList(jArr);
        a92.reverse(mutableList);
        return mutableList;
    }

    @dza
    public static int[] reversedArray(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (iArr.length == 0) {
            return iArr;
        }
        int[] iArr2 = new int[iArr.length];
        int lastIndex = getLastIndex(iArr);
        if (lastIndex >= 0) {
            int i2 = 0;
            while (true) {
                iArr2[lastIndex - i2] = iArr[i2];
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return iArr2;
    }

    @bq7
    @nxe(version = "1.4")
    private static final List<Short> runningReduce(short[] sArr, wm6<? super Short, ? super Short, Short> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (sArr.length == 0) {
            return t82.emptyList();
        }
        short sShortValue = sArr[0];
        ArrayList arrayList = new ArrayList(sArr.length);
        arrayList.add(Short.valueOf(sShortValue));
        int length = sArr.length;
        for (int i2 = 1; i2 < length; i2++) {
            sShortValue = wm6Var.invoke(Short.valueOf(sShortValue), Short.valueOf(sArr[i2])).shortValue();
            arrayList.add(Short.valueOf(sShortValue));
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final List<Short> runningReduceIndexed(short[] sArr, an6<? super Integer, ? super Short, ? super Short, Short> an6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (sArr.length == 0) {
            return t82.emptyList();
        }
        short sShortValue = sArr[0];
        ArrayList arrayList = new ArrayList(sArr.length);
        arrayList.add(Short.valueOf(sShortValue));
        int length = sArr.length;
        for (int i2 = 1; i2 < length; i2++) {
            sShortValue = an6Var.invoke(Integer.valueOf(i2), Short.valueOf(sShortValue), Short.valueOf(sArr[i2])).shortValue();
            arrayList.add(Short.valueOf(sShortValue));
        }
        return arrayList;
    }

    public static int single(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        int length = iArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return iArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @dza
    public static final List<Double> slice(@dza double[] dArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? t82.emptyList() : q70.asList(q70.copyOfRange(dArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1));
    }

    @dza
    public static long[] sliceArray(@dza long[] jArr, @dza Collection<Integer> collection) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(collection, "indices");
        long[] jArr2 = new long[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            jArr2[i2] = jArr[it.next().intValue()];
            i2++;
        }
        return jArr2;
    }

    @dza
    public static final double[] sortedArray(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length == 0) {
            return dArr;
        }
        double[] dArrCopyOf = Arrays.copyOf(dArr, dArr.length);
        t08.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
        q70.sort(dArrCopyOf);
        return dArrCopyOf;
    }

    @dza
    public static final double[] sortedArrayDescending(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length == 0) {
            return dArr;
        }
        double[] dArrCopyOf = Arrays.copyOf(dArr, dArr.length);
        t08.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
        sortDescending(dArrCopyOf);
        return dArrCopyOf;
    }

    @dza
    public static final Set<Double> subtract(@dza double[] dArr, @dza Iterable<Double> iterable) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Double> mutableSet = toMutableSet(dArr);
        y82.removeAll(mutableSet, iterable);
        return mutableSet;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final int sumBy(@dza double[] dArr, @dza gm6<? super Double, Integer> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (double d2 : dArr) {
            iIntValue += gm6Var.invoke(Double.valueOf(d2)).intValue();
        }
        return iIntValue;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final double sumByDouble(@dza double[] dArr, @dza gm6<? super Double, Double> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (double d2 : dArr) {
            dDoubleValue += gm6Var.invoke(Double.valueOf(d2)).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfDouble")
    @nxe(version = "1.4")
    private static final double sumOfDouble(double[] dArr, gm6<? super Double, Double> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (double d2 : dArr) {
            dDoubleValue += gm6Var.invoke(Double.valueOf(d2)).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfInt")
    @nxe(version = "1.4")
    private static final int sumOfInt(double[] dArr, gm6<? super Double, Integer> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (double d2 : dArr) {
            iIntValue += gm6Var.invoke(Double.valueOf(d2)).intValue();
        }
        return iIntValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfLong")
    @nxe(version = "1.4")
    private static final long sumOfLong(double[] dArr, gm6<? super Double, Long> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jLongValue = 0;
        for (double d2 : dArr) {
            jLongValue += gm6Var.invoke(Double.valueOf(d2)).longValue();
        }
        return jLongValue;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfUInt")
    @nxe(version = "1.5")
    private static final int sumOfUInt(long[] jArr, gm6<? super Long, qxg> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM4029constructorimpl = qxg.m4029constructorimpl(0);
        for (long j2 : jArr) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(Long.valueOf(j2)).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfULong")
    @nxe(version = "1.5")
    private static final long sumOfULong(long[] jArr, gm6<? super Long, iyg> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jM2347constructorimpl = iyg.m2347constructorimpl(0L);
        for (long j2 : jArr) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + gm6Var.invoke(Long.valueOf(j2)).m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @dza
    public static final List<Integer> takeLastWhile(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = getLastIndex(iArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Integer.valueOf(iArr[lastIndex])).booleanValue()) {
                return drop(iArr, lastIndex + 1);
            }
        }
        return toList(iArr);
    }

    @dza
    public static final List<Integer> takeWhile(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (int i2 : iArr) {
            if (!gm6Var.invoke(Integer.valueOf(i2)).booleanValue()) {
                break;
            }
            arrayList.add(Integer.valueOf(i2));
        }
        return arrayList;
    }

    @dza
    public static final <C extends Collection<? super Double>> C toCollection(@dza double[] dArr, @dza C c2) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        for (double d2 : dArr) {
            c2.add(Double.valueOf(d2));
        }
        return c2;
    }

    @dza
    public static List<Integer> toList(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        int length = iArr.length;
        if (length == 0) {
            return t82.emptyList();
        }
        if (length != 1) {
            return toMutableList(iArr);
        }
        return s82.listOf(Integer.valueOf(iArr[0]));
    }

    @dza
    public static final Set<Integer> toSet(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        int length = iArr.length;
        if (length == 0) {
            return vne.emptySet();
        }
        if (length != 1) {
            return (Set) toCollection(iArr, new LinkedHashSet(og9.mapCapacity(iArr.length)));
        }
        return une.setOf(Integer.valueOf(iArr[0]));
    }

    @dza
    public static final Set<Double> union(@dza double[] dArr, @dza Iterable<Double> iterable) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Double> mutableSet = toMutableSet(dArr);
        y82.addAll(mutableSet, iterable);
        return mutableSet;
    }

    @dza
    public static final <R, V> List<V> zip(@dza long[] jArr, @dza R[] rArr, @dza wm6<? super Long, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(jArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(wm6Var.invoke(Long.valueOf(jArr[i2]), rArr[i2]));
        }
        return arrayList;
    }

    public static final boolean any(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (long j2 : jArr) {
            if (gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <V> Map<Double, V> associateWith(double[] dArr, gm6<? super Double, ? extends V> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(dArr.length), 16));
        for (double d2 : dArr) {
            linkedHashMap.put(Double.valueOf(d2), gm6Var.invoke(Double.valueOf(d2)));
        }
        return linkedHashMap;
    }

    public static final int count(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int i2 = 0;
        for (long j2 : jArr) {
            if (gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                i2++;
            }
        }
        return i2;
    }

    @k1b
    public static final Long firstOrNull(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (long j2 : jArr) {
            if (gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                return Long.valueOf(j2);
            }
        }
        return null;
    }

    @dza
    public static final <A extends Appendable> A joinTo(@dza short[] sArr, @dza A a2, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super Short, ? extends CharSequence> gm6Var) throws IOException {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(a2, "buffer");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        a2.append(charSequence2);
        int i3 = 0;
        for (short s2 : sArr) {
            i3++;
            if (i3 > 1) {
                a2.append(charSequence);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            if (gm6Var != null) {
                a2.append(gm6Var.invoke(Short.valueOf(s2)));
            } else {
                a2.append(String.valueOf((int) s2));
            }
        }
        if (i2 >= 0 && i3 > i2) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    public static final boolean none(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (long j2 : jArr) {
            if (gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Short randomOrNull(@dza short[] sArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (sArr.length == 0) {
            return null;
        }
        return Short.valueOf(sArr[j6dVar.nextInt(sArr.length)]);
    }

    public static final void sortDescending(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length > 1) {
            q70.sort(fArr);
            reverse(fArr);
        }
    }

    @dza
    public static final List<Boolean> toMutableList(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z : zArr) {
            arrayList.add(Boolean.valueOf(z));
        }
        return arrayList;
    }

    public static final boolean any(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (float f2 : fArr) {
            if (gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @dza
    public static final Iterable<Boolean> asIterable(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return zArr.length == 0 ? t82.emptyList() : new h(zArr);
    }

    @dza
    public static final yfe<Boolean> asSequence(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return zArr.length == 0 ? kge.emptySequence() : new q(zArr);
    }

    @dza
    public static final <K, M extends Map<? super K, ? super Boolean>> M associateByTo(@dza boolean[] zArr, @dza M m2, @dza gm6<? super Boolean, ? extends K> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (boolean z : zArr) {
            m2.put(gm6Var.invoke(Boolean.valueOf(z)), Boolean.valueOf(z));
        }
        return m2;
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M associateTo(@dza boolean[] zArr, @dza M m2, @dza gm6<? super Boolean, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (boolean z : zArr) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(Boolean.valueOf(z));
            m2.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return m2;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <V, M extends Map<? super Boolean, ? super V>> M associateWithTo(boolean[] zArr, M m2, gm6<? super Boolean, ? extends V> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        for (boolean z : zArr) {
            m2.put(Boolean.valueOf(z), gm6Var.invoke(Boolean.valueOf(z)));
        }
        return m2;
    }

    public static final int count(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int i2 = 0;
        for (float f2 : fArr) {
            if (gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                i2++;
            }
        }
        return i2;
    }

    @dza
    public static final List<Boolean> drop(@dza boolean[] zArr, int i2) {
        t08.checkNotNullParameter(zArr, "<this>");
        if (i2 >= 0) {
            return takeLast(zArr, y6d.coerceAtLeast(zArr.length - i2, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @dza
    public static final List<Boolean> dropLast(@dza boolean[] zArr, int i2) {
        t08.checkNotNullParameter(zArr, "<this>");
        if (i2 >= 0) {
            return take(zArr, y6d.coerceAtLeast(zArr.length - i2, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @dza
    public static final List<Boolean> filter(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (boolean z : zArr) {
            if (gm6Var.invoke(Boolean.valueOf(z)).booleanValue()) {
                arrayList.add(Boolean.valueOf(z));
            }
        }
        return arrayList;
    }

    @dza
    public static final <C extends Collection<? super Boolean>> C filterIndexedTo(@dza boolean[] zArr, @dza C c2, @dza wm6<? super Integer, ? super Boolean, Boolean> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "predicate");
        int length = zArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            boolean z = zArr[i2];
            int i4 = i3 + 1;
            if (wm6Var.invoke(Integer.valueOf(i3), Boolean.valueOf(z)).booleanValue()) {
                c2.add(Boolean.valueOf(z));
            }
            i2++;
            i3 = i4;
        }
        return c2;
    }

    @dza
    public static final List<Boolean> filterNot(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (boolean z : zArr) {
            if (!gm6Var.invoke(Boolean.valueOf(z)).booleanValue()) {
                arrayList.add(Boolean.valueOf(z));
            }
        }
        return arrayList;
    }

    @k1b
    public static final Float firstOrNull(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (float f2 : fArr) {
            if (gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                return Float.valueOf(f2);
            }
        }
        return null;
    }

    public static final <R> R foldRight(@dza boolean[] zArr, R r2, @dza wm6<? super Boolean, ? super R, ? extends R> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (int lastIndex = getLastIndex(zArr); lastIndex >= 0; lastIndex--) {
            r2 = wm6Var.invoke(Boolean.valueOf(zArr[lastIndex]), r2);
        }
        return r2;
    }

    public static final <R> R foldRightIndexed(@dza boolean[] zArr, R r2, @dza an6<? super Integer, ? super Boolean, ? super R, ? extends R> an6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        for (int lastIndex = getLastIndex(zArr); lastIndex >= 0; lastIndex--) {
            r2 = an6Var.invoke(Integer.valueOf(lastIndex), Boolean.valueOf(zArr[lastIndex]), r2);
        }
        return r2;
    }

    @dza
    public static final <K, M extends Map<? super K, List<Short>>> M groupByTo(@dza short[] sArr, @dza M m2, @dza gm6<? super Short, ? extends K> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (short s2 : sArr) {
            K kInvoke = gm6Var.invoke(Short.valueOf(s2));
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Short.valueOf(s2));
        }
        return m2;
    }

    @qz3(message = "The function has unclear behavior when searching for NaN or zero values and will be removed soon. Use 'indexOfFirst { it == element }' instead to continue using this behavior, or '.asList().indexOf(element: T)' to get the same search behavior as in a list.", replaceWith = @bkd(expression = "indexOfFirst { it == element }", imports = {}))
    @tz3(errorSince = "1.6", hiddenSince = "1.7", warningSince = "1.4")
    public static final /* synthetic */ int indexOf(double[] dArr, double d2) {
        t08.checkNotNullParameter(dArr, "<this>");
        int length = dArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (d2 == dArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public static final int indexOfFirst(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = zArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (gm6Var.invoke(Boolean.valueOf(zArr[i2])).booleanValue()) {
                return i2;
            }
        }
        return -1;
    }

    public static final int indexOfLast(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = zArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (gm6Var.invoke(Boolean.valueOf(zArr[length])).booleanValue()) {
                    return length;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return -1;
    }

    @dza
    public static final Set<Boolean> intersect(@dza boolean[] zArr, @dza Iterable<Boolean> iterable) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Boolean> mutableSet = toMutableSet(zArr);
        y82.retainAll(mutableSet, iterable);
        return mutableSet;
    }

    @qz3(message = "The function has unclear behavior when searching for NaN or zero values and will be removed soon. Use 'indexOfLast { it == element }' instead to continue using this behavior, or '.asList().lastIndexOf(element: T)' to get the same search behavior as in a list.", replaceWith = @bkd(expression = "indexOfLast { it == element }", imports = {}))
    @tz3(errorSince = "1.6", hiddenSince = "1.7", warningSince = "1.4")
    public static final /* synthetic */ int lastIndexOf(double[] dArr, double d2) {
        t08.checkNotNullParameter(dArr, "<this>");
        int length = dArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (d2 == dArr[length]) {
                    return length;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return -1;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapIndexedTo(@dza boolean[] zArr, @dza C c2, @dza wm6<? super Integer, ? super Boolean, ? extends R> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = zArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            c2.add(wm6Var.invoke(Integer.valueOf(i3), Boolean.valueOf(zArr[i2])));
            i2++;
            i3++;
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapTo(@dza boolean[] zArr, @dza C c2, @dza gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (boolean z : zArr) {
            c2.add(gm6Var.invoke(Boolean.valueOf(z)));
        }
        return c2;
    }

    public static final boolean none(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (float f2 : fArr) {
            if (gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @dza
    public static final zvb<List<Short>, List<Short>> partition(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (short s2 : sArr) {
            if (gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                arrayList.add(Short.valueOf(s2));
            } else {
                arrayList2.add(Short.valueOf(s2));
            }
        }
        return new zvb<>(arrayList, arrayList2);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Integer reduceIndexedOrNull(@dza int[] iArr, @dza an6<? super Integer, ? super Integer, ? super Integer, Integer> an6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (iArr.length == 0) {
            return null;
        }
        int iIntValue = iArr[0];
        int lastIndex = getLastIndex(iArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                iIntValue = an6Var.invoke(Integer.valueOf(i2), Integer.valueOf(iIntValue), Integer.valueOf(iArr[i2])).intValue();
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Integer.valueOf(iIntValue);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Integer reduceOrNull(@dza int[] iArr, @dza wm6<? super Integer, ? super Integer, Integer> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (iArr.length == 0) {
            return null;
        }
        int iIntValue = iArr[0];
        int lastIndex = getLastIndex(iArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                iIntValue = wm6Var.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iArr[i2])).intValue();
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Integer.valueOf(iIntValue);
    }

    @nxe(version = "1.4")
    public static final void shuffle(@dza byte[] bArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        for (int lastIndex = getLastIndex(bArr); lastIndex > 0; lastIndex--) {
            int iNextInt = j6dVar.nextInt(lastIndex + 1);
            byte b2 = bArr[lastIndex];
            bArr[lastIndex] = bArr[iNextInt];
            bArr[iNextInt] = b2;
        }
    }

    @k1b
    public static final Short singleOrNull(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Short shValueOf = null;
        boolean z = false;
        for (short s2 : sArr) {
            if (gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                if (z) {
                    return null;
                }
                shValueOf = Short.valueOf(s2);
                z = true;
            }
        }
        if (z) {
            return shValueOf;
        }
        return null;
    }

    @dza
    public static final List<Boolean> slice(@dza boolean[] zArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? t82.emptyList() : q70.asList(q70.copyOfRange(zArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1));
    }

    @dza
    public static final char[] sortedArray(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (cArr.length == 0) {
            return cArr;
        }
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length);
        t08.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
        q70.sort(cArrCopyOf);
        return cArrCopyOf;
    }

    @dza
    public static final char[] sortedArrayDescending(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (cArr.length == 0) {
            return cArr;
        }
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length);
        t08.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
        sortDescending(cArrCopyOf);
        return cArrCopyOf;
    }

    @dza
    public static final Set<Boolean> subtract(@dza boolean[] zArr, @dza Iterable<Boolean> iterable) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Boolean> mutableSet = toMutableSet(zArr);
        y82.removeAll(mutableSet, iterable);
        return mutableSet;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final int sumBy(@dza boolean[] zArr, @dza gm6<? super Boolean, Integer> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (boolean z : zArr) {
            iIntValue += gm6Var.invoke(Boolean.valueOf(z)).intValue();
        }
        return iIntValue;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final double sumByDouble(@dza boolean[] zArr, @dza gm6<? super Boolean, Double> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (boolean z : zArr) {
            dDoubleValue += gm6Var.invoke(Boolean.valueOf(z)).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfDouble")
    @nxe(version = "1.4")
    private static final double sumOfDouble(boolean[] zArr, gm6<? super Boolean, Double> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (boolean z : zArr) {
            dDoubleValue += gm6Var.invoke(Boolean.valueOf(z)).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfInt")
    @nxe(version = "1.4")
    private static final int sumOfInt(boolean[] zArr, gm6<? super Boolean, Integer> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (boolean z : zArr) {
            iIntValue += gm6Var.invoke(Boolean.valueOf(z)).intValue();
        }
        return iIntValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfLong")
    @nxe(version = "1.4")
    private static final long sumOfLong(boolean[] zArr, gm6<? super Boolean, Long> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jLongValue = 0;
        for (boolean z : zArr) {
            jLongValue += gm6Var.invoke(Boolean.valueOf(z)).longValue();
        }
        return jLongValue;
    }

    @dza
    public static final List<Short> take(@dza short[] sArr, int i2) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t82.emptyList();
        }
        if (i2 >= sArr.length) {
            return toList(sArr);
        }
        if (i2 == 1) {
            return s82.listOf(Short.valueOf(sArr[0]));
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        for (short s2 : sArr) {
            arrayList.add(Short.valueOf(s2));
            i3++;
            if (i3 == i2) {
                break;
            }
        }
        return arrayList;
    }

    @dza
    public static final List<Short> takeLast(@dza short[] sArr, int i2) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t82.emptyList();
        }
        int length = sArr.length;
        if (i2 >= length) {
            return toList(sArr);
        }
        if (i2 == 1) {
            return s82.listOf(Short.valueOf(sArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = length - i2; i3 < length; i3++) {
            arrayList.add(Short.valueOf(sArr[i3]));
        }
        return arrayList;
    }

    @dza
    public static final <C extends Collection<? super Boolean>> C toCollection(@dza boolean[] zArr, @dza C c2) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        for (boolean z : zArr) {
            c2.add(Boolean.valueOf(z));
        }
        return c2;
    }

    @dza
    public static final Set<Boolean> union(@dza boolean[] zArr, @dza Iterable<Boolean> iterable) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Boolean> mutableSet = toMutableSet(zArr);
        y82.addAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final boolean any(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (double d2 : dArr) {
            if (gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <V> Map<Boolean, V> associateWith(boolean[] zArr, gm6<? super Boolean, ? extends V> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(zArr.length), 16));
        for (boolean z : zArr) {
            linkedHashMap.put(Boolean.valueOf(z), gm6Var.invoke(Boolean.valueOf(z)));
        }
        return linkedHashMap;
    }

    public static final int count(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int i2 = 0;
        for (double d2 : dArr) {
            if (gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                i2++;
            }
        }
        return i2;
    }

    @dza
    public static final List<Integer> dropWhile(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (int i2 : iArr) {
            if (z) {
                arrayList.add(Integer.valueOf(i2));
            } else if (!gm6Var.invoke(Integer.valueOf(i2)).booleanValue()) {
                arrayList.add(Integer.valueOf(i2));
                z = true;
            }
        }
        return arrayList;
    }

    @dza
    public static final List<Float> filterIndexed(@dza float[] fArr, @dza wm6<? super Integer, ? super Float, Boolean> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = fArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            float f2 = fArr[i2];
            int i4 = i3 + 1;
            if (wm6Var.invoke(Integer.valueOf(i3), Float.valueOf(f2)).booleanValue()) {
                arrayList.add(Float.valueOf(f2));
            }
            i2++;
            i3 = i4;
        }
        return arrayList;
    }

    @bq7
    private static final Float findLast(float[] fArr, gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = fArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                float f2 = fArr[length];
                if (gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                    return Float.valueOf(f2);
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return null;
    }

    public static final float first(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length != 0) {
            return fArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @k1b
    public static final Double firstOrNull(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (double d2 : dArr) {
            if (gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                return Double.valueOf(d2);
            }
        }
        return null;
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterableTo")
    @nxe(version = "1.4")
    private static final <R, C extends Collection<? super R>> C flatMapIndexedIterableTo(float[] fArr, C c2, wm6<? super Integer, ? super Float, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = fArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(c2, wm6Var.invoke(Integer.valueOf(i3), Float.valueOf(fArr[i2])));
            i2++;
            i3++;
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C flatMapTo(@dza float[] fArr, @dza C c2, @dza gm6<? super Float, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (float f2 : fArr) {
            y82.addAll(c2, gm6Var.invoke(Float.valueOf(f2)));
        }
        return c2;
    }

    public static final float last(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length != 0) {
            return fArr[getLastIndex(fArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @k1b
    public static final Short lastOrNull(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = sArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i2 = length - 1;
            short s2 = sArr[length];
            if (gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                return Short.valueOf(s2);
            }
            if (i2 < 0) {
                return null;
            }
            length = i2;
        }
    }

    @dza
    public static final <R> List<R> map(@dza float[] fArr, @dza gm6<? super Float, ? extends R> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f2 : fArr) {
            arrayList.add(gm6Var.invoke(Float.valueOf(f2)));
        }
        return arrayList;
    }

    @dza
    public static final <R> List<R> mapIndexed(@dza float[] fArr, @dza wm6<? super Integer, ? super Float, ? extends R> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList(fArr.length);
        int length = fArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            arrayList.add(wm6Var.invoke(Integer.valueOf(i3), Float.valueOf(fArr[i2])));
            i2++;
            i3++;
        }
        return arrayList;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R maxOfWithOrNull(int[] iArr, Comparator<? super R> comparator, gm6<? super Integer, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Integer.valueOf(iArr[0]));
        int lastIndex = getLastIndex(iArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Integer.valueOf(iArr[i2]));
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R minOfWithOrNull(int[] iArr, Comparator<? super R> comparator, gm6<? super Integer, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Integer.valueOf(iArr[0]));
        int lastIndex = getLastIndex(iArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Integer.valueOf(iArr[i2]));
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    public static final boolean none(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (double d2 : dArr) {
            if (gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @nxe(version = "1.3")
    public static final short random(@dza short[] sArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (sArr.length != 0) {
            return sArr[j6dVar.nextInt(sArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @nxe(version = "1.4")
    @k1b
    public static final Integer randomOrNull(@dza int[] iArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (iArr.length == 0) {
            return null;
        }
        return Integer.valueOf(iArr[j6dVar.nextInt(iArr.length)]);
    }

    public static final int reduce(@dza int[] iArr, @dza wm6<? super Integer, ? super Integer, Integer> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (iArr.length != 0) {
            int iIntValue = iArr[0];
            int lastIndex = getLastIndex(iArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    iIntValue = wm6Var.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iArr[i2])).intValue();
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return iIntValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final int reduceIndexed(@dza int[] iArr, @dza an6<? super Integer, ? super Integer, ? super Integer, Integer> an6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (iArr.length != 0) {
            int iIntValue = iArr[0];
            int lastIndex = getLastIndex(iArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    iIntValue = an6Var.invoke(Integer.valueOf(i2), Integer.valueOf(iIntValue), Integer.valueOf(iArr[i2])).intValue();
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return iIntValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    @nxe(version = "1.4")
    @k1b
    public static final Long reduceRightIndexedOrNull(@dza long[] jArr, @dza an6<? super Integer, ? super Long, ? super Long, Long> an6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = getLastIndex(jArr);
        if (lastIndex < 0) {
            return null;
        }
        long jLongValue = jArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            jLongValue = an6Var.invoke(Integer.valueOf(i2), Long.valueOf(jArr[i2]), Long.valueOf(jLongValue)).longValue();
        }
        return Long.valueOf(jLongValue);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Long reduceRightOrNull(@dza long[] jArr, @dza wm6<? super Long, ? super Long, Long> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = getLastIndex(jArr);
        if (lastIndex < 0) {
            return null;
        }
        long jLongValue = jArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            jLongValue = wm6Var.invoke(Long.valueOf(jArr[i2]), Long.valueOf(jLongValue)).longValue();
        }
        return Long.valueOf(jLongValue);
    }

    public static void reverse(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        int length = (iArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int lastIndex = getLastIndex(iArr);
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            int i3 = iArr[i2];
            iArr[i2] = iArr[lastIndex];
            iArr[lastIndex] = i3;
            lastIndex--;
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    @dza
    public static final List<Float> reversed(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length == 0) {
            return t82.emptyList();
        }
        List<Float> mutableList = toMutableList(fArr);
        a92.reverse(mutableList);
        return mutableList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> runningFold(int[] iArr, R r2, wm6<? super R, ? super Integer, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (iArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(iArr.length + 1);
        arrayList.add(r2);
        for (int i2 : iArr) {
            r2 = wm6Var.invoke(r2, Integer.valueOf(i2));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> runningFoldIndexed(int[] iArr, R r2, an6<? super Integer, ? super R, ? super Integer, ? extends R> an6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (iArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(iArr.length + 1);
        arrayList.add(r2);
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, Integer.valueOf(iArr[i2]));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @dza
    public static final float[] sliceArray(@dza float[] fArr, @dza Collection<Integer> collection) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(collection, "indices");
        float[] fArr2 = new float[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            fArr2[i2] = fArr[it.next().intValue()];
            i2++;
        }
        return fArr2;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfUInt")
    @nxe(version = "1.5")
    private static final int sumOfUInt(float[] fArr, gm6<? super Float, qxg> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM4029constructorimpl = qxg.m4029constructorimpl(0);
        for (float f2 : fArr) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(Float.valueOf(f2)).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfULong")
    @nxe(version = "1.5")
    private static final long sumOfULong(float[] fArr, gm6<? super Float, iyg> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jM2347constructorimpl = iyg.m2347constructorimpl(0L);
        for (float f2 : fArr) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + gm6Var.invoke(Float.valueOf(f2)).m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @dza
    public static final List<Character> toMutableList(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c2 : cArr) {
            arrayList.add(Character.valueOf(c2));
        }
        return arrayList;
    }

    @dza
    public static final <R, V> List<V> zip(@dza float[] fArr, @dza R[] rArr, @dza wm6<? super Float, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(fArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(wm6Var.invoke(Float.valueOf(fArr[i2]), rArr[i2]));
        }
        return arrayList;
    }

    public static final boolean any(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (boolean z : zArr) {
            if (gm6Var.invoke(Boolean.valueOf(z)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @dza
    public static final Iterable<Character> asIterable(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return cArr.length == 0 ? t82.emptyList() : new i(cArr);
    }

    @dza
    public static final yfe<Character> asSequence(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return cArr.length == 0 ? kge.emptySequence() : new r(cArr);
    }

    @dza
    public static final <K, V> Map<K, V> associate(@dza long[] jArr, @dza gm6<? super Long, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(jArr.length), 16));
        for (long j2 : jArr) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(Long.valueOf(j2));
            linkedHashMap.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @dza
    public static final <K> Map<K, Long> associateBy(@dza long[] jArr, @dza gm6<? super Long, ? extends K> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(jArr.length), 16));
        for (long j2 : jArr) {
            linkedHashMap.put(gm6Var.invoke(Long.valueOf(j2)), Long.valueOf(j2));
        }
        return linkedHashMap;
    }

    @dza
    public static final <K, M extends Map<? super K, ? super Character>> M associateByTo(@dza char[] cArr, @dza M m2, @dza gm6<? super Character, ? extends K> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (char c2 : cArr) {
            m2.put(gm6Var.invoke(Character.valueOf(c2)), Character.valueOf(c2));
        }
        return m2;
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M associateTo(@dza char[] cArr, @dza M m2, @dza gm6<? super Character, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (char c2 : cArr) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(Character.valueOf(c2));
            m2.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return m2;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <V, M extends Map<? super Character, ? super V>> M associateWithTo(char[] cArr, M m2, gm6<? super Character, ? extends V> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        for (char c2 : cArr) {
            m2.put(Character.valueOf(c2), gm6Var.invoke(Character.valueOf(c2)));
        }
        return m2;
    }

    public static final int count(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int i2 = 0;
        for (boolean z : zArr) {
            if (gm6Var.invoke(Boolean.valueOf(z)).booleanValue()) {
                i2++;
            }
        }
        return i2;
    }

    @dza
    public static final List<Character> drop(@dza char[] cArr, int i2) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (i2 >= 0) {
            return takeLast(cArr, y6d.coerceAtLeast(cArr.length - i2, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @dza
    public static final List<Character> dropLast(@dza char[] cArr, int i2) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (i2 >= 0) {
            return take(cArr, y6d.coerceAtLeast(cArr.length - i2, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @dza
    public static final List<Long> dropLastWhile(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = getLastIndex(jArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Long.valueOf(jArr[lastIndex])).booleanValue()) {
                return take(jArr, lastIndex + 1);
            }
        }
        return t82.emptyList();
    }

    @dza
    public static final List<Character> filter(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (char c2 : cArr) {
            if (gm6Var.invoke(Character.valueOf(c2)).booleanValue()) {
                arrayList.add(Character.valueOf(c2));
            }
        }
        return arrayList;
    }

    @dza
    public static final <C extends Collection<? super Character>> C filterIndexedTo(@dza char[] cArr, @dza C c2, @dza wm6<? super Integer, ? super Character, Boolean> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "predicate");
        int length = cArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            char c3 = cArr[i2];
            int i4 = i3 + 1;
            if (wm6Var.invoke(Integer.valueOf(i3), Character.valueOf(c3)).booleanValue()) {
                c2.add(Character.valueOf(c3));
            }
            i2++;
            i3 = i4;
        }
        return c2;
    }

    @dza
    public static final List<Character> filterNot(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (char c2 : cArr) {
            if (!gm6Var.invoke(Character.valueOf(c2)).booleanValue()) {
                arrayList.add(Character.valueOf(c2));
            }
        }
        return arrayList;
    }

    @k1b
    public static final Boolean firstOrNull(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (boolean z : zArr) {
            if (gm6Var.invoke(Boolean.valueOf(z)).booleanValue()) {
                return Boolean.valueOf(z);
            }
        }
        return null;
    }

    @dza
    public static final <R> List<R> flatMap(@dza long[] jArr, @dza gm6<? super Long, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        for (long j2 : jArr) {
            y82.addAll(arrayList, gm6Var.invoke(Long.valueOf(j2)));
        }
        return arrayList;
    }

    public static final <R> R foldRight(@dza char[] cArr, R r2, @dza wm6<? super Character, ? super R, ? extends R> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (int lastIndex = getLastIndex(cArr); lastIndex >= 0; lastIndex--) {
            r2 = wm6Var.invoke(Character.valueOf(cArr[lastIndex]), r2);
        }
        return r2;
    }

    public static final <R> R foldRightIndexed(@dza char[] cArr, R r2, @dza an6<? super Integer, ? super Character, ? super R, ? extends R> an6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        for (int lastIndex = getLastIndex(cArr); lastIndex >= 0; lastIndex--) {
            r2 = an6Var.invoke(Integer.valueOf(lastIndex), Character.valueOf(cArr[lastIndex]), r2);
        }
        return r2;
    }

    @dza
    public static final <K> Map<K, List<Short>> groupBy(@dza short[] sArr, @dza gm6<? super Short, ? extends K> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (short s2 : sArr) {
            K kInvoke = gm6Var.invoke(Short.valueOf(s2));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Short.valueOf(s2));
        }
        return linkedHashMap;
    }

    public static final int indexOf(@dza boolean[] zArr, boolean z) {
        t08.checkNotNullParameter(zArr, "<this>");
        int length = zArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (z == zArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public static final int indexOfFirst(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = cArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (gm6Var.invoke(Character.valueOf(cArr[i2])).booleanValue()) {
                return i2;
            }
        }
        return -1;
    }

    public static final int indexOfLast(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = cArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (gm6Var.invoke(Character.valueOf(cArr[length])).booleanValue()) {
                    return length;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return -1;
    }

    @dza
    public static final Set<Character> intersect(@dza char[] cArr, @dza Iterable<Character> iterable) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Character> mutableSet = toMutableSet(cArr);
        y82.retainAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final int lastIndexOf(@dza boolean[] zArr, boolean z) {
        t08.checkNotNullParameter(zArr, "<this>");
        int length = zArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (z == zArr[length]) {
                    return length;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return -1;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapIndexedTo(@dza char[] cArr, @dza C c2, @dza wm6<? super Integer, ? super Character, ? extends R> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = cArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            c2.add(wm6Var.invoke(Integer.valueOf(i3), Character.valueOf(cArr[i2])));
            i2++;
            i3++;
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapTo(@dza char[] cArr, @dza C c2, @dza gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (char c3 : cArr) {
            c2.add(gm6Var.invoke(Character.valueOf(c3)));
        }
        return c2;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <R extends Comparable<? super R>> Short maxByOrNull(@dza short[] sArr, @dza gm6<? super Short, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length == 0) {
            return null;
        }
        short s2 = sArr[0];
        int lastIndex = getLastIndex(sArr);
        if (lastIndex == 0) {
            return Short.valueOf(s2);
        }
        R rInvoke = gm6Var.invoke(Short.valueOf(s2));
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s3 = sArr[i2];
                R rInvoke2 = gm6Var.invoke(Short.valueOf(s3));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    s2 = s3;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Short.valueOf(s2);
    }

    @fb8(name = "maxByOrThrow")
    @nxe(version = "1.7")
    public static final <R extends Comparable<? super R>> short maxByOrThrow(@dza short[] sArr, @dza gm6<? super Short, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length != 0) {
            short s2 = sArr[0];
            int lastIndex = getLastIndex(sArr);
            if (lastIndex == 0) {
                return s2;
            }
            R rInvoke = gm6Var.invoke(Short.valueOf(s2));
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short s3 = sArr[i2];
                    R rInvoke2 = gm6Var.invoke(Short.valueOf(s3));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        s2 = s3;
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return s2;
        }
        throw new NoSuchElementException();
    }

    @nxe(version = "1.4")
    @k1b
    public static final <R extends Comparable<? super R>> Short minByOrNull(@dza short[] sArr, @dza gm6<? super Short, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length == 0) {
            return null;
        }
        short s2 = sArr[0];
        int lastIndex = getLastIndex(sArr);
        if (lastIndex == 0) {
            return Short.valueOf(s2);
        }
        R rInvoke = gm6Var.invoke(Short.valueOf(s2));
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s3 = sArr[i2];
                R rInvoke2 = gm6Var.invoke(Short.valueOf(s3));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    s2 = s3;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Short.valueOf(s2);
    }

    @fb8(name = "minByOrThrow")
    @nxe(version = "1.7")
    public static final <R extends Comparable<? super R>> short minByOrThrow(@dza short[] sArr, @dza gm6<? super Short, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length != 0) {
            short s2 = sArr[0];
            int lastIndex = getLastIndex(sArr);
            if (lastIndex == 0) {
                return s2;
            }
            R rInvoke = gm6Var.invoke(Short.valueOf(s2));
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short s3 = sArr[i2];
                    R rInvoke2 = gm6Var.invoke(Short.valueOf(s3));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        s2 = s3;
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return s2;
        }
        throw new NoSuchElementException();
    }

    public static final boolean none(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (boolean z : zArr) {
            if (gm6Var.invoke(Boolean.valueOf(z)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final long reduceRight(@dza long[] jArr, @dza wm6<? super Long, ? super Long, Long> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = getLastIndex(jArr);
        if (lastIndex >= 0) {
            long jLongValue = jArr[lastIndex];
            for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
                jLongValue = wm6Var.invoke(Long.valueOf(jArr[i2]), Long.valueOf(jLongValue)).longValue();
            }
            return jLongValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final long reduceRightIndexed(@dza long[] jArr, @dza an6<? super Integer, ? super Long, ? super Long, Long> an6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = getLastIndex(jArr);
        if (lastIndex >= 0) {
            long jLongValue = jArr[lastIndex];
            for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
                jLongValue = an6Var.invoke(Integer.valueOf(i2), Long.valueOf(jArr[i2]), Long.valueOf(jLongValue)).longValue();
            }
            return jLongValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    @dza
    public static long[] reversedArray(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (jArr.length == 0) {
            return jArr;
        }
        long[] jArr2 = new long[jArr.length];
        int lastIndex = getLastIndex(jArr);
        if (lastIndex >= 0) {
            int i2 = 0;
            while (true) {
                jArr2[lastIndex - i2] = jArr[i2];
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return jArr2;
    }

    public static long single(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        int length = jArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return jArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @dza
    public static final List<Character> slice(@dza char[] cArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? t82.emptyList() : q70.asList(q70.copyOfRange(cArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1));
    }

    public static final void sortDescending(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length > 1) {
            q70.sort(dArr);
            reverse(dArr);
        }
    }

    @dza
    public static final Set<Character> subtract(@dza char[] cArr, @dza Iterable<Character> iterable) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Character> mutableSet = toMutableSet(cArr);
        y82.removeAll(mutableSet, iterable);
        return mutableSet;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final int sumBy(@dza char[] cArr, @dza gm6<? super Character, Integer> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (char c2 : cArr) {
            iIntValue += gm6Var.invoke(Character.valueOf(c2)).intValue();
        }
        return iIntValue;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final double sumByDouble(@dza char[] cArr, @dza gm6<? super Character, Double> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (char c2 : cArr) {
            dDoubleValue += gm6Var.invoke(Character.valueOf(c2)).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfDouble")
    @nxe(version = "1.4")
    private static final double sumOfDouble(char[] cArr, gm6<? super Character, Double> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (char c2 : cArr) {
            dDoubleValue += gm6Var.invoke(Character.valueOf(c2)).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfInt")
    @nxe(version = "1.4")
    private static final int sumOfInt(char[] cArr, gm6<? super Character, Integer> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (char c2 : cArr) {
            iIntValue += gm6Var.invoke(Character.valueOf(c2)).intValue();
        }
        return iIntValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfLong")
    @nxe(version = "1.4")
    private static final long sumOfLong(char[] cArr, gm6<? super Character, Long> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jLongValue = 0;
        for (char c2 : cArr) {
            jLongValue += gm6Var.invoke(Character.valueOf(c2)).longValue();
        }
        return jLongValue;
    }

    @dza
    public static final List<Long> takeLastWhile(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = getLastIndex(jArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Long.valueOf(jArr[lastIndex])).booleanValue()) {
                return drop(jArr, lastIndex + 1);
            }
        }
        return toList(jArr);
    }

    @dza
    public static final List<Long> takeWhile(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (long j2 : jArr) {
            if (!gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                break;
            }
            arrayList.add(Long.valueOf(j2));
        }
        return arrayList;
    }

    @dza
    public static final <C extends Collection<? super Character>> C toCollection(@dza char[] cArr, @dza C c2) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        for (char c3 : cArr) {
            c2.add(Character.valueOf(c3));
        }
        return c2;
    }

    @dza
    public static List<Long> toList(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        int length = jArr.length;
        if (length == 0) {
            return t82.emptyList();
        }
        if (length != 1) {
            return toMutableList(jArr);
        }
        return s82.listOf(Long.valueOf(jArr[0]));
    }

    @dza
    public static final Set<Long> toSet(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        int length = jArr.length;
        if (length == 0) {
            return vne.emptySet();
        }
        if (length != 1) {
            return (Set) toCollection(jArr, new LinkedHashSet(og9.mapCapacity(jArr.length)));
        }
        return une.setOf(Long.valueOf(jArr[0]));
    }

    @dza
    public static final Set<Character> union(@dza char[] cArr, @dza Iterable<Character> iterable) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        Set<Character> mutableSet = toMutableSet(cArr);
        y82.addAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final boolean any(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (char c2 : cArr) {
            if (gm6Var.invoke(Character.valueOf(c2)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <V> Map<Character, V> associateWith(char[] cArr, gm6<? super Character, ? extends V> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(y6d.coerceAtMost(cArr.length, 128)), 16));
        for (char c2 : cArr) {
            linkedHashMap.put(Character.valueOf(c2), gm6Var.invoke(Character.valueOf(c2)));
        }
        return linkedHashMap;
    }

    public static final int count(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int i2 = 0;
        for (char c2 : cArr) {
            if (gm6Var.invoke(Character.valueOf(c2)).booleanValue()) {
                i2++;
            }
        }
        return i2;
    }

    @k1b
    public static final Character firstOrNull(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (char c2 : cArr) {
            if (gm6Var.invoke(Character.valueOf(c2)).booleanValue()) {
                return Character.valueOf(c2);
            }
        }
        return null;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Byte maxOrNull(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (bArr.length == 0) {
            return null;
        }
        byte b2 = bArr[0];
        int lastIndex = getLastIndex(bArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte b3 = bArr[i2];
                if (b2 < b3) {
                    b2 = b3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Byte.valueOf(b2);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Integer maxWithOrNull(@dza int[] iArr, @dza Comparator<? super Integer> comparator) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (iArr.length == 0) {
            return null;
        }
        int i2 = iArr[0];
        int lastIndex = getLastIndex(iArr);
        int i3 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int i4 = iArr[i3];
                if (comparator.compare(Integer.valueOf(i2), Integer.valueOf(i4)) < 0) {
                    i2 = i4;
                }
                if (i3 == lastIndex) {
                    break;
                }
                i3++;
            }
        }
        return Integer.valueOf(i2);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Byte minOrNull(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (bArr.length == 0) {
            return null;
        }
        byte b2 = bArr[0];
        int lastIndex = getLastIndex(bArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte b3 = bArr[i2];
                if (b2 > b3) {
                    b2 = b3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Byte.valueOf(b2);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Integer minWithOrNull(@dza int[] iArr, @dza Comparator<? super Integer> comparator) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (iArr.length == 0) {
            return null;
        }
        int i2 = iArr[0];
        int lastIndex = getLastIndex(iArr);
        int i3 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int i4 = iArr[i3];
                if (comparator.compare(Integer.valueOf(i2), Integer.valueOf(i4)) > 0) {
                    i2 = i4;
                }
                if (i3 == lastIndex) {
                    break;
                }
                i3++;
            }
        }
        return Integer.valueOf(i2);
    }

    public static final boolean none(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (char c2 : cArr) {
            if (gm6Var.invoke(Character.valueOf(c2)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Long randomOrNull(@dza long[] jArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (jArr.length == 0) {
            return null;
        }
        return Long.valueOf(jArr[j6dVar.nextInt(jArr.length)]);
    }

    @k1b
    public static final Integer singleOrNull(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Integer numValueOf = null;
        boolean z = false;
        for (int i2 : iArr) {
            if (gm6Var.invoke(Integer.valueOf(i2)).booleanValue()) {
                if (z) {
                    return null;
                }
                numValueOf = Integer.valueOf(i2);
                z = true;
            }
        }
        if (z) {
            return numValueOf;
        }
        return null;
    }

    @dza
    public static final <T, K, V, M extends Map<? super K, ? super V>> M associateByTo(@dza T[] tArr, @dza M m2, @dza gm6<? super T, ? extends K> gm6Var, @dza gm6<? super T, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (T t : tArr) {
            m2.put(gm6Var.invoke(t), gm6Var2.invoke(t));
        }
        return m2;
    }

    @dza
    public static final <K> List<Integer> distinctBy(@dza int[] iArr, @dza gm6<? super Integer, ? extends K> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (int i2 : iArr) {
            if (hashSet.add(gm6Var.invoke(Integer.valueOf(i2)))) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        return arrayList;
    }

    @dza
    public static final List<Double> filterIndexed(@dza double[] dArr, @dza wm6<? super Integer, ? super Double, Boolean> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = dArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            double d2 = dArr[i2];
            int i4 = i3 + 1;
            if (wm6Var.invoke(Integer.valueOf(i3), Double.valueOf(d2)).booleanValue()) {
                arrayList.add(Double.valueOf(d2));
            }
            i2++;
            i3 = i4;
        }
        return arrayList;
    }

    @bq7
    private static final Double findLast(double[] dArr, gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = dArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                double d2 = dArr[length];
                if (gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                    return Double.valueOf(d2);
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return null;
    }

    public static final double first(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length != 0) {
            return dArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterableTo")
    @nxe(version = "1.4")
    private static final <R, C extends Collection<? super R>> C flatMapIndexedIterableTo(double[] dArr, C c2, wm6<? super Integer, ? super Double, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = dArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(c2, wm6Var.invoke(Integer.valueOf(i3), Double.valueOf(dArr[i2])));
            i2++;
            i3++;
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C flatMapTo(@dza double[] dArr, @dza C c2, @dza gm6<? super Double, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (double d2 : dArr) {
            y82.addAll(c2, gm6Var.invoke(Double.valueOf(d2)));
        }
        return c2;
    }

    public static final int indexOf(@dza char[] cArr, char c2) {
        t08.checkNotNullParameter(cArr, "<this>");
        int length = cArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (c2 == cArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public static final double last(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length != 0) {
            return dArr[getLastIndex(dArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final int lastIndexOf(@dza char[] cArr, char c2) {
        t08.checkNotNullParameter(cArr, "<this>");
        int length = cArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (c2 == cArr[length]) {
                    return length;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return -1;
    }

    @k1b
    public static final Integer lastOrNull(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = iArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i2 = length - 1;
            int i3 = iArr[length];
            if (gm6Var.invoke(Integer.valueOf(i3)).booleanValue()) {
                return Integer.valueOf(i3);
            }
            if (i2 < 0) {
                return null;
            }
            length = i2;
        }
    }

    @dza
    public static final <R> List<R> map(@dza double[] dArr, @dza gm6<? super Double, ? extends R> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d2 : dArr) {
            arrayList.add(gm6Var.invoke(Double.valueOf(d2)));
        }
        return arrayList;
    }

    @dza
    public static final <R> List<R> mapIndexed(@dza double[] dArr, @dza wm6<? super Integer, ? super Double, ? extends R> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList(dArr.length);
        int length = dArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            arrayList.add(wm6Var.invoke(Integer.valueOf(i3), Double.valueOf(dArr[i2])));
            i2++;
            i3++;
        }
        return arrayList;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final double maxOf(int[] iArr, gm6<? super Integer, Double> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length != 0) {
            double dDoubleValue = gm6Var.invoke(Integer.valueOf(iArr[0])).doubleValue();
            int lastIndex = getLastIndex(iArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(Integer.valueOf(iArr[i2])).doubleValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final Double m53maxOfOrNull(int[] iArr, gm6<? super Integer, Double> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(Integer.valueOf(iArr[0])).doubleValue();
        int lastIndex = getLastIndex(iArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(Integer.valueOf(iArr[i2])).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R maxOfWith(int[] iArr, Comparator<? super R> comparator, gm6<? super Integer, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length != 0) {
            R rInvoke = gm6Var.invoke(Integer.valueOf(iArr[0]));
            int lastIndex = getLastIndex(iArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Integer.valueOf(iArr[i2]));
                    if (comparator.compare(rInvoke, rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "maxOrThrow")
    @nxe(version = "1.7")
    public static final byte maxOrThrow(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (bArr.length != 0) {
            byte b2 = bArr[0];
            int lastIndex = getLastIndex(bArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte b3 = bArr[i2];
                    if (b2 < b3) {
                        b2 = b3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return b2;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "maxWithOrThrow")
    @nxe(version = "1.7")
    public static final int maxWithOrThrow(@dza int[] iArr, @dza Comparator<? super Integer> comparator) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (iArr.length != 0) {
            int i2 = iArr[0];
            int lastIndex = getLastIndex(iArr);
            int i3 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int i4 = iArr[i3];
                    if (comparator.compare(Integer.valueOf(i2), Integer.valueOf(i4)) < 0) {
                        i2 = i4;
                    }
                    if (i3 == lastIndex) {
                        break;
                    }
                    i3++;
                }
            }
            return i2;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final double minOf(int[] iArr, gm6<? super Integer, Double> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length != 0) {
            double dDoubleValue = gm6Var.invoke(Integer.valueOf(iArr[0])).doubleValue();
            int lastIndex = getLastIndex(iArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(Integer.valueOf(iArr[i2])).doubleValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final Double m89minOfOrNull(int[] iArr, gm6<? super Integer, Double> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(Integer.valueOf(iArr[0])).doubleValue();
        int lastIndex = getLastIndex(iArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(Integer.valueOf(iArr[i2])).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R minOfWith(int[] iArr, Comparator<? super R> comparator, gm6<? super Integer, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length != 0) {
            R rInvoke = gm6Var.invoke(Integer.valueOf(iArr[0]));
            int lastIndex = getLastIndex(iArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Integer.valueOf(iArr[i2]));
                    if (comparator.compare(rInvoke, rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minOrThrow")
    @nxe(version = "1.7")
    public static final byte minOrThrow(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (bArr.length != 0) {
            byte b2 = bArr[0];
            int lastIndex = getLastIndex(bArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte b3 = bArr[i2];
                    if (b2 > b3) {
                        b2 = b3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return b2;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minWithOrThrow")
    @nxe(version = "1.7")
    public static final int minWithOrThrow(@dza int[] iArr, @dza Comparator<? super Integer> comparator) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (iArr.length != 0) {
            int i2 = iArr[0];
            int lastIndex = getLastIndex(iArr);
            int i3 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int i4 = iArr[i3];
                    if (comparator.compare(Integer.valueOf(i2), Integer.valueOf(i4)) > 0) {
                        i2 = i4;
                    }
                    if (i3 == lastIndex) {
                        break;
                    }
                    i3++;
                }
            }
            return i2;
        }
        throw new NoSuchElementException();
    }

    @nxe(version = "1.3")
    public static final int random(@dza int[] iArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (iArr.length != 0) {
            return iArr[j6dVar.nextInt(iArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @dza
    public static final List<Double> reversed(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length == 0) {
            return t82.emptyList();
        }
        List<Double> mutableList = toMutableList(dArr);
        a92.reverse(mutableList);
        return mutableList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final List<Integer> runningReduce(int[] iArr, wm6<? super Integer, ? super Integer, Integer> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (iArr.length == 0) {
            return t82.emptyList();
        }
        int iIntValue = iArr[0];
        ArrayList arrayList = new ArrayList(iArr.length);
        arrayList.add(Integer.valueOf(iIntValue));
        int length = iArr.length;
        for (int i2 = 1; i2 < length; i2++) {
            iIntValue = wm6Var.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iArr[i2])).intValue();
            arrayList.add(Integer.valueOf(iIntValue));
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final List<Integer> runningReduceIndexed(int[] iArr, an6<? super Integer, ? super Integer, ? super Integer, Integer> an6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (iArr.length == 0) {
            return t82.emptyList();
        }
        int iIntValue = iArr[0];
        ArrayList arrayList = new ArrayList(iArr.length);
        arrayList.add(Integer.valueOf(iIntValue));
        int length = iArr.length;
        for (int i2 = 1; i2 < length; i2++) {
            iIntValue = an6Var.invoke(Integer.valueOf(i2), Integer.valueOf(iIntValue), Integer.valueOf(iArr[i2])).intValue();
            arrayList.add(Integer.valueOf(iIntValue));
        }
        return arrayList;
    }

    @dza
    public static final <T> List<T> slice(@dza T[] tArr, @dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(iterable, "indices");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(tArr[it.next().intValue()]);
        }
        return arrayList;
    }

    @dza
    public static final double[] sliceArray(@dza double[] dArr, @dza Collection<Integer> collection) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(collection, "indices");
        double[] dArr2 = new double[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            dArr2[i2] = dArr[it.next().intValue()];
            i2++;
        }
        return dArr2;
    }

    @fb8(name = "sumOfDouble")
    public static final double sumOfDouble(@dza Double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        double dDoubleValue = 0.0d;
        for (Double d2 : dArr) {
            dDoubleValue += d2.doubleValue();
        }
        return dDoubleValue;
    }

    @fb8(name = "sumOfInt")
    public static final int sumOfInt(@dza Integer[] numArr) {
        t08.checkNotNullParameter(numArr, "<this>");
        int iIntValue = 0;
        for (Integer num : numArr) {
            iIntValue += num.intValue();
        }
        return iIntValue;
    }

    @fb8(name = "sumOfLong")
    public static final long sumOfLong(@dza Long[] lArr) {
        t08.checkNotNullParameter(lArr, "<this>");
        long jLongValue = 0;
        for (Long l2 : lArr) {
            jLongValue += l2.longValue();
        }
        return jLongValue;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfUInt")
    @nxe(version = "1.5")
    private static final int sumOfUInt(double[] dArr, gm6<? super Double, qxg> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM4029constructorimpl = qxg.m4029constructorimpl(0);
        for (double d2 : dArr) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(Double.valueOf(d2)).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfULong")
    @nxe(version = "1.5")
    private static final long sumOfULong(double[] dArr, gm6<? super Double, iyg> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jM2347constructorimpl = iyg.m2347constructorimpl(0L);
        for (double d2 : dArr) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + gm6Var.invoke(Double.valueOf(d2)).m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @dza
    public static final <R, V> List<V> zip(@dza double[] dArr, @dza R[] rArr, @dza wm6<? super Double, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(dArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(wm6Var.invoke(Double.valueOf(dArr[i2]), rArr[i2]));
        }
        return arrayList;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Float randomOrNull(@dza float[] fArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[j6dVar.nextInt(fArr.length)]);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Long reduceIndexedOrNull(@dza long[] jArr, @dza an6<? super Integer, ? super Long, ? super Long, Long> an6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (jArr.length == 0) {
            return null;
        }
        long jLongValue = jArr[0];
        int lastIndex = getLastIndex(jArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                jLongValue = an6Var.invoke(Integer.valueOf(i2), Long.valueOf(jLongValue), Long.valueOf(jArr[i2])).longValue();
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Long.valueOf(jLongValue);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Long reduceOrNull(@dza long[] jArr, @dza wm6<? super Long, ? super Long, Long> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (jArr.length == 0) {
            return null;
        }
        long jLongValue = jArr[0];
        int lastIndex = getLastIndex(jArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                jLongValue = wm6Var.invoke(Long.valueOf(jLongValue), Long.valueOf(jArr[i2])).longValue();
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Long.valueOf(jLongValue);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Float reduceRightIndexedOrNull(@dza float[] fArr, @dza an6<? super Integer, ? super Float, ? super Float, Float> an6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = getLastIndex(fArr);
        if (lastIndex < 0) {
            return null;
        }
        float fFloatValue = fArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            fFloatValue = an6Var.invoke(Integer.valueOf(i2), Float.valueOf(fArr[i2]), Float.valueOf(fFloatValue)).floatValue();
        }
        return Float.valueOf(fFloatValue);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Float reduceRightOrNull(@dza float[] fArr, @dza wm6<? super Float, ? super Float, Float> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = getLastIndex(fArr);
        if (lastIndex < 0) {
            return null;
        }
        float fFloatValue = fArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            fFloatValue = wm6Var.invoke(Float.valueOf(fArr[i2]), Float.valueOf(fFloatValue)).floatValue();
        }
        return Float.valueOf(fFloatValue);
    }

    @nxe(version = "1.4")
    public static final void shuffle(@dza short[] sArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        for (int lastIndex = getLastIndex(sArr); lastIndex > 0; lastIndex--) {
            int iNextInt = j6dVar.nextInt(lastIndex + 1);
            short s2 = sArr[lastIndex];
            sArr[lastIndex] = sArr[iNextInt];
            sArr[iNextInt] = s2;
        }
    }

    public static final void sortDescending(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (cArr.length > 1) {
            q70.sort(cArr);
            reverse(cArr);
        }
    }

    @dza
    public static final <K, V> Map<K, V> associate(@dza float[] fArr, @dza gm6<? super Float, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(fArr.length), 16));
        for (float f2 : fArr) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(Float.valueOf(f2));
            linkedHashMap.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @dza
    public static final <K> Map<K, Float> associateBy(@dza float[] fArr, @dza gm6<? super Float, ? extends K> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(fArr.length), 16));
        for (float f2 : fArr) {
            linkedHashMap.put(gm6Var.invoke(Float.valueOf(f2)), Float.valueOf(f2));
        }
        return linkedHashMap;
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M associateByTo(@dza byte[] bArr, @dza M m2, @dza gm6<? super Byte, ? extends K> gm6Var, @dza gm6<? super Byte, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (byte b2 : bArr) {
            m2.put(gm6Var.invoke(Byte.valueOf(b2)), gm6Var2.invoke(Byte.valueOf(b2)));
        }
        return m2;
    }

    @dza
    public static final List<Float> dropLastWhile(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = getLastIndex(fArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Float.valueOf(fArr[lastIndex])).booleanValue()) {
                return take(fArr, lastIndex + 1);
            }
        }
        return t82.emptyList();
    }

    @dza
    public static final List<Long> dropWhile(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (long j2 : jArr) {
            if (z) {
                arrayList.add(Long.valueOf(j2));
            } else if (!gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                arrayList.add(Long.valueOf(j2));
                z = true;
            }
        }
        return arrayList;
    }

    @dza
    public static final <R> List<R> flatMap(@dza float[] fArr, @dza gm6<? super Float, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        for (float f2 : fArr) {
            y82.addAll(arrayList, gm6Var.invoke(Float.valueOf(f2)));
        }
        return arrayList;
    }

    @dza
    public static final <A extends Appendable> A joinTo(@dza int[] iArr, @dza A a2, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super Integer, ? extends CharSequence> gm6Var) throws IOException {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(a2, "buffer");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        a2.append(charSequence2);
        int i3 = 0;
        for (int i4 : iArr) {
            i3++;
            if (i3 > 1) {
                a2.append(charSequence);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            if (gm6Var != null) {
                a2.append(gm6Var.invoke(Integer.valueOf(i4)));
            } else {
                a2.append(String.valueOf(i4));
            }
        }
        if (i2 >= 0 && i3 > i2) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R maxOfWithOrNull(long[] jArr, Comparator<? super R> comparator, gm6<? super Long, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Long.valueOf(jArr[0]));
        int lastIndex = getLastIndex(jArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Long.valueOf(jArr[i2]));
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R minOfWithOrNull(long[] jArr, Comparator<? super R> comparator, gm6<? super Long, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Long.valueOf(jArr[0]));
        int lastIndex = getLastIndex(jArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Long.valueOf(jArr[i2]));
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    public static final long reduce(@dza long[] jArr, @dza wm6<? super Long, ? super Long, Long> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (jArr.length != 0) {
            long jLongValue = jArr[0];
            int lastIndex = getLastIndex(jArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    jLongValue = wm6Var.invoke(Long.valueOf(jLongValue), Long.valueOf(jArr[i2])).longValue();
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return jLongValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final long reduceIndexed(@dza long[] jArr, @dza an6<? super Integer, ? super Long, ? super Long, Long> an6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (jArr.length != 0) {
            long jLongValue = jArr[0];
            int lastIndex = getLastIndex(jArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    jLongValue = an6Var.invoke(Integer.valueOf(i2), Long.valueOf(jLongValue), Long.valueOf(jArr[i2])).longValue();
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return jLongValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final float reduceRight(@dza float[] fArr, @dza wm6<? super Float, ? super Float, Float> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = getLastIndex(fArr);
        if (lastIndex >= 0) {
            float fFloatValue = fArr[lastIndex];
            for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
                fFloatValue = wm6Var.invoke(Float.valueOf(fArr[i2]), Float.valueOf(fFloatValue)).floatValue();
            }
            return fFloatValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final float reduceRightIndexed(@dza float[] fArr, @dza an6<? super Integer, ? super Float, ? super Float, Float> an6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = getLastIndex(fArr);
        if (lastIndex >= 0) {
            float fFloatValue = fArr[lastIndex];
            for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
                fFloatValue = an6Var.invoke(Integer.valueOf(i2), Float.valueOf(fArr[i2]), Float.valueOf(fFloatValue)).floatValue();
            }
            return fFloatValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static void reverse(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        int length = (jArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int lastIndex = getLastIndex(jArr);
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            jArr[i2] = jArr[lastIndex];
            jArr[lastIndex] = j2;
            lastIndex--;
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    @dza
    public static final float[] reversedArray(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length == 0) {
            return fArr;
        }
        float[] fArr2 = new float[fArr.length];
        int lastIndex = getLastIndex(fArr);
        if (lastIndex >= 0) {
            int i2 = 0;
            while (true) {
                fArr2[lastIndex - i2] = fArr[i2];
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return fArr2;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> runningFold(long[] jArr, R r2, wm6<? super R, ? super Long, ? extends R> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (jArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(jArr.length + 1);
        arrayList.add(r2);
        for (long j2 : jArr) {
            r2 = wm6Var.invoke(r2, Long.valueOf(j2));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> runningFoldIndexed(long[] jArr, R r2, an6<? super Integer, ? super R, ? super Long, ? extends R> an6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (jArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(jArr.length + 1);
        arrayList.add(r2);
        int length = jArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, Long.valueOf(jArr[i2]));
            arrayList.add(r2);
        }
        return arrayList;
    }

    public static final float single(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        int length = fArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return fArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @k1b
    public static final Long singleOrNull(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Long lValueOf = null;
        boolean z = false;
        for (long j2 : jArr) {
            if (gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                if (z) {
                    return null;
                }
                lValueOf = Long.valueOf(j2);
                z = true;
            }
        }
        if (z) {
            return lValueOf;
        }
        return null;
    }

    @dza
    public static final List<Float> takeLastWhile(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = getLastIndex(fArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Float.valueOf(fArr[lastIndex])).booleanValue()) {
                return drop(fArr, lastIndex + 1);
            }
        }
        return toList(fArr);
    }

    @dza
    public static final List<Float> takeWhile(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (float f2 : fArr) {
            if (!gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                break;
            }
            arrayList.add(Float.valueOf(f2));
        }
        return arrayList;
    }

    @dza
    public static List<Float> toList(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        int length = fArr.length;
        if (length == 0) {
            return t82.emptyList();
        }
        if (length != 1) {
            return toMutableList(fArr);
        }
        return s82.listOf(Float.valueOf(fArr[0]));
    }

    @dza
    public static final Set<Float> toSet(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        int length = fArr.length;
        if (length == 0) {
            return vne.emptySet();
        }
        if (length != 1) {
            return (Set) toCollection(fArr, new LinkedHashSet(og9.mapCapacity(fArr.length)));
        }
        return une.setOf(Float.valueOf(fArr[0]));
    }

    @dza
    public static final List<Boolean> filterIndexed(@dza boolean[] zArr, @dza wm6<? super Integer, ? super Boolean, Boolean> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = zArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            boolean z = zArr[i2];
            int i4 = i3 + 1;
            if (wm6Var.invoke(Integer.valueOf(i3), Boolean.valueOf(z)).booleanValue()) {
                arrayList.add(Boolean.valueOf(z));
            }
            i2++;
            i3 = i4;
        }
        return arrayList;
    }

    @bq7
    private static final Boolean findLast(boolean[] zArr, gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = zArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                boolean z = zArr[length];
                if (gm6Var.invoke(Boolean.valueOf(z)).booleanValue()) {
                    return Boolean.valueOf(z);
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return null;
    }

    public static final boolean first(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        if (zArr.length != 0) {
            return zArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterableTo")
    @nxe(version = "1.4")
    private static final <R, C extends Collection<? super R>> C flatMapIndexedIterableTo(boolean[] zArr, C c2, wm6<? super Integer, ? super Boolean, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = zArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(c2, wm6Var.invoke(Integer.valueOf(i3), Boolean.valueOf(zArr[i2])));
            i2++;
            i3++;
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C flatMapTo(@dza boolean[] zArr, @dza C c2, @dza gm6<? super Boolean, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (boolean z : zArr) {
            y82.addAll(c2, gm6Var.invoke(Boolean.valueOf(z)));
        }
        return c2;
    }

    @dza
    public static final <K, M extends Map<? super K, List<Integer>>> M groupByTo(@dza int[] iArr, @dza M m2, @dza gm6<? super Integer, ? extends K> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (int i2 : iArr) {
            K kInvoke = gm6Var.invoke(Integer.valueOf(i2));
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Integer.valueOf(i2));
        }
        return m2;
    }

    public static final boolean last(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        if (zArr.length != 0) {
            return zArr[getLastIndex(zArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @k1b
    public static final Long lastOrNull(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = jArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i2 = length - 1;
            long j2 = jArr[length];
            if (gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                return Long.valueOf(j2);
            }
            if (i2 < 0) {
                return null;
            }
            length = i2;
        }
    }

    @dza
    public static final <R> List<R> map(@dza boolean[] zArr, @dza gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z : zArr) {
            arrayList.add(gm6Var.invoke(Boolean.valueOf(z)));
        }
        return arrayList;
    }

    @dza
    public static final <R> List<R> mapIndexed(@dza boolean[] zArr, @dza wm6<? super Integer, ? super Boolean, ? extends R> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList(zArr.length);
        int length = zArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            arrayList.add(wm6Var.invoke(Integer.valueOf(i3), Boolean.valueOf(zArr[i2])));
            i2++;
            i3++;
        }
        return arrayList;
    }

    @dza
    public static final zvb<List<Integer>, List<Integer>> partition(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 : iArr) {
            if (gm6Var.invoke(Integer.valueOf(i2)).booleanValue()) {
                arrayList.add(Integer.valueOf(i2));
            } else {
                arrayList2.add(Integer.valueOf(i2));
            }
        }
        return new zvb<>(arrayList, arrayList2);
    }

    @nxe(version = "1.3")
    public static final long random(@dza long[] jArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (jArr.length != 0) {
            return jArr[j6dVar.nextInt(jArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @nxe(version = "1.4")
    @k1b
    public static final Double randomOrNull(@dza double[] dArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (dArr.length == 0) {
            return null;
        }
        return Double.valueOf(dArr[j6dVar.nextInt(dArr.length)]);
    }

    @dza
    public static final List<Boolean> reversed(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        if (zArr.length == 0) {
            return t82.emptyList();
        }
        List<Boolean> mutableList = toMutableList(zArr);
        a92.reverse(mutableList);
        return mutableList;
    }

    @dza
    public static final boolean[] sliceArray(@dza boolean[] zArr, @dza Collection<Integer> collection) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(collection, "indices");
        boolean[] zArr2 = new boolean[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            zArr2[i2] = zArr[it.next().intValue()];
            i2++;
        }
        return zArr2;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfUInt")
    @nxe(version = "1.5")
    private static final int sumOfUInt(boolean[] zArr, gm6<? super Boolean, qxg> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM4029constructorimpl = qxg.m4029constructorimpl(0);
        for (boolean z : zArr) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(Boolean.valueOf(z)).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfULong")
    @nxe(version = "1.5")
    private static final long sumOfULong(boolean[] zArr, gm6<? super Boolean, iyg> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jM2347constructorimpl = iyg.m2347constructorimpl(0L);
        for (boolean z : zArr) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + gm6Var.invoke(Boolean.valueOf(z)).m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @dza
    public static final List<Integer> take(@dza int[] iArr, int i2) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t82.emptyList();
        }
        if (i2 >= iArr.length) {
            return toList(iArr);
        }
        if (i2 == 1) {
            return s82.listOf(Integer.valueOf(iArr[0]));
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        for (int i4 : iArr) {
            arrayList.add(Integer.valueOf(i4));
            i3++;
            if (i3 == i2) {
                break;
            }
        }
        return arrayList;
    }

    @dza
    public static final List<Integer> takeLast(@dza int[] iArr, int i2) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t82.emptyList();
        }
        int length = iArr.length;
        if (i2 >= length) {
            return toList(iArr);
        }
        if (i2 == 1) {
            return s82.listOf(Integer.valueOf(iArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = length - i2; i3 < length; i3++) {
            arrayList.add(Integer.valueOf(iArr[i3]));
        }
        return arrayList;
    }

    @dza
    public static final <R, V> List<V> zip(@dza boolean[] zArr, @dza R[] rArr, @dza wm6<? super Boolean, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(zArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(wm6Var.invoke(Boolean.valueOf(zArr[i2]), rArr[i2]));
        }
        return arrayList;
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M associateByTo(@dza short[] sArr, @dza M m2, @dza gm6<? super Short, ? extends K> gm6Var, @dza gm6<? super Short, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (short s2 : sArr) {
            m2.put(gm6Var.invoke(Short.valueOf(s2)), gm6Var2.invoke(Short.valueOf(s2)));
        }
        return m2;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Short maxOrNull(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (sArr.length == 0) {
            return null;
        }
        short s2 = sArr[0];
        int lastIndex = getLastIndex(sArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s3 = sArr[i2];
                if (s2 < s3) {
                    s2 = s3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Short.valueOf(s2);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Short minOrNull(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (sArr.length == 0) {
            return null;
        }
        short s2 = sArr[0];
        int lastIndex = getLastIndex(sArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s3 = sArr[i2];
                if (s2 > s3) {
                    s2 = s3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Short.valueOf(s2);
    }

    @nxe(version = "1.4")
    public static final <T extends Comparable<? super T>> void sortDescending(@dza T[] tArr, int i2, int i3) {
        t08.checkNotNullParameter(tArr, "<this>");
        q70.sortWith(tArr, wd2.reverseOrder(), i2, i3);
    }

    @fb8(name = "maxOrThrow")
    @nxe(version = "1.7")
    public static final short maxOrThrow(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (sArr.length != 0) {
            short s2 = sArr[0];
            int lastIndex = getLastIndex(sArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short s3 = sArr[i2];
                    if (s2 < s3) {
                        s2 = s3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return s2;
        }
        throw new NoSuchElementException();
    }

    @nxe(version = "1.4")
    @k1b
    public static final Long maxWithOrNull(@dza long[] jArr, @dza Comparator<? super Long> comparator) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (jArr.length == 0) {
            return null;
        }
        long j2 = jArr[0];
        int lastIndex = getLastIndex(jArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j3 = jArr[i2];
                if (comparator.compare(Long.valueOf(j2), Long.valueOf(j3)) < 0) {
                    j2 = j3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Long.valueOf(j2);
    }

    @fb8(name = "minOrThrow")
    @nxe(version = "1.7")
    public static final short minOrThrow(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (sArr.length != 0) {
            short s2 = sArr[0];
            int lastIndex = getLastIndex(sArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short s3 = sArr[i2];
                    if (s2 > s3) {
                        s2 = s3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return s2;
        }
        throw new NoSuchElementException();
    }

    @nxe(version = "1.4")
    @k1b
    public static final Long minWithOrNull(@dza long[] jArr, @dza Comparator<? super Long> comparator) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (jArr.length == 0) {
            return null;
        }
        long j2 = jArr[0];
        int lastIndex = getLastIndex(jArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j3 = jArr[i2];
                if (comparator.compare(Long.valueOf(j2), Long.valueOf(j3)) > 0) {
                    j2 = j3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Long.valueOf(j2);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Boolean randomOrNull(@dza boolean[] zArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (zArr.length == 0) {
            return null;
        }
        return Boolean.valueOf(zArr[j6dVar.nextInt(zArr.length)]);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Double reduceRightIndexedOrNull(@dza double[] dArr, @dza an6<? super Integer, ? super Double, ? super Double, Double> an6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = getLastIndex(dArr);
        if (lastIndex < 0) {
            return null;
        }
        double dDoubleValue = dArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            dDoubleValue = an6Var.invoke(Integer.valueOf(i2), Double.valueOf(dArr[i2]), Double.valueOf(dDoubleValue)).doubleValue();
        }
        return Double.valueOf(dDoubleValue);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Double reduceRightOrNull(@dza double[] dArr, @dza wm6<? super Double, ? super Double, Double> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = getLastIndex(dArr);
        if (lastIndex < 0) {
            return null;
        }
        double dDoubleValue = dArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            dDoubleValue = wm6Var.invoke(Double.valueOf(dArr[i2]), Double.valueOf(dDoubleValue)).doubleValue();
        }
        return Double.valueOf(dDoubleValue);
    }

    @k1b
    public static final Float singleOrNull(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Float fValueOf = null;
        boolean z = false;
        for (float f2 : fArr) {
            if (gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                if (z) {
                    return null;
                }
                fValueOf = Float.valueOf(f2);
                z = true;
            }
        }
        if (z) {
            return fValueOf;
        }
        return null;
    }

    @dza
    public static final List<Byte> slice(@dza byte[] bArr, @dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(iterable, "indices");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Byte.valueOf(bArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @nxe(version = "1.4")
    public static final void sortDescending(@dza byte[] bArr, int i2, int i3) {
        t08.checkNotNullParameter(bArr, "<this>");
        q70.sort(bArr, i2, i3);
        reverse(bArr, i2, i3);
    }

    @dza
    public static final <K, V> Map<K, V> associate(@dza double[] dArr, @dza gm6<? super Double, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(dArr.length), 16));
        for (double d2 : dArr) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(Double.valueOf(d2));
            linkedHashMap.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @dza
    public static final <K> Map<K, Double> associateBy(@dza double[] dArr, @dza gm6<? super Double, ? extends K> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(dArr.length), 16));
        for (double d2 : dArr) {
            linkedHashMap.put(gm6Var.invoke(Double.valueOf(d2)), Double.valueOf(d2));
        }
        return linkedHashMap;
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M associateByTo(@dza int[] iArr, @dza M m2, @dza gm6<? super Integer, ? extends K> gm6Var, @dza gm6<? super Integer, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (int i2 : iArr) {
            m2.put(gm6Var.invoke(Integer.valueOf(i2)), gm6Var2.invoke(Integer.valueOf(i2)));
        }
        return m2;
    }

    @dza
    public static final <K> List<Long> distinctBy(@dza long[] jArr, @dza gm6<? super Long, ? extends K> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (long j2 : jArr) {
            if (hashSet.add(gm6Var.invoke(Long.valueOf(j2)))) {
                arrayList.add(Long.valueOf(j2));
            }
        }
        return arrayList;
    }

    @dza
    public static final List<Double> dropLastWhile(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = getLastIndex(dArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Double.valueOf(dArr[lastIndex])).booleanValue()) {
                return take(dArr, lastIndex + 1);
            }
        }
        return t82.emptyList();
    }

    @dza
    public static final List<Character> filterIndexed(@dza char[] cArr, @dza wm6<? super Integer, ? super Character, Boolean> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = cArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            char c2 = cArr[i2];
            int i4 = i3 + 1;
            if (wm6Var.invoke(Integer.valueOf(i3), Character.valueOf(c2)).booleanValue()) {
                arrayList.add(Character.valueOf(c2));
            }
            i2++;
            i3 = i4;
        }
        return arrayList;
    }

    @bq7
    private static final Character findLast(char[] cArr, gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = cArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                char c2 = cArr[length];
                if (gm6Var.invoke(Character.valueOf(c2)).booleanValue()) {
                    return Character.valueOf(c2);
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return null;
    }

    public static final char first(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (cArr.length != 0) {
            return cArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @dza
    public static final <R> List<R> flatMap(@dza double[] dArr, @dza gm6<? super Double, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        for (double d2 : dArr) {
            y82.addAll(arrayList, gm6Var.invoke(Double.valueOf(d2)));
        }
        return arrayList;
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterableTo")
    @nxe(version = "1.4")
    private static final <R, C extends Collection<? super R>> C flatMapIndexedIterableTo(char[] cArr, C c2, wm6<? super Integer, ? super Character, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = cArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            y82.addAll(c2, wm6Var.invoke(Integer.valueOf(i3), Character.valueOf(cArr[i2])));
            i2++;
            i3++;
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C flatMapTo(@dza char[] cArr, @dza C c2, @dza gm6<? super Character, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (char c3 : cArr) {
            y82.addAll(c2, gm6Var.invoke(Character.valueOf(c3)));
        }
        return c2;
    }

    @dza
    public static final <K> Map<K, List<Integer>> groupBy(@dza int[] iArr, @dza gm6<? super Integer, ? extends K> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i2 : iArr) {
            K kInvoke = gm6Var.invoke(Integer.valueOf(i2));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Integer.valueOf(i2));
        }
        return linkedHashMap;
    }

    public static final char last(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (cArr.length != 0) {
            return cArr[getLastIndex(cArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @k1b
    public static final Float lastOrNull(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = fArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i2 = length - 1;
            float f2 = fArr[length];
            if (gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                return Float.valueOf(f2);
            }
            if (i2 < 0) {
                return null;
            }
            length = i2;
        }
    }

    @dza
    public static final <R> List<R> map(@dza char[] cArr, @dza gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c2 : cArr) {
            arrayList.add(gm6Var.invoke(Character.valueOf(c2)));
        }
        return arrayList;
    }

    @dza
    public static final <R> List<R> mapIndexed(@dza char[] cArr, @dza wm6<? super Integer, ? super Character, ? extends R> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList(cArr.length);
        int length = cArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            arrayList.add(wm6Var.invoke(Integer.valueOf(i3), Character.valueOf(cArr[i2])));
            i2++;
            i3++;
        }
        return arrayList;
    }

    @fb8(name = "maxByOrThrow")
    @nxe(version = "1.7")
    public static final <R extends Comparable<? super R>> int maxByOrThrow(@dza int[] iArr, @dza gm6<? super Integer, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length != 0) {
            int i2 = iArr[0];
            int lastIndex = getLastIndex(iArr);
            if (lastIndex == 0) {
                return i2;
            }
            R rInvoke = gm6Var.invoke(Integer.valueOf(i2));
            int i3 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int i4 = iArr[i3];
                    R rInvoke2 = gm6Var.invoke(Integer.valueOf(i4));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        i2 = i4;
                        rInvoke = rInvoke2;
                    }
                    if (i3 == lastIndex) {
                        break;
                    }
                    i3++;
                }
            }
            return i2;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final double maxOf(long[] jArr, gm6<? super Long, Double> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length != 0) {
            double dDoubleValue = gm6Var.invoke(Long.valueOf(jArr[0])).doubleValue();
            int lastIndex = getLastIndex(jArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(Long.valueOf(jArr[i2])).doubleValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final Double m54maxOfOrNull(long[] jArr, gm6<? super Long, Double> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(Long.valueOf(jArr[0])).doubleValue();
        int lastIndex = getLastIndex(jArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(Long.valueOf(jArr[i2])).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R maxOfWith(long[] jArr, Comparator<? super R> comparator, gm6<? super Long, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length != 0) {
            R rInvoke = gm6Var.invoke(Long.valueOf(jArr[0]));
            int lastIndex = getLastIndex(jArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Long.valueOf(jArr[i2]));
                    if (comparator.compare(rInvoke, rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "maxWithOrThrow")
    @nxe(version = "1.7")
    public static final long maxWithOrThrow(@dza long[] jArr, @dza Comparator<? super Long> comparator) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (jArr.length != 0) {
            long j2 = jArr[0];
            int lastIndex = getLastIndex(jArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long j3 = jArr[i2];
                    if (comparator.compare(Long.valueOf(j2), Long.valueOf(j3)) < 0) {
                        j2 = j3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return j2;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minByOrThrow")
    @nxe(version = "1.7")
    public static final <R extends Comparable<? super R>> int minByOrThrow(@dza int[] iArr, @dza gm6<? super Integer, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length != 0) {
            int i2 = iArr[0];
            int lastIndex = getLastIndex(iArr);
            if (lastIndex == 0) {
                return i2;
            }
            R rInvoke = gm6Var.invoke(Integer.valueOf(i2));
            int i3 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int i4 = iArr[i3];
                    R rInvoke2 = gm6Var.invoke(Integer.valueOf(i4));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        i2 = i4;
                        rInvoke = rInvoke2;
                    }
                    if (i3 == lastIndex) {
                        break;
                    }
                    i3++;
                }
            }
            return i2;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final double minOf(long[] jArr, gm6<? super Long, Double> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length != 0) {
            double dDoubleValue = gm6Var.invoke(Long.valueOf(jArr[0])).doubleValue();
            int lastIndex = getLastIndex(jArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(Long.valueOf(jArr[i2])).doubleValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final Double m90minOfOrNull(long[] jArr, gm6<? super Long, Double> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(Long.valueOf(jArr[0])).doubleValue();
        int lastIndex = getLastIndex(jArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(Long.valueOf(jArr[i2])).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R minOfWith(long[] jArr, Comparator<? super R> comparator, gm6<? super Long, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length != 0) {
            R rInvoke = gm6Var.invoke(Long.valueOf(jArr[0]));
            int lastIndex = getLastIndex(jArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Long.valueOf(jArr[i2]));
                    if (comparator.compare(rInvoke, rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minWithOrThrow")
    @nxe(version = "1.7")
    public static final long minWithOrThrow(@dza long[] jArr, @dza Comparator<? super Long> comparator) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (jArr.length != 0) {
            long j2 = jArr[0];
            int lastIndex = getLastIndex(jArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long j3 = jArr[i2];
                    if (comparator.compare(Long.valueOf(j2), Long.valueOf(j3)) > 0) {
                        j2 = j3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return j2;
        }
        throw new NoSuchElementException();
    }

    @nxe(version = "1.3")
    public static final float random(@dza float[] fArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (fArr.length != 0) {
            return fArr[j6dVar.nextInt(fArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @nxe(version = "1.4")
    @k1b
    public static final Float reduceIndexedOrNull(@dza float[] fArr, @dza an6<? super Integer, ? super Float, ? super Float, Float> an6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = fArr[0];
        int lastIndex = getLastIndex(fArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = an6Var.invoke(Integer.valueOf(i2), Float.valueOf(fFloatValue), Float.valueOf(fArr[i2])).floatValue();
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Float reduceOrNull(@dza float[] fArr, @dza wm6<? super Float, ? super Float, Float> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = fArr[0];
        int lastIndex = getLastIndex(fArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = wm6Var.invoke(Float.valueOf(fFloatValue), Float.valueOf(fArr[i2])).floatValue();
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    public static final double reduceRight(@dza double[] dArr, @dza wm6<? super Double, ? super Double, Double> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = getLastIndex(dArr);
        if (lastIndex >= 0) {
            double dDoubleValue = dArr[lastIndex];
            for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
                dDoubleValue = wm6Var.invoke(Double.valueOf(dArr[i2]), Double.valueOf(dDoubleValue)).doubleValue();
            }
            return dDoubleValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final double reduceRightIndexed(@dza double[] dArr, @dza an6<? super Integer, ? super Double, ? super Double, Double> an6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = getLastIndex(dArr);
        if (lastIndex >= 0) {
            double dDoubleValue = dArr[lastIndex];
            for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
                dDoubleValue = an6Var.invoke(Integer.valueOf(i2), Double.valueOf(dArr[i2]), Double.valueOf(dDoubleValue)).doubleValue();
            }
            return dDoubleValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    @dza
    public static final List<Character> reversed(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (cArr.length == 0) {
            return t82.emptyList();
        }
        List<Character> mutableList = toMutableList(cArr);
        a92.reverse(mutableList);
        return mutableList;
    }

    @dza
    public static final double[] reversedArray(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length == 0) {
            return dArr;
        }
        double[] dArr2 = new double[dArr.length];
        int lastIndex = getLastIndex(dArr);
        if (lastIndex >= 0) {
            int i2 = 0;
            while (true) {
                dArr2[lastIndex - i2] = dArr[i2];
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return dArr2;
    }

    @bq7
    @nxe(version = "1.4")
    private static final List<Long> runningReduce(long[] jArr, wm6<? super Long, ? super Long, Long> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (jArr.length == 0) {
            return t82.emptyList();
        }
        long jLongValue = jArr[0];
        ArrayList arrayList = new ArrayList(jArr.length);
        arrayList.add(Long.valueOf(jLongValue));
        int length = jArr.length;
        for (int i2 = 1; i2 < length; i2++) {
            jLongValue = wm6Var.invoke(Long.valueOf(jLongValue), Long.valueOf(jArr[i2])).longValue();
            arrayList.add(Long.valueOf(jLongValue));
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final List<Long> runningReduceIndexed(long[] jArr, an6<? super Integer, ? super Long, ? super Long, Long> an6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (jArr.length == 0) {
            return t82.emptyList();
        }
        long jLongValue = jArr[0];
        ArrayList arrayList = new ArrayList(jArr.length);
        arrayList.add(Long.valueOf(jLongValue));
        int length = jArr.length;
        for (int i2 = 1; i2 < length; i2++) {
            jLongValue = an6Var.invoke(Integer.valueOf(i2), Long.valueOf(jLongValue), Long.valueOf(jArr[i2])).longValue();
            arrayList.add(Long.valueOf(jLongValue));
        }
        return arrayList;
    }

    @nxe(version = "1.4")
    public static final void shuffle(@dza int[] iArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        for (int lastIndex = getLastIndex(iArr); lastIndex > 0; lastIndex--) {
            int iNextInt = j6dVar.nextInt(lastIndex + 1);
            int i2 = iArr[lastIndex];
            iArr[lastIndex] = iArr[iNextInt];
            iArr[iNextInt] = i2;
        }
    }

    public static final double single(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        int length = dArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return dArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @dza
    public static final char[] sliceArray(@dza char[] cArr, @dza Collection<Integer> collection) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(collection, "indices");
        char[] cArr2 = new char[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            cArr2[i2] = cArr[it.next().intValue()];
            i2++;
        }
        return cArr2;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfUInt")
    @nxe(version = "1.5")
    private static final int sumOfUInt(char[] cArr, gm6<? super Character, qxg> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM4029constructorimpl = qxg.m4029constructorimpl(0);
        for (char c2 : cArr) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(Character.valueOf(c2)).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfULong")
    @nxe(version = "1.5")
    private static final long sumOfULong(char[] cArr, gm6<? super Character, iyg> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jM2347constructorimpl = iyg.m2347constructorimpl(0L);
        for (char c2 : cArr) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + gm6Var.invoke(Character.valueOf(c2)).m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @dza
    public static final List<Double> takeLastWhile(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = getLastIndex(dArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Double.valueOf(dArr[lastIndex])).booleanValue()) {
                return drop(dArr, lastIndex + 1);
            }
        }
        return toList(dArr);
    }

    @dza
    public static final List<Double> takeWhile(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (double d2 : dArr) {
            if (!gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                break;
            }
            arrayList.add(Double.valueOf(d2));
        }
        return arrayList;
    }

    @dza
    public static List<Double> toList(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        int length = dArr.length;
        if (length == 0) {
            return t82.emptyList();
        }
        if (length != 1) {
            return toMutableList(dArr);
        }
        return s82.listOf(Double.valueOf(dArr[0]));
    }

    @dza
    public static final Set<Double> toSet(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        int length = dArr.length;
        if (length == 0) {
            return vne.emptySet();
        }
        if (length != 1) {
            return (Set) toCollection(dArr, new LinkedHashSet(og9.mapCapacity(dArr.length)));
        }
        return une.setOf(Double.valueOf(dArr[0]));
    }

    @dza
    public static final <R, V> List<V> zip(@dza char[] cArr, @dza R[] rArr, @dza wm6<? super Character, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(cArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(wm6Var.invoke(Character.valueOf(cArr[i2]), rArr[i2]));
        }
        return arrayList;
    }

    @dza
    public static final List<Float> dropWhile(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (float f2 : fArr) {
            if (z) {
                arrayList.add(Float.valueOf(f2));
            } else if (!gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                arrayList.add(Float.valueOf(f2));
                z = true;
            }
        }
        return arrayList;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <R extends Comparable<? super R>> Integer maxByOrNull(@dza int[] iArr, @dza gm6<? super Integer, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length == 0) {
            return null;
        }
        int i2 = iArr[0];
        int lastIndex = getLastIndex(iArr);
        if (lastIndex == 0) {
            return Integer.valueOf(i2);
        }
        R rInvoke = gm6Var.invoke(Integer.valueOf(i2));
        int i3 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int i4 = iArr[i3];
                R rInvoke2 = gm6Var.invoke(Integer.valueOf(i4));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    i2 = i4;
                    rInvoke = rInvoke2;
                }
                if (i3 == lastIndex) {
                    break;
                }
                i3++;
            }
        }
        return Integer.valueOf(i2);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R maxOfWithOrNull(float[] fArr, Comparator<? super R> comparator, gm6<? super Float, ? extends R> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Float.valueOf(fArr[0]));
        int lastIndex = getLastIndex(fArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Float.valueOf(fArr[i2]));
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <R extends Comparable<? super R>> Integer minByOrNull(@dza int[] iArr, @dza gm6<? super Integer, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length == 0) {
            return null;
        }
        int i2 = iArr[0];
        int lastIndex = getLastIndex(iArr);
        if (lastIndex == 0) {
            return Integer.valueOf(i2);
        }
        R rInvoke = gm6Var.invoke(Integer.valueOf(i2));
        int i3 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int i4 = iArr[i3];
                R rInvoke2 = gm6Var.invoke(Integer.valueOf(i4));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    i2 = i4;
                    rInvoke = rInvoke2;
                }
                if (i3 == lastIndex) {
                    break;
                }
                i3++;
            }
        }
        return Integer.valueOf(i2);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R minOfWithOrNull(float[] fArr, Comparator<? super R> comparator, gm6<? super Float, ? extends R> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Float.valueOf(fArr[0]));
        int lastIndex = getLastIndex(fArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Float.valueOf(fArr[i2]));
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character randomOrNull(@dza char[] cArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (cArr.length == 0) {
            return null;
        }
        return Character.valueOf(cArr[j6dVar.nextInt(cArr.length)]);
    }

    public static final float reduce(@dza float[] fArr, @dza wm6<? super Float, ? super Float, Float> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (fArr.length != 0) {
            float fFloatValue = fArr[0];
            int lastIndex = getLastIndex(fArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = wm6Var.invoke(Float.valueOf(fFloatValue), Float.valueOf(fArr[i2])).floatValue();
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final float reduceIndexed(@dza float[] fArr, @dza an6<? super Integer, ? super Float, ? super Float, Float> an6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (fArr.length != 0) {
            float fFloatValue = fArr[0];
            int lastIndex = getLastIndex(fArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = an6Var.invoke(Integer.valueOf(i2), Float.valueOf(fFloatValue), Float.valueOf(fArr[i2])).floatValue();
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final void reverse(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        int length = (fArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int lastIndex = getLastIndex(fArr);
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            float f2 = fArr[i2];
            fArr[i2] = fArr[lastIndex];
            fArr[lastIndex] = f2;
            lastIndex--;
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> runningFold(float[] fArr, R r2, wm6<? super R, ? super Float, ? extends R> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (fArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(fArr.length + 1);
        arrayList.add(r2);
        for (float f2 : fArr) {
            r2 = wm6Var.invoke(r2, Float.valueOf(f2));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> runningFoldIndexed(float[] fArr, R r2, an6<? super Integer, ? super R, ? super Float, ? extends R> an6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (fArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(fArr.length + 1);
        arrayList.add(r2);
        int length = fArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, Float.valueOf(fArr[i2]));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @nxe(version = "1.4")
    public static final void sortDescending(@dza short[] sArr, int i2, int i3) {
        t08.checkNotNullParameter(sArr, "<this>");
        q70.sort(sArr, i2, i3);
        reverse(sArr, i2, i3);
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M associateByTo(@dza long[] jArr, @dza M m2, @dza gm6<? super Long, ? extends K> gm6Var, @dza gm6<? super Long, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (long j2 : jArr) {
            m2.put(gm6Var.invoke(Long.valueOf(j2)), gm6Var2.invoke(Long.valueOf(j2)));
        }
        return m2;
    }

    @k1b
    public static final Double singleOrNull(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Double dValueOf = null;
        boolean z = false;
        for (double d2 : dArr) {
            if (gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                if (z) {
                    return null;
                }
                dValueOf = Double.valueOf(d2);
                z = true;
            }
        }
        if (z) {
            return dValueOf;
        }
        return null;
    }

    public static final <T> T first(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (T t : tArr) {
            if (gm6Var.invoke(t).booleanValue()) {
                return t;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @dza
    public static final <A extends Appendable> A joinTo(@dza long[] jArr, @dza A a2, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super Long, ? extends CharSequence> gm6Var) throws IOException {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(a2, "buffer");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        a2.append(charSequence2);
        int i3 = 0;
        for (long j2 : jArr) {
            i3++;
            if (i3 > 1) {
                a2.append(charSequence);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            if (gm6Var != null) {
                a2.append(gm6Var.invoke(Long.valueOf(j2)));
            } else {
                a2.append(String.valueOf(j2));
            }
        }
        if (i2 >= 0 && i3 > i2) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    public static final <T> T last(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = tArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                T t = tArr[length];
                if (gm6Var.invoke(t).booleanValue()) {
                    return t;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @k1b
    public static final Double lastOrNull(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = dArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i2 = length - 1;
            double d2 = dArr[length];
            if (gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                return Double.valueOf(d2);
            }
            if (i2 < 0) {
                return null;
            }
            length = i2;
        }
    }

    @nxe(version = "1.4")
    @k1b
    public static final Integer maxOrNull(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        int i2 = iArr[0];
        int lastIndex = getLastIndex(iArr);
        int i3 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int i4 = iArr[i3];
                if (i2 < i4) {
                    i2 = i4;
                }
                if (i3 == lastIndex) {
                    break;
                }
                i3++;
            }
        }
        return Integer.valueOf(i2);
    }

    @nxe(version = "1.4")
    @k1b
    public static Integer minOrNull(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        int i2 = iArr[0];
        int lastIndex = getLastIndex(iArr);
        int i3 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int i4 = iArr[i3];
                if (i2 > i4) {
                    i2 = i4;
                }
                if (i3 == lastIndex) {
                    break;
                }
                i3++;
            }
        }
        return Integer.valueOf(i2);
    }

    @nxe(version = "1.3")
    public static final double random(@dza double[] dArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (dArr.length != 0) {
            return dArr[j6dVar.nextInt(dArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @nxe(version = "1.4")
    @k1b
    public static final Boolean reduceRightIndexedOrNull(@dza boolean[] zArr, @dza an6<? super Integer, ? super Boolean, ? super Boolean, Boolean> an6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = getLastIndex(zArr);
        if (lastIndex < 0) {
            return null;
        }
        boolean zBooleanValue = zArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            zBooleanValue = an6Var.invoke(Integer.valueOf(i2), Boolean.valueOf(zArr[i2]), Boolean.valueOf(zBooleanValue)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Boolean reduceRightOrNull(@dza boolean[] zArr, @dza wm6<? super Boolean, ? super Boolean, Boolean> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = getLastIndex(zArr);
        if (lastIndex < 0) {
            return null;
        }
        boolean zBooleanValue = zArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            zBooleanValue = wm6Var.invoke(Boolean.valueOf(zArr[i2]), Boolean.valueOf(zBooleanValue)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    @dza
    public static final <T> T[] sliceArray(@dza T[] tArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? (T[]) q70.copyOfRange(tArr, 0, 0) : (T[]) q70.copyOfRange(tArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1);
    }

    @nxe(version = "1.4")
    public static void sortDescending(@dza int[] iArr, int i2, int i3) {
        t08.checkNotNullParameter(iArr, "<this>");
        q70.sort(iArr, i2, i3);
        reverse(iArr, i2, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <T, R, V> List<V> zip(@dza T[] tArr, @dza Iterable<? extends R> iterable, @dza wm6<? super T, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = tArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i2 = 0;
        for (R r2 : iterable) {
            if (i2 >= length) {
                break;
            }
            arrayList.add(wm6Var.invoke(tArr[i2], r2));
            i2++;
        }
        return arrayList;
    }

    @dza
    public static final <K, V> Map<K, V> associate(@dza boolean[] zArr, @dza gm6<? super Boolean, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(zArr.length), 16));
        for (boolean z : zArr) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(Boolean.valueOf(z));
            linkedHashMap.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @dza
    public static final <K> Map<K, Boolean> associateBy(@dza boolean[] zArr, @dza gm6<? super Boolean, ? extends K> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(zArr.length), 16));
        for (boolean z : zArr) {
            linkedHashMap.put(gm6Var.invoke(Boolean.valueOf(z)), Boolean.valueOf(z));
        }
        return linkedHashMap;
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M associateByTo(@dza float[] fArr, @dza M m2, @dza gm6<? super Float, ? extends K> gm6Var, @dza gm6<? super Float, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (float f2 : fArr) {
            m2.put(gm6Var.invoke(Float.valueOf(f2)), gm6Var2.invoke(Float.valueOf(f2)));
        }
        return m2;
    }

    @dza
    public static final List<Boolean> dropLastWhile(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = getLastIndex(zArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Boolean.valueOf(zArr[lastIndex])).booleanValue()) {
                return take(zArr, lastIndex + 1);
            }
        }
        return t82.emptyList();
    }

    @dza
    public static final <R> List<R> flatMap(@dza boolean[] zArr, @dza gm6<? super Boolean, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        for (boolean z : zArr) {
            y82.addAll(arrayList, gm6Var.invoke(Boolean.valueOf(z)));
        }
        return arrayList;
    }

    @dza
    public static final <K, M extends Map<? super K, List<Long>>> M groupByTo(@dza long[] jArr, @dza M m2, @dza gm6<? super Long, ? extends K> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (long j2 : jArr) {
            K kInvoke = gm6Var.invoke(Long.valueOf(j2));
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Long.valueOf(j2));
        }
        return m2;
    }

    @fb8(name = "maxOrThrow")
    @nxe(version = "1.7")
    public static int maxOrThrow(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (iArr.length != 0) {
            int i2 = iArr[0];
            int lastIndex = getLastIndex(iArr);
            int i3 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int i4 = iArr[i3];
                    if (i2 < i4) {
                        i2 = i4;
                    }
                    if (i3 == lastIndex) {
                        break;
                    }
                    i3++;
                }
            }
            return i2;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minOrThrow")
    @nxe(version = "1.7")
    public static int minOrThrow(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (iArr.length != 0) {
            int i2 = iArr[0];
            int lastIndex = getLastIndex(iArr);
            int i3 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int i4 = iArr[i3];
                    if (i2 > i4) {
                        i2 = i4;
                    }
                    if (i3 == lastIndex) {
                        break;
                    }
                    i3++;
                }
            }
            return i2;
        }
        throw new NoSuchElementException();
    }

    @dza
    public static final zvb<List<Long>, List<Long>> partition(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (long j2 : jArr) {
            if (gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                arrayList.add(Long.valueOf(j2));
            } else {
                arrayList2.add(Long.valueOf(j2));
            }
        }
        return new zvb<>(arrayList, arrayList2);
    }

    public static final boolean reduceRight(@dza boolean[] zArr, @dza wm6<? super Boolean, ? super Boolean, Boolean> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = getLastIndex(zArr);
        if (lastIndex >= 0) {
            boolean zBooleanValue = zArr[lastIndex];
            for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
                zBooleanValue = wm6Var.invoke(Boolean.valueOf(zArr[i2]), Boolean.valueOf(zBooleanValue)).booleanValue();
            }
            return zBooleanValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final boolean reduceRightIndexed(@dza boolean[] zArr, @dza an6<? super Integer, ? super Boolean, ? super Boolean, Boolean> an6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = getLastIndex(zArr);
        if (lastIndex >= 0) {
            boolean zBooleanValue = zArr[lastIndex];
            for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
                zBooleanValue = an6Var.invoke(Integer.valueOf(i2), Boolean.valueOf(zArr[i2]), Boolean.valueOf(zBooleanValue)).booleanValue();
            }
            return zBooleanValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    @dza
    public static final boolean[] reversedArray(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        if (zArr.length == 0) {
            return zArr;
        }
        boolean[] zArr2 = new boolean[zArr.length];
        int lastIndex = getLastIndex(zArr);
        if (lastIndex >= 0) {
            int i2 = 0;
            while (true) {
                zArr2[lastIndex - i2] = zArr[i2];
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return zArr2;
    }

    public static final boolean single(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        int length = zArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return zArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @dza
    public static final List<Short> slice(@dza short[] sArr, @dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(iterable, "indices");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Short.valueOf(sArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @dza
    public static final List<Long> take(@dza long[] jArr, int i2) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t82.emptyList();
        }
        if (i2 >= jArr.length) {
            return toList(jArr);
        }
        if (i2 == 1) {
            return s82.listOf(Long.valueOf(jArr[0]));
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        for (long j2 : jArr) {
            arrayList.add(Long.valueOf(j2));
            i3++;
            if (i3 == i2) {
                break;
            }
        }
        return arrayList;
    }

    @dza
    public static final List<Long> takeLast(@dza long[] jArr, int i2) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t82.emptyList();
        }
        int length = jArr.length;
        if (i2 >= length) {
            return toList(jArr);
        }
        if (i2 == 1) {
            return s82.listOf(Long.valueOf(jArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = length - i2; i3 < length; i3++) {
            arrayList.add(Long.valueOf(jArr[i3]));
        }
        return arrayList;
    }

    @dza
    public static final List<Boolean> takeLastWhile(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = getLastIndex(zArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Boolean.valueOf(zArr[lastIndex])).booleanValue()) {
                return drop(zArr, lastIndex + 1);
            }
        }
        return toList(zArr);
    }

    @dza
    public static final List<Boolean> takeWhile(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (boolean z : zArr) {
            if (!gm6Var.invoke(Boolean.valueOf(z)).booleanValue()) {
                break;
            }
            arrayList.add(Boolean.valueOf(z));
        }
        return arrayList;
    }

    @dza
    public static final List<Boolean> toList(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        int length = zArr.length;
        if (length == 0) {
            return t82.emptyList();
        }
        if (length != 1) {
            return toMutableList(zArr);
        }
        return s82.listOf(Boolean.valueOf(zArr[0]));
    }

    @dza
    public static final Set<Boolean> toSet(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        int length = zArr.length;
        if (length == 0) {
            return vne.emptySet();
        }
        if (length != 1) {
            return (Set) toCollection(zArr, new LinkedHashSet(og9.mapCapacity(zArr.length)));
        }
        return une.setOf(Boolean.valueOf(zArr[0]));
    }

    public static final byte first(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (byte b2 : bArr) {
            if (gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                return b2;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @nxe(version = "1.4")
    @k1b
    public static final Float maxWithOrNull(@dza float[] fArr, @dza Comparator<? super Float> comparator) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (fArr.length == 0) {
            return null;
        }
        float f2 = fArr[0];
        int lastIndex = getLastIndex(fArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                float f3 = fArr[i2];
                if (comparator.compare(Float.valueOf(f2), Float.valueOf(f3)) < 0) {
                    f2 = f3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(f2);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Float minWithOrNull(@dza float[] fArr, @dza Comparator<? super Float> comparator) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (fArr.length == 0) {
            return null;
        }
        float f2 = fArr[0];
        int lastIndex = getLastIndex(fArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                float f3 = fArr[i2];
                if (comparator.compare(Float.valueOf(f2), Float.valueOf(f3)) > 0) {
                    f2 = f3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(f2);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Double reduceIndexedOrNull(@dza double[] dArr, @dza an6<? super Integer, ? super Double, ? super Double, Double> an6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = dArr[0];
        int lastIndex = getLastIndex(dArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = an6Var.invoke(Integer.valueOf(i2), Double.valueOf(dDoubleValue), Double.valueOf(dArr[i2])).doubleValue();
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Double reduceOrNull(@dza double[] dArr, @dza wm6<? super Double, ? super Double, Double> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = dArr[0];
        int lastIndex = getLastIndex(dArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = wm6Var.invoke(Double.valueOf(dDoubleValue), Double.valueOf(dArr[i2])).doubleValue();
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @nxe(version = "1.4")
    public static final void shuffle(@dza long[] jArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        for (int lastIndex = getLastIndex(jArr); lastIndex > 0; lastIndex--) {
            int iNextInt = j6dVar.nextInt(lastIndex + 1);
            long j2 = jArr[lastIndex];
            jArr[lastIndex] = jArr[iNextInt];
            jArr[iNextInt] = j2;
        }
    }

    @k1b
    public static final Boolean singleOrNull(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Boolean boolValueOf = null;
        boolean z = false;
        for (boolean z2 : zArr) {
            if (gm6Var.invoke(Boolean.valueOf(z2)).booleanValue()) {
                if (z) {
                    return null;
                }
                boolValueOf = Boolean.valueOf(z2);
                z = true;
            }
        }
        if (z) {
            return boolValueOf;
        }
        return null;
    }

    @dza
    public static byte[] sliceArray(@dza byte[] bArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? new byte[0] : q70.copyOfRange(bArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1);
    }

    @nxe(version = "1.4")
    public static void sortDescending(@dza long[] jArr, int i2, int i3) {
        t08.checkNotNullParameter(jArr, "<this>");
        q70.sort(jArr, i2, i3);
        reverse(jArr, i2, i3);
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M associateByTo(@dza double[] dArr, @dza M m2, @dza gm6<? super Double, ? extends K> gm6Var, @dza gm6<? super Double, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (double d2 : dArr) {
            m2.put(gm6Var.invoke(Double.valueOf(d2)), gm6Var2.invoke(Double.valueOf(d2)));
        }
        return m2;
    }

    @dza
    public static final <K> List<Float> distinctBy(@dza float[] fArr, @dza gm6<? super Float, ? extends K> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (float f2 : fArr) {
            if (hashSet.add(gm6Var.invoke(Float.valueOf(f2)))) {
                arrayList.add(Float.valueOf(f2));
            }
        }
        return arrayList;
    }

    @dza
    public static final List<Double> dropWhile(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (double d2 : dArr) {
            if (z) {
                arrayList.add(Double.valueOf(d2));
            } else if (!gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                arrayList.add(Double.valueOf(d2));
                z = true;
            }
        }
        return arrayList;
    }

    @k1b
    public static final Boolean lastOrNull(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = zArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i2 = length - 1;
            boolean z = zArr[length];
            if (gm6Var.invoke(Boolean.valueOf(z)).booleanValue()) {
                return Boolean.valueOf(z);
            }
            if (i2 < 0) {
                return null;
            }
            length = i2;
        }
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final double maxOf(float[] fArr, gm6<? super Float, Double> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length != 0) {
            double dDoubleValue = gm6Var.invoke(Float.valueOf(fArr[0])).doubleValue();
            int lastIndex = getLastIndex(fArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(Float.valueOf(fArr[i2])).doubleValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final Double m52maxOfOrNull(float[] fArr, gm6<? super Float, Double> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(Float.valueOf(fArr[0])).doubleValue();
        int lastIndex = getLastIndex(fArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(Float.valueOf(fArr[i2])).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R maxOfWith(float[] fArr, Comparator<? super R> comparator, gm6<? super Float, ? extends R> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length != 0) {
            R rInvoke = gm6Var.invoke(Float.valueOf(fArr[0]));
            int lastIndex = getLastIndex(fArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Float.valueOf(fArr[i2]));
                    if (comparator.compare(rInvoke, rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R maxOfWithOrNull(double[] dArr, Comparator<? super R> comparator, gm6<? super Double, ? extends R> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Double.valueOf(dArr[0]));
        int lastIndex = getLastIndex(dArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Double.valueOf(dArr[i2]));
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @fb8(name = "maxWithOrThrow")
    @nxe(version = "1.7")
    public static final float maxWithOrThrow(@dza float[] fArr, @dza Comparator<? super Float> comparator) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (fArr.length != 0) {
            float f2 = fArr[0];
            int lastIndex = getLastIndex(fArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    float f3 = fArr[i2];
                    if (comparator.compare(Float.valueOf(f2), Float.valueOf(f3)) < 0) {
                        f2 = f3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return f2;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final double minOf(float[] fArr, gm6<? super Float, Double> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length != 0) {
            double dDoubleValue = gm6Var.invoke(Float.valueOf(fArr[0])).doubleValue();
            int lastIndex = getLastIndex(fArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(Float.valueOf(fArr[i2])).doubleValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final Double m88minOfOrNull(float[] fArr, gm6<? super Float, Double> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(Float.valueOf(fArr[0])).doubleValue();
        int lastIndex = getLastIndex(fArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(Float.valueOf(fArr[i2])).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R minOfWith(float[] fArr, Comparator<? super R> comparator, gm6<? super Float, ? extends R> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length != 0) {
            R rInvoke = gm6Var.invoke(Float.valueOf(fArr[0]));
            int lastIndex = getLastIndex(fArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Float.valueOf(fArr[i2]));
                    if (comparator.compare(rInvoke, rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R minOfWithOrNull(double[] dArr, Comparator<? super R> comparator, gm6<? super Double, ? extends R> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Double.valueOf(dArr[0]));
        int lastIndex = getLastIndex(dArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Double.valueOf(dArr[i2]));
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @fb8(name = "minWithOrThrow")
    @nxe(version = "1.7")
    public static final float minWithOrThrow(@dza float[] fArr, @dza Comparator<? super Float> comparator) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (fArr.length != 0) {
            float f2 = fArr[0];
            int lastIndex = getLastIndex(fArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    float f3 = fArr[i2];
                    if (comparator.compare(Float.valueOf(f2), Float.valueOf(f3)) > 0) {
                        f2 = f3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return f2;
        }
        throw new NoSuchElementException();
    }

    @nxe(version = "1.3")
    public static final boolean random(@dza boolean[] zArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (zArr.length != 0) {
            return zArr[j6dVar.nextInt(zArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final double reduce(@dza double[] dArr, @dza wm6<? super Double, ? super Double, Double> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (dArr.length != 0) {
            double dDoubleValue = dArr[0];
            int lastIndex = getLastIndex(dArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = wm6Var.invoke(Double.valueOf(dDoubleValue), Double.valueOf(dArr[i2])).doubleValue();
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dDoubleValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final double reduceIndexed(@dza double[] dArr, @dza an6<? super Integer, ? super Double, ? super Double, Double> an6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (dArr.length != 0) {
            double dDoubleValue = dArr[0];
            int lastIndex = getLastIndex(dArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = an6Var.invoke(Integer.valueOf(i2), Double.valueOf(dDoubleValue), Double.valueOf(dArr[i2])).doubleValue();
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dDoubleValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final void reverse(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        int length = (dArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int lastIndex = getLastIndex(dArr);
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            double d2 = dArr[i2];
            dArr[i2] = dArr[lastIndex];
            dArr[lastIndex] = d2;
            lastIndex--;
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> runningFold(double[] dArr, R r2, wm6<? super R, ? super Double, ? extends R> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (dArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(dArr.length + 1);
        arrayList.add(r2);
        for (double d2 : dArr) {
            r2 = wm6Var.invoke(r2, Double.valueOf(d2));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> runningFoldIndexed(double[] dArr, R r2, an6<? super Integer, ? super R, ? super Double, ? extends R> an6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (dArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(dArr.length + 1);
        arrayList.add(r2);
        int length = dArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, Double.valueOf(dArr[i2]));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final List<Float> runningReduce(float[] fArr, wm6<? super Float, ? super Float, Float> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (fArr.length == 0) {
            return t82.emptyList();
        }
        float fFloatValue = fArr[0];
        ArrayList arrayList = new ArrayList(fArr.length);
        arrayList.add(Float.valueOf(fFloatValue));
        int length = fArr.length;
        for (int i2 = 1; i2 < length; i2++) {
            fFloatValue = wm6Var.invoke(Float.valueOf(fFloatValue), Float.valueOf(fArr[i2])).floatValue();
            arrayList.add(Float.valueOf(fFloatValue));
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final List<Float> runningReduceIndexed(float[] fArr, an6<? super Integer, ? super Float, ? super Float, Float> an6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (fArr.length == 0) {
            return t82.emptyList();
        }
        float fFloatValue = fArr[0];
        ArrayList arrayList = new ArrayList(fArr.length);
        arrayList.add(Float.valueOf(fFloatValue));
        int length = fArr.length;
        for (int i2 = 1; i2 < length; i2++) {
            fFloatValue = an6Var.invoke(Integer.valueOf(i2), Float.valueOf(fFloatValue), Float.valueOf(fArr[i2])).floatValue();
            arrayList.add(Float.valueOf(fFloatValue));
        }
        return arrayList;
    }

    public static final short first(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (short s2 : sArr) {
            if (gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                return s2;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final byte last(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = bArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                byte b2 = bArr[length];
                if (gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                    return b2;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character reduceRightIndexedOrNull(@dza char[] cArr, @dza an6<? super Integer, ? super Character, ? super Character, Character> an6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = getLastIndex(cArr);
        if (lastIndex < 0) {
            return null;
        }
        char cCharValue = cArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            cCharValue = an6Var.invoke(Integer.valueOf(i2), Character.valueOf(cArr[i2]), Character.valueOf(cCharValue)).charValue();
        }
        return Character.valueOf(cCharValue);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character reduceRightOrNull(@dza char[] cArr, @dza wm6<? super Character, ? super Character, Character> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = getLastIndex(cArr);
        if (lastIndex < 0) {
            return null;
        }
        char cCharValue = cArr[lastIndex];
        for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
            cCharValue = wm6Var.invoke(Character.valueOf(cArr[i2]), Character.valueOf(cCharValue)).charValue();
        }
        return Character.valueOf(cCharValue);
    }

    @dza
    public static short[] sliceArray(@dza short[] sArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? new short[0] : q70.copyOfRange(sArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1);
    }

    @nxe(version = "1.4")
    public static void sortDescending(@dza float[] fArr, int i2, int i3) {
        t08.checkNotNullParameter(fArr, "<this>");
        q70.sort(fArr, i2, i3);
        reverse(fArr, i2, i3);
    }

    @dza
    public static final <R, V> List<V> zip(@dza byte[] bArr, @dza Iterable<? extends R> iterable, @dza wm6<? super Byte, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = bArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i2 = 0;
        for (R r2 : iterable) {
            if (i2 >= length) {
                break;
            }
            arrayList.add(wm6Var.invoke(Byte.valueOf(bArr[i2]), r2));
            i2++;
        }
        return arrayList;
    }

    @dza
    public static final <K, V> Map<K, V> associate(@dza char[] cArr, @dza gm6<? super Character, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(cArr.length), 16));
        for (char c2 : cArr) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(Character.valueOf(c2));
            linkedHashMap.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @dza
    public static final <K> Map<K, Character> associateBy(@dza char[] cArr, @dza gm6<? super Character, ? extends K> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(cArr.length), 16));
        for (char c2 : cArr) {
            linkedHashMap.put(gm6Var.invoke(Character.valueOf(c2)), Character.valueOf(c2));
        }
        return linkedHashMap;
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M associateByTo(@dza boolean[] zArr, @dza M m2, @dza gm6<? super Boolean, ? extends K> gm6Var, @dza gm6<? super Boolean, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (boolean z : zArr) {
            m2.put(gm6Var.invoke(Boolean.valueOf(z)), gm6Var2.invoke(Boolean.valueOf(z)));
        }
        return m2;
    }

    @dza
    public static final List<Character> dropLastWhile(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = getLastIndex(cArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Character.valueOf(cArr[lastIndex])).booleanValue()) {
                return take(cArr, lastIndex + 1);
            }
        }
        return t82.emptyList();
    }

    @dza
    public static final <R> List<R> flatMap(@dza char[] cArr, @dza gm6<? super Character, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        for (char c2 : cArr) {
            y82.addAll(arrayList, gm6Var.invoke(Character.valueOf(c2)));
        }
        return arrayList;
    }

    @dza
    public static final <K> Map<K, List<Long>> groupBy(@dza long[] jArr, @dza gm6<? super Long, ? extends K> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (long j2 : jArr) {
            K kInvoke = gm6Var.invoke(Long.valueOf(j2));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Long.valueOf(j2));
        }
        return linkedHashMap;
    }

    @fb8(name = "maxByOrThrow")
    @nxe(version = "1.7")
    public static final <R extends Comparable<? super R>> long maxByOrThrow(@dza long[] jArr, @dza gm6<? super Long, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length != 0) {
            long j2 = jArr[0];
            int lastIndex = getLastIndex(jArr);
            if (lastIndex == 0) {
                return j2;
            }
            R rInvoke = gm6Var.invoke(Long.valueOf(j2));
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long j3 = jArr[i2];
                    R rInvoke2 = gm6Var.invoke(Long.valueOf(j3));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        j2 = j3;
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return j2;
        }
        throw new NoSuchElementException();
    }

    @nxe(version = "1.4")
    @k1b
    public static final Long maxOrNull(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (jArr.length == 0) {
            return null;
        }
        long j2 = jArr[0];
        int lastIndex = getLastIndex(jArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j3 = jArr[i2];
                if (j2 < j3) {
                    j2 = j3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Long.valueOf(j2);
    }

    @fb8(name = "minByOrThrow")
    @nxe(version = "1.7")
    public static final <R extends Comparable<? super R>> long minByOrThrow(@dza long[] jArr, @dza gm6<? super Long, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length != 0) {
            long j2 = jArr[0];
            int lastIndex = getLastIndex(jArr);
            if (lastIndex == 0) {
                return j2;
            }
            R rInvoke = gm6Var.invoke(Long.valueOf(j2));
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long j3 = jArr[i2];
                    R rInvoke2 = gm6Var.invoke(Long.valueOf(j3));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        j2 = j3;
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return j2;
        }
        throw new NoSuchElementException();
    }

    @nxe(version = "1.4")
    @k1b
    public static final Long minOrNull(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (jArr.length == 0) {
            return null;
        }
        long j2 = jArr[0];
        int lastIndex = getLastIndex(jArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j3 = jArr[i2];
                if (j2 > j3) {
                    j2 = j3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Long.valueOf(j2);
    }

    public static final char reduceRight(@dza char[] cArr, @dza wm6<? super Character, ? super Character, Character> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = getLastIndex(cArr);
        if (lastIndex >= 0) {
            char cCharValue = cArr[lastIndex];
            for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
                cCharValue = wm6Var.invoke(Character.valueOf(cArr[i2]), Character.valueOf(cCharValue)).charValue();
            }
            return cCharValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final char reduceRightIndexed(@dza char[] cArr, @dza an6<? super Integer, ? super Character, ? super Character, Character> an6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = getLastIndex(cArr);
        if (lastIndex >= 0) {
            char cCharValue = cArr[lastIndex];
            for (int i2 = lastIndex - 1; i2 >= 0; i2--) {
                cCharValue = an6Var.invoke(Integer.valueOf(i2), Character.valueOf(cArr[i2]), Character.valueOf(cCharValue)).charValue();
            }
            return cCharValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    @dza
    public static final char[] reversedArray(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (cArr.length == 0) {
            return cArr;
        }
        char[] cArr2 = new char[cArr.length];
        int lastIndex = getLastIndex(cArr);
        if (lastIndex >= 0) {
            int i2 = 0;
            while (true) {
                cArr2[lastIndex - i2] = cArr[i2];
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return cArr2;
    }

    public static char single(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @k1b
    public static final Character singleOrNull(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Character chValueOf = null;
        boolean z = false;
        for (char c2 : cArr) {
            if (gm6Var.invoke(Character.valueOf(c2)).booleanValue()) {
                if (z) {
                    return null;
                }
                chValueOf = Character.valueOf(c2);
                z = true;
            }
        }
        if (z) {
            return chValueOf;
        }
        return null;
    }

    @dza
    public static final List<Character> takeLastWhile(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = getLastIndex(cArr); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Character.valueOf(cArr[lastIndex])).booleanValue()) {
                return drop(cArr, lastIndex + 1);
            }
        }
        return toList(cArr);
    }

    @dza
    public static final List<Character> takeWhile(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (char c2 : cArr) {
            if (!gm6Var.invoke(Character.valueOf(c2)).booleanValue()) {
                break;
            }
            arrayList.add(Character.valueOf(c2));
        }
        return arrayList;
    }

    @dza
    public static final List<Character> toList(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            return t82.emptyList();
        }
        if (length != 1) {
            return toMutableList(cArr);
        }
        return s82.listOf(Character.valueOf(cArr[0]));
    }

    @dza
    public static final Set<Character> toSet(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            return vne.emptySet();
        }
        if (length != 1) {
            return (Set) toCollection(cArr, new LinkedHashSet(og9.mapCapacity(y6d.coerceAtMost(cArr.length, 128))));
        }
        return une.setOf(Character.valueOf(cArr[0]));
    }

    public static final int first(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int i2 : iArr) {
            if (gm6Var.invoke(Integer.valueOf(i2)).booleanValue()) {
                return i2;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @k1b
    public static final Character lastOrNull(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = cArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i2 = length - 1;
            char c2 = cArr[length];
            if (gm6Var.invoke(Character.valueOf(c2)).booleanValue()) {
                return Character.valueOf(c2);
            }
            if (i2 < 0) {
                return null;
            }
            length = i2;
        }
    }

    @fb8(name = "maxOrThrow")
    @nxe(version = "1.7")
    public static final long maxOrThrow(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (jArr.length != 0) {
            long j2 = jArr[0];
            int lastIndex = getLastIndex(jArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long j3 = jArr[i2];
                    if (j2 < j3) {
                        j2 = j3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return j2;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minOrThrow")
    @nxe(version = "1.7")
    public static final long minOrThrow(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (jArr.length != 0) {
            long j2 = jArr[0];
            int lastIndex = getLastIndex(jArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long j3 = jArr[i2];
                    if (j2 > j3) {
                        j2 = j3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return j2;
        }
        throw new NoSuchElementException();
    }

    @nxe(version = "1.3")
    public static final char random(@dza char[] cArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (cArr.length != 0) {
            return cArr[j6dVar.nextInt(cArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @dza
    public static final List<Integer> slice(@dza int[] iArr, @dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(iterable, "indices");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(iArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @dza
    public static int[] sliceArray(@dza int[] iArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? new int[0] : q70.copyOfRange(iArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1);
    }

    @nxe(version = "1.4")
    public static final void sortDescending(@dza double[] dArr, int i2, int i3) {
        t08.checkNotNullParameter(dArr, "<this>");
        q70.sort(dArr, i2, i3);
        reverse(dArr, i2, i3);
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M associateByTo(@dza char[] cArr, @dza M m2, @dza gm6<? super Character, ? extends K> gm6Var, @dza gm6<? super Character, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (char c2 : cArr) {
            m2.put(gm6Var.invoke(Character.valueOf(c2)), gm6Var2.invoke(Character.valueOf(c2)));
        }
        return m2;
    }

    @dza
    public static final <A extends Appendable> A joinTo(@dza float[] fArr, @dza A a2, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super Float, ? extends CharSequence> gm6Var) throws IOException {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(a2, "buffer");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        a2.append(charSequence2);
        int i3 = 0;
        for (float f2 : fArr) {
            i3++;
            if (i3 > 1) {
                a2.append(charSequence);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            if (gm6Var != null) {
                a2.append(gm6Var.invoke(Float.valueOf(f2)));
            } else {
                a2.append(String.valueOf(f2));
            }
        }
        if (i2 >= 0 && i3 > i2) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <R extends Comparable<? super R>> Long maxByOrNull(@dza long[] jArr, @dza gm6<? super Long, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length == 0) {
            return null;
        }
        long j2 = jArr[0];
        int lastIndex = getLastIndex(jArr);
        if (lastIndex == 0) {
            return Long.valueOf(j2);
        }
        R rInvoke = gm6Var.invoke(Long.valueOf(j2));
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j3 = jArr[i2];
                R rInvoke2 = gm6Var.invoke(Long.valueOf(j3));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    j2 = j3;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Long.valueOf(j2);
    }

    @nxe(version = "1.4")
    @k1b
    public static final <R extends Comparable<? super R>> Long minByOrNull(@dza long[] jArr, @dza gm6<? super Long, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length == 0) {
            return null;
        }
        long j2 = jArr[0];
        int lastIndex = getLastIndex(jArr);
        if (lastIndex == 0) {
            return Long.valueOf(j2);
        }
        R rInvoke = gm6Var.invoke(Long.valueOf(j2));
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j3 = jArr[i2];
                R rInvoke2 = gm6Var.invoke(Long.valueOf(j3));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    j2 = j3;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Long.valueOf(j2);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Boolean reduceIndexedOrNull(@dza boolean[] zArr, @dza an6<? super Integer, ? super Boolean, ? super Boolean, Boolean> an6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (zArr.length == 0) {
            return null;
        }
        boolean zBooleanValue = zArr[0];
        int lastIndex = getLastIndex(zArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                zBooleanValue = an6Var.invoke(Integer.valueOf(i2), Boolean.valueOf(zBooleanValue), Boolean.valueOf(zArr[i2])).booleanValue();
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Boolean.valueOf(zBooleanValue);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Boolean reduceOrNull(@dza boolean[] zArr, @dza wm6<? super Boolean, ? super Boolean, Boolean> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (zArr.length == 0) {
            return null;
        }
        boolean zBooleanValue = zArr[0];
        int lastIndex = getLastIndex(zArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                zBooleanValue = wm6Var.invoke(Boolean.valueOf(zBooleanValue), Boolean.valueOf(zArr[i2])).booleanValue();
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Boolean.valueOf(zBooleanValue);
    }

    @nxe(version = "1.4")
    public static final void shuffle(@dza float[] fArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        for (int lastIndex = getLastIndex(fArr); lastIndex > 0; lastIndex--) {
            int iNextInt = j6dVar.nextInt(lastIndex + 1);
            float f2 = fArr[lastIndex];
            fArr[lastIndex] = fArr[iNextInt];
            fArr[iNextInt] = f2;
        }
    }

    @dza
    public static final List<Boolean> dropWhile(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (boolean z2 : zArr) {
            if (z) {
                arrayList.add(Boolean.valueOf(z2));
            } else if (!gm6Var.invoke(Boolean.valueOf(z2)).booleanValue()) {
                arrayList.add(Boolean.valueOf(z2));
                z = true;
            }
        }
        return arrayList;
    }

    public static final long first(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (long j2 : jArr) {
            if (gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                return j2;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @dza
    public static final <K, M extends Map<? super K, List<Float>>> M groupByTo(@dza float[] fArr, @dza M m2, @dza gm6<? super Float, ? extends K> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (float f2 : fArr) {
            K kInvoke = gm6Var.invoke(Float.valueOf(f2));
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Float.valueOf(f2));
        }
        return m2;
    }

    public static final short last(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = sArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                short s2 = sArr[length];
                if (gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                    return s2;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R maxOfWithOrNull(boolean[] zArr, Comparator<? super R> comparator, gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Boolean.valueOf(zArr[0]));
        int lastIndex = getLastIndex(zArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Boolean.valueOf(zArr[i2]));
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Double maxWithOrNull(@dza double[] dArr, @dza Comparator<? super Double> comparator) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (dArr.length == 0) {
            return null;
        }
        double d2 = dArr[0];
        int lastIndex = getLastIndex(dArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                double d3 = dArr[i2];
                if (comparator.compare(Double.valueOf(d2), Double.valueOf(d3)) < 0) {
                    d2 = d3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(d2);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R minOfWithOrNull(boolean[] zArr, Comparator<? super R> comparator, gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Boolean.valueOf(zArr[0]));
        int lastIndex = getLastIndex(zArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Boolean.valueOf(zArr[i2]));
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Double minWithOrNull(@dza double[] dArr, @dza Comparator<? super Double> comparator) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (dArr.length == 0) {
            return null;
        }
        double d2 = dArr[0];
        int lastIndex = getLastIndex(dArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                double d3 = dArr[i2];
                if (comparator.compare(Double.valueOf(d2), Double.valueOf(d3)) > 0) {
                    d2 = d3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(d2);
    }

    @dza
    public static final zvb<List<Float>, List<Float>> partition(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (float f2 : fArr) {
            if (gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                arrayList.add(Float.valueOf(f2));
            } else {
                arrayList2.add(Float.valueOf(f2));
            }
        }
        return new zvb<>(arrayList, arrayList2);
    }

    public static final boolean reduce(@dza boolean[] zArr, @dza wm6<? super Boolean, ? super Boolean, Boolean> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (zArr.length != 0) {
            boolean zBooleanValue = zArr[0];
            int lastIndex = getLastIndex(zArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    zBooleanValue = wm6Var.invoke(Boolean.valueOf(zBooleanValue), Boolean.valueOf(zArr[i2])).booleanValue();
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return zBooleanValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final boolean reduceIndexed(@dza boolean[] zArr, @dza an6<? super Integer, ? super Boolean, ? super Boolean, Boolean> an6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (zArr.length != 0) {
            boolean zBooleanValue = zArr[0];
            int lastIndex = getLastIndex(zArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    zBooleanValue = an6Var.invoke(Integer.valueOf(i2), Boolean.valueOf(zBooleanValue), Boolean.valueOf(zArr[i2])).booleanValue();
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return zBooleanValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final void reverse(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        int length = (zArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int lastIndex = getLastIndex(zArr);
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            boolean z = zArr[i2];
            zArr[i2] = zArr[lastIndex];
            zArr[lastIndex] = z;
            lastIndex--;
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> runningFold(boolean[] zArr, R r2, wm6<? super R, ? super Boolean, ? extends R> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (zArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(zArr.length + 1);
        arrayList.add(r2);
        for (boolean z : zArr) {
            r2 = wm6Var.invoke(r2, Boolean.valueOf(z));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> runningFoldIndexed(boolean[] zArr, R r2, an6<? super Integer, ? super R, ? super Boolean, ? extends R> an6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (zArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(zArr.length + 1);
        arrayList.add(r2);
        int length = zArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, Boolean.valueOf(zArr[i2]));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @dza
    public static long[] sliceArray(@dza long[] jArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? new long[0] : q70.copyOfRange(jArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1);
    }

    @nxe(version = "1.4")
    public static final void sortDescending(@dza char[] cArr, int i2, int i3) {
        t08.checkNotNullParameter(cArr, "<this>");
        q70.sort(cArr, i2, i3);
        reverse(cArr, i2, i3);
    }

    @dza
    public static final List<Float> take(@dza float[] fArr, int i2) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t82.emptyList();
        }
        if (i2 >= fArr.length) {
            return toList(fArr);
        }
        if (i2 == 1) {
            return s82.listOf(Float.valueOf(fArr[0]));
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        for (float f2 : fArr) {
            arrayList.add(Float.valueOf(f2));
            i3++;
            if (i3 == i2) {
                break;
            }
        }
        return arrayList;
    }

    @dza
    public static final List<Float> takeLast(@dza float[] fArr, int i2) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t82.emptyList();
        }
        int length = fArr.length;
        if (i2 >= length) {
            return toList(fArr);
        }
        if (i2 == 1) {
            return s82.listOf(Float.valueOf(fArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = length - i2; i3 < length; i3++) {
            arrayList.add(Float.valueOf(fArr[i3]));
        }
        return arrayList;
    }

    @dza
    public static final <R, V> List<V> zip(@dza short[] sArr, @dza Iterable<? extends R> iterable, @dza wm6<? super Short, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = sArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i2 = 0;
        for (R r2 : iterable) {
            if (i2 >= length) {
                break;
            }
            arrayList.add(wm6Var.invoke(Short.valueOf(sArr[i2]), r2));
            i2++;
        }
        return arrayList;
    }

    @dza
    public static final <T, K, V> Map<K, V> associateBy(@dza T[] tArr, @dza gm6<? super T, ? extends K> gm6Var, @dza gm6<? super T, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(tArr.length), 16));
        for (T t : tArr) {
            linkedHashMap.put(gm6Var.invoke(t), gm6Var2.invoke(t));
        }
        return linkedHashMap;
    }

    @dza
    public static final <K> List<Double> distinctBy(@dza double[] dArr, @dza gm6<? super Double, ? extends K> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (double d2 : dArr) {
            if (hashSet.add(gm6Var.invoke(Double.valueOf(d2)))) {
                arrayList.add(Double.valueOf(d2));
            }
        }
        return arrayList;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final double maxOf(double[] dArr, gm6<? super Double, Double> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length != 0) {
            double dDoubleValue = gm6Var.invoke(Double.valueOf(dArr[0])).doubleValue();
            int lastIndex = getLastIndex(dArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(Double.valueOf(dArr[i2])).doubleValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final Double m51maxOfOrNull(double[] dArr, gm6<? super Double, Double> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(Double.valueOf(dArr[0])).doubleValue();
        int lastIndex = getLastIndex(dArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(Double.valueOf(dArr[i2])).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R maxOfWith(double[] dArr, Comparator<? super R> comparator, gm6<? super Double, ? extends R> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length != 0) {
            R rInvoke = gm6Var.invoke(Double.valueOf(dArr[0]));
            int lastIndex = getLastIndex(dArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Double.valueOf(dArr[i2]));
                    if (comparator.compare(rInvoke, rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "maxWithOrThrow")
    @nxe(version = "1.7")
    public static final double maxWithOrThrow(@dza double[] dArr, @dza Comparator<? super Double> comparator) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (dArr.length != 0) {
            double d2 = dArr[0];
            int lastIndex = getLastIndex(dArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    double d3 = dArr[i2];
                    if (comparator.compare(Double.valueOf(d2), Double.valueOf(d3)) < 0) {
                        d2 = d3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return d2;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final double minOf(double[] dArr, gm6<? super Double, Double> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length != 0) {
            double dDoubleValue = gm6Var.invoke(Double.valueOf(dArr[0])).doubleValue();
            int lastIndex = getLastIndex(dArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(Double.valueOf(dArr[i2])).doubleValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final Double m87minOfOrNull(double[] dArr, gm6<? super Double, Double> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(Double.valueOf(dArr[0])).doubleValue();
        int lastIndex = getLastIndex(dArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(Double.valueOf(dArr[i2])).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R minOfWith(double[] dArr, Comparator<? super R> comparator, gm6<? super Double, ? extends R> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length != 0) {
            R rInvoke = gm6Var.invoke(Double.valueOf(dArr[0]));
            int lastIndex = getLastIndex(dArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Double.valueOf(dArr[i2]));
                    if (comparator.compare(rInvoke, rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minWithOrThrow")
    @nxe(version = "1.7")
    public static final double minWithOrThrow(@dza double[] dArr, @dza Comparator<? super Double> comparator) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (dArr.length != 0) {
            double d2 = dArr[0];
            int lastIndex = getLastIndex(dArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    double d3 = dArr[i2];
                    if (comparator.compare(Double.valueOf(d2), Double.valueOf(d3)) > 0) {
                        d2 = d3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return d2;
        }
        throw new NoSuchElementException();
    }

    @bq7
    @nxe(version = "1.4")
    private static final List<Double> runningReduce(double[] dArr, wm6<? super Double, ? super Double, Double> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (dArr.length == 0) {
            return t82.emptyList();
        }
        double dDoubleValue = dArr[0];
        ArrayList arrayList = new ArrayList(dArr.length);
        arrayList.add(Double.valueOf(dDoubleValue));
        int length = dArr.length;
        for (int i2 = 1; i2 < length; i2++) {
            dDoubleValue = wm6Var.invoke(Double.valueOf(dDoubleValue), Double.valueOf(dArr[i2])).doubleValue();
            arrayList.add(Double.valueOf(dDoubleValue));
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final List<Double> runningReduceIndexed(double[] dArr, an6<? super Integer, ? super Double, ? super Double, Double> an6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (dArr.length == 0) {
            return t82.emptyList();
        }
        double dDoubleValue = dArr[0];
        ArrayList arrayList = new ArrayList(dArr.length);
        arrayList.add(Double.valueOf(dDoubleValue));
        int length = dArr.length;
        for (int i2 = 1; i2 < length; i2++) {
            dDoubleValue = an6Var.invoke(Integer.valueOf(i2), Double.valueOf(dDoubleValue), Double.valueOf(dArr[i2])).doubleValue();
            arrayList.add(Double.valueOf(dDoubleValue));
        }
        return arrayList;
    }

    public static final <T> T single(@dza T[] tArr, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        T t = null;
        boolean z = false;
        for (T t2 : tArr) {
            if (gm6Var.invoke(t2).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                z = true;
                t = t2;
            }
        }
        if (z) {
            return t;
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final float first(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (float f2 : fArr) {
            if (gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                return f2;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @nxe(version = "1.4")
    @k1b
    public static final Float maxOrNull(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        float fMax = fArr[0];
        int lastIndex = getLastIndex(fArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fMax = Math.max(fMax, fArr[i2]);
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fMax);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Float minOrNull(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        float fMin = fArr[0];
        int lastIndex = getLastIndex(fArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fMin = Math.min(fMin, fArr[i2]);
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fMin);
    }

    @dza
    public static final float[] sliceArray(@dza float[] fArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? new float[0] : q70.copyOfRange(fArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1);
    }

    @fb8(name = "maxOrThrow")
    @nxe(version = "1.7")
    public static final float maxOrThrow(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length != 0) {
            float fMax = fArr[0];
            int lastIndex = getLastIndex(fArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fMax = Math.max(fMax, fArr[i2]);
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fMax;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minOrThrow")
    @nxe(version = "1.7")
    public static final float minOrThrow(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length != 0) {
            float fMin = fArr[0];
            int lastIndex = getLastIndex(fArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fMin = Math.min(fMin, fArr[i2]);
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fMin;
        }
        throw new NoSuchElementException();
    }

    @dza
    public static final List<Long> slice(@dza long[] jArr, @dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(iterable, "indices");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(jArr[it.next().intValue()]));
        }
        return arrayList;
    }

    public static final double first(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (double d2 : dArr) {
            if (gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                return d2;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final int last(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                int i3 = iArr[length];
                if (gm6Var.invoke(Integer.valueOf(i3)).booleanValue()) {
                    return i3;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character reduceIndexedOrNull(@dza char[] cArr, @dza an6<? super Integer, ? super Character, ? super Character, Character> an6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (cArr.length == 0) {
            return null;
        }
        char cCharValue = cArr[0];
        int lastIndex = getLastIndex(cArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                cCharValue = an6Var.invoke(Integer.valueOf(i2), Character.valueOf(cCharValue), Character.valueOf(cArr[i2])).charValue();
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Character.valueOf(cCharValue);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character reduceOrNull(@dza char[] cArr, @dza wm6<? super Character, ? super Character, Character> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (cArr.length == 0) {
            return null;
        }
        char cCharValue = cArr[0];
        int lastIndex = getLastIndex(cArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                cCharValue = wm6Var.invoke(Character.valueOf(cCharValue), Character.valueOf(cArr[i2])).charValue();
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Character.valueOf(cCharValue);
    }

    @nxe(version = "1.4")
    public static final void shuffle(@dza double[] dArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        for (int lastIndex = getLastIndex(dArr); lastIndex > 0; lastIndex--) {
            int iNextInt = j6dVar.nextInt(lastIndex + 1);
            double d2 = dArr[lastIndex];
            dArr[lastIndex] = dArr[iNextInt];
            dArr[iNextInt] = d2;
        }
    }

    @dza
    public static final double[] sliceArray(@dza double[] dArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? new double[0] : q70.copyOfRange(dArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1);
    }

    @dza
    public static final <R, V> List<V> zip(@dza int[] iArr, @dza Iterable<? extends R> iterable, @dza wm6<? super Integer, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = iArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i2 = 0;
        for (R r2 : iterable) {
            if (i2 >= length) {
                break;
            }
            arrayList.add(wm6Var.invoke(Integer.valueOf(iArr[i2]), r2));
            i2++;
        }
        return arrayList;
    }

    @dza
    public static final <K, V> Map<K, V> associateBy(@dza byte[] bArr, @dza gm6<? super Byte, ? extends K> gm6Var, @dza gm6<? super Byte, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(bArr.length), 16));
        for (byte b2 : bArr) {
            linkedHashMap.put(gm6Var.invoke(Byte.valueOf(b2)), gm6Var2.invoke(Byte.valueOf(b2)));
        }
        return linkedHashMap;
    }

    @dza
    public static final List<Character> dropWhile(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (char c2 : cArr) {
            if (z) {
                arrayList.add(Character.valueOf(c2));
            } else if (!gm6Var.invoke(Character.valueOf(c2)).booleanValue()) {
                arrayList.add(Character.valueOf(c2));
                z = true;
            }
        }
        return arrayList;
    }

    @dza
    public static final <K> Map<K, List<Float>> groupBy(@dza float[] fArr, @dza gm6<? super Float, ? extends K> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (float f2 : fArr) {
            K kInvoke = gm6Var.invoke(Float.valueOf(f2));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Float.valueOf(f2));
        }
        return linkedHashMap;
    }

    @fb8(name = "maxByOrThrow")
    @nxe(version = "1.7")
    public static final <R extends Comparable<? super R>> float maxByOrThrow(@dza float[] fArr, @dza gm6<? super Float, ? extends R> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length != 0) {
            float f2 = fArr[0];
            int lastIndex = getLastIndex(fArr);
            if (lastIndex == 0) {
                return f2;
            }
            R rInvoke = gm6Var.invoke(Float.valueOf(f2));
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    float f3 = fArr[i2];
                    R rInvoke2 = gm6Var.invoke(Float.valueOf(f3));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        f2 = f3;
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return f2;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R maxOfWithOrNull(char[] cArr, Comparator<? super R> comparator, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(cArr[0]));
        int lastIndex = getLastIndex(cArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Character.valueOf(cArr[i2]));
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @fb8(name = "minByOrThrow")
    @nxe(version = "1.7")
    public static final <R extends Comparable<? super R>> float minByOrThrow(@dza float[] fArr, @dza gm6<? super Float, ? extends R> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length != 0) {
            float f2 = fArr[0];
            int lastIndex = getLastIndex(fArr);
            if (lastIndex == 0) {
                return f2;
            }
            R rInvoke = gm6Var.invoke(Float.valueOf(f2));
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    float f3 = fArr[i2];
                    R rInvoke2 = gm6Var.invoke(Float.valueOf(f3));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        f2 = f3;
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return f2;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R minOfWithOrNull(char[] cArr, Comparator<? super R> comparator, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(cArr[0]));
        int lastIndex = getLastIndex(cArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Character.valueOf(cArr[i2]));
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    public static final char reduce(@dza char[] cArr, @dza wm6<? super Character, ? super Character, Character> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (cArr.length != 0) {
            char cCharValue = cArr[0];
            int lastIndex = getLastIndex(cArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    cCharValue = wm6Var.invoke(Character.valueOf(cCharValue), Character.valueOf(cArr[i2])).charValue();
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return cCharValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final char reduceIndexed(@dza char[] cArr, @dza an6<? super Integer, ? super Character, ? super Character, Character> an6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (cArr.length != 0) {
            char cCharValue = cArr[0];
            int lastIndex = getLastIndex(cArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    cCharValue = an6Var.invoke(Integer.valueOf(i2), Character.valueOf(cCharValue), Character.valueOf(cArr[i2])).charValue();
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return cCharValue;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    public static final void reverse(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        int length = (cArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int lastIndex = getLastIndex(cArr);
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            char c2 = cArr[i2];
            cArr[i2] = cArr[lastIndex];
            cArr[lastIndex] = c2;
            lastIndex--;
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> runningFold(char[] cArr, R r2, wm6<? super R, ? super Character, ? extends R> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (cArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(cArr.length + 1);
        arrayList.add(r2);
        for (char c2 : cArr) {
            r2 = wm6Var.invoke(r2, Character.valueOf(c2));
            arrayList.add(r2);
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <R> List<R> runningFoldIndexed(char[] cArr, R r2, an6<? super Integer, ? super R, ? super Character, ? extends R> an6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (cArr.length == 0) {
            return s82.listOf(r2);
        }
        ArrayList arrayList = new ArrayList(cArr.length + 1);
        arrayList.add(r2);
        int length = cArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, Character.valueOf(cArr[i2]));
            arrayList.add(r2);
        }
        return arrayList;
    }

    public static final byte single(@dza byte[] bArr, @dza gm6<? super Byte, Boolean> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Byte bValueOf = null;
        boolean z = false;
        for (byte b2 : bArr) {
            if (gm6Var.invoke(Byte.valueOf(b2)).booleanValue()) {
                if (!z) {
                    bValueOf = Byte.valueOf(b2);
                    z = true;
                } else {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
            }
        }
        if (z) {
            t08.checkNotNull(bValueOf, "null cannot be cast to non-null type kotlin.Byte");
            return bValueOf.byteValue();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final boolean first(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (boolean z : zArr) {
            if (gm6Var.invoke(Boolean.valueOf(z)).booleanValue()) {
                return z;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @dza
    public static final <A extends Appendable> A joinTo(@dza double[] dArr, @dza A a2, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super Double, ? extends CharSequence> gm6Var) throws IOException {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(a2, "buffer");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        a2.append(charSequence2);
        int i3 = 0;
        for (double d2 : dArr) {
            i3++;
            if (i3 > 1) {
                a2.append(charSequence);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            if (gm6Var != null) {
                a2.append(gm6Var.invoke(Double.valueOf(d2)));
            } else {
                a2.append(String.valueOf(d2));
            }
        }
        if (i2 >= 0 && i3 > i2) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Boolean maxWithOrNull(@dza boolean[] zArr, @dza Comparator<? super Boolean> comparator) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (zArr.length == 0) {
            return null;
        }
        boolean z = zArr[0];
        int lastIndex = getLastIndex(zArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                boolean z2 = zArr[i2];
                if (comparator.compare(Boolean.valueOf(z), Boolean.valueOf(z2)) < 0) {
                    z = z2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Boolean.valueOf(z);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Boolean minWithOrNull(@dza boolean[] zArr, @dza Comparator<? super Boolean> comparator) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (zArr.length == 0) {
            return null;
        }
        boolean z = zArr[0];
        int lastIndex = getLastIndex(zArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                boolean z2 = zArr[i2];
                if (comparator.compare(Boolean.valueOf(z), Boolean.valueOf(z2)) > 0) {
                    z = z2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Boolean.valueOf(z);
    }

    @dza
    public static final boolean[] sliceArray(@dza boolean[] zArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? new boolean[0] : q70.copyOfRange(zArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1);
    }

    @dza
    public static final <K> List<Boolean> distinctBy(@dza boolean[] zArr, @dza gm6<? super Boolean, ? extends K> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (boolean z : zArr) {
            if (hashSet.add(gm6Var.invoke(Boolean.valueOf(z)))) {
                arrayList.add(Boolean.valueOf(z));
            }
        }
        return arrayList;
    }

    @dza
    public static final <K, M extends Map<? super K, List<Double>>> M groupByTo(@dza double[] dArr, @dza M m2, @dza gm6<? super Double, ? extends K> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (double d2 : dArr) {
            K kInvoke = gm6Var.invoke(Double.valueOf(d2));
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Double.valueOf(d2));
        }
        return m2;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final double maxOf(boolean[] zArr, gm6<? super Boolean, Double> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length != 0) {
            double dDoubleValue = gm6Var.invoke(Boolean.valueOf(zArr[0])).doubleValue();
            int lastIndex = getLastIndex(zArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(Boolean.valueOf(zArr[i2])).doubleValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final Double m57maxOfOrNull(boolean[] zArr, gm6<? super Boolean, Double> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(Boolean.valueOf(zArr[0])).doubleValue();
        int lastIndex = getLastIndex(zArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(Boolean.valueOf(zArr[i2])).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R maxOfWith(boolean[] zArr, Comparator<? super R> comparator, gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length != 0) {
            R rInvoke = gm6Var.invoke(Boolean.valueOf(zArr[0]));
            int lastIndex = getLastIndex(zArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Boolean.valueOf(zArr[i2]));
                    if (comparator.compare(rInvoke, rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "maxWithOrThrow")
    @nxe(version = "1.7")
    public static final boolean maxWithOrThrow(@dza boolean[] zArr, @dza Comparator<? super Boolean> comparator) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (zArr.length != 0) {
            boolean z = zArr[0];
            int lastIndex = getLastIndex(zArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    boolean z2 = zArr[i2];
                    if (comparator.compare(Boolean.valueOf(z), Boolean.valueOf(z2)) < 0) {
                        z = z2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return z;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final double minOf(boolean[] zArr, gm6<? super Boolean, Double> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length != 0) {
            double dDoubleValue = gm6Var.invoke(Boolean.valueOf(zArr[0])).doubleValue();
            int lastIndex = getLastIndex(zArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(Boolean.valueOf(zArr[i2])).doubleValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final Double m93minOfOrNull(boolean[] zArr, gm6<? super Boolean, Double> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(Boolean.valueOf(zArr[0])).doubleValue();
        int lastIndex = getLastIndex(zArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(Boolean.valueOf(zArr[i2])).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R minOfWith(boolean[] zArr, Comparator<? super R> comparator, gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length != 0) {
            R rInvoke = gm6Var.invoke(Boolean.valueOf(zArr[0]));
            int lastIndex = getLastIndex(zArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Boolean.valueOf(zArr[i2]));
                    if (comparator.compare(rInvoke, rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minWithOrThrow")
    @nxe(version = "1.7")
    public static final boolean minWithOrThrow(@dza boolean[] zArr, @dza Comparator<? super Boolean> comparator) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (zArr.length != 0) {
            boolean z = zArr[0];
            int lastIndex = getLastIndex(zArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    boolean z2 = zArr[i2];
                    if (comparator.compare(Boolean.valueOf(z), Boolean.valueOf(z2)) > 0) {
                        z = z2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return z;
        }
        throw new NoSuchElementException();
    }

    @dza
    public static final zvb<List<Double>, List<Double>> partition(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (double d2 : dArr) {
            if (gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                arrayList.add(Double.valueOf(d2));
            } else {
                arrayList2.add(Double.valueOf(d2));
            }
        }
        return new zvb<>(arrayList, arrayList2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final List<Boolean> runningReduce(boolean[] zArr, wm6<? super Boolean, ? super Boolean, Boolean> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (zArr.length == 0) {
            return t82.emptyList();
        }
        boolean z = zArr[0];
        ArrayList arrayList = new ArrayList(zArr.length);
        arrayList.add(Boolean.valueOf(z));
        int length = zArr.length;
        int i2 = 1;
        while (i2 < length) {
            Boolean boolInvoke = wm6Var.invoke(Boolean.valueOf(z), Boolean.valueOf(zArr[i2]));
            boolean zBooleanValue = boolInvoke.booleanValue();
            arrayList.add(boolInvoke);
            i2++;
            z = zBooleanValue;
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final List<Boolean> runningReduceIndexed(boolean[] zArr, an6<? super Integer, ? super Boolean, ? super Boolean, Boolean> an6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (zArr.length == 0) {
            return t82.emptyList();
        }
        boolean z = zArr[0];
        ArrayList arrayList = new ArrayList(zArr.length);
        arrayList.add(Boolean.valueOf(z));
        int length = zArr.length;
        int i2 = 1;
        while (i2 < length) {
            Boolean boolInvoke = an6Var.invoke(Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(zArr[i2]));
            boolean zBooleanValue = boolInvoke.booleanValue();
            arrayList.add(boolInvoke);
            i2++;
            z = zBooleanValue;
        }
        return arrayList;
    }

    @dza
    public static final List<Double> take(@dza double[] dArr, int i2) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t82.emptyList();
        }
        if (i2 >= dArr.length) {
            return toList(dArr);
        }
        if (i2 == 1) {
            return s82.listOf(Double.valueOf(dArr[0]));
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        for (double d2 : dArr) {
            arrayList.add(Double.valueOf(d2));
            i3++;
            if (i3 == i2) {
                break;
            }
        }
        return arrayList;
    }

    @dza
    public static final List<Double> takeLast(@dza double[] dArr, int i2) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t82.emptyList();
        }
        int length = dArr.length;
        if (i2 >= length) {
            return toList(dArr);
        }
        if (i2 == 1) {
            return s82.listOf(Double.valueOf(dArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = length - i2; i3 < length; i3++) {
            arrayList.add(Double.valueOf(dArr[i3]));
        }
        return arrayList;
    }

    public static final char first(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (char c2 : cArr) {
            if (gm6Var.invoke(Character.valueOf(c2)).booleanValue()) {
                return c2;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final long last(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = jArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                long j2 = jArr[length];
                if (gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                    return j2;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @nxe(version = "1.4")
    @k1b
    public static final <R extends Comparable<? super R>> Float maxByOrNull(@dza float[] fArr, @dza gm6<? super Float, ? extends R> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length == 0) {
            return null;
        }
        float f2 = fArr[0];
        int lastIndex = getLastIndex(fArr);
        if (lastIndex == 0) {
            return Float.valueOf(f2);
        }
        R rInvoke = gm6Var.invoke(Float.valueOf(f2));
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                float f3 = fArr[i2];
                R rInvoke2 = gm6Var.invoke(Float.valueOf(f3));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    f2 = f3;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(f2);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Double maxOrNull(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length == 0) {
            return null;
        }
        double dMax = dArr[0];
        int lastIndex = getLastIndex(dArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dMax = Math.max(dMax, dArr[i2]);
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dMax);
    }

    @nxe(version = "1.4")
    @k1b
    public static final <R extends Comparable<? super R>> Float minByOrNull(@dza float[] fArr, @dza gm6<? super Float, ? extends R> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length == 0) {
            return null;
        }
        float f2 = fArr[0];
        int lastIndex = getLastIndex(fArr);
        if (lastIndex == 0) {
            return Float.valueOf(f2);
        }
        R rInvoke = gm6Var.invoke(Float.valueOf(f2));
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                float f3 = fArr[i2];
                R rInvoke2 = gm6Var.invoke(Float.valueOf(f3));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    f2 = f3;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(f2);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Double minOrNull(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length == 0) {
            return null;
        }
        double dMin = dArr[0];
        int lastIndex = getLastIndex(dArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dMin = Math.min(dMin, dArr[i2]);
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dMin);
    }

    @dza
    public static final List<Float> slice(@dza float[] fArr, @dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(iterable, "indices");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(fArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @dza
    public static final char[] sliceArray(@dza char[] cArr, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? new char[0] : q70.copyOfRange(cArr, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1);
    }

    @dza
    public static final <R, V> List<V> zip(@dza long[] jArr, @dza Iterable<? extends R> iterable, @dza wm6<? super Long, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = jArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i2 = 0;
        for (R r2 : iterable) {
            if (i2 >= length) {
                break;
            }
            arrayList.add(wm6Var.invoke(Long.valueOf(jArr[i2]), r2));
            i2++;
        }
        return arrayList;
    }

    @dza
    public static final <K, V> Map<K, V> associateBy(@dza short[] sArr, @dza gm6<? super Short, ? extends K> gm6Var, @dza gm6<? super Short, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(sArr.length), 16));
        for (short s2 : sArr) {
            linkedHashMap.put(gm6Var.invoke(Short.valueOf(s2)), gm6Var2.invoke(Short.valueOf(s2)));
        }
        return linkedHashMap;
    }

    @fb8(name = "maxOrThrow")
    @nxe(version = "1.7")
    public static final double maxOrThrow(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length != 0) {
            double dMax = dArr[0];
            int lastIndex = getLastIndex(dArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dMax = Math.max(dMax, dArr[i2]);
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dMax;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minOrThrow")
    @nxe(version = "1.7")
    public static final double minOrThrow(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length != 0) {
            double dMin = dArr[0];
            int lastIndex = getLastIndex(dArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dMin = Math.min(dMin, dArr[i2]);
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dMin;
        }
        throw new NoSuchElementException();
    }

    @nxe(version = "1.4")
    public static final void shuffle(@dza boolean[] zArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        for (int lastIndex = getLastIndex(zArr); lastIndex > 0; lastIndex--) {
            int iNextInt = j6dVar.nextInt(lastIndex + 1);
            boolean z = zArr[lastIndex];
            zArr[lastIndex] = zArr[iNextInt];
            zArr[iNextInt] = z;
        }
    }

    @nxe(version = "1.4")
    public static final <T> void reverse(@dza T[] tArr, int i2, int i3) {
        t08.checkNotNullParameter(tArr, "<this>");
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i2, i3, tArr.length);
        int i4 = (i2 + i3) / 2;
        if (i2 == i4) {
            return;
        }
        int i5 = i3 - 1;
        while (i2 < i4) {
            T t = tArr[i2];
            tArr[i2] = tArr[i5];
            tArr[i5] = t;
            i5--;
            i2++;
        }
    }

    public static final short single(@dza short[] sArr, @dza gm6<? super Short, Boolean> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Short shValueOf = null;
        boolean z = false;
        for (short s2 : sArr) {
            if (gm6Var.invoke(Short.valueOf(s2)).booleanValue()) {
                if (!z) {
                    shValueOf = Short.valueOf(s2);
                    z = true;
                } else {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
            }
        }
        if (z) {
            t08.checkNotNull(shValueOf, "null cannot be cast to non-null type kotlin.Short");
            return shValueOf.shortValue();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final float last(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = fArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                float f2 = fArr[length];
                if (gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                    return f2;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character maxWithOrNull(@dza char[] cArr, @dza Comparator<? super Character> comparator) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (cArr.length == 0) {
            return null;
        }
        char c2 = cArr[0];
        int lastIndex = getLastIndex(cArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                char c3 = cArr[i2];
                if (comparator.compare(Character.valueOf(c2), Character.valueOf(c3)) < 0) {
                    c2 = c3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Character.valueOf(c2);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character minWithOrNull(@dza char[] cArr, @dza Comparator<? super Character> comparator) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (cArr.length == 0) {
            return null;
        }
        char c2 = cArr[0];
        int lastIndex = getLastIndex(cArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                char c3 = cArr[i2];
                if (comparator.compare(Character.valueOf(c2), Character.valueOf(c3)) > 0) {
                    c2 = c3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Character.valueOf(c2);
    }

    @dza
    public static final <R, V> List<V> zip(@dza float[] fArr, @dza Iterable<? extends R> iterable, @dza wm6<? super Float, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = fArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i2 = 0;
        for (R r2 : iterable) {
            if (i2 >= length) {
                break;
            }
            arrayList.add(wm6Var.invoke(Float.valueOf(fArr[i2]), r2));
            i2++;
        }
        return arrayList;
    }

    @dza
    public static final <K, V> Map<K, V> associateBy(@dza int[] iArr, @dza gm6<? super Integer, ? extends K> gm6Var, @dza gm6<? super Integer, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(iArr.length), 16));
        for (int i2 : iArr) {
            linkedHashMap.put(gm6Var.invoke(Integer.valueOf(i2)), gm6Var2.invoke(Integer.valueOf(i2)));
        }
        return linkedHashMap;
    }

    @dza
    public static final <K> List<Character> distinctBy(@dza char[] cArr, @dza gm6<? super Character, ? extends K> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (char c2 : cArr) {
            if (hashSet.add(gm6Var.invoke(Character.valueOf(c2)))) {
                arrayList.add(Character.valueOf(c2));
            }
        }
        return arrayList;
    }

    @dza
    public static final <K> Map<K, List<Double>> groupBy(@dza double[] dArr, @dza gm6<? super Double, ? extends K> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (double d2 : dArr) {
            K kInvoke = gm6Var.invoke(Double.valueOf(d2));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Double.valueOf(d2));
        }
        return linkedHashMap;
    }

    @dza
    public static final <A extends Appendable> A joinTo(@dza boolean[] zArr, @dza A a2, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super Boolean, ? extends CharSequence> gm6Var) throws IOException {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(a2, "buffer");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        a2.append(charSequence2);
        int i3 = 0;
        for (boolean z : zArr) {
            i3++;
            if (i3 > 1) {
                a2.append(charSequence);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            if (gm6Var != null) {
                a2.append(gm6Var.invoke(Boolean.valueOf(z)));
            } else {
                a2.append(String.valueOf(z));
            }
        }
        if (i2 >= 0 && i3 > i2) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    @fb8(name = "maxByOrThrow")
    @nxe(version = "1.7")
    public static final <R extends Comparable<? super R>> double maxByOrThrow(@dza double[] dArr, @dza gm6<? super Double, ? extends R> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length != 0) {
            double d2 = dArr[0];
            int lastIndex = getLastIndex(dArr);
            if (lastIndex == 0) {
                return d2;
            }
            R rInvoke = gm6Var.invoke(Double.valueOf(d2));
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    double d3 = dArr[i2];
                    R rInvoke2 = gm6Var.invoke(Double.valueOf(d3));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        d2 = d3;
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return d2;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final double maxOf(char[] cArr, gm6<? super Character, Double> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length != 0) {
            double dDoubleValue = gm6Var.invoke(Character.valueOf(cArr[0])).doubleValue();
            int lastIndex = getLastIndex(cArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(Character.valueOf(cArr[i2])).doubleValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final Double m50maxOfOrNull(char[] cArr, gm6<? super Character, Double> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(Character.valueOf(cArr[0])).doubleValue();
        int lastIndex = getLastIndex(cArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(Character.valueOf(cArr[i2])).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R maxOfWith(char[] cArr, Comparator<? super R> comparator, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length != 0) {
            R rInvoke = gm6Var.invoke(Character.valueOf(cArr[0]));
            int lastIndex = getLastIndex(cArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Character.valueOf(cArr[i2]));
                    if (comparator.compare(rInvoke, rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "maxWithOrThrow")
    @nxe(version = "1.7")
    public static final char maxWithOrThrow(@dza char[] cArr, @dza Comparator<? super Character> comparator) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (cArr.length != 0) {
            char c2 = cArr[0];
            int lastIndex = getLastIndex(cArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    char c3 = cArr[i2];
                    if (comparator.compare(Character.valueOf(c2), Character.valueOf(c3)) < 0) {
                        c2 = c3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return c2;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minByOrThrow")
    @nxe(version = "1.7")
    public static final <R extends Comparable<? super R>> double minByOrThrow(@dza double[] dArr, @dza gm6<? super Double, ? extends R> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length != 0) {
            double d2 = dArr[0];
            int lastIndex = getLastIndex(dArr);
            if (lastIndex == 0) {
                return d2;
            }
            R rInvoke = gm6Var.invoke(Double.valueOf(d2));
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    double d3 = dArr[i2];
                    R rInvoke2 = gm6Var.invoke(Double.valueOf(d3));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        d2 = d3;
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return d2;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final double minOf(char[] cArr, gm6<? super Character, Double> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length != 0) {
            double dDoubleValue = gm6Var.invoke(Character.valueOf(cArr[0])).doubleValue();
            int lastIndex = getLastIndex(cArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(Character.valueOf(cArr[i2])).doubleValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final Double m86minOfOrNull(char[] cArr, gm6<? super Character, Double> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(Character.valueOf(cArr[0])).doubleValue();
        int lastIndex = getLastIndex(cArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(Character.valueOf(cArr[i2])).doubleValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R minOfWith(char[] cArr, Comparator<? super R> comparator, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length != 0) {
            R rInvoke = gm6Var.invoke(Character.valueOf(cArr[0]));
            int lastIndex = getLastIndex(cArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Character.valueOf(cArr[i2]));
                    if (comparator.compare(rInvoke, rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minWithOrThrow")
    @nxe(version = "1.7")
    public static final char minWithOrThrow(@dza char[] cArr, @dza Comparator<? super Character> comparator) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (cArr.length != 0) {
            char c2 = cArr[0];
            int lastIndex = getLastIndex(cArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    char c3 = cArr[i2];
                    if (comparator.compare(Character.valueOf(c2), Character.valueOf(c3)) > 0) {
                        c2 = c3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return c2;
        }
        throw new NoSuchElementException();
    }

    @bq7
    @nxe(version = "1.4")
    private static final List<Character> runningReduce(char[] cArr, wm6<? super Character, ? super Character, Character> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (cArr.length == 0) {
            return t82.emptyList();
        }
        char c2 = cArr[0];
        ArrayList arrayList = new ArrayList(cArr.length);
        arrayList.add(Character.valueOf(c2));
        int length = cArr.length;
        int i2 = 1;
        while (i2 < length) {
            Character chInvoke = wm6Var.invoke(Character.valueOf(c2), Character.valueOf(cArr[i2]));
            char cCharValue = chInvoke.charValue();
            arrayList.add(chInvoke);
            i2++;
            c2 = cCharValue;
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.4")
    private static final List<Character> runningReduceIndexed(char[] cArr, an6<? super Integer, ? super Character, ? super Character, Character> an6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (cArr.length == 0) {
            return t82.emptyList();
        }
        char c2 = cArr[0];
        ArrayList arrayList = new ArrayList(cArr.length);
        arrayList.add(Character.valueOf(c2));
        int length = cArr.length;
        int i2 = 1;
        while (i2 < length) {
            Character chInvoke = an6Var.invoke(Integer.valueOf(i2), Character.valueOf(c2), Character.valueOf(cArr[i2]));
            char cCharValue = chInvoke.charValue();
            arrayList.add(chInvoke);
            i2++;
            c2 = cCharValue;
        }
        return arrayList;
    }

    @dza
    public static final List<Double> slice(@dza double[] dArr, @dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(iterable, "indices");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(dArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @dza
    public static final <K, M extends Map<? super K, List<Boolean>>> M groupByTo(@dza boolean[] zArr, @dza M m2, @dza gm6<? super Boolean, ? extends K> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (boolean z : zArr) {
            K kInvoke = gm6Var.invoke(Boolean.valueOf(z));
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Boolean.valueOf(z));
        }
        return m2;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character maxOrNull(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (cArr.length == 0) {
            return null;
        }
        char c2 = cArr[0];
        int lastIndex = getLastIndex(cArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                char c3 = cArr[i2];
                if (t08.compare((int) c2, (int) c3) < 0) {
                    c2 = c3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Character.valueOf(c2);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character minOrNull(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (cArr.length == 0) {
            return null;
        }
        char c2 = cArr[0];
        int lastIndex = getLastIndex(cArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                char c3 = cArr[i2];
                if (t08.compare((int) c2, (int) c3) > 0) {
                    c2 = c3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Character.valueOf(c2);
    }

    @dza
    public static final zvb<List<Boolean>, List<Boolean>> partition(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (boolean z : zArr) {
            if (gm6Var.invoke(Boolean.valueOf(z)).booleanValue()) {
                arrayList.add(Boolean.valueOf(z));
            } else {
                arrayList2.add(Boolean.valueOf(z));
            }
        }
        return new zvb<>(arrayList, arrayList2);
    }

    @nxe(version = "1.4")
    public static final void shuffle(@dza char[] cArr, @dza j6d j6dVar) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        for (int lastIndex = getLastIndex(cArr); lastIndex > 0; lastIndex--) {
            int iNextInt = j6dVar.nextInt(lastIndex + 1);
            char c2 = cArr[lastIndex];
            cArr[lastIndex] = cArr[iNextInt];
            cArr[iNextInt] = c2;
        }
    }

    @dza
    public static final List<Boolean> take(@dza boolean[] zArr, int i2) {
        t08.checkNotNullParameter(zArr, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t82.emptyList();
        }
        if (i2 >= zArr.length) {
            return toList(zArr);
        }
        if (i2 == 1) {
            return s82.listOf(Boolean.valueOf(zArr[0]));
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        for (boolean z : zArr) {
            arrayList.add(Boolean.valueOf(z));
            i3++;
            if (i3 == i2) {
                break;
            }
        }
        return arrayList;
    }

    @dza
    public static final List<Boolean> takeLast(@dza boolean[] zArr, int i2) {
        t08.checkNotNullParameter(zArr, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t82.emptyList();
        }
        int length = zArr.length;
        if (i2 >= length) {
            return toList(zArr);
        }
        if (i2 == 1) {
            return s82.listOf(Boolean.valueOf(zArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = length - i2; i3 < length; i3++) {
            arrayList.add(Boolean.valueOf(zArr[i3]));
        }
        return arrayList;
    }

    @fb8(name = "maxOrThrow")
    @nxe(version = "1.7")
    public static final char maxOrThrow(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (cArr.length != 0) {
            char c2 = cArr[0];
            int lastIndex = getLastIndex(cArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    char c3 = cArr[i2];
                    if (t08.compare((int) c2, (int) c3) < 0) {
                        c2 = c3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return c2;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minOrThrow")
    @nxe(version = "1.7")
    public static final char minOrThrow(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (cArr.length != 0) {
            char c2 = cArr[0];
            int lastIndex = getLastIndex(cArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    char c3 = cArr[i2];
                    if (t08.compare((int) c2, (int) c3) > 0) {
                        c2 = c3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return c2;
        }
        throw new NoSuchElementException();
    }

    @nxe(version = "1.4")
    public static void reverse(@dza byte[] bArr, int i2, int i3) {
        t08.checkNotNullParameter(bArr, "<this>");
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i2, i3, bArr.length);
        int i4 = (i2 + i3) / 2;
        if (i2 == i4) {
            return;
        }
        int i5 = i3 - 1;
        while (i2 < i4) {
            byte b2 = bArr[i2];
            bArr[i2] = bArr[i5];
            bArr[i5] = b2;
            i5--;
            i2++;
        }
    }

    public static final double last(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = dArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                double d2 = dArr[length];
                if (gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                    return d2;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @dza
    public static final <R, V> List<V> zip(@dza double[] dArr, @dza Iterable<? extends R> iterable, @dza wm6<? super Double, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = dArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i2 = 0;
        for (R r2 : iterable) {
            if (i2 >= length) {
                break;
            }
            arrayList.add(wm6Var.invoke(Double.valueOf(dArr[i2]), r2));
            i2++;
        }
        return arrayList;
    }

    @dza
    public static final <K, V> Map<K, V> associateBy(@dza long[] jArr, @dza gm6<? super Long, ? extends K> gm6Var, @dza gm6<? super Long, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(jArr.length), 16));
        for (long j2 : jArr) {
            linkedHashMap.put(gm6Var.invoke(Long.valueOf(j2)), gm6Var2.invoke(Long.valueOf(j2)));
        }
        return linkedHashMap;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <R extends Comparable<? super R>> Double maxByOrNull(@dza double[] dArr, @dza gm6<? super Double, ? extends R> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length == 0) {
            return null;
        }
        double d2 = dArr[0];
        int lastIndex = getLastIndex(dArr);
        if (lastIndex == 0) {
            return Double.valueOf(d2);
        }
        R rInvoke = gm6Var.invoke(Double.valueOf(d2));
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                double d3 = dArr[i2];
                R rInvoke2 = gm6Var.invoke(Double.valueOf(d3));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    d2 = d3;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(d2);
    }

    @nxe(version = "1.4")
    @k1b
    public static final <R extends Comparable<? super R>> Double minByOrNull(@dza double[] dArr, @dza gm6<? super Double, ? extends R> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length == 0) {
            return null;
        }
        double d2 = dArr[0];
        int lastIndex = getLastIndex(dArr);
        if (lastIndex == 0) {
            return Double.valueOf(d2);
        }
        R rInvoke = gm6Var.invoke(Double.valueOf(d2));
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                double d3 = dArr[i2];
                R rInvoke2 = gm6Var.invoke(Double.valueOf(d3));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    d2 = d3;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Double.valueOf(d2);
    }

    public static final int single(@dza int[] iArr, @dza gm6<? super Integer, Boolean> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Integer numValueOf = null;
        boolean z = false;
        for (int i2 : iArr) {
            if (gm6Var.invoke(Integer.valueOf(i2)).booleanValue()) {
                if (!z) {
                    numValueOf = Integer.valueOf(i2);
                    z = true;
                } else {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
            }
        }
        if (z) {
            t08.checkNotNull(numValueOf, "null cannot be cast to non-null type kotlin.Int");
            return numValueOf.intValue();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @dza
    public static final List<Boolean> slice(@dza boolean[] zArr, @dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(iterable, "indices");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(zArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final <T> float m37maxOf(T[] tArr, gm6<? super T, Float> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length != 0) {
            float fFloatValue = gm6Var.invoke(tArr[0]).floatValue();
            int lastIndex = getLastIndex(tArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, gm6Var.invoke(tArr[i2]).floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final <T> Float m64maxOfOrNull(T[] tArr, gm6<? super T, Float> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(tArr[0]).floatValue();
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, gm6Var.invoke(tArr[i2]).floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final <T> float m73minOf(T[] tArr, gm6<? super T, Float> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length != 0) {
            float fFloatValue = gm6Var.invoke(tArr[0]).floatValue();
            int lastIndex = getLastIndex(tArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, gm6Var.invoke(tArr[i2]).floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final <T> Float m100minOfOrNull(T[] tArr, gm6<? super T, Float> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(tArr[0]).floatValue();
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, gm6Var.invoke(tArr[i2]).floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @dza
    public static final <A extends Appendable> A joinTo(@dza char[] cArr, @dza A a2, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super Character, ? extends CharSequence> gm6Var) throws IOException {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(a2, "buffer");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        a2.append(charSequence2);
        int i3 = 0;
        for (char c2 : cArr) {
            i3++;
            if (i3 > 1) {
                a2.append(charSequence);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            if (gm6Var != null) {
                a2.append(gm6Var.invoke(Character.valueOf(c2)));
            } else {
                a2.append(c2);
            }
        }
        if (i2 >= 0 && i3 > i2) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    public static final boolean last(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = zArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                boolean z = zArr[length];
                if (gm6Var.invoke(Boolean.valueOf(z)).booleanValue()) {
                    return z;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @nxe(version = "1.4")
    public static void reverse(@dza short[] sArr, int i2, int i3) {
        t08.checkNotNullParameter(sArr, "<this>");
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i2, i3, sArr.length);
        int i4 = (i2 + i3) / 2;
        if (i2 == i4) {
            return;
        }
        int i5 = i3 - 1;
        while (i2 < i4) {
            short s2 = sArr[i2];
            sArr[i2] = sArr[i5];
            sArr[i5] = s2;
            i5--;
            i2++;
        }
    }

    @dza
    public static final <R, V> List<V> zip(@dza boolean[] zArr, @dza Iterable<? extends R> iterable, @dza wm6<? super Boolean, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = zArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i2 = 0;
        for (R r2 : iterable) {
            if (i2 >= length) {
                break;
            }
            arrayList.add(wm6Var.invoke(Boolean.valueOf(zArr[i2]), r2));
            i2++;
        }
        return arrayList;
    }

    @dza
    public static final <K, V> Map<K, V> associateBy(@dza float[] fArr, @dza gm6<? super Float, ? extends K> gm6Var, @dza gm6<? super Float, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(fArr.length), 16));
        for (float f2 : fArr) {
            linkedHashMap.put(gm6Var.invoke(Float.valueOf(f2)), gm6Var2.invoke(Float.valueOf(f2)));
        }
        return linkedHashMap;
    }

    @dza
    public static final <K> Map<K, List<Boolean>> groupBy(@dza boolean[] zArr, @dza gm6<? super Boolean, ? extends K> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (boolean z : zArr) {
            K kInvoke = gm6Var.invoke(Boolean.valueOf(z));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Boolean.valueOf(z));
        }
        return linkedHashMap;
    }

    @dza
    public static final <K, M extends Map<? super K, List<Character>>> M groupByTo(@dza char[] cArr, @dza M m2, @dza gm6<? super Character, ? extends K> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (char c2 : cArr) {
            K kInvoke = gm6Var.invoke(Character.valueOf(c2));
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Character.valueOf(c2));
        }
        return m2;
    }

    @fb8(name = "maxByOrThrow")
    @nxe(version = "1.7")
    public static final <R extends Comparable<? super R>> boolean maxByOrThrow(@dza boolean[] zArr, @dza gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length != 0) {
            boolean z = zArr[0];
            int lastIndex = getLastIndex(zArr);
            if (lastIndex == 0) {
                return z;
            }
            R rInvoke = gm6Var.invoke(Boolean.valueOf(z));
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    boolean z2 = zArr[i2];
                    R rInvoke2 = gm6Var.invoke(Boolean.valueOf(z2));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        z = z2;
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return z;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minByOrThrow")
    @nxe(version = "1.7")
    public static final <R extends Comparable<? super R>> boolean minByOrThrow(@dza boolean[] zArr, @dza gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length != 0) {
            boolean z = zArr[0];
            int lastIndex = getLastIndex(zArr);
            if (lastIndex == 0) {
                return z;
            }
            R rInvoke = gm6Var.invoke(Boolean.valueOf(z));
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    boolean z2 = zArr[i2];
                    R rInvoke2 = gm6Var.invoke(Boolean.valueOf(z2));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        z = z2;
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return z;
        }
        throw new NoSuchElementException();
    }

    @dza
    public static final zvb<List<Character>, List<Character>> partition(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (char c2 : cArr) {
            if (gm6Var.invoke(Character.valueOf(c2)).booleanValue()) {
                arrayList.add(Character.valueOf(c2));
            } else {
                arrayList2.add(Character.valueOf(c2));
            }
        }
        return new zvb<>(arrayList, arrayList2);
    }

    @dza
    public static final List<Character> take(@dza char[] cArr, int i2) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t82.emptyList();
        }
        if (i2 >= cArr.length) {
            return toList(cArr);
        }
        if (i2 == 1) {
            return s82.listOf(Character.valueOf(cArr[0]));
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        for (char c2 : cArr) {
            arrayList.add(Character.valueOf(c2));
            i3++;
            if (i3 == i2) {
                break;
            }
        }
        return arrayList;
    }

    @dza
    public static final List<Character> takeLast(@dza char[] cArr, int i2) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t82.emptyList();
        }
        int length = cArr.length;
        if (i2 >= length) {
            return toList(cArr);
        }
        if (i2 == 1) {
            return s82.listOf(Character.valueOf(cArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = length - i2; i3 < length; i3++) {
            arrayList.add(Character.valueOf(cArr[i3]));
        }
        return arrayList;
    }

    public static final long single(@dza long[] jArr, @dza gm6<? super Long, Boolean> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Long lValueOf = null;
        boolean z = false;
        for (long j2 : jArr) {
            if (gm6Var.invoke(Long.valueOf(j2)).booleanValue()) {
                if (!z) {
                    lValueOf = Long.valueOf(j2);
                    z = true;
                } else {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
            }
        }
        if (z) {
            t08.checkNotNull(lValueOf, "null cannot be cast to non-null type kotlin.Long");
            return lValueOf.longValue();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @dza
    public static final List<Character> slice(@dza char[] cArr, @dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(iterable, "indices");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Character.valueOf(cArr[it.next().intValue()]));
        }
        return arrayList;
    }

    public static final char last(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = cArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                char c2 = cArr[length];
                if (gm6Var.invoke(Character.valueOf(c2)).booleanValue()) {
                    return c2;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @dza
    public static final <R, V> List<V> zip(@dza char[] cArr, @dza Iterable<? extends R> iterable, @dza wm6<? super Character, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = cArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i2 = 0;
        for (R r2 : iterable) {
            if (i2 >= length) {
                break;
            }
            arrayList.add(wm6Var.invoke(Character.valueOf(cArr[i2]), r2));
            i2++;
        }
        return arrayList;
    }

    @dza
    public static final <K, V> Map<K, V> associateBy(@dza double[] dArr, @dza gm6<? super Double, ? extends K> gm6Var, @dza gm6<? super Double, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(dArr.length), 16));
        for (double d2 : dArr) {
            linkedHashMap.put(gm6Var.invoke(Double.valueOf(d2)), gm6Var2.invoke(Double.valueOf(d2)));
        }
        return linkedHashMap;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final float m31maxOf(byte[] bArr, gm6<? super Byte, Float> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length != 0) {
            float fFloatValue = gm6Var.invoke(Byte.valueOf(bArr[0])).floatValue();
            int lastIndex = getLastIndex(bArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, gm6Var.invoke(Byte.valueOf(bArr[i2])).floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final Float m58maxOfOrNull(byte[] bArr, gm6<? super Byte, Float> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(Byte.valueOf(bArr[0])).floatValue();
        int lastIndex = getLastIndex(bArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, gm6Var.invoke(Byte.valueOf(bArr[i2])).floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final float m67minOf(byte[] bArr, gm6<? super Byte, Float> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length != 0) {
            float fFloatValue = gm6Var.invoke(Byte.valueOf(bArr[0])).floatValue();
            int lastIndex = getLastIndex(bArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, gm6Var.invoke(Byte.valueOf(bArr[i2])).floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final Float m94minOfOrNull(byte[] bArr, gm6<? super Byte, Float> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(Byte.valueOf(bArr[0])).floatValue();
        int lastIndex = getLastIndex(bArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, gm6Var.invoke(Byte.valueOf(bArr[i2])).floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @nxe(version = "1.4")
    public static void reverse(@dza int[] iArr, int i2, int i3) {
        t08.checkNotNullParameter(iArr, "<this>");
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i2, i3, iArr.length);
        int i4 = (i2 + i3) / 2;
        if (i2 == i4) {
            return;
        }
        int i5 = i3 - 1;
        while (i2 < i4) {
            int i6 = iArr[i2];
            iArr[i2] = iArr[i5];
            iArr[i5] = i6;
            i5--;
            i2++;
        }
    }

    @nxe(version = "1.4")
    @k1b
    public static final <R extends Comparable<? super R>> Boolean maxByOrNull(@dza boolean[] zArr, @dza gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length == 0) {
            return null;
        }
        boolean z = zArr[0];
        int lastIndex = getLastIndex(zArr);
        if (lastIndex == 0) {
            return Boolean.valueOf(z);
        }
        R rInvoke = gm6Var.invoke(Boolean.valueOf(z));
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                boolean z2 = zArr[i2];
                R rInvoke2 = gm6Var.invoke(Boolean.valueOf(z2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    z = z2;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Boolean.valueOf(z);
    }

    @nxe(version = "1.4")
    @k1b
    public static final <R extends Comparable<? super R>> Boolean minByOrNull(@dza boolean[] zArr, @dza gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length == 0) {
            return null;
        }
        boolean z = zArr[0];
        int lastIndex = getLastIndex(zArr);
        if (lastIndex == 0) {
            return Boolean.valueOf(z);
        }
        R rInvoke = gm6Var.invoke(Boolean.valueOf(z));
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                boolean z2 = zArr[i2];
                R rInvoke2 = gm6Var.invoke(Boolean.valueOf(z2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    z = z2;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <T, K, V, M extends Map<? super K, List<V>>> M groupByTo(@dza T[] tArr, @dza M m2, @dza gm6<? super T, ? extends K> gm6Var, @dza gm6<? super T, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (T t : tArr) {
            K kInvoke = gm6Var.invoke(t);
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(gm6Var2.invoke(t));
        }
        return m2;
    }

    @dza
    public static final <V> List<V> zip(@dza byte[] bArr, @dza byte[] bArr2, @dza wm6<? super Byte, ? super Byte, ? extends V> wm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(bArr2, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(bArr.length, bArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(wm6Var.invoke(Byte.valueOf(bArr[i2]), Byte.valueOf(bArr2[i2])));
        }
        return arrayList;
    }

    @dza
    public static final <K, V> Map<K, V> associateBy(@dza boolean[] zArr, @dza gm6<? super Boolean, ? extends K> gm6Var, @dza gm6<? super Boolean, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(zArr.length), 16));
        for (boolean z : zArr) {
            linkedHashMap.put(gm6Var.invoke(Boolean.valueOf(z)), gm6Var2.invoke(Boolean.valueOf(z)));
        }
        return linkedHashMap;
    }

    @dza
    public static final <K> Map<K, List<Character>> groupBy(@dza char[] cArr, @dza gm6<? super Character, ? extends K> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (char c2 : cArr) {
            K kInvoke = gm6Var.invoke(Character.valueOf(c2));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Character.valueOf(c2));
        }
        return linkedHashMap;
    }

    @fb8(name = "maxByOrThrow")
    @nxe(version = "1.7")
    public static final <R extends Comparable<? super R>> char maxByOrThrow(@dza char[] cArr, @dza gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length != 0) {
            char c2 = cArr[0];
            int lastIndex = getLastIndex(cArr);
            if (lastIndex == 0) {
                return c2;
            }
            R rInvoke = gm6Var.invoke(Character.valueOf(c2));
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    char c3 = cArr[i2];
                    R rInvoke2 = gm6Var.invoke(Character.valueOf(c3));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        c2 = c3;
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return c2;
        }
        throw new NoSuchElementException();
    }

    @fb8(name = "minByOrThrow")
    @nxe(version = "1.7")
    public static final <R extends Comparable<? super R>> char minByOrThrow(@dza char[] cArr, @dza gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length != 0) {
            char c2 = cArr[0];
            int lastIndex = getLastIndex(cArr);
            if (lastIndex == 0) {
                return c2;
            }
            R rInvoke = gm6Var.invoke(Character.valueOf(c2));
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    char c3 = cArr[i2];
                    R rInvoke2 = gm6Var.invoke(Character.valueOf(c3));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        c2 = c3;
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return c2;
        }
        throw new NoSuchElementException();
    }

    public static final float single(@dza float[] fArr, @dza gm6<? super Float, Boolean> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Float fValueOf = null;
        boolean z = false;
        for (float f2 : fArr) {
            if (gm6Var.invoke(Float.valueOf(f2)).booleanValue()) {
                if (!z) {
                    fValueOf = Float.valueOf(f2);
                    z = true;
                } else {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
            }
        }
        if (z) {
            t08.checkNotNull(fValueOf, "null cannot be cast to non-null type kotlin.Float");
            return fValueOf.floatValue();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @nxe(version = "1.4")
    public static void reverse(@dza long[] jArr, int i2, int i3) {
        t08.checkNotNullParameter(jArr, "<this>");
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i2, i3, jArr.length);
        int i4 = (i2 + i3) / 2;
        if (i2 == i4) {
            return;
        }
        int i5 = i3 - 1;
        while (i2 < i4) {
            long j2 = jArr[i2];
            jArr[i2] = jArr[i5];
            jArr[i5] = j2;
            i5--;
            i2++;
        }
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final float m38maxOf(short[] sArr, gm6<? super Short, Float> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length != 0) {
            float fFloatValue = gm6Var.invoke(Short.valueOf(sArr[0])).floatValue();
            int lastIndex = getLastIndex(sArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, gm6Var.invoke(Short.valueOf(sArr[i2])).floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final Float m65maxOfOrNull(short[] sArr, gm6<? super Short, Float> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(Short.valueOf(sArr[0])).floatValue();
        int lastIndex = getLastIndex(sArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, gm6Var.invoke(Short.valueOf(sArr[i2])).floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final float m74minOf(short[] sArr, gm6<? super Short, Float> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length != 0) {
            float fFloatValue = gm6Var.invoke(Short.valueOf(sArr[0])).floatValue();
            int lastIndex = getLastIndex(sArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, gm6Var.invoke(Short.valueOf(sArr[i2])).floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final Float m101minOfOrNull(short[] sArr, gm6<? super Short, Float> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(Short.valueOf(sArr[0])).floatValue();
        int lastIndex = getLastIndex(sArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, gm6Var.invoke(Short.valueOf(sArr[i2])).floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @dza
    public static final <V> List<V> zip(@dza short[] sArr, @dza short[] sArr2, @dza wm6<? super Short, ? super Short, ? extends V> wm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(sArr2, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(sArr.length, sArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(wm6Var.invoke(Short.valueOf(sArr[i2]), Short.valueOf(sArr2[i2])));
        }
        return arrayList;
    }

    @dza
    public static final <K, V> Map<K, V> associateBy(@dza char[] cArr, @dza gm6<? super Character, ? extends K> gm6Var, @dza gm6<? super Character, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(cArr.length), 16));
        for (char c2 : cArr) {
            linkedHashMap.put(gm6Var.invoke(Character.valueOf(c2)), gm6Var2.invoke(Character.valueOf(c2)));
        }
        return linkedHashMap;
    }

    @dza
    public static final <V> List<V> zip(@dza int[] iArr, @dza int[] iArr2, @dza wm6<? super Integer, ? super Integer, ? extends V> wm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(iArr2, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(iArr.length, iArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(wm6Var.invoke(Integer.valueOf(iArr[i2]), Integer.valueOf(iArr2[i2])));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <K, V, M extends Map<? super K, List<V>>> M groupByTo(@dza byte[] bArr, @dza M m2, @dza gm6<? super Byte, ? extends K> gm6Var, @dza gm6<? super Byte, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (byte b2 : bArr) {
            K kInvoke = gm6Var.invoke(Byte.valueOf(b2));
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(gm6Var2.invoke(Byte.valueOf(b2)));
        }
        return m2;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <R extends Comparable<? super R>> Character maxByOrNull(@dza char[] cArr, @dza gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length == 0) {
            return null;
        }
        char c2 = cArr[0];
        int lastIndex = getLastIndex(cArr);
        if (lastIndex == 0) {
            return Character.valueOf(c2);
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(c2));
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                char c3 = cArr[i2];
                R rInvoke2 = gm6Var.invoke(Character.valueOf(c3));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    c2 = c3;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Character.valueOf(c2);
    }

    @nxe(version = "1.4")
    @k1b
    public static final <R extends Comparable<? super R>> Character minByOrNull(@dza char[] cArr, @dza gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length == 0) {
            return null;
        }
        char c2 = cArr[0];
        int lastIndex = getLastIndex(cArr);
        if (lastIndex == 0) {
            return Character.valueOf(c2);
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(c2));
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                char c3 = cArr[i2];
                R rInvoke2 = gm6Var.invoke(Character.valueOf(c3));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    c2 = c3;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Character.valueOf(c2);
    }

    @nxe(version = "1.4")
    public static final void reverse(@dza float[] fArr, int i2, int i3) {
        t08.checkNotNullParameter(fArr, "<this>");
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i2, i3, fArr.length);
        int i4 = (i2 + i3) / 2;
        if (i2 == i4) {
            return;
        }
        int i5 = i3 - 1;
        while (i2 < i4) {
            float f2 = fArr[i2];
            fArr[i2] = fArr[i5];
            fArr[i5] = f2;
            i5--;
            i2++;
        }
    }

    public static final double single(@dza double[] dArr, @dza gm6<? super Double, Boolean> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Double dValueOf = null;
        boolean z = false;
        for (double d2 : dArr) {
            if (gm6Var.invoke(Double.valueOf(d2)).booleanValue()) {
                if (!z) {
                    dValueOf = Double.valueOf(d2);
                    z = true;
                } else {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
            }
        }
        if (z) {
            t08.checkNotNull(dValueOf, "null cannot be cast to non-null type kotlin.Double");
            return dValueOf.doubleValue();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <T, K, V> Map<K, List<V>> groupBy(@dza T[] tArr, @dza gm6<? super T, ? extends K> gm6Var, @dza gm6<? super T, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (a05 a05Var : tArr) {
            K kInvoke = gm6Var.invoke(a05Var);
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(gm6Var2.invoke(a05Var));
        }
        return linkedHashMap;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final float m35maxOf(int[] iArr, gm6<? super Integer, Float> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length != 0) {
            float fFloatValue = gm6Var.invoke(Integer.valueOf(iArr[0])).floatValue();
            int lastIndex = getLastIndex(iArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, gm6Var.invoke(Integer.valueOf(iArr[i2])).floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final Float m62maxOfOrNull(int[] iArr, gm6<? super Integer, Float> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(Integer.valueOf(iArr[0])).floatValue();
        int lastIndex = getLastIndex(iArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, gm6Var.invoke(Integer.valueOf(iArr[i2])).floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final float m71minOf(int[] iArr, gm6<? super Integer, Float> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length != 0) {
            float fFloatValue = gm6Var.invoke(Integer.valueOf(iArr[0])).floatValue();
            int lastIndex = getLastIndex(iArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, gm6Var.invoke(Integer.valueOf(iArr[i2])).floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final Float m98minOfOrNull(int[] iArr, gm6<? super Integer, Float> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(Integer.valueOf(iArr[0])).floatValue();
        int lastIndex = getLastIndex(iArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, gm6Var.invoke(Integer.valueOf(iArr[i2])).floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @dza
    public static final <V> List<V> zip(@dza long[] jArr, @dza long[] jArr2, @dza wm6<? super Long, ? super Long, ? extends V> wm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(jArr2, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(jArr.length, jArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(wm6Var.invoke(Long.valueOf(jArr[i2]), Long.valueOf(jArr2[i2])));
        }
        return arrayList;
    }

    @nxe(version = "1.4")
    public static final void reverse(@dza double[] dArr, int i2, int i3) {
        t08.checkNotNullParameter(dArr, "<this>");
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i2, i3, dArr.length);
        int i4 = (i2 + i3) / 2;
        if (i2 == i4) {
            return;
        }
        int i5 = i3 - 1;
        while (i2 < i4) {
            double d2 = dArr[i2];
            dArr[i2] = dArr[i5];
            dArr[i5] = d2;
            i5--;
            i2++;
        }
    }

    @dza
    public static final <V> List<V> zip(@dza float[] fArr, @dza float[] fArr2, @dza wm6<? super Float, ? super Float, ? extends V> wm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(fArr2, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(fArr.length, fArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(wm6Var.invoke(Float.valueOf(fArr[i2]), Float.valueOf(fArr2[i2])));
        }
        return arrayList;
    }

    public static final boolean single(@dza boolean[] zArr, @dza gm6<? super Boolean, Boolean> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Boolean boolValueOf = null;
        boolean z = false;
        for (boolean z2 : zArr) {
            if (gm6Var.invoke(Boolean.valueOf(z2)).booleanValue()) {
                if (!z) {
                    boolValueOf = Boolean.valueOf(z2);
                    z = true;
                } else {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
            }
        }
        if (z) {
            t08.checkNotNull(boolValueOf, "null cannot be cast to non-null type kotlin.Boolean");
            return boolValueOf.booleanValue();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <K, V, M extends Map<? super K, List<V>>> M groupByTo(@dza short[] sArr, @dza M m2, @dza gm6<? super Short, ? extends K> gm6Var, @dza gm6<? super Short, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (short s2 : sArr) {
            K kInvoke = gm6Var.invoke(Short.valueOf(s2));
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(gm6Var2.invoke(Short.valueOf(s2)));
        }
        return m2;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final float m36maxOf(long[] jArr, gm6<? super Long, Float> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length != 0) {
            float fFloatValue = gm6Var.invoke(Long.valueOf(jArr[0])).floatValue();
            int lastIndex = getLastIndex(jArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, gm6Var.invoke(Long.valueOf(jArr[i2])).floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final Float m63maxOfOrNull(long[] jArr, gm6<? super Long, Float> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(Long.valueOf(jArr[0])).floatValue();
        int lastIndex = getLastIndex(jArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, gm6Var.invoke(Long.valueOf(jArr[i2])).floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final float m72minOf(long[] jArr, gm6<? super Long, Float> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length != 0) {
            float fFloatValue = gm6Var.invoke(Long.valueOf(jArr[0])).floatValue();
            int lastIndex = getLastIndex(jArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, gm6Var.invoke(Long.valueOf(jArr[i2])).floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final Float m99minOfOrNull(long[] jArr, gm6<? super Long, Float> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(Long.valueOf(jArr[0])).floatValue();
        int lastIndex = getLastIndex(jArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, gm6Var.invoke(Long.valueOf(jArr[i2])).floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @dza
    public static final <V> List<V> zip(@dza double[] dArr, @dza double[] dArr2, @dza wm6<? super Double, ? super Double, ? extends V> wm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(dArr2, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(dArr.length, dArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(wm6Var.invoke(Double.valueOf(dArr[i2]), Double.valueOf(dArr2[i2])));
        }
        return arrayList;
    }

    @dza
    public static final <K, V> Map<K, List<V>> groupBy(@dza byte[] bArr, @dza gm6<? super Byte, ? extends K> gm6Var, @dza gm6<? super Byte, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (byte b2 : bArr) {
            K kInvoke = gm6Var.invoke(Byte.valueOf(b2));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(gm6Var2.invoke(Byte.valueOf(b2)));
        }
        return linkedHashMap;
    }

    @nxe(version = "1.4")
    public static final void reverse(@dza boolean[] zArr, int i2, int i3) {
        t08.checkNotNullParameter(zArr, "<this>");
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i2, i3, zArr.length);
        int i4 = (i2 + i3) / 2;
        if (i2 == i4) {
            return;
        }
        int i5 = i3 - 1;
        while (i2 < i4) {
            boolean z = zArr[i2];
            zArr[i2] = zArr[i5];
            zArr[i5] = z;
            i5--;
            i2++;
        }
    }

    @dza
    public static final <V> List<V> zip(@dza boolean[] zArr, @dza boolean[] zArr2, @dza wm6<? super Boolean, ? super Boolean, ? extends V> wm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(zArr2, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(zArr.length, zArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(wm6Var.invoke(Boolean.valueOf(zArr[i2]), Boolean.valueOf(zArr2[i2])));
        }
        return arrayList;
    }

    public static final char single(@dza char[] cArr, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Character chValueOf = null;
        boolean z = false;
        for (char c2 : cArr) {
            if (gm6Var.invoke(Character.valueOf(c2)).booleanValue()) {
                if (!z) {
                    chValueOf = Character.valueOf(c2);
                    z = true;
                } else {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
            }
        }
        if (z) {
            t08.checkNotNull(chValueOf, "null cannot be cast to non-null type kotlin.Char");
            return chValueOf.charValue();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <K, V, M extends Map<? super K, List<V>>> M groupByTo(@dza int[] iArr, @dza M m2, @dza gm6<? super Integer, ? extends K> gm6Var, @dza gm6<? super Integer, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (int i2 : iArr) {
            K kInvoke = gm6Var.invoke(Integer.valueOf(i2));
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(gm6Var2.invoke(Integer.valueOf(i2)));
        }
        return m2;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final float m34maxOf(float[] fArr, gm6<? super Float, Float> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length != 0) {
            float fFloatValue = gm6Var.invoke(Float.valueOf(fArr[0])).floatValue();
            int lastIndex = getLastIndex(fArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, gm6Var.invoke(Float.valueOf(fArr[i2])).floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final Float m61maxOfOrNull(float[] fArr, gm6<? super Float, Float> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(Float.valueOf(fArr[0])).floatValue();
        int lastIndex = getLastIndex(fArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, gm6Var.invoke(Float.valueOf(fArr[i2])).floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final float m70minOf(float[] fArr, gm6<? super Float, Float> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length != 0) {
            float fFloatValue = gm6Var.invoke(Float.valueOf(fArr[0])).floatValue();
            int lastIndex = getLastIndex(fArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, gm6Var.invoke(Float.valueOf(fArr[i2])).floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final Float m97minOfOrNull(float[] fArr, gm6<? super Float, Float> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(Float.valueOf(fArr[0])).floatValue();
        int lastIndex = getLastIndex(fArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, gm6Var.invoke(Float.valueOf(fArr[i2])).floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @dza
    public static final <V> List<V> zip(@dza char[] cArr, @dza char[] cArr2, @dza wm6<? super Character, ? super Character, ? extends V> wm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(cArr2, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(cArr.length, cArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(wm6Var.invoke(Character.valueOf(cArr[i2]), Character.valueOf(cArr2[i2])));
        }
        return arrayList;
    }

    @nxe(version = "1.4")
    public static final void reverse(@dza char[] cArr, int i2, int i3) {
        t08.checkNotNullParameter(cArr, "<this>");
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i2, i3, cArr.length);
        int i4 = (i2 + i3) / 2;
        if (i2 == i4) {
            return;
        }
        int i5 = i3 - 1;
        while (i2 < i4) {
            char c2 = cArr[i2];
            cArr[i2] = cArr[i5];
            cArr[i5] = c2;
            i5--;
            i2++;
        }
    }

    @dza
    public static <T, R> List<zvb<T, R>> zip(@dza T[] tArr, @dza R[] rArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        int iMin = Math.min(tArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(rtg.to(tArr[i2], rArr[i2]));
        }
        return arrayList;
    }

    @dza
    public static final <K, V> Map<K, List<V>> groupBy(@dza short[] sArr, @dza gm6<? super Short, ? extends K> gm6Var, @dza gm6<? super Short, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (short s2 : sArr) {
            K kInvoke = gm6Var.invoke(Short.valueOf(s2));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(gm6Var2.invoke(Short.valueOf(s2)));
        }
        return linkedHashMap;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final float m33maxOf(double[] dArr, gm6<? super Double, Float> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length != 0) {
            float fFloatValue = gm6Var.invoke(Double.valueOf(dArr[0])).floatValue();
            int lastIndex = getLastIndex(dArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, gm6Var.invoke(Double.valueOf(dArr[i2])).floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final Float m60maxOfOrNull(double[] dArr, gm6<? super Double, Float> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(Double.valueOf(dArr[0])).floatValue();
        int lastIndex = getLastIndex(dArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, gm6Var.invoke(Double.valueOf(dArr[i2])).floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final float m69minOf(double[] dArr, gm6<? super Double, Float> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length != 0) {
            float fFloatValue = gm6Var.invoke(Double.valueOf(dArr[0])).floatValue();
            int lastIndex = getLastIndex(dArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, gm6Var.invoke(Double.valueOf(dArr[i2])).floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final Float m96minOfOrNull(double[] dArr, gm6<? super Double, Float> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(Double.valueOf(dArr[0])).floatValue();
        int lastIndex = getLastIndex(dArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, gm6Var.invoke(Double.valueOf(dArr[i2])).floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <K, V, M extends Map<? super K, List<V>>> M groupByTo(@dza long[] jArr, @dza M m2, @dza gm6<? super Long, ? extends K> gm6Var, @dza gm6<? super Long, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (long j2 : jArr) {
            K kInvoke = gm6Var.invoke(Long.valueOf(j2));
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(gm6Var2.invoke(Long.valueOf(j2)));
        }
        return m2;
    }

    @dza
    public static final <R> List<zvb<Byte, R>> zip(@dza byte[] bArr, @dza R[] rArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        int iMin = Math.min(bArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            byte b2 = bArr[i2];
            arrayList.add(rtg.to(Byte.valueOf(b2), rArr[i2]));
        }
        return arrayList;
    }

    @dza
    public static final <K, V> Map<K, List<V>> groupBy(@dza int[] iArr, @dza gm6<? super Integer, ? extends K> gm6Var, @dza gm6<? super Integer, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i2 : iArr) {
            K kInvoke = gm6Var.invoke(Integer.valueOf(i2));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(gm6Var2.invoke(Integer.valueOf(i2)));
        }
        return linkedHashMap;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final float m39maxOf(boolean[] zArr, gm6<? super Boolean, Float> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length != 0) {
            float fFloatValue = gm6Var.invoke(Boolean.valueOf(zArr[0])).floatValue();
            int lastIndex = getLastIndex(zArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, gm6Var.invoke(Boolean.valueOf(zArr[i2])).floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final Float m66maxOfOrNull(boolean[] zArr, gm6<? super Boolean, Float> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(Boolean.valueOf(zArr[0])).floatValue();
        int lastIndex = getLastIndex(zArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, gm6Var.invoke(Boolean.valueOf(zArr[i2])).floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final float m75minOf(boolean[] zArr, gm6<? super Boolean, Float> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length != 0) {
            float fFloatValue = gm6Var.invoke(Boolean.valueOf(zArr[0])).floatValue();
            int lastIndex = getLastIndex(zArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, gm6Var.invoke(Boolean.valueOf(zArr[i2])).floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final Float m102minOfOrNull(boolean[] zArr, gm6<? super Boolean, Float> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(Boolean.valueOf(zArr[0])).floatValue();
        int lastIndex = getLastIndex(zArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, gm6Var.invoke(Boolean.valueOf(zArr[i2])).floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @dza
    public static final <R> List<zvb<Short, R>> zip(@dza short[] sArr, @dza R[] rArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        int iMin = Math.min(sArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            short s2 = sArr[i2];
            arrayList.add(rtg.to(Short.valueOf(s2), rArr[i2]));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <K, V, M extends Map<? super K, List<V>>> M groupByTo(@dza float[] fArr, @dza M m2, @dza gm6<? super Float, ? extends K> gm6Var, @dza gm6<? super Float, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (float f2 : fArr) {
            K kInvoke = gm6Var.invoke(Float.valueOf(f2));
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(gm6Var2.invoke(Float.valueOf(f2)));
        }
        return m2;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final float m32maxOf(char[] cArr, gm6<? super Character, Float> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length != 0) {
            float fFloatValue = gm6Var.invoke(Character.valueOf(cArr[0])).floatValue();
            int lastIndex = getLastIndex(cArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, gm6Var.invoke(Character.valueOf(cArr[i2])).floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final Float m59maxOfOrNull(char[] cArr, gm6<? super Character, Float> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(Character.valueOf(cArr[0])).floatValue();
        int lastIndex = getLastIndex(cArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, gm6Var.invoke(Character.valueOf(cArr[i2])).floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final float m68minOf(char[] cArr, gm6<? super Character, Float> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length != 0) {
            float fFloatValue = gm6Var.invoke(Character.valueOf(cArr[0])).floatValue();
            int lastIndex = getLastIndex(cArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, gm6Var.invoke(Character.valueOf(cArr[i2])).floatValue());
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final Float m95minOfOrNull(char[] cArr, gm6<? super Character, Float> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(Character.valueOf(cArr[0])).floatValue();
        int lastIndex = getLastIndex(cArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, gm6Var.invoke(Character.valueOf(cArr[i2])).floatValue());
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @dza
    public static final <R> List<zvb<Integer, R>> zip(@dza int[] iArr, @dza R[] rArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        int iMin = Math.min(iArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            int i3 = iArr[i2];
            arrayList.add(rtg.to(Integer.valueOf(i3), rArr[i2]));
        }
        return arrayList;
    }

    @dza
    public static final <K, V> Map<K, List<V>> groupBy(@dza long[] jArr, @dza gm6<? super Long, ? extends K> gm6Var, @dza gm6<? super Long, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (long j2 : jArr) {
            K kInvoke = gm6Var.invoke(Long.valueOf(j2));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(gm6Var2.invoke(Long.valueOf(j2)));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <K, V, M extends Map<? super K, List<V>>> M groupByTo(@dza double[] dArr, @dza M m2, @dza gm6<? super Double, ? extends K> gm6Var, @dza gm6<? super Double, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (double d2 : dArr) {
            K kInvoke = gm6Var.invoke(Double.valueOf(d2));
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(gm6Var2.invoke(Double.valueOf(d2)));
        }
        return m2;
    }

    @dza
    public static final <R> List<zvb<Long, R>> zip(@dza long[] jArr, @dza R[] rArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        int iMin = Math.min(jArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            long j2 = jArr[i2];
            arrayList.add(rtg.to(Long.valueOf(j2), rArr[i2]));
        }
        return arrayList;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final <T, R extends Comparable<? super R>> R m46maxOf(T[] tArr, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length != 0) {
            R rInvoke = gm6Var.invoke(tArr[0]);
            int lastIndex = getLastIndex(tArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(tArr[i2]);
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T, R extends Comparable<? super R>> R maxOfOrNull(T[] tArr, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(tArr[0]);
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(tArr[i2]);
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final <T, R extends Comparable<? super R>> R m82minOf(T[] tArr, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length != 0) {
            R rInvoke = gm6Var.invoke(tArr[0]);
            int lastIndex = getLastIndex(tArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(tArr[i2]);
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T, R extends Comparable<? super R>> R minOfOrNull(T[] tArr, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(tArr[0]);
        int lastIndex = getLastIndex(tArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(tArr[i2]);
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @dza
    public static final <K, V> Map<K, List<V>> groupBy(@dza float[] fArr, @dza gm6<? super Float, ? extends K> gm6Var, @dza gm6<? super Float, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (float f2 : fArr) {
            K kInvoke = gm6Var.invoke(Float.valueOf(f2));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(gm6Var2.invoke(Float.valueOf(f2)));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <K, V, M extends Map<? super K, List<V>>> M groupByTo(@dza boolean[] zArr, @dza M m2, @dza gm6<? super Boolean, ? extends K> gm6Var, @dza gm6<? super Boolean, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (boolean z : zArr) {
            K kInvoke = gm6Var.invoke(Boolean.valueOf(z));
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(gm6Var2.invoke(Boolean.valueOf(z)));
        }
        return m2;
    }

    @dza
    public static final <R> List<zvb<Float, R>> zip(@dza float[] fArr, @dza R[] rArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        int iMin = Math.min(fArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            float f2 = fArr[i2];
            arrayList.add(rtg.to(Float.valueOf(f2), rArr[i2]));
        }
        return arrayList;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R extends Comparable<? super R>> R maxOfOrNull(byte[] bArr, gm6<? super Byte, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Byte.valueOf(bArr[0]));
        int lastIndex = getLastIndex(bArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Byte.valueOf(bArr[i2]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R extends Comparable<? super R>> R minOfOrNull(byte[] bArr, gm6<? super Byte, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Byte.valueOf(bArr[0]));
        int lastIndex = getLastIndex(bArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Byte.valueOf(bArr[i2]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final <R extends Comparable<? super R>> R m40maxOf(byte[] bArr, gm6<? super Byte, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length != 0) {
            R rInvoke = gm6Var.invoke(Byte.valueOf(bArr[0]));
            int lastIndex = getLastIndex(bArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Byte.valueOf(bArr[i2]));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final <R extends Comparable<? super R>> R m76minOf(byte[] bArr, gm6<? super Byte, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length != 0) {
            R rInvoke = gm6Var.invoke(Byte.valueOf(bArr[0]));
            int lastIndex = getLastIndex(bArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Byte.valueOf(bArr[i2]));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @dza
    public static final <R> List<zvb<Double, R>> zip(@dza double[] dArr, @dza R[] rArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        int iMin = Math.min(dArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            double d2 = dArr[i2];
            arrayList.add(rtg.to(Double.valueOf(d2), rArr[i2]));
        }
        return arrayList;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R extends Comparable<? super R>> R maxOfOrNull(short[] sArr, gm6<? super Short, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Short.valueOf(sArr[0]));
        int lastIndex = getLastIndex(sArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Short.valueOf(sArr[i2]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R extends Comparable<? super R>> R minOfOrNull(short[] sArr, gm6<? super Short, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Short.valueOf(sArr[0]));
        int lastIndex = getLastIndex(sArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Short.valueOf(sArr[i2]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <K, V, M extends Map<? super K, List<V>>> M groupByTo(@dza char[] cArr, @dza M m2, @dza gm6<? super Character, ? extends K> gm6Var, @dza gm6<? super Character, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (char c2 : cArr) {
            K kInvoke = gm6Var.invoke(Character.valueOf(c2));
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(gm6Var2.invoke(Character.valueOf(c2)));
        }
        return m2;
    }

    @dza
    public static final <K, V> Map<K, List<V>> groupBy(@dza double[] dArr, @dza gm6<? super Double, ? extends K> gm6Var, @dza gm6<? super Double, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (double d2 : dArr) {
            K kInvoke = gm6Var.invoke(Double.valueOf(d2));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(gm6Var2.invoke(Double.valueOf(d2)));
        }
        return linkedHashMap;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final <R extends Comparable<? super R>> R m47maxOf(short[] sArr, gm6<? super Short, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length != 0) {
            R rInvoke = gm6Var.invoke(Short.valueOf(sArr[0]));
            int lastIndex = getLastIndex(sArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Short.valueOf(sArr[i2]));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final <R extends Comparable<? super R>> R m83minOf(short[] sArr, gm6<? super Short, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length != 0) {
            R rInvoke = gm6Var.invoke(Short.valueOf(sArr[0]));
            int lastIndex = getLastIndex(sArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Short.valueOf(sArr[i2]));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @dza
    public static final <R> List<zvb<Boolean, R>> zip(@dza boolean[] zArr, @dza R[] rArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        int iMin = Math.min(zArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            boolean z = zArr[i2];
            arrayList.add(rtg.to(Boolean.valueOf(z), rArr[i2]));
        }
        return arrayList;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R extends Comparable<? super R>> R maxOfOrNull(int[] iArr, gm6<? super Integer, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Integer.valueOf(iArr[0]));
        int lastIndex = getLastIndex(iArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Integer.valueOf(iArr[i2]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R extends Comparable<? super R>> R minOfOrNull(int[] iArr, gm6<? super Integer, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Integer.valueOf(iArr[0]));
        int lastIndex = getLastIndex(iArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Integer.valueOf(iArr[i2]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final <R extends Comparable<? super R>> R m44maxOf(int[] iArr, gm6<? super Integer, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length != 0) {
            R rInvoke = gm6Var.invoke(Integer.valueOf(iArr[0]));
            int lastIndex = getLastIndex(iArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Integer.valueOf(iArr[i2]));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final <R extends Comparable<? super R>> R m80minOf(int[] iArr, gm6<? super Integer, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length != 0) {
            R rInvoke = gm6Var.invoke(Integer.valueOf(iArr[0]));
            int lastIndex = getLastIndex(iArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Integer.valueOf(iArr[i2]));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @dza
    public static final <R> List<zvb<Character, R>> zip(@dza char[] cArr, @dza R[] rArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        int iMin = Math.min(cArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            char c2 = cArr[i2];
            arrayList.add(rtg.to(Character.valueOf(c2), rArr[i2]));
        }
        return arrayList;
    }

    @dza
    public static final <K, V> Map<K, List<V>> groupBy(@dza boolean[] zArr, @dza gm6<? super Boolean, ? extends K> gm6Var, @dza gm6<? super Boolean, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (boolean z : zArr) {
            K kInvoke = gm6Var.invoke(Boolean.valueOf(z));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(gm6Var2.invoke(Boolean.valueOf(z)));
        }
        return linkedHashMap;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R extends Comparable<? super R>> R maxOfOrNull(long[] jArr, gm6<? super Long, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Long.valueOf(jArr[0]));
        int lastIndex = getLastIndex(jArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Long.valueOf(jArr[i2]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R extends Comparable<? super R>> R minOfOrNull(long[] jArr, gm6<? super Long, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Long.valueOf(jArr[0]));
        int lastIndex = getLastIndex(jArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Long.valueOf(jArr[i2]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final <R extends Comparable<? super R>> R m45maxOf(long[] jArr, gm6<? super Long, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length != 0) {
            R rInvoke = gm6Var.invoke(Long.valueOf(jArr[0]));
            int lastIndex = getLastIndex(jArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Long.valueOf(jArr[i2]));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final <R extends Comparable<? super R>> R m81minOf(long[] jArr, gm6<? super Long, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length != 0) {
            R rInvoke = gm6Var.invoke(Long.valueOf(jArr[0]));
            int lastIndex = getLastIndex(jArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Long.valueOf(jArr[i2]));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @dza
    public static final <T, R> List<zvb<T, R>> zip(@dza T[] tArr, @dza Iterable<? extends R> iterable) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        int length = tArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i2 = 0;
        for (R r2 : iterable) {
            if (i2 >= length) {
                break;
            }
            arrayList.add(rtg.to(tArr[i2], r2));
            i2++;
        }
        return arrayList;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R extends Comparable<? super R>> R maxOfOrNull(float[] fArr, gm6<? super Float, ? extends R> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Float.valueOf(fArr[0]));
        int lastIndex = getLastIndex(fArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Float.valueOf(fArr[i2]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R extends Comparable<? super R>> R minOfOrNull(float[] fArr, gm6<? super Float, ? extends R> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Float.valueOf(fArr[0]));
        int lastIndex = getLastIndex(fArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Float.valueOf(fArr[i2]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @dza
    public static final <K, V> Map<K, List<V>> groupBy(@dza char[] cArr, @dza gm6<? super Character, ? extends K> gm6Var, @dza gm6<? super Character, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (char c2 : cArr) {
            K kInvoke = gm6Var.invoke(Character.valueOf(c2));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(gm6Var2.invoke(Character.valueOf(c2)));
        }
        return linkedHashMap;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final <R extends Comparable<? super R>> R m43maxOf(float[] fArr, gm6<? super Float, ? extends R> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length != 0) {
            R rInvoke = gm6Var.invoke(Float.valueOf(fArr[0]));
            int lastIndex = getLastIndex(fArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Float.valueOf(fArr[i2]));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R extends Comparable<? super R>> R maxOfOrNull(double[] dArr, gm6<? super Double, ? extends R> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Double.valueOf(dArr[0]));
        int lastIndex = getLastIndex(dArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Double.valueOf(dArr[i2]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final <R extends Comparable<? super R>> R m79minOf(float[] fArr, gm6<? super Float, ? extends R> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length != 0) {
            R rInvoke = gm6Var.invoke(Float.valueOf(fArr[0]));
            int lastIndex = getLastIndex(fArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Float.valueOf(fArr[i2]));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R extends Comparable<? super R>> R minOfOrNull(double[] dArr, gm6<? super Double, ? extends R> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Double.valueOf(dArr[0]));
        int lastIndex = getLastIndex(dArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Double.valueOf(dArr[i2]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @dza
    public static final <R> List<zvb<Byte, R>> zip(@dza byte[] bArr, @dza Iterable<? extends R> iterable) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        int length = bArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i2 = 0;
        for (R r2 : iterable) {
            if (i2 >= length) {
                break;
            }
            arrayList.add(rtg.to(Byte.valueOf(bArr[i2]), r2));
            i2++;
        }
        return arrayList;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R extends Comparable<? super R>> R maxOfOrNull(boolean[] zArr, gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Boolean.valueOf(zArr[0]));
        int lastIndex = getLastIndex(zArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Boolean.valueOf(zArr[i2]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R extends Comparable<? super R>> R minOfOrNull(boolean[] zArr, gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Boolean.valueOf(zArr[0]));
        int lastIndex = getLastIndex(zArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Boolean.valueOf(zArr[i2]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final <R extends Comparable<? super R>> R m42maxOf(double[] dArr, gm6<? super Double, ? extends R> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length != 0) {
            R rInvoke = gm6Var.invoke(Double.valueOf(dArr[0]));
            int lastIndex = getLastIndex(dArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Double.valueOf(dArr[i2]));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final <R extends Comparable<? super R>> R m78minOf(double[] dArr, gm6<? super Double, ? extends R> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length != 0) {
            R rInvoke = gm6Var.invoke(Double.valueOf(dArr[0]));
            int lastIndex = getLastIndex(dArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Double.valueOf(dArr[i2]));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @dza
    public static final <R> List<zvb<Short, R>> zip(@dza short[] sArr, @dza Iterable<? extends R> iterable) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        int length = sArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i2 = 0;
        for (R r2 : iterable) {
            if (i2 >= length) {
                break;
            }
            arrayList.add(rtg.to(Short.valueOf(sArr[i2]), r2));
            i2++;
        }
        return arrayList;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R extends Comparable<? super R>> R maxOfOrNull(char[] cArr, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(cArr[0]));
        int lastIndex = getLastIndex(cArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Character.valueOf(cArr[i2]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R extends Comparable<? super R>> R minOfOrNull(char[] cArr, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(cArr[0]));
        int lastIndex = getLastIndex(cArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Character.valueOf(cArr[i2]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final <R extends Comparable<? super R>> R m48maxOf(boolean[] zArr, gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length != 0) {
            R rInvoke = gm6Var.invoke(Boolean.valueOf(zArr[0]));
            int lastIndex = getLastIndex(zArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Boolean.valueOf(zArr[i2]));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final <R extends Comparable<? super R>> R m84minOf(boolean[] zArr, gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length != 0) {
            R rInvoke = gm6Var.invoke(Boolean.valueOf(zArr[0]));
            int lastIndex = getLastIndex(zArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Boolean.valueOf(zArr[i2]));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @dza
    public static final <R> List<zvb<Integer, R>> zip(@dza int[] iArr, @dza Iterable<? extends R> iterable) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        int length = iArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i2 = 0;
        for (R r2 : iterable) {
            if (i2 >= length) {
                break;
            }
            arrayList.add(rtg.to(Integer.valueOf(iArr[i2]), r2));
            i2++;
        }
        return arrayList;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final <R extends Comparable<? super R>> R m41maxOf(char[] cArr, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length != 0) {
            R rInvoke = gm6Var.invoke(Character.valueOf(cArr[0]));
            int lastIndex = getLastIndex(cArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Character.valueOf(cArr[i2]));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final <R extends Comparable<? super R>> R m77minOf(char[] cArr, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length != 0) {
            R rInvoke = gm6Var.invoke(Character.valueOf(cArr[0]));
            int lastIndex = getLastIndex(cArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Character.valueOf(cArr[i2]));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @dza
    public static final <R> List<zvb<Long, R>> zip(@dza long[] jArr, @dza Iterable<? extends R> iterable) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        int length = jArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i2 = 0;
        for (R r2 : iterable) {
            if (i2 >= length) {
                break;
            }
            arrayList.add(rtg.to(Long.valueOf(jArr[i2]), r2));
            i2++;
        }
        return arrayList;
    }

    @dza
    public static final <R> List<zvb<Float, R>> zip(@dza float[] fArr, @dza Iterable<? extends R> iterable) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        int length = fArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i2 = 0;
        for (R r2 : iterable) {
            if (i2 >= length) {
                break;
            }
            arrayList.add(rtg.to(Float.valueOf(fArr[i2]), r2));
            i2++;
        }
        return arrayList;
    }

    @dza
    public static final <R> List<zvb<Double, R>> zip(@dza double[] dArr, @dza Iterable<? extends R> iterable) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        int length = dArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i2 = 0;
        for (R r2 : iterable) {
            if (i2 >= length) {
                break;
            }
            arrayList.add(rtg.to(Double.valueOf(dArr[i2]), r2));
            i2++;
        }
        return arrayList;
    }

    @dza
    public static final <R> List<zvb<Boolean, R>> zip(@dza boolean[] zArr, @dza Iterable<? extends R> iterable) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        int length = zArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i2 = 0;
        for (R r2 : iterable) {
            if (i2 >= length) {
                break;
            }
            arrayList.add(rtg.to(Boolean.valueOf(zArr[i2]), r2));
            i2++;
        }
        return arrayList;
    }

    @dza
    public static final <R> List<zvb<Character, R>> zip(@dza char[] cArr, @dza Iterable<? extends R> iterable) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(iterable, "other");
        int length = cArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i2 = 0;
        for (R r2 : iterable) {
            if (i2 >= length) {
                break;
            }
            arrayList.add(rtg.to(Character.valueOf(cArr[i2]), r2));
            i2++;
        }
        return arrayList;
    }

    @dza
    public static final List<zvb<Byte, Byte>> zip(@dza byte[] bArr, @dza byte[] bArr2) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(bArr2, "other");
        int iMin = Math.min(bArr.length, bArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(rtg.to(Byte.valueOf(bArr[i2]), Byte.valueOf(bArr2[i2])));
        }
        return arrayList;
    }

    @dza
    public static final List<zvb<Short, Short>> zip(@dza short[] sArr, @dza short[] sArr2) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(sArr2, "other");
        int iMin = Math.min(sArr.length, sArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(rtg.to(Short.valueOf(sArr[i2]), Short.valueOf(sArr2[i2])));
        }
        return arrayList;
    }

    @dza
    public static final List<zvb<Integer, Integer>> zip(@dza int[] iArr, @dza int[] iArr2) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(iArr2, "other");
        int iMin = Math.min(iArr.length, iArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(rtg.to(Integer.valueOf(iArr[i2]), Integer.valueOf(iArr2[i2])));
        }
        return arrayList;
    }

    @dza
    public static final List<zvb<Long, Long>> zip(@dza long[] jArr, @dza long[] jArr2) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(jArr2, "other");
        int iMin = Math.min(jArr.length, jArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(rtg.to(Long.valueOf(jArr[i2]), Long.valueOf(jArr2[i2])));
        }
        return arrayList;
    }

    @dza
    public static final List<zvb<Float, Float>> zip(@dza float[] fArr, @dza float[] fArr2) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(fArr2, "other");
        int iMin = Math.min(fArr.length, fArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(rtg.to(Float.valueOf(fArr[i2]), Float.valueOf(fArr2[i2])));
        }
        return arrayList;
    }

    @dza
    public static final List<zvb<Double, Double>> zip(@dza double[] dArr, @dza double[] dArr2) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(dArr2, "other");
        int iMin = Math.min(dArr.length, dArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(rtg.to(Double.valueOf(dArr[i2]), Double.valueOf(dArr2[i2])));
        }
        return arrayList;
    }

    @dza
    public static final List<zvb<Boolean, Boolean>> zip(@dza boolean[] zArr, @dza boolean[] zArr2) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(zArr2, "other");
        int iMin = Math.min(zArr.length, zArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(rtg.to(Boolean.valueOf(zArr[i2]), Boolean.valueOf(zArr2[i2])));
        }
        return arrayList;
    }

    @dza
    public static final List<zvb<Character, Character>> zip(@dza char[] cArr, @dza char[] cArr2) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(cArr2, "other");
        int iMin = Math.min(cArr.length, cArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(rtg.to(Character.valueOf(cArr[i2]), Character.valueOf(cArr2[i2])));
        }
        return arrayList;
    }
}
