package com.google.firebase.firestore;

import android.content.Context;
import defpackage.a07;
import defpackage.aw3;
import defpackage.hx7;
import defpackage.jl5;
import defpackage.kya;
import defpackage.l1b;
import defpackage.n80;
import defpackage.nz7;
import defpackage.ol5;
import defpackage.yn5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class i implements ol5, FirebaseFirestore.a {
    public final Map<String, FirebaseFirestore> a = new HashMap();
    public final jl5 b;
    public final Context c;
    public final aw3<hx7> d;
    public final aw3<nz7> e;
    public final a07 f;

    public i(@kya Context context, @kya jl5 jl5Var, @kya aw3<hx7> aw3Var, @kya aw3<nz7> aw3Var2, @l1b a07 a07Var) {
        this.c = context;
        this.b = jl5Var;
        this.d = aw3Var;
        this.e = aw3Var2;
        this.f = a07Var;
        jl5Var.addLifecycleEventListener(this);
    }

    @kya
    public synchronized FirebaseFirestore a(@kya String str) {
        FirebaseFirestore firebaseFirestoreR;
        firebaseFirestoreR = this.a.get(str);
        if (firebaseFirestoreR == null) {
            firebaseFirestoreR = FirebaseFirestore.r(this.c, this.b, this.d, this.e, str, this, this.f);
            this.a.put(str, firebaseFirestoreR);
        }
        return firebaseFirestoreR;
    }

    @Override // defpackage.ol5
    public synchronized void onDeleted(String str, yn5 yn5Var) {
        for (Map.Entry entry : new ArrayList(this.a.entrySet())) {
            ((FirebaseFirestore) entry.getValue()).terminate();
            n80.hardAssert(!this.a.containsKey(entry.getKey()), "terminate() should have removed its entry from `instances` for key: %s", entry.getKey());
        }
    }

    @Override // com.google.firebase.firestore.FirebaseFirestore.a
    public synchronized void remove(@kya String str) {
        this.a.remove(str);
    }
}
