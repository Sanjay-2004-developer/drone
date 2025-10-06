package com.applovin.impl.sdk.nativeAd;

import android.net.Uri;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p104d.C1718e;
import com.applovin.impl.sdk.p105e.AbstractRunnableC1729d;
import com.applovin.impl.sdk.utils.StringUtils;
import java.io.File;
import java.util.Collections;

/* renamed from: com.applovin.impl.sdk.nativeAd.a */
/* loaded from: classes.dex */
public class C1770a extends AbstractRunnableC1729d {
    private final AppLovinNativeAdImpl aHe;
    private final C1718e aHi;
    private final a aHj;

    /* renamed from: com.applovin.impl.sdk.nativeAd.a$a */
    public interface a {
        /* renamed from: a */
        void mo9192a(AppLovinNativeAdImpl appLovinNativeAdImpl);
    }

    public C1770a(AppLovinNativeAdImpl appLovinNativeAdImpl, C1760n c1760n, a aVar) {
        super("TaskCacheNativeAd", c1760n);
        this.aHi = new C1718e();
        this.aHe = appLovinNativeAdImpl;
        this.aHj = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Begin caching ad #" + this.aHe.getAdIdNumber() + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        Uri m9191p = m9191p(this.aHe.getIconUri());
        if (m9191p != null) {
            this.aHe.setIconUri(m9191p);
        }
        Uri m9191p2 = m9191p(this.aHe.getMainImageUri());
        if (m9191p2 != null) {
            this.aHe.setMainImageUri(m9191p2);
        }
        Uri m9191p3 = m9191p(this.aHe.getPrivacyIconUri());
        if (m9191p3 != null) {
            this.aHe.setPrivacyIconUri(m9191p3);
        }
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Finished caching ad #" + this.aHe.getAdIdNumber());
        }
        this.aHj.mo9192a(this.aHe);
    }

    /* renamed from: p */
    private Uri m9191p(Uri uri) {
        if (uri == null) {
            return null;
        }
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Attempting to cache resource: " + uri);
        }
        String m9589a = this.sdk.m9140Cc().m9589a(m8835rQ(), uri.toString(), this.aHe.getCachePrefix(), Collections.emptyList(), false, false, this.aHi);
        if (StringUtils.isValidString(m9589a)) {
            File m9586a = this.sdk.m9140Cc().m9586a(m9589a, m8835rQ());
            if (m9586a != null) {
                Uri fromFile = Uri.fromFile(m9586a);
                if (fromFile != null) {
                    return fromFile;
                }
                C1820x c1820x2 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(this.tag, "Unable to extract Uri from image file");
                }
            } else {
                C1820x c1820x3 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(this.tag, "Unable to retrieve File from cached image filename = " + m9589a);
                }
            }
        }
        return null;
    }
}
