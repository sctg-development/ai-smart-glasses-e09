package defpackage;

import java.util.Collection;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class o9e {
    public static final o9e i = new b().build();
    public final ml7<Integer> a;

    @it5(from = 0.0d, to = 1.0d)
    @l1b
    public final Double b;

    @it5(from = 0.0d, to = 1.0d)
    @l1b
    public final Double c;
    public final boolean d;

    @Deprecated
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public static final class b {
        public ml7<Integer> a;

        @l1b
        public Double b;

        @l1b
        public Double c;
        public boolean d;
        public boolean e;
        public boolean f;
        public boolean g;

        public o9e build() {
            return new o9e(this);
        }

        @vn1
        public b setAllowSkippingMediaCodecFlush(boolean z) {
            this.e = z;
            return this;
        }

        @vn1
        public b setDisabledTrackTypes(Set<Integer> set) {
            this.a = ml7.copyOf((Collection) set);
            return this;
        }

        @vn1
        public b setFractionalSeekTolerance(@it5(from = 0.0d, to = 1.0d) @l1b Double d, @it5(from = 0.0d, to = 1.0d) @l1b Double d2) {
            boolean z = false;
            r80.checkArgument((d == null) == (d2 == null));
            r80.checkArgument(d == null || (d.doubleValue() >= 0.0d && d.doubleValue() <= 1.0d));
            if (d2 == null || (d2.doubleValue() >= 0.0d && d2.doubleValue() <= 1.0d)) {
                z = true;
            }
            r80.checkArgument(z);
            this.b = d;
            this.c = d2;
            return this;
        }

        @vn1
        @Deprecated
        public b setIsMediaCodecFlushEnabled(boolean z) {
            this.e = !z;
            return this;
        }

        @vn1
        public b setShouldEnableDynamicScheduling(boolean z) {
            this.f = z;
            return this;
        }

        @vn1
        public b setShouldIncreaseCodecOperatingRate(boolean z) {
            this.d = z;
            return this;
        }

        @vn1
        public b setUseDecodeOnlyFlag(boolean z) {
            this.g = z;
            return this;
        }

        public b() {
            this.a = ml7.of(1, 5);
            this.d = true;
            this.e = true;
            this.f = true;
            this.g = true;
        }

        private b(o9e o9eVar) {
            this.a = o9eVar.a;
            this.b = o9eVar.b;
            this.c = o9eVar.c;
            this.d = o9eVar.d;
            this.e = o9eVar.f;
            this.f = o9eVar.g;
            this.g = o9eVar.h;
        }
    }

    public b buildUpon() {
        return new b();
    }

    public boolean equals(@l1b Object obj) {
        if (!(obj instanceof o9e)) {
            return false;
        }
        o9e o9eVar = (o9e) obj;
        return this.a.equals(o9eVar.a) && this.f == o9eVar.f && Objects.equals(this.b, o9eVar.b) && Objects.equals(this.c, o9eVar.c) && this.d == o9eVar.d && this.g == o9eVar.g && this.h == o9eVar.h;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, this.c, Boolean.valueOf(this.d), Boolean.valueOf(this.f), Boolean.valueOf(this.g), Boolean.valueOf(this.h));
    }

    private o9e(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = !bVar.e;
        this.f = bVar.e;
        this.g = bVar.f;
        this.h = bVar.g;
    }
}
