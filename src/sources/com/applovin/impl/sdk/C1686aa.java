package com.applovin.impl.sdk;

import android.adservices.AdServicesState;
import android.adservices.measurement.MeasurementManager;
import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import android.content.Context;
import android.net.Uri;
import android.os.OutcomeReceiver;
import android.text.TextUtils;
import android.view.InputEvent;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.aa */
/* loaded from: classes.dex */
public class C1686aa {
    private final TopicsManager aFA;
    private final Executor aFw;
    private final MeasurementManager aFx;
    private final AtomicReference<JSONArray> aFy = new AtomicReference<>(new JSONArray());
    private final a aFz = new a();
    private final C1760n sdk;

    protected C1686aa(C1760n c1760n) {
        this.sdk = c1760n;
        this.aFw = c1760n.m9106BO().m8925KK();
        Context applicationContext = C1760n.getApplicationContext();
        this.aFx = (MeasurementManager) applicationContext.getSystemService(MeasurementManager.class);
        this.aFA = (TopicsManager) applicationContext.getSystemService(TopicsManager.class);
        if (((Boolean) c1760n.m9165a(C1709b.aQY)).booleanValue()) {
            m8485g(((Boolean) c1760n.m9165a(C1709b.aRb)).booleanValue(), 0L);
        }
    }

    /* renamed from: I */
    public void m8487I(List<String> list) {
        if (list == null || list.isEmpty() || this.aFx == null || !m8475M(C1760n.f5623hr)) {
            return;
        }
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("PrivacySandboxService", "Registering impression...");
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.aFx.registerSource(Uri.parse(it.next()), null, this.aFw, new OutcomeReceiver<Object, Exception>() { // from class: com.applovin.impl.sdk.aa.1
                @Override // android.os.OutcomeReceiver
                public void onResult(Object obj) {
                    C1686aa.this.sdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        C1686aa.this.sdk.m9105BN().m10033f("PrivacySandboxService", "Successfully registered impression");
                    }
                }

                @Override // android.os.OutcomeReceiver
                /* renamed from: m, reason: merged with bridge method [inline-methods] */
                public void onError(Exception exc) {
                    C1686aa.this.sdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        C1686aa.this.sdk.m9105BN().m10032c("PrivacySandboxService", "Failed to register impression", exc);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m8488a(List<String> list, InputEvent inputEvent) {
        if (list == null || list.isEmpty() || this.aFx == null || !m8475M(C1760n.f5623hr)) {
            return;
        }
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("PrivacySandboxService", "Registering click...");
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.aFx.registerSource(Uri.parse(it.next()), inputEvent, this.aFw, new OutcomeReceiver<Object, Exception>() { // from class: com.applovin.impl.sdk.aa.2
                @Override // android.os.OutcomeReceiver
                public void onResult(Object obj) {
                    C1686aa.this.sdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        C1686aa.this.sdk.m9105BN().m10033f("PrivacySandboxService", "Successfully registered click");
                    }
                }

                @Override // android.os.OutcomeReceiver
                /* renamed from: m, reason: merged with bridge method [inline-methods] */
                public void onError(Exception exc) {
                    C1686aa.this.sdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        C1686aa.this.sdk.m9105BN().m10032c("PrivacySandboxService", "Failed to register click", exc);
                    }
                }
            });
        }
    }

