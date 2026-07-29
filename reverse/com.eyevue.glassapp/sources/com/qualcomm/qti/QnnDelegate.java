package com.qualcomm.qti;

import java.util.HashMap;
import org.tensorflow.lite.Delegate;
import org.tensorflow.lite.TensorFlowLite;

/* JADX INFO: loaded from: classes5.dex */
public class QnnDelegate implements Delegate, AutoCloseable {
    public static final long c = 0;
    public static final String d = "qnn_delegate_jni";
    public static volatile boolean e = false;
    public long a;
    public boolean b;

    public static final class Options {
        public a a = a.UNDEFINED_BACKEND;
        public String b = null;
        public String c = null;
        public f d = f.GPU_PRECISION_USER_PROVIDED;
        public e e = e.GPU_PERFORMANCE_HIGH;
        public j f = j.HTP_PERFORMANCE_DEFAULT;
        public k g = k.HTP_PRECISION_FP16;
        public h h = h.HTP_PD_SESSION_UNSIGNED;
        public g i = g.HTP_OPTIMIZE_FOR_INFERENCE;
        public i j = i.HTP_PERF_CTRL_MANUAL;
        public l k = l.HTP_CONV_HMX_ON;
        public m l = m.HTP_FOLD_RELU_OFF;
        public d m = d.DSP_PERFORMANCE_DEFAULT;
        public b n = b.DSP_PD_SESSION_UNSIGNED;
        public c o = c.DSP_PERF_CTRL_MANUAL;
        public n p = n.LOG_OFF;
        public p q = p.PROFILING_OFF;
        public o[] r = null;
        public String s = null;
        public String t = null;
        public int[] u = null;
        public int[] v = null;

        public enum a {
            UNDEFINED_BACKEND(0),
            GPU_BACKEND(1),
            HTP_BACKEND(2),
            DSP_BACKEND(3);

            public final int a;

            a(final int newValue) {
                this.a = newValue;
            }

            public int getValue() {
                return this.a;
            }
        }

        public enum b {
            DSP_PD_SESSION_UNSIGNED(0),
            DSP_PD_SESSION_SIGNED(1),
            DSP_PD_SESSION_ADAPTIVE(2);

            public final int a;

            b(final int newValue) {
                this.a = newValue;
            }

            public int getValue() {
                return this.a;
            }
        }

        public enum c {
            DSP_PERF_CTRL_MANUAL(0),
            DSP_PERF_CTRL_AUTO(1);

            public final int a;

            c(final int newValue) {
                this.a = newValue;
            }

            public int getValue() {
                return this.a;
            }
        }

        public enum d {
            DSP_PERFORMANCE_DEFAULT(0),
            DSP_PERFORMANCE_SUSTAINED_HIGH_PERFORMANCE(1),
            DSP_PERFORMANCE_BURST(2),
            DSP_PERFORMANCE_HIGH_PERFORMANCE(3),
            DSP_PERFORMANCE_POWER_SAVER(4),
            DSP_PERFORMANCE_LOW_POWER_SAVER(5),
            DSP_PERFORMANCE_HIGH_POWER_SAVER(6),
            DSP_PERFORMANCE_LOW_BALANCE(7),
            DSP_PERFORMANCE_BALANCE(8);

            public final int a;

            d(final int newValue) {
                this.a = newValue;
            }

            public int getValue() {
                return this.a;
            }
        }

        public enum e {
            GPU_PERFORMANCE_DEFAULT(0),
            GPU_PERFORMANCE_HIGH(1),
            GPU_PERFORMANCE_NORMAL(2),
            GPU_PERFORMANCE_LOW(3);

            public final int a;

            e(final int newValue) {
                this.a = newValue;
            }

            public int getValue() {
                return this.a;
            }
        }

        public enum f {
            GPU_PRECISION_USER_PROVIDED(0),
            GPU_PRECISION_FP32(1),
            GPU_PRECISION_FP16(2),
            GPU_PRECISION_HYBRID(3);

            public final int a;

            f(final int newValue) {
                this.a = newValue;
            }

            public int getValue() {
                return this.a;
            }
        }

