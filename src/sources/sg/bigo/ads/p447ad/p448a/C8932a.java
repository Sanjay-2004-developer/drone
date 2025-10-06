package sg.bigo.ads.p447ad.p448a;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.api.AbstractC8990a;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.NativeAdView;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.p454a.InterfaceC9000j;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9136u;
import sg.bigo.ads.core.adview.InterfaceC9241g;
import sg.bigo.ads.core.p497c.C9249a;
import sg.bigo.ads.p447ad.p448a.p449a.C8933a;
import sg.bigo.ads.p447ad.p448a.p449a.C8934b;

/* renamed from: sg.bigo.ads.ad.a.a */
/* loaded from: classes4.dex */
public final class C8932a {

    /* renamed from: a */
    private static int f25219a = 5;

    /* renamed from: a */
    public static List<C9249a> m29475a(List<InterfaceC9007c.c> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (InterfaceC9007c.c cVar : list) {
                if (cVar != null) {
                    C9249a c9249a = new C9249a();
                    c9249a.f27309b = cVar.mo30143b();
                    c9249a.f27308a = cVar.mo30142a();
                    c9249a.f27310c = cVar.mo30144c();
                    arrayList.add(c9249a);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static C8936c m29476a(C9011g c9011g) {
        InterfaceC9000j mo30104c;
        int mo30082M = c9011g.f26070a.mo30082M();
        int mo30122t = c9011g.f26070a.mo30122t();
        int mo30123u = c9011g.f26070a.mo30123u();
        if (mo30082M == 1 && ((mo30123u == 3 || mo30123u == 4) && mo30122t == 2 && (mo30104c = c9011g.f26070a.mo30104c()) != null && mo30104c.mo30028a("multi_ads.multi_ads_type") == 1)) {
            return new C8935b(c9011g);
        }
        if (mo30123u == 1) {
            if (mo30122t == 1) {
                return new C8933a(c9011g);
            }
            if (mo30122t == 2) {
                return new C8934b(c9011g);
            }
            return null;
        }
        if (mo30122t == 1) {
            return new C8936c(c9011g);
        }
        if (mo30122t == 2) {
            return new C8937d(c9011g);
        }
        return null;
    }

    /* renamed from: a */
    public static void m29477a(final View view, final View view2, final int i2, final InterfaceC9241g interfaceC9241g, int i3) {
        if (interfaceC9241g == null) {
            view2.setOnTouchListener(null);
            return;
        }
        if (i3 == 2) {
            m29478a(view, view2, new View.OnTouchListener() { // from class: sg.bigo.ads.ad.a.a.3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view3, MotionEvent motionEvent) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 0 && (view3 instanceof MediaView)) {
                        ((MediaView) view3).m29978a(x, y);
                        int unused = C8932a.f25219a = ((Integer) view3.getTag()).intValue();
                    }
                    if (actionMasked == 1) {
                        if (C8932a.m29480a(view3, x, y)) {
                            return false;
                        }
                        if (view3 instanceof MediaView) {
                            view3.setTag(Integer.valueOf(C8932a.f25219a));
                        }
                        C9080a.m30531a(0, 4, "NativeAdHelper", "target.getTag: " + view2.getTag());
                        C8932a.m29479a(view, view3, view2, x, y, i2, interfaceC9241g);
                    }
                    return true;
                }
            });
            return;
        }
        if (i3 != 3) {
            m29478a(view, view2, new View.OnTouchListener() { // from class: sg.bigo.ads.ad.a.a.2
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view3, MotionEvent motionEvent) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 0 && (view3 instanceof MediaView)) {
                        ((MediaView) view3).m29978a(x, y);
                        int unused = C8932a.f25219a = ((Integer) view3.getTag()).intValue();
                    }
                    if (actionMasked == 1) {
                        if (view3 instanceof AbstractC8990a) {
                            if (!((AbstractC8990a) view3).m29978a(x, y)) {
                                return false;
                            }
                        } else if ((view3 == view || view3.getTag() == 1) && !C9136u.m30812a(view3, x, y)) {
                            return false;
                        }
                        if (view3 instanceof MediaView) {
                            view3.setTag(Integer.valueOf(C8932a.f25219a));
                        }
                        C9080a.m30531a(0, 4, "NativeAdHelper", "target.getTag: " + view2.getTag());
                        C8932a.m29479a(view, view3, view2, x, y, i2, interfaceC9241g);
                    }
                    return true;
                }
            });
            return;
        }
        final int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        final int[] iArr = {0, 0};
        final boolean[] zArr = {true};
        m29478a(view, view2, new View.OnTouchListener() { // from class: sg.bigo.ads.ad.a.a.4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    int[] iArr2 = iArr;
                    iArr2[0] = x;
                    iArr2[1] = y;
                    zArr[0] = true;
                    if (view3 instanceof MediaView) {
                        ((MediaView) view3).m29978a(x, y);
                        int unused = C8932a.f25219a = ((Integer) view3.getTag()).intValue();
                    }
                } else if (actionMasked == 2) {
                    if (!C8932a.m29481a(view2, x, y, scaledTouchSlop)) {
                        zArr[0] = false;
                    }
                } else if (actionMasked == 1) {
                    if (zArr[0] && Math.abs(x - iArr[0]) < scaledTouchSlop && Math.abs(y - iArr[1]) < scaledTouchSlop) {
                        if (C8932a.m29480a(view3, x, y)) {
                            return false;
                        }
                        if (view3 instanceof MediaView) {
                            view3.setTag(Integer.valueOf(C8932a.f25219a));
                        }
                        C9080a.m30531a(0, 4, "NativeAdHelper", "target.getTag: " + view2.getTag());
                        C8932a.m29479a(view, view3, view2, x, y, i2, interfaceC9241g);
                    }
                } else if (actionMasked == 3) {
                    zArr[0] = false;
                }
                return true;
            }
        });
    }

    /* renamed from: a */
    private static void m29478a(final View view, final View view2, final View.OnTouchListener onTouchListener) {
        view2.setOnTouchListener(new View.OnTouchListener() { // from class: sg.bigo.ads.ad.a.a.1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                boolean contains;
                int rawX = (int) motionEvent.getRawX();
                int rawY = (int) motionEvent.getRawY();
                if (motionEvent.getActionMasked() == 0 && view != null) {
                    Object parent = view2.getParent();
                    if (parent instanceof View) {
                        View findViewWithTag = ((View) parent).findViewWithTag(4);
                        if (findViewWithTag == null) {
                            contains = false;
                        } else {
                            Rect rect = new Rect();
                            findViewWithTag.getGlobalVisibleRect(rect);
                            contains = rect.contains(rawX, rawY);
                        }
                        if (contains) {
                            return false;
                        }
                    }
                }
                return onTouchListener.onTouch(view3, motionEvent);
            }
        });
    }

    /* renamed from: a */
    static /* synthetic */ void m29479a(View view, View view2, View view3, int i2, int i3, int i4, InterfaceC9241g interfaceC9241g) {
        while ((view2.getParent() instanceof ViewGroup) && view2 != view && !(view2 instanceof NativeAdView)) {
            i2 += view2.getLeft();
            i3 += view2.getTop();
            view2 = (View) view2.getParent();
        }
        Object tag = view3.getTag();
        interfaceC9241g.mo29507a(i2, i3, i4, tag instanceof Integer ? ((Integer) tag).intValue() : 0);
    }

    /* renamed from: a */
    static /* synthetic */ boolean m29480a(View view, int i2, int i3) {
        return view instanceof MediaView ? !((MediaView) view).m29978a(i2, i3) : !C9136u.m30812a(view, i2, i3);
    }

    /* renamed from: a */
    static /* synthetic */ boolean m29481a(View view, int i2, int i3, int i4) {
        int i5 = -i4;
        return i2 >= i5 && i3 >= i5 && i2 < (view.getRight() - view.getLeft()) + i4 && i3 < (view.getBottom() - view.getTop()) + i4;
    }

    /* renamed from: b */
    public static List<View> m29482b(List<View> list) {
        int intValue;
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        for (View view : list) {
            if (view != null) {
                Object tag = view.getTag();
                if ((tag instanceof Integer) && ((intValue = ((Integer) tag).intValue()) == 7 || intValue == 2 || intValue == 6 || intValue == 10 || intValue == 26 || intValue == 8)) {
                    arrayList.add(view);
                }
            }
        }
        return arrayList;
    }
}
