package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.component.utils.C2524h;
import com.bytedance.sdk.component.utils.C2526j;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class EmptyView extends View implements HandlerC2540x.a {

    /* renamed from: a */
    private boolean f10734a;

    /* renamed from: b */
    private boolean f10735b;

    /* renamed from: c */
    private InterfaceC2851a f10736c;

    /* renamed from: d */
    private View f10737d;

    /* renamed from: e */
    private List<View> f10738e;

    /* renamed from: f */
    private List<View> f10739f;

    /* renamed from: g */
    private boolean f10740g;

    /* renamed from: h */
    private int f10741h;

    /* renamed from: i */
    private final Handler f10742i;

    /* renamed from: j */
    private final AtomicBoolean f10743j;

    /* renamed from: k */
    private ViewTreeObserver.OnGlobalLayoutListener f10744k;

    /* renamed from: l */
    private boolean f10745l;

    /* renamed from: m */
    private final Runnable f10746m;

    /* renamed from: com.bytedance.sdk.openadsdk.core.EmptyView$a */
    public interface InterfaceC2851a {
        /* renamed from: a */
        void mo15430a();

        /* renamed from: a */
        void mo15431a(View view);

        /* renamed from: a */
        void mo15432a(boolean z);

        /* renamed from: b */
        void mo15433b();
    }

    public EmptyView(Context context, View view) {
        super(C2985o.m16723a());
        this.f10742i = new HandlerC2540x(C2926l.m15960b().getLooper(), this);
        this.f10743j = new AtomicBoolean(true);
        this.f10745l = false;
        this.f10746m = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.EmptyView.3
            @Override // java.lang.Runnable
            public void run() {
                if (EmptyView.this.f10736c != null) {
                    EmptyView.this.f10736c.mo15431a(EmptyView.this.f10737d);
                }
            }
        };
        this.f10737d = view;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        this.f10744k = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.EmptyView.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (EmptyView.this.f10745l) {
                    return;
                }
                EmptyView.this.m15425e();
                EmptyView.this.m15423d();
            }
        };
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        InterfaceC2851a interfaceC2851a = this.f10736c;
        if (interfaceC2851a != null) {
            interfaceC2851a.mo15432a(z);
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f10740g = false;
        m15418b();
        if (this.f10744k != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(this.f10744k);
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        m15418b();
    }

    /* renamed from: b */
    private void m15418b() {
        InterfaceC2851a interfaceC2851a;
        if (!this.f10743j.getAndSet(false) || (interfaceC2851a = this.f10736c) == null) {
            return;
        }
        interfaceC2851a.mo15430a();
    }

    /* renamed from: c */
    private void m15420c() {
        InterfaceC2851a interfaceC2851a;
        if (this.f10743j.getAndSet(true) || (interfaceC2851a = this.f10736c) == null) {
            return;
        }
        interfaceC2851a.mo15433b();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m15425e();
        this.f10740g = true;
        m15420c();
        m15416a(false);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        m15420c();
    }

    public void setRefClickViews(List<View> list) {
        this.f10738e = list;
    }

    public void setRefCreativeViews(List<View> list) {
        this.f10739f = list;
    }

    /* renamed from: a */
    public void m15428a() {
        m15429a(this.f10738e, (AbstractViewOnClickListenerC2858c) null);
        m15429a(this.f10739f, (AbstractViewOnClickListenerC2858c) null);
    }

    /* renamed from: a */
    public void m15429a(List<View> list, AbstractViewOnClickListenerC2858c abstractViewOnClickListenerC2858c) {
        if (C2526j.m13464b(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(abstractViewOnClickListenerC2858c);
                    view.setOnTouchListener(abstractViewOnClickListenerC2858c);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m15423d() {
        if (!this.f10735b || this.f10734a) {
            return;
        }
        this.f10734a = true;
        this.f10742i.sendEmptyMessage(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m15425e() {
        if (this.f10734a) {
            this.f10742i.removeCallbacksAndMessages(null);
            this.f10734a = false;
        }
    }

    public void setNeedCheckingShow(boolean z) {
        this.f10735b = z;
        if (!z && this.f10734a) {
            m15425e();
        } else {
            if (!z || this.f10734a) {
                return;
            }
            m15423d();
        }
    }

    public void setCallback(InterfaceC2851a interfaceC2851a) {
        this.f10736c = interfaceC2851a;
    }

    public void setAdType(int i2) {
        this.f10741h = i2;
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC2540x.a
    /* renamed from: a */
    public void mo10470a(Message message) {
        if (message.what == 1 && this.f10734a) {
            if (m15427f() && C3047y.m17611a(this.f10737d, 20, this.f10741h)) {
                m15425e();
                this.f10745l = true;
                C2926l.m15961c().post(this.f10746m);
                m15416a(true);
                return;
            }
            this.f10742i.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    /* renamed from: f */
    private boolean m15427f() {
        View view = this.f10737d;
        if (view instanceof NativeExpressView) {
            return ((NativeExpressView) view).m16606p();
        }
        return true;
    }

    /* renamed from: a */
    private void m15416a(final boolean z) {
        final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        C2524h.m13460b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.EmptyView.2
            @Override // java.lang.Runnable
            public void run() {
                ViewTreeObserver viewTreeObserver2;
                if (EmptyView.this.f10744k != null && (viewTreeObserver2 = viewTreeObserver) != null) {
                    try {
                        viewTreeObserver2.removeOnGlobalLayoutListener(EmptyView.this.f10744k);
                    } catch (Exception unused) {
                    }
                }
                if (z) {
                    EmptyView.this.f10744k = null;
                }
            }
        });
    }
}
