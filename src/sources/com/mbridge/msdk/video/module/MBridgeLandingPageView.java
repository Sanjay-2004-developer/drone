package com.mbridge.msdk.video.module;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.URLUtil;
import android.webkit.WebView;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.mbsignalcommon.base.InterfaceC7861a;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.video.signal.factory.C8506b;

/* loaded from: classes4.dex */
public class MBridgeLandingPageView extends MBridgeH5EndCardView {
    public MBridgeLandingPageView(Context context) {
        super(context);
    }

    public MBridgeLandingPageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView, com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        super.init(context);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    /* renamed from: a */
    protected final String mo28313a() {
        if (this.f23610b != null) {
            return C7361b.m24529a(this.f23610b.getClickURL(), "-999", "-999");
        }
        return null;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    public void preLoadData(C8506b c8506b) {
        if (this.f23614f) {
            this.f23700q.setFilter(new C8337a());
        }
        super.preLoadData(c8506b);
        setVisibility(0);
        setCloseVisible(0);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    public void webviewshow() {
        try {
            C7712aa.m26192a(MBridgeBaseView.TAG, "webviewshow");
            C7883g.m27078a().m27080a((WebView) this.f23700q, "webviewshow", "");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: com.mbridge.msdk.video.module.MBridgeLandingPageView$a */
    private static final class C8337a implements InterfaceC7861a {
        private C8337a() {
        }

        @Override // com.mbridge.msdk.mbsignalcommon.base.InterfaceC7861a
        /* renamed from: a */
        public final boolean mo27017a(String str) {
            if (TextUtils.isEmpty(str) || URLUtil.isNetworkUrl(str)) {
                return false;
            }
            C7716ae.m26229a(C7535b.m25216d().m25238g(), str, (BaseTrackingListener) null);
            return true;
        }
    }
}
