package defpackage;

import androidx.work.ListenableWorker;
import androidx.work.OverwritingInputMerger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class gob extends oxh {

    public static final class a extends oxh.a<a, gob> {
        public a(@kya Class<? extends ListenableWorker> workerClass) {
            super(workerClass);
            this.c.d = OverwritingInputMerger.class.getName();
        }

        @Override // oxh.a
        @kya
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public gob a() {
            if (this.a && this.c.j.requiresDeviceIdle()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new gob(this);
        }

        @Override // oxh.a
        @kya
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a b() {
            return this;
        }

        @kya
        public a setInputMerger(@kya Class<? extends ar7> inputMerger) {
            this.c.d = inputMerger.getName();
            return this;
        }
    }

    public gob(a builder) {
        super(builder.b, builder.c, builder.d);
    }

    @kya
    public static gob from(@kya Class<? extends ListenableWorker> workerClass) {
        return new a(workerClass).build();
    }

    @kya
    public static List<gob> from(@kya List<Class<? extends ListenableWorker>> workerClasses) {
        ArrayList arrayList = new ArrayList(workerClasses.size());
        Iterator<Class<? extends ListenableWorker>> it = workerClasses.iterator();
        while (it.hasNext()) {
            arrayList.add(new a(it.next()).build());
        }
        return arrayList;
    }
}
