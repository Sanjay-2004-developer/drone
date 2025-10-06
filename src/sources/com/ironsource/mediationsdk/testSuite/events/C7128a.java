package com.ironsource.mediationsdk.testSuite.events;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.mediationsdk.testSuite.C7127e;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\n\u0010\b\u001a\u0004\u0018\u00010\nH\u0002J\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u0007J\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0010"}, m29324d2 = {"Lcom/ironsource/mediationsdk/testSuite/events/a;", "", "", "eventId", IronSourceConstants.EVENTS_ERROR_CODE, "", "errorReason", "", "a", "(ILjava/lang/Integer;Ljava/lang/String;)V", "Lorg/json/JSONArray;", "b", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "d", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.testSuite.events.a */
/* loaded from: classes3.dex */
public final class C7128a {

    /* renamed from: a */
    public static final C7128a f16656a = new C7128a();

    private C7128a() {
    }

    /* renamed from: a */
    private final JSONArray m22473a() {
        ConcurrentHashMap<String, List<String>> m22467d = C7127e.f16655a.m22467d();
        if (m22467d.containsKey(C7069a.f16128g)) {
            return new JSONArray((Collection) m22467d.get(C7069a.f16128g));
        }
        return null;
    }

    /* renamed from: a */
    private final void m22474a(int eventId, Integer errorCode, String errorReason) {
        C7127e c7127e = C7127e.f16655a;
        JSONObject m22451a = c7127e.m22451a(false);
        if (errorCode != null) {
            m22451a.put(IronSourceConstants.EVENTS_ERROR_CODE, errorCode.intValue());
            JSONArray m22473a = m22473a();
            if (m22473a != null) {
                m22451a.put(C7069a.f16128g, m22473a);
            }
        }
        if (errorReason != null) {
            m22451a.put("reason", errorReason);
        }
        c7127e.m22452a(eventId, m22451a);
    }

    /* renamed from: a */
    static /* synthetic */ void m22475a(C7128a c7128a, int i2, Integer num, String str, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            num = null;
        }
        if ((i3 & 4) != 0) {
            str = null;
        }
        c7128a.m22474a(i2, num, str);
    }

    /* renamed from: a */
    public final void m22476a(int errorCode) {
        m22474a(72, Integer.valueOf(errorCode), null);
    }

    /* renamed from: a */
    public final void m22477a(String errorReason) {
        Intrinsics.checkNotNullParameter(errorReason, "errorReason");
        m22474a(74, Integer.valueOf(IronSourceConstants.errorCode_TEST_SUITE_WEB_CONTROLLER_NOT_LOADED), errorReason);
    }

    /* renamed from: b */
    public final void m22478b() {
        m22475a(this, 70, null, null, 6, null);
    }

    /* renamed from: c */
    public final void m22479c() {
        m22475a(this, 71, null, null, 6, null);
    }

    /* renamed from: d */
    public final void m22480d() {
        m22475a(this, 73, null, null, 6, null);
    }
}
