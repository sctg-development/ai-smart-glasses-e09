package defpackage;

import android.net.Uri;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class lu2 {
    public static final lu2 i = new a().build();

    @fb2(name = "required_network_type")
    public gva a;

    @fb2(name = "requires_charging")
    public boolean b;

    @fb2(name = "requires_device_idle")
    public boolean c;

    @fb2(name = "requires_battery_not_low")
    public boolean d;

    @fb2(name = "requires_storage_not_low")
    public boolean e;

    @fb2(name = "trigger_content_update_delay")
    public long f;

    @fb2(name = "trigger_max_content_delay")
    public long g;

    @fb2(name = "content_uri_triggers")
    public ww2 h;

    public static final class a {
        public boolean a;
        public boolean b;
        public gva c;
        public boolean d;
        public boolean e;
        public long f;
        public long g;
        public ww2 h;

        public a() {
            this.a = false;
            this.b = false;
            this.c = gva.NOT_REQUIRED;
            this.d = false;
            this.e = false;
            this.f = -1L;
            this.g = -1L;
            this.h = new ww2();
        }

        @kya
        @smd(24)
        public a addContentUriTrigger(@kya Uri uri, boolean triggerForDescendants) {
            this.h.add(uri, triggerForDescendants);
            return this;
        }

        @kya
        public lu2 build() {
            return new lu2(this);
        }

        @kya
        public a setRequiredNetworkType(@kya gva networkType) {
            this.c = networkType;
            return this;
        }

        @kya
        public a setRequiresBatteryNotLow(boolean requiresBatteryNotLow) {
            this.d = requiresBatteryNotLow;
            return this;
        }

        @kya
        public a setRequiresCharging(boolean requiresCharging) {
            this.a = requiresCharging;
            return this;
        }

        @kya
        @smd(23)
        public a setRequiresDeviceIdle(boolean requiresDeviceIdle) {
            this.b = requiresDeviceIdle;
            return this;
        }

        @kya
        public a setRequiresStorageNotLow(boolean requiresStorageNotLow) {
            this.e = requiresStorageNotLow;
            return this;
        }

        @kya
        @smd(24)
        public a setTriggerContentMaxDelay(long duration, @kya TimeUnit timeUnit) {
            this.g = timeUnit.toMillis(duration);
            return this;
        }

        @kya
        @smd(24)
        public a setTriggerContentUpdateDelay(long duration, @kya TimeUnit timeUnit) {
            this.f = timeUnit.toMillis(duration);
            return this;
        }

        @kya
        @smd(26)
        public a setTriggerContentMaxDelay(Duration duration) {
            this.g = duration.toMillis();
            return this;
        }

        @kya
        @smd(26)
        public a setTriggerContentUpdateDelay(Duration duration) {
            this.f = duration.toMillis();
            return this;
        }

        @fpd({fpd.a.LIBRARY_GROUP})
        public a(@kya lu2 constraints) {
            this.a = false;
            this.b = false;
            this.c = gva.NOT_REQUIRED;
            this.d = false;
            this.e = false;
            this.f = -1L;
            this.g = -1L;
            this.h = new ww2();
            this.a = constraints.requiresCharging();
            this.b = constraints.requiresDeviceIdle();
            this.c = constraints.getRequiredNetworkType();
            this.d = constraints.requiresBatteryNotLow();
            this.e = constraints.requiresStorageNotLow();
            this.f = constraints.getTriggerContentUpdateDelay();
            this.g = constraints.getTriggerMaxContentDelay();
            this.h = constraints.getContentUriTriggers();
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public lu2() {
        this.a = gva.NOT_REQUIRED;
        this.f = -1L;
        this.g = -1L;
        this.h = new ww2();
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || lu2.class != o.getClass()) {
            return false;
        }
        lu2 lu2Var = (lu2) o;
        if (this.b == lu2Var.b && this.c == lu2Var.c && this.d == lu2Var.d && this.e == lu2Var.e && this.f == lu2Var.f && this.g == lu2Var.g && this.a == lu2Var.a) {
            return this.h.equals(lu2Var.h);
        }
        return false;
    }

    @kya
    @smd(24)
    @fpd({fpd.a.LIBRARY_GROUP})
    public ww2 getContentUriTriggers() {
        return this.h;
    }

    @kya
    public gva getRequiredNetworkType() {
        return this.a;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public long getTriggerContentUpdateDelay() {
        return this.f;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public long getTriggerMaxContentDelay() {
        return this.g;
    }

    @smd(24)
    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean hasContentUriTriggers() {
        return this.h.size() > 0;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.a.hashCode() * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31;
        long j = this.f;
        int i2 = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.g;
        return ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.h.hashCode();
    }

    public boolean requiresBatteryNotLow() {
        return this.d;
    }

    public boolean requiresCharging() {
        return this.b;
    }

    @smd(23)
    public boolean requiresDeviceIdle() {
        return this.c;
    }

    public boolean requiresStorageNotLow() {
        return this.e;
    }

    @smd(24)
    @fpd({fpd.a.LIBRARY_GROUP})
    public void setContentUriTriggers(@l1b ww2 mContentUriTriggers) {
        this.h = mContentUriTriggers;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setRequiredNetworkType(@kya gva requiredNetworkType) {
        this.a = requiredNetworkType;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setRequiresBatteryNotLow(boolean requiresBatteryNotLow) {
        this.d = requiresBatteryNotLow;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setRequiresCharging(boolean requiresCharging) {
        this.b = requiresCharging;
    }

    @smd(23)
    @fpd({fpd.a.LIBRARY_GROUP})
    public void setRequiresDeviceIdle(boolean requiresDeviceIdle) {
        this.c = requiresDeviceIdle;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setRequiresStorageNotLow(boolean requiresStorageNotLow) {
        this.e = requiresStorageNotLow;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setTriggerContentUpdateDelay(long triggerContentUpdateDelay) {
        this.f = triggerContentUpdateDelay;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setTriggerMaxContentDelay(long triggerMaxContentDelay) {
        this.g = triggerMaxContentDelay;
    }

    public lu2(a builder) {
        this.a = gva.NOT_REQUIRED;
        this.f = -1L;
        this.g = -1L;
        this.h = new ww2();
        this.b = builder.a;
        this.c = builder.b;
        this.a = builder.c;
        this.d = builder.d;
        this.e = builder.e;
        this.h = builder.h;
        this.f = builder.f;
        this.g = builder.g;
    }

    public lu2(@kya lu2 other) {
        this.a = gva.NOT_REQUIRED;
        this.f = -1L;
        this.g = -1L;
        this.h = new ww2();
        this.b = other.b;
        this.c = other.c;
        this.a = other.a;
        this.d = other.d;
        this.e = other.e;
        this.h = other.h;
    }
}
