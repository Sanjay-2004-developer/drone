package com.applovin.impl.sdk;

import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.C1752f;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.mbridge.msdk.p312c.C7354f;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: com.applovin.impl.sdk.f */
/* loaded from: classes.dex */
public class C1752f implements AppLovinCommunicatorSubscriber {
    private final Object azc = new Object();
    private final LinkedHashMap<String, Bundle> azd = new LinkedHashMap<String, Bundle>() { // from class: com.applovin.impl.sdk.f.1
        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<String, Bundle> entry) {
            return size() > 16;
        }
    };
    private final Set<a> aze = Collections.synchronizedSet(new HashSet());
    private final C1760n sdk;

    /* renamed from: com.applovin.impl.sdk.f$a */
    public interface a {
        void onCreativeIdGenerated(String str, String str2);
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return C7354f.f19060a;
    }

    public C1752f(C1760n c1760n) {
        this.sdk = c1760n;
        if (StringUtils.isValidString(getVersion())) {
            AppLovinCommunicator.getInstance(C1760n.getApplicationContext()).subscribe(this, "safedk_ad_info");
        }
    }

    /* renamed from: cu */
    public Bundle m8972cu(String str) {
        Bundle bundle;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.azc) {
            bundle = this.azd.get(str);
        }
        return bundle;
    }

    /* renamed from: cv */
    public void m8973cv(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.azc) {
            this.azd.remove(str);
        }
    }

    /* renamed from: a */
    public void m8970a(a aVar) {
        this.aze.add(aVar);
    }

    /* renamed from: b */
    public void m8971b(a aVar) {
        this.aze.remove(aVar);
    }

    public static String getVersion() {
        return m8969cw("getVersion");
    }

    public static String getSdkKey() {
        return m8969cw("getSdkKey");
    }

    /* renamed from: cw */
    private static String m8969cw(String str) {
        Class<?> cls;
        try {
            try {
                cls = Class.forName("com.applovin.quality.AppLovinQualityService");
            } catch (Throwable unused) {
                cls = Class.forName("com.safedk.android.SafeDK");
            }
            return (String) cls.getMethod(str, new Class[0]).invoke(null, new Object[0]);
        } catch (Throwable unused2) {
            return "";
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("safedk_ad_info".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle bundle = appLovinCommunicatorMessage.getMessageData().getBundle("public");
            if (bundle == null) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10035h("AppLovinSdk", "Received SafeDK ad info without public data");
                    return;
                }
                return;
            }
            Bundle bundle2 = appLovinCommunicatorMessage.getMessageData().getBundle("private");
            if (bundle2 == null) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10035h("AppLovinSdk", "Received SafeDK ad info without private data");
                    return;
                }
                return;
            }
            if (MaxAdFormat.formatFromString(bundle2.getString("ad_format")) == null) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10035h("AppLovinSdk", "Received SafeDK ad info without ad format");
                    return;
                }
                return;
            }
            final String string = bundle2.getString("id");
            if (TextUtils.isEmpty(string)) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10035h("AppLovinSdk", "Received SafeDK ad info without serve id");
                    return;
                }
                return;
            }
            synchronized (this.azc) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10033f("AppLovinSdk", "Storing current SafeDK ad info for serve id: " + string);
                }
                this.azd.put(string, bundle);
            }
            final String string2 = bundle.getString("ad_review_creative_id");
            if (!StringUtils.isValidString(string2) || this.aze.isEmpty()) {
                return;
            }
            Iterator it = new HashSet(this.aze).iterator();
            while (it.hasNext()) {
                final a aVar = (a) it.next();
                this.sdk.m9106BO().m8929a(new C1724ab(this.sdk, "creativeIdGenerated", new Runnable() { // from class: com.applovin.impl.sdk.f$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1752f.a.this.onCreativeIdGenerated(string, string2);
                    }
                }), C1742q.b.BACKGROUND);
            }
        }
    }
}
