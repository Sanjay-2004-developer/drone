package com.adcolony.sdk;

import androidx.core.app.NotificationCompat;
import com.adcolony.sdk.C0666e0;
import com.applovin.sdk.AppLovinEventParameters;
import com.applovin.sdk.AppLovinEventTypes;
import com.ironsource.sdk.constants.C7198a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;

/* loaded from: classes.dex */
public class AdColonyEventTracker {
    public static final String CUSTOM_EVENT_1 = "ADCT_CUSTOM_EVENT_1";
    public static final String CUSTOM_EVENT_2 = "ADCT_CUSTOM_EVENT_2";
    public static final String CUSTOM_EVENT_3 = "ADCT_CUSTOM_EVENT_3";
    public static final String CUSTOM_EVENT_4 = "ADCT_CUSTOM_EVENT_4";
    public static final String CUSTOM_EVENT_5 = "ADCT_CUSTOM_EVENT_5";
    public static final String LOGIN_DEFAULT = "ADCT_DEFAULT_LOGIN";
    public static final String LOGIN_FACEBOOK = "ADCT_FACEBOOK_LOGIN";
    public static final String LOGIN_GOOGLE = "ADCT_GOOGLE_LOGIN";
    public static final String LOGIN_LINKEDIN = "ADCT_LINKEDIN_LOGIN";
    public static final String LOGIN_OPENID = "ADCT_OPENID_LOGIN";
    public static final String LOGIN_TWITTER = "ADCT_TWITTER_LOGIN";
    public static final String REGISTRATION_CUSTOM = "ADCT_CUSTOM_REGISTRATION";
    public static final String REGISTRATION_DEFAULT = "ADCT_DEFAULT_REGISTRATION";
    public static final String REGISTRATION_FACEBOOK = "ADCT_FACEBOOK_REGISTRATION";
    public static final String REGISTRATION_GOOGLE = "ADCT_GOOGLE_REGISTRATION";
    public static final String REGISTRATION_LINKEDIN = "ADCT_LINKEDIN_REGISTRATION";
    public static final String REGISTRATION_OPENID = "ADCT_OPENID_REGISTRATION";
    public static final String REGISTRATION_TWITTER = "ADCT_TWITTER_REGISTRATION";
    public static final String SOCIAL_SHARING_CUSTOM = "ADCT_CUSTOM_SHARING";
    public static final String SOCIAL_SHARING_FACEBOOK = "ADCT_FACEBOOK_SHARING";
    public static final String SOCIAL_SHARING_FLICKR = "ADCT_FLICKR_SHARING";
    public static final String SOCIAL_SHARING_FOURSQUARE = "ADCT_FOURSQUARE_SHARING";
    public static final String SOCIAL_SHARING_GOOGLE = "ADCT_GOOGLE_SHARING";
    public static final String SOCIAL_SHARING_INSTAGRAM = "ADCT_INSTAGRAM_SHARING";
    public static final String SOCIAL_SHARING_LINKEDIN = "ADCT_LINKEDIN_SHARING";
    public static final String SOCIAL_SHARING_PINTEREST = "ADCT_PINTEREST_SHARING";
    public static final String SOCIAL_SHARING_SNAPCHAT = "ADCT_SNAPCHAT_SHARING";
    public static final String SOCIAL_SHARING_TUMBLR = "ADCT_TUMBLR_SHARING";
    public static final String SOCIAL_SHARING_TWITTER = "ADCT_TWITTER_SHARING";
    public static final String SOCIAL_SHARING_VIMEO = "ADCT_VIMEO_SHARING";
    public static final String SOCIAL_SHARING_VINE = "ADCT_VINE_SHARING";
    public static final String SOCIAL_SHARING_YOUTUBE = "ADCT_YOUTUBE_SHARING";

    /* renamed from: a */
    private static final List<C0670f1> f153a = Collections.synchronizedList(new ArrayList());

    /* renamed from: a */
    static void m95a(C0670f1 c0670f1) {
        List<C0670f1> list = f153a;
        synchronized (list) {
            if (200 > list.size()) {
                list.add(c0670f1);
            }
        }
    }

    /* renamed from: b */
    static void m98b() {
        C0680k m159b = C0653a.m159b();
        if (m159b.m671v().equals("") || !m159b.m629I()) {
            return;
        }
        List<C0670f1> list = f153a;
        synchronized (list) {
            Iterator<C0670f1> it = list.iterator();
            while (it.hasNext()) {
                m99b(it.next());
            }
            f153a.clear();
        }
    }

