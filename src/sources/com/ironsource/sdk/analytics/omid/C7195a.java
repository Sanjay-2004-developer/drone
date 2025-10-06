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
import com.ironsource.sdk.WPAD.C7189e;
import com.ironsource.sdk.WPAD.InterfaceC7190f;
import com.ironsource.sdk.data.C7248f;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.analytics.omid.a */
/* loaded from: classes3.dex */
public class C7195a {

    /* renamed from: d */
    public static final String f17332d = "Ironsrc";

    /* renamed from: e */
    public static final String f17333e = "7";

    /* renamed from: f */
    public static final String f17334f = Omid.getVersion();

    /* renamed from: g */
    public static final String f17335g = "omidVersion";

    /* renamed from: h */
    public static final String f17336h = "omidPartnerName";

    /* renamed from: i */
    public static final String f17337i = "omidPartnerVersion";

    /* renamed from: j */
    public static final String f17338j = "omidActiveAdSessions";

    /* renamed from: k */
    private static final String f17339k = "Invalid OMID impressionOwner";

    /* renamed from: l */
    private static final String f17340l = "Invalid OMID videoEventsOwner";

    /* renamed from: m */
    private static final String f17341m = "Missing OMID impressionOwner";

    /* renamed from: n */
    private static final String f17342n = "Missing OMID videoEventsOwner";

    /* renamed from: o */
    private static final String f17343o = "OMID has not been activated";

    /* renamed from: p */
    private static final String f17344p = "Missing OMID creativeType";

    /* renamed from: q */
    private static final String f17345q = "Missing adview id in OMID params";

    /* renamed from: r */
    private static final String f17346r = "No adview found with the provided adViewId";

    /* renamed from: s */
    private static final String f17347s = "OMID Session has already started";

    /* renamed from: t */
    private static final String f17348t = "OMID Session has not started";

    /* renamed from: a */
    private final Partner f17349a = Partner.createPartner(f17332d, f17333e);

    /* renamed from: c */
    private boolean f17351c = false;

    /* renamed from: b */
    private final HashMap<String, AdSession> f17350b = new HashMap<>();

    /* renamed from: com.ironsource.sdk.analytics.omid.a$a */
    static class a {

        /* renamed from: i */
        private static final String f17352i = "isolateVerificationScripts";

        /* renamed from: j */
        private static final String f17353j = "impressionOwner";

        /* renamed from: k */
        private static final String f17354k = "videoEventsOwner";

        /* renamed from: l */
        private static final String f17355l = "customReferenceData";

        /* renamed from: m */
        private static final String f17356m = "creativeType";

        /* renamed from: n */
        private static final String f17357n = "impressionType";

        /* renamed from: o */
        public static final String f17358o = "adViewId";

        /* renamed from: a */
        public boolean f17359a;

        /* renamed from: b */
        public Owner f17360b;

        /* renamed from: c */
        public Owner f17361c;

        /* renamed from: d */
        public String f17362d;

        /* renamed from: e */
        public ImpressionType f17363e;

        /* renamed from: f */
        public CreativeType f17364f;

        /* renamed from: g */
        public String f17365g;

        /* renamed from: h */
        public Owner f17366h;

        /* renamed from: a */
        public static a m23045a(JSONObject jSONObject) throws IllegalArgumentException {
            a aVar = new a();
            aVar.f17359a = jSONObject.optBoolean(f17352i, false);
            String optString = jSONObject.optString(f17353j, "");
            if (TextUtils.isEmpty(optString)) {
                throw new IllegalArgumentException(C7195a.f17341m);
            }
            try {
                aVar.f17360b = Owner.valueOf(optString.toUpperCase());
                String optString2 = jSONObject.optString(f17354k, "");
                if (TextUtils.isEmpty(optString)) {
                    throw new IllegalArgumentException(C7195a.f17342n);
                }
                try {
                    aVar.f17361c = Owner.valueOf(optString2.toUpperCase());
                    aVar.f17362d = jSONObject.optString(f17355l, "");
                    aVar.f17364f = m23046b(jSONObject);
                    aVar.f17363e = m23047c(jSONObject);
                    aVar.f17365g = m23049e(jSONObject);
                    aVar.f17366h = m23048d(jSONObject);
                    return aVar;
                } catch (IllegalArgumentException unused) {
                    throw new IllegalArgumentException("Invalid OMID videoEventsOwner " + optString2);
                }
            } catch (IllegalArgumentException unused2) {
                throw new IllegalArgumentException("Invalid OMID impressionOwner " + optString);
            }
        }

        /* renamed from: b */
        private static CreativeType m23046b(JSONObject jSONObject) throws IllegalArgumentException {
            String optString = jSONObject.optString(f17356m, "");
            if (TextUtils.isEmpty(optString)) {
                throw new IllegalArgumentException(C7195a.f17344p + optString);
            }
            for (CreativeType creativeType : CreativeType.values()) {
                if (optString.equalsIgnoreCase(creativeType.toString())) {
                    return creativeType;
                }
            }
            throw new IllegalArgumentException(C7195a.f17344p + optString);
        }

