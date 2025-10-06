package com.applovin.impl.sdk.nativeAd;

import android.net.Uri;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.x;
import java.io.File;
import java.util.Collections;

/* loaded from: classes.dex */
public class a extends com.applovin.impl.sdk.e.d {
    private final AppLovinNativeAdImpl aHe;
    private final com.applovin.impl.sdk.d.e aHi;
    private final InterfaceC0082a aHj;

    /* renamed from: com.applovin.impl.sdk.nativeAd.a$a, reason: collision with other inner class name */
    public interface InterfaceC0082a {
        void a(AppLovinNativeAdImpl appLovinNativeAdImpl);
    }

    public a(AppLovinNativeAdImpl appLovinNativeAdImpl, n nVar, InterfaceC0082a interfaceC0082a) {
        super("TaskCacheNativeAd", nVar);
        this.aHi = new com.applovin.impl.sdk.d.e();
        this.aHe = appLovinNativeAdImpl;
        this.aHj = interfaceC0082a;
    }

    @Override // java.lang.Runnable
    public void run() {
        x xVar = this.logger;
        if (x.Fn()) {
            this.logger.f(this.tag, "Begin caching ad #" + this.aHe.getAdIdNumber() + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        Uri p2 = p(this.aHe.getIconUri());
        if (p2 != null) {
            this.aHe.setIconUri(p2);
        }
        Uri p3 = p(this.aHe.getMainImageUri());
        if (p3 != null) {
            this.aHe.setMainImageUri(p3);
        }
        Uri p4 = p(this.aHe.getPrivacyIconUri());
        if (p4 != null) {
            this.aHe.setPrivacyIconUri(p4);
        }
        x xVar2 = this.logger;
        if (x.Fn()) {
            this.logger.f(this.tag, "Finished caching ad #" + this.aHe.getAdIdNumber());
        }
        this.aHj.a(this.aHe);
    }

    private Uri p(Uri uri) {
        if (uri == null) {
            return null;
        }
        x xVar = this.logger;
        if (x.Fn()) {
            this.logger.f(this.tag, "Attempting to cache resource: " + uri);
        }
        String a2 = this.sdk.Cc().a(rQ(), uri.toString(), this.aHe.getCachePrefix(), Collections.emptyList(), false, false, this.aHi);
        if (StringUtils.isValidString(a2)) {
            File a3 = this.sdk.Cc().a(a2, rQ());
            if (a3 != null) {
                Uri fromFile = Uri.fromFile(a3);
                if (fromFile != null) {
                    return fromFile;
                }
                x xVar2 = this.logger;
                if (x.Fn()) {
                    this.logger.i(this.tag, "Unable to extract Uri from image file");
                }
            } else {
                x xVar3 = this.logger;
                if (x.Fn()) {
                    this.logger.i(this.tag, "Unable to retrieve File from cached image filename = " + a2);
                }
            }
        }
        return null;
    }
}
