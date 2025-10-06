package com.ironsource.sdk.nativeAd;

import android.app.Activity;
import androidx.core.app.NotificationCompat;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.C7098p;
import com.ironsource.mediationsdk.utils.C7152n;
import com.ironsource.sdk.WPAD.InterfaceC7185a;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.controller.C7226k;
import com.ironsource.sdk.controller.C7237v;
import com.ironsource.sdk.controller.InterfaceC7227l;
import com.ironsource.sdk.controller.InterfaceC7233r;
import com.ironsource.sdk.data.C7249g;
import com.ironsource.sdk.nativeAd.C7264c;
import com.ironsource.sdk.nativeAd.InterfaceC7269h;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.loaders.InterfaceC7299d;
import com.mbridge.msdk.p312c.C7354f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0007B+\u0012\u0006\u0010\u001c\u001a\u00020\u001a\u0012\u0006\u0010\u001f\u001a\u00020\u001d\u0012\b\b\u0002\u0010\"\u001a\u00020 \u0012\b\b\u0002\u0010%\u001a\u00020#¢\u0006\u0004\b/\u00100J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\fH\u0016J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\u0006H\u0016R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010$R\u001c\u0010(\u001a\n &*\u0004\u0018\u00010\u001a0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001bR$\u0010.\u001a\u0004\u0018\u00010)8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b\u0007\u0010,\"\u0004\b\u0007\u0010-¨\u00061"}, m29324d2 = {"Lcom/ironsource/sdk/nativeAd/g;", "Lcom/ironsource/sdk/nativeAd/h;", "Landroid/app/Activity;", "activity", "Lcom/ironsource/sdk/controller/l$a;", C7152n.f16851Y1, "", "a", "Lcom/ironsource/sdk/nativeAd/c$b;", "report", "Lcom/ironsource/sdk/nativeAd/c;", C7098p.f16386p, "Lorg/json/JSONObject;", "d", "b", "Lcom/ironsource/sdk/controller/r$b;", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "Lcom/ironsource/sdk/controller/v;", NotificationCompat.CATEGORY_MESSAGE, "loadParams", "destroy", "Lcom/ironsource/sdk/nativeAd/f;", "viewHolder", "Lcom/ironsource/sdk/data/g;", "viewVisibilityParams", "clickParams", "", "Ljava/lang/String;", "id", "Lcom/ironsource/sdk/controller/k;", "Lcom/ironsource/sdk/controller/k;", "controllerManager", "Lcom/ironsource/sdk/utils/loaders/d;", "Lcom/ironsource/sdk/utils/loaders/d;", "imageLoader", "Lcom/ironsource/sdk/WPAD/a;", "Lcom/ironsource/sdk/WPAD/a;", "adViewManagement", "kotlin.jvm.PlatformType", "e", "logTag", "Lcom/ironsource/sdk/nativeAd/h$a;", C7354f.f19060a, "Lcom/ironsource/sdk/nativeAd/h$a;", "()Lcom/ironsource/sdk/nativeAd/h$a;", "(Lcom/ironsource/sdk/nativeAd/h$a;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Ljava/lang/String;Lcom/ironsource/sdk/controller/k;Lcom/ironsource/sdk/utils/loaders/d;Lcom/ironsource/sdk/WPAD/a;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.sdk.nativeAd.g */
/* loaded from: classes3.dex */
public final class C7268g implements InterfaceC7269h {

    /* renamed from: a, reason: from kotlin metadata */
    private final String id;

    /* renamed from: b, reason: from kotlin metadata */
    private final C7226k controllerManager;

    /* renamed from: c, reason: from kotlin metadata */
    private final InterfaceC7299d imageLoader;

    /* renamed from: d, reason: from kotlin metadata */
    private final InterfaceC7185a adViewManagement;

    /* renamed from: e, reason: from kotlin metadata */
    private final String logTag;

    /* renamed from: f, reason: from kotlin metadata */
    private InterfaceC7269h.a listener;

    @Metadata(m29323d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004¨\u0006\u0014"}, m29324d2 = {"Lcom/ironsource/sdk/nativeAd/g$a;", "", "", "b", "Ljava/lang/String;", "LOAD", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "LOAD_REPORT", "d", "REGISTER", "e", "CLICK", C7354f.f19060a, "PRIVACY_CLICK", "g", "VISIBILITY_CHANGED", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "DESTROY", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.sdk.nativeAd.g$a */
    public static final class a {

        /* renamed from: a */
        public static final a f18482a = new a();

        /* renamed from: b, reason: from kotlin metadata */
        public static final String LOAD = "nativeAd.load";

        /* renamed from: c, reason: from kotlin metadata */
        public static final String LOAD_REPORT = "nativeAd.loadReport";

        /* renamed from: d, reason: from kotlin metadata */
        public static final String REGISTER = "nativeAd.register";

        /* renamed from: e, reason: from kotlin metadata */
        public static final String CLICK = "nativeAd.click";

        /* renamed from: f, reason: from kotlin metadata */
        public static final String PRIVACY_CLICK = "nativeAd.privacyClick";

        /* renamed from: g, reason: from kotlin metadata */
        public static final String VISIBILITY_CHANGED = "nativeAd.visibilityChanged";

        /* renamed from: h, reason: from kotlin metadata */
        public static final String DESTROY = "nativeAd.destroy";

        private a() {
        }
    }

    public C7268g(String id, C7226k controllerManager, InterfaceC7299d imageLoader, InterfaceC7185a adViewManagement) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(controllerManager, "controllerManager");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(adViewManagement, "adViewManagement");
        this.id = id;
        this.controllerManager = controllerManager;
        this.imageLoader = imageLoader;
        this.adViewManagement = adViewManagement;
        this.logTag = "g";
        controllerManager.m23383a(id, m23692c());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C7268g(java.lang.String r2, com.ironsource.sdk.controller.C7226k r3, com.ironsource.sdk.utils.loaders.InterfaceC7299d r4, com.ironsource.sdk.WPAD.InterfaceC7185a r5, int r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
        /*
            r1 = this;
            r7 = r6 & 4
            if (r7 == 0) goto Lb
            com.ironsource.sdk.utils.loaders.c r4 = new com.ironsource.sdk.utils.loaders.c
            r7 = 1
            r0 = 0
            r4.<init>(r0, r7, r0)
        Lb:
            r6 = r6 & 8
            if (r6 == 0) goto L18
            com.ironsource.sdk.WPAD.e r5 = com.ironsource.sdk.WPAD.C7189e.m22964a()
            java.lang.String r6 = "getInstance()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
        L18:
            r1.<init>(r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.nativeAd.C7268g.<init>(java.lang.String, com.ironsource.sdk.controller.k, com.ironsource.sdk.utils.loaders.d, com.ironsource.sdk.WPAD.a, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* renamed from: a */
    private final void m23681a(Activity activity, InterfaceC7227l.a response) {
        if (response.m23394d() == null) {
            InterfaceC7269h.a listener = getListener();
            if (listener != null) {
                listener.mo23598a("failed to load native ad: missing params");
                return;
            }
            return;
        }
        if (response.m23394d().optBoolean("success", false)) {
            C7264c.b m23622a = new C7264c.a(this.imageLoader, this.adViewManagement).m23622a(activity, response.m23394d());
            m23684a(m23622a, m23622a.getData().m23636h());
            return;
        }
        String reason = response.m23394d().optString("reason", "failed to load native ad: unexpected error");
        InterfaceC7269h.a listener2 = getListener();
        if (listener2 != null) {
            Intrinsics.checkNotNullExpressionValue(reason, "reason");
            listener2.mo23598a(reason);
        }
    }

    /* renamed from: a */
    private final void m23682a(InterfaceC7227l.a response) {
        if (response.m23394d() == null) {
            Logger.m23808i(this.logTag, "failed to handle click on native ad: missing params");
            return;
        }
        if (response.m23394d().optBoolean("success", false)) {
            InterfaceC7269h.a listener = getListener();
            if (listener != null) {
                listener.mo23599b();
                return;
            }
            return;
        }
        String optString = response.m23394d().optString("reason", "unexpected error");
        Logger.m23808i(this.logTag, "failed to handle click on native ad: " + optString);
    }

    /* renamed from: a */
    private final void m23683a(C7237v msg) {
        if (msg.m23451f() == null) {
            Logger.m23808i(this.logTag, "failed to handle click on native ad: missing params");
            return;
        }
        if (msg.m23451f().optBoolean("success", false)) {
            InterfaceC7269h.a listener = getListener();
            if (listener != null) {
                listener.mo23599b();
                return;
            }
            return;
        }
        String optString = msg.m23451f().optString("reason", "unexpected error");
        Logger.m23808i(this.logTag, "failed to handle click on native ad: " + optString);
    }

    /* renamed from: a */
    private final void m23684a(C7264c.b report, final C7264c adData) {
        this.controllerManager.mo23240a(new InterfaceC7227l.c(this.id, "nativeAd.loadReport." + this.id, report.m23626b()), new InterfaceC7233r.a() { // from class: com.ironsource.sdk.nativeAd.g$$ExternalSyntheticLambda2
            @Override // com.ironsource.sdk.controller.InterfaceC7233r.a
            /* renamed from: a */
            public final void mo23386a(InterfaceC7227l.a aVar) {
                C7268g.m23689a(C7268g.this, adData, aVar);
            }
        });
    }

    /* renamed from: a */
    private final void m23685a(C7264c adData, InterfaceC7227l.a response) {
        if (response.m23394d() == null) {
            InterfaceC7269h.a listener = getListener();
            if (listener != null) {
                listener.mo23598a("failed to load native ad: missing report params");
                return;
            }
            return;
        }
        if (response.m23394d().optBoolean("success", false)) {
            InterfaceC7269h.a listener2 = getListener();
            if (listener2 != null) {
                listener2.mo23597a(adData);
                return;
            }
            return;
        }
        String reason = response.m23394d().optString("reason", "failed to load native ad: unexpected error");
        InterfaceC7269h.a listener3 = getListener();
        if (listener3 != null) {
            Intrinsics.checkNotNullExpressionValue(reason, "reason");
            listener3.mo23598a(reason);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23686a(C7268g this$0, Activity activity, InterfaceC7227l.a it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.m23681a(activity, it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23687a(C7268g this$0, InterfaceC7227l.a it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.m23682a(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23688a(C7268g this$0, C7237v msg) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (Intrinsics.areEqual(msg.m23450e(), a.CLICK)) {
            this$0.m23683a(msg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23689a(C7268g this$0, C7264c adData, InterfaceC7227l.a it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adData, "$adData");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.m23685a(adData, it);
    }

    /* renamed from: b */
    private final void m23690b(InterfaceC7227l.a response) {
        if (response.m23394d() == null) {
            Logger.m23808i(this.logTag, "failed to handle show on native ad: missing params");
            return;
        }
        if (response.m23394d().optBoolean("success", false)) {
            InterfaceC7269h.a listener = getListener();
            if (listener != null) {
                listener.mo23596a();
                return;
            }
            return;
        }
        String optString = response.m23394d().optString("reason", "unexpected error");
        Logger.m23808i(this.logTag, "failed to handle show on native ad: " + optString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m23691b(C7268g this$0, InterfaceC7227l.a it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.m23690b(it);
    }

    /* renamed from: c */
    private final InterfaceC7233r.b m23692c() {
        return new InterfaceC7233r.b() { // from class: com.ironsource.sdk.nativeAd.g$$ExternalSyntheticLambda1
            @Override // com.ironsource.sdk.controller.InterfaceC7233r.b
            /* renamed from: a */
            public final void mo23387a(C7237v c7237v) {
                C7268g.m23688a(C7268g.this, c7237v);
            }
        };
    }

    /* renamed from: d */
    private final JSONObject m23693d() {
        JSONObject put = new JSONObject().put(InterfaceC7227l.b.COMMAND, a.CLICK).put("sdkCallback", C7198a.g.f17510Z);
        Intrinsics.checkNotNullExpressionValue(put, "JSONObject()\n\t\t\t.put(Con…hods.ON_RECEIVED_MESSAGE)");
        return put;
    }

    @Override // com.ironsource.sdk.nativeAd.InterfaceC7269h
    /* renamed from: a, reason: from getter */
    public InterfaceC7269h.a getListener() {
        return this.listener;
    }

    @Override // com.ironsource.sdk.nativeAd.InterfaceC7269h
    /* renamed from: a */
    public void mo23695a(final Activity activity, JSONObject loadParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(loadParams, "loadParams");
        this.controllerManager.mo23236a(activity);
        this.controllerManager.mo23240a(new InterfaceC7227l.c(this.id, a.LOAD, loadParams), new InterfaceC7233r.a() { // from class: com.ironsource.sdk.nativeAd.g$$ExternalSyntheticLambda0
            @Override // com.ironsource.sdk.controller.InterfaceC7233r.a
            /* renamed from: a */
            public final void mo23386a(InterfaceC7227l.a aVar) {
                C7268g.m23686a(C7268g.this, activity, aVar);
            }
        });
    }

    @Override // com.ironsource.sdk.nativeAd.InterfaceC7269h
    /* renamed from: a */
    public void mo23696a(C7249g viewVisibilityParams) {
        Intrinsics.checkNotNullParameter(viewVisibilityParams, "viewVisibilityParams");
        this.controllerManager.mo23240a(new InterfaceC7227l.c(this.id, a.VISIBILITY_CHANGED, viewVisibilityParams.m23550g()), new InterfaceC7233r.a() { // from class: com.ironsource.sdk.nativeAd.g$$ExternalSyntheticLambda4
            @Override // com.ironsource.sdk.controller.InterfaceC7233r.a
            /* renamed from: a */
            public final void mo23386a(InterfaceC7227l.a aVar) {
                C7268g.m23691b(C7268g.this, aVar);
            }
        });
    }

    @Override // com.ironsource.sdk.nativeAd.InterfaceC7269h
    /* renamed from: a */
    public void mo23697a(C7267f viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        JSONObject params = new JSONObject().put("assetViews", viewHolder.m23678t()).put("adViewClickCommand", m23693d());
        String str = this.id;
        Intrinsics.checkNotNullExpressionValue(params, "params");
        this.controllerManager.mo23240a(new InterfaceC7227l.c(str, a.REGISTER, params), (InterfaceC7233r.a) null);
    }

    @Override // com.ironsource.sdk.nativeAd.InterfaceC7269h
    /* renamed from: a */
    public void mo23698a(InterfaceC7269h.a aVar) {
        this.listener = aVar;
    }

    @Override // com.ironsource.sdk.nativeAd.InterfaceC7269h
    /* renamed from: a */
    public void mo23699a(JSONObject clickParams) {
        Intrinsics.checkNotNullParameter(clickParams, "clickParams");
        this.controllerManager.mo23240a(new InterfaceC7227l.c(this.id, a.CLICK, clickParams), new InterfaceC7233r.a() { // from class: com.ironsource.sdk.nativeAd.g$$ExternalSyntheticLambda3
            @Override // com.ironsource.sdk.controller.InterfaceC7233r.a
            /* renamed from: a */
            public final void mo23386a(InterfaceC7227l.a aVar) {
                C7268g.m23687a(C7268g.this, aVar);
            }
        });
    }

    @Override // com.ironsource.sdk.nativeAd.InterfaceC7269h
    /* renamed from: b */
    public void mo23700b() {
        this.controllerManager.mo23240a(new InterfaceC7227l.c(this.id, a.PRIVACY_CLICK, new JSONObject()), (InterfaceC7233r.a) null);
    }

    @Override // com.ironsource.sdk.nativeAd.InterfaceC7269h
    public void destroy() {
        this.controllerManager.mo23240a(new InterfaceC7227l.c(this.id, a.DESTROY, new JSONObject()), (InterfaceC7233r.a) null);
    }
}
