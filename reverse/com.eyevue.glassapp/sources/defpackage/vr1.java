package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nChangeList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChangeList.kt\nandroidx/compose/runtime/changelist/ChangeList\n+ 2 Operations.kt\nandroidx/compose/runtime/changelist/Operations\n+ 3 Operation.kt\nandroidx/compose/runtime/changelist/Operation$Remember\n+ 4 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 5 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateValue\n+ 6 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateAnchoredValue\n+ 7 Operation.kt\nandroidx/compose/runtime/changelist/Operation$AppendValue\n+ 8 Operation.kt\nandroidx/compose/runtime/changelist/Operation$TrimParentValues\n+ 9 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateAuxData\n+ 10 Operation.kt\nandroidx/compose/runtime/changelist/Operation$EnsureGroupStarted\n+ 11 Operation.kt\nandroidx/compose/runtime/changelist/Operation$InsertSlots\n+ 12 Operation.kt\nandroidx/compose/runtime/changelist/Operation$InsertSlotsWithFixups\n+ 13 Operation.kt\nandroidx/compose/runtime/changelist/Operation$MoveCurrentGroup\n+ 14 Operation.kt\nandroidx/compose/runtime/changelist/Operation$EndCompositionScope\n+ 15 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateNode\n+ 16 Operation.kt\nandroidx/compose/runtime/changelist/Operation$RemoveNode\n+ 17 Operation.kt\nandroidx/compose/runtime/changelist/Operation$MoveNode\n+ 18 Operation.kt\nandroidx/compose/runtime/changelist/Operation$AdvanceSlotsBy\n+ 19 Operation.kt\nandroidx/compose/runtime/changelist/Operation$Ups\n+ 20 Operation.kt\nandroidx/compose/runtime/changelist/Operation$Downs\n+ 21 Operation.kt\nandroidx/compose/runtime/changelist/Operation$SideEffect\n+ 22 Operation.kt\nandroidx/compose/runtime/changelist/Operation$DetermineMovableContentNodeIndex\n+ 23 Operation.kt\nandroidx/compose/runtime/changelist/Operation$CopyNodesToNewAnchorLocation\n+ 24 Operation.kt\nandroidx/compose/runtime/changelist/Operation$CopySlotTableToAnchorLocation\n+ 25 Operation.kt\nandroidx/compose/runtime/changelist/Operation$ReleaseMovableGroupAtCurrent\n+ 26 Operation.kt\nandroidx/compose/runtime/changelist/Operation$ApplyChangeList\n*L\n1#1,326:1\n166#2,5:327\n174#2,2:333\n173#2:335\n177#2,25:341\n203#2:367\n166#2,5:368\n174#2,2:375\n173#2:377\n177#2,25:383\n203#2:409\n166#2,5:410\n174#2,2:418\n173#2:420\n177#2,25:426\n203#2:452\n166#2,5:453\n174#2,2:460\n173#2:462\n177#2,25:468\n203#2:494\n166#2,5:495\n174#2,2:501\n173#2:503\n177#2,25:509\n203#2:535\n166#2,5:536\n174#2,2:542\n173#2:544\n177#2,25:550\n203#2:576\n166#2,5:577\n174#2,2:583\n173#2:585\n177#2,25:591\n203#2:617\n166#2,5:618\n174#2,2:625\n173#2:627\n177#2,25:633\n203#2:659\n166#2,5:660\n174#2,2:668\n173#2:670\n177#2,25:676\n203#2:702\n166#2,5:703\n174#2,2:709\n173#2:711\n177#2,25:717\n203#2:743\n166#2,5:744\n174#2,2:751\n173#2:753\n177#2,25:759\n203#2:785\n166#2,5:786\n174#2,2:793\n173#2:795\n177#2,25:801\n203#2:827\n166#2,5:828\n174#2,2:835\n173#2:837\n177#2,25:843\n203#2:869\n166#2,5:870\n174#2,2:878\n173#2:880\n177#2,25:886\n203#2:912\n166#2,5:913\n174#2,2:919\n173#2:921\n177#2,25:927\n203#2:953\n166#2,5:954\n174#2,2:960\n173#2:962\n177#2,25:968\n203#2:994\n166#2,5:995\n174#2,2:1001\n173#2:1003\n177#2,25:1009\n203#2:1035\n166#2,5:1036\n174#2,2:1042\n173#2:1044\n177#2,25:1050\n203#2:1076\n166#2,5:1077\n174#2,2:1084\n173#2:1086\n177#2,25:1092\n203#2:1118\n166#2,5:1119\n174#2,2:1126\n173#2:1128\n177#2,25:1134\n203#2:1160\n166#2,5:1161\n174#2,2:1170\n173#2:1172\n177#2,25:1178\n203#2:1204\n166#2,5:1205\n174#2,2:1213\n173#2:1215\n177#2,25:1221\n203#2:1247\n166#2,5:1248\n174#2,2:1255\n173#2:1257\n177#2,25:1263\n203#2:1289\n152#3:332\n50#4,5:336\n56#4:366\n50#4,5:378\n56#4:408\n50#4,5:421\n56#4:451\n50#4,5:463\n56#4:493\n50#4,5:504\n56#4:534\n50#4,5:545\n56#4:575\n50#4,5:586\n56#4:616\n50#4,5:628\n56#4:658\n50#4,5:671\n56#4:701\n50#4,5:712\n56#4:742\n50#4,5:754\n56#4:784\n50#4,5:796\n56#4:826\n50#4,5:838\n56#4:868\n50#4,5:881\n56#4:911\n50#4,5:922\n56#4:952\n50#4,5:963\n56#4:993\n50#4,5:1004\n56#4:1034\n50#4,5:1045\n56#4:1075\n50#4,5:1087\n56#4:1117\n50#4,5:1129\n56#4:1159\n50#4,5:1173\n56#4:1203\n50#4,5:1216\n56#4:1246\n50#4,5:1258\n56#4:1288\n223#5:373\n224#5:374\n262#6:415\n263#6:416\n264#6:417\n169#7:458\n170#7:459\n193#8:500\n310#9:541\n337#10:582\n501#11:623\n502#11:624\n529#12:665\n530#12:666\n531#12:667\n364#13:708\n401#14:749\n402#14:750\n433#15:791\n434#15:792\n454#16:833\n455#16:834\n477#17:875\n476#17:876\n478#17:877\n116#18:918\n77#19:959\n94#20:1000\n135#21:1041\n646#22:1082\n647#22:1083\n675#23:1124\n674#23:1125\n701#24:1166\n702#24:1167\n704#24:1168\n703#24:1169\n762#25:1210\n763#25:1211\n764#25:1212\n788#26:1253\n789#26:1254\n*S KotlinDebug\n*F\n+ 1 ChangeList.kt\nandroidx/compose/runtime/changelist/ChangeList\n*L\n84#1:327,5\n84#1:333,2\n84#1:335\n84#1:341,25\n84#1:367\n90#1:368,5\n90#1:375,2\n90#1:377\n90#1:383,25\n90#1:409\n97#1:410,5\n97#1:418,2\n97#1:420\n97#1:426,25\n97#1:452\n105#1:453,5\n105#1:460,2\n105#1:462\n105#1:468,25\n105#1:494\n112#1:495,5\n112#1:501,2\n112#1:503\n112#1:509,25\n112#1:535\n126#1:536,5\n126#1:542,2\n126#1:544\n126#1:550,25\n126#1:576\n136#1:577,5\n136#1:583,2\n136#1:585\n136#1:591,25\n136#1:617\n157#1:618,5\n157#1:625,2\n157#1:627\n157#1:633,25\n157#1:659\n168#1:660,5\n168#1:668,2\n168#1:670\n168#1:676,25\n168#1:702\n178#1:703,5\n178#1:709,2\n178#1:711\n178#1:717,25\n178#1:743\n187#1:744,5\n187#1:751,2\n187#1:753\n187#1:759,25\n187#1:785\n200#1:786,5\n200#1:793,2\n200#1:795\n200#1:801,25\n200#1:827\n208#1:828,5\n208#1:835,2\n208#1:837\n208#1:843,25\n208#1:869\n215#1:870,5\n215#1:878,2\n215#1:880\n215#1:886,25\n215#1:912\n223#1:913,5\n223#1:919,2\n223#1:921\n223#1:927,25\n223#1:953\n229#1:954,5\n229#1:960,2\n229#1:962\n229#1:968,25\n229#1:994\n236#1:995,5\n236#1:1001,2\n236#1:1003\n236#1:1009,25\n236#1:1035\n243#1:1036,5\n243#1:1042,2\n243#1:1044\n243#1:1050,25\n243#1:1076\n252#1:1077,5\n252#1:1084,2\n252#1:1086\n252#1:1092,25\n252#1:1118\n263#1:1119,5\n263#1:1126,2\n263#1:1128\n263#1:1134,25\n263#1:1160\n277#1:1161,5\n277#1:1170,2\n277#1:1172\n277#1:1178,25\n277#1:1204\n291#1:1205,5\n291#1:1213,2\n291#1:1215\n291#1:1221,25\n291#1:1247\n307#1:1248,5\n307#1:1255,2\n307#1:1257\n307#1:1263,25\n307#1:1289\n85#1:332\n84#1:336,5\n84#1:366\n90#1:378,5\n90#1:408\n97#1:421,5\n97#1:451\n105#1:463,5\n105#1:493\n112#1:504,5\n112#1:534\n126#1:545,5\n126#1:575\n136#1:586,5\n136#1:616\n157#1:628,5\n157#1:658\n168#1:671,5\n168#1:701\n178#1:712,5\n178#1:742\n187#1:754,5\n187#1:784\n200#1:796,5\n200#1:826\n208#1:838,5\n208#1:868\n215#1:881,5\n215#1:911\n223#1:922,5\n223#1:952\n229#1:963,5\n229#1:993\n236#1:1004,5\n236#1:1034\n243#1:1045,5\n243#1:1075\n252#1:1087,5\n252#1:1117\n263#1:1129,5\n263#1:1159\n277#1:1173,5\n277#1:1203\n291#1:1216,5\n291#1:1246\n307#1:1258,5\n307#1:1288\n91#1:373\n92#1:374\n98#1:415\n99#1:416\n100#1:417\n106#1:458\n107#1:459\n113#1:500\n127#1:541\n137#1:582\n158#1:623\n159#1:624\n169#1:665\n170#1:666\n171#1:667\n179#1:708\n188#1:749\n189#1:750\n201#1:791\n203#1:792\n209#1:833\n210#1:834\n216#1:875\n217#1:876\n218#1:877\n224#1:918\n230#1:959\n237#1:1000\n244#1:1041\n253#1:1082\n254#1:1083\n264#1:1124\n265#1:1125\n278#1:1166\n279#1:1167\n280#1:1168\n281#1:1169\n292#1:1210\n293#1:1211\n294#1:1212\n308#1:1253\n309#1:1254\n*E\n"})
public final class vr1 extends mpb {
    public static final int c = 8;

