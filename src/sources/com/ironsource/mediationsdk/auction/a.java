package com.ironsource.mediationsdk.auction;

import com.ironsource.mediationsdk.demandOnly.z;
import com.ironsource.mediationsdk.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0005J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/ironsource/mediationsdk/auction/a;", "", "", "instanceId", "Lcom/ironsource/mediationsdk/demandOnly/z;", "a", "mediationsdk_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public interface a {

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/ironsource/mediationsdk/auction/a$a;", "Lcom/ironsource/mediationsdk/auction/a;", "", "instanceId", "Lcom/ironsource/mediationsdk/demandOnly/z;", "a", "Lorg/json/JSONObject;", "Lorg/json/JSONObject;", g.f9777j, "<init>", "(Lorg/json/JSONObject;)V", "mediationsdk_release"}, k = 1, mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.auction.a$a, reason: collision with other inner class name */
    public static final class C0225a implements a {

        /* renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final JSONObject instances;

        /* JADX WARN: Multi-variable type inference failed */
        public C0225a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public C0225a(JSONObject jSONObject) {
            this.instances = jSONObject;
        }

        public /* synthetic */ C0225a(JSONObject jSONObject, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? new JSONObject() : jSONObject);
        }

        @Override // com.ironsource.mediationsdk.auction.a
        public z a(String instanceId) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            JSONObject jSONObject = this.instances;
            JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject(instanceId) : null;
            String optString = optJSONObject != null ? optJSONObject.optString("plumbus") : null;
            return optString != null ? new z.a(optString) : new z.b();
        }
    }

    z a(String instanceId);
}
