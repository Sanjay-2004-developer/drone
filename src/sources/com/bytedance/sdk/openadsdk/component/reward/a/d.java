package com.bytedance.sdk.openadsdk.component.reward.a;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.model.q;
import org.json.JSONObject;

/* compiled from: RewardFullDownloadManager.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    com.com.bytedance.overseas.sdk.a.c f5241a;

    /* renamed from: b, reason: collision with root package name */
    private final q f5242b;

    /* renamed from: c, reason: collision with root package name */
    private final String f5243c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f5244d;

    /* renamed from: e, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.component.reward.a.a f5245e;

    /* compiled from: RewardFullDownloadManager.java */
    public interface a {
        void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, int i2, int i3, int i4);

        void a(String str, JSONObject jSONObject);
    }

    public d(com.bytedance.sdk.openadsdk.component.reward.a.a aVar) {
        this.f5245e = aVar;
        this.f5242b = aVar.f5216a;
        this.f5243c = aVar.f5222g;
    }

    public void a() {
        if (this.f5244d) {
            return;
        }
        this.f5244d = true;
        d();
    }

    private void d() {
        if (!com.bytedance.sdk.openadsdk.multipro.b.c() && this.f5242b.M() == 4) {
            this.f5241a = com.com.bytedance.overseas.sdk.a.d.a(this.f5245e.W, this.f5242b, this.f5243c);
        }
        if (this.f5241a == null) {
            this.f5241a = com.com.bytedance.overseas.sdk.a.d.a(this.f5245e.V, this.f5242b, this.f5243c);
        }
    }

    public void b() {
        com.com.bytedance.overseas.sdk.a.c cVar = this.f5241a;
        if (cVar != null) {
            cVar.d();
        }
    }

    public com.com.bytedance.overseas.sdk.a.c c() {
        return this.f5241a;
    }

    public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, int i2, int i3, int i4, a aVar) {
        if (this.f5241a != null) {
            int id = view.getId();
            if (id == com.bytedance.sdk.openadsdk.utils.i.f7721e) {
                aVar.a("click_play_star_level", null);
                return;
            }
            if (id == com.bytedance.sdk.openadsdk.utils.i.f7720d) {
                aVar.a("click_play_star_nums", null);
                return;
            } else if (id == com.bytedance.sdk.openadsdk.utils.i.f7719c) {
                aVar.a("click_play_source", null);
                return;
            } else {
                if (id == com.bytedance.sdk.openadsdk.utils.i.f7718b) {
                    aVar.a("click_play_logo", null);
                    return;
                }
                return;
            }
        }
        aVar.a(view, f2, f3, f4, f5, sparseArray, i2, i3, i4);
    }
}
