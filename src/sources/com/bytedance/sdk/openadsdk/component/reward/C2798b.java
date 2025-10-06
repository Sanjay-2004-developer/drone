package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2524h;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import java.util.Iterator;
import java.util.List;

/* compiled from: ContinueDownloadTask.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.b */
/* loaded from: classes2.dex */
public class C2798b extends AbstractRunnableC2513h {

    /* renamed from: a */
    private final List<? extends AbstractRunnableC2513h> f10342a;

    public C2798b(String str, List<? extends AbstractRunnableC2513h> list) {
        super(str);
        this.f10342a = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        List<? extends AbstractRunnableC2513h> list;
        if (C2531o.m13509c(C2985o.m16723a()) != 0 && (list = this.f10342a) != null) {
            Iterator<? extends AbstractRunnableC2513h> it = list.iterator();
            while (it.hasNext()) {
                C3162aa.m18252a(it.next(), 1);
                it.remove();
            }
        }
        try {
            C2524h.m13459a().removeCallbacks(this);
        } catch (Exception unused) {
        }
    }
}
