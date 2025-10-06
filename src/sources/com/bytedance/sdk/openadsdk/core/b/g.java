package com.bytedance.sdk.openadsdk.core.b;

import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.utils.i;

/* compiled from: VastClickListenerWrapper.java */
/* loaded from: classes2.dex */
public abstract class g extends c {

    /* renamed from: a, reason: collision with root package name */
    private final String f5886a;

    /* renamed from: b, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.core.g.a f5887b;

    /* renamed from: c, reason: collision with root package name */
    private c f5888c;

    public abstract void a();

    public g(String str, com.bytedance.sdk.openadsdk.core.g.a aVar) {
        this(str, aVar, null);
    }

    public g(String str, com.bytedance.sdk.openadsdk.core.g.a aVar, c cVar) {
        this.f5886a = str;
        this.f5887b = aVar;
        this.f5888c = cVar;
    }

    public void a(c cVar) {
        this.f5888c = cVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.b.c
    protected void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean z) {
        com.bytedance.sdk.openadsdk.core.g.a aVar = this.f5887b;
        if (aVar != null) {
            aVar.e(this.f5886a);
        }
        if (view != null) {
            if (view.getId() == i.f7719c) {
                view.setTag(570425345, "VAST_TITLE");
            } else if (view.getId() == i.f7723g) {
                view.setTag(570425345, "VAST_DESCRIPTION");
            } else {
                view.setTag(570425345, this.f5886a);
            }
        }
        c cVar = this.f5888c;
        if (cVar != null) {
            cVar.x = this.x;
            this.f5888c.y = this.y;
            this.f5888c.z = this.z;
            this.f5888c.A = this.z;
            this.f5888c.B = this.z;
            this.f5888c.a(view, f2, f3, f4, f5, sparseArray, z);
        }
        a();
    }

    @Override // com.bytedance.sdk.openadsdk.core.b.c, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return super.onTouch(view, motionEvent);
    }
}
