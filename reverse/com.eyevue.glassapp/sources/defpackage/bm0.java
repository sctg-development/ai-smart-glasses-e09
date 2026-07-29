package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class bm0 {

    @AutoValue.Builder
    public static abstract class a {
        public abstract bm0 build();

        public abstract a setEvents(Iterable<ux4> iterable);

        public abstract a setExtras(@l1b byte[] bArr);
    }

    public static a builder() {
        return new sh0.b();
    }

    public static bm0 create(Iterable<ux4> iterable) {
        return builder().setEvents(iterable).build();
    }

    public abstract Iterable<ux4> getEvents();

    @l1b
    public abstract byte[] getExtras();
}
