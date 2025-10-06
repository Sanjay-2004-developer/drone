package com.ironsource.sdk.service;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.C7098p;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R3\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\nj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004`\u000b8\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\u0007\u0010\r¨\u0006\u0011"}, m29324d2 = {"Lcom/ironsource/sdk/service/a;", "", "", C7098p.f16385o, "", "timingValue", "", "a", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "b", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "()Ljava/util/HashMap;", "instanceToTimingValuesMapping", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.sdk.service.a */
/* loaded from: classes3.dex */
public final class C7285a {

    /* renamed from: a */
    public static final C7285a f18556a = new C7285a();

    /* renamed from: b, reason: from kotlin metadata */
    private static final HashMap<String, Long> instanceToTimingValuesMapping = new HashMap<>();

    private C7285a() {
    }

    /* renamed from: a */
    public final HashMap<String, Long> m23748a() {
        return instanceToTimingValuesMapping;
    }

    /* renamed from: a */
    public final boolean m23749a(String instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        HashMap<String, Long> hashMap = instanceToTimingValuesMapping;
        if (hashMap.get(instance) == null) {
            return false;
        }
        hashMap.remove(instance);
        return true;
    }

    /* renamed from: a */
    public final boolean m23750a(String instance, long timingValue) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (!(instance.length() == 0)) {
            HashMap<String, Long> hashMap = instanceToTimingValuesMapping;
            if (!hashMap.containsKey(instance)) {
                hashMap.put(instance, Long.valueOf(timingValue));
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final long m23751b(String instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        Long l2 = instanceToTimingValuesMapping.get(instance);
        if (l2 != null) {
            return System.currentTimeMillis() - l2.longValue();
        }
        return -1L;
    }

    /* renamed from: c */
    public final long m23752c(String instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        Long l2 = instanceToTimingValuesMapping.get(instance);
        if (l2 != null) {
            return l2.longValue();
        }
        return -1L;
    }
}
