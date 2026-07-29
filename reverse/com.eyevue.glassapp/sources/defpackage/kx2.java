package defpackage;

import androidx.compose.ui.e;
import androidx.profileinstaller.d;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nContextMenuArea.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuArea.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuArea_androidKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,79:1\n71#2:80\n68#2,6:81\n74#2:115\n78#2:119\n78#3,6:87\n85#3,4:102\n89#3,2:112\n93#3:118\n368#4,9:93\n377#4:114\n378#4,2:116\n4032#5,6:106\n1223#6,6:120\n*S KotlinDebug\n*F\n+ 1 ContextMenuArea.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuArea_androidKt\n*L\n47#1:80\n47#1:81,6\n47#1:115\n47#1:119\n47#1:87,6\n47#1:102,4\n47#1:112,2\n47#1:118\n47#1:93,9\n47#1:114\n47#1:116,2\n47#1:106,6\n68#1:120,6\n*E\n"})
public final class kx2 {

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ sx2 a;
        public final /* synthetic */ dm6<u1h> b;
        public final /* synthetic */ e c;
        public final /* synthetic */ gm6<qx2, u1h> d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(sx2 sx2Var, dm6<u1h> dm6Var, e eVar, gm6<? super qx2, u1h> gm6Var, int i, int i2) {
            super(2);
            this.a = sx2Var;
            this.b = dm6Var;
            this.c = eVar;
            this.d = gm6Var;
            this.e = i;
            this.f = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            kx2.ContextMenu(this.a, this.b, this.c, this.d, jm2Var, oad.updateChangedFlags(this.e | 1), this.f);
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ sx2 a;
        public final /* synthetic */ dm6<u1h> b;
        public final /* synthetic */ e c;
        public final /* synthetic */ gm6<qx2, u1h> d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(sx2 sx2Var, dm6<u1h> dm6Var, e eVar, gm6<? super qx2, u1h> gm6Var, int i, int i2) {
            super(2);
            this.a = sx2Var;
            this.b = dm6Var;
            this.c = eVar;
            this.d = gm6Var;
            this.e = i;
            this.f = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            kx2.ContextMenu(this.a, this.b, this.c, this.d, jm2Var, oad.updateChangedFlags(this.e | 1), this.f);
        }
    }

