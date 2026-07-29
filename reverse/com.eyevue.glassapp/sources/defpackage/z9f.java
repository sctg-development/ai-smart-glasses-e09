package defpackage;

import android.net.Uri;
import android.view.InputEvent;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@s55.e
public final class z9f {

    @dza
    public final List<Uri> a;

    @k1b
    public final InputEvent b;

    @p9f({"SMAP\nSourceRegistrationRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SourceRegistrationRequest.kt\nandroidx/privacysandbox/ads/adservices/measurement/SourceRegistrationRequest$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
    public static final class a {

        @dza
        public final List<Uri> a;

        @k1b
        public InputEvent b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@dza List<? extends Uri> list) {
            t08.checkNotNullParameter(list, "registrationUris");
            this.a = list;
        }

        @dza
        public final z9f build() {
            return new z9f(this.a, this.b);
        }

        @dza
        public final a setInputEvent(@dza InputEvent inputEvent) {
            t08.checkNotNullParameter(inputEvent, "inputEvent");
            this.b = inputEvent;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public z9f(@dza List<? extends Uri> list, @k1b InputEvent inputEvent) {
        t08.checkNotNullParameter(list, "registrationUris");
        this.a = list;
        this.b = inputEvent;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z9f)) {
            return false;
        }
        z9f z9fVar = (z9f) obj;
        return t08.areEqual(this.a, z9fVar.a) && t08.areEqual(this.b, z9fVar.b);
    }

    @k1b
    public final InputEvent getInputEvent() {
        return this.b;
    }

    @dza
    public final List<Uri> getRegistrationUris() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode();
        InputEvent inputEvent = this.b;
        return inputEvent != null ? (iHashCode * 31) + inputEvent.hashCode() : iHashCode;
    }

    @dza
    public String toString() {
        return "AppSourcesRegistrationRequest { " + ("RegistrationUris=[" + this.a + "], InputEvent=" + this.b) + " }";
    }

    public /* synthetic */ z9f(List list, InputEvent inputEvent, int i, oo3 oo3Var) {
        this(list, (i & 2) != 0 ? null : inputEvent);
    }
}
