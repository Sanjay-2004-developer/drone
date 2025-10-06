package com.applovin.impl.mediation.p081d;

import android.content.Context;
import com.applovin.impl.mediation.p077b.C1567g;
import com.applovin.impl.mediation.p077b.C1568h;
import com.applovin.impl.mediation.p081d.C1581b;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1708a;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.p105e.AbstractRunnableC1729d;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.d.b */
/* loaded from: classes.dex */
public class C1581b extends AbstractRunnableC1729d {
    private static JSONObject awl;
    private static final Object awm = new Object();
    private static final Map<String, Set<String>> awn = Collections.synchronizedMap(new HashMap());

    /* renamed from: E */
    private final Context f5593E;
    private final MaxAdFormat adFormat;
    private final String adUnitId;
    private final a awo;
    private final Map<String, Object> localExtraParameters;

    /* renamed from: com.applovin.impl.mediation.d.b$a */
    public interface a {
        /* renamed from: a */
        void mo7624a(JSONArray jSONArray);
    }

    public C1581b(String str, MaxAdFormat maxAdFormat, Map<String, Object> map, Context context, C1760n c1760n, a aVar) {
        super("TaskCollectSignals", c1760n);
        this.adUnitId = str;
        this.adFormat = maxAdFormat;
        this.localExtraParameters = map;
        this.f5593E = context;
        this.awo = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArray;
        try {
            synchronized (awm) {
                jSONArray = JsonUtils.getJSONArray(awl, "signal_providers", null);
            }
            if (jSONArray != null && jSONArray.length() > 0) {
                if (awn.size() > 0) {
                    m7631c(jSONArray, awl);
                    return;
                } else {
                    m7630b(jSONArray, awl);
                    return;
                }
            }
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10035h(this.tag, "Unable to find cached signal providers, fetching signal providers from SharedPreferences.");
            }
            JSONObject jSONObject = new JSONObject((String) this.sdk.m9176b((C1711d<C1711d<String>>) C1711d.aRK, (C1711d<String>) JsonUtils.EMPTY_JSON));
            JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "signal_providers", null);
            if (jSONArray2 != null && jSONArray2.length() != 0) {
                if (awn.size() > 0) {
                    m7631c(jSONArray2, jSONObject);
                    return;
                } else {
                    m7630b(jSONArray2, jSONObject);
                    return;
                }
            }
            m7633f("No signal providers found", null);
        } catch (InterruptedException e2) {
            m7633f("Failed to wait for signals", e2);
            this.sdk.m9156Cs().m9562d("TaskCollectSignals", "waitForSignals", e2);
        } catch (JSONException e3) {
            m7633f("Failed to parse signals JSON", e3);
            this.sdk.m9156Cs().m9562d("TaskCollectSignals", "parseSignalsJSON", e3);
        } catch (Throwable th) {
            m7633f("Failed to collect signals", th);
            this.sdk.m9156Cs().m9562d("TaskCollectSignals", "collectSignals", th);
        }
    }

    /* renamed from: b */
    private void m7630b(JSONArray jSONArray, JSONObject jSONObject) throws JSONException, InterruptedException {
        b bVar = new b(jSONArray.length(), this.awo, this.sdk);
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            m7628a(new C1568h(this.localExtraParameters, jSONArray.getJSONObject(i2), jSONObject, this.sdk), bVar);
        }
        this.sdk.m9106BO().m8930a(new C1724ab(this.sdk, "timeoutCollectSignal", bVar), C1742q.b.MAIN, ((Long) this.sdk.m9165a(C1708a.aJn)).longValue());
    }

    /* renamed from: c */
    private void m7631c(JSONArray jSONArray, JSONObject jSONObject) throws JSONException, InterruptedException {
        Set<String> set = awn.get(this.adUnitId);
        if (set == null || set.isEmpty()) {
            m7633f("No signal providers found for ad unit: " + this.adUnitId, null);
            return;
        }
        b bVar = new b(set.size(), this.awo, this.sdk);
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
            if (set.contains(JsonUtils.getString(jSONObject2, "name", null))) {
                m7628a(new C1568h(this.localExtraParameters, jSONObject2, jSONObject, this.sdk), bVar);
            }
        }
        this.sdk.m9106BO().m8930a(new C1724ab(this.sdk, "timeoutCollectSignal", bVar), C1742q.b.MAIN, ((Long) this.sdk.m9165a(C1708a.aJn)).longValue());
    }

    /* renamed from: a */
    private void m7628a(final C1568h c1568h, final C1567g.a aVar) {
        if (c1568h.m7486yC()) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.mediation.d.b$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1581b.this.m7629b(c1568h, aVar);
                }
            });
        } else {
            this.sdk.m9162Cy().collectSignal(this.adUnitId, this.adFormat, c1568h, this.f5593E, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m7629b(C1568h c1568h, C1567g.a aVar) {
        this.sdk.m9162Cy().collectSignal(this.adUnitId, this.adFormat, c1568h, this.f5593E, aVar);
    }

    /* renamed from: f */
    private void m7633f(String str, Throwable th) {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10032c(this.tag, "No signals collected: " + str, th);
        }
        a aVar = this.awo;
        if (aVar != null) {
            aVar.mo7624a(new JSONArray());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.impl.mediation.d.b$b */
    static class b implements C1567g.a, Runnable {
        private final AtomicBoolean amC;
        private final a awo;
        private final Object awp;
        private int awq;
        private final Collection<C1567g> awr;
        private final C1820x logger;
        private final C1760n sdk;

        private b(int i2, a aVar, C1760n c1760n) {
            this.awq = i2;
            this.awo = aVar;
            this.sdk = c1760n;
            this.logger = c1760n.m9105BN();
            this.awp = new Object();
            this.awr = new ArrayList(i2);
            this.amC = new AtomicBoolean();
        }

        @Override // com.applovin.impl.mediation.p077b.C1567g.a
        /* renamed from: a */
        public void mo7498a(C1567g c1567g) {
            boolean z;
            synchronized (this.awp) {
                this.awr.add(c1567g);
                int i2 = this.awq - 1;
                this.awq = i2;
                z = i2 < 1;
            }
            if (z && this.amC.compareAndSet(false, true)) {
                if (AbstractC1812u.m9882Lx() && ((Boolean) this.sdk.m9165a(C1709b.aQI)).booleanValue()) {
                    this.sdk.m9106BO().m8929a(new C1724ab(this.sdk, "handleSignalCollectionCompleted", new Runnable() { // from class: com.applovin.impl.mediation.d.b$b$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1581b.b.this.m7636zB();
                        }
                    }), C1742q.b.MEDIATION_MAIN);
                } else {
                    m7636zB();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.amC.compareAndSet(false, true)) {
                m7636zB();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: zB */
        public void m7636zB() {
            ArrayList<C1567g> arrayList;
            synchronized (this.awp) {
                arrayList = new ArrayList(this.awr);
            }
            JSONArray jSONArray = new JSONArray();
            for (C1567g c1567g : arrayList) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    C1568h m7495yH = c1567g.m7495yH();
                    jSONObject.put("name", m7495yH.m7484yA());
                    jSONObject.put("class", m7495yH.m7482vt());
                    jSONObject.put("adapter_version", c1567g.getAdapterVersion());
                    jSONObject.put("sdk_version", c1567g.getSdkVersion());
                    JSONObject jSONObject2 = new JSONObject();
                    if (StringUtils.isValidString(c1567g.getErrorMessage())) {
                        jSONObject2.put("error_message", c1567g.getErrorMessage());
                    } else {
                        jSONObject2.put("signal", c1567g.m7496yI());
                    }
                    jSONObject2.put("signal_collection_time_ms", c1567g.m7497yJ());
                    jSONObject.put("data", jSONObject2);
                    jSONArray.put(jSONObject);
                    if (C1820x.m10022Fn()) {
                        this.logger.m10033f("TaskCollectSignals", "Collected signal from " + m7495yH);
                    }
                } catch (JSONException e2) {
                    if (C1820x.m10022Fn()) {
                        this.logger.m10032c("TaskCollectSignals", "Failed to create signal data", e2);
                    }
                    this.sdk.m9156Cs().m9562d("TaskCollectSignals", "createSignalsData", e2);
                }
            }
            m7635d(jSONArray);
        }

        /* renamed from: d */
        private void m7635d(JSONArray jSONArray) {
            a aVar = this.awo;
            if (aVar != null) {
                aVar.mo7624a(jSONArray);
            }
        }
    }

    /* renamed from: p */
    public static void m7634p(JSONObject jSONObject) {
        synchronized (awm) {
            awl = jSONObject;
        }
    }

    /* renamed from: c */
    public static void m7632c(JSONObject jSONObject, C1760n c1760n) {
        try {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "ad_unit_signal_providers", (JSONObject) null);
            if (jSONObject2 != null) {
                for (String str : JsonUtils.toList(jSONObject2.names())) {
                    awn.put(str, new HashSet(JsonUtils.getList(jSONObject2, str, null)));
                }
            }
        } catch (JSONException e2) {
            C1820x.m10027e("TaskCollectSignals", "Failed to parse ad unit signal providers for JSON object: " + jSONObject, e2);
            c1760n.m9156Cs().m9562d("TaskCollectSignals", "parseAdUnitSignalProvidersJSON", e2);
        }
    }
}
