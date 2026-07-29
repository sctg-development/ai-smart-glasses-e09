package com.google.firebase.firestore;

import defpackage.dqc;
import defpackage.fah;
import defpackage.kya;
import defpackage.l1b;
import defpackage.wja;
import defpackage.yi;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    @kya
    public final yi a;

    @kya
    public final Map<String, fah> b;

    public b(@kya yi yiVar, @kya Map<String, fah> map) {
        dqc.checkNotNull(yiVar);
        this.a = yiVar;
        this.b = map;
    }

    public static b a(@kya yi yiVar, long j) {
        return new b(yiVar, Collections.singletonMap(a.count().getAlias(), fah.newBuilder().setIntegerValue(j).build()));
    }

    @l1b
    private <T> T castTypedValue(Object obj, @kya a aVar, Class<T> cls) {
        if (obj == null) {
            return null;
        }
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        throw new RuntimeException("AggregateField '" + aVar.getAlias() + "' is not a " + cls.getName());
    }

    @l1b
    private Object getInternal(@kya a aVar) {
        if (this.b.containsKey(aVar.getAlias())) {
            return new s(this.a.getQuery().b, d.a.d).convertValue(this.b.get(aVar.getAlias()));
        }
        throw new IllegalArgumentException("'" + aVar.getOperator() + wja.c + aVar.getFieldPath() + ")' was not requested in the aggregation query.");
    }

    @l1b
    private <T> T getTypedValue(@kya a aVar, Class<T> cls) {
        return (T) castTypedValue(getInternal(aVar), aVar, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a.equals(bVar.a) && this.b.equals(bVar.b);
    }

    @l1b
    public Object get(@kya a aVar) {
        return getInternal(aVar);
    }

    public long getCount() {
        return get(a.count());
    }

    @l1b
    public Double getDouble(@kya a aVar) {
        Number number = (Number) getTypedValue(aVar, Number.class);
        if (number != null) {
            return Double.valueOf(number.doubleValue());
        }
        return null;
    }

    @l1b
    public Long getLong(@kya a aVar) {
        Number number = (Number) getTypedValue(aVar, Number.class);
        if (number != null) {
            return Long.valueOf(number.longValue());
        }
        return null;
    }

    @kya
    public yi getQuery() {
        return this.a;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public long get(@kya a.c cVar) {
        Long l = getLong(cVar);
        if (l != null) {
            return l.longValue();
        }
        throw new IllegalArgumentException("RunAggregationQueryResponse alias " + cVar.getAlias() + " is null");
    }

    @l1b
    public Double get(@kya a.b bVar) {
        return getDouble(bVar);
    }
}
