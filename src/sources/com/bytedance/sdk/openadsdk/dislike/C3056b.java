package com.bytedance.sdk.openadsdk.dislike;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.InterfaceC3005t;
import com.bytedance.sdk.openadsdk.dislike.DialogC3057c;
import com.bytedance.sdk.openadsdk.dislike.DialogC3059e;
import java.util.List;

/* compiled from: TTAdDislikeImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.dislike.b */
/* loaded from: classes2.dex */
public class C3056b implements InterfaceC3005t {

    /* renamed from: a */
    public DialogC3059e f12498a;

    /* renamed from: b */
    private final Context f12499b;

    /* renamed from: c */
    private DialogC3057c f12500c;

    /* renamed from: d */
    private boolean f12501d;

    /* renamed from: e */
    private InterfaceC3005t.a f12502e;

    public C3056b(Context context, String str, List<FilterWord> list, String str2) {
        if (!(context instanceof Activity)) {
            C2528l.m13485d("Dislike Initialization must use activity, please pass in TTAdManager.createAdNative(activity)");
        }
        this.f12499b = context;
        m17652a(str, list, str2);
    }

    /* renamed from: a */
    private void m17652a(String str, List<FilterWord> list, String str2) {
        this.f12500c = new DialogC3057c(this.f12499b, str, list);
        DialogC3059e dialogC3059e = new DialogC3059e(this.f12499b);
        this.f12498a = dialogC3059e;
        dialogC3059e.m17695a(str, str2);
        this.f12498a.m17694a(new DialogC3059e.a() { // from class: com.bytedance.sdk.openadsdk.dislike.b.1
            @Override // com.bytedance.sdk.openadsdk.dislike.DialogC3059e.a
            /* renamed from: a */
            public void mo14487a() {
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.DialogC3059e.a
            /* renamed from: b */
            public void mo14489b() {
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.DialogC3059e.a
            /* renamed from: c */
            public void mo14490c() {
                C3056b.this.mo16980a();
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.DialogC3059e.a
            /* renamed from: d */
            public void mo14491d() {
                C3056b.this.mo16980a();
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.DialogC3059e.a
            /* renamed from: a */
            public void mo14488a(int i2, FilterWord filterWord) {
                if (C3056b.this.f12502e != null) {
                    C3056b.this.f12502e.mo13782a(i2, filterWord.getName());
                }
                if (C3056b.this.f12502e != null) {
                    C3056b.this.f12502e.mo13781a();
                }
            }
        });
        this.f12500c.m17674a(new DialogC3057c.a() { // from class: com.bytedance.sdk.openadsdk.dislike.b.2
            @Override // com.bytedance.sdk.openadsdk.dislike.DialogC3057c.a
            /* renamed from: a */
            public void mo17660a() {
                C3056b.this.m17658a(true);
                if (C3056b.this.f12500c != null && C3056b.this.f12500c.isShowing()) {
                    C3056b.this.f12500c.dismiss();
                }
                C3056b.this.m17654c();
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.DialogC3057c.a
            /* renamed from: b */
            public void mo17662b() {
                C2528l.m13477b("TTAdDislikeImpl", "onDislikeShow: ");
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.DialogC3057c.a
            /* renamed from: a */
            public void mo17661a(int i2, FilterWord filterWord) {
                try {
                    if (!filterWord.hasSecondOptions() && C3056b.this.f12502e != null) {
                        C3056b.this.f12502e.mo13782a(i2, filterWord.getName());
                    }
                    C2528l.m13490e("TTAdDislikeImpl", "onDislikeSelected: " + i2 + ", " + filterWord.getName());
                } catch (Throwable th) {
                    C2528l.m13483c("TTAdDislikeImpl", "dislike callback selected error: ", th);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.DialogC3057c.a
            /* renamed from: c */
            public void mo17663c() {
                C2528l.m13490e("TTAdDislikeImpl", "onDislikeDismiss: ");
                try {
                    if (C3056b.this.f12502e != null) {
                        C3056b.this.f12502e.mo13781a();
                    }
                } catch (Throwable th) {
                    C2528l.m13483c("TTAdDislikeImpl", "dislike callback cancel error: ", th);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.DialogC3057c.a
            /* renamed from: d */
            public void mo17664d() {
                C2528l.m13490e("TTAdDislikeImpl", "onDislikeOptionBack: ");
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3005t
    /* renamed from: a */
    public void mo16980a() {
        Context context = this.f12499b;
        if (!((context instanceof Activity) && !((Activity) context).isFinishing()) || this.f12500c.isShowing()) {
            return;
        }
        this.f12500c.show();
    }

    /* renamed from: a */
    public void m17657a(String str, List<FilterWord> list) {
        this.f12500c.m17676a(str, list);
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3005t
    /* renamed from: a */
    public void mo16981a(InterfaceC3005t.a aVar) {
        this.f12502e = aVar;
    }

    /* renamed from: a */
    public void m17656a(String str) {
        DialogC3057c dialogC3057c = this.f12500c;
        if (dialogC3057c != null) {
            dialogC3057c.m17675a(str);
        }
    }

    /* renamed from: b */
    public boolean m17659b() {
        return this.f12501d;
    }

    /* renamed from: a */
    public void m17658a(boolean z) {
        this.f12501d = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m17654c() {
        if ((this.f12499b instanceof Activity) && (!((Activity) r0).isFinishing()) && !this.f12498a.isShowing()) {
            this.f12498a.show();
        }
    }
}
