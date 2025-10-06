package com.ironsource.mediationsdk.demandOnly;

import android.text.TextUtils;
import com.ironsource.adapters.ironsource.IronSourceLoadParameters;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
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

/* loaded from: classes3.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    protected AbstractAdapter f9617a;

    /* renamed from: b, reason: collision with root package name */
    protected com.ironsource.mediationsdk.model.a f9618b;

    /* renamed from: c, reason: collision with root package name */
    protected JSONObject f9619c;

    /* renamed from: d, reason: collision with root package name */
    private a f9620d;

    /* renamed from: e, reason: collision with root package name */
    private Timer f9621e;

    /* renamed from: f, reason: collision with root package name */
    long f9622f;

    /* renamed from: g, reason: collision with root package name */
    protected String f9623g;

    /* renamed from: h, reason: collision with root package name */
    protected JSONObject f9624h;

    /* renamed from: i, reason: collision with root package name */
    protected List<String> f9625i;

    /* renamed from: j, reason: collision with root package name */
    protected String f9626j;

    /* renamed from: k, reason: collision with root package name */
    private final Object f9627k = new Object();

    /* renamed from: l, reason: collision with root package name */
    private final Object f9628l = new Object();

    /* renamed from: m, reason: collision with root package name */
    protected final IronSource.AD_UNIT f9629m;

    protected enum a {
        NOT_LOADED,
        LOAD_IN_PROGRESS,
        LOADED,
        SHOW_IN_PROGRESS
    }

    public r(com.ironsource.mediationsdk.model.a aVar, AbstractAdapter abstractAdapter) {
        this.f9618b = aVar;
        this.f9629m = aVar.b();
        this.f9617a = abstractAdapter;
        JSONObject c2 = aVar.c();
        this.f9619c = c2;
        try {
            c2.put(IronSourceLoadParameters.Constants.DEMAND_ONLY, true);
        } catch (JSONException unused) {
        }
        this.f9620d = a.NOT_LOADED;
        this.f9621e = null;
        this.f9623g = "";
        this.f9624h = null;
        this.f9625i = new ArrayList();
    }

    a a(a[] aVarArr, a aVar) {
        a aVar2;
        synchronized (this.f9627k) {
            aVar2 = this.f9620d;
            if (Arrays.asList(aVarArr).contains(this.f9620d)) {
                b(aVar);
            }
        }
        return aVar2;
    }

    public void a(String str) {
        this.f9623g = str;
    }

    protected void a(List<String> list, String str, int i2, String str2, String str3) {
        Iterator it = ((List) p.b.a((ArrayList) list, new ArrayList())).iterator();
        while (it.hasNext()) {
            com.ironsource.mediationsdk.g.c().a(str3, str, com.ironsource.mediationsdk.g.c().a((String) it.next(), str, i2, str2, "", "", "", ""));
        }
    }

    void a(TimerTask timerTask) {
        synchronized (this.f9628l) {
            p();
            Timer timer = new Timer();
            this.f9621e = timer;
            timer.schedule(timerTask, this.f9622f);
        }
    }

    public void a(JSONObject jSONObject) {
        this.f9624h = jSONObject;
    }

    public void a(boolean z) {
        try {
            this.f9619c.put("isOneFlow", z);
        } catch (Exception e2) {
            IronLog.INTERNAL.verbose("Can't set isOneFlow = " + z + ". Error: " + e2.getMessage());
        }
    }

    boolean a(a aVar) {
        boolean z;
        synchronized (this.f9627k) {
            z = this.f9620d == aVar;
        }
        return z;
    }

    boolean a(a aVar, a aVar2) {
        synchronized (this.f9627k) {
            if (this.f9620d != aVar) {
                return false;
            }
            b(aVar2);
            return true;
        }
    }

    void b(a aVar) {
        IronLog.INTERNAL.verbose("DemandOnlySmash " + this.f9618b.f() + ": current state=" + this.f9620d + ", new state=" + aVar);
        synchronized (this.f9627k) {
            this.f9620d = aVar;
        }
    }

    public void b(String str) {
        this.f9626j = com.ironsource.mediationsdk.g.c().d(str);
    }

    public com.ironsource.mediationsdk.model.a f() {
        return this.f9618b;
    }

    public String g() {
        return this.f9623g;
    }

    public String h() {
        return this.f9618b.f();
    }

    public int i() {
        return this.f9618b.d();
    }

    public Map<String, Object> j() {
        HashMap hashMap = new HashMap();
        try {
            AbstractAdapter abstractAdapter = this.f9617a;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, abstractAdapter != null ? abstractAdapter.getVersion() : "");
            AbstractAdapter abstractAdapter2 = this.f9617a;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, abstractAdapter2 != null ? abstractAdapter2.getCoreSDKVersion() : "");
            hashMap.put(IronSourceConstants.EVENTS_SUB_PROVIDER_ID, this.f9618b.i());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER, this.f9618b.a());
            hashMap.put("isDemandOnly", 1);
            hashMap.put("instanceType", Integer.valueOf(this.f9618b.d()));
            if (!TextUtils.isEmpty(this.f9623g)) {
                hashMap.put("auctionId", this.f9623g);
            }
            JSONObject jSONObject = this.f9624h;
            if (jSONObject != null && jSONObject.length() > 0) {
                hashMap.put("genericParams", this.f9624h);
            }
            if (!TextUtils.isEmpty(this.f9626j)) {
                hashMap.put(IronSourceConstants.EVENTS_DYNAMIC_DEMAND_SOURCE_ID, this.f9626j);
            }
            if (o()) {
                hashMap.put("isOneFlow", 1);
            }
        } catch (Exception e2) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getProviderEventData " + h() + ")", e2);
        }
        return hashMap;
    }

    String k() {
        a aVar = this.f9620d;
        return aVar == null ? "null" : aVar.toString();
    }

    public String l() {
        return this.f9618b.i();
    }

    public List<String> m() {
        return this.f9625i;
    }

    public boolean n() {
        return this.f9618b.j();
    }

    public boolean o() {
        return this.f9619c.optBoolean("isOneFlow", false);
    }

    void p() {
        synchronized (this.f9628l) {
            Timer timer = this.f9621e;
            if (timer != null) {
                timer.cancel();
                this.f9621e = null;
            }
        }
    }
}
