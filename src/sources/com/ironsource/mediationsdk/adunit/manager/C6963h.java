package com.ironsource.mediationsdk.adunit.manager;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.C7049h0;
import com.ironsource.mediationsdk.C7098p;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.adunit.events.C6949d;
import com.ironsource.mediationsdk.adunit.events.C6953h;
import com.ironsource.mediationsdk.adunit.events.C6955j;
import com.ironsource.mediationsdk.adunit.events.EnumC6947b;
import com.ironsource.mediationsdk.adunit.manager.AbstractC6959d;
import com.ironsource.mediationsdk.adunit.smash.C6966a;
import com.ironsource.mediationsdk.adunit.smash.C6972d;
import com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.C7083n;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.C7151m;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.ISNAdView.C7180a;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONObject;
import p429h.C8735a;
import p430i.C8739d;
import p431j.InterfaceC8744c;
import p435l.AbstractC8841a;
import p435l.C8843c;
import p435l.C8845e;

@Metadata(m29323d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u00020\u0004BE\u0012\u0010\u0010,\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010+\u0012\u0006\u0010.\u001a\u00020-\u0012\b\u0010/\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u00101\u001a\u000200\u0012\b\u00103\u001a\u0004\u0018\u000102\u0012\u0006\u00104\u001a\u00020\u001f¢\u0006\u0004\b5\u00106J<\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\b\u001a\u000e\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\u0010\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012J\u0006\u0010\u0016\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017J \u0010\u0015\u001a\u00020\u00142\f\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0014J\b\u0010!\u001a\u00020\u0014H\u0014J\u001c\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020%0$2\u0006\u0010#\u001a\u00020\"H\u0016J\u0010\u0010\u000f\u001a\u00020&2\u0006\u0010\u0006\u001a\u00020\u0005H\u0014J\b\u0010'\u001a\u00020\u001fH\u0014J\b\u0010(\u001a\u00020\u000bH\u0014J\b\u0010)\u001a\u00020\u001fH\u0014J\b\u0010*\u001a\u00020\u000bH\u0014¨\u00067"}, m29324d2 = {"Lcom/ironsource/mediationsdk/adunit/manager/h;", "Lcom/ironsource/mediationsdk/adunit/manager/d;", "Lcom/ironsource/mediationsdk/adunit/smash/d;", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/listener/AdapterAdListener;", "Lj/c;", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", "providerSettings", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;", "adapter", "", "sessionDepth", "", "currentAuctionId", "Lcom/ironsource/mediationsdk/p;", "item", "b", "Ll/a;", "e", "Lcom/ironsource/mediationsdk/model/Placement;", "placement", "", "a", "I", "Lcom/ironsource/mediationsdk/ads/nativead/internal/InternalNativeAdListener;", "nativeAdListener", "Lcom/ironsource/mediationsdk/adunit/smash/bases/c;", "smash", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;", "adInfo", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "", "isReload", "C", "Lcom/ironsource/mediationsdk/adunit/events/b;", NotificationCompat.CATEGORY_EVENT, "", "", "Lorg/json/JSONObject;", "r", "l", "D", "i", "", "providersList", "Lcom/ironsource/mediationsdk/model/n;", C7180a.f17208p, "userId", "Lcom/ironsource/mediationsdk/h0;", "publisherDataHolder", "Lcom/ironsource/mediationsdk/IronSourceSegment;", "segment", "isOneToken", "<init>", "(Ljava/util/List;Lcom/ironsource/mediationsdk/model/n;Ljava/lang/String;Lcom/ironsource/mediationsdk/h0;Lcom/ironsource/mediationsdk/IronSourceSegment;Z)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.adunit.manager.h */
/* loaded from: classes3.dex */
public final class C6963h extends AbstractC6959d<C6972d, AdapterAdListener> implements InterfaceC8744c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6963h(List<? extends NetworkSettings> list, C7083n configs, String str, C7049h0 publisherDataHolder, IronSourceSegment ironSourceSegment, boolean z) {
        super(new C8739d(str, list, configs), publisherDataHolder, ironSourceSegment, z);
        Intrinsics.checkNotNullParameter(configs, "configs");
        Intrinsics.checkNotNullParameter(publisherDataHolder, "publisherDataHolder");
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: C */
    protected void mo20968C() {
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: D */
    protected boolean mo20969D() {
        return false;
    }

    /* renamed from: I */
    public final void m21012I() {
        C6955j c6955j;
        C6953h c6953h;
        IronLog.INTERNAL.verbose();
        try {
            C6972d c6972d = (C6972d) this.f15183a.m21115d();
            if (c6972d != null) {
                Integer m21094r = c6972d.m21094r();
                int mo23949a = m21094r == null ? this.f15177C.mo23949a(this.f15197o.getAdUnit()) : m21094r.intValue();
                C6949d c6949d = this.f15201s;
                if (c6949d != null && (c6953h = c6949d.f15149g) != null) {
                    c6953h.m20845a(mo23949a);
                }
                c6972d.m21101O();
                this.f15183a.m21109a(null);
            }
            this.f15191i = null;
            m20978a(AbstractC6959d.f.NONE);
        } catch (Throwable th) {
            String str = "destroyNativeAd - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(m20991b(str));
            C6949d c6949d2 = this.f15201s;
            if (c6949d2 == null || (c6955j = c6949d2.f15153k) == null) {
                return;
            }
            c6955j.m20869c(str);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d, com.ironsource.mediationsdk.adunit.events.InterfaceC6948c
    /* renamed from: a */
    public Map<String, Object> mo20818a(EnumC6947b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Map<String, Object> data = super.mo20818a(event);
        Placement placement = this.f15191i;
        if (placement != null) {
            Intrinsics.checkNotNullExpressionValue(data, "data");
            data.put("placement", placement.getPlacementName());
        }
        UUID uuid = this.f15205w;
        if (uuid != null) {
            Intrinsics.checkNotNullExpressionValue(data, "data");
            data.put(IronSourceConstants.EVENTS_OBJECT_ID, uuid);
        }
        Intrinsics.checkNotNullExpressionValue(data, "data");
        return data;
    }

    /* renamed from: a */
    public final void m21013a(InternalNativeAdListener nativeAdListener) {
        Intrinsics.checkNotNullParameter(nativeAdListener, "nativeAdListener");
        m20988a(new C8845e(nativeAdListener));
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: a */
    protected void mo20980a(AbstractC6970c<?> smash, AdInfo adInfo) {
        if (smash instanceof C6972d) {
            C6972d c6972d = (C6972d) smash;
            this.f15202t.mo29364a(c6972d.getAdapterNativeAdData(), c6972d.getNativeAdViewBinder(), adInfo);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: a */
    protected void mo20982a(IronSourceError error, boolean isReload) {
        this.f15202t.mo29367a(error);
    }

    /* renamed from: a */
    public final void m21014a(Placement placement) {
        String format;
        int m29258b;
        IronLog.INTERNAL.verbose("placement = " + placement);
        if (placement == null || TextUtils.isEmpty(placement.getPlacementName())) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] objArr = new Object[1];
            objArr[0] = placement == null ? "placement is null" : "placement name is empty";
            format = String.format("can't load native ad - %s", Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
            m29258b = C8735a.m29258b(this.f15197o.getAdUnit());
        } else if (C7151m.m22677b(ContextProvider.getInstance().getApplicationContext(), placement.getPlacementName(), this.f15197o.getAdUnit())) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            format = String.format("placement %s is capped", Arrays.copyOf(new Object[]{placement.getPlacementName()}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
            m29258b = C8735a.m29262f(this.f15197o.getAdUnit());
        } else {
            format = null;
            m29258b = 510;
        }
        if (TextUtils.isEmpty(format)) {
            this.f15191i = placement;
            m21008w();
        } else {
            IronLog.API.error(m20991b(format));
            mo20903a(m29258b, format, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C6972d mo20901a(NetworkSettings providerSettings, BaseAdAdapter<?, AdapterAdListener> adapter, int sessionDepth, String currentAuctionId, C7098p item) {
        Intrinsics.checkNotNullParameter(providerSettings, "providerSettings");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(currentAuctionId, "currentAuctionId");
        Intrinsics.checkNotNullParameter(item, "item");
        return new C6972d(this, new C6966a(IronSource.AD_UNIT.NATIVE_AD, this.f15197o.getUserId(), sessionDepth, this.f15189g, currentAuctionId, this.f15187e, this.f15188f, providerSettings, this.f15197o.getSmashLoadTimeout()), adapter, this.f15191i, item, this);
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: b */
    protected JSONObject mo20909b(NetworkSettings providerSettings) {
        Intrinsics.checkNotNullParameter(providerSettings, "providerSettings");
        JSONObject nativeAdSettings = providerSettings.getNativeAdSettings();
        Intrinsics.checkNotNullExpressionValue(nativeAdSettings, "providerSettings.nativeAdSettings");
        return nativeAdSettings;
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: e */
    protected AbstractC8841a mo20913e() {
        return new C8843c();
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: i */
    protected String mo20917i() {
        return "NA";
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: l */
    protected String mo20918l() {
        return IronSourceConstants.OPW_NT_MANAGER_NAME;
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.AbstractC6959d
    /* renamed from: r */
    protected boolean mo20919r() {
        return false;
    }
}
