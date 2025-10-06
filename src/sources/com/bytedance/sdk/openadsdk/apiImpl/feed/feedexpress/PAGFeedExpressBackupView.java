package com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.apiImpl.feed.C2676a;
import com.bytedance.sdk.openadsdk.core.model.C2940m;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;

/* loaded from: classes2.dex */
public class PAGFeedExpressBackupView extends BackupView {

    /* renamed from: a */
    private NativeExpressView f9374a;

    /* renamed from: m */
    private C2676a f9375m;

    public PAGFeedExpressBackupView(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    /* renamed from: a */
    protected void mo14087a(View view, int i2, C2940m c2940m) {
        NativeExpressView nativeExpressView = this.f9374a;
        if (nativeExpressView != null) {
            nativeExpressView.mo11426a(view, i2, c2940m);
        }
    }

    /* renamed from: a */
    public void m14088a(NativeExpressView nativeExpressView) {
        this.f9374a = nativeExpressView;
        nativeExpressView.addView(this, new FrameLayout.LayoutParams(-1, -1));
    }

    public void setExtraFuncationHelper(C2676a c2676a) {
        this.f9375m = c2676a;
    }
}
