package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSnapshotStateList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateList.kt\nandroidx/compose/runtime/snapshots/SnapshotStateList\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 4 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,496:1\n170#1:497\n209#1,10:507\n219#1:518\n170#1:519\n220#1,9:521\n166#1:530\n229#1,7:536\n239#1,6:546\n202#1,17:552\n219#1:570\n170#1:571\n220#1,9:573\n166#1:582\n229#1,7:588\n239#1,6:598\n207#1:604\n209#1,10:605\n219#1:616\n170#1:617\n220#1,9:619\n166#1:628\n229#1,7:634\n239#1,6:644\n166#1:650\n209#1,10:661\n219#1:672\n170#1:673\n220#1,9:675\n166#1:684\n229#1,7:690\n239#1,6:700\n209#1,10:706\n219#1:717\n170#1:718\n220#1,9:720\n166#1:729\n229#1,7:735\n239#1,6:745\n202#1,17:752\n219#1:770\n170#1:771\n220#1,9:773\n166#1:782\n229#1,7:788\n239#1,6:798\n207#1:804\n206#1,13:805\n219#1:819\n170#1:820\n220#1,9:822\n166#1:831\n229#1,7:837\n239#1,6:847\n207#1:853\n175#1,5:854\n180#1:860\n170#1:861\n181#1,7:863\n166#1:870\n188#1,7:876\n197#1,3:886\n175#1,5:889\n180#1:895\n170#1:896\n181#1,7:898\n166#1:905\n188#1,7:911\n197#1,3:921\n170#1:924\n175#1,5:936\n180#1:942\n170#1:943\n181#1,7:945\n166#1:952\n188#1,7:958\n197#1,3:968\n170#1:972\n166#1:974\n213#1,6:985\n219#1:992\n170#1:993\n220#1,9:995\n166#1:1004\n229#1,7:1010\n239#1,6:1020\n213#1,7:1026\n170#1:1033\n220#1,9:1035\n166#1:1044\n229#1,7:1050\n239#1,6:1060\n170#1:1067\n166#1:1069\n170#1:1081\n166#1:1083\n2420#2:498\n2420#2:506\n2420#2:520\n2313#2,2:531\n1843#2:533\n2315#2,2:534\n2317#2,3:543\n2420#2:572\n2313#2,2:583\n1843#2:585\n2315#2,2:586\n2317#2,3:595\n2420#2:618\n2313#2,2:629\n1843#2:631\n2315#2,2:632\n2317#2,3:641\n2313#2,2:651\n1843#2:653\n2315#2,2:655\n2317#2,3:658\n2420#2:674\n2313#2,2:685\n1843#2:687\n2315#2,2:688\n2317#2,3:697\n2420#2:719\n2313#2,2:730\n1843#2:732\n2315#2,2:733\n2317#2,3:742\n2420#2:772\n2313#2,2:783\n1843#2:785\n2315#2,2:786\n2317#2,3:795\n2420#2:821\n2313#2,2:832\n1843#2:834\n2315#2,2:835\n2317#2,3:844\n2420#2:862\n2313#2,2:871\n1843#2:873\n2315#2,2:874\n2317#2,3:883\n2420#2:897\n2313#2,2:906\n1843#2:908\n2315#2,2:909\n2317#2,3:918\n2420#2:925\n2313#2,2:926\n1843#2:928\n2315#2,5:930\n2420#2:935\n2420#2:944\n2313#2,2:953\n1843#2:955\n2315#2,2:956\n2317#2,3:965\n2420#2:973\n2313#2,2:975\n1843#2:977\n2315#2,2:979\n2317#2,3:982\n2420#2:994\n2313#2,2:1005\n1843#2:1007\n2315#2,2:1008\n2317#2,3:1017\n2420#2:1034\n2313#2,2:1045\n1843#2:1047\n2315#2,2:1048\n2317#2,3:1057\n2420#2:1068\n2313#2,2:1070\n1843#2:1072\n2315#2,2:1074\n2317#2,3:1077\n2420#2:1082\n2313#2,2:1084\n1843#2:1086\n2315#2,2:1088\n2317#2,3:1091\n33#3,7:499\n89#4:517\n89#4:569\n89#4:615\n89#4:654\n89#4:657\n89#4:671\n89#4:716\n89#4:769\n89#4:818\n89#4:859\n89#4:894\n89#4:929\n89#4:941\n89#4:971\n89#4:978\n89#4:981\n89#4:991\n89#4:1066\n89#4:1073\n89#4:1076\n89#4:1080\n89#4:1087\n89#4:1090\n1#5:751\n*S KotlinDebug\n*F\n+ 1 SnapshotStateList.kt\nandroidx/compose/runtime/snapshots/SnapshotStateList\n*L\n70#1:497\n117#1:507,10\n117#1:518\n117#1:519\n117#1:521,9\n117#1:530\n117#1:536,7\n117#1:546,6\n118#1:552,17\n118#1:570\n118#1:571\n118#1:573,9\n118#1:582\n118#1:588,7\n118#1:598,6\n118#1:604\n123#1:605,10\n123#1:616\n123#1:617\n123#1:619,9\n123#1:628\n123#1:634,7\n123#1:644,6\n125#1:650\n133#1:661,10\n133#1:672\n133#1:673\n133#1:675,9\n133#1:684\n133#1:690,7\n133#1:700,6\n134#1:706,10\n134#1:717\n134#1:718\n134#1:720,9\n134#1:729\n134#1:735,7\n134#1:745,6\n135#1:752,17\n135#1:770\n135#1:771\n135#1:773,9\n135#1:782\n135#1:788,7\n135#1:798,6\n135#1:804\n138#1:805,13\n138#1:819\n138#1:820\n138#1:822,9\n138#1:831\n138#1:837,7\n138#1:847,6\n138#1:853\n142#1:854,5\n142#1:860\n142#1:861\n142#1:863,7\n142#1:870\n142#1:876,7\n142#1:886,3\n149#1:889,5\n149#1:895\n149#1:896\n149#1:898,7\n149#1:905\n149#1:911,7\n149#1:921,3\n162#1:924\n172#1:936,5\n172#1:942\n172#1:943\n172#1:945,7\n172#1:952\n172#1:958,7\n172#1:968,3\n180#1:972\n187#1:974\n206#1:985,6\n206#1:992\n206#1:993\n206#1:995,9\n206#1:1004\n206#1:1010,7\n206#1:1020,6\n206#1:1026,7\n206#1:1033\n206#1:1035,9\n206#1:1044\n206#1:1050,7\n206#1:1060,6\n219#1:1067\n228#1:1069\n219#1:1081\n228#1:1083\n70#1:498\n113#1:506\n117#1:520\n117#1:531,2\n117#1:533\n117#1:534,2\n117#1:543,3\n118#1:572\n118#1:583,2\n118#1:585\n118#1:586,2\n118#1:595,3\n123#1:618\n123#1:629,2\n123#1:631\n123#1:632,2\n123#1:641,3\n125#1:651,2\n125#1:653\n125#1:655,2\n125#1:658,3\n133#1:674\n133#1:685,2\n133#1:687\n133#1:688,2\n133#1:697,3\n134#1:719\n134#1:730,2\n134#1:732\n134#1:733,2\n134#1:742,3\n135#1:772\n135#1:783,2\n135#1:785\n135#1:786,2\n135#1:795,3\n138#1:821\n138#1:832,2\n138#1:834\n138#1:835,2\n138#1:844,3\n142#1:862\n142#1:871,2\n142#1:873\n142#1:874,2\n142#1:883,3\n149#1:897\n149#1:906,2\n149#1:908\n149#1:909,2\n149#1:918,3\n162#1:925\n166#1:926,2\n166#1:928\n166#1:930,5\n170#1:935\n172#1:944\n172#1:953,2\n172#1:955\n172#1:956,2\n172#1:965,3\n180#1:973\n187#1:975,2\n187#1:977\n187#1:979,2\n187#1:982,3\n206#1:994\n206#1:1005,2\n206#1:1007\n206#1:1008,2\n206#1:1017,3\n206#1:1034\n206#1:1045,2\n206#1:1047\n206#1:1048,2\n206#1:1057,3\n219#1:1068\n228#1:1070,2\n228#1:1072\n228#1:1074,2\n228#1:1077,3\n219#1:1082\n228#1:1084,2\n228#1:1086\n228#1:1088,2\n228#1:1091,3\n107#1:499,7\n117#1:517\n118#1:569\n123#1:615\n125#1:654\n126#1:657\n133#1:671\n134#1:716\n135#1:769\n138#1:818\n142#1:859\n149#1:894\n166#1:929\n172#1:941\n179#1:971\n187#1:978\n188#1:981\n206#1:991\n218#1:1066\n228#1:1073\n229#1:1076\n218#1:1080\n228#1:1087\n229#1:1090\n*E\n"})
@edf
public final class p7f<T> implements qff, List<T>, RandomAccess, gc8 {
    public static final int b = 0;

