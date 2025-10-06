package com.applovin.impl.mediation.debugger;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.applovin.impl.mediation.debugger.p083b.p084a.C1592a;
import com.applovin.impl.mediation.debugger.p083b.p085b.C1599b;
import com.applovin.impl.mediation.debugger.p083b.p086c.C1601b;
import com.applovin.impl.mediation.debugger.p087c.C1605c;
import com.applovin.impl.mediation.debugger.p088ui.p090b.C1616b;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.network.C1776b;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AbstractC1792a;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxDebuggerActivity;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.debugger.b */
/* loaded from: classes.dex */
public class C1591b implements C1776b.d<JSONObject> {
    private static final AtomicBoolean akq = new AtomicBoolean();
    private static WeakReference<MaxDebuggerActivity> anZ;

    /* renamed from: E */
    private final Context f5595E;
    private boolean akp;
    private final C1616b aoa;
    private boolean aoc;
    private Map<String, List<?>> aoe;
    private final C1588a aof;
    private final C1820x logger;
    private final C1760n sdk;
    private final Map<String, C1601b> aob = new HashMap();
    private final AtomicBoolean akD = new AtomicBoolean();
    private int aod = 2;

    public C1591b(C1760n c1760n) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        Context applicationContext = C1760n.getApplicationContext();
        this.f5595E = applicationContext;
        C1616b c1616b = new C1616b(applicationContext);
        this.aoa = c1616b;
        this.aof = new C1588a(c1760n, c1616b);
    }

    /* renamed from: uB */
    public void m7779uB() {
        if (this.akD.compareAndSet(false, true)) {
            this.sdk.m9106BO().m8929a(new C1605c(this, this.sdk), C1742q.b.MEDIATION_MAIN);
        }
    }

    /* renamed from: uC */
    public boolean m7780uC() {
        return this.aoc;
    }

    /* renamed from: h */
    public void m7778h(boolean z, int i2) {
        this.aoc = z;
        this.aod = i2;
    }

    public void showMediationDebugger() {
        showMediationDebugger(null);
    }

    public void showMediationDebugger(Map<String, List<?>> map) {
        this.aoe = map;
        m7779uB();
        if (!m7773uD() && akq.compareAndSet(false, true)) {
            if (!this.akp) {
                m7772ty();
                this.akp = true;
            }
            Intent intent = new Intent(this.f5595E, (Class<?>) MaxDebuggerActivity.class);
            intent.setFlags(268435456);
            C1820x.m10019D("AppLovinSdk", "Starting mediation debugger...");
            this.f5595E.startActivity(intent);
            return;
        }
        C1820x.m10024H("AppLovinSdk", "Mediation debugger is already showing");
    }

    /* renamed from: bH */
    public List<?> m7777bH(String str) {
        Map<String, List<?>> map = this.aoe;
        if (map == null || map.isEmpty()) {
            return null;
        }
        return this.aoe.get(str);
    }

    public String toString() {
        return "MediationDebuggerService{, listAdapter=" + this.aoa + "}";
    }

    /* renamed from: ty */
    private void m7772ty() {
        this.sdk.m9104BM().m8420a(new AbstractC1792a() { // from class: com.applovin.impl.mediation.debugger.b.1
            @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                if (activity instanceof MaxDebuggerActivity) {
                    C1820x.m10019D("AppLovinSdk", "Started mediation debugger");
                    if (!C1591b.this.m7773uD() || C1591b.anZ.get() != activity) {
                        MaxDebuggerActivity maxDebuggerActivity = (MaxDebuggerActivity) activity;
                        WeakReference unused = C1591b.anZ = new WeakReference(maxDebuggerActivity);
                        maxDebuggerActivity.setListAdapter(C1591b.this.aoa, C1591b.this.sdk.m9104BM());
                    }
                    C1591b.akq.set(false);
                }
            }

            @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                if (activity instanceof MaxDebuggerActivity) {
                    C1820x.m10019D("AppLovinSdk", "Mediation debugger destroyed");
                    WeakReference unused = C1591b.anZ = null;
                }
            }
        });
    }

    /* renamed from: o */
    private void m7769o(List<C1601b> list) {
        boolean z;
        Iterator<C1601b> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            C1601b next = it.next();
            if (next.m7844vp() && next.m7840vl() == C1601b.a.INVALID_INTEGRATION) {
                z = true;
                break;
            }
        }
        if (z) {
            AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.debugger.b$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    C1591b.this.m7774uE();
                }
            }, TimeUnit.SECONDS.toMillis(2L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: uE */
    public /* synthetic */ void m7774uE() {
        Activity m9134CF = this.sdk.m9134CF();
        if (m9134CF == null || m9134CF.isFinishing()) {
            C1820x.m10024H("AppLovinSdk", "MAX Mediation Debugger has flagged several errors in your build. Make sure to resolve these before you go live.\n\nNote that this log will only be shown in your development builds. Live apps will not be affected.");
        } else {
            new AlertDialog.Builder(m9134CF).setTitle("Review Integration Errors").setMessage("Looks like MAX Mediation Debugger flagged several errors in your build. Make sure to resolve these before you go live.\n\nNote that this prompt will only be shown in your development builds. Live apps will not be affected.").setPositiveButton("Show Mediation Debugger", new DialogInterface.OnClickListener() { // from class: com.applovin.impl.mediation.debugger.b$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    C1591b.this.m7763a(dialogInterface, i2);
                }
            }).setNegativeButton("DISMISS", (DialogInterface.OnClickListener) null).create().show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m7763a(DialogInterface dialogInterface, int i2) {
        showMediationDebugger();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: uD */
    public boolean m7773uD() {
        WeakReference<MaxDebuggerActivity> weakReference = anZ;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* renamed from: a */
    private List<C1601b> m7761a(JSONObject jSONObject, C1760n c1760n) {
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "networks", new JSONArray());
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) null);
            if (jSONObject2 != null) {
                C1601b c1601b = new C1601b(jSONObject2, c1760n);
                arrayList.add(c1601b);
                this.aob.put(c1601b.m7848vt(), c1601b);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: a */
    private List<C1592a> m7762a(JSONObject jSONObject, List<C1601b> list, C1760n c1760n) {
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "ad_units", new JSONArray());
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) null);
            if (jSONObject2 != null) {
                arrayList.add(new C1592a(jSONObject2, this.aob, c1760n));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: a */
    private List<C1592a> m7760a(List<C1592a> list, C1760n c1760n) {
        List<String> initializationAdUnitIds = c1760n.getSettings().getInitializationAdUnitIds();
        if (initializationAdUnitIds == null || initializationAdUnitIds.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(initializationAdUnitIds.size());
        for (C1592a c1592a : list) {
            if (initializationAdUnitIds.contains(c1592a.m7782mQ())) {
                arrayList.add(c1592a);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    private List<C1599b> m7768c(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        for (String str : JsonUtils.getList(jSONObject, "required_app_ads_txt_entries", new ArrayList())) {
            C1599b c1599b = new C1599b(str);
            if (c1599b.m7817vi()) {
                arrayList.add(c1599b);
            } else if (C1820x.m10022Fn()) {
                this.logger.m10036i("MediationDebuggerService", "app-ads.txt entry passed down for validation is misformatted: " + str);
            }
        }
        return arrayList;
    }

    @Override // com.applovin.impl.sdk.network.C1776b.d
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo7545d(JSONObject jSONObject, int i2) {
        List<C1601b> m7761a = m7761a(jSONObject, this.sdk);
        List<C1592a> m7762a = m7762a(jSONObject, m7761a, this.sdk);
        List<C1592a> m7760a = m7760a(m7762a, this.sdk);
        List<C1599b> m7768c = m7768c(jSONObject);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "alert", (JSONObject) null);
        this.aoa.m7971a(m7761a, m7762a, m7760a, m7768c, JsonUtils.getString(jSONObject2, "title", null), JsonUtils.getString(jSONObject2, "message", null), JsonUtils.getString(jSONObject, "account_id", null), JsonUtils.getBoolean(jSONObject, "complies_with_google_families_policy", null), JsonUtils.getBoolean(jSONObject, "should_display_cmp_details", true).booleanValue(), this.sdk);
        if (!m7768c.isEmpty()) {
            this.aof.m7754uA();
        }
        if (m7780uC()) {
            AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.debugger.b$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    C1591b.this.showMediationDebugger();
                }
            }, TimeUnit.SECONDS.toMillis(this.aod));
        } else {
            m7769o(m7761a);
        }
    }

    @Override // com.applovin.impl.sdk.network.C1776b.d
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo7542a(int i2, String str, JSONObject jSONObject) {
        if (C1820x.m10022Fn()) {
            this.logger.m10036i("MediationDebuggerService", "Unable to fetch mediation debugger info: server returned " + i2);
        }
        C1820x.m10024H("AppLovinSdk", "Unable to show mediation debugger.");
        this.aoa.m7971a(null, null, null, null, null, null, null, null, false, this.sdk);
        this.akD.set(false);
    }
}
