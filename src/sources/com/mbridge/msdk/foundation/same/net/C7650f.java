package com.mbridge.msdk.foundation.same.net;

import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7595h;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p351g.C7657c;
import com.mbridge.msdk.foundation.same.report.p353a.C7678a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import org.json.JSONObject;

/* compiled from: Listener.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.f */
/* loaded from: classes3.dex */
public class C7650f<T> implements InterfaceC7643e<T> {
    private long startTime;
    public String unitId = "";
    public String placementId = "";
    public int adType = 0;
    private C7678a mRequestTime = null;

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onCancel() {
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onError(C7637a c7637a) {
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onFinish() {
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onNetworking() {
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onProgressChange(long j2, long j3) {
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onRetry() {
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onPreExecute() {
        this.startTime = System.currentTimeMillis();
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onSuccess(C7669l<T> c7669l) {
        try {
            String str = C7535b.m25216d().m25239h() + "_" + this.placementId + "_" + this.unitId + "_" + this.adType;
            C7712aa.m26198d("Listener", c7669l.f20825a + " " + str);
            if (c7669l.f20825a instanceof JSONObject) {
                C7657c.m25824a().m25826a(str, ((JSONObject) c7669l.f20825a).optInt("status"), ((JSONObject) c7669l.f20825a).toString(), System.currentTimeMillis());
            }
            if (c7669l.f20825a instanceof String) {
                C7657c.m25824a().m25826a(str, new JSONObject((String) c7669l.f20825a).optInt("status"), (String) c7669l.f20825a, System.currentTimeMillis());
            }
        } catch (Exception e2) {
            C7712aa.m26198d("Listener", e2.getMessage());
        }
    }

    public void setUnitId(String str) {
        this.unitId = str;
    }

    public void setPlacementId(String str) {
        this.placementId = str;
    }

    public void setAdType(int i2) {
        this.adType = i2;
    }

    public void calcRequestTime(long j2) {
        C7678a c7678a = new C7678a(new C7595h());
        this.mRequestTime = c7678a;
        c7678a.m25921b(this.unitId);
        this.mRequestTime.m25918a(1);
        this.mRequestTime.m25919a((j2 - this.startTime) + "");
    }

    public void saveRequestTime(int i2) {
        C7678a c7678a = this.mRequestTime;
        if (c7678a != null) {
            c7678a.m25920b(i2);
            this.mRequestTime.m25917a();
        }
    }

    public void saveHbState(int i2) {
        C7678a c7678a = this.mRequestTime;
        if (c7678a != null) {
            c7678a.m25922c(i2);
        }
    }
}
