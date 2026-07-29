package defpackage;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.c;
import com.google.firebase.firestore.n;

/* JADX INFO: loaded from: classes5.dex */
public class l82 extends n {
    public l82(iod iodVar, FirebaseFirestore firebaseFirestore) {
        super(d3d.atPath(iodVar), firebaseFirestore);
        if (iodVar.length() % 2 == 1) {
            return;
        }
        throw new IllegalArgumentException("Invalid collection reference. Collection references must have an odd number of segments, but " + iodVar.canonicalString() + " has " + iodVar.length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c lambda$add$0(c cVar, Task task) throws Exception {
        task.getResult();
        return cVar;
    }

    @kya
    public Task<c> add(@kya Object obj) {
        dqc.checkNotNull(obj, "Provided data must not be null.");
        final c cVarDocument = document();
        return cVarDocument.set(obj).continueWith(q05.c, new Continuation() { // from class: k82
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return l82.lambda$add$0(cVarDocument, task);
            }
        });
    }

    @kya
    public c document() {
        return document(v8h.autoId());
    }

    @kya
    public String getId() {
        return this.a.getPath().getLastSegment();
    }

    @l1b
    public c getParent() {
        iod iodVarPopLast = this.a.getPath().popLast();
        if (iodVarPopLast.isEmpty()) {
            return null;
        }
        return new c(fb4.fromPath(iodVarPopLast), this.b);
    }

    @kya
    public String getPath() {
        return this.a.getPath().canonicalString();
    }

    @kya
    public c document(@kya String str) {
        dqc.checkNotNull(str, "Provided document path must not be null.");
        return c.j(this.a.getPath().append(iod.fromString(str)), this.b);
    }
}
