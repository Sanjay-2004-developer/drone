package com.ironsource.sdk.nativeAd;

import android.app.Activity;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.C7098p;
import com.ironsource.sdk.Events.C7172a;
import com.ironsource.sdk.Events.C7174c;
import com.ironsource.sdk.Events.C7179h;
import com.ironsource.sdk.Events.InterfaceC7173b;
import com.ironsource.sdk.IronSourceNetwork;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.ironsource.sdk.controller.C7226k;
import com.ironsource.sdk.data.C7246d;
import com.ironsource.sdk.data.C7249g;
import com.ironsource.sdk.nativeAd.C7267f;
import com.ironsource.sdk.nativeAd.InterfaceC7266e;
import com.ironsource.sdk.nativeAd.InterfaceC7269h;
import com.mbridge.msdk.p312c.C7354f;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t*\u0002\u0006\t\u0018\u0000 42\u00020\u0001:\u0001\u0011B#\b\u0000\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u001b\u001a\u00020\u0018\u0012\u0006\u0010\u001e\u001a\u00020\u001c¢\u0006\u0004\b2\u00103J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR(\u0010$\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0019\u0010#R(\u0010'\u001a\u0004\u0018\u00010\u00152\b\u0010 \u001a\u0004\u0018\u00010\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b%\u0010&R(\u0010)\u001a\u0004\u0018\u00010\u00152\b\u0010 \u001a\u0004\u0018\u00010\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b(\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010*R$\u00100\u001a\u0004\u0018\u00010,8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010-\u001a\u0004\b\u0011\u0010.\"\u0004\b\u0011\u0010/R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u00101¨\u00065"}, m29324d2 = {"Lcom/ironsource/sdk/nativeAd/a;", "Lcom/ironsource/sdk/nativeAd/e;", "Lcom/ironsource/sdk/Events/a;", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "", "i", "com/ironsource/sdk/nativeAd/a$b", "e", "()Lcom/ironsource/sdk/nativeAd/a$b;", "com/ironsource/sdk/nativeAd/a$c", C7354f.f19060a, "()Lcom/ironsource/sdk/nativeAd/a$c;", "Landroid/app/Activity;", "activity", "Lorg/json/JSONObject;", "loadParams", "", "a", "Lcom/ironsource/sdk/nativeAd/f;", "viewHolder", "destroy", "", "Ljava/lang/String;", "id", "Lcom/ironsource/sdk/nativeAd/h;", "b", "Lcom/ironsource/sdk/nativeAd/h;", "controller", "Lcom/ironsource/sdk/Events/b;", "Lcom/ironsource/sdk/Events/b;", "eventTracker", "Lcom/ironsource/sdk/nativeAd/c;", "<set-?>", "d", "Lcom/ironsource/sdk/nativeAd/c;", "()Lcom/ironsource/sdk/nativeAd/c;", C7098p.f16386p, "g", "()Ljava/lang/String;", "demandSourceName", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "isBidding", "Ljava/lang/Long;", "startTime", "Lcom/ironsource/sdk/nativeAd/e$a;", "Lcom/ironsource/sdk/nativeAd/e$a;", "()Lcom/ironsource/sdk/nativeAd/e$a;", "(Lcom/ironsource/sdk/nativeAd/e$a;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/ironsource/sdk/nativeAd/f;", "<init>", "(Ljava/lang/String;Lcom/ironsource/sdk/nativeAd/h;Lcom/ironsource/sdk/Events/b;)V", "j", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.sdk.nativeAd.a */
/* loaded from: classes3.dex */
public final class C7262a implements InterfaceC7266e {

    /* renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    private final String id;

    /* renamed from: b, reason: from kotlin metadata */
    private final InterfaceC7269h controller;

    /* renamed from: c, reason: from kotlin metadata */
    private final InterfaceC7173b eventTracker;

    /* renamed from: d, reason: from kotlin metadata */
    private C7264c adData;

    /* renamed from: e, reason: from kotlin metadata */
    private String demandSourceName;

    /* renamed from: f, reason: from kotlin metadata */
    private String isBidding;

    /* renamed from: g, reason: from kotlin metadata */
    private Long startTime;

    /* renamed from: h, reason: from kotlin metadata */
    private InterfaceC7266e.a listener;

    /* renamed from: i, reason: from kotlin metadata */
    private C7267f viewHolder;

