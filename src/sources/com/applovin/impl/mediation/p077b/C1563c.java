package com.applovin.impl.mediation.p077b;

import android.os.SystemClock;
import com.applovin.impl.mediation.C1639g;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p101ad.InterfaceC1696g;
import com.applovin.impl.sdk.p102b.C1706c;
import com.applovin.impl.sdk.p103c.C1708a;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.b.c */
/* loaded from: classes.dex */
public class C1563c extends AbstractC1561a implements InterfaceC1696g {
    private final AtomicBoolean auA;
    private final AtomicBoolean auB;
    private boolean auC;
    private final AtomicReference<C1706c> auz;
    private boolean isExpired;

    /* renamed from: yk */
    public boolean m7451yk() {
        return this.auC;
    }

    /* renamed from: aH */
    public void m7437aH(boolean z) {
        this.auC = z;
    }

    public C1563c(int i2, Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, C1760n c1760n) {
        super(i2, map, jSONObject, jSONObject2, null, c1760n);
        this.auB = new AtomicBoolean();
        this.auz = new AtomicReference<>();
        this.auA = new AtomicBoolean();
    }

    private C1563c(C1563c c1563c, C1639g c1639g) {
        super(c1563c.m7401ah(), c1563c.getLocalExtraParameters(), c1563c.m7491yz(), c1563c.m7490yy(), c1639g, c1563c.sdk);
        this.auB = new AtomicBoolean();
        this.auz = c1563c.auz;
        this.auA = c1563c.auA;
    }

    @Override // com.applovin.impl.mediation.p077b.AbstractC1561a
    /* renamed from: k */
    public AbstractC1561a mo7405k(C1639g c1639g) {
        return new C1563c(this, c1639g);
    }

    /* renamed from: xW */
    public long m7438xW() {
        long longFromAdObject = getLongFromAdObject("ad_hidden_timeout_ms", -1L);
        return longFromAdObject >= 0 ? longFromAdObject : getLongFromFullResponse("ad_hidden_timeout_ms", ((Long) this.sdk.m9165a(C1708a.aJN)).longValue());
    }

    /* renamed from: xX */
    public boolean m7439xX() {
        if (m7473b("schedule_ad_hidden_on_ad_dismiss", (Boolean) false).booleanValue()) {
            return true;
        }
        return m7470a("schedule_ad_hidden_on_ad_dismiss", (Boolean) this.sdk.m9165a(C1708a.aJO)).booleanValue();
    }

    /* renamed from: xY */
    public boolean m7440xY() {
        if (m7473b("schedule_ad_hidden_on_single_task_app_relaunch", (Boolean) false).booleanValue()) {
            return true;
        }
        return m7470a("schedule_ad_hidden_on_single_task_app_relaunch", (Boolean) this.sdk.m9165a(C1708a.aJP)).booleanValue();
    }

    /* renamed from: xZ */
    public long m7441xZ() {
        long longFromAdObject = getLongFromAdObject("ad_hidden_on_ad_dismiss_callback_delay_ms", -1L);
        return longFromAdObject >= 0 ? longFromAdObject : getLongFromFullResponse("ad_hidden_on_ad_dismiss_callback_delay_ms", ((Long) this.sdk.m9165a(C1708a.aJQ)).longValue());
    }

    /* renamed from: ya */
    public long m7442ya() {
        if (m7417xM() > 0) {
            return SystemClock.elapsedRealtime() - m7417xM();
        }
        return -1L;
    }

    /* renamed from: yb */
    public long m7443yb() {
        long longFromAdObject = getLongFromAdObject("fullscreen_display_delay_ms", -1L);
        return longFromAdObject >= 0 ? longFromAdObject : ((Long) this.sdk.m9165a(C1708a.aJy)).longValue();
    }

    /* renamed from: yc */
    public long m7444yc() {
        return getLongFromAdObject("ahdm", ((Long) this.sdk.m9165a(C1708a.aJA)).longValue());
    }

    /* renamed from: yd */
    public boolean m7445yd() {
        return m7473b("susaode", (Boolean) this.sdk.m9165a(C1708a.aJz)).booleanValue();
    }

    /* renamed from: ye */
    public String m7446ye() {
        return getStringFromFullResponse("mcode", "");
    }

    /* renamed from: yf */
    public boolean m7447yf() {
        return this.auA.get();
    }

    /* renamed from: yg */
    public void m7448yg() {
        this.auA.set(true);
    }

    /* renamed from: a */
    public void m7436a(C1706c c1706c) {
        this.auz.set(c1706c);
    }

    /* renamed from: yh */
    public C1706c m7449yh() {
        return this.auz.getAndSet(null);
    }

    /* renamed from: yi */
    public AtomicBoolean m7450yi() {
        return this.auB;
    }

    @Override // com.applovin.impl.sdk.p101ad.InterfaceC1696g
    public long getTimeToLiveMillis() {
        return m7435yj() - (SystemClock.elapsedRealtime() - m7417xM());
    }

    /* renamed from: yj */
    private long m7435yj() {
        long longFromAdObject = getLongFromAdObject("ad_expiration_ms", -1L);
        return longFromAdObject < 0 ? getLongFromFullResponse("ad_expiration_ms", ((Long) this.sdk.m9165a(C1708a.aJH)).longValue()) : longFromAdObject;
    }

    @Override // com.applovin.impl.sdk.p101ad.InterfaceC1696g
    public void setExpired() {
        this.isExpired = true;
    }
}
