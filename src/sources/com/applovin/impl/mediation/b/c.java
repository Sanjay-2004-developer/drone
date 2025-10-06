package com.applovin.impl.mediation.b;

import android.os.SystemClock;
import com.applovin.impl.sdk.n;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c extends a implements com.applovin.impl.sdk.ad.g {
    private final AtomicBoolean auA;
    private final AtomicBoolean auB;
    private boolean auC;
    private final AtomicReference<com.applovin.impl.sdk.b.c> auz;
    private boolean isExpired;

    public boolean yk() {
        return this.auC;
    }

    public void aH(boolean z) {
        this.auC = z;
    }

    public c(int i2, Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, n nVar) {
        super(i2, map, jSONObject, jSONObject2, null, nVar);
        this.auB = new AtomicBoolean();
        this.auz = new AtomicReference<>();
        this.auA = new AtomicBoolean();
    }

    private c(c cVar, com.applovin.impl.mediation.g gVar) {
        super(cVar.ah(), cVar.getLocalExtraParameters(), cVar.yz(), cVar.yy(), gVar, cVar.sdk);
        this.auB = new AtomicBoolean();
        this.auz = cVar.auz;
        this.auA = cVar.auA;
    }

    @Override // com.applovin.impl.mediation.b.a
    public a k(com.applovin.impl.mediation.g gVar) {
        return new c(this, gVar);
    }

    public long xW() {
        long longFromAdObject = getLongFromAdObject("ad_hidden_timeout_ms", -1L);
        return longFromAdObject >= 0 ? longFromAdObject : getLongFromFullResponse("ad_hidden_timeout_ms", ((Long) this.sdk.a(com.applovin.impl.sdk.c.a.aJN)).longValue());
    }

    public boolean xX() {
        if (b("schedule_ad_hidden_on_ad_dismiss", (Boolean) false).booleanValue()) {
            return true;
        }
        return a("schedule_ad_hidden_on_ad_dismiss", (Boolean) this.sdk.a(com.applovin.impl.sdk.c.a.aJO)).booleanValue();
    }

    public boolean xY() {
        if (b("schedule_ad_hidden_on_single_task_app_relaunch", (Boolean) false).booleanValue()) {
            return true;
        }
        return a("schedule_ad_hidden_on_single_task_app_relaunch", (Boolean) this.sdk.a(com.applovin.impl.sdk.c.a.aJP)).booleanValue();
    }

    public long xZ() {
        long longFromAdObject = getLongFromAdObject("ad_hidden_on_ad_dismiss_callback_delay_ms", -1L);
        return longFromAdObject >= 0 ? longFromAdObject : getLongFromFullResponse("ad_hidden_on_ad_dismiss_callback_delay_ms", ((Long) this.sdk.a(com.applovin.impl.sdk.c.a.aJQ)).longValue());
    }

    public long ya() {
        if (xM() > 0) {
            return SystemClock.elapsedRealtime() - xM();
        }
        return -1L;
    }

    public long yb() {
        long longFromAdObject = getLongFromAdObject("fullscreen_display_delay_ms", -1L);
        return longFromAdObject >= 0 ? longFromAdObject : ((Long) this.sdk.a(com.applovin.impl.sdk.c.a.aJy)).longValue();
    }

    public long yc() {
        return getLongFromAdObject("ahdm", ((Long) this.sdk.a(com.applovin.impl.sdk.c.a.aJA)).longValue());
    }

    public boolean yd() {
        return b("susaode", (Boolean) this.sdk.a(com.applovin.impl.sdk.c.a.aJz)).booleanValue();
    }

    public String ye() {
        return getStringFromFullResponse("mcode", "");
    }

    public boolean yf() {
        return this.auA.get();
    }

    public void yg() {
        this.auA.set(true);
    }

    public void a(com.applovin.impl.sdk.b.c cVar) {
        this.auz.set(cVar);
    }

    public com.applovin.impl.sdk.b.c yh() {
        return this.auz.getAndSet(null);
    }

    public AtomicBoolean yi() {
        return this.auB;
    }

    @Override // com.applovin.impl.sdk.ad.g
    public long getTimeToLiveMillis() {
        return yj() - (SystemClock.elapsedRealtime() - xM());
    }

    private long yj() {
        long longFromAdObject = getLongFromAdObject("ad_expiration_ms", -1L);
        return longFromAdObject < 0 ? getLongFromFullResponse("ad_expiration_ms", ((Long) this.sdk.a(com.applovin.impl.sdk.c.a.aJH)).longValue()) : longFromAdObject;
    }

    @Override // com.applovin.impl.sdk.ad.g
    public void setExpired() {
        this.isExpired = true;
    }
}
