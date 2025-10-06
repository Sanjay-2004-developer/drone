package com.applovin.impl.mediation;

import android.app.Activity;
import com.applovin.impl.mediation.p077b.C1566f;
import com.applovin.impl.mediation.p081d.C1580a;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapter.MaxAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.e */
/* loaded from: classes.dex */
public class C1634e {
    private final AtomicBoolean akD = new AtomicBoolean();
    private final JSONArray alW = new JSONArray();
    private final LinkedHashMap<String, Integer> alX = new LinkedHashMap<>();
    private final Object alY = new Object();
    private List<C1566f> alZ;
    private final C1820x logger;
    private final C1760n sdk;

    public C1634e(C1760n c1760n) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
    }

    public boolean isInitialized() {
        return this.akD.get();
    }

    /* renamed from: b */
    public void m8099b(Activity activity) {
        if (this.akD.compareAndSet(false, true)) {
            String str = (String) this.sdk.m9166a(C1711d.aRL);
            if (StringUtils.isValidString(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    List<C1566f> m8094a = m8094a(JsonUtils.getJSONArray(jSONObject, this.sdk.m9133CE().isEnabled() ? "test_mode_auto_init_adapters" : "auto_init_adapters", new JSONArray()), jSONObject);
                    this.alZ = m8094a;
                    long parseLong = StringUtils.parseLong(this.sdk.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.ADAPTER_INITIALIZATION_DELAY_MILLIS), -1L);
                    C1580a c1580a = new C1580a(m8094a, activity, this.sdk);
                    if (parseLong > 0) {
                        this.sdk.m9106BO().m8930a(c1580a, C1742q.b.BACKGROUND, parseLong);
                    } else {
                        this.sdk.m9106BO().m8932b(c1580a);
                    }
                } catch (JSONException e2) {
                    if (C1820x.m10022Fn()) {
                        this.logger.m10032c("MediationAdapterInitializationManager", "Failed to parse auto-init adapters JSON", e2);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m8096a(C1566f c1566f, Activity activity) {
        m8097a(c1566f, activity, null);
    }

    /* renamed from: a */
    public void m8097a(C1566f c1566f, Activity activity, Runnable runnable) {
        List<C1566f> list;
        if (this.sdk.m9133CE().isEnabled() && (list = this.alZ) != null) {
            Iterator<C1566f> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    c1566f = null;
                    break;
                }
                C1566f next = it.next();
                if (next.m7482vt().equals(c1566f.m7482vt())) {
                    c1566f = next;
                    break;
                }
            }
        }
        if (c1566f == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        C1639g m8123c = this.sdk.m9160Cw().m8123c(c1566f);
        if (m8123c == null) {
            if (runnable != null) {
                runnable.run();
            }
        } else {
            if (C1820x.m10022Fn()) {
                this.logger.m10034g("MediationAdapterInitializationManager", "Initializing adapter " + c1566f);
            }
            m8123c.m8171a(MaxAdapterParametersImpl.m7260a(c1566f), activity, runnable);
        }
    }

    /* renamed from: tV */
    public LinkedHashMap<String, Integer> m8101tV() {
        LinkedHashMap<String, Integer> linkedHashMap;
        synchronized (this.alY) {
            linkedHashMap = this.alX;
        }
        return linkedHashMap;
    }

    /* renamed from: tW */
    public JSONArray m8102tW() {
        JSONArray jSONArray;
        synchronized (this.alY) {
            jSONArray = this.alW;
        }
        return jSONArray;
    }

    /* renamed from: a */
    void m8095a(C1566f c1566f, long j2, MaxAdapter.InitializationStatus initializationStatus, String str) {
        boolean z;
        if (initializationStatus == null || initializationStatus == MaxAdapter.InitializationStatus.INITIALIZING) {
            return;
        }
        synchronized (this.alY) {
            z = !m8100b(c1566f);
            if (z) {
                this.alX.put(c1566f.m7482vt(), Integer.valueOf(initializationStatus.getCode()));
                JSONObject jSONObject = new JSONObject();
                JsonUtils.putString(jSONObject, "class", c1566f.m7482vt());
                JsonUtils.putString(jSONObject, "init_status", String.valueOf(initializationStatus.getCode()));
                JsonUtils.putString(jSONObject, "error_message", JSONObject.quote(str));
                this.alW.put(jSONObject);
            }
        }
        if (z) {
            this.sdk.m9183e(c1566f);
            this.sdk.m9162Cy().processAdapterInitializationPostback(c1566f, j2, initializationStatus, str);
            this.sdk.m9145Ch().m9025b(initializationStatus, c1566f.m7482vt());
        }
    }

    /* renamed from: b */
    boolean m8100b(C1566f c1566f) {
        boolean containsKey;
        synchronized (this.alY) {
            containsKey = this.alX.containsKey(c1566f.m7482vt());
        }
        return containsKey;
    }

    /* renamed from: a */
    private List<C1566f> m8094a(JSONArray jSONArray, JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            arrayList.add(new C1566f(Collections.EMPTY_MAP, JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) null), jSONObject, this.sdk));
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m8098a(MaxAdapter.InitializationStatus initializationStatus) {
        synchronized (this.alY) {
            this.alX.put("com.applovin.mediation.adapters.AppLovinMediationAdapter", Integer.valueOf(initializationStatus.getCode()));
        }
        this.sdk.m9145Ch().m9025b(initializationStatus, "com.applovin.mediation.adapters.AppLovinMediationAdapter");
    }
}