    public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int C;
        public final /* synthetic */ sx2 a;
        public final /* synthetic */ dm6<u1h> b;
        public final /* synthetic */ gm6<qx2, u1h> c;
        public final /* synthetic */ e d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ wm6<jm2, Integer, u1h> f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(sx2 sx2Var, dm6<u1h> dm6Var, gm6<? super qx2, u1h> gm6Var, e eVar, boolean z, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i, int i2) {
            super(2);
            this.a = sx2Var;
            this.b = dm6Var;
            this.c = gm6Var;
            this.d = eVar;
            this.e = z;
            this.f = wm6Var;
            this.m = i;
            this.C = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            kx2.ContextMenuArea(this.a, this.b, this.c, this.d, this.e, this.f, jm2Var, oad.updateChangedFlags(this.m | 1), this.C);
        }
    }

    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    @mkh
    public static final void ContextMenu(@dza sx2 sx2Var, @dza dm6<u1h> dm6Var, @k1b e eVar, @dza gm6<? super qx2, u1h> gm6Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(645832757);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(sx2Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(dm6Var) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(eVar) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= gu1.l;
        } else if ((i & gu1.l) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                eVar = e.m0;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(645832757, i3, -1, "androidx.compose.foundation.contextmenu.ContextMenu (ContextMenuArea.android.kt:63)");
            }
            sx2.a status = sx2Var.getStatus();
            if (!(status instanceof sx2.a.b)) {
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(sx2Var, dm6Var, eVar, gm6Var, i, i2));
                    return;
                }
                return;
            }
            boolean zChanged = jm2VarStartRestartGroup.changed(status);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new ox2(hu7.m2238roundk4lQ0M(((sx2.a.b) status).m4456getOffsetF1C5BW0()), null);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ux2.ContextMenuPopup((ox2) objRememberedValue, dm6Var, eVar, gm6Var, jm2VarStartRestartGroup, i3 & 8176, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        e eVar2 = eVar;
        i8e i8eVarEndRestartGroup2 = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup2 != null) {
            i8eVarEndRestartGroup2.updateScope(new b(sx2Var, dm6Var, eVar2, gm6Var, i, i2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x018b  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00db  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:86:0x0104  */
    /* JADX WARN: Code duplicated, block: B:89:0x0110  */
    /* JADX WARN: Code duplicated, block: B:90:0x0114  */
    /* JADX WARN: Code duplicated, block: B:93:0x0133  */
    /* JADX WARN: Code duplicated, block: B:95:0x0141  */
    /* JADX WARN: Code duplicated, block: B:98:0x0180  */
    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    public static final void ContextMenuArea(@dza sx2 sx2Var, @dza dm6<u1h> dm6Var, @dza gm6<? super qx2, u1h> gm6Var, @k1b e eVar, boolean z, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        e eVar2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        e eVar3;
        boolean z3;
        e eVarContextMenuGestures;
        int currentCompositeKeyHash;
        dm6<hm2> constructor;
        jm2 jm2VarM2420constructorimpl;
        wm6<hm2, Integer, u1h> setCompositeKeyHash;
        e eVar4;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-84584070);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(sx2Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(dm6Var) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & gu1.l) == 0) {
                eVar2 = eVar;
                i3 |= jm2VarStartRestartGroup.changed(eVar2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    z2 = z;
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((i2 & 32) != 0) {
                    i3 |= d.c.k;
                } else if ((i & d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                        i6 = 131072;
                    } else {
                        i6 = 65536;
                    }
                    i3 |= i6;
                }
                if ((74899 & i3) == 74898 || !jm2VarStartRestartGroup.getSkipping()) {
                    if (i7 != 0) {
                        eVar3 = e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-84584070, i3, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:44)");
                    }
                    if (z3) {
                        eVarContextMenuGestures = mx2.contextMenuGestures(eVar3, sx2Var);
                    } else {
                        eVarContextMenuGestures = eVar3;
                    }
                    iy9 iy9VarMaybeCachedBoxMeasurePolicy = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), true);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarContextMenuGestures);
                    hm2.a aVar = hm2.p;
                    constructor = aVar.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy, aVar.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
                    androidx.compose.foundation.layout.e eVar5 = androidx.compose.foundation.layout.e.a;
                    wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i3 >> 15) & 14));
                    ContextMenu(sx2Var, dm6Var, null, gm6Var, jm2VarStartRestartGroup, (i3 & 126) | ((i3 << 3) & 7168), 4);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    z2 = z3;
                } else {
                    jm2VarStartRestartGroup.skipToGroupEnd();
                    eVar4 = eVar2;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(sx2Var, dm6Var, gm6Var, eVar4, z2, wm6Var, i, i2));
                }
            }
            i3 |= CpioConstants.C_ISBLK;
            z2 = z;
            if ((i2 & 32) != 0) {
                i3 |= d.c.k;
            } else if ((i & d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i3 |= i6;
            }
            if ((74899 & i3) == 74898) {
                if (i7 != 0) {
                    eVar3 = e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-84584070, i3, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:44)");
                }
                if (z3) {
                    eVarContextMenuGestures = mx2.contextMenuGestures(eVar3, sx2Var);
                } else {
                    eVarContextMenuGestures = eVar3;
                }
                iy9 iy9VarMaybeCachedBoxMeasurePolicy2 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), true);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap2 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                e eVarMaterializeModifier2 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarContextMenuGestures);
                hm2.a aVar2 = hm2.p;
                constructor = aVar2.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy2, aVar2.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap2, aVar2.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar2.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier2, aVar2.getSetModifier());
                androidx.compose.foundation.layout.e eVar6 = androidx.compose.foundation.layout.e.a;
                wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i3 >> 15) & 14));
                ContextMenu(sx2Var, dm6Var, null, gm6Var, jm2VarStartRestartGroup, (i3 & 126) | ((i3 << 3) & 7168), 4);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                z2 = z3;
            } else {
                if (i7 != 0) {
                    eVar3 = e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-84584070, i3, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:44)");
                }
                if (z3) {
                    eVarContextMenuGestures = mx2.contextMenuGestures(eVar3, sx2Var);
                } else {
                    eVarContextMenuGestures = eVar3;
                }
                iy9 iy9VarMaybeCachedBoxMeasurePolicy3 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), true);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap3 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                e eVarMaterializeModifier3 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarContextMenuGestures);
                hm2.a aVar3 = hm2.p;
                constructor = aVar3.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy3, aVar3.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap3, aVar3.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar3.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier3, aVar3.getSetModifier());
                androidx.compose.foundation.layout.e eVar7 = androidx.compose.foundation.layout.e.a;
                wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i3 >> 15) & 14));
                ContextMenu(sx2Var, dm6Var, null, gm6Var, jm2VarStartRestartGroup, (i3 & 126) | ((i3 << 3) & 7168), 4);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                z2 = z3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new c(sx2Var, dm6Var, gm6Var, eVar4, z2, wm6Var, i, i2));
            }
        }
        i3 |= gu1.l;
        eVar2 = eVar;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                z2 = z;
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i2 & 32) != 0) {
                i3 |= d.c.k;
            } else if ((i & d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i3 |= i6;
            }
            if ((74899 & i3) == 74898) {
                if (i7 != 0) {
                    eVar3 = e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-84584070, i3, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:44)");
                }
                if (z3) {
                    eVarContextMenuGestures = mx2.contextMenuGestures(eVar3, sx2Var);
                } else {
                    eVarContextMenuGestures = eVar3;
                }
                iy9 iy9VarMaybeCachedBoxMeasurePolicy4 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), true);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap4 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                e eVarMaterializeModifier4 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarContextMenuGestures);
                hm2.a aVar4 = hm2.p;
                constructor = aVar4.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy4, aVar4.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap4, aVar4.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar4.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier4, aVar4.getSetModifier());
                androidx.compose.foundation.layout.e eVar8 = androidx.compose.foundation.layout.e.a;
                wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i3 >> 15) & 14));
                ContextMenu(sx2Var, dm6Var, null, gm6Var, jm2VarStartRestartGroup, (i3 & 126) | ((i3 << 3) & 7168), 4);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                z2 = z3;
            } else {
                if (i7 != 0) {
                    eVar3 = e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-84584070, i3, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:44)");
                }
                if (z3) {
                    eVarContextMenuGestures = mx2.contextMenuGestures(eVar3, sx2Var);
                } else {
                    eVarContextMenuGestures = eVar3;
                }
                iy9 iy9VarMaybeCachedBoxMeasurePolicy5 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), true);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap5 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                e eVarMaterializeModifier5 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarContextMenuGestures);
                hm2.a aVar5 = hm2.p;
                constructor = aVar5.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy5, aVar5.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap5, aVar5.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar5.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier5, aVar5.getSetModifier());
                androidx.compose.foundation.layout.e eVar9 = androidx.compose.foundation.layout.e.a;
                wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i3 >> 15) & 14));
                ContextMenu(sx2Var, dm6Var, null, gm6Var, jm2VarStartRestartGroup, (i3 & 126) | ((i3 << 3) & 7168), 4);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                z2 = z3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new c(sx2Var, dm6Var, gm6Var, eVar4, z2, wm6Var, i, i2));
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        z2 = z;
        if ((i2 & 32) != 0) {
            i3 |= d.c.k;
        } else if ((i & d.c.k) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                i6 = 131072;
            } else {
                i6 = 65536;
            }
            i3 |= i6;
        }
        if ((74899 & i3) == 74898) {
            if (i7 != 0) {
                eVar3 = e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i4 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-84584070, i3, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:44)");
            }
            if (z3) {
                eVarContextMenuGestures = mx2.contextMenuGestures(eVar3, sx2Var);
            } else {
                eVarContextMenuGestures = eVar3;
            }
            iy9 iy9VarMaybeCachedBoxMeasurePolicy6 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), true);
            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            wn2 currentCompositionLocalMap6 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            e eVarMaterializeModifier6 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarContextMenuGestures);
            hm2.a aVar6 = hm2.p;
            constructor = aVar6.getConstructor();
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy6, aVar6.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap6, aVar6.getSetResolvedCompositionLocals());
            setCompositeKeyHash = aVar6.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting()) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier6, aVar6.getSetModifier());
            androidx.compose.foundation.layout.e eVar10 = androidx.compose.foundation.layout.e.a;
            wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i3 >> 15) & 14));
            ContextMenu(sx2Var, dm6Var, null, gm6Var, jm2VarStartRestartGroup, (i3 & 126) | ((i3 << 3) & 7168), 4);
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = eVar3;
            z2 = z3;
        } else {
            if (i7 != 0) {
                eVar3 = e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i4 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-84584070, i3, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:44)");
            }
            if (z3) {
                eVarContextMenuGestures = mx2.contextMenuGestures(eVar3, sx2Var);
            } else {
                eVarContextMenuGestures = eVar3;
            }
            iy9 iy9VarMaybeCachedBoxMeasurePolicy7 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), true);
            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            wn2 currentCompositionLocalMap7 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            e eVarMaterializeModifier7 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarContextMenuGestures);
            hm2.a aVar7 = hm2.p;
            constructor = aVar7.getConstructor();
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy7, aVar7.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap7, aVar7.getSetResolvedCompositionLocals());
            setCompositeKeyHash = aVar7.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting()) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier7, aVar7.getSetModifier());
            androidx.compose.foundation.layout.e eVar11 = androidx.compose.foundation.layout.e.a;
            wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i3 >> 15) & 14));
            ContextMenu(sx2Var, dm6Var, null, gm6Var, jm2VarStartRestartGroup, (i3 & 126) | ((i3 << 3) & 7168), 4);
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = eVar3;
            z2 = z3;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new c(sx2Var, dm6Var, gm6Var, eVar4, z2, wm6Var, i, i2));
        }
    }
}
