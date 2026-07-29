package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class br7 {

    public class a extends br7 {
        @Override // defpackage.br7
        @l1b
        public ar7 createInputMerger(@kya String className) {
            return null;
        }
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static br7 getDefaultInputMergerFactory() {
        return new a();
    }

    @l1b
    public abstract ar7 createInputMerger(@kya String className);

    @fpd({fpd.a.LIBRARY_GROUP})
    @l1b
    public final ar7 createInputMergerWithDefaultFallback(@kya String className) {
        ar7 ar7VarCreateInputMerger = createInputMerger(className);
        return ar7VarCreateInputMerger == null ? ar7.fromClassName(className) : ar7VarCreateInputMerger;
    }
}