        /* renamed from: c */
        private static ImpressionType m23047c(JSONObject jSONObject) throws IllegalArgumentException {
            String optString = jSONObject.optString(f17357n, "");
            if (TextUtils.isEmpty(optString)) {
                throw new IllegalArgumentException(C7195a.f17344p + optString);
            }
            for (ImpressionType impressionType : ImpressionType.values()) {
                if (optString.equalsIgnoreCase(impressionType.toString())) {
                    return impressionType;
                }
            }
            throw new IllegalArgumentException(C7195a.f17344p + optString);
        }

        /* renamed from: d */
        private static Owner m23048d(JSONObject jSONObject) throws IllegalArgumentException {
            String optString = jSONObject.optString(f17354k, "");
            Owner owner = Owner.NONE;
            try {
                return Owner.valueOf(optString.toUpperCase());
            } catch (IllegalArgumentException unused) {
                return owner;
            }
        }

        /* renamed from: e */
        private static String m23049e(JSONObject jSONObject) throws IllegalArgumentException {
            String optString = jSONObject.optString("adViewId", "");
            if (!TextUtils.isEmpty(optString)) {
                return optString;
            }
            throw new IllegalArgumentException(C7195a.f17345q + optString);
        }
    }

    /* renamed from: a */
    private AdSession m23037a(a aVar, InterfaceC7190f interfaceC7190f) throws IllegalArgumentException {
        AdSession createAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(aVar.f17364f, aVar.f17363e, aVar.f17360b, aVar.f17361c, aVar.f17359a), AdSessionContext.createHtmlAdSessionContext(this.f17349a, interfaceC7190f.getPresentingView(), null, aVar.f17362d));
        createAdSession.registerAdView(interfaceC7190f.getPresentingView());
        return createAdSession;
    }

    /* renamed from: a */
    private void m23038a(JSONObject jSONObject) throws IllegalStateException {
        if (!this.f17351c) {
            throw new IllegalStateException(f17343o);
        }
        if (jSONObject == null) {
            throw new IllegalStateException(f17348t);
        }
    }

    /* renamed from: a */
    public C7248f m23039a() {
        C7248f c7248f = new C7248f();
        c7248f.m23538b("omidVersion", SDKUtils.encodeString(f17334f));
        c7248f.m23538b("omidPartnerName", SDKUtils.encodeString(f17332d));
        c7248f.m23538b("omidPartnerVersion", SDKUtils.encodeString(f17333e));
        c7248f.m23538b(f17338j, SDKUtils.encodeString(Arrays.toString(this.f17350b.keySet().toArray())));
        return c7248f;
    }

    /* renamed from: a */
    public void m23040a(Context context) throws IllegalArgumentException {
        if (this.f17351c) {
            return;
        }
        Omid.activate(context);
        this.f17351c = true;
    }

    /* renamed from: a */
    public void m23041a(a aVar) throws IllegalStateException, IllegalArgumentException {
        if (!this.f17351c) {
            throw new IllegalStateException(f17343o);
        }
        if (TextUtils.isEmpty(aVar.f17365g)) {
            throw new IllegalStateException(f17345q);
        }
        String str = aVar.f17365g;
        if (this.f17350b.containsKey(str)) {
            throw new IllegalStateException(f17347s);
        }
        InterfaceC7190f mo22933a = C7189e.m22964a().mo22933a(str);
        if (mo22933a == null) {
            throw new IllegalStateException(f17346r);
        }
        AdSession m23037a = m23037a(aVar, mo22933a);
        m23037a.start();
        this.f17350b.put(str, m23037a);
    }

    /* renamed from: b */
    public void m23042b(JSONObject jSONObject) throws IllegalStateException {
        m23038a(jSONObject);
        String optString = jSONObject.optString("adViewId");
        AdSession adSession = this.f17350b.get(optString);
        if (adSession == null) {
            throw new IllegalStateException(f17348t);
        }
        adSession.finish();
        this.f17350b.remove(optString);
    }

    /* renamed from: c */
    public void m23043c(JSONObject jSONObject) throws IllegalArgumentException, IllegalStateException {
        m23038a(jSONObject);
        AdSession adSession = this.f17350b.get(jSONObject.optString("adViewId"));
        if (adSession == null) {
            throw new IllegalStateException(f17348t);
        }
        AdEvents createAdEvents = AdEvents.createAdEvents(adSession);
        if (jSONObject.optBoolean("signalLoaded")) {
            createAdEvents.loaded();
        }
        createAdEvents.impressionOccurred();
    }

    /* renamed from: d */
    public void m23044d(JSONObject jSONObject) throws IllegalStateException, IllegalArgumentException {
        m23041a(a.m23045a(jSONObject));
    }
}