    @dza
    public final lpb b = new lpb();

    public static /* synthetic */ void pushExecuteOperationsIn$default(vr1 vr1Var, vr1 vr1Var2, tu7 tu7Var, int i, Object obj) {
        if ((i & 2) != 0) {
            tu7Var = null;
        }
        vr1Var.pushExecuteOperationsIn(vr1Var2, tu7Var);
    }

    public final void clear() {
        this.b.clear();
    }

    public final void executeAndFlushAllPendingChanges(@dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
        this.b.executeAndFlushAllPendingOperations(l40Var, g5fVar, bgdVar);
    }

    public final int getSize() {
        return this.b.getSize();
    }

    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    public final boolean isNotEmpty() {
        return this.b.isNotEmpty();
    }

    public final void pushAdvanceSlotsBy(int i) {
        lpb lpbVar = this.b;
        yob.a aVar = yob.a.d;
        lpbVar.pushOp(aVar);
        lpb.c.m3120setIntA6tL2VI(lpb.c.m3115constructorimpl(lpbVar), yob.q.m5504constructorimpl(0), i);
        if (lpbVar.h == lpbVar.createExpectedArgMask(aVar.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(aVar.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = aVar.getInts();
        int i2 = 0;
        for (int i3 = 0; i3 < ints; i3++) {
            if (((1 << i3) & lpbVar.h) != 0) {
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append(aVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i3)));
                i2++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = aVar.getObjects();
        int i4 = 0;
        for (int i5 = 0; i5 < objects; i5++) {
            if (((1 << i5) & lpbVar.i) != 0) {
                if (i2 > 0) {
                    sb2.append(", ");
                }
                sb2.append(aVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i5)));
                i4++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + aVar + ". Not all arguments were provided. Missing " + i2 + " int arguments (" + string + ") and " + i4 + " object arguments (" + string2 + ").");
    }

    public final void pushAppendValue(@dza ao aoVar, @k1b Object obj) {
        lpb lpbVar = this.b;
        yob.b bVar = yob.b.d;
        lpbVar.pushOp(bVar);
        lpb lpbVarM3115constructorimpl = lpb.c.m3115constructorimpl(lpbVar);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(0), aoVar);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(1), obj);
        if (lpbVar.h == lpbVar.createExpectedArgMask(bVar.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(bVar.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = bVar.getInts();
        int i = 0;
        for (int i2 = 0; i2 < ints; i2++) {
            if (((1 << i2) & lpbVar.h) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(bVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i2)));
                i++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = bVar.getObjects();
        int i3 = 0;
        for (int i4 = 0; i4 < objects; i4++) {
            if (((1 << i4) & lpbVar.i) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(bVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + bVar + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").");
    }

    public final void pushCopyNodesToNewAnchorLocation(@dza List<? extends Object> list, @dza tu7 tu7Var) {
        if (list.isEmpty()) {
            return;
        }
        lpb lpbVar = this.b;
        yob.d dVar = yob.d.d;
        lpbVar.pushOp(dVar);
        lpb lpbVarM3115constructorimpl = lpb.c.m3115constructorimpl(lpbVar);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(1), list);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(0), tu7Var);
        if (lpbVar.h == lpbVar.createExpectedArgMask(dVar.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(dVar.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = dVar.getInts();
        int i = 0;
        for (int i2 = 0; i2 < ints; i2++) {
            if (((1 << i2) & lpbVar.h) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(dVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i2)));
                i++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = dVar.getObjects();
        int i3 = 0;
        for (int i4 = 0; i4 < objects; i4++) {
            if (((1 << i4) & lpbVar.i) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(dVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + dVar + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").");
    }

    public final void pushCopySlotTableToAnchorLocation(@k1b bka bkaVar, @dza jn2 jn2Var, @dza cka ckaVar, @dza cka ckaVar2) {
        lpb lpbVar = this.b;
        yob.e eVar = yob.e.d;
        lpbVar.pushOp(eVar);
        lpb lpbVarM3115constructorimpl = lpb.c.m3115constructorimpl(lpbVar);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(0), bkaVar);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(1), jn2Var);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(3), ckaVar2);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(2), ckaVar);
        if (lpbVar.h == lpbVar.createExpectedArgMask(eVar.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(eVar.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = eVar.getInts();
        int i = 0;
        for (int i2 = 0; i2 < ints; i2++) {
            if (((1 << i2) & lpbVar.h) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(eVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i2)));
                i++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = eVar.getObjects();
        int i3 = 0;
        for (int i4 = 0; i4 < objects; i4++) {
            if (((1 << i4) & lpbVar.i) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(eVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + eVar + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").");
    }

    public final void pushDeactivateCurrentGroup() {
        this.b.push(yob.f.d);
    }

    public final void pushDetermineMovableContentNodeIndex(@dza tu7 tu7Var, @dza ao aoVar) {
        lpb lpbVar = this.b;
        yob.g gVar = yob.g.d;
        lpbVar.pushOp(gVar);
        lpb lpbVarM3115constructorimpl = lpb.c.m3115constructorimpl(lpbVar);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(0), tu7Var);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(1), aoVar);
        if (lpbVar.h == lpbVar.createExpectedArgMask(gVar.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(gVar.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = gVar.getInts();
        int i = 0;
        for (int i2 = 0; i2 < ints; i2++) {
            if (((1 << i2) & lpbVar.h) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(gVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i2)));
                i++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = gVar.getObjects();
        int i3 = 0;
        for (int i4 = 0; i4 < objects; i4++) {
            if (((1 << i4) & lpbVar.i) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(gVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + gVar + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").");
    }

    public final void pushDowns(@dza Object[] objArr) {
        if (objArr.length == 0) {
            return;
        }
        lpb lpbVar = this.b;
        yob.h hVar = yob.h.d;
        lpbVar.pushOp(hVar);
        lpb.c.m3121setObjectDKhxnng(lpb.c.m3115constructorimpl(lpbVar), yob.t.m5515constructorimpl(0), objArr);
        if (lpbVar.h == lpbVar.createExpectedArgMask(hVar.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(hVar.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = hVar.getInts();
        int i = 0;
        for (int i2 = 0; i2 < ints; i2++) {
            if (((1 << i2) & lpbVar.h) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(hVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i2)));
                i++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = hVar.getObjects();
        int i3 = 0;
        for (int i4 = 0; i4 < objects; i4++) {
            if (((1 << i4) & lpbVar.i) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(hVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + hVar + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").");
    }

    public final void pushEndCompositionScope(@dza gm6<? super in2, u1h> gm6Var, @dza in2 in2Var) {
        lpb lpbVar = this.b;
        yob.i iVar = yob.i.d;
        lpbVar.pushOp(iVar);
        lpb lpbVarM3115constructorimpl = lpb.c.m3115constructorimpl(lpbVar);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(0), gm6Var);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(1), in2Var);
        if (lpbVar.h == lpbVar.createExpectedArgMask(iVar.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(iVar.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = iVar.getInts();
        int i = 0;
        for (int i2 = 0; i2 < ints; i2++) {
            if (((1 << i2) & lpbVar.h) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(iVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i2)));
                i++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = iVar.getObjects();
        int i3 = 0;
        for (int i4 = 0; i4 < objects; i4++) {
            if (((1 << i4) & lpbVar.i) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(iVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + iVar + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").");
    }

    public final void pushEndCurrentGroup() {
        this.b.push(yob.j.d);
    }

    public final void pushEndMovableContentPlacement() {
        this.b.push(yob.k.d);
    }

    public final void pushEnsureGroupStarted(@dza ao aoVar) {
        lpb lpbVar = this.b;
        yob.l lVar = yob.l.d;
        lpbVar.pushOp(lVar);
        lpb.c.m3121setObjectDKhxnng(lpb.c.m3115constructorimpl(lpbVar), yob.t.m5515constructorimpl(0), aoVar);
        if (lpbVar.h == lpbVar.createExpectedArgMask(lVar.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(lVar.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = lVar.getInts();
        int i = 0;
        for (int i2 = 0; i2 < ints; i2++) {
            if (((1 << i2) & lpbVar.h) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(lVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i2)));
                i++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = lVar.getObjects();
        int i3 = 0;
        for (int i4 = 0; i4 < objects; i4++) {
            if (((1 << i4) & lpbVar.i) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(lVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + lVar + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").");
    }

    public final void pushEnsureRootStarted() {
        this.b.push(yob.m.d);
    }

    public final void pushExecuteOperationsIn(@dza vr1 vr1Var, @k1b tu7 tu7Var) {
        if (vr1Var.isNotEmpty()) {
            lpb lpbVar = this.b;
            yob.c cVar = yob.c.d;
            lpbVar.pushOp(cVar);
            lpb lpbVarM3115constructorimpl = lpb.c.m3115constructorimpl(lpbVar);
            lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(0), vr1Var);
            lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(1), tu7Var);
            if (lpbVar.h == lpbVar.createExpectedArgMask(cVar.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(cVar.getObjects())) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int ints = cVar.getInts();
            int i = 0;
            for (int i2 = 0; i2 < ints; i2++) {
                if (((1 << i2) & lpbVar.h) != 0) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(cVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i2)));
                    i++;
                }
            }
            String string = sb.toString();
            t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder();
            int objects = cVar.getObjects();
            int i3 = 0;
            for (int i4 = 0; i4 < objects; i4++) {
                if (((1 << i4) & lpbVar.i) != 0) {
                    if (i > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(cVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i4)));
                    i3++;
                }
            }
            String string2 = sb2.toString();
            t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
            gqc.throwIllegalStateException("Error while pushing " + cVar + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").");
        }
    }

    public final void pushInsertSlots(@dza ao aoVar, @dza d5f d5fVar) {
        lpb lpbVar = this.b;
        yob.o oVar = yob.o.d;
        lpbVar.pushOp(oVar);
        lpb lpbVarM3115constructorimpl = lpb.c.m3115constructorimpl(lpbVar);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(0), aoVar);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(1), d5fVar);
        if (lpbVar.h == lpbVar.createExpectedArgMask(oVar.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(oVar.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = oVar.getInts();
        int i = 0;
        for (int i2 = 0; i2 < ints; i2++) {
            if (((1 << i2) & lpbVar.h) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(oVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i2)));
                i++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = oVar.getObjects();
        int i3 = 0;
        for (int i4 = 0; i4 < objects; i4++) {
            if (((1 << i4) & lpbVar.i) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(oVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + oVar + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").");
    }

    public final void pushMoveCurrentGroup(int i) {
        lpb lpbVar = this.b;
        yob.r rVar = yob.r.d;
        lpbVar.pushOp(rVar);
        lpb.c.m3120setIntA6tL2VI(lpb.c.m3115constructorimpl(lpbVar), yob.q.m5504constructorimpl(0), i);
        if (lpbVar.h == lpbVar.createExpectedArgMask(rVar.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(rVar.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = rVar.getInts();
        int i2 = 0;
        for (int i3 = 0; i3 < ints; i3++) {
            if (((1 << i3) & lpbVar.h) != 0) {
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append(rVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i3)));
                i2++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = rVar.getObjects();
        int i4 = 0;
        for (int i5 = 0; i5 < objects; i5++) {
            if (((1 << i5) & lpbVar.i) != 0) {
                if (i2 > 0) {
                    sb2.append(", ");
                }
                sb2.append(rVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i5)));
                i4++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + rVar + ". Not all arguments were provided. Missing " + i2 + " int arguments (" + string + ") and " + i4 + " object arguments (" + string2 + ").");
    }

    public final void pushMoveNode(int i, int i2, int i3) {
        lpb lpbVar = this.b;
        yob.s sVar = yob.s.d;
        lpbVar.pushOp(sVar);
        lpb lpbVarM3115constructorimpl = lpb.c.m3115constructorimpl(lpbVar);
        lpb.c.m3120setIntA6tL2VI(lpbVarM3115constructorimpl, yob.q.m5504constructorimpl(1), i);
        lpb.c.m3120setIntA6tL2VI(lpbVarM3115constructorimpl, yob.q.m5504constructorimpl(0), i2);
        lpb.c.m3120setIntA6tL2VI(lpbVarM3115constructorimpl, yob.q.m5504constructorimpl(2), i3);
        if (lpbVar.h == lpbVar.createExpectedArgMask(sVar.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(sVar.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = sVar.getInts();
        int i4 = 0;
        for (int i5 = 0; i5 < ints; i5++) {
            if (((1 << i5) & lpbVar.h) != 0) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(sVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i5)));
                i4++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = sVar.getObjects();
        int i6 = 0;
        for (int i7 = 0; i7 < objects; i7++) {
            if (((1 << i7) & lpbVar.i) != 0) {
                if (i4 > 0) {
                    sb2.append(", ");
                }
                sb2.append(sVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i7)));
                i6++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + sVar + ". Not all arguments were provided. Missing " + i4 + " int arguments (" + string + ") and " + i6 + " object arguments (" + string2 + ").");
    }

    public final void pushReleaseMovableGroupAtCurrent(@dza nz2 nz2Var, @dza jn2 jn2Var, @dza cka ckaVar) {
        lpb lpbVar = this.b;
        yob.v vVar = yob.v.d;
        lpbVar.pushOp(vVar);
        lpb lpbVarM3115constructorimpl = lpb.c.m3115constructorimpl(lpbVar);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(0), nz2Var);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(1), jn2Var);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(2), ckaVar);
        if (lpbVar.h == lpbVar.createExpectedArgMask(vVar.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(vVar.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = vVar.getInts();
        int i = 0;
        for (int i2 = 0; i2 < ints; i2++) {
            if (((1 << i2) & lpbVar.h) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(vVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i2)));
                i++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = vVar.getObjects();
        int i3 = 0;
        for (int i4 = 0; i4 < objects; i4++) {
            if (((1 << i4) & lpbVar.i) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(vVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + vVar + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").");
    }

    public final void pushRemember(@dza cgd cgdVar) {
        lpb lpbVar = this.b;
        yob.w wVar = yob.w.d;
        lpbVar.pushOp(wVar);
        lpb.c.m3121setObjectDKhxnng(lpb.c.m3115constructorimpl(lpbVar), yob.t.m5515constructorimpl(0), cgdVar);
        if (lpbVar.h == lpbVar.createExpectedArgMask(wVar.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(wVar.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = wVar.getInts();
        int i = 0;
        for (int i2 = 0; i2 < ints; i2++) {
            if (((1 << i2) & lpbVar.h) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(wVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i2)));
                i++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = wVar.getObjects();
        int i3 = 0;
        for (int i4 = 0; i4 < objects; i4++) {
            if (((1 << i4) & lpbVar.i) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(wVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + wVar + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").");
    }

    public final void pushRemoveCurrentGroup() {
        this.b.push(yob.x.d);
    }

    public final void pushRemoveNode(int i, int i2) {
        lpb lpbVar = this.b;
        yob.y yVar = yob.y.d;
        lpbVar.pushOp(yVar);
        lpb lpbVarM3115constructorimpl = lpb.c.m3115constructorimpl(lpbVar);
        lpb.c.m3120setIntA6tL2VI(lpbVarM3115constructorimpl, yob.q.m5504constructorimpl(0), i);
        lpb.c.m3120setIntA6tL2VI(lpbVarM3115constructorimpl, yob.q.m5504constructorimpl(1), i2);
        if (lpbVar.h == lpbVar.createExpectedArgMask(yVar.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(yVar.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = yVar.getInts();
        int i3 = 0;
        for (int i4 = 0; i4 < ints; i4++) {
            if (((1 << i4) & lpbVar.h) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(yVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i4)));
                i3++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = yVar.getObjects();
        int i5 = 0;
        for (int i6 = 0; i6 < objects; i6++) {
            if (((1 << i6) & lpbVar.i) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(yVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i6)));
                i5++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + yVar + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
    }

    public final void pushResetSlots() {
        this.b.push(yob.z.d);
    }

    public final void pushSideEffect(@dza dm6<u1h> dm6Var) {
        lpb lpbVar = this.b;
        yob.a0 a0Var = yob.a0.d;
        lpbVar.pushOp(a0Var);
        lpb.c.m3121setObjectDKhxnng(lpb.c.m3115constructorimpl(lpbVar), yob.t.m5515constructorimpl(0), dm6Var);
        if (lpbVar.h == lpbVar.createExpectedArgMask(a0Var.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(a0Var.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = a0Var.getInts();
        int i = 0;
        for (int i2 = 0; i2 < ints; i2++) {
            if (((1 << i2) & lpbVar.h) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(a0Var.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i2)));
                i++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = a0Var.getObjects();
        int i3 = 0;
        for (int i4 = 0; i4 < objects; i4++) {
            if (((1 << i4) & lpbVar.i) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(a0Var.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + a0Var + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").");
    }

    public final void pushSkipToEndOfCurrentGroup() {
        this.b.push(yob.b0.d);
    }

    public final void pushTrimValues(int i) {
        lpb lpbVar = this.b;
        yob.d0 d0Var = yob.d0.d;
        lpbVar.pushOp(d0Var);
        lpb.c.m3120setIntA6tL2VI(lpb.c.m3115constructorimpl(lpbVar), yob.q.m5504constructorimpl(0), i);
        if (lpbVar.h == lpbVar.createExpectedArgMask(d0Var.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(d0Var.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = d0Var.getInts();
        int i2 = 0;
        for (int i3 = 0; i3 < ints; i3++) {
            if (((1 << i3) & lpbVar.h) != 0) {
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append(d0Var.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i3)));
                i2++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = d0Var.getObjects();
        int i4 = 0;
        for (int i5 = 0; i5 < objects; i5++) {
            if (((1 << i5) & lpbVar.i) != 0) {
                if (i2 > 0) {
                    sb2.append(", ");
                }
                sb2.append(d0Var.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i5)));
                i4++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + d0Var + ". Not all arguments were provided. Missing " + i2 + " int arguments (" + string + ") and " + i4 + " object arguments (" + string2 + ").");
    }

    public final void pushUpdateAnchoredValue(@k1b Object obj, @dza ao aoVar, int i) {
        lpb lpbVar = this.b;
        yob.e0 e0Var = yob.e0.d;
        lpbVar.pushOp(e0Var);
        lpb lpbVarM3115constructorimpl = lpb.c.m3115constructorimpl(lpbVar);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(0), obj);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(1), aoVar);
        lpb.c.m3120setIntA6tL2VI(lpbVarM3115constructorimpl, yob.q.m5504constructorimpl(0), i);
        if (lpbVar.h == lpbVar.createExpectedArgMask(e0Var.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(e0Var.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = e0Var.getInts();
        int i2 = 0;
        for (int i3 = 0; i3 < ints; i3++) {
            if (((1 << i3) & lpbVar.h) != 0) {
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append(e0Var.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i3)));
                i2++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = e0Var.getObjects();
        int i4 = 0;
        for (int i5 = 0; i5 < objects; i5++) {
            if (((1 << i5) & lpbVar.i) != 0) {
                if (i2 > 0) {
                    sb2.append(", ");
                }
                sb2.append(e0Var.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i5)));
                i4++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + e0Var + ". Not all arguments were provided. Missing " + i2 + " int arguments (" + string + ") and " + i4 + " object arguments (" + string2 + ").");
    }

    public final void pushUpdateAuxData(@k1b Object obj) {
        lpb lpbVar = this.b;
        yob.f0 f0Var = yob.f0.d;
        lpbVar.pushOp(f0Var);
        lpb.c.m3121setObjectDKhxnng(lpb.c.m3115constructorimpl(lpbVar), yob.t.m5515constructorimpl(0), obj);
        if (lpbVar.h == lpbVar.createExpectedArgMask(f0Var.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(f0Var.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = f0Var.getInts();
        int i = 0;
        for (int i2 = 0; i2 < ints; i2++) {
            if (((1 << i2) & lpbVar.h) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(f0Var.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i2)));
                i++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = f0Var.getObjects();
        int i3 = 0;
        for (int i4 = 0; i4 < objects; i4++) {
            if (((1 << i4) & lpbVar.i) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(f0Var.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + f0Var + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").");
    }

    public final <T, V> void pushUpdateNode(V v, @dza wm6<? super T, ? super V, u1h> wm6Var) {
        lpb lpbVar = this.b;
        yob.g0 g0Var = yob.g0.d;
        lpbVar.pushOp(g0Var);
        lpb lpbVarM3115constructorimpl = lpb.c.m3115constructorimpl(lpbVar);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(0), v);
        int iM5515constructorimpl = yob.t.m5515constructorimpl(1);
        t08.checkNotNull(wm6Var, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, iM5515constructorimpl, (wm6) kug.beforeCheckcastToFunctionOfArity(wm6Var, 2));
        if (lpbVar.h == lpbVar.createExpectedArgMask(g0Var.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(g0Var.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = g0Var.getInts();
        int i = 0;
        for (int i2 = 0; i2 < ints; i2++) {
            if (((1 << i2) & lpbVar.h) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(g0Var.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i2)));
                i++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = g0Var.getObjects();
        int i3 = 0;
        for (int i4 = 0; i4 < objects; i4++) {
            if (((1 << i4) & lpbVar.i) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(g0Var.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + g0Var + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").");
    }

    public final void pushUpdateValue(@k1b Object obj, int i) {
        lpb lpbVar = this.b;
        yob.h0 h0Var = yob.h0.d;
        lpbVar.pushOp(h0Var);
        lpb lpbVarM3115constructorimpl = lpb.c.m3115constructorimpl(lpbVar);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(0), obj);
        lpb.c.m3120setIntA6tL2VI(lpbVarM3115constructorimpl, yob.q.m5504constructorimpl(0), i);
        if (lpbVar.h == lpbVar.createExpectedArgMask(h0Var.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(h0Var.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = h0Var.getInts();
        int i2 = 0;
        for (int i3 = 0; i3 < ints; i3++) {
            if (((1 << i3) & lpbVar.h) != 0) {
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append(h0Var.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i3)));
                i2++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = h0Var.getObjects();
        int i4 = 0;
        for (int i5 = 0; i5 < objects; i5++) {
            if (((1 << i5) & lpbVar.i) != 0) {
                if (i2 > 0) {
                    sb2.append(", ");
                }
                sb2.append(h0Var.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i5)));
                i4++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + h0Var + ". Not all arguments were provided. Missing " + i2 + " int arguments (" + string + ") and " + i4 + " object arguments (" + string2 + ").");
    }

    public final void pushUps(int i) {
        lpb lpbVar = this.b;
        yob.i0 i0Var = yob.i0.d;
        lpbVar.pushOp(i0Var);
        lpb.c.m3120setIntA6tL2VI(lpb.c.m3115constructorimpl(lpbVar), yob.q.m5504constructorimpl(0), i);
        if (lpbVar.h == lpbVar.createExpectedArgMask(i0Var.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(i0Var.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = i0Var.getInts();
        int i2 = 0;
        for (int i3 = 0; i3 < ints; i3++) {
            if (((1 << i3) & lpbVar.h) != 0) {
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append(i0Var.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i3)));
                i2++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = i0Var.getObjects();
        int i4 = 0;
        for (int i5 = 0; i5 < objects; i5++) {
            if (((1 << i5) & lpbVar.i) != 0) {
                if (i2 > 0) {
                    sb2.append(", ");
                }
                sb2.append(i0Var.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i5)));
                i4++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + i0Var + ". Not all arguments were provided. Missing " + i2 + " int arguments (" + string + ") and " + i4 + " object arguments (" + string2 + ").");
    }

    public final void pushUseNode(@k1b Object obj) {
        if (obj instanceof zl2) {
            this.b.push(yob.j0.d);
        }
    }

    @Override // defpackage.mpb
    @dza
    public String toDebugString(@dza String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("ChangeList instance containing ");
        sb.append(getSize());
        sb.append(" operations");
        if (sb.length() > 0) {
            sb.append(":\n");
            sb.append(this.b.toDebugString(str));
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final void pushInsertSlots(@dza ao aoVar, @dza d5f d5fVar, @dza gr5 gr5Var) {
        lpb lpbVar = this.b;
        yob.p pVar = yob.p.d;
        lpbVar.pushOp(pVar);
        lpb lpbVarM3115constructorimpl = lpb.c.m3115constructorimpl(lpbVar);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(0), aoVar);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(1), d5fVar);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(2), gr5Var);
        if (lpbVar.h == lpbVar.createExpectedArgMask(pVar.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(pVar.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = pVar.getInts();
        int i = 0;
        for (int i2 = 0; i2 < ints; i2++) {
            if (((1 << i2) & lpbVar.h) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(pVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i2)));
                i++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = pVar.getObjects();
        int i3 = 0;
        for (int i4 = 0; i4 < objects; i4++) {
            if (((1 << i4) & lpbVar.i) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(pVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + pVar + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").");
    }
}