        public enum g {
            HTP_OPTIMIZE_FOR_INFERENCE(0),
            HTP_OPTIMIZE_FOR_PREPARE(1),
            HTP_OPTIMIZE_FOR_INFERENCE_O3(2);

            public final int a;

            g(final int newValue) {
                this.a = newValue;
            }

            public int getValue() {
                return this.a;
            }
        }

        public enum h {
            HTP_PD_SESSION_UNSIGNED(0),
            HTP_PD_SESSION_SIGNED(1);

            public final int a;

            h(final int newValue) {
                this.a = newValue;
            }

            public int getValue() {
                return this.a;
            }
        }

        public enum i {
            HTP_PERF_CTRL_MANUAL(0),
            HTP_PERF_CTRL_AUTO(1);

            public final int a;

            i(final int newValue) {
                this.a = newValue;
            }

            public int getValue() {
                return this.a;
            }
        }

        public enum j {
            HTP_PERFORMANCE_DEFAULT(0),
            HTP_PERFORMANCE_SUSTAINED_HIGH_PERFORMANCE(1),
            HTP_PERFORMANCE_BURST(2),
            HTP_PERFORMANCE_HIGH_PERFORMANCE(3),
            HTP_PERFORMANCE_POWER_SAVER(4),
            HTP_PERFORMANCE_LOW_POWER_SAVER(5),
            HTP_PERFORMANCE_HIGH_POWER_SAVER(6),
            HTP_PERFORMANCE_LOW_BALANCE(7),
            HTP_PERFORMANCE_BALANCE(8);

            public final int a;

            j(final int newValue) {
                this.a = newValue;
            }

            public int getValue() {
                return this.a;
            }
        }

        public enum k {
            HTP_PRECISION_QUANTIZED(0),
            HTP_PRECISION_FP16(1);

            public final int a;

            k(final int newValue) {
                this.a = newValue;
            }

            public int getValue() {
                return this.a;
            }
        }

        public enum l {
            HTP_CONV_HMX_OFF(0),
            HTP_CONV_HMX_ON(1);

            public final int a;

            l(final int newValue) {
                this.a = newValue;
            }

            public int getValue() {
                return this.a;
            }
        }

        public enum m {
            HTP_FOLD_RELU_OFF(0),
            HTP_FOLD_RELU_ON(1);

            public final int a;

            m(final int newValue) {
                this.a = newValue;
            }

            public int getValue() {
                return this.a;
            }
        }

        public enum n {
            LOG_OFF(0),
            LOG_LEVEL_ERROR(1),
            LOG_LEVEL_WARN(2),
            LOG_LEVEL_INFO(3),
            LOG_LEVEL_VERBOSE(4),
            LOG_LEVEL_DEBUG(5);

            public final int a;

            n(final int newValue) {
                this.a = newValue;
            }

            public int getValue() {
                return this.a;
            }
        }

        public static final class o {
            public String a;
            public String b;
            public String c;
            public String d;
            public HashMap<String, String> e;

            public o(String name, String path, String provider, String target, HashMap<String, String> opsMap) {
                this.e = null;
                this.a = name;
                this.b = path;
                this.c = provider;
                this.d = target;
                this.e = new HashMap<>(opsMap);
            }

            public String getInterfaceProvider() {
                return this.c;
            }

            public String getOpPackageName() {
                return this.a;
            }

            public String getOpPackagePath() {
                return this.b;
            }

            public String getOpPackageTarget() {
                return this.d;
            }

            public HashMap<String, String> getOpsMap() {
                return this.e;
            }
        }

        public enum p {
            PROFILING_OFF(0),
            BASIC_PROFILING(1),
            DETAILED_PROFILING(2),
            LINTING_PROFILING(3);

            public final int a;

            p(final int newValue) {
                this.a = newValue;
            }

            public int getValue() {
                return this.a;
            }
        }

        public int getBackendType() {
            return this.a.getValue();
        }

        public String getCacheDir() {
            return this.s;
        }

        public int getDspPdSession() {
            return this.n.getValue();
        }

        public int getDspPerfCtrlStrategy() {
            return this.o.getValue();
        }

