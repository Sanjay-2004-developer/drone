package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    private HashSet<ImpressionDataListener> f10536a;

    /* renamed from: b, reason: collision with root package name */
    protected com.ironsource.mediationsdk.utils.a f10537b;

    /* renamed from: c, reason: collision with root package name */
    protected IronSourceSegment f10538c;

    /* renamed from: d, reason: collision with root package name */
    protected AdInfo f10539d;

    public u(HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        new HashSet();
        this.f10536a = hashSet;
        this.f10537b = new com.ironsource.mediationsdk.utils.a();
        this.f10538c = ironSourceSegment;
    }

    protected void a(IronSource.AD_UNIT ad_unit) {
        this.f10537b.a(ad_unit, false);
    }

    public void a(IronSourceSegment ironSourceSegment) {
        this.f10538c = ironSourceSegment;
    }

    public void a(ImpressionData impressionData) {
        if (impressionData != null) {
            this.f10539d = new AdInfo(impressionData);
        }
    }

    public void a(ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f10536a.remove(impressionDataListener);
        }
    }

    protected void a(p pVar, String str) {
        if (pVar == null) {
            IronLog.INTERNAL.verbose("no auctionResponseItem or listener");
            return;
        }
        ImpressionData a2 = pVar.a(str);
        if (a2 != null) {
            Iterator<ImpressionDataListener> it = this.f10536a.iterator();
            while (it.hasNext()) {
                ImpressionDataListener next = it.next();
                IronLog.CALLBACK.info("onImpressionSuccess " + next.getClass().getSimpleName() + ": " + a2);
                next.onImpressionSuccess(a2);
            }
        }
    }

    protected void a(JSONObject jSONObject, IronSource.AD_UNIT ad_unit) {
        this.f10537b.a(ad_unit, jSONObject != null ? jSONObject.optBoolean(g.f9772e, false) : false);
    }

    public void b(ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f10536a.add(impressionDataListener);
        }
    }

    public void c() {
        synchronized (this) {
            this.f10536a.clear();
        }
    }

    protected String e() {
        return "fallback_" + System.currentTimeMillis();
    }

    public void f() {
        this.f10539d = null;
    }
}
