package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ele extends nq6<ele, b> implements tle {
    public static final int APIS_FIELD_NUMBER = 3;
    public static final int AUTHENTICATION_FIELD_NUMBER = 11;
    public static final int BACKEND_FIELD_NUMBER = 8;
    public static final int BILLING_FIELD_NUMBER = 26;
    public static final int CONFIG_VERSION_FIELD_NUMBER = 20;
    public static final int CONTEXT_FIELD_NUMBER = 12;
    public static final int CONTROL_FIELD_NUMBER = 21;
    private static final ele DEFAULT_INSTANCE;
    public static final int DOCUMENTATION_FIELD_NUMBER = 6;
    public static final int ENDPOINTS_FIELD_NUMBER = 18;
    public static final int ENUMS_FIELD_NUMBER = 5;
    public static final int HTTP_FIELD_NUMBER = 9;
    public static final int ID_FIELD_NUMBER = 33;
    public static final int LOGGING_FIELD_NUMBER = 27;
    public static final int LOGS_FIELD_NUMBER = 23;
    public static final int METRICS_FIELD_NUMBER = 24;
    public static final int MONITORED_RESOURCES_FIELD_NUMBER = 25;
    public static final int MONITORING_FIELD_NUMBER = 28;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<ele> PARSER = null;
    public static final int PRODUCER_PROJECT_ID_FIELD_NUMBER = 22;
    public static final int QUOTA_FIELD_NUMBER = 10;
    public static final int SOURCE_INFO_FIELD_NUMBER = 37;
    public static final int SYSTEM_PARAMETERS_FIELD_NUMBER = 29;
    public static final int TITLE_FIELD_NUMBER = 2;
    public static final int TYPES_FIELD_NUMBER = 4;
    public static final int USAGE_FIELD_NUMBER = 15;
    private kg0 authentication_;
    private vl0 backend_;
    private tz0 billing_;
    private int bitField0_;
    private sxg configVersion_;
    private bx2 context_;
    private jz2 control_;
    private hc4 documentation_;
    private ba7 http_;
    private k69 logging_;
    private yha monitoring_;
    private x5d quota_;
    private r9f sourceInfo_;
    private xuf systemParameters_;
    private s6h usage_;
    private String name_ = "";
    private String id_ = "";
    private String title_ = "";
    private String producerProjectId_ = "";
    private cx7.k<g00> apis_ = nq6.x();
    private cx7.k<bug> types_ = nq6.x();
    private cx7.k<kv4> enums_ = nq6.x();
    private cx7.k<ut4> endpoints_ = nq6.x();
    private cx7.k<s49> logs_ = nq6.x();
    private cx7.k<tea> metrics_ = nq6.x();
    private cx7.k<sha> monitoredResources_ = nq6.x();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[nq6.i.values().length];
            a = iArr;
            try {
                iArr[nq6.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[nq6.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[nq6.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[nq6.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[nq6.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[nq6.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[nq6.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class b extends nq6.b<ele, b> implements tle {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllApis(Iterable<? extends g00> iterable) {
            e();
            ((ele) this.b).addAllApis(iterable);
            return this;
        }

        public b addAllEndpoints(Iterable<? extends ut4> iterable) {
            e();
            ((ele) this.b).addAllEndpoints(iterable);
            return this;
        }

        public b addAllEnums(Iterable<? extends kv4> iterable) {
            e();
            ((ele) this.b).addAllEnums(iterable);
            return this;
        }

        public b addAllLogs(Iterable<? extends s49> iterable) {
            e();
            ((ele) this.b).addAllLogs(iterable);
            return this;
        }

        public b addAllMetrics(Iterable<? extends tea> iterable) {
            e();
            ((ele) this.b).addAllMetrics(iterable);
            return this;
        }

        public b addAllMonitoredResources(Iterable<? extends sha> iterable) {
            e();
            ((ele) this.b).addAllMonitoredResources(iterable);
            return this;
        }

        public b addAllTypes(Iterable<? extends bug> iterable) {
            e();
            ((ele) this.b).addAllTypes(iterable);
            return this;
        }

        public b addApis(g00 g00Var) {
            e();
            ((ele) this.b).addApis(g00Var);
            return this;
        }

        public b addEndpoints(ut4 ut4Var) {
            e();
            ((ele) this.b).addEndpoints(ut4Var);
            return this;
        }

        public b addEnums(kv4 kv4Var) {
            e();
            ((ele) this.b).addEnums(kv4Var);
            return this;
        }

        public b addLogs(s49 s49Var) {
            e();
            ((ele) this.b).addLogs(s49Var);
            return this;
        }

        public b addMetrics(tea teaVar) {
            e();
            ((ele) this.b).addMetrics(teaVar);
            return this;
        }

        public b addMonitoredResources(sha shaVar) {
            e();
            ((ele) this.b).addMonitoredResources(shaVar);
            return this;
        }

        public b addTypes(bug bugVar) {
            e();
            ((ele) this.b).addTypes(bugVar);
            return this;
        }

        public b clearApis() {
            e();
            ((ele) this.b).clearApis();
            return this;
        }

        public b clearAuthentication() {
            e();
            ((ele) this.b).clearAuthentication();
            return this;
        }

        public b clearBackend() {
            e();
            ((ele) this.b).clearBackend();
            return this;
        }

        public b clearBilling() {
            e();
            ((ele) this.b).clearBilling();
            return this;
        }

        public b clearConfigVersion() {
            e();
            ((ele) this.b).clearConfigVersion();
            return this;
        }

        public b clearContext() {
            e();
            ((ele) this.b).clearContext();
            return this;
        }

        public b clearControl() {
            e();
            ((ele) this.b).clearControl();
            return this;
        }

        public b clearDocumentation() {
            e();
            ((ele) this.b).clearDocumentation();
            return this;
        }

        public b clearEndpoints() {
            e();
            ((ele) this.b).clearEndpoints();
            return this;
        }

        public b clearEnums() {
            e();
            ((ele) this.b).clearEnums();
            return this;
        }

        public b clearHttp() {
            e();
            ((ele) this.b).clearHttp();
            return this;
        }

        public b clearId() {
            e();
            ((ele) this.b).clearId();
            return this;
        }

        public b clearLogging() {
            e();
            ((ele) this.b).clearLogging();
            return this;
        }

        public b clearLogs() {
            e();
            ((ele) this.b).clearLogs();
            return this;
        }

        public b clearMetrics() {
            e();
            ((ele) this.b).clearMetrics();
            return this;
        }

        public b clearMonitoredResources() {
            e();
            ((ele) this.b).clearMonitoredResources();
            return this;
        }

        public b clearMonitoring() {
            e();
            ((ele) this.b).clearMonitoring();
            return this;
        }

        public b clearName() {
            e();
            ((ele) this.b).clearName();
            return this;
        }

        public b clearProducerProjectId() {
            e();
            ((ele) this.b).clearProducerProjectId();
            return this;
        }

        public b clearQuota() {
            e();
            ((ele) this.b).clearQuota();
            return this;
        }

        public b clearSourceInfo() {
            e();
            ((ele) this.b).clearSourceInfo();
            return this;
        }

        public b clearSystemParameters() {
            e();
            ((ele) this.b).clearSystemParameters();
            return this;
        }

        public b clearTitle() {
            e();
            ((ele) this.b).clearTitle();
            return this;
        }

        public b clearTypes() {
            e();
            ((ele) this.b).clearTypes();
            return this;
        }

        public b clearUsage() {
            e();
            ((ele) this.b).clearUsage();
            return this;
        }

        @Override // defpackage.tle
        public g00 getApis(int i) {
            return ((ele) this.b).getApis(i);
        }

        @Override // defpackage.tle
        public int getApisCount() {
            return ((ele) this.b).getApisCount();
        }

        @Override // defpackage.tle
        public List<g00> getApisList() {
            return Collections.unmodifiableList(((ele) this.b).getApisList());
        }

        @Override // defpackage.tle
        public kg0 getAuthentication() {
            return ((ele) this.b).getAuthentication();
        }

        @Override // defpackage.tle
        public vl0 getBackend() {
            return ((ele) this.b).getBackend();
        }

        @Override // defpackage.tle
        public tz0 getBilling() {
            return ((ele) this.b).getBilling();
        }

        @Override // defpackage.tle
        public sxg getConfigVersion() {
            return ((ele) this.b).getConfigVersion();
        }

        @Override // defpackage.tle
        public bx2 getContext() {
            return ((ele) this.b).getContext();
        }

        @Override // defpackage.tle
        public jz2 getControl() {
            return ((ele) this.b).getControl();
        }

        @Override // defpackage.tle
        public hc4 getDocumentation() {
            return ((ele) this.b).getDocumentation();
        }

        @Override // defpackage.tle
        public ut4 getEndpoints(int i) {
            return ((ele) this.b).getEndpoints(i);
        }

        @Override // defpackage.tle
        public int getEndpointsCount() {
            return ((ele) this.b).getEndpointsCount();
        }

        @Override // defpackage.tle
        public List<ut4> getEndpointsList() {
            return Collections.unmodifiableList(((ele) this.b).getEndpointsList());
        }

        @Override // defpackage.tle
        public kv4 getEnums(int i) {
            return ((ele) this.b).getEnums(i);
        }

        @Override // defpackage.tle
        public int getEnumsCount() {
            return ((ele) this.b).getEnumsCount();
        }

        @Override // defpackage.tle
        public List<kv4> getEnumsList() {
            return Collections.unmodifiableList(((ele) this.b).getEnumsList());
        }

        @Override // defpackage.tle
        public ba7 getHttp() {
            return ((ele) this.b).getHttp();
        }

        @Override // defpackage.tle
        public String getId() {
            return ((ele) this.b).getId();
        }

        @Override // defpackage.tle
        public ui1 getIdBytes() {
            return ((ele) this.b).getIdBytes();
        }

        @Override // defpackage.tle
        public k69 getLogging() {
            return ((ele) this.b).getLogging();
        }

        @Override // defpackage.tle
        public s49 getLogs(int i) {
            return ((ele) this.b).getLogs(i);
        }

        @Override // defpackage.tle
        public int getLogsCount() {
            return ((ele) this.b).getLogsCount();
        }

        @Override // defpackage.tle
        public List<s49> getLogsList() {
            return Collections.unmodifiableList(((ele) this.b).getLogsList());
        }

        @Override // defpackage.tle
        public tea getMetrics(int i) {
            return ((ele) this.b).getMetrics(i);
        }

        @Override // defpackage.tle
        public int getMetricsCount() {
            return ((ele) this.b).getMetricsCount();
        }

        @Override // defpackage.tle
        public List<tea> getMetricsList() {
            return Collections.unmodifiableList(((ele) this.b).getMetricsList());
        }

        @Override // defpackage.tle
        public sha getMonitoredResources(int i) {
            return ((ele) this.b).getMonitoredResources(i);
        }

        @Override // defpackage.tle
        public int getMonitoredResourcesCount() {
            return ((ele) this.b).getMonitoredResourcesCount();
        }

        @Override // defpackage.tle
        public List<sha> getMonitoredResourcesList() {
            return Collections.unmodifiableList(((ele) this.b).getMonitoredResourcesList());
        }

        @Override // defpackage.tle
        public yha getMonitoring() {
            return ((ele) this.b).getMonitoring();
        }

        @Override // defpackage.tle
        public String getName() {
            return ((ele) this.b).getName();
        }

        @Override // defpackage.tle
        public ui1 getNameBytes() {
            return ((ele) this.b).getNameBytes();
        }

        @Override // defpackage.tle
        public String getProducerProjectId() {
            return ((ele) this.b).getProducerProjectId();
        }

        @Override // defpackage.tle
        public ui1 getProducerProjectIdBytes() {
            return ((ele) this.b).getProducerProjectIdBytes();
        }

        @Override // defpackage.tle
        public x5d getQuota() {
            return ((ele) this.b).getQuota();
        }

        @Override // defpackage.tle
        public r9f getSourceInfo() {
            return ((ele) this.b).getSourceInfo();
        }

        @Override // defpackage.tle
        public xuf getSystemParameters() {
            return ((ele) this.b).getSystemParameters();
        }

        @Override // defpackage.tle
        public String getTitle() {
            return ((ele) this.b).getTitle();
        }

        @Override // defpackage.tle
        public ui1 getTitleBytes() {
            return ((ele) this.b).getTitleBytes();
        }

        @Override // defpackage.tle
        public bug getTypes(int i) {
            return ((ele) this.b).getTypes(i);
        }

        @Override // defpackage.tle
        public int getTypesCount() {
            return ((ele) this.b).getTypesCount();
        }

        @Override // defpackage.tle
        public List<bug> getTypesList() {
            return Collections.unmodifiableList(((ele) this.b).getTypesList());
        }

        @Override // defpackage.tle
        public s6h getUsage() {
            return ((ele) this.b).getUsage();
        }

        @Override // defpackage.tle
        public boolean hasAuthentication() {
            return ((ele) this.b).hasAuthentication();
        }

        @Override // defpackage.tle
        public boolean hasBackend() {
            return ((ele) this.b).hasBackend();
        }

        @Override // defpackage.tle
        public boolean hasBilling() {
            return ((ele) this.b).hasBilling();
        }

        @Override // defpackage.tle
        public boolean hasConfigVersion() {
            return ((ele) this.b).hasConfigVersion();
        }

        @Override // defpackage.tle
        public boolean hasContext() {
            return ((ele) this.b).hasContext();
        }

        @Override // defpackage.tle
        public boolean hasControl() {
            return ((ele) this.b).hasControl();
        }

        @Override // defpackage.tle
        public boolean hasDocumentation() {
            return ((ele) this.b).hasDocumentation();
        }

        @Override // defpackage.tle
        public boolean hasHttp() {
            return ((ele) this.b).hasHttp();
        }

        @Override // defpackage.tle
        public boolean hasLogging() {
            return ((ele) this.b).hasLogging();
        }

        @Override // defpackage.tle
        public boolean hasMonitoring() {
            return ((ele) this.b).hasMonitoring();
        }

        @Override // defpackage.tle
        public boolean hasQuota() {
            return ((ele) this.b).hasQuota();
        }

        @Override // defpackage.tle
        public boolean hasSourceInfo() {
            return ((ele) this.b).hasSourceInfo();
        }

        @Override // defpackage.tle
        public boolean hasSystemParameters() {
            return ((ele) this.b).hasSystemParameters();
        }

        @Override // defpackage.tle
        public boolean hasUsage() {
            return ((ele) this.b).hasUsage();
        }

        public b mergeAuthentication(kg0 kg0Var) {
            e();
            ((ele) this.b).mergeAuthentication(kg0Var);
            return this;
        }

        public b mergeBackend(vl0 vl0Var) {
            e();
            ((ele) this.b).mergeBackend(vl0Var);
            return this;
        }

        public b mergeBilling(tz0 tz0Var) {
            e();
            ((ele) this.b).mergeBilling(tz0Var);
            return this;
        }

        public b mergeConfigVersion(sxg sxgVar) {
            e();
            ((ele) this.b).mergeConfigVersion(sxgVar);
            return this;
        }

        public b mergeContext(bx2 bx2Var) {
            e();
            ((ele) this.b).mergeContext(bx2Var);
            return this;
        }

        public b mergeControl(jz2 jz2Var) {
            e();
            ((ele) this.b).mergeControl(jz2Var);
            return this;
        }

        public b mergeDocumentation(hc4 hc4Var) {
            e();
            ((ele) this.b).mergeDocumentation(hc4Var);
            return this;
        }

        public b mergeHttp(ba7 ba7Var) {
            e();
            ((ele) this.b).mergeHttp(ba7Var);
            return this;
        }

        public b mergeLogging(k69 k69Var) {
            e();
            ((ele) this.b).mergeLogging(k69Var);
            return this;
        }

        public b mergeMonitoring(yha yhaVar) {
            e();
            ((ele) this.b).mergeMonitoring(yhaVar);
            return this;
        }

        public b mergeQuota(x5d x5dVar) {
            e();
            ((ele) this.b).mergeQuota(x5dVar);
            return this;
        }

        public b mergeSourceInfo(r9f r9fVar) {
            e();
            ((ele) this.b).mergeSourceInfo(r9fVar);
            return this;
        }

        public b mergeSystemParameters(xuf xufVar) {
            e();
            ((ele) this.b).mergeSystemParameters(xufVar);
            return this;
        }

        public b mergeUsage(s6h s6hVar) {
            e();
            ((ele) this.b).mergeUsage(s6hVar);
            return this;
        }

        public b removeApis(int i) {
            e();
            ((ele) this.b).removeApis(i);
            return this;
        }

        public b removeEndpoints(int i) {
            e();
            ((ele) this.b).removeEndpoints(i);
            return this;
        }

        public b removeEnums(int i) {
            e();
            ((ele) this.b).removeEnums(i);
            return this;
        }

        public b removeLogs(int i) {
            e();
            ((ele) this.b).removeLogs(i);
            return this;
        }

        public b removeMetrics(int i) {
            e();
            ((ele) this.b).removeMetrics(i);
            return this;
        }

        public b removeMonitoredResources(int i) {
            e();
            ((ele) this.b).removeMonitoredResources(i);
            return this;
        }

        public b removeTypes(int i) {
            e();
            ((ele) this.b).removeTypes(i);
            return this;
        }

        public b setApis(int i, g00 g00Var) {
            e();
            ((ele) this.b).setApis(i, g00Var);
            return this;
        }

        public b setAuthentication(kg0 kg0Var) {
            e();
            ((ele) this.b).setAuthentication(kg0Var);
            return this;
        }

        public b setBackend(vl0 vl0Var) {
            e();
            ((ele) this.b).setBackend(vl0Var);
            return this;
        }

        public b setBilling(tz0 tz0Var) {
            e();
            ((ele) this.b).setBilling(tz0Var);
            return this;
        }

        public b setConfigVersion(sxg sxgVar) {
            e();
            ((ele) this.b).setConfigVersion(sxgVar);
            return this;
        }

        public b setContext(bx2 bx2Var) {
            e();
            ((ele) this.b).setContext(bx2Var);
            return this;
        }

        public b setControl(jz2 jz2Var) {
            e();
            ((ele) this.b).setControl(jz2Var);
            return this;
        }

        public b setDocumentation(hc4 hc4Var) {
            e();
            ((ele) this.b).setDocumentation(hc4Var);
            return this;
        }

        public b setEndpoints(int i, ut4 ut4Var) {
            e();
            ((ele) this.b).setEndpoints(i, ut4Var);
            return this;
        }

        public b setEnums(int i, kv4 kv4Var) {
            e();
            ((ele) this.b).setEnums(i, kv4Var);
            return this;
        }

        public b setHttp(ba7 ba7Var) {
            e();
            ((ele) this.b).setHttp(ba7Var);
            return this;
        }

        public b setId(String str) {
            e();
            ((ele) this.b).setId(str);
            return this;
        }

        public b setIdBytes(ui1 ui1Var) {
            e();
            ((ele) this.b).setIdBytes(ui1Var);
            return this;
        }

        public b setLogging(k69 k69Var) {
            e();
            ((ele) this.b).setLogging(k69Var);
            return this;
        }

        public b setLogs(int i, s49 s49Var) {
            e();
            ((ele) this.b).setLogs(i, s49Var);
            return this;
        }

        public b setMetrics(int i, tea teaVar) {
            e();
            ((ele) this.b).setMetrics(i, teaVar);
            return this;
        }

        public b setMonitoredResources(int i, sha shaVar) {
            e();
            ((ele) this.b).setMonitoredResources(i, shaVar);
            return this;
        }

        public b setMonitoring(yha yhaVar) {
            e();
            ((ele) this.b).setMonitoring(yhaVar);
            return this;
        }

        public b setName(String str) {
            e();
            ((ele) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((ele) this.b).setNameBytes(ui1Var);
            return this;
        }

        public b setProducerProjectId(String str) {
            e();
            ((ele) this.b).setProducerProjectId(str);
            return this;
        }

        public b setProducerProjectIdBytes(ui1 ui1Var) {
            e();
            ((ele) this.b).setProducerProjectIdBytes(ui1Var);
            return this;
        }

        public b setQuota(x5d x5dVar) {
            e();
            ((ele) this.b).setQuota(x5dVar);
            return this;
        }

        public b setSourceInfo(r9f r9fVar) {
            e();
            ((ele) this.b).setSourceInfo(r9fVar);
            return this;
        }

        public b setSystemParameters(xuf xufVar) {
            e();
            ((ele) this.b).setSystemParameters(xufVar);
            return this;
        }

        public b setTitle(String str) {
            e();
            ((ele) this.b).setTitle(str);
            return this;
        }

        public b setTitleBytes(ui1 ui1Var) {
            e();
            ((ele) this.b).setTitleBytes(ui1Var);
            return this;
        }

        public b setTypes(int i, bug bugVar) {
            e();
            ((ele) this.b).setTypes(i, bugVar);
            return this;
        }

        public b setUsage(s6h s6hVar) {
            e();
            ((ele) this.b).setUsage(s6hVar);
            return this;
        }

        private b() {
            super(ele.DEFAULT_INSTANCE);
        }

        public b addApis(int i, g00 g00Var) {
            e();
            ((ele) this.b).addApis(i, g00Var);
            return this;
        }

        public b addEndpoints(int i, ut4 ut4Var) {
            e();
            ((ele) this.b).addEndpoints(i, ut4Var);
            return this;
        }

        public b addEnums(int i, kv4 kv4Var) {
            e();
            ((ele) this.b).addEnums(i, kv4Var);
            return this;
        }

        public b addLogs(int i, s49 s49Var) {
            e();
            ((ele) this.b).addLogs(i, s49Var);
            return this;
        }

        public b addMetrics(int i, tea teaVar) {
            e();
            ((ele) this.b).addMetrics(i, teaVar);
            return this;
        }

        public b addMonitoredResources(int i, sha shaVar) {
            e();
            ((ele) this.b).addMonitoredResources(i, shaVar);
            return this;
        }

        public b addTypes(int i, bug bugVar) {
            e();
            ((ele) this.b).addTypes(i, bugVar);
            return this;
        }

        public b setApis(int i, g00.b bVar) {
            e();
            ((ele) this.b).setApis(i, bVar.build());
            return this;
        }

        public b setAuthentication(kg0.b bVar) {
            e();
            ((ele) this.b).setAuthentication(bVar.build());
            return this;
        }

        public b setBackend(vl0.b bVar) {
            e();
            ((ele) this.b).setBackend(bVar.build());
            return this;
        }

        public b setBilling(tz0.d dVar) {
            e();
            ((ele) this.b).setBilling(dVar.build());
            return this;
        }

        public b setConfigVersion(sxg.b bVar) {
            e();
            ((ele) this.b).setConfigVersion(bVar.build());
            return this;
        }

        public b setContext(bx2.b bVar) {
            e();
            ((ele) this.b).setContext(bVar.build());
            return this;
        }

        public b setControl(jz2.b bVar) {
            e();
            ((ele) this.b).setControl(bVar.build());
            return this;
        }

        public b setDocumentation(hc4.b bVar) {
            e();
            ((ele) this.b).setDocumentation(bVar.build());
            return this;
        }

        public b setEndpoints(int i, ut4.b bVar) {
            e();
            ((ele) this.b).setEndpoints(i, bVar.build());
            return this;
        }

        public b setEnums(int i, kv4.b bVar) {
            e();
            ((ele) this.b).setEnums(i, bVar.build());
            return this;
        }

        public b setHttp(ba7.b bVar) {
            e();
            ((ele) this.b).setHttp(bVar.build());
            return this;
        }

        public b setLogging(k69.b bVar) {
            e();
            ((ele) this.b).setLogging(bVar.build());
            return this;
        }

        public b setLogs(int i, s49.b bVar) {
            e();
            ((ele) this.b).setLogs(i, bVar.build());
            return this;
        }

        public b setMetrics(int i, tea.b bVar) {
            e();
            ((ele) this.b).setMetrics(i, bVar.build());
            return this;
        }

        public b setMonitoredResources(int i, sha.b bVar) {
            e();
            ((ele) this.b).setMonitoredResources(i, bVar.build());
            return this;
        }

        public b setMonitoring(yha.b bVar) {
            e();
            ((ele) this.b).setMonitoring(bVar.build());
            return this;
        }

        public b setQuota(x5d.b bVar) {
            e();
            ((ele) this.b).setQuota(bVar.build());
            return this;
        }

        public b setSourceInfo(r9f.b bVar) {
            e();
            ((ele) this.b).setSourceInfo(bVar.build());
            return this;
        }

        public b setSystemParameters(xuf.b bVar) {
            e();
            ((ele) this.b).setSystemParameters(bVar.build());
            return this;
        }

        public b setTypes(int i, bug.b bVar) {
            e();
            ((ele) this.b).setTypes(i, bVar.build());
            return this;
        }

        public b setUsage(s6h.b bVar) {
            e();
            ((ele) this.b).setUsage(bVar.build());
            return this;
        }

        public b addApis(g00.b bVar) {
            e();
            ((ele) this.b).addApis(bVar.build());
            return this;
        }

        public b addEndpoints(ut4.b bVar) {
            e();
            ((ele) this.b).addEndpoints(bVar.build());
            return this;
        }

        public b addEnums(kv4.b bVar) {
            e();
            ((ele) this.b).addEnums(bVar.build());
            return this;
        }

        public b addLogs(s49.b bVar) {
            e();
            ((ele) this.b).addLogs(bVar.build());
            return this;
        }

        public b addMetrics(tea.b bVar) {
            e();
            ((ele) this.b).addMetrics(bVar.build());
            return this;
        }

        public b addMonitoredResources(sha.b bVar) {
            e();
            ((ele) this.b).addMonitoredResources(bVar.build());
            return this;
        }

        public b addTypes(bug.b bVar) {
            e();
            ((ele) this.b).addTypes(bVar.build());
            return this;
        }

        public b addApis(int i, g00.b bVar) {
            e();
            ((ele) this.b).addApis(i, bVar.build());
            return this;
        }

        public b addEndpoints(int i, ut4.b bVar) {
            e();
            ((ele) this.b).addEndpoints(i, bVar.build());
            return this;
        }

        public b addEnums(int i, kv4.b bVar) {
            e();
            ((ele) this.b).addEnums(i, bVar.build());
            return this;
        }

        public b addLogs(int i, s49.b bVar) {
            e();
            ((ele) this.b).addLogs(i, bVar.build());
            return this;
        }

        public b addMetrics(int i, tea.b bVar) {
            e();
            ((ele) this.b).addMetrics(i, bVar.build());
            return this;
        }

        public b addMonitoredResources(int i, sha.b bVar) {
            e();
            ((ele) this.b).addMonitoredResources(i, bVar.build());
            return this;
        }

        public b addTypes(int i, bug.b bVar) {
            e();
            ((ele) this.b).addTypes(i, bVar.build());
            return this;
        }
    }

    static {
        ele eleVar = new ele();
        DEFAULT_INSTANCE = eleVar;
        nq6.h0(ele.class, eleVar);
    }

    private ele() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllApis(Iterable<? extends g00> iterable) {
        ensureApisIsMutable();
        e3.b(iterable, this.apis_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllEndpoints(Iterable<? extends ut4> iterable) {
        ensureEndpointsIsMutable();
        e3.b(iterable, this.endpoints_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllEnums(Iterable<? extends kv4> iterable) {
        ensureEnumsIsMutable();
        e3.b(iterable, this.enums_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllLogs(Iterable<? extends s49> iterable) {
        ensureLogsIsMutable();
        e3.b(iterable, this.logs_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllMetrics(Iterable<? extends tea> iterable) {
        ensureMetricsIsMutable();
        e3.b(iterable, this.metrics_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllMonitoredResources(Iterable<? extends sha> iterable) {
        ensureMonitoredResourcesIsMutable();
        e3.b(iterable, this.monitoredResources_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllTypes(Iterable<? extends bug> iterable) {
        ensureTypesIsMutable();
        e3.b(iterable, this.types_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addApis(g00 g00Var) {
        g00Var.getClass();
        ensureApisIsMutable();
        this.apis_.add(g00Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEndpoints(ut4 ut4Var) {
        ut4Var.getClass();
        ensureEndpointsIsMutable();
        this.endpoints_.add(ut4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEnums(kv4 kv4Var) {
        kv4Var.getClass();
        ensureEnumsIsMutable();
        this.enums_.add(kv4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLogs(s49 s49Var) {
        s49Var.getClass();
        ensureLogsIsMutable();
        this.logs_.add(s49Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMetrics(tea teaVar) {
        teaVar.getClass();
        ensureMetricsIsMutable();
        this.metrics_.add(teaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMonitoredResources(sha shaVar) {
        shaVar.getClass();
        ensureMonitoredResourcesIsMutable();
        this.monitoredResources_.add(shaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTypes(bug bugVar) {
        bugVar.getClass();
        ensureTypesIsMutable();
        this.types_.add(bugVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearApis() {
        this.apis_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAuthentication() {
        this.authentication_ = null;
        this.bitField0_ &= -33;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBackend() {
        this.backend_ = null;
        this.bitField0_ &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBilling() {
        this.billing_ = null;
        this.bitField0_ &= -513;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConfigVersion() {
        this.configVersion_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearContext() {
        this.context_ = null;
        this.bitField0_ &= -65;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearControl() {
        this.control_ = null;
        this.bitField0_ &= -257;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocumentation() {
        this.documentation_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEndpoints() {
        this.endpoints_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEnums() {
        this.enums_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHttp() {
        this.http_ = null;
        this.bitField0_ &= -9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLogging() {
        this.logging_ = null;
        this.bitField0_ &= -1025;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLogs() {
        this.logs_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMetrics() {
        this.metrics_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMonitoredResources() {
        this.monitoredResources_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMonitoring() {
        this.monitoring_ = null;
        this.bitField0_ &= -2049;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProducerProjectId() {
        this.producerProjectId_ = getDefaultInstance().getProducerProjectId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearQuota() {
        this.quota_ = null;
        this.bitField0_ &= -17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSourceInfo() {
        this.sourceInfo_ = null;
        this.bitField0_ &= -8193;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSystemParameters() {
        this.systemParameters_ = null;
        this.bitField0_ &= -4097;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTitle() {
        this.title_ = getDefaultInstance().getTitle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTypes() {
        this.types_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUsage() {
        this.usage_ = null;
        this.bitField0_ &= -129;
    }

    private void ensureApisIsMutable() {
        cx7.k<g00> kVar = this.apis_;
        if (kVar.isModifiable()) {
            return;
        }
        this.apis_ = nq6.P(kVar);
    }

    private void ensureEndpointsIsMutable() {
        cx7.k<ut4> kVar = this.endpoints_;
        if (kVar.isModifiable()) {
            return;
        }
        this.endpoints_ = nq6.P(kVar);
    }

    private void ensureEnumsIsMutable() {
        cx7.k<kv4> kVar = this.enums_;
        if (kVar.isModifiable()) {
            return;
        }
        this.enums_ = nq6.P(kVar);
    }

    private void ensureLogsIsMutable() {
        cx7.k<s49> kVar = this.logs_;
        if (kVar.isModifiable()) {
            return;
        }
        this.logs_ = nq6.P(kVar);
    }

    private void ensureMetricsIsMutable() {
        cx7.k<tea> kVar = this.metrics_;
        if (kVar.isModifiable()) {
            return;
        }
        this.metrics_ = nq6.P(kVar);
    }

    private void ensureMonitoredResourcesIsMutable() {
        cx7.k<sha> kVar = this.monitoredResources_;
        if (kVar.isModifiable()) {
            return;
        }
        this.monitoredResources_ = nq6.P(kVar);
    }

    private void ensureTypesIsMutable() {
        cx7.k<bug> kVar = this.types_;
        if (kVar.isModifiable()) {
            return;
        }
        this.types_ = nq6.P(kVar);
    }

    public static ele getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAuthentication(kg0 kg0Var) {
        kg0Var.getClass();
        kg0 kg0Var2 = this.authentication_;
        if (kg0Var2 == null || kg0Var2 == kg0.getDefaultInstance()) {
            this.authentication_ = kg0Var;
        } else {
            this.authentication_ = kg0.newBuilder(this.authentication_).mergeFrom(kg0Var).buildPartial();
        }
        this.bitField0_ |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeBackend(vl0 vl0Var) {
        vl0Var.getClass();
        vl0 vl0Var2 = this.backend_;
        if (vl0Var2 == null || vl0Var2 == vl0.getDefaultInstance()) {
            this.backend_ = vl0Var;
        } else {
            this.backend_ = vl0.newBuilder(this.backend_).mergeFrom(vl0Var).buildPartial();
        }
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeBilling(tz0 tz0Var) {
        tz0Var.getClass();
        tz0 tz0Var2 = this.billing_;
        if (tz0Var2 == null || tz0Var2 == tz0.getDefaultInstance()) {
            this.billing_ = tz0Var;
        } else {
            this.billing_ = tz0.newBuilder(this.billing_).mergeFrom(tz0Var).buildPartial();
        }
        this.bitField0_ |= 512;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeConfigVersion(sxg sxgVar) {
        sxgVar.getClass();
        sxg sxgVar2 = this.configVersion_;
        if (sxgVar2 == null || sxgVar2 == sxg.getDefaultInstance()) {
            this.configVersion_ = sxgVar;
        } else {
            this.configVersion_ = sxg.newBuilder(this.configVersion_).mergeFrom(sxgVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeContext(bx2 bx2Var) {
        bx2Var.getClass();
        bx2 bx2Var2 = this.context_;
        if (bx2Var2 == null || bx2Var2 == bx2.getDefaultInstance()) {
            this.context_ = bx2Var;
        } else {
            this.context_ = bx2.newBuilder(this.context_).mergeFrom(bx2Var).buildPartial();
        }
        this.bitField0_ |= 64;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeControl(jz2 jz2Var) {
        jz2Var.getClass();
        jz2 jz2Var2 = this.control_;
        if (jz2Var2 == null || jz2Var2 == jz2.getDefaultInstance()) {
            this.control_ = jz2Var;
        } else {
            this.control_ = jz2.newBuilder(this.control_).mergeFrom(jz2Var).buildPartial();
        }
        this.bitField0_ |= 256;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDocumentation(hc4 hc4Var) {
        hc4Var.getClass();
        hc4 hc4Var2 = this.documentation_;
        if (hc4Var2 == null || hc4Var2 == hc4.getDefaultInstance()) {
            this.documentation_ = hc4Var;
        } else {
            this.documentation_ = hc4.newBuilder(this.documentation_).mergeFrom(hc4Var).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeHttp(ba7 ba7Var) {
        ba7Var.getClass();
        ba7 ba7Var2 = this.http_;
        if (ba7Var2 == null || ba7Var2 == ba7.getDefaultInstance()) {
            this.http_ = ba7Var;
        } else {
            this.http_ = ba7.newBuilder(this.http_).mergeFrom(ba7Var).buildPartial();
        }
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeLogging(k69 k69Var) {
        k69Var.getClass();
        k69 k69Var2 = this.logging_;
        if (k69Var2 == null || k69Var2 == k69.getDefaultInstance()) {
            this.logging_ = k69Var;
        } else {
            this.logging_ = k69.newBuilder(this.logging_).mergeFrom(k69Var).buildPartial();
        }
        this.bitField0_ |= 1024;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeMonitoring(yha yhaVar) {
        yhaVar.getClass();
        yha yhaVar2 = this.monitoring_;
        if (yhaVar2 == null || yhaVar2 == yha.getDefaultInstance()) {
            this.monitoring_ = yhaVar;
        } else {
            this.monitoring_ = yha.newBuilder(this.monitoring_).mergeFrom(yhaVar).buildPartial();
        }
        this.bitField0_ |= 2048;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeQuota(x5d x5dVar) {
        x5dVar.getClass();
        x5d x5dVar2 = this.quota_;
        if (x5dVar2 == null || x5dVar2 == x5d.getDefaultInstance()) {
            this.quota_ = x5dVar;
        } else {
            this.quota_ = x5d.newBuilder(this.quota_).mergeFrom(x5dVar).buildPartial();
        }
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSourceInfo(r9f r9fVar) {
        r9fVar.getClass();
        r9f r9fVar2 = this.sourceInfo_;
        if (r9fVar2 == null || r9fVar2 == r9f.getDefaultInstance()) {
            this.sourceInfo_ = r9fVar;
        } else {
            this.sourceInfo_ = r9f.newBuilder(this.sourceInfo_).mergeFrom(r9fVar).buildPartial();
        }
        this.bitField0_ |= 8192;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSystemParameters(xuf xufVar) {
        xufVar.getClass();
        xuf xufVar2 = this.systemParameters_;
        if (xufVar2 == null || xufVar2 == xuf.getDefaultInstance()) {
            this.systemParameters_ = xufVar;
        } else {
            this.systemParameters_ = xuf.newBuilder(this.systemParameters_).mergeFrom(xufVar).buildPartial();
        }
        this.bitField0_ |= 4096;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeUsage(s6h s6hVar) {
        s6hVar.getClass();
        s6h s6hVar2 = this.usage_;
        if (s6hVar2 == null || s6hVar2 == s6h.getDefaultInstance()) {
            this.usage_ = s6hVar;
        } else {
            this.usage_ = s6h.newBuilder(this.usage_).mergeFrom(s6hVar).buildPartial();
        }
        this.bitField0_ |= 128;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static ele parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ele) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static ele parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (ele) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<ele> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeApis(int i) {
        ensureApisIsMutable();
        this.apis_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeEndpoints(int i) {
        ensureEndpointsIsMutable();
        this.endpoints_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeEnums(int i) {
        ensureEnumsIsMutable();
        this.enums_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeLogs(int i) {
        ensureLogsIsMutable();
        this.logs_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeMetrics(int i) {
        ensureMetricsIsMutable();
        this.metrics_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeMonitoredResources(int i) {
        ensureMonitoredResourcesIsMutable();
        this.monitoredResources_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeTypes(int i) {
        ensureTypesIsMutable();
        this.types_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setApis(int i, g00 g00Var) {
        g00Var.getClass();
        ensureApisIsMutable();
        this.apis_.set(i, g00Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAuthentication(kg0 kg0Var) {
        kg0Var.getClass();
        this.authentication_ = kg0Var;
        this.bitField0_ |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBackend(vl0 vl0Var) {
        vl0Var.getClass();
        this.backend_ = vl0Var;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBilling(tz0 tz0Var) {
        tz0Var.getClass();
        this.billing_ = tz0Var;
        this.bitField0_ |= 512;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConfigVersion(sxg sxgVar) {
        sxgVar.getClass();
        this.configVersion_ = sxgVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContext(bx2 bx2Var) {
        bx2Var.getClass();
        this.context_ = bx2Var;
        this.bitField0_ |= 64;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setControl(jz2 jz2Var) {
        jz2Var.getClass();
        this.control_ = jz2Var;
        this.bitField0_ |= 256;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocumentation(hc4 hc4Var) {
        hc4Var.getClass();
        this.documentation_ = hc4Var;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndpoints(int i, ut4 ut4Var) {
        ut4Var.getClass();
        ensureEndpointsIsMutable();
        this.endpoints_.set(i, ut4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnums(int i, kv4 kv4Var) {
        kv4Var.getClass();
        ensureEnumsIsMutable();
        this.enums_.set(i, kv4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHttp(ba7 ba7Var) {
        ba7Var.getClass();
        this.http_ = ba7Var;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setId(String str) {
        str.getClass();
        this.id_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIdBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.id_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLogging(k69 k69Var) {
        k69Var.getClass();
        this.logging_ = k69Var;
        this.bitField0_ |= 1024;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLogs(int i, s49 s49Var) {
        s49Var.getClass();
        ensureLogsIsMutable();
        this.logs_.set(i, s49Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetrics(int i, tea teaVar) {
        teaVar.getClass();
        ensureMetricsIsMutable();
        this.metrics_.set(i, teaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMonitoredResources(int i, sha shaVar) {
        shaVar.getClass();
        ensureMonitoredResourcesIsMutable();
        this.monitoredResources_.set(i, shaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMonitoring(yha yhaVar) {
        yhaVar.getClass();
        this.monitoring_ = yhaVar;
        this.bitField0_ |= 2048;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.name_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProducerProjectId(String str) {
        str.getClass();
        this.producerProjectId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProducerProjectIdBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.producerProjectId_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setQuota(x5d x5dVar) {
        x5dVar.getClass();
        this.quota_ = x5dVar;
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSourceInfo(r9f r9fVar) {
        r9fVar.getClass();
        this.sourceInfo_ = r9fVar;
        this.bitField0_ |= 8192;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSystemParameters(xuf xufVar) {
        xufVar.getClass();
        this.systemParameters_ = xufVar;
        this.bitField0_ |= 4096;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTitle(String str) {
        str.getClass();
        this.title_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTitleBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.title_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypes(int i, bug bugVar) {
        bugVar.getClass();
        ensureTypesIsMutable();
        this.types_.set(i, bugVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUsage(s6h s6hVar) {
        s6hVar.getClass();
        this.usage_ = s6hVar;
        this.bitField0_ |= 128;
    }

    @Override // defpackage.tle
    public g00 getApis(int i) {
        return this.apis_.get(i);
    }

    @Override // defpackage.tle
    public int getApisCount() {
        return this.apis_.size();
    }

    @Override // defpackage.tle
    public List<g00> getApisList() {
        return this.apis_;
    }

    public c10 getApisOrBuilder(int i) {
        return this.apis_.get(i);
    }

    public List<? extends c10> getApisOrBuilderList() {
        return this.apis_;
    }

    @Override // defpackage.tle
    public kg0 getAuthentication() {
        kg0 kg0Var = this.authentication_;
        return kg0Var == null ? kg0.getDefaultInstance() : kg0Var;
    }

    @Override // defpackage.tle
    public vl0 getBackend() {
        vl0 vl0Var = this.backend_;
        return vl0Var == null ? vl0.getDefaultInstance() : vl0Var;
    }

    @Override // defpackage.tle
    public tz0 getBilling() {
        tz0 tz0Var = this.billing_;
        return tz0Var == null ? tz0.getDefaultInstance() : tz0Var;
    }

    @Override // defpackage.tle
    public sxg getConfigVersion() {
        sxg sxgVar = this.configVersion_;
        return sxgVar == null ? sxg.getDefaultInstance() : sxgVar;
    }

    @Override // defpackage.tle
    public bx2 getContext() {
        bx2 bx2Var = this.context_;
        return bx2Var == null ? bx2.getDefaultInstance() : bx2Var;
    }

    @Override // defpackage.tle
    public jz2 getControl() {
        jz2 jz2Var = this.control_;
        return jz2Var == null ? jz2.getDefaultInstance() : jz2Var;
    }

    @Override // defpackage.tle
    public hc4 getDocumentation() {
        hc4 hc4Var = this.documentation_;
        return hc4Var == null ? hc4.getDefaultInstance() : hc4Var;
    }

    @Override // defpackage.tle
    public ut4 getEndpoints(int i) {
        return this.endpoints_.get(i);
    }

    @Override // defpackage.tle
    public int getEndpointsCount() {
        return this.endpoints_.size();
    }

    @Override // defpackage.tle
    public List<ut4> getEndpointsList() {
        return this.endpoints_;
    }

    public vt4 getEndpointsOrBuilder(int i) {
        return this.endpoints_.get(i);
    }

    public List<? extends vt4> getEndpointsOrBuilderList() {
        return this.endpoints_;
    }

    @Override // defpackage.tle
    public kv4 getEnums(int i) {
        return this.enums_.get(i);
    }

    @Override // defpackage.tle
    public int getEnumsCount() {
        return this.enums_.size();
    }

    @Override // defpackage.tle
    public List<kv4> getEnumsList() {
        return this.enums_;
    }

    public xv4 getEnumsOrBuilder(int i) {
        return this.enums_.get(i);
    }

    public List<? extends xv4> getEnumsOrBuilderList() {
        return this.enums_;
    }

    @Override // defpackage.tle
    public ba7 getHttp() {
        ba7 ba7Var = this.http_;
        return ba7Var == null ? ba7.getDefaultInstance() : ba7Var;
    }

    @Override // defpackage.tle
    public String getId() {
        return this.id_;
    }

    @Override // defpackage.tle
    public ui1 getIdBytes() {
        return ui1.copyFromUtf8(this.id_);
    }

    @Override // defpackage.tle
    public k69 getLogging() {
        k69 k69Var = this.logging_;
        return k69Var == null ? k69.getDefaultInstance() : k69Var;
    }

    @Override // defpackage.tle
    public s49 getLogs(int i) {
        return this.logs_.get(i);
    }

    @Override // defpackage.tle
    public int getLogsCount() {
        return this.logs_.size();
    }

    @Override // defpackage.tle
    public List<s49> getLogsList() {
        return this.logs_;
    }

    public t49 getLogsOrBuilder(int i) {
        return this.logs_.get(i);
    }

    public List<? extends t49> getLogsOrBuilderList() {
        return this.logs_;
    }

    @Override // defpackage.tle
    public tea getMetrics(int i) {
        return this.metrics_.get(i);
    }

    @Override // defpackage.tle
    public int getMetricsCount() {
        return this.metrics_.size();
    }

    @Override // defpackage.tle
    public List<tea> getMetricsList() {
        return this.metrics_;
    }

    public uea getMetricsOrBuilder(int i) {
        return this.metrics_.get(i);
    }

    public List<? extends uea> getMetricsOrBuilderList() {
        return this.metrics_;
    }

    @Override // defpackage.tle
    public sha getMonitoredResources(int i) {
        return this.monitoredResources_.get(i);
    }

    @Override // defpackage.tle
    public int getMonitoredResourcesCount() {
        return this.monitoredResources_.size();
    }

    @Override // defpackage.tle
    public List<sha> getMonitoredResourcesList() {
        return this.monitoredResources_;
    }

    public tha getMonitoredResourcesOrBuilder(int i) {
        return this.monitoredResources_.get(i);
    }

    public List<? extends tha> getMonitoredResourcesOrBuilderList() {
        return this.monitoredResources_;
    }

    @Override // defpackage.tle
    public yha getMonitoring() {
        yha yhaVar = this.monitoring_;
        return yhaVar == null ? yha.getDefaultInstance() : yhaVar;
    }

    @Override // defpackage.tle
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.tle
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.tle
    public String getProducerProjectId() {
        return this.producerProjectId_;
    }

    @Override // defpackage.tle
    public ui1 getProducerProjectIdBytes() {
        return ui1.copyFromUtf8(this.producerProjectId_);
    }

    @Override // defpackage.tle
    public x5d getQuota() {
        x5d x5dVar = this.quota_;
        return x5dVar == null ? x5d.getDefaultInstance() : x5dVar;
    }

    @Override // defpackage.tle
    public r9f getSourceInfo() {
        r9f r9fVar = this.sourceInfo_;
        return r9fVar == null ? r9f.getDefaultInstance() : r9fVar;
    }

    @Override // defpackage.tle
    public xuf getSystemParameters() {
        xuf xufVar = this.systemParameters_;
        return xufVar == null ? xuf.getDefaultInstance() : xufVar;
    }

    @Override // defpackage.tle
    public String getTitle() {
        return this.title_;
    }

    @Override // defpackage.tle
    public ui1 getTitleBytes() {
        return ui1.copyFromUtf8(this.title_);
    }

    @Override // defpackage.tle
    public bug getTypes(int i) {
        return this.types_.get(i);
    }

    @Override // defpackage.tle
    public int getTypesCount() {
        return this.types_.size();
    }

    @Override // defpackage.tle
    public List<bug> getTypesList() {
        return this.types_;
    }

    public nug getTypesOrBuilder(int i) {
        return this.types_.get(i);
    }

    public List<? extends nug> getTypesOrBuilderList() {
        return this.types_;
    }

    @Override // defpackage.tle
    public s6h getUsage() {
        s6h s6hVar = this.usage_;
        return s6hVar == null ? s6h.getDefaultInstance() : s6hVar;
    }

    @Override // defpackage.tle
    public boolean hasAuthentication() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // defpackage.tle
    public boolean hasBackend() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // defpackage.tle
    public boolean hasBilling() {
        return (this.bitField0_ & 512) != 0;
    }

    @Override // defpackage.tle
    public boolean hasConfigVersion() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.tle
    public boolean hasContext() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // defpackage.tle
    public boolean hasControl() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // defpackage.tle
    public boolean hasDocumentation() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // defpackage.tle
    public boolean hasHttp() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // defpackage.tle
    public boolean hasLogging() {
        return (this.bitField0_ & 1024) != 0;
    }

    @Override // defpackage.tle
    public boolean hasMonitoring() {
        return (this.bitField0_ & 2048) != 0;
    }

    @Override // defpackage.tle
    public boolean hasQuota() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // defpackage.tle
    public boolean hasSourceInfo() {
        return (this.bitField0_ & 8192) != 0;
    }

    @Override // defpackage.tle
    public boolean hasSystemParameters() {
        return (this.bitField0_ & 4096) != 0;
    }

    @Override // defpackage.tle
    public boolean hasUsage() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new ele();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0019\u0000\u0001\u0001%\u0019\u0000\u0007\u0000\u0001Ȉ\u0002Ȉ\u0003\u001b\u0004\u001b\u0005\u001b\u0006ဉ\u0001\bဉ\u0002\tဉ\u0003\nဉ\u0004\u000bဉ\u0005\fဉ\u0006\u000fဉ\u0007\u0012\u001b\u0014ဉ\u0000\u0015ဉ\b\u0016Ȉ\u0017\u001b\u0018\u001b\u0019\u001b\u001aဉ\t\u001bဉ\n\u001cဉ\u000b\u001dဉ\f!Ȉ%ဉ\r", new Object[]{"bitField0_", "name_", "title_", "apis_", g00.class, "types_", bug.class, "enums_", kv4.class, "documentation_", "backend_", "http_", "quota_", "authentication_", "context_", "usage_", "endpoints_", ut4.class, "configVersion_", "control_", "producerProjectId_", "logs_", s49.class, "metrics_", tea.class, "monitoredResources_", sha.class, "billing_", "logging_", "monitoring_", "systemParameters_", "id_", "sourceInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<ele> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ele.class) {
                        try {
                            cVar = PARSER;
                            if (cVar == null) {
                                cVar = new nq6.c<>(DEFAULT_INSTANCE);
                                PARSER = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return cVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public static b newBuilder(ele eleVar) {
        return DEFAULT_INSTANCE.o(eleVar);
    }

    public static ele parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ele) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ele parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (ele) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static ele parseFrom(ui1 ui1Var) throws j18 {
        return (ele) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addApis(int i, g00 g00Var) {
        g00Var.getClass();
        ensureApisIsMutable();
        this.apis_.add(i, g00Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEndpoints(int i, ut4 ut4Var) {
        ut4Var.getClass();
        ensureEndpointsIsMutable();
        this.endpoints_.add(i, ut4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEnums(int i, kv4 kv4Var) {
        kv4Var.getClass();
        ensureEnumsIsMutable();
        this.enums_.add(i, kv4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLogs(int i, s49 s49Var) {
        s49Var.getClass();
        ensureLogsIsMutable();
        this.logs_.add(i, s49Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMetrics(int i, tea teaVar) {
        teaVar.getClass();
        ensureMetricsIsMutable();
        this.metrics_.add(i, teaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMonitoredResources(int i, sha shaVar) {
        shaVar.getClass();
        ensureMonitoredResourcesIsMutable();
        this.monitoredResources_.add(i, shaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTypes(int i, bug bugVar) {
        bugVar.getClass();
        ensureTypesIsMutable();
        this.types_.add(i, bugVar);
    }

    public static ele parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (ele) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static ele parseFrom(byte[] bArr) throws j18 {
        return (ele) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static ele parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (ele) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static ele parseFrom(InputStream inputStream) throws IOException {
        return (ele) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static ele parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ele) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ele parseFrom(o42 o42Var) throws IOException {
        return (ele) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static ele parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (ele) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