    @dza
    public sff a;

    @p9f({"SMAP\nSnapshotStateList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateList.kt\nandroidx/compose/runtime/snapshots/SnapshotStateList$StateListStateRecord\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,496:1\n89#2:497\n*S KotlinDebug\n*F\n+ 1 SnapshotStateList.kt\nandroidx/compose/runtime/snapshots/SnapshotStateList$StateListStateRecord\n*L\n85#1:497\n*E\n"})
    @ddf(parameters = 0)
    public static final class a<T> extends sff {
        public static final int g = 8;

        @dza
        public qac<? extends T> d;
        public int e;
        public int f;

        public a(@dza qac<? extends T> qacVar) {
            this.d = qacVar;
        }

        @Override // defpackage.sff
        public void assign(@dza sff sffVar) {
            synchronized (q7f.a) {
                t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>");
                this.d = ((a) sffVar).d;
                this.e = ((a) sffVar).e;
                this.f = ((a) sffVar).f;
                u1h u1hVar = u1h.a;
            }
        }

        @Override // defpackage.sff
        @dza
        public sff create() {
            return new a(this.d);
        }

        @dza
        public final qac<T> getList$runtime_release() {
            return this.d;
        }

        public final int getModification$runtime_release() {
            return this.e;
        }

        public final int getStructuralChange$runtime_release() {
            return this.f;
        }

        public final void setList$runtime_release(@dza qac<? extends T> qacVar) {
            this.d = qacVar;
        }

        public final void setModification$runtime_release(int i) {
            this.e = i;
        }

        public final void setStructuralChange$runtime_release(int i) {
            this.f = i;
        }
    }

    public static final class b extends ah8 implements gm6<List<T>, Boolean> {
        public final /* synthetic */ int a;
        public final /* synthetic */ Collection<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(int i, Collection<? extends T> collection) {
            super(1);
            this.a = i;
            this.b = collection;
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza List<T> list) {
            return Boolean.valueOf(list.addAll(this.a, this.b));
        }
    }

