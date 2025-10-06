package com.ironsource.mediationsdk;

import android.app.Activity;
import android.text.TextUtils;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.lang.ref.WeakReference;
import java.util.UUID;
import org.json.JSONObject;
import p441p.C8903c;

/* renamed from: com.ironsource.mediationsdk.a */
/* loaded from: classes3.dex */
public abstract class AbstractC6941a<Listener extends AdapterAdListener> extends BaseAdAdapter<C7099p0, Listener> implements AdapterAdFullScreenInterface<Listener>, AdapterBannerInterface<Listener>, AdapterNativeAdInterface<Listener> {

    /* renamed from: a */
    protected AbstractAdapter f15045a;

    /* renamed from: b */
    protected WeakReference<Listener> f15046b;

    public AbstractC6941a(AbstractAdapter abstractAdapter, NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, UUID uuid) {
        super(ad_unit, networkSettings, uuid);
        this.f15046b = new WeakReference<>(null);
        this.f15045a = abstractAdapter;
    }

    /* renamed from: a */
    public static AbstractC6941a<?> m20772a(AbstractAdapter abstractAdapter, NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, UUID uuid) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            return new C7165z0(abstractAdapter, networkSettings);
        }
        if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            return new C7028e0(abstractAdapter, networkSettings);
        }
        if (ad_unit == IronSource.AD_UNIT.BANNER) {
            return new C7102r(abstractAdapter, networkSettings);
        }
        if (ad_unit == IronSource.AD_UNIT.NATIVE_AD) {
            return new C7097o0(abstractAdapter, networkSettings, uuid);
        }
        IronLog.INTERNAL.error("ad unit not supported - " + ad_unit);
        return null;
    }

    /* renamed from: a */
    private void m20773a(AdData adData, Listener listener) {
        this.f15046b = new WeakReference<>(listener);
        mo20778a(C8903c.m29414a(adData.getConfiguration()), C8903c.m29414a(adData.getAdUnitData()), adData);
    }

    /* renamed from: b */
    private void m20774b(String str) {
        IronLog.INTERNAL.error(m20776a("Method '" + str + "' is not supported for " + getClass().getName()));
    }

    /* renamed from: a */
    protected String m20775a() {
        return m20776a((String) null);
    }

    /* renamed from: a */
    protected String m20776a(String str) {
        String ad_unit = mo20779b().toString();
        if (TextUtils.isEmpty(str)) {
            return ad_unit;
        }
        return ad_unit + " - " + str;
    }

    /* renamed from: a */
    protected void mo20777a(JSONObject jSONObject) {
        m20774b("destroyAd");
    }

    /* renamed from: a */
    protected abstract void mo20778a(JSONObject jSONObject, JSONObject jSONObject2, AdData adData);

    /* renamed from: b */
    protected abstract IronSource.AD_UNIT mo20779b();

    /* renamed from: b */
    protected boolean mo20780b(JSONObject jSONObject) {
        m20774b("isAdAvailable");
        return false;
    }

    /* renamed from: c */
    protected void mo20781c(JSONObject jSONObject) {
        m20774b("showAd");
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface, com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface
    public void destroyAd(AdData adData) {
        mo20777a(C8903c.m29414a(adData.getConfiguration()));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface
    public boolean isAdAvailable(AdData adData) {
        return mo20780b(C8903c.m29414a(adData.getConfiguration()));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface
    public void loadAd(AdData adData, Activity activity, ISBannerSize iSBannerSize, Listener listener) {
        m20773a(adData, listener);
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface, com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface
    public void loadAd(AdData adData, Activity activity, Listener listener) {
        m20773a(adData, listener);
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter
    public void releaseMemory() {
        IronLog.INTERNAL.verbose(m20775a());
        AbstractAdapter abstractAdapter = this.f15045a;
        if (abstractAdapter != null) {
            abstractAdapter.releaseMemory(mo20779b(), new JSONObject());
            this.f15045a = null;
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface
    public void showAd(AdData adData, Listener listener) {
        this.f15046b = new WeakReference<>(listener);
        mo20781c(C8903c.m29414a(adData.getConfiguration()));
    }
}
