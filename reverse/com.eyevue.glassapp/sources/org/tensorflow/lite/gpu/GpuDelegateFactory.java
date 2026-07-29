package org.tensorflow.lite.gpu;

import java.lang.reflect.InvocationTargetException;
import org.tensorflow.lite.Delegate;
import org.tensorflow.lite.DelegateFactory;
import org.tensorflow.lite.RuntimeFlavor;

/* JADX INFO: loaded from: classes7.dex */
public class GpuDelegateFactory implements DelegateFactory {
    private static final String GPU_DELEGATE_CLASS_NAME = "GpuDelegate";
    private final Options options;

    /* JADX INFO: renamed from: org.tensorflow.lite.gpu.GpuDelegateFactory$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$tensorflow$lite$RuntimeFlavor;

        static {
            int[] iArr = new int[RuntimeFlavor.values().length];
            $SwitchMap$org$tensorflow$lite$RuntimeFlavor = iArr;
            try {
                iArr[RuntimeFlavor.APPLICATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$tensorflow$lite$RuntimeFlavor[RuntimeFlavor.SYSTEM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class Options {
        public static final int INFERENCE_PREFERENCE_FAST_SINGLE_ANSWER = 0;
        public static final int INFERENCE_PREFERENCE_SUSTAINED_SPEED = 1;
        private boolean precisionLossAllowed = true;
        boolean quantizedModelsAllowed = true;
        int inferencePreference = 0;
        String serializationDir = null;
        String modelToken = null;
        GpuBackend forceBackend = GpuBackend.UNSET;

        public enum GpuBackend {
            UNSET(0),
            OPENCL(1),
            OPENGL(2);

            private final int value;

            GpuBackend(int value) {
                this.value = value;
            }

            public int value() {
                return this.value;
            }
        }

        public boolean areQuantizedModelsAllowed() {
            return this.quantizedModelsAllowed;
        }

        public GpuBackend getForceBackend() {
            return this.forceBackend;
        }

        public int getInferencePreference() {
            return this.inferencePreference;
        }

        public String getModelToken() {
            return this.modelToken;
        }

        public String getSerializationDir() {
            return this.serializationDir;
        }

        public boolean isPrecisionLossAllowed() {
            return this.precisionLossAllowed;
        }

        public Options setForceBackend(GpuBackend forceBackend) {
            this.forceBackend = forceBackend;
            return this;
        }

        public Options setInferencePreference(int preference) {
            this.inferencePreference = preference;
            return this;
        }

        public Options setPrecisionLossAllowed(boolean precisionLossAllowed) {
            this.precisionLossAllowed = precisionLossAllowed;
            return this;
        }

        public Options setQuantizedModelsAllowed(boolean quantizedModelsAllowed) {
            this.quantizedModelsAllowed = quantizedModelsAllowed;
            return this;
        }

        public Options setSerializationParams(String serializationDir, String modelToken) {
            this.serializationDir = serializationDir;
            this.modelToken = modelToken;
            return this;
        }
    }

    public GpuDelegateFactory() {
        this(new Options());
    }

    @Override // org.tensorflow.lite.DelegateFactory
    public Delegate create(RuntimeFlavor runtimeFlavor) {
        String str;
        int i = AnonymousClass1.$SwitchMap$org$tensorflow$lite$RuntimeFlavor[runtimeFlavor.ordinal()];
        if (i == 1) {
            str = "org.tensorflow.lite.gpu";
        } else {
            if (i != 2) {
                throw new IllegalArgumentException("Unsupported runtime flavor " + runtimeFlavor);
            }
            str = "com.google.android.gms.tflite.gpu";
        }
        try {
            return (Delegate) Class.forName(str + "." + GPU_DELEGATE_CLASS_NAME).getDeclaredConstructor(Options.class).newInstance(this.options);
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            throw new IllegalStateException("Error creating GPU delegate", e);
        }
    }

    public GpuDelegateFactory(Options options) {
        this.options = options;
    }
}
