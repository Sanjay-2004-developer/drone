package com.ironsource.mediationsdk;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.p312c.C7354f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J'\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0003\u0010\u0012R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011\"\u0004\b\u0005\u0010\u0012R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0004\u0010\u0012¨\u0006\u0017"}, m29324d2 = {"Lcom/ironsource/mediationsdk/v;", "", "", "a", "b", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "cachedAppKey", "cachedUserId", "cachedSettings", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "(Ljava/lang/String;)V", C7354f.f19060a, "e", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.v */
/* loaded from: classes3.dex */
public final /* data */ class C7156v {

    /* renamed from: a, reason: from kotlin metadata */
    private String cachedAppKey;

    /* renamed from: b, reason: from kotlin metadata */
    private String cachedUserId;

    /* renamed from: c, reason: from kotlin metadata */
    private String cachedSettings;

    public C7156v(String cachedAppKey, String cachedUserId, String cachedSettings) {
        Intrinsics.checkNotNullParameter(cachedAppKey, "cachedAppKey");
        Intrinsics.checkNotNullParameter(cachedUserId, "cachedUserId");
        Intrinsics.checkNotNullParameter(cachedSettings, "cachedSettings");
        this.cachedAppKey = cachedAppKey;
        this.cachedUserId = cachedUserId;
        this.cachedSettings = cachedSettings;
    }

    /* renamed from: a */
    public static /* synthetic */ C7156v m22732a(C7156v c7156v, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = c7156v.cachedAppKey;
        }
        if ((i2 & 2) != 0) {
            str2 = c7156v.cachedUserId;
        }
        if ((i2 & 4) != 0) {
            str3 = c7156v.cachedSettings;
        }
        return c7156v.m22733a(str, str2, str3);
    }

    /* renamed from: a */
    public final C7156v m22733a(String cachedAppKey, String cachedUserId, String cachedSettings) {
        Intrinsics.checkNotNullParameter(cachedAppKey, "cachedAppKey");
        Intrinsics.checkNotNullParameter(cachedUserId, "cachedUserId");
        Intrinsics.checkNotNullParameter(cachedSettings, "cachedSettings");
        return new C7156v(cachedAppKey, cachedUserId, cachedSettings);
    }

    /* renamed from: a, reason: from getter */
    public final String getCachedAppKey() {
        return this.cachedAppKey;
    }

    /* renamed from: a */
    public final void m22735a(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cachedAppKey = str;
    }

    /* renamed from: b, reason: from getter */
    public final String getCachedUserId() {
        return this.cachedUserId;
    }

    /* renamed from: b */
    public final void m22737b(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cachedSettings = str;
    }

    /* renamed from: c, reason: from getter */
    public final String getCachedSettings() {
        return this.cachedSettings;
    }

    /* renamed from: c */
    public final void m22739c(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cachedUserId = str;
    }

    /* renamed from: d */
    public final String m22740d() {
        return this.cachedAppKey;
    }

    /* renamed from: e */
    public final String m22741e() {
        return this.cachedSettings;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C7156v)) {
            return false;
        }
        C7156v c7156v = (C7156v) other;
        return Intrinsics.areEqual(this.cachedAppKey, c7156v.cachedAppKey) && Intrinsics.areEqual(this.cachedUserId, c7156v.cachedUserId) && Intrinsics.areEqual(this.cachedSettings, c7156v.cachedSettings);
    }

    /* renamed from: f */
    public final String m22742f() {
        return this.cachedUserId;
    }

    public int hashCode() {
        return (((this.cachedAppKey.hashCode() * 31) + this.cachedUserId.hashCode()) * 31) + this.cachedSettings.hashCode();
    }

    public String toString() {
        return "CachedResponse(cachedAppKey=" + this.cachedAppKey + ", cachedUserId=" + this.cachedUserId + ", cachedSettings=" + this.cachedSettings + ')';
    }
}
