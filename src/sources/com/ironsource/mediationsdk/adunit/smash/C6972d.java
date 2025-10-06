package com.ironsource.mediationsdk.adunit.smash;

import android.app.Activity;
import androidx.core.app.NotificationCompat;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.C7098p;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.events.C6949d;
import com.ironsource.mediationsdk.adunit.events.C6953h;
import com.ironsource.mediationsdk.adunit.events.C6955j;
import com.ironsource.mediationsdk.adunit.events.EnumC6947b;
import com.ironsource.mediationsdk.adunit.events.InterfaceC6948c;
import com.ironsource.mediationsdk.adunit.manager.InterfaceC6964i;
import com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.C7070a;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.testSuite.adBridge.C7123b;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import p431j.InterfaceC8744c;

@Metadata(m29323d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u00032\u00020\u0004BI\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0014\u0010#\u001a\u0010\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010!\u0012\b\u0010%\u001a\u0004\u0018\u00010$\u0012\u0006\u0010'\u001a\u00020&\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b)\u0010*J\b\u0010\u0006\u001a\u00020\u0005H\u0014J\u0006\u0010\u0007\u001a\u00020\u0005J\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\u001c\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R(\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006+"}, m29324d2 = {"Lcom/ironsource/mediationsdk/adunit/smash/d;", "Lcom/ironsource/mediationsdk/adunit/smash/bases/c;", "Lj/c;", "Lcom/ironsource/mediationsdk/adunit/adapter/listener/NativeAdListener;", "Lcom/ironsource/mediationsdk/adunit/events/c;", "", "F", "O", "Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", "adapterNativeAdData", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "nativeAdViewBinder", "onAdLoadSuccess", C7123b.f16623c, "Lcom/ironsource/mediationsdk/adunit/events/b;", NotificationCompat.CATEGORY_EVENT, "", "", "", "a", "<set-?>", "r", "Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", "P", "()Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", ApsMetricsDataMap.APSMETRICS_FIELD_SDK, "Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "Q", "()Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "Lcom/ironsource/mediationsdk/adunit/manager/i;", "threadInterface", "Lcom/ironsource/mediationsdk/adunit/smash/a;", "adSmashData", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/listener/AdapterAdListener;", "adapter", "Lcom/ironsource/mediationsdk/model/Placement;", "placement", "Lcom/ironsource/mediationsdk/p;", "item", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/ironsource/mediationsdk/adunit/manager/i;Lcom/ironsource/mediationsdk/adunit/smash/a;Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;Lcom/ironsource/mediationsdk/model/Placement;Lcom/ironsource/mediationsdk/p;Lj/c;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.adunit.smash.d */
/* loaded from: classes3.dex */
public final class C6972d extends AbstractC6970c<InterfaceC8744c> implements NativeAdListener, InterfaceC6948c {

    /* renamed from: r, reason: from kotlin metadata */
    private AdapterNativeAdData adapterNativeAdData;

    /* renamed from: s, reason: from kotlin metadata */
    private AdapterNativeAdViewBinder nativeAdViewBinder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6972d(InterfaceC6964i threadInterface, C6966a adSmashData, BaseAdAdapter<?, AdapterAdListener> baseAdAdapter, Placement placement, C7098p item, InterfaceC8744c interfaceC8744c) {
        super(threadInterface, adSmashData, baseAdAdapter, new C7070a(adSmashData.m21023g(), adSmashData.m21023g().getNativeAdSettings(), IronSource.AD_UNIT.NATIVE_AD), item, interfaceC8744c);
        Intrinsics.checkNotNullParameter(threadInterface, "threadInterface");
        Intrinsics.checkNotNullParameter(adSmashData, "adSmashData");
        Intrinsics.checkNotNullParameter(item, "item");
        this.f15254g = placement;
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c
    /* renamed from: F */
    protected void mo21026F() {
        C6955j c6955j;
        if (!(this.f15250c instanceof AdapterNativeAdInterface)) {
            IronLog.INTERNAL.error(m21074a("adapter not instance of AdapterNativeAdInterface"));
            return;
        }
        if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
            IronLog.INTERNAL.error(m21074a("activity must not be null"));
            C6949d c6949d = this.f15251d;
            if (c6949d == null || (c6955j = c6949d.f15153k) == null) {
                return;
            }
            c6955j.m20869c("activity must not be null");
            return;
        }
        Object obj = this.f15250c;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener>");
        AdData mCurrentAdData = this.f15258k;
        Intrinsics.checkNotNullExpressionValue(mCurrentAdData, "mCurrentAdData");
        Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
        Intrinsics.checkNotNullExpressionValue(currentActiveActivity, "getInstance().currentActiveActivity");
        ((AdapterNativeAdInterface) obj).loadAd(mCurrentAdData, currentActiveActivity, this);
    }

    /* renamed from: O */
    public final void m21101O() {
        C6955j c6955j;
        C6953h c6953h;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m21088k());
        m21076a(AbstractC6970c.h.NONE);
        Object obj = this.f15250c;
        if (obj == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            if (obj instanceof AdapterNativeAdInterface) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<*>");
                AdData mCurrentAdData = this.f15258k;
                Intrinsics.checkNotNullExpressionValue(mCurrentAdData, "mCurrentAdData");
                ((AdapterNativeAdInterface) obj).destroyAd(mCurrentAdData);
            } else {
                ironLog.error(m21074a("adapter not instance of AdapterNativeAdInterface"));
            }
        } catch (Throwable th) {
            String str = "destroyNativeAd - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(m21074a(str));
            C6949d c6949d = this.f15251d;
            if (c6949d != null && (c6955j = c6949d.f15153k) != null) {
                c6955j.m20869c(str);
            }
        }
        C6949d c6949d2 = this.f15251d;
        if (c6949d2 == null || (c6953h = c6949d2.f15149g) == null) {
            return;
        }
        Integer sessionDepth = m21094r();
        Intrinsics.checkNotNullExpressionValue(sessionDepth, "sessionDepth");
        c6953h.m20845a(sessionDepth.intValue());
    }

    /* renamed from: P, reason: from getter */
    public final AdapterNativeAdData getAdapterNativeAdData() {
        return this.adapterNativeAdData;
    }

    /* renamed from: Q, reason: from getter */
    public final AdapterNativeAdViewBinder getNativeAdViewBinder() {
        return this.nativeAdViewBinder;
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c, com.ironsource.mediationsdk.adunit.events.InterfaceC6948c
    /* renamed from: a */
    public Map<String, Object> mo20818a(EnumC6947b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Map<String, Object> data = super.mo20818a(event);
        if (this.f15254g != null) {
            Intrinsics.checkNotNullExpressionValue(data, "data");
            data.put("placement", m21087j());
        }
        Intrinsics.checkNotNullExpressionValue(data, "data");
        return data;
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener
    public void onAdLoadSuccess(AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder nativeAdViewBinder) {
        Intrinsics.checkNotNullParameter(adapterNativeAdData, "adapterNativeAdData");
        Intrinsics.checkNotNullParameter(nativeAdViewBinder, "nativeAdViewBinder");
        this.adapterNativeAdData = adapterNativeAdData;
        this.nativeAdViewBinder = nativeAdViewBinder;
        super.onAdLoadSuccess();
    }

    @Override // com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        C6955j c6955j;
        IronLog.INTERNAL.verbose(m21081d());
        if (m21098x()) {
            super.onAdOpened();
            return;
        }
        if (this.f15252e != AbstractC6970c.h.FAILED) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("unexpected onAdOpened for %s, state - %s", Arrays.copyOf(new Object[]{m21088k(), this.f15252e}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
            C6949d c6949d = this.f15251d;
            if (c6949d == null || (c6955j = c6949d.f15153k) == null) {
                return;
            }
            c6955j.m20878l(format);
        }
    }
}
