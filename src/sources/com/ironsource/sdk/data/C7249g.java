package com.ironsource.sdk.data;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.sdk.ISNAdView.C7180a;
import com.mbridge.msdk.p312c.C7354f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0004HÆ\u0003J'\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004HÆ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0018"}, m29324d2 = {"Lcom/ironsource/sdk/data/g;", "", "Lorg/json/JSONObject;", "g", "", "a", "b", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, C7180a.f17203k, C7180a.f17204l, C7180a.f17205m, "", "toString", "", "hashCode", "other", "equals", "Z", "e", "()Z", C7354f.f19060a, "d", "<init>", "(ZZZ)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.sdk.data.g */
/* loaded from: classes3.dex */
public final /* data */ class C7249g {

    /* renamed from: a, reason: from kotlin metadata */
    private final boolean isVisible;

    /* renamed from: b, reason: from kotlin metadata */
    private final boolean isWindowVisible;

    /* renamed from: c, reason: from kotlin metadata */
    private final boolean isShown;

    public C7249g(boolean z, boolean z2, boolean z3) {
        this.isVisible = z;
        this.isWindowVisible = z2;
        this.isShown = z3;
    }

    /* renamed from: a */
    public static /* synthetic */ C7249g m23542a(C7249g c7249g, boolean z, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = c7249g.isVisible;
        }
        if ((i2 & 2) != 0) {
            z2 = c7249g.isWindowVisible;
        }
        if ((i2 & 4) != 0) {
            z3 = c7249g.isShown;
        }
        return c7249g.m23543a(z, z2, z3);
    }

    /* renamed from: a */
    public final C7249g m23543a(boolean isVisible, boolean isWindowVisible, boolean isShown) {
        return new C7249g(isVisible, isWindowVisible, isShown);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsWindowVisible() {
        return this.isWindowVisible;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsShown() {
        return this.isShown;
    }

    /* renamed from: d */
    public final boolean m23547d() {
        return this.isShown;
    }

    /* renamed from: e */
    public final boolean m23548e() {
        return this.isVisible;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C7249g)) {
            return false;
        }
        C7249g c7249g = (C7249g) other;
        return this.isVisible == c7249g.isVisible && this.isWindowVisible == c7249g.isWindowVisible && this.isShown == c7249g.isShown;
    }

    /* renamed from: f */
    public final boolean m23549f() {
        return this.isWindowVisible;
    }

    /* renamed from: g */
    public final JSONObject m23550g() {
        JSONObject put = new JSONObject().put(C7180a.f17203k, this.isVisible).put(C7180a.f17204l, this.isWindowVisible).put(C7180a.f17205m, this.isShown);
        Intrinsics.checkNotNullExpressionValue(put, "JSONObject()\n\t\t\t.put(ISN…ts.IS_SHOWN_KEY, isShown)");
        return put;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    public int hashCode() {
        boolean z = this.isVisible;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i2 = r0 * 31;
        ?? r2 = this.isWindowVisible;
        int i3 = r2;
        if (r2 != 0) {
            i3 = 1;
        }
        int i4 = (i2 + i3) * 31;
        boolean z2 = this.isShown;
        return i4 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public String toString() {
        return "ViewVisibilityParams(isVisible=" + this.isVisible + ", isWindowVisible=" + this.isWindowVisible + ", isShown=" + this.isShown + ')';
    }
}
