package com.applovin.impl.mediation.d;

import android.content.Context;
import com.applovin.impl.mediation.b.g;
import com.applovin.impl.mediation.d.b;
import com.applovin.impl.sdk.e.ab;
import com.applovin.impl.sdk.e.q;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.u;
import com.applovin.impl.sdk.x;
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

/* loaded from: classes.dex */
public class b extends com.applovin.impl.sdk.e.d {
    private static JSONObject awl;
    private static final Object awm = new Object();
    private static final Map<String, Set<String>> awn = Collections.synchronizedMap(new HashMap());
    private final Context E;
    private final MaxAdFormat adFormat;
    private final String adUnitId;
    private final a awo;
    private final Map<String, Object> localExtraParameters;

    public interface a {
        void a(JSONArray jSONArray);
    }

    public b(String str, MaxAdFormat maxAdFormat, Map<String, Object> map, Context context, n nVar, a aVar) {
        super("TaskCollectSignals", nVar);
        this.adUnitId = str;
        this.adFormat = maxAdFormat;
        this.localExtraParameters = map;
        this.E = context;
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
                    c(jSONArray, awl);
                    return;
                } else {
                    b(jSONArray, awl);
                    return;
                }
            }
            x xVar = this.logger;
            if (x.Fn()) {
                this.logger.h(this.tag, "Unable to find cached signal providers, fetching signal providers from SharedPreferences.");
            }
            JSONObject jSONObject = new JSONObject((String) this.sdk.b((com.applovin.impl.sdk.c.d<com.applovin.impl.sdk.c.d<String>>) com.applovin.impl.sdk.c.d.aRK, (com.applovin.impl.sdk.c.d<String>) JsonUtils.EMPTY_JSON));
            JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "signal_providers", null);
            if (jSONArray2 != null && jSONArray2.length() != 0) {
                if (awn.size() > 0) {
                    c(jSONArray2, jSONObject);
                    return;
                } else {
                    b(jSONArray2, jSONObject);
                    return;
                }
            }
            f("No signal providers found", null);
        } catch (InterruptedException e2) {
            f("Failed to wait for signals", e2);
            this.sdk.Cs().d("TaskCollectSignals", "waitForSignals", e2);
        } catch (JSONException e3) {
            f("Failed to parse signals JSON", e3);
            this.sdk.Cs().d("TaskCollectSignals", "parseSignalsJSON", e3);
        } catch (Throwable th) {
            f("Failed to collect signals", th);
            this.sdk.Cs().d("TaskCollectSignals", "collectSignals", th);
        }
    }

    private void b(JSONArray jSONArray, JSONObject jSONObject) throws JSONException, InterruptedException {
        RunnableC0065b runnableC0065b = new RunnableC0065b(jSONArray.length(), this.awo, this.sdk);
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            a(new com.applovin.impl.mediation.b.h(this.localExtraParameters, jSONArray.getJSONObject(i2), jSONObject, this.sdk), runnableC0065b);
        }
        this.sdk.BO().a(new ab(this.sdk, "timeoutCollectSignal", runnableC0065b), q.b.MAIN, ((Long) this.sdk.a(com.applovin.impl.sdk.c.a.aJn)).longValue());
    }

    private void c(JSONArray jSONArray, JSONObject jSONObject) throws JSONException, InterruptedException {
        Set<String> set = awn.get(this.adUnitId);
        if (set == null || set.isEmpty()) {
            f("No signal providers found for ad unit: " + this.adUnitId, null);
            return;
        }
        RunnableC0065b runnableC0065b = new RunnableC0065b(set.size(), this.awo, this.sdk);
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
            if (set.contains(JsonUtils.getString(jSONObject2, "name", null))) {
                a(new com.applovin.impl.mediation.b.h(this.localExtraParameters, jSONObject2, jSONObject, this.sdk), runnableC0065b);
            }
        }
        this.sdk.BO().a(new ab(this.sdk, "timeoutCollectSignal", runnableC0065b), q.b.MAIN, ((Long) this.sdk.a(com.applovin.impl.sdk.c.a.aJn)).longValue());
    }

    private void a(final com.applovin.impl.mediation.b.h hVar, final g.a aVar) {
        if (hVar.yC()) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.mediation.d.b$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.b(hVar, aVar);
                }
            });
        } else {
            this.sdk.Cy().collectSignal(this.adUnitId, this.adFormat, hVar, this.E, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.applovin.impl.mediation.b.h hVar, g.a aVar) {
        this.sdk.Cy().collectSignal(this.adUnitId, this.adFormat, hVar, this.E, aVar);
    }

    private void f(String str, Throwable th) {
        x xVar = this.logger;
        if (x.Fn()) {
            this.logger.c(this.tag, "No signals collected: " + str, th);
        }
        a aVar = this.awo;
        if (aVar != null) {
            aVar.a(new JSONArray());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.impl.mediation.d.b$b, reason: collision with other inner class name */
    static class RunnableC0065b implements g.a, Runnable {
        private final AtomicBoolean amC;
        private final a awo;
        private final Object awp;
        private int awq;
        private final Collection<com.applovin.impl.mediation.b.g> awr;
        private final x logger;
        private final n sdk;

        private RunnableC0065b(int i2, a aVar, n nVar) {
            this.awq = i2;
            this.awo = aVar;
            this.sdk = nVar;
            this.logger = nVar.BN();
            this.awp = new Object();
            this.awr = new ArrayList(i2);
            this.amC = new AtomicBoolean();
        }

        @Override // com.applovin.impl.mediation.b.g.a
        public void a(com.applovin.impl.mediation.b.g gVar) {
            boolean z;
            synchronized (this.awp) {
                this.awr.add(gVar);
                int i2 = this.awq - 1;
                this.awq = i2;
                z = i2 < 1;
            }
            if (z && this.amC.compareAndSet(false, true)) {
                if (u.Lx() && ((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aQI)).booleanValue()) {
                    this.sdk.BO().a(new ab(this.sdk, "handleSignalCollectionCompleted", new Runnable() { // from class: com.applovin.impl.mediation.d.b$b$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            b.RunnableC0065b.this.zB();
                        }
                    }), q.b.MEDIATION_MAIN);
                } else {
                    zB();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.amC.compareAndSet(false, true)) {
                zB();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void zB() {
            ArrayList<com.applovin.impl.mediation.b.g> arrayList;
            synchronized (this.awp) {
                arrayList = new ArrayList(this.awr);
            }
            JSONArray jSONArray = new JSONArray();
            for (com.applovin.impl.mediation.b.g gVar : arrayList) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    com.applovin.impl.mediation.b.h yH = gVar.yH();
                    jSONObject.put("name", yH.yA());
                    jSONObject.put("class", yH.vt());
                    jSONObject.put("adapter_version", gVar.getAdapterVersion());
                    jSONObject.put("sdk_version", gVar.getSdkVersion());
                    JSONObject jSONObject2 = new JSONObject();
                    if (StringUtils.isValidString(gVar.getErrorMessage())) {
                        jSONObject2.put("error_message", gVar.getErrorMessage());
                    } else {
                        jSONObject2.put("signal", gVar.yI());
                    }
                    jSONObject2.put("signal_collection_time_ms", gVar.yJ());
                    jSONObject.put("data", jSONObject2);
                    jSONArray.put(jSONObject);
                    if (x.Fn()) {
                        this.logger.f("TaskCollectSignals", "Collected signal from " + yH);
                    }
                } catch (JSONException e2) {
                    if (x.Fn()) {
                        this.logger.c("TaskCollectSignals", "Failed to create signal data", e2);
                    }
                    this.sdk.Cs().d("TaskCollectSignals", "createSignalsData", e2);
                }
            }
            d(jSONArray);
        }

        private void d(JSONArray jSONArray) {
            a aVar = this.awo;
            if (aVar != null) {
                aVar.a(jSONArray);
            }
        }
    }

    public static void p(JSONObject jSONObject) {
        synchronized (awm) {
            awl = jSONObject;
        }
    }

    public static void c(JSONObject jSONObject, n nVar) {
        try {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "ad_unit_signal_providers", (JSONObject) null);
            if (jSONObject2 != null) {
                for (String str : JsonUtils.toList(jSONObject2.names())) {
                    awn.put(str, new HashSet(JsonUtils.getList(jSONObject2, str, null)));
                }
            }
        } catch (JSONException e2) {
            x.e("TaskCollectSignals", "Failed to parse ad unit signal providers for JSON object: " + jSONObject, e2);
            nVar.Cs().d("TaskCollectSignals", "parseAdUnitSignalProvidersJSON", e2);
        }
    }
}