        public int getDspPerformanceMode() {
            return this.o.getValue();
        }

        public int getGpuPerformanceMode() {
            return this.e.getValue();
        }

        public int getGpuPrecision() {
            return this.d.getValue();
        }

        public int getHtpOptimizationStrategy() {
            return this.i.getValue();
        }

        public int getHtpPdSession() {
            return this.h.getValue();
        }

        public int getHtpPerfCtrlStrategy() {
            return this.j.getValue();
        }

        public int getHtpPerformanceMode() {
            return this.f.getValue();
        }

        public int getHtpPrecision() {
            return this.g.getValue();
        }

        public int getHtpUseConvHmx() {
            return this.k.getValue();
        }

        public int getHtpUseFoldRelu() {
            return this.l.getValue();
        }

        public String getLibraryPath() {
            return this.b;
        }

        public int getLogLevel() {
            return this.p.getValue();
        }

        public String getModelToken() {
            return this.t;
        }

        public o[] getOpPackageInfos() {
            return this.r;
        }

        public int getOpPackageInfosLength() {
            o[] oVarArr = this.r;
            if (oVarArr == null) {
                return 0;
            }
            return oVarArr.length;
        }

        public int getProfiling() {
            return this.q.getValue();
        }

        public String getSkelLibraryDir() {
            return this.c;
        }

        public int[] getSkipNodeIds() {
            return this.u;
        }

        public int[] getSkipOps() {
            return this.v;
        }

        public void setBackendType(a input) {
            this.a = input;
        }

        public void setCacheDir(String input) {
            this.s = input;
        }

        public void setDspOptions(d mode, b pdSession) {
            this.m = mode;
            this.n = pdSession;
        }

        public void setDspPdSession(b pdSession) {
            this.n = pdSession;
        }

        public void setDspPerfCtrlStrategy(c perfCtrl) {
            this.o = perfCtrl;
        }

        public void setDspPerformanceMode(d mode) {
            this.m = mode;
        }

        public void setGpuOptions(e mode, f precision) {
            this.e = mode;
            this.d = precision;
        }

        public void setGpuPerformanceMode(e mode) {
            this.e = mode;
        }

        public void setGpuPrecision(f precision) {
            this.d = precision;
        }

        public void setHtpOptimizationStrategy(g optimizationStrategy) {
            this.i = optimizationStrategy;
        }

        public void setHtpOptions(j mode, k precision, h pdSession, g optimizationStrategy) {
            this.f = mode;
            this.g = precision;
            this.h = pdSession;
            this.i = optimizationStrategy;
        }

        public void setHtpPdSession(h pdSession) {
            this.h = pdSession;
        }

        public void setHtpPerfCtrlStrategy(i perfCtrl) {
            this.j = perfCtrl;
        }

        public void setHtpPerformanceMode(j mode) {
            this.f = mode;
        }

        public void setHtpPrecision(k precision) {
            this.g = precision;
        }

        public void setHtpUseConvHmx(l useConvHmx) {
            this.k = useConvHmx;
        }

        public void setHtpUseFoldRelu(m useFoldRelu) {
            this.l = useFoldRelu;
        }

        public void setLibraryPath(String input) {
            this.b = input;
        }

        public void setLogLevel(n input) {
            this.p = input;
        }

        public void setModelToken(String input) {
            this.t = input;
        }

        public void setOpPackageOptions(o[] info) {
            int length = info.length;
            this.r = new o[length];
            for (int i2 = 0; i2 < length; i2++) {
                this.r[i2] = new o(info[i2].getOpPackageName(), info[i2].getOpPackagePath(), info[i2].getInterfaceProvider(), info[i2].getOpPackageTarget(), info[i2].getOpsMap());
            }
        }

        public void setProfiling(p input) {
            this.q = input;
        }

        public void setSkelLibraryDir(String input) {
            this.c = input;
        }

        public void setSkipNodeIds(int[] ids) {
            if (ids == null) {
                return;
            }
            int length = ids.length;
            this.u = new int[length];
            for (int i2 = 0; i2 < length; i2++) {
                this.u[i2] = ids[i2];
            }
        }

