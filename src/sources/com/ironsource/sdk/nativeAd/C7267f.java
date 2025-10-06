package com.ironsource.sdk.nativeAd;

import android.view.View;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.data.C7249g;
import com.ironsource.sdk.nativeAd.C7263b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.p312c.C7354f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\t\u000bB_\u0012\u0006\u0010\u0012\u001a\u00020\b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b5\u00106J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u000f\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\t\u001a\u00020\bHÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u0011\u001a\u00020\nHÆ\u0003Je\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0019\u001a\u00020\nHÆ\u0001J\t\u0010\u001b\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001cHÖ\u0001J\u0013\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0012\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b\t\u0010$R$\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010%\u001a\u0004\b&\u0010'\"\u0004\b\u0010\u0010(R$\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010%\u001a\u0004\b)\u0010'\"\u0004\b\t\u0010(R$\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010%\u001a\u0004\b*\u0010'\"\u0004\b\r\u0010(R$\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010%\u001a\u0004\b+\u0010'\"\u0004\b\u000b\u0010(R$\u0010\u0017\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010%\u001a\u0004\b,\u0010'\"\u0004\b\u000e\u0010(R$\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010%\u001a\u0004\b-\u0010'\"\u0004\b\f\u0010(R\"\u0010\u0019\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010%\u001a\u0004\b.\u0010'\"\u0004\b\u000f\u0010(R$\u00104\u001a\u0004\u0018\u00010/8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u00100\u001a\u0004\b1\u00102\"\u0004\b\t\u00103¨\u00067"}, m29324d2 = {"Lcom/ironsource/sdk/nativeAd/f;", "", "", "r", ApsMetricsDataMap.APSMETRICS_FIELD_SDK, "Lorg/json/JSONObject;", ApsMetricsDataMap.APSMETRICS_FIELD_TIMESTAMP, "()Lorg/json/JSONObject;", "Lcom/ironsource/sdk/nativeAd/b;", "a", "Landroid/view/View;", "b", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "d", "e", C7354f.f19060a, "g", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "containerView", "titleView", "advertiserView", "iconView", "bodyView", "mediaView", "ctaView", "privacyIconView", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/ironsource/sdk/nativeAd/b;", CampaignEx.JSON_KEY_AD_K, "()Lcom/ironsource/sdk/nativeAd/b;", "(Lcom/ironsource/sdk/nativeAd/b;)V", "Landroid/view/View;", "q", "()Landroid/view/View;", "(Landroid/view/View;)V", "i", ApsMetricsDataMap.APSMETRICS_FIELD_METRICS, "j", "o", "l", "p", "Lcom/ironsource/sdk/nativeAd/f$a;", "Lcom/ironsource/sdk/nativeAd/f$a;", "n", "()Lcom/ironsource/sdk/nativeAd/f$a;", "(Lcom/ironsource/sdk/nativeAd/f$a;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/ironsource/sdk/nativeAd/b;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.sdk.nativeAd.f */
/* loaded from: classes3.dex */
public final /* data */ class C7267f {

    /* renamed from: a, reason: from kotlin metadata */
    private C7263b containerView;

    /* renamed from: b, reason: from kotlin metadata */
    private View titleView;

    /* renamed from: c, reason: from kotlin metadata */
    private View advertiserView;

    /* renamed from: d, reason: from kotlin metadata */
    private View iconView;

    /* renamed from: e, reason: from kotlin metadata */
    private View bodyView;

    /* renamed from: f, reason: from kotlin metadata */
    private View mediaView;

    /* renamed from: g, reason: from kotlin metadata */
    private View ctaView;

    /* renamed from: h, reason: from kotlin metadata */
    private View privacyIconView;

    /* renamed from: i, reason: from kotlin metadata */
    private a listener;

    @Metadata(m29323d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¨\u0006\b"}, m29324d2 = {"Lcom/ironsource/sdk/nativeAd/f$a;", "", "Lcom/ironsource/sdk/nativeAd/f$b;", "viewName", "", "a", "Lcom/ironsource/sdk/data/g;", "viewVisibilityParams", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.sdk.nativeAd.f$a */
    public interface a {
        /* renamed from: a */
        void mo23600a(C7249g viewVisibilityParams);

        /* renamed from: a */
        void mo23601a(b viewName);
    }

    @Metadata(m29323d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0005j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m29324d2 = {"Lcom/ironsource/sdk/nativeAd/f$b;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "d", "e", C7354f.f19060a, "g", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.sdk.nativeAd.f$b */
    public enum b {
        Title("title"),
        Advertiser(C7198a.h.f17558F0),
        Body("body"),
        Cta(C7198a.h.f17560G0),
        Icon("icon"),
        Container("container"),
        PrivacyIcon(C7198a.h.f17566J0);


        /* renamed from: a, reason: from kotlin metadata */
        private final String value;

        b(String str) {
            this.value = str;
        }

        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(m29323d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, m29324d2 = {"com/ironsource/sdk/nativeAd/f$c", "Lcom/ironsource/sdk/nativeAd/b$a;", "Lcom/ironsource/sdk/data/g;", "viewVisibilityParams", "", "a", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.sdk.nativeAd.f$c */
    public static final class c implements C7263b.a {
        c() {
        }

        @Override // com.ironsource.sdk.nativeAd.C7263b.a
        /* renamed from: a */
        public void mo23603a(C7249g viewVisibilityParams) {
            Intrinsics.checkNotNullParameter(viewVisibilityParams, "viewVisibilityParams");
            a listener = C7267f.this.getListener();
            if (listener != null) {
                listener.mo23600a(viewVisibilityParams);
            }
        }
    }

    public C7267f(C7263b containerView, View view, View view2, View view3, View view4, View view5, View view6, View privacyIconView) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(privacyIconView, "privacyIconView");
        this.containerView = containerView;
        this.titleView = view;
        this.advertiserView = view2;
        this.iconView = view3;
        this.bodyView = view4;
        this.mediaView = view5;
        this.ctaView = view6;
        this.privacyIconView = privacyIconView;
        m23649r();
        m23650s();
    }

    public /* synthetic */ C7267f(C7263b c7263b, View view, View view2, View view3, View view4, View view5, View view6, View view7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(c7263b, (i2 & 2) != 0 ? null : view, (i2 & 4) != 0 ? null : view2, (i2 & 8) != 0 ? null : view3, (i2 & 16) != 0 ? null : view4, (i2 & 32) != 0 ? null : view5, (i2 & 64) != 0 ? null : view6, view7);
    }

    /* renamed from: a */
    private static final void m23647a(final C7267f c7267f, View view, final b bVar) {
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.ironsource.sdk.nativeAd.f$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C7267f.m23648a(C7267f.this, bVar, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23648a(C7267f this$0, b viewName, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(viewName, "$viewName");
        a aVar = this$0.listener;
        if (aVar != null) {
            aVar.mo23601a(viewName);
        }
    }

    /* renamed from: r */
    private final void m23649r() {
        m23647a(this, this.titleView, b.Title);
        m23647a(this, this.advertiserView, b.Advertiser);
        m23647a(this, this.bodyView, b.Body);
        m23647a(this, this.ctaView, b.Cta);
        m23647a(this, this.iconView, b.Icon);
        m23647a(this, this.containerView, b.Container);
        m23647a(this, this.privacyIconView, b.PrivacyIcon);
    }

    /* renamed from: s */
    private final void m23650s() {
        this.containerView.setListener$mediationsdk_release(new c());
    }

    /* renamed from: a, reason: from getter */
    public final C7263b getContainerView() {
        return this.containerView;
    }

    /* renamed from: a */
    public final C7267f m23652a(C7263b containerView, View titleView, View advertiserView, View iconView, View bodyView, View mediaView, View ctaView, View privacyIconView) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(privacyIconView, "privacyIconView");
        return new C7267f(containerView, titleView, advertiserView, iconView, bodyView, mediaView, ctaView, privacyIconView);
    }

    /* renamed from: a */
    public final void m23653a(View view) {
        this.advertiserView = view;
    }

    /* renamed from: a */
    public final void m23654a(C7263b c7263b) {
        Intrinsics.checkNotNullParameter(c7263b, "<set-?>");
        this.containerView = c7263b;
    }

    /* renamed from: a */
    public final void m23655a(a aVar) {
        this.listener = aVar;
    }

    /* renamed from: b, reason: from getter */
    public final View getTitleView() {
        return this.titleView;
    }

    /* renamed from: b */
    public final void m23657b(View view) {
        this.bodyView = view;
    }

    /* renamed from: c, reason: from getter */
    public final View getAdvertiserView() {
        return this.advertiserView;
    }

    /* renamed from: c */
    public final void m23659c(View view) {
        this.ctaView = view;
    }

    /* renamed from: d, reason: from getter */
    public final View getIconView() {
        return this.iconView;
    }

    /* renamed from: d */
    public final void m23661d(View view) {
        this.iconView = view;
    }

    /* renamed from: e, reason: from getter */
    public final View getBodyView() {
        return this.bodyView;
    }

    /* renamed from: e */
    public final void m23663e(View view) {
        this.mediaView = view;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C7267f)) {
            return false;
        }
        C7267f c7267f = (C7267f) other;
        return Intrinsics.areEqual(this.containerView, c7267f.containerView) && Intrinsics.areEqual(this.titleView, c7267f.titleView) && Intrinsics.areEqual(this.advertiserView, c7267f.advertiserView) && Intrinsics.areEqual(this.iconView, c7267f.iconView) && Intrinsics.areEqual(this.bodyView, c7267f.bodyView) && Intrinsics.areEqual(this.mediaView, c7267f.mediaView) && Intrinsics.areEqual(this.ctaView, c7267f.ctaView) && Intrinsics.areEqual(this.privacyIconView, c7267f.privacyIconView);
    }

    /* renamed from: f, reason: from getter */
    public final View getMediaView() {
        return this.mediaView;
    }

    /* renamed from: f */
    public final void m23665f(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.privacyIconView = view;
    }

    /* renamed from: g, reason: from getter */
    public final View getCtaView() {
        return this.ctaView;
    }

    /* renamed from: g */
    public final void m23667g(View view) {
        this.titleView = view;
    }

    /* renamed from: h, reason: from getter */
    public final View getPrivacyIconView() {
        return this.privacyIconView;
    }

    public int hashCode() {
        int hashCode = this.containerView.hashCode() * 31;
        View view = this.titleView;
        int hashCode2 = (hashCode + (view == null ? 0 : view.hashCode())) * 31;
        View view2 = this.advertiserView;
        int hashCode3 = (hashCode2 + (view2 == null ? 0 : view2.hashCode())) * 31;
        View view3 = this.iconView;
        int hashCode4 = (hashCode3 + (view3 == null ? 0 : view3.hashCode())) * 31;
        View view4 = this.bodyView;
        int hashCode5 = (hashCode4 + (view4 == null ? 0 : view4.hashCode())) * 31;
        View view5 = this.mediaView;
        int hashCode6 = (hashCode5 + (view5 == null ? 0 : view5.hashCode())) * 31;
        View view6 = this.ctaView;
        return ((hashCode6 + (view6 != null ? view6.hashCode() : 0)) * 31) + this.privacyIconView.hashCode();
    }

    /* renamed from: i */
    public final View m23669i() {
        return this.advertiserView;
    }

    /* renamed from: j */
    public final View m23670j() {
        return this.bodyView;
    }

    /* renamed from: k */
    public final C7263b m23671k() {
        return this.containerView;
    }

    /* renamed from: l */
    public final View m23672l() {
        return this.ctaView;
    }

    /* renamed from: m */
    public final View m23673m() {
        return this.iconView;
    }

    /* renamed from: n, reason: from getter */
    public final a getListener() {
        return this.listener;
    }

    /* renamed from: o */
    public final View m23675o() {
        return this.mediaView;
    }

    /* renamed from: p */
    public final View m23676p() {
        return this.privacyIconView;
    }

    /* renamed from: q */
    public final View m23677q() {
        return this.titleView;
    }

    /* renamed from: t */
    public final JSONObject m23678t() {
        JSONObject put = new JSONObject().put("title", this.titleView != null).put(C7198a.h.f17558F0, this.advertiserView != null).put("body", this.bodyView != null).put(C7198a.h.f17560G0, this.ctaView != null).put(C7198a.h.f17564I0, this.mediaView != null).put("icon", this.iconView != null);
        Intrinsics.checkNotNullExpressionValue(put, "JSONObject()\n\t\t\t.put(\"ti…\"icon\", iconView != null)");
        return put;
    }

    public String toString() {
        return "ISNNativeAdViewHolder(containerView=" + this.containerView + ", titleView=" + this.titleView + ", advertiserView=" + this.advertiserView + ", iconView=" + this.iconView + ", bodyView=" + this.bodyView + ", mediaView=" + this.mediaView + ", ctaView=" + this.ctaView + ", privacyIconView=" + this.privacyIconView + ')';
    }
}
