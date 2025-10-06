package com.ironsource.sdk.analytics.omid;

import android.content.Context;
import android.text.TextUtils;
import com.iab.omid.library.ironsrc.Omid;
import com.iab.omid.library.ironsrc.adsession.AdEvents;
import com.iab.omid.library.ironsrc.adsession.AdSession;
import com.iab.omid.library.ironsrc.adsession.AdSessionConfiguration;
import com.iab.omid.library.ironsrc.adsession.AdSessionContext;
import com.iab.omid.library.ironsrc.adsession.CreativeType;
import com.iab.omid.library.ironsrc.adsession.ImpressionType;
import com.iab.omid.library.ironsrc.adsession.Owner;
import com.iab.omid.library.ironsrc.adsession.Partner;
import com.ironsource.sdk.WPAD.e;
import com.ironsource.sdk.WPAD.f;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: d, reason: collision with root package name */
    public static final String f11003d = "Ironsrc";

    /* renamed from: e, reason: collision with root package name */
    public static final String f11004e = "7";

    /* renamed from: f, reason: collision with root package name */
    public static final String f11005f = Omid.getVersion();

    /* renamed from: g, reason: collision with root package name */
    public static final String f11006g = "omidVersion";

    /* renamed from: h, reason: collision with root package name */
    public static final String f11007h = "omidPartnerName";

    /* renamed from: i, reason: collision with root package name */
    public static final String f11008i = "omidPartnerVersion";

    /* renamed from: j, reason: collision with root package name */
    public static final String f11009j = "omidActiveAdSessions";

    /* renamed from: k, reason: collision with root package name */
    private static final String f11010k = "Invalid OMID impressionOwner";

    /* renamed from: l, reason: collision with root package name */
    private static final String f11011l = "Invalid OMID videoEventsOwner";

    /* renamed from: m, reason: collision with root package name */
    private static final String f11012m = "Missing OMID impressionOwner";

    /* renamed from: n, reason: collision with root package name */
    private static final String f11013n = "Missing OMID videoEventsOwner";

    /* renamed from: o, reason: collision with root package name */
    private static final String f11014o = "OMID has not been activated";

    /* renamed from: p, reason: collision with root package name */
    private static final String f11015p = "Missing OMID creativeType";

    /* renamed from: q, reason: collision with root package name */
    private static final String f11016q = "Missing adview id in OMID params";

    /* renamed from: r, reason: collision with root package name */
    private static final String f11017r = "No adview found with the provided adViewId";

    /* renamed from: s, reason: collision with root package name */
    private static final String f11018s = "OMID Session has already started";
    private static final String t = "OMID Session has not started";

    /* renamed from: a, reason: collision with root package name */
    private final Partner f11019a = Partner.createPartner(f11003d, f11004e);

    /* renamed from: c, reason: collision with root package name */
    private boolean f11021c = false;

    /* renamed from: b, reason: collision with root package name */
    private final HashMap<String, AdSession> f11020b = new HashMap<>();

    /* renamed from: com.ironsource.sdk.analytics.omid.a$a, reason: collision with other inner class name */
    static class C0239a {

        /* renamed from: i, reason: collision with root package name */
        private static final String f11022i = "isolateVerificationScripts";

        /* renamed from: j, reason: collision with root package name */
        private static final String f11023j = "impressionOwner";

        /* renamed from: k, reason: collision with root package name */
        private static final String f11024k = "videoEventsOwner";

        /* renamed from: l, reason: collision with root package name */
        private static final String f11025l = "customReferenceData";

        /* renamed from: m, reason: collision with root package name */
        private static final String f11026m = "creativeType";

        /* renamed from: n, reason: collision with root package name */
        private static final String f11027n = "impressionType";

        /* renamed from: o, reason: collision with root package name */
        public static final String f11028o = "adViewId";

        /* renamed from: a, reason: collision with root package name */
        public boolean f11029a;

        /* renamed from: b, reason: collision with root package name */
        public Owner f11030b;

        /* renamed from: c, reason: collision with root package name */
        public Owner f11031c;

        /* renamed from: d, reason: collision with root package name */
        public String f11032d;

        /* renamed from: e, reason: collision with root package name */
        public ImpressionType f11033e;

        /* renamed from: f, reason: collision with root package name */
        public CreativeType f11034f;

        /* renamed from: g, reason: collision with root package name */
        public String f11035g;

        /* renamed from: h, reason: collision with root package name */
        public Owner f11036h;

        public static C0239a a(JSONObject jSONObject) throws IllegalArgumentException {
            C0239a c0239a = new C0239a();
            c0239a.f11029a = jSONObject.optBoolean(f11022i, false);
            String optString = jSONObject.optString(f11023j, "");
            if (TextUtils.isEmpty(optString)) {
                throw new IllegalArgumentException(a.f11012m);
            }
            try {
                c0239a.f11030b = Owner.valueOf(optString.toUpperCase());
                String optString2 = jSONObject.optString(f11024k, "");
                if (TextUtils.isEmpty(optString)) {
                    throw new IllegalArgumentException(a.f11013n);
                }
                try {
                    c0239a.f11031c = Owner.valueOf(optString2.toUpperCase());
                    c0239a.f11032d = jSONObject.optString(f11025l, "");
                    c0239a.f11034f = b(jSONObject);
                    c0239a.f11033e = c(jSONObject);
                    c0239a.f11035g = e(jSONObject);
                    c0239a.f11036h = d(jSONObject);
                    return c0239a;
                } catch (IllegalArgumentException unused) {
                    throw new IllegalArgumentException("Invalid OMID videoEventsOwner " + optString2);
                }
            } catch (IllegalArgumentException unused2) {
                throw new IllegalArgumentException("Invalid OMID impressionOwner " + optString);
            }
        }

        private static CreativeType b(JSONObject jSONObject) throws IllegalArgumentException {
            String optString = jSONObject.optString(f11026m, "");
            if (TextUtils.isEmpty(optString)) {
                throw new IllegalArgumentException(a.f11015p + optString);
            }
            for (CreativeType creativeType : CreativeType.values()) {
                if (optString.equalsIgnoreCase(creativeType.toString())) {
                    return creativeType;
                }
            }
            throw new IllegalArgumentException(a.f11015p + optString);
        }

        private static ImpressionType c(JSONObject jSONObject) throws IllegalArgumentException {
            String optString = jSONObject.optString(f11027n, "");
            if (TextUtils.isEmpty(optString)) {
                throw new IllegalArgumentException(a.f11015p + optString);
            }
            for (ImpressionType impressionType : ImpressionType.values()) {
                if (optString.equalsIgnoreCase(impressionType.toString())) {
                    return impressionType;
                }
            }
            throw new IllegalArgumentException(a.f11015p + optString);
        }

        private static Owner d(JSONObject jSONObject) throws IllegalArgumentException {
            String optString = jSONObject.optString(f11024k, "");
            Owner owner = Owner.NONE;
            try {
                return Owner.valueOf(optString.toUpperCase());
            } catch (IllegalArgumentException unused) {
                return owner;
            }
        }

        private static String e(JSONObject jSONObject) throws IllegalArgumentException {
            String optString = jSONObject.optString("adViewId", "");
            if (!TextUtils.isEmpty(optString)) {
                return optString;
            }
            throw new IllegalArgumentException(a.f11016q + optString);
        }
    }

    private AdSession a(C0239a c0239a, f fVar) throws IllegalArgumentException {
        AdSession createAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(c0239a.f11034f, c0239a.f11033e, c0239a.f11030b, c0239a.f11031c, c0239a.f11029a), AdSessionContext.createHtmlAdSessionContext(this.f11019a, fVar.getPresentingView(), null, c0239a.f11032d));
        createAdSession.registerAdView(fVar.getPresentingView());
        return createAdSession;
    }

    private void a(JSONObject jSONObject) throws IllegalStateException {
        if (!this.f11021c) {
            throw new IllegalStateException(f11014o);
        }
        if (jSONObject == null) {
            throw new IllegalStateException(t);
        }
    }

    public com.ironsource.sdk.data.f a() {
        com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f();
        fVar.b("omidVersion", SDKUtils.encodeString(f11005f));
        fVar.b("omidPartnerName", SDKUtils.encodeString(f11003d));
        fVar.b("omidPartnerVersion", SDKUtils.encodeString(f11004e));
        fVar.b(f11009j, SDKUtils.encodeString(Arrays.toString(this.f11020b.keySet().toArray())));
        return fVar;
    }

    public void a(Context context) throws IllegalArgumentException {
        if (this.f11021c) {
            return;
        }
        Omid.activate(context);
        this.f11021c = true;
    }

    public void a(C0239a c0239a) throws IllegalStateException, IllegalArgumentException {
        if (!this.f11021c) {
            throw new IllegalStateException(f11014o);
        }
        if (TextUtils.isEmpty(c0239a.f11035g)) {
            throw new IllegalStateException(f11016q);
        }
        String str = c0239a.f11035g;
        if (this.f11020b.containsKey(str)) {
            throw new IllegalStateException(f11018s);
        }
        f a2 = e.a().a(str);
        if (a2 == null) {
            throw new IllegalStateException(f11017r);
        }
        AdSession a3 = a(c0239a, a2);
        a3.start();
        this.f11020b.put(str, a3);
    }

    public void b(JSONObject jSONObject) throws IllegalStateException {
        a(jSONObject);
        String optString = jSONObject.optString("adViewId");
        AdSession adSession = this.f11020b.get(optString);
        if (adSession == null) {
            throw new IllegalStateException(t);
        }
        adSession.finish();
        this.f11020b.remove(optString);
    }

    public void c(JSONObject jSONObject) throws IllegalArgumentException, IllegalStateException {
        a(jSONObject);
        AdSession adSession = this.f11020b.get(jSONObject.optString("adViewId"));
        if (adSession == null) {
            throw new IllegalStateException(t);
        }
        AdEvents createAdEvents = AdEvents.createAdEvents(adSession);
        if (jSONObject.optBoolean("signalLoaded")) {
            createAdEvents.loaded();
        }
        createAdEvents.impressionOccurred();
    }

    public void d(JSONObject jSONObject) throws IllegalStateException, IllegalArgumentException {
        a(C0239a.a(jSONObject));
    }
}
