package defpackage;

import com.blankj.utilcode.util.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 5 SlotTable.kt\nandroidx/compose/runtime/SlotTableKt\n+ 6 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 7 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,4151:1\n158#1,8:4237\n174#1,5:4245\n180#1,3:4257\n1#2:4152\n1#2:4256\n4551#3,7:4153\n4551#3,7:4160\n4551#3,7:4167\n4551#3,7:4187\n4551#3,7:4194\n4551#3,7:4208\n4551#3,7:4215\n4551#3,7:4222\n33#4,7:4174\n33#4,7:4201\n33#4,7:4230\n50#4,7:4260\n50#4,7:4267\n33#4,7:4278\n33#4,7:4285\n33#4,7:4293\n33#4,7:4300\n50#4,7:4307\n50#4,7:4314\n50#4,7:4321\n50#4,7:4328\n50#4,7:4335\n50#4,7:4342\n50#4,7:4349\n50#4,7:4356\n50#4,7:4363\n50#4,7:4370\n50#4,7:4377\n33#4,7:4388\n33#4,7:4395\n4018#5,6:4181\n89#6:4229\n33#7,6:4250\n33#7,4:4274\n38#7:4292\n33#7,4:4384\n38#7:4402\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n*L\n357#1:4237,8\n394#1:4245,5\n394#1:4257,3\n394#1:4256\n203#1:4153,7\n204#1:4160,7\n220#1:4167,7\n233#1:4187,7\n244#1:4194,7\n264#1:4208,7\n265#1:4215,7\n277#1:4222,7\n221#1:4174,7\n245#1:4201,7\n306#1:4230,7\n513#1:4260,7\n520#1:4267,7\n529#1:4278,7\n532#1:4285,7\n555#1:4293,7\n558#1:4300,7\n451#1:4307,7\n456#1:4314,7\n459#1:4321,7\n465#1:4328,7\n468#1:4335,7\n472#1:4342,7\n478#1:4349,7\n482#1:4356,7\n491#1:4363,7\n496#1:4370,7\n501#1:4377,7\n541#1:4388,7\n544#1:4395,7\n224#1:4181,6\n280#1:4229\n396#1:4250,6\n527#1:4274,4\n527#1:4292\n538#1:4384,4\n538#1:4402\n*E\n"})
public final class d5f implements ln2, Iterable<mn2>, cc8 {
    public static final int L = 8;

    @k1b
    public HashMap<ao, dz6> F;

    @k1b
    public soa<toa> H;
    public int b;
    public int d;
    public int e;
    public boolean f;
    public int m;

    @dza
    public int[] a = new int[0];

    @dza
    public Object[] c = new Object[0];

    @dza
    public ArrayList<ao> C = new ArrayList<>();

    private final List<Integer> dataIndexes() {
        return f5f.dataAnchors(this.a, this.b * 5);
    }

