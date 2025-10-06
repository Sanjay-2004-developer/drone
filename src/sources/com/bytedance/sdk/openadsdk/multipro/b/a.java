package com.bytedance.sdk.openadsdk.multipro.b;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;

/* compiled from: VideoControllerDataModel.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f7593a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f7594b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7595c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f7596d;

    /* renamed from: e, reason: collision with root package name */
    public long f7597e;

    /* renamed from: f, reason: collision with root package name */
    public long f7598f;

    /* renamed from: g, reason: collision with root package name */
    public long f7599g;

    /* compiled from: VideoControllerDataModel.java */
    /* renamed from: com.bytedance.sdk.openadsdk.multipro.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0153a {
        a g();
    }

    public a a(boolean z) {
        this.f7596d = z;
        return this;
    }

    public a b(boolean z) {
        this.f7593a = z;
        return this;
    }

    public a c(boolean z) {
        this.f7594b = z;
        return this;
    }

    public a d(boolean z) {
        this.f7595c = z;
        return this;
    }

    public a a(long j2) {
        this.f7597e = j2;
        return this;
    }

    public a b(long j2) {
        this.f7598f = j2;
        return this;
    }

    public a c(long j2) {
        this.f7599g = j2;
        return this;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isCompleted", this.f7593a);
            jSONObject.put("isFromVideoDetailPage", this.f7594b);
            jSONObject.put("isFromDetailPage", this.f7595c);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, this.f7597e);
            jSONObject.put("totalPlayDuration", this.f7598f);
            jSONObject.put("currentPlayPosition", this.f7599g);
            jSONObject.put("isAutoPlay", this.f7596d);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static a a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        a aVar = new a();
        aVar.b(jSONObject.optBoolean("isCompleted"));
        aVar.c(jSONObject.optBoolean("isFromVideoDetailPage"));
        aVar.d(jSONObject.optBoolean("isFromDetailPage"));
        aVar.a(jSONObject.optLong(IronSourceConstants.EVENTS_DURATION));
        aVar.b(jSONObject.optLong("totalPlayDuration"));
        aVar.c(jSONObject.optLong("currentPlayPosition"));
        aVar.a(jSONObject.optBoolean("isAutoPlay"));
        return aVar;
    }
}
