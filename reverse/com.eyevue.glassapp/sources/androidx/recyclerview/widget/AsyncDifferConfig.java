package androidx.recyclerview.widget;

import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public final class AsyncDifferConfig<T> {

    @kya
    private final Executor mBackgroundThreadExecutor;

    @kya
    private final DiffUtil.ItemCallback<T> mDiffCallback;

    @l1b
    private final Executor mMainThreadExecutor;

    public static final class Builder<T> {
        private static Executor sDiffExecutor;
        private static final Object sExecutorLock = new Object();
        private Executor mBackgroundThreadExecutor;
        private final DiffUtil.ItemCallback<T> mDiffCallback;

        @l1b
        private Executor mMainThreadExecutor;

        public Builder(@kya DiffUtil.ItemCallback<T> itemCallback) {
            this.mDiffCallback = itemCallback;
        }

        @kya
        public AsyncDifferConfig<T> build() {
            if (this.mBackgroundThreadExecutor == null) {
                synchronized (sExecutorLock) {
                    try {
                        if (sDiffExecutor == null) {
                            sDiffExecutor = Executors.newFixedThreadPool(2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.mBackgroundThreadExecutor = sDiffExecutor;
            }
            return new AsyncDifferConfig<>(this.mMainThreadExecutor, this.mBackgroundThreadExecutor, this.mDiffCallback);
        }

        @kya
        public Builder<T> setBackgroundThreadExecutor(@l1b Executor executor) {
            this.mBackgroundThreadExecutor = executor;
            return this;
        }

        @kya
        @fpd({fpd.a.LIBRARY})
        public Builder<T> setMainThreadExecutor(@l1b Executor executor) {
            this.mMainThreadExecutor = executor;
            return this;
        }
    }

    public AsyncDifferConfig(@l1b Executor executor, @kya Executor executor2, @kya DiffUtil.ItemCallback<T> itemCallback) {
        this.mMainThreadExecutor = executor;
        this.mBackgroundThreadExecutor = executor2;
        this.mDiffCallback = itemCallback;
    }

    @kya
    public Executor getBackgroundThreadExecutor() {
        return this.mBackgroundThreadExecutor;
    }

    @kya
    public DiffUtil.ItemCallback<T> getDiffCallback() {
        return this.mDiffCallback;
    }

    @fpd({fpd.a.LIBRARY})
    @l1b
    public Executor getMainThreadExecutor() {
        return this.mMainThreadExecutor;
    }
}