    private final int emitGroup(StringBuilder sb, int i, int i2) {
        String sourceInformation;
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(' ');
        }
        sb.append("Group(");
        sb.append(i);
        sb.append(wja.d);
        dz6 dz6VarSourceInformationOf = sourceInformationOf(i);
        if (dz6VarSourceInformationOf != null && (sourceInformation = dz6VarSourceInformationOf.getSourceInformation()) != null && (ulf.startsWith$default(sourceInformation, "C(", false, 2, null) || ulf.startsWith$default(sourceInformation, "CC(", false, 2, null))) {
            int iIndexOf$default = zlf.indexOf$default((CharSequence) sourceInformation, wja.c, 0, false, 6, (Object) null) + 1;
            int iIndexOf$default2 = zlf.indexOf$default((CharSequence) sourceInformation, ')', 0, false, 6, (Object) null);
            sb.append(f.z);
            String strSubstring = sourceInformation.substring(iIndexOf$default, iIndexOf$default2);
            t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(strSubstring);
            sb.append("()");
        }
        sb.append(" key=");
        sb.append(f5f.key(this.a, i));
        int iGroupSize = f5f.groupSize(this.a, i);
        sb.append(", nodes=");
        sb.append(f5f.nodeCount(this.a, i));
        sb.append(", size=");
        sb.append(iGroupSize);
        if (f5f.hasMark(this.a, i)) {
            sb.append(", mark");
        }
        if (f5f.containsMark(this.a, i)) {
            sb.append(", contains mark");
        }
        int iEmitGroup$dataIndex = emitGroup$dataIndex(this, i);
        int iEmitGroup = i + 1;
        int iEmitGroup$dataIndex2 = emitGroup$dataIndex(this, iEmitGroup);
        if (iEmitGroup$dataIndex < 0 || iEmitGroup$dataIndex > iEmitGroup$dataIndex2 || iEmitGroup$dataIndex2 > this.d) {
            sb.append(", *invalid data offsets " + iEmitGroup$dataIndex + '-' + iEmitGroup$dataIndex2 + '*');
        } else {
            if (f5f.hasObjectKey(this.a, i)) {
                sb.append(" objectKey=" + f5f.summarize(String.valueOf(this.c[f5f.objectKeyIndex(this.a, i)]), 10));
            }
            if (f5f.isNode(this.a, i)) {
                sb.append(" node=" + f5f.summarize(String.valueOf(this.c[f5f.nodeIndex(this.a, i)]), 10));
            }
            if (f5f.hasAux(this.a, i)) {
                sb.append(" aux=" + f5f.summarize(String.valueOf(this.c[f5f.auxIndex(this.a, i)]), 10));
            }
            int iSlotAnchor = f5f.slotAnchor(this.a, i);
            if (iSlotAnchor < iEmitGroup$dataIndex2) {
                sb.append(", slots=[");
                sb.append(iSlotAnchor);
                sb.append(": ");
                for (int i4 = iSlotAnchor; i4 < iEmitGroup$dataIndex2; i4++) {
                    if (i4 != iSlotAnchor) {
                        sb.append(", ");
                    }
                    sb.append(f5f.summarize(String.valueOf(this.c[i4]), 10));
                }
                sb.append("]");
            }
        }
        sb.append('\n');
        int i5 = i + iGroupSize;
        while (iEmitGroup < i5) {
            iEmitGroup += emitGroup(sb, iEmitGroup, i2 + 1);
        }
        return iGroupSize;
    }

    private static final int emitGroup$dataIndex(d5f d5fVar, int i) {
        return i >= d5fVar.b ? d5fVar.d : f5f.dataAnchor(d5fVar.a, i);
    }

    private final nad findEffectiveRecomposeScope(int i) {
        int iParentAnchor = i;
        while (iParentAnchor > 0) {
            for (Object obj : new wf3(this, iParentAnchor)) {
                if (obj instanceof nad) {
                    nad nadVar = (nad) obj;
                    if (nadVar.getUsed() && iParentAnchor != i) {
                        return nadVar;
                    }
                    nadVar.setForcedRecompose(true);
                }
            }
            iParentAnchor = f5f.parentAnchor(this.a, iParentAnchor);
        }
        return null;
    }

    private final List<Integer> groupSizes() {
        return f5f.groupSizes(this.a, this.b * 5);
    }

    private static final void invalidateGroupsWithKey$lambda$20$scanGroup(c5f c5fVar, toa toaVar, List<ao> list, gdd.a aVar, d5f d5fVar, List<nad> list2) {
        nad nadVarFindEffectiveRecomposeScope;
        int groupKey = c5fVar.getGroupKey();
        if (!toaVar.contains(groupKey)) {
            c5fVar.startGroup();
            while (!c5fVar.isGroupEnd()) {
                invalidateGroupsWithKey$lambda$20$scanGroup(c5fVar, toaVar, list, aVar, d5fVar, list2);
            }
            c5fVar.endGroup();
            return;
        }
        if (groupKey != -3) {
            list.add(c5f.anchor$default(c5fVar, 0, 1, null));
        }
        if (aVar.a) {
            nad nadVarFindEffectiveRecomposeScope2 = d5fVar.findEffectiveRecomposeScope(c5fVar.getCurrentGroup());
            if (nadVarFindEffectiveRecomposeScope2 != null) {
                list2.add(nadVarFindEffectiveRecomposeScope2);
                ao anchor = nadVarFindEffectiveRecomposeScope2.getAnchor();
                if (anchor != null && anchor.getLocation$runtime_release() == c5fVar.getCurrentGroup() && (nadVarFindEffectiveRecomposeScope = d5fVar.findEffectiveRecomposeScope(c5fVar.getParent())) != null) {
                    list2.add(nadVarFindEffectiveRecomposeScope);
                }
            } else {
                aVar.a = false;
                list2.clear();
            }
        }
        c5fVar.skipGroup();
    }

    private final List<Integer> keys() {
        return f5f.keys(this.a, this.b * 5);
    }

    private final List<Integer> nodes() {
        return f5f.nodeCounts(this.a, this.b * 5);
    }

    private final List<Integer> parentIndexes() {
        return f5f.parentAnchors(this.a, this.b * 5);
    }

    private final ao tryAnchor(int i) {
        int i2;
        if (this.f) {
            qm2.composeImmediateRuntimeError("use active SlotWriter to crate an anchor for location instead");
        }
        if (i < 0 || i >= (i2 = this.b)) {
            return null;
        }
        return f5f.find(this.C, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8 */
    private static final int verifyWellFormed$validateGroup(gdd.f fVar, d5f d5fVar, int i, int i2) {
        int i3 = fVar.a;
        int i4 = i3 + 1;
        fVar.a = i4;
        int iParentAnchor = f5f.parentAnchor(d5fVar.a, i3);
        if ((iParentAnchor == i) == false) {
            gqc.throwIllegalStateException("Invalid parent index detected at " + i3 + ", expected parent index to be " + i + " found " + iParentAnchor);
        }
        int iGroupSize = f5f.groupSize(d5fVar.a, i3) + i3;
        if ((iGroupSize <= d5fVar.b) == false) {
            gqc.throwIllegalStateException("A group extends past the end of the table at " + i3);
        }
        if ((iGroupSize <= i2) == false) {
            gqc.throwIllegalStateException("A group extends past its parent group at " + i3);
        }
        int iDataAnchor = f5f.dataAnchor(d5fVar.a, i3);
        int iDataAnchor2 = i3 >= d5fVar.b - 1 ? d5fVar.d : f5f.dataAnchor(d5fVar.a, i4);
        if ((iDataAnchor2 <= d5fVar.c.length) == false) {
            gqc.throwIllegalStateException("Slots for " + i3 + " extend past the end of the slot table");
        }
        if ((iDataAnchor <= iDataAnchor2) == false) {
            gqc.throwIllegalStateException("Invalid data anchor at " + i3);
        }
        if ((f5f.slotAnchor(d5fVar.a, i3) <= iDataAnchor2) == false) {
            gqc.throwIllegalStateException("Slots start out of range at " + i3);
        }
        if ((iDataAnchor2 - iDataAnchor >= ((f5f.isNode(d5fVar.a, i3) ? 1 : 0) + (f5f.hasObjectKey(d5fVar.a, i3) ? 1 : 0)) + (f5f.hasAux(d5fVar.a, i3) ? 1 : 0)) == false) {
            gqc.throwIllegalStateException("Not enough slots added for group " + i3);
        }
        boolean zIsNode = f5f.isNode(d5fVar.a, i3);
        if (((zIsNode && d5fVar.c[f5f.nodeIndex(d5fVar.a, i3)] == null) ? false : true) == false) {
            gqc.throwIllegalStateException("No node recorded for a node group at " + i3);
        }
        int iVerifyWellFormed$validateGroup = 0;
        while (fVar.a < iGroupSize) {
            iVerifyWellFormed$validateGroup += verifyWellFormed$validateGroup(fVar, d5fVar, i3, iGroupSize);
        }
        int iNodeCount = f5f.nodeCount(d5fVar.a, i3);
        int iGroupSize2 = f5f.groupSize(d5fVar.a, i3);
        if ((iNodeCount == iVerifyWellFormed$validateGroup) == false) {
            gqc.throwIllegalStateException("Incorrect node count detected at " + i3 + ", expected " + iNodeCount + ", received " + iVerifyWellFormed$validateGroup);
        }
        int i5 = fVar.a - i3;
        if ((iGroupSize2 == i5) == false) {
            gqc.throwIllegalStateException("Incorrect slot count detected at " + i3 + ", expected " + iGroupSize2 + ", received " + i5);
        }
        if (f5f.containsAnyMark(d5fVar.a, i3)) {
            if (!(i3 <= 0 || f5f.containsMark(d5fVar.a, i))) {
                gqc.throwIllegalStateException("Expected group " + i + " to record it contains a mark because " + i3 + " does");
            }
        }
        if (zIsNode) {
            return 1;
        }
        return iVerifyWellFormed$validateGroup;
    }

    private static final void verifyWellFormed$verifySourceGroup(d5f d5fVar, dz6 dz6Var) {
        ArrayList<Object> groups = dz6Var.getGroups();
        if (groups != null) {
            int size = groups.size();
            for (int i = 0; i < size; i++) {
                Object obj = groups.get(i);
                if (obj instanceof ao) {
                    ao aoVar = (ao) obj;
                    if (!aoVar.getValid()) {
                        gqc.throwIllegalArgumentException("Source map contains invalid anchor");
                    }
                    if (!d5fVar.ownsAnchor(aoVar)) {
                        gqc.throwIllegalArgumentException("Source map anchor is not owned by the slot table");
                    }
                } else if (obj instanceof dz6) {
                    verifyWellFormed$verifySourceGroup(d5fVar, (dz6) obj);
                }
            }
        }
    }

    @dza
    public final ao anchor(int i) {
        if (this.f) {
            qm2.composeImmediateRuntimeError("use active SlotWriter to create an anchor location instead");
        }
        boolean z = false;
        if (i >= 0 && i < this.b) {
            z = true;
        }
        if (!z) {
            gqc.throwIllegalArgumentException("Parameter index is out of range");
        }
        ArrayList<ao> arrayList = this.C;
        int iSearch = f5f.search(arrayList, i, this.b);
        if (iSearch >= 0) {
            return arrayList.get(iSearch);
        }
        ao aoVar = new ao(i);
        arrayList.add(-(iSearch + 1), aoVar);
        return aoVar;
    }

    public final int anchorIndex(@dza ao aoVar) {
        if (this.f) {
            qm2.composeImmediateRuntimeError("Use active SlotWriter to determine anchor location instead");
        }
        if (!aoVar.getValid()) {
            gqc.throwIllegalArgumentException("Anchor refers to a group that was removed");
        }
        return aoVar.getLocation$runtime_release();
    }

    public final void close$runtime_release(@dza c5f c5fVar, @k1b HashMap<ao, dz6> map) {
        if (!(c5fVar.getTable$runtime_release() == this && this.e > 0)) {
            qm2.composeImmediateRuntimeError("Unexpected reader close()");
        }
        this.e--;
        if (map != null) {
            synchronized (this) {
                try {
                    HashMap<ao, dz6> map2 = this.F;
                    if (map2 != null) {
                        map2.putAll(map);
                    } else {
                        this.F = map;
                    }
                    u1h u1hVar = u1h.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void collectCalledByInformation() {
        this.H = new soa<>(0, 1, null);
    }

    public final void collectSourceInformation() {
        this.F = new HashMap<>();
    }

    public final boolean containsMark() {
        return this.b > 0 && f5f.containsMark(this.a, 0);
    }

    @Override // defpackage.ln2
    @k1b
    public mn2 find(@dza Object obj) {
        return new e5f(this, 0, 0, 4, null).find(obj);
    }

    @dza
    public final ArrayList<ao> getAnchors$runtime_release() {
        return this.C;
    }

    @k1b
    public final soa<toa> getCalledByMap$runtime_release() {
        return this.H;
    }

    @Override // defpackage.ln2
    @dza
    public Iterable<mn2> getCompositionGroups() {
        return this;
    }

    @dza
    public final int[] getGroups() {
        return this.a;
    }

    public final int getGroupsSize() {
        return this.b;
    }

    @dza
    public final Object[] getSlots() {
        return this.c;
    }

    public final int getSlotsSize() {
        return this.d;
    }

    @k1b
    public final HashMap<ao, dz6> getSourceInformationMap$runtime_release() {
        return this.F;
    }

    public final int getVersion$runtime_release() {
        return this.m;
    }

    public final boolean getWriter$runtime_release() {
        return this.f;
    }

    public final boolean groupContainsAnchor(int i, @dza ao aoVar) {
        if (this.f) {
            qm2.composeImmediateRuntimeError("Writer is active");
        }
        if (!(i >= 0 && i < this.b)) {
            qm2.composeImmediateRuntimeError("Invalid group index");
        }
        if (ownsAnchor(aoVar)) {
            int iGroupSize = f5f.groupSize(this.a, i) + i;
            int location$runtime_release = aoVar.getLocation$runtime_release();
            if (i <= location$runtime_release && location$runtime_release < iGroupSize) {
                return true;
            }
        }
        return false;
    }

    @k1b
    public final List<nad> invalidateGroupsWithKey$runtime_release(int i) {
        toa toaVar;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        gdd.a aVar = new gdd.a();
        aVar.a = true;
        toa toaVar2 = new toa(0, 1, null);
        toaVar2.add(i);
        toaVar2.add(-3);
        soa<toa> soaVar = this.H;
        if (soaVar != null && (toaVar = soaVar.get(i)) != null) {
            toaVar2.addAll(toaVar);
        }
        c5f c5fVarOpenReader = openReader();
        try {
            invalidateGroupsWithKey$lambda$20$scanGroup(c5fVarOpenReader, toaVar2, arrayList, aVar, this, arrayList2);
            u1h u1hVar = u1h.a;
            c5fVarOpenReader.close();
            g5f g5fVarOpenWriter = openWriter();
            try {
                g5fVarOpenWriter.startGroup();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ao aoVar = (ao) arrayList.get(i2);
                    if (aoVar.toIndexFor(g5fVarOpenWriter) >= g5fVarOpenWriter.getCurrentGroup()) {
                        g5fVarOpenWriter.seek(aoVar);
                        g5fVarOpenWriter.bashCurrentGroup();
                    }
                }
                g5fVarOpenWriter.skipToGroupEnd();
                g5fVarOpenWriter.endGroup();
                g5fVarOpenWriter.close(true);
                if (aVar.a) {
                    return arrayList2;
                }
                return null;
            } catch (Throwable th) {
                g5fVarOpenWriter.close(false);
                throw th;
            }
        } catch (Throwable th2) {
            c5fVarOpenReader.close();
            throw th2;
        }
    }

    @Override // defpackage.ln2
    public boolean isEmpty() {
        return this.b == 0;
    }

    @Override // java.lang.Iterable
    @dza
    public Iterator<mn2> iterator() {
        return new bz6(this, 0, this.b);
    }

    @dza
    public final c5f openReader() {
        if (this.f) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.e++;
        return new c5f(this);
    }

    @dza
    public final g5f openWriter() {
        if (this.f) {
            qm2.composeImmediateRuntimeError("Cannot start a writer when another writer is pending");
        }
        if (!(this.e <= 0)) {
            qm2.composeImmediateRuntimeError("Cannot start a writer when a reader is pending");
        }
        this.f = true;
        this.m++;
        return new g5f(this);
    }

    public final boolean ownsAnchor(@dza ao aoVar) {
        int iSearch;
        return aoVar.getValid() && (iSearch = f5f.search(this.C, aoVar.getLocation$runtime_release(), this.b)) >= 0 && t08.areEqual(this.C.get(iSearch), aoVar);
    }

    public final <T> T read(@dza gm6<? super c5f, ? extends T> gm6Var) {
        c5f c5fVarOpenReader = openReader();
        try {
            return gm6Var.invoke(c5fVarOpenReader);
        } finally {
            wp7.finallyStart(1);
            c5fVarOpenReader.close();
            wp7.finallyEnd(1);
        }
    }

    public final void setAnchors$runtime_release(@dza ArrayList<ao> arrayList) {
        this.C = arrayList;
    }

    public final void setCalledByMap$runtime_release(@k1b soa<toa> soaVar) {
        this.H = soaVar;
    }

    public final void setSourceInformationMap$runtime_release(@k1b HashMap<ao, dz6> map) {
        this.F = map;
    }

    public final void setTo$runtime_release(@dza int[] iArr, int i, @dza Object[] objArr, int i2, @dza ArrayList<ao> arrayList, @k1b HashMap<ao, dz6> map, @k1b soa<toa> soaVar) {
        this.a = iArr;
        this.b = i;
        this.c = objArr;
        this.d = i2;
        this.C = arrayList;
        this.F = map;
        this.H = soaVar;
    }

    public final void setVersion$runtime_release(int i) {
        this.m = i;
    }

    @k1b
    public final Object slot$runtime_release(int i, int i2) {
        int iSlotAnchor = f5f.slotAnchor(this.a, i);
        int i3 = i + 1;
        return (i2 < 0 || i2 >= (i3 < this.b ? f5f.dataAnchor(this.a, i3) : this.c.length) - iSlotAnchor) ? jm2.a.getEmpty() : this.c[iSlotAnchor + i2];
    }

    @dza
    public final List<Object> slotsOf$runtime_release(int i) {
        int iDataAnchor = f5f.dataAnchor(this.a, i);
        int i2 = i + 1;
        return a80.toList(this.c).subList(iDataAnchor, i2 < this.b ? f5f.dataAnchor(this.a, i2) : this.c.length);
    }

    @k1b
    public final dz6 sourceInformationOf(int i) {
        ao aoVarTryAnchor;
        HashMap<ao, dz6> map = this.F;
        if (map == null || (aoVarTryAnchor = tryAnchor(i)) == null) {
            return null;
        }
        return map.get(aoVarTryAnchor);
    }

    @dza
    public final String toDebugString() {
        if (this.f) {
            return super.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append('\n');
        int i = this.b;
        if (i > 0) {
            int iEmitGroup = 0;
            while (iEmitGroup < i) {
                iEmitGroup += emitGroup(sb, iEmitGroup, 0);
            }
        } else {
            sb.append("<EMPTY>");
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final void verifyWellFormed() {
        int i;
        int i2;
        gdd.f fVar = new gdd.f();
        int i3 = -1;
        if (this.b > 0) {
            while (true) {
                i = fVar.a;
                i2 = this.b;
                if (i >= i2) {
                    break;
                } else {
                    verifyWellFormed$validateGroup(fVar, this, -1, i + f5f.groupSize(this.a, i));
                }
            }
            if (!(i == i2)) {
                gqc.throwIllegalStateException("Incomplete group at root " + fVar.a + " expected to be " + this.b);
            }
        }
        int length = this.c.length;
        for (int i4 = this.d; i4 < length; i4++) {
            if (!(this.c[i4] == null)) {
                gqc.throwIllegalStateException("Non null value in the slot gap at index " + i4);
            }
        }
        ArrayList<ao> arrayList = this.C;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            int indexFor = arrayList.get(i5).toIndexFor(this);
            if (!(indexFor >= 0 && indexFor <= this.b)) {
                gqc.throwIllegalArgumentException("Invalid anchor, location out of bound");
            }
            if (!(i3 < indexFor)) {
                gqc.throwIllegalArgumentException("Anchor is out of order");
            }
            i5++;
            i3 = indexFor;
        }
        HashMap<ao, dz6> map = this.F;
        if (map != null) {
            for (Map.Entry<ao, dz6> entry : map.entrySet()) {
                ao key = entry.getKey();
                dz6 value = entry.getValue();
                if (!key.getValid()) {
                    gqc.throwIllegalArgumentException("Source map contains invalid anchor");
                }
                if (!ownsAnchor(key)) {
                    gqc.throwIllegalArgumentException("Source map anchor is not owned by the slot table");
                }
                verifyWellFormed$verifySourceGroup(this, value);
            }
        }
    }

    public final <T> T write(@dza gm6<? super g5f, ? extends T> gm6Var) {
        g5f g5fVarOpenWriter = openWriter();
        int i = 1;
        char c = 1;
        boolean z = true;
        char c2 = 1;
        char c3 = 1;
        try {
            T tInvoke = gm6Var.invoke(g5fVarOpenWriter);
            wp7.finallyStart(c2 == true ? 1 : 0);
            char c4 = c == true ? 1 : 0;
            return tInvoke;
        } finally {
            wp7.finallyStart(i);
            g5fVarOpenWriter.close(false);
            wp7.finallyEnd(c3 == true ? 1 : 0);
        }
    }

    public final void close$runtime_release(@dza g5f g5fVar, @dza int[] iArr, int i, @dza Object[] objArr, int i2, @dza ArrayList<ao> arrayList, @k1b HashMap<ao, dz6> map, @k1b soa<toa> soaVar) {
        if (!(g5fVar.getTable$runtime_release() == this && this.f)) {
            gqc.throwIllegalArgumentException("Unexpected writer close()");
        }
        this.f = false;
        setTo$runtime_release(iArr, i, objArr, i2, arrayList, map, soaVar);
    }
}
