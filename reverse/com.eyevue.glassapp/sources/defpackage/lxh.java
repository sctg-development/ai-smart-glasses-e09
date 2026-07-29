package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class lxh {
    public final List<UUID> a;
    public final List<String> b;
    public final List<String> c;
    public final List<wwh.a> d;

    public static final class a {
        public List<UUID> a = new ArrayList();
        public List<String> b = new ArrayList();
        public List<String> c = new ArrayList();
        public List<wwh.a> d = new ArrayList();

        private a() {
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public static a fromIds(@kya List<UUID> ids) {
            a aVar = new a();
            aVar.addIds(ids);
            return aVar;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public static a fromStates(@kya List<wwh.a> states) {
            a aVar = new a();
            aVar.addStates(states);
            return aVar;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public static a fromTags(@kya List<String> tags) {
            a aVar = new a();
            aVar.addTags(tags);
            return aVar;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public static a fromUniqueWorkNames(@kya List<String> uniqueWorkNames) {
            a aVar = new a();
            aVar.addUniqueWorkNames(uniqueWorkNames);
            return aVar;
        }

        @kya
        public a addIds(@kya List<UUID> ids) {
            this.a.addAll(ids);
            return this;
        }

        @kya
        public a addStates(@kya List<wwh.a> states) {
            this.d.addAll(states);
            return this;
        }

        @kya
        public a addTags(@kya List<String> tags) {
            this.c.addAll(tags);
            return this;
        }

        @kya
        public a addUniqueWorkNames(@kya List<String> uniqueWorkNames) {
            this.b.addAll(uniqueWorkNames);
            return this;
        }

        @kya
        public lxh build() {
            if (this.a.isEmpty() && this.b.isEmpty() && this.c.isEmpty() && this.d.isEmpty()) {
                throw new IllegalArgumentException("Must specify ids, uniqueNames, tags or states when building a WorkQuery");
            }
            return new lxh(this);
        }
    }

    public lxh(@kya a builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.c = builder.c;
        this.d = builder.d;
    }

    @kya
    public List<UUID> getIds() {
        return this.a;
    }

    @kya
    public List<wwh.a> getStates() {
        return this.d;
    }

    @kya
    public List<String> getTags() {
        return this.c;
    }

    @kya
    public List<String> getUniqueWorkNames() {
        return this.b;
    }
}
