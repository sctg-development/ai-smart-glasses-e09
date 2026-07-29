package defpackage;

import androidx.compose.ui.e;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nHitPathTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/Node\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 8 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 9 PointerIdArray.kt\nandroidx/compose/ui/input/pointer/util/PointerIdArray\n*L\n1#1,647:1\n587#1,5:659\n594#1:763\n587#1,5:764\n594#1:824\n460#2,11:648\n460#2,11:708\n460#2,11:813\n460#2,11:885\n82#3:664\n82#3:719\n82#3:769\n82#3:825\n82#3:896\n432#4,6:665\n442#4,2:672\n444#4,8:677\n452#4,9:688\n461#4,8:700\n432#4,6:720\n442#4,2:727\n444#4,8:732\n452#4,9:743\n461#4,8:755\n432#4,6:770\n442#4,2:777\n444#4,8:782\n452#4,9:793\n461#4,8:805\n432#4,6:826\n442#4,2:833\n444#4,8:838\n452#4,9:849\n461#4,8:861\n432#4,6:897\n442#4,2:904\n444#4,8:909\n452#4,9:920\n461#4,8:932\n264#5:671\n264#5:726\n264#5:776\n264#5:832\n264#5:903\n245#6,3:674\n248#6,3:697\n245#6,3:729\n248#6,3:752\n245#6,3:779\n248#6,3:802\n245#6,3:835\n248#6,3:858\n245#6,3:906\n248#6,3:929\n1208#7:685\n1187#7,2:686\n1208#7:740\n1187#7,2:741\n1208#7:790\n1187#7,2:791\n1208#7:846\n1187#7,2:847\n1208#7:917\n1187#7,2:918\n33#8,6:869\n116#8,2:876\n33#8,6:878\n118#8:884\n33#8,6:940\n178#9:875\n*S KotlinDebug\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/Node\n*L\n361#1:659,5\n361#1:763\n400#1:764,5\n400#1:824\n344#1:648,11\n372#1:708,11\n410#1:813,11\n605#1:885,11\n366#1:664\n386#1:719\n404#1:769\n443#1:825\n606#1:896\n366#1:665,6\n366#1:672,2\n366#1:677,8\n366#1:688,9\n366#1:700,8\n386#1:720,6\n386#1:727,2\n386#1:732,8\n386#1:743,9\n386#1:755,8\n404#1:770,6\n404#1:777,2\n404#1:782,8\n404#1:793,9\n404#1:805,8\n443#1:826,6\n443#1:833,2\n443#1:838,8\n443#1:849,9\n443#1:861,8\n606#1:897,6\n606#1:904,2\n606#1:909,8\n606#1:920,9\n606#1:932,8\n366#1:671\n386#1:726\n404#1:776\n443#1:832\n606#1:903\n366#1:674,3\n366#1:697,3\n386#1:729,3\n386#1:752,3\n404#1:779,3\n404#1:802,3\n443#1:835,3\n443#1:858,3\n606#1:906,3\n606#1:929,3\n366#1:685\n366#1:686,2\n386#1:740\n386#1:741,2\n404#1:790\n404#1:791,2\n443#1:846\n443#1:847,2\n606#1:917\n606#1:918,2\n461#1:869,6\n515#1:876,2\n515#1:878,6\n515#1:884\n622#1:940,6\n502#1:875\n*E\n"})
public final class kxa extends uxa {
    public static final int k = 8;

    @dza
    public final e.d c;

    @k1b
    public ri8 f;

    @k1b
    public akc g;
    public boolean h;

    @dza
    public final nkc d = new nkc();

    @dza
    public final q89<okc> e = new q89<>(2);
    public boolean i = true;
    public boolean j = true;

    public kxa(@dza e.d dVar) {
        this.c = dVar;
    }

    private final void clearCache() {
        this.e.clear();
        this.f = null;
    }

    private final boolean dispatchIfNeeded(dm6<u1h> dm6Var) {
        if (this.e.isEmpty() || !this.c.isAttached()) {
            return false;
        }
        dm6Var.invoke();
        return true;
    }

