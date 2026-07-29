package defpackage;

import androidx.compose.ui.layout.t;
import androidx.compose.ui.layout.u;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nLookaheadDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadCapablePlaceable\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 ScatterSet.kt\nandroidx/collection/MutableScatterSet\n+ 5 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 6 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 10 ObjectFloatMap.kt\nandroidx/collection/ObjectFloatMap\n*L\n1#1,491:1\n418#2,3:492\n363#2,6:495\n373#2,3:502\n376#2,2:506\n422#2:508\n423#2:536\n379#2,6:537\n424#2:543\n363#2,6:545\n373#2,3:552\n376#2,2:556\n379#2,6:562\n418#2,3:580\n363#2,6:583\n373#2,3:590\n376#2,2:594\n422#2,2:596\n379#2,6:598\n424#2:604\n418#2,3:605\n363#2,6:608\n373#2,3:615\n376#2,2:619\n422#2,2:621\n379#2,6:623\n424#2:629\n1810#3:501\n1672#3:505\n1810#3:518\n1672#3:522\n1810#3:551\n1672#3:555\n1810#3:589\n1672#3:593\n1810#3:614\n1672#3:618\n1810#3:641\n1672#3:645\n1810#3:666\n1672#3:670\n1810#3:693\n1672#3:697\n842#4,2:509\n845#4,4:525\n849#4:535\n237#5,7:511\n248#5,3:519\n251#5,2:523\n254#5,6:529\n267#5,4:682\n237#5,7:686\n248#5,3:694\n251#5,2:698\n272#5,2:700\n254#5,6:702\n274#5:708\n1047#6:544\n1049#6,4:558\n1053#6:568\n863#6:569\n1#7:570\n1#7:630\n341#8:571\n342#8:577\n345#8:579\n42#9,5:572\n48#9:578\n401#10,4:631\n373#10,6:635\n383#10,3:642\n386#10,2:646\n406#10,2:648\n389#10,6:650\n408#10:656\n415#10,3:657\n373#10,6:660\n383#10,3:667\n386#10,2:671\n419#10,2:673\n389#10,6:675\n421#10:681\n*S KotlinDebug\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadCapablePlaceable\n*L\n163#1:492,3\n163#1:495,6\n163#1:502,3\n163#1:506,2\n163#1:508\n163#1:536\n163#1:537,6\n163#1:543\n166#1:545,6\n166#1:552,3\n166#1:556,2\n166#1:562,6\n232#1:580,3\n232#1:583,6\n232#1:590,3\n232#1:594,2\n232#1:596,2\n232#1:598,6\n232#1:604\n247#1:605,3\n247#1:608,6\n247#1:615,3\n247#1:619,2\n247#1:621,2\n247#1:623,6\n247#1:629\n163#1:501\n163#1:505\n164#1:518\n164#1:522\n166#1:551\n166#1:555\n232#1:589\n232#1:593\n247#1:614\n247#1:618\n268#1:641\n268#1:645\n281#1:666\n281#1:670\n291#1:693\n291#1:697\n164#1:509,2\n164#1:525,4\n164#1:535\n164#1:511,7\n164#1:519,3\n164#1:523,2\n164#1:529,6\n291#1:682,4\n291#1:686,7\n291#1:694,3\n291#1:698,2\n291#1:700,2\n291#1:702,6\n291#1:708\n166#1:544\n166#1:558,4\n166#1:568\n171#1:569\n171#1:570\n211#1:571\n211#1:577\n211#1:579\n211#1:572,5\n211#1:578\n268#1:631,4\n268#1:635,6\n268#1:642,3\n268#1:646,2\n268#1:648,2\n268#1:650,6\n268#1:656\n281#1:657,3\n281#1:660,6\n281#1:667,3\n281#1:671,2\n281#1:673,2\n281#1:675,6\n281#1:681\n*E\n"})
public abstract class b99 extends t implements ly9, tja {
    public static final int Y = 0;
    public boolean C;
    public boolean F;
    public boolean H;

    @dza
    public final t.a L = u.PlacementScope(this);

    @k1b
    public npa<gud> M;

