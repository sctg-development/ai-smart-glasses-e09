package defpackage;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class et6 {

    @dza
    public final List<dfg> a;

    @dza
    public final List<ot4> b;

    @s55.b
    public et6(@dza List<dfg> list, @dza List<ot4> list2) {
        t08.checkNotNullParameter(list, "topics");
        t08.checkNotNullParameter(list2, "encryptedTopics");
        this.a = list;
        this.b = list2;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof et6)) {
            return false;
        }
        et6 et6Var = (et6) obj;
        if (this.a.size() == et6Var.a.size() && this.b.size() == et6Var.b.size()) {
            return t08.areEqual(new HashSet(this.a), new HashSet(et6Var.a)) && t08.areEqual(new HashSet(this.b), new HashSet(et6Var.b));
        }
        return false;
    }

    @dza
    public final List<ot4> getEncryptedTopics() {
        return this.b;
    }

    @dza
    public final List<dfg> getTopics() {
        return this.a;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    @dza
    public String toString() {
        return "GetTopicsResponse: Topics=" + this.a + ", EncryptedTopics=" + this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public et6(@dza List<dfg> list) {
        this(list, t82.emptyList());
        t08.checkNotNullParameter(list, "topics");
    }
}
