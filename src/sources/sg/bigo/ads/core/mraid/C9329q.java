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
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9136u;

/* renamed from: sg.bigo.ads.core.mraid.q */
/* loaded from: classes4.dex */
public final class C9329q {

    /* renamed from: a */
    final WeakReference<View> f27776a;

    /* renamed from: d */
    b f27779d;

    /* renamed from: e */
    boolean f27780e;

    /* renamed from: i */
    private final ViewTreeObserver.OnPreDrawListener f27784i;

    /* renamed from: j */
    private WeakReference<ViewTreeObserver> f27785j;

    /* renamed from: f */
    float f27781f = -1.0f;

    /* renamed from: g */
    Rect f27782g = new Rect();

    /* renamed from: h */
    boolean f27783h = false;

    /* renamed from: c */
    final Handler f27778c = new Handler();

    /* renamed from: b */
    final a f27777b = new a();

    /* renamed from: sg.bigo.ads.core.mraid.q$a */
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
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.mraid.C9329q.a.run():void");
        }
    }

    /* renamed from: sg.bigo.ads.core.mraid.q$b */
    public interface b {
        /* renamed from: a */
        void mo31439a(boolean z, C9314b c9314b);
    }

    public C9329q(View view) {
        String str;
        this.f27776a = new WeakReference<>(view);
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: sg.bigo.ads.core.mraid.q.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                C9329q c9329q = C9329q.this;
                if (!c9329q.f27780e) {
                    c9329q.f27780e = true;
                    c9329q.f27778c.postDelayed(c9329q.f27777b, 500L);
                }
                return true;
            }
        };
        this.f27784i = onPreDrawListener;
        this.f27785j = new WeakReference<>(null);
        Context context = view.getContext();
        ViewTreeObserver viewTreeObserver = this.f27785j.get();
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            View m30808a = C9136u.m30808a(context, view);
            if (m30808a == null) {
                str = "Unable to set Visibility Tracker due to no available root view.";
            } else {
                ViewTreeObserver viewTreeObserver2 = m30808a.getViewTreeObserver();
                if (viewTreeObserver2.isAlive()) {
                    this.f27785j = new WeakReference<>(viewTreeObserver2);
                    viewTreeObserver2.addOnPreDrawListener(onPreDrawListener);
                    return;
                }
                str = "Visibility Tracker was unable to track views because the root view tree observer was not alive";
            }
            C9080a.m30532a(0, "VisibilityTracker", str);
        }
    }

    /* renamed from: a */
    static Rect m31509a(Rect rect, int i2) {
        return new Rect((rect.left * Opcodes.IF_ICMPNE) / i2, (rect.top * Opcodes.IF_ICMPNE) / i2, (rect.right * Opcodes.IF_ICMPNE) / i2, (rect.bottom * Opcodes.IF_ICMPNE) / i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* renamed from: a */
    static /* synthetic */ Pair m31510a(Rect rect, View view) {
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

    /* renamed from: a */
    static /* synthetic */ List m31511a(List list, int i2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m31509a((Rect) it.next(), i2));
        }
        return arrayList;
    }
}
