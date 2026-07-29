package defpackage;

import androidx.recyclerview.widget.DiffUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class rq0 extends mr0<qq0> {
    public final HashSet<Integer> I;

    /* JADX WARN: Multi-variable type inference failed */
    public rq0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ int collapse$default(rq0 rq0Var, int i, boolean z, boolean z2, Object obj, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: collapse");
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        if ((i2 & 8) != 0) {
            obj = null;
        }
        return rq0Var.collapse(i, z, z2, obj);
    }

    public static /* synthetic */ int collapseAndChild$default(rq0 rq0Var, int i, boolean z, boolean z2, Object obj, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: collapseAndChild");
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        if ((i2 & 8) != 0) {
            obj = null;
        }
        return rq0Var.collapseAndChild(i, z, z2, obj);
    }

    public static /* synthetic */ int expand$default(rq0 rq0Var, int i, boolean z, boolean z2, Object obj, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expand");
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        if ((i2 & 8) != 0) {
            obj = null;
        }
        return rq0Var.expand(i, z, z2, obj);
    }

    public static /* synthetic */ int expandAndChild$default(rq0 rq0Var, int i, boolean z, boolean z2, Object obj, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expandAndChild");
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        if ((i2 & 8) != 0) {
            obj = null;
        }
        return rq0Var.expandAndChild(i, z, z2, obj);
    }

    public static /* synthetic */ void expandAndCollapseOther$default(rq0 rq0Var, int i, boolean z, boolean z2, boolean z3, boolean z4, Object obj, Object obj2, int i2, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expandAndCollapseOther");
        }
        rq0Var.expandAndCollapseOther(i, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? true : z2, (i2 & 8) != 0 ? true : z3, (i2 & 16) == 0 ? z4 : true, (i2 & 32) != 0 ? null : obj, (i2 & 64) == 0 ? obj2 : null);
    }

    public static /* synthetic */ int expandOrCollapse$default(rq0 rq0Var, int i, boolean z, boolean z2, Object obj, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expandOrCollapse");
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        if ((i2 & 8) != 0) {
            obj = null;
        }
        return rq0Var.expandOrCollapse(i, z, z2, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<qq0> flatData(Collection<? extends qq0> collection, Boolean bool) {
        qq0 footerNode;
        List<qq0> childNode;
        ArrayList arrayList = new ArrayList();
        for (qq0 qq0Var : collection) {
            arrayList.add(qq0Var);
            if (qq0Var instanceof fp0) {
                if ((t08.areEqual(bool, Boolean.TRUE) || ((fp0) qq0Var).isExpanded()) && (childNode = qq0Var.getChildNode()) != null && !childNode.isEmpty()) {
                    arrayList.addAll(flatData(childNode, bool));
                }
                if (bool != null) {
                    ((fp0) qq0Var).setExpanded(bool.booleanValue());
                }
            } else {
                List<qq0> childNode2 = qq0Var.getChildNode();
                if (childNode2 != null && !childNode2.isEmpty()) {
                    arrayList.addAll(flatData(childNode2, bool));
                }
            }
            if ((qq0Var instanceof pxa) && (footerNode = ((pxa) qq0Var).getFooterNode()) != null) {
                arrayList.add(footerNode);
            }
        }
        return arrayList;
    }

    private final int removeChildAt(int i) {
        qq0 qq0Var;
        List<qq0> childNode;
        if (i >= getData().size() || (childNode = (qq0Var = getData().get(i)).getChildNode()) == null || childNode.isEmpty()) {
            return 0;
        }
        if (!(qq0Var instanceof fp0)) {
            List<qq0> childNode2 = qq0Var.getChildNode();
            if (childNode2 == null) {
                t08.throwNpe();
            }
            List listY = y(this, childNode2, null, 2, null);
            getData().removeAll(listY);
            return listY.size();
        }
        if (!((fp0) qq0Var).isExpanded()) {
            return 0;
        }
        List<qq0> childNode3 = qq0Var.getChildNode();
        if (childNode3 == null) {
            t08.throwNpe();
        }
        List listY2 = y(this, childNode3, null, 2, null);
        getData().removeAll(listY2);
        return listY2.size();
    }

    private final int removeNodesAt(int i) {
        if (i >= getData().size()) {
            return 0;
        }
        int iRemoveChildAt = removeChildAt(i);
        getData().remove(i);
        int i2 = iRemoveChildAt + 1;
        Object obj = (qq0) getData().get(i);
        if (!(obj instanceof pxa) || ((pxa) obj).getFooterNode() == null) {
            return i2;
        }
        getData().remove(i);
        return iRemoveChildAt + 2;
    }

    public static /* synthetic */ int w(rq0 rq0Var, int i, boolean z, boolean z2, boolean z3, Object obj, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: collapse");
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        boolean z4 = z;
        boolean z5 = (i2 & 4) != 0 ? true : z2;
        boolean z6 = (i2 & 8) != 0 ? true : z3;
        if ((i2 & 16) != 0) {
            obj = null;
        }
        return rq0Var.collapse(i, z4, z5, z6, obj);
    }

    public static /* synthetic */ int x(rq0 rq0Var, int i, boolean z, boolean z2, boolean z3, Object obj, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expand");
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        boolean z4 = z;
        boolean z5 = (i2 & 4) != 0 ? true : z2;
        boolean z6 = (i2 & 8) != 0 ? true : z3;
        if ((i2 & 16) != 0) {
            obj = null;
        }
        return rq0Var.expand(i, z4, z5, z6, obj);
    }

    public static /* synthetic */ List y(rq0 rq0Var, Collection collection, Boolean bool, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: flatData");
        }
        if ((i & 2) != 0) {
            bool = null;
        }
        return rq0Var.flatData(collection, bool);
    }

    public final void addFooterNodeProvider(@dza sq0 sq0Var) {
        t08.checkParameterIsNotNull(sq0Var, "provider");
        addFullSpanNodeProvider(sq0Var);
    }

    public final void addFullSpanNodeProvider(@dza sq0 sq0Var) {
        t08.checkParameterIsNotNull(sq0Var, "provider");
        this.I.add(Integer.valueOf(sq0Var.getItemViewType()));
        addItemProvider(sq0Var);
    }

    @Override // defpackage.mr0
    public void addItemProvider(@dza np0<qq0> np0Var) {
        t08.checkParameterIsNotNull(np0Var, "provider");
        if (!(np0Var instanceof sq0)) {
            throw new IllegalStateException("Please add BaseNodeProvider, no BaseItemProvider!");
        }
        super.addItemProvider(np0Var);
    }

    public final void addNodeProvider(@dza sq0 sq0Var) {
        t08.checkParameterIsNotNull(sq0Var, "provider");
        addItemProvider(sq0Var);
    }

    @gb8
    public final int collapse(@nu7(from = 0) int i) {
        return collapse$default(this, i, false, false, null, 14, null);
    }

    @gb8
    public final int collapseAndChild(@nu7(from = 0) int i) {
        return collapseAndChild$default(this, i, false, false, null, 14, null);
    }

    @gb8
    public final int expand(@nu7(from = 0) int i) {
        return expand$default(this, i, false, false, null, 14, null);
    }

    @gb8
    public final int expandAndChild(@nu7(from = 0) int i) {
        return expandAndChild$default(this, i, false, false, null, 14, null);
    }

    @gb8
    public final void expandAndCollapseOther(@nu7(from = 0) int i) {
        expandAndCollapseOther$default(this, i, false, false, false, false, null, null, 126, null);
    }

    @gb8
    public final int expandOrCollapse(@nu7(from = 0) int i) {
        return expandOrCollapse$default(this, i, false, false, null, 14, null);
    }

    public final int findParentNode(@dza qq0 qq0Var) {
        t08.checkParameterIsNotNull(qq0Var, "node");
        int iIndexOf = getData().indexOf(qq0Var);
        if (iIndexOf != -1 && iIndexOf != 0) {
            for (int i = iIndexOf - 1; i >= 0; i--) {
                List<qq0> childNode = getData().get(i).getChildNode();
                if (childNode != null && childNode.contains(qq0Var)) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override // defpackage.nr0
    public boolean j(int i) {
        return super.j(i) || this.I.contains(Integer.valueOf(i));
    }

    public final void nodeAddData(@dza qq0 qq0Var, @dza qq0 qq0Var2) {
        t08.checkParameterIsNotNull(qq0Var, "parentNode");
        t08.checkParameterIsNotNull(qq0Var2, "data");
        List<qq0> childNode = qq0Var.getChildNode();
        if (childNode != null) {
            childNode.add(qq0Var2);
            if (!(qq0Var instanceof fp0) || ((fp0) qq0Var).isExpanded()) {
                addData(getData().indexOf(qq0Var) + childNode.size(), qq0Var2);
            }
        }
    }

    public final void nodeRemoveData(@dza qq0 qq0Var, int i) {
        t08.checkParameterIsNotNull(qq0Var, "parentNode");
        List<qq0> childNode = qq0Var.getChildNode();
        if (childNode == null || i >= childNode.size()) {
            return;
        }
        if ((qq0Var instanceof fp0) && !((fp0) qq0Var).isExpanded()) {
            childNode.remove(i);
        } else {
            remove(getData().indexOf(qq0Var) + 1 + i);
            childNode.remove(i);
        }
    }

    public final void nodeReplaceChildData(@dza qq0 qq0Var, @dza Collection<? extends qq0> collection) {
        t08.checkParameterIsNotNull(qq0Var, "parentNode");
        t08.checkParameterIsNotNull(collection, "newData");
        List<qq0> childNode = qq0Var.getChildNode();
        if (childNode != null) {
            if ((qq0Var instanceof fp0) && !((fp0) qq0Var).isExpanded()) {
                childNode.clear();
                childNode.addAll(collection);
                return;
            }
            int iIndexOf = getData().indexOf(qq0Var);
            int iRemoveChildAt = removeChildAt(iIndexOf);
            childNode.clear();
            childNode.addAll(collection);
            List listY = y(this, collection, null, 2, null);
            int i = iIndexOf + 1;
            getData().addAll(i, listY);
            int headerLayoutCount = i + getHeaderLayoutCount();
            if (iRemoveChildAt == listY.size()) {
                notifyItemRangeChanged(headerLayoutCount, iRemoveChildAt);
            } else {
                notifyItemRangeRemoved(headerLayoutCount, iRemoveChildAt);
                notifyItemRangeInserted(headerLayoutCount, listY.size());
            }
        }
    }

    public final void nodeSetData(@dza qq0 qq0Var, int i, @dza qq0 qq0Var2) {
        t08.checkParameterIsNotNull(qq0Var, "parentNode");
        t08.checkParameterIsNotNull(qq0Var2, "data");
        List<qq0> childNode = qq0Var.getChildNode();
        if (childNode == null || i >= childNode.size()) {
            return;
        }
        if ((qq0Var instanceof fp0) && !((fp0) qq0Var).isExpanded()) {
            childNode.set(i, qq0Var2);
        } else {
            setData(getData().indexOf(qq0Var) + 1 + i, qq0Var2);
            childNode.set(i, qq0Var2);
        }
    }

    @Override // defpackage.nr0
    public void removeAt(int i) {
        notifyItemRangeRemoved(i + getHeaderLayoutCount(), removeNodesAt(i));
        b(0);
    }

    @Override // defpackage.nr0
    public void setDiffNewData(@k1b List<qq0> list) {
        if (hasEmptyView()) {
            setNewInstance(list);
        } else {
            super.setDiffNewData(y(this, list != null ? list : new ArrayList(), null, 2, null));
        }
    }

    @Override // defpackage.nr0
    public void setList(@k1b Collection<? extends qq0> collection) {
        if (collection == null) {
            collection = new ArrayList<>();
        }
        super.setList(y(this, collection, null, 2, null));
    }

    @Override // defpackage.nr0
    public void setNewInstance(@k1b List<qq0> list) {
        super.setNewInstance(y(this, list != null ? list : new ArrayList(), null, 2, null));
    }

    public /* synthetic */ rq0(List list, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : list);
    }

    @gb8
    public final int collapse(@nu7(from = 0) int i, boolean z) {
        return collapse$default(this, i, z, false, null, 12, null);
    }

    @gb8
    public final int collapseAndChild(@nu7(from = 0) int i, boolean z) {
        return collapseAndChild$default(this, i, z, false, null, 12, null);
    }

    @gb8
    public final int expand(@nu7(from = 0) int i, boolean z) {
        return expand$default(this, i, z, false, null, 12, null);
    }

    @gb8
    public final int expandAndChild(@nu7(from = 0) int i, boolean z) {
        return expandAndChild$default(this, i, z, false, null, 12, null);
    }

    @gb8
    public final void expandAndCollapseOther(@nu7(from = 0) int i, boolean z) {
        expandAndCollapseOther$default(this, i, z, false, false, false, null, null, 124, null);
    }

    @gb8
    public final int expandOrCollapse(@nu7(from = 0) int i, boolean z) {
        return expandOrCollapse$default(this, i, z, false, null, 12, null);
    }

    @Override // defpackage.nr0
    public void setData(int i, @dza qq0 qq0Var) {
        t08.checkParameterIsNotNull(qq0Var, "data");
        int iRemoveNodesAt = removeNodesAt(i);
        List listY = y(this, t82.arrayListOf(qq0Var), null, 2, null);
        getData().addAll(i, listY);
        if (iRemoveNodesAt == listY.size()) {
            notifyItemRangeChanged(i + getHeaderLayoutCount(), iRemoveNodesAt);
        } else {
            notifyItemRangeRemoved(getHeaderLayoutCount() + i, iRemoveNodesAt);
            notifyItemRangeInserted(i + getHeaderLayoutCount(), listY.size());
        }
    }

    public rq0(@k1b List<qq0> list) {
        super(null);
        this.I = new HashSet<>();
        List<qq0> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        getData().addAll(y(this, list2, null, 2, null));
    }

    @Override // defpackage.nr0
    public void addData(int i, @dza qq0 qq0Var) {
        t08.checkParameterIsNotNull(qq0Var, "data");
        addData(i, (Collection<? extends qq0>) t82.arrayListOf(qq0Var));
    }

    @gb8
    public final int collapse(@nu7(from = 0) int i, boolean z, boolean z2) {
        return collapse$default(this, i, z, z2, null, 8, null);
    }

    @gb8
    public final int collapseAndChild(@nu7(from = 0) int i, boolean z, boolean z2) {
        return collapseAndChild$default(this, i, z, z2, null, 8, null);
    }

    @gb8
    public final int expand(@nu7(from = 0) int i, boolean z, boolean z2) {
        return expand$default(this, i, z, z2, null, 8, null);
    }

    @gb8
    public final int expandAndChild(@nu7(from = 0) int i, boolean z, boolean z2) {
        return expandAndChild$default(this, i, z, z2, null, 8, null);
    }

    @gb8
    public final void expandAndCollapseOther(@nu7(from = 0) int i, boolean z, boolean z2) {
        expandAndCollapseOther$default(this, i, z, z2, false, false, null, null, 120, null);
    }

    @gb8
    public final int expandOrCollapse(@nu7(from = 0) int i, boolean z, boolean z2) {
        return expandOrCollapse$default(this, i, z, z2, null, 8, null);
    }

    private final int collapse(@nu7(from = 0) int i, boolean z, boolean z2, boolean z3, Object obj) {
        qq0 qq0Var = getData().get(i);
        if (qq0Var instanceof fp0) {
            fp0 fp0Var = (fp0) qq0Var;
            if (fp0Var.isExpanded()) {
                int headerLayoutCount = i + getHeaderLayoutCount();
                fp0Var.setExpanded(false);
                List<qq0> childNode = qq0Var.getChildNode();
                if (childNode != null && !childNode.isEmpty()) {
                    List<qq0> childNode2 = qq0Var.getChildNode();
                    if (childNode2 == null) {
                        t08.throwNpe();
                    }
                    List<qq0> listFlatData = flatData(childNode2, z ? Boolean.FALSE : null);
                    int size = listFlatData.size();
                    getData().removeAll(listFlatData);
                    if (z3) {
                        if (z2) {
                            notifyItemChanged(headerLayoutCount, obj);
                            notifyItemRangeRemoved(headerLayoutCount + 1, size);
                        } else {
                            notifyDataSetChanged();
                        }
                    }
                    return size;
                }
                notifyItemChanged(headerLayoutCount, obj);
            }
        }
        return 0;
    }

    private final int expand(@nu7(from = 0) int i, boolean z, boolean z2, boolean z3, Object obj) {
        qq0 qq0Var = getData().get(i);
        if (qq0Var instanceof fp0) {
            fp0 fp0Var = (fp0) qq0Var;
            if (!fp0Var.isExpanded()) {
                int headerLayoutCount = getHeaderLayoutCount() + i;
                fp0Var.setExpanded(true);
                List<qq0> childNode = qq0Var.getChildNode();
                if (childNode != null && !childNode.isEmpty()) {
                    List<qq0> childNode2 = qq0Var.getChildNode();
                    if (childNode2 == null) {
                        t08.throwNpe();
                    }
                    List<qq0> listFlatData = flatData(childNode2, z ? Boolean.TRUE : null);
                    int size = listFlatData.size();
                    getData().addAll(i + 1, listFlatData);
                    if (z3) {
                        if (z2) {
                            notifyItemChanged(headerLayoutCount, obj);
                            notifyItemRangeInserted(headerLayoutCount + 1, size);
                        } else {
                            notifyDataSetChanged();
                        }
                    }
                    return size;
                }
                notifyItemChanged(headerLayoutCount, obj);
            }
        }
        return 0;
    }

    @Override // defpackage.nr0
    public void addData(@dza qq0 qq0Var) {
        t08.checkParameterIsNotNull(qq0Var, "data");
        addData((Collection<? extends qq0>) t82.arrayListOf(qq0Var));
    }

    @gb8
    public final int collapseAndChild(@nu7(from = 0) int i, boolean z, boolean z2, @k1b Object obj) {
        return collapse(i, true, z, z2, obj);
    }

    @gb8
    public final int expandAndChild(@nu7(from = 0) int i, boolean z, boolean z2, @k1b Object obj) {
        return expand(i, true, z, z2, obj);
    }

    @gb8
    public final void expandAndCollapseOther(@nu7(from = 0) int i, boolean z, boolean z2, boolean z3) {
        expandAndCollapseOther$default(this, i, z, z2, z3, false, null, null, 112, null);
    }

    @gb8
    public final int expandOrCollapse(@nu7(from = 0) int i, boolean z, boolean z2, @k1b Object obj) {
        qq0 qq0Var = getData().get(i);
        if (!(qq0Var instanceof fp0)) {
            return 0;
        }
        if (((fp0) qq0Var).isExpanded()) {
            return collapse(i, false, z, z2, obj);
        }
        return expand(i, false, z, z2, obj);
    }

    public final int findParentNode(@nu7(from = 0) int i) {
        if (i == 0) {
            return -1;
        }
        qq0 qq0Var = getData().get(i);
        for (int i2 = i - 1; i2 >= 0; i2--) {
            List<qq0> childNode = getData().get(i2).getChildNode();
            if (childNode != null && childNode.contains(qq0Var)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.nr0
    public void setDiffNewData(@dza DiffUtil.DiffResult diffResult, @dza List<qq0> list) {
        t08.checkParameterIsNotNull(diffResult, "diffResult");
        t08.checkParameterIsNotNull(list, "list");
        if (hasEmptyView()) {
            setNewInstance(list);
        } else {
            super.setDiffNewData(diffResult, y(this, list, null, 2, null));
        }
    }

    @Override // defpackage.nr0
    public void addData(int i, @dza Collection<? extends qq0> collection) {
        t08.checkParameterIsNotNull(collection, "newData");
        super.addData(i, (Collection) y(this, collection, null, 2, null));
    }

    @gb8
    public final void expandAndCollapseOther(@nu7(from = 0) int i, boolean z, boolean z2, boolean z3, boolean z4) {
        expandAndCollapseOther$default(this, i, z, z2, z3, z4, null, null, 96, null);
    }

    @gb8
    public final void expandAndCollapseOther(@nu7(from = 0) int i, boolean z, boolean z2, boolean z3, boolean z4, @k1b Object obj) {
        expandAndCollapseOther$default(this, i, z, z2, z3, z4, obj, null, 64, null);
    }

    @Override // defpackage.nr0
    public void addData(@dza Collection<? extends qq0> collection) {
        t08.checkParameterIsNotNull(collection, "newData");
        super.addData((Collection) y(this, collection, null, 2, null));
    }

    @gb8
    public final void expandAndCollapseOther(@nu7(from = 0) int i, boolean z, boolean z2, boolean z3, boolean z4, @k1b Object obj, @k1b Object obj2) {
        int i2;
        int size;
        int iExpand = expand(i, z, z3, z4, obj);
        if (iExpand == 0) {
            return;
        }
        int iFindParentNode = findParentNode(i);
        int i3 = iFindParentNode == -1 ? 0 : iFindParentNode + 1;
        if (i - i3 > 0) {
            int i4 = i3;
            i2 = i;
            do {
                int iCollapse = collapse(i4, z2, z3, z4, obj2);
                i4++;
                i2 -= iCollapse;
            } while (i4 < i2);
        } else {
            i2 = i;
        }
        if (iFindParentNode == -1) {
            size = getData().size() - 1;
        } else {
            List<qq0> childNode = getData().get(iFindParentNode).getChildNode();
            size = iFindParentNode + (childNode != null ? childNode.size() : 0) + iExpand;
        }
        int i5 = i2 + iExpand;
        if (i5 < size) {
            int i6 = i5 + 1;
            while (i6 <= size) {
                int iCollapse2 = collapse(i6, z2, z3, z4, obj2);
                i6++;
                size -= iCollapse2;
            }
        }
    }

    public final void nodeAddData(@dza qq0 qq0Var, int i, @dza qq0 qq0Var2) {
        t08.checkParameterIsNotNull(qq0Var, "parentNode");
        t08.checkParameterIsNotNull(qq0Var2, "data");
        List<qq0> childNode = qq0Var.getChildNode();
        if (childNode != null) {
            childNode.add(i, qq0Var2);
            if (!(qq0Var instanceof fp0) || ((fp0) qq0Var).isExpanded()) {
                addData(getData().indexOf(qq0Var) + 1 + i, qq0Var2);
            }
        }
    }

    public final void nodeRemoveData(@dza qq0 qq0Var, @dza qq0 qq0Var2) {
        t08.checkParameterIsNotNull(qq0Var, "parentNode");
        t08.checkParameterIsNotNull(qq0Var2, "childNode");
        List<qq0> childNode = qq0Var.getChildNode();
        if (childNode != null) {
            if ((qq0Var instanceof fp0) && !((fp0) qq0Var).isExpanded()) {
                childNode.remove(qq0Var2);
            } else {
                remove(qq0Var2);
                childNode.remove(qq0Var2);
            }
        }
    }

    public final void nodeAddData(@dza qq0 qq0Var, int i, @dza Collection<? extends qq0> collection) {
        t08.checkParameterIsNotNull(qq0Var, "parentNode");
        t08.checkParameterIsNotNull(collection, "newData");
        List<qq0> childNode = qq0Var.getChildNode();
        if (childNode != null) {
            childNode.addAll(i, collection);
            if (!(qq0Var instanceof fp0) || ((fp0) qq0Var).isExpanded()) {
                addData(getData().indexOf(qq0Var) + 1 + i, collection);
            }
        }
    }

    @gb8
    public final int collapse(@nu7(from = 0) int i, boolean z, boolean z2, @k1b Object obj) {
        return collapse(i, false, z, z2, obj);
    }

    @gb8
    public final int expand(@nu7(from = 0) int i, boolean z, boolean z2, @k1b Object obj) {
        return expand(i, false, z, z2, obj);
    }
}
