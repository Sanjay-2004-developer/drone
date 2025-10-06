package com.bytedance.sdk.openadsdk.dislike;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.dislike.c;
import com.bytedance.sdk.openadsdk.dislike.e;
import java.util.List;

/* compiled from: TTAdDislikeImpl.java */
/* loaded from: classes2.dex */
public class b implements t {

    /* renamed from: a, reason: collision with root package name */
    public e f7219a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f7220b;

    /* renamed from: c, reason: collision with root package name */
    private c f7221c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f7222d;

    /* renamed from: e, reason: collision with root package name */
    private t.a f7223e;

    public b(Context context, String str, List<FilterWord> list, String str2) {
        if (!(context instanceof Activity)) {
            l.d("Dislike Initialization must use activity, please pass in TTAdManager.createAdNative(activity)");
        }
        this.f7220b = context;
        a(str, list, str2);
    }

    private void a(String str, List<FilterWord> list, String str2) {
        this.f7221c = new c(this.f7220b, str, list);
        e eVar = new e(this.f7220b);
        this.f7219a = eVar;
        eVar.a(str, str2);
        this.f7219a.a(new e.a() { // from class: com.bytedance.sdk.openadsdk.dislike.b.1
            @Override // com.bytedance.sdk.openadsdk.dislike.e.a
            public void a() {
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.e.a
            public void b() {
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.e.a
            public void c() {
                b.this.a();
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.e.a
            public void d() {
                b.this.a();
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.e.a
            public void a(int i2, FilterWord filterWord) {
                if (b.this.f7223e != null) {
                    b.this.f7223e.a(i2, filterWord.getName());
                }
                if (b.this.f7223e != null) {
                    b.this.f7223e.a();
                }
            }
        });
        this.f7221c.a(new c.a() { // from class: com.bytedance.sdk.openadsdk.dislike.b.2
            @Override // com.bytedance.sdk.openadsdk.dislike.c.a
            public void a() {
                b.this.a(true);
                if (b.this.f7221c != null && b.this.f7221c.isShowing()) {
                    b.this.f7221c.dismiss();
                }
                b.this.c();
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.c.a
            public void b() {
                l.b("TTAdDislikeImpl", "onDislikeShow: ");
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.c.a
            public void a(int i2, FilterWord filterWord) {
                try {
                    if (!filterWord.hasSecondOptions() && b.this.f7223e != null) {
                        b.this.f7223e.a(i2, filterWord.getName());
                    }
                    l.e("TTAdDislikeImpl", "onDislikeSelected: " + i2 + ", " + filterWord.getName());
                } catch (Throwable th) {
                    l.c("TTAdDislikeImpl", "dislike callback selected error: ", th);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.c.a
            public void c() {
                l.e("TTAdDislikeImpl", "onDislikeDismiss: ");
                try {
                    if (b.this.f7223e != null) {
                        b.this.f7223e.a();
                    }
                } catch (Throwable th) {
                    l.c("TTAdDislikeImpl", "dislike callback cancel error: ", th);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.c.a
            public void d() {
                l.e("TTAdDislikeImpl", "onDislikeOptionBack: ");
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.t
    public void a() {
        Context context = this.f7220b;
        if (!((context instanceof Activity) && !((Activity) context).isFinishing()) || this.f7221c.isShowing()) {
            return;
        }
        this.f7221c.show();
    }

    public void a(String str, List<FilterWord> list) {
        this.f7221c.a(str, list);
    }

    @Override // com.bytedance.sdk.openadsdk.core.t
    public void a(t.a aVar) {
        this.f7223e = aVar;
    }

    public void a(String str) {
        c cVar = this.f7221c;
        if (cVar != null) {
            cVar.a(str);
        }
    }

    public boolean b() {
        return this.f7222d;
    }

    public void a(boolean z) {
        this.f7222d = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if ((this.f7220b instanceof Activity) && (!((Activity) r0).isFinishing()) && !this.f7219a.isShowing()) {
            this.f7219a.show();
        }
    }
}