    /* renamed from: c */
    private static void m100c(C0670f1 c0670f1) {
        C0670f1 m335f = C0660c0.m335f(c0670f1, "payload");
        if (C0682l.f620H) {
            C0660c0.m320a(m335f, "api_key", "bb2cf0647ba654d7228dd3f9405bbc6a");
        } else {
            C0660c0.m320a(m335f, "api_key", C0653a.m159b().m671v());
        }
        try {
            c0670f1.m495r("payload");
            c0670f1.m462a("payload", m335f);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: d */
    private static void m101d(C0670f1 c0670f1) {
        C0660c0.m320a(c0670f1, "timezone", TimeZone.getDefault().getID());
        C0660c0.m320a(c0670f1, "action_time", String.valueOf(Math.round(System.currentTimeMillis() / 1000)));
    }

    public static void logAchievementUnlocked(String str) {
        if (m97a(str, "logAchievementUnlocked")) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("description", str);
        logEvent("achievement_unlocked", hashMap);
    }

    public static void logActivated() {
        logEvent("activated");
    }

    public static void logAdImpression() {
        logEvent("ad_impression");
    }

    public static void logAddToCart(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("item_id", str);
        logEvent("add_to_cart", hashMap);
    }

    public static void logAddToWishlist(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("item_id", str);
        logEvent("add_to_wishlist", hashMap);
    }

    public static void logAppOpen() {
        logEvent("app_open");
    }

    public static void logAppRated() {
        logEvent("app_rated");
    }

    public static void logCheckoutInitiated() {
        logEvent("checkout_initiated");
    }

    public static void logContentView(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put(AppLovinEventParameters.CONTENT_IDENTIFIER, str);
        hashMap.put("content_type", str2);
        logEvent("content_view", hashMap);
    }

    public static void logCreditsSpent(String str, Integer num, Double d2, String str2) {
        if (str2 != null && str2.length() != 3) {
            new C0666e0.a().m427a("Event logCreditsSpentWithName currency code is specified, but a three-letter ISO 4217 code, (e.g.: 'USD'). Event will not be sent.").m428a(C0666e0.f463h);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("name", str);
        hashMap.put("quantity", String.valueOf(num));
        hashMap.put("value", String.valueOf(d2));
        hashMap.put("currency_code", str2);
        logEvent("credits_spent", hashMap);
    }

    public static void logCustomEvent(String str, String str2) {
        if (m97a(str2, "logCustomEvent")) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(NotificationCompat.CATEGORY_EVENT, str);
        hashMap.put("description", str2);
        logEvent("custom_event", hashMap);
    }

    public static void logEvent(String str) {
        logEvent(str, null);
    }

    public static void logInvite() {
        logEvent(AppLovinEventTypes.USER_SENT_INVITATION);
    }

    public static void logLevelAchieved(Integer num) {
        HashMap hashMap = new HashMap();
        hashMap.put("level_achieved", String.valueOf(num));
        logEvent("level_achieved", hashMap);
    }

    public static void logLogin(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("method", str);
        logEvent(AppLovinEventTypes.USER_LOGGED_IN, hashMap);
    }

    public static void logPaymentInfoAdded() {
        logEvent("payment_info_added");
    }

    public static void logRegistrationCompleted(String str, String str2) {
        if (m97a(str2, "logRegistrationCompleted")) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("method", str);
        hashMap.put("description", str2);
        logEvent("registration_completed", hashMap);
    }

    public static void logReservation() {
        logEvent(AppLovinEventTypes.USER_CREATED_RESERVATION);
    }

    public static void logSearch(String str) {
        if (str != null && str.length() > 512) {
            new C0666e0.a().m427a("logSearch searchString cannot exceed 512 characters. Event will ").m427a("not be sent.").m428a(C0666e0.f463h);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("search_string", str);
        logEvent(AppLovinEventTypes.USER_EXECUTED_SEARCH, hashMap);
    }

    public static void logSocialSharingEvent(String str, String str2) {
        if (m97a(str2, "logSocialSharingEvent")) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("network", str);
        hashMap.put("description", str2);
        logEvent("social_sharing_event", hashMap);
    }

    public static void logTransaction(String str, Integer num, Double d2, String str2, String str3, String str4, String str5) {
        if (m97a(str5, "logTransaction")) {
            return;
        }
        if (str2 != null && str2.length() != 3) {
            new C0666e0.a().m427a("Event logCreditsSpentWithName currency code is specified, but a three-letter ISO 4217 code, (e.g.: 'USD'). Event will not be sent.").m428a(C0666e0.f463h);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("item_id", str);
        hashMap.put("quantity", String.valueOf(num));
        hashMap.put("price", String.valueOf(d2));
        hashMap.put("currency_code", str2);
        hashMap.put("receipt", str3);
        hashMap.put(C7198a.h.f17578U, str4);
        hashMap.put("description", str5);
        logEvent("transaction", hashMap);
    }

    public static void logTutorialCompleted() {
        logEvent("tutorial_completed");
    }

    public static void logEvent(String str, HashMap<String, String> hashMap) {
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, "event_name", str);
        C0670f1 m323b2 = C0660c0.m323b();
        if (hashMap != null) {
            for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                if (entry.getValue() != null && !entry.getValue().equals("null")) {
                    C0660c0.m320a(m323b2, entry.getKey(), entry.getValue());
                }
            }
        }
        m101d(m323b2);
        C0660c0.m319a(m323b, "payload", m323b2);
        m99b(m323b);
    }

    /* renamed from: a */
    static boolean m96a() {
        boolean z;
        List<C0670f1> list = f153a;
        synchronized (list) {
            z = list.size() != 0;
        }
        return z;
    }

    /* renamed from: b */
    private static void m99b(C0670f1 c0670f1) {
        C0680k m159b = C0653a.m159b();
        if (!m159b.m671v().equals("") && m159b.m629I()) {
            m100c(c0670f1);
            new C0675h0("AdColony.log_event", 1, c0670f1).m541c();
        } else {
            m95a(c0670f1);
        }
    }

    /* renamed from: a */
    private static boolean m97a(String str, String str2) {
        if (str == null || str.length() <= 512) {
            return false;
        }
        new C0666e0.a().m427a("Description of event ").m427a(str2).m427a(" must be less").m427a(" than 512 characters").m428a(C0666e0.f463h);
        return true;
    }
}
