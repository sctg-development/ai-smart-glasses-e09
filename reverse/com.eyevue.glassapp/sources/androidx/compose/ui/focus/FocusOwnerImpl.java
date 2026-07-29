package androidx.compose.ui.focus;

import android.view.KeyEvent;
import defpackage.ah8;
import defpackage.bb6;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.eo6;
import defpackage.fc3;
import defpackage.fpa;
import defpackage.gdd;
import defpackage.gha;
import defpackage.gm6;
import defpackage.hb6;
import defpackage.ib6;
import defpackage.k1b;
import defpackage.lxa;
import defpackage.ms7;
import defpackage.ocd;
import defpackage.op7;
import defpackage.p9f;
import defpackage.qb6;
import defpackage.qj8;
import defpackage.qxa;
import defpackage.rb6;
import defpackage.t08;
import defpackage.ti8;
import defpackage.u1h;
import defpackage.va6;
import defpackage.vd8;
import defpackage.wd8;
import defpackage.wm6;
import defpackage.ww3;
import defpackage.xb6;
import defpackage.xw3;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nFocusOwnerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusOwnerImpl.kt\nandroidx/compose/ui/focus/FocusOwnerImpl\n+ 2 FocusTransactionManager.kt\nandroidx/compose/ui/focus/FocusTransactionManager\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 10 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 11 NodeKind.kt\nandroidx/compose/ui/node/NodeKind\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,419:1\n360#1:446\n361#1:463\n363#1:509\n349#1:580\n350#1:652\n351#1:659\n352#1,2:706\n354#1:754\n355#1:761\n360#1:763\n361#1:780\n363#1:826\n349#1:828\n350#1:900\n351#1:907\n352#1,2:954\n354#1:1002\n355#1:1009\n360#1:1011\n361#1:1028\n363#1:1074\n349#1:1076\n350#1:1148\n351#1:1155\n352#1,2:1202\n354#1:1250\n355#1:1257\n59#2,5:420\n64#2,6:428\n43#2,4:434\n47#2,4:441\n1#3:425\n1#3:438\n1#3:449\n1#3:518\n1#3:589\n1#3:766\n1#3:837\n1#3:1014\n1#3:1085\n1#3:1266\n1#3:1429\n1#3:1527\n728#4,2:426\n728#4,2:439\n100#5:445\n100#5:510\n100#5:579\n108#5:762\n108#5:827\n102#5:1010\n102#5:1075\n94#5,7:1488\n94#5:1521\n255#6:447\n62#6:448\n63#6,8:450\n432#6,5:458\n437#6:464\n442#6,2:466\n444#6,8:471\n452#6,9:482\n461#6,8:494\n72#6,7:502\n283#6:511\n251#6,5:512\n62#6:517\n63#6,8:519\n432#6,5:527\n284#6:532\n437#6:533\n442#6,2:535\n444#6,8:540\n452#6,9:551\n461#6,8:563\n72#6,7:571\n286#6:578\n274#6,2:581\n251#6,5:583\n62#6:588\n63#6,8:590\n432#6,5:598\n276#6,3:603\n437#6:606\n442#6,2:608\n444#6,8:613\n452#6,9:624\n461#6,8:636\n72#6,7:644\n279#6:651\n432#6,12:660\n444#6,8:675\n452#6,9:686\n461#6,8:698\n432#6,12:708\n444#6,8:723\n452#6,9:734\n461#6,8:746\n255#6:764\n62#6:765\n63#6,8:767\n432#6,5:775\n437#6:781\n442#6,2:783\n444#6,8:788\n452#6,9:799\n461#6,8:811\n72#6,7:819\n274#6,2:829\n251#6,5:831\n62#6:836\n63#6,8:838\n432#6,5:846\n276#6,3:851\n437#6:854\n442#6,2:856\n444#6,8:861\n452#6,9:872\n461#6,8:884\n72#6,7:892\n279#6:899\n432#6,12:908\n444#6,8:923\n452#6,9:934\n461#6,8:946\n432#6,12:956\n444#6,8:971\n452#6,9:982\n461#6,8:994\n255#6:1012\n62#6:1013\n63#6,8:1015\n432#6,5:1023\n437#6:1029\n442#6,2:1031\n444#6,8:1036\n452#6,9:1047\n461#6,8:1059\n72#6,7:1067\n274#6,2:1077\n251#6,5:1079\n62#6:1084\n63#6,8:1086\n432#6,5:1094\n276#6,3:1099\n437#6:1102\n442#6,2:1104\n444#6,8:1109\n452#6,9:1120\n461#6,8:1132\n72#6,7:1140\n279#6:1147\n432#6,12:1156\n444#6,8:1171\n452#6,9:1182\n461#6,8:1194\n432#6,12:1204\n444#6,8:1219\n452#6,9:1230\n461#6,8:1242\n274#6,2:1258\n251#6,5:1260\n62#6:1265\n63#6,8:1267\n432#6,5:1275\n276#6,3:1280\n437#6:1283\n442#6,2:1285\n444#6,8:1290\n452#6,9:1301\n461#6,8:1313\n72#6,7:1321\n279#6:1328\n432#6,6:1335\n442#6,2:1342\n444#6,8:1347\n452#6,9:1358\n461#6,8:1370\n432#6,6:1378\n442#6,2:1385\n444#6,8:1390\n452#6,9:1401\n461#6,8:1413\n255#6:1427\n62#6:1428\n63#6,8:1430\n432#6,6:1438\n442#6,2:1445\n444#6,8:1450\n452#6,9:1461\n461#6,8:1473\n72#6,7:1481\n193#6,12:1496\n205#6,6:1515\n212#6,3:1523\n197#6:1526\n264#7:465\n264#7:534\n264#7:607\n264#7:782\n264#7:855\n264#7:1030\n264#7:1103\n264#7:1284\n264#7:1341\n264#7:1384\n264#7:1444\n264#7:1522\n245#8,3:468\n248#8,3:491\n245#8,3:537\n248#8,3:560\n245#8,3:610\n248#8,3:633\n245#8,3:672\n248#8,3:695\n245#8,3:720\n248#8,3:743\n245#8,3:785\n248#8,3:808\n245#8,3:858\n248#8,3:881\n245#8,3:920\n248#8,3:943\n245#8,3:968\n248#8,3:991\n245#8,3:1033\n248#8,3:1056\n245#8,3:1106\n248#8,3:1129\n245#8,3:1168\n248#8,3:1191\n245#8,3:1216\n248#8,3:1239\n245#8,3:1287\n248#8,3:1310\n245#8,3:1344\n248#8,3:1367\n245#8,3:1387\n248#8,3:1410\n245#8,3:1447\n248#8,3:1470\n1208#9:479\n1187#9,2:480\n1208#9:548\n1187#9,2:549\n1208#9:621\n1187#9,2:622\n1208#9:683\n1187#9,2:684\n1208#9:731\n1187#9,2:732\n1208#9:796\n1187#9,2:797\n1208#9:869\n1187#9,2:870\n1208#9:931\n1187#9,2:932\n1208#9:979\n1187#9,2:980\n1208#9:1044\n1187#9,2:1045\n1208#9:1117\n1187#9,2:1118\n1208#9:1179\n1187#9,2:1180\n1208#9:1227\n1187#9,2:1228\n1208#9:1298\n1187#9,2:1299\n1208#9:1355\n1187#9,2:1356\n1208#9:1398\n1187#9,2:1399\n1208#9:1458\n1187#9,2:1459\n51#10,6:653\n33#10,6:755\n51#10,6:901\n33#10,6:1003\n51#10,6:1149\n33#10,6:1251\n51#10,6:1329\n33#10,6:1421\n51#11:1495\n42#12,7:1508\n*S KotlinDebug\n*F\n+ 1 FocusOwnerImpl.kt\nandroidx/compose/ui/focus/FocusOwnerImpl\n*L\n268#1:446\n268#1:463\n268#1:509\n271#1:580\n271#1:652\n271#1:659\n271#1:706,2\n271#1:754\n271#1:761\n287#1:763\n287#1:780\n287#1:826\n289#1:828\n289#1:900\n289#1:907\n289#1:954,2\n289#1:1002\n289#1:1009\n307#1:1011\n307#1:1028\n307#1:1074\n309#1:1076\n309#1:1148\n309#1:1155\n309#1:1202,2\n309#1:1250\n309#1:1257\n148#1:420,5\n148#1:428,6\n177#1:434,4\n177#1:441,4\n148#1:425\n177#1:438\n268#1:449\n269#1:518\n271#1:589\n287#1:766\n289#1:837\n307#1:1014\n309#1:1085\n349#1:1266\n360#1:1429\n148#1:426,2\n177#1:439,2\n268#1:445\n269#1:510\n272#1:579\n287#1:762\n290#1:827\n307#1:1010\n310#1:1075\n378#1:1488,7\n379#1:1521\n268#1:447\n268#1:448\n268#1:450,8\n268#1:458,5\n268#1:464\n268#1:466,2\n268#1:471,8\n268#1:482,9\n268#1:494,8\n268#1:502,7\n269#1:511\n269#1:512,5\n269#1:517\n269#1:519,8\n269#1:527,5\n269#1:532\n269#1:533\n269#1:535,2\n269#1:540,8\n269#1:551,9\n269#1:563,8\n269#1:571,7\n269#1:578\n271#1:581,2\n271#1:583,5\n271#1:588\n271#1:590,8\n271#1:598,5\n271#1:603,3\n271#1:606\n271#1:608,2\n271#1:613,8\n271#1:624,9\n271#1:636,8\n271#1:644,7\n271#1:651\n271#1:660,12\n271#1:675,8\n271#1:686,9\n271#1:698,8\n271#1:708,12\n271#1:723,8\n271#1:734,9\n271#1:746,8\n287#1:764\n287#1:765\n287#1:767,8\n287#1:775,5\n287#1:781\n287#1:783,2\n287#1:788,8\n287#1:799,9\n287#1:811,8\n287#1:819,7\n289#1:829,2\n289#1:831,5\n289#1:836\n289#1:838,8\n289#1:846,5\n289#1:851,3\n289#1:854\n289#1:856,2\n289#1:861,8\n289#1:872,9\n289#1:884,8\n289#1:892,7\n289#1:899\n289#1:908,12\n289#1:923,8\n289#1:934,9\n289#1:946,8\n289#1:956,12\n289#1:971,8\n289#1:982,9\n289#1:994,8\n307#1:1012\n307#1:1013\n307#1:1015,8\n307#1:1023,5\n307#1:1029\n307#1:1031,2\n307#1:1036,8\n307#1:1047,9\n307#1:1059,8\n307#1:1067,7\n309#1:1077,2\n309#1:1079,5\n309#1:1084\n309#1:1086,8\n309#1:1094,5\n309#1:1099,3\n309#1:1102\n309#1:1104,2\n309#1:1109,8\n309#1:1120,9\n309#1:1132,8\n309#1:1140,7\n309#1:1147\n309#1:1156,12\n309#1:1171,8\n309#1:1182,9\n309#1:1194,8\n309#1:1204,12\n309#1:1219,8\n309#1:1230,9\n309#1:1242,8\n349#1:1258,2\n349#1:1260,5\n349#1:1265\n349#1:1267,8\n349#1:1275,5\n349#1:1280,3\n349#1:1283\n349#1:1285,2\n349#1:1290,8\n349#1:1301,9\n349#1:1313,8\n349#1:1321,7\n349#1:1328\n351#1:1335,6\n351#1:1342,2\n351#1:1347,8\n351#1:1358,9\n351#1:1370,8\n353#1:1378,6\n353#1:1385,2\n353#1:1390,8\n353#1:1401,9\n353#1:1413,8\n360#1:1427\n360#1:1428\n360#1:1430,8\n360#1:1438,6\n360#1:1445,2\n360#1:1450,8\n360#1:1461,9\n360#1:1473,8\n360#1:1481,7\n378#1:1496,12\n378#1:1515,6\n378#1:1523,3\n378#1:1526\n268#1:465\n269#1:534\n271#1:607\n287#1:782\n289#1:855\n307#1:1030\n309#1:1103\n349#1:1284\n351#1:1341\n353#1:1384\n360#1:1444\n379#1:1522\n268#1:468,3\n268#1:491,3\n269#1:537,3\n269#1:560,3\n271#1:610,3\n271#1:633,3\n271#1:672,3\n271#1:695,3\n271#1:720,3\n271#1:743,3\n287#1:785,3\n287#1:808,3\n289#1:858,3\n289#1:881,3\n289#1:920,3\n289#1:943,3\n289#1:968,3\n289#1:991,3\n307#1:1033,3\n307#1:1056,3\n309#1:1106,3\n309#1:1129,3\n309#1:1168,3\n309#1:1191,3\n309#1:1216,3\n309#1:1239,3\n349#1:1287,3\n349#1:1310,3\n351#1:1344,3\n351#1:1367,3\n353#1:1387,3\n353#1:1410,3\n360#1:1447,3\n360#1:1470,3\n268#1:479\n268#1:480,2\n269#1:548\n269#1:549,2\n271#1:621\n271#1:622,2\n271#1:683\n271#1:684,2\n271#1:731\n271#1:732,2\n287#1:796\n287#1:797,2\n289#1:869\n289#1:870,2\n289#1:931\n289#1:932,2\n289#1:979\n289#1:980,2\n307#1:1044\n307#1:1045,2\n309#1:1117\n309#1:1118,2\n309#1:1179\n309#1:1180,2\n309#1:1227\n309#1:1228,2\n349#1:1298\n349#1:1299,2\n351#1:1355\n351#1:1356,2\n353#1:1398\n353#1:1399,2\n360#1:1458\n360#1:1459,2\n271#1:653,6\n271#1:755,6\n289#1:901,6\n289#1:1003,6\n309#1:1149,6\n309#1:1251,6\n350#1:1329,6\n354#1:1421,6\n378#1:1495\n378#1:1508,7\n*E\n"})
public final class FocusOwnerImpl implements hb6 {
    public static final int k = 8;