    public static final class c extends ah8 implements gm6<List<T>, Boolean> {
        public final /* synthetic */ Collection<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Collection<? extends T> collection) {
            super(1);
            this.a = collection;
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza List<T> list) {
            return Boolean.valueOf(list.retainAll(this.a));
        }
    }

    public p7f() {
        qac qacVarPersistentListOf = z75.persistentListOf();
        a aVar = new a(qacVarPersistentListOf);
        if (j6f.e.isInSnapshot()) {
            a aVar2 = new a(qacVarPersistentListOf);
            aVar2.setSnapshotId$runtime_release(1);
            aVar.setNext$runtime_release(aVar2);
        }
        this.a = aVar;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0095 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ boolean a(defpackage.p7f r7, boolean r8, defpackage.gm6 r9, int r10, java.lang.Object r11) {
        /*
            r11 = 1
            r10 = r10 & r11
            if (r10 == 0) goto L5
            r8 = r11
        L5:
            java.lang.Object r10 = defpackage.q7f.access$getSync$p()
            monitor-enter(r10)
            sff r0 = r7.getFirstStateRecord()     // Catch: java.lang.Throwable -> La7
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.t08.checkNotNull(r0, r1)     // Catch: java.lang.Throwable -> La7
            p7f$a r0 = (p7f.a) r0     // Catch: java.lang.Throwable -> La7
            sff r0 = defpackage.x6f.current(r0)     // Catch: java.lang.Throwable -> La7
            p7f$a r0 = (p7f.a) r0     // Catch: java.lang.Throwable -> La7
            int r1 = r0.getModification$runtime_release()     // Catch: java.lang.Throwable -> La7
            qac r0 = r0.getList$runtime_release()     // Catch: java.lang.Throwable -> La7
            u1h r2 = defpackage.u1h.a     // Catch: java.lang.Throwable -> La7
            defpackage.wp7.finallyStart(r11)
            monitor-exit(r10)
            defpackage.wp7.finallyEnd(r11)
            defpackage.t08.checkNotNull(r0)
            java.lang.Object r10 = r9.invoke(r0)
            qac r10 = (defpackage.qac) r10
            boolean r0 = defpackage.t08.areEqual(r10, r0)
            r2 = 0
            if (r0 == 0) goto L3e
            r11 = r2
            goto L94
        L3e:
            sff r0 = r7.getFirstStateRecord()
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.t08.checkNotNull(r0, r3)
            p7f$a r0 = (p7f.a) r0
            defpackage.x6f.getSnapshotInitializer()
            java.lang.Object r3 = defpackage.x6f.getLock()
            monitor-enter(r3)
            j6f$a r4 = defpackage.j6f.e     // Catch: java.lang.Throwable -> L95
            j6f r4 = r4.getCurrent()     // Catch: java.lang.Throwable -> L95
            sff r0 = defpackage.x6f.writableRecord(r0, r7, r4)     // Catch: java.lang.Throwable -> L95
            p7f$a r0 = (p7f.a) r0     // Catch: java.lang.Throwable -> L95
            java.lang.Object r5 = defpackage.q7f.access$getSync$p()     // Catch: java.lang.Throwable -> L95
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L95
            int r6 = r0.getModification$runtime_release()     // Catch: java.lang.Throwable -> L76
            if (r6 != r1) goto L81
            r0.setList$runtime_release(r10)     // Catch: java.lang.Throwable -> L76
            if (r8 == 0) goto L78
            int r10 = r0.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L76
            int r10 = r10 + r11
            r0.setStructuralChange$runtime_release(r10)     // Catch: java.lang.Throwable -> L76
            goto L78
        L76:
            r7 = move-exception
            goto L97
        L78:
            int r10 = r0.getModification$runtime_release()     // Catch: java.lang.Throwable -> L76
            int r10 = r10 + r11
            r0.setModification$runtime_release(r10)     // Catch: java.lang.Throwable -> L76
            r2 = r11
        L81:
            defpackage.wp7.finallyStart(r11)     // Catch: java.lang.Throwable -> L95
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            defpackage.wp7.finallyEnd(r11)     // Catch: java.lang.Throwable -> L95
            defpackage.wp7.finallyStart(r11)
            monitor-exit(r3)
            defpackage.wp7.finallyEnd(r11)
            defpackage.x6f.notifyWrite(r4, r7)
            if (r2 == 0) goto L5
        L94:
            return r11
        L95:
            r7 = move-exception
            goto L9f
        L97:
            defpackage.wp7.finallyStart(r11)     // Catch: java.lang.Throwable -> L95
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            defpackage.wp7.finallyEnd(r11)     // Catch: java.lang.Throwable -> L95
            throw r7     // Catch: java.lang.Throwable -> L95
        L9f:
            defpackage.wp7.finallyStart(r11)
            monitor-exit(r3)
            defpackage.wp7.finallyEnd(r11)
            throw r7
        La7:
            r7 = move-exception
            defpackage.wp7.finallyStart(r11)
            monitor-exit(r10)
            defpackage.wp7.finallyEnd(r11)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p7f.a(p7f, boolean, gm6, int, java.lang.Object):boolean");
    }

    public static /* synthetic */ void b(p7f p7fVar, boolean z, gm6 gm6Var, int i, Object obj) {
        int modification$runtime_release;
        qac<T> list$runtime_release;
        j6f current;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        }
        do {
            synchronized (q7f.a) {
                try {
                    sff firstStateRecord = p7fVar.getFirstStateRecord();
                    t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    a aVar = (a) x6f.current((a) firstStateRecord);
                    modification$runtime_release = aVar.getModification$runtime_release();
                    list$runtime_release = aVar.getList$runtime_release();
                    u1h u1hVar = u1h.a;
                    wp7.finallyStart(1);
                } catch (Throwable th) {
                    wp7.finallyStart(1);
                    wp7.finallyEnd(1);
                    throw th;
                }
            }
            wp7.finallyEnd(1);
            t08.checkNotNull(list$runtime_release);
            qac<? extends T> qacVar = (qac) gm6Var.invoke(list$runtime_release);
            if (t08.areEqual(qacVar, list$runtime_release)) {
                return;
            }
            sff firstStateRecord2 = p7fVar.getFirstStateRecord();
            t08.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            a aVar2 = (a) firstStateRecord2;
            x6f.getSnapshotInitializer();
            synchronized (x6f.getLock()) {
                try {
                    current = j6f.e.getCurrent();
                    a aVar3 = (a) x6f.writableRecord(aVar2, p7fVar, current);
                    synchronized (q7f.a) {
                        try {
                            if (aVar3.getModification$runtime_release() == modification$runtime_release) {
                                aVar3.setList$runtime_release(qacVar);
                                if (z) {
                                    aVar3.setStructuralChange$runtime_release(aVar3.getStructuralChange$runtime_release() + 1);
                                }
                                aVar3.setModification$runtime_release(aVar3.getModification$runtime_release() + 1);
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            wp7.finallyStart(1);
                        } catch (Throwable th2) {
                            wp7.finallyStart(1);
                            wp7.finallyEnd(1);
                            throw th2;
                        }
                    }
                    wp7.finallyEnd(1);
                    wp7.finallyStart(1);
                } catch (Throwable th3) {
                    wp7.finallyStart(1);
                    wp7.finallyEnd(1);
                    throw th3;
                }
            }
            wp7.finallyEnd(1);
            x6f.notifyWrite(current, p7fVar);
        } while (!z2);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0091 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean conditionalUpdate(boolean r10, defpackage.gm6<? super defpackage.qac<? extends T>, ? extends defpackage.qac<? extends T>> r11) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = defpackage.q7f.access$getSync$p()
            monitor-enter(r0)
            r1 = 1
            sff r2 = r9.getFirstStateRecord()     // Catch: java.lang.Throwable -> La3
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.t08.checkNotNull(r2, r3)     // Catch: java.lang.Throwable -> La3
            p7f$a r2 = (p7f.a) r2     // Catch: java.lang.Throwable -> La3
            sff r2 = defpackage.x6f.current(r2)     // Catch: java.lang.Throwable -> La3
            p7f$a r2 = (p7f.a) r2     // Catch: java.lang.Throwable -> La3
            int r3 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> La3
            qac r2 = r2.getList$runtime_release()     // Catch: java.lang.Throwable -> La3
            u1h r4 = defpackage.u1h.a     // Catch: java.lang.Throwable -> La3
            defpackage.wp7.finallyStart(r1)
            monitor-exit(r0)
            defpackage.wp7.finallyEnd(r1)
            defpackage.t08.checkNotNull(r2)
            java.lang.Object r0 = r11.invoke(r2)
            qac r0 = (defpackage.qac) r0
            boolean r2 = defpackage.t08.areEqual(r0, r2)
            r4 = 0
            if (r2 == 0) goto L3a
            r1 = r4
            goto L90
        L3a:
            sff r2 = r9.getFirstStateRecord()
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.t08.checkNotNull(r2, r5)
            p7f$a r2 = (p7f.a) r2
            defpackage.x6f.getSnapshotInitializer()
            java.lang.Object r5 = defpackage.x6f.getLock()
            monitor-enter(r5)
            j6f$a r6 = defpackage.j6f.e     // Catch: java.lang.Throwable -> L91
            j6f r6 = r6.getCurrent()     // Catch: java.lang.Throwable -> L91
            sff r2 = defpackage.x6f.writableRecord(r2, r9, r6)     // Catch: java.lang.Throwable -> L91
            p7f$a r2 = (p7f.a) r2     // Catch: java.lang.Throwable -> L91
            java.lang.Object r7 = defpackage.q7f.access$getSync$p()     // Catch: java.lang.Throwable -> L91
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L91
            int r8 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L72
            if (r8 != r3) goto L7d
            r2.setList$runtime_release(r0)     // Catch: java.lang.Throwable -> L72
            if (r10 == 0) goto L74
            int r0 = r2.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L72
            int r0 = r0 + r1
            r2.setStructuralChange$runtime_release(r0)     // Catch: java.lang.Throwable -> L72
            goto L74
        L72:
            r10 = move-exception
            goto L93
        L74:
            int r0 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L72
            int r0 = r0 + r1
            r2.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L72
            r4 = r1
        L7d:
            defpackage.wp7.finallyStart(r1)     // Catch: java.lang.Throwable -> L91
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L91
            defpackage.wp7.finallyEnd(r1)     // Catch: java.lang.Throwable -> L91
            defpackage.wp7.finallyStart(r1)
            monitor-exit(r5)
            defpackage.wp7.finallyEnd(r1)
            defpackage.x6f.notifyWrite(r6, r9)
            if (r4 == 0) goto L0
        L90:
            return r1
        L91:
            r10 = move-exception
            goto L9b
        L93:
            defpackage.wp7.finallyStart(r1)     // Catch: java.lang.Throwable -> L91
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L91
            defpackage.wp7.finallyEnd(r1)     // Catch: java.lang.Throwable -> L91
            throw r10     // Catch: java.lang.Throwable -> L91
        L9b:
            defpackage.wp7.finallyStart(r1)
            monitor-exit(r5)
            defpackage.wp7.finallyEnd(r1)
            throw r10
        La3:
            r10 = move-exception
            defpackage.wp7.finallyStart(r1)
            monitor-exit(r0)
            defpackage.wp7.finallyEnd(r1)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p7f.conditionalUpdate(boolean, gm6):boolean");
    }

    public static /* synthetic */ void getDebuggerDisplayValue$annotations() {
    }

    public static /* synthetic */ void getReadable$runtime_release$annotations() {
    }

    private final <R> R mutate(gm6<? super List<T>, ? extends R> gm6Var) {
        int modification$runtime_release;
        qac<T> list$runtime_release;
        R rInvoke;
        j6f current;
        boolean z;
        do {
            synchronized (q7f.a) {
                try {
                    sff firstStateRecord = getFirstStateRecord();
                    t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    a aVar = (a) x6f.current((a) firstStateRecord);
                    modification$runtime_release = aVar.getModification$runtime_release();
                    list$runtime_release = aVar.getList$runtime_release();
                    u1h u1hVar = u1h.a;
                    wp7.finallyStart(1);
                } catch (Throwable th) {
                    wp7.finallyStart(1);
                    wp7.finallyEnd(1);
                    throw th;
                }
            }
            wp7.finallyEnd(1);
            t08.checkNotNull(list$runtime_release);
            qac.a<T> aVarBuilder = list$runtime_release.builder();
            rInvoke = gm6Var.invoke(aVarBuilder);
            qac<T> qacVarBuild = aVarBuilder.build();
            if (t08.areEqual(qacVarBuild, list$runtime_release)) {
                break;
            }
            sff firstStateRecord2 = getFirstStateRecord();
            t08.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            a aVar2 = (a) firstStateRecord2;
            x6f.getSnapshotInitializer();
            synchronized (x6f.getLock()) {
                try {
                    current = j6f.e.getCurrent();
                    a aVar3 = (a) x6f.writableRecord(aVar2, this, current);
                    synchronized (q7f.a) {
                        try {
                            if (aVar3.getModification$runtime_release() == modification$runtime_release) {
                                aVar3.setList$runtime_release(qacVarBuild);
                                aVar3.setModification$runtime_release(aVar3.getModification$runtime_release() + 1);
                                aVar3.setStructuralChange$runtime_release(aVar3.getStructuralChange$runtime_release() + 1);
                                z = true;
                            } else {
                                z = false;
                            }
                            wp7.finallyStart(1);
                        } catch (Throwable th2) {
                            wp7.finallyStart(1);
                            wp7.finallyEnd(1);
                            throw th2;
                        }
                    }
                    wp7.finallyEnd(1);
                    wp7.finallyStart(1);
                } catch (Throwable th3) {
                    wp7.finallyStart(1);
                    wp7.finallyEnd(1);
                    throw th3;
                }
            }
            wp7.finallyEnd(1);
            x6f.notifyWrite(current, this);
        } while (!z);
        return rInvoke;
    }

    private final boolean mutateBoolean(gm6<? super List<T>, Boolean> gm6Var) {
        int modification$runtime_release;
        qac<T> list$runtime_release;
        Boolean boolInvoke;
        j6f current;
        boolean z;
        do {
            synchronized (q7f.a) {
                sff firstStateRecord = getFirstStateRecord();
                t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                a aVar = (a) x6f.current((a) firstStateRecord);
                modification$runtime_release = aVar.getModification$runtime_release();
                list$runtime_release = aVar.getList$runtime_release();
                u1h u1hVar = u1h.a;
            }
            t08.checkNotNull(list$runtime_release);
            qac.a<T> aVarBuilder = list$runtime_release.builder();
            boolInvoke = gm6Var.invoke(aVarBuilder);
            qac<T> qacVarBuild = aVarBuilder.build();
            if (t08.areEqual(qacVarBuild, list$runtime_release)) {
                break;
            }
            sff firstStateRecord2 = getFirstStateRecord();
            t08.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            a aVar2 = (a) firstStateRecord2;
            x6f.getSnapshotInitializer();
            synchronized (x6f.getLock()) {
                current = j6f.e.getCurrent();
                a aVar3 = (a) x6f.writableRecord(aVar2, this, current);
                synchronized (q7f.a) {
                    if (aVar3.getModification$runtime_release() == modification$runtime_release) {
                        aVar3.setList$runtime_release(qacVarBuild);
                        z = true;
                        aVar3.setModification$runtime_release(aVar3.getModification$runtime_release() + 1);
                        aVar3.setStructuralChange$runtime_release(aVar3.getStructuralChange$runtime_release() + 1);
                    } else {
                        z = false;
                    }
                }
            }
            x6f.notifyWrite(current, this);
        } while (!z);
        return boolInvoke.booleanValue();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0091 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void update(boolean r9, defpackage.gm6<? super defpackage.qac<? extends T>, ? extends defpackage.qac<? extends T>> r10) {
        /*
            r8 = this;
        L0:
            java.lang.Object r0 = defpackage.q7f.access$getSync$p()
            monitor-enter(r0)
            r1 = 1
            sff r2 = r8.getFirstStateRecord()     // Catch: java.lang.Throwable -> La3
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.t08.checkNotNull(r2, r3)     // Catch: java.lang.Throwable -> La3
            p7f$a r2 = (p7f.a) r2     // Catch: java.lang.Throwable -> La3
            sff r2 = defpackage.x6f.current(r2)     // Catch: java.lang.Throwable -> La3
            p7f$a r2 = (p7f.a) r2     // Catch: java.lang.Throwable -> La3
            int r3 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> La3
            qac r2 = r2.getList$runtime_release()     // Catch: java.lang.Throwable -> La3
            u1h r4 = defpackage.u1h.a     // Catch: java.lang.Throwable -> La3
            defpackage.wp7.finallyStart(r1)
            monitor-exit(r0)
            defpackage.wp7.finallyEnd(r1)
            defpackage.t08.checkNotNull(r2)
            java.lang.Object r0 = r10.invoke(r2)
            qac r0 = (defpackage.qac) r0
            boolean r2 = defpackage.t08.areEqual(r0, r2)
            if (r2 == 0) goto L38
            goto L90
        L38:
            sff r2 = r8.getFirstStateRecord()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.t08.checkNotNull(r2, r4)
            p7f$a r2 = (p7f.a) r2
            defpackage.x6f.getSnapshotInitializer()
            java.lang.Object r4 = defpackage.x6f.getLock()
            monitor-enter(r4)
            j6f$a r5 = defpackage.j6f.e     // Catch: java.lang.Throwable -> L91
            j6f r5 = r5.getCurrent()     // Catch: java.lang.Throwable -> L91
            sff r2 = defpackage.x6f.writableRecord(r2, r8, r5)     // Catch: java.lang.Throwable -> L91
            p7f$a r2 = (p7f.a) r2     // Catch: java.lang.Throwable -> L91
            java.lang.Object r6 = defpackage.q7f.access$getSync$p()     // Catch: java.lang.Throwable -> L91
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L91
            int r7 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L70
            if (r7 != r3) goto L7c
            r2.setList$runtime_release(r0)     // Catch: java.lang.Throwable -> L70
            if (r9 == 0) goto L72
            int r0 = r2.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L70
            int r0 = r0 + r1
            r2.setStructuralChange$runtime_release(r0)     // Catch: java.lang.Throwable -> L70
            goto L72
        L70:
            r9 = move-exception
            goto L93
        L72:
            int r0 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L70
            int r0 = r0 + r1
            r2.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L70
            r0 = r1
            goto L7d
        L7c:
            r0 = 0
        L7d:
            defpackage.wp7.finallyStart(r1)     // Catch: java.lang.Throwable -> L91
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L91
            defpackage.wp7.finallyEnd(r1)     // Catch: java.lang.Throwable -> L91
            defpackage.wp7.finallyStart(r1)
            monitor-exit(r4)
            defpackage.wp7.finallyEnd(r1)
            defpackage.x6f.notifyWrite(r5, r8)
            if (r0 == 0) goto L0
        L90:
            return
        L91:
            r9 = move-exception
            goto L9b
        L93:
            defpackage.wp7.finallyStart(r1)     // Catch: java.lang.Throwable -> L91
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L91
            defpackage.wp7.finallyEnd(r1)     // Catch: java.lang.Throwable -> L91
            throw r9     // Catch: java.lang.Throwable -> L91
        L9b:
            defpackage.wp7.finallyStart(r1)
            monitor-exit(r4)
            defpackage.wp7.finallyEnd(r1)
            throw r9
        La3:
            r9 = move-exception
            defpackage.wp7.finallyStart(r1)
            monitor-exit(r0)
            defpackage.wp7.finallyEnd(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p7f.update(boolean, gm6):void");
    }

    private final <R> R withCurrent(gm6<? super a<T>, ? extends R> gm6Var) {
        sff firstStateRecord = getFirstStateRecord();
        t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return gm6Var.invoke(x6f.current((a) firstStateRecord));
    }

    private final <R> R writable(gm6<? super a<T>, ? extends R> gm6Var) {
        j6f current;
        R rInvoke;
        sff firstStateRecord = getFirstStateRecord();
        t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        a aVar = (a) firstStateRecord;
        x6f.getSnapshotInitializer();
        synchronized (x6f.getLock()) {
            try {
                current = j6f.e.getCurrent();
                rInvoke = gm6Var.invoke(x6f.writableRecord(aVar, this, current));
                wp7.finallyStart(1);
            } catch (Throwable th) {
                wp7.finallyStart(1);
                wp7.finallyEnd(1);
                throw th;
            }
        }
        wp7.finallyEnd(1);
        x6f.notifyWrite(current, this);
        return rInvoke;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x007b */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean add(T r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = defpackage.q7f.access$getSync$p()
            monitor-enter(r0)
            sff r1 = r9.getFirstStateRecord()     // Catch: java.lang.Throwable -> L81
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.t08.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L81
            p7f$a r1 = (p7f.a) r1     // Catch: java.lang.Throwable -> L81
            sff r1 = defpackage.x6f.current(r1)     // Catch: java.lang.Throwable -> L81
            p7f$a r1 = (p7f.a) r1     // Catch: java.lang.Throwable -> L81
            int r2 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L81
            qac r1 = r1.getList$runtime_release()     // Catch: java.lang.Throwable -> L81
            u1h r3 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L81
            monitor-exit(r0)
            defpackage.t08.checkNotNull(r1)
            qac r0 = r1.add(r10)
            boolean r1 = defpackage.t08.areEqual(r0, r1)
            r3 = 0
            if (r1 == 0) goto L30
            goto L7a
        L30:
            sff r1 = r9.getFirstStateRecord()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.t08.checkNotNull(r1, r4)
            p7f$a r1 = (p7f.a) r1
            defpackage.x6f.getSnapshotInitializer()
            java.lang.Object r4 = defpackage.x6f.getLock()
            monitor-enter(r4)
            j6f$a r5 = defpackage.j6f.e     // Catch: java.lang.Throwable -> L7b
            j6f r5 = r5.getCurrent()     // Catch: java.lang.Throwable -> L7b
            sff r1 = defpackage.x6f.writableRecord(r1, r9, r5)     // Catch: java.lang.Throwable -> L7b
            p7f$a r1 = (p7f.a) r1     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r6 = defpackage.q7f.access$getSync$p()     // Catch: java.lang.Throwable -> L7b
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L7b
            int r7 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L70
            r8 = 1
            if (r7 != r2) goto L72
            r1.setList$runtime_release(r0)     // Catch: java.lang.Throwable -> L70
            int r0 = r1.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L70
            int r0 = r0 + r8
            r1.setStructuralChange$runtime_release(r0)     // Catch: java.lang.Throwable -> L70
            int r0 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L70
            int r0 = r0 + r8
            r1.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L70
            r3 = r8
            goto L72
        L70:
            r10 = move-exception
            goto L7d
        L72:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r4)
            defpackage.x6f.notifyWrite(r5, r9)
            if (r3 == 0) goto L0
            r3 = r8
        L7a:
            return r3
        L7b:
            r10 = move-exception
            goto L7f
        L7d:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7b
            throw r10     // Catch: java.lang.Throwable -> L7b
        L7f:
            monitor-exit(r4)
            throw r10
        L81:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p7f.add(java.lang.Object):boolean");
    }

    @Override // java.util.List
    public boolean addAll(int i, @dza Collection<? extends T> collection) {
        return mutateBoolean(new b(i, collection));
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        j6f current;
        sff firstStateRecord = getFirstStateRecord();
        t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        a aVar = (a) firstStateRecord;
        x6f.getSnapshotInitializer();
        synchronized (x6f.getLock()) {
            current = j6f.e.getCurrent();
            a aVar2 = (a) x6f.writableRecord(aVar, this, current);
            synchronized (q7f.a) {
                aVar2.setList$runtime_release(z75.persistentListOf());
                aVar2.setModification$runtime_release(aVar2.getModification$runtime_release() + 1);
                aVar2.setStructuralChange$runtime_release(aVar2.getStructuralChange$runtime_release() + 1);
            }
        }
        x6f.notifyWrite(current, this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return getReadable$runtime_release().getList$runtime_release().contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(@dza Collection<? extends Object> collection) {
        return getReadable$runtime_release().getList$runtime_release().containsAll(collection);
    }

    @Override // java.util.List
    public T get(int i) {
        return getReadable$runtime_release().getList$runtime_release().get(i);
    }

    @fb8(name = "getDebuggerDisplayValue")
    @dza
    public final List<T> getDebuggerDisplayValue() {
        sff firstStateRecord = getFirstStateRecord();
        t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((a) x6f.current((a) firstStateRecord)).getList$runtime_release();
    }

    @Override // defpackage.qff
    @dza
    public sff getFirstStateRecord() {
        return this.a;
    }

    @dza
    public final a<T> getReadable$runtime_release() {
        sff firstStateRecord = getFirstStateRecord();
        t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (a) x6f.readable((a) firstStateRecord, this);
    }

    public int getSize() {
        return getReadable$runtime_release().getList$runtime_release().size();
    }

    public final int getStructure$runtime_release() {
        sff firstStateRecord = getFirstStateRecord();
        t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((a) x6f.current((a) firstStateRecord)).getStructuralChange$runtime_release();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return getReadable$runtime_release().getList$runtime_release().indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return getReadable$runtime_release().getList$runtime_release().isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @dza
    public Iterator<T> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return getReadable$runtime_release().getList$runtime_release().lastIndexOf(obj);
    }

    @Override // java.util.List
    @dza
    public ListIterator<T> listIterator() {
        return new kff(this, 0);
    }

    @Override // defpackage.qff
    public void prependStateRecord(@dza sff sffVar) {
        sffVar.setNext$runtime_release(getFirstStateRecord());
        t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        this.a = (a) sffVar;
    }

    @Override // java.util.List
    public final /* bridge */ T remove(int i) {
        return removeAt(i);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x007b */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean removeAll(@defpackage.dza java.util.Collection<? extends java.lang.Object> r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = defpackage.q7f.access$getSync$p()
            monitor-enter(r0)
            sff r1 = r9.getFirstStateRecord()     // Catch: java.lang.Throwable -> L81
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.t08.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L81
            p7f$a r1 = (p7f.a) r1     // Catch: java.lang.Throwable -> L81
            sff r1 = defpackage.x6f.current(r1)     // Catch: java.lang.Throwable -> L81
            p7f$a r1 = (p7f.a) r1     // Catch: java.lang.Throwable -> L81
            int r2 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L81
            qac r1 = r1.getList$runtime_release()     // Catch: java.lang.Throwable -> L81
            u1h r3 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L81
            monitor-exit(r0)
            defpackage.t08.checkNotNull(r1)
            qac r0 = r1.removeAll(r10)
            boolean r1 = defpackage.t08.areEqual(r0, r1)
            r3 = 0
            if (r1 == 0) goto L30
            goto L7a
        L30:
            sff r1 = r9.getFirstStateRecord()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.t08.checkNotNull(r1, r4)
            p7f$a r1 = (p7f.a) r1
            defpackage.x6f.getSnapshotInitializer()
            java.lang.Object r4 = defpackage.x6f.getLock()
            monitor-enter(r4)
            j6f$a r5 = defpackage.j6f.e     // Catch: java.lang.Throwable -> L7b
            j6f r5 = r5.getCurrent()     // Catch: java.lang.Throwable -> L7b
            sff r1 = defpackage.x6f.writableRecord(r1, r9, r5)     // Catch: java.lang.Throwable -> L7b
            p7f$a r1 = (p7f.a) r1     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r6 = defpackage.q7f.access$getSync$p()     // Catch: java.lang.Throwable -> L7b
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L7b
            int r7 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L70
            r8 = 1
            if (r7 != r2) goto L72
            r1.setList$runtime_release(r0)     // Catch: java.lang.Throwable -> L70
            int r0 = r1.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L70
            int r0 = r0 + r8
            r1.setStructuralChange$runtime_release(r0)     // Catch: java.lang.Throwable -> L70
            int r0 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L70
            int r0 = r0 + r8
            r1.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L70
            r3 = r8
            goto L72
        L70:
            r10 = move-exception
            goto L7d
        L72:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r4)
            defpackage.x6f.notifyWrite(r5, r9)
            if (r3 == 0) goto L0
            r3 = r8
        L7a:
            return r3
        L7b:
            r10 = move-exception
            goto L7f
        L7d:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7b
            throw r10     // Catch: java.lang.Throwable -> L7b
        L7f:
            monitor-exit(r4)
            throw r10
        L81:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p7f.removeAll(java.util.Collection):boolean");
    }

    public T removeAt(int i) {
        int modification$runtime_release;
        qac<T> list$runtime_release;
        j6f current;
        boolean z;
        T t = get(i);
        do {
            synchronized (q7f.a) {
                sff firstStateRecord = getFirstStateRecord();
                t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                a aVar = (a) x6f.current((a) firstStateRecord);
                modification$runtime_release = aVar.getModification$runtime_release();
                list$runtime_release = aVar.getList$runtime_release();
                u1h u1hVar = u1h.a;
            }
            t08.checkNotNull(list$runtime_release);
            qac<T> qacVarRemoveAt = list$runtime_release.removeAt(i);
            if (t08.areEqual(qacVarRemoveAt, list$runtime_release)) {
                break;
            }
            sff firstStateRecord2 = getFirstStateRecord();
            t08.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            a aVar2 = (a) firstStateRecord2;
            x6f.getSnapshotInitializer();
            synchronized (x6f.getLock()) {
                current = j6f.e.getCurrent();
                a aVar3 = (a) x6f.writableRecord(aVar2, this, current);
                synchronized (q7f.a) {
                    if (aVar3.getModification$runtime_release() == modification$runtime_release) {
                        aVar3.setList$runtime_release(qacVarRemoveAt);
                        z = true;
                        aVar3.setStructuralChange$runtime_release(aVar3.getStructuralChange$runtime_release() + 1);
                        aVar3.setModification$runtime_release(aVar3.getModification$runtime_release() + 1);
                    } else {
                        z = false;
                    }
                }
            }
            x6f.notifyWrite(current, this);
        } while (!z);
        return t;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0083 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void removeRange(int r8, int r9) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = defpackage.q7f.access$getSync$p()
            monitor-enter(r0)
            sff r1 = r7.getFirstStateRecord()     // Catch: java.lang.Throwable -> L8a
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.t08.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L8a
            p7f$a r1 = (p7f.a) r1     // Catch: java.lang.Throwable -> L8a
            sff r1 = defpackage.x6f.current(r1)     // Catch: java.lang.Throwable -> L8a
            p7f$a r1 = (p7f.a) r1     // Catch: java.lang.Throwable -> L8a
            int r2 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L8a
            qac r1 = r1.getList$runtime_release()     // Catch: java.lang.Throwable -> L8a
            u1h r3 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L8a
            monitor-exit(r0)
            defpackage.t08.checkNotNull(r1)
            qac$a r0 = r1.builder()
            java.util.List r3 = r0.subList(r8, r9)
            r3.clear()
            qac r0 = r0.build()
            boolean r1 = defpackage.t08.areEqual(r0, r1)
            if (r1 != 0) goto L89
            sff r1 = r7.getFirstStateRecord()
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.t08.checkNotNull(r1, r3)
            p7f$a r1 = (p7f.a) r1
            defpackage.x6f.getSnapshotInitializer()
            java.lang.Object r3 = defpackage.x6f.getLock()
            monitor-enter(r3)
            j6f$a r4 = defpackage.j6f.e     // Catch: java.lang.Throwable -> L83
            j6f r4 = r4.getCurrent()     // Catch: java.lang.Throwable -> L83
            sff r1 = defpackage.x6f.writableRecord(r1, r7, r4)     // Catch: java.lang.Throwable -> L83
            p7f$a r1 = (p7f.a) r1     // Catch: java.lang.Throwable -> L83
            java.lang.Object r5 = defpackage.q7f.access$getSync$p()     // Catch: java.lang.Throwable -> L83
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L83
            int r6 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L78
            if (r6 != r2) goto L7a
            r1.setList$runtime_release(r0)     // Catch: java.lang.Throwable -> L78
            int r0 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L78
            r2 = 1
            int r0 = r0 + r2
            r1.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L78
            int r0 = r1.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L78
            int r0 = r0 + r2
            r1.setStructuralChange$runtime_release(r0)     // Catch: java.lang.Throwable -> L78
            goto L7b
        L78:
            r8 = move-exception
            goto L85
        L7a:
            r2 = 0
        L7b:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L83
            monitor-exit(r3)
            defpackage.x6f.notifyWrite(r4, r7)
            if (r2 == 0) goto L0
            goto L89
        L83:
            r8 = move-exception
            goto L87
        L85:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L83
            throw r8     // Catch: java.lang.Throwable -> L83
        L87:
            monitor-exit(r3)
            throw r8
        L89:
            return
        L8a:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p7f.removeRange(int, int):void");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(@dza Collection<? extends Object> collection) {
        return mutateBoolean(new c(collection));
    }

    public final int retainAllInRange$runtime_release(@dza Collection<? extends T> collection, int i, int i2) {
        int modification$runtime_release;
        qac<T> list$runtime_release;
        j6f current;
        boolean z;
        int size = size();
        do {
            synchronized (q7f.a) {
                sff firstStateRecord = getFirstStateRecord();
                t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                a aVar = (a) x6f.current((a) firstStateRecord);
                modification$runtime_release = aVar.getModification$runtime_release();
                list$runtime_release = aVar.getList$runtime_release();
                u1h u1hVar = u1h.a;
            }
            t08.checkNotNull(list$runtime_release);
            qac.a<T> aVarBuilder = list$runtime_release.builder();
            aVarBuilder.subList(i, i2).retainAll(collection);
            qac<T> qacVarBuild = aVarBuilder.build();
            if (t08.areEqual(qacVarBuild, list$runtime_release)) {
                break;
            }
            sff firstStateRecord2 = getFirstStateRecord();
            t08.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            a aVar2 = (a) firstStateRecord2;
            x6f.getSnapshotInitializer();
            synchronized (x6f.getLock()) {
                current = j6f.e.getCurrent();
                a aVar3 = (a) x6f.writableRecord(aVar2, this, current);
                synchronized (q7f.a) {
                    if (aVar3.getModification$runtime_release() == modification$runtime_release) {
                        aVar3.setList$runtime_release(qacVarBuild);
                        z = true;
                        aVar3.setModification$runtime_release(aVar3.getModification$runtime_release() + 1);
                        aVar3.setStructuralChange$runtime_release(aVar3.getStructuralChange$runtime_release() + 1);
                    } else {
                        z = false;
                    }
                }
            }
            x6f.notifyWrite(current, this);
        } while (!z);
        return size - size();
    }

    @Override // java.util.List
    public T set(int i, T t) {
        int modification$runtime_release;
        qac<T> list$runtime_release;
        j6f current;
        boolean z;
        T t2 = get(i);
        do {
            synchronized (q7f.a) {
                sff firstStateRecord = getFirstStateRecord();
                t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                a aVar = (a) x6f.current((a) firstStateRecord);
                modification$runtime_release = aVar.getModification$runtime_release();
                list$runtime_release = aVar.getList$runtime_release();
                u1h u1hVar = u1h.a;
            }
            t08.checkNotNull(list$runtime_release);
            qac<T> qacVar = list$runtime_release.set(i, t);
            if (t08.areEqual(qacVar, list$runtime_release)) {
                break;
            }
            sff firstStateRecord2 = getFirstStateRecord();
            t08.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            a aVar2 = (a) firstStateRecord2;
            x6f.getSnapshotInitializer();
            synchronized (x6f.getLock()) {
                current = j6f.e.getCurrent();
                a aVar3 = (a) x6f.writableRecord(aVar2, this, current);
                synchronized (q7f.a) {
                    if (aVar3.getModification$runtime_release() == modification$runtime_release) {
                        aVar3.setList$runtime_release(qacVar);
                        z = true;
                        aVar3.setModification$runtime_release(aVar3.getModification$runtime_release() + 1);
                    } else {
                        z = false;
                    }
                }
            }
            x6f.notifyWrite(current, this);
        } while (!z);
        return t2;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.List
    @dza
    public List<T> subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= size())) {
            gqc.throwIllegalArgumentException("fromIndex or toIndex are out of bounds");
        }
        return new vnf(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return n82.toArray(this);
    }

    @dza
    public final List<T> toList() {
        return getReadable$runtime_release().getList$runtime_release();
    }

    @dza
    public String toString() {
        sff firstStateRecord = getFirstStateRecord();
        t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((a) x6f.current((a) firstStateRecord)).getList$runtime_release() + ")@" + hashCode();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x007b */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean addAll(@defpackage.dza java.util.Collection<? extends T> r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = defpackage.q7f.access$getSync$p()
            monitor-enter(r0)
            sff r1 = r9.getFirstStateRecord()     // Catch: java.lang.Throwable -> L81
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.t08.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L81
            p7f$a r1 = (p7f.a) r1     // Catch: java.lang.Throwable -> L81
            sff r1 = defpackage.x6f.current(r1)     // Catch: java.lang.Throwable -> L81
            p7f$a r1 = (p7f.a) r1     // Catch: java.lang.Throwable -> L81
            int r2 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L81
            qac r1 = r1.getList$runtime_release()     // Catch: java.lang.Throwable -> L81
            u1h r3 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L81
            monitor-exit(r0)
            defpackage.t08.checkNotNull(r1)
            qac r0 = r1.addAll(r10)
            boolean r1 = defpackage.t08.areEqual(r0, r1)
            r3 = 0
            if (r1 == 0) goto L30
            goto L7a
        L30:
            sff r1 = r9.getFirstStateRecord()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.t08.checkNotNull(r1, r4)
            p7f$a r1 = (p7f.a) r1
            defpackage.x6f.getSnapshotInitializer()
            java.lang.Object r4 = defpackage.x6f.getLock()
            monitor-enter(r4)
            j6f$a r5 = defpackage.j6f.e     // Catch: java.lang.Throwable -> L7b
            j6f r5 = r5.getCurrent()     // Catch: java.lang.Throwable -> L7b
            sff r1 = defpackage.x6f.writableRecord(r1, r9, r5)     // Catch: java.lang.Throwable -> L7b
            p7f$a r1 = (p7f.a) r1     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r6 = defpackage.q7f.access$getSync$p()     // Catch: java.lang.Throwable -> L7b
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L7b
            int r7 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L70
            r8 = 1
            if (r7 != r2) goto L72
            r1.setList$runtime_release(r0)     // Catch: java.lang.Throwable -> L70
            int r0 = r1.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L70
            int r0 = r0 + r8
            r1.setStructuralChange$runtime_release(r0)     // Catch: java.lang.Throwable -> L70
            int r0 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L70
            int r0 = r0 + r8
            r1.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L70
            r3 = r8
            goto L72
        L70:
            r10 = move-exception
            goto L7d
        L72:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r4)
            defpackage.x6f.notifyWrite(r5, r9)
            if (r3 == 0) goto L0
            r3 = r8
        L7a:
            return r3
        L7b:
            r10 = move-exception
            goto L7f
        L7d:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7b
            throw r10     // Catch: java.lang.Throwable -> L7b
        L7f:
            monitor-exit(r4)
            throw r10
        L81:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p7f.addAll(java.util.Collection):boolean");
    }

    @Override // java.util.List
    @dza
    public ListIterator<T> listIterator(int i) {
        return new kff(this, i);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x007b */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean remove(java.lang.Object r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = defpackage.q7f.access$getSync$p()
            monitor-enter(r0)
            sff r1 = r9.getFirstStateRecord()     // Catch: java.lang.Throwable -> L81
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.t08.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L81
            p7f$a r1 = (p7f.a) r1     // Catch: java.lang.Throwable -> L81
            sff r1 = defpackage.x6f.current(r1)     // Catch: java.lang.Throwable -> L81
            p7f$a r1 = (p7f.a) r1     // Catch: java.lang.Throwable -> L81
            int r2 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L81
            qac r1 = r1.getList$runtime_release()     // Catch: java.lang.Throwable -> L81
            u1h r3 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L81
            monitor-exit(r0)
            defpackage.t08.checkNotNull(r1)
            qac r0 = r1.remove(r10)
            boolean r1 = defpackage.t08.areEqual(r0, r1)
            r3 = 0
            if (r1 == 0) goto L30
            goto L7a
        L30:
            sff r1 = r9.getFirstStateRecord()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.t08.checkNotNull(r1, r4)
            p7f$a r1 = (p7f.a) r1
            defpackage.x6f.getSnapshotInitializer()
            java.lang.Object r4 = defpackage.x6f.getLock()
            monitor-enter(r4)
            j6f$a r5 = defpackage.j6f.e     // Catch: java.lang.Throwable -> L7b
            j6f r5 = r5.getCurrent()     // Catch: java.lang.Throwable -> L7b
            sff r1 = defpackage.x6f.writableRecord(r1, r9, r5)     // Catch: java.lang.Throwable -> L7b
            p7f$a r1 = (p7f.a) r1     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r6 = defpackage.q7f.access$getSync$p()     // Catch: java.lang.Throwable -> L7b
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L7b
            int r7 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L70
            r8 = 1
            if (r7 != r2) goto L72
            r1.setList$runtime_release(r0)     // Catch: java.lang.Throwable -> L70
            int r0 = r1.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L70
            int r0 = r0 + r8
            r1.setStructuralChange$runtime_release(r0)     // Catch: java.lang.Throwable -> L70
            int r0 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L70
            int r0 = r0 + r8
            r1.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L70
            r3 = r8
            goto L72
        L70:
            r10 = move-exception
            goto L7d
        L72:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r4)
            defpackage.x6f.notifyWrite(r5, r9)
            if (r3 == 0) goto L0
            r3 = r8
        L7a:
            return r3
        L7b:
            r10 = move-exception
            goto L7f
        L7d:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7b
            throw r10     // Catch: java.lang.Throwable -> L7b
        L7f:
            monitor-exit(r4)
            throw r10
        L81:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p7f.remove(java.lang.Object):boolean");
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) n82.toArray(this, tArr);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0079 */
    @Override // java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void add(int r8, T r9) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = defpackage.q7f.access$getSync$p()
            monitor-enter(r0)
            sff r1 = r7.getFirstStateRecord()     // Catch: java.lang.Throwable -> L7f
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.t08.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L7f
            p7f$a r1 = (p7f.a) r1     // Catch: java.lang.Throwable -> L7f
            sff r1 = defpackage.x6f.current(r1)     // Catch: java.lang.Throwable -> L7f
            p7f$a r1 = (p7f.a) r1     // Catch: java.lang.Throwable -> L7f
            int r2 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L7f
            qac r1 = r1.getList$runtime_release()     // Catch: java.lang.Throwable -> L7f
            u1h r3 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L7f
            monitor-exit(r0)
            defpackage.t08.checkNotNull(r1)
            qac r0 = r1.add(r8, r9)
            boolean r1 = defpackage.t08.areEqual(r0, r1)
            if (r1 == 0) goto L2f
            goto L78
        L2f:
            sff r1 = r7.getFirstStateRecord()
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.t08.checkNotNull(r1, r3)
            p7f$a r1 = (p7f.a) r1
            defpackage.x6f.getSnapshotInitializer()
            java.lang.Object r3 = defpackage.x6f.getLock()
            monitor-enter(r3)
            j6f$a r4 = defpackage.j6f.e     // Catch: java.lang.Throwable -> L79
            j6f r4 = r4.getCurrent()     // Catch: java.lang.Throwable -> L79
            sff r1 = defpackage.x6f.writableRecord(r1, r7, r4)     // Catch: java.lang.Throwable -> L79
            p7f$a r1 = (p7f.a) r1     // Catch: java.lang.Throwable -> L79
            java.lang.Object r5 = defpackage.q7f.access$getSync$p()     // Catch: java.lang.Throwable -> L79
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L79
            int r6 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L6e
            if (r6 != r2) goto L70
            r1.setList$runtime_release(r0)     // Catch: java.lang.Throwable -> L6e
            int r0 = r1.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L6e
            r2 = 1
            int r0 = r0 + r2
            r1.setStructuralChange$runtime_release(r0)     // Catch: java.lang.Throwable -> L6e
            int r0 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L6e
            int r0 = r0 + r2
            r1.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L6e
            goto L71
        L6e:
            r8 = move-exception
            goto L7b
        L70:
            r2 = 0
        L71:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L79
            monitor-exit(r3)
            defpackage.x6f.notifyWrite(r4, r7)
            if (r2 == 0) goto L0
        L78:
            return
        L79:
            r8 = move-exception
            goto L7d
        L7b:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L79
            throw r8     // Catch: java.lang.Throwable -> L79
        L7d:
            monitor-exit(r3)
            throw r8
        L7f:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p7f.add(int, java.lang.Object):void");
    }
}