        public void setSkipOps(int[] ops) {
            if (ops == null) {
                return;
            }
            int length = ops.length;
            this.v = new int[length];
            for (int i2 = 0; i2 < length; i2++) {
                this.v[i2] = ops[i2];
            }
        }
    }

    public enum a {
        HTP_RUNTIME_QUANTIZED(0),
        HTP_RUNTIME_FP16(1),
        GPU_RUNTIME(2),
        DSP_RUNTIME(3),
        INVALID(99);

        public final int a;

        a(final int newValue) {
            this.a = newValue;
        }

        public int getValue() {
            return this.a;
        }
    }

    public enum b {
        PerformanceVote(0),
        PerformanceRelease(1);

        public final int a;

        b(final int newValue) {
            this.a = newValue;
        }

        public int getValue() {
            return this.a;
        }
    }

    public QnnDelegate(Options options) throws UnsupportedOperationException {
        this.a = 0L;
        this.b = true;
        ensureJNILibraryLoaded();
        TensorFlowLite.init();
        long jCreateDelegate = createDelegate(options);
        this.a = jCreateDelegate;
        if (jCreateDelegate == 0) {
            throw new UnsupportedOperationException("ERROR: Creation of QnnDelegate failed, return DELEGATE_HANDLE_INVALID.");
        }
        this.b = hasCapability(optionsToCapability(options).getValue(), a.INVALID.getValue());
    }

    public static native boolean QnnDelegateHasCapability(int capability);

    public static boolean checkCapability(a cap) {
        ensureJNILibraryLoaded();
        return QnnDelegateHasCapability(cap.getValue());
    }

    private static native long createDelegate(Options option);

    private static native void deleteDelegate(long delegateHandle);

    private native boolean enableHtpHeartbeat(long delegateHandle);

    private static void ensureJNILibraryLoaded() {
        if (e) {
            return;
        }
        try {
            System.loadLibrary(d);
            e = true;
        } catch (Exception e2) {
            throw new UnsupportedOperationException("Failed to load QNN Delegate JNI library: " + e2);
        }
    }

    private static native int getApiVersionMajor();

    private static native int getApiVersionMinor();

    private static native int getApiVersionPatch();

    private native byte[] getProfilingResultImp(long delegateHandle);

    public static int[] getVersion() {
        return new int[]{getApiVersionMajor(), getApiVersionMinor(), getApiVersionPatch()};
    }

    private static native boolean hasCapability(int cap, int invalid_val);

    private static a optionsToCapability(Options options) {
        a aVar = a.INVALID;
        if (options.a == Options.a.HTP_BACKEND) {
            if (options.g == Options.k.HTP_PRECISION_QUANTIZED) {
                return a.HTP_RUNTIME_QUANTIZED;
            }
            return options.g == Options.k.HTP_PRECISION_FP16 ? a.HTP_RUNTIME_FP16 : aVar;
        }
        if (options.a == Options.a.GPU_BACKEND) {
            return a.GPU_RUNTIME;
        }
        return options.a == Options.a.DSP_BACKEND ? a.DSP_RUNTIME : aVar;
    }

    private static native void setPerf(long delegateHandle, int action);

    @Override // org.tensorflow.lite.Delegate, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.a;
        if (j != 0) {
            deleteDelegate(j);
            this.a = 0L;
        }
    }

    public boolean enableHtpQuickResponse() {
        return enableHtpHeartbeat(this.a);
    }

    @Override // org.tensorflow.lite.Delegate
    public long getNativeHandle() {
        return this.a;
    }

    public byte[] getProfilingResult() {
        long j = this.a;
        return j == 0 ? new byte[0] : getProfilingResultImp(j);
    }

    public boolean isAvailable() {
        return this.b;
    }

    public void performanceRelease() {
        long j = this.a;
        if (j == 0) {
            return;
        }
        setPerf(j, b.PerformanceRelease.getValue());
    }

    public void performanceVote() {
        long j = this.a;
        if (j == 0) {
            return;
        }
        setPerf(j, b.PerformanceVote.getValue());
    }
}
