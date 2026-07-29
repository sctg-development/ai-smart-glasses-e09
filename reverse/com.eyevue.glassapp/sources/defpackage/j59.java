package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class j59 {
    public static final j59 c = new a().build();
    public final String a;
    public final List<w49> b;

    public static final class a {
        public String a = "";
        public List<w49> b = new ArrayList();

        public a addLogEventDropped(w49 w49Var) {
            this.b.add(w49Var);
            return this;
        }

        public j59 build() {
            return new j59(this.a, Collections.unmodifiableList(this.b));
        }

        public a setLogEventDroppedList(List<w49> list) {
            this.b = list;
            return this;
        }

        public a setLogSource(String str) {
            this.a = str;
            return this;
        }
    }

    public j59(String str, List<w49> list) {
        this.a = str;
        this.b = list;
    }

    public static j59 getDefaultInstance() {
        return c;
    }

    public static a newBuilder() {
        return new a();
    }

    @us4.a(name = "logEventDropped")
    @czc(tag = 2)
    public List<w49> getLogEventDroppedList() {
        return this.b;
    }

    @czc(tag = 1)
    public String getLogSource() {
        return this.a;
    }
}