    /* renamed from: cL */
    public void m8489cL(String str) {
        if (TextUtils.isEmpty(str) || this.aFx == null || !m8475M(C1760n.f5623hr)) {
            return;
        }
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("PrivacySandboxService", "Registering conversion: " + str);
        }
        this.aFx.registerTrigger(Uri.parse(str), this.aFw, new OutcomeReceiver<Object, Exception>() { // from class: com.applovin.impl.sdk.aa.3
            @Override // android.os.OutcomeReceiver
            public void onResult(Object obj) {
                C1686aa.this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    C1686aa.this.sdk.m9105BN().m10033f("PrivacySandboxService", "Successfully registered conversion");
                }
            }

            @Override // android.os.OutcomeReceiver
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public void onError(Exception exc) {
                C1686aa.this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    C1686aa.this.sdk.m9105BN().m10032c("PrivacySandboxService", "Failed to register conversion", exc);
                }
            }
        });
    }

    /* renamed from: Ft */
    public JSONArray m8486Ft() {
        return this.aFy.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m8485g(boolean z, long j2) {
        if (this.aFA == null) {
            return;
        }
        final GetTopicsRequest build = new GetTopicsRequest.Builder().setShouldRecordObservation(z).setAdsSdkName("AppLovin").build();
        if (j2 > 0) {
            this.sdk.m9106BO().m8930a(new C1724ab(this.sdk, true, "getTopics", new Runnable() { // from class: com.applovin.impl.sdk.aa$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1686aa.this.m8482a(build);
                }
            }), C1742q.b.BACKGROUND, j2);
        } else {
            this.aFA.getTopics(build, this.aFw, this.aFz);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m8482a(GetTopicsRequest getTopicsRequest) {
        this.aFA.getTopics(getTopicsRequest, this.aFw, this.aFz);
    }

    /* renamed from: M */
    public static boolean m8475M(Context context) {
        return m8476N(context) && AdServicesState.isAdServicesStateEnabled();
    }

    /* renamed from: N */
    public static boolean m8476N(Context context) {
        return C1799h.m9660Lg() && !AppLovinSdkUtils.isFireOS(context);
    }

    /* renamed from: O */
    public static boolean m8477O(Context context) {
        return C1799h.m9665d("android.permission.ACCESS_ADSERVICES_TOPICS", context);
    }

    /* renamed from: P */
    public static boolean m8478P(Context context) {
        return C1799h.m9665d("android.permission.ACCESS_ADSERVICES_ATTRIBUTION", context);
    }

    /* renamed from: Q */
    public static boolean m8479Q(Context context) {
        return C1799h.m9665d("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE", context);
    }

    /* renamed from: R */
    public static boolean m8480R(Context context) {
        return C1799h.m9665d("android.permission.ACCESS_ADSERVICES_AD_ID", context);
    }

    /* renamed from: com.applovin.impl.sdk.aa$a */
    private class a implements OutcomeReceiver<GetTopicsResponse, Exception> {
        private a() {
        }

        @Override // android.os.OutcomeReceiver
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(GetTopicsResponse getTopicsResponse) {
            List<Topic> topics = getTopicsResponse.getTopics();
            int size = topics.size();
            C1686aa.this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                C1686aa.this.sdk.m9105BN().m10034g("PrivacySandboxService", size + " topic(s) received");
            }
            JSONArray jSONArray = new JSONArray();
            for (Topic topic : topics) {
                JSONObject jSONObject = new JSONObject();
                JsonUtils.putInt(jSONObject, "id", topic.getTopicId());
                JsonUtils.putLong(jSONObject, "model", topic.getModelVersion());
                JsonUtils.putLong(jSONObject, "taxonomy", topic.getTaxonomyVersion());
                jSONArray.put(jSONObject);
            }
            C1686aa.this.aFy.set(jSONArray);
            C1686aa.this.m8485g(((Boolean) C1686aa.this.sdk.m9165a(C1709b.aRb)).booleanValue(), ((Long) C1686aa.this.sdk.m9165a(C1709b.aQZ)).longValue());
        }

        @Override // android.os.OutcomeReceiver
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            String str;
            Long l2 = (Long) C1686aa.this.sdk.m9165a(C1709b.aRa);
            boolean z = l2.longValue() == -1;
            C1686aa.this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                C1820x m9105BN = C1686aa.this.sdk.m9105BN();
                StringBuilder sb = new StringBuilder("Failed to retrieve topics");
                if (z) {
                    str = "";
                } else {
                    str = ", retrying in " + l2 + " ms";
                }
                sb.append(str);
                m9105BN.m10032c("PrivacySandboxService", sb.toString(), exc);
            }
            if (z) {
                return;
            }
            C1686aa.this.m8485g(((Boolean) C1686aa.this.sdk.m9165a(C1709b.aRc)).booleanValue(), l2.longValue());
        }
    }
}
