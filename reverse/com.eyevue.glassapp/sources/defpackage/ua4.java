package defpackage;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.o;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ua4 {
    public final b a;
    public final o b;
    public final int c;
    public final int d;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[fc4.a.values().length];
            a = iArr;
            try {
                iArr[fc4.a.ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[fc4.a.METADATA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[fc4.a.MODIFIED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[fc4.a.REMOVED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum b {
        ADDED,
        MODIFIED,
        REMOVED
    }

    @mkh
    public ua4(o oVar, b bVar, int i, int i2) {
        this.a = bVar;
        this.b = oVar;
        this.c = i;
        this.d = i2;
    }

    public static List<ua4> a(FirebaseFirestore firebaseFirestore, qda qdaVar, sih sihVar) {
        int iIndexOf;
        int iIndexOf2;
        ArrayList arrayList = new ArrayList();
        if (sihVar.getOldDocuments().isEmpty()) {
            sa4 sa4Var = null;
            int i = 0;
            for (fc4 fc4Var : sihVar.getChanges()) {
                sa4 document = fc4Var.getDocument();
                o oVarD = o.d(firebaseFirestore, document, sihVar.isFromCache(), sihVar.getMutatedKeys().contains(document.getKey()));
                n80.hardAssert(fc4Var.getType() == fc4.a.ADDED, "Invalid added event for first snapshot", new Object[0]);
                n80.hardAssert(sa4Var == null || sihVar.getQuery().comparator().compare(sa4Var, document) < 0, "Got added events in wrong order", new Object[0]);
                arrayList.add(new ua4(oVarD, b.ADDED, -1, i));
                sa4Var = document;
                i++;
            }
        } else {
            bc4 oldDocuments = sihVar.getOldDocuments();
            for (fc4 fc4Var2 : sihVar.getChanges()) {
                if (qdaVar != qda.EXCLUDE || fc4Var2.getType() != fc4.a.METADATA) {
                    sa4 document2 = fc4Var2.getDocument();
                    o oVarD2 = o.d(firebaseFirestore, document2, sihVar.isFromCache(), sihVar.getMutatedKeys().contains(document2.getKey()));
                    b type = getType(fc4Var2);
                    if (type != b.ADDED) {
                        iIndexOf = oldDocuments.indexOf(document2.getKey());
                        n80.hardAssert(iIndexOf >= 0, "Index for document not found", new Object[0]);
                        oldDocuments = oldDocuments.remove(document2.getKey());
                    } else {
                        iIndexOf = -1;
                    }
                    if (type != b.REMOVED) {
                        oldDocuments = oldDocuments.add(document2);
                        iIndexOf2 = oldDocuments.indexOf(document2.getKey());
                        n80.hardAssert(iIndexOf2 >= 0, "Index for document not found", new Object[0]);
                    } else {
                        iIndexOf2 = -1;
                    }
                    arrayList.add(new ua4(oVarD2, type, iIndexOf, iIndexOf2));
                }
            }
        }
        return arrayList;
    }

    public boolean equals(@l1b Object obj) {
        if (!(obj instanceof ua4)) {
            return false;
        }
        ua4 ua4Var = (ua4) obj;
        return this.a.equals(ua4Var.a) && this.b.equals(ua4Var.b) && this.c == ua4Var.c && this.d == ua4Var.d;
    }

    @kya
    public o getDocument() {
        return this.b;
    }

    public int getNewIndex() {
        return this.d;
    }

    public int getOldIndex() {
        return this.c;
    }

    @kya
    public b getType() {
        return this.a;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d;
    }

    private static b getType(fc4 fc4Var) {
        int i = a.a[fc4Var.getType().ordinal()];
        if (i == 1) {
            return b.ADDED;
        }
        if (i == 2 || i == 3) {
            return b.MODIFIED;
        }
        if (i == 4) {
            return b.REMOVED;
        }
        throw new IllegalArgumentException("Unknown view change type: " + fc4Var.getType());
    }
}
