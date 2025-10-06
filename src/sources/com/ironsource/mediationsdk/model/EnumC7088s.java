package com.ironsource.mediationsdk.model;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;

/* renamed from: com.ironsource.mediationsdk.model.s */
/* loaded from: classes3.dex */
public enum EnumC7088s {
    PER_DAY("d"),
    PER_HOUR(ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME);


    /* renamed from: a */
    public String f16288a;

    EnumC7088s(String str) {
        this.f16288a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f16288a;
    }
}