    @dza
    public final wm6<androidx.compose.ui.focus.c, ocd, Boolean> a;

    @dza
    public final gm6<androidx.compose.ui.focus.c, Boolean> b;

    @dza
    public final dm6<u1h> c;

    @dza
    public final dm6<ocd> d;

    @dza
    public final dm6<ti8> e;

    @dza
    public final bb6 g;

    @k1b
    public fpa j;

    @dza
    public FocusTargetNode f = new FocusTargetNode();

    @dza
    public final xb6 h = new xb6();

    @dza
    public final androidx.compose.ui.e i = k.focusProperties(androidx.compose.ui.e.m0, e.a).then(new gha<FocusTargetNode>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$2
        @Override // defpackage.gha
        public boolean equals(@k1b Object obj) {
            return obj == this;
        }

        @Override // defpackage.gha
        public int hashCode() {
            return this.c.getRootFocusNode$ui_release().hashCode();
        }

        @Override // defpackage.gha
        public void inspectableProperties(@dza ms7 ms7Var) {
            ms7Var.setName("RootFocusTarget");
        }

        @Override // defpackage.gha
        public void update(@dza FocusTargetNode focusTargetNode) {
        }

        @Override // defpackage.gha
        @dza
        public FocusTargetNode create() {
            return this.c.getRootFocusNode$ui_release();
        }
    });

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[fc3.values().length];
            try {
                iArr[fc3.Redirected.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[fc3.Cancelled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[fc3.RedirectCancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[fc3.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public static final class b extends ah8 implements dm6<u1h> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }
    }

    public /* synthetic */ class c extends eo6 implements dm6<u1h> {
        public c(Object obj) {
            super(0, obj, FocusOwnerImpl.class, "invalidateOwnerFocusState", "invalidateOwnerFocusState()V", 0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((FocusOwnerImpl) this.receiver).invalidateOwnerFocusState();
        }
    }

    public static final class d extends ah8 implements gm6<FocusTargetNode, Boolean> {
        public final /* synthetic */ FocusTargetNode a;
        public final /* synthetic */ FocusOwnerImpl b;
        public final /* synthetic */ gm6<FocusTargetNode, Boolean> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(FocusTargetNode focusTargetNode, FocusOwnerImpl focusOwnerImpl, gm6<? super FocusTargetNode, Boolean> gm6Var) {
            super(1);
            this.a = focusTargetNode;
            this.b = focusOwnerImpl;
            this.c = gm6Var;
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza FocusTargetNode focusTargetNode) {
            boolean zBooleanValue;
            if (t08.areEqual(focusTargetNode, this.a)) {
                zBooleanValue = false;
            } else {
                if (t08.areEqual(focusTargetNode, this.b.getRootFocusNode$ui_release())) {
                    throw new IllegalStateException("Focus search landed at the root.");
                }
                zBooleanValue = this.c.invoke(focusTargetNode).booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    }

    public static final class e extends ah8 implements gm6<i, u1h> {
        public static final e a = new e();

        public e() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(i iVar) {
            invoke2(iVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza i iVar) {
            iVar.setCanFocus(false);
        }
    }

    public static final class f extends ah8 implements gm6<FocusTargetNode, Boolean> {
        public final /* synthetic */ gdd.h<Boolean> a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(gdd.h<Boolean> hVar, int i) {
            super(1);
            this.a = hVar;
            this.b = i;
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Boolean] */
        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza FocusTargetNode focusTargetNode) {
            this.a.a = q.m515requestFocusMxy_nc0(focusTargetNode, this.b);
            Boolean bool = this.a.a;
            return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
        }
    }

    public static final class g extends ah8 implements gm6<FocusTargetNode, Boolean> {
        public final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i) {
            super(1);
            this.a = i;
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza FocusTargetNode focusTargetNode) {
            Boolean boolM515requestFocusMxy_nc0 = q.m515requestFocusMxy_nc0(focusTargetNode, this.a);
            return Boolean.valueOf(boolM515requestFocusMxy_nc0 != null ? boolM515requestFocusMxy_nc0.booleanValue() : false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FocusOwnerImpl(@dza gm6<? super dm6<u1h>, u1h> gm6Var, @dza wm6<? super androidx.compose.ui.focus.c, ? super ocd, Boolean> wm6Var, @dza gm6<? super androidx.compose.ui.focus.c, Boolean> gm6Var2, @dza dm6<u1h> dm6Var, @dza dm6<ocd> dm6Var2, @dza dm6<? extends ti8> dm6Var3) {
        this.a = wm6Var;
        this.b = gm6Var2;
        this.c = dm6Var;
        this.d = dm6Var2;
        this.e = dm6Var3;
        this.g = new bb6(gm6Var, new c(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidateOwnerFocusState() {
        if (this.f.getFocusState() == rb6.Inactive) {
            this.c.invoke();
        }
    }

    private final androidx.compose.ui.e.d lastLocalKeyInputNode(ww3 ww3Var) {
        int iM4014constructorimpl = qxa.m4014constructorimpl(1024) | qxa.m4014constructorimpl(8192);
        if (!ww3Var.getNode().isAttached()) {
            op7.throwIllegalStateException("visitLocalDescendants called on an unattached node");
        }
        androidx.compose.ui.e.d node = ww3Var.getNode();
        androidx.compose.ui.e.d dVar = null;
        if ((node.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) != 0) {
            for (androidx.compose.ui.e.d child$ui_release = node.getChild$ui_release(); child$ui_release != null; child$ui_release = child$ui_release.getChild$ui_release()) {
                if ((child$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                    if ((qxa.m4014constructorimpl(1024) & child$ui_release.getKindSet$ui_release()) != 0) {
                        return dVar;
                    }
                    dVar = child$ui_release;
                }
            }
        }
        return dVar;
    }

    /* JADX INFO: renamed from: nearestAncestorIncludingSelf-64DMado, reason: not valid java name */
    private final /* synthetic */ <T> T m473nearestAncestorIncludingSelf64DMado(ww3 ww3Var, int i) {
        lxa nodes$ui_release;
        if (!ww3Var.getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        ww3 node = ww3Var.getNode();
        qj8 qj8VarRequireLayoutNode = xw3.requireLayoutNode(ww3Var);
        while (qj8VarRequireLayoutNode != null) {
            if ((qj8VarRequireLayoutNode.getNodes$ui_release().getHead$ui_release().getAggregateChildKindSet$ui_release() & i) != 0) {
                while (node != null) {
                    if ((((androidx.compose.ui.e.d) node).getKindSet$ui_release() & i) != 0) {
                        t08.reifiedOperationMarker(3, "T");
                        return (T) node;
                    }
                    node = (T) ((androidx.compose.ui.e.d) node).getParent$ui_release();
                }
            }
            qj8VarRequireLayoutNode = qj8VarRequireLayoutNode.getParent$ui_release();
            node = (qj8VarRequireLayoutNode == null || (nodes$ui_release = qj8VarRequireLayoutNode.getNodes$ui_release()) == null) ? (T) null : (T) nodes$ui_release.getTail$ui_release();
        }
        return null;
    }

    /* JADX INFO: renamed from: traverseAncestorsIncludingSelf-QFhIj7k, reason: not valid java name */
    private final /* synthetic */ <T extends ww3> void m474traverseAncestorsIncludingSelfQFhIj7k(ww3 ww3Var, int i, gm6<? super T, u1h> gm6Var, dm6<u1h> dm6Var, gm6<? super T, u1h> gm6Var2) {
        int size;
        lxa nodes$ui_release;
        if (!ww3Var.getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.d parent$ui_release = ww3Var.getNode().getParent$ui_release();
        qj8 qj8VarRequireLayoutNode = xw3.requireLayoutNode(ww3Var);
        ArrayList arrayList = null;
        while (qj8VarRequireLayoutNode != null) {
            if ((qj8VarRequireLayoutNode.getNodes$ui_release().getHead$ui_release().getAggregateChildKindSet$ui_release() & i) != 0) {
                while (parent$ui_release != null) {
                    if ((parent$ui_release.getKindSet$ui_release() & i) != 0) {
                        for (androidx.compose.ui.e.d dVarPop = parent$ui_release; dVarPop != null; dVarPop = xw3.pop(null)) {
                            t08.reifiedOperationMarker(3, "T");
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(dVarPop);
                        }
                    }
                    parent$ui_release = parent$ui_release.getParent$ui_release();
                }
            }
            qj8VarRequireLayoutNode = qj8VarRequireLayoutNode.getParent$ui_release();
            parent$ui_release = (qj8VarRequireLayoutNode == null || (nodes$ui_release = qj8VarRequireLayoutNode.getNodes$ui_release()) == null) ? null : nodes$ui_release.getTail$ui_release();
        }
        if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
            while (true) {
                int i2 = size - 1;
                gm6Var.invoke((Object) arrayList.get(size));
                if (i2 < 0) {
                    break;
                } else {
                    size = i2;
                }
            }
        }
        for (androidx.compose.ui.e.d node = ww3Var.getNode(); node != null; node = xw3.pop(null)) {
            t08.reifiedOperationMarker(3, "T");
            gm6Var.invoke(node);
        }
        dm6Var.invoke();
        for (androidx.compose.ui.e.d node2 = ww3Var.getNode(); node2 != null; node2 = xw3.pop(null)) {
            t08.reifiedOperationMarker(3, "T");
            gm6Var2.invoke(node2);
        }
        if (arrayList != null) {
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                gm6Var2.invoke((Object) arrayList.get(i3));
            }
        }
    }

    /* JADX INFO: renamed from: validateKeyEvent-ZmokQxo, reason: not valid java name */
    private final boolean m475validateKeyEventZmokQxo(KeyEvent keyEvent) {
        long jM5024getKeyZmokQxo = wd8.m5024getKeyZmokQxo(keyEvent);
        int iM5025getTypeZmokQxo = wd8.m5025getTypeZmokQxo(keyEvent);
        vd8.a aVar = vd8.b;
        if (vd8.m4838equalsimpl0(iM5025getTypeZmokQxo, aVar.m4842getKeyDownCS__XNY())) {
            fpa fpaVar = this.j;
            if (fpaVar == null) {
                fpaVar = new fpa(3);
                this.j = fpaVar;
            }
            fpaVar.plusAssign(jM5024getKeyZmokQxo);
        } else if (vd8.m4838equalsimpl0(iM5025getTypeZmokQxo, aVar.m4843getKeyUpCS__XNY())) {
            fpa fpaVar2 = this.j;
            if (fpaVar2 == null || !fpaVar2.contains(jM5024getKeyZmokQxo)) {
                return false;
            }
            fpa fpaVar3 = this.j;
            if (fpaVar3 != null) {
                fpaVar3.remove(jM5024getKeyZmokQxo);
            }
        }
        return true;
    }

    @Override // defpackage.cb6
    public void clearFocus(boolean z) {
        mo476clearFocusI7lrPNg(z, true, true, androidx.compose.ui.focus.c.b.m497getExitdhqQ8s());
    }

    @Override // defpackage.hb6
    /* JADX INFO: renamed from: clearFocus-I7lrPNg, reason: not valid java name */
    public boolean mo476clearFocusI7lrPNg(boolean z, boolean z2, boolean z3, int i) {
        boolean zClearFocus;
        xb6 focusTransactionManager = getFocusTransactionManager();
        b bVar = b.a;
        try {
            if (focusTransactionManager.c) {
                focusTransactionManager.cancelTransaction();
            }
            focusTransactionManager.beginTransaction();
            if (bVar != null) {
                focusTransactionManager.b.add(bVar);
            }
            if (!z) {
                int i2 = a.a[q.m511performCustomClearFocusMxy_nc0(this.f, i).ordinal()];
                zClearFocus = (i2 == 1 || i2 == 2 || i2 == 3) ? false : q.clearFocus(this.f, z, z2);
            }
            focusTransactionManager.commitTransaction();
            if (zClearFocus && z3) {
                this.c.invoke();
            }
            return zClearFocus;
        } catch (Throwable th) {
            focusTransactionManager.commitTransaction();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    @Override // defpackage.hb6
    /* JADX INFO: renamed from: dispatchInterceptedSoftKeyboardEvent-ZmokQxo, reason: not valid java name */
    public boolean mo477dispatchInterceptedSoftKeyboardEventZmokQxo(@defpackage.dza android.view.KeyEvent r15) {
        /*
            Method dump skipped, instruction units count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.mo477dispatchInterceptedSoftKeyboardEventZmokQxo(android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:103:0x016c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0171  */
    /* JADX WARN: Code duplicated, block: B:228:0x0313  */
    /* JADX WARN: Code duplicated, block: B:304:0x0168 A[EDGE_INSN: B:304:0x0168->B:101:0x0168 BREAK  A[LOOP:14: B:62:0x00eb->B:309:0x00eb, LOOP_LABEL: LOOP:14: B:62:0x00eb->B:309:0x00eb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x014f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:61:0x00df  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fc A[ADDED_TO_REGION, LOOP:15: B:65:0x00fc->B:93:0x014f, LOOP_START, PHI: r10
      0x00fc: PHI (r10v9 androidx.compose.ui.e$d) = (r10v4 androidx.compose.ui.e$d), (r10v10 androidx.compose.ui.e$d) binds: [B:64:0x00fa, B:93:0x014f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:68:0x0105  */
    /* JADX WARN: Code duplicated, block: B:70:0x0109  */
    /* JADX WARN: Code duplicated, block: B:73:0x010e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r11v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v44 */
    /* JADX WARN: Type inference failed for: r11v64 */
    /* JADX WARN: Type inference failed for: r11v65 */
    /* JADX WARN: Type inference failed for: r11v66 */
    /* JADX WARN: Type inference failed for: r11v67 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r4v10, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v5, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r4v9, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    @Override // defpackage.hb6
    /* JADX INFO: renamed from: dispatchKeyEvent-YhN2O0w, reason: not valid java name */
    public boolean mo478dispatchKeyEventYhN2O0w(@defpackage.dza android.view.KeyEvent r17, @defpackage.dza defpackage.dm6<java.lang.Boolean> r18) {
        /*
            Method dump skipped, instruction units count: 801
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.mo478dispatchKeyEventYhN2O0w(android.view.KeyEvent, dm6):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    @Override // defpackage.hb6
    public boolean dispatchRotaryEvent(@defpackage.dza defpackage.ysd r15) {
        /*
            Method dump skipped, instruction units count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.dispatchRotaryEvent(ysd):boolean");
    }

    @Override // defpackage.hb6
    @k1b
    /* JADX INFO: renamed from: focusSearch-ULY8qGw, reason: not valid java name */
    public Boolean mo479focusSearchULY8qGw(int i, @k1b ocd ocdVar, @dza gm6<? super FocusTargetNode, Boolean> gm6Var) {
        FocusTargetNode focusTargetNodeFindActiveFocusNode = r.findActiveFocusNode(this.f);
        if (focusTargetNodeFindActiveFocusNode != null) {
            l lVarM516customFocusSearchOMvw8 = r.m516customFocusSearchOMvw8(focusTargetNodeFindActiveFocusNode, i, this.e.invoke());
            l.a aVar = l.b;
            if (t08.areEqual(lVarM516customFocusSearchOMvw8, aVar.getCancel())) {
                return null;
            }
            if (!t08.areEqual(lVarM516customFocusSearchOMvw8, aVar.getDefault())) {
                return Boolean.valueOf(lVarM516customFocusSearchOMvw8.findFocusTargetNode$ui_release(gm6Var));
            }
        } else {
            focusTargetNodeFindActiveFocusNode = null;
        }
        return r.m517focusSearch0X8WOeE(this.f, i, this.e.invoke(), ocdVar, new d(focusTargetNodeFindActiveFocusNode, this, gm6Var));
    }

    @Override // defpackage.hb6
    @k1b
    public ocd getFocusRect() {
        FocusTargetNode focusTargetNodeFindActiveFocusNode = r.findActiveFocusNode(this.f);
        if (focusTargetNodeFindActiveFocusNode != null) {
            return r.focusRect(focusTargetNodeFindActiveFocusNode);
        }
        return null;
    }

    @Override // defpackage.hb6
    @dza
    public xb6 getFocusTransactionManager() {
        return this.h;
    }

    @Override // defpackage.hb6
    @dza
    public androidx.compose.ui.e getModifier() {
        return this.i;
    }

    @dza
    public final FocusTargetNode getRootFocusNode$ui_release() {
        return this.f;
    }

    @Override // defpackage.hb6
    @dza
    public qb6 getRootState() {
        return this.f.getFocusState();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Boolean] */
    @Override // defpackage.cb6
    /* JADX INFO: renamed from: moveFocus-3ESFkO8, reason: not valid java name */
    public boolean mo480moveFocus3ESFkO8(int i) {
        gdd.h hVar = new gdd.h();
        hVar.a = Boolean.FALSE;
        Boolean boolMo479focusSearchULY8qGw = mo479focusSearchULY8qGw(i, this.d.invoke(), new f(hVar, i));
        if (boolMo479focusSearchULY8qGw == null || hVar.a == 0) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        if (t08.areEqual(boolMo479focusSearchULY8qGw, bool) && t08.areEqual(hVar.a, bool)) {
            return true;
        }
        if (h.m504is1dFocusSearch3ESFkO8(i)) {
            return mo476clearFocusI7lrPNg(false, true, false, i) && mo482takeFocusaToIllA(i, null);
        }
        return this.b.invoke(androidx.compose.ui.focus.c.m486boximpl(i)).booleanValue();
    }

    @Override // defpackage.hb6
    public void releaseFocus() {
        xb6 focusTransactionManager = getFocusTransactionManager();
        if (focusTransactionManager.c) {
            q.clearFocus(this.f, true, true);
            return;
        }
        try {
            focusTransactionManager.beginTransaction();
            q.clearFocus(this.f, true, true);
        } finally {
            focusTransactionManager.commitTransaction();
        }
    }

    @Override // defpackage.hb6
    /* JADX INFO: renamed from: requestFocusForOwner-7o62pno, reason: not valid java name */
    public boolean mo481requestFocusForOwner7o62pno(@k1b androidx.compose.ui.focus.c cVar, @k1b ocd ocdVar) {
        return this.a.invoke(cVar, ocdVar).booleanValue();
    }

    @Override // defpackage.hb6
    public void scheduleInvalidation(@dza FocusTargetNode focusTargetNode) {
        this.g.scheduleInvalidation(focusTargetNode);
    }

    public final void setRootFocusNode$ui_release(@dza FocusTargetNode focusTargetNode) {
        this.f = focusTargetNode;
    }

    @Override // defpackage.hb6
    /* JADX INFO: renamed from: takeFocus-aToIllA, reason: not valid java name */
    public boolean mo482takeFocusaToIllA(int i, @k1b ocd ocdVar) {
        Boolean boolMo479focusSearchULY8qGw = mo479focusSearchULY8qGw(i, ocdVar, new g(i));
        if (boolMo479focusSearchULY8qGw != null) {
            return boolMo479focusSearchULY8qGw.booleanValue();
        }
        return false;
    }

    @Override // defpackage.hb6
    public void scheduleInvalidation(@dza va6 va6Var) {
        this.g.scheduleInvalidation(va6Var);
    }

    @Override // defpackage.hb6
    public void scheduleInvalidation(@dza ib6 ib6Var) {
        this.g.scheduleInvalidation(ib6Var);
    }
}
