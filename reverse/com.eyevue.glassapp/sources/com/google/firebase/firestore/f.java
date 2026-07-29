package com.google.firebase.firestore;

import android.util.SparseArray;
import defpackage.dqc;
import defpackage.kya;
import defpackage.l1b;
import defpackage.n80;
import defpackage.pm5;

/* JADX INFO: loaded from: classes5.dex */
public class f extends pm5 {

    @kya
    public final a a;

    public enum a {
        OK(0),
        CANCELLED(1),
        UNKNOWN(2),
        INVALID_ARGUMENT(3),
        DEADLINE_EXCEEDED(4),
        NOT_FOUND(5),
        ALREADY_EXISTS(6),
        PERMISSION_DENIED(7),
        RESOURCE_EXHAUSTED(8),
        FAILED_PRECONDITION(9),
        ABORTED(10),
        OUT_OF_RANGE(11),
        UNIMPLEMENTED(12),
        INTERNAL(13),
        UNAVAILABLE(14),
        DATA_LOSS(15),
        UNAUTHENTICATED(16);

        public static final SparseArray<a> h1 = buildStatusList();
        public final int a;

        a(int i) {
            this.a = i;
        }

        private static SparseArray<a> buildStatusList() {
            SparseArray<a> sparseArray = new SparseArray<>();
            for (a aVar : values()) {
                a aVar2 = sparseArray.get(aVar.value());
                if (aVar2 != null) {
                    throw new IllegalStateException("Code value duplication between " + aVar2 + "&" + aVar.name());
                }
                sparseArray.put(aVar.value(), aVar);
            }
            return sparseArray;
        }

        @kya
        public static a fromValue(int i) {
            return h1.get(i, UNKNOWN);
        }

        public int value() {
            return this.a;
        }
    }

    public f(@kya String str, @kya a aVar) {
        super(str);
        dqc.checkNotNull(str, "Provided message must not be null.");
        n80.hardAssert(aVar != a.OK, "A FirebaseFirestoreException should never be thrown for OK", new Object[0]);
        this.a = (a) dqc.checkNotNull(aVar, "Provided code must not be null.");
    }

    @kya
    public a getCode() {
        return this.a;
    }

    public f(@kya String str, @kya a aVar, @l1b Throwable th) {
        super(str, th);
        dqc.checkNotNull(str, "Provided message must not be null.");
        n80.hardAssert(aVar != a.OK, "A FirebaseFirestoreException should never be thrown for OK", new Object[0]);
        this.a = (a) dqc.checkNotNull(aVar, "Provided code must not be null.");
    }
}
