package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.sdk.constants.a;
import com.ironsource.sdk.data.d;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class g0 {

    /* renamed from: a, reason: collision with root package name */
    private final String f11448a;

    /* renamed from: b, reason: collision with root package name */
    private Context f11449b;

    /* renamed from: c, reason: collision with root package name */
    private com.ironsource.sdk.service.e f11450c;

    /* renamed from: d, reason: collision with root package name */
    private e f11451d;

    /* renamed from: e, reason: collision with root package name */
    private o f11452e;

    /* renamed from: f, reason: collision with root package name */
    private int f11453f;

    /* renamed from: g, reason: collision with root package name */
    private com.ironsource.sdk.precache.e f11454g;

    /* renamed from: h, reason: collision with root package name */
    private int f11455h;

    /* renamed from: i, reason: collision with root package name */
    private int f11456i;

    /* renamed from: j, reason: collision with root package name */
    private final String f11457j = "g0";

    /* renamed from: k, reason: collision with root package name */
    private a f11458k;

    protected enum a {
        NOT_RECOVERED,
        RECOVERED,
        IN_RECOVERING,
        NOT_ALLOWED
    }

    public g0(Context context, e eVar, com.ironsource.sdk.service.e eVar2, o oVar, int i2, com.ironsource.sdk.precache.e eVar3, String str) {
        a h2 = h();
        this.f11458k = h2;
        if (h2 != a.NOT_ALLOWED) {
            this.f11449b = context;
            this.f11451d = eVar;
            this.f11450c = eVar2;
            this.f11452e = oVar;
            this.f11453f = i2;
            this.f11454g = eVar3;
            this.f11455h = 0;
        }
        this.f11448a = str;
    }

    private a h() {
        this.f11456i = FeaturesManager.getInstance().getInitRecoverTrials();
        Logger.i(this.f11457j, "getInitialState mMaxAllowedTrials: " + this.f11456i);
        if (this.f11456i > 0) {
            return a.NOT_RECOVERED;
        }
        Logger.i(this.f11457j, "recovery is not allowed by config");
        return a.NOT_ALLOWED;
    }

    private void k() {
        if (this.f11455h != this.f11456i) {
            this.f11458k = a.NOT_RECOVERED;
            return;
        }
        Logger.i(this.f11457j, "handleRecoveringEndedFailed | Reached max trials");
        this.f11458k = a.NOT_ALLOWED;
        a();
    }

    private void l() {
        a();
        this.f11458k = a.RECOVERED;
    }

    public void a() {
        this.f11449b = null;
        this.f11451d = null;
        this.f11450c = null;
        this.f11452e = null;
        this.f11454g = null;
    }

    public void a(boolean z) {
        if (this.f11458k != a.IN_RECOVERING) {
            return;
        }
        if (z) {
            l();
        } else {
            k();
        }
    }

    public boolean a(d.c cVar, d.b bVar) {
        Logger.i(this.f11457j, "shouldRecoverWebController: ");
        a aVar = this.f11458k;
        if (aVar == a.NOT_ALLOWED) {
            Logger.i(this.f11457j, "shouldRecoverWebController: false | recover is not allowed");
            return false;
        }
        if (cVar != d.c.Native) {
            Logger.i(this.f11457j, "shouldRecoverWebController: false | current controller type is: " + cVar);
            return false;
        }
        if (bVar == d.b.Loading || bVar == d.b.None) {
            Logger.i(this.f11457j, "shouldRecoverWebController: false | a Controller is currently loading");
            return false;
        }
        if (aVar == a.RECOVERED) {
            Logger.i(this.f11457j, "shouldRecoverWebController: false | already recovered");
            return false;
        }
        if (aVar == a.IN_RECOVERING) {
            Logger.i(this.f11457j, "shouldRecoverWebController: false | currently in recovering");
            return false;
        }
        if (this.f11449b == null || this.f11451d == null || this.f11450c == null || this.f11452e == null) {
            Logger.i(this.f11457j, "shouldRecoverWebController: false | missing mandatory param");
            return false;
        }
        Logger.i(this.f11457j, "shouldRecoverWebController: true | allow recovering ");
        return true;
    }

    public Context b() {
        return this.f11449b;
    }

    public String c() {
        return this.f11448a;
    }

    public e d() {
        return this.f11451d;
    }

    public int e() {
        return this.f11453f;
    }

    public o f() {
        return this.f11452e;
    }

    public com.ironsource.sdk.precache.e g() {
        return this.f11454g;
    }

    public JSONObject i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(a.h.A0, n());
            jSONObject.put(a.h.B0, this.f11455h);
            jSONObject.put(a.h.C0, this.f11456i);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public com.ironsource.sdk.service.e j() {
        return this.f11450c;
    }

    public boolean m() {
        return this.f11458k == a.IN_RECOVERING;
    }

    public boolean n() {
        return this.f11458k == a.RECOVERED;
    }

    public void o() {
        a aVar = this.f11458k;
        a aVar2 = a.IN_RECOVERING;
        if (aVar != aVar2) {
            this.f11455h++;
            Logger.i(this.f11457j, "recoveringStarted - trial number " + this.f11455h);
            this.f11458k = aVar2;
        }
    }
}
