package com.bykv.p106vk.openvk.preload.geckox.model;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.bykv.p106vk.openvk.preload.p127a.p128a.InterfaceC1943c;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class ComponentModel {

    @InterfaceC1943c(m10722a = "packages")
    private Map<String, List<UpdatePackage>> packages;

    @InterfaceC1943c(m10722a = "universal_strategies")
    private Map<String, C2087b> universalStrategies;

    /* renamed from: com.bykv.vk.openvk.preload.geckox.model.ComponentModel$a */
    public static class C2086a {

        /* renamed from: a */
        @InterfaceC1943c(m10722a = ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM)
        public String f6720a;

        /* renamed from: b */
        @InterfaceC1943c(m10722a = "clean_type")
        public int f6721b;

        /* renamed from: c */
        @InterfaceC1943c(m10722a = "version")
        public List<Long> f6722c;
    }

    /* renamed from: com.bykv.vk.openvk.preload.geckox.model.ComponentModel$b */
    public static class C2087b {

        /* renamed from: a */
        @InterfaceC1943c(m10722a = "specified_clean")
        public List<C2086a> f6723a;
    }

    public Map<String, List<UpdatePackage>> getPackages() {
        return this.packages;
    }

    public Map<String, C2087b> getUniversalStrategies() {
        return this.universalStrategies;
    }
}
