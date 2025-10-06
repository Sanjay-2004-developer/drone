package com.ironsource.sdk.controller;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.p312c.C7354f;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, m29324d2 = {"Lcom/ironsource/sdk/controller/l;", "", "a", "b", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.sdk.controller.l */
/* loaded from: classes3.dex */
public interface InterfaceC7227l {

    @Metadata(m29323d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0003B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u001f\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\t\u0010\b\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m29324d2 = {"Lcom/ironsource/sdk/controller/l$a;", "", "", "a", "Lorg/json/JSONObject;", "b", b.MSG_ID, "params", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "()Ljava/lang/String;", "Lorg/json/JSONObject;", "d", "()Lorg/json/JSONObject;", "<init>", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.sdk.controller.l$a */
    public static final /* data */ class a {

        /* renamed from: c, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata */
        private final String msgId;

        /* renamed from: b, reason: from kotlin metadata */
        private final JSONObject params;

        @Metadata(m29323d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, m29324d2 = {"Lcom/ironsource/sdk/controller/l$a$a;", "", "", "jsonStr", "Lcom/ironsource/sdk/controller/l$a;", "a", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
        /* renamed from: com.ironsource.sdk.controller.l$a$a, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            /* renamed from: a */
            public final a m23395a(String jsonStr) throws JSONException {
                Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
                JSONObject jSONObject = new JSONObject(jsonStr);
                String id = jSONObject.getString(b.MSG_ID);
                JSONObject optJSONObject = jSONObject.optJSONObject("params");
                Intrinsics.checkNotNullExpressionValue(id, "id");
                return new a(id, optJSONObject);
            }
        }

        public a(String msgId, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(msgId, "msgId");
            this.msgId = msgId;
            this.params = jSONObject;
        }

        /* renamed from: a */
        public static /* synthetic */ a m23388a(a aVar, String str, JSONObject jSONObject, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = aVar.msgId;
            }
            if ((i2 & 2) != 0) {
                jSONObject = aVar.params;
            }
            return aVar.m23390a(str, jSONObject);
        }

        @JvmStatic
        /* renamed from: a */
        public static final a m23389a(String str) throws JSONException {
            return INSTANCE.m23395a(str);
        }

        /* renamed from: a */
        public final a m23390a(String msgId, JSONObject params) {
            Intrinsics.checkNotNullParameter(msgId, "msgId");
            return new a(msgId, params);
        }

        /* renamed from: a, reason: from getter */
        public final String getMsgId() {
            return this.msgId;
        }

        /* renamed from: b, reason: from getter */
        public final JSONObject getParams() {
            return this.params;
        }

        /* renamed from: c */
        public final String m23393c() {
            return this.msgId;
        }

        /* renamed from: d */
        public final JSONObject m23394d() {
            return this.params;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.areEqual(this.msgId, aVar.msgId) && Intrinsics.areEqual(this.params, aVar.params);
        }

        public int hashCode() {
            int hashCode = this.msgId.hashCode() * 31;
            JSONObject jSONObject = this.params;
            return hashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
        }

        public String toString() {
            return "CallbackToNative(msgId=" + this.msgId + ", params=" + this.params + ')';
        }
    }

    @Metadata(m29323d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004¨\u0006\u0012"}, m29324d2 = {"Lcom/ironsource/sdk/controller/l$b;", "", "", "b", "Ljava/lang/String;", "MSG_ID", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "AD_ID", "d", "PARAMS", "e", "SUCCESS", C7354f.f19060a, "REASON", "g", "COMMAND", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.sdk.controller.l$b */
    public static final class b {

        /* renamed from: a */
        public static final b f18158a = new b();

        /* renamed from: b, reason: from kotlin metadata */
        public static final String MSG_ID = "msgId";

        /* renamed from: c, reason: from kotlin metadata */
        public static final String AD_ID = "adId";

        /* renamed from: d, reason: from kotlin metadata */
        public static final String PARAMS = "params";

        /* renamed from: e, reason: from kotlin metadata */
        public static final String SUCCESS = "success";

        /* renamed from: f, reason: from kotlin metadata */
        public static final String REASON = "reason";

        /* renamed from: g, reason: from kotlin metadata */
        public static final String COMMAND = "command";

        private b() {
        }
    }

    @Metadata(m29323d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0013\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\t\u0010\t\u001a\u00020\u0002HÆ\u0003J\t\u0010\n\u001a\u00020\u0002HÆ\u0003J\t\u0010\f\u001a\u00020\u000bHÆ\u0003J'\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000bHÆ\u0001J\t\u0010\u0010\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u001a\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\t\u0010\u0019¨\u0006\u001d"}, m29324d2 = {"Lcom/ironsource/sdk/controller/l$c;", "", "", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "other", "", "equals", "", "hashCode", "a", "b", "Lorg/json/JSONObject;", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, b.AD_ID, b.COMMAND, "params", "toString", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "e", "Lorg/json/JSONObject;", "g", "()Lorg/json/JSONObject;", C7354f.f19060a, "(Ljava/lang/String;)V", b.MSG_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.sdk.controller.l$c */
    public static final /* data */ class c {

        /* renamed from: a, reason: from kotlin metadata */
        private final String adId;

        /* renamed from: b, reason: from kotlin metadata */
        private final String command;

        /* renamed from: c, reason: from kotlin metadata */
        private final JSONObject params;

        /* renamed from: d, reason: from kotlin metadata */
        private String msgId;

        public c(String adId, String command, JSONObject params) {
            Intrinsics.checkNotNullParameter(adId, "adId");
            Intrinsics.checkNotNullParameter(command, "command");
            Intrinsics.checkNotNullParameter(params, "params");
            this.adId = adId;
            this.command = command;
            this.params = params;
            String uuid = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(uuid, "randomUUID().toString()");
            this.msgId = uuid;
        }

        /* renamed from: a */
        public static /* synthetic */ c m23396a(c cVar, String str, String str2, JSONObject jSONObject, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = cVar.adId;
            }
            if ((i2 & 2) != 0) {
                str2 = cVar.command;
            }
            if ((i2 & 4) != 0) {
                jSONObject = cVar.params;
            }
            return cVar.m23397a(str, str2, jSONObject);
        }

        /* renamed from: a */
        public final c m23397a(String adId, String command, JSONObject params) {
            Intrinsics.checkNotNullParameter(adId, "adId");
            Intrinsics.checkNotNullParameter(command, "command");
            Intrinsics.checkNotNullParameter(params, "params");
            return new c(adId, command, params);
        }

        /* renamed from: a, reason: from getter */
        public final String getAdId() {
            return this.adId;
        }

        /* renamed from: a */
        public final void m23399a(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.msgId = str;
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
        public final String m23402d() {
            return this.adId;
        }

        /* renamed from: e */
        public final String m23403e() {
            return this.command;
        }

        public boolean equals(Object other) {
            c cVar = other instanceof c ? (c) other : null;
            if (cVar == null) {
                return false;
            }
            if (this == cVar) {
                return true;
            }
            return Intrinsics.areEqual(this.msgId, cVar.msgId) && Intrinsics.areEqual(this.adId, cVar.adId) && Intrinsics.areEqual(this.command, cVar.command) && Intrinsics.areEqual(this.params.toString(), cVar.params.toString());
        }

        /* renamed from: f, reason: from getter */
        public final String getMsgId() {
            return this.msgId;
        }

        /* renamed from: g */
        public final JSONObject m23405g() {
            return this.params;
        }

        /* renamed from: h */
        public final String m23406h() {
            String jSONObject = new JSONObject().put(b.MSG_ID, this.msgId).put(b.AD_ID, this.adId).put("params", this.params).toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject, "JSONObject()\n\t\t\t\t.put(Co…, params)\n\t\t\t\t.toString()");
            return jSONObject;
        }

        public int hashCode() {
            return super.hashCode();
        }

        public String toString() {
            return "MessageToController(adId=" + this.adId + ", command=" + this.command + ", params=" + this.params + ')';
        }
    }
}
