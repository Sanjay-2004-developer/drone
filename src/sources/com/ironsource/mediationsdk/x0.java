package com.ironsource.mediationsdk;

import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.p;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class x0 implements p.a {

    /* renamed from: a, reason: collision with root package name */
    protected AbstractAdapter f10733a;

    /* renamed from: b, reason: collision with root package name */
    protected com.ironsource.mediationsdk.model.a f10734b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f10735c;

    /* renamed from: d, reason: collision with root package name */
    protected JSONObject f10736d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10737e;

    /* renamed from: f, reason: collision with root package name */
    protected int f10738f;

    /* renamed from: g, reason: collision with root package name */
    protected Long f10739g = null;

    x0(com.ironsource.mediationsdk.model.a aVar, AbstractAdapter abstractAdapter) {
        this.f10734b = aVar;
        this.f10733a = abstractAdapter;
        this.f10736d = aVar.c();
    }

    private void a(String str, int i2) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, k() + " " + c() + " : " + str, i2);
    }

    public void a(String str) {
        a(str, 0);
    }

    public void a(boolean z) {
        this.f10735c = z;
    }

    @Override // com.ironsource.mediationsdk.utils.p.a
    public int b() {
        return this.f10734b.e();
    }

    public void b(String str) {
        a(str, 3);
    }

    @Override // com.ironsource.mediationsdk.utils.p.a
    public String c() {
        return this.f10734b.f();
    }

    public void c(String str) {
        this.f10737e = g.c().d(str);
    }

    public abstract IronSource.AD_UNIT d();

    public Long e() {
        return this.f10739g;
    }

    public String f() {
        return String.format("%s %s", i(), Integer.valueOf(hashCode()));
    }

    public int g() {
        return this.f10734b.d();
    }

    public boolean h() {
        return this.f10735c;
    }

    public String i() {
        return this.f10734b.h().isMultipleInstances() ? this.f10734b.h().getProviderTypeForReflection() : this.f10734b.h().getProviderName();
    }

    public String j() {
        return this.f10734b.g();
    }

    public abstract String k();

    public int l() {
        return 1;
    }

    public Map<String, Object> m() {
        HashMap hashMap = new HashMap();
        try {
            AbstractAdapter abstractAdapter = this.f10733a;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, abstractAdapter != null ? abstractAdapter.getVersion() : "");
            AbstractAdapter abstractAdapter2 = this.f10733a;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, abstractAdapter2 != null ? abstractAdapter2.getCoreSDKVersion() : "");
            hashMap.put(IronSourceConstants.EVENTS_SUB_PROVIDER_ID, this.f10734b.i());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER, this.f10734b.a());
            hashMap.put("instanceType", Integer.valueOf(p() ? 2 : 1));
            hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(l()));
            if (!TextUtils.isEmpty(this.f10737e)) {
                hashMap.put(IronSourceConstants.EVENTS_DYNAMIC_DEMAND_SOURCE_ID, this.f10737e);
            }
        } catch (Throwable th) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getProviderEventData " + c() + ")", th);
        }
        return hashMap;
    }

    public int n() {
        return this.f10738f;
    }

    public boolean o() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        try {
            if (ContextProvider.getInstance().getCurrentActiveActivity() != null || !this.f10733a.isUsingActivityBeforeImpression(d())) {
                return false;
            }
            ironLog.verbose(c() + " - is using activity before impression and activity is null");
            return true;
        } catch (Throwable th) {
            b("Exception while calling adapter.isUsingActivityBeforeImpression() - " + th.getLocalizedMessage());
            return true;
        }
    }

    public boolean p() {
        return this.f10734b.j();
    }

    public void q() {
        try {
            AbstractAdapter abstractAdapter = this.f10733a;
            if (abstractAdapter != null) {
                abstractAdapter.releaseMemory(this.f10734b.b(), this.f10736d);
            }
        } catch (Throwable th) {
            IronLog.INTERNAL.error("exception - " + th.getMessage());
        }
        this.f10733a = null;
    }

    public boolean r() {
        if (o()) {
            return false;
        }
        return p() || s();
    }

    public boolean s() {
        return this.f10734b.k();
    }
}
