package com.ironsource.mediationsdk.demandOnly;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.C7119t;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7013m;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002\u0004\u0005J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0006"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/a0;", "", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "a", "b", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.demandOnly.a0 */
/* loaded from: classes3.dex */
public interface InterfaceC7001a0 {

    @Metadata(m29323d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\u000b"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/a0$a;", "", "Lcom/ironsource/mediationsdk/demandOnly/m;", "loadParams", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "a", "", "Ljava/lang/String;", "adFormat", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.demandOnly.a0$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        private final String adFormat;

        public a(String adFormat) {
            Intrinsics.checkNotNullParameter(adFormat, "adFormat");
            this.adFormat = adFormat;
        }

        /* renamed from: a */
        public final IronSourceError m21253a(InterfaceC7013m loadParams) {
            Intrinsics.checkNotNullParameter(loadParams, "loadParams");
            InterfaceC7013m.b bVar = (InterfaceC7013m.b) loadParams;
            if (bVar.getActivity() == null) {
                return new IronSourceError(1060, this.adFormat + " was initialized and loaded without Activity");
            }
            if (bVar.getBanner() == null) {
                return new IronSourceError(510, "Missing banner layout");
            }
            if (bVar.getBanner().isDestroyed()) {
                return new IronSourceError(510, "Banner layout is destroyed");
            }
            ISBannerSize size = bVar.getBanner().getSize();
            if (size == null) {
                return new IronSourceError(510, "Missing banner size");
            }
            if (C7119t.f16576f == size.getDescription() && (size.getHeight() <= 0 || size.getWidth() <= 0)) {
                return new IronSourceError(510, "Unsupported banner size. Height and width must be bigger than 0");
            }
            if (bVar.getInstanceId() == null) {
                return new IronSourceError(510, "Missing instance Id");
            }
            String str = bVar.getCom.ironsource.mediationsdk.p.n java.lang.String();
            if ((str == null || str.length() == 0) && loadParams.getBidding()) {
                return new IronSourceError(510, "Missing adm");
            }
            return null;
        }
    }

    @Metadata(m29323d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\u000b"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/a0$b;", "", "Lcom/ironsource/mediationsdk/demandOnly/m$d;", "loadParams", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "a", "", "Ljava/lang/String;", "adFormat", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.demandOnly.a0$b */
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        private final String adFormat;

        public b(String adFormat) {
            Intrinsics.checkNotNullParameter(adFormat, "adFormat");
            this.adFormat = adFormat;
        }

        /* renamed from: a */
        public final IronSourceError m21254a(InterfaceC7013m.d loadParams) {
            Intrinsics.checkNotNullParameter(loadParams, "loadParams");
            if (loadParams.getActivity() == null) {
                return new IronSourceError(1060, this.adFormat + " was initialized and loaded without Activity");
            }
            if (loadParams.getInstanceId() == null) {
                return new IronSourceError(510, "Missing instance Id");
            }
            String str = loadParams.getCom.ironsource.mediationsdk.p.n java.lang.String();
            if ((str == null || str.length() == 0) && loadParams.getBidding()) {
                return new IronSourceError(510, "Missing adm");
            }
            return null;
        }
    }

    /* renamed from: c */
    IronSourceError mo21252c();
}