    @k1b
    public npa<gud> N;

    @k1b
    public cqa<gud, eqa<WeakReference<qj8>>> Q;

    @k1b
    public hud m;

    @dza
    public static final b X = new b(null);

    @dza
    public static final gm6<cfc, u1h> Z = a.a;

    public static final class a extends ah8 implements gm6<cfc, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(cfc cfcVar) {
            invoke2(cfcVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza cfc cfcVar) {
            if (cfcVar.isValidOwnerScope()) {
                cfcVar.getPlaceable().captureRulers(cfcVar);
            }
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        private b() {
        }
    }

    public static final class c extends ah8 implements dm6<u1h> {
        public final /* synthetic */ cfc a;
        public final /* synthetic */ b99 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(cfc cfcVar, b99 b99Var) {
            super(0);
            this.a = cfcVar;
            this.b = b99Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            gm6<hud, u1h> rulers = this.a.getResult().getRulers();
            if (rulers != null) {
                rulers.invoke(this.b.getRulerScope());
            }
        }
    }

    public static final class d implements jy9 {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ Map<pm, Integer> c;
        public final /* synthetic */ gm6<hud, u1h> d;
        public final /* synthetic */ gm6<t.a, u1h> e;
        public final /* synthetic */ b99 f;

        /* JADX WARN: Multi-variable type inference failed */
        public d(int i, int i2, Map<pm, Integer> map, gm6<? super hud, u1h> gm6Var, gm6<? super t.a, u1h> gm6Var2, b99 b99Var) {
            this.a = i;
            this.b = i2;
            this.c = map;
            this.d = gm6Var;
            this.e = gm6Var2;
            this.f = b99Var;
        }

        @Override // defpackage.jy9
        @dza
        public Map<pm, Integer> getAlignmentLines() {
            return this.c;
        }

        @Override // defpackage.jy9
        public int getHeight() {
            return this.b;
        }

        @Override // defpackage.jy9
        @k1b
        public gm6<hud, u1h> getRulers() {
            return this.d;
        }

        @Override // defpackage.jy9
        public int getWidth() {
            return this.a;
        }

        @Override // defpackage.jy9
        public void placeChildren() {
            this.e.invoke(this.f.getPlacementScope());
        }
    }

    public static final class e implements hud {
        public e() {
        }

        @Override // defpackage.hud
        @dza
        public ri8 getCoordinates() {
            b99.this.getLayoutNode().getLayoutDelegate$ui_release().onCoordinatesUsed();
            return b99.this.getCoordinates();
        }

        @Override // defpackage.cz3
        public float getDensity() {
            return b99.this.getDensity();
        }

        @Override // defpackage.ld6
        public float getFontScale() {
            return b99.this.getFontScale();
        }

        @Override // defpackage.hud
        public void provides(@dza gud gudVar, float f) {
            b99.this.provideRulerValue(gudVar, f);
        }