    private final boolean hasPositionChanged(akc akcVar, akc akcVar2) {
        if (akcVar == null || akcVar.getChanges().size() != akcVar2.getChanges().size()) {
            return true;
        }
        int size = akcVar2.getChanges().size();
        for (int i = 0; i < size; i++) {
            if (!kib.m2896equalsimpl0(akcVar.getChanges().get(i).m3606getPositionF1C5BW0(), akcVar2.getChanges().get(i).m3606getPositionF1C5BW0())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0258  */
    /* JADX WARN: Code duplicated, block: B:105:0x0266  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:93:0x022b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0230  */
    /* JADX WARN: Code duplicated, block: B:96:0x0238  */
    /* JADX WARN: Code duplicated, block: B:98:0x0248  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v23 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    @Override // defpackage.uxa
    public boolean buildCache(@defpackage.dza defpackage.q89<defpackage.okc> r37, @defpackage.dza defpackage.ri8 r38, @defpackage.dza defpackage.ry7 r39, boolean r40) {
        /*
            Method dump skipped, instruction units count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxa.buildCache(q89, ri8, ry7, boolean):boolean");
    }

    @Override // defpackage.uxa
    public void cleanUpHits(@dza ry7 ry7Var) {
        super.cleanUpHits(ry7Var);
        akc akcVar = this.g;
        if (akcVar == null) {
            return;
        }
        this.h = this.i;
        List<okc> changes = akcVar.getChanges();
        int size = changes.size();
        for (int i = 0; i < size; i++) {
            okc okcVar = changes.get(i);
            boolean pressed = okcVar.getPressed();
            boolean zM4251activeHoverEvent0FcD4WY = ry7Var.m4251activeHoverEvent0FcD4WY(okcVar.m3604getIdJ3iCeTQ());
            boolean z = this.i;
            if ((!pressed && !zM4251activeHoverEvent0FcD4WY) || (!pressed && !z)) {
                this.d.m3427remove0FcD4WY(okcVar.m3604getIdJ3iCeTQ());
            }
        }
        this.i = false;
        this.j = ekc.m1686equalsimpl0(akcVar.m175getType7fucELk(), ekc.b.m1691getExit7fucELk());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    @Override // defpackage.uxa
    public void dispatchCancel() {
        /*
            r10 = this;
            pqa r0 = r10.getChildren()
            int r1 = r0.getSize()
            r2 = 0
            r3 = 1
            if (r1 <= 0) goto L1b
            java.lang.Object[] r0 = r0.getContent()
            r4 = r2
        L11:
            r5 = r0[r4]
            kxa r5 = (defpackage.kxa) r5
            r5.dispatchCancel()
            int r4 = r4 + r3
            if (r4 < r1) goto L11
        L1b:
            androidx.compose.ui.e$d r0 = r10.c
            r1 = 16
            int r4 = defpackage.qxa.m4014constructorimpl(r1)
            r5 = 0
            r6 = r5
        L25:
            if (r0 == 0) goto L72
            boolean r7 = r0 instanceof defpackage.wkc
            if (r7 == 0) goto L31
            wkc r0 = (defpackage.wkc) r0
            r0.onCancelPointerInput()
            goto L6d
        L31:
            int r7 = r0.getKindSet$ui_release()
            r7 = r7 & r4
            if (r7 == 0) goto L6d
            boolean r7 = r0 instanceof defpackage.ex3
            if (r7 == 0) goto L6d
            r7 = r0
            ex3 r7 = (defpackage.ex3) r7
            androidx.compose.ui.e$d r7 = r7.getDelegate$ui_release()
            r8 = r2
        L44:
            if (r7 == 0) goto L6a
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r4
            if (r9 == 0) goto L65
            int r8 = r8 + 1
            if (r8 != r3) goto L53
            r0 = r7
            goto L65
        L53:
            if (r6 != 0) goto L5c
            pqa r6 = new pqa
            androidx.compose.ui.e$d[] r9 = new androidx.compose.ui.e.d[r1]
            r6.<init>(r9, r2)
        L5c:
            if (r0 == 0) goto L62
            r6.add(r0)
            r0 = r5
        L62:
            r6.add(r7)
        L65:
            androidx.compose.ui.e$d r7 = r7.getChild$ui_release()
            goto L44
        L6a:
            if (r8 != r3) goto L6d
            goto L25
        L6d:
            androidx.compose.ui.e$d r0 = defpackage.xw3.access$pop(r6)
            goto L25
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxa.dispatchCancel():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    @Override // defpackage.uxa
    public boolean dispatchFinalEventPass(@defpackage.dza defpackage.ry7 r14) {
        /*
            r13 = this;
            q89<okc> r0 = r13.e
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 == 0) goto Lb
            goto L9e
        Lb:
            androidx.compose.ui.e$d r0 = r13.c
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto L15
            goto L9e
        L15:
            akc r0 = r13.g
            defpackage.t08.checkNotNull(r0)
            ri8 r2 = r13.f
            defpackage.t08.checkNotNull(r2)
            long r2 = r2.mo1626getSizeYbymL2g()
            androidx.compose.ui.e$d r4 = r13.c
            r5 = 16
            int r6 = defpackage.qxa.m4014constructorimpl(r5)
            r7 = 0
            r8 = r7
        L2d:
            r9 = 1
            if (r4 == 0) goto L7d
            boolean r10 = r4 instanceof defpackage.wkc
            if (r10 == 0) goto L3c
            wkc r4 = (defpackage.wkc) r4
            ckc r9 = defpackage.ckc.Final
            r4.mo288onPointerEventH0pRuoY(r0, r9, r2)
            goto L78
        L3c:
            int r10 = r4.getKindSet$ui_release()
            r10 = r10 & r6
            if (r10 == 0) goto L78
            boolean r10 = r4 instanceof defpackage.ex3
            if (r10 == 0) goto L78
            r10 = r4
            ex3 r10 = (defpackage.ex3) r10
            androidx.compose.ui.e$d r10 = r10.getDelegate$ui_release()
            r11 = r1
        L4f:
            if (r10 == 0) goto L75
            int r12 = r10.getKindSet$ui_release()
            r12 = r12 & r6
            if (r12 == 0) goto L70
            int r11 = r11 + 1
            if (r11 != r9) goto L5e
            r4 = r10
            goto L70
        L5e:
            if (r8 != 0) goto L67
            pqa r8 = new pqa
            androidx.compose.ui.e$d[] r12 = new androidx.compose.ui.e.d[r5]
            r8.<init>(r12, r1)
        L67:
            if (r4 == 0) goto L6d
            r8.add(r4)
            r4 = r7
        L6d:
            r8.add(r10)
        L70:
            androidx.compose.ui.e$d r10 = r10.getChild$ui_release()
            goto L4f
        L75:
            if (r11 != r9) goto L78
            goto L2d
        L78:
            androidx.compose.ui.e$d r4 = defpackage.xw3.access$pop(r8)
            goto L2d
        L7d:
            androidx.compose.ui.e$d r0 = r13.c
            boolean r0 = r0.isAttached()
            if (r0 == 0) goto L9d
            pqa r0 = r13.getChildren()
            int r2 = r0.getSize()
            if (r2 <= 0) goto L9d
            java.lang.Object[] r0 = r0.getContent()
        L93:
            r3 = r0[r1]
            kxa r3 = (defpackage.kxa) r3
            r3.dispatchFinalEventPass(r14)
            int r1 = r1 + r9
            if (r1 < r2) goto L93
        L9d:
            r1 = r9
        L9e:
            r13.cleanUpHits(r14)
            r13.clearCache()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxa.dispatchFinalEventPass(ry7):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    @Override // defpackage.uxa
    public boolean dispatchMainEventPass(@defpackage.dza defpackage.q89<defpackage.okc> r12, @defpackage.dza defpackage.ri8 r13, @defpackage.dza defpackage.ry7 r14, boolean r15) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxa.dispatchMainEventPass(q89, ri8, ry7, boolean):boolean");
    }

    @dza
    public final e.d getModifierNode() {
        return this.c;
    }

    @dza
    public final nkc getPointerIds() {
        return this.d;
    }

    public final void markIsIn() {
        this.i = true;
    }

    @Override // defpackage.uxa
    public void removeInvalidPointerIdsAndChanges(long j, @dza ppa<kxa> ppaVar) {
        if (this.d.contains(j) && !ppaVar.contains(this)) {
            this.d.remove(j);
            this.e.remove(j);
        }
        pqa<kxa> children = getChildren();
        int size = children.getSize();
        if (size > 0) {
            kxa[] content = children.getContent();
            int i = 0;
            do {
                content[i].removeInvalidPointerIdsAndChanges(j, ppaVar);
                i++;
            } while (i < size);
        }
    }

    @dza
    public String toString() {
        return "Node(pointerInputFilter=" + this.c + ", children=" + getChildren() + ", pointerIds=" + this.d + ')';
    }
}
