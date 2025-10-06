package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.data.C7246d;
import com.ironsource.sdk.precache.C7275e;
import com.ironsource.sdk.service.C7289e;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.g0 */
/* loaded from: classes3.dex */
public class C7221g0 {

    /* renamed from: a */
    private final String f18024a;

    /* renamed from: b */
    private Context f18025b;

    /* renamed from: c */
    private C7289e f18026c;

    /* renamed from: d */
    private C7216e f18027d;

    /* renamed from: e */
    private C7230o f18028e;

    /* renamed from: f */
    private int f18029f;

    /* renamed from: g */
    private C7275e f18030g;

    /* renamed from: h */
    private int f18031h;

    /* renamed from: i */
    private int f18032i;

    /* renamed from: j */
    private final String f18033j = "g0";

    /* renamed from: k */
    private a f18034k;

    /* renamed from: com.ironsource.sdk.controller.g0$a */
    protected enum a {
        NOT_RECOVERED,
        RECOVERED,
        IN_RECOVERING,
        NOT_ALLOWED
    }

    public C7221g0(Context context, C7216e c7216e, C7289e c7289e, C7230o c7230o, int i2, C7275e c7275e, String str) {
        a m23318h = m23318h();
        this.f18034k = m23318h;
        if (m23318h != a.NOT_ALLOWED) {
            this.f18025b = context;
            this.f18027d = c7216e;
            this.f18026c = c7289e;
            this.f18028e = c7230o;
            this.f18029f = i2;
            this.f18030g = c7275e;
            this.f18031h = 0;
        }
        this.f18024a = str;
    }

    /* renamed from: h */
    private a m23318h() {
        this.f18032i = FeaturesManager.getInstance().getInitRecoverTrials();
        Logger.m23808i(this.f18033j, "getInitialState mMaxAllowedTrials: " + this.f18032i);
        if (this.f18032i > 0) {
            return a.NOT_RECOVERED;
        }
        Logger.m23808i(this.f18033j, "recovery is not allowed by config");
        return a.NOT_ALLOWED;
    }

    /* renamed from: k */
    private void m23319k() {
        if (this.f18031h != this.f18032i) {
            this.f18034k = a.NOT_RECOVERED;
            return;
        }
        Logger.m23808i(this.f18033j, "handleRecoveringEndedFailed | Reached max trials");
        this.f18034k = a.NOT_ALLOWED;
        m23321a();
    }

    /* renamed from: l */
    private void m23320l() {
        m23321a();
        this.f18034k = a.RECOVERED;
    }

    /* renamed from: a */
    public void m23321a() {
        this.f18025b = null;
        this.f18027d = null;
        this.f18026c = null;
        this.f18028e = null;
        this.f18030g = null;
    }

    /* renamed from: a */
    public void m23322a(boolean z) {
        if (this.f18034k != a.IN_RECOVERING) {
            return;
        }
        if (z) {
            m23320l();
        } else {
            m23319k();
        }
    }

    /* renamed from: a */
    public boolean m23323a(C7246d.c cVar, C7246d.b bVar) {
        Logger.m23808i(this.f18033j, "shouldRecoverWebController: ");
        a aVar = this.f18034k;
        if (aVar == a.NOT_ALLOWED) {
            Logger.m23808i(this.f18033j, "shouldRecoverWebController: false | recover is not allowed");
            return false;
        }
        if (cVar != C7246d.c.Native) {
            Logger.m23808i(this.f18033j, "shouldRecoverWebController: false | current controller type is: " + cVar);
            return false;
        }
        if (bVar == C7246d.b.Loading || bVar == C7246d.b.None) {
            Logger.m23808i(this.f18033j, "shouldRecoverWebController: false | a Controller is currently loading");
            return false;
        }
        if (aVar == a.RECOVERED) {
            Logger.m23808i(this.f18033j, "shouldRecoverWebController: false | already recovered");
            return false;
        }
        if (aVar == a.IN_RECOVERING) {
            Logger.m23808i(this.f18033j, "shouldRecoverWebController: false | currently in recovering");
            return false;
        }
        if (this.f18025b == null || this.f18027d == null || this.f18026c == null || this.f18028e == null) {
            Logger.m23808i(this.f18033j, "shouldRecoverWebController: false | missing mandatory param");
            return false;
        }
        Logger.m23808i(this.f18033j, "shouldRecoverWebController: true | allow recovering ");
        return true;
    }

    /* renamed from: b */
    public Context m23324b() {
        return this.f18025b;
    }

    /* renamed from: c */
    public String m23325c() {
        return this.f18024a;
    }

    /* renamed from: d */
    public C7216e m23326d() {
        return this.f18027d;
    }

    /* renamed from: e */
    public int m23327e() {
        return this.f18029f;
    }

    /* renamed from: f */
    public C7230o m23328f() {
        return this.f18028e;
    }

    /* renamed from: g */
    public C7275e m23329g() {
        return this.f18030g;
    }

    /* renamed from: i */
    public JSONObject m23330i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C7198a.h.f17548A0, m23333n());
            jSONObject.put(C7198a.h.f17550B0, this.f18031h);
            jSONObject.put(C7198a.h.f17552C0, this.f18032i);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: j */
    public C7289e m23331j() {
        return this.f18026c;
    }

    /* renamed from: m */
    public boolean m23332m() {
        return this.f18034k == a.IN_RECOVERING;
    }

    /* renamed from: n */
    public boolean m23333n() {
        return this.f18034k == a.RECOVERED;
    }

    /* renamed from: o */
    public void m23334o() {
        a aVar = this.f18034k;
        a aVar2 = a.IN_RECOVERING;
        if (aVar != aVar2) {
            this.f18031h++;
            Logger.m23808i(this.f18033j, "recoveringStarted - trial number " + this.f18031h);
            this.f18034k = aVar2;
        }
    }
}
