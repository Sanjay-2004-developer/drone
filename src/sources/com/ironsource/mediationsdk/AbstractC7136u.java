package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.C7139a;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.u */
/* loaded from: classes3.dex */
public abstract class AbstractC7136u {

    /* renamed from: a */
    private HashSet<ImpressionDataListener> f16684a;

    /* renamed from: b */
    protected C7139a f16685b;

    /* renamed from: c */
    protected IronSourceSegment f16686c;

    /* renamed from: d */
    protected AdInfo f16687d;

    public AbstractC7136u(HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        new HashSet();
        this.f16684a = hashSet;
        this.f16685b = new C7139a();
        this.f16686c = ironSourceSegment;
    }

    /* renamed from: a */
    protected void m22509a(IronSource.AD_UNIT ad_unit) {
        this.f16685b.m22577a(ad_unit, false);
    }

    /* renamed from: a */
    public void m22510a(IronSourceSegment ironSourceSegment) {
        this.f16686c = ironSourceSegment;
    }

    /* renamed from: a */
    public void m22511a(ImpressionData impressionData) {
        if (impressionData != null) {
            this.f16687d = new AdInfo(impressionData);
        }
    }

    /* renamed from: a */
    public void m22512a(ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f16684a.remove(impressionDataListener);
        }
    }

    /* renamed from: a */
    protected void m22513a(C7098p c7098p, String str) {
        if (c7098p == null) {
            IronLog.INTERNAL.verbose("no auctionResponseItem or listener");
            return;
        }
        ImpressionData m22205a = c7098p.m22205a(str);
        if (m22205a != null) {
            Iterator<ImpressionDataListener> it = this.f16684a.iterator();
            while (it.hasNext()) {
                ImpressionDataListener next = it.next();
                IronLog.CALLBACK.info("onImpressionSuccess " + next.getClass().getSimpleName() + ": " + m22205a);
                next.onImpressionSuccess(m22205a);
            }
        }
    }

    /* renamed from: a */
    protected void m22514a(JSONObject jSONObject, IronSource.AD_UNIT ad_unit) {
        this.f16685b.m22577a(ad_unit, jSONObject != null ? jSONObject.optBoolean(C7043g.f15801e, false) : false);
    }

    /* renamed from: b */
    public void m22515b(ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f16684a.add(impressionDataListener);
        }
    }

    /* renamed from: c */
    public void m22516c() {
        synchronized (this) {
            this.f16684a.clear();
        }
    }

    /* renamed from: e */
    protected String m22517e() {
        return "fallback_" + System.currentTimeMillis();
    }

    /* renamed from: f */
    public void m22518f() {
        this.f16687d = null;
    }
}
