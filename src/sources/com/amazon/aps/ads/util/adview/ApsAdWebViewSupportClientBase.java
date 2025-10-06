package com.amazon.aps.ads.util.adview;

import android.webkit.WebViewClient;
import kotlin.Metadata;

/* compiled from: ApsAdWebViewSupportClientBase.kt */
@Metadata(m29323d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, m29324d2 = {"Lcom/amazon/aps/ads/util/adview/ApsAdWebViewSupportClientBase;", "Landroid/webkit/WebViewClient;", "()V", "<set-?>", "", "isCrashed", "()Z", "setCrashed", "(Z)V", "DTBAndroidSDK_release"}, m29325k = 1, m29326mv = {1, 6, 0}, m29328xi = 48)
/* loaded from: classes.dex */
public abstract class ApsAdWebViewSupportClientBase extends WebViewClient {
    private boolean isCrashed;

    /* renamed from: isCrashed, reason: from getter */
    public final boolean getIsCrashed() {
        return this.isCrashed;
    }

    protected final void setCrashed(boolean z) {
        this.isCrashed = z;
    }
}
