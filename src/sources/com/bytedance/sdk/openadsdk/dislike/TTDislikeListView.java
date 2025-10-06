package com.bytedance.sdk.openadsdk.dislike;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.bannerexpress.C2880a;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.multipro.aidl.C3122a;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.AbstractBinderC3123a;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.BinderC3126d;
import com.bytedance.sdk.openadsdk.multipro.aidl.p274b.BinderC3132b;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class TTDislikeListView extends ListView {

    /* renamed from: a */
    protected IListenerManager f12483a;

    /* renamed from: b */
    private AdapterView.OnItemClickListener f12484b;

    /* renamed from: c */
    private String f12485c;

    /* renamed from: d */
    private String f12486d;

    /* renamed from: e */
    private final AdapterView.OnItemClickListener f12487e;

    public TTDislikeListView(Context context) {
        super(context);
        this.f12487e = new AdapterView.OnItemClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.TTDislikeListView.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
                if (TTDislikeListView.this.getAdapter() != null && TTDislikeListView.this.getAdapter().getItem(i2) != null && (TTDislikeListView.this.getAdapter().getItem(i2) instanceof FilterWord)) {
                    FilterWord filterWord = (FilterWord) TTDislikeListView.this.getAdapter().getItem(i2);
                    if (!filterWord.hasSecondOptions()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(filterWord);
                        if (!TextUtils.isEmpty(TTDislikeListView.this.f12485c)) {
                            C3055a.m17648a().m17649a(TTDislikeListView.this.f12485c, arrayList);
                        }
                        if (!TextUtils.isEmpty(TTDislikeListView.this.f12486d)) {
                            if (C3136b.m18071c()) {
                                TTDislikeListView.this.m17644a("onItemClickClosed");
                            } else {
                                C2880a.a m15919c = C2922h.m15900b().m15919c(TTDislikeListView.this.f12486d);
                                if (m15919c != null) {
                                    m15919c.mo14111a();
                                    C2922h.m15900b().m15925d(TTDislikeListView.this.f12486d);
                                }
                            }
                        }
                    }
                    try {
                        if (TTDislikeListView.this.f12484b != null) {
                            TTDislikeListView.this.f12484b.onItemClick(adapterView, view, i2, j2);
                            return;
                        }
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                throw new IllegalArgumentException("Adapter data is abnormal, it must be FilterWord");
            }
        };
        m17640a();
    }

    public void setMaterialMeta(String str) {
        this.f12485c = str;
    }

    /* renamed from: a */
    private void m17640a() {
        super.setOnItemClickListener(this.f12487e);
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.f12484b = onItemClickListener;
    }

    public void setClosedListenerKey(String str) {
        this.f12486d = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m17644a(final String str) {
        C3162aa.m18259c(new AbstractRunnableC2513h("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.dislike.TTDislikeListView.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (TextUtils.isEmpty(TTDislikeListView.this.f12486d)) {
                        return;
                    }
                    TTDislikeListView.this.m17647a(6).executeDisLikeClosedCallback(TTDislikeListView.this.f12486d, str);
                } catch (Throwable th) {
                    C2528l.m13483c("TTDislikeListView", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    /* renamed from: a */
    protected IListenerManager m17647a(int i2) {
        if (this.f12483a == null) {
            this.f12483a = AbstractBinderC3123a.asInterface(C3122a.m18038a().m18045a(i2));
        }
        return this.f12483a;
    }

    /* renamed from: a */
    public static void m17642a(final int i2, final String str, final C2880a.a aVar) {
        if (C3136b.m18071c()) {
            C3162aa.m18259c(new AbstractRunnableC2513h("DislikeClosed_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.dislike.TTDislikeListView.3
                @Override // java.lang.Runnable
                public void run() {
                    C3122a m18038a = C3122a.m18038a();
                    if (i2 != 6 || aVar == null) {
                        return;
                    }
                    try {
                        C2528l.m13477b("TTDislikeListView", "start registerDislikeClickCloseListener ! ");
                        BinderC3132b binderC3132b = new BinderC3132b(str, aVar);
                        IListenerManager asInterface = BinderC3126d.asInterface(m18038a.m18045a(6));
                        if (asInterface != null) {
                            asInterface.registerDisLikeClosedListener(str, binderC3132b);
                            C2528l.m13477b("TTDislikeListView", "end registerDislikeClickCloseListener ! ");
                        }
                    } catch (RemoteException e2) {
                        C2528l.m13490e("TTDislikeListView", e2.getMessage());
                        C2528l.m13477b("TTDislikeListView", "multiProcess registerDislikeClickCloseListener error");
                    }
                }
            }, 5);
        }
    }

    /* renamed from: a */
    public static void m17641a(final int i2, final String str) {
        if (C3136b.m18071c()) {
            C3162aa.m18259c(new AbstractRunnableC2513h("DislikeClosed_unregisterMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.dislike.TTDislikeListView.4
                @Override // java.lang.Runnable
                public void run() {
                    C3122a m18038a = C3122a.m18038a();
                    if (i2 == 6) {
                        try {
                            C2528l.m13477b("TTDislikeListView", "start unregisterDislikeClickCloseListener ! ");
                            IListenerManager asInterface = BinderC3126d.asInterface(m18038a.m18045a(6));
                            if (asInterface != null) {
                                asInterface.unregisterDisLikeClosedListener(str);
                                C2528l.m13477b("TTDislikeListView", "end unregisterDislikeClickCloseListener ! ");
                            }
                        } catch (RemoteException unused) {
                            C2528l.m13477b("TTDislikeListView", "multiProcess unregisterMultiProcessListener error");
                        }
                    }
                }
            }, 5);
        }
    }
}