    @Metadata(m29323d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u0006"}, m29324d2 = {"Lcom/ironsource/sdk/nativeAd/a$a;", "", "Lcom/ironsource/sdk/nativeAd/a;", "a", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.sdk.nativeAd.a$a, reason: from kotlin metadata */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final C7262a m23595a() {
            String uuid = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(uuid, "randomUUID().toString()");
            C7226k controllerManager = IronSourceNetwork.getControllerManager();
            Intrinsics.checkNotNullExpressionValue(controllerManager, "controllerManager");
            return new C7262a(uuid, new C7268g(uuid, controllerManager, null, null, 12, null), new C7174c());
        }
    }

    @Metadata(m29323d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\t"}, m29324d2 = {"com/ironsource/sdk/nativeAd/a$b", "Lcom/ironsource/sdk/nativeAd/h$a;", "Lcom/ironsource/sdk/nativeAd/c;", C7098p.f16386p, "", "a", "", "reason", "b", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.sdk.nativeAd.a$b */
    public static final class b implements InterfaceC7269h.a {
        b() {
        }

        @Override // com.ironsource.sdk.nativeAd.InterfaceC7269h.a
        /* renamed from: a */
        public void mo23596a() {
            InterfaceC7266e.a listener = C7262a.this.getListener();
            if (listener != null) {
                listener.onNativeAdShown();
            }
        }

        @Override // com.ironsource.sdk.nativeAd.InterfaceC7269h.a
        /* renamed from: a */
        public void mo23597a(C7264c adData) {
            Intrinsics.checkNotNullParameter(adData, "adData");
            C7262a.this.adData = adData;
            InterfaceC7173b interfaceC7173b = C7262a.this.eventTracker;
            C7179h.a loadAdSuccess = C7179h.f17176l;
            Intrinsics.checkNotNullExpressionValue(loadAdSuccess, "loadAdSuccess");
            HashMap<String, Object> m22877a = C7262a.this.m23582c().m22877a();
            Intrinsics.checkNotNullExpressionValue(m22877a, "baseEventParams().data");
            interfaceC7173b.mo22878a(loadAdSuccess, m22877a);
            InterfaceC7266e.a listener = C7262a.this.getListener();
            if (listener != null) {
                listener.onNativeAdLoadSuccess(adData);
            }
        }

        @Override // com.ironsource.sdk.nativeAd.InterfaceC7269h.a
        /* renamed from: a */
        public void mo23598a(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            C7172a m22876a = C7262a.this.m23582c().m22876a(C7199b.f17749z, reason);
            InterfaceC7173b interfaceC7173b = C7262a.this.eventTracker;
            C7179h.a loadAdFailed = C7179h.f17171g;
            Intrinsics.checkNotNullExpressionValue(loadAdFailed, "loadAdFailed");
            HashMap<String, Object> m22877a = m22876a.m22877a();
            Intrinsics.checkNotNullExpressionValue(m22877a, "eventParams.data");
            interfaceC7173b.mo22878a(loadAdFailed, m22877a);
            InterfaceC7266e.a listener = C7262a.this.getListener();
            if (listener != null) {
                listener.onNativeAdLoadFailed(reason);
            }
        }

        @Override // com.ironsource.sdk.nativeAd.InterfaceC7269h.a
        /* renamed from: b */
        public void mo23599b() {
            InterfaceC7266e.a listener = C7262a.this.getListener();
            if (listener != null) {
                listener.onNativeAdClicked();
            }
        }
    }

    @Metadata(m29323d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\b"}, m29324d2 = {"com/ironsource/sdk/nativeAd/a$c", "Lcom/ironsource/sdk/nativeAd/f$a;", "Lcom/ironsource/sdk/nativeAd/f$b;", "viewName", "", "a", "Lcom/ironsource/sdk/data/g;", "viewVisibilityParams", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.sdk.nativeAd.a$c */
    public static final class c implements C7267f.a {

        @Metadata(m29325k = 3, m29326mv = {1, 8, 0}, m29328xi = 48)
        /* renamed from: com.ironsource.sdk.nativeAd.a$c$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f18437a;

            static {
                int[] iArr = new int[C7267f.b.values().length];
                try {
                    iArr[C7267f.b.PrivacyIcon.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f18437a = iArr;
            }
        }

        c() {
        }

        @Override // com.ironsource.sdk.nativeAd.C7267f.a
        /* renamed from: a */
        public void mo23600a(C7249g viewVisibilityParams) {
            Intrinsics.checkNotNullParameter(viewVisibilityParams, "viewVisibilityParams");
            C7262a.this.controller.mo23696a(viewVisibilityParams);
        }

        @Override // com.ironsource.sdk.nativeAd.C7267f.a
        /* renamed from: a */
        public void mo23601a(C7267f.b viewName) {
            Intrinsics.checkNotNullParameter(viewName, "viewName");
            if (a.f18437a[viewName.ordinal()] == 1) {
                C7262a.this.controller.mo23700b();
                return;
            }
            JSONObject clickParams = new JSONObject().put("viewName", viewName.getValue());
            InterfaceC7269h interfaceC7269h = C7262a.this.controller;
            Intrinsics.checkNotNullExpressionValue(clickParams, "clickParams");
            interfaceC7269h.mo23699a(clickParams);
        }
    }

    public C7262a(String id, InterfaceC7269h controller, InterfaceC7173b eventTracker) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        this.id = id;
        this.controller = controller;
        this.eventTracker = eventTracker;
        controller.mo23698a(m23585e());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C7262a(java.lang.String r1, com.ironsource.sdk.nativeAd.InterfaceC7269h r2, com.ironsource.sdk.Events.InterfaceC7173b r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
        /*
            r0 = this;
            r4 = r4 & 1
            if (r4 == 0) goto L11
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r1 = r1.toString()
            java.lang.String r4 = "randomUUID().toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
        L11:
            r0.<init>(r1, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.nativeAd.C7262a.<init>(java.lang.String, com.ironsource.sdk.nativeAd.h, com.ironsource.sdk.Events.b, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final C7172a m23582c() {
        C7172a m22876a = new C7172a().m22876a(C7199b.f17746w, this.isBidding).m22876a(C7199b.f17744u, this.demandSourceName).m22876a(C7199b.f17745v, C7246d.e.NativeAd.toString()).m22876a(C7199b.f17711G, Long.valueOf(m23587i()));
        Intrinsics.checkNotNullExpressionValue(m22876a, "ISNEventParams()\n\t\t\t.add…CUSTOM_C, loadDuration())");
        return m22876a;
    }

    @JvmStatic
    /* renamed from: d */
    public static final C7262a m23584d() {
        return INSTANCE.m23595a();
    }

    /* renamed from: e */
    private final b m23585e() {
        return new b();
    }

    /* renamed from: f */
    private final c m23586f() {
        return new c();
    }

    /* renamed from: i */
    private final long m23587i() {
        Long l2 = this.startTime;
        if (l2 == null) {
            return -1L;
        }
        return Calendar.getInstance().getTimeInMillis() - l2.longValue();
    }

    @Override // com.ironsource.sdk.nativeAd.InterfaceC7266e
    /* renamed from: a, reason: from getter */
    public InterfaceC7266e.a getListener() {
        return this.listener;
    }

    @Override // com.ironsource.sdk.nativeAd.InterfaceC7266e
    /* renamed from: a */
    public void mo23589a(Activity activity, JSONObject loadParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(loadParams, "loadParams");
        this.startTime = Long.valueOf(Calendar.getInstance().getTimeInMillis());
        this.demandSourceName = loadParams.optString("demandSourceName");
        this.isBidding = loadParams.optString("inAppBidding");
        InterfaceC7173b interfaceC7173b = this.eventTracker;
        C7179h.a loadAd = C7179h.f17170f;
        Intrinsics.checkNotNullExpressionValue(loadAd, "loadAd");
        HashMap<String, Object> m22877a = m23582c().m22877a();
        Intrinsics.checkNotNullExpressionValue(m22877a, "baseEventParams().data");
        interfaceC7173b.mo22878a(loadAd, m22877a);
        JSONObject jSONObject = new JSONObject(loadParams.toString());
        jSONObject.put(C7198a.h.f17632y0, String.valueOf(this.startTime));
        this.controller.mo23695a(activity, jSONObject);
    }

    @Override // com.ironsource.sdk.nativeAd.InterfaceC7266e
    /* renamed from: a */
    public void mo23590a(InterfaceC7266e.a aVar) {
        this.listener = aVar;
    }

    @Override // com.ironsource.sdk.nativeAd.InterfaceC7266e
    /* renamed from: a */
    public void mo23591a(C7267f viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap<String, Object> m22877a = m23582c().m22877a();
        Intrinsics.checkNotNullExpressionValue(m22877a, "baseEventParams().data");
        linkedHashMap.putAll(m22877a);
        String jSONObject = viewHolder.m23678t().toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject, "viewHolder.viewsStatus().toString()");
        linkedHashMap.put(C7199b.f17747x, jSONObject);
        InterfaceC7173b interfaceC7173b = this.eventTracker;
        C7179h.a registerAd = C7179h.f17178n;
        Intrinsics.checkNotNullExpressionValue(registerAd, "registerAd");
        interfaceC7173b.mo22878a(registerAd, linkedHashMap);
        this.viewHolder = viewHolder;
        viewHolder.m23655a(m23586f());
        this.controller.mo23697a(viewHolder);
    }

    @Override // com.ironsource.sdk.nativeAd.InterfaceC7266e
    /* renamed from: b, reason: from getter */
    public C7264c getAdData() {
        return this.adData;
    }

    @Override // com.ironsource.sdk.nativeAd.InterfaceC7266e
    public void destroy() {
        C7267f c7267f = this.viewHolder;
        if (c7267f != null) {
            c7267f.m23655a((C7267f.a) null);
        }
        this.controller.destroy();
    }

    /* renamed from: g, reason: from getter */
    public final String getDemandSourceName() {
        return this.demandSourceName;
    }

    /* renamed from: h, reason: from getter */
    public final String getIsBidding() {
        return this.isBidding;
    }
}
