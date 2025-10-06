package com.ironsource.mediationsdk.events;

import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private final String f9690a = "eventId";

    /* renamed from: b, reason: collision with root package name */
    private final String f9691b = "timestamp";

    /* renamed from: c, reason: collision with root package name */
    private final String f9692c = "InterstitialEvents";

    /* renamed from: d, reason: collision with root package name */
    private final String f9693d = "events";

    /* renamed from: e, reason: collision with root package name */
    private final String f9694e = "events";

    /* renamed from: f, reason: collision with root package name */
    JSONObject f9695f;

    /* renamed from: g, reason: collision with root package name */
    int f9696g;

    /* renamed from: h, reason: collision with root package name */
    private String f9697h;

    a() {
    }

    private String a(int i2) {
        return i2 != 2 ? "events" : "InterstitialEvents";
    }

    protected abstract String a();

    public abstract String a(ArrayList<com.ironsource.eventsmodule.b> arrayList, JSONObject jSONObject);

    String a(JSONArray jSONArray) {
        try {
            if (this.f9695f != null) {
                JSONObject jSONObject = new JSONObject(this.f9695f.toString());
                jSONObject.put("timestamp", IronSourceUtils.getTimestamp());
                jSONObject.put(a(this.f9696g), jSONArray);
                return jSONObject.toString();
            }
        } catch (Exception unused) {
        }
        return "";
    }

    JSONObject a(com.ironsource.eventsmodule.b bVar) {
        try {
            JSONObject jSONObject = !TextUtils.isEmpty(bVar.a()) ? new JSONObject(bVar.a()) : new JSONObject();
            jSONObject.put("eventId", bVar.c());
            jSONObject.put("timestamp", bVar.d());
            return jSONObject;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    void a(String str) {
        this.f9697h = str;
    }

    String b() {
        return TextUtils.isEmpty(this.f9697h) ? a() : this.f9697h;
    }

    public abstract String c();
}
