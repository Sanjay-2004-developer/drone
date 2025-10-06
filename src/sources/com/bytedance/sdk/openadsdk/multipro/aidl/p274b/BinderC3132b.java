package com.bytedance.sdk.openadsdk.multipro.aidl.p274b;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import com.bytedance.sdk.openadsdk.core.bannerexpress.C2880a;
import com.bytedance.sdk.openadsdk.dislike.TTDislikeListView;
import com.bytedance.sdk.openadsdk.utils.C3162aa;

/* compiled from: DislikeClosedListenerImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.b.b */
/* loaded from: classes2.dex */
public class BinderC3132b extends IDislikeClosedListener.Stub {

    /* renamed from: a */
    private final C2880a.a f12940a;

    /* renamed from: b */
    private final String f12941b;

    public BinderC3132b(String str, C2880a.a aVar) {
        this.f12941b = str;
        this.f12940a = aVar;
    }

    @Override // com.bytedance.sdk.openadsdk.IDislikeClosedListener
    public void onItemClickClosed() throws RemoteException {
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.b.1
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC3132b.this.f12940a != null) {
                    BinderC3132b.this.f12940a.mo14111a();
                    TTDislikeListView.m17641a(6, BinderC3132b.this.f12941b);
                }
            }
        });
    }
}
