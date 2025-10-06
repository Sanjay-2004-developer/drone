package com.ironsource.mediationsdk.demandOnly;

import android.text.TextUtils;
import com.ironsource.adapters.ironsource.IronSourceLoadParameters;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.C7043g;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.C7070a;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;
import p441p.C8902b;

/* renamed from: com.ironsource.mediationsdk.demandOnly.r */
/* loaded from: classes3.dex */
public class C7018r {

    /* renamed from: a */
    protected AbstractAdapter f15587a;

    /* renamed from: b */
    protected C7070a f15588b;

    /* renamed from: c */
    protected JSONObject f15589c;

    /* renamed from: d */
    private a f15590d;

    /* renamed from: e */
    private Timer f15591e;

    /* renamed from: f */
    long f15592f;

    /* renamed from: g */
    protected String f15593g;

    /* renamed from: h */
    protected JSONObject f15594h;

    /* renamed from: i */
    protected List<String> f15595i;

    /* renamed from: j */
    protected String f15596j;

    /* renamed from: k */
    private final Object f15597k = new Object();

    /* renamed from: l */
    private final Object f15598l = new Object();

    /* renamed from: m */
    protected final IronSource.AD_UNIT f15599m;

    /* renamed from: com.ironsource.mediationsdk.demandOnly.r$a */
    protected enum a {
        NOT_LOADED,
        LOAD_IN_PROGRESS,
        LOADED,
        SHOW_IN_PROGRESS
    }

    public C7018r(C7070a c7070a, AbstractAdapter abstractAdapter) {
        this.f15588b = c7070a;
        this.f15599m = c7070a.m21882b();
        this.f15587a = abstractAdapter;
        JSONObject m21883c = c7070a.m21883c();
        this.f15589c = m21883c;
        try {
            m21883c.put(IronSourceLoadParameters.Constants.DEMAND_ONLY, true);
        } catch (JSONException unused) {
        }
        this.f15590d = a.NOT_LOADED;
        this.f15591e = null;
        this.f15593g = "";
        this.f15594h = null;
        this.f15595i = new ArrayList();
    }

    /* renamed from: a */
    a m21356a(a[] aVarArr, a aVar) {
        a aVar2;
        synchronized (this.f15597k) {
            aVar2 = this.f15590d;
            if (Arrays.asList(aVarArr).contains(this.f15590d)) {
                m21364b(aVar);
            }
        }
        return aVar2;
    }

    /* renamed from: a */
    public void m21357a(String str) {
        this.f15593g = str;
    }

    /* renamed from: a */
    protected void m21358a(List<String> list, String str, int i2, String str2, String str3) {
        Iterator it = ((List) C8902b.m29406a((ArrayList) list, new ArrayList())).iterator();
        while (it.hasNext()) {
            C7043g.m21499c().m21512a(str3, str, C7043g.m21499c().m21504a((String) it.next(), str, i2, str2, "", "", "", ""));
        }
    }

    /* renamed from: a */
    void m21359a(TimerTask timerTask) {
        synchronized (this.f15598l) {
            m21375p();
            Timer timer = new Timer();
            this.f15591e = timer;
            timer.schedule(timerTask, this.f15592f);
        }
    }

    /* renamed from: a */
    public void m21360a(JSONObject jSONObject) {
        this.f15594h = jSONObject;
    }

    /* renamed from: a */
    public void m21361a(boolean z) {
        try {
            this.f15589c.put("isOneFlow", z);
        } catch (Exception e2) {
            IronLog.INTERNAL.verbose("Can't set isOneFlow = " + z + ". Error: " + e2.getMessage());
        }
    }

    /* renamed from: a */
    boolean m21362a(a aVar) {
        boolean z;
        synchronized (this.f15597k) {
            z = this.f15590d == aVar;
        }
        return z;
    }

    /* renamed from: a */
    boolean m21363a(a aVar, a aVar2) {
        synchronized (this.f15597k) {
            if (this.f15590d != aVar) {
                return false;
            }
            m21364b(aVar2);
            return true;
        }
    }

    /* renamed from: b */
    void m21364b(a aVar) {
        IronLog.INTERNAL.verbose("DemandOnlySmash " + this.f15588b.m21886f() + ": current state=" + this.f15590d + ", new state=" + aVar);
        synchronized (this.f15597k) {
            this.f15590d = aVar;
        }
    }

    /* renamed from: b */
    public void m21365b(String str) {
        this.f15596j = C7043g.m21499c().m21518d(str);
    }

    /* renamed from: f */
    public C7070a m21366f() {
        return this.f15588b;
    }

    /* renamed from: g */
    public String m21367g() {
        return this.f15593g;
    }

    /* renamed from: h */
    public String m21368h() {
        return this.f15588b.m21886f();
    }

    /* renamed from: i */
    public int m21369i() {
        return this.f15588b.m21884d();
    }

    /* renamed from: j */
    public Map<String, Object> mo21295j() {
        HashMap hashMap = new HashMap();
        try {
            AbstractAdapter abstractAdapter = this.f15587a;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, abstractAdapter != null ? abstractAdapter.getVersion() : "");
            AbstractAdapter abstractAdapter2 = this.f15587a;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, abstractAdapter2 != null ? abstractAdapter2.getCoreSDKVersion() : "");
            hashMap.put(IronSourceConstants.EVENTS_SUB_PROVIDER_ID, this.f15588b.m21889i());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER, this.f15588b.m21881a());
            hashMap.put("isDemandOnly", 1);
            hashMap.put("instanceType", Integer.valueOf(this.f15588b.m21884d()));
            if (!TextUtils.isEmpty(this.f15593g)) {
                hashMap.put("auctionId", this.f15593g);
            }
            JSONObject jSONObject = this.f15594h;
            if (jSONObject != null && jSONObject.length() > 0) {
                hashMap.put("genericParams", this.f15594h);
            }
            if (!TextUtils.isEmpty(this.f15596j)) {
                hashMap.put(IronSourceConstants.EVENTS_DYNAMIC_DEMAND_SOURCE_ID, this.f15596j);
            }
            if (m21374o()) {
                hashMap.put("isOneFlow", 1);
            }
        } catch (Exception e2) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getProviderEventData " + m21368h() + ")", e2);
        }
        return hashMap;
    }

    /* renamed from: k */
    String m21370k() {
        a aVar = this.f15590d;
        return aVar == null ? "null" : aVar.toString();
    }

    /* renamed from: l */
    public String m21371l() {
        return this.f15588b.m21889i();
    }

    /* renamed from: m */
    public List<String> m21372m() {
        return this.f15595i;
    }

    /* renamed from: n */
    public boolean m21373n() {
        return this.f15588b.m21890j();
    }

    /* renamed from: o */
    public boolean m21374o() {
        return this.f15589c.optBoolean("isOneFlow", false);
    }

    /* renamed from: p */
    void m21375p() {
        synchronized (this.f15598l) {
            Timer timer = this.f15591e;
            if (timer != null) {
                timer.cancel();
                this.f15591e = null;
            }
        }
    }
}
