package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.eventsmodule.C6924b;
import com.ironsource.eventsmodule.InterfaceC6927e;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.C7198a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0007\bJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\t"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/h;", "", "", "eventId", "", "instanceId", "", "a", "b", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.demandOnly.h */
/* loaded from: classes3.dex */
public interface InterfaceC7008h {

    @Metadata(m29323d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0001J\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0007R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\b¨\u0006\r"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/h$a;", "", "", C7198a.h.f17580W, "value", "", "a", "", "Ljava/util/Map;", "data", "providerName", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.demandOnly.h$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        private final Map<String, Object> data;

        public a(String providerName) {
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            this.data = MapsKt.mutableMapOf(TuplesKt.m29331to(IronSourceConstants.EVENTS_PROVIDER, providerName), TuplesKt.m29331to("isDemandOnly", 1));
        }

        /* renamed from: a */
        public final Map<String, Object> m21300a() {
            return MapsKt.toMutableMap(this.data);
        }

        /* renamed from: a */
        public final void m21301a(String key, Object value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.data.put(key, value);
        }
    }

    @Metadata(m29323d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/h$b;", "Lcom/ironsource/mediationsdk/demandOnly/h;", "", "eventId", "", "instanceId", "", "a", "Lcom/ironsource/eventsmodule/e;", "Lcom/ironsource/eventsmodule/e;", "eventManager", "Lcom/ironsource/mediationsdk/demandOnly/h$a;", "b", "Lcom/ironsource/mediationsdk/demandOnly/h$a;", "eventBaseData", "<init>", "(Lcom/ironsource/eventsmodule/e;Lcom/ironsource/mediationsdk/demandOnly/h$a;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.demandOnly.h$b */
    public static final class b implements InterfaceC7008h {

        /* renamed from: a, reason: from kotlin metadata */
        private final InterfaceC6927e eventManager;

        /* renamed from: b, reason: from kotlin metadata */
        private final a eventBaseData;

        public b(InterfaceC6927e eventManager, a eventBaseData) {
            Intrinsics.checkNotNullParameter(eventManager, "eventManager");
            Intrinsics.checkNotNullParameter(eventBaseData, "eventBaseData");
            this.eventManager = eventManager;
            this.eventBaseData = eventBaseData;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7008h
        /* renamed from: a */
        public void mo21299a(int eventId, String instanceId) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            Map<String, Object> m21300a = this.eventBaseData.m21300a();
            m21300a.put(IronSourceConstants.EVENTS_SUB_PROVIDER_ID, instanceId);
            this.eventManager.mo20696a(new C6924b(eventId, new JSONObject(MapsKt.toMap(m21300a))));
        }
    }

    /* renamed from: a */
    void mo21299a(int eventId, String instanceId);
}
