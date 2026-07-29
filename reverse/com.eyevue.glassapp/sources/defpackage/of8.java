package defpackage;

import android.adservices.common.KeyedFrequencyCap;
import java.time.Duration;

/* JADX INFO: loaded from: classes3.dex */
@s55.d
public final class of8 {
    public final int a;
    public final int b;

    @dza
    public final Duration c;

    public of8(int i, int i2, @dza Duration duration) {
        t08.checkNotNullParameter(duration, "interval");
        this.a = i;
        this.b = i2;
        this.c = duration;
    }

    @umd.a({@umd(extension = 1000000, version = 8), @umd(extension = 31, version = 9)})
    @dza
    @fpd({fpd.a.LIBRARY})
    public final KeyedFrequencyCap convertToAdServices$ads_adservices_release() {
        nf8.a();
        KeyedFrequencyCap keyedFrequencyCapBuild = mf8.a(this.a, this.b, this.c).build();
        t08.checkNotNullExpressionValue(keyedFrequencyCapBuild, "Builder(adCounterKey, ma…val)\n            .build()");
        return keyedFrequencyCapBuild;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof of8)) {
            return false;
        }
        of8 of8Var = (of8) obj;
        return this.a == of8Var.a && this.b == of8Var.b && t08.areEqual(this.c, of8Var.c);
    }

    public final int getAdCounterKey() {
        return this.a;
    }

    @dza
    public final Duration getInterval() {
        return this.c;
    }

    public final int getMaxCount() {
        return this.b;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.a) * 31) + Integer.hashCode(this.b)) * 31) + this.c.hashCode();
    }

    @dza
    public String toString() {
        return "KeyedFrequencyCap: adCounterKey=" + this.a + ", maxCount=" + this.b + ", interval=" + this.c;
    }
}
