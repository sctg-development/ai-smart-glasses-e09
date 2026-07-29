package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class jx4<T> {
    public static <T> jx4<T> ofData(int i, T t, @l1b zvc zvcVar, @l1b ox4 ox4Var) {
        return new zi0(Integer.valueOf(i), t, guc.DEFAULT, zvcVar, ox4Var);
    }

    public static <T> jx4<T> ofTelemetry(int i, T t, @l1b zvc zvcVar, @l1b ox4 ox4Var) {
        return new zi0(Integer.valueOf(i), t, guc.VERY_LOW, zvcVar, ox4Var);
    }

    public static <T> jx4<T> ofUrgent(int i, T t, @l1b zvc zvcVar, @l1b ox4 ox4Var) {
        return new zi0(Integer.valueOf(i), t, guc.HIGHEST, zvcVar, ox4Var);
    }

    @l1b
    public abstract Integer getCode();

    @l1b
    public abstract ox4 getEventContext();

    public abstract T getPayload();

    public abstract guc getPriority();

    @l1b
    public abstract zvc getProductData();

    public static <T> jx4<T> ofData(int i, T t, @l1b zvc zvcVar) {
        return new zi0(Integer.valueOf(i), t, guc.DEFAULT, zvcVar, null);
    }

    public static <T> jx4<T> ofTelemetry(int i, T t, @l1b zvc zvcVar) {
        return new zi0(Integer.valueOf(i), t, guc.VERY_LOW, zvcVar, null);
    }

    public static <T> jx4<T> ofUrgent(int i, T t, @l1b zvc zvcVar) {
        return new zi0(Integer.valueOf(i), t, guc.HIGHEST, zvcVar, null);
    }

    public static <T> jx4<T> ofData(int i, T t, @l1b ox4 ox4Var) {
        return new zi0(Integer.valueOf(i), t, guc.DEFAULT, null, ox4Var);
    }

    public static <T> jx4<T> ofTelemetry(int i, T t, @l1b ox4 ox4Var) {
        return new zi0(Integer.valueOf(i), t, guc.VERY_LOW, null, ox4Var);
    }

    public static <T> jx4<T> ofUrgent(int i, T t, @l1b ox4 ox4Var) {
        return new zi0(Integer.valueOf(i), t, guc.HIGHEST, null, ox4Var);
    }

    public static <T> jx4<T> ofData(int i, T t) {
        return new zi0(Integer.valueOf(i), t, guc.DEFAULT, null, null);
    }

    public static <T> jx4<T> ofTelemetry(int i, T t) {
        return new zi0(Integer.valueOf(i), t, guc.VERY_LOW, null, null);
    }

    public static <T> jx4<T> ofUrgent(int i, T t) {
        return new zi0(Integer.valueOf(i), t, guc.HIGHEST, null, null);
    }

    public static <T> jx4<T> ofData(T t, @l1b zvc zvcVar, @l1b ox4 ox4Var) {
        return new zi0(null, t, guc.DEFAULT, zvcVar, ox4Var);
    }

    public static <T> jx4<T> ofTelemetry(T t, @l1b zvc zvcVar, @l1b ox4 ox4Var) {
        return new zi0(null, t, guc.VERY_LOW, zvcVar, ox4Var);
    }

    public static <T> jx4<T> ofUrgent(T t, @l1b zvc zvcVar, @l1b ox4 ox4Var) {
        return new zi0(null, t, guc.HIGHEST, zvcVar, ox4Var);
    }

    public static <T> jx4<T> ofData(T t, @l1b zvc zvcVar) {
        return new zi0(null, t, guc.DEFAULT, zvcVar, null);
    }

    public static <T> jx4<T> ofTelemetry(T t, @l1b zvc zvcVar) {
        return new zi0(null, t, guc.VERY_LOW, zvcVar, null);
    }

    public static <T> jx4<T> ofUrgent(T t, @l1b zvc zvcVar) {
        return new zi0(null, t, guc.HIGHEST, zvcVar, null);
    }

    public static <T> jx4<T> ofData(T t, @l1b ox4 ox4Var) {
        return new zi0(null, t, guc.DEFAULT, null, ox4Var);
    }

    public static <T> jx4<T> ofTelemetry(T t, @l1b ox4 ox4Var) {
        return new zi0(null, t, guc.VERY_LOW, null, ox4Var);
    }

    public static <T> jx4<T> ofUrgent(T t, @l1b ox4 ox4Var) {
        return new zi0(null, t, guc.HIGHEST, null, ox4Var);
    }

    public static <T> jx4<T> ofData(T t) {
        return new zi0(null, t, guc.DEFAULT, null, null);
    }

    public static <T> jx4<T> ofTelemetry(T t) {
        return new zi0(null, t, guc.VERY_LOW, null, null);
    }

    public static <T> jx4<T> ofUrgent(T t) {
        return new zi0(null, t, guc.HIGHEST, null, null);
    }
}
