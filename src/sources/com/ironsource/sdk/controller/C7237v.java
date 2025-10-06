package com.ironsource.sdk.controller;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.sdk.controller.InterfaceC7227l;
import com.mbridge.msdk.p312c.C7354f;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0003B!\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u0010\n\u001a\u00020\u0002HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m29324d2 = {"Lcom/ironsource/sdk/controller/v;", "", "", "a", "b", "Lorg/json/JSONObject;", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, InterfaceC7227l.b.AD_ID, InterfaceC7227l.b.COMMAND, "params", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "e", "Lorg/json/JSONObject;", C7354f.f19060a, "()Lorg/json/JSONObject;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.sdk.controller.v */
/* loaded from: classes3.dex */
public final /* data */ class C7237v {

    /* renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    private final String adId;

    /* renamed from: b, reason: from kotlin metadata */
    private final String command;

    /* renamed from: c, reason: from kotlin metadata */
    private final JSONObject params;

    @Metadata(m29323d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, m29324d2 = {"Lcom/ironsource/sdk/controller/v$a;", "", "", "jsonStr", "Lcom/ironsource/sdk/controller/v;", "a", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.sdk.controller.v$a, reason: from kotlin metadata */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final C7237v m23452a(String jsonStr) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
            JSONObject jSONObject = new JSONObject(jsonStr);
            String adId = jSONObject.getString(InterfaceC7227l.b.AD_ID);
            String command = jSONObject.getString(InterfaceC7227l.b.COMMAND);
            JSONObject optJSONObject = jSONObject.optJSONObject("params");
            Intrinsics.checkNotNullExpressionValue(adId, "adId");
            Intrinsics.checkNotNullExpressionValue(command, "command");
            return new C7237v(adId, command, optJSONObject);
        }
    }

    public C7237v(String adId, String command, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(command, "command");
        this.adId = adId;
        this.command = command;
        this.params = jSONObject;
    }

    /* renamed from: a */
    public static /* synthetic */ C7237v m23443a(C7237v c7237v, String str, String str2, JSONObject jSONObject, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = c7237v.adId;
        }
        if ((i2 & 2) != 0) {
            str2 = c7237v.command;
        }
        if ((i2 & 4) != 0) {
            jSONObject = c7237v.params;
        }
        return c7237v.m23445a(str, str2, jSONObject);
    }

    @JvmStatic
    /* renamed from: a */
    public static final C7237v m23444a(String str) throws JSONException {
        return INSTANCE.m23452a(str);
    }

    /* renamed from: a */
    public final C7237v m23445a(String adId, String command, JSONObject params) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(command, "command");
        return new C7237v(adId, command, params);
    }

    /* renamed from: a, reason: from getter */
    public final String getAdId() {
        return this.adId;
    }

    /* renamed from: b, reason: from getter */
    public final String getCommand() {
        return this.command;
    }

    /* renamed from: c, reason: from getter */
    public final JSONObject getParams() {
        return this.params;
    }

    /* renamed from: d */
    public final String m23449d() {
        return this.adId;
    }

    /* renamed from: e */
    public final String m23450e() {
        return this.command;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C7237v)) {
            return false;
        }
        C7237v c7237v = (C7237v) other;
        return Intrinsics.areEqual(this.adId, c7237v.adId) && Intrinsics.areEqual(this.command, c7237v.command) && Intrinsics.areEqual(this.params, c7237v.params);
    }

    /* renamed from: f */
    public final JSONObject m23451f() {
        return this.params;
    }

    public int hashCode() {
        int hashCode = ((this.adId.hashCode() * 31) + this.command.hashCode()) * 31;
        JSONObject jSONObject = this.params;
        return hashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public String toString() {
        return "MessageToNative(adId=" + this.adId + ", command=" + this.command + ", params=" + this.params + ')';
    }
}
