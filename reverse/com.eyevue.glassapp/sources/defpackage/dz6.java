package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/GroupSourceInformation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/SlotTableKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,4151:1\n1#2:4152\n831#3,8:4153\n821#3,7:4161\n93#4,2:4168\n33#4,4:4170\n95#4,2:4174\n38#4:4176\n97#4:4177\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/GroupSourceInformation\n*L\n766#1:4153,8\n783#1:4161,7\n793#1:4168,2\n793#1:4170,4\n793#1:4174,2\n793#1:4176\n793#1:4177\n*E\n"})
public final class dz6 {
    public static final int g = 8;
    public final int a;

    @k1b
    public String b;
    public final int c;

    @k1b
    public ArrayList<Object> d;
    public boolean e;
    public int f;

    public dz6(int i, @k1b String str, int i2) {
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    private final void add(Object obj) {
        ArrayList<Object> arrayList = this.d;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        this.d = arrayList;
        arrayList.add(obj);
    }

    private final boolean hasAnchor(ao aoVar) {
        ArrayList<Object> arrayList = this.d;
        if (arrayList == null) {
            return false;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (t08.areEqual(obj, aoVar) || ((obj instanceof dz6) && ((dz6) obj).hasAnchor(aoVar))) {
                return true;
            }
        }
        return false;
    }

    private final dz6 openInformation() {
        Object obj;
        dz6 dz6VarOpenInformation;
        ArrayList<Object> arrayList = this.d;
        if (arrayList == null) {
            obj = null;
            break;
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                obj = null;
                break;
            }
            obj = arrayList.get(size);
            if ((obj instanceof dz6) && !((dz6) obj).e) {
                break;
            }
            size--;
        }
        dz6 dz6Var = obj instanceof dz6 ? (dz6) obj : null;
        return (dz6Var == null || (dz6VarOpenInformation = dz6Var.openInformation()) == null) ? this : dz6VarOpenInformation;
    }

    public final void addGroupAfter(@dza g5f g5fVar, int i, int i2) {
        ao aoVarTryAnchor$runtime_release;
        ArrayList<Object> arrayList = this.d;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.d = arrayList;
        }
        int i3 = 0;
        if (i >= 0 && (aoVarTryAnchor$runtime_release = g5fVar.tryAnchor$runtime_release(i)) != null) {
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                if (!t08.areEqual(obj, aoVarTryAnchor$runtime_release) && (!(obj instanceof dz6) || !((dz6) obj).hasAnchor(aoVarTryAnchor$runtime_release))) {
                    i3++;
                }
            }
            i3 = -1;
        }
        arrayList.add(i3, g5fVar.anchor(i2));
    }

    public final void close(int i) {
        this.e = true;
        this.f = i;
    }

    public final void endGrouplessCall(int i) {
        openInformation().close(i);
    }

    public final boolean getClosed() {
        return this.e;
    }

    public final int getDataEndOffset() {
        return this.f;
    }

    public final int getDataStartOffset() {
        return this.c;
    }

    @k1b
    public final ArrayList<Object> getGroups() {
        return this.d;
    }

    public final int getKey() {
        return this.a;
    }

    @k1b
    public final String getSourceInformation() {
        return this.b;
    }

    public final boolean removeAnchor(@dza ao aoVar) {
        ArrayList<Object> arrayList = this.d;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if (obj instanceof ao) {
                    if (t08.areEqual(obj, aoVar)) {
                        arrayList.remove(size);
                    }
                } else if ((obj instanceof dz6) && !((dz6) obj).removeAnchor(aoVar)) {
                    arrayList.remove(size);
                }
            }
            if (arrayList.isEmpty()) {
                this.d = null;
                return false;
            }
        }
        return true;
    }

    public final void reportGroup(@dza g5f g5fVar, int i) {
        openInformation().add(g5fVar.anchor(i));
    }

    public final void setClosed(boolean z) {
        this.e = z;
    }

    public final void setDataEndOffset(int i) {
        this.f = i;
    }

    public final void setGroups(@k1b ArrayList<Object> arrayList) {
        this.d = arrayList;
    }

    public final void setSourceInformation(@k1b String str) {
        this.b = str;
    }

    public final void startGrouplessCall(int i, @dza String str, int i2) {
        openInformation().add(new dz6(i, str, i2));
    }

    public final void reportGroup(@dza d5f d5fVar, int i) {
        openInformation().add(d5fVar.anchor(i));
    }
}
