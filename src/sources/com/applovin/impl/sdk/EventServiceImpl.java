package com.applovin.impl.sdk;

import android.content.Intent;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.network.C1782h;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1807p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinEventParameters;
import com.applovin.sdk.AppLovinEventService;
import com.applovin.sdk.AppLovinEventTypes;
import com.ironsource.sdk.constants.C7198a;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class EventServiceImpl implements AppLovinEventService {
    public static final List<String> ALLOW_PRE_INIT_EVENT_TYPES = Arrays.asList("landing", C7198a.h.f17594f0, "resumed", "cf_start", "tos_ok", "gdpr_ok");
    private final Map<String, Object> aES;
    private final AtomicBoolean aET = new AtomicBoolean();
    private final C1760n sdk;

    public String toString() {
        return "EventService{}";
    }

    public EventServiceImpl(C1760n c1760n) {
        this.sdk = c1760n;
        if (((Boolean) c1760n.m9165a(C1709b.aLE)).booleanValue()) {
            this.aES = JsonUtils.toStringObjectMap((String) c1760n.m9176b((C1711d<C1711d<String>>) C1711d.aRG, (C1711d<String>) JsonUtils.EMPTY_JSON));
        } else {
            this.aES = new HashMap();
            c1760n.m9169a((C1711d<C1711d<String>>) C1711d.aRG, (C1711d<String>) JsonUtils.EMPTY_JSON);
        }
    }

    public void maybeTrackAppOpenEvent() {
        if (this.aET.compareAndSet(false, true)) {
            this.sdk.m9098BF().trackEvent("landing");
        }
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void setSuperProperty(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            C1820x.m10024H("AppLovinEventService", "Super property key cannot be null or empty");
            return;
        }
        if (obj == null) {
            this.aES.remove(str);
            m8407EY();
            return;
        }
        List<String> m9178b = this.sdk.m9178b(C1709b.aLD);
        if (!AbstractC1812u.m9928a(obj, m9178b, this.sdk)) {
            C1820x.m10024H("AppLovinEventService", "Failed to set super property '" + obj + "' for key '" + str + "' - valid super property types include: " + m9178b);
            return;
        }
        this.aES.put(str, AbstractC1812u.m9902a(obj, this.sdk));
        m8407EY();
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public Map<String, Object> getSuperProperties() {
        return CollectionUtils.map(this.aES);
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackInAppPurchase(Intent intent, Map<String, String> map) {
        Map<String, String> map2 = CollectionUtils.map(map);
        try {
            map2.put(AppLovinEventParameters.IN_APP_PURCHASE_DATA, intent.getStringExtra("INAPP_PURCHASE_DATA"));
            map2.put(AppLovinEventParameters.IN_APP_DATA_SIGNATURE, intent.getStringExtra("INAPP_DATA_SIGNATURE"));
        } catch (Throwable th) {
            C1820x.m10027e("AppLovinEventService", "Unable to track in app purchase - invalid purchase intent", th);
            this.sdk.m9156Cs().m9562d("AppLovinEventService", "trackIAP", th);
        }
        trackEvent(AppLovinEventTypes.USER_COMPLETED_IN_APP_PURCHASE, map2);
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackCheckout(String str, Map<String, String> map) {
        Map<String, String> map2 = CollectionUtils.map(map);
        map2.put(AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER, str);
        trackEvent(AppLovinEventTypes.USER_COMPLETED_CHECKOUT, map2);
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackEvent(String str) {
        trackEvent(str, new HashMap());
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackEvent(String str, Map<String, String> map) {
        trackEvent(str, map, null);
    }

    public void trackEvent(String str, Map<String, String> map, final Map<String, String> map2) {
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("AppLovinEventService", "Tracking event: \"" + str + "\" with parameters: " + map);
        }
        final C1788s c1788s = new C1788s(str, map, this.aES);
        final boolean contains = ALLOW_PRE_INIT_EVENT_TYPES.contains(str);
        try {
            this.sdk.m9106BO().m8929a(new C1724ab(this.sdk, contains, "submitTrackEventPostback", new Runnable() { // from class: com.applovin.impl.sdk.EventServiceImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    EventServiceImpl.this.m8410a(c1788s, map2, contains);
                }
            }), C1742q.b.BACKGROUND);
        } catch (Throwable th) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10032c("AppLovinEventService", "Unable to track event: " + c1788s, th);
            }
            this.sdk.m9156Cs().m9562d("AppLovinEventService", "trackEvent", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m8410a(C1788s c1788s, Map map, boolean z) {
        Map<String, String> m8409a = m8409a(c1788s, false);
        Map<String, Object> m9565EU = c1788s.m9565EU();
        if (((Boolean) this.sdk.m9165a(C1709b.aQd)).booleanValue() || ((Boolean) this.sdk.m9165a(C1709b.aPY)).booleanValue()) {
            m9565EU.putAll(m8409a);
            m8409a = null;
        }
        this.sdk.m9158Cu().m9333a(C1782h.m9338ID().m9375dd(m8405EW()).m9376de(m8406EX()).m9377n(m8409a).m9379p(m9565EU).m9378o(m8408a(c1788s, (Map<String, String>) map)).m9369aW(((Boolean) this.sdk.m9165a(C1709b.aQn)).booleanValue()).m9368aV(((Boolean) this.sdk.m9165a(C1709b.aPL)).booleanValue()).m9370aX(z).m9372b(C1807p.a.m9843gW(((Integer) this.sdk.m9165a(C1709b.aPV)).intValue())).m9367IF());
    }

    public void trackEventSynchronously(String str) {
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("AppLovinEventService", "Tracking event: \"" + str + "\" synchronously");
        }
        C1788s c1788s = new C1788s(str, new HashMap(), this.aES);
        Map<String, String> m8409a = m8409a(c1788s, true);
        Map<String, Object> m9565EU = c1788s.m9565EU();
        if (((Boolean) this.sdk.m9165a(C1709b.aQd)).booleanValue() || ((Boolean) this.sdk.m9165a(C1709b.aPY)).booleanValue()) {
            m9565EU.putAll(m8409a);
            m8409a = null;
        }
        this.sdk.m9158Cu().m9333a(C1782h.m9338ID().m9375dd(m8405EW()).m9376de(m8406EX()).m9377n(m8409a).m9379p(m9565EU).m9378o(m8408a(c1788s, (Map<String, String>) null)).m9369aW(((Boolean) this.sdk.m9165a(C1709b.aQn)).booleanValue()).m9368aV(((Boolean) this.sdk.m9165a(C1709b.aPL)).booleanValue()).m9367IF());
    }

    /* renamed from: EW */
    private String m8405EW() {
        return ((String) this.sdk.m9165a(C1709b.aLy)) + "4.0/pix";
    }

    /* renamed from: EX */
    private String m8406EX() {
        return ((String) this.sdk.m9165a(C1709b.aLz)) + "4.0/pix";
    }

    /* renamed from: a */
    private Map<String, String> m8409a(C1788s c1788s, boolean z) {
        Map<String, Object> m9449a;
        boolean contains = this.sdk.m9178b(C1709b.aLC).contains(c1788s.getName());
        if (this.sdk.m9112BV() != null) {
            m9449a = this.sdk.m9112BV().m9463a(null, z, false);
        } else {
            m9449a = this.sdk.m9110BS().m9449a(null, z, false);
        }
        m9449a.put(NotificationCompat.CATEGORY_EVENT, contains ? c1788s.getName() : "postinstall");
        m9449a.put("event_id", c1788s.m9567mQ());
        m9449a.put("ts", Long.toString(c1788s.m9566EV()));
        if (!contains) {
            m9449a.put("sub_event", c1788s.getName());
        }
        return AbstractC1812u.m9971s(m9449a);
    }

    /* renamed from: a */
    private Map<String, String> m8408a(C1788s c1788s, Map<String, String> map) {
        Map<String, String> map2 = CollectionUtils.map(map);
        boolean contains = this.sdk.m9178b(C1709b.aLC).contains(c1788s.getName());
        map2.put("AppLovin-Event", contains ? c1788s.getName() : "postinstall");
        if (!contains) {
            map2.put("AppLovin-Sub-Event", c1788s.getName());
        }
        return map2;
    }

    /* renamed from: EY */
    private void m8407EY() {
        if (((Boolean) this.sdk.m9165a(C1709b.aLE)).booleanValue()) {
            this.sdk.m9169a((C1711d<C1711d<String>>) C1711d.aRG, (C1711d<String>) CollectionUtils.toJsonString(this.aES, JsonUtils.EMPTY_JSON));
        }
    }
}
