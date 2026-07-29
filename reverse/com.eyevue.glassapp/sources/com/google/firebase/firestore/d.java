package com.google.firebase.firestore;

import com.google.firebase.Timestamp;
import defpackage.ac3;
import defpackage.dqc;
import defpackage.e41;
import defpackage.f7f;
import defpackage.fah;
import defpackage.fb4;
import defpackage.kya;
import defpackage.l1b;
import defpackage.sa4;
import defpackage.ubh;
import defpackage.vq6;
import defpackage.yg5;
import defpackage.zg5;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    public final FirebaseFirestore a;
    public final fb4 b;

    @l1b
    public final sa4 c;
    public final f7f d;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.firebase.firestore.d$a, still in use, count: 1, list:
      (r0v0 com.google.firebase.firestore.d$a) from 0x0024: SPUT (r0v0 com.google.firebase.firestore.d$a) com.google.firebase.firestore.d.a.d com.google.firebase.firestore.d$a
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class a {
        NONE,
        ESTIMATE,
        PREVIOUS;

        public static final a d = new a();

        static {
        }

        private a() {
            super(str, i);
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) e.clone();
        }
    }

    public d(FirebaseFirestore firebaseFirestore, fb4 fb4Var, @l1b sa4 sa4Var, boolean z, boolean z2) {
        this.a = (FirebaseFirestore) dqc.checkNotNull(firebaseFirestore);
        this.b = (fb4) dqc.checkNotNull(fb4Var);
        this.c = sa4Var;
        this.d = new f7f(z2, z);
    }

    public static d a(FirebaseFirestore firebaseFirestore, sa4 sa4Var, boolean z, boolean z2) {
        return new d(firebaseFirestore, sa4Var.getKey(), sa4Var, z, z2);
    }

    public static d b(FirebaseFirestore firebaseFirestore, fb4 fb4Var, boolean z) {
        return new d(firebaseFirestore, fb4Var, null, z, false);
    }

    @l1b
    private <T> T castTypedValue(Object obj, String str, Class<T> cls) {
        if (obj == null) {
            return null;
        }
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        throw new RuntimeException("Field '" + str + "' is not a " + cls.getName());
    }

    @l1b
    private Object getInternal(@kya yg5 yg5Var, @kya a aVar) {
        fah field;
        sa4 sa4Var = this.c;
        if (sa4Var == null || (field = sa4Var.getField(yg5Var)) == null) {
            return null;
        }
        return new s(this.a, aVar).convertValue(field);
    }

    @l1b
    private <T> T getTypedValue(String str, Class<T> cls) {
        dqc.checkNotNull(str, "Provided field must not be null.");
        return (T) castTypedValue(get(str, a.d), str, cls);
    }

    @l1b
    public sa4 c() {
        return this.c;
    }

    public boolean contains(@kya String str) {
        return contains(zg5.a(str));
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.a.equals(dVar.a) && this.b.equals(dVar.b) && this.d.equals(dVar.d)) {
            sa4 sa4Var = this.c;
            if (sa4Var == null) {
                if (dVar.c == null) {
                    return true;
                }
            } else if (dVar.c != null && sa4Var.getData().equals(dVar.c.getData())) {
                return true;
            }
        }
        return false;
    }

    public boolean exists() {
        return this.c != null;
    }

    @l1b
    public Object get(@kya String str) {
        return get(zg5.a(str), a.d);
    }

    @l1b
    public e41 getBlob(@kya String str) {
        return (e41) getTypedValue(str, e41.class);
    }

    @l1b
    public Boolean getBoolean(@kya String str) {
        return (Boolean) getTypedValue(str, Boolean.class);
    }

    @l1b
    public Map<String, Object> getData() {
        return getData(a.d);
    }

    @l1b
    public Date getDate(@kya String str) {
        return getDate(str, a.d);
    }

    @l1b
    public c getDocumentReference(@kya String str) {
        return (c) getTypedValue(str, c.class);
    }

    @l1b
    public Double getDouble(@kya String str) {
        Number number = (Number) getTypedValue(str, Number.class);
        if (number != null) {
            return Double.valueOf(number.doubleValue());
        }
        return null;
    }

    @l1b
    public vq6 getGeoPoint(@kya String str) {
        return (vq6) getTypedValue(str, vq6.class);
    }

    @kya
    public String getId() {
        return this.b.getDocumentId();
    }

    @l1b
    public Long getLong(@kya String str) {
        Number number = (Number) getTypedValue(str, Number.class);
        if (number != null) {
            return Long.valueOf(number.longValue());
        }
        return null;
    }

    @kya
    public f7f getMetadata() {
        return this.d;
    }

    @kya
    public c getReference() {
        return new c(this.b, this.a);
    }

    @l1b
    public String getString(@kya String str) {
        return (String) getTypedValue(str, String.class);
    }

    @l1b
    public Timestamp getTimestamp(@kya String str) {
        return getTimestamp(str, a.d);
    }

    @l1b
    public ubh getVectorValue(@kya String str) {
        return (ubh) get(str);
    }

    public int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        sa4 sa4Var = this.c;
        int iHashCode2 = (iHashCode + (sa4Var != null ? sa4Var.getKey().hashCode() : 0)) * 31;
        sa4 sa4Var2 = this.c;
        return ((iHashCode2 + (sa4Var2 != null ? sa4Var2.getData().hashCode() : 0)) * 31) + this.d.hashCode();
    }

    @l1b
    public <T> T toObject(@kya Class<T> cls) {
        return (T) toObject(cls, a.d);
    }

    public String toString() {
        return "DocumentSnapshot{key=" + this.b + ", metadata=" + this.d + ", doc=" + this.c + '}';
    }

    public boolean contains(@kya zg5 zg5Var) {
        dqc.checkNotNull(zg5Var, "Provided field path must not be null.");
        sa4 sa4Var = this.c;
        return (sa4Var == null || sa4Var.getField(zg5Var.b()) == null) ? false : true;
    }

    @l1b
    public Object get(@kya String str, @kya a aVar) {
        return get(zg5.a(str), aVar);
    }

    @l1b
    public Map<String, Object> getData(@kya a aVar) {
        dqc.checkNotNull(aVar, "Provided serverTimestampBehavior value must not be null.");
        s sVar = new s(this.a, aVar);
        sa4 sa4Var = this.c;
        if (sa4Var == null) {
            return null;
        }
        return sVar.a(sa4Var.getData().getFieldsMap());
    }

    @l1b
    public Date getDate(@kya String str, @kya a aVar) {
        dqc.checkNotNull(str, "Provided field path must not be null.");
        dqc.checkNotNull(aVar, "Provided serverTimestampBehavior value must not be null.");
        Timestamp timestamp = getTimestamp(str, aVar);
        if (timestamp != null) {
            return timestamp.toDate();
        }
        return null;
    }

    @l1b
    public Timestamp getTimestamp(@kya String str, @kya a aVar) {
        dqc.checkNotNull(str, "Provided field path must not be null.");
        dqc.checkNotNull(aVar, "Provided serverTimestampBehavior value must not be null.");
        return (Timestamp) castTypedValue(getInternal(zg5.a(str).b(), aVar), str, Timestamp.class);
    }

    @l1b
    public <T> T toObject(@kya Class<T> cls, @kya a aVar) {
        dqc.checkNotNull(cls, "Provided POJO type must not be null.");
        dqc.checkNotNull(aVar, "Provided serverTimestampBehavior value must not be null.");
        Map<String, Object> data = getData(aVar);
        if (data == null) {
            return null;
        }
        return (T) ac3.convertToCustomClass(data, cls, getReference());
    }

    @l1b
    public Object get(@kya zg5 zg5Var) {
        return get(zg5Var, a.d);
    }

    @l1b
    public Object get(@kya zg5 zg5Var, @kya a aVar) {
        dqc.checkNotNull(zg5Var, "Provided field path must not be null.");
        dqc.checkNotNull(aVar, "Provided serverTimestampBehavior value must not be null.");
        return getInternal(zg5Var.b(), aVar);
    }

    @l1b
    public <T> T get(@kya String str, @kya Class<T> cls) {
        return (T) get(zg5.a(str), cls, a.d);
    }

    @l1b
    public <T> T get(@kya String str, @kya Class<T> cls, @kya a aVar) {
        return (T) get(zg5.a(str), cls, aVar);
    }

    @l1b
    public <T> T get(@kya zg5 zg5Var, @kya Class<T> cls) {
        return (T) get(zg5Var, cls, a.d);
    }

    @l1b
    public <T> T get(@kya zg5 zg5Var, @kya Class<T> cls, @kya a aVar) {
        Object obj = get(zg5Var, aVar);
        if (obj == null) {
            return null;
        }
        return (T) ac3.convertToCustomClass(obj, cls, getReference());
    }
}
