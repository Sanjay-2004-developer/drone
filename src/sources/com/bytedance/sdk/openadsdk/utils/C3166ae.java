package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.C3047y;
import java.util.List;

/* compiled from: ViewUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.ae */
/* loaded from: classes2.dex */
public class C3166ae {

    /* compiled from: ViewUtils.java */
    /* renamed from: com.bytedance.sdk.openadsdk.utils.ae$b */
    public interface b {
        /* renamed from: a */
        void mo15586a();

        /* renamed from: a */
        void mo15587a(View view, boolean z);

        /* renamed from: a */
        void mo15588a(boolean z);

        /* renamed from: b */
        void mo15589b();
    }

    /* renamed from: a */
    public static void m18404a(final ViewGroup viewGroup, boolean z, int i2, b bVar, List<ViewGroup> list) {
        viewGroup.setTag(520093765, bVar);
        viewGroup.setTag(520093766, Integer.valueOf(i2));
        if (viewGroup.getTag(520093764) == true) {
            return;
        }
        final a aVar = new a(viewGroup);
        if (list != null && list.size() > 0) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                list.get(i3).setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.ae.1
                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                    public void onChildViewAdded(View view, View view2) {
                        a.this.f13072a = view2;
                    }

                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                    public void onChildViewRemoved(View view, View view2) {
                        a.this.f13072a = null;
                    }
                });
            }
        }
        viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
        if (z) {
            viewGroup.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.utils.ae.2
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public void onScrollChanged() {
                    try {
                        b bVar2 = (b) viewGroup.getTag(520093765);
                        ViewGroup viewGroup2 = viewGroup;
                        C3166ae.m18406b(viewGroup2, bVar2, (Integer) viewGroup2.getTag(520093766));
                    } catch (Exception e2) {
                        ApmHelper.reportCustomError("onScrollChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e2);
                    }
                }
            });
        }
        viewGroup.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.ae.3
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public void onWindowFocusChanged(boolean z2) {
                try {
                    b bVar2 = (b) viewGroup.getTag(520093765);
                    if (bVar2 != null) {
                        bVar2.mo15588a(z2);
                        ViewGroup viewGroup2 = viewGroup;
                        C3166ae.m18406b(viewGroup2, bVar2, (Integer) viewGroup2.getTag(520093766));
                    }
                } catch (Exception e2) {
                    ApmHelper.reportCustomError("onWindowFocusChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e2);
                }
            }
        });
        viewGroup.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.ae.4
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                b bVar2 = (b) viewGroup.getTag(520093765);
                if (bVar2 != null) {
                    bVar2.mo15586a();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                b bVar2 = (b) viewGroup.getTag(520093765);
                if (bVar2 != null) {
                    bVar2.mo15589b();
                }
            }
        });
        viewGroup.setTag(520093764, true);
    }

    /* compiled from: ViewUtils.java */
    /* renamed from: com.bytedance.sdk.openadsdk.utils.ae$a */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a */
        View f13072a = null;

        /* renamed from: b */
        final /* synthetic */ ViewGroup f13073b;

        a(ViewGroup viewGroup) {
            this.f13073b = viewGroup;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            try {
                b bVar = (b) this.f13073b.getTag(520093765);
                if (this.f13072a != null) {
                    Rect rect = new Rect();
                    this.f13072a.getGlobalVisibleRect(rect);
                    Rect rect2 = new Rect();
                    this.f13073b.getGlobalVisibleRect(rect2);
                    if (rect.contains(rect2)) {
                        if (bVar != null) {
                            bVar.mo15587a(this.f13073b, false);
                        }
                        this.f13073b.setTag(520093763, false);
                        return;
                    } else {
                        if (bVar != null) {
                            bVar.mo15587a(this.f13073b, true);
                        }
                        this.f13073b.setTag(520093763, true);
                        return;
                    }
                }
                ViewGroup viewGroup = this.f13073b;
                C3166ae.m18406b(viewGroup, bVar, (Integer) viewGroup.getTag(520093766));
            } catch (Exception e2) {
                ApmHelper.reportCustomError("onGlobalLayout exception " + this.f13073b.getTag(520093765), "ViewUtils", e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m18406b(View view, b bVar, Integer num) {
        if (bVar == null) {
            return;
        }
        if (num == null) {
            num = 0;
        }
        if (m18405a(view, num.intValue())) {
            bVar.mo15587a(view, true);
        }
    }

    /* renamed from: a */
    private static boolean m18405a(View view, int i2) {
        return C3047y.m17611a(view, 20, i2);
    }
}
