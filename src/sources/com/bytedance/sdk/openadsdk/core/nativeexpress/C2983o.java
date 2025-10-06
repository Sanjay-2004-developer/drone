package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.model.C2936i;
import com.bytedance.sdk.openadsdk.core.p240b.C2861f;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* compiled from: ViewGestureDetector.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.o */
/* loaded from: classes2.dex */
public class C2983o extends GestureDetector {

    /* renamed from: a */
    private final a f11756a;

    /* renamed from: b */
    private final C2861f f11757b;

    public C2983o(Context context) {
        this(context, new a());
    }

    public C2983o(Context context, a aVar) {
        super(context, aVar);
        this.f11756a = aVar;
        this.f11757b = new C2861f();
        setIsLongpressEnabled(false);
    }

    /* renamed from: a */
    void m16697a() {
        this.f11756a.m16699a();
    }

    /* renamed from: b */
    public boolean m16698b() {
        return this.f11756a.m16700b();
    }

    /* renamed from: a */
    public C2936i m16696a(Context context, View view, View view2) {
        if (this.f11757b == null) {
            return new C2936i.a().m16071a();
        }
        return new C2936i.a().m16084f(this.f11757b.f10826a).m16082e(this.f11757b.f10827b).m16079d(this.f11757b.f10828c).m16076c(this.f11757b.f10829d).m16074b(this.f11757b.f10830e).m16066a(this.f11757b.f10831f).m16075b(C3165ad.m18371a(view)).m16070a(C3165ad.m18371a(view2)).m16078c(C3165ad.m18386c(view)).m16081d(C3165ad.m18386c(view2)).m16080d(this.f11757b.f10832g).m16083e(this.f11757b.f10833h).m16085f(this.f11757b.f10834i).m16067a(this.f11757b.f10836l).m16073b(C2922h.m15900b().m15915a() ? 1 : 2).m16068a("vessel").m16064a(C3165ad.m18390e(context)).m16077c(C3165ad.m18394g(context)).m16072b(C3165ad.m18392f(context)).m16071a();
    }

    @Override // android.view.GestureDetector
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f11757b.m15501a(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    /* compiled from: ViewGestureDetector.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.o$a */
    static class a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        boolean f11758a = false;

        a() {
        }

        /* renamed from: a */
        void m16699a() {
            this.f11758a = false;
        }

        /* renamed from: b */
        boolean m16700b() {
            return this.f11758a;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            this.f11758a = true;
            return super.onSingleTapUp(motionEvent);
        }
    }
}
