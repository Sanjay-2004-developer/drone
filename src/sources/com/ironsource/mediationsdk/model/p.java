package com.ironsource.mediationsdk.model;

import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class p {

    /* renamed from: e, reason: collision with root package name */
    private static final int f10150e = 0;

    /* renamed from: f, reason: collision with root package name */
    private static final String f10151f = "adapterName";

    /* renamed from: a, reason: collision with root package name */
    private ArrayList<q> f10152a = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    private q f10153b;

    /* renamed from: c, reason: collision with root package name */
    private e f10154c;

    /* renamed from: d, reason: collision with root package name */
    private JSONObject f10155d;

    public p(e eVar) {
        this.f10154c = eVar;
    }

    public q a() {
        Iterator<q> it = this.f10152a.iterator();
        while (it.hasNext()) {
            q next = it.next();
            if (next.getIsDefault()) {
                return next;
            }
        }
        return this.f10153b;
    }

    public q a(String str) {
        Iterator<q> it = this.f10152a.iterator();
        while (it.hasNext()) {
            q next = it.next();
            if (next.getPlacementName().equals(str)) {
                return next;
            }
        }
        return null;
    }

    public void a(q qVar) {
        if (qVar != null) {
            this.f10152a.add(qVar);
            if (this.f10153b == null || qVar.isPlacementId(0)) {
                this.f10153b = qVar;
            }
        }
    }

    public void a(JSONObject jSONObject) {
        this.f10155d = jSONObject;
    }

    public String b() {
        JSONObject jSONObject = this.f10155d;
        return (jSONObject == null || TextUtils.isEmpty(jSONObject.optString(f10151f))) ? IronSourceConstants.SUPERSONIC_CONFIG_NAME : this.f10155d.optString(f10151f);
    }

    public e c() {
        return this.f10154c;
    }
}
