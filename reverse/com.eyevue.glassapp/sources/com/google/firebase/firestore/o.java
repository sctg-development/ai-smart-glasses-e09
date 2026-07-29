package com.google.firebase.firestore;

import defpackage.dqc;
import defpackage.fb4;
import defpackage.kya;
import defpackage.l1b;
import defpackage.n80;
import defpackage.sa4;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class o extends d {
    private o(FirebaseFirestore firebaseFirestore, fb4 fb4Var, @l1b sa4 sa4Var, boolean z, boolean z2) {
        super(firebaseFirestore, fb4Var, sa4Var, z, z2);
    }

    public static o d(FirebaseFirestore firebaseFirestore, sa4 sa4Var, boolean z, boolean z2) {
        return new o(firebaseFirestore, sa4Var.getKey(), sa4Var, z, z2);
    }

    @Override // com.google.firebase.firestore.d
    @kya
    public Map<String, Object> getData() {
        Map<String, Object> data = super.getData();
        n80.hardAssert(data != null, "Data in a QueryDocumentSnapshot should be non-null", new Object[0]);
        return data;
    }

    @Override // com.google.firebase.firestore.d
    @kya
    public <T> T toObject(@kya Class<T> cls) {
        T t = (T) super.toObject(cls);
        n80.hardAssert(t != null, "Object in a QueryDocumentSnapshot should be non-null", new Object[0]);
        return t;
    }

    @Override // com.google.firebase.firestore.d
    @kya
    public Map<String, Object> getData(@kya d.a aVar) {
        dqc.checkNotNull(aVar, "Provided serverTimestampBehavior value must not be null.");
        Map<String, Object> data = super.getData(aVar);
        n80.hardAssert(data != null, "Data in a QueryDocumentSnapshot should be non-null", new Object[0]);
        return data;
    }

    @Override // com.google.firebase.firestore.d
    @kya
    public <T> T toObject(@kya Class<T> cls, @kya d.a aVar) {
        dqc.checkNotNull(aVar, "Provided serverTimestampBehavior value must not be null.");
        T t = (T) super.toObject(cls, aVar);
        n80.hardAssert(t != null, "Object in a QueryDocumentSnapshot should be non-null", new Object[0]);
        return t;
    }
}
