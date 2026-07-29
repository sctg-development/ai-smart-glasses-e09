package defpackage;

import com.blankj.utilcode.util.f;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public class l99 implements htc<String> {
    public static final int b = 0;
    public final int a;

    public static final class a extends ah8 implements dm6<String> {
        public final /* synthetic */ gdd.f a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(gdd.f fVar, int i) {
            super(0);
            this.a = fVar;
            this.b = i;
        }

        @Override // defpackage.dm6
        @k1b
        public final String invoke() {
            List list = m99.a;
            gdd.f fVar = this.a;
            int i = fVar.a;
            fVar.a = i + 1;
            return (String) list.get(i % this.b);
        }
    }

    public l99(int i) {
        this.a = i;
    }

    private final String generateLoremIpsum(int i) {
        return xge.joinToString$default(xge.take(kge.generateSequence(new a(new gdd.f(), m99.a.size())), i), f.z, null, null, 0, null, null, 62, null);
    }

    @Override // defpackage.htc
    @dza
    public yfe<String> getValues() {
        return kge.sequenceOf(generateLoremIpsum(this.a));
    }

    public l99() {
        this(500);
    }
}
