package sg.bigo.ads.core.mraid;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.objectweb.asm.Opcodes;
import sg.bigo.ads.common.utils.u;

/* loaded from: classes4.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    final WeakReference<View> f19890a;

    /* renamed from: d, reason: collision with root package name */
    b f19893d;

    /* renamed from: e, reason: collision with root package name */
    boolean f19894e;

    /* renamed from: i, reason: collision with root package name */
    private final ViewTreeObserver.OnPreDrawListener f19898i;

    /* renamed from: j, reason: collision with root package name */
    private WeakReference<ViewTreeObserver> f19899j;

    /* renamed from: f, reason: collision with root package name */
    float f19895f = -1.0f;

    /* renamed from: g, reason: collision with root package name */
    Rect f19896g = new Rect();

    /* renamed from: h, reason: collision with root package name */
    boolean f19897h = false;

    /* renamed from: c, reason: collision with root package name */
    final Handler f19892c = new Handler();

    /* renamed from: b, reason: collision with root package name */
    final a f19891b = new a();

    class a implements Runnable {
        a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x00a9  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00be  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00e6  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 265
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.mraid.q.a.run():void");
        }
    }

    public interface b {
        void a(boolean z, sg.bigo.ads.core.mraid.b bVar);
    }

    public q(View view) {
        String str;
        this.f19890a = new WeakReference<>(view);
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: sg.bigo.ads.core.mraid.q.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                q qVar = q.this;
                if (!qVar.f19894e) {
                    qVar.f19894e = true;
                    qVar.f19892c.postDelayed(qVar.f19891b, 500L);
                }
                return true;
            }
        };
        this.f19898i = onPreDrawListener;
        this.f19899j = new WeakReference<>(null);
        Context context = view.getContext();
        ViewTreeObserver viewTreeObserver = this.f19899j.get();
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            View a2 = u.a(context, view);
            if (a2 == null) {
                str = "Unable to set Visibility Tracker due to no available root view.";
            } else {
                ViewTreeObserver viewTreeObserver2 = a2.getViewTreeObserver();
                if (viewTreeObserver2.isAlive()) {
                    this.f19899j = new WeakReference<>(viewTreeObserver2);
                    viewTreeObserver2.addOnPreDrawListener(onPreDrawListener);
                    return;
                }
                str = "Visibility Tracker was unable to track views because the root view tree observer was not alive";
            }
            sg.bigo.ads.common.k.a.a(0, "VisibilityTracker", str);
        }
    }

    static Rect a(Rect rect, int i2) {
        return new Rect((rect.left * Opcodes.IF_ICMPNE) / i2, (rect.top * Opcodes.IF_ICMPNE) / i2, (rect.right * Opcodes.IF_ICMPNE) / i2, (rect.bottom * Opcodes.IF_ICMPNE) / i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r12v5 */
    static /* synthetic */ Pair a(Rect rect, View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ViewGroup viewGroup = (ViewGroup) view.getRootView();
        loop0: while (true) {
            View view2 = view;
            view = (ViewGroup) view.getParent();
            while (true) {
                if (view == 0) {
                    z = false;
                    break loop0;
                }
                z = true;
                if (view.getAlpha() == 0.0f) {
                    break loop0;
                }
                for (int indexOfChild = view.indexOfChild(view2) + 1; indexOfChild < view.getChildCount(); indexOfChild++) {
                    View childAt = view.getChildAt(indexOfChild);
                    if (childAt.getVisibility() == 0) {
                        Rect rect2 = new Rect();
                        childAt.getGlobalVisibleRect(rect2);
                        if (Rect.intersects(rect, rect2)) {
                            arrayList.add(new Rect(Math.max(rect.left, rect2.left), Math.max(rect.top, rect2.top), Math.min(rect.right, rect2.right), Math.min(rect.bottom, rect2.bottom)));
                        }
                    }
                }
                if (view != viewGroup) {
                    break;
                }
                view = 0;
            }
        }
        return new Pair(Boolean.valueOf(z), arrayList);
    }

    static /* synthetic */ List a(List list, int i2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a((Rect) it.next(), i2));
        }
        return arrayList;
    }
}
