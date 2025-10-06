package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.i;
import com.bytedance.sdk.openadsdk.utils.ad;

/* compiled from: ViewGestureDetector.java */
/* loaded from: classes2.dex */
public class o extends GestureDetector {

    /* renamed from: a, reason: collision with root package name */
    private final a f6650a;

    /* renamed from: b, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.core.b.f f6651b;

    public o(Context context) {
        this(context, new a());
    }

    public o(Context context, a aVar) {
        super(context, aVar);
        this.f6650a = aVar;
        this.f6651b = new com.bytedance.sdk.openadsdk.core.b.f();
        setIsLongpressEnabled(false);
    }

    void a() {
        this.f6650a.a();
    }

    public boolean b() {
        return this.f6650a.b();
    }

    public com.bytedance.sdk.openadsdk.core.model.i a(Context context, View view, View view2) {
        if (this.f6651b == null) {
            return new i.a().a();
        }
        return new i.a().f(this.f6651b.f5873a).e(this.f6651b.f5874b).d(this.f6651b.f5875c).c(this.f6651b.f5876d).b(this.f6651b.f5877e).a(this.f6651b.f5878f).b(ad.a(view)).a(ad.a(view2)).c(ad.c(view)).d(ad.c(view2)).d(this.f6651b.f5879g).e(this.f6651b.f5880h).f(this.f6651b.f5881i).a(this.f6651b.f5883l).b(com.bytedance.sdk.openadsdk.core.h.b().a() ? 1 : 2).a("vessel").a(ad.e(context)).c(ad.g(context)).b(ad.f(context)).a();
    }

    @Override // android.view.GestureDetector
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f6651b.a(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    /* compiled from: ViewGestureDetector.java */
    static class a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a, reason: collision with root package name */
        boolean f6652a = false;

        a() {
        }

        void a() {
            this.f6652a = false;
        }

        boolean b() {
            return this.f6652a;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            this.f6652a = true;
            return super.onSingleTapUp(motionEvent);
        }
    }
}
