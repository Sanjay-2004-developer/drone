package com.bytedance.sdk.openadsdk.core.p240b;

import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import com.bytedance.sdk.openadsdk.core.p246g.C2898a;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* compiled from: VastClickListenerWrapper.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.b.g */
/* loaded from: classes2.dex */
public abstract class AbstractC2862g extends AbstractViewOnClickListenerC2858c {

    /* renamed from: a */
    private final String f10839a;

    /* renamed from: b */
    private final C2898a f10840b;

    /* renamed from: c */
    private AbstractViewOnClickListenerC2858c f10841c;

    /* renamed from: a */
    public abstract void mo15051a();

    public AbstractC2862g(String str, C2898a c2898a) {
        this(str, c2898a, null);
    }

    public AbstractC2862g(String str, C2898a c2898a, AbstractViewOnClickListenerC2858c abstractViewOnClickListenerC2858c) {
        this.f10839a = str;
        this.f10840b = c2898a;
        this.f10841c = abstractViewOnClickListenerC2858c;
    }

    /* renamed from: a */
    public void m15502a(AbstractViewOnClickListenerC2858c abstractViewOnClickListenerC2858c) {
        this.f10841c = abstractViewOnClickListenerC2858c;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c
    /* renamed from: a */
    protected void mo13882a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, boolean z) {
        C2898a c2898a = this.f10840b;
        if (c2898a != null) {
            c2898a.m15696e(this.f10839a);
        }
        if (view != null) {
            if (view.getId() == C3174i.f13191c) {
                view.setTag(570425345, "VAST_TITLE");
            } else if (view.getId() == C3174i.f13195g) {
                view.setTag(570425345, "VAST_DESCRIPTION");
            } else {
                view.setTag(570425345, this.f10839a);
            }
        }
        AbstractViewOnClickListenerC2858c abstractViewOnClickListenerC2858c = this.f10841c;
        if (abstractViewOnClickListenerC2858c != null) {
            abstractViewOnClickListenerC2858c.f10813x = this.f10813x;
            this.f10841c.f10814y = this.f10814y;
            this.f10841c.f10815z = this.f10815z;
            this.f10841c.f10802A = this.f10815z;
            this.f10841c.f10803B = this.f10815z;
            this.f10841c.mo13882a(view, f2, f3, f4, f5, sparseArray, z);
        }
        mo15051a();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return super.onTouch(view, motionEvent);
    }
}
