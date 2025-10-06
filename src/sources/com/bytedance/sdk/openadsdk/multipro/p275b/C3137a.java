package com.bytedance.sdk.openadsdk.multipro.p275b;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;

/* compiled from: VideoControllerDataModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.b.a */
/* loaded from: classes2.dex */
public class C3137a {

    /* renamed from: a */
    public boolean f12961a;

    /* renamed from: b */
    public boolean f12962b;

    /* renamed from: c */
    public boolean f12963c;

    /* renamed from: d */
    public boolean f12964d;

    /* renamed from: e */
    public long f12965e;

    /* renamed from: f */
    public long f12966f;

    /* renamed from: g */
    public long f12967g;

    /* compiled from: VideoControllerDataModel.java */
    /* renamed from: com.bytedance.sdk.openadsdk.multipro.b.a$a */
    public interface a {
        /* renamed from: g */
        C3137a mo14077g();
    }

    /* renamed from: a */
    public C3137a m18074a(boolean z) {
        this.f12964d = z;
        return this;
    }

    /* renamed from: b */
    public C3137a m18077b(boolean z) {
        this.f12961a = z;
        return this;
    }

    /* renamed from: c */
    public C3137a m18079c(boolean z) {
        this.f12962b = z;
        return this;
    }

    /* renamed from: d */
    public C3137a m18080d(boolean z) {
        this.f12963c = z;
        return this;
    }

    /* renamed from: a */
    public C3137a m18073a(long j2) {
        this.f12965e = j2;
        return this;
    }

    /* renamed from: b */
    public C3137a m18076b(long j2) {
        this.f12966f = j2;
        return this;
    }

    /* renamed from: c */
    public C3137a m18078c(long j2) {
        this.f12967g = j2;
        return this;
    }

    /* renamed from: a */
    public JSONObject m18075a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isCompleted", this.f12961a);
            jSONObject.put("isFromVideoDetailPage", this.f12962b);
            jSONObject.put("isFromDetailPage", this.f12963c);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, this.f12965e);
            jSONObject.put("totalPlayDuration", this.f12966f);
            jSONObject.put("currentPlayPosition", this.f12967g);
            jSONObject.put("isAutoPlay", this.f12964d);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static C3137a m18072a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C3137a c3137a = new C3137a();
        c3137a.m18077b(jSONObject.optBoolean("isCompleted"));
        c3137a.m18079c(jSONObject.optBoolean("isFromVideoDetailPage"));
        c3137a.m18080d(jSONObject.optBoolean("isFromDetailPage"));
        c3137a.m18073a(jSONObject.optLong(IronSourceConstants.EVENTS_DURATION));
        c3137a.m18076b(jSONObject.optLong("totalPlayDuration"));
        c3137a.m18078c(jSONObject.optLong("currentPlayPosition"));
        c3137a.m18074a(jSONObject.optBoolean("isAutoPlay"));
        return c3137a;
    }
}
