package com.ironsource.sdk.nativeAd;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.webkit.WebView;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.sdk.WPAD.InterfaceC7185a;
import com.ironsource.sdk.WPAD.InterfaceC7190f;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.utils.loaders.InterfaceC7299d;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.p312c.C7354f;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0003\u0004BK\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b)\u0010*J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\f\u001a\u00020\u000bHÆ\u0003J[\u0010\u0003\u001a\u00020\u00002\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0013\u001a\u00020\u000bHÆ\u0001J\t\u0010\u0014\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0015HÖ\u0001J\u0013\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0013\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b'\u0010(¨\u0006+"}, m29324d2 = {"Lcom/ironsource/sdk/nativeAd/c;", "", "", "a", "b", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "d", "Landroid/graphics/drawable/Drawable;", "e", "Landroid/webkit/WebView;", C7354f.f19060a, "Landroid/view/View;", "g", "title", C7198a.h.f17558F0, "body", C7198a.h.f17560G0, "icon", "mediaView", C7198a.h.f17566J0, "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "n", "()Ljava/lang/String;", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "i", "j", "Landroid/graphics/drawable/Drawable;", CampaignEx.JSON_KEY_AD_K, "()Landroid/graphics/drawable/Drawable;", "Landroid/webkit/WebView;", "l", "()Landroid/webkit/WebView;", "Landroid/view/View;", ApsMetricsDataMap.APSMETRICS_FIELD_METRICS, "()Landroid/view/View;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Landroid/webkit/WebView;Landroid/view/View;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.sdk.nativeAd.c */
/* loaded from: classes3.dex */
public final /* data */ class C7264c {

    /* renamed from: a, reason: from kotlin metadata */
    private final String title;

    /* renamed from: b, reason: from kotlin metadata */
    private final String advertiser;

    /* renamed from: c, reason: from kotlin metadata */
    private final String body;

    /* renamed from: d, reason: from kotlin metadata */
    private final String cta;

    /* renamed from: e, reason: from kotlin metadata */
    private final Drawable icon;

    /* renamed from: f, reason: from kotlin metadata */
    private final WebView mediaView;

    /* renamed from: g, reason: from kotlin metadata */
    private final View privacyIcon;

    @Metadata(m29323d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\n\u0010\u0007J\u0016\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0018"}, m29324d2 = {"Lcom/ironsource/sdk/nativeAd/c$a;", "", "", "adViewId", "Lkotlin/Result;", "Landroid/webkit/WebView;", "a", "(Ljava/lang/String;)Lkotlin/Result;", "iconUrl", "Landroid/graphics/drawable/Drawable;", "b", "Landroid/content/Context;", "activityContext", "Lorg/json/JSONObject;", "json", "Lcom/ironsource/sdk/nativeAd/c$b;", "Lcom/ironsource/sdk/utils/loaders/d;", "Lcom/ironsource/sdk/utils/loaders/d;", "imageLoader", "Lcom/ironsource/sdk/WPAD/a;", "Lcom/ironsource/sdk/WPAD/a;", "adViewManagement", "<init>", "(Lcom/ironsource/sdk/utils/loaders/d;Lcom/ironsource/sdk/WPAD/a;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.sdk.nativeAd.c$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        private final InterfaceC7299d imageLoader;

        /* renamed from: b, reason: from kotlin metadata */
        private final InterfaceC7185a adViewManagement;

        public a(InterfaceC7299d imageLoader, InterfaceC7185a adViewManagement) {
            Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
            Intrinsics.checkNotNullParameter(adViewManagement, "adViewManagement");
            this.imageLoader = imageLoader;
            this.adViewManagement = adViewManagement;
        }

        /* renamed from: a */
        private final Result<WebView> m23620a(String adViewId) {
            Object m32203constructorimpl;
            if (adViewId == null) {
                return null;
            }
            InterfaceC7190f mo22933a = this.adViewManagement.mo22933a(adViewId);
            WebView presentingView = mo22933a != null ? mo22933a.getPresentingView() : null;
            if (presentingView == null) {
                Result.Companion companion = Result.INSTANCE;
                m32203constructorimpl = Result.m32203constructorimpl(ResultKt.createFailure(new Exception("missing adview for id: '" + adViewId + '\'')));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                m32203constructorimpl = Result.m32203constructorimpl(presentingView);
            }
            return Result.m32202boximpl(m32203constructorimpl);
        }

        /* renamed from: b */
        private final Result<Drawable> m23621b(String iconUrl) {
            if (iconUrl == null) {
                return null;
            }
            return Result.m32202boximpl(this.imageLoader.mo23876a(iconUrl));
        }

        /* renamed from: a */
        public final b m23622a(Context activityContext, JSONObject json) {
            String str;
            String str2;
            String str3;
            String str4;
            String m23645b;
            String m23645b2;
            String m23645b3;
            String m23645b4;
            Intrinsics.checkNotNullParameter(activityContext, "activityContext");
            Intrinsics.checkNotNullParameter(json, "json");
            JSONObject optJSONObject = json.optJSONObject("title");
            if (optJSONObject != null) {
                m23645b4 = C7265d.m23645b(optJSONObject, "text");
                str = m23645b4;
            } else {
                str = null;
            }
            JSONObject optJSONObject2 = json.optJSONObject(C7198a.h.f17558F0);
            if (optJSONObject2 != null) {
                m23645b3 = C7265d.m23645b(optJSONObject2, "text");
                str2 = m23645b3;
            } else {
                str2 = null;
            }
            JSONObject optJSONObject3 = json.optJSONObject("body");
            if (optJSONObject3 != null) {
                m23645b2 = C7265d.m23645b(optJSONObject3, "text");
                str3 = m23645b2;
            } else {
                str3 = null;
            }
            JSONObject optJSONObject4 = json.optJSONObject(C7198a.h.f17560G0);
            if (optJSONObject4 != null) {
                m23645b = C7265d.m23645b(optJSONObject4, "text");
                str4 = m23645b;
            } else {
                str4 = null;
            }
            JSONObject optJSONObject5 = json.optJSONObject("icon");
            String m23645b5 = optJSONObject5 != null ? C7265d.m23645b(optJSONObject5, "url") : null;
            JSONObject optJSONObject6 = json.optJSONObject(C7198a.h.f17564I0);
            String m23645b6 = optJSONObject6 != null ? C7265d.m23645b(optJSONObject6, "adViewId") : null;
            JSONObject optJSONObject7 = json.optJSONObject(C7198a.h.f17566J0);
            return new b(new b.a(str, str2, str3, str4, m23621b(m23645b5), m23620a(m23645b6), C7270i.INSTANCE.m23703a(activityContext, optJSONObject7 != null ? C7265d.m23645b(optJSONObject7, "url") : null, this.imageLoader)));
        }
    }

    @Metadata(m29323d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0005B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\u000b"}, m29324d2 = {"Lcom/ironsource/sdk/nativeAd/c$b;", "", "Lorg/json/JSONObject;", "b", "Lcom/ironsource/sdk/nativeAd/c$b$a;", "a", "Lcom/ironsource/sdk/nativeAd/c$b$a;", "()Lcom/ironsource/sdk/nativeAd/c$b$a;", "data", "<init>", "(Lcom/ironsource/sdk/nativeAd/c$b$a;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.sdk.nativeAd.c$b */
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        private final a data;

        @Metadata(m29323d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BZ\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\t\u0012\u0006\u0010\u0017\u001a\u00020\u000fø\u0001\u0002¢\u0006\u0004\b*\u0010+J\u0006\u0010\u0003\u001a\u00020\u0002J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J!\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\tHÆ\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u000e\u0010\fJ\t\u0010\u0010\u001a\u00020\u000fHÆ\u0003Jj\u0010\u0005\u001a\u00020\u00002\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\b\b\u0002\u0010\u0017\u001a\u00020\u000fHÆ\u0001ø\u0001\u0002J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0019HÖ\u0001J\u0013\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b!\u0010 R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\"\u0010 R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b#\u0010 R(\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010\fR(\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\t8\u0006ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b&\u0010\fR\u0017\u0010\u0017\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010'\u001a\u0004\b(\u0010)\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006,"}, m29324d2 = {"Lcom/ironsource/sdk/nativeAd/c$b$a;", "", "Lcom/ironsource/sdk/nativeAd/c;", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "", "a", "b", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "d", "Lkotlin/Result;", "Landroid/graphics/drawable/Drawable;", "e", "()Lkotlin/Result;", "Landroid/webkit/WebView;", C7354f.f19060a, "Landroid/view/View;", "g", "title", C7198a.h.f17558F0, "body", C7198a.h.f17560G0, "icon", C7198a.h.f17564I0, C7198a.h.f17566J0, "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "o", "()Ljava/lang/String;", "i", "j", CampaignEx.JSON_KEY_AD_K, "Lkotlin/Result;", "l", ApsMetricsDataMap.APSMETRICS_FIELD_METRICS, "Landroid/view/View;", "n", "()Landroid/view/View;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/Result;Lkotlin/Result;Landroid/view/View;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
        /* renamed from: com.ironsource.sdk.nativeAd.c$b$a */
        public static final /* data */ class a {

            /* renamed from: a, reason: from kotlin metadata */
            private final String title;

            /* renamed from: b, reason: from kotlin metadata */
            private final String advertiser;

            /* renamed from: c, reason: from kotlin metadata */
            private final String body;

            /* renamed from: d, reason: from kotlin metadata */
            private final String cta;

            /* renamed from: e, reason: from kotlin metadata */
            private final Result<Drawable> icon;

            /* renamed from: f, reason: from kotlin metadata */
            private final Result<WebView> media;

            /* renamed from: g, reason: from kotlin metadata */
            private final View privacyIcon;

            /* JADX WARN: Multi-variable type inference failed */
            public a(String str, String str2, String str3, String str4, Result<? extends Drawable> result, Result<? extends WebView> result2, View privacyIcon) {
                Intrinsics.checkNotNullParameter(privacyIcon, "privacyIcon");
                this.title = str;
                this.advertiser = str2;
                this.body = str3;
                this.cta = str4;
                this.icon = result;
                this.media = result2;
                this.privacyIcon = privacyIcon;
            }

            /* renamed from: a */
            public static /* synthetic */ a m23627a(a aVar, String str, String str2, String str3, String str4, Result result, Result result2, View view, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = aVar.title;
                }
                if ((i2 & 2) != 0) {
                    str2 = aVar.advertiser;
                }
                String str5 = str2;
                if ((i2 & 4) != 0) {
                    str3 = aVar.body;
                }
                String str6 = str3;
                if ((i2 & 8) != 0) {
                    str4 = aVar.cta;
                }
                String str7 = str4;
                if ((i2 & 16) != 0) {
                    result = aVar.icon;
                }
                Result result3 = result;
                if ((i2 & 32) != 0) {
                    result2 = aVar.media;
                }
                Result result4 = result2;
                if ((i2 & 64) != 0) {
                    view = aVar.privacyIcon;
                }
                return aVar.m23628a(str, str5, str6, str7, result3, result4, view);
            }

            /* renamed from: a */
            public final a m23628a(String title, String advertiser, String body, String cta, Result<? extends Drawable> icon, Result<? extends WebView> media, View privacyIcon) {
                Intrinsics.checkNotNullParameter(privacyIcon, "privacyIcon");
                return new a(title, advertiser, body, cta, icon, media, privacyIcon);
            }

            /* renamed from: a, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: b, reason: from getter */
            public final String getAdvertiser() {
                return this.advertiser;
            }

            /* renamed from: c, reason: from getter */
            public final String getBody() {
                return this.body;
            }

            /* renamed from: d, reason: from getter */
            public final String getCta() {
                return this.cta;
            }

            /* renamed from: e */
            public final Result<Drawable> m23633e() {
                return this.icon;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof a)) {
                    return false;
                }
                a aVar = (a) other;
                return Intrinsics.areEqual(this.title, aVar.title) && Intrinsics.areEqual(this.advertiser, aVar.advertiser) && Intrinsics.areEqual(this.body, aVar.body) && Intrinsics.areEqual(this.cta, aVar.cta) && Intrinsics.areEqual(this.icon, aVar.icon) && Intrinsics.areEqual(this.media, aVar.media) && Intrinsics.areEqual(this.privacyIcon, aVar.privacyIcon);
            }

            /* renamed from: f */
            public final Result<WebView> m23634f() {
                return this.media;
            }

            /* renamed from: g, reason: from getter */
            public final View getPrivacyIcon() {
                return this.privacyIcon;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* renamed from: h */
            public final C7264c m23636h() {
                Drawable drawable;
                String str = this.title;
                String str2 = this.advertiser;
                String str3 = this.body;
                String str4 = this.cta;
                Result<Drawable> result = this.icon;
                if (result != null) {
                    Object value = result.getValue();
                    if (Result.m32209isFailureimpl(value)) {
                        value = null;
                    }
                    drawable = (Drawable) value;
                } else {
                    drawable = null;
                }
                Result<WebView> result2 = this.media;
                if (result2 != null) {
                    Object value2 = result2.getValue();
                    r5 = Result.m32209isFailureimpl(value2) ? null : value2;
                }
                return new C7264c(str, str2, str3, str4, drawable, r5, this.privacyIcon);
            }

            public int hashCode() {
                String str = this.title;
                int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.advertiser;
                int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.body;
                int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.cta;
                int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                Result<Drawable> result = this.icon;
                int m32208hashCodeimpl = (hashCode4 + (result == null ? 0 : Result.m32208hashCodeimpl(result.getValue()))) * 31;
                Result<WebView> result2 = this.media;
                return ((m32208hashCodeimpl + (result2 != null ? Result.m32208hashCodeimpl(result2.getValue()) : 0)) * 31) + this.privacyIcon.hashCode();
            }

            /* renamed from: i */
            public final String m23637i() {
                return this.advertiser;
            }

            /* renamed from: j */
            public final String m23638j() {
                return this.body;
            }

            /* renamed from: k */
            public final String m23639k() {
                return this.cta;
            }

            /* renamed from: l */
            public final Result<Drawable> m23640l() {
                return this.icon;
            }

            /* renamed from: m */
            public final Result<WebView> m23641m() {
                return this.media;
            }

            /* renamed from: n */
            public final View m23642n() {
                return this.privacyIcon;
            }

            /* renamed from: o */
            public final String m23643o() {
                return this.title;
            }

            public String toString() {
                return "Data(title=" + this.title + ", advertiser=" + this.advertiser + ", body=" + this.body + ", cta=" + this.cta + ", icon=" + this.icon + ", media=" + this.media + ", privacyIcon=" + this.privacyIcon + ')';
            }
        }

        public b(a data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        /* renamed from: a */
        private static final void m23623a(JSONObject jSONObject, String str) {
            jSONObject.put(str, new JSONObject().put("success", true));
        }

        /* renamed from: a */
        private static final <T> void m23624a(JSONObject jSONObject, String str, Object obj) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", Result.m32210isSuccessimpl(obj));
            Throwable m32206exceptionOrNullimpl = Result.m32206exceptionOrNullimpl(obj);
            if (m32206exceptionOrNullimpl != null) {
                String message = m32206exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "unknown reason";
                }
                jSONObject2.put("reason", message);
            }
            Unit unit = Unit.INSTANCE;
            jSONObject.put(str, jSONObject2);
        }

        /* renamed from: a, reason: from getter */
        public final a getData() {
            return this.data;
        }

        /* renamed from: b */
        public final JSONObject m23626b() {
            JSONObject jSONObject = new JSONObject();
            if (this.data.m23643o() != null) {
                m23623a(jSONObject, "title");
            }
            if (this.data.m23637i() != null) {
                m23623a(jSONObject, C7198a.h.f17558F0);
            }
            if (this.data.m23638j() != null) {
                m23623a(jSONObject, "body");
            }
            if (this.data.m23639k() != null) {
                m23623a(jSONObject, C7198a.h.f17560G0);
            }
            Result<Drawable> m23640l = this.data.m23640l();
            if (m23640l != null) {
                m23624a(jSONObject, "icon", m23640l.getValue());
            }
            Result<WebView> m23641m = this.data.m23641m();
            if (m23641m != null) {
                m23624a(jSONObject, C7198a.h.f17564I0, m23641m.getValue());
            }
            return jSONObject;
        }
    }

    public C7264c(String str, String str2, String str3, String str4, Drawable drawable, WebView webView, View privacyIcon) {
        Intrinsics.checkNotNullParameter(privacyIcon, "privacyIcon");
        this.title = str;
        this.advertiser = str2;
        this.body = str3;
        this.cta = str4;
        this.icon = drawable;
        this.mediaView = webView;
        this.privacyIcon = privacyIcon;
    }

    /* renamed from: a */
    public static /* synthetic */ C7264c m23604a(C7264c c7264c, String str, String str2, String str3, String str4, Drawable drawable, WebView webView, View view, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = c7264c.title;
        }
        if ((i2 & 2) != 0) {
            str2 = c7264c.advertiser;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            str3 = c7264c.body;
        }
        String str6 = str3;
        if ((i2 & 8) != 0) {
            str4 = c7264c.cta;
        }
        String str7 = str4;
        if ((i2 & 16) != 0) {
            drawable = c7264c.icon;
        }
        Drawable drawable2 = drawable;
        if ((i2 & 32) != 0) {
            webView = c7264c.mediaView;
        }
        WebView webView2 = webView;
        if ((i2 & 64) != 0) {
            view = c7264c.privacyIcon;
        }
        return c7264c.m23605a(str, str5, str6, str7, drawable2, webView2, view);
    }

    /* renamed from: a */
    public final C7264c m23605a(String title, String advertiser, String body, String cta, Drawable icon, WebView mediaView, View privacyIcon) {
        Intrinsics.checkNotNullParameter(privacyIcon, "privacyIcon");
        return new C7264c(title, advertiser, body, cta, icon, mediaView, privacyIcon);
    }

    /* renamed from: a, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: b, reason: from getter */
    public final String getAdvertiser() {
        return this.advertiser;
    }

    /* renamed from: c, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* renamed from: d, reason: from getter */
    public final String getCta() {
        return this.cta;
    }

    /* renamed from: e, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C7264c)) {
            return false;
        }
        C7264c c7264c = (C7264c) other;
        return Intrinsics.areEqual(this.title, c7264c.title) && Intrinsics.areEqual(this.advertiser, c7264c.advertiser) && Intrinsics.areEqual(this.body, c7264c.body) && Intrinsics.areEqual(this.cta, c7264c.cta) && Intrinsics.areEqual(this.icon, c7264c.icon) && Intrinsics.areEqual(this.mediaView, c7264c.mediaView) && Intrinsics.areEqual(this.privacyIcon, c7264c.privacyIcon);
    }

    /* renamed from: f, reason: from getter */
    public final WebView getMediaView() {
        return this.mediaView;
    }

    /* renamed from: g, reason: from getter */
    public final View getPrivacyIcon() {
        return this.privacyIcon;
    }

    /* renamed from: h */
    public final String m23613h() {
        return this.advertiser;
    }

    public int hashCode() {
        String str = this.title;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.advertiser;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.body;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cta;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Drawable drawable = this.icon;
        int hashCode5 = (hashCode4 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        WebView webView = this.mediaView;
        return ((hashCode5 + (webView != null ? webView.hashCode() : 0)) * 31) + this.privacyIcon.hashCode();
    }

    /* renamed from: i */
    public final String m23614i() {
        return this.body;
    }

    /* renamed from: j */
    public final String m23615j() {
        return this.cta;
    }

    /* renamed from: k */
    public final Drawable m23616k() {
        return this.icon;
    }

    /* renamed from: l */
    public final WebView m23617l() {
        return this.mediaView;
    }

    /* renamed from: m */
    public final View m23618m() {
        return this.privacyIcon;
    }

    /* renamed from: n */
    public final String m23619n() {
        return this.title;
    }

    public String toString() {
        return "ISNNativeAdData(title=" + this.title + ", advertiser=" + this.advertiser + ", body=" + this.body + ", cta=" + this.cta + ", icon=" + this.icon + ", mediaView=" + this.mediaView + ", privacyIcon=" + this.privacyIcon + ')';
    }
}
