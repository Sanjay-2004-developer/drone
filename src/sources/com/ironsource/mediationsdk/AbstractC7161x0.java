package com.ironsource.mediationsdk;

import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.C7070a;
import com.ironsource.mediationsdk.utils.C7154p;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.x0 */
/* loaded from: classes3.dex */
public abstract class AbstractC7161x0 implements C7154p.a {

    /* renamed from: a */
    protected AbstractAdapter f17049a;

    /* renamed from: b */
    protected C7070a f17050b;

    /* renamed from: c */
    private boolean f17051c;

    /* renamed from: d */
    protected JSONObject f17052d;

    /* renamed from: e */
    protected String f17053e;

    /* renamed from: f */
    protected int f17054f;

    /* renamed from: g */
    protected Long f17055g = null;

    AbstractC7161x0(C7070a c7070a, AbstractAdapter abstractAdapter) {
        this.f17050b = c7070a;
        this.f17049a = abstractAdapter;
        this.f17052d = c7070a.m21883c();
    }

    /* renamed from: a */
    private void m22767a(String str, int i2) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, mo21825k() + " " + mo21080c() + " : " + str, i2);
    }

    /* renamed from: a */
    public void m22768a(String str) {
        m22767a(str, 0);
    }

    /* renamed from: a */
    public void m22769a(boolean z) {
        this.f17051c = z;
    }

    @Override // com.ironsource.mediationsdk.utils.C7154p.a
    /* renamed from: b */
    public int mo21078b() {
        return this.f17050b.m21885e();
    }

    /* renamed from: b */
    public void m22770b(String str) {
        m22767a(str, 3);
    }

    @Override // com.ironsource.mediationsdk.utils.C7154p.a
    /* renamed from: c */
    public String mo21080c() {
        return this.f17050b.m21886f();
    }

    /* renamed from: c */
    public void m22771c(String str) {
        this.f17053e = C7043g.m21499c().m21518d(str);
    }

    /* renamed from: d */
    public abstract IronSource.AD_UNIT mo21824d();

    /* renamed from: e */
    public Long m22772e() {
        return this.f17055g;
    }

    /* renamed from: f */
    public String m22773f() {
        return String.format("%s %s", m22776i(), Integer.valueOf(hashCode()));
    }

    /* renamed from: g */
    public int m22774g() {
        return this.f17050b.m21884d();
    }

    /* renamed from: h */
    public boolean m22775h() {
        return this.f17051c;
    }

    /* renamed from: i */
    public String m22776i() {
        return this.f17050b.m21888h().isMultipleInstances() ? this.f17050b.m21888h().getProviderTypeForReflection() : this.f17050b.m21888h().getProviderName();
    }

    /* renamed from: j */
    public String m22777j() {
        return this.f17050b.m21887g();
    }

    /* renamed from: k */
    public abstract String mo21825k();

    /* renamed from: l */
    public int mo21826l() {
        return 1;
    }

    /* renamed from: m */
    public Map<String, Object> m22778m() {
        HashMap hashMap = new HashMap();
        try {
            AbstractAdapter abstractAdapter = this.f17049a;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, abstractAdapter != null ? abstractAdapter.getVersion() : "");
            AbstractAdapter abstractAdapter2 = this.f17049a;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, abstractAdapter2 != null ? abstractAdapter2.getCoreSDKVersion() : "");
            hashMap.put(IronSourceConstants.EVENTS_SUB_PROVIDER_ID, this.f17050b.m21889i());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER, this.f17050b.m21881a());
            hashMap.put("instanceType", Integer.valueOf(m22781p() ? 2 : 1));
            hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(mo21826l()));
            if (!TextUtils.isEmpty(this.f17053e)) {
                hashMap.put(IronSourceConstants.EVENTS_DYNAMIC_DEMAND_SOURCE_ID, this.f17053e);
            }
        } catch (Throwable th) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getProviderEventData " + mo21080c() + ")", th);
        }
        return hashMap;
    }

    /* renamed from: n */
    public int m22779n() {
        return this.f17054f;
    }

    /* renamed from: o */
    public boolean m22780o() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        try {
            if (ContextProvider.getInstance().getCurrentActiveActivity() != null || !this.f17049a.isUsingActivityBeforeImpression(mo21824d())) {
                return false;
            }
            ironLog.verbose(mo21080c() + " - is using activity before impression and activity is null");
            return true;
        } catch (Throwable th) {
            m22770b("Exception while calling adapter.isUsingActivityBeforeImpression() - " + th.getLocalizedMessage());
            return true;
        }
    }

    /* renamed from: p */
    public boolean m22781p() {
        return this.f17050b.m21890j();
    }

    /* renamed from: q */
    public void mo22406q() {
        try {
            AbstractAdapter abstractAdapter = this.f17049a;
            if (abstractAdapter != null) {
                abstractAdapter.releaseMemory(this.f17050b.m21882b(), this.f17052d);
            }
        } catch (Throwable th) {
            IronLog.INTERNAL.error("exception - " + th.getMessage());
        }
        this.f17049a = null;
    }

    /* renamed from: r */
    public boolean m22782r() {
        if (m22780o()) {
            return false;
        }
        return m22781p() || m22783s();
    }

    /* renamed from: s */
    public boolean m22783s() {
        return this.f17050b.m21891k();
    }
}