        @Override // defpackage.hud
        public void providesRelative(@dza kdh kdhVar, float f) {
            b99.this.provideRelativeRulerValue(kdhVar, f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    private final void addRulerReader(qj8 qj8Var, gud gudVar) {
        int i;
        int i2;
        long[] jArr;
        Object[] objArr;
        Object[] objArr2;
        int i3;
        int i4;
        Object[] objArr3;
        long[] jArr2;
        Object[] objArr4;
        long[] jArr3;
        boolean z;
        cqa<gud, eqa<WeakReference<qj8>>> cqaVar = this.Q;
        long j = 255;
        char c2 = 7;
        long j2 = -9187201950435737472L;
        int i5 = 8;
        if (cqaVar != null) {
            Object[] objArr5 = cqaVar.c;
            long[] jArr4 = cqaVar.a;
            int length = jArr4.length - 2;
            if (length >= 0) {
                int i6 = 0;
                while (true) {
                    long j3 = jArr4[i6];
                    if ((((~j3) << c2) & j3 & j2) != j2) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j3 & j) < 128) {
                                eqa eqaVar = (eqa) objArr5[(i6 << 3) + i8];
                                Object[] objArr6 = eqaVar.b;
                                long[] jArr5 = eqaVar.a;
                                int length2 = jArr5.length - 2;
                                if (length2 >= 0) {
                                    int i9 = 0;
                                    while (true) {
                                        long j4 = jArr5[i9];
                                        objArr2 = objArr5;
                                        i3 = length;
                                        if ((((~j4) << c2) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i10 = 8 - ((~(i9 - length2)) >>> 31);
                                            int i11 = 0;
                                            while (i11 < i10) {
                                                if ((j4 & 255) < 128) {
                                                    int i12 = (i9 << 3) + i11;
                                                    qj8 qj8Var2 = (qj8) ((WeakReference) objArr6[i12]).get();
                                                    objArr4 = objArr6;
                                                    if (qj8Var2 != null) {
                                                        boolean zIsAttached = qj8Var2.isAttached();
                                                        jArr3 = jArr5;
                                                        z = zIsAttached;
                                                        if (!z) {
                                                            eqaVar.removeElementAt(i12);
                                                        }
                                                    } else {
                                                        jArr3 = jArr5;
                                                    }
                                                    if (!z) {
                                                        eqaVar.removeElementAt(i12);
                                                    }
                                                } else {
                                                    objArr4 = objArr6;
                                                    jArr3 = jArr5;
                                                }
                                                j4 >>= 8;
                                                i11++;
                                                jArr5 = jArr3;
                                                objArr6 = objArr4;
                                            }
                                            objArr3 = objArr6;
                                            jArr2 = jArr5;
                                            if (i10 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr3 = objArr6;
                                            jArr2 = jArr5;
                                        }
                                        if (i9 == length2) {
                                            break;
                                        }
                                        i9++;
                                        objArr5 = objArr2;
                                        length = i3;
                                        jArr5 = jArr2;
                                        objArr6 = objArr3;
                                        c2 = 7;
                                    }
                                } else {
                                    objArr2 = objArr5;
                                    i3 = length;
                                }
                                i4 = 8;
                            } else {
                                objArr2 = objArr5;
                                i3 = length;
                                i4 = i5;
                            }
                            j3 >>= i4;
                            i8++;
                            i5 = i4;
                            jArr4 = jArr4;
                            objArr5 = objArr2;
                            length = i3;
                            j = 255;
                            c2 = 7;
                        }
                        jArr = jArr4;
                        objArr = objArr5;
                        int i13 = length;
                        if (i7 != i5) {
                            break;
                        } else {
                            length = i13;
                        }
                    } else {
                        jArr = jArr4;
                        objArr = objArr5;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    jArr4 = jArr;
                    objArr5 = objArr;
                    j = 255;
                    c2 = 7;
                    j2 = -9187201950435737472L;
                    i5 = 8;
                }
            }
        }
        cqa<gud, eqa<WeakReference<qj8>>> cqaVar2 = this.Q;
        if (cqaVar2 != null) {
            long[] jArr6 = cqaVar2.a;
            int length3 = jArr6.length - 2;
            if (length3 >= 0) {
                int i14 = 0;
                while (true) {
                    long j5 = jArr6[i14];
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i15 = 8 - ((~(i14 - length3)) >>> 31);
                        for (int i16 = 0; i16 < i15; i16++) {
                            if ((j5 & 255) < 128) {
                                int i17 = (i14 << 3) + i16;
                                if (((eqa) cqaVar2.c[i17]).isEmpty()) {
                                    cqaVar2.removeValueAt(i17);
                                }
                            }
                            j5 >>= 8;
                        }
                        if (i15 != 8) {
                            break;
                        }
                    }
                    if (i14 == length3) {
                        break;
                    } else {
                        i14++;
                    }
                }
            }
        }
        cqa<gud, eqa<WeakReference<qj8>>> cqaVar3 = this.Q;
        oo3 oo3Var = null;
        if (cqaVar3 == null) {
            i = 1;
            i2 = 0;
            cqaVar3 = new cqa<>(i2, i, oo3Var);
            this.Q = cqaVar3;
        } else {
            i = 1;
            i2 = 0;
        }
        eqa<WeakReference<qj8>> eqaVar2 = cqaVar3.get(gudVar);
        if (eqaVar2 == null) {
            eqaVar2 = new eqa<>(i2, i, oo3Var);
            cqaVar3.set(gudVar, eqaVar2);
        }
        eqaVar2.plusAssign(new WeakReference<>(qj8Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005d A[LOOP:0: B:11:0x002a->B:21:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0100 A[LOOP:2: B:38:0x00ab->B:54:0x0100, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x0060 A[EDGE_INSN: B:79:0x0060->B:22:0x0060 BREAK  A[LOOP:0: B:11:0x002a->B:21:0x005d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x010b A[EDGE_INSN: B:84:0x010b->B:55:0x010b BREAK  A[LOOP:2: B:38:0x00ab->B:54:0x0100], SYNTHETIC] */
    public final void captureRulers(cfc cfcVar) {
        b99 parent;
        eqa<WeakReference<qj8>> eqaVarRemove;
        itb snapshotObserver;
        if (this.H) {
            return;
        }
        gm6<hud, u1h> rulers = cfcVar.getResult().getRulers();
        cqa<gud, eqa<WeakReference<qj8>>> cqaVar = this.Q;
        char c2 = 7;
        long j = -9187201950435737472L;
        int i = 0;
        if (rulers == null) {
            if (cqaVar != null) {
                Object[] objArr = cqaVar.c;
                long[] jArr = cqaVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j2 = jArr[i2];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i2 != length) {
                                break;
                                break;
                            }
                            i2++;
                        } else {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((j2 & 255) < 128) {
                                    notifyRulerValueChange((eqa) objArr[(i2 << 3) + i4]);
                                }
                                j2 >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            } else if (i2 != length) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                cqaVar.clear();
                return;
            }
            return;
        }
        npa<gud> npaVar = this.N;
        oo3 oo3Var = null;
        int i5 = 1;
        if (npaVar == null) {
            npaVar = new npa<>(i, i5, oo3Var);
            this.N = npaVar;
        }
        npa<gud> npaVar2 = this.M;
        if (npaVar2 == null) {
            npaVar2 = new npa<>(i, i5, oo3Var);
            this.M = npaVar2;
        }
        npaVar.putAll(npaVar2);
        npaVar2.clear();
        gtb owner$ui_release = getLayoutNode().getOwner$ui_release();
        if (owner$ui_release != null && (snapshotObserver = owner$ui_release.getSnapshotObserver()) != null) {
            snapshotObserver.observeReads$ui_release(cfcVar, Z, new c(cfcVar, this));
        }
        if (cqaVar != null) {
            Object[] objArr2 = npaVar.b;
            float[] fArr = npaVar.c;
            long[] jArr2 = npaVar.a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i6 = 0;
                while (true) {
                    long j3 = jArr2[i6];
                    if ((((~j3) << 7) & j3 & j) != j) {
                        int i7 = 8 - ((~(i6 - length2)) >>> 31);
                        long j4 = j3;
                        for (int i8 = 0; i8 < i7; i8++) {
                            if ((j4 & 255) < 128) {
                                int i9 = (i6 << 3) + i8;
                                gud gudVar = (gud) objArr2[i9];
                                if (npaVar2.getOrDefault(gudVar, Float.NaN) != fArr[i9] && (eqaVarRemove = cqaVar.remove(gudVar)) != null) {
                                    notifyRulerValueChange(eqaVarRemove);
                                }
                            }
                            j4 >>= 8;
                        }
                        if (i7 != 8) {
                            break;
                        }
                        if (i6 != length2) {
                            break;
                        }
                        i6++;
                        j = -9187201950435737472L;
                    } else if (i6 != length2) {
                        break;
                        break;
                    } else {
                        i6++;
                        j = -9187201950435737472L;
                    }
                }
            }
        }
        Object[] objArr3 = npaVar2.b;
        long[] jArr3 = npaVar2.a;
        int length3 = jArr3.length - 2;
        if (length3 >= 0) {
            int i10 = 0;
            while (true) {
                long j5 = jArr3[i10];
                if ((((~j5) << c2) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length3)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((j5 & 255) < 128) {
                            gud gudVar2 = (gud) objArr3[(i10 << 3) + i12];
                            if (!npaVar.contains(gudVar2) && (parent = getParent()) != null) {
                                parent.invalidateChildrenOfDefiningRuler(gudVar2);
                            }
                        }
                        j5 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                }
                if (i10 == length3) {
                    break;
                }
                i10++;
                c2 = 7;
            }
        }
        npaVar.clear();
    }

    private final b99 findAncestorRulerDefiner(gud gudVar) {
        b99 parent;
        b99 b99Var = this;
        while (true) {
            npa<gud> npaVar = b99Var.M;
            if ((npaVar != null && npaVar.contains(gudVar)) || (parent = b99Var.getParent()) == null) {
                return b99Var;
            }
            b99Var = parent;
        }
    }

    private final void invalidateChildrenOfDefiningRuler(gud gudVar) {
        cqa<gud, eqa<WeakReference<qj8>>> cqaVar = findAncestorRulerDefiner(gudVar).Q;
        eqa<WeakReference<qj8>> eqaVarRemove = cqaVar != null ? cqaVar.remove(gudVar) : null;
        if (eqaVarRemove != null) {
            notifyRulerValueChange(eqaVarRemove);
        }
    }

    private final boolean isLayoutNodeAncestor(qj8 qj8Var, qj8 qj8Var2) {
        if (qj8Var == qj8Var2) {
            return true;
        }
        qj8 parent$ui_release = qj8Var.getParent$ui_release();
        if (parent$ui_release != null) {
            return isLayoutNodeAncestor(parent$ui_release, qj8Var2);
        }
        return false;
    }

    public static /* synthetic */ void isLookingAhead$annotations() {
    }

    private final void notifyRulerValueChange(eqa<WeakReference<qj8>> eqaVar) {
        qj8 qj8Var;
        Object[] objArr = eqaVar.b;
        long[] jArr = eqaVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128 && (qj8Var = (qj8) ((WeakReference) objArr[(i << 3) + i3]).get()) != null) {
                        if (isLookingAhead()) {
                            qj8Var.requestLookaheadRelayout$ui_release(false);
                        } else {
                            qj8Var.requestRelayout$ui_release(false);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public abstract int calculateAlignmentLine(@dza pm pmVar);

    /* JADX WARN: Code duplicated, block: B:18:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0051 A[LOOP:0: B:9:0x001a->B:19:0x0051, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0054 A[EDGE_INSN: B:28:0x0054->B:20:0x0054 BREAK  A[LOOP:0: B:9:0x001a->B:19:0x0051], SYNTHETIC] */
    public final void captureRulers$ui_release(@k1b jy9 jy9Var) {
        if (jy9Var != null) {
            captureRulers(new cfc(jy9Var, this));
            return;
        }
        cqa<gud, eqa<WeakReference<qj8>>> cqaVar = this.Q;
        if (cqaVar != null) {
            Object[] objArr = cqaVar.c;
            long[] jArr = cqaVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                notifyRulerValueChange((eqa) objArr[(i << 3) + i3]);
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
        cqa<gud, eqa<WeakReference<qj8>>> cqaVar2 = this.Q;
        if (cqaVar2 != null) {
            cqaVar2.clear();
        }
        npa<gud> npaVar = this.M;
        if (npaVar != null) {
            npaVar.clear();
        }
    }

    public final float findRulerValue(@dza gud gudVar, float f) {
        if (this.H) {
            return f;
        }
        b99 b99Var = this;
        while (true) {
            npa<gud> npaVar = b99Var.M;
            float orDefault = npaVar != null ? npaVar.getOrDefault(gudVar, Float.NaN) : Float.NaN;
            if (!Float.isNaN(orDefault)) {
                b99Var.addRulerReader(getLayoutNode(), gudVar);
                return gudVar.calculateCoordinate$ui_release(orDefault, b99Var.getCoordinates(), getCoordinates());
            }
            b99 parent = b99Var.getParent();
            if (parent == null) {
                b99Var.addRulerReader(getLayoutNode(), gudVar);
                return f;
            }
            b99Var = parent;
        }
    }

    @Override // defpackage.oy9
    public final int get(@dza pm pmVar) {
        int iCalculateAlignmentLine;
        if (getHasMeasureResult() && (iCalculateAlignmentLine = calculateAlignmentLine(pmVar)) != Integer.MIN_VALUE) {
            return iCalculateAlignmentLine + (pmVar instanceof hdh ? gu7.m2079getXimpl(a()) : gu7.m2080getYimpl(a()));
        }
        return Integer.MIN_VALUE;
    }

    @dza
    public abstract um getAlignmentLinesOwner();

    @k1b
    public abstract b99 getChild();

    @dza
    public abstract ri8 getCoordinates();

    public abstract boolean getHasMeasureResult();

    @Override // defpackage.ly9
    @dza
    public abstract qj8 getLayoutNode();

    @dza
    public abstract jy9 getMeasureResult$ui_release();

    @k1b
    public abstract b99 getParent();

    @dza
    public final t.a getPlacementScope() {
        return this.L;
    }

    /* JADX INFO: renamed from: getPosition-nOcc-ac, reason: not valid java name */
    public abstract long mo876getPositionnOccac();

    @dza
    public final hud getRulerScope() {
        hud hudVar = this.m;
        return hudVar == null ? new e() : hudVar;
    }

    public final void h(@dza nxa nxaVar) {
        tm alignmentLines;
        nxa wrapped$ui_release = nxaVar.getWrapped$ui_release();
        if (!t08.areEqual(wrapped$ui_release != null ? wrapped$ui_release.getLayoutNode() : null, nxaVar.getLayoutNode())) {
            nxaVar.getAlignmentLinesOwner().getAlignmentLines().onAlignmentsChanged();
            return;
        }
        um parentAlignmentLinesOwner = nxaVar.getAlignmentLinesOwner().getParentAlignmentLinesOwner();
        if (parentAlignmentLinesOwner == null || (alignmentLines = parentAlignmentLinesOwner.getAlignmentLines()) == null) {
            return;
        }
        alignmentLines.onAlignmentsChanged();
    }

    @Override // defpackage.n08
    public boolean isLookingAhead() {
        return false;
    }

    @Override // defpackage.tja
    public boolean isPlacedUnderMotionFrameOfReference() {
        return this.C;
    }

    public final boolean isPlacingForAlignment$ui_release() {
        return this.H;
    }

    public final boolean isShallowPlacing$ui_release() {
        return this.F;
    }

    @Override // androidx.compose.ui.layout.n
    @dza
    public jy9 layout(int i, int i2, @dza Map<pm, Integer> map, @k1b gm6<? super hud, u1h> gm6Var, @dza gm6<? super t.a, u1h> gm6Var2) {
        if (!((i & (-16777216)) == 0 && ((-16777216) & i2) == 0)) {
            op7.throwIllegalStateException("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new d(i, i2, map, gm6Var, gm6Var2, this);
    }

    public final void provideRelativeRulerValue(@dza gud gudVar, float f) {
        npa<gud> npaVar = this.M;
        if (npaVar == null) {
            npaVar = new npa<>(0, 1, null);
            this.M = npaVar;
        }
        if (getLayoutDirection() != ti8.Ltr) {
            f = getWidth() - f;
        }
        npaVar.set(gudVar, f);
    }

    public final void provideRulerValue(@dza gud gudVar, float f) {
        npa<gud> npaVar = this.M;
        if (npaVar == null) {
            npaVar = new npa<>(0, 1, null);
            this.M = npaVar;
        }
        npaVar.set(gudVar, f);
    }

    public abstract void replace$ui_release();

    @Override // defpackage.tja
    public void setPlacedUnderMotionFrameOfReference(boolean z) {
        this.C = z;
    }

    public final void setPlacingForAlignment$ui_release(boolean z) {
        this.H = z;
    }

    public final void setShallowPlacing$ui_release(boolean z) {
        this.F = z;
    }
}
